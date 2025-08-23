package com.affirm.android.model;

import android.os.Parcelable;
import androidx.annotation.NonNull;
import com.affirm.android.AffirmUtils;
import com.affirm.android.model.C$$AutoValue_Discount;
import com.affirm.android.model.C$AutoValue_Discount;
import com.google.gson.AbstractC19444v;
import com.google.gson.C19427e;
import java.math.BigDecimal;
import np3.InterfaceC55851c;

/* loaded from: classes12.dex */
public abstract class Discount implements Parcelable {

    public static abstract class Builder {
        private BigDecimal mAmount;

        public abstract Discount autoBuild();

        public Discount build() {
            setAmount(Integer.valueOf(AffirmUtils.decimalDollarsToIntegerCents(this.mAmount)));
            return autoBuild();
        }

        public abstract Builder setAmount(Integer num);

        public Builder setAmount(@NonNull BigDecimal bigDecimal) {
            this.mAmount = bigDecimal;
            return this;
        }

        public abstract Builder setDisplayName(String str);
    }

    public static Builder builder() {
        return new C$$AutoValue_Discount.Builder();
    }

    public static AbstractC19444v<Discount> typeAdapter(C19427e c19427e) {
        return new C$AutoValue_Discount.GsonTypeAdapter(c19427e);
    }

    @InterfaceC55851c("discount_amount")
    public abstract Integer amount();

    @InterfaceC55851c("discount_display_name")
    public abstract String displayName();
}
