package com.omniproduct.port;

import com.omniproduct.model.ProductSupply;

import java.util.Optional;

/** Port : lien produit → fournisseur, défini par le cœur applicatif. */
public interface ProductSupplyStore {
    Optional<ProductSupply> findByProductId(String productId);
    ProductSupply save(ProductSupply productSupply);
}
