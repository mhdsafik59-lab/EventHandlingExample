package id.ac.polbeng.depandienda.eventhandlingexample

import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.view.View
import android.widget.Toast
import id.ac.polbeng.depandienda.eventhandlingexample.databinding.ActivityMainBinding

class MainActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMainBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        // Klik biasa
        binding.btnDisplayMessage.setOnClickListener(object : View.OnClickListener {
            override fun onClick(v: View?) {
                Toast.makeText(applicationContext, "Hello World", Toast.LENGTH_LONG).show()
            }
        })

        // Klik lama / long click
        binding.btnDisplayMessage.setOnLongClickListener {
            Toast.makeText(applicationContext, "Long Click Detected", Toast.LENGTH_SHORT).show()
            true  // true artinya event sudah dikonsumsi
        }
    }
}
