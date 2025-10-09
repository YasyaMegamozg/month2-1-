package exception;

public class MainApp {
    public static void main(String[] args) {
        String[][] correctArray = {
                {"1", "2", "3", "4"},
                {"5", "6", "7", "8"},
                {"9", "10", "11", "12"},
                {"13", "14", "15", "16"}
        };

        String[][] badDataArray = {
                {"1", "2", "3", "4"},
                {"5", "A", "7", "8"},
                {"9", "10", "11", "12"},
                {"13", "14", "34", "16"}
        };

        String[][] wrongSizeArray = {
                {"1", "2"},
                {"3", "4"}
        };

        try {
            int result = processArray(correctArray);
            System.out.println("Сумма элементов массива: " + result);
        } catch (AppArraySizeException | AppArrayDataException e) {
            System.out.println("Ошибка: " + e.getMessage());
        }

        try {
            int result2 = processArray(badDataArray);
            System.out.println("Сумма элементов массива: " + result2);
        } catch (AppArraySizeException | AppArrayDataException e) {
            System.out.println("Ошибка: " + e.getMessage());
        }

        try {
            int result3 = processArray(wrongSizeArray);
            System.out.println("Сумма элементов массива: " + result3);
        } catch (AppArraySizeException | AppArrayDataException e) {
            System.out.println("Ошибка: " + e.getMessage());
        }
    }

    public static int processArray(String[][] array) throws AppArraySizeException, AppArrayDataException {
        if (array.length != 4) {
            throw new AppArraySizeException("Неверное количество строк: " + array.length);
        }
        int sum = 0;
        for (int i = 0; i < array.length; i++) {
            for (int j = 0; j < array[i].length; j++) {
                try {
                    sum += Integer.parseInt(array[i][j]);
                } catch (NumberFormatException e) {
                    throw new AppArrayDataException(
                            "Ошибка преобразования в ячейке [" + i + "][" + j + "]: '" + array[i][j] + "'"
                    );
                }
            }
        }

        return sum;
    }
}