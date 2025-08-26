package mateusz.krawczynski.easyweb

import android.content.Intent
import android.graphics.Color
import android.os.Bundle
import android.util.DisplayMetrics
import android.view.ViewGroup
import android.widget.Button
import android.widget.LinearLayout
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.graphics.drawable.toDrawable
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.core.view.doOnLayout
import androidx.core.view.updateLayoutParams
import mateusz.krawczynski.easyweb.databinding.ActivityMainBinding
import java.io.File

class MainActivity : AppCompatActivity() {
    lateinit var binding: ActivityMainBinding
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)
        val MASTER_HEIGHT = DisplayMetrics().heightPixels
        if (!File(applicationContext.filesDir,"data.data").exists()){
            File(applicationContext.filesDir,"data.data").writeText("")
        }

        fun configlayout(){
            binding.topbar.layoutParams.height = binding.main.height /10
            binding.topbar.requestLayout()
            val file = File(applicationContext.filesDir,"data.data").readText()
            val list = file.split("|")
            for (element in list){
                if  (element != ""){
                    val name = element.split(";")[0]
                    var url = element.split(";")[1]

                    val myButton = Button(this)
                    myButton.layoutParams = LinearLayout.LayoutParams(LinearLayout.LayoutParams.MATCH_PARENT, LinearLayout.LayoutParams.WRAP_CONTENT)
                    myButton.setBackgroundColor(Color.parseColor("#00006D"))
                    myButton.setTextColor(Color.WHITE)
                    myButton.setText(name)
                    myButton.updateLayoutParams<ViewGroup.MarginLayoutParams> {
                        setMargins(0, 25, 0, 0)
                    }
                    myButton.setOnClickListener(){
                        val intent = Intent(applicationContext,webac::class.java)
                        intent.putExtra("url",url)
                        startActivity(intent)
                    }
                    binding.scrolllayout.addView(myButton)


                }
            }

        }
        binding.main.doOnLayout {
            configlayout()
        }
        binding.setup.setOnClickListener(){
            val intent = Intent(applicationContext,addnew::class.java)
            startActivity(intent)
        }


    }
}