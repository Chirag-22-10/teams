package com.sujanix.teams.screens
import kotlinx.coroutines.tasks.await

import android.Manifest
import android.app.Activity
import android.content.pm.PackageManager
import android.graphics.Bitmap
import android.graphics.BitmapFactory
import android.graphics.Canvas
import android.graphics.ColorMatrix
import android.graphics.ColorMatrixColorFilter
import android.graphics.Paint
import android.view.ViewGroup
import android.widget.Space
import android.widget.Toast
import androidx.activity.compose.BackHandler
import androidx.camera.core.CameraSelector
import androidx.camera.core.ImageCapture
import androidx.camera.core.ImageCaptureException
import androidx.camera.core.Preview
import androidx.camera.lifecycle.ProcessCameraProvider
import androidx.camera.view.PreviewView
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.wrapContentSize
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.colorResource
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.viewinterop.AndroidView
import androidx.core.app.ActivityCompat
import androidx.core.content.ContextCompat
import androidx.lifecycle.compose.LocalLifecycleOwner
import androidx.navigation.NavController
import com.google.mlkit.vision.common.InputImage
import com.google.mlkit.vision.face.FaceDetection
import com.google.mlkit.vision.face.FaceDetectorOptions
import com.sujanix.teams.R
import com.sujanix.teams.db.DaoDb
import com.sujanix.teams.db.DataBase
import com.sujanix.teams.db.EmployeeData
import org.intellij.lang.annotations.JdkConstants.HorizontalAlignment
import java.io.File
import kotlinx.coroutines.launch
import kotlin.math.abs

val detector = FaceDetection.getClient(
    FaceDetectorOptions.Builder()
        .setPerformanceMode(FaceDetectorOptions.PERFORMANCE_MODE_ACCURATE)
        .setLandmarkMode(FaceDetectorOptions.LANDMARK_MODE_ALL)
        .setClassificationMode(FaceDetectorOptions.CLASSIFICATION_MODE_ALL)
        .build()
)

suspend fun detectFace(bitmap: Bitmap): Bitmap? {
    val image = InputImage.fromBitmap(bitmap, 0)



    val faces = detector.process(image).await()

    return if (faces.isNotEmpty()) {
        val face = faces[0].boundingBox
        try {
            Bitmap.createBitmap(
                bitmap,
                face.left.coerceAtLeast(0),
                face.top.coerceAtLeast(0),
                face.width().coerceAtMost(bitmap.width - face.left),
                face.height().coerceAtMost(bitmap.height - face.top)
            )
        } catch (e: Exception) {
            null
        }
    } else null
}



fun areBitmapsVisuallySimilar(b1: Bitmap, b2: Bitmap): Boolean {
    val resized1 = Bitmap.createScaledBitmap(b1, 100, 100, false).toGrayscale()
    val resized2 = Bitmap.createScaledBitmap(b2, 100, 100, false).toGrayscale()

    var mse = 0L
    for (x in 0 until 100) {
        for (y in 0 until 100) {
            val pixel1 = resized1.getPixel(x, y) and 0xFF
            val pixel2 = resized2.getPixel(x, y) and 0xFF
            val diff = pixel1 - pixel2
            mse += (diff * diff)
        }
    }

    val error = mse / (100 * 100).toFloat()


    return error < 1000
}

fun Bitmap.toGrayscale(): Bitmap {
    val grayscaleBitmap = Bitmap.createBitmap(width, height, Bitmap.Config.ARGB_8888)
    val canvas = Canvas(grayscaleBitmap)
    val paint = Paint()
    val matrix = ColorMatrix()
    matrix.setSaturation(0f)
    paint.colorFilter = ColorMatrixColorFilter(matrix)
    canvas.drawBitmap(this, 0f, 0f, paint)
    return grayscaleBitmap
}



@Composable
fun CameraScreen(navController: NavController) {
    var photoPath by remember { mutableStateOf<String?>(null) }
    var capturedBitmap by remember { mutableStateOf<Bitmap?>(null) }

    val onPhotoCaptured: (String) -> Unit = { path ->
        photoPath = path
        capturedBitmap = BitmapFactory.decodeFile(path)
    }
    Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
        PreviewCamera(onPhotoCaptured)
        FaceMask(navController, photoPath, capturedBitmap)
    }

}

@Composable
fun PreviewCamera(onPhotoCaptured: (String) -> Unit) {
    var previousPhotoPath by remember { mutableStateOf<String?>(null) }
    val context = LocalContext.current
    val lifecycleOwner = LocalLifecycleOwner.current
    val imageCapture = remember { ImageCapture.Builder().build() }

    val hasPermission by remember {
        mutableStateOf(
            ContextCompat.checkSelfPermission(
                context,
                Manifest.permission.CAMERA
            ) == PackageManager.PERMISSION_GRANTED
        )
    }

    LaunchedEffect(Unit) {
        if (!hasPermission) {
            ActivityCompat.requestPermissions(
                context as Activity,
                arrayOf(Manifest.permission.CAMERA),
                100
            )
        }
    }

    if (hasPermission) {
        AndroidView(
            factory = { ctx ->
                val previewView = PreviewView(ctx).apply {
                    layoutParams = ViewGroup.LayoutParams(
                        ViewGroup.LayoutParams.MATCH_PARENT,
                        ViewGroup.LayoutParams.MATCH_PARENT
                    )
                    scaleType = PreviewView.ScaleType.FILL_CENTER
                }

                val cameraProviderFuture = ProcessCameraProvider.getInstance(ctx)

                cameraProviderFuture.addListener({
                    val cameraProvider = cameraProviderFuture.get()

                    val preview = Preview.Builder().build().also {
                        it.setSurfaceProvider(previewView.surfaceProvider)
                    }

                    val cameraSelector = CameraSelector.DEFAULT_FRONT_CAMERA

                    try {
                        cameraProvider.unbindAll()
                        cameraProvider.bindToLifecycle(
                            lifecycleOwner, cameraSelector, preview, imageCapture
                        )
                    } catch (e: Exception) {
                        e.printStackTrace()
                    }
                }, ContextCompat.getMainExecutor(ctx))

                previewView
            },
            modifier = Modifier.fillMaxSize()
        )
        Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.BottomCenter) {
            Button(
                onClick = {
                    Toast.makeText(context, "Wait for 5 sec", Toast.LENGTH_SHORT).show()
                    previousPhotoPath?.let {
                        val oldFile = File(it)
                        if (oldFile.exists()) {
                            oldFile.delete()
                        }
                    }
                    val photoFile = File(
                        context.getExternalFilesDir(null),
                        "photo_${System.currentTimeMillis()}.jpg"
                    )
                    val outputOptions = ImageCapture.OutputFileOptions.Builder(photoFile).build()

                    imageCapture.takePicture(
                        outputOptions,
                        ContextCompat.getMainExecutor(context),
                        object : ImageCapture.OnImageSavedCallback {
                            override fun onImageSaved(output: ImageCapture.OutputFileResults) {
                                onPhotoCaptured(photoFile.absolutePath)
                                Toast.makeText(context, "Image Saved !!", Toast.LENGTH_SHORT).show()

                            }

                            override fun onError(exception: ImageCaptureException) {
                                exception.printStackTrace()
                            }
                        }
                    )
                },
                modifier = Modifier
                    .padding(16.dp)
                    .navigationBarsPadding()
                    .background(Color.White, shape = RoundedCornerShape(8.dp))
            ) {
                Text("Capture", color = Color.Black)
            }
        }
    } else {
        Text(
            "Camera permission not granted",
            modifier = Modifier
                .fillMaxSize()
                .wrapContentSize()
        )
    }
}

@Composable
fun FaceMask(
    navController: NavController,
    photoPath: String?,
    capturedBit: Bitmap?
) {
    val context = LocalContext.current
    val db = remember { DataBase.getDatabase(context) }
    val scope = rememberCoroutineScope()
    var imageData by remember { mutableStateOf<String?>(null) }


    BackHandler {
        navController.popBackStack()
    }

    Column {
        Image(
            painter = painterResource(R.drawable.face_mark),
            contentDescription = "Face Mask",
            modifier = Modifier
                .width(595.dp)
                .height(428.dp)
        )
        Spacer(modifier = Modifier.height(45.dp))
        Text(
            text = "Align Your Face for Clock-In",
            modifier = Modifier.fillMaxWidth(),
            textAlign = TextAlign.Center,
            color = Color.White,
            fontSize = 16.sp
        )
        Spacer(modifier = Modifier.height(45.dp))
        Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.Center) {
            OutlinedButton(
                onClick = {
                    scope.launch {
                        val result = db.employeeDao().getImage("chirag@sujanix.com")
                        imageData = result?.photoPath

                        val dbBitmap = BitmapFactory.decodeFile(imageData)
                        val clickedBitmap = capturedBit

                        val face1 = detectFace(dbBitmap)
                        val face2 = clickedBitmap?.let { detectFace(it) }

                        if (face1 != null && face2 != null) {
                            Toast.makeText(context, "Face Authentication started", Toast.LENGTH_SHORT).show()
                            val matched = areBitmapsVisuallySimilar(face1, face2)
                            if (matched) {
                                Toast.makeText(context, "Face Authenticated!", Toast.LENGTH_SHORT).show()
                            } else {
                                Toast.makeText(context, "Face Mismatch", Toast.LENGTH_SHORT).show()
                            }
                        } else {
                            Toast.makeText(context, "Face not detected in one of the images", Toast.LENGTH_SHORT).show()
                        }

                    }
                },
                modifier = Modifier.width(130.dp),
                border = BorderStroke(1.dp, Color.White),
                shape = RoundedCornerShape(6.dp)
            ) {
                Text(text = "Get", color = Color.White)
            }

            Spacer(modifier = Modifier.width(28.dp))

            Button(
                onClick = {
                    Toast.makeText(context, "click working!", Toast.LENGTH_SHORT).show()
                    if (photoPath != null) {
                        val startNumber = 200
                        val empNumber = startNumber + 1
                        scope.launch {
                            val empData = EmployeeData(
                                empId = "EMP$empNumber",
                                password = "Chirag@123",
                                email = "chirag@sujanix.com",
                                photoPath = photoPath
                            )
                            db.employeeDao().insertEmployee(empData)
                            Toast.makeText(context, "Saved Successfully!", Toast.LENGTH_SHORT).show()
                        }
                    }
                },
                modifier = Modifier.width(130.dp).navigationBarsPadding(),
                shape = RoundedCornerShape(6.dp),
                colors = ButtonDefaults.buttonColors(colorResource(R.color.colorMain))
            )
            {
                Text(text = "Register", color = Color.White)
            }


        }
    }
}



