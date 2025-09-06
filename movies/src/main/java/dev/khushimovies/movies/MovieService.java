package dev.khushimovies.movies;

import org.bson.types.ObjectId;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class MovieService {

    //toInstantiate
    @Autowired
    private MovieRepositary movieRepositary;

    public List<Movie> allMovies(){
        return movieRepositary.findAll();
        
    }

    public Optional <Movie> singleMovie(String imdbId){
        return movieRepositary.findMovieByImdbId(imdbId);
    }
}
