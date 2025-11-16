package com.example.chartsapp

import android.graphics.Color
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import com.example.chartsapp.databinding.FragmentLineChartBinding
import com.github.mikephil.charting.data.LineData

// TODO: Rename parameter arguments, choose names that match
// the fragment initialization parameters, e.g. ARG_ITEM_NUMBER
private const val ARG_PARAM1 = "param1"
private const val ARG_PARAM2 = "param2"

/**
 * A simple [Fragment] subclass.
 * Use the [LineChartFragment.newInstance] factory method to
 * create an instance of this fragment.
 */
class LineChartFragment : Fragment() {

    private lateinit var bind: FragmentLineChartBinding

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        // Inflate the layout for this fragment
        bind = FragmentLineChartBinding.inflate(inflater, container, false)

        val dataPoints = ArrayList<com.github.mikephil.charting.data.Entry>()
        dataPoints.add(com.github.mikephil.charting.data.Entry(1f, 10f))
        dataPoints.add(com.github.mikephil.charting.data.Entry(2f, 20f))
        dataPoints.add(com.github.mikephil.charting.data.Entry(3f, 15f))
        dataPoints.add(com.github.mikephil.charting.data.Entry(4f, 30f))

        val lineDataSet = com.github.mikephil.charting.data.LineDataSet(dataPoints, "Sample Data")
        lineDataSet.color = Color.RED
        lineDataSet.valueTextSize = 14f
        lineDataSet.setDrawFilled(true)

        val data = LineData(lineDataSet)
            bind.lineChart.data = data
            bind.lineChart.description.text = "Sample Data"
        bind.lineChart.animateX(1500)

        return inflater.inflate(R.layout.fragment_line_chart, container, false)
    }


}