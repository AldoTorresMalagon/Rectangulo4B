package com.example.rectangulo4b.Presentador

import com.example.rectangulo4b.Contrato.RectanguloContrato
import com.example.rectangulo4b.Modelo.RectanguloModelo

class RectanguloPresentador(private var Vista: RectanguloContrato.Vista): RectanguloContrato.Presentador
{
    private var modelo: RectanguloContrato.Modelo= RectanguloModelo()

    override fun CalcularArea(base: Float, altura: Float)
    {
        if (modelo.ValidarRectangulo(base, altura))
        {
            val area = modelo.CalcularArea(base, altura)
            Vista.showArea(area)
        }
        else
        {
            Vista.showError(msg="Datos no validos")
        }
    }
    override fun CalcularPerimetro(base: Float, altura: Float)
    {
        if (modelo.ValidarRectangulo(base, altura))
        {
            val perimetro = modelo.CalcularPerimetro(base, altura)
            Vista.showPerimetro(perimetro)
        }
        else
        {
            Vista.showError(msg="Datos no validos")
        }
    }
    override fun CalcularTipoRectangulo(base: Float, altura: Float)
    {
        val tipo = modelo.CalcularTipoRectangulo(base, altura)
        if (tipo == "No válido")
        {
            Vista.showError(msg="Datos no validos")
        }
        else
        {
            Vista.showTipoRectangulo(tipo)
        }
    }
    override fun ValidarRectangulo(base: Float, altura: Float)
    {
        if (!modelo.ValidarRectangulo(base, altura))
        {
            Vista.showError(msg="Datos no validos")
        }
    }
}