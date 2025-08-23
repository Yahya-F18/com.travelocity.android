package com.google.protobuf;

import com.google.protobuf.C19471e0;
import com.google.protobuf.C19515t.b;
import com.google.protobuf.C19523v1;
import com.google.protobuf.C19531z;
import com.google.protobuf.InterfaceC19513s0;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* compiled from: FieldSet.java */
/* renamed from: com.google.protobuf.t */
/* loaded from: classes11.dex */
public final class C19515t<T extends b<T>> {

    /* renamed from: d */
    public static final C19515t f64566d = new C19515t(true);

    /* renamed from: a */
    public final C19496m1<T, Object> f64567a;

    /* renamed from: b */
    public boolean f64568b;

    /* renamed from: c */
    public boolean f64569c;

    /* compiled from: FieldSet.java */
    /* renamed from: com.google.protobuf.t$a */
    public static /* synthetic */ class a {

        /* renamed from: a */
        public static final /* synthetic */ int[] f64570a;

        /* renamed from: b */
        public static final /* synthetic */ int[] f64571b;

        static {
            int[] iArr = new int[C19523v1.b.values().length];
            f64571b = iArr;
            try {
                iArr[C19523v1.b.f64692f.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f64571b[C19523v1.b.f64693g.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f64571b[C19523v1.b.f64694h.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f64571b[C19523v1.b.f64695i.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f64571b[C19523v1.b.f64696j.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f64571b[C19523v1.b.f64697k.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f64571b[C19523v1.b.f64698l.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                f64571b[C19523v1.b.f64699m.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                f64571b[C19523v1.b.f64701o.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                f64571b[C19523v1.b.f64702p.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                f64571b[C19523v1.b.f64700n.ordinal()] = 11;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                f64571b[C19523v1.b.f64703q.ordinal()] = 12;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                f64571b[C19523v1.b.f64704r.ordinal()] = 13;
            } catch (NoSuchFieldError unused13) {
            }
            try {
                f64571b[C19523v1.b.f64706t.ordinal()] = 14;
            } catch (NoSuchFieldError unused14) {
            }
            try {
                f64571b[C19523v1.b.f64707u.ordinal()] = 15;
            } catch (NoSuchFieldError unused15) {
            }
            try {
                f64571b[C19523v1.b.f64708v.ordinal()] = 16;
            } catch (NoSuchFieldError unused16) {
            }
            try {
                f64571b[C19523v1.b.f64709w.ordinal()] = 17;
            } catch (NoSuchFieldError unused17) {
            }
            try {
                f64571b[C19523v1.b.f64705s.ordinal()] = 18;
            } catch (NoSuchFieldError unused18) {
            }
            int[] iArr2 = new int[C19523v1.c.values().length];
            f64570a = iArr2;
            try {
                iArr2[C19523v1.c.INT.ordinal()] = 1;
            } catch (NoSuchFieldError unused19) {
            }
            try {
                f64570a[C19523v1.c.LONG.ordinal()] = 2;
            } catch (NoSuchFieldError unused20) {
            }
            try {
                f64570a[C19523v1.c.FLOAT.ordinal()] = 3;
            } catch (NoSuchFieldError unused21) {
            }
            try {
                f64570a[C19523v1.c.DOUBLE.ordinal()] = 4;
            } catch (NoSuchFieldError unused22) {
            }
            try {
                f64570a[C19523v1.c.BOOLEAN.ordinal()] = 5;
            } catch (NoSuchFieldError unused23) {
            }
            try {
                f64570a[C19523v1.c.STRING.ordinal()] = 6;
            } catch (NoSuchFieldError unused24) {
            }
            try {
                f64570a[C19523v1.c.BYTE_STRING.ordinal()] = 7;
            } catch (NoSuchFieldError unused25) {
            }
            try {
                f64570a[C19523v1.c.ENUM.ordinal()] = 8;
            } catch (NoSuchFieldError unused26) {
            }
            try {
                f64570a[C19523v1.c.MESSAGE.ordinal()] = 9;
            } catch (NoSuchFieldError unused27) {
            }
        }
    }

    /* compiled from: FieldSet.java */
    /* renamed from: com.google.protobuf.t$b */
    public interface b<T extends b<T>> extends Comparable<T> {
        /* renamed from: c */
        InterfaceC19513s0.a mo54801c(InterfaceC19513s0.a aVar, InterfaceC19513s0 interfaceC19513s0);

        /* renamed from: d */
        C19523v1.b mo54802d();

        /* renamed from: e */
        C19523v1.c mo54803e();

        /* renamed from: f */
        boolean mo54804f();

        /* renamed from: g */
        boolean mo54805g();

        int getNumber();
    }

    public C19515t() {
        this.f64567a = C19496m1.m54647t(16);
    }

    /* renamed from: A */
    public static void m54773A(CodedOutputStream codedOutputStream, C19523v1.b bVar, int i14, Object obj) throws IOException {
        if (bVar == C19523v1.b.f64701o) {
            codedOutputStream.m54067A0(i14, (InterfaceC19513s0) obj);
        } else {
            codedOutputStream.mo54089W0(i14, m54780m(bVar, false));
            m54774B(codedOutputStream, bVar, obj);
        }
    }

    /* renamed from: B */
    public static void m54774B(CodedOutputStream codedOutputStream, C19523v1.b bVar, Object obj) throws IOException {
        switch (a.f64571b[bVar.ordinal()]) {
            case 1:
                codedOutputStream.m54108r0(((Double) obj).doubleValue());
                break;
            case 2:
                codedOutputStream.m54116z0(((Float) obj).floatValue());
                break;
            case 3:
                codedOutputStream.m54074H0(((Long) obj).longValue());
                break;
            case 4:
                codedOutputStream.mo54093a1(((Long) obj).longValue());
                break;
            case 5:
                codedOutputStream.mo54072F0(((Integer) obj).intValue());
                break;
            case 6:
                codedOutputStream.mo54114x0(((Long) obj).longValue());
                break;
            case 7:
                codedOutputStream.mo54112v0(((Integer) obj).intValue());
                break;
            case 8:
                codedOutputStream.m54102l0(((Boolean) obj).booleanValue());
                break;
            case 9:
                codedOutputStream.m54069C0((InterfaceC19513s0) obj);
                break;
            case 10:
                codedOutputStream.mo54076J0((InterfaceC19513s0) obj);
                break;
            case 11:
                if (!(obj instanceof AbstractC19479h)) {
                    codedOutputStream.mo54088V0((String) obj);
                    break;
                } else {
                    codedOutputStream.mo54106p0((AbstractC19479h) obj);
                    break;
                }
            case 12:
                if (!(obj instanceof AbstractC19479h)) {
                    codedOutputStream.m54103m0((byte[]) obj);
                    break;
                } else {
                    codedOutputStream.mo54106p0((AbstractC19479h) obj);
                    break;
                }
            case 13:
                codedOutputStream.mo54091Y0(((Integer) obj).intValue());
                break;
            case 14:
                codedOutputStream.m54080N0(((Integer) obj).intValue());
                break;
            case 15:
                codedOutputStream.m54082P0(((Long) obj).longValue());
                break;
            case 16:
                codedOutputStream.m54084R0(((Integer) obj).intValue());
                break;
            case 17:
                codedOutputStream.m54086T0(((Long) obj).longValue());
                break;
            case 18:
                if (!(obj instanceof C19531z.c)) {
                    codedOutputStream.m54110t0(((Integer) obj).intValue());
                    break;
                } else {
                    codedOutputStream.m54110t0(((C19531z.c) obj).getNumber());
                    break;
                }
        }
    }

    /* renamed from: c */
    public static Object m54775c(Object obj) {
        if (!(obj instanceof byte[])) {
            return obj;
        }
        byte[] bArr = (byte[]) obj;
        byte[] bArr2 = new byte[bArr.length];
        System.arraycopy(bArr, 0, bArr2, 0, bArr.length);
        return bArr2;
    }

    /* renamed from: d */
    public static int m54776d(C19523v1.b bVar, int i14, Object obj) {
        int iM54034V = CodedOutputStream.m54034V(i14);
        if (bVar == C19523v1.b.f64701o) {
            iM54034V *= 2;
        }
        return iM54034V + m54777e(bVar, obj);
    }

    /* renamed from: e */
    public static int m54777e(C19523v1.b bVar, Object obj) {
        switch (a.f64571b[bVar.ordinal()]) {
            case 1:
                return CodedOutputStream.m54051k(((Double) obj).doubleValue());
            case 2:
                return CodedOutputStream.m54059s(((Float) obj).floatValue());
            case 3:
                return CodedOutputStream.m54066z(((Long) obj).longValue());
            case 4:
                return CodedOutputStream.m54038Z(((Long) obj).longValue());
            case 5:
                return CodedOutputStream.m54064x(((Integer) obj).intValue());
            case 6:
                return CodedOutputStream.m54057q(((Long) obj).longValue());
            case 7:
                return CodedOutputStream.m54055o(((Integer) obj).intValue());
            case 8:
                return CodedOutputStream.m54043f(((Boolean) obj).booleanValue());
            case 9:
                return CodedOutputStream.m54061u((InterfaceC19513s0) obj);
            case 10:
                return obj instanceof C19471e0 ? CodedOutputStream.m54015C((C19471e0) obj) : CodedOutputStream.m54020H((InterfaceC19513s0) obj);
            case 11:
                return obj instanceof AbstractC19479h ? CodedOutputStream.m54049i((AbstractC19479h) obj) : CodedOutputStream.m54033U((String) obj);
            case 12:
                return obj instanceof AbstractC19479h ? CodedOutputStream.m54049i((AbstractC19479h) obj) : CodedOutputStream.m54045g((byte[]) obj);
            case 13:
                return CodedOutputStream.m54036X(((Integer) obj).intValue());
            case 14:
                return CodedOutputStream.m54025M(((Integer) obj).intValue());
            case 15:
                return CodedOutputStream.m54027O(((Long) obj).longValue());
            case 16:
                return CodedOutputStream.m54029Q(((Integer) obj).intValue());
            case 17:
                return CodedOutputStream.m54031S(((Long) obj).longValue());
            case 18:
                return obj instanceof C19531z.c ? CodedOutputStream.m54053m(((C19531z.c) obj).getNumber()) : CodedOutputStream.m54053m(((Integer) obj).intValue());
            default:
                throw new RuntimeException("There is no way to get here, but the compiler thinks otherwise.");
        }
    }

    /* renamed from: f */
    public static int m54778f(b<?> bVar, Object obj) {
        C19523v1.b bVarMo54802d = bVar.mo54802d();
        int number = bVar.getNumber();
        if (!bVar.mo54804f()) {
            return m54776d(bVarMo54802d, number, obj);
        }
        List list = (List) obj;
        int iM54776d = 0;
        if (!bVar.mo54805g()) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                iM54776d += m54776d(bVarMo54802d, number, it.next());
            }
            return iM54776d;
        }
        if (list.isEmpty()) {
            return 0;
        }
        Iterator it4 = list.iterator();
        while (it4.hasNext()) {
            iM54776d += m54777e(bVarMo54802d, it4.next());
        }
        return CodedOutputStream.m54034V(number) + iM54776d + CodedOutputStream.m54036X(iM54776d);
    }

    /* renamed from: h */
    public static <T extends b<T>> C19515t<T> m54779h() {
        return f64566d;
    }

    /* renamed from: m */
    public static int m54780m(C19523v1.b bVar, boolean z14) {
        if (z14) {
            return 2;
        }
        return bVar.m55032b();
    }

    /* renamed from: q */
    public static <T extends b<T>> boolean m54781q(Map.Entry<T, Object> entry) {
        T key = entry.getKey();
        if (key.mo54803e() != C19523v1.c.MESSAGE) {
            return true;
        }
        if (!key.mo54804f()) {
            return m54782r(entry.getValue());
        }
        Iterator it = ((List) entry.getValue()).iterator();
        while (it.hasNext()) {
            if (!m54782r(it.next())) {
                return false;
            }
        }
        return true;
    }

    /* renamed from: r */
    public static boolean m54782r(Object obj) {
        if (obj instanceof InterfaceC19516t0) {
            return ((InterfaceC19516t0) obj).isInitialized();
        }
        if (obj instanceof C19471e0) {
            return true;
        }
        throw new IllegalArgumentException("Wrong object type used with protocol message reflection.");
    }

    /* renamed from: s */
    public static boolean m54783s(C19523v1.b bVar, Object obj) {
        C19531z.m55059a(obj);
        switch (a.f64570a[bVar.m55031a().ordinal()]) {
            case 7:
                if ((obj instanceof AbstractC19479h) || (obj instanceof byte[])) {
                }
                break;
            case 8:
                if ((obj instanceof Integer) || (obj instanceof C19531z.c)) {
                }
                break;
            case 9:
                if ((obj instanceof InterfaceC19513s0) || (obj instanceof C19471e0)) {
                }
                break;
        }
        return false;
    }

    /* renamed from: x */
    public static <T extends b<T>> C19515t<T> m54784x() {
        return new C19515t<>();
    }

    /* renamed from: a */
    public void m54785a(T t14, Object obj) {
        List arrayList;
        if (!t14.mo54804f()) {
            throw new IllegalArgumentException("addRepeatedField() can only be called on repeated fields.");
        }
        m54800z(t14, obj);
        Object objM54788i = m54788i(t14);
        if (objM54788i == null) {
            arrayList = new ArrayList();
            this.f64567a.put(t14, arrayList);
        } else {
            arrayList = (List) objM54788i;
        }
        arrayList.add(obj);
    }

    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public C19515t<T> clone() {
        C19515t<T> c19515tM54784x = m54784x();
        for (int i14 = 0; i14 < this.f64567a.m54653n(); i14++) {
            Map.Entry<K, Object> entryM54652k = this.f64567a.m54652k(i14);
            c19515tM54784x.m54799y((b) entryM54652k.getKey(), entryM54652k.getValue());
        }
        Iterator it = this.f64567a.m54655p().iterator();
        while (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            c19515tM54784x.m54799y((b) entry.getKey(), entry.getValue());
        }
        c19515tM54784x.f64569c = this.f64569c;
        return c19515tM54784x;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C19515t) {
            return this.f64567a.equals(((C19515t) obj).f64567a);
        }
        return false;
    }

    /* renamed from: g */
    public Iterator<Map.Entry<T, Object>> m54787g() {
        return this.f64569c ? new C19471e0.c(this.f64567a.m54650h().iterator()) : this.f64567a.m54650h().iterator();
    }

    public int hashCode() {
        return this.f64567a.hashCode();
    }

    /* renamed from: i */
    public Object m54788i(T t14) {
        Object obj = this.f64567a.get(t14);
        return obj instanceof C19471e0 ? ((C19471e0) obj).m54226f() : obj;
    }

    /* renamed from: j */
    public int m54789j() {
        int iM54790k = 0;
        for (int i14 = 0; i14 < this.f64567a.m54653n(); i14++) {
            iM54790k += m54790k(this.f64567a.m54652k(i14));
        }
        Iterator it = this.f64567a.m54655p().iterator();
        while (it.hasNext()) {
            iM54790k += m54790k((Map.Entry) it.next());
        }
        return iM54790k;
    }

    /* renamed from: k */
    public final int m54790k(Map.Entry<T, Object> entry) {
        T key = entry.getKey();
        Object value = entry.getValue();
        return (key.mo54803e() != C19523v1.c.MESSAGE || key.mo54804f() || key.mo54805g()) ? m54778f(key, value) : value instanceof C19471e0 ? CodedOutputStream.m54013A(entry.getKey().getNumber(), (C19471e0) value) : CodedOutputStream.m54017E(entry.getKey().getNumber(), (InterfaceC19513s0) value);
    }

    /* renamed from: l */
    public int m54791l() {
        int iM54778f = 0;
        for (int i14 = 0; i14 < this.f64567a.m54653n(); i14++) {
            Map.Entry<K, Object> entryM54652k = this.f64567a.m54652k(i14);
            iM54778f += m54778f((b) entryM54652k.getKey(), entryM54652k.getValue());
        }
        Iterator it = this.f64567a.m54655p().iterator();
        while (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            iM54778f += m54778f((b) entry.getKey(), entry.getValue());
        }
        return iM54778f;
    }

    /* renamed from: n */
    public boolean m54792n() {
        return this.f64567a.isEmpty();
    }

    /* renamed from: o */
    public boolean m54793o() {
        return this.f64568b;
    }

    /* renamed from: p */
    public boolean m54794p() {
        for (int i14 = 0; i14 < this.f64567a.m54653n(); i14++) {
            if (!m54781q(this.f64567a.m54652k(i14))) {
                return false;
            }
        }
        Iterator it = this.f64567a.m54655p().iterator();
        while (it.hasNext()) {
            if (!m54781q((Map.Entry) it.next())) {
                return false;
            }
        }
        return true;
    }

    /* renamed from: t */
    public Iterator<Map.Entry<T, Object>> m54795t() {
        return this.f64569c ? new C19471e0.c(this.f64567a.entrySet().iterator()) : this.f64567a.entrySet().iterator();
    }

    /* renamed from: u */
    public void m54796u() {
        if (this.f64568b) {
            return;
        }
        for (int i14 = 0; i14 < this.f64567a.m54653n(); i14++) {
            Map.Entry<K, Object> entryM54652k = this.f64567a.m54652k(i14);
            if (entryM54652k.getValue() instanceof AbstractC19527x) {
                ((AbstractC19527x) entryM54652k.getValue()).makeImmutable();
            }
        }
        this.f64567a.mo54658s();
        this.f64568b = true;
    }

    /* renamed from: v */
    public void m54797v(C19515t<T> c19515t) {
        for (int i14 = 0; i14 < c19515t.f64567a.m54653n(); i14++) {
            m54798w(c19515t.f64567a.m54652k(i14));
        }
        Iterator it = c19515t.f64567a.m54655p().iterator();
        while (it.hasNext()) {
            m54798w((Map.Entry) it.next());
        }
    }

    /* renamed from: w */
    public final void m54798w(Map.Entry<T, Object> entry) {
        T key = entry.getKey();
        Object value = entry.getValue();
        if (value instanceof C19471e0) {
            value = ((C19471e0) value).m54226f();
        }
        if (key.mo54804f()) {
            Object objM54788i = m54788i(key);
            if (objM54788i == null) {
                objM54788i = new ArrayList();
            }
            Iterator it = ((List) value).iterator();
            while (it.hasNext()) {
                ((List) objM54788i).add(m54775c(it.next()));
            }
            this.f64567a.put(key, objM54788i);
            return;
        }
        if (key.mo54803e() != C19523v1.c.MESSAGE) {
            this.f64567a.put(key, m54775c(value));
            return;
        }
        Object objM54788i2 = m54788i(key);
        if (objM54788i2 == null) {
            this.f64567a.put(key, m54775c(value));
        } else {
            this.f64567a.put(key, key.mo54801c(((InterfaceC19513s0) objM54788i2).toBuilder(), (InterfaceC19513s0) value).build());
        }
    }

    /* renamed from: y */
    public void m54799y(T t14, Object obj) {
        if (!t14.mo54804f()) {
            m54800z(t14, obj);
        } else {
            if (!(obj instanceof List)) {
                throw new IllegalArgumentException("Wrong object type used with protocol message reflection.");
            }
            ArrayList arrayList = new ArrayList();
            arrayList.addAll((List) obj);
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                m54800z(t14, it.next());
            }
            obj = arrayList;
        }
        if (obj instanceof C19471e0) {
            this.f64569c = true;
        }
        this.f64567a.put(t14, obj);
    }

    /* renamed from: z */
    public final void m54800z(T t14, Object obj) {
        if (!m54783s(t14.mo54802d(), obj)) {
            throw new IllegalArgumentException(String.format("Wrong object type used with protocol message reflection.\nField number: %d, field java type: %s, value type: %s\n", Integer.valueOf(t14.getNumber()), t14.mo54802d().m55031a(), obj.getClass().getName()));
        }
    }

    public C19515t(boolean z14) {
        this(C19496m1.m54647t(0));
        m54796u();
    }

    public C19515t(C19496m1<T, Object> c19496m1) {
        this.f64567a = c19496m1;
        m54796u();
    }
}
