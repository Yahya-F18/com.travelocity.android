package qx3;

import java.io.IOException;
import java.util.Arrays;
import org.msgpack.core.MessagePacker;
import px3.EnumC61563w;
import px3.InterfaceC61554n;
import px3.InterfaceC61561u;

/* compiled from: ImmutableStringValueImpl.java */
/* renamed from: qx3.l */
/* loaded from: classes11.dex */
public class C63380l extends AbstractC63369a implements InterfaceC61554n {
    public C63380l(byte[] bArr) {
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
        if (interfaceC61561u.mo192250o()) {
            return interfaceC61561u instanceof C63380l ? Arrays.equals(this.f252581d, ((C63380l) interfaceC61561u).f252581d) : Arrays.equals(this.f252581d, interfaceC61561u.mo192238B().mo192236l());
        }
        return false;
    }

    public int hashCode() {
        return Arrays.hashCode(this.f252581d);
    }

    @Override // px3.InterfaceC61561u
    /* renamed from: s */
    public void mo192252s(MessagePacker messagePacker) throws IOException {
        messagePacker.packRawStringHeader(this.f252581d.length);
        messagePacker.writePayload(this.f252581d);
    }

    @Override // px3.InterfaceC61561u
    /* renamed from: t */
    public EnumC61563w mo192253t() {
        return EnumC61563w.STRING;
    }

    public C63380l(String str) {
        super(str);
    }

    @Override // qx3.AbstractC63370b, px3.InterfaceC61561u
    /* renamed from: W */
    public InterfaceC61554n mo192238B() {
        return this;
    }
}
