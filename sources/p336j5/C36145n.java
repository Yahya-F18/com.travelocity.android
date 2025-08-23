package p336j5;

import android.net.Uri;
import androidx.media3.common.util.C4176a;
import androidx.media3.datasource.InterfaceC4223a;
import java.io.IOException;
import java.util.List;
import java.util.Map;

/* compiled from: TeeDataSource.java */
/* renamed from: j5.n */
/* loaded from: classes.dex */
public final class C36145n implements InterfaceC4223a {

    /* renamed from: a */
    public final InterfaceC4223a f138695a;

    /* renamed from: b */
    public final InterfaceC36134c f138696b;

    /* renamed from: c */
    public boolean f138697c;

    /* renamed from: d */
    public long f138698d;

    public C36145n(InterfaceC4223a interfaceC4223a, InterfaceC36134c interfaceC36134c) {
        this.f138695a = (InterfaceC4223a) C4176a.m19074e(interfaceC4223a);
        this.f138696b = (InterfaceC36134c) C4176a.m19074e(interfaceC36134c);
    }

    @Override // androidx.media3.datasource.InterfaceC4223a
    /* renamed from: a */
    public long mo19440a(C36137f c36137f) throws IOException {
        long jMo19440a = this.f138695a.mo19440a(c36137f);
        this.f138698d = jMo19440a;
        if (jMo19440a == 0) {
            return 0L;
        }
        if (c36137f.f138670h == -1 && jMo19440a != -1) {
            c36137f = c36137f.m108190f(0L, jMo19440a);
        }
        this.f138697c = true;
        this.f138696b.mo19491a(c36137f);
        return this.f138698d;
    }

    @Override // androidx.media3.datasource.InterfaceC4223a
    /* renamed from: c */
    public Map<String, List<String>> mo19451c() {
        return this.f138695a.mo19451c();
    }

    @Override // androidx.media3.datasource.InterfaceC4223a
    public void close() throws IOException {
        try {
            this.f138695a.close();
        } finally {
            if (this.f138697c) {
                this.f138697c = false;
                this.f138696b.close();
            }
        }
    }

    @Override // androidx.media3.datasource.InterfaceC4223a
    /* renamed from: d */
    public void mo19452d(InterfaceC36146o interfaceC36146o) {
        C4176a.m19074e(interfaceC36146o);
        this.f138695a.mo19452d(interfaceC36146o);
    }

    @Override // androidx.media3.datasource.InterfaceC4223a
    /* renamed from: g */
    public Uri mo19441g() {
        return this.f138695a.mo19441g();
    }

    @Override // p200e5.InterfaceC24014k
    public int read(byte[] bArr, int i14, int i15) throws IOException {
        if (this.f138698d == 0) {
            return -1;
        }
        int i16 = this.f138695a.read(bArr, i14, i15);
        if (i16 > 0) {
            this.f138696b.write(bArr, i14, i16);
            long j14 = this.f138698d;
            if (j14 != -1) {
                this.f138698d = j14 - i16;
            }
        }
        return i16;
    }
}
