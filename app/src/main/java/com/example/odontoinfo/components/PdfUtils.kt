package com.example.odontoinfo.components

import android.content.Context
import android.content.Intent
import androidx.core.content.FileProvider
import java.io.File

fun abrirPdfExterno(context: Context, nomeArquivo: String) {

    val arquivoAsset = "books/pdfs/$nomeArquivo"

    val pasta = File(context.cacheDir, "pdfs")

    if (!pasta.exists()) {
        pasta.mkdirs()
    }

    val arquivoPdf = File(pasta, nomeArquivo)

    if (!arquivoPdf.exists() || arquivoPdf.length() == 0L) {

        context.assets.open(arquivoAsset).use { input ->
            arquivoPdf.outputStream().use { output ->
                input.copyTo(output)
            }
        }
    }

    val uri = FileProvider.getUriForFile(
        context,
        "${context.packageName}.provider",
        arquivoPdf
    )

    val intent = Intent(Intent.ACTION_VIEW).apply {
        setDataAndType(uri, "application/pdf")
        addFlags(Intent.FLAG_GRANT_READ_URI_PERMISSION)
    }

    context.startActivity(
        Intent.createChooser(intent, "Abrir PDF")
    )
}