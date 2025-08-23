package androidx.datastore.preferences.protobuf;

import androidx.datastore.preferences.protobuf.C3869b0;
import androidx.datastore.preferences.protobuf.C3915q1;
import androidx.datastore.preferences.protobuf.C3921t.b;
import androidx.datastore.preferences.protobuf.C3933z;
import androidx.datastore.preferences.protobuf.InterfaceC3911p0;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* compiled from: FieldSet.java */
/* renamed from: androidx.datastore.preferences.protobuf.t */
/* loaded from: classes.dex */
public final class C3921t<T extends b<T>> {

    /* renamed from: d */
    public static final C3921t f21723d = new C3921t(true);

    /* renamed from: a */
    public final C3888h1<T, Object> f21724a;

    /* renamed from: b */
    public boolean f21725b;

    /* renamed from: c */
    public boolean f21726c;

    /* compiled from: FieldSet.java */
    /* renamed from: androidx.datastore.preferences.protobuf.t$a */
    public static /* synthetic */ class a {

        /* renamed from: a */
        public static final /* synthetic */ int[] f21727a;

        /* renamed from: b */
        public static final /* synthetic */ int[] f21728b;

        static {
            int[] iArr = new int[C3915q1.b.values().length];
            f21728b = iArr;
            try {
                iArr[C3915q1.b.f21667f.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f21728b[C3915q1.b.f21668g.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f21728b[C3915q1.b.f21669h.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f21728b[C3915q1.b.f21670i.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f21728b[C3915q1.b.f21671j.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f21728b[C3915q1.b.f21672k.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f21728b[C3915q1.b.f21673l.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                f21728b[C3915q1.b.f21674m.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                f21728b[C3915q1.b.f21676o.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                f21728b[C3915q1.b.f21677p.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                f21728b[C3915q1.b.f21675n.ordinal()] = 11;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                f21728b[C3915q1.b.f21678q.ordinal()] = 12;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                f21728b[C3915q1.b.f21679r.ordinal()] = 13;
            } catch (NoSuchFieldError unused13) {
            }
            try {
                f21728b[C3915q1.b.f21681t.ordinal()] = 14;
            } catch (NoSuchFieldError unused14) {
            }
            try {
                f21728b[C3915q1.b.f21682u.ordinal()] = 15;
            } catch (NoSuchFieldError unused15) {
            }
            try {
                f21728b[C3915q1.b.f21683v.ordinal()] = 16;
            } catch (NoSuchFieldError unused16) {
            }
            try {
                f21728b[C3915q1.b.f21684w.ordinal()] = 17;
            } catch (NoSuchFieldError unused17) {
            }
            try {
                f21728b[C3915q1.b.f21680s.ordinal()] = 18;
            } catch (NoSuchFieldError unused18) {
            }
            int[] iArr2 = new int[C3915q1.c.values().length];
            f21727a = iArr2;
            try {
                iArr2[C3915q1.c.INT.ordinal()] = 1;
            } catch (NoSuchFieldError unused19) {
            }
            try {
                f21727a[C3915q1.c.LONG.ordinal()] = 2;
            } catch (NoSuchFieldError unused20) {
            }
            try {
                f21727a[C3915q1.c.FLOAT.ordinal()] = 3;
            } catch (NoSuchFieldError unused21) {
            }
            try {
                f21727a[C3915q1.c.DOUBLE.ordinal()] = 4;
            } catch (NoSuchFieldError unused22) {
            }
            try {
                f21727a[C3915q1.c.BOOLEAN.ordinal()] = 5;
            } catch (NoSuchFieldError unused23) {
            }
            try {
                f21727a[C3915q1.c.STRING.ordinal()] = 6;
            } catch (NoSuchFieldError unused24) {
            }
            try {
                f21727a[C3915q1.c.BYTE_STRING.ordinal()] = 7;
            } catch (NoSuchFieldError unused25) {
            }
            try {
                f21727a[C3915q1.c.ENUM.ordinal()] = 8;
            } catch (NoSuchFieldError unused26) {
            }
            try {
                f21727a[C3915q1.c.MESSAGE.ordinal()] = 9;
            } catch (NoSuchFieldError unused27) {
            }
        }
    }

    /* compiled from: FieldSet.java */
    /* renamed from: androidx.datastore.preferences.protobuf.t$b */
    public interface b<T extends b<T>> extends Comparable<T> {
        /* renamed from: d */
        C3915q1.b mo17802d();

        /* renamed from: e */
        C3915q1.c mo17803e();

        /* renamed from: f */
        boolean mo17804f();

        /* renamed from: g */
        boolean mo17805g();

        int getNumber();

        /* renamed from: n */
        InterfaceC3911p0.a mo17806n(InterfaceC3911p0.a aVar, InterfaceC3911p0 interfaceC3911p0);
    }

    public C3921t() {
        this.f21724a = C3888h1.m17333t(16);
    }

    /* renamed from: A */
    public static void m17775A(CodedOutputStream codedOutputStream, C3915q1.b bVar, Object obj) throws IOException {
        switch (a.f21728b[bVar.ordinal()]) {
            case 1:
                codedOutputStream.m17032r0(((Double) obj).doubleValue());
                break;
            case 2:
                codedOutputStream.m17040z0(((Float) obj).floatValue());
                break;
            case 3:
                codedOutputStream.m16998H0(((Long) obj).longValue());
                break;
            case 4:
                codedOutputStream.mo17018a1(((Long) obj).longValue());
                break;
            case 5:
                codedOutputStream.mo16996F0(((Integer) obj).intValue());
                break;
            case 6:
                codedOutputStream.mo17038x0(((Long) obj).longValue());
                break;
            case 7:
                codedOutputStream.mo17036v0(((Integer) obj).intValue());
                break;
            case 8:
                codedOutputStream.m17026l0(((Boolean) obj).booleanValue());
                break;
            case 9:
                codedOutputStream.m16993C0((InterfaceC3911p0) obj);
                break;
            case 10:
                codedOutputStream.mo17000J0((InterfaceC3911p0) obj);
                break;
            case 11:
                if (!(obj instanceof AbstractC3886h)) {
                    codedOutputStream.mo17012V0((String) obj);
                    break;
                } else {
                    codedOutputStream.mo17030p0((AbstractC3886h) obj);
                    break;
                }
            case 12:
                if (!(obj instanceof AbstractC3886h)) {
                    codedOutputStream.m17027m0((byte[]) obj);
                    break;
                } else {
                    codedOutputStream.mo17030p0((AbstractC3886h) obj);
                    break;
                }
            case 13:
                codedOutputStream.mo17015Y0(((Integer) obj).intValue());
                break;
            case 14:
                codedOutputStream.m17004N0(((Integer) obj).intValue());
                break;
            case 15:
                codedOutputStream.m17006P0(((Long) obj).longValue());
                break;
            case 16:
                codedOutputStream.m17008R0(((Integer) obj).intValue());
                break;
            case 17:
                codedOutputStream.m17010T0(((Long) obj).longValue());
                break;
            case 18:
                if (!(obj instanceof C3933z.c)) {
                    codedOutputStream.m17034t0(((Integer) obj).intValue());
                    break;
                } else {
                    codedOutputStream.m17034t0(((C3933z.c) obj).getNumber());
                    break;
                }
        }
    }

    /* renamed from: c */
    public static Object m17776c(Object obj) {
        if (!(obj instanceof byte[])) {
            return obj;
        }
        byte[] bArr = (byte[]) obj;
        byte[] bArr2 = new byte[bArr.length];
        System.arraycopy(bArr, 0, bArr2, 0, bArr.length);
        return bArr2;
    }

    /* renamed from: d */
    public static int m17777d(C3915q1.b bVar, int i14, Object obj) {
        int iM16957V = CodedOutputStream.m16957V(i14);
        if (bVar == C3915q1.b.f21676o) {
            iM16957V *= 2;
        }
        return iM16957V + m17778e(bVar, obj);
    }

    /* renamed from: e */
    public static int m17778e(C3915q1.b bVar, Object obj) {
        switch (a.f21728b[bVar.ordinal()]) {
            case 1:
                return CodedOutputStream.m16974j(((Double) obj).doubleValue());
            case 2:
                return CodedOutputStream.m16982r(((Float) obj).floatValue());
            case 3:
                return CodedOutputStream.m16989y(((Long) obj).longValue());
            case 4:
                return CodedOutputStream.m16961Z(((Long) obj).longValue());
            case 5:
                return CodedOutputStream.m16987w(((Integer) obj).intValue());
            case 6:
                return CodedOutputStream.m16980p(((Long) obj).longValue());
            case 7:
                return CodedOutputStream.m16978n(((Integer) obj).intValue());
            case 8:
                return CodedOutputStream.m16966e(((Boolean) obj).booleanValue());
            case 9:
                return CodedOutputStream.m16984t((InterfaceC3911p0) obj);
            case 10:
                return obj instanceof C3869b0 ? CodedOutputStream.m16937B((C3869b0) obj) : CodedOutputStream.m16942G((InterfaceC3911p0) obj);
            case 11:
                return obj instanceof AbstractC3886h ? CodedOutputStream.m16971h((AbstractC3886h) obj) : CodedOutputStream.m16956U((String) obj);
            case 12:
                return obj instanceof AbstractC3886h ? CodedOutputStream.m16971h((AbstractC3886h) obj) : CodedOutputStream.m16967f((byte[]) obj);
            case 13:
                return CodedOutputStream.m16959X(((Integer) obj).intValue());
            case 14:
                return CodedOutputStream.m16948M(((Integer) obj).intValue());
            case 15:
                return CodedOutputStream.m16950O(((Long) obj).longValue());
            case 16:
                return CodedOutputStream.m16952Q(((Integer) obj).intValue());
            case 17:
                return CodedOutputStream.m16954S(((Long) obj).longValue());
            case 18:
                return obj instanceof C3933z.c ? CodedOutputStream.m16976l(((C3933z.c) obj).getNumber()) : CodedOutputStream.m16976l(((Integer) obj).intValue());
            default:
                throw new RuntimeException("There is no way to get here, but the compiler thinks otherwise.");
        }
    }

    /* renamed from: f */
    public static int m17779f(b<?> bVar, Object obj) {
        C3915q1.b bVarMo17802d = bVar.mo17802d();
        int number = bVar.getNumber();
        if (!bVar.mo17804f()) {
            return m17777d(bVarMo17802d, number, obj);
        }
        int iM17777d = 0;
        if (bVar.mo17805g()) {
            Iterator it = ((List) obj).iterator();
            while (it.hasNext()) {
                iM17777d += m17778e(bVarMo17802d, it.next());
            }
            return CodedOutputStream.m16957V(number) + iM17777d + CodedOutputStream.m16946K(iM17777d);
        }
        Iterator it4 = ((List) obj).iterator();
        while (it4.hasNext()) {
            iM17777d += m17777d(bVarMo17802d, number, it4.next());
        }
        return iM17777d;
    }

    /* renamed from: h */
    public static <T extends b<T>> C3921t<T> m17780h() {
        return f21723d;
    }

    /* renamed from: m */
    public static int m17781m(C3915q1.b bVar, boolean z14) {
        if (z14) {
            return 2;
        }
        return bVar.m17708b();
    }

    /* renamed from: q */
    public static <T extends b<T>> boolean m17782q(Map.Entry<T, Object> entry) {
        T key = entry.getKey();
        if (key.mo17803e() == C3915q1.c.MESSAGE) {
            if (key.mo17804f()) {
                Iterator it = ((List) entry.getValue()).iterator();
                while (it.hasNext()) {
                    if (!((InterfaceC3911p0) it.next()).isInitialized()) {
                        return false;
                    }
                }
            } else {
                Object value = entry.getValue();
                if (!(value instanceof InterfaceC3911p0)) {
                    if (value instanceof C3869b0) {
                        return true;
                    }
                    throw new IllegalArgumentException("Wrong object type used with protocol message reflection.");
                }
                if (!((InterfaceC3911p0) value).isInitialized()) {
                    return false;
                }
            }
        }
        return true;
    }

    /* renamed from: r */
    public static boolean m17783r(C3915q1.b bVar, Object obj) {
        C3933z.m17877a(obj);
        switch (a.f21727a[bVar.m17707a().ordinal()]) {
            case 7:
                if ((obj instanceof AbstractC3886h) || (obj instanceof byte[])) {
                }
                break;
            case 8:
                if ((obj instanceof Integer) || (obj instanceof C3933z.c)) {
                }
                break;
            case 9:
                if ((obj instanceof InterfaceC3911p0) || (obj instanceof C3869b0)) {
                }
                break;
        }
        return false;
    }

    /* renamed from: w */
    public static <T extends b<T>> C3921t<T> m17784w() {
        return new C3921t<>();
    }

    /* renamed from: z */
    public static void m17785z(CodedOutputStream codedOutputStream, C3915q1.b bVar, int i14, Object obj) throws IOException {
        if (bVar == C3915q1.b.f21676o) {
            codedOutputStream.m16991A0(i14, (InterfaceC3911p0) obj);
        } else {
            codedOutputStream.mo17013W0(i14, m17781m(bVar, false));
            m17775A(codedOutputStream, bVar, obj);
        }
    }

    /* renamed from: a */
    public void m17786a(T t14, Object obj) {
        List arrayList;
        if (!t14.mo17804f()) {
            throw new IllegalArgumentException("addRepeatedField() can only be called on repeated fields.");
        }
        m17801y(t14.mo17802d(), obj);
        Object objM17789i = m17789i(t14);
        if (objM17789i == null) {
            arrayList = new ArrayList();
            this.f21724a.put(t14, arrayList);
        } else {
            arrayList = (List) objM17789i;
        }
        arrayList.add(obj);
    }

    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public C3921t<T> clone() {
        C3921t<T> c3921tM17784w = m17784w();
        for (int i14 = 0; i14 < this.f21724a.m17339n(); i14++) {
            Map.Entry<K, Object> entryM17338k = this.f21724a.m17338k(i14);
            c3921tM17784w.m17800x((b) entryM17338k.getKey(), entryM17338k.getValue());
        }
        Iterator it = this.f21724a.m17341p().iterator();
        while (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            c3921tM17784w.m17800x((b) entry.getKey(), entry.getValue());
        }
        c3921tM17784w.f21726c = this.f21726c;
        return c3921tM17784w;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C3921t) {
            return this.f21724a.equals(((C3921t) obj).f21724a);
        }
        return false;
    }

    /* renamed from: g */
    public Iterator<Map.Entry<T, Object>> m17788g() {
        return this.f21726c ? new C3869b0.c(this.f21724a.m17336h().iterator()) : this.f21724a.m17336h().iterator();
    }

    public int hashCode() {
        return this.f21724a.hashCode();
    }

    /* renamed from: i */
    public Object m17789i(T t14) {
        Object obj = this.f21724a.get(t14);
        return obj instanceof C3869b0 ? ((C3869b0) obj).m17091f() : obj;
    }

    /* renamed from: j */
    public int m17790j() {
        int iM17791k = 0;
        for (int i14 = 0; i14 < this.f21724a.m17339n(); i14++) {
            iM17791k += m17791k(this.f21724a.m17338k(i14));
        }
        Iterator it = this.f21724a.m17341p().iterator();
        while (it.hasNext()) {
            iM17791k += m17791k((Map.Entry) it.next());
        }
        return iM17791k;
    }

    /* renamed from: k */
    public final int m17791k(Map.Entry<T, Object> entry) {
        T key = entry.getKey();
        Object value = entry.getValue();
        return (key.mo17803e() != C3915q1.c.MESSAGE || key.mo17804f() || key.mo17805g()) ? m17779f(key, value) : value instanceof C3869b0 ? CodedOutputStream.m16990z(entry.getKey().getNumber(), (C3869b0) value) : CodedOutputStream.m16939D(entry.getKey().getNumber(), (InterfaceC3911p0) value);
    }

    /* renamed from: l */
    public int m17792l() {
        int iM17779f = 0;
        for (int i14 = 0; i14 < this.f21724a.m17339n(); i14++) {
            Map.Entry<K, Object> entryM17338k = this.f21724a.m17338k(i14);
            iM17779f += m17779f((b) entryM17338k.getKey(), entryM17338k.getValue());
        }
        Iterator it = this.f21724a.m17341p().iterator();
        while (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            iM17779f += m17779f((b) entry.getKey(), entry.getValue());
        }
        return iM17779f;
    }

    /* renamed from: n */
    public boolean m17793n() {
        return this.f21724a.isEmpty();
    }

    /* renamed from: o */
    public boolean m17794o() {
        return this.f21725b;
    }

    /* renamed from: p */
    public boolean m17795p() {
        for (int i14 = 0; i14 < this.f21724a.m17339n(); i14++) {
            if (!m17782q(this.f21724a.m17338k(i14))) {
                return false;
            }
        }
        Iterator it = this.f21724a.m17341p().iterator();
        while (it.hasNext()) {
            if (!m17782q((Map.Entry) it.next())) {
                return false;
            }
        }
        return true;
    }

    /* renamed from: s */
    public Iterator<Map.Entry<T, Object>> m17796s() {
        return this.f21726c ? new C3869b0.c(this.f21724a.entrySet().iterator()) : this.f21724a.entrySet().iterator();
    }

    /* renamed from: t */
    public void m17797t() {
        if (this.f21725b) {
            return;
        }
        this.f21724a.mo17344s();
        this.f21725b = true;
    }

    /* renamed from: u */
    public void m17798u(C3921t<T> c3921t) {
        for (int i14 = 0; i14 < c3921t.f21724a.m17339n(); i14++) {
            m17799v(c3921t.f21724a.m17338k(i14));
        }
        Iterator it = c3921t.f21724a.m17341p().iterator();
        while (it.hasNext()) {
            m17799v((Map.Entry) it.next());
        }
    }

    /* renamed from: v */
    public final void m17799v(Map.Entry<T, Object> entry) {
        T key = entry.getKey();
        Object value = entry.getValue();
        if (value instanceof C3869b0) {
            value = ((C3869b0) value).m17091f();
        }
        if (key.mo17804f()) {
            Object objM17789i = m17789i(key);
            if (objM17789i == null) {
                objM17789i = new ArrayList();
            }
            Iterator it = ((List) value).iterator();
            while (it.hasNext()) {
                ((List) objM17789i).add(m17776c(it.next()));
            }
            this.f21724a.put(key, objM17789i);
            return;
        }
        if (key.mo17803e() != C3915q1.c.MESSAGE) {
            this.f21724a.put(key, m17776c(value));
            return;
        }
        Object objM17789i2 = m17789i(key);
        if (objM17789i2 == null) {
            this.f21724a.put(key, m17776c(value));
        } else {
            this.f21724a.put(key, key.mo17806n(((InterfaceC3911p0) objM17789i2).toBuilder(), (InterfaceC3911p0) value).build());
        }
    }

    /* renamed from: x */
    public void m17800x(T t14, Object obj) {
        if (!t14.mo17804f()) {
            m17801y(t14.mo17802d(), obj);
        } else {
            if (!(obj instanceof List)) {
                throw new IllegalArgumentException("Wrong object type used with protocol message reflection.");
            }
            ArrayList arrayList = new ArrayList();
            arrayList.addAll((List) obj);
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                m17801y(t14.mo17802d(), it.next());
            }
            obj = arrayList;
        }
        if (obj instanceof C3869b0) {
            this.f21726c = true;
        }
        this.f21724a.put(t14, obj);
    }

    /* renamed from: y */
    public final void m17801y(C3915q1.b bVar, Object obj) {
        if (!m17783r(bVar, obj)) {
            throw new IllegalArgumentException("Wrong object type used with protocol message reflection.");
        }
    }

    public C3921t(boolean z14) {
        this(C3888h1.m17333t(0));
        m17797t();
    }

    public C3921t(C3888h1<T, Object> c3888h1) {
        this.f21724a = c3888h1;
        m17797t();
    }
}
