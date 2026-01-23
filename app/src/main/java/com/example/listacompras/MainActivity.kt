package com.example.listacompras

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.ListView
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import java.text.NumberFormat
import java.util.Locale

class MainActivity : AppCompatActivity() {

    private lateinit var btn_adicionar: Button
    private lateinit var listView_produtos: ListView
    private lateinit var txt_total: TextView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        btn_adicionar = findViewById<Button>(R.id.btn_adicionar)
        listView_produtos = findViewById<ListView>(R.id.list_view_produtos)
        txt_total = findViewById<TextView>(R.id.txt_total)

        val db = ListaComprasDatabase(this)

        listarProdutos(this)

        val produtosAdapter = ProdutoAdapter(this)
        listView_produtos.adapter = produtosAdapter
        produtosAdapter.addAll(produtosGlobal)



        btn_adicionar.setOnClickListener{
           val intent = Intent(this, CadastroActivity::class.java)
            startActivity(intent)
        }


        listView_produtos.setOnItemLongClickListener { adapterView, view, i, l ->
            val item = produtosAdapter.getItem(i)
            produtosAdapter.remove(item)
            db.deleteProduto(item?.id!!)
            true
        }

    }

    override fun onResume() {
        super.onResume()
        val adapter = listView_produtos.adapter as ProdutoAdapter
        val    f    =    NumberFormat.getCurrencyInstance(Locale("pt", "br"))

        listarProdutos(this)

        adapter.clear()
        adapter.addAll(produtosGlobal)

        val valorItens = produtosGlobal.sumOf { it.valor * it.quantidade }
        txt_total.text = "TOTAL: ${f.format(valorItens)}"
    }
}