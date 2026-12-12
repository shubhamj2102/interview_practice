package interview;

import java.sql.SQLOutput;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
import java.util.concurrent.*;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public class Main {
    public static void main(String[] args) {

        String str="hello world";
        // olleh dlrow

    var res=    Arrays.stream(str.split(" ")).map(word->new StringBuilder(word).reverse().toString()).collect(Collectors.joining(" "));

        System.out.println(res);
    }
}
