package qx3;

import java.io.IOException;
import java.util.Arrays;
import java.util.Iterator;
import java.util.NoSuchElementException;
import okhttp3.HttpUrl;
import org.msgpack.core.MessagePacker;
import px3.EnumC61563w;
import px3.InterfaceC61541a;
import px3.InterfaceC61546f;
import px3.InterfaceC61547g;
import px3.InterfaceC61548h;
import px3.InterfaceC61549i;
import px3.InterfaceC61550j;
import px3.InterfaceC61551k;
import px3.InterfaceC61552l;
import px3.InterfaceC61554n;
import px3.InterfaceC61561u;

/* compiled from: ImmutableArrayValueImpl.java */
/* renamed from: qx3.c */
/* loaded from: classes11.dex */
public class C63371c extends AbstractC63370b implements InterfaceC61546f {

    /* renamed from: e */
    public static final C63371c f252584e = new C63371c(new InterfaceC61561u[0]);

    /* renamed from: d */
    public final InterfaceC61561u[] f252585d;

    /* compiled from: ImmutableArrayValueImpl.java */
    /* renamed from: qx3.c$a */
    public static class a implements Iterator<InterfaceC61561u> {

        /* renamed from: d */
        public final InterfaceC61561u[] f252586d;

        /* renamed from: e */
        public int f252587e = 0;

        public a(InterfaceC61561u[] interfaceC61561uArr) {
            this.f252586d = interfaceC61561uArr;
        }

        @Override // java.util.Iterator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public InterfaceC61561u next() {
            int i14 = this.f252587e;
            InterfaceC61561u[] interfaceC61561uArr = this.f252586d;
            if (i14 >= interfaceC61561uArr.length) {
                throw new NoSuchElementException();
            }
            this.f252587e = i14 + 1;
            return interfaceC61561uArr[i14];
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this.f252587e != this.f252586d.length;
        }

        @Override // java.util.Iterator
        public void remove() {
            throw new UnsupportedOperationException();
        }
    }

    public C63371c(InterfaceC61561u[] interfaceC61561uArr) {
        this.f252585d = interfaceC61561uArr;
    }

    /* renamed from: X */
    public static void m197076X(StringBuilder sb4, InterfaceC61561u interfaceC61561u) {
        if (interfaceC61561u.mo192241E()) {
            sb4.append(interfaceC61561u.toJson());
        } else {
            sb4.append(interfaceC61561u.toString());
        }
    }

    /* renamed from: Y */
    public static InterfaceC61546f m197077Y() {
        return f252584e;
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
        if (interfaceC61561u instanceof C63371c) {
            return Arrays.equals(this.f252585d, ((C63371c) interfaceC61561u).f252585d);
        }
        if (!interfaceC61561u.mo192256y()) {
            return false;
        }
        InterfaceC61541a interfaceC61541aMo192240D = interfaceC61561u.mo192240D();
        if (size() != interfaceC61541aMo192240D.size()) {
            return false;
        }
        Iterator<InterfaceC61561u> it = interfaceC61541aMo192240D.iterator();
        for (int i14 = 0; i14 < this.f252585d.length; i14++) {
            if (!it.hasNext() || !this.f252585d[i14].equals(it.next())) {
                return false;
            }
        }
        return true;
    }

    public int hashCode() {
        int iHashCode = 1;
        int i14 = 0;
        while (true) {
            InterfaceC61561u[] interfaceC61561uArr = this.f252585d;
            if (i14 >= interfaceC61561uArr.length) {
                return iHashCode;
            }
            iHashCode = (iHashCode * 31) + interfaceC61561uArr[i14].hashCode();
            i14++;
        }
    }

    @Override // px3.InterfaceC61541a, java.lang.Iterable
    public Iterator<InterfaceC61561u> iterator() {
        return new a(this.f252585d);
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
        messagePacker.packArrayHeader(this.f252585d.length);
        int i14 = 0;
        while (true) {
            InterfaceC61561u[] interfaceC61561uArr = this.f252585d;
            if (i14 >= interfaceC61561uArr.length) {
                return;
            }
            interfaceC61561uArr[i14].mo192252s(messagePacker);
            i14++;
        }
    }

    @Override // px3.InterfaceC61541a
    public int size() {
        return this.f252585d.length;
    }

    @Override // px3.InterfaceC61561u
    /* renamed from: t */
    public EnumC61563w mo192253t() {
        return EnumC61563w.ARRAY;
    }

    @Override // px3.InterfaceC61561u
    public String toJson() {
        if (this.f252585d.length == 0) {
            return HttpUrl.PATH_SEGMENT_ENCODE_SET_URI;
        }
        StringBuilder sb4 = new StringBuilder();
        sb4.append("[");
        sb4.append(this.f252585d[0].toJson());
        for (int i14 = 1; i14 < this.f252585d.length; i14++) {
            sb4.append(",");
            sb4.append(this.f252585d[i14].toJson());
        }
        sb4.append("]");
        return sb4.toString();
    }

    public String toString() {
        if (this.f252585d.length == 0) {
            return HttpUrl.PATH_SEGMENT_ENCODE_SET_URI;
        }
        StringBuilder sb4 = new StringBuilder();
        sb4.append("[");
        m197076X(sb4, this.f252585d[0]);
        for (int i14 = 1; i14 < this.f252585d.length; i14++) {
            sb4.append(",");
            m197076X(sb4, this.f252585d[i14]);
        }
        sb4.append("]");
        return sb4.toString();
    }

    @Override // qx3.AbstractC63370b, px3.InterfaceC61561u
    /* renamed from: y */
    public /* bridge */ /* synthetic */ boolean mo192256y() {
        return super.mo192256y();
    }

    @Override // qx3.AbstractC63370b, px3.InterfaceC61561u
    /* renamed from: P */
    public InterfaceC61546f mo192240D() {
        return this;
    }
}
