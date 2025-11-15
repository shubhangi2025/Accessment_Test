package com.java.springboot.assessment_test.api_challenges;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.net.*;
import java.util.ArrayList;

public class Challenge1 {
    public static void main (String[] args) {
        System.setProperty("http.agent", "Chrome");
        try {
            URI uri = new URI("https://coderbyte.com/api/challenges/json/age-counting");
            URL url = uri.toURL();
            try {
                URLConnection connection = url.openConnection();
                InputStream inputStream = connection.getInputStream();

                BufferedReader reader = new BufferedReader(new InputStreamReader(inputStream));
                ArrayList<Integer> ageList = new ArrayList<Integer>();
                String line;
                long count = 0;
                while ((line = reader.readLine()) != null) {
                    // Split by commas first
                    ArrayList<Integer> ages = extractAgeListFromLine(line);
                    count = getCountOfValuesMoreThann50(ages);
                }
                System.out.println(count);
            } catch (IOException ioEx) {
                System.out.println(ioEx);
            }
        } catch (MalformedURLException malEx) {
            System.out.println(malEx);
        } catch (URISyntaxException e) {
            System.out.println(e.getMessage());
        }
    }

    private static long getCountOfValuesMoreThann50(ArrayList<Integer> ageList) {
        return ageList.stream().filter(n -> n >= 50).count();
    }

    private static ArrayList<Integer> extractAgeListFromLine(String line) {
        ArrayList<Integer> ageList = new ArrayList<Integer>();
        String[] pairs = line.split(",");
        for (String pair:pairs ){
            // Split each "key=value" pair
            String[] keyValue = pair.split("=", 2); // limit = 2 → value can contain '='
            if (keyValue.length == 2) {
                if(keyValue[0].trim().equalsIgnoreCase("age")){
                    ageList.add(getNumericValue(keyValue[1]));
                }
            }
        }
        return ageList;
    }

    private static int getNumericValue(String value){
        return Integer.valueOf(value.trim()
                .replaceAll("[^a-zA-Z0-9]", ""));
    }
}
