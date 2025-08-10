package com.mongs.kenyajug;

import org.springframework.ai.azure.openai.AzureOpenAiImageModel;
import org.springframework.ai.azure.openai.AzureOpenAiImageOptions;
import org.springframework.ai.image.ImageOptions;
import org.springframework.ai.image.ImagePrompt;
import org.springframework.ai.image.ImageResponse;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class ImageController {

    private final AzureOpenAiImageModel model;

    public ImageController(AzureOpenAiImageModel model) {
        this.model = model;
    }

    @GetMapping("/image/string")
    public String generateImage(@RequestParam String message){
        return model.call(new ImagePrompt(message))
                .getResult().getOutput().getUrl();
    }

    @GetMapping("/image/res")
    public ImageResponse imageResponse(@RequestParam String message){
        ImagePrompt prompt = new ImagePrompt(message);
        return model.call(prompt);
    }
}
