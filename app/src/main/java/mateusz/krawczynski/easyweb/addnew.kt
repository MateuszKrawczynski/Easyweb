package mateusz.krawczynski.easyweb

import android.content.Intent
import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.core.view.doOnLayout
import mateusz.krawczynski.easyweb.databinding.ActivityAddnewBinding
import java.io.File

class addnew : AppCompatActivity() {
    lateinit var binding: ActivityAddnewBinding
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityAddnewBinding.inflate(layoutInflater)
        setContentView(binding.root)
        fun configlayout(){
            binding.topbar.layoutParams.height = binding.main.height /10
            binding.topbar.requestLayout()

        }
        binding.main.doOnLayout {
            configlayout()
        }
        binding.goback.setOnClickListener(){
            val intent = Intent(applicationContext,MainActivity::class.java)
            startActivity(intent)
        }
        binding.submit.setOnClickListener(){
            var name = binding.name.getText().toString()
            var url = binding.url.getText().toString()
            if (name != "" && url != ""){
                if (url.startsWith("http://") or url.startsWith("https://")){
                    var i = 0
                    var newname = ""
                    var newurl = ""
                    name.forEach(){
                        if (name[i] == ';'){
                            newname+=":"
                        }
                        else if(name[i] == '|'){
                            newname+="/"
                        }
                        else{
                            newname+=name[i]
                        }

                        i++
                    }
                    i=0
                    url.forEach(){
                        if (url[i] == ';'){
                            newurl+=":"
                        }
                        else if(url[i] == '|'){
                            newurl+="|"
                        }
                        else{
                            newurl+=url[i]
                        }

                        i++


                    }
                    val already = File(applicationContext.filesDir,"data.data").readText()
                    File(applicationContext.filesDir,"data.data").writeText(already+newname+";"+newurl+"|")
                    val intent = Intent(applicationContext,MainActivity::class.java)
                    startActivity(intent)
                }
                else{
                    binding.backendtext.setText("Add https:// or http:// to your url")
                }

           }
            else{
                binding.backendtext.setText("Enter name and url of website that you want add")
            }
        }

        binding.delete.setOnClickListener(){
            val already = File(applicationContext.filesDir,"data.data").readText()
            val name_to_del = binding.name.getText().toString()
            if (name_to_del != ""){
                var list = already.split("|")
                var newlist = ""
                for (element in list){
                    if (element != ""){
                        val sub = element.split(";")
                        if (sub[0] != name_to_del){
                            newlist+=element+"|"
                        }
                    }
                }

                File(applicationContext.filesDir,"data.data").writeText(newlist)
                val intent = Intent(applicationContext,MainActivity::class.java)
                startActivity(intent)
            }
            else{
                binding.backendtext.setText("Enter name of website that you want to delete")
            }
            }
        }



    }
