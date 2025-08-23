package kotlin.reflect.jvm.internal.impl.protobuf;

import java.io.IOException;

/* loaded from: classes11.dex */
public class InvalidProtocolBufferException extends IOException {

    /* renamed from: d */
    public MessageLite f163043d;

    public InvalidProtocolBufferException(String str) {
        super(str);
        this.f163043d = null;
    }

    /* renamed from: b */
    public static InvalidProtocolBufferException m128171b() {
        return new InvalidProtocolBufferException("Protocol message end-group tag did not match expected tag.");
    }

    /* renamed from: c */
    public static InvalidProtocolBufferException m128172c() {
        return new InvalidProtocolBufferException("Protocol message contained an invalid tag (zero).");
    }

    /* renamed from: d */
    public static InvalidProtocolBufferException m128173d() {
        return new InvalidProtocolBufferException("Protocol message had invalid UTF-8.");
    }

    /* renamed from: e */
    public static InvalidProtocolBufferException m128174e() {
        return new InvalidProtocolBufferException("Protocol message tag had invalid wire type.");
    }

    /* renamed from: f */
    public static InvalidProtocolBufferException m128175f() {
        return new InvalidProtocolBufferException("CodedInputStream encountered a malformed varint.");
    }

    /* renamed from: g */
    public static InvalidProtocolBufferException m128176g() {
        return new InvalidProtocolBufferException("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
    }

    /* renamed from: h */
    public static InvalidProtocolBufferException m128177h() {
        return new InvalidProtocolBufferException("Protocol message had too many levels of nesting.  May be malicious.  Use CodedInputStream.setRecursionLimit() to increase the depth limit.");
    }

    /* renamed from: j */
    public static InvalidProtocolBufferException m128178j() {
        return new InvalidProtocolBufferException("Protocol message was too large.  May be malicious.  Use CodedInputStream.setSizeLimit() to increase the size limit.");
    }

    /* renamed from: l */
    public static InvalidProtocolBufferException m128179l() {
        return new InvalidProtocolBufferException("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either than the input has been truncated or that an embedded message misreported its own length.");
    }

    /* renamed from: a */
    public MessageLite m128180a() {
        return this.f163043d;
    }

    /* renamed from: i */
    public InvalidProtocolBufferException m128181i(MessageLite messageLite) {
        this.f163043d = messageLite;
        return this;
    }
}
