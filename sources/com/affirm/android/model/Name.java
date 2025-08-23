package com.affirm.android.model;

import android.os.Parcelable;
import com.affirm.android.model.C$$AutoValue_Name;
import com.affirm.android.model.C$AutoValue_Name;
import com.google.gson.AbstractC19444v;
import com.google.gson.C19427e;

/* loaded from: classes12.dex */
public abstract class Name implements Parcelable {

    public static abstract class Builder {
        public abstract Name build();

        public abstract Builder setFull(String str);
    }

    public static Builder builder() {
        return new C$$AutoValue_Name.Builder();
    }

    public static AbstractC19444v<Name> typeAdapter(C19427e c19427e) {
        return new C$AutoValue_Name.GsonTypeAdapter(c19427e);
    }

    public abstract String full();
}
