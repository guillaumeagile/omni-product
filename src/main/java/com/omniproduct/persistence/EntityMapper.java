package com.omniproduct.persistence;

import com.omniproduct.model.ContactInfo;
import com.omniproduct.model.Product;
import com.omniproduct.model.ProductPricing;
import com.omniproduct.model.ProductStock;
import com.omniproduct.model.ProductSupply;
import com.omniproduct.model.ProductTransport;
import com.omniproduct.model.Supplier;
import com.omniproduct.persistence.ProductPricingEntity.PriceEmbeddable;
import com.omniproduct.persistence.ProductStockEntity.WarehouseEmbeddable;
import com.omniproduct.persistence.ProductSupplyEntity.SupplierInfoEmbeddable;
import com.omniproduct.persistence.SupplierEntity.ContactEmbeddable;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Conversions entre le modèle du domaine et les entités JPA. Seul endroit où les deux se croisent. */
final class EntityMapper {

    private EntityMapper() {}

    static Product toProduct(ProductEntity e) {
        Product p = new Product();
        p.setId(e.getId());
        p.setName(e.getName());
        p.setSlug(e.getSlug());
        p.setImages(copy(e.getImages()));
        return p;
    }

    static ProductEntity toProductEntity(Product p) {
        ProductEntity e = new ProductEntity();
        e.setId(p.getId());
        e.setName(p.getName());
        e.setSlug(p.getSlug());
        e.setImages(copy(p.getImages()));
        return e;
    }

    static ProductPricing toProductPricing(ProductPricingEntity e) {
        Product.Price price = e.getPrice() == null ? null
            : new Product.Price(e.getPrice().getBase(), e.getPrice().getTax(), e.getPrice().getTaxRate());
        return new ProductPricing(e.getProductId(), price, copy(e.getDiscounts()));
    }

    static ProductPricingEntity toProductPricingEntity(ProductPricing m) {
        ProductPricingEntity e = new ProductPricingEntity();
        e.setProductId(m.getProductId());
        if (m.getPrice() != null) {
            PriceEmbeddable price = new PriceEmbeddable();
            price.setBase(m.getPrice().getBase());
            price.setTax(m.getPrice().getTax());
            price.setTaxRate(m.getPrice().getTaxRate());
            e.setPrice(price);
        }
        e.setDiscounts(copy(m.getDiscounts()));
        return e;
    }

    static ProductStock toProductStock(ProductStockEntity e) {
        Product.Warehouse warehouse = e.getWarehouse() == null ? null
            : new Product.Warehouse(e.getWarehouse().getLocation());
        return new ProductStock(e.getProductId(), e.getQuantity(), e.getStock(), warehouse);
    }

    static ProductStockEntity toProductStockEntity(ProductStock m) {
        ProductStockEntity e = new ProductStockEntity();
        e.setProductId(m.getProductId());
        e.setQuantity(m.getQuantity());
        e.setStock(m.getStock());
        if (m.getWarehouse() != null) {
            WarehouseEmbeddable warehouse = new WarehouseEmbeddable();
            warehouse.setLocation(m.getWarehouse().getLocation());
            e.setWarehouse(warehouse);
        }
        return e;
    }

    static ProductTransport toProductTransport(ProductTransportEntity e) {
        return new ProductTransport(e.getProductId(), e.getKilos(), e.getVolume());
    }

    static ProductTransportEntity toProductTransportEntity(ProductTransport m) {
        ProductTransportEntity e = new ProductTransportEntity();
        e.setProductId(m.getProductId());
        e.setKilos(m.getKilos());
        e.setVolume(m.getVolume());
        return e;
    }

    static ProductSupply toProductSupply(ProductSupplyEntity e) {
        Map<String, Product.Supplier> regions = null;
        if (e.getSuppliersRegions() != null) {
            Map<String, Product.Supplier> copied = new HashMap<>();
            e.getSuppliersRegions().forEach((region, s) ->
                copied.put(region, new Product.Supplier(s.getName(), s.getSiren(), s.getTvaId())));
            regions = copied;
        }
        return new ProductSupply(e.getProductId(), e.getSupplierId(), regions);
    }

    static ProductSupplyEntity toProductSupplyEntity(ProductSupply m) {
        ProductSupplyEntity e = new ProductSupplyEntity();
        e.setProductId(m.getProductId());
        e.setSupplierId(m.getSupplierId());
        if (m.getSuppliersRegions() != null) {
            Map<String, SupplierInfoEmbeddable> regions = new HashMap<>();
            m.getSuppliersRegions().forEach((region, s) -> {
                SupplierInfoEmbeddable info = new SupplierInfoEmbeddable();
                info.setName(s.getName());
                info.setSiren(s.getSiren());
                info.setTvaId(s.getTvaId());
                regions.put(region, info);
            });
            e.setSuppliersRegions(regions);
        }
        return e;
    }

    static Supplier toSupplier(SupplierEntity e) {
        Supplier s = new Supplier();
        s.setId(e.getId());
        s.setName(e.getName());
        s.setCountry(e.getCountry());
        s.setRegion(e.getRegion());
        if (e.getContact() != null) {
            s.setContact(new ContactInfo(e.getContact().getContactEmail(), e.getContact().getContactPhone()));
        }
        return s;
    }

    static SupplierEntity toSupplierEntity(Supplier m) {
        SupplierEntity e = new SupplierEntity();
        e.setId(m.getId());
        e.setName(m.getName());
        e.setCountry(m.getCountry());
        e.setRegion(m.getRegion());
        if (m.getContact() != null) {
            ContactEmbeddable contact = new ContactEmbeddable();
            contact.setContactEmail(m.getContact().getContactEmail());
            contact.setContactPhone(m.getContact().getContactPhone());
            e.setContact(contact);
        }
        return e;
    }

    private static <T> Map<String, T> copy(Map<String, T> source) {
        return source == null ? null : new HashMap<>(source);
    }

    private static <T> List<T> copy(List<T> source) {
        return source == null ? null : new ArrayList<>(source);
    }
}
