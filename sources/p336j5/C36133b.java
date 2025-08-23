package p336j5;

import android.net.Uri;
import android.util.Base64;
import androidx.media3.common.ParserException;
import androidx.media3.common.util.C4176a;
import androidx.media3.common.util.C4197k0;
import androidx.media3.datasource.DataSourceException;
import java.io.IOException;
import java.net.URLDecoder;
import mm3.C52597e;

/* compiled from: DataSchemeDataSource.java */
/* renamed from: j5.b */
/* loaded from: classes.dex */
public final class C36133b extends AbstractC36132a {

    /* renamed from: e */
    public C36137f f138653e;

    /* renamed from: f */
    public byte[] f138654f;

    /* renamed from: g */
    public int f138655g;

    /* renamed from: h */
    public int f138656h;

    public C36133b() {
        super(false);
    }

    @Override // androidx.media3.datasource.InterfaceC4223a
    /* renamed from: a */
    public long mo19440a(C36137f c36137f) throws IOException {
        m108180q(c36137f);
        this.f138653e = c36137f;
        Uri uriNormalizeScheme = c36137f.f138663a.normalizeScheme();
        String scheme = uriNormalizeScheme.getScheme();
        C4176a.m19071b("data".equals(scheme), "Unsupported scheme: " + scheme);
        String[] strArrM19271l1 = C4197k0.m19271l1(uriNormalizeScheme.getSchemeSpecificPart(), ",");
        if (strArrM19271l1.length != 2) {
            throw ParserException.m18852b("Unexpected URI format: " + uriNormalizeScheme, null);
        }
        String str = strArrM19271l1[1];
        if (strArrM19271l1[0].contains(";base64")) {
            try {
                this.f138654f = Base64.decode(str, 0);
            } catch (IllegalArgumentException e14) {
                throw ParserException.m18852b("Error while parsing Base64 encoded string: " + str, e14);
            }
        } else {
            this.f138654f = C4197k0.m19303w0(URLDecoder.decode(str, C52597e.f210588a.name()));
        }
        long j14 = c36137f.f138669g;
        byte[] bArr = this.f138654f;
        if (j14 > bArr.length) {
            this.f138654f = null;
            throw new DataSourceException(2008);
        }
        int i14 = (int) j14;
        this.f138655g = i14;
        int length = bArr.length - i14;
        this.f138656h = length;
        long j15 = c36137f.f138670h;
        if (j15 != -1) {
            this.f138656h = (int) Math.min(length, j15);
        }
        m108181r(c36137f);
        long j16 = c36137f.f138670h;
        return j16 != -1 ? j16 : this.f138656h;
    }

    @Override // androidx.media3.datasource.InterfaceC4223a
    public void close() {
        if (this.f138654f != null) {
            this.f138654f = null;
            m108179p();
        }
        this.f138653e = null;
    }

    @Override // androidx.media3.datasource.InterfaceC4223a
    /* renamed from: g */
    public Uri mo19441g() {
        C36137f c36137f = this.f138653e;
        if (c36137f != null) {
            return c36137f.f138663a;
        }
        return null;
    }

    @Override // p200e5.InterfaceC24014k
    public int read(byte[] bArr, int i14, int i15) {
        if (i15 == 0) {
            return 0;
        }
        int i16 = this.f138656h;
        if (i16 == 0) {
            return -1;
        }
        int iMin = Math.min(i15, i16);
        System.arraycopy(C4197k0.m19260i(this.f138654f), this.f138655g, bArr, i14, iMin);
        this.f138655g += iMin;
        this.f138656h -= iMin;
        m108178o(iMin);
        return iMin;
    }
}
