package androidx.media3.exoplayer.upstream;

import android.net.Uri;
import androidx.media3.common.util.C4176a;
import androidx.media3.common.util.C4197k0;
import androidx.media3.datasource.InterfaceC4223a;
import androidx.media3.exoplayer.upstream.Loader;
import java.io.IOException;
import java.io.InputStream;
import java.util.List;
import java.util.Map;
import p336j5.C36135d;
import p336j5.C36137f;
import p336j5.C36144m;
import p632u5.C74793n;

/* compiled from: ParsingLoadable.java */
/* renamed from: androidx.media3.exoplayer.upstream.c */
/* loaded from: classes.dex */
public final class C4463c<T> implements Loader.InterfaceC4458e {

    /* renamed from: a */
    public final long f24829a;

    /* renamed from: b */
    public final C36137f f24830b;

    /* renamed from: c */
    public final int f24831c;

    /* renamed from: d */
    public final C36144m f24832d;

    /* renamed from: e */
    public final a<? extends T> f24833e;

    /* renamed from: f */
    public volatile T f24834f;

    /* compiled from: ParsingLoadable.java */
    /* renamed from: androidx.media3.exoplayer.upstream.c$a */
    public interface a<T> {
        /* renamed from: a */
        T mo20454a(Uri uri, InputStream inputStream) throws IOException;
    }

    public C4463c(InterfaceC4223a interfaceC4223a, Uri uri, int i14, a<? extends T> aVar) {
        this(interfaceC4223a, new C36137f.b().m108199i(uri).m108192b(1).m108191a(), i14, aVar);
    }

    /* renamed from: a */
    public long m21400a() {
        return this.f24832d.m108206o();
    }

    /* renamed from: c */
    public Map<String, List<String>> m21401c() {
        return this.f24832d.m108208q();
    }

    /* renamed from: d */
    public final T m21402d() {
        return this.f24834f;
    }

    /* renamed from: e */
    public Uri m21403e() {
        return this.f24832d.m108207p();
    }

    @Override // androidx.media3.exoplayer.upstream.Loader.InterfaceC4458e
    public final void load() throws IOException {
        this.f24832d.m108209r();
        C36135d c36135d = new C36135d(this.f24832d, this.f24830b);
        try {
            c36135d.m108183b();
            this.f24834f = this.f24833e.mo20454a((Uri) C4176a.m19074e(this.f24832d.mo19441g()), c36135d);
        } finally {
            C4197k0.m19272m(c36135d);
        }
    }

    public C4463c(InterfaceC4223a interfaceC4223a, C36137f c36137f, int i14, a<? extends T> aVar) {
        this.f24832d = new C36144m(interfaceC4223a);
        this.f24830b = c36137f;
        this.f24831c = i14;
        this.f24833e = aVar;
        this.f24829a = C74793n.m235080a();
    }

    @Override // androidx.media3.exoplayer.upstream.Loader.InterfaceC4458e
    /* renamed from: b */
    public final void mo21263b() {
    }
}
