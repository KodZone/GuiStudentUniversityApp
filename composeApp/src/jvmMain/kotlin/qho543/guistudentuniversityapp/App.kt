package qho543.guistudentuniversityapp

import androidx.compose.foundation.layout.Column
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember

// StudentList receives the students as a read-only List<Student>.
@Composable
fun StudentList(students: List<Student>) {
    // Column displays each student's details below the previous student's.
    Column {
        /* forEach runs once for each student in the list.
           it is the current student, and toString() supplies the text to display. */
        students.forEach {
            Text(it.toString())
        }
    }
}

@Composable
fun App() {
    /* Exercise 1: Create an empty list of Student objects that Compose can observe.
       remember keeps the same list across recompositions. */
    val students = remember { mutableStateListOf<Student>() }

    /* Exercise 2: Store the current text from each input field.
       Each field starts with an empty string. */
    val idState = remember { mutableStateOf("") }
    val nameState = remember { mutableStateOf("") }
    val courseState = remember { mutableStateOf("") }
    val markState = remember { mutableStateOf("") }

    MaterialTheme {
        Column {
            /* Each field displays the text stored in its state.
               onValueChange receives the full updated text as it and saves it. */
            OutlinedTextField(
                value = idState.value,
                singleLine = true,
                onValueChange = { idState.value = it },
                label = { Text("Enter student ID") }
            )

            OutlinedTextField(
                value = nameState.value,
                singleLine = true,
                onValueChange = { nameState.value = it },
                label = { Text("Enter student name") }
            )

            OutlinedTextField(
                value = courseState.value,
                singleLine = true,
                onValueChange = { courseState.value = it },
                label = { Text("Enter course") }
            )

            OutlinedTextField(
                value = markState.value,
                singleLine = true,
                onValueChange = { markState.value = it },
                label = { Text("Enter mark") }
            )

            Button(
                onClick = {
                    // Create an Undergraduate using the details entered in the form.
                    val student = Undergraduate(
                        idState.value,
                        nameState.value,
                        courseState.value
                    )

                    /* Convert the mark from text to an integer.
                       The Elvis operator (?:) uses 0 if conversion fails. */
                    student.mark = markState.value.toIntOrNull() ?: 0

                    // An Undergraduate is a type of Student, so it fits in the list.
                    students.add(student)

                    // Clear the form ready for the next student.
                    idState.value = ""
                    nameState.value = ""
                    courseState.value = ""
                    markState.value = ""
                }
            ) {
                Text("Add Student")
            }

            /* Exercise 3: Pass the observable list to StudentList.
               Compose updates the displayed list when a student is added. */
            StudentList(students)
        }
    }
}