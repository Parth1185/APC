package com.Project.backend.Controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.*;

@RestController
@RequestMapping("/api/train")
public class TrainController {

    @GetMapping("/getTrainOn")
    public ResponseEntity<Map<String, Object>> getTrains(
            @RequestParam String from,
            @RequestParam String to,
            @RequestParam String date) {

        Map<String, Object> response = new HashMap<>();
        List<Map<String, Object>> trainsList = new ArrayList<>();

        List<Map<String, String>> staticTrains = Arrays.asList(
                Map.of("train_no", "12951", "train_name", "Rajdhani Express"),
                Map.of("train_no", "12001", "train_name", "Shatabdi Express"),
                Map.of("train_no", "12909", "train_name", "Garib Rath Express"),
                Map.of("train_no", "22439", "train_name", "Vande Bharat Express"),
                Map.of("train_no", "12459", "train_name", "Intercity Express"),
                Map.of("train_no", "12497", "train_name", "Shane Punjab Express"),
                Map.of("train_no", "12055", "train_name", "Jan Shatabdi Express"),
                Map.of("train_no", "12931", "train_name", "Double Decker Express"),
                Map.of("train_no", "12715", "train_name", "Sachkhand Express"),
                Map.of("train_no", "12925", "train_name", "Paschim Express"),
                Map.of("train_no", "12267", "train_name", "Duronto Express"),
                Map.of("train_no", "12952", "train_name", "Tejas Express"),
                Map.of("train_no", "12627", "train_name", "Karnataka Express"),
                Map.of("train_no", "12621", "train_name", "Tamil Nadu Express"),
                Map.of("train_no", "12647", "train_name", "Shaheed Express")
        );

        Random random = new Random();

        Collections.shuffle(staticTrains, random);
        int randomCount = 6 + random.nextInt(2); // 6 or 7 trains
        List<Map<String, String>> selectedTrains = staticTrains.subList(0, randomCount);

        for (Map<String, String> train : selectedTrains) {
            Map<String, Object> trainMap = new HashMap<>();
            trainMap.put("train_no", train.get("train_no"));
            trainMap.put("train_name", train.get("train_name"));
            trainMap.put("source_stn_code", from);
            trainMap.put("dstn_stn_code", to);

            int hour = 5 + random.nextInt(19);
            int minute = random.nextInt(60);
            String departureTime = String.format("%02d:%02d", hour, minute);
            trainMap.put("from_time", departureTime);

            List<String> allClasses = Arrays.asList("SL", "3A", "2A", "1A", "CC", "EC");
            Collections.shuffle(allClasses, random);
            trainMap.put("classes", allClasses.subList(0, 3 + random.nextInt(3))); // 3–5 classes

            trainsList.add(trainMap);
        }

        response.put("success", true);
        response.put("time_stamp", System.currentTimeMillis());
        response.put("data", trainsList);

        return ResponseEntity.ok(response);
    }

}
