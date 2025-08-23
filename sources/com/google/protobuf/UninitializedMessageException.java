package com.google.protobuf;

import java.util.List;

/* loaded from: classes11.dex */
public class UninitializedMessageException extends RuntimeException {
    private static final long serialVersionUID = -7466929953374883507L;

    /* renamed from: d */
    public final List<String> f64344d;

    public UninitializedMessageException(InterfaceC19513s0 interfaceC19513s0) {
        super("Message was missing required fields.  (Lite runtime could not determine which fields were missing).");
        this.f64344d = null;
    }

    /* renamed from: a */
    public InvalidProtocolBufferException m54147a() {
        return new InvalidProtocolBufferException(getMessage());
    }
}
