package com.dl.atombuilder

import android.content.Context
import android.util.AttributeSet
import android.view.View

//drawing functionality
import android.graphics.Canvas
import android.graphics.Paint
import androidx.core.content.ContextCompat

//mathematical functions
import kotlin.math.cos
import kotlin.math.sin
import kotlin.math.sqrt

//game screen UI
import android.view.MotionEvent
import android.animation.ValueAnimator
import android.view.animation.LinearInterpolator

class AtomView @JvmOverloads constructor(
    context: Context,
    attrs: AttributeSet? = null
) : View(context, attrs) {

    private val paint = Paint(Paint.ANTI_ALIAS_FLAG)

    //particles
    private var protons = 0
    private var neutrons = 0
    private var electrons = 0

    //callback
    var onAtomPartSelected: ((String) -> Unit)? = null

    //animation variables
    private var rotatingAngle = 0f
    private var electronAnimator: ValueAnimator? = null

    override fun onDraw(canvas: Canvas) {
        super.onDraw(canvas)

        val centerX = width / 2f
        val centerY = height / 2f

        val availableSize = minOf(width, height).toFloat()

        val innerRadius = availableSize * 0.28f
        val outerRadius = availableSize * 0.43f

        paint.style = Paint.Style.STROKE
        paint.strokeWidth = 2f

        paint.color = ContextCompat.getColor(
            context,
            R.color.neutron_background
        )

        //ring 1
        canvas.drawCircle(
            centerX,
            centerY,
            innerRadius,
            paint
        )

        //ring 2
        canvas.drawCircle(
            centerX,
            centerY,
            outerRadius,
            paint
        )

        drawNucleus(
            canvas,
            centerX,
            centerY,
            availableSize
        )

        drawElectrons(
            canvas,
            centerX,
            centerY,
            innerRadius,
            outerRadius,
            availableSize
        )
    }

    fun updateParticles(
        protonCount: Int,
        neutronCount: Int,
        electronCount: Int
    ) {
        protons = protonCount
        neutrons = neutronCount
        electrons = electronCount

        invalidate()
    }

    private fun drawNucleus(
        canvas: Canvas,
        centerX: Float,
        centerY: Float,
        availableSize: Float
    ) {
        val totalParticles = protons + neutrons

        val particleRadius = availableSize * 0.035f

        paint.style = Paint.Style.FILL

        for (i in 0 until totalParticles) {
            val angle = i * 2.39996

            val distance =
                sqrt(i.toFloat() * particleRadius)

            val x = centerX +
                    cos(angle).toFloat() * distance

            val y = centerY +
                    sin(angle).toFloat() * distance

            paint.color = if (i < protons) {
                ContextCompat.getColor(
                    context,
                    R.color.proton_red
                )
            } else {
                ContextCompat.getColor(
                    context,
                    R.color.neutron_grey
                )
            }

            canvas.drawCircle(
                x,
                y,
                particleRadius,
                paint
            )
        }
    }

    private fun drawElectronShell(
        canvas: Canvas,
        centerX: Float,
        centerY: Float,
        shellRadius: Float,
        electronCount: Int,
        electronRadius: Float,
        direction: Int
    ) {
        if (electronCount == 0) return

        paint.style = Paint.Style.FILL

        paint.color = ContextCompat.getColor(
            context,
            R.color.accent_blue
        )

        val angleStep = 2 * Math.PI / electronCount

        for (i in 0 until electronCount) {
            val angle = i * angleStep +
                    Math.toRadians(
                        rotatingAngle.toDouble() * direction
                    )

            val x = centerX +
                    cos(angle).toFloat() * shellRadius

            val y = centerY +
                    sin(angle).toFloat() * shellRadius

            canvas.drawCircle(
                x,
                y,
                electronRadius,
                paint
            )
        }
    }

    private fun drawElectrons(
        canvas: Canvas,
        centerX: Float,
        centerY: Float,
        innerRadius: Float,
        outerRadius: Float,
        availableSize: Float
    ) {
        val firstShellCount = minOf(electrons, 2)

        val secondShellCount =
            (electrons - 2).coerceIn(0, 8)

        val electronRadius = availableSize * 0.027f

        //shell 1
        drawElectronShell(
            canvas,
            centerX,
            centerY,
            innerRadius,
            firstShellCount,
            electronRadius,
            1
        )

        //shell 2
        drawElectronShell(
            canvas,
            centerX,
            centerY,
            outerRadius,
            secondShellCount,
            electronRadius,
            -1
        )
    }

    override fun onTouchEvent(event: MotionEvent): Boolean {
        when (event.actionMasked) {
            MotionEvent.ACTION_DOWN -> {
                return true
            }

            MotionEvent.ACTION_UP -> {
                //calculate center of the view
                val centerX = width / 2f
                val centerY = height / 2f

                val availableSize =
                    minOf(width, height).toFloat()

                //calculate distance from the center
                val dx = event.x - centerX
                val dy = event.y - centerY

                val distance = sqrt(dx * dx + dy * dy)

                //identify selected region
                val message = when {
                    distance <= availableSize * 0.20f ->
                        "The nucleus contains protons and neutrons."

                    distance <= availableSize * 0.35f ->
                        "The first electron shell holds up to 2 electrons."

                    distance <= availableSize * 0.48f ->
                        "The second electron shell holds up to 8 electrons."

                    else ->
                        "Tap the nucleus or an electron shell."
                }

                performClick()

                //send message to game fragment
                onAtomPartSelected?.invoke(message)

                return true
            }

            MotionEvent.ACTION_CANCEL -> {
                return true
            }
        }

        return super.onTouchEvent(event)
    }

    override fun performClick(): Boolean {
        super.performClick()

        return true
    }

    private fun startAnimation() {
        //prevent duplicates
        if (electronAnimator?.isRunning == true) return

        electronAnimator = ValueAnimator.ofFloat(
            0f,
            360f
        ).apply {
            //duration of one complete rotation
            duration = 8000L

            //repeat
            repeatCount = ValueAnimator.INFINITE

            //maintain constant speed
            interpolator = LinearInterpolator()

            //update rotation angle
            addUpdateListener { animator ->
                rotatingAngle =
                    animator.animatedValue as Float

                invalidate()
            }

            start()
        }
    }

    override fun onAttachedToWindow() {
        super.onAttachedToWindow()

        startAnimation()
    }

    override fun onDetachedFromWindow() {
        electronAnimator?.cancel()

        electronAnimator = null

        super.onDetachedFromWindow()
    }
}

