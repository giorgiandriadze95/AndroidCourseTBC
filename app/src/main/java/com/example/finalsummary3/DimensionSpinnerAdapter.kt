package com.example.finalsummary3

import android.content.Context
import android.view.View
import android.view.ViewGroup
import android.widget.ArrayAdapter
import android.widget.TextView

class DimensionSpinnerAdapter(
    context: Context,
    private val dimensions: List<Int>
) : ArrayAdapter<Int>(context, android.R.layout.simple_spinner_item, dimensions) {

    private val dimensionTexts = dimensions.map { "$it x $it" }

    init {
        setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item)
    }

    override fun getDropDownView(position: Int, convertView: View?, parent: ViewGroup): View {
        return createView(position, convertView, parent)
    }

    override fun getView(position: Int, convertView: View?, parent: ViewGroup): View {
        return createView(position, convertView, parent)
    }

    private fun createView(position: Int, convertView: View?, parent: ViewGroup): View {
        val view = super.getView(position, convertView, parent)
        if (view is TextView) {
            view.text = dimensionTexts[position]
        }
        return view
    }

    override fun getCount(): Int = dimensions.size
}
