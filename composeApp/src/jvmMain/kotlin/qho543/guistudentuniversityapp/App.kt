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

@Composable
fun App() {
    /* Create an empty list of Student objects that Compose can observe.
       remember keeps the same list across recompositions. */
    val students = remember {
        mutableStateListOf<Student>()
    }

    /* Store the current text from each input field, starting with an empty string.
       The mark is stored as text while the user is typing. */
    val idState = remember { mutableStateOf("") }
    val nameState = remember { mutableStateOf("") }
    val courseState = remember { mutableStateOf("") }
    val markState = remember { mutableStateOf("") }

    MaterialTheme {
        // Column places the input fields and button one below another.
        Column {
            /* Each field displays the value from its state object.
               When the user edits a field, onValueChange stores the updated text in it. */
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
                    // Create an Undergraduate using the current values from the form.
                    val student = Undergraduate(
                        idState.value,
                        nameState.value,
                        courseState.value
                    )

                    /* Convert the mark from text to an integer.
                       The Elvis operator (?:) uses 0 if conversion fails. */
                    student.mark = markState.value.toIntOrNull() ?: 0

                    // An Undergraduate is a type of Student, so it can be added to the list.
                    students.add(student)

                    // Clear the input fields ready for the next student.
                    idState.value = ""
                    nameState.value = ""
                    courseState.value = ""
                    markState.value = ""
                }
            ) {
                Text("Add Student")
            }
        }
    }
}