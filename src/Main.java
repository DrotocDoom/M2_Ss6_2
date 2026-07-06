import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        String fullName = "";
        String email = "";
        String phone = "";
        String password = "";
        String mailRegex = "^[a-zA-Z0-9._]+@[a-zA-Z0-9.-]+\\.[a-zA-Z]{2,6}$";
        String phoneRegex = "^(0|84|\\+84)(3|5|7|8|9)[0-9]{8}$";
        String passwordRegex = "^(?=.*[a-z])(?=.*[A-Z])(?=.*\\d)(?=.*[@$!%*?&])[a-zA-Z\\d@$!%*?&]{8,}$";

        int choice;
        do {
            System.out.println("\n**************** QUẢN LÝ NGƯỜI DÙNG ****************");
            System.out.println("1. Nhập thông tin người dùng");
            System.out.println("2. Chuẩn hóa họ tên");
            System.out.println("3. Kiểm tra email hợp lệ");
            System.out.println("4. Kiểm tra số điện thoại hợp lệ");
            System.out.println("5. Kiểm tra mật khẩu hợp lệ");
            System.out.println("6. Thoát");
            System.out.print("Lựa chọn của bạn: ");

            while (!scanner.hasNextInt()) {
                System.out.println("Vui lòng nhập số nguyên!");
                scanner.next();
                System.out.print("Lựa chọn của bạn: ");
            }

            choice = scanner.nextInt();
            scanner.nextLine();

            if (choice < 1 || choice > 6) {
                System.out.println("Vui lòng chọn từ 1 đến 6!");
                continue;
            }
            switch (choice) {
                case 1 ->{
                    System.out.println("Nhập thông tin người dùng:");
                    System.out.println("Nhập họ tên: ");
                    fullName = scanner.nextLine();
                    System.out.println("Nhập email: ");
                    email = scanner.nextLine();
                    System.out.println("Nhập số điện thoại: ");
                    phone = scanner.nextLine();
                    System.out.println("Nhập mật khẩu: ");
                    password = scanner.nextLine();
                }
                case 2 ->{
                    String[] name = fullName.trim().split(" ");
                    StringBuilder normalizedName = new StringBuilder();
                    for (String word : name) {
                        if(!word.isEmpty()){
                            normalizedName.append(Character.toUpperCase(word.charAt(0))).append(word.substring(1).toLowerCase());
                            normalizedName.append(" ");
                        }
                    }
                    System.out.println("Họ tên chuẩn hóa: " + normalizedName.toString().trim());
                }
                case 3 ->{
                    if (email.matches(mailRegex)) {
                        System.out.println("Email hợp lệ!");
                    } else {
                        System.out.println("Email không hợp lệ!");
                    }
                }
                case 4 ->{
                    if (phone.matches(phoneRegex)) {
                        System.out.println("Số điện thoại hợp lệ!");
                    } else {
                        System.out.println("Số điện thoại không hợp lệ!");
                    }
                }
                case 5 ->{
                    if (password.matches(passwordRegex)) {
                        System.out.println("Mật khẩu hợp lệ!");
                    } else {
                        System.out.println("Mật khẩu không hợp lệ!");
                    }
                }
                case 6 ->{
                    System.out.println("Thoát chương trình.");
                    return;
                }
                default -> {
                    System.out.println("Lựa chọn không hợp lệ!");
                }
            }
        }while (true);
    }
}