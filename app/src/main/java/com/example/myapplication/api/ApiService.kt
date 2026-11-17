package com.example.myapplication.api

import com.example.severlapp_cenamad.models.Investigador
import com.example.severlapp_cenamad.models.LineaInvestigacion
import com.example.severlapp_cenamad.models.Proyecto
import com.example.severlapp_cenamad.models.Publicacion
import retrofit2.http.GET

interface ApiService {
    @GET("lineas")
    suspend fun getLineas(): List<LineaInvestigacion>

    @GET("investigadores")
    suspend fun getInvestigadores(): List<Investigador>

    @GET("proyectos")
    suspend fun getProyectos(): List<Proyecto>

    @GET("publicaciones")
    suspend fun getPublicaciones(): List<Publicacion>
}
