package com.example.rectangulo4b.Vista

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.example.rectangulo4b.Contrato.RectanguloContrato
import com.example.rectangulo4b.Presentador.RectanguloPresentador
import com.example.rectangulo4b.R

class MainActivity : AppCompatActivity() , RectanguloContrato.Vista{
    //declaramos a txtRes para poder usarlo
    private lateinit var txtRes: TextView

    //declaramos al presentador que vamos a ocupar en la vista
    private lateinit var presentador: RectanguloContrato.Presentador

    fun setpresentador(presentador: RectanguloContrato.Presentador)
    {
        this.presentador=presentador
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)

        //inicializar los componentes que vamos a utilizar
        // val= constante, var= variable
        val txtl1=findViewById<EditText>(R.id.edt11)
        val txtl2=findViewById<EditText>(R.id.edt22)
        val btnarea=findViewById<Button>(R.id.btnArea)
        val btnperimetro=findViewById<Button>(R.id.btnPerimetro)
        val btntipo=findViewById<Button>(R.id.btnTipo)
        txtRes = findViewById(R.id.txvRes)

        //inicialiamos el presentador
        presentador= RectanguloPresentador(Vista = this)

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        btnperimetro.setOnClickListener{
            val l1= txtl1.text.toString().toFloat();
            val l2= txtl2.text.toString().toFloat();

            presentador.CalcularPerimetro(l1,l2)

        }

        btnarea.setOnClickListener {
            val l1= txtl1.text.toString().toFloat();
            val l2= txtl2.text.toString().toFloat();

            presentador.CalcularArea(l1,l2)

        }

        btntipo.setOnClickListener {
            val l1= txtl1.text.toString().toFloat();
            val l2= txtl2.text.toString().toFloat();

            presentador.CalcularTipoRectangulo(l1,l2)

        }
    }

    override fun showArea(area: Float) {
        txtRes.text="El area es: ${area}"
    }

    override fun showTipoRectangulo(tipo: String) {
        txtRes.text="El rectangulo es: ${tipo}"
    }

    override fun showPerimetro(perimetro: Float) {
        txtRes.text="El perimetro es: ${perimetro}"
    }

    override fun showError(msg: String) {
        txtRes.text=msg
    }
}