package com.dl.atombuilder

import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup

import com.dl.atombuilder.databinding.FragmentGameBinding
import androidx.core.content.ContextCompat
import androidx.navigation.fragment.findNavController
import android.widget.Toast

import android.view.HapticFeedbackConstants
import android.os.Build

// TODO: Rename parameter arguments, choose names that match
// the fragment initialization parameters, e.g. ARG_ITEM_NUMBER
private const val ARG_PARAM1 = "param1"
private const val ARG_PARAM2 = "param2"

/**
 * A simple [Fragment] subclass.
 * Use the [GameFragment.newInstance] factory method to
 * create an instance of this fragment.
 */
class GameFragment : Fragment() {
    // TODO: Rename and change types of parameters
    private var param1: String? = null
    private var param2: String? = null

    //declare binding variables
    private var _binding: FragmentGameBinding? = null
    private val binding get() = _binding!!

    //game state variables
    private var protons = 0
    private var neutrons = 0
    private var electrons = 0

    private var currentLevel = 0
    private var score = 0
    private var levelSolved = false

    private var incorrectAttempts = 0
    private var totalAttempts = 0
    private var correctAnswers = 0

    //create list of elements
    private val levels = listOf(
        Element("Hydrogen", "H", 1, 1),
        Element("Helium", "He", 2, 4),
        Element("Lithium", "Li", 3, 7),
        Element("Beryllium", "Be", 4, 9),
        Element("Boron", "B", 5, 11),
        Element("Carbon", "C", 6, 12),
        Element("Nitrogen", "N", 7, 14),
        Element("Oxygen", "O", 8, 16),
        Element("Fluorine", "F", 9, 19),
        Element("Neon", "Ne", 10, 20)
    )

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        arguments?.let {
            param1 = it.getString(ARG_PARAM1)
            param2 = it.getString(ARG_PARAM2)
        }
    }

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        // Inflate the layout for this fragment
        _binding = FragmentGameBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        //particle buttons logic
        //add proton
        binding.protonPlus.setOnClickListener {
            if (!levelSolved && protons < 10) {
                protons++
                updateUI()
            }
        }

        //subtract proton
        binding.protonMinus.setOnClickListener {
            if (!levelSolved && protons > 0) {
                protons--
                updateUI()
            }
        }

        //add neutron
        binding.neutronPlus.setOnClickListener {
            if (!levelSolved && neutrons < 10) {
                neutrons++
                updateUI()
            }
        }

        //subtract neutron
        binding.neutronMinus.setOnClickListener {
            if (!levelSolved && neutrons > 0) {
                neutrons--
                updateUI()
            }
        }

        //add electron
        binding.electronPlus.setOnClickListener {
            if (!levelSolved && electrons < 10) {
                electrons++
                updateUI()
            }
        }

        //subtract electron
        binding.electronMinus.setOnClickListener {
            if (!levelSolved && electrons > 0) {
                electrons--
                updateUI()
            }
        }

        //check atom button
        binding.checkButton.setOnClickListener {
            if (levelSolved) {
                nextLevel()
            } else {
                checkAnswer()
            }
        }

        //reset atom button
        binding.resetButton.setOnClickListener {
            if (!levelSolved) {
                resetAtom()
            }
        }

        //display education information when atom is touched
        binding.atomView.onAtomPartSelected = { message ->

            Toast.makeText(
                requireContext(),
                message,
                Toast.LENGTH_SHORT
            ).show()
        }

        loadLevel()
    }

    private fun updateUI() {
        //update counters
        binding.protonCount.text = protons.toString()
        binding.neutronCount.text = neutrons.toString()
        binding.electronCount.text = electrons.toString()

        //calculate statistics
        val atomicNumber = protons
        val massNumber = protons + neutrons
        val charge = protons - electrons

        //update statistics
        binding.atomicNumberText.text = atomicNumber.toString()
        binding.massNumberText.text = massNumber.toString()
        binding.chargeText.text = charge.toString()

        //enable or disable particle controls
        binding.protonPlus.isEnabled =
            !levelSolved && protons < 10

        binding.protonMinus.isEnabled =
            !levelSolved && protons > 0

        binding.neutronPlus.isEnabled =
            !levelSolved && neutrons < 10

        binding.neutronMinus.isEnabled =
            !levelSolved && neutrons > 0

        binding.electronPlus.isEnabled =
            !levelSolved && electrons < 10

        binding.electronMinus.isEnabled =
            !levelSolved && electrons > 0

        binding.resetButton.isEnabled = !levelSolved

        //update atom's view
        binding.atomView.updateParticles(
            protons,
            neutrons,
            electrons
        )
    }

    private fun loadLevel() {
        //retrieve current element
        val target = levels[currentLevel]

        //display information
        binding.targetSymbol.text = target.symbol
        binding.targetName.text = "${target.name}-${target.massNumber}"

        binding.targetAtomicNumber.text =
            "Atomic number: ${target.atomicNumber}"

        binding.targetMassNumber.text =
            "Mass number: ${target.massNumber}"

        //update level and score
        binding.levelText.text =
            "LEVEL ${currentLevel + 1}/${levels.size}"

        binding.scoreText.text = "Score: $score"

        //update progress bar
        binding.levelProgress.max = levels.size
        binding.levelProgress.progress = currentLevel

        //reset particle counts
        protons = 0
        neutrons = 0
        electrons = 0

        //reset level state
        levelSolved = false

        //reset attempts per level
        incorrectAttempts = 0

        //reset button and feedback
        binding.checkButton.text = "Check Atom"
        binding.feedbackText.text = "Build the target atom"

        //reset feedback color
        binding.feedbackText.setTextColor(
            ContextCompat.getColor(
                requireContext(),
                R.color.text_secondary
            )
        )

        //refresh the interface
        updateUI()
    }

    private fun checkAnswer() {
        if (levelSolved) return
        totalAttempts++

        val target = levels[currentLevel]

        val expectedNeutrons =
            target.massNumber - target.atomicNumber

        if (protons != target.atomicNumber) {
            incorrectAttempts++
            showFeedback(
                "Check the target atomic number.",
                false
            )
        } else if (neutrons != expectedNeutrons) {
            incorrectAttempts++
            showFeedback(
                "Subtract the atomic number from the mass number.",
                false
            )
        } else if (electrons != target.atomicNumber) {
            incorrectAttempts++
            showFeedback(
                "A neutral atom has equal numbers of protons and electrons.",
                false
            )
        } else {
            //correct answer
            val pointsAwarded =
                (100 - incorrectAttempts * 20)
                    .coerceAtLeast(20)

            score += pointsAwarded

            correctAnswers++

            levelSolved = true

            binding.scoreText.text = "SCORE: $score"
            binding.levelProgress.progress = currentLevel + 1

            showFeedback(
                "Correct! +$pointsAwarded points",
                true
            )

            if (currentLevel == levels.lastIndex) {
                binding.checkButton.text = "View Results"
            } else {
                binding.checkButton.text = "Next Level"
            }
        }
    }

    private fun calculateAccuracy(): Int {
        if (totalAttempts == 0) return 0

        return (
            correctAnswers.toFloat() /
                totalAttempts * 100
                ).toInt()
    }

    private fun provideHapticFeedback(correct: Boolean) {
        val feedbackType =
            if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.R) {
                if (correct) {
                    HapticFeedbackConstants.CONFIRM
                } else {
                    HapticFeedbackConstants.REJECT
                }
            } else {
                HapticFeedbackConstants.LONG_PRESS
            }
        binding.root.performHapticFeedback(feedbackType)
    }

    private fun showFeedback(message: String, correct: Boolean) {
        binding.feedbackText.text = message

        val colour = if (correct) {
            R.color.success_green
        } else {
            R.color.error_red
        }

        binding.feedbackText.setTextColor(
            ContextCompat.getColor((requireContext()), colour)
        )

        provideHapticFeedback(correct)
    }

    private fun nextLevel() {
        if (currentLevel < levels.lastIndex) {
            currentLevel++
            loadLevel()
        } else {
            val results = Bundle().apply{
                putInt("score", score)
                putInt("atomsBuilt", correctAnswers)
                putInt("accuracy", calculateAccuracy())
                putInt("totalAttempts", totalAttempts)
            }

            findNavController().navigate(
                R.id.action_gameFragment_to_resultsFragment,
                results
            )
        }
    }

    private fun resetAtom() {
        protons = 0
        neutrons = 0
        electrons = 0

        binding.feedbackText.text = "Build the target atom"

        binding.feedbackText.setTextColor(
            ContextCompat.getColor(
                requireContext(),
                R.color.text_secondary
            )
        )

        updateUI()
    }

    override fun onDestroyView() {
        //clear callback
        binding.atomView.onAtomPartSelected = null

        //call superclass
        super.onDestroyView()

        //set binding to null
        _binding = null
    }

    companion object {
        /**
         * Use this factory method to create a new instance of
         * this fragment using the provided parameters.
         *
         * @param param1 Parameter 1.
         * @param param2 Parameter 2.
         * @return A new instance of fragment GameFragment.
         */
        // TODO: Rename and change types and number of parameters
        @JvmStatic
        fun newInstance(param1: String, param2: String) =
            GameFragment().apply {
                arguments = Bundle().apply {
                    putString(ARG_PARAM1, param1)
                    putString(ARG_PARAM2, param2)
                }
            }
    }
}