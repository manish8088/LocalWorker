package com.example.localworker

import android.content.Intent
import android.net.Uri
import android.os.Bundle
import android.widget.Toast
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.ui.unit.dp
import coil.compose.AsyncImage
import com.google.firebase.database.*

class MainActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContent {
            Text("Main Activity")
        }
    }
}

@Composable
fun WorkerRegistrationScreen(
    isKannada: Boolean
) {

    var name by rememberSaveable { mutableStateOf("") }
    var phone by rememberSaveable { mutableStateOf("") }
    var skill by rememberSaveable { mutableStateOf("") }
    var area by rememberSaveable { mutableStateOf("") }
    var rate by rememberSaveable { mutableStateOf("") }
    var rating by rememberSaveable { mutableStateOf("") }
    var experience by rememberSaveable { mutableStateOf("") }
    var imageUrl by rememberSaveable { mutableStateOf("") }
    var available by rememberSaveable { mutableStateOf(false) }

    val database = FirebaseDatabase.getInstance().reference
    val context = LocalContext.current

    LazyColumn(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp)
    ) {

        item {

            Text(
                text =
                    if (isKannada)
                        "ಕಾರ್ಮಿಕರ ನೋಂದಣಿ"
                    else
                        "Worker Registration",

                style = MaterialTheme.typography.headlineSmall
            )

            Spacer(modifier = Modifier.height(16.dp))

            OutlinedTextField(
                value = name,
                onValueChange = { name = it },

                label = {
                    Text(
                        if (isKannada)
                            "ಹೆಸರು"
                        else
                            "Name"
                    )
                },

                modifier = Modifier.fillMaxWidth()
            )

            Spacer(modifier = Modifier.height(10.dp))

            OutlinedTextField(
                value = phone,
                onValueChange = { phone = it },

                label = {
                    Text(
                        if (isKannada)
                            "ಫೋನ್ ಸಂಖ್ಯೆ"
                        else
                            "Phone Number"
                    )
                },
                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Phone),
                modifier = Modifier.fillMaxWidth()
            )

            Spacer(modifier = Modifier.height(10.dp))

            OutlinedTextField(
                value = skill,
                onValueChange = { skill = it },

                label = {
                    Text(
                        if (isKannada)
                            "ಕೆಲಸದ ಕೌಶಲ್ಯ"
                        else
                            "Skill"
                    )
                },

                modifier = Modifier.fillMaxWidth()
            )

            Spacer(modifier = Modifier.height(10.dp))

            OutlinedTextField(
                value = area,
                onValueChange = { area = it },

                label = {
                    Text(
                        if (isKannada)
                            "ಪ್ರದೇಶ"
                        else
                            "Area"
                    )
                },

                modifier = Modifier.fillMaxWidth()
            )

            Spacer(modifier = Modifier.height(10.dp))

            OutlinedTextField(
                value = rate,
                onValueChange = { rate = it },

                label = {
                    Text(
                        if (isKannada)
                            "ದಿನಸಿ ವೇತನ"
                        else
                            "Daily Rate"
                    )
                },
                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                modifier = Modifier.fillMaxWidth()
            )

            Spacer(modifier = Modifier.height(10.dp))

            OutlinedTextField(
                value = rating,
                onValueChange = { rating = it },

                label = {
                    Text(
                        if (isKannada)
                            "ರೇಟಿಂಗ್"
                        else
                            "Rating"
                    )
                },
                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Decimal),
                modifier = Modifier.fillMaxWidth()
            )

            Spacer(modifier = Modifier.height(10.dp))

            OutlinedTextField(
                value = experience,
                onValueChange = { experience = it },

                label = {
                    Text(
                        if (isKannada)
                            "ಅನುಭವ"
                        else
                            "Experience"
                    )
                },

                modifier = Modifier.fillMaxWidth()
            )

            Spacer(modifier = Modifier.height(10.dp))

            OutlinedTextField(
                value = imageUrl,
                onValueChange = { imageUrl = it },

                label = {
                    Text(
                        if (isKannada)
                            "ಫೋಟೋ URL"
                        else
                            "Photo URL"
                    )
                },

                modifier = Modifier.fillMaxWidth()
            )

            Spacer(modifier = Modifier.height(10.dp))

            Row(
                horizontalArrangement = Arrangement.SpaceBetween,
                modifier = Modifier.fillMaxWidth()
            ) {

                Text(
                    if (isKannada)
                        "ಲಭ್ಯವಿದೆ"
                    else
                        "Available"
                )

                Switch(
                    checked = available,
                    onCheckedChange = {
                        available = it
                    }
                )
            }

            Spacer(modifier = Modifier.height(20.dp))

            Button(
                onClick = {

                    if (name.isBlank() || phone.isBlank() || skill.isBlank()) {
                        Toast.makeText(
                            context,
                            if (isKannada) "ದಯವಿಟ್ಟು ಎಲ್ಲಾ ಕಡ್ಡಾಯ ಕ್ಷೇತ್ರಗಳನ್ನು ಭರ್ತಿ ಮಾಡಿ"
                            else "Please fill in all mandatory fields (Name, Phone, Skill)",
                            Toast.LENGTH_SHORT
                        ).show()
                        return@Button
                    }

                    val workerId =
                        database.child("workers").push().key!!

                    val worker = Worker(
                        workerId,
                        name,
                        phone,
                        skill,
                        area,
                        rate,
                        rating,
                        experience,
                        imageUrl,
                        available
                    )

                    database.child("workers")
                        .child(workerId)
                        .setValue(worker)
                        .addOnSuccessListener {

                            Toast.makeText(
                                context,

                                if (isKannada)
                                    "ಕಾರ್ಮಿಕರನ್ನು ಉಳಿಸಲಾಗಿದೆ"
                                else
                                    "Worker Saved Successfully",

                                Toast.LENGTH_SHORT
                            ).show()

                            name = ""
                            phone = ""
                            skill = ""
                            area = ""
                            rate = ""
                            rating = ""
                            experience = ""
                            imageUrl = ""
                            available = false
                        }
                },

                modifier = Modifier.fillMaxWidth()
            ) {

                Text(
                    if (isKannada)
                        "ಉಳಿಸಿ"
                    else
                        "Save Worker"
                )
            }
        }
    }
}

@Composable
fun UserWorkerListScreen(
    isKannada: Boolean
) {

    var searchText by remember {
        mutableStateOf("")
    }

    val database = FirebaseDatabase.getInstance().reference
    val context = LocalContext.current

    val workerList = remember {
        mutableStateListOf<Worker>()
    }

    LaunchedEffect(Unit) {

        database.child("workers")
            .addValueEventListener(object : ValueEventListener {

                override fun onDataChange(snapshot: DataSnapshot) {

                    workerList.clear()

                    for (workerSnapshot in snapshot.children) {

                        val worker =
                            workerSnapshot.getValue(Worker::class.java)

                        if (worker != null) {
                            workerList.add(worker)
                        }
                    }
                }

                override fun onCancelled(error: DatabaseError) {

                }
            })
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp)
    ) {

        Text(
            text =
                if (isKannada)
                    "ಲಭ್ಯವಿರುವ ಕಾರ್ಮಿಕರು"
                else
                    "Available Workers",

            style = MaterialTheme.typography.headlineSmall
        )

        Spacer(modifier = Modifier.height(16.dp))

        OutlinedTextField(
            value = searchText,
            onValueChange = {
                searchText = it
            },

            label = {
                Text(
                    if (isKannada)
                        "ಹೆಸರು / ಕೆಲಸ / ಪ್ರದೇಶ ಹುಡುಕಿ"
                    else
                        "Search Name / Skill / Area"
                )
            },

            modifier = Modifier.fillMaxWidth()
        )

        Spacer(modifier = Modifier.height(16.dp))

        LazyColumn {

            items(

                workerList.filter {

                    it.name.contains(searchText, true) ||
                            it.skill.contains(searchText, true) ||
                            it.area.contains(searchText, true)
                }

            ) { worker ->

                Card(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(vertical = 8.dp)
                ) {

                    Column(
                        modifier = Modifier.padding(12.dp)
                    ) {

                        AsyncImage(
                            model = worker.imageUrl,
                            contentDescription = "Worker Image",
                            modifier = Modifier
                                .fillMaxWidth()
                                .height(200.dp)
                        )

                        Spacer(modifier = Modifier.height(10.dp))

                        Text(
                            if (isKannada)
                                "ಹೆಸರು: ${worker.name}"
                            else
                                "Name: ${worker.name}"
                        )

                        Text(
                            if (isKannada)
                                "ಫೋನ್: ${worker.phone}"
                            else
                                "Phone: ${worker.phone}"
                        )

                        Text(
                            if (isKannada)
                                "ಕೆಲಸ: ${worker.skill}"
                            else
                                "Skill: ${worker.skill}"
                        )

                        Text(
                            if (isKannada)
                                "ಪ್ರದೇಶ: ${worker.area}"
                            else
                                "Area: ${worker.area}"
                        )

                        Text(
                            if (isKannada)
                                "ವೇತನ: ₹${worker.rate}"
                            else
                                "Rate: ₹${worker.rate}"
                        )

                        Text(
                            if (isKannada)
                                "ರೇಟಿಂಗ್: ${worker.rating}"
                            else
                                "Rating: ${worker.rating}"
                        )

                        Text(
                            if (isKannada)
                                "ಅನುಭವ: ${worker.experience}"
                            else
                                "Experience: ${worker.experience}"
                        )

                        Text(
                            text =
                                if (worker.available) {

                                    if (isKannada)
                                        "ಲಭ್ಯವಿದೆ ✅"
                                    else
                                        "Available ✅"

                                } else {

                                    if (isKannada)
                                        "ಲಭ್ಯವಿಲ್ಲ ❌"
                                    else
                                        "Not Available ❌"
                                }
                        )

                        Spacer(modifier = Modifier.height(10.dp))

                        Button(
                            onClick = {

                                val intent = Intent(
                                    Intent.ACTION_DIAL,
                                    Uri.parse("tel:${worker.phone}")
                                )

                                context.startActivity(intent)
                            },

                            modifier = Modifier.fillMaxWidth()
                        ) {

                            Text(
                                if (isKannada)
                                    "ಕರೆ ಮಾಡಿ"
                                else
                                    "Call Worker"
                            )
                        }
                    }
                }
            }
        }
    }
}