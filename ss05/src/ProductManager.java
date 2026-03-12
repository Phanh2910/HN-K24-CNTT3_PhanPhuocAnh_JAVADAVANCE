import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class ProductManager {
    private final List<Product> products = new ArrayList<>();

    public void addProduct(Product p) throws InvalidProductException {
        boolean exists = products.stream().anyMatch(prod -> prod.getId() == p.getId());
        if (exists) {
            throw new InvalidProductException("Lỗi: ID sản phẩm " + p.getId() + " đã tồn tại!");
        }
        products.add(p);
        System.out.println("Thêm sản phẩm thành công");
    }

    public void displayProducts() {
        if (products.isEmpty()) {
            System.out.println("Danh sách trong kho trống");
            return;
        }
        System.out.println("===============================================");
        System.out.println(" ID : Tên sản phẩm : Giá : Số lượng : Danh mục ");
        System.out.println("===============================================");
        products.forEach(System.out::println);
        System.out.println("===============================================");
    }
    public void updateQuantity(int id, int newQuantity) throws InvalidProductException {
        Optional<Product> productOpt = products.stream().filter(p -> p.getId() == id).findFirst();
        if (productOpt.isPresent()) {
            productOpt.get().setQuantity(newQuantity);
            System.out.println("Cập nhật số lượng");
        } else {
            throw new InvalidProductException("Không tìm thấy sản phẩm có ID " + id);
        }
    }
}