package com.example.orderandeat

import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView

class recyicler : AppCompatActivity() {

    private lateinit var recyclerView: RecyclerView
    private lateinit var dataClassList: ArrayList<DataClass>
    private lateinit var adapter: AdapterClass
    private lateinit var imageList: Array<Int>
    private lateinit var titleList: Array<String>

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_recyicler)

        imageList = arrayOf(
            R.drawable.logo,
            R.drawable.facebook,
            R.drawable.google
        )
        titleList = arrayOf(
            "Logo",
            "Facebook",
            "Google"
        )

        recyclerView = findViewById(R.id.Recyiclarview)
        recyclerView.layoutManager = LinearLayoutManager(this)
        recyclerView.setHasFixedSize(true)

        dataClassList = ArrayList()
        for (i in imageList.indices) {
            val data = DataClass(imageList[i], titleList[i])
            dataClassList.add(data)
        }

        adapter = AdapterClass(dataClassList)
        recyclerView.adapter = adapter
    }
}
