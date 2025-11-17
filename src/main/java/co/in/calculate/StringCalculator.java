package co.in.calculate;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.io.BufferedInputStream;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.StringTokenizer;


public class StringCalculator {
    private static final Logger LOG = LoggerFactory.getLogger(StringCalculator.class);

    public static void main(String[] args) throws InvalidNumberException, IOException {
        LOG.info("Please enter numbers to sum up:");
        String inputData = new BufferedReader(new InputStreamReader(System.in)).readLine();
        int result = new StringCalculator().add(inputData);
        LOG.info("Output total:{}", result);
        System.out.println("Result:" + result);
    }

    public int add(String dataToUse) throws InvalidNumberException {
        StringTokenizer tokenizedValues = new StringTokenizer(dataToUse, ",");
        int sumOfAll = 0;
        while (tokenizedValues.hasMoreElements()) {
            String value = tokenizedValues.nextToken().replaceAll("[;%$#@^&*]", "");
            value = value.replaceAll("[\n][a-z][A-Z]", "").replaceAll("[/]", "")
                    .replaceAll("[\\\\]", "").replaceAll("[a-z]", "");
            int numberToAdd = Integer.parseInt(value);
            if (numberToAdd < 0) {
                throw new InvalidNumberException("negative numbers not allowed " + numberToAdd);
            }
            sumOfAll += numberToAdd;
        }
        return sumOfAll;
    }
}