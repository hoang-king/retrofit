package com.example.myapplication

import com.example.myapplication.model.PostResponseItem
import retrofit2.Response
import retrofit2.http.Body
import retrofit2.http.DELETE
import retrofit2.http.GET
import retrofit2.http.PATCH
import retrofit2.http.POST
import retrofit2.http.PUT
import retrofit2.http.Path
import retrofit2.http.Query
import retrofit2.http.QueryMap

interface ApiService {
    @GET("posts")
    suspend fun getPosts(): List<PostResponseItem>

    @POST("posts")
    suspend fun post(@Body post: PostResponseItem): PostResponseItem

    @PUT("posts/{userId}")
    suspend fun put(@Body post: PostResponseItem,
                    @Path("userId") userId: Int): PostResponseItem

    @PATCH("posts/{userId}")
    suspend fun patch(@Body post: Map<String, String>,
                      @Path("userId") userId: Int
    ): PostResponseItem

    @DELETE("posts/{id}")
    suspend fun delete(
        @Path("id") id: Int
    ): Response<Void>

    @GET("comments")
    suspend fun getComments(
        @QueryMap map: Map<String, String>
//        @Query("postId") id: Int,
    ): List<Comment>



}