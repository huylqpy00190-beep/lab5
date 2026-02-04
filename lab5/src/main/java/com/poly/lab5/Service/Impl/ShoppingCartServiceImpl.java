package com.poly.lab5.Service.Impl;

import com.poly.lab5.DB;
import com.poly.lab5.Service.DAO.ShoppingCartService;
import com.poly.lab5.entity.Item;
import org.springframework.stereotype.Service;
import org.springframework.web.context.annotation.SessionScope;
import java.util.Collection;
import java.util.HashMap;
import java.util.Map;

@SessionScope
@Service
public class ShoppingCartServiceImpl implements ShoppingCartService {
    // Map dùng để lưu trữ: Key là ID sản phẩm, Value là đối tượng Item
    Map<Integer, Item> map = new HashMap<>();

    @Override
    public Item add(Integer id) {
        // Kiểm tra xem mặt hàng đã có trong giỏ chưa
        Item item = map.get(id);

        if (item == null) {
            // Nếu chưa có, lấy từ "Database" (DB.items) và set số lượng mặc định là 1
            // Lưu ý: DB.items là Map chứa danh sách sản phẩm mẫu bạn đã định nghĩa
            item = DB.items.get(id);
            item.setQty(1);
            map.put(id, item);
        } else {
            // Nếu đã có, tăng số lượng lên 1
            item.setQty(item.getQty() + 1);
        }
        return item;
    }

    @Override
    public void remove(Integer id) {
        map.remove(id);
    }

    @Override
    public Item update(Integer id, int qty) {
        Item item = map.get(id);
        if (item != null) {
            item.setQty(qty);
        }
        return item;
    }

    @Override
    public void clear() {
        map.clear();
    }

    @Override
    public Collection<Item> getItems() {
        return map.values();
    }

    @Override
    public int getCount() {
        // Tổng số lượng = tổng các cột 'qty' của tất cả mặt hàng
        return map.values().stream()
                .mapToInt(item -> item.getQty())
                .sum();
    }

    @Override
    public double getAmount() {
        // Tổng tiền = tổng (giá * số lượng) của từng mặt hàng
        return map.values().stream()
                .mapToDouble(item -> item.getPrice() * item.getQty())
                .sum();
    }
}
