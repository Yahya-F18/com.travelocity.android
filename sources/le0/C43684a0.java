package le0;

import android.annotation.TargetApi;
import android.content.res.AssetFileDescriptor;
import android.graphics.Bitmap;
import android.graphics.Matrix;
import android.media.MediaDataSource;
import android.media.MediaExtractor;
import android.media.MediaMetadataRetriever;
import android.os.Build;
import android.os.ParcelFileDescriptor;
import android.util.Log;
import androidx.annotation.NonNull;
import ce0.C8014f;
import ce0.C8015g;
import ce0.InterfaceC8017i;
import ee0.InterfaceC24630u;
import fe0.InterfaceC27041d;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.security.MessageDigest;
import java.util.Arrays;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

/* compiled from: VideoDecoder.java */
/* renamed from: le0.a0 */
/* loaded from: classes17.dex */
public class C43684a0<T> implements InterfaceC8017i<T, Bitmap> {

    /* renamed from: d */
    public static final C8014f<Long> f174901d = C8014f.m33011a("com.bumptech.glide.load.resource.bitmap.VideoBitmapDecode.TargetFrame", -1L, new a());

    /* renamed from: e */
    public static final C8014f<Integer> f174902e = C8014f.m33011a("com.bumptech.glide.load.resource.bitmap.VideoBitmapDecode.FrameOption", 2, new b());

    /* renamed from: f */
    public static final f f174903f = new f();

    /* renamed from: g */
    public static final List<String> f174904g = Collections.unmodifiableList(Arrays.asList("TP1A", "TD1A.220804.031"));

    /* renamed from: a */
    public final e<T> f174905a;

    /* renamed from: b */
    public final InterfaceC27041d f174906b;

    /* renamed from: c */
    public final f f174907c;

    /* compiled from: VideoDecoder.java */
    /* renamed from: le0.a0$a */
    public class a implements C8014f.b<Long> {

        /* renamed from: a */
        public final ByteBuffer f174908a = ByteBuffer.allocate(8);

        @Override // ce0.C8014f.b
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public void mo33018a(@NonNull byte[] bArr, @NonNull Long l14, @NonNull MessageDigest messageDigest) {
            messageDigest.update(bArr);
            synchronized (this.f174908a) {
                this.f174908a.position(0);
                messageDigest.update(this.f174908a.putLong(l14.longValue()).array());
            }
        }
    }

    /* compiled from: VideoDecoder.java */
    /* renamed from: le0.a0$b */
    public class b implements C8014f.b<Integer> {

        /* renamed from: a */
        public final ByteBuffer f174909a = ByteBuffer.allocate(4);

        @Override // ce0.C8014f.b
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public void mo33018a(@NonNull byte[] bArr, @NonNull Integer num, @NonNull MessageDigest messageDigest) {
            if (num == null) {
                return;
            }
            messageDigest.update(bArr);
            synchronized (this.f174909a) {
                this.f174909a.position(0);
                messageDigest.update(this.f174909a.putInt(num.intValue()).array());
            }
        }
    }

    /* compiled from: VideoDecoder.java */
    /* renamed from: le0.a0$c */
    public static final class c implements e<AssetFileDescriptor> {
        public c() {
        }

        @Override // le0.C43684a0.e
        /* renamed from: c, reason: merged with bridge method [inline-methods] */
        public void mo137132a(MediaExtractor mediaExtractor, AssetFileDescriptor assetFileDescriptor) throws IOException {
            mediaExtractor.setDataSource(assetFileDescriptor.getFileDescriptor(), assetFileDescriptor.getStartOffset(), assetFileDescriptor.getLength());
        }

        @Override // le0.C43684a0.e
        /* renamed from: d, reason: merged with bridge method [inline-methods] */
        public void mo137133b(MediaMetadataRetriever mediaMetadataRetriever, AssetFileDescriptor assetFileDescriptor) throws IllegalArgumentException {
            mediaMetadataRetriever.setDataSource(assetFileDescriptor.getFileDescriptor(), assetFileDescriptor.getStartOffset(), assetFileDescriptor.getLength());
        }

        public /* synthetic */ c(a aVar) {
            this();
        }
    }

    /* compiled from: VideoDecoder.java */
    /* renamed from: le0.a0$e */
    public interface e<T> {
        /* renamed from: a */
        void mo137132a(MediaExtractor mediaExtractor, T t14) throws IOException;

        /* renamed from: b */
        void mo137133b(MediaMetadataRetriever mediaMetadataRetriever, T t14);
    }

    /* compiled from: VideoDecoder.java */
    /* renamed from: le0.a0$f */
    public static class f {
        /* renamed from: a */
        public MediaMetadataRetriever m137139a() {
            return new MediaMetadataRetriever();
        }
    }

    /* compiled from: VideoDecoder.java */
    /* renamed from: le0.a0$g */
    public static final class g implements e<ParcelFileDescriptor> {
        @Override // le0.C43684a0.e
        /* renamed from: c, reason: merged with bridge method [inline-methods] */
        public void mo137132a(MediaExtractor mediaExtractor, ParcelFileDescriptor parcelFileDescriptor) throws IOException {
            mediaExtractor.setDataSource(parcelFileDescriptor.getFileDescriptor());
        }

        @Override // le0.C43684a0.e
        /* renamed from: d, reason: merged with bridge method [inline-methods] */
        public void mo137133b(MediaMetadataRetriever mediaMetadataRetriever, ParcelFileDescriptor parcelFileDescriptor) throws IllegalArgumentException {
            mediaMetadataRetriever.setDataSource(parcelFileDescriptor.getFileDescriptor());
        }
    }

    /* compiled from: VideoDecoder.java */
    /* renamed from: le0.a0$h */
    public static final class h extends RuntimeException {
        private static final long serialVersionUID = -2556382523004027815L;

        public h() {
            super("MediaMetadataRetriever failed to retrieve a frame without throwing, check the adb logs for .*MetadataRetriever.* prior to this exception for details");
        }
    }

    public C43684a0(InterfaceC27041d interfaceC27041d, e<T> eVar) {
        this(interfaceC27041d, eVar, f174903f);
    }

    /* renamed from: c */
    public static InterfaceC8017i<AssetFileDescriptor, Bitmap> m137119c(InterfaceC27041d interfaceC27041d) {
        return new C43684a0(interfaceC27041d, new c(null));
    }

    /* renamed from: d */
    public static InterfaceC8017i<ByteBuffer, Bitmap> m137120d(InterfaceC27041d interfaceC27041d) {
        return new C43684a0(interfaceC27041d, new d());
    }

    /* renamed from: e */
    public static Bitmap m137121e(MediaMetadataRetriever mediaMetadataRetriever, Bitmap bitmap) {
        if (m137125j()) {
            try {
                if (m137124i(mediaMetadataRetriever)) {
                    if (Math.abs(Integer.parseInt(mediaMetadataRetriever.extractMetadata(24))) != 180) {
                        return bitmap;
                    }
                    if (Log.isLoggable("VideoDecoder", 3)) {
                        Log.d("VideoDecoder", "Applying HDR 180 deg thumbnail correction");
                    }
                    Matrix matrix = new Matrix();
                    matrix.postRotate(180.0f, bitmap.getWidth() / 2.0f, bitmap.getHeight() / 2.0f);
                    return Bitmap.createBitmap(bitmap, 0, 0, bitmap.getWidth(), bitmap.getHeight(), matrix, true);
                }
            } catch (NumberFormatException unused) {
                if (!Log.isLoggable("VideoDecoder", 3)) {
                    return bitmap;
                }
                Log.d("VideoDecoder", "Exception trying to extract HDR transfer function or rotation");
                return bitmap;
            }
        }
        return bitmap;
    }

    /* renamed from: g */
    public static Bitmap m137122g(MediaMetadataRetriever mediaMetadataRetriever, long j14, int i14) {
        return mediaMetadataRetriever.getFrameAtTime(j14, i14);
    }

    @TargetApi(27)
    /* renamed from: h */
    public static Bitmap m137123h(MediaMetadataRetriever mediaMetadataRetriever, long j14, int i14, int i15, int i16, AbstractC43694k abstractC43694k) {
        try {
            int i17 = Integer.parseInt(mediaMetadataRetriever.extractMetadata(18));
            int i18 = Integer.parseInt(mediaMetadataRetriever.extractMetadata(19));
            int i19 = Integer.parseInt(mediaMetadataRetriever.extractMetadata(24));
            if (i19 == 90 || i19 == 270) {
                i18 = i17;
                i17 = i18;
            }
            float fMo137155b = abstractC43694k.mo137155b(i17, i18, i15, i16);
            return mediaMetadataRetriever.getScaledFrameAtTime(j14, i14, Math.round(i17 * fMo137155b), Math.round(fMo137155b * i18));
        } catch (Throwable th4) {
            if (!Log.isLoggable("VideoDecoder", 3)) {
                return null;
            }
            Log.d("VideoDecoder", "Exception trying to decode a scaled frame on oreo+, falling back to a fullsize frame", th4);
            return null;
        }
    }

    /* renamed from: i */
    public static boolean m137124i(MediaMetadataRetriever mediaMetadataRetriever) throws NumberFormatException {
        String strExtractMetadata = mediaMetadataRetriever.extractMetadata(36);
        String strExtractMetadata2 = mediaMetadataRetriever.extractMetadata(35);
        int i14 = Integer.parseInt(strExtractMetadata);
        return (i14 == 7 || i14 == 6) && Integer.parseInt(strExtractMetadata2) == 6;
    }

    /* renamed from: j */
    public static boolean m137125j() {
        if (Build.MODEL.startsWith("Pixel") && Build.VERSION.SDK_INT == 33) {
            return m137126k();
        }
        int i14 = Build.VERSION.SDK_INT;
        return i14 >= 30 && i14 < 33;
    }

    /* renamed from: k */
    public static boolean m137126k() {
        Iterator<String> it = f174904g.iterator();
        while (it.hasNext()) {
            if (Build.ID.startsWith(it.next())) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: m */
    public static InterfaceC8017i<ParcelFileDescriptor, Bitmap> m137127m(InterfaceC27041d interfaceC27041d) {
        return new C43684a0(interfaceC27041d, new g());
    }

    @Override // ce0.InterfaceC8017i
    /* renamed from: a */
    public InterfaceC24630u<Bitmap> mo33024a(@NonNull T t14, int i14, int i15, @NonNull C8015g c8015g) throws IOException {
        long jLongValue = ((Long) c8015g.m33020c(f174901d)).longValue();
        if (jLongValue < 0 && jLongValue != -1) {
            throw new IllegalArgumentException("Requested frame must be non-negative, or DEFAULT_FRAME, given: " + jLongValue);
        }
        Integer num = (Integer) c8015g.m33020c(f174902e);
        if (num == null) {
            num = 2;
        }
        AbstractC43694k abstractC43694k = (AbstractC43694k) c8015g.m33020c(AbstractC43694k.f174931h);
        if (abstractC43694k == null) {
            abstractC43694k = AbstractC43694k.f174930g;
        }
        AbstractC43694k abstractC43694k2 = abstractC43694k;
        MediaMetadataRetriever mediaMetadataRetrieverM137139a = this.f174907c.m137139a();
        try {
            this.f174905a.mo137133b(mediaMetadataRetrieverM137139a, t14);
            Bitmap bitmapM137128f = m137128f(t14, mediaMetadataRetrieverM137139a, jLongValue, num.intValue(), i14, i15, abstractC43694k2);
            mediaMetadataRetrieverM137139a.close();
            return C43688e.m137147d(bitmapM137128f, this.f174906b);
        } catch (Throwable th4) {
            mediaMetadataRetrieverM137139a.close();
            throw th4;
        }
    }

    @Override // ce0.InterfaceC8017i
    /* renamed from: b */
    public boolean mo33025b(@NonNull T t14, @NonNull C8015g c8015g) {
        return true;
    }

    /* renamed from: f */
    public final Bitmap m137128f(@NonNull T t14, MediaMetadataRetriever mediaMetadataRetriever, long j14, int i14, int i15, int i16, AbstractC43694k abstractC43694k) {
        if (m137129l(t14, mediaMetadataRetriever)) {
            throw new IllegalStateException("Cannot decode VP8 video on CrOS.");
        }
        Bitmap bitmapM137123h = (i15 == Integer.MIN_VALUE || i16 == Integer.MIN_VALUE || abstractC43694k == AbstractC43694k.f174929f) ? null : m137123h(mediaMetadataRetriever, j14, i14, i15, i16, abstractC43694k);
        if (bitmapM137123h == null) {
            bitmapM137123h = m137122g(mediaMetadataRetriever, j14, i14);
        }
        Bitmap bitmapM137121e = m137121e(mediaMetadataRetriever, bitmapM137123h);
        if (bitmapM137121e != null) {
            return bitmapM137121e;
        }
        throw new h();
    }

    /* renamed from: l */
    public final boolean m137129l(@NonNull T t14, MediaMetadataRetriever mediaMetadataRetriever) {
        String str = Build.DEVICE;
        if (str == null || !str.matches(".+_cheets|cheets_.+")) {
            return false;
        }
        MediaExtractor mediaExtractor = null;
        try {
        } catch (Throwable th4) {
            th = th4;
        }
        if (!"video/webm".equals(mediaMetadataRetriever.extractMetadata(12))) {
            return false;
        }
        MediaExtractor mediaExtractor2 = new MediaExtractor();
        try {
            this.f174905a.mo137132a(mediaExtractor2, t14);
            int trackCount = mediaExtractor2.getTrackCount();
            for (int i14 = 0; i14 < trackCount; i14++) {
                if ("video/x-vnd.on2.vp8".equals(mediaExtractor2.getTrackFormat(i14).getString("mime"))) {
                    mediaExtractor2.release();
                    return true;
                }
            }
            mediaExtractor2.release();
        } catch (Throwable th5) {
            th = th5;
            mediaExtractor = mediaExtractor2;
            try {
                if (Log.isLoggable("VideoDecoder", 3)) {
                    Log.d("VideoDecoder", "Exception trying to extract track info for a webm video on CrOS.", th);
                }
                return false;
            } finally {
                if (mediaExtractor != null) {
                    mediaExtractor.release();
                }
            }
        }
        return false;
    }

    public C43684a0(InterfaceC27041d interfaceC27041d, e<T> eVar, f fVar) {
        this.f174906b = interfaceC27041d;
        this.f174905a = eVar;
        this.f174907c = fVar;
    }

    /* compiled from: VideoDecoder.java */
    /* renamed from: le0.a0$d */
    public static final class d implements e<ByteBuffer> {
        /* renamed from: c */
        public final MediaDataSource m137136c(ByteBuffer byteBuffer) {
            return new a(byteBuffer);
        }

        @Override // le0.C43684a0.e
        /* renamed from: d, reason: merged with bridge method [inline-methods] */
        public void mo137132a(MediaExtractor mediaExtractor, ByteBuffer byteBuffer) throws IOException {
            mediaExtractor.setDataSource(m137136c(byteBuffer));
        }

        @Override // le0.C43684a0.e
        /* renamed from: e, reason: merged with bridge method [inline-methods] */
        public void mo137133b(MediaMetadataRetriever mediaMetadataRetriever, ByteBuffer byteBuffer) throws IllegalArgumentException {
            mediaMetadataRetriever.setDataSource(m137136c(byteBuffer));
        }

        /* compiled from: VideoDecoder.java */
        /* renamed from: le0.a0$d$a */
        public class a extends MediaDataSource {

            /* renamed from: d */
            public final /* synthetic */ ByteBuffer f174910d;

            public a(ByteBuffer byteBuffer) {
                this.f174910d = byteBuffer;
            }

            @Override // android.media.MediaDataSource
            public long getSize() {
                return this.f174910d.limit();
            }

            @Override // android.media.MediaDataSource
            public int readAt(long j14, byte[] bArr, int i14, int i15) {
                if (j14 >= this.f174910d.limit()) {
                    return -1;
                }
                this.f174910d.position((int) j14);
                int iMin = Math.min(i15, this.f174910d.remaining());
                this.f174910d.get(bArr, i14, iMin);
                return iMin;
            }

            @Override // java.io.Closeable, java.lang.AutoCloseable
            public void close() {
            }
        }
    }
}
