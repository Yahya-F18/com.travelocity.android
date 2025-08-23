package qx3;

import java.io.IOException;
import java.util.AbstractMap;
import java.util.AbstractSet;
import java.util.Iterator;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.Set;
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

/* compiled from: ImmutableMapValueImpl.java */
/* renamed from: qx3.j */
/* loaded from: classes11.dex */
public class C63378j extends AbstractC63370b implements InterfaceC61552l {

    /* renamed from: e */
    public static final C63378j f252604e = new C63378j(new InterfaceC61561u[0]);

    /* renamed from: d */
    public final InterfaceC61561u[] f252605d;

    /* compiled from: ImmutableMapValueImpl.java */
    /* renamed from: qx3.j$a */
    public static class a extends AbstractSet<Map.Entry<InterfaceC61561u, InterfaceC61561u>> {

        /* renamed from: d */
        public final InterfaceC61561u[] f252606d;

        public a(InterfaceC61561u[] interfaceC61561uArr) {
            this.f252606d = interfaceC61561uArr;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
        public Iterator<Map.Entry<InterfaceC61561u, InterfaceC61561u>> iterator() {
            return new b(this.f252606d);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public int size() {
            return this.f252606d.length / 2;
        }
    }

    /* compiled from: ImmutableMapValueImpl.java */
    /* renamed from: qx3.j$b */
    public static class b implements Iterator<Map.Entry<InterfaceC61561u, InterfaceC61561u>> {

        /* renamed from: d */
        public final InterfaceC61561u[] f252607d;

        /* renamed from: e */
        public int f252608e = 0;

        public b(InterfaceC61561u[] interfaceC61561uArr) {
            this.f252607d = interfaceC61561uArr;
        }

        @Override // java.util.Iterator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public Map.Entry<InterfaceC61561u, InterfaceC61561u> next() {
            int i14 = this.f252608e;
            InterfaceC61561u[] interfaceC61561uArr = this.f252607d;
            if (i14 >= interfaceC61561uArr.length) {
                throw new NoSuchElementException();
            }
            AbstractMap.SimpleImmutableEntry simpleImmutableEntry = new AbstractMap.SimpleImmutableEntry(interfaceC61561uArr[i14], interfaceC61561uArr[i14 + 1]);
            this.f252608e += 2;
            return simpleImmutableEntry;
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this.f252608e < this.f252607d.length;
        }

        @Override // java.util.Iterator
        public void remove() {
            throw new UnsupportedOperationException();
        }
    }

    /* compiled from: ImmutableMapValueImpl.java */
    /* renamed from: qx3.j$c */
    public static class c extends AbstractMap<InterfaceC61561u, InterfaceC61561u> {

        /* renamed from: d */
        public final InterfaceC61561u[] f252609d;

        public c(InterfaceC61561u[] interfaceC61561uArr) {
            this.f252609d = interfaceC61561uArr;
        }

        @Override // java.util.AbstractMap, java.util.Map
        public Set<Map.Entry<InterfaceC61561u, InterfaceC61561u>> entrySet() {
            return new a(this.f252609d);
        }
    }

    public C63378j(InterfaceC61561u[] interfaceC61561uArr) {
        this.f252605d = interfaceC61561uArr;
    }

    /* renamed from: X */
    public static void m197079X(StringBuilder sb4, InterfaceC61561u interfaceC61561u) {
        if (interfaceC61561u.mo192241E()) {
            sb4.append(interfaceC61561u.toJson());
        } else {
            AbstractC63369a.m197064X(sb4, interfaceC61561u.toString());
        }
    }

    /* renamed from: Y */
    private static void m197080Y(StringBuilder sb4, InterfaceC61561u interfaceC61561u) {
        if (interfaceC61561u.mo192241E()) {
            sb4.append(interfaceC61561u.toJson());
        } else {
            sb4.append(interfaceC61561u.toString());
        }
    }

    /* renamed from: Z */
    public static InterfaceC61552l m197081Z() {
        return f252604e;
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
    /* renamed from: W */
    public /* bridge */ /* synthetic */ InterfaceC61554n mo192238B() {
        return super.mo192238B();
    }

    @Override // qx3.AbstractC63370b, px3.InterfaceC61561u
    /* renamed from: b */
    public /* bridge */ /* synthetic */ boolean mo192247b() {
        return super.mo192247b();
    }

    @Override // px3.InterfaceC61557q
    public Set<Map.Entry<InterfaceC61561u, InterfaceC61561u>> entrySet() {
        return new a(this.f252605d);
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
        if (!interfaceC61561u.mo192245M()) {
            return false;
        }
        return mo192231p().equals(interfaceC61561u.mo192248i().mo192231p());
    }

    public int hashCode() {
        int i14 = 0;
        int iHashCode = 0;
        while (true) {
            InterfaceC61561u[] interfaceC61561uArr = this.f252605d;
            if (i14 >= interfaceC61561uArr.length) {
                return iHashCode;
            }
            iHashCode += interfaceC61561uArr[i14].hashCode() ^ this.f252605d[i14 + 1].hashCode();
            i14 += 2;
        }
    }

    @Override // qx3.AbstractC63370b, px3.InterfaceC61561u
    /* renamed from: o */
    public /* bridge */ /* synthetic */ boolean mo192250o() {
        return super.mo192250o();
    }

    @Override // px3.InterfaceC61557q
    /* renamed from: p */
    public Map<InterfaceC61561u, InterfaceC61561u> mo192231p() {
        return new c(this.f252605d);
    }

    @Override // qx3.AbstractC63370b, px3.InterfaceC61561u
    /* renamed from: q */
    public /* bridge */ /* synthetic */ boolean mo192251q() {
        return super.mo192251q();
    }

    @Override // px3.InterfaceC61561u
    /* renamed from: s */
    public void mo192252s(MessagePacker messagePacker) throws IOException {
        messagePacker.packMapHeader(this.f252605d.length / 2);
        int i14 = 0;
        while (true) {
            InterfaceC61561u[] interfaceC61561uArr = this.f252605d;
            if (i14 >= interfaceC61561uArr.length) {
                return;
            }
            interfaceC61561uArr[i14].mo192252s(messagePacker);
            i14++;
        }
    }

    @Override // px3.InterfaceC61561u
    /* renamed from: t */
    public EnumC61563w mo192253t() {
        return EnumC61563w.MAP;
    }

    @Override // px3.InterfaceC61561u
    public String toJson() {
        if (this.f252605d.length == 0) {
            return "{}";
        }
        StringBuilder sb4 = new StringBuilder();
        sb4.append("{");
        m197079X(sb4, this.f252605d[0]);
        sb4.append(":");
        sb4.append(this.f252605d[1].toJson());
        for (int i14 = 2; i14 < this.f252605d.length; i14 += 2) {
            sb4.append(",");
            m197079X(sb4, this.f252605d[i14]);
            sb4.append(":");
            sb4.append(this.f252605d[i14 + 1].toJson());
        }
        sb4.append("}");
        return sb4.toString();
    }

    public String toString() {
        if (this.f252605d.length == 0) {
            return "{}";
        }
        StringBuilder sb4 = new StringBuilder();
        sb4.append("{");
        m197080Y(sb4, this.f252605d[0]);
        sb4.append(":");
        m197080Y(sb4, this.f252605d[1]);
        for (int i14 = 2; i14 < this.f252605d.length; i14 += 2) {
            sb4.append(",");
            m197080Y(sb4, this.f252605d[i14]);
            sb4.append(":");
            m197080Y(sb4, this.f252605d[i14 + 1]);
        }
        sb4.append("}");
        return sb4.toString();
    }

    @Override // qx3.AbstractC63370b, px3.InterfaceC61561u
    /* renamed from: y */
    public /* bridge */ /* synthetic */ boolean mo192256y() {
        return super.mo192256y();
    }

    @Override // qx3.AbstractC63370b, px3.InterfaceC61561u
    /* renamed from: V */
    public InterfaceC61552l mo192248i() {
        return this;
    }
}
