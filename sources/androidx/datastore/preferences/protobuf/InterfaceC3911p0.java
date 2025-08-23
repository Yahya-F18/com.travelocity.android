package androidx.datastore.preferences.protobuf;

import java.io.IOException;

/* compiled from: MessageLite.java */
/* renamed from: androidx.datastore.preferences.protobuf.p0 */
/* loaded from: classes.dex */
public interface InterfaceC3911p0 extends InterfaceC3914q0 {

    /* compiled from: MessageLite.java */
    /* renamed from: androidx.datastore.preferences.protobuf.p0$a */
    public interface a extends InterfaceC3914q0, Cloneable {
        /* renamed from: b */
        a mo17077b(InterfaceC3911p0 interfaceC3911p0);

        InterfaceC3911p0 build();

        InterfaceC3911p0 buildPartial();
    }

    /* renamed from: a */
    void mo17661a(CodedOutputStream codedOutputStream) throws IOException;

    InterfaceC3930x0<? extends InterfaceC3911p0> getParserForType();

    int getSerializedSize();

    a newBuilderForType();

    a toBuilder();

    AbstractC3886h toByteString();
}
