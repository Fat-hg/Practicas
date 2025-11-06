package com.example.navigation2.presentation.views

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import com.example.navigation2.data.Student

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun HomeView(navController: NavController){
    val studentsList = getStudentList()

    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Text(
                        text = "DashBoard",
                        fontSize = 20.sp
                    )
                }
            )
        }
    ) { padding ->
        StudentListContent(padding, studentsList, navController)
    }
}

@Composable
private fun StudentListContent(
    paddingValues: PaddingValues,
    students: List<Student>,
    navController: NavController
){
    LazyColumn(
        modifier = Modifier
            .fillMaxSize()
            .padding(paddingValues)
            .padding(horizontal = 16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        items(students) { student ->
            StudentItem(
                student = student,
                onClick = {
                    navController.navigate("detail_screen/${student.id}")
                }
            )
        }
    }
}

@Composable
private fun StudentItem(student: Student, onClick: () -> Unit){
    Box(
        modifier = Modifier
            .size(95.dp)
            .background(
                color = Color(0xFFFFEB3B),
                shape = CircleShape
            )
            .clickable { onClick() },
        contentAlignment = Alignment.Center
    ){
        Text(
            text = student.name,
            color = Color.Black,
            fontWeight = FontWeight.Medium,
            fontSize = 16.sp
        )
    }
}

private fun getStudentList(): List<Student> {
    return listOf(
        Student(1L, "Emilia", "Amiga de Nadia"),
        Student(2L, "Nadia", "Amiga de Emilia"),
        Student(3L, "Luis", "Parte del grupo"),
        Student(4L, "Antonio", "Amigo de emilia"),
        Student(5L, "Angel", "amigo de emma"),
        Student(6L, "Emma", "hola emma")
    )
}