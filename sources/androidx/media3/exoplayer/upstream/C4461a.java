package androidx.media3.exoplayer.upstream;

import androidx.media3.common.ParserException;
import androidx.media3.datasource.DataSourceException;
import androidx.media3.datasource.HttpDataSource$CleartextNotPermittedException;
import androidx.media3.datasource.HttpDataSource$InvalidResponseCodeException;
import androidx.media3.exoplayer.upstream.InterfaceC4462b;
import androidx.media3.exoplayer.upstream.Loader;
import java.io.FileNotFoundException;
import java.io.IOException;

/* compiled from: DefaultLoadErrorHandlingPolicy.java */
/* renamed from: androidx.media3.exoplayer.upstream.a */
/* loaded from: classes.dex */
public class C4461a implements InterfaceC4462b {

    /* renamed from: a */
    public final int f24818a;

    public C4461a() {
        this(-1);
    }

    @Override // androidx.media3.exoplayer.upstream.InterfaceC4462b
    /* renamed from: b */
    public InterfaceC4462b.b mo21394b(InterfaceC4462b.a aVar, InterfaceC4462b.c cVar) {
        if (!m21397e(cVar.f24827c)) {
            return null;
        }
        if (aVar.m21399a(1)) {
            return new InterfaceC4462b.b(1, 300000L);
        }
        if (aVar.m21399a(2)) {
            return new InterfaceC4462b.b(2, 60000L);
        }
        return null;
    }

    @Override // androidx.media3.exoplayer.upstream.InterfaceC4462b
    /* renamed from: c */
    public long mo21395c(InterfaceC4462b.c cVar) {
        IOException iOException = cVar.f24827c;
        if ((iOException instanceof ParserException) || (iOException instanceof FileNotFoundException) || (iOException instanceof HttpDataSource$CleartextNotPermittedException) || (iOException instanceof Loader.UnexpectedLoaderException) || DataSourceException.m19442a(iOException)) {
            return -9223372036854775807L;
        }
        return Math.min((cVar.f24828d - 1) * 1000, 5000);
    }

    @Override // androidx.media3.exoplayer.upstream.InterfaceC4462b
    /* renamed from: d */
    public int mo21396d(int i14) {
        int i15 = this.f24818a;
        return i15 == -1 ? i14 == 7 ? 6 : 3 : i15;
    }

    /* renamed from: e */
    public boolean m21397e(IOException iOException) {
        if (!(iOException instanceof HttpDataSource$InvalidResponseCodeException)) {
            return false;
        }
        int i14 = ((HttpDataSource$InvalidResponseCodeException) iOException).f23108g;
        return i14 == 403 || i14 == 404 || i14 == 410 || i14 == 416 || i14 == 500 || i14 == 503;
    }

    public C4461a(int i14) {
        this.f24818a = i14;
    }
}
