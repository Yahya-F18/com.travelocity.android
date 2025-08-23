package qx3;

import java.io.IOException;
import java.util.Arrays;
import org.msgpack.core.MessagePacker;
import px3.EnumC61563w;
import px3.InterfaceC61547g;
import px3.InterfaceC61561u;

/* compiled from: ImmutableBinaryValueImpl.java */
/* renamed from: qx3.e */
/* loaded from: classes11.dex */
public class C63373e extends AbstractC63369a implements InterfaceC61547g {
    public C63373e(byte[] bArr) {
        super(bArr);
    }

    @Override // px3.InterfaceC61561u
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof InterfaceC61561u)) {
            return false;
        }
        InterfaceC61561u interfaceC61561u = (InterfaceC61561u) obj;
        if (interfaceC61561u.mo192247b()) {
            return interfaceC61561u instanceof C63373e ? Arrays.equals(this.f252581d, ((C63373e) interfaceC61561u).f252581d) : Arrays.equals(this.f252581d, interfaceC61561u.mo192255w().mo192236l());
        }
        return false;
    }

    public int hashCode() {
        return Arrays.hashCode(this.f252581d);
    }

    @Override // px3.InterfaceC61561u
    /* renamed from: s */
    public void mo192252s(MessagePacker messagePacker) throws IOException {
        messagePacker.packBinaryHeader(this.f252581d.length);
        messagePacker.writePayload(this.f252581d);
    }

    @Override // px3.InterfaceC61561u
    /* renamed from: t */
    public EnumC61563w mo192253t() {
        return EnumC61563w.BINARY;
    }

    @Override // qx3.AbstractC63370b, px3.InterfaceC61561u
    /* renamed from: Q */
    public InterfaceC61547g mo192255w() {
        return this;
    }
}
