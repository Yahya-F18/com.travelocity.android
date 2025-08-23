package sm3;

import an3.C1440o;
import java.security.GeneralSecurityException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;
import zm3.C88016c0;
import zm3.EnumC88028i0;
import zm3.EnumC88048z;

/* compiled from: PrimitiveSet.java */
/* renamed from: sm3.p */
/* loaded from: classes10.dex */
public final class C69400p<P> {

    /* renamed from: a */
    public final ConcurrentMap<c, List<b<P>>> f278124a = new ConcurrentHashMap();

    /* renamed from: b */
    public b<P> f278125b;

    /* renamed from: c */
    public final Class<P> f278126c;

    /* compiled from: PrimitiveSet.java */
    /* renamed from: sm3.p$b */
    public static final class b<P> {

        /* renamed from: a */
        public final P f278127a;

        /* renamed from: b */
        public final byte[] f278128b;

        /* renamed from: c */
        public final EnumC88048z f278129c;

        /* renamed from: d */
        public final EnumC88028i0 f278130d;

        /* renamed from: e */
        public final int f278131e;

        public b(P p14, byte[] bArr, EnumC88048z enumC88048z, EnumC88028i0 enumC88028i0, int i14) {
            this.f278127a = p14;
            this.f278128b = Arrays.copyOf(bArr, bArr.length);
            this.f278129c = enumC88048z;
            this.f278130d = enumC88028i0;
            this.f278131e = i14;
        }

        /* renamed from: a */
        public final byte[] m216737a() {
            byte[] bArr = this.f278128b;
            if (bArr == null) {
                return null;
            }
            return Arrays.copyOf(bArr, bArr.length);
        }

        /* renamed from: b */
        public EnumC88028i0 m216738b() {
            return this.f278130d;
        }

        /* renamed from: c */
        public P m216739c() {
            return this.f278127a;
        }

        /* renamed from: d */
        public EnumC88048z m216740d() {
            return this.f278129c;
        }
    }

    /* compiled from: PrimitiveSet.java */
    /* renamed from: sm3.p$c */
    public static class c implements Comparable<c> {

        /* renamed from: d */
        public final byte[] f278132d;

        @Override // java.lang.Comparable
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public int compareTo(c cVar) {
            byte[] bArr = this.f278132d;
            int length = bArr.length;
            byte[] bArr2 = cVar.f278132d;
            if (length != bArr2.length) {
                return bArr.length - bArr2.length;
            }
            int i14 = 0;
            while (true) {
                byte[] bArr3 = this.f278132d;
                if (i14 >= bArr3.length) {
                    return 0;
                }
                byte b14 = bArr3[i14];
                byte b15 = cVar.f278132d[i14];
                if (b14 != b15) {
                    return b14 - b15;
                }
                i14++;
            }
        }

        public boolean equals(Object obj) {
            if (obj instanceof c) {
                return Arrays.equals(this.f278132d, ((c) obj).f278132d);
            }
            return false;
        }

        public int hashCode() {
            return Arrays.hashCode(this.f278132d);
        }

        public String toString() {
            return C1440o.m4570b(this.f278132d);
        }

        public c(byte[] bArr) {
            this.f278132d = Arrays.copyOf(bArr, bArr.length);
        }
    }

    public C69400p(Class<P> cls) {
        this.f278126c = cls;
    }

    /* renamed from: f */
    public static <P> C69400p<P> m216730f(Class<P> cls) {
        return new C69400p<>(cls);
    }

    /* renamed from: a */
    public b<P> m216731a(P p14, C88016c0.c cVar) throws GeneralSecurityException {
        if (cVar.m276844K() != EnumC88048z.ENABLED) {
            throw new GeneralSecurityException("only ENABLED key is allowed");
        }
        b<P> bVar = new b<>(p14, C69387c.m216675a(cVar), cVar.m276844K(), cVar.m276843J(), cVar.m276842I());
        ArrayList arrayList = new ArrayList();
        arrayList.add(bVar);
        c cVar2 = new c(bVar.m216737a());
        List<b<P>> listPut = this.f278124a.put(cVar2, Collections.unmodifiableList(arrayList));
        if (listPut != null) {
            ArrayList arrayList2 = new ArrayList();
            arrayList2.addAll(listPut);
            arrayList2.add(bVar);
            this.f278124a.put(cVar2, Collections.unmodifiableList(arrayList2));
        }
        return bVar;
    }

    /* renamed from: b */
    public b<P> m216732b() {
        return this.f278125b;
    }

    /* renamed from: c */
    public List<b<P>> m216733c(byte[] bArr) {
        List<b<P>> list = this.f278124a.get(new c(bArr));
        return list != null ? list : Collections.EMPTY_LIST;
    }

    /* renamed from: d */
    public Class<P> m216734d() {
        return this.f278126c;
    }

    /* renamed from: e */
    public List<b<P>> m216735e() {
        return m216733c(C69387c.f278103a);
    }

    /* renamed from: g */
    public void m216736g(b<P> bVar) {
        if (bVar == null) {
            throw new IllegalArgumentException("the primary entry must be non-null");
        }
        if (bVar.m216740d() != EnumC88048z.ENABLED) {
            throw new IllegalArgumentException("the primary entry has to be ENABLED");
        }
        if (m216733c(bVar.m216737a()).isEmpty()) {
            throw new IllegalArgumentException("the primary entry cannot be set to an entry which is not held by this primitive set");
        }
        this.f278125b = bVar;
    }
}
