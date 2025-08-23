package com.affirm.android.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.affirm.android.model.Name;
import com.google.gson.AbstractC19444v;
import com.google.gson.C19427e;
import com.onetrust.otpublishers.headless.Public.OTBannerHeightRatio;
import java.io.IOException;
import up3.C76131a;
import up3.C76133c;
import up3.EnumC76132b;

/* loaded from: classes12.dex */
final class AutoValue_Name extends C$AutoValue_Name {
    public static final Parcelable.Creator<AutoValue_Name> CREATOR = new Parcelable.Creator<AutoValue_Name>() { // from class: com.affirm.android.model.AutoValue_Name.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public AutoValue_Name createFromParcel(Parcel parcel) {
            return new AutoValue_Name(parcel.readString());
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public AutoValue_Name[] newArray(int i14) {
            return new AutoValue_Name[i14];
        }
    };

    public AutoValue_Name(final String str) {
        new C$$AutoValue_Name(str) { // from class: com.affirm.android.model.$AutoValue_Name

            /* renamed from: com.affirm.android.model.$AutoValue_Name$GsonTypeAdapter */
            public static final class GsonTypeAdapter extends AbstractC19444v<Name> {
                private final C19427e gson;
                private volatile AbstractC19444v<String> string_adapter;

                public GsonTypeAdapter(C19427e c19427e) {
                    this.gson = c19427e;
                }

                public String toString() {
                    return "TypeAdapter(Name)";
                }

                /* JADX WARN: Can't rename method to resolve collision */
                @Override // com.google.gson.AbstractC19444v
                public Name read(C76131a c76131a) throws IOException {
                    if (c76131a.mo189855I() == EnumC76132b.NULL) {
                        c76131a.mo189867y();
                        return null;
                    }
                    c76131a.mo189857b();
                    Name.Builder builder = Name.builder();
                    while (c76131a.hasNext()) {
                        String strNextName = c76131a.nextName();
                        if (c76131a.mo189855I() == EnumC76132b.NULL) {
                            c76131a.mo189867y();
                        } else {
                            strNextName.getClass();
                            if (OTBannerHeightRatio.FULL.equals(strNextName)) {
                                AbstractC19444v<String> abstractC19444vM53911q = this.string_adapter;
                                if (abstractC19444vM53911q == null) {
                                    abstractC19444vM53911q = this.gson.m53911q(String.class);
                                    this.string_adapter = abstractC19444vM53911q;
                                }
                                builder.setFull(abstractC19444vM53911q.read(c76131a));
                            } else {
                                c76131a.skipValue();
                            }
                        }
                    }
                    c76131a.mo189859g();
                    return builder.build();
                }

                @Override // com.google.gson.AbstractC19444v
                public void write(C76133c c76133c, Name name) throws IOException {
                    if (name == null) {
                        c76133c.mo189884x();
                        return;
                    }
                    c76133c.mo189872d();
                    c76133c.mo189881s(OTBannerHeightRatio.FULL);
                    if (name.full() == null) {
                        c76133c.mo189884x();
                    } else {
                        AbstractC19444v<String> abstractC19444vM53911q = this.string_adapter;
                        if (abstractC19444vM53911q == null) {
                            abstractC19444vM53911q = this.gson.m53911q(String.class);
                            this.string_adapter = abstractC19444vM53911q;
                        }
                        abstractC19444vM53911q.write(c76133c, name.full());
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
        parcel.writeString(full());
    }
}
