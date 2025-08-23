package mj3;

import ak3.InterfaceC1265j;
import ij3.AbstractC34821j;
import java.util.Collection;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.Set;
import zj3.C87928o;

/* compiled from: JavaUtilCollectionsDeserializers.java */
/* renamed from: mj3.l */
/* loaded from: classes10.dex */
public abstract class AbstractC52360l {

    /* compiled from: JavaUtilCollectionsDeserializers.java */
    /* renamed from: mj3.l$a */
    public static class a implements InterfaceC1265j<Object, Object> {

        /* renamed from: a */
        public final AbstractC34821j f209698a;

        /* renamed from: b */
        public final int f209699b;

        public a(int i14, AbstractC34821j abstractC34821j) {
            this.f209698a = abstractC34821j;
            this.f209699b = i14;
        }

        @Override // ak3.InterfaceC1265j
        /* renamed from: a */
        public AbstractC34821j mo3936a(C87928o c87928o) {
            return this.f209698a;
        }

        @Override // ak3.InterfaceC1265j
        /* renamed from: b */
        public AbstractC34821j mo3937b(C87928o c87928o) {
            return this.f209698a;
        }

        /* renamed from: c */
        public final void m164701c(int i14) {
            if (i14 == 1) {
                return;
            }
            throw new IllegalArgumentException("Can not deserialize Singleton container from " + i14 + " entries");
        }

        @Override // ak3.InterfaceC1265j
        public Object convert(Object obj) {
            if (obj == null) {
                return null;
            }
            switch (this.f209699b) {
                case 1:
                    Set set = (Set) obj;
                    m164701c(set.size());
                    return Collections.singleton(set.iterator().next());
                case 2:
                    List list = (List) obj;
                    m164701c(list.size());
                    return Collections.singletonList(list.get(0));
                case 3:
                    Map map = (Map) obj;
                    m164701c(map.size());
                    Map.Entry entry = (Map.Entry) map.entrySet().iterator().next();
                    return Collections.singletonMap(entry.getKey(), entry.getValue());
                case 4:
                    return Collections.unmodifiableSet((Set) obj);
                case 5:
                    return Collections.unmodifiableList((List) obj);
                case 6:
                    return Collections.unmodifiableMap((Map) obj);
                case 7:
                    return Collections.synchronizedSet((Set) obj);
                case 8:
                    return Collections.synchronizedCollection((Collection) obj);
                case 9:
                    return Collections.synchronizedList((List) obj);
                case 10:
                    return Collections.synchronizedMap((Map) obj);
                default:
                    return obj;
            }
        }
    }

    /* renamed from: a */
    public static String m164692a(String str) {
        if (str.startsWith("Singleton")) {
            return str.substring(9);
        }
        return null;
    }

    /* renamed from: b */
    public static String m164693b(String str) {
        if (str.startsWith("Synchronized")) {
            return str.substring(12);
        }
        return null;
    }

    /* renamed from: c */
    public static String m164694c(String str) {
        if (str.startsWith("Unmodifiable")) {
            return str.substring(12);
        }
        return null;
    }

    /* renamed from: d */
    public static String m164695d(String str) {
        if (str.startsWith("java.util.Arrays$")) {
            return str.substring(17);
        }
        return null;
    }

    /* renamed from: e */
    public static String m164696e(String str) {
        if (str.startsWith("java.util.ImmutableCollections$")) {
            return str.substring(31);
        }
        return null;
    }

    /* renamed from: f */
    public static String m164697f(String str) {
        if (str.startsWith("java.util.Collections$")) {
            return str.substring(22);
        }
        return null;
    }

    /* renamed from: g */
    public static a m164698g(int i14, AbstractC34821j abstractC34821j, Class<?> cls) {
        return new a(i14, abstractC34821j.mo104046g(cls));
    }

    /* JADX WARN: Removed duplicated region for block: B:34:0x008c  */
    /* renamed from: h */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static ij3.AbstractC34822k<?> m164699h(ij3.AbstractC34818g r8, ij3.AbstractC34821j r9) throws com.fasterxml.jackson.databind.JsonMappingException {
        /*
            java.lang.Class r8 = r9.m104054r()
            java.lang.String r8 = r8.getName()
            java.lang.String r0 = "java.util."
            boolean r0 = r8.startsWith(r0)
            r1 = 0
            if (r0 != 0) goto L12
            return r1
        L12:
            java.lang.String r0 = m164697f(r8)
            r2 = 5
            r3 = 4
            java.lang.Class<java.util.Set> r4 = java.util.Set.class
            java.lang.String r5 = "Set"
            java.lang.Class<java.util.List> r6 = java.util.List.class
            java.lang.String r7 = "List"
            if (r0 == 0) goto L96
            java.lang.String r8 = m164694c(r0)
            if (r8 == 0) goto L3e
            boolean r0 = r8.endsWith(r5)
            if (r0 == 0) goto L33
            mj3.l$a r8 = m164698g(r3, r9, r4)
            goto L8d
        L33:
            boolean r8 = r8.endsWith(r7)
            if (r8 == 0) goto L8c
            mj3.l$a r8 = m164698g(r2, r9, r6)
            goto L8d
        L3e:
            java.lang.String r8 = m164692a(r0)
            if (r8 == 0) goto L5c
            boolean r0 = r8.endsWith(r5)
            if (r0 == 0) goto L50
            r8 = 1
            mj3.l$a r8 = m164698g(r8, r9, r4)
            goto L8d
        L50:
            boolean r8 = r8.endsWith(r7)
            if (r8 == 0) goto L8c
            r8 = 2
            mj3.l$a r8 = m164698g(r8, r9, r6)
            goto L8d
        L5c:
            java.lang.String r8 = m164693b(r0)
            if (r8 == 0) goto L8c
            boolean r0 = r8.endsWith(r5)
            if (r0 == 0) goto L6e
            r8 = 7
            mj3.l$a r8 = m164698g(r8, r9, r4)
            goto L8d
        L6e:
            boolean r0 = r8.endsWith(r7)
            if (r0 == 0) goto L7b
            r8 = 9
            mj3.l$a r8 = m164698g(r8, r9, r6)
            goto L8d
        L7b:
            java.lang.String r0 = "Collection"
            boolean r8 = r8.endsWith(r0)
            if (r8 == 0) goto L8c
            r8 = 8
            java.lang.Class<java.util.Collection> r0 = java.util.Collection.class
            mj3.l$a r8 = m164698g(r8, r9, r0)
            goto L8d
        L8c:
            r8 = r1
        L8d:
            if (r8 != 0) goto L90
            return r1
        L90:
            nj3.a0 r9 = new nj3.a0
            r9.<init>(r8)
            return r9
        L96:
            java.lang.String r0 = m164695d(r8)
            if (r0 == 0) goto Lad
            boolean r8 = r0.contains(r7)
            if (r8 == 0) goto Lac
            nj3.a0 r8 = new nj3.a0
            mj3.l$a r9 = m164698g(r2, r9, r6)
            r8.<init>(r9)
            return r8
        Lac:
            return r1
        Lad:
            java.lang.String r8 = m164696e(r8)
            if (r8 == 0) goto Ld5
            boolean r0 = r8.contains(r7)
            if (r0 == 0) goto Lc5
            nj3.a0 r8 = new nj3.a0
            r0 = 11
            mj3.l$a r9 = m164698g(r0, r9, r6)
            r8.<init>(r9)
            return r8
        Lc5:
            boolean r8 = r8.contains(r5)
            if (r8 == 0) goto Ld5
            nj3.a0 r8 = new nj3.a0
            mj3.l$a r9 = m164698g(r3, r9, r4)
            r8.<init>(r9)
            return r8
        Ld5:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: mj3.AbstractC52360l.m164699h(ij3.g, ij3.j):ij3.k");
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x005b  */
    /* renamed from: i */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static ij3.AbstractC34822k<?> m164700i(ij3.AbstractC34818g r5, ij3.AbstractC34821j r6) throws com.fasterxml.jackson.databind.JsonMappingException {
        /*
            java.lang.Class r5 = r6.m104054r()
            java.lang.String r5 = r5.getName()
            java.lang.String r0 = m164697f(r5)
            r1 = 6
            java.lang.Class<java.util.Map> r2 = java.util.Map.class
            java.lang.String r3 = "Map"
            r4 = 0
            if (r0 == 0) goto L4a
            java.lang.String r5 = m164694c(r0)
            if (r5 == 0) goto L25
            boolean r5 = r5.contains(r3)
            if (r5 == 0) goto L5b
            mj3.l$a r5 = m164698g(r1, r6, r2)
            goto L5c
        L25:
            java.lang.String r5 = m164692a(r0)
            if (r5 == 0) goto L37
            boolean r5 = r5.contains(r3)
            if (r5 == 0) goto L5b
            r5 = 3
            mj3.l$a r5 = m164698g(r5, r6, r2)
            goto L5c
        L37:
            java.lang.String r5 = m164693b(r0)
            if (r5 == 0) goto L5b
            boolean r5 = r5.contains(r3)
            if (r5 == 0) goto L5b
            r5 = 10
            mj3.l$a r5 = m164698g(r5, r6, r2)
            goto L5c
        L4a:
            java.lang.String r5 = m164696e(r5)
            if (r5 == 0) goto L5b
            boolean r5 = r5.contains(r3)
            if (r5 == 0) goto L5b
            mj3.l$a r5 = m164698g(r1, r6, r2)
            goto L5c
        L5b:
            r5 = r4
        L5c:
            if (r5 != 0) goto L5f
            return r4
        L5f:
            nj3.a0 r6 = new nj3.a0
            r6.<init>(r5)
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: mj3.AbstractC52360l.m164700i(ij3.g, ij3.j):ij3.k");
    }
}
