package com.automation.utils;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.Base64;

import org.apache.batik.transcoder.TranscoderException;
import org.apache.batik.transcoder.TranscoderInput;
import org.apache.batik.transcoder.TranscoderOutput;
import org.apache.batik.transcoder.image.PNGTranscoder;

import com.aspose.ocr.AsposeOCR;
import com.aspose.ocr.AsposeOCRException;
import com.aspose.ocr.CharactersAllowedType;
import com.aspose.ocr.InputType;
import com.aspose.ocr.Language;
import com.aspose.ocr.OcrInput;
import com.aspose.ocr.RecognitionResult;
import com.aspose.ocr.RecognitionSettings;

public class CaptchaReader {
	/**
	 * This function will retrieve text from PNG file
	 * 
	 * @param base64Svg
	 * @return Captcha Text
	 * @throws TranscoderException
	 * @throws IOException
	 * @throws AsposeOCRException
	 */
	public static String getImageText(String base64Svg) throws TranscoderException, IOException, AsposeOCRException {
		String file = convertBase64SVGTextToPNG(base64Svg);

		AsposeOCR api = new AsposeOCR();
		OcrInput source = new OcrInput(InputType.SingleImage);
		source.add(file);
		source.clearFilters();
		RecognitionSettings recognitionSetting = new RecognitionSettings();
		recognitionSetting.setLanguage(Language.Eng);
		recognitionSetting.setAllowedCharacters(CharactersAllowedType.ALL);

		ArrayList<RecognitionResult> results = api.Recognize(source, recognitionSetting);

		deleteFile(base64Svg);
		deleteFile(file);

		System.out.println("Prior:::" + results.get(0).recognitionText);

		String captchaText = results.get(0).recognitionText.replace(" ", "").replace("(", "").trim();

		captchaText = captchaText.replaceAll("[^a-zA-Z0-9]", "");
		System.out.println("After:::" + captchaText);

		return captchaText;
	}

	/**
	 * This function will convert SVG file to PNG
	 * 
	 * @param svgPath
	 * @param pngPath
	 */
	public static void convertSvgToPng(String svgPath, String pngPath) {
		// Create a PNGTranscoder object
		PNGTranscoder transcoder = new PNGTranscoder();
		float width = 900; // desired width
		float height = 900; // desired height
		transcoder.addTranscodingHint(PNGTranscoder.KEY_WIDTH, width);
		transcoder.addTranscodingHint(PNGTranscoder.KEY_HEIGHT, height);
		// Set input (SVG)
		try {
			FileInputStream svgFile = new FileInputStream(svgPath);
			FileOutputStream pngFile = new FileOutputStream(pngPath);
			TranscoderInput input = new TranscoderInput(svgFile);
			// Set output (PNG)
			TranscoderOutput output = new TranscoderOutput(pngFile);
			// Perform the conversion
			transcoder.transcode(input, output);
		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	public static void deleteFile(String fileName) {
		try {
			File file = new File(fileName);
			file.delete();
		} catch (Exception ex) {
			System.err.println(ex.getLocalizedMessage());
		}
	}

	/**
	 * This function will convert SVG text to PNG file
	 * 
	 * @param base64Svg
	 * @return PNG file name
	 * @throws TranscoderException
	 * @throws IOException
	 */
	public static String convertBase64SVGTextToPNG(String base64Svg) throws TranscoderException, IOException {

		String base64Content = base64Svg.split(",")[1];
		base64Content = base64Content.replaceAll("stroke=\"?[^\"]*\"?\\s*", "");

		System.out.println(base64Content);

		byte[] decodedBytes = Base64.getDecoder().decode(base64Content);

		String result = new String(decodedBytes, StandardCharsets.UTF_8);
		String modifiedSvgContent = result.replaceAll("stroke=\"?[^\"]*\"?\\s*", "");

		String filePath = CommonUiFunctions.getInputString(10);

		Files.write(Paths.get(filePath + ".svg"), modifiedSvgContent.getBytes());

		// Step 2: Remove stroke-related strings

		convertSvgToPng(filePath + ".svg", filePath + ".png");
		System.out.println("SVG converted to PNG successfully!");

		return filePath + ".png";

	}
}