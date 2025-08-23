package androidx.media3.exoplayer.source;

import android.net.Uri;
import androidx.media3.common.util.C4176a;
import androidx.media3.common.util.C4212y;
import androidx.media3.datasource.InterfaceC4223a;
import com.expedia.bookings.data.SuggestionResultType;
import java.io.IOException;
import java.util.List;
import java.util.Map;
import p336j5.C36137f;
import p336j5.InterfaceC36146o;

/* compiled from: IcyDataSource.java */
/* renamed from: androidx.media3.exoplayer.source.h */
/* loaded from: classes.dex */
public final class C4430h implements InterfaceC4223a {

    /* renamed from: a */
    public final InterfaceC4223a f24570a;

    /* renamed from: b */
    public final int f24571b;

    /* renamed from: c */
    public final a f24572c;

    /* renamed from: d */
    public final byte[] f24573d;

    /* renamed from: e */
    public int f24574e;

    /* compiled from: IcyDataSource.java */
    /* renamed from: androidx.media3.exoplayer.source.h$a */
    public interface a {
        /* renamed from: a */
        void mo21130a(C4212y c4212y);
    }

    public C4430h(InterfaceC4223a interfaceC4223a, int i14, a aVar) {
        C4176a.m19070a(i14 > 0);
        this.f24570a = interfaceC4223a;
        this.f24571b = i14;
        this.f24572c = aVar;
        this.f24573d = new byte[1];
        this.f24574e = i14;
    }

    @Override // androidx.media3.datasource.InterfaceC4223a
    /* renamed from: a */
    public long mo19440a(C36137f c36137f) {
        throw new UnsupportedOperationException();
    }

    @Override // androidx.media3.datasource.InterfaceC4223a
    /* renamed from: c */
    public Map<String, List<String>> mo19451c() {
        return this.f24570a.mo19451c();
    }

    @Override // androidx.media3.datasource.InterfaceC4223a
    public void close() {
        throw new UnsupportedOperationException();
    }

    @Override // androidx.media3.datasource.InterfaceC4223a
    /* renamed from: d */
    public void mo19452d(InterfaceC36146o interfaceC36146o) {
        C4176a.m19074e(interfaceC36146o);
        this.f24570a.mo19452d(interfaceC36146o);
    }

    @Override // androidx.media3.datasource.InterfaceC4223a
    /* renamed from: g */
    public Uri mo19441g() {
        return this.f24570a.mo19441g();
    }

    /* renamed from: o */
    public final boolean m21129o() throws IOException {
        if (this.f24570a.read(this.f24573d, 0, 1) == -1) {
            return false;
        }
        int i14 = (this.f24573d[0] & SuggestionResultType.REGION) << 4;
        if (i14 == 0) {
            return true;
        }
        byte[] bArr = new byte[i14];
        int i15 = i14;
        int i16 = 0;
        while (i15 > 0) {
            int i17 = this.f24570a.read(bArr, i16, i15);
            if (i17 == -1) {
                return false;
            }
            i16 += i17;
            i15 -= i17;
        }
        while (i14 > 0 && bArr[i14 - 1] == 0) {
            i14--;
        }
        if (i14 > 0) {
            this.f24572c.mo21130a(new C4212y(bArr, i14));
        }
        return true;
    }

    @Override // p200e5.InterfaceC24014k
    public int read(byte[] bArr, int i14, int i15) throws IOException {
        if (this.f24574e == 0) {
            if (!m21129o()) {
                return -1;
            }
            this.f24574e = this.f24571b;
        }
        int i16 = this.f24570a.read(bArr, i14, Math.min(this.f24574e, i15));
        if (i16 != -1) {
            this.f24574e -= i16;
        }
        return i16;
    }
}
