package com.example.odontoinfo.ui.screen

import androidx.compose.foundation.border
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.odontoinfo.components.Header
import com.example.odontoinfo.components.SessionTitle
import com.example.odontoinfo.components.abrirPdfExterno
import com.example.odontoinfo.models.BookRepository
import com.example.odontoinfo.ui.theme.BackgroundColors

@Composable
fun Book_BibliotecaScreen(
    onNavigate: (String) -> Unit
) {

    val context = LocalContext.current

    var erro by remember { mutableStateOf<String?>(null) }

    val books = remember {
        try {
            BookRepository(context).carregarLivros()
        } catch (e: Exception) {
            erro = e.message
            emptyList()
        }
    }

    Column(
        modifier = Modifier.fillMaxSize()
    ) {

        Header()
        SessionTitle(
            title = "Biblioteca",
            onBackClick = {
                onNavigate("Book_HomeScreen")
            }
        )
        if (erro != null) {
            Text(
                text = "Erro ao carregar livros: $erro",
                modifier = Modifier.padding(16.dp)
            )
        } else if (books.isEmpty()) {
            Text(
                text = "Nenhum livro encontrado.",
                modifier = Modifier.padding(16.dp)
            )
        } else {
            LazyColumn(
                modifier = Modifier
                    .weight(1f)
                    .fillMaxWidth()
                    .padding(16.dp),
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                items(books) { book ->

                    HorizontalDivider(
                        thickness = 1.dp,
                        color = Color.Black
                    )
                    Button(
                        onClick = {
                            abrirPdfExterno(context, book.bookFileName)
                        },
                        modifier = Modifier
                            .fillMaxWidth()
                            .border(
                                width = 1.dp,
                                color = Color.Black,
                                shape = RoundedCornerShape(12.dp)
                            ),
                        shape = RoundedCornerShape(12.dp),
                        colors = ButtonDefaults.buttonColors(
                            containerColor = BackgroundColors,
                            contentColor = Color.White
                        ),
                        contentPadding = PaddingValues(16.dp)
                    ) {
                        Column(
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            Text(
                                text = book.bookName + '\n',
                                style = MaterialTheme.typography.titleMedium,
                                color = Color.White
                            )

                            Text(
                                text = book.autores,
                                style = MaterialTheme.typography.bodySmall,
                                color = Color.White
                            )
                        }
                    }
                }
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun Book_BibliotecaScreenPreview(){
    Book_BibliotecaScreen(
        onNavigate = {}
    )
}