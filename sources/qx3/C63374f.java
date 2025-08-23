package qx3;

import java.io.IOException;
import org.msgpack.core.MessagePacker;
import px3.EnumC61563w;
import px3.InterfaceC61546f;
import px3.InterfaceC61547g;
import px3.InterfaceC61548h;
import px3.InterfaceC61549i;
import px3.InterfaceC61550j;
import px3.InterfaceC61551k;
import px3.InterfaceC61552l;
import px3.InterfaceC61554n;
import px3.InterfaceC61561u;

/* compiled from: ImmutableBooleanValueImpl.java */
/* renamed from: qx3.f */
/* loaded from: classes11.dex */
public class C63374f extends AbstractC63370b implements InterfaceC61548h {

    /* renamed from: e */
    public static final InterfaceC61548h f252597e = new C63374f(true);

    /* renamed from: f */
    public static final InterfaceC61548h f252598f = new C63374f(false);

    /* renamed from: d */
    public final boolean f252599d;

    public C63374f(boolean z14) {
        this.f252599d = z14;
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

    @Override // px3.InterfaceC61543c
    /* renamed from: J */
    public boolean mo192228J() {
        return this.f252599d;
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
    /* renamed from: S */
    public /* bridge */ /* synthetic */ InterfaceC61549i mo192254v() {
        return super.mo192254v();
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
        return interfaceC61561u.mo192237A() && this.f252599d == interfaceC61561u.mo192239C().mo192228J();
    }

    public int hashCode() {
        return this.f252599d ? 1231 : 1237;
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
        messagePacker.packBoolean(this.f252599d);
    }

    @Override // px3.InterfaceC61561u
    /* renamed from: t */
    public EnumC61563w mo192253t() {
        return EnumC61563w.BOOLEAN;
    }

    @Override // px3.InterfaceC61561u
    public String toJson() {
        return Boolean.toString(this.f252599d);
    }

    public String toString() {
        return toJson();
    }

    @Override // qx3.AbstractC63370b, px3.InterfaceC61561u
    /* renamed from: y */
    public /* bridge */ /* synthetic */ boolean mo192256y() {
        return super.mo192256y();
    }

    @Override // qx3.AbstractC63370b, px3.InterfaceC61561u
    /* renamed from: R */
    public InterfaceC61548h mo192239C() {
        return this;
    }
}
