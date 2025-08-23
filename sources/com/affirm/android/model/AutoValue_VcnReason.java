package com.affirm.android.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.affirm.android.model.VcnReason;
import com.google.gson.AbstractC19444v;
import com.google.gson.C19427e;
import java.io.IOException;
import up3.C76131a;
import up3.C76133c;
import up3.EnumC76132b;

/* loaded from: classes12.dex */
final class AutoValue_VcnReason extends C$AutoValue_VcnReason {
    public static final Parcelable.Creator<AutoValue_VcnReason> CREATOR = new Parcelable.Creator<AutoValue_VcnReason>() { // from class: com.affirm.android.model.AutoValue_VcnReason.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public AutoValue_VcnReason createFromParcel(Parcel parcel) {
            return new AutoValue_VcnReason(parcel.readString(), parcel.readInt() == 0 ? parcel.readString() : null);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public AutoValue_VcnReason[] newArray(int i14) {
            return new AutoValue_VcnReason[i14];
        }
    };

    public AutoValue_VcnReason(final String str, final String str2) {
        new C$$AutoValue_VcnReason(str, str2) { // from class: com.affirm.android.model.$AutoValue_VcnReason

            /* renamed from: com.affirm.android.model.$AutoValue_VcnReason$GsonTypeAdapter */
            public static final class GsonTypeAdapter extends AbstractC19444v<VcnReason> {
                private final C19427e gson;
                private volatile AbstractC19444v<String> string_adapter;

                public GsonTypeAdapter(C19427e c19427e) {
                    this.gson = c19427e;
                }

                public String toString() {
                    return "TypeAdapter(VcnReason)";
                }

                /* JADX WARN: Can't rename method to resolve collision */
                @Override // com.google.gson.AbstractC19444v
                public VcnReason read(C76131a c76131a) throws IOException {
                    if (c76131a.mo189855I() == EnumC76132b.NULL) {
                        c76131a.mo189867y();
                        return null;
                    }
                    c76131a.mo189857b();
                    VcnReason.Builder builder = VcnReason.builder();
                    while (c76131a.hasNext()) {
                        String strNextName = c76131a.nextName();
                        if (c76131a.mo189855I() == EnumC76132b.NULL) {
                            c76131a.mo189867y();
                        } else {
                            strNextName.getClass();
                            if (strNextName.equals("reason")) {
                                AbstractC19444v<String> abstractC19444vM53911q = this.string_adapter;
                                if (abstractC19444vM53911q == null) {
                                    abstractC19444vM53911q = this.gson.m53911q(String.class);
                                    this.string_adapter = abstractC19444vM53911q;
                                }
                                builder.setReason(abstractC19444vM53911q.read(c76131a));
                            } else if (strNextName.equals("checkout_token")) {
                                AbstractC19444v<String> abstractC19444vM53911q2 = this.string_adapter;
                                if (abstractC19444vM53911q2 == null) {
                                    abstractC19444vM53911q2 = this.gson.m53911q(String.class);
                                    this.string_adapter = abstractC19444vM53911q2;
                                }
                                builder.setCheckoutToken(abstractC19444vM53911q2.read(c76131a));
                            } else {
                                c76131a.skipValue();
                            }
                        }
                    }
                    c76131a.mo189859g();
                    return builder.build();
                }

                @Override // com.google.gson.AbstractC19444v
                public void write(C76133c c76133c, VcnReason vcnReason) throws IOException {
                    if (vcnReason == null) {
                        c76133c.mo189884x();
                        return;
                    }
                    c76133c.mo189872d();
                    c76133c.mo189881s("reason");
                    if (vcnReason.reason() == null) {
                        c76133c.mo189884x();
                    } else {
                        AbstractC19444v<String> abstractC19444vM53911q = this.string_adapter;
                        if (abstractC19444vM53911q == null) {
                            abstractC19444vM53911q = this.gson.m53911q(String.class);
                            this.string_adapter = abstractC19444vM53911q;
                        }
                        abstractC19444vM53911q.write(c76133c, vcnReason.reason());
                    }
                    c76133c.mo189881s("checkout_token");
                    if (vcnReason.checkoutToken() == null) {
                        c76133c.mo189884x();
                    } else {
                        AbstractC19444v<String> abstractC19444vM53911q2 = this.string_adapter;
                        if (abstractC19444vM53911q2 == null) {
                            abstractC19444vM53911q2 = this.gson.m53911q(String.class);
                            this.string_adapter = abstractC19444vM53911q2;
                        }
                        abstractC19444vM53911q2.write(c76133c, vcnReason.checkoutToken());
                    }
                    c76133c.mo189874g();
                }
            }
        };
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i14) {
        parcel.writeString(reason());
        if (checkoutToken() == null) {
            parcel.writeInt(1);
        } else {
            parcel.writeInt(0);
            parcel.writeString(checkoutToken());
        }
    }
}
