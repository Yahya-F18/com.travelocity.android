package ge0;

import ge0.InterfaceC29710a;
import java.io.File;

/* compiled from: DiskLruCacheFactory.java */
/* renamed from: ge0.d */
/* loaded from: classes17.dex */
public class C29713d implements InterfaceC29710a.a {

    /* renamed from: a */
    public final long f110854a;

    /* renamed from: b */
    public final a f110855b;

    /* compiled from: DiskLruCacheFactory.java */
    /* renamed from: ge0.d$a */
    public interface a {
        /* renamed from: a */
        File mo88597a();
    }

    public C29713d(a aVar, long j14) {
        this.f110854a = j14;
        this.f110855b = aVar;
    }

    @Override // ge0.InterfaceC29710a.a
    public InterfaceC29710a build() {
        File fileMo88597a = this.f110855b.mo88597a();
        if (fileMo88597a == null) {
            return null;
        }
        if (fileMo88597a.isDirectory() || fileMo88597a.mkdirs()) {
            return C29714e.m88598c(fileMo88597a, this.f110854a);
        }
        return null;
    }
}
