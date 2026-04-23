package ra.edu.session14_ex03.service;

import jakarta.persistence.OptimisticLockException;
import jakarta.transaction.Transactional;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import ra.edu.session14_ex03.model.entity.Order;
import ra.edu.session14_ex03.model.entity.Product;

@Service
public class FlashSaleService {

    @Autowired
    private SessionFactory sessionFactory;

    @Transactional
    public String buyProduct(Long productId, int quantity) {
        try {
            Session session = this.sessionFactory.getCurrentSession();

            Product product = session.find(Product.class, productId);

            if (product == null) {
                return "Sản phẩm không tồn tại";
            }

            if (product.getStock() < quantity) {
                return "Hết hàng";
            }

            product.setStock(product.getStock() - quantity);

            Order order = new Order();
            order.setProductId(productId);
            order.setQuantity(quantity);

            session.persist(order);

            return "Mua thành công";

        } catch (OptimisticLockException e) {
            return "Hệ thống đang bận, vui lòng thử lại sau";
        } catch (Exception e) {
            e.printStackTrace();
        }
        return "";
    }
}