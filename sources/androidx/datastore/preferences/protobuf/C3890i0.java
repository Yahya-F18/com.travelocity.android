package androidx.datastore.preferences.protobuf;

import androidx.datastore.preferences.protobuf.C3915q1;
import java.io.IOException;

/* compiled from: MapEntryLite.java */
/* renamed from: androidx.datastore.preferences.protobuf.i0 */
/* loaded from: classes.dex */
public class C3890i0<K, V> {

    /* renamed from: a */
    public final a<K, V> f21589a;

    /* renamed from: b */
    public final K f21590b;

    /* renamed from: c */
    public final V f21591c;

    /* compiled from: MapEntryLite.java */
    /* renamed from: androidx.datastore.preferences.protobuf.i0$a */
    public static class a<K, V> {

        /* renamed from: a */
        public final C3915q1.b f21592a;

        /* renamed from: b */
        public final K f21593b;

        /* renamed from: c */
        public final C3915q1.b f21594c;

        /* renamed from: d */
        public final V f21595d;

        public a(C3915q1.b bVar, K k14, C3915q1.b bVar2, V v14) {
            this.f21592a = bVar;
            this.f21593b = k14;
            this.f21594c = bVar2;
            this.f21595d = v14;
        }
    }

    public C3890i0(C3915q1.b bVar, K k14, C3915q1.b bVar2, V v14) {
        this.f21589a = new a<>(bVar, k14, bVar2, v14);
        this.f21590b = k14;
        this.f21591c = v14;
    }

    /* renamed from: b */
    public static <K, V> int m17420b(a<K, V> aVar, K k14, V v14) {
        return C3921t.m17777d(aVar.f21592a, 1, k14) + C3921t.m17777d(aVar.f21594c, 2, v14);
    }

    /* renamed from: d */
    public static <K, V> C3890i0<K, V> m17421d(C3915q1.b bVar, K k14, C3915q1.b bVar2, V v14) {
        return new C3890i0<>(bVar, k14, bVar2, v14);
    }

    /* renamed from: e */
    public static <K, V> void m17422e(CodedOutputStream codedOutputStream, a<K, V> aVar, K k14, V v14) throws IOException {
        C3921t.m17785z(codedOutputStream, aVar.f21592a, 1, k14);
        C3921t.m17785z(codedOutputStream, aVar.f21594c, 2, v14);
    }

    /* renamed from: a */
    public int m17423a(int i14, K k14, V v14) {
        return CodedOutputStream.m16957V(i14) + CodedOutputStream.m16938C(m17420b(this.f21589a, k14, v14));
    }

    /* renamed from: c */
    public a<K, V> m17424c() {
        return this.f21589a;
    }
}
