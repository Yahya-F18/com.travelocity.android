package com.google.crypto.tink.shaded.protobuf;

import java.io.IOException;

/* loaded from: classes10.dex */
public class InvalidProtocolBufferException extends IOException {
    private static final long serialVersionUID = -1616151763072450476L;

    /* renamed from: d */
    public InterfaceC19266q0 f63433d;

    public static class InvalidWireTypeException extends InvalidProtocolBufferException {
        private static final long serialVersionUID = 3283890091615336259L;

        public InvalidWireTypeException(String str) {
            super(str);
        }
    }

    public InvalidProtocolBufferException(String str) {
        super(str);
        this.f63433d = null;
    }

    /* renamed from: a */
    public static InvalidProtocolBufferException m52392a() {
        return new InvalidProtocolBufferException("Protocol message end-group tag did not match expected tag.");
    }

    /* renamed from: b */
    public static InvalidProtocolBufferException m52393b() {
        return new InvalidProtocolBufferException("Protocol message contained an invalid tag (zero).");
    }

    /* renamed from: c */
    public static InvalidProtocolBufferException m52394c() {
        return new InvalidProtocolBufferException("Protocol message had invalid UTF-8.");
    }

    /* renamed from: d */
    public static InvalidWireTypeException m52395d() {
        return new InvalidWireTypeException("Protocol message tag had invalid wire type.");
    }

    /* renamed from: e */
    public static InvalidProtocolBufferException m52396e() {
        return new InvalidProtocolBufferException("CodedInputStream encountered a malformed varint.");
    }

    /* renamed from: f */
    public static InvalidProtocolBufferException m52397f() {
        return new InvalidProtocolBufferException("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
    }

    /* renamed from: g */
    public static InvalidProtocolBufferException m52398g() {
        return new InvalidProtocolBufferException("Failed to parse the message.");
    }

    /* renamed from: h */
    public static InvalidProtocolBufferException m52399h() {
        return new InvalidProtocolBufferException("Protocol message had too many levels of nesting.  May be malicious.  Use CodedInputStream.setRecursionLimit() to increase the depth limit.");
    }

    /* renamed from: j */
    public static InvalidProtocolBufferException m52400j() {
        return new InvalidProtocolBufferException("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
    }

    /* renamed from: i */
    public InvalidProtocolBufferException m52401i(InterfaceC19266q0 interfaceC19266q0) {
        this.f63433d = interfaceC19266q0;
        return this;
    }
}
