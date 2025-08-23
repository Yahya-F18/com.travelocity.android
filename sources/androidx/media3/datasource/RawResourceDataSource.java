package androidx.media3.datasource;

import android.content.Context;
import android.content.pm.PackageManager;
import android.content.res.AssetFileDescriptor;
import android.content.res.Resources;
import android.net.Uri;
import android.text.TextUtils;
import androidx.media3.common.util.C4176a;
import androidx.media3.common.util.C4197k0;
import com.google.android.gms.location.GeofenceStatusCodes;
import io.ably.lib.util.AgentHeaderCreator;
import java.io.EOFException;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.nio.channels.FileChannel;
import p336j5.AbstractC36132a;
import p336j5.C36137f;

/* loaded from: classes.dex */
public final class RawResourceDataSource extends AbstractC36132a {

    /* renamed from: e */
    public final Context f23112e;

    /* renamed from: f */
    public C36137f f23113f;

    /* renamed from: g */
    public AssetFileDescriptor f23114g;

    /* renamed from: h */
    public InputStream f23115h;

    /* renamed from: i */
    public long f23116i;

    /* renamed from: j */
    public boolean f23117j;

    public static class RawResourceDataSourceException extends DataSourceException {
        public RawResourceDataSourceException(String str, Throwable th4, int i14) {
            super(str, th4, i14);
        }
    }

    public RawResourceDataSource(Context context) {
        super(false);
        this.f23112e = context.getApplicationContext();
    }

    @Deprecated
    public static Uri buildRawResourceUri(int i14) {
        return Uri.parse("rawresource:///" + i14);
    }

    /* renamed from: s */
    public static AssetFileDescriptor m19450s(Context context, C36137f c36137f) throws Resources.NotFoundException, PackageManager.NameNotFoundException, NumberFormatException, RawResourceDataSourceException {
        Resources resources;
        int identifier;
        Uri uriNormalizeScheme = c36137f.f138663a.normalizeScheme();
        if (TextUtils.equals("rawresource", uriNormalizeScheme.getScheme()) || (TextUtils.equals("android.resource", uriNormalizeScheme.getScheme()) && uriNormalizeScheme.getPathSegments().size() == 1 && ((String) C4176a.m19074e(uriNormalizeScheme.getLastPathSegment())).matches("\\d+"))) {
            resources = context.getResources();
            try {
                identifier = Integer.parseInt((String) C4176a.m19074e(uriNormalizeScheme.getLastPathSegment()));
            } catch (NumberFormatException unused) {
                throw new RawResourceDataSourceException("Resource identifier must be an integer.", null, GeofenceStatusCodes.GEOFENCE_INSUFFICIENT_LOCATION_PERMISSION);
            }
        } else {
            if (!TextUtils.equals("android.resource", uriNormalizeScheme.getScheme())) {
                throw new RawResourceDataSourceException("Unsupported URI scheme (" + uriNormalizeScheme.getScheme() + "). Only android.resource is supported.", null, GeofenceStatusCodes.GEOFENCE_INSUFFICIENT_LOCATION_PERMISSION);
            }
            String strSubstring = (String) C4176a.m19074e(uriNormalizeScheme.getPath());
            if (strSubstring.startsWith(AgentHeaderCreator.AGENT_DIVIDER)) {
                strSubstring = strSubstring.substring(1);
            }
            String packageName = TextUtils.isEmpty(uriNormalizeScheme.getHost()) ? context.getPackageName() : uriNormalizeScheme.getHost();
            if (packageName.equals(context.getPackageName())) {
                resources = context.getResources();
            } else {
                try {
                    resources = context.getPackageManager().getResourcesForApplication(packageName);
                } catch (PackageManager.NameNotFoundException e14) {
                    throw new RawResourceDataSourceException("Package in android.resource:// URI not found. Check http://g.co/dev/packagevisibility.", e14, 2005);
                }
            }
            identifier = resources.getIdentifier(packageName + ":" + strSubstring, "raw", null);
            if (identifier == 0) {
                throw new RawResourceDataSourceException("Resource not found.", null, 2005);
            }
        }
        try {
            AssetFileDescriptor assetFileDescriptorOpenRawResourceFd = resources.openRawResourceFd(identifier);
            if (assetFileDescriptorOpenRawResourceFd != null) {
                return assetFileDescriptorOpenRawResourceFd;
            }
            throw new RawResourceDataSourceException("Resource is compressed: " + uriNormalizeScheme, null, 2000);
        } catch (Resources.NotFoundException e15) {
            throw new RawResourceDataSourceException(null, e15, 2005);
        }
    }

    @Override // androidx.media3.datasource.InterfaceC4223a
    /* renamed from: a */
    public long mo19440a(C36137f c36137f) throws DataSourceException, Resources.NotFoundException, PackageManager.NameNotFoundException, NumberFormatException {
        this.f23113f = c36137f;
        m108180q(c36137f);
        AssetFileDescriptor assetFileDescriptorM19450s = m19450s(this.f23112e, c36137f);
        this.f23114g = assetFileDescriptorM19450s;
        long length = assetFileDescriptorM19450s.getLength();
        FileInputStream fileInputStream = new FileInputStream(this.f23114g.getFileDescriptor());
        this.f23115h = fileInputStream;
        if (length != -1) {
            try {
                if (c36137f.f138669g > length) {
                    throw new RawResourceDataSourceException(null, null, 2008);
                }
            } catch (RawResourceDataSourceException e14) {
                throw e14;
            } catch (IOException e15) {
                throw new RawResourceDataSourceException(null, e15, 2000);
            }
        }
        long startOffset = this.f23114g.getStartOffset();
        long jSkip = fileInputStream.skip(c36137f.f138669g + startOffset) - startOffset;
        if (jSkip != c36137f.f138669g) {
            throw new RawResourceDataSourceException(null, null, 2008);
        }
        if (length == -1) {
            FileChannel channel = fileInputStream.getChannel();
            if (channel.size() == 0) {
                this.f23116i = -1L;
            } else {
                long size = channel.size() - channel.position();
                this.f23116i = size;
                if (size < 0) {
                    throw new RawResourceDataSourceException(null, null, 2008);
                }
            }
        } else {
            long j14 = length - jSkip;
            this.f23116i = j14;
            if (j14 < 0) {
                throw new DataSourceException(2008);
            }
        }
        long jMin = c36137f.f138670h;
        if (jMin != -1) {
            long j15 = this.f23116i;
            if (j15 != -1) {
                jMin = Math.min(j15, jMin);
            }
            this.f23116i = jMin;
        }
        this.f23117j = true;
        m108181r(c36137f);
        long j16 = c36137f.f138670h;
        return j16 != -1 ? j16 : this.f23116i;
    }

    @Override // androidx.media3.datasource.InterfaceC4223a
    public void close() throws RawResourceDataSourceException {
        this.f23113f = null;
        try {
            try {
                InputStream inputStream = this.f23115h;
                if (inputStream != null) {
                    inputStream.close();
                }
                this.f23115h = null;
                try {
                    try {
                        AssetFileDescriptor assetFileDescriptor = this.f23114g;
                        if (assetFileDescriptor != null) {
                            assetFileDescriptor.close();
                        }
                    } catch (IOException e14) {
                        throw new RawResourceDataSourceException(null, e14, 2000);
                    }
                } finally {
                    this.f23114g = null;
                    if (this.f23117j) {
                        this.f23117j = false;
                        m108179p();
                    }
                }
            } catch (IOException e15) {
                throw new RawResourceDataSourceException(null, e15, 2000);
            }
        } catch (Throwable th4) {
            this.f23115h = null;
            try {
                try {
                    AssetFileDescriptor assetFileDescriptor2 = this.f23114g;
                    if (assetFileDescriptor2 != null) {
                        assetFileDescriptor2.close();
                    }
                    this.f23114g = null;
                    if (this.f23117j) {
                        this.f23117j = false;
                        m108179p();
                    }
                    throw th4;
                } catch (IOException e16) {
                    throw new RawResourceDataSourceException(null, e16, 2000);
                }
            } finally {
                this.f23114g = null;
                if (this.f23117j) {
                    this.f23117j = false;
                    m108179p();
                }
            }
        }
    }

    @Override // androidx.media3.datasource.InterfaceC4223a
    /* renamed from: g */
    public Uri mo19441g() {
        C36137f c36137f = this.f23113f;
        if (c36137f != null) {
            return c36137f.f138663a;
        }
        return null;
    }

    @Override // p200e5.InterfaceC24014k
    public int read(byte[] bArr, int i14, int i15) throws IOException {
        if (i15 == 0) {
            return 0;
        }
        long j14 = this.f23116i;
        if (j14 == 0) {
            return -1;
        }
        if (j14 != -1) {
            try {
                i15 = (int) Math.min(j14, i15);
            } catch (IOException e14) {
                throw new RawResourceDataSourceException(null, e14, 2000);
            }
        }
        int i16 = ((InputStream) C4197k0.m19260i(this.f23115h)).read(bArr, i14, i15);
        if (i16 == -1) {
            if (this.f23116i == -1) {
                return -1;
            }
            throw new RawResourceDataSourceException("End of stream reached having not read sufficient data.", new EOFException(), 2000);
        }
        long j15 = this.f23116i;
        if (j15 != -1) {
            this.f23116i = j15 - i16;
        }
        m108178o(i16);
        return i16;
    }
}
