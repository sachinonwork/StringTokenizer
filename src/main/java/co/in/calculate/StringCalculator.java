package co.in.calculate;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.util.StringTokenizer;
import java.util.regex.Pattern;


public class StringCalculator {
    private static final Logger LOG = LoggerFactory.getLogger(StringCalculator.class);

    public static void main(String[] args) throws InvalidNumberException {
        LOG.info("Please enter numbers to sum up:");
        String inputData = String.valueOf(new BufferedReader(new InputStreamReader(System.in)));
        int result = new StringCalculator().add(inputData);
        LOG.info("Output total:{}", result);
    }

    public int add(String dataToUse) throws InvalidNumberException {
        StringTokenizer tokenizedValues = new StringTokenizer(dataToUse, ",");
        int sumOfAll = 0;
        while (tokenizedValues.hasMoreElements()) {
            String value = tokenizedValues.nextToken().replaceAll("[;%$#@^&*]", "");
            value = value.replaceAll("[\n]", "").replaceAll("[ ]", "");
            int numberToAdd = Integer.parseInt(value);
            if(numberToAdd < 0) {
                throw new InvalidNumberException("negative numbers not allowed " + numberToAdd);
            }
            sumOfAll += numberToAdd;
        }
        return sumOfAll;
    }
}