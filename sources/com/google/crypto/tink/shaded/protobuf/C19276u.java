package com.google.crypto.tink.shaded.protobuf;

import com.google.crypto.tink.shaded.protobuf.C19218a0;
import com.google.crypto.tink.shaded.protobuf.C19224c0;
import com.google.crypto.tink.shaded.protobuf.C19270r1;
import com.google.crypto.tink.shaded.protobuf.C19276u.b;
import com.google.crypto.tink.shaded.protobuf.InterfaceC19266q0;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* compiled from: FieldSet.java */
/* renamed from: com.google.crypto.tink.shaded.protobuf.u */
/* loaded from: classes10.dex */
public final class C19276u<T extends b<T>> {

    /* renamed from: d */
    public static final C19276u f63682d = new C19276u(true);

    /* renamed from: a */
    public final C19243i1<T, Object> f63683a;

    /* renamed from: b */
    public boolean f63684b;

    /* renamed from: c */
    public boolean f63685c;

    /* compiled from: FieldSet.java */
    /* renamed from: com.google.crypto.tink.shaded.protobuf.u$a */
    public static /* synthetic */ class a {

        /* renamed from: a */
        public static final /* synthetic */ int[] f63686a;

        /* renamed from: b */
        public static final /* synthetic */ int[] f63687b;

        static {
            int[] iArr = new int[C19270r1.b.values().length];
            f63687b = iArr;
            try {
                iArr[C19270r1.b.f63626f.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f63687b[C19270r1.b.f63627g.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f63687b[C19270r1.b.f63628h.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f63687b[C19270r1.b.f63629i.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f63687b[C19270r1.b.f63630j.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f63687b[C19270r1.b.f63631k.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f63687b[C19270r1.b.f63632l.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                f63687b[C19270r1.b.f63633m.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                f63687b[C19270r1.b.f63635o.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                f63687b[C19270r1.b.f63636p.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                f63687b[C19270r1.b.f63634n.ordinal()] = 11;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                f63687b[C19270r1.b.f63637q.ordinal()] = 12;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                f63687b[C19270r1.b.f63638r.ordinal()] = 13;
            } catch (NoSuchFieldError unused13) {
            }
            try {
                f63687b[C19270r1.b.f63640t.ordinal()] = 14;
            } catch (NoSuchFieldError unused14) {
            }
            try {
                f63687b[C19270r1.b.f63641u.ordinal()] = 15;
            } catch (NoSuchFieldError unused15) {
            }
            try {
                f63687b[C19270r1.b.f63642v.ordinal()] = 16;
            } catch (NoSuchFieldError unused16) {
            }
            try {
                f63687b[C19270r1.b.f63643w.ordinal()] = 17;
            } catch (NoSuchFieldError unused17) {
            }
            try {
                f63687b[C19270r1.b.f63639s.ordinal()] = 18;
            } catch (NoSuchFieldError unused18) {
            }
            int[] iArr2 = new int[C19270r1.c.values().length];
            f63686a = iArr2;
            try {
                iArr2[C19270r1.c.INT.ordinal()] = 1;
            } catch (NoSuchFieldError unused19) {
            }
            try {
                f63686a[C19270r1.c.LONG.ordinal()] = 2;
            } catch (NoSuchFieldError unused20) {
            }
            try {
                f63686a[C19270r1.c.FLOAT.ordinal()] = 3;
            } catch (NoSuchFieldError unused21) {
            }
            try {
                f63686a[C19270r1.c.DOUBLE.ordinal()] = 4;
            } catch (NoSuchFieldError unused22) {
            }
            try {
                f63686a[C19270r1.c.BOOLEAN.ordinal()] = 5;
            } catch (NoSuchFieldError unused23) {
            }
            try {
                f63686a[C19270r1.c.STRING.ordinal()] = 6;
            } catch (NoSuchFieldError unused24) {
            }
            try {
                f63686a[C19270r1.c.BYTE_STRING.ordinal()] = 7;
            } catch (NoSuchFieldError unused25) {
            }
            try {
                f63686a[C19270r1.c.ENUM.ordinal()] = 8;
            } catch (NoSuchFieldError unused26) {
            }
            try {
                f63686a[C19270r1.c.MESSAGE.ordinal()] = 9;
            } catch (NoSuchFieldError unused27) {
            }
        }
    }

    /* compiled from: FieldSet.java */
    /* renamed from: com.google.crypto.tink.shaded.protobuf.u$b */
    public interface b<T extends b<T>> extends Comparable<T> {
        /* renamed from: d */
        C19270r1.b mo53161d();

        /* renamed from: e */
        C19270r1.c mo53162e();

        /* renamed from: f */
        boolean mo53163f();

        /* renamed from: g */
        boolean mo53164g();

        int getNumber();

        /* renamed from: j */
        InterfaceC19266q0.a mo53165j(InterfaceC19266q0.a aVar, InterfaceC19266q0 interfaceC19266q0);
    }

    public C19276u() {
        this.f63683a = C19243i1.m52716t(16);
    }

    /* renamed from: c */
    public static Object m53137c(Object obj) {
        if (!(obj instanceof byte[])) {
            return obj;
        }
        byte[] bArr = (byte[]) obj;
        byte[] bArr2 = new byte[bArr.length];
        System.arraycopy(bArr, 0, bArr2, 0, bArr.length);
        return bArr2;
    }

    /* renamed from: d */
    public static int m53138d(C19270r1.b bVar, int i14, Object obj) {
        int iM52312U = CodedOutputStream.m52312U(i14);
        if (bVar == C19270r1.b.f63635o) {
            iM52312U *= 2;
        }
        return iM52312U + m53139e(bVar, obj);
    }

    /* renamed from: e */
    public static int m53139e(C19270r1.b bVar, Object obj) {
        switch (a.f63687b[bVar.ordinal()]) {
            case 1:
                return CodedOutputStream.m52328j(((Double) obj).doubleValue());
            case 2:
                return CodedOutputStream.m52336r(((Float) obj).floatValue());
            case 3:
                return CodedOutputStream.m52343y(((Long) obj).longValue());
            case 4:
                return CodedOutputStream.m52316Y(((Long) obj).longValue());
            case 5:
                return CodedOutputStream.m52341w(((Integer) obj).intValue());
            case 6:
                return CodedOutputStream.m52334p(((Long) obj).longValue());
            case 7:
                return CodedOutputStream.m52332n(((Integer) obj).intValue());
            case 8:
                return CodedOutputStream.m52322e(((Boolean) obj).booleanValue());
            case 9:
                return CodedOutputStream.m52338t((InterfaceC19266q0) obj);
            case 10:
                return obj instanceof C19224c0 ? CodedOutputStream.m52293B((C19224c0) obj) : CodedOutputStream.m52298G((InterfaceC19266q0) obj);
            case 11:
                return obj instanceof AbstractC19241i ? CodedOutputStream.m52326h((AbstractC19241i) obj) : CodedOutputStream.m52311T((String) obj);
            case 12:
                return obj instanceof AbstractC19241i ? CodedOutputStream.m52326h((AbstractC19241i) obj) : CodedOutputStream.m52324f((byte[]) obj);
            case 13:
                return CodedOutputStream.m52314W(((Integer) obj).intValue());
            case 14:
                return CodedOutputStream.m52303L(((Integer) obj).intValue());
            case 15:
                return CodedOutputStream.m52305N(((Long) obj).longValue());
            case 16:
                return CodedOutputStream.m52307P(((Integer) obj).intValue());
            case 17:
                return CodedOutputStream.m52309R(((Long) obj).longValue());
            case 18:
                return obj instanceof C19218a0.c ? CodedOutputStream.m52330l(((C19218a0.c) obj).getNumber()) : CodedOutputStream.m52330l(((Integer) obj).intValue());
            default:
                throw new RuntimeException("There is no way to get here, but the compiler thinks otherwise.");
        }
    }

    /* renamed from: f */
    public static int m53140f(b<?> bVar, Object obj) {
        C19270r1.b bVarMo53161d = bVar.mo53161d();
        int number = bVar.getNumber();
        if (!bVar.mo53163f()) {
            return m53138d(bVarMo53161d, number, obj);
        }
        int iM53138d = 0;
        if (bVar.mo53164g()) {
            Iterator it = ((List) obj).iterator();
            while (it.hasNext()) {
                iM53138d += m53139e(bVarMo53161d, it.next());
            }
            return CodedOutputStream.m52312U(number) + iM53138d + CodedOutputStream.m52301J(iM53138d);
        }
        Iterator it4 = ((List) obj).iterator();
        while (it4.hasNext()) {
            iM53138d += m53138d(bVarMo53161d, number, it4.next());
        }
        return iM53138d;
    }

    /* renamed from: h */
    public static <T extends b<T>> C19276u<T> m53141h() {
        return f63682d;
    }

    /* renamed from: p */
    public static <T extends b<T>> boolean m53142p(Map.Entry<T, Object> entry) {
        T key = entry.getKey();
        if (key.mo53162e() == C19270r1.c.MESSAGE) {
            if (key.mo53163f()) {
                Iterator it = ((List) entry.getValue()).iterator();
                while (it.hasNext()) {
                    if (!((InterfaceC19266q0) it.next()).isInitialized()) {
                        return false;
                    }
                }
            } else {
                Object value = entry.getValue();
                if (!(value instanceof InterfaceC19266q0)) {
                    if (value instanceof C19224c0) {
                        return true;
                    }
                    throw new IllegalArgumentException("Wrong object type used with protocol message reflection.");
                }
                if (!((InterfaceC19266q0) value).isInitialized()) {
                    return false;
                }
            }
        }
        return true;
    }

    /* renamed from: q */
    public static boolean m53143q(C19270r1.b bVar, Object obj) {
        C19218a0.m52412a(obj);
        switch (a.f63686a[bVar.m53062a().ordinal()]) {
            case 7:
                if ((obj instanceof AbstractC19241i) || (obj instanceof byte[])) {
                }
                break;
            case 8:
                if ((obj instanceof Integer) || (obj instanceof C19218a0.c)) {
                }
                break;
            case 9:
                if ((obj instanceof InterfaceC19266q0) || (obj instanceof C19224c0)) {
                }
                break;
        }
        return false;
    }

    /* renamed from: v */
    public static <T extends b<T>> C19276u<T> m53144v() {
        return new C19276u<>();
    }

    /* renamed from: a */
    public void m53145a(T t14, Object obj) {
        List arrayList;
        if (!t14.mo53163f()) {
            throw new IllegalArgumentException("addRepeatedField() can only be called on repeated fields.");
        }
        m53160x(t14.mo53161d(), obj);
        Object objM53148i = m53148i(t14);
        if (objM53148i == null) {
            arrayList = new ArrayList();
            this.f63683a.put(t14, arrayList);
        } else {
            arrayList = (List) objM53148i;
        }
        arrayList.add(obj);
    }

    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public C19276u<T> clone() {
        C19276u<T> c19276uM53144v = m53144v();
        for (int i14 = 0; i14 < this.f63683a.m52722n(); i14++) {
            Map.Entry<K, Object> entryM52721k = this.f63683a.m52721k(i14);
            c19276uM53144v.m53159w((b) entryM52721k.getKey(), entryM52721k.getValue());
        }
        Iterator it = this.f63683a.m52724p().iterator();
        while (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            c19276uM53144v.m53159w((b) entry.getKey(), entry.getValue());
        }
        c19276uM53144v.f63685c = this.f63685c;
        return c19276uM53144v;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C19276u) {
            return this.f63683a.equals(((C19276u) obj).f63683a);
        }
        return false;
    }

    /* renamed from: g */
    public Iterator<Map.Entry<T, Object>> m53147g() {
        return this.f63685c ? new C19224c0.c(this.f63683a.m52719h().iterator()) : this.f63683a.m52719h().iterator();
    }

    public int hashCode() {
        return this.f63683a.hashCode();
    }

    /* renamed from: i */
    public Object m53148i(T t14) {
        Object obj = this.f63683a.get(t14);
        return obj instanceof C19224c0 ? ((C19224c0) obj).m52437f() : obj;
    }

    /* renamed from: j */
    public int m53149j() {
        int iM53150k = 0;
        for (int i14 = 0; i14 < this.f63683a.m52722n(); i14++) {
            iM53150k += m53150k(this.f63683a.m52721k(i14));
        }
        Iterator it = this.f63683a.m52724p().iterator();
        while (it.hasNext()) {
            iM53150k += m53150k((Map.Entry) it.next());
        }
        return iM53150k;
    }

    /* renamed from: k */
    public final int m53150k(Map.Entry<T, Object> entry) {
        T key = entry.getKey();
        Object value = entry.getValue();
        return (key.mo53162e() != C19270r1.c.MESSAGE || key.mo53163f() || key.mo53164g()) ? m53140f(key, value) : value instanceof C19224c0 ? CodedOutputStream.m52344z(entry.getKey().getNumber(), (C19224c0) value) : CodedOutputStream.m52295D(entry.getKey().getNumber(), (InterfaceC19266q0) value);
    }

    /* renamed from: l */
    public int m53151l() {
        int iM53140f = 0;
        for (int i14 = 0; i14 < this.f63683a.m52722n(); i14++) {
            Map.Entry<K, Object> entryM52721k = this.f63683a.m52721k(i14);
            iM53140f += m53140f((b) entryM52721k.getKey(), entryM52721k.getValue());
        }
        Iterator it = this.f63683a.m52724p().iterator();
        while (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            iM53140f += m53140f((b) entry.getKey(), entry.getValue());
        }
        return iM53140f;
    }

    /* renamed from: m */
    public boolean m53152m() {
        return this.f63683a.isEmpty();
    }

    /* renamed from: n */
    public boolean m53153n() {
        return this.f63684b;
    }

    /* renamed from: o */
    public boolean m53154o() {
        for (int i14 = 0; i14 < this.f63683a.m52722n(); i14++) {
            if (!m53142p(this.f63683a.m52721k(i14))) {
                return false;
            }
        }
        Iterator it = this.f63683a.m52724p().iterator();
        while (it.hasNext()) {
            if (!m53142p((Map.Entry) it.next())) {
                return false;
            }
        }
        return true;
    }

    /* renamed from: r */
    public Iterator<Map.Entry<T, Object>> m53155r() {
        return this.f63685c ? new C19224c0.c(this.f63683a.entrySet().iterator()) : this.f63683a.entrySet().iterator();
    }

    /* renamed from: s */
    public void m53156s() {
        if (this.f63684b) {
            return;
        }
        this.f63683a.mo52727s();
        this.f63684b = true;
    }

    /* renamed from: t */
    public void m53157t(C19276u<T> c19276u) {
        for (int i14 = 0; i14 < c19276u.f63683a.m52722n(); i14++) {
            m53158u(c19276u.f63683a.m52721k(i14));
        }
        Iterator it = c19276u.f63683a.m52724p().iterator();
        while (it.hasNext()) {
            m53158u((Map.Entry) it.next());
        }
    }

    /* renamed from: u */
    public final void m53158u(Map.Entry<T, Object> entry) {
        T key = entry.getKey();
        Object value = entry.getValue();
        if (value instanceof C19224c0) {
            value = ((C19224c0) value).m52437f();
        }
        if (key.mo53163f()) {
            Object objM53148i = m53148i(key);
            if (objM53148i == null) {
                objM53148i = new ArrayList();
            }
            Iterator it = ((List) value).iterator();
            while (it.hasNext()) {
                ((List) objM53148i).add(m53137c(it.next()));
            }
            this.f63683a.put(key, objM53148i);
            return;
        }
        if (key.mo53162e() != C19270r1.c.MESSAGE) {
            this.f63683a.put(key, m53137c(value));
            return;
        }
        Object objM53148i2 = m53148i(key);
        if (objM53148i2 == null) {
            this.f63683a.put(key, m53137c(value));
        } else {
            this.f63683a.put(key, key.mo53165j(((InterfaceC19266q0) objM53148i2).toBuilder(), (InterfaceC19266q0) value).build());
        }
    }

    /* renamed from: w */
    public void m53159w(T t14, Object obj) {
        if (!t14.mo53163f()) {
            m53160x(t14.mo53161d(), obj);
        } else {
            if (!(obj instanceof List)) {
                throw new IllegalArgumentException("Wrong object type used with protocol message reflection.");
            }
            ArrayList arrayList = new ArrayList();
            arrayList.addAll((List) obj);
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                m53160x(t14.mo53161d(), it.next());
            }
            obj = arrayList;
        }
        if (obj instanceof C19224c0) {
            this.f63685c = true;
        }
        this.f63683a.put(t14, obj);
    }

    /* renamed from: x */
    public final void m53160x(C19270r1.b bVar, Object obj) {
        if (!m53143q(bVar, obj)) {
            throw new IllegalArgumentException("Wrong object type used with protocol message reflection.");
        }
    }

    public C19276u(boolean z14) {
        this(C19243i1.m52716t(0));
        m53156s();
    }

    public C19276u(C19243i1<T, Object> c19243i1) {
        this.f63683a = c19243i1;
        m53156s();
    }
}
