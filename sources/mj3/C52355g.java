package mj3;

import ak3.C1280y;
import bj3.AbstractC6657h;
import bj3.EnumC6659j;
import ij3.AbstractC34818g;
import ij3.AbstractC34821j;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import lj3.AbstractC44148u;
import sj3.AbstractC68909e;

/* compiled from: ExternalTypeHandler.java */
/* renamed from: mj3.g */
/* loaded from: classes10.dex */
public class C52355g {

    /* renamed from: a */
    public final AbstractC34821j f209676a;

    /* renamed from: b */
    public final b[] f209677b;

    /* renamed from: c */
    public final Map<String, Object> f209678c;

    /* renamed from: d */
    public final String[] f209679d;

    /* renamed from: e */
    public final C1280y[] f209680e;

    /* compiled from: ExternalTypeHandler.java */
    /* renamed from: mj3.g$a */
    public static class a {

        /* renamed from: a */
        public final AbstractC34821j f209681a;

        /* renamed from: b */
        public final List<b> f209682b = new ArrayList();

        /* renamed from: c */
        public final Map<String, Object> f209683c = new HashMap();

        public a(AbstractC34821j abstractC34821j) {
            this.f209681a = abstractC34821j;
        }

        /* renamed from: a */
        public final void m164681a(String str, Integer num) {
            Object obj = this.f209683c.get(str);
            if (obj == null) {
                this.f209683c.put(str, num);
                return;
            }
            if (obj instanceof List) {
                ((List) obj).add(num);
                return;
            }
            LinkedList linkedList = new LinkedList();
            linkedList.add(obj);
            linkedList.add(num);
            this.f209683c.put(str, linkedList);
        }

        /* renamed from: b */
        public void m164682b(AbstractC44148u abstractC44148u, AbstractC68909e abstractC68909e) {
            Integer numValueOf = Integer.valueOf(this.f209682b.size());
            this.f209682b.add(new b(abstractC44148u, abstractC68909e));
            m164681a(abstractC44148u.getName(), numValueOf);
            m164681a(abstractC68909e.mo215300i(), numValueOf);
        }

        /* renamed from: c */
        public C52355g m164683c(C52348c c52348c) {
            int size = this.f209682b.size();
            b[] bVarArr = new b[size];
            for (int i14 = 0; i14 < size; i14++) {
                b bVar = this.f209682b.get(i14);
                AbstractC44148u abstractC44148uM164634t = c52348c.m164634t(bVar.m164687d());
                if (abstractC44148uM164634t != null) {
                    bVar.m164690g(abstractC44148uM164634t);
                }
                bVarArr[i14] = bVar;
            }
            return new C52355g(this.f209681a, bVarArr, this.f209683c, null, null);
        }
    }

    /* compiled from: ExternalTypeHandler.java */
    /* renamed from: mj3.g$b */
    public static final class b {

        /* renamed from: a */
        public final AbstractC44148u f209684a;

        /* renamed from: b */
        public final AbstractC68909e f209685b;

        /* renamed from: c */
        public final String f209686c;

        /* renamed from: d */
        public AbstractC44148u f209687d;

        public b(AbstractC44148u abstractC44148u, AbstractC68909e abstractC68909e) {
            this.f209684a = abstractC44148u;
            this.f209685b = abstractC68909e;
            this.f209686c = abstractC68909e.mo215300i();
        }

        /* renamed from: a */
        public String m164684a() {
            Class<?> clsMo215299h = this.f209685b.mo215299h();
            if (clsMo215299h == null) {
                return null;
            }
            return this.f209685b.mo215301j().mo215308e(null, clsMo215299h);
        }

        /* renamed from: b */
        public AbstractC44148u m164685b() {
            return this.f209684a;
        }

        /* renamed from: c */
        public AbstractC44148u m164686c() {
            return this.f209687d;
        }

        /* renamed from: d */
        public String m164687d() {
            return this.f209686c;
        }

        /* renamed from: e */
        public boolean m164688e() {
            return this.f209685b.mo215303m();
        }

        /* renamed from: f */
        public boolean m164689f(String str) {
            return str.equals(this.f209686c);
        }

        /* renamed from: g */
        public void m164690g(AbstractC44148u abstractC44148u) {
            this.f209687d = abstractC44148u;
        }
    }

    public C52355g(AbstractC34821j abstractC34821j, b[] bVarArr, Map<String, Object> map, String[] strArr, C1280y[] c1280yArr) {
        this.f209676a = abstractC34821j;
        this.f209677b = bVarArr;
        this.f209678c = map;
        this.f209679d = strArr;
        this.f209680e = c1280yArr;
    }

    /* renamed from: d */
    public static a m164672d(AbstractC34821j abstractC34821j) {
        return new a(abstractC34821j);
    }

    /* renamed from: a */
    public final Object m164673a(AbstractC6657h abstractC6657h, AbstractC34818g abstractC34818g, int i14, String str) throws IOException {
        AbstractC6657h abstractC6657hM4056K1 = this.f209680e[i14].m4056K1(abstractC6657h);
        if (abstractC6657hM4056K1.mo4128l1() == EnumC6659j.VALUE_NULL) {
            return null;
        }
        C1280y c1280yM104011y = abstractC34818g.m104011y(abstractC6657h);
        c1280yM104011y.mo4081k1();
        c1280yM104011y.mo4094s1(str);
        c1280yM104011y.m4061N1(abstractC6657hM4056K1);
        c1280yM104011y.mo4090q0();
        AbstractC6657h abstractC6657hM4056K12 = c1280yM104011y.m4056K1(abstractC6657h);
        abstractC6657hM4056K12.mo4128l1();
        return this.f209677b[i14].m164685b().m138940j(abstractC6657hM4056K12, abstractC34818g);
    }

    /* renamed from: b */
    public final void m164674b(AbstractC6657h abstractC6657h, AbstractC34818g abstractC34818g, Object obj, int i14, String str) throws IOException {
        if (str == null) {
            abstractC34818g.m103945F0(this.f209676a, "Internal error in external Type Id handling: `null` type id passed", new Object[0]);
        }
        AbstractC6657h abstractC6657hM4056K1 = this.f209680e[i14].m4056K1(abstractC6657h);
        if (abstractC6657hM4056K1.mo4128l1() == EnumC6659j.VALUE_NULL) {
            this.f209677b[i14].m164685b().mo138862E(obj, null);
            return;
        }
        C1280y c1280yM104011y = abstractC34818g.m104011y(abstractC6657h);
        c1280yM104011y.mo4081k1();
        c1280yM104011y.mo4094s1(str);
        c1280yM104011y.m4061N1(abstractC6657hM4056K1);
        c1280yM104011y.mo4090q0();
        AbstractC6657h abstractC6657hM4056K12 = c1280yM104011y.m4056K1(abstractC6657h);
        abstractC6657hM4056K12.mo4128l1();
        this.f209677b[i14].m164685b().mo138870m(abstractC6657hM4056K12, abstractC34818g, obj);
    }

    /* renamed from: c */
    public final boolean m164675c(AbstractC6657h abstractC6657h, AbstractC34818g abstractC34818g, String str, Object obj, String str2, int i14) throws IOException {
        if (!this.f209677b[i14].m164689f(str)) {
            return false;
        }
        if (obj == null || this.f209680e[i14] == null) {
            this.f209679d[i14] = str2;
            return true;
        }
        m164674b(abstractC6657h, abstractC34818g, obj, i14, str2);
        this.f209680e[i14] = null;
        return true;
    }

    /* JADX WARN: Code restructure failed: missing block: B:33:0x00c1, code lost:
    
        return r11;
     */
    /* renamed from: e */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object m164676e(bj3.AbstractC6657h r9, ij3.AbstractC34818g r10, java.lang.Object r11) throws java.io.IOException {
        /*
            r8 = this;
            mj3.g$b[] r0 = r8.f209677b
            int r0 = r0.length
            r1 = 0
            r6 = r1
        L5:
            if (r6 >= r0) goto L9a
            java.lang.String[] r1 = r8.f209679d
            r1 = r1[r6]
            mj3.g$b[] r2 = r8.f209677b
            r2 = r2[r6]
            if (r1 != 0) goto L81
            ak3.y[] r3 = r8.f209680e
            r3 = r3[r6]
            if (r3 != 0) goto L1d
        L17:
            r2 = r8
            r3 = r9
            r4 = r10
            r5 = r11
            goto Lb9
        L1d:
            bj3.j r4 = r3.m4063P1()
            boolean r4 = r4.m28961m()
            if (r4 == 0) goto L40
            bj3.h r3 = r3.m4056K1(r9)
            r3.mo4128l1()
            lj3.u r4 = r2.m164685b()
            ij3.j r5 = r4.getType()
            java.lang.Object r3 = sj3.AbstractC68909e.m215292a(r3, r10, r5)
            if (r3 == 0) goto L40
            r4.mo138862E(r11, r3)
            goto L17
        L40:
            boolean r3 = r2.m164688e()
            if (r3 != 0) goto L5e
            ij3.j r3 = r8.f209676a
            lj3.u r4 = r2.m164685b()
            java.lang.String r4 = r4.getName()
            java.lang.String r2 = r2.m164687d()
            java.lang.Object[] r2 = new java.lang.Object[]{r2}
            java.lang.String r5 = "Missing external type id property '%s' (and no 'defaultImpl' specified)"
            r10.m103951I0(r3, r4, r5, r2)
            goto L7b
        L5e:
            java.lang.String r1 = r2.m164684a()
            if (r1 != 0) goto L7b
            ij3.j r3 = r8.f209676a
            lj3.u r4 = r2.m164685b()
            java.lang.String r4 = r4.getName()
            java.lang.String r2 = r2.m164687d()
            java.lang.Object[] r2 = new java.lang.Object[]{r2}
            java.lang.String r5 = "Invalid default type id for property '%s': `null` returned by TypeIdResolver"
            r10.m103951I0(r3, r4, r5, r2)
        L7b:
            r2 = r8
            r3 = r9
            r4 = r10
            r5 = r11
            r7 = r1
            goto Lb6
        L81:
            ak3.y[] r3 = r8.f209680e
            r3 = r3[r6]
            if (r3 != 0) goto L7b
            lj3.u r8 = r2.m164685b()
            boolean r9 = r8.m188579d()
            if (r9 != 0) goto L9c
            ij3.h r9 = ij3.EnumC34819h.FAIL_ON_MISSING_EXTERNAL_TYPE_ID_PROPERTY
            boolean r9 = r10.m104002t0(r9)
            if (r9 == 0) goto L9a
            goto L9c
        L9a:
            r5 = r11
            goto Lc1
        L9c:
            java.lang.Class r9 = r11.getClass()
            java.lang.String r0 = r8.getName()
            java.lang.String r8 = r8.getName()
            java.lang.String r1 = r2.m164687d()
            java.lang.Object[] r8 = new java.lang.Object[]{r8, r1}
            java.lang.String r1 = "Missing property '%s' for external type id '%s'"
            r10.m103953J0(r9, r0, r1, r8)
            return r11
        Lb6:
            r2.m164674b(r3, r4, r5, r6, r7)
        Lb9:
            int r6 = r6 + 1
            r8 = r2
            r9 = r3
            r10 = r4
            r11 = r5
            goto L5
        Lc1:
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: mj3.C52355g.m164676e(bj3.h, ij3.g, java.lang.Object):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x005e  */
    /* renamed from: f */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object m164677f(bj3.AbstractC6657h r11, ij3.AbstractC34818g r12, mj3.C52373y r13, mj3.C52370v r14) throws java.io.IOException {
        /*
            r10 = this;
            mj3.g$b[] r0 = r10.f209677b
            int r0 = r0.length
            java.lang.Object[] r1 = new java.lang.Object[r0]
            r2 = 0
            r3 = r2
        L7:
            if (r3 >= r0) goto Lca
            java.lang.String[] r4 = r10.f209679d
            r4 = r4[r3]
            mj3.g$b[] r5 = r10.f209677b
            r5 = r5[r3]
            if (r4 != 0) goto L46
            ak3.y[] r6 = r10.f209680e
            r6 = r6[r3]
            if (r6 == 0) goto Lc6
            bj3.j r6 = r6.m4063P1()
            bj3.j r7 = bj3.EnumC6659j.VALUE_NULL
            if (r6 != r7) goto L23
            goto Lc6
        L23:
            boolean r6 = r5.m164688e()
            if (r6 != 0) goto L41
            ij3.j r6 = r10.f209676a
            lj3.u r7 = r5.m164685b()
            java.lang.String r7 = r7.getName()
            java.lang.String r8 = r5.m164687d()
            java.lang.Object[] r8 = new java.lang.Object[]{r8}
            java.lang.String r9 = "Missing external type id property '%s'"
            r12.m103951I0(r6, r7, r9, r8)
            goto L79
        L41:
            java.lang.String r4 = r5.m164684a()
            goto L79
        L46:
            ak3.y[] r6 = r10.f209680e
            r6 = r6[r3]
            if (r6 != 0) goto L79
            lj3.u r6 = r5.m164685b()
            boolean r7 = r6.m188579d()
            if (r7 != 0) goto L5e
            ij3.h r7 = ij3.EnumC34819h.FAIL_ON_MISSING_EXTERNAL_TYPE_ID_PROPERTY
            boolean r7 = r12.m104002t0(r7)
            if (r7 == 0) goto L79
        L5e:
            ij3.j r7 = r10.f209676a
            java.lang.String r8 = r6.getName()
            java.lang.String r6 = r6.getName()
            mj3.g$b[] r9 = r10.f209677b
            r9 = r9[r3]
            java.lang.String r9 = r9.m164687d()
            java.lang.Object[] r6 = new java.lang.Object[]{r6, r9}
            java.lang.String r9 = "Missing property '%s' for external type id '%s'"
            r12.m103951I0(r7, r8, r9, r6)
        L79:
            ak3.y[] r6 = r10.f209680e
            r6 = r6[r3]
            if (r6 == 0) goto L85
            java.lang.Object r6 = r10.m164673a(r11, r12, r3, r4)
            r1[r3] = r6
        L85:
            lj3.u r6 = r5.m164685b()
            int r7 = r6.mo138873q()
            if (r7 < 0) goto Lc6
            r7 = r1[r3]
            r13.m164726b(r6, r7)
            lj3.u r5 = r5.m164686c()
            if (r5 == 0) goto Lc6
            int r6 = r5.mo138873q()
            if (r6 < 0) goto Lc6
            ij3.j r6 = r5.getType()
            java.lang.Class<java.lang.String> r7 = java.lang.String.class
            boolean r6 = r6.m104062z(r7)
            if (r6 == 0) goto Lad
            goto Lc3
        Lad:
            ak3.y r6 = r12.m104011y(r11)
            r6.mo4094s1(r4)
            ij3.k r4 = r5.mo138946w()
            bj3.h r7 = r6.m4059M1()
            java.lang.Object r4 = r4.deserialize(r7, r12)
            r6.close()
        Lc3:
            r13.m164726b(r5, r4)
        Lc6:
            int r3 = r3 + 1
            goto L7
        Lca:
            java.lang.Object r11 = r14.m164718a(r12, r13)
        Lce:
            if (r2 >= r0) goto Le6
            mj3.g$b[] r12 = r10.f209677b
            r12 = r12[r2]
            lj3.u r12 = r12.m164685b()
            int r13 = r12.mo138873q()
            if (r13 >= 0) goto Le3
            r13 = r1[r2]
            r12.mo138862E(r11, r13)
        Le3:
            int r2 = r2 + 1
            goto Lce
        Le6:
            return r11
        */
        throw new UnsupportedOperationException("Method not decompiled: mj3.C52355g.m164677f(bj3.h, ij3.g, mj3.y, mj3.v):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x00a3  */
    /* renamed from: g */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public boolean m164678g(bj3.AbstractC6657h r10, ij3.AbstractC34818g r11, java.lang.String r12, java.lang.Object r13) throws java.io.IOException {
        /*
            r9 = this;
            java.util.Map<java.lang.String, java.lang.Object> r0 = r9.f209678c
            java.lang.Object r0 = r0.get(r12)
            if (r0 != 0) goto La
            r9 = 0
            return r9
        La:
            boolean r1 = r0 instanceof java.util.List
            r2 = 1
            if (r1 == 0) goto L6f
            java.util.List r0 = (java.util.List) r0
            java.util.Iterator r13 = r0.iterator()
            java.lang.Object r0 = r13.next()
            java.lang.Integer r0 = (java.lang.Integer) r0
            mj3.g$b[] r1 = r9.f209677b
            int r3 = r0.intValue()
            r1 = r1[r3]
            boolean r12 = r1.m164689f(r12)
            if (r12 == 0) goto L4d
            java.lang.String r11 = r10.mo4132q0()
            r10.mo28945u1()
            java.lang.String[] r10 = r9.f209679d
            int r12 = r0.intValue()
            r10[r12] = r11
        L38:
            boolean r10 = r13.hasNext()
            if (r10 == 0) goto L6e
            java.lang.String[] r10 = r9.f209679d
            java.lang.Object r12 = r13.next()
            java.lang.Integer r12 = (java.lang.Integer) r12
            int r12 = r12.intValue()
            r10[r12] = r11
            goto L38
        L4d:
            ak3.y r10 = r11.m104007w(r10)
            ak3.y[] r11 = r9.f209680e
            int r12 = r0.intValue()
            r11[r12] = r10
        L59:
            boolean r11 = r13.hasNext()
            if (r11 == 0) goto L6e
            ak3.y[] r11 = r9.f209680e
            java.lang.Object r12 = r13.next()
            java.lang.Integer r12 = (java.lang.Integer) r12
            int r12 = r12.intValue()
            r11[r12] = r10
            goto L59
        L6e:
            return r2
        L6f:
            java.lang.Integer r0 = (java.lang.Integer) r0
            int r7 = r0.intValue()
            mj3.g$b[] r0 = r9.f209677b
            r0 = r0[r7]
            boolean r12 = r0.m164689f(r12)
            if (r12 == 0) goto L93
            java.lang.String[] r12 = r9.f209679d
            java.lang.String r0 = r10.mo28918N0()
            r12[r7] = r0
            r10.mo28945u1()
            if (r13 == 0) goto Lb5
            ak3.y[] r12 = r9.f209680e
            r12 = r12[r7]
            if (r12 == 0) goto Lb5
            goto La3
        L93:
            ak3.y r12 = r11.m104007w(r10)
            ak3.y[] r0 = r9.f209680e
            r0[r7] = r12
            if (r13 == 0) goto Lb5
            java.lang.String[] r12 = r9.f209679d
            r12 = r12[r7]
            if (r12 == 0) goto Lb5
        La3:
            java.lang.String[] r12 = r9.f209679d
            r8 = r12[r7]
            r0 = 0
            r12[r7] = r0
            r3 = r9
            r4 = r10
            r5 = r11
            r6 = r13
            r3.m164674b(r4, r5, r6, r7, r8)
            ak3.y[] r9 = r3.f209680e
            r9[r7] = r0
        Lb5:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: mj3.C52355g.m164678g(bj3.h, ij3.g, java.lang.String, java.lang.Object):boolean");
    }

    /* renamed from: h */
    public boolean m164679h(AbstractC6657h abstractC6657h, AbstractC34818g abstractC34818g, String str, Object obj) throws IOException {
        Object obj2 = this.f209678c.get(str);
        boolean z14 = false;
        if (obj2 == null) {
            return false;
        }
        String strMo4132q0 = abstractC6657h.mo4132q0();
        if (!(obj2 instanceof List)) {
            return m164675c(abstractC6657h, abstractC34818g, str, obj, strMo4132q0, ((Integer) obj2).intValue());
        }
        Iterator it = ((List) obj2).iterator();
        while (it.hasNext()) {
            C52355g c52355g = this;
            AbstractC6657h abstractC6657h2 = abstractC6657h;
            AbstractC34818g abstractC34818g2 = abstractC34818g;
            String str2 = str;
            Object obj3 = obj;
            if (c52355g.m164675c(abstractC6657h2, abstractC34818g2, str2, obj3, strMo4132q0, ((Integer) it.next()).intValue())) {
                z14 = true;
            }
            this = c52355g;
            abstractC6657h = abstractC6657h2;
            abstractC34818g = abstractC34818g2;
            str = str2;
            obj = obj3;
        }
        return z14;
    }

    /* renamed from: i */
    public C52355g m164680i() {
        return new C52355g(this);
    }

    public C52355g(C52355g c52355g) {
        this.f209676a = c52355g.f209676a;
        b[] bVarArr = c52355g.f209677b;
        this.f209677b = bVarArr;
        this.f209678c = c52355g.f209678c;
        int length = bVarArr.length;
        this.f209679d = new String[length];
        this.f209680e = new C1280y[length];
    }
}
