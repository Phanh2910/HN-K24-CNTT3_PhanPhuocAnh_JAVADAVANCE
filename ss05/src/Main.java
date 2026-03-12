import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        ProductManager manager = new ProductManager();
        Scanner sc = new Scanner(System.in);
        int choice;
        do {
            System.out.println("\n========= PRODUCT MANAGEMENT SYSTEM =========");
            System.out.println("1. Thêm sản phẩm mới");
            System.out.println("2. Hiển thị danh sách sản phẩm");
            System.out.println("3. Cập nhật số lượng theo ID");
            System.out.println("4. Xóa sản phẩm đã hết hàng");
            System.out.println("5. Thoát chương trình");
            System.out.println("=============================================");
            System.out.print("Nhập lựa chọn của bạn: ");

            try {
                choice = Integer.parseInt(sc.nextLine());
                switch (choice) {
                    case 1:
                        System.out.print("Nhập ID: ");
                        int id = Integer.parseInt(sc.nextLine());
                        System.out.print("Nhập tên: ");
                        String name = sc.nextLine();
                        System.out.print("Nhập giá: ");
                        double price = Double.parseDouble(sc.nextLine());
                        System.out.print("Nhập số lượng: ");
                        int quantity = Integer.parseInt(sc.nextLine());
                        System.out.print("Nhập danh mục: ");
                        String category = sc.nextLine();

                        manager.addProduct(new Product(id, name, price, quantity, category));
                        break;
                    case 2:
                        manager.displayProducts();
                        break;
                    case 3:
                        System.out.print("Nhập ID cần cập nhật: ");
                        int uId = Integer.parseInt(sc.nextLine());
                        System.out.print("Nhập số lượng sản phẩm mới: ");
                        int uQuantity = Integer.parseInt(sc.nextLine());
                        manager.updateQuantity(uId, uQuantity);
                        break;
                    case 4:
                        break;
                    case 5:
                        System.out.println("Thoát chương trình");
                        break;
                    default:
                        System.out.println("Lựa chọn ko hợp lệ");
                }
            }catch (InvalidProductException e) {
                System.err.println(e.getMessage());
                choice = -1;
            } catch (NumberFormatException e) {
                System.err.println("vui lòng nhập đúng định dạng số");
                choice = -1;
            }
        } while (choice != 5);
        sc.close();
    }
}