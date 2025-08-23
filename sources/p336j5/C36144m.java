package p336j5;

import android.net.Uri;
import androidx.media3.common.util.C4176a;
import androidx.media3.datasource.InterfaceC4223a;
import java.io.IOException;
import java.util.Collections;
import java.util.List;
import java.util.Map;

/* compiled from: StatsDataSource.java */
/* renamed from: j5.m */
/* loaded from: classes.dex */
public final class C36144m implements InterfaceC4223a {

    /* renamed from: a */
    public final InterfaceC4223a f138691a;

    /* renamed from: b */
    public long f138692b;

    /* renamed from: c */
    public Uri f138693c = Uri.EMPTY;

    /* renamed from: d */
    public Map<String, List<String>> f138694d = Collections.EMPTY_MAP;

    public C36144m(InterfaceC4223a interfaceC4223a) {
        this.f138691a = (InterfaceC4223a) C4176a.m19074e(interfaceC4223a);
    }

    @Override // androidx.media3.datasource.InterfaceC4223a
    /* renamed from: a */
    public long mo19440a(C36137f c36137f) throws IOException {
        this.f138693c = c36137f.f138663a;
        this.f138694d = Collections.EMPTY_MAP;
        long jMo19440a = this.f138691a.mo19440a(c36137f);
        this.f138693c = (Uri) C4176a.m19074e(mo19441g());
        this.f138694d = mo19451c();
        return jMo19440a;
    }

    @Override // androidx.media3.datasource.InterfaceC4223a
    /* renamed from: c */
    public Map<String, List<String>> mo19451c() {
        return this.f138691a.mo19451c();
    }

    @Override // androidx.media3.datasource.InterfaceC4223a
    public void close() throws IOException {
        this.f138691a.close();
    }

    @Override // androidx.media3.datasource.InterfaceC4223a
    /* renamed from: d */
    public void mo19452d(InterfaceC36146o interfaceC36146o) {
        C4176a.m19074e(interfaceC36146o);
        this.f138691a.mo19452d(interfaceC36146o);
    }

    @Override // androidx.media3.datasource.InterfaceC4223a
    /* renamed from: g */
    public Uri mo19441g() {
        return this.f138691a.mo19441g();
    }

    /* renamed from: o */
    public long m108206o() {
        return this.f138692b;
    }

    /* renamed from: p */
    public Uri m108207p() {
        return this.f138693c;
    }

    /* renamed from: q */
    public Map<String, List<String>> m108208q() {
        return this.f138694d;
    }

    /* renamed from: r */
    public void m108209r() {
        this.f138692b = 0L;
    }

    @Override // p200e5.InterfaceC24014k
    public int read(byte[] bArr, int i14, int i15) throws IOException {
        int i16 = this.f138691a.read(bArr, i14, i15);
        if (i16 != -1) {
            this.f138692b += i16;
        }
        return i16;
    }
}
