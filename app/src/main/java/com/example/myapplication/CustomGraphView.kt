package com.example.myapplication

import android.content.Context
import android.graphics.Canvas
import android.graphics.Color
import android.graphics.Paint
import android.graphics.Path
import android.util.AttributeSet
import android.view.View

class CustomGraphView(context: Context, attrs: AttributeSet?) : View(context, attrs) {

    private val linePaint = Paint().apply {
        color = Color.parseColor("#2E74D3")
        style = Paint.Style.STROKE
        strokeWidth = 8f
        isAntiAlias = true
    }

    private val fillPaint = Paint().apply {
        color = Color.parseColor("#A3C7F5")
        style = Paint.Style.FILL
        isAntiAlias = true
        alpha = 80
    }

    private val starPaint = Paint().apply {
        color = Color.parseColor("#2E74D3")
        style = Paint.Style.FILL
        isAntiAlias = true
    }

    override fun onDraw(canvas: Canvas) {
        super.onDraw(canvas)
        val width = width.toFloat()
        val height = height.toFloat()

        val path = Path()
        path.moveTo(0f, height * 0.9f)
        path.cubicTo(
            width * 0.25f, height * 0.6f,
            width * 0.55f, height * 0.3f,
            width * 0.75f, height * 0.45f
        )
        path.lineTo(width, height * 0.45f)
        path.lineTo(width, height)
        path.lineTo(0f, height)
        path.close()

        // Fill area
        canvas.drawPath(path, fillPaint)

        // Draw line curve
        val linePath = Path()
        linePath.moveTo(0f, height * 0.9f)
        linePath.cubicTo(
            width * 0.25f, height * 0.6f,
            width * 0.55f, height * 0.3f,
            width * 0.75f, height * 0.45f
        )
        canvas.drawPath(linePath, linePaint)

        // Draw star
        drawStar(canvas, width * 0.75f, height * 0.45f, 20f, 10f)
    }

    private fun drawStar(canvas: Canvas, cx: Float, cy: Float, outerRadius: Float, innerRadius: Float) {
        val path = Path()
        val angle = Math.PI / 5
        for (i in 0 until 10) {
            val r = if (i % 2 == 0) outerRadius else innerRadius
            val x = (cx + r * Math.cos(i * angle - Math.PI / 2)).toFloat()
            val y = (cy + r * Math.sin(i * angle - Math.PI / 2)).toFloat()
            if (i == 0) path.moveTo(x, y) else path.lineTo(x, y)
        }
        path.close()
        canvas.drawPath(path, starPaint)
    }
}