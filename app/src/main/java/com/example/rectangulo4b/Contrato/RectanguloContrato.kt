package com.example.rectangulo4b.Contrato

interface RectanguloContrato
{
    interface Modelo
    {
        fun CalcularArea(base: Float, altura: Float): Float
        fun CalcularPerimetro(base: Float, altura: Float): Float
        fun CalcularTipoRectangulo(base: Float, altura: Float): String
        fun ValidarRectangulo(base: Float, altura: Float): Boolean
    }
    interface Vista
    {
        fun showArea(area: Float)
        fun showTipoRectangulo(tipo: String)
        fun showPerimetro(perimetro: Float)
        fun showError(msg: String)
    }
    interface Presentador
    {
        fun CalcularArea(base: Float, altura: Float)
        fun CalcularPerimetro(base: Float, altura: Float)
        fun CalcularTipoRectangulo(base: Float, altura: Float)
        fun ValidarRectangulo(base: Float, altura: Float)
    }
}