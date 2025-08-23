package qx3;

import java.io.IOException;
import java.math.BigInteger;
import org.msgpack.core.MessageIntegerOverflowException;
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

/* compiled from: ImmutableBigIntegerValueImpl.java */
/* renamed from: qx3.d */
/* loaded from: classes11.dex */
public class C63372d extends AbstractC63370b implements InterfaceC61551k {

    /* renamed from: e */
    public static final BigInteger f252588e = BigInteger.valueOf(-128);

    /* renamed from: f */
    public static final BigInteger f252589f = BigInteger.valueOf(127);

    /* renamed from: g */
    public static final BigInteger f252590g = BigInteger.valueOf(-32768);

    /* renamed from: h */
    public static final BigInteger f252591h = BigInteger.valueOf(32767);

    /* renamed from: i */
    public static final BigInteger f252592i = BigInteger.valueOf(-2147483648L);

    /* renamed from: j */
    public static final BigInteger f252593j = BigInteger.valueOf(2147483647L);

    /* renamed from: k */
    public static final BigInteger f252594k = BigInteger.valueOf(Long.MIN_VALUE);

    /* renamed from: l */
    public static final BigInteger f252595l = BigInteger.valueOf(Long.MAX_VALUE);

    /* renamed from: d */
    public final BigInteger f252596d;

    public C63372d(BigInteger bigInteger) {
        this.f252596d = bigInteger;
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

    @Override // px3.InterfaceC61558r
    /* renamed from: G */
    public long mo192232G() {
        return this.f252596d.longValue();
    }

    @Override // px3.InterfaceC61558r
    /* renamed from: H */
    public BigInteger mo192233H() {
        return this.f252596d;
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
        if (!interfaceC61561u.mo192244L()) {
            return false;
        }
        return this.f252596d.equals(interfaceC61561u.mo192249n().mo192233H());
    }

    public int hashCode() {
        if (f252592i.compareTo(this.f252596d) <= 0 && this.f252596d.compareTo(f252593j) <= 0) {
            return (int) this.f252596d.longValue();
        }
        if (f252594k.compareTo(this.f252596d) > 0 || this.f252596d.compareTo(f252595l) > 0) {
            return this.f252596d.hashCode();
        }
        long jLongValue = this.f252596d.longValue();
        return (int) (jLongValue ^ (jLongValue >>> 32));
    }

    @Override // px3.InterfaceC61556p
    /* renamed from: j */
    public long mo192229j() {
        if (mo192230m()) {
            return this.f252596d.longValue();
        }
        throw new MessageIntegerOverflowException(this.f252596d);
    }

    @Override // px3.InterfaceC61556p
    /* renamed from: m */
    public boolean mo192230m() {
        return this.f252596d.compareTo(f252594k) >= 0 && this.f252596d.compareTo(f252595l) <= 0;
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
        messagePacker.packBigInteger(this.f252596d);
    }

    @Override // px3.InterfaceC61561u
    /* renamed from: t */
    public EnumC61563w mo192253t() {
        return EnumC61563w.INTEGER;
    }

    @Override // px3.InterfaceC61561u
    public String toJson() {
        return this.f252596d.toString();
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
    /* renamed from: U */
    public InterfaceC61551k mo192249n() {
        return this;
    }
}
