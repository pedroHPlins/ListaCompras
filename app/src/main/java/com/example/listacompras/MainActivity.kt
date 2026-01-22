package com.example.listacompras

import android.os.Bundle
import android.widget.ArrayAdapter
import android.widget.Button
import android.widget.EditText
import android.widget.ListView
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {

    private lateinit var txt_produto: EditText
    private lateinit var btn_adicionar: Button
    private lateinit var listView_produtos: ListView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        txt_produto = findViewById<EditText>(R.id.txt_produto)
        btn_adicionar = findViewById<Button>(R.id.btn_adicionar)
        listView_produtos = findViewById<ListView>(R.id.list_view_produtos)

        val produtosAdapter = ArrayAdapter<String>(this, android.R.layout.simple_list_item_1)
        listView_produtos.adapter = produtosAdapter

        btn_adicionar.setOnClickListener{
            val produto = txt_produto.text.toString()
            if (produto.isNotEmpty()){
                produtosAdapter.add(produto)
                txt_produto.text.clear()
            }else{
                txt_produto.error = "Preencha um valor"
            }

        }

        listView_produtos.setOnItemLongClickListener { adapterView, view, i, l ->
            val item = produtosAdapter.getItem(i)
            produtosAdapter.remove(item)
            true
        }

    }
}