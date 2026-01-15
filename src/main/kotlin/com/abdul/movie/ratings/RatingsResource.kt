package com.abdul.movie.ratings

import org.springframework.aot.hint.TypeReference.listOf
import org.springframework.web.bind.annotation.GetMapping
import org.springframework.web.bind.annotation.PathVariable
import org.springframework.web.bind.annotation.RequestMapping
import org.springframework.web.bind.annotation.RestController

@RestController
@RequestMapping("/ratingsdata")
class RatingsResource {
    @RequestMapping("/{movieId}")
    fun getRating(@PathVariable("movieId") movieId: String?): Rating {
        return Rating("movieid1", 111)
    }



}