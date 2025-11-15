package com.java.springboot.assessment_test.api_challenges;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.net.*;

public class Challenge2 {
    public static void main (String[] args) {
        System.setProperty("http.agent", "Chrome");
        try{
            URI uri = new URI("https://coderbyte.com/api/challenges/json/all-posts");
            URL url = uri.toURL();
            try{
                URLConnection connection = url.openConnection();
                InputStream inputStream = connection.getInputStream();

                BufferedReader reader = new BufferedReader(new InputStreamReader(inputStream));
                String line;
                int numberOfPosts = 0;
                while((line = reader.readLine()) != null){
                    numberOfPosts = fetchAndCountPosts(line);
                }
                System.out.println("Number of posts: " + numberOfPosts);
            }catch(IOException ioEx){
                System.out.println(ioEx);
            }
        }catch(MalformedURLException malEx){
            System.out.println(malEx);
        }catch(URISyntaxException e){
            System.out.println(e.getMessage());
        }

    }

    private static int fetchAndCountPosts(String line){
        int count = 0;
        String[] pairs = line.split(",");
        for(String pair:pairs){
            String[] keyValueArray = pair.split(":", 2);
            if(keyValueArray[0].replace("\"","").equals("id")){
                count++;
            }
        }
        return count;
    }
}
