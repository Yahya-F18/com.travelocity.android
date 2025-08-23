package com.affirm.android.model;

import com.google.gson.AbstractC19444v;
import com.google.gson.C19427e;
import tp3.C73923a;

/* loaded from: classes12.dex */
final class AutoValueGson_AffirmAdapterFactory extends AffirmAdapterFactory {
    @Override // com.affirm.android.model.AffirmAdapterFactory, com.google.gson.InterfaceC19445w
    public <T> AbstractC19444v<T> create(C19427e c19427e, C73923a<T> c73923a) {
        Class<? super T> rawType = c73923a.getRawType();
        if (Address.class.isAssignableFrom(rawType)) {
            return (AbstractC19444v<T>) Address.typeAdapter(c19427e);
        }
        if (AffirmError.class.isAssignableFrom(rawType)) {
            return (AbstractC19444v<T>) AffirmError.typeAdapter(c19427e);
        }
        if (AffirmTrack.class.isAssignableFrom(rawType)) {
            return (AbstractC19444v<T>) AffirmTrack.typeAdapter(c19427e);
        }
        if (AffirmTrackOrder.class.isAssignableFrom(rawType)) {
            return (AbstractC19444v<T>) AffirmTrackOrder.typeAdapter(c19427e);
        }
        if (AffirmTrackProduct.class.isAssignableFrom(rawType)) {
            return (AbstractC19444v<T>) AffirmTrackProduct.typeAdapter(c19427e);
        }
        if (Billing.class.isAssignableFrom(rawType)) {
            return (AbstractC19444v<T>) Billing.typeAdapter(c19427e);
        }
        if (CardDetails.class.isAssignableFrom(rawType)) {
            return (AbstractC19444v<T>) CardDetails.typeAdapter(c19427e);
        }
        if (Checkout.class.isAssignableFrom(rawType)) {
            return (AbstractC19444v<T>) Checkout.typeAdapter(c19427e);
        }
        if (CheckoutResponse.class.isAssignableFrom(rawType)) {
            return (AbstractC19444v<T>) CheckoutResponse.typeAdapter(c19427e);
        }
        if (Discount.class.isAssignableFrom(rawType)) {
            return (AbstractC19444v<T>) Discount.typeAdapter(c19427e);
        }
        if (Item.class.isAssignableFrom(rawType)) {
            return (AbstractC19444v<T>) Item.typeAdapter(c19427e);
        }
        if (Merchant.class.isAssignableFrom(rawType)) {
            return (AbstractC19444v<T>) Merchant.typeAdapter(c19427e);
        }
        if (Name.class.isAssignableFrom(rawType)) {
            return (AbstractC19444v<T>) Name.typeAdapter(c19427e);
        }
        if (Promo.class.isAssignableFrom(rawType)) {
            return (AbstractC19444v<T>) Promo.typeAdapter(c19427e);
        }
        if (PromoConfig.class.isAssignableFrom(rawType)) {
            return (AbstractC19444v<T>) PromoConfig.typeAdapter(c19427e);
        }
        if (PromoResponse.class.isAssignableFrom(rawType)) {
            return (AbstractC19444v<T>) PromoResponse.typeAdapter(c19427e);
        }
        if (Shipping.class.isAssignableFrom(rawType)) {
            return (AbstractC19444v<T>) Shipping.typeAdapter(c19427e);
        }
        if (VcnReason.class.isAssignableFrom(rawType)) {
            return (AbstractC19444v<T>) VcnReason.typeAdapter(c19427e);
        }
        return null;
    }
}
