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

/* onStudentAdded is a function supplied by the caller.
   Its type, (Student) -> Unit, means it takes one Student and returns Unit. */
@Composable
fun AddStudent(onStudentAdded: (Student) -> Unit) {
    /* Store the current text in each input field.
       remember keeps the values across recompositions. */
    val idState = remember { mutableStateOf("") }
    val nameState = remember { mutableStateOf("") }
    val courseState = remember { mutableStateOf("") }
    val markState = remember { mutableStateOf("") }

    Column {
        /* Each field displays the text stored in its state.
           When the user edits a field, it contains the full updated text. */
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
                // Create an Undergraduate from the details entered in the form.
                val student = Undergraduate(
                    idState.value,
                    nameState.value,
                    courseState.value
                )

                /* Convert the mark from text to an integer.
                   The Elvis operator (?:) uses 0 if conversion fails. */
                student.mark = markState.value.toIntOrNull() ?: 0

                // Call the function supplied by App and pass it the new student.
                onStudentAdded(student)

                // Clear the form ready for the next student.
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

@Composable
fun StudentList(students: List<Student>) {
    Column {
        /* forEach visits each student in the list.
           Here, it is the current student and toString() supplies the display text. */
        students.forEach {
            Text(it.toString())
        }
    }
}

@Composable
fun App() {
    /* App owns the observable list used by the form and the display.
       remember keeps the same list across recompositions. */
    val students = remember {
        mutableStateListOf<Student>()
    }

    MaterialTheme {
        Column {
            /* Pass a lambda to AddStudent as its onStudentAdded callback.
               Here, it is the new Student passed by onStudentAdded(student). */
            AddStudent(onStudentAdded = {
                students.add(it)
            })

            // Display the list below the form. Compose updates it when the list changes.
            StudentList(students)
        }
    }
}