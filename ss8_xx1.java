package ss8;

import java.util.Arrays;
import java.util.Scanner;

public class ss8_xx1 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        CategoryManagement categoryManagement = new CategoryManagement();

        while (true) {
            System.out.println("\n********************MENU*********************");
            System.out.println("1. Thêm danh mục mới");
            System.out.println("2. Hiển thị tất cả các danh mục");
            System.out.println("3. Cập nhật danh mục");
            System.out.println("4. Xóa danh mục");
            System.out.println("5. Thoát");
            System.out.print("Nhập lựa chọn: ");

            int choice = Integer.parseInt(sc.nextLine());

            switch (choice) {
                case 1:
                    categoryManagement.addCategory(null);
                    break;
                case 2:
                    Category[] categories = categoryManagement.findAll();
                    displayCategories(categories);
                    break;
                case 3:
                    categoryManagement.updateCategory(null);
                    break;
                case 4:
                    System.out.print("Nhập ID cần xóa: ");
                    int idDel = Integer.parseInt(sc.nextLine());
                    categoryManagement.deleteCategory(idDel);
                    break;
                case 5:
                    System.exit(0);
                default:
                    System.out.println("Lựa chọn không hợp lệ!");
            }
        }
    }

    public static void displayCategories(Category[] categories) {
        if (categories == null || categories.length == 0) {
            System.out.println("Danh sách danh mục hiện đang trống.");
            return;
        }
        System.out.println("\n***************** DANH SÁCH DANH MỤC *****************");
        System.out.println("+------+----------------------+----------------------------------------------------+");
        System.out.println("| ID   | Tên Danh Mục         | Mô Tả                                              |");
        System.out.println("+------+----------------------+----------------------------------------------------+");
        for (Category cat : categories) {
            if (cat != null) {
                System.out.println(cat);
            }
        }
        System.out.println("+------+----------------------+----------------------------------------------------+");
    }

    // --- Lớp Category ---
    public static class Category {
        private int id;
        private String name;
        private String description;

        public Category() {}
        public Category(int id, String name, String description) {
            this.id = id;
            this.name = name;
            this.description = description;
        }

        public int getId() { return id; }
        public void setId(int id) { this.id = id; }
        public String getName() { return name; }
        public void setName(String name) { this.name = name; }
        public String getDescription() { return description; }
        public void setDescription(String description) { this.description = description; }

        @Override
        public String toString() {
            return String.format("| %-4d | %-20s | %-50s |", id, name, description);
        }
    }

    // --- Interface ---
    public interface ICRUD {
        Category[] findAll();
        void addCategory(Category category);
        void updateCategory(Category category);
        void deleteCategory(int id);
    }

    // --- Lớp quản lý ---
    public static class CategoryManagement implements ICRUD {
        Scanner sc = new Scanner(System.in);
        private Category[] categories;
        private int currentIndex = 0;
        private static final int MAX_SIZE = 100;

        public CategoryManagement() {
            this.categories = new Category[MAX_SIZE];
        }

        @Override
        public Category[] findAll() {
            return Arrays.copyOf(this.categories, this.currentIndex);
        }

        @Override
        public void addCategory(Category category) {
            if (currentIndex >= MAX_SIZE) {
                System.out.println("Danh sách đầy!");
                return;
            }
            System.out.println("\n--- Nhập thông tin danh mục mới ---");
            System.out.print("Nhập ID: ");
            int id = Integer.parseInt(sc.nextLine());
            System.out.print("Nhập tên: ");
            String name = sc.nextLine();
            System.out.print("Nhập mô tả: ");
            String desc = sc.nextLine();

            categories[currentIndex++] = new Category(id, name, desc);
            System.out.println("Thêm thành công!");
        }

        @Override
        public void updateCategory(Category category) {
            System.out.print("Nhập ID danh mục cần cập nhật: ");
            int idUpdate = Integer.parseInt(sc.nextLine());

            for (int i = 0; i < currentIndex; i++) {
                if (categories[i].getId() == idUpdate) {
                    System.out.print("Nhập tên mới (Enter để giữ nguyên): ");
                    String newName = sc.nextLine();
                    if (!newName.isEmpty()) categories[i].setName(newName);

                    System.out.print("Nhập mô tả mới (Enter để giữ nguyên): ");
                    String newDesc = sc.nextLine();
                    if (!newDesc.isEmpty()) categories[i].setDescription(newDesc);

                    System.out.println("Cập nhật thành công!");
                    return;
                }
            }
            System.out.println("Không tìm thấy ID: " + idUpdate);
        }

        @Override
        public void deleteCategory(int id) {
            int indexDelete = -1;
            for (int i = 0; i < currentIndex; i++) {
                if (categories[i].getId() == id) {
                    indexDelete = i;
                    break;
                }
            }

            if (indexDelete != -1) {
                for (int i = indexDelete; i < currentIndex - 1; i++) {
                    categories[i] = categories[i + 1];
                }
                categories[currentIndex - 1] = null;
                currentIndex--;
                System.out.println("Xóa thành công!");
            } else {
                System.out.println("Không tìm thấy ID: " + id);
            }
        }
    }
}