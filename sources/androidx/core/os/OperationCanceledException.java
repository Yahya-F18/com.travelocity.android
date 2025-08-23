package androidx.core.os;

import p397l3.C42821d;

/* loaded from: classes.dex */
public class OperationCanceledException extends RuntimeException {
    public OperationCanceledException() {
        this(null);
    }

    public OperationCanceledException(String str) {
        super(C42821d.m135049e(str, "The operation has been canceled."));
    }
}
