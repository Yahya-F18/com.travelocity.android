package androidx.media3.datasource;

import android.content.Context;
import android.net.Uri;
import androidx.media3.common.util.C4176a;
import androidx.media3.common.util.C4197k0;
import androidx.media3.common.util.C4203p;
import androidx.media3.datasource.C4225c;
import androidx.media3.datasource.InterfaceC4223a;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import p336j5.C36133b;
import p336j5.C36137f;
import p336j5.InterfaceC36146o;

/* compiled from: DefaultDataSource.java */
/* renamed from: androidx.media3.datasource.b */
/* loaded from: classes.dex */
public final class C4224b implements InterfaceC4223a {

    /* renamed from: a */
    public final Context f23127a;

    /* renamed from: b */
    public final List<InterfaceC36146o> f23128b = new ArrayList();

    /* renamed from: c */
    public final InterfaceC4223a f23129c;

    /* renamed from: d */
    public InterfaceC4223a f23130d;

    /* renamed from: e */
    public InterfaceC4223a f23131e;

    /* renamed from: f */
    public InterfaceC4223a f23132f;

    /* renamed from: g */
    public InterfaceC4223a f23133g;

    /* renamed from: h */
    public InterfaceC4223a f23134h;

    /* renamed from: i */
    public InterfaceC4223a f23135i;

    /* renamed from: j */
    public InterfaceC4223a f23136j;

    /* renamed from: k */
    public InterfaceC4223a f23137k;

    /* compiled from: DefaultDataSource.java */
    /* renamed from: androidx.media3.datasource.b$a */
    public static final class a implements InterfaceC4223a.a {

        /* renamed from: a */
        public final Context f23138a;

        /* renamed from: b */
        public final InterfaceC4223a.a f23139b;

        /* renamed from: c */
        public InterfaceC36146o f23140c;

        public a(Context context) {
            this(context, new C4225c.b());
        }

        @Override // androidx.media3.datasource.InterfaceC4223a.a
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public C4224b mo19446a() {
            C4224b c4224b = new C4224b(this.f23138a, this.f23139b.mo19446a());
            InterfaceC36146o interfaceC36146o = this.f23140c;
            if (interfaceC36146o != null) {
                c4224b.mo19452d(interfaceC36146o);
            }
            return c4224b;
        }

        public a(Context context, InterfaceC4223a.a aVar) {
            this.f23138a = context.getApplicationContext();
            this.f23139b = aVar;
        }
    }

    public C4224b(Context context, InterfaceC4223a interfaceC4223a) {
        this.f23127a = context.getApplicationContext();
        this.f23129c = (InterfaceC4223a) C4176a.m19074e(interfaceC4223a);
    }

    @Override // androidx.media3.datasource.InterfaceC4223a
    /* renamed from: a */
    public long mo19440a(C36137f c36137f) throws IOException {
        C4176a.m19076g(this.f23137k == null);
        String scheme = c36137f.f138663a.getScheme();
        if (C4197k0.m19207L0(c36137f.f138663a)) {
            String path = c36137f.f138663a.getPath();
            if (path == null || !path.startsWith("/android_asset/")) {
                this.f23137k = m19457s();
            } else {
                this.f23137k = m19454p();
            }
        } else if ("asset".equals(scheme)) {
            this.f23137k = m19454p();
        } else if ("content".equals(scheme)) {
            this.f23137k = m19455q();
        } else if ("rtmp".equals(scheme)) {
            this.f23137k = m19459u();
        } else if ("udp".equals(scheme)) {
            this.f23137k = m19460v();
        } else if ("data".equals(scheme)) {
            this.f23137k = m19456r();
        } else if ("rawresource".equals(scheme) || "android.resource".equals(scheme)) {
            this.f23137k = m19458t();
        } else {
            this.f23137k = this.f23129c;
        }
        return this.f23137k.mo19440a(c36137f);
    }

    @Override // androidx.media3.datasource.InterfaceC4223a
    /* renamed from: c */
    public Map<String, List<String>> mo19451c() {
        InterfaceC4223a interfaceC4223a = this.f23137k;
        return interfaceC4223a == null ? Collections.EMPTY_MAP : interfaceC4223a.mo19451c();
    }

    @Override // androidx.media3.datasource.InterfaceC4223a
    public void close() throws IOException {
        InterfaceC4223a interfaceC4223a = this.f23137k;
        if (interfaceC4223a != null) {
            try {
                interfaceC4223a.close();
            } finally {
                this.f23137k = null;
            }
        }
    }

    @Override // androidx.media3.datasource.InterfaceC4223a
    /* renamed from: d */
    public void mo19452d(InterfaceC36146o interfaceC36146o) {
        C4176a.m19074e(interfaceC36146o);
        this.f23129c.mo19452d(interfaceC36146o);
        this.f23128b.add(interfaceC36146o);
        m19461w(this.f23130d, interfaceC36146o);
        m19461w(this.f23131e, interfaceC36146o);
        m19461w(this.f23132f, interfaceC36146o);
        m19461w(this.f23133g, interfaceC36146o);
        m19461w(this.f23134h, interfaceC36146o);
        m19461w(this.f23135i, interfaceC36146o);
        m19461w(this.f23136j, interfaceC36146o);
    }

    @Override // androidx.media3.datasource.InterfaceC4223a
    /* renamed from: g */
    public Uri mo19441g() {
        InterfaceC4223a interfaceC4223a = this.f23137k;
        if (interfaceC4223a == null) {
            return null;
        }
        return interfaceC4223a.mo19441g();
    }

    /* renamed from: o */
    public final void m19453o(InterfaceC4223a interfaceC4223a) {
        for (int i14 = 0; i14 < this.f23128b.size(); i14++) {
            interfaceC4223a.mo19452d(this.f23128b.get(i14));
        }
    }

    /* renamed from: p */
    public final InterfaceC4223a m19454p() {
        if (this.f23131e == null) {
            AssetDataSource assetDataSource = new AssetDataSource(this.f23127a);
            this.f23131e = assetDataSource;
            m19453o(assetDataSource);
        }
        return this.f23131e;
    }

    /* renamed from: q */
    public final InterfaceC4223a m19455q() {
        if (this.f23132f == null) {
            ContentDataSource contentDataSource = new ContentDataSource(this.f23127a);
            this.f23132f = contentDataSource;
            m19453o(contentDataSource);
        }
        return this.f23132f;
    }

    /* renamed from: r */
    public final InterfaceC4223a m19456r() {
        if (this.f23135i == null) {
            C36133b c36133b = new C36133b();
            this.f23135i = c36133b;
            m19453o(c36133b);
        }
        return this.f23135i;
    }

    @Override // p200e5.InterfaceC24014k
    public int read(byte[] bArr, int i14, int i15) throws IOException {
        return ((InterfaceC4223a) C4176a.m19074e(this.f23137k)).read(bArr, i14, i15);
    }

    /* renamed from: s */
    public final InterfaceC4223a m19457s() {
        if (this.f23130d == null) {
            FileDataSource fileDataSource = new FileDataSource();
            this.f23130d = fileDataSource;
            m19453o(fileDataSource);
        }
        return this.f23130d;
    }

    /* renamed from: t */
    public final InterfaceC4223a m19458t() {
        if (this.f23136j == null) {
            RawResourceDataSource rawResourceDataSource = new RawResourceDataSource(this.f23127a);
            this.f23136j = rawResourceDataSource;
            m19453o(rawResourceDataSource);
        }
        return this.f23136j;
    }

    /* renamed from: u */
    public final InterfaceC4223a m19459u() {
        if (this.f23133g == null) {
            try {
                InterfaceC4223a interfaceC4223a = (InterfaceC4223a) Class.forName("androidx.media3.datasource.rtmp.RtmpDataSource").getConstructor(null).newInstance(null);
                this.f23133g = interfaceC4223a;
                m19453o(interfaceC4223a);
            } catch (ClassNotFoundException unused) {
                C4203p.m19342h("DefaultDataSource", "Attempting to play RTMP stream without depending on the RTMP extension");
            } catch (Exception e14) {
                throw new RuntimeException("Error instantiating RTMP extension", e14);
            }
            if (this.f23133g == null) {
                this.f23133g = this.f23129c;
            }
        }
        return this.f23133g;
    }

    /* renamed from: v */
    public final InterfaceC4223a m19460v() {
        if (this.f23134h == null) {
            UdpDataSource udpDataSource = new UdpDataSource();
            this.f23134h = udpDataSource;
            m19453o(udpDataSource);
        }
        return this.f23134h;
    }

    /* renamed from: w */
    public final void m19461w(InterfaceC4223a interfaceC4223a, InterfaceC36146o interfaceC36146o) {
        if (interfaceC4223a != null) {
            interfaceC4223a.mo19452d(interfaceC36146o);
        }
    }
}
