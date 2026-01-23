package com.example.listacompras

import android.app.Activity
import android.content.Intent
import android.graphics.Bitmap
import android.graphics.BitmapFactory
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.ImageView
import androidx.appcompat.app.AppCompatActivity

class CadastroActivity : AppCompatActivity() {

    private lateinit var btn_inserir: Button
    private lateinit var txt_produto: EditText
    private lateinit var txt_qtd: EditText
    private lateinit var txt_valor: EditText
    private lateinit var img_foto_produto: ImageView
    var imageBitMap: Bitmap? = null

    val COD_IMAGE = 101

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_cadastro)

        btn_inserir = findViewById<Button>(R.id.btn_inserir)
        txt_produto = findViewById<EditText>(R.id.txt_produto)
        txt_qtd = findViewById<EditText>(R.id.txt_quantidade)
        txt_valor = findViewById<EditText>(R.id.txt_preco)
        img_foto_produto = findViewById<ImageView>(R.id.img_produto)


        btn_inserir.setOnClickListener {

            val produto = txt_produto.text.toString()
            val qtd = txt_qtd.text.toString()
            val valor = txt_valor.text.toString()

            if (produto.isNotEmpty() && qtd.isNotEmpty() && valor.isNotEmpty()) {
                val prod = Produto(produto, qtd.toInt(), valor.toDouble(), imageBitMap)
                produtosGlobal.add(prod)

                txt_produto.text.clear()
                txt_qtd.text.clear()
                txt_valor.text.clear()
            }
            txt_produto.error = if (produto.isEmpty()) "Preencha o nome do produto" else null
            txt_qtd.error = if (qtd.isEmpty()) "Preencha a quantidade" else null
            txt_valor.error = if (valor.isEmpty()) "Preencha o valor" else null
        }


        img_foto_produto.setOnClickListener {
            abrirGaleria()
        }

    }

    fun abrirGaleria() {
        val intent = Intent(Intent.ACTION_GET_CONTENT)
        intent.type = "image/*"
        startActivityForResult(intent, COD_IMAGE)
    }

    override fun onActivityResult(requestCode: Int, resultCode: Int, data: Intent?) {
        super.onActivityResult(requestCode, resultCode, data)

        if(requestCode == COD_IMAGE && resultCode == Activity.RESULT_OK){
            if(data != null){
                val inputStream = contentResolver.openInputStream(data.data!!)

                imageBitMap = BitmapFactory.decodeStream(inputStream)

                img_foto_produto.setImageBitmap(imageBitMap)
            }
        }
    }
}