package qx3;

import java.io.IOException;
import java.util.Arrays;
import org.msgpack.core.MessagePacker;
import px3.EnumC61563w;
import px3.InterfaceC61544d;
import px3.InterfaceC61546f;
import px3.InterfaceC61547g;
import px3.InterfaceC61548h;
import px3.InterfaceC61549i;
import px3.InterfaceC61550j;
import px3.InterfaceC61551k;
import px3.InterfaceC61552l;
import px3.InterfaceC61554n;
import px3.InterfaceC61561u;

/* compiled from: ImmutableExtensionValueImpl.java */
/* renamed from: qx3.h */
/* loaded from: classes11.dex */
public class C63376h extends AbstractC63370b implements InterfaceC61549i {

    /* renamed from: d */
    public final byte f252601d;

    /* renamed from: e */
    public final byte[] f252602e;

    public C63376h(byte b14, byte[] bArr) {
        this.f252601d = b14;
        this.f252602e = bArr;
    }

    @Override // qx3.AbstractC63370b, px3.InterfaceC61561u
    /* renamed from: A */
    public /* bridge */ /* synthetic */ boolean mo192237A() {
        return super.mo192237A();
    }

    @Override // qx3.AbstractC63370b, px3.InterfaceC61561u
    /* renamed from: E */
    public /* bridge */ /* synthetic */ boolean mo192241E() {
        return super.mo192241E();
    }

    @Override // qx3.AbstractC63370b, px3.InterfaceC61561u
    /* renamed from: F */
    public /* bridge */ /* synthetic */ boolean mo192242F() {
        return super.mo192242F();
    }

    @Override // qx3.AbstractC63370b, px3.InterfaceC61561u
    /* renamed from: K */
    public /* bridge */ /* synthetic */ boolean mo192243K() {
        return super.mo192243K();
    }

    @Override // qx3.AbstractC63370b, px3.InterfaceC61561u
    /* renamed from: L */
    public /* bridge */ /* synthetic */ boolean mo192244L() {
        return super.mo192244L();
    }

    @Override // qx3.AbstractC63370b, px3.InterfaceC61561u
    /* renamed from: M */
    public /* bridge */ /* synthetic */ boolean mo192245M() {
        return super.mo192245M();
    }

    @Override // qx3.AbstractC63370b
    /* renamed from: P */
    public /* bridge */ /* synthetic */ InterfaceC61546f mo192240D() {
        return super.mo192240D();
    }

    @Override // qx3.AbstractC63370b
    /* renamed from: Q */
    public /* bridge */ /* synthetic */ InterfaceC61547g mo192255w() {
        return super.mo192255w();
    }

    @Override // qx3.AbstractC63370b
    /* renamed from: R */
    public /* bridge */ /* synthetic */ InterfaceC61548h mo192239C() {
        return super.mo192239C();
    }

    @Override // qx3.AbstractC63370b
    /* renamed from: T */
    public /* bridge */ /* synthetic */ InterfaceC61550j mo192246N() {
        return super.mo192246N();
    }

    @Override // qx3.AbstractC63370b
    /* renamed from: U */
    public /* bridge */ /* synthetic */ InterfaceC61551k mo192249n() {
        return super.mo192249n();
    }

    @Override // qx3.AbstractC63370b
    /* renamed from: V */
    public /* bridge */ /* synthetic */ InterfaceC61552l mo192248i() {
        return super.mo192248i();
    }

    @Override // qx3.AbstractC63370b
    /* renamed from: W */
    public /* bridge */ /* synthetic */ InterfaceC61554n mo192238B() {
        return super.mo192238B();
    }

    @Override // qx3.AbstractC63370b, px3.InterfaceC61561u
    /* renamed from: b */
    public /* bridge */ /* synthetic */ boolean mo192247b() {
        return super.mo192247b();
    }

    @Override // px3.InterfaceC61561u
    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof InterfaceC61561u)) {
            return false;
        }
        InterfaceC61561u interfaceC61561u = (InterfaceC61561u) obj;
        if (!interfaceC61561u.mo192243K()) {
            return false;
        }
        InterfaceC61544d interfaceC61544dMo192254v = interfaceC61561u.mo192254v();
        return this.f252601d == interfaceC61544dMo192254v.getType() && Arrays.equals(this.f252602e, interfaceC61544dMo192254v.getData());
    }

    @Override // px3.InterfaceC61544d
    public byte[] getData() {
        return this.f252602e;
    }

    @Override // px3.InterfaceC61544d
    public byte getType() {
        return this.f252601d;
    }

    public int hashCode() {
        int i14 = this.f252601d + 31;
        for (byte b14 : this.f252602e) {
            i14 = (i14 * 31) + b14;
        }
        return i14;
    }

    @Override // qx3.AbstractC63370b, px3.InterfaceC61561u
    /* renamed from: o */
    public /* bridge */ /* synthetic */ boolean mo192250o() {
        return super.mo192250o();
    }

    @Override // qx3.AbstractC63370b, px3.InterfaceC61561u
    /* renamed from: q */
    public /* bridge */ /* synthetic */ boolean mo192251q() {
        return super.mo192251q();
    }

    @Override // px3.InterfaceC61561u
    /* renamed from: s */
    public void mo192252s(MessagePacker messagePacker) throws IOException {
        messagePacker.packExtensionTypeHeader(this.f252601d, this.f252602e.length);
        messagePacker.writePayload(this.f252602e);
    }

    @Override // px3.InterfaceC61561u
    /* renamed from: t */
    public EnumC61563w mo192253t() {
        return EnumC61563w.EXTENSION;
    }

    @Override // px3.InterfaceC61561u
    public String toJson() {
        StringBuilder sb4 = new StringBuilder();
        sb4.append('[');
        sb4.append(Byte.toString(this.f252601d));
        sb4.append(",\"");
        for (byte b14 : this.f252602e) {
            sb4.append(Integer.toString(b14, 16));
        }
        sb4.append("\"]");
        return sb4.toString();
    }

    public String toString() {
        StringBuilder sb4 = new StringBuilder();
        sb4.append('(');
        sb4.append(Byte.toString(this.f252601d));
        sb4.append(",0x");
        for (byte b14 : this.f252602e) {
            sb4.append(Integer.toString(b14, 16));
        }
        sb4.append(")");
        return sb4.toString();
    }

    @Override // qx3.AbstractC63370b, px3.InterfaceC61561u
    /* renamed from: y */
    public /* bridge */ /* synthetic */ boolean mo192256y() {
        return super.mo192256y();
    }

    @Override // qx3.AbstractC63370b, px3.InterfaceC61561u
    /* renamed from: S */
    public InterfaceC61549i mo192254v() {
        return this;
    }
}
