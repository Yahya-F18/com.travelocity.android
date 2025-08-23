package com.affirm.android.model;

import com.affirm.android.model.AffirmTrack;
import java.util.List;

/* renamed from: com.affirm.android.model.$$AutoValue_AffirmTrack, reason: invalid class name */
/* loaded from: classes12.dex */
abstract class C$$AutoValue_AffirmTrack extends AffirmTrack {
    private final AffirmTrackOrder affirmTrackOrder;
    private final List<AffirmTrackProduct> affirmTrackProducts;

    /* compiled from: $$AutoValue_AffirmTrack.java */
    /* renamed from: com.affirm.android.model.$$AutoValue_AffirmTrack$Builder */
    public static class Builder extends AffirmTrack.Builder {
        private AffirmTrackOrder affirmTrackOrder;
        private List<AffirmTrackProduct> affirmTrackProducts;

        @Override // com.affirm.android.model.AffirmTrack.Builder
        public AffirmTrack build() {
            String str = "";
            if (this.affirmTrackOrder == null) {
                str = " affirmTrackOrder";
            }
            if (this.affirmTrackProducts == null) {
                str = str + " affirmTrackProducts";
            }
            if (str.isEmpty()) {
                return new AutoValue_AffirmTrack(this.affirmTrackOrder, this.affirmTrackProducts);
            }
            throw new IllegalStateException("Missing required properties:" + str);
        }

        @Override // com.affirm.android.model.AffirmTrack.Builder
        public AffirmTrack.Builder setAffirmTrackOrder(AffirmTrackOrder affirmTrackOrder) {
            if (affirmTrackOrder == null) {
                throw new NullPointerException("Null affirmTrackOrder");
            }
            this.affirmTrackOrder = affirmTrackOrder;
            return this;
        }

        @Override // com.affirm.android.model.AffirmTrack.Builder
        public AffirmTrack.Builder setAffirmTrackProducts(List<AffirmTrackProduct> list) {
            if (list == null) {
                throw new NullPointerException("Null affirmTrackProducts");
            }
            this.affirmTrackProducts = list;
            return this;
        }
    }

    public C$$AutoValue_AffirmTrack(AffirmTrackOrder affirmTrackOrder, List<AffirmTrackProduct> list) {
        if (affirmTrackOrder == null) {
            throw new NullPointerException("Null affirmTrackOrder");
        }
        this.affirmTrackOrder = affirmTrackOrder;
        if (list == null) {
            throw new NullPointerException("Null affirmTrackProducts");
        }
        this.affirmTrackProducts = list;
    }

    @Override // com.affirm.android.model.AffirmTrack
    public AffirmTrackOrder affirmTrackOrder() {
        return this.affirmTrackOrder;
    }

    @Override // com.affirm.android.model.AffirmTrack
    public List<AffirmTrackProduct> affirmTrackProducts() {
        return this.affirmTrackProducts;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof AffirmTrack) {
            AffirmTrack affirmTrack = (AffirmTrack) obj;
            if (this.affirmTrackOrder.equals(affirmTrack.affirmTrackOrder()) && this.affirmTrackProducts.equals(affirmTrack.affirmTrackProducts())) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        return this.affirmTrackProducts.hashCode() ^ ((this.affirmTrackOrder.hashCode() ^ 1000003) * 1000003);
    }

    public String toString() {
        return "AffirmTrack{affirmTrackOrder=" + this.affirmTrackOrder + ", affirmTrackProducts=" + this.affirmTrackProducts + "}";
    }
}
