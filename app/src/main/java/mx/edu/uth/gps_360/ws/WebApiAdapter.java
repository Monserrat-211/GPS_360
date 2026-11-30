package mx.edu.uth.gps_360.ws;

import retrofit2.Retrofit;
import retrofit2.converter.gson.GsonConverterFactory;

public class WebApiAdapter {

    private static WebApiService API_SERVICE;

    public static WebApiService getApiService() {

        String baseUrl =
                "https://davidromero.io/danielperez/ws_app/ws/";

        if (API_SERVICE == null) {

            Retrofit retrofit = new Retrofit.Builder().baseUrl(baseUrl).addConverterFactory(GsonConverterFactory.create()).build();

            API_SERVICE = retrofit.create(WebApiService.class);
        }

        return API_SERVICE;
    }
}