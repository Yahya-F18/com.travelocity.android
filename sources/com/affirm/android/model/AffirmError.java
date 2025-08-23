package com.affirm.android.model;

import androidx.annotation.NonNull;
import com.affirm.android.model.AutoValue_AffirmError;
import com.google.gson.AbstractC19444v;
import com.google.gson.C19427e;
import java.util.List;
import np3.InterfaceC55851c;

/* loaded from: classes12.dex */
public abstract class AffirmError {
    public static AbstractC19444v<AffirmError> typeAdapter(C19427e c19427e) {
        return new AutoValue_AffirmError.GsonTypeAdapter(c19427e);
    }

    public abstract String code();

    public abstract String field();

    public abstract List<String> fields();

    public abstract String message();

    @InterfaceC55851c("status_code")
    public abstract Integer status();

    @NonNull
    public String toString() {
        StringBuilder sb4 = new StringBuilder("Affirm error message: ");
        if (message() != null) {
            sb4.append(message());
        }
        if (status() != null) {
            sb4.append(", status_code: ");
            sb4.append(status());
        }
        if (field() != null) {
            sb4.append(", field: ");
            sb4.append(field());
        }
        if (fields() != null) {
            sb4.append(", fields: ");
            sb4.append(fields());
        }
        if (code() != null) {
            sb4.append(", code: ");
            sb4.append(code());
        }
        if (type() != null) {
            sb4.append(", type: ");
            sb4.append(type());
        }
        return sb4.toString();
    }

    public abstract String type();
}
