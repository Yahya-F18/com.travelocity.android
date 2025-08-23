package com.google.crypto.tink.shaded.protobuf;

import java.util.List;

/* loaded from: classes10.dex */
public class UninitializedMessageException extends RuntimeException {
    private static final long serialVersionUID = -7466929953374883507L;

    /* renamed from: d */
    public final List<String> f63434d;

    public UninitializedMessageException(InterfaceC19266q0 interfaceC19266q0) {
        super("Message was missing required fields.  (Lite runtime could not determine which fields were missing).");
        this.f63434d = null;
    }

    /* renamed from: a */
    public InvalidProtocolBufferException m52402a() {
        return new InvalidProtocolBufferException(getMessage());
    }
}
