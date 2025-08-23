package com.facebook;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: FacebookGraphResponseException.kt */
@Metadata(m122959d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\u0018\u00002\u00020\u0001B\u001b\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\b\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\b\u0010\tR\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\n\u0010\u000b\u001a\u0004\b\f\u0010\r¨\u0006\u000e"}, m122960d2 = {"Lcom/facebook/FacebookGraphResponseException;", "Lcom/facebook/FacebookException;", "Lcom/facebook/b0;", "graphResponse", "", "errorMessage", "<init>", "(Lcom/facebook/b0;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "e", "Lcom/facebook/b0;", "getGraphResponse", "()Lcom/facebook/b0;", "facebook-core_release"}, m122961k = 1, m122962mv = {1, 5, 1}, m122964xi = 48)
/* loaded from: classes7.dex */
public final class FacebookGraphResponseException extends FacebookException {

    /* renamed from: e, reason: from kotlin metadata */
    public final C18593b0 graphResponse;

    public FacebookGraphResponseException(C18593b0 c18593b0, String str) {
        super(str);
        this.graphResponse = c18593b0;
    }

    @Override // com.facebook.FacebookException, java.lang.Throwable
    @NotNull
    public String toString() {
        C18593b0 c18593b0 = this.graphResponse;
        FacebookRequestError error = c18593b0 == null ? null : c18593b0.getError();
        StringBuilder sb4 = new StringBuilder();
        sb4.append("{FacebookGraphResponseException: ");
        String message = getMessage();
        if (message != null) {
            sb4.append(message);
            sb4.append(" ");
        }
        if (error != null) {
            sb4.append("httpResponseCode: ");
            sb4.append(error.getRequestStatusCode());
            sb4.append(", facebookErrorCode: ");
            sb4.append(error.getErrorCode());
            sb4.append(", facebookErrorType: ");
            sb4.append(error.getErrorType());
            sb4.append(", message: ");
            sb4.append(error.m48692c());
            sb4.append("}");
        }
        String string = sb4.toString();
        Intrinsics.checkNotNullExpressionValue(string, "errorStringBuilder.toString()");
        return string;
    }
}
