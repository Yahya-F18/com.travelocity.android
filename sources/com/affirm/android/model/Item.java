package com.affirm.android.model;

import android.os.Parcelable;
import androidx.annotation.NonNull;
import com.affirm.android.AffirmUtils;
import com.affirm.android.model.C$$AutoValue_Item;
import com.affirm.android.model.C$AutoValue_Item;
import com.expedia.bookings.utils.Constants;
import com.google.gson.AbstractC19444v;
import com.google.gson.C19427e;
import java.math.BigDecimal;
import java.util.List;
import np3.InterfaceC55851c;

/* loaded from: classes12.dex */
public abstract class Item implements Parcelable {

    public static abstract class Builder {
        private BigDecimal mUnitPrice;

        public abstract Item autoBuild();

        public Item build() {
            setUnitPrice(Integer.valueOf(AffirmUtils.decimalDollarsToIntegerCents(this.mUnitPrice)));
            return autoBuild();
        }

        public abstract Builder setCategories(List<List<String>> list);

        public abstract Builder setDisplayName(String str);

        public abstract Builder setImageUrl(String str);

        public abstract Builder setQty(Integer num);

        public abstract Builder setSku(String str);

        public abstract Builder setUnitPrice(Integer num);

        public Builder setUnitPrice(@NonNull BigDecimal bigDecimal) {
            this.mUnitPrice = bigDecimal;
            return this;
        }

        public abstract Builder setUrl(String str);
    }

    public static Builder builder() {
        return new C$$AutoValue_Item.Builder();
    }

    public static AbstractC19444v<Item> typeAdapter(C19427e c19427e) {
        return new C$AutoValue_Item.GsonTypeAdapter(c19427e);
    }

    @InterfaceC55851c(Constants.DEEPLINK_CATEGORIES_KEY)
    public abstract List<List<String>> categories();

    @InterfaceC55851c("display_name")
    public abstract String displayName();

    @InterfaceC55851c("item_image_url")
    public abstract String imageUrl();

    public abstract Integer qty();

    public abstract String sku();

    @InterfaceC55851c("unit_price")
    public abstract Integer unitPrice();

    @InterfaceC55851c("item_url")
    public abstract String url();
}
