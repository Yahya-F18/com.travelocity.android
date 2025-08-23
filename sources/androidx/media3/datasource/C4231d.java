package androidx.media3.datasource;

import android.net.Uri;
import androidx.media3.datasource.C4231d;
import androidx.media3.datasource.InterfaceC4223a;
import java.io.IOException;
import p336j5.C36137f;
import p336j5.InterfaceC36146o;

/* compiled from: PlaceholderDataSource.java */
/* renamed from: androidx.media3.datasource.d */
/* loaded from: classes.dex */
public final class C4231d implements InterfaceC4223a {

    /* renamed from: a */
    public static final C4231d f23221a = new C4231d();

    /* renamed from: b */
    public static final InterfaceC4223a.a f23222b = new InterfaceC4223a.a() { // from class: j5.k
        @Override // androidx.media3.datasource.InterfaceC4223a.a
        /* renamed from: a */
        public final InterfaceC4223a mo19446a() {
            return C4231d.m19534o();
        }
    };

    /* renamed from: o */
    public static /* synthetic */ C4231d m19534o() {
        return new C4231d();
    }

    @Override // androidx.media3.datasource.InterfaceC4223a
    /* renamed from: a */
    public long mo19440a(C36137f c36137f) throws IOException {
        throw new IOException("PlaceholderDataSource cannot be opened");
    }

    @Override // androidx.media3.datasource.InterfaceC4223a
    /* renamed from: g */
    public Uri mo19441g() {
        return null;
    }

    @Override // p200e5.InterfaceC24014k
    public int read(byte[] bArr, int i14, int i15) {
        throw new UnsupportedOperationException();
    }

    @Override // androidx.media3.datasource.InterfaceC4223a
    public void close() {
    }

    @Override // androidx.media3.datasource.InterfaceC4223a
    /* renamed from: d */
    public void mo19452d(InterfaceC36146o interfaceC36146o) {
    }
}
