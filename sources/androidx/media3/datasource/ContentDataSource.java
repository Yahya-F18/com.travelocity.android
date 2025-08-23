package androidx.media3.datasource;

import android.content.ContentResolver;
import android.content.Context;
import android.content.res.AssetFileDescriptor;
import android.net.Uri;
import android.os.Bundle;
import androidx.media3.common.util.C4197k0;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.nio.channels.FileChannel;
import p336j5.AbstractC36132a;
import p336j5.C36137f;

/* loaded from: classes.dex */
public final class ContentDataSource extends AbstractC36132a {

    /* renamed from: e */
    public final ContentResolver f23093e;

    /* renamed from: f */
    public Uri f23094f;

    /* renamed from: g */
    public AssetFileDescriptor f23095g;

    /* renamed from: h */
    public FileInputStream f23096h;

    /* renamed from: i */
    public long f23097i;

    /* renamed from: j */
    public boolean f23098j;

    public static class ContentDataSourceException extends DataSourceException {
        public ContentDataSourceException(IOException iOException, int i14) {
            super(iOException, i14);
        }
    }

    public ContentDataSource(Context context) {
        super(false);
        this.f23093e = context.getContentResolver();
    }

    @Override // androidx.media3.datasource.InterfaceC4223a
    /* renamed from: a */
    public long mo19440a(C36137f c36137f) throws IOException {
        AssetFileDescriptor assetFileDescriptorOpenAssetFileDescriptor;
        try {
            Uri uriNormalizeScheme = c36137f.f138663a.normalizeScheme();
            this.f23094f = uriNormalizeScheme;
            m108180q(c36137f);
            if ("content".equals(uriNormalizeScheme.getScheme())) {
                Bundle bundle = new Bundle();
                bundle.putBoolean("android.provider.extra.ACCEPT_ORIGINAL_MEDIA_FORMAT", true);
                assetFileDescriptorOpenAssetFileDescriptor = this.f23093e.openTypedAssetFileDescriptor(uriNormalizeScheme, "*/*", bundle);
            } else {
                assetFileDescriptorOpenAssetFileDescriptor = this.f23093e.openAssetFileDescriptor(uriNormalizeScheme, "r");
            }
            this.f23095g = assetFileDescriptorOpenAssetFileDescriptor;
            if (assetFileDescriptorOpenAssetFileDescriptor == null) {
                throw new ContentDataSourceException(new IOException("Could not open file descriptor for: " + uriNormalizeScheme), 2000);
            }
            long length = assetFileDescriptorOpenAssetFileDescriptor.getLength();
            FileInputStream fileInputStream = new FileInputStream(assetFileDescriptorOpenAssetFileDescriptor.getFileDescriptor());
            this.f23096h = fileInputStream;
            if (length != -1 && c36137f.f138669g > length) {
                throw new ContentDataSourceException(null, 2008);
            }
            long startOffset = assetFileDescriptorOpenAssetFileDescriptor.getStartOffset();
            long jSkip = fileInputStream.skip(c36137f.f138669g + startOffset) - startOffset;
            if (jSkip != c36137f.f138669g) {
                throw new ContentDataSourceException(null, 2008);
            }
            if (length == -1) {
                FileChannel channel = fileInputStream.getChannel();
                long size = channel.size();
                if (size == 0) {
                    this.f23097i = -1L;
                } else {
                    long jPosition = size - channel.position();
                    this.f23097i = jPosition;
                    if (jPosition < 0) {
                        throw new ContentDataSourceException(null, 2008);
                    }
                }
            } else {
                long j14 = length - jSkip;
                this.f23097i = j14;
                if (j14 < 0) {
                    throw new ContentDataSourceException(null, 2008);
                }
            }
            long jMin = c36137f.f138670h;
            if (jMin != -1) {
                long j15 = this.f23097i;
                if (j15 != -1) {
                    jMin = Math.min(j15, jMin);
                }
                this.f23097i = jMin;
            }
            this.f23098j = true;
            m108181r(c36137f);
            long j16 = c36137f.f138670h;
            return j16 != -1 ? j16 : this.f23097i;
        } catch (ContentDataSourceException e14) {
            throw e14;
        } catch (IOException e15) {
            throw new ContentDataSourceException(e15, e15 instanceof FileNotFoundException ? 2005 : 2000);
        }
    }

    @Override // androidx.media3.datasource.InterfaceC4223a
    public void close() throws ContentDataSourceException {
        this.f23094f = null;
        try {
            try {
                FileInputStream fileInputStream = this.f23096h;
                if (fileInputStream != null) {
                    fileInputStream.close();
                }
                this.f23096h = null;
                try {
                    try {
                        AssetFileDescriptor assetFileDescriptor = this.f23095g;
                        if (assetFileDescriptor != null) {
                            assetFileDescriptor.close();
                        }
                    } catch (IOException e14) {
                        throw new ContentDataSourceException(e14, 2000);
                    }
                } finally {
                    this.f23095g = null;
                    if (this.f23098j) {
                        this.f23098j = false;
                        m108179p();
                    }
                }
            } catch (IOException e15) {
                throw new ContentDataSourceException(e15, 2000);
            }
        } catch (Throwable th4) {
            this.f23096h = null;
            try {
                try {
                    AssetFileDescriptor assetFileDescriptor2 = this.f23095g;
                    if (assetFileDescriptor2 != null) {
                        assetFileDescriptor2.close();
                    }
                    this.f23095g = null;
                    if (this.f23098j) {
                        this.f23098j = false;
                        m108179p();
                    }
                    throw th4;
                } catch (IOException e16) {
                    throw new ContentDataSourceException(e16, 2000);
                }
            } finally {
                this.f23095g = null;
                if (this.f23098j) {
                    this.f23098j = false;
                    m108179p();
                }
            }
        }
    }

    @Override // androidx.media3.datasource.InterfaceC4223a
    /* renamed from: g */
    public Uri mo19441g() {
        return this.f23094f;
    }

    @Override // p200e5.InterfaceC24014k
    public int read(byte[] bArr, int i14, int i15) throws IOException {
        if (i15 == 0) {
            return 0;
        }
        long j14 = this.f23097i;
        if (j14 == 0) {
            return -1;
        }
        if (j14 != -1) {
            try {
                i15 = (int) Math.min(j14, i15);
            } catch (IOException e14) {
                throw new ContentDataSourceException(e14, 2000);
            }
        }
        int i16 = ((FileInputStream) C4197k0.m19260i(this.f23096h)).read(bArr, i14, i15);
        if (i16 == -1) {
            return -1;
        }
        long j15 = this.f23097i;
        if (j15 != -1) {
            this.f23097i = j15 - i16;
        }
        m108178o(i16);
        return i16;
    }
}
