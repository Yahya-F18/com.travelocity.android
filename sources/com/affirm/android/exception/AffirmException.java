package com.affirm.android.exception;

import androidx.annotation.NonNull;
import com.affirm.android.model.AffirmError;

/* loaded from: classes12.dex */
public abstract class AffirmException extends Exception {
    protected static final long serialVersionUID = 1;
    private final AffirmError affirmError;
    private final String requestId;
    private final Integer statusCode;

    public AffirmException(String str, String str2, Integer num) {
        this((AffirmError) null, str, str2, num);
    }

    public AffirmError getAffirmError() {
        return this.affirmError;
    }

    public String getRequestId() {
        return this.requestId;
    }

    public Integer getStatusCode() {
        return this.statusCode;
    }

    @Override // java.lang.Throwable
    @NonNull
    public String toString() {
        String str;
        if (this.requestId != null) {
            str = ", request-id: " + this.requestId;
        } else {
            str = "";
        }
        String str2 = super.toString() + str;
        if (this.affirmError == null) {
            return str2;
        }
        return str2 + ", " + this.affirmError.toString();
    }

    public AffirmException(AffirmError affirmError, String str, String str2, Integer num) {
        this(affirmError, str, str2, num, null);
    }

    public AffirmException(String str, String str2, Integer num, Throwable th4) {
        this(null, str, str2, num, th4);
    }

    public AffirmException(AffirmError affirmError, String str, String str2, Integer num, Throwable th4) {
        super(str, th4);
        this.affirmError = affirmError;
        this.statusCode = num;
        this.requestId = str2;
    }
}
