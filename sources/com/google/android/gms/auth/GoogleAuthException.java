package com.google.android.gms.auth;

import androidx.annotation.NonNull;

/* compiled from: com.google.android.gms:play-services-auth-base@@18.0.10 */
/* loaded from: classes10.dex */
public class GoogleAuthException extends Exception {
    public GoogleAuthException() {
    }

    public GoogleAuthException(String str) {
        super(str);
    }

    public GoogleAuthException(String str, @NonNull Throwable th4) {
        super(str, th4);
    }

    public GoogleAuthException(@NonNull Throwable th4) {
        super(th4);
    }
}
