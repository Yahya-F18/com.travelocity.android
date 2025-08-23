package com.google.protobuf;

import java.io.IOException;

/* compiled from: MessageLite.java */
/* renamed from: com.google.protobuf.s0 */
/* loaded from: classes11.dex */
public interface InterfaceC19513s0 extends InterfaceC19516t0 {

    /* compiled from: MessageLite.java */
    /* renamed from: com.google.protobuf.s0$a */
    public interface a extends InterfaceC19516t0, Cloneable {
        InterfaceC19513s0 build();

        InterfaceC19513s0 buildPartial();

        a mergeFrom(AbstractC19482i abstractC19482i, C19500o c19500o) throws IOException;

        a mergeFrom(InterfaceC19513s0 interfaceC19513s0);
    }

    InterfaceC19463b1<? extends InterfaceC19513s0> getParserForType();

    int getSerializedSize();

    a newBuilderForType();

    a toBuilder();

    byte[] toByteArray();

    AbstractC19479h toByteString();

    void writeTo(CodedOutputStream codedOutputStream) throws IOException;
}
