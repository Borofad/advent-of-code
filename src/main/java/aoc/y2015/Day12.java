package aoc.y2015;

import aoc.util.Input;

import java.util.List;
import java.util.regex.Pattern;

public class Day12 {
    public static void main(String[] args) {
        List<String> input = Input.lines(2015, 12);

        System.out.println(sumJson(input.get(0), false));
        System.out.println(sumJson(input.get(0), true));
    }

    private static int sumJson(String input, boolean ignoreRed) {
        return new JsonSumParser(input, ignoreRed).parseValue();
    }

    private static class JsonSumParser {
        private final String input;
        private final boolean ignoreRed;
        private int pos = 0;

        JsonSumParser(String input, boolean ignoreRed) {
            this.input = input;
            this.ignoreRed = ignoreRed;
        }

        int parseValue() {
            skipWhitespace();
            return switch (input.charAt(pos)) {
                case '{' -> parseObject();
                case '[' -> parseArray();
                case '"' -> {
                    parseString();
                    yield 0;
                }
                default -> parseNumber();
            };
        }

        private int parseObject() {
            pos++;
            skipWhitespace();
            if (input.charAt(pos) == '}') {
                pos++;
                return 0;
            }

            int sum = 0;
            boolean hasRed = false;

            while (true) {
                skipWhitespace();
                parseString();
                skipWhitespace();
                pos++;
                skipWhitespace();

                if (input.charAt(pos) == '"') {
                    if ("red".equals(parseString())) {
                        hasRed = true;
                    }
                } else {
                    sum += parseValue();
                }

                skipWhitespace();
                if (input.charAt(pos++) == '}') {
                    break;
                }
            }

            return (ignoreRed && hasRed) ? 0 : sum;
        }

        private int parseArray() {
            pos++;
            skipWhitespace();
            if (input.charAt(pos) == ']') {
                pos++;
                return 0;
            }

            int sum = 0;
            do {
                sum += parseValue();
                skipWhitespace();
            } while (input.charAt(pos++) != ']');

            return sum;
        }

        private String parseString() {
            pos++;
            int start = pos;
            while (input.charAt(pos) != '"') {
                pos++;
            }

            String str = input.substring(start, pos);
            pos++;

            return str;
        }

        private int parseNumber() {
            int start = pos;
            if (input.charAt(pos) == '-') {
                pos++;
            }
            while (pos < input.length() && Character.isDigit(input.charAt(pos))) {
                pos++;
            }
            return Integer.parseInt(input.substring(start, pos));
        }

        private void skipWhitespace() {
            while (pos < input.length() && Character.isWhitespace(input.charAt(pos))) {
                pos++;
            }
        }
    }
}
