package com.example.listacompras

import android.content.Context
import android.graphics.Bitmap
import android.graphics.BitmapFactory
import java.io.ByteArrayOutputStream

val produtosGlobal = mutableListOf<Produto>()

fun Bitmap.toCompressedByteArray(format: Bitmap.CompressFormat, quality: Int): ByteArray {
    val stream = ByteArrayOutputStream()
    this.compress(format, quality, stream)
    return stream.toByteArray()
}

fun ByteArray.toBitmap() :Bitmap{
    return BitmapFactory.decodeByteArray(this, 0, this.size)
}

fun listarProdutos(context: Context){
    val db = ListaComprasDatabase(context)
    val cursor = db.readProdutos()

    produtosGlobal.clear()

    cursor.use{
        if(cursor.moveToFirst()){
            do{
                val id = cursor.getInt(cursor.getColumnIndexOrThrow(ListaComprasDatabase.COLUMN_ID))
                val nome = cursor.getString(cursor.getColumnIndexOrThrow(ListaComprasDatabase.COLUMN_NOME))
                val quantidade = cursor.getInt(cursor.getColumnIndexOrThrow(ListaComprasDatabase.COLUMN_QUANTIDADE))
                val valor = cursor.getDouble(cursor.getColumnIndexOrThrow(ListaComprasDatabase.COLUMN_VALOR))
                val foto = cursor.getBlob(cursor.getColumnIndexOrThrow(ListaComprasDatabase.COLUMN_FOTO))

                var fotoBitmap: Bitmap? = null
                if(foto != null){
                    fotoBitmap = foto.toBitmap()
                }

                val produto = Produto(id, nome, quantidade, valor, fotoBitmap)

                produtosGlobal.add(produto)
            }while (cursor.moveToNext())
        }
    }
}