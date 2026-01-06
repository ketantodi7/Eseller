package com.shoppingcart.product.service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.shoppingcart.product.client.CartFeignClient;
import com.shoppingcart.product.dao.ProductRepository;
import com.shoppingcart.product.exception.InvalidProductException;
import com.shoppingcart.product.model.Cart;
import com.shoppingcart.product.model.Product;

@Service
public class ProductServiceImpl implements ProductService {
	@Autowired
	private ProductRepository productRepo;
	
	@Autowired
	private CartFeignClient client;

	@Override
	public String addProduct(Product product){
		Product p = productRepo.save(product);
		return (p.getProductId());
		// TODO Auto-generated method stub
	}

	@Override
	public List<Product> getProducts() throws Exception {
		// TODO Auto-generated method stub
		List<Product> products = productRepo.findAll();
		if (products.size()==0) {
			throw new Exception("No Products to Display");
		}
		return (products);

	}

	@Override
	public String updateProduct(Product product) throws InvalidProductException {
		// TODO Auto-generated method stub
		if(productRepo.findById(product.getProductId()).isEmpty()) {
			throw new InvalidProductException("No product available to update");
		}
		Product p = productRepo.save(product);
		return (p.getProductId());

	}

	@Override
	public String deleteProduct(String productId) {
		// TODO Auto-generated method stub
		productRepo.deleteById(productId);
		return (productId);

	}

	@Override
	public List<Product> getProductByProductCategory(String category) throws Exception {
		// TODO Auto-generated method stub
		List<Product> productsListByCategory = productRepo.findByProductCategory(category);
		if (productsListByCategory.size()==0) {
			throw new Exception("No Products to Display");
		}
		return (productsListByCategory);

	}

//	@Override
//	public List<Product> getProductByMerchantId(String merchantId) throws Exception {
//		// TODO Auto-generated method stub
//		List<Product> merchantProductList = productRepo.findByMerchantId(merchantId);
//		if (merchantProductList.size()==0) {
//			throw new Exception("No Products to Display");
//		}
//		return merchantProductList;
//	}

	@Override
	public Optional<Product> getProductById(String productId) throws InvalidProductException {
		// TODO Auto-generated method stub
		Optional<Product> product = productRepo.findById(productId);
		if (product.isEmpty()) {
			throw new InvalidProductException("Invalid Product Id");
		}
		return (product);
	}

	@Override
	public List<Product> getProductDetails(boolean isSingleProductCheckout, String productId, String userEmail) {
		// TODO Auto-generated method stub
		if(isSingleProductCheckout && productId !=null) {
			List<Product> list = new ArrayList<>();
			Product product = productRepo.findById(productId).get();
			list.add(product);
			return list;
		}
		else {
			List<Cart> carts = client.getCartDetails(userEmail);
			return carts.stream().map(x-> x.getProduct()).collect(Collectors.toList());
			
		}
//		return new ArrayList<>();
	}

//	@Override
//	public List<Product> getProductByIds(List<String> projectIds) {
//		// TODO Auto-generated method stub
//		return (productRepo.findAllById(projectIds));
//		
//		
//	}

}
