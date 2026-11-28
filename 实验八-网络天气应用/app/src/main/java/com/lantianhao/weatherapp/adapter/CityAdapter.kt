package com.lantianhao.weatherapp.adapter

import android.content.Context
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ArrayAdapter
import android.widget.TextView
import com.lantianhao.weatherapp.R
import com.lantianhao.weatherapp.model.City

/**
 * 城市列表适配器，用于主界面展示城市名称与城市编码。
 */
class CityAdapter(context: Context, private val cities: List<City>) :
    ArrayAdapter<City>(context, 0, cities) {

    override fun getView(position: Int, convertView: View?, parent: ViewGroup): View {
        val view: View
        val holder: ViewHolder
        if (convertView == null) {
            view = LayoutInflater.from(context).inflate(R.layout.item_city, parent, false)
            holder = ViewHolder(view)
            view.tag = holder
        } else {
            view = convertView
            holder = view.tag as ViewHolder
        }

        val city = cities[position]
        holder.tvName.text = city.cityName
        holder.tvCode.text = city.cityCode
        return view
    }

    private class ViewHolder(view: View) {
        val tvName: TextView = view.findViewById(R.id.tvCityName)
        val tvCode: TextView = view.findViewById(R.id.tvCityCode)
    }
}
