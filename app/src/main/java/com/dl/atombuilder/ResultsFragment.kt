package com.dl.atombuilder

import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup

import com.dl.atombuilder.databinding.FragmentResultsBinding
import androidx.navigation.fragment.findNavController
import android.content.Context

// TODO: Rename parameter arguments, choose names that match
// the fragment initialization parameters, e.g. ARG_ITEM_NUMBER
private const val ARG_PARAM1 = "param1"
private const val ARG_PARAM2 = "param2"

/**
 * A simple [Fragment] subclass.
 * Use the [ResultsFragment.newInstance] factory method to
 * create an instance of this fragment.
 */
class ResultsFragment : Fragment() {
    // TODO: Rename and change types of parameters
    private var param1: String? = null
    private var param2: String? = null

    private var _binding: FragmentResultsBinding? = null
    private val binding get() = _binding!!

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
        _binding = FragmentResultsBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        //retrieve stats
        val finalScore =
            arguments?.getInt("score") ?: 0

        val atomsBuilt =
            arguments?.getInt("atomsBuilt") ?: 0

        val accuracy =
            arguments?.getInt("accuracy") ?: 0

        val preferences =
            requireContext().getSharedPreferences(
                "atom_builder_preferences",
                Context.MODE_PRIVATE
            )

        val previousHighScore =
            preferences.getInt("high_score", 0)

        //personal best logic
        val personalBest =
            maxOf(finalScore, previousHighScore)

        if (finalScore > previousHighScore) {
            preferences.edit()
                .putInt("high_score", finalScore)
                .apply()

            binding.personalBestLabel.text =
                getString(R.string.new_personal_best)
        }

        //display the stats
        binding.finalScoreText.text =
            finalScore.toString()

        binding.atomsBuiltText.text =
            "$atomsBuilt/10"

        binding.accuracyText.text =
            "$accuracy%"

        //display personal best
        binding.personalBestText.text =
            personalBest.toString()

        //button actions
        //play again
        binding.replayButton.setOnClickListener {
            findNavController().navigate(
                R.id.action_resultsFragment_to_gameFragment
            )
        }

        //back to menu
        binding.menuButton.setOnClickListener {
            findNavController().navigate(
                R.id.action_resultsFragment_to_homeFragment
            )
        }
    }

    override fun onDestroyView() {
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
         * @return A new instance of fragment ResultsFragment.
         */
        // TODO: Rename and change types and number of parameters
        @JvmStatic
        fun newInstance(param1: String, param2: String) =
            ResultsFragment().apply {
                arguments = Bundle().apply {
                    putString(ARG_PARAM1, param1)
                    putString(ARG_PARAM2, param2)
                }
            }
    }
}