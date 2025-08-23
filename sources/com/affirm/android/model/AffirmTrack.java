package com.affirm.android.model;

import android.os.Parcelable;
import com.affirm.android.model.C$$AutoValue_AffirmTrack;
import com.affirm.android.model.C$AutoValue_AffirmTrack;
import com.google.gson.AbstractC19444v;
import com.google.gson.C19427e;
import java.util.List;

/* loaded from: classes12.dex */
public abstract class AffirmTrack implements Parcelable {

    public static abstract class Builder {
        public abstract AffirmTrack build();

        public abstract Builder setAffirmTrackOrder(AffirmTrackOrder affirmTrackOrder);

        public abstract Builder setAffirmTrackProducts(List<AffirmTrackProduct> list);
    }

    public static Builder builder() {
        return new C$$AutoValue_AffirmTrack.Builder();
    }

    public static AbstractC19444v<AffirmTrack> typeAdapter(C19427e c19427e) {
        return new C$AutoValue_AffirmTrack.GsonTypeAdapter(c19427e);
    }

    public abstract AffirmTrackOrder affirmTrackOrder();

    public abstract List<AffirmTrackProduct> affirmTrackProducts();
}
