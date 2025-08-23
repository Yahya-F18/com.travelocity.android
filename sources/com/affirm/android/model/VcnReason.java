package com.affirm.android.model;

import android.os.Parcelable;
import com.affirm.android.model.C$$AutoValue_VcnReason;
import com.affirm.android.model.C$AutoValue_VcnReason;
import com.google.gson.AbstractC19444v;
import com.google.gson.C19427e;
import np3.InterfaceC55851c;

/* loaded from: classes12.dex */
public abstract class VcnReason implements Parcelable {

    public static abstract class Builder {
        public abstract VcnReason build();

        public abstract Builder setCheckoutToken(String str);

        public abstract Builder setReason(String str);
    }

    public static Builder builder() {
        return new C$$AutoValue_VcnReason.Builder();
    }

    public static AbstractC19444v<VcnReason> typeAdapter(C19427e c19427e) {
        return new C$AutoValue_VcnReason.GsonTypeAdapter(c19427e);
    }

    @InterfaceC55851c("checkout_token")
    public abstract String checkoutToken();

    @InterfaceC55851c("reason")
    public abstract String reason();
}
