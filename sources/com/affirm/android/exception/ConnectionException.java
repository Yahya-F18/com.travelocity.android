package com.affirm.android.exception;

/* loaded from: classes12.dex */
public class ConnectionException extends AffirmException {
    public ConnectionException(String str) {
        this(str, null);
    }

    public ConnectionException(String str, Throwable th4) {
        super(null, str, null, 0, th4);
    }
}
