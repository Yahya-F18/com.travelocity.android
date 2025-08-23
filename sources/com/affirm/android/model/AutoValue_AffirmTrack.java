package com.affirm.android.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.affirm.android.model.AffirmTrack;
import com.google.gson.AbstractC19444v;
import com.google.gson.C19427e;
import java.io.IOException;
import java.util.List;
import tp3.C73923a;
import up3.C76131a;
import up3.C76133c;
import up3.EnumC76132b;

/* loaded from: classes12.dex */
final class AutoValue_AffirmTrack extends C$AutoValue_AffirmTrack {
    public static final Parcelable.Creator<AutoValue_AffirmTrack> CREATOR = new Parcelable.Creator<AutoValue_AffirmTrack>() { // from class: com.affirm.android.model.AutoValue_AffirmTrack.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public AutoValue_AffirmTrack createFromParcel(Parcel parcel) {
            return new AutoValue_AffirmTrack((AffirmTrackOrder) parcel.readParcelable(AffirmTrackOrder.class.getClassLoader()), parcel.readArrayList(AffirmTrackProduct.class.getClassLoader()));
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public AutoValue_AffirmTrack[] newArray(int i14) {
            return new AutoValue_AffirmTrack[i14];
        }
    };

    public AutoValue_AffirmTrack(final AffirmTrackOrder affirmTrackOrder, final List<AffirmTrackProduct> list) {
        new C$$AutoValue_AffirmTrack(affirmTrackOrder, list) { // from class: com.affirm.android.model.$AutoValue_AffirmTrack

            /* renamed from: com.affirm.android.model.$AutoValue_AffirmTrack$GsonTypeAdapter */
            public static final class GsonTypeAdapter extends AbstractC19444v<AffirmTrack> {
                private volatile AbstractC19444v<AffirmTrackOrder> affirmTrackOrder_adapter;
                private final C19427e gson;
                private volatile AbstractC19444v<List<AffirmTrackProduct>> list__affirmTrackProduct_adapter;

                public GsonTypeAdapter(C19427e c19427e) {
                    this.gson = c19427e;
                }

                public String toString() {
                    return "TypeAdapter(AffirmTrack)";
                }

                /* JADX WARN: Can't rename method to resolve collision */
                @Override // com.google.gson.AbstractC19444v
                public AffirmTrack read(C76131a c76131a) throws IOException {
                    if (c76131a.mo189855I() == EnumC76132b.NULL) {
                        c76131a.mo189867y();
                        return null;
                    }
                    c76131a.mo189857b();
                    AffirmTrack.Builder builder = AffirmTrack.builder();
                    while (c76131a.hasNext()) {
                        String strNextName = c76131a.nextName();
                        if (c76131a.mo189855I() == EnumC76132b.NULL) {
                            c76131a.mo189867y();
                        } else {
                            strNextName.getClass();
                            if ("affirmTrackOrder".equals(strNextName)) {
                                AbstractC19444v<AffirmTrackOrder> abstractC19444vM53911q = this.affirmTrackOrder_adapter;
                                if (abstractC19444vM53911q == null) {
                                    abstractC19444vM53911q = this.gson.m53911q(AffirmTrackOrder.class);
                                    this.affirmTrackOrder_adapter = abstractC19444vM53911q;
                                }
                                builder.setAffirmTrackOrder(abstractC19444vM53911q.read(c76131a));
                            } else if ("affirmTrackProducts".equals(strNextName)) {
                                AbstractC19444v<List<AffirmTrackProduct>> abstractC19444vM53912r = this.list__affirmTrackProduct_adapter;
                                if (abstractC19444vM53912r == null) {
                                    abstractC19444vM53912r = this.gson.m53912r(C73923a.getParameterized(List.class, AffirmTrackProduct.class));
                                    this.list__affirmTrackProduct_adapter = abstractC19444vM53912r;
                                }
                                builder.setAffirmTrackProducts(abstractC19444vM53912r.read(c76131a));
                            } else {
                                c76131a.skipValue();
                            }
                        }
                    }
                    c76131a.mo189859g();
                    return builder.build();
                }

                @Override // com.google.gson.AbstractC19444v
                public void write(C76133c c76133c, AffirmTrack affirmTrack) throws IOException {
                    if (affirmTrack == null) {
                        c76133c.mo189884x();
                        return;
                    }
                    c76133c.mo189872d();
                    c76133c.mo189881s("affirmTrackOrder");
                    if (affirmTrack.affirmTrackOrder() == null) {
                        c76133c.mo189884x();
                    } else {
                        AbstractC19444v<AffirmTrackOrder> abstractC19444vM53911q = this.affirmTrackOrder_adapter;
                        if (abstractC19444vM53911q == null) {
                            abstractC19444vM53911q = this.gson.m53911q(AffirmTrackOrder.class);
                            this.affirmTrackOrder_adapter = abstractC19444vM53911q;
                        }
                        abstractC19444vM53911q.write(c76133c, affirmTrack.affirmTrackOrder());
                    }
                    c76133c.mo189881s("affirmTrackProducts");
                    if (affirmTrack.affirmTrackProducts() == null) {
                        c76133c.mo189884x();
                    } else {
                        AbstractC19444v<List<AffirmTrackProduct>> abstractC19444vM53912r = this.list__affirmTrackProduct_adapter;
                        if (abstractC19444vM53912r == null) {
                            abstractC19444vM53912r = this.gson.m53912r(C73923a.getParameterized(List.class, AffirmTrackProduct.class));
                            this.list__affirmTrackProduct_adapter = abstractC19444vM53912r;
                        }
                        abstractC19444vM53912r.write(c76133c, affirmTrack.affirmTrackProducts());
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
        parcel.writeParcelable(affirmTrackOrder(), i14);
        parcel.writeList(affirmTrackProducts());
    }
}
