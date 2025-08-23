package androidx.media3.datasource;

import android.net.Uri;
import android.system.ErrnoException;
import android.system.OsConstants;
import android.text.TextUtils;
import androidx.media3.common.util.C4176a;
import androidx.media3.common.util.C4197k0;
import androidx.media3.datasource.InterfaceC4223a;
import com.google.android.gms.location.GeofenceStatusCodes;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.RandomAccessFile;
import p336j5.AbstractC36132a;
import p336j5.C36137f;
import p336j5.InterfaceC36146o;

/* loaded from: classes.dex */
public final class FileDataSource extends AbstractC36132a {

    /* renamed from: e */
    public RandomAccessFile f23100e;

    /* renamed from: f */
    public Uri f23101f;

    /* renamed from: g */
    public long f23102g;

    /* renamed from: h */
    public boolean f23103h;

    public static class FileDataSourceException extends DataSourceException {
        public FileDataSourceException(Throwable th4, int i14) {
            super(th4, i14);
        }

        public FileDataSourceException(String str, Throwable th4, int i14) {
            super(str, th4, i14);
        }
    }

    /* renamed from: androidx.media3.datasource.FileDataSource$a */
    public static final class C4220a {
        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: b */
        public static boolean m19445b(Throwable th4) {
            return (th4 instanceof ErrnoException) && ((ErrnoException) th4).errno == OsConstants.EACCES;
        }
    }

    /* renamed from: androidx.media3.datasource.FileDataSource$b */
    public static final class C4221b implements InterfaceC4223a.a {

        /* renamed from: a */
        public InterfaceC36146o f23104a;

        @Override // androidx.media3.datasource.InterfaceC4223a.a
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public FileDataSource mo19446a() {
            FileDataSource fileDataSource = new FileDataSource();
            InterfaceC36146o interfaceC36146o = this.f23104a;
            if (interfaceC36146o != null) {
                fileDataSource.mo19452d(interfaceC36146o);
            }
            return fileDataSource;
        }
    }

    public FileDataSource() {
        super(false);
    }

    /* renamed from: s */
    public static RandomAccessFile m19443s(Uri uri) throws FileDataSourceException {
        try {
            return new RandomAccessFile((String) C4176a.m19074e(uri.getPath()), "r");
        } catch (FileNotFoundException e14) {
            if (TextUtils.isEmpty(uri.getQuery()) && TextUtils.isEmpty(uri.getFragment())) {
                throw new FileDataSourceException(e14, (C4197k0.f23020a < 21 || !C4220a.m19445b(e14.getCause())) ? 2005 : 2006);
            }
            throw new FileDataSourceException(String.format("uri has query and/or fragment, which are not supported. Did you call Uri.parse() on a string containing '?' or '#'? Use Uri.fromFile(new File(path)) to avoid this. path=%s,query=%s,fragment=%s", uri.getPath(), uri.getQuery(), uri.getFragment()), e14, GeofenceStatusCodes.GEOFENCE_INSUFFICIENT_LOCATION_PERMISSION);
        } catch (SecurityException e15) {
            throw new FileDataSourceException(e15, 2006);
        } catch (RuntimeException e16) {
            throw new FileDataSourceException(e16, 2000);
        }
    }

    @Override // androidx.media3.datasource.InterfaceC4223a
    /* renamed from: a */
    public long mo19440a(C36137f c36137f) throws IOException {
        Uri uri = c36137f.f138663a;
        this.f23101f = uri;
        m108180q(c36137f);
        RandomAccessFile randomAccessFileM19443s = m19443s(uri);
        this.f23100e = randomAccessFileM19443s;
        try {
            randomAccessFileM19443s.seek(c36137f.f138669g);
            long length = c36137f.f138670h;
            if (length == -1) {
                length = this.f23100e.length() - c36137f.f138669g;
            }
            this.f23102g = length;
            if (length < 0) {
                throw new FileDataSourceException(null, null, 2008);
            }
            this.f23103h = true;
            m108181r(c36137f);
            return this.f23102g;
        } catch (IOException e14) {
            throw new FileDataSourceException(e14, 2000);
        }
    }

    @Override // androidx.media3.datasource.InterfaceC4223a
    public void close() throws FileDataSourceException {
        this.f23101f = null;
        try {
            try {
                RandomAccessFile randomAccessFile = this.f23100e;
                if (randomAccessFile != null) {
                    randomAccessFile.close();
                }
            } catch (IOException e14) {
                throw new FileDataSourceException(e14, 2000);
            }
        } finally {
            this.f23100e = null;
            if (this.f23103h) {
                this.f23103h = false;
                m108179p();
            }
        }
    }

    @Override // androidx.media3.datasource.InterfaceC4223a
    /* renamed from: g */
    public Uri mo19441g() {
        return this.f23101f;
    }

    @Override // p200e5.InterfaceC24014k
    public int read(byte[] bArr, int i14, int i15) throws IOException {
        if (i15 == 0) {
            return 0;
        }
        if (this.f23102g == 0) {
            return -1;
        }
        try {
            int i16 = ((RandomAccessFile) C4197k0.m19260i(this.f23100e)).read(bArr, i14, (int) Math.min(this.f23102g, i15));
            if (i16 > 0) {
                this.f23102g -= i16;
                m108178o(i16);
            }
            return i16;
        } catch (IOException e14) {
            throw new FileDataSourceException(e14, 2000);
        }
    }
}
