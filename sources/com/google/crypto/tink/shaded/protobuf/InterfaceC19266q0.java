package com.google.crypto.tink.shaded.protobuf;

import java.io.IOException;

/* compiled from: MessageLite.java */
/* renamed from: com.google.crypto.tink.shaded.protobuf.q0 */
/* loaded from: classes10.dex */
public interface InterfaceC19266q0 extends InterfaceC19269r0 {

    /* compiled from: MessageLite.java */
    /* renamed from: com.google.crypto.tink.shaded.protobuf.q0$a */
    public interface a extends InterfaceC19269r0, Cloneable {
        /* renamed from: N0 */
        a mo52409N0(InterfaceC19266q0 interfaceC19266q0);

        InterfaceC19266q0 build();

        InterfaceC19266q0 buildPartial();
    }

    /* renamed from: a */
    void mo53016a(CodedOutputStream codedOutputStream) throws IOException;

    InterfaceC19285y0<? extends InterfaceC19266q0> getParserForType();

    int getSerializedSize();

    a newBuilderForType();

    a toBuilder();

    byte[] toByteArray();

    AbstractC19241i toByteString();
}
