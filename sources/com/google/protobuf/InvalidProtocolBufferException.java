package com.google.protobuf;

import java.io.IOException;

/* loaded from: classes11.dex */
public class InvalidProtocolBufferException extends IOException {
    private static final long serialVersionUID = -1616151763072450476L;

    /* renamed from: d */
    public InterfaceC19513s0 f64342d;

    /* renamed from: e */
    public boolean f64343e;

    public static class InvalidWireTypeException extends InvalidProtocolBufferException {
        private static final long serialVersionUID = 3283890091615336259L;

        public InvalidWireTypeException(String str) {
            super(str);
        }
    }

    public InvalidProtocolBufferException(String str) {
        super(str);
        this.f64342d = null;
    }

    /* renamed from: b */
    public static InvalidProtocolBufferException m54134b() {
        return new InvalidProtocolBufferException("Protocol message end-group tag did not match expected tag.");
    }

    /* renamed from: c */
    public static InvalidProtocolBufferException m54135c() {
        return new InvalidProtocolBufferException("Protocol message contained an invalid tag (zero).");
    }

    /* renamed from: d */
    public static InvalidProtocolBufferException m54136d() {
        return new InvalidProtocolBufferException("Protocol message had invalid UTF-8.");
    }

    /* renamed from: e */
    public static InvalidWireTypeException m54137e() {
        return new InvalidWireTypeException("Protocol message tag had invalid wire type.");
    }

    /* renamed from: f */
    public static InvalidProtocolBufferException m54138f() {
        return new InvalidProtocolBufferException("CodedInputStream encountered a malformed varint.");
    }

    /* renamed from: g */
    public static InvalidProtocolBufferException m54139g() {
        return new InvalidProtocolBufferException("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
    }

    /* renamed from: h */
    public static InvalidProtocolBufferException m54140h() {
        return new InvalidProtocolBufferException("Failed to parse the message.");
    }

    /* renamed from: i */
    public static InvalidProtocolBufferException m54141i() {
        return new InvalidProtocolBufferException("Protocol message had too many levels of nesting.  May be malicious.  Use setRecursionLimit() to increase the recursion depth limit.");
    }

    /* renamed from: m */
    public static InvalidProtocolBufferException m54142m() {
        return new InvalidProtocolBufferException("Protocol message was too large.  May be malicious.  Use CodedInputStream.setSizeLimit() to increase the size limit.");
    }

    /* renamed from: n */
    public static InvalidProtocolBufferException m54143n() {
        return new InvalidProtocolBufferException("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
    }

    /* renamed from: a */
    public boolean m54144a() {
        return this.f64343e;
    }

    /* renamed from: j */
    public void m54145j() {
        this.f64343e = true;
    }

    /* renamed from: l */
    public InvalidProtocolBufferException m54146l(InterfaceC19513s0 interfaceC19513s0) {
        this.f64342d = interfaceC19513s0;
        return this;
    }

    public InvalidProtocolBufferException(IOException iOException) {
        super(iOException.getMessage(), iOException);
        this.f64342d = null;
    }
}
