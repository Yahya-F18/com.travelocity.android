package com.google.protobuf;

import com.google.protobuf.C19523v1;
import java.io.IOException;

/* compiled from: MapEntryLite.java */
/* renamed from: com.google.protobuf.l0 */
/* loaded from: classes11.dex */
public class C19492l0<K, V> {

    /* renamed from: a */
    public final a<K, V> f64502a;

    /* renamed from: b */
    public final K f64503b;

    /* renamed from: c */
    public final V f64504c;

    /* compiled from: MapEntryLite.java */
    /* renamed from: com.google.protobuf.l0$a */
    public static class a<K, V> {

        /* renamed from: a */
        public final C19523v1.b f64505a;

        /* renamed from: b */
        public final K f64506b;

        /* renamed from: c */
        public final C19523v1.b f64507c;

        /* renamed from: d */
        public final V f64508d;

        public a(C19523v1.b bVar, K k14, C19523v1.b bVar2, V v14) {
            this.f64505a = bVar;
            this.f64506b = k14;
            this.f64507c = bVar2;
            this.f64508d = v14;
        }
    }

    public C19492l0(C19523v1.b bVar, K k14, C19523v1.b bVar2, V v14) {
        this.f64502a = new a<>(bVar, k14, bVar2, v14);
        this.f64503b = k14;
        this.f64504c = v14;
    }

    /* renamed from: b */
    public static <K, V> int m54569b(a<K, V> aVar, K k14, V v14) {
        return C19515t.m54776d(aVar.f64505a, 1, k14) + C19515t.m54776d(aVar.f64507c, 2, v14);
    }

    /* renamed from: d */
    public static <K, V> C19492l0<K, V> m54570d(C19523v1.b bVar, K k14, C19523v1.b bVar2, V v14) {
        return new C19492l0<>(bVar, k14, bVar2, v14);
    }

    /* renamed from: e */
    public static <K, V> void m54571e(CodedOutputStream codedOutputStream, a<K, V> aVar, K k14, V v14) throws IOException {
        C19515t.m54773A(codedOutputStream, aVar.f64505a, 1, k14);
        C19515t.m54773A(codedOutputStream, aVar.f64507c, 2, v14);
    }

    /* renamed from: a */
    public int m54572a(int i14, K k14, V v14) {
        return CodedOutputStream.m54034V(i14) + CodedOutputStream.m54016D(m54569b(this.f64502a, k14, v14));
    }

    /* renamed from: c */
    public a<K, V> m54573c() {
        return this.f64502a;
    }
}
