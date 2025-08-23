package androidx.media3.datasource;

import android.content.Context;
import android.content.res.AssetManager;
import android.net.Uri;
import androidx.media3.common.util.C4176a;
import androidx.media3.common.util.C4197k0;
import io.ably.lib.util.AgentHeaderCreator;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;
import p336j5.AbstractC36132a;
import p336j5.C36137f;

/* loaded from: classes.dex */
public final class AssetDataSource extends AbstractC36132a {

    /* renamed from: e */
    public final AssetManager f23088e;

    /* renamed from: f */
    public Uri f23089f;

    /* renamed from: g */
    public InputStream f23090g;

    /* renamed from: h */
    public long f23091h;

    /* renamed from: i */
    public boolean f23092i;

    public static final class AssetDataSourceException extends DataSourceException {
        public AssetDataSourceException(Throwable th4, int i14) {
            super(th4, i14);
        }
    }

    public AssetDataSource(Context context) {
        super(false);
        this.f23088e = context.getAssets();
    }

    @Override // androidx.media3.datasource.InterfaceC4223a
    /* renamed from: a */
    public long mo19440a(C36137f c36137f) throws IOException {
        try {
            Uri uri = c36137f.f138663a;
            this.f23089f = uri;
            String strSubstring = (String) C4176a.m19074e(uri.getPath());
            if (strSubstring.startsWith("/android_asset/")) {
                strSubstring = strSubstring.substring(15);
            } else if (strSubstring.startsWith(AgentHeaderCreator.AGENT_DIVIDER)) {
                strSubstring = strSubstring.substring(1);
            }
            m108180q(c36137f);
            InputStream inputStreamOpen = this.f23088e.open(strSubstring, 1);
            this.f23090g = inputStreamOpen;
            if (inputStreamOpen.skip(c36137f.f138669g) < c36137f.f138669g) {
                throw new AssetDataSourceException(null, 2008);
            }
            long j14 = c36137f.f138670h;
            if (j14 != -1) {
                this.f23091h = j14;
            } else {
                long jAvailable = this.f23090g.available();
                this.f23091h = jAvailable;
                if (jAvailable == 2147483647L) {
                    this.f23091h = -1L;
                }
            }
            this.f23092i = true;
            m108181r(c36137f);
            return this.f23091h;
        } catch (AssetDataSourceException e14) {
            throw e14;
        } catch (IOException e15) {
            throw new AssetDataSourceException(e15, e15 instanceof FileNotFoundException ? 2005 : 2000);
        }
    }

    @Override // androidx.media3.datasource.InterfaceC4223a
    public void close() throws AssetDataSourceException {
        this.f23089f = null;
        try {
            try {
                InputStream inputStream = this.f23090g;
                if (inputStream != null) {
                    inputStream.close();
                }
            } catch (IOException e14) {
                throw new AssetDataSourceException(e14, 2000);
            }
        } finally {
            this.f23090g = null;
            if (this.f23092i) {
                this.f23092i = false;
                m108179p();
            }
        }
    }

    @Override // androidx.media3.datasource.InterfaceC4223a
    /* renamed from: g */
    public Uri mo19441g() {
        return this.f23089f;
    }

    @Override // p200e5.InterfaceC24014k
    public int read(byte[] bArr, int i14, int i15) throws IOException {
        if (i15 == 0) {
            return 0;
        }
        long j14 = this.f23091h;
        if (j14 == 0) {
            return -1;
        }
        if (j14 != -1) {
            try {
                i15 = (int) Math.min(j14, i15);
            } catch (IOException e14) {
                throw new AssetDataSourceException(e14, 2000);
            }
        }
        int i16 = ((InputStream) C4197k0.m19260i(this.f23090g)).read(bArr, i14, i15);
        if (i16 == -1) {
            return -1;
        }
        long j15 = this.f23091h;
        if (j15 != -1) {
            this.f23091h = j15 - i16;
        }
        m108178o(i16);
        return i16;
    }
}
