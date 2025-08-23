package le0;

import android.annotation.TargetApi;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.ColorSpace;
import android.os.ParcelFileDescriptor;
import android.util.DisplayMetrics;
import android.util.Log;
import ce0.C8014f;
import ce0.C8015g;
import ce0.EnumC8010b;
import ce0.EnumC8016h;
import com.bumptech.glide.load.ImageHeaderParser;
import com.bumptech.glide.load.data.ParcelFileDescriptorRewinder;
import com.google.android.gms.maps.model.PinConfig;
import ee0.InterfaceC24630u;
import fe0.InterfaceC27039b;
import fe0.InterfaceC27041d;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.util.Arrays;
import java.util.Collections;
import java.util.EnumSet;
import java.util.HashSet;
import java.util.List;
import java.util.Queue;
import java.util.Set;
import le0.AbstractC43694k;
import le0.InterfaceC43701r;
import xe0.C82583g;
import xe0.C82587k;
import xe0.C82588l;

/* compiled from: Downsampler.java */
/* renamed from: le0.l */
/* loaded from: classes17.dex */
public final class C43695l {

    /* renamed from: f */
    public static final C8014f<EnumC8010b> f174936f = C8014f.m33014f("com.bumptech.glide.load.resource.bitmap.Downsampler.DecodeFormat", EnumC8010b.f41261f);

    /* renamed from: g */
    public static final C8014f<EnumC8016h> f174937g = C8014f.m33013e("com.bumptech.glide.load.resource.bitmap.Downsampler.PreferredColorSpace");

    /* renamed from: h */
    @Deprecated
    public static final C8014f<AbstractC43694k> f174938h = AbstractC43694k.f174931h;

    /* renamed from: i */
    public static final C8014f<Boolean> f174939i;

    /* renamed from: j */
    public static final C8014f<Boolean> f174940j;

    /* renamed from: k */
    public static final Set<String> f174941k;

    /* renamed from: l */
    public static final b f174942l;

    /* renamed from: m */
    public static final Set<ImageHeaderParser.ImageType> f174943m;

    /* renamed from: n */
    public static final Queue<BitmapFactory.Options> f174944n;

    /* renamed from: a */
    public final InterfaceC27041d f174945a;

    /* renamed from: b */
    public final DisplayMetrics f174946b;

    /* renamed from: c */
    public final InterfaceC27039b f174947c;

    /* renamed from: d */
    public final List<ImageHeaderParser> f174948d;

    /* renamed from: e */
    public final C43700q f174949e = C43700q.m137188b();

    /* compiled from: Downsampler.java */
    /* renamed from: le0.l$b */
    public interface b {
        /* renamed from: a */
        void mo137182a();

        /* renamed from: b */
        void mo137183b(InterfaceC27041d interfaceC27041d, Bitmap bitmap) throws IOException;
    }

    static {
        Boolean bool = Boolean.FALSE;
        f174939i = C8014f.m33014f("com.bumptech.glide.load.resource.bitmap.Downsampler.FixBitmapSize", bool);
        f174940j = C8014f.m33014f("com.bumptech.glide.load.resource.bitmap.Downsampler.AllowHardwareDecode", bool);
        f174941k = Collections.unmodifiableSet(new HashSet(Arrays.asList("image/vnd.wap.wbmp", "image/x-ico")));
        f174942l = new a();
        f174943m = Collections.unmodifiableSet(EnumSet.of(ImageHeaderParser.ImageType.JPEG, ImageHeaderParser.ImageType.PNG_A, ImageHeaderParser.ImageType.PNG));
        f174944n = C82588l.m260882e(0);
    }

    public C43695l(List<ImageHeaderParser> list, DisplayMetrics displayMetrics, InterfaceC27041d interfaceC27041d, InterfaceC27039b interfaceC27039b) {
        this.f174948d = list;
        this.f174946b = (DisplayMetrics) C82587k.m260876d(displayMetrics);
        this.f174945a = (InterfaceC27041d) C82587k.m260876d(interfaceC27041d);
        this.f174947c = (InterfaceC27039b) C82587k.m260876d(interfaceC27039b);
    }

    /* renamed from: a */
    public static int m137156a(double d14) {
        return m137170x((d14 / (r1 / r0)) * m137170x(m137161l(d14) * d14));
    }

    /* renamed from: c */
    public static void m137157c(ImageHeaderParser.ImageType imageType, InterfaceC43701r interfaceC43701r, b bVar, InterfaceC27041d interfaceC27041d, AbstractC43694k abstractC43694k, int i14, int i15, int i16, int i17, int i18, BitmapFactory.Options options) throws IOException {
        int i19;
        int i24;
        int i25;
        int iFloor;
        int iFloor2;
        if (i15 <= 0 || i16 <= 0) {
            if (Log.isLoggable("Downsampler", 3)) {
                Log.d("Downsampler", "Unable to determine dimensions for: " + imageType + " with target [" + i17 + "x" + i18 + "]");
                return;
            }
            return;
        }
        if (m137164r(i14)) {
            i24 = i15;
            i19 = i16;
        } else {
            i19 = i15;
            i24 = i16;
        }
        float fMo137155b = abstractC43694k.mo137155b(i19, i24, i17, i18);
        if (fMo137155b <= 0.0f) {
            throw new IllegalArgumentException("Cannot scale with factor: " + fMo137155b + " from: " + abstractC43694k + ", source: [" + i15 + "x" + i16 + "], target: [" + i17 + "x" + i18 + "]");
        }
        AbstractC43694k.g gVarMo137154a = abstractC43694k.mo137154a(i19, i24, i17, i18);
        if (gVarMo137154a == null) {
            throw new IllegalArgumentException("Cannot round with null rounding");
        }
        float f14 = i19;
        float f15 = i24;
        int i26 = i19;
        int i27 = i24;
        int iM137170x = i26 / m137170x(fMo137155b * f14);
        int iM137170x2 = i27 / m137170x(fMo137155b * f15);
        AbstractC43694k.g gVar = AbstractC43694k.g.MEMORY;
        int iMax = Math.max(1, Integer.highestOneBit(gVarMo137154a == gVar ? Math.max(iM137170x, iM137170x2) : Math.min(iM137170x, iM137170x2)));
        if (gVarMo137154a == gVar && iMax < 1.0f / fMo137155b) {
            iMax <<= 1;
        }
        options.inSampleSize = iMax;
        if (imageType == ImageHeaderParser.ImageType.JPEG) {
            float fMin = Math.min(iMax, 8);
            i25 = 0;
            iFloor = (int) Math.ceil(f14 / fMin);
            iFloor2 = (int) Math.ceil(f15 / fMin);
            int i28 = iMax / 8;
            if (i28 > 0) {
                iFloor /= i28;
                iFloor2 /= i28;
            }
        } else {
            i25 = 0;
            if (imageType == ImageHeaderParser.ImageType.PNG || imageType == ImageHeaderParser.ImageType.PNG_A) {
                float f16 = iMax;
                iFloor = (int) Math.floor(f14 / f16);
                iFloor2 = (int) Math.floor(f15 / f16);
            } else if (imageType.isWebp()) {
                float f17 = iMax;
                iFloor = Math.round(f14 / f17);
                iFloor2 = Math.round(f15 / f17);
            } else if (i26 % iMax == 0 && i27 % iMax == 0) {
                iFloor = i26 / iMax;
                iFloor2 = i27 / iMax;
            } else {
                int[] iArrM137162m = m137162m(interfaceC43701r, options, bVar, interfaceC27041d);
                iFloor = iArrM137162m[0];
                iFloor2 = iArrM137162m[1];
            }
        }
        double dMo137155b = abstractC43694k.mo137155b(iFloor, iFloor2, i17, i18);
        options.inTargetDensity = m137156a(dMo137155b);
        options.inDensity = m137161l(dMo137155b);
        if (m137165s(options)) {
            options.inScaled = true;
        } else {
            int i29 = i25;
            options.inTargetDensity = i29;
            options.inDensity = i29;
        }
        if (Log.isLoggable("Downsampler", 2)) {
            Log.v("Downsampler", "Calculate scaling, source: [" + i15 + "x" + i16 + "], degreesToRotate: " + i14 + ", target: [" + i17 + "x" + i18 + "], power of two scaled: [" + iFloor + "x" + iFloor2 + "], exact scale factor: " + fMo137155b + ", power of 2 sample size: " + iMax + ", adjusted scale factor: " + dMo137155b + ", target density: " + options.inTargetDensity + ", density: " + options.inDensity);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:26:?, code lost:
    
        throw r1;
     */
    /* renamed from: i */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static android.graphics.Bitmap m137158i(le0.InterfaceC43701r r5, android.graphics.BitmapFactory.Options r6, le0.C43695l.b r7, fe0.InterfaceC27041d r8) throws java.io.IOException {
        /*
            java.lang.String r0 = "Downsampler"
            boolean r1 = r6.inJustDecodeBounds
            if (r1 != 0) goto Lc
            r7.mo137182a()
            r5.mo137197a()
        Lc:
            int r1 = r6.outWidth
            int r2 = r6.outHeight
            java.lang.String r3 = r6.outMimeType
            java.util.concurrent.locks.Lock r4 = le0.C43708y.m137221f()
            r4.lock()
            android.graphics.Bitmap r5 = r5.mo137199c(r6)     // Catch: java.lang.IllegalArgumentException -> L25 java.lang.Throwable -> L47
        L1d:
            java.util.concurrent.locks.Lock r6 = le0.C43708y.m137221f()
            r6.unlock()
            return r5
        L25:
            r4 = move-exception
            java.io.IOException r1 = m137167u(r4, r1, r2, r3, r6)     // Catch: java.lang.Throwable -> L47
            r2 = 3
            boolean r2 = android.util.Log.isLoggable(r0, r2)     // Catch: java.lang.Throwable -> L47
            if (r2 == 0) goto L36
            java.lang.String r2 = "Failed to decode with inBitmap, trying again without Bitmap re-use"
            android.util.Log.d(r0, r2, r1)     // Catch: java.lang.Throwable -> L47
        L36:
            android.graphics.Bitmap r0 = r6.inBitmap     // Catch: java.lang.Throwable -> L47
            if (r0 == 0) goto L46
            r8.mo80243c(r0)     // Catch: java.io.IOException -> L45 java.lang.Throwable -> L47
            r0 = 0
            r6.inBitmap = r0     // Catch: java.io.IOException -> L45 java.lang.Throwable -> L47
            android.graphics.Bitmap r5 = m137158i(r5, r6, r7, r8)     // Catch: java.io.IOException -> L45 java.lang.Throwable -> L47
            goto L1d
        L45:
            throw r1     // Catch: java.lang.Throwable -> L47
        L46:
            throw r1     // Catch: java.lang.Throwable -> L47
        L47:
            r5 = move-exception
            java.util.concurrent.locks.Lock r6 = le0.C43708y.m137221f()
            r6.unlock()
            throw r5
        */
        throw new UnsupportedOperationException("Method not decompiled: le0.C43695l.m137158i(le0.r, android.graphics.BitmapFactory$Options, le0.l$b, fe0.d):android.graphics.Bitmap");
    }

    @TargetApi(19)
    /* renamed from: j */
    public static String m137159j(Bitmap bitmap) {
        if (bitmap == null) {
            return null;
        }
        return "[" + bitmap.getWidth() + "x" + bitmap.getHeight() + "] " + bitmap.getConfig() + (" (" + bitmap.getAllocationByteCount() + ")");
    }

    /* renamed from: k */
    public static synchronized BitmapFactory.Options m137160k() {
        BitmapFactory.Options optionsPoll;
        Queue<BitmapFactory.Options> queue = f174944n;
        synchronized (queue) {
            optionsPoll = queue.poll();
        }
        if (optionsPoll == null) {
            optionsPoll = new BitmapFactory.Options();
            m137169w(optionsPoll);
        }
        return optionsPoll;
    }

    /* renamed from: l */
    public static int m137161l(double d14) {
        if (d14 > 1.0d) {
            d14 = 1.0d / d14;
        }
        return (int) Math.round(d14 * 2.147483647E9d);
    }

    /* renamed from: m */
    public static int[] m137162m(InterfaceC43701r interfaceC43701r, BitmapFactory.Options options, b bVar, InterfaceC27041d interfaceC27041d) throws IOException {
        options.inJustDecodeBounds = true;
        m137158i(interfaceC43701r, options, bVar, interfaceC27041d);
        options.inJustDecodeBounds = false;
        return new int[]{options.outWidth, options.outHeight};
    }

    /* renamed from: n */
    public static String m137163n(BitmapFactory.Options options) {
        return m137159j(options.inBitmap);
    }

    /* renamed from: r */
    public static boolean m137164r(int i14) {
        return i14 == 90 || i14 == 270;
    }

    /* renamed from: s */
    public static boolean m137165s(BitmapFactory.Options options) {
        int i14;
        int i15 = options.inTargetDensity;
        return i15 > 0 && (i14 = options.inDensity) > 0 && i15 != i14;
    }

    /* renamed from: t */
    public static void m137166t(int i14, int i15, String str, BitmapFactory.Options options, Bitmap bitmap, int i16, int i17, long j14) {
        Log.v("Downsampler", "Decoded " + m137159j(bitmap) + " from [" + i14 + "x" + i15 + "] " + str + " with inBitmap " + m137163n(options) + " for [" + i16 + "x" + i17 + "], sample size: " + options.inSampleSize + ", density: " + options.inDensity + ", target density: " + options.inTargetDensity + ", thread: " + Thread.currentThread().getName() + ", duration: " + C82583g.m260861a(j14));
    }

    /* renamed from: u */
    public static IOException m137167u(IllegalArgumentException illegalArgumentException, int i14, int i15, String str, BitmapFactory.Options options) {
        return new IOException("Exception decoding bitmap, outWidth: " + i14 + ", outHeight: " + i15 + ", outMimeType: " + str + ", inBitmap: " + m137163n(options), illegalArgumentException);
    }

    /* renamed from: v */
    public static void m137168v(BitmapFactory.Options options) {
        m137169w(options);
        Queue<BitmapFactory.Options> queue = f174944n;
        synchronized (queue) {
            queue.offer(options);
        }
    }

    /* renamed from: w */
    public static void m137169w(BitmapFactory.Options options) {
        options.inTempStorage = null;
        options.inDither = false;
        options.inScaled = false;
        options.inSampleSize = 1;
        options.inPreferredConfig = null;
        options.inJustDecodeBounds = false;
        options.inDensity = 0;
        options.inTargetDensity = 0;
        options.inPreferredColorSpace = null;
        options.outColorSpace = null;
        options.outConfig = null;
        options.outWidth = 0;
        options.outHeight = 0;
        options.outMimeType = null;
        options.inBitmap = null;
        options.inMutable = true;
    }

    /* renamed from: x */
    public static int m137170x(double d14) {
        return (int) (d14 + 0.5d);
    }

    @TargetApi(PinConfig.BITMAP_WIDTH_DP)
    /* renamed from: y */
    public static void m137171y(BitmapFactory.Options options, InterfaceC27041d interfaceC27041d, int i14, int i15) {
        Bitmap.Config config = options.inPreferredConfig;
        if (config == Bitmap.Config.HARDWARE) {
            return;
        }
        Bitmap.Config config2 = options.outConfig;
        if (config2 != null) {
            config = config2;
        }
        options.inBitmap = interfaceC27041d.mo80245e(i14, i15, config);
    }

    /* renamed from: b */
    public final void m137172b(InterfaceC43701r interfaceC43701r, EnumC8010b enumC8010b, boolean z14, boolean z15, BitmapFactory.Options options, int i14, int i15) {
        boolean zHasAlpha;
        if (this.f174949e.m137196i(i14, i15, options, z14, z15)) {
            return;
        }
        if (enumC8010b == EnumC8010b.PREFER_ARGB_8888) {
            options.inPreferredConfig = Bitmap.Config.ARGB_8888;
            return;
        }
        try {
            zHasAlpha = interfaceC43701r.mo137200d().hasAlpha();
        } catch (IOException e14) {
            if (Log.isLoggable("Downsampler", 3)) {
                Log.d("Downsampler", "Cannot determine whether the image has alpha or not from header, format " + enumC8010b, e14);
            }
            zHasAlpha = false;
        }
        Bitmap.Config config = zHasAlpha ? Bitmap.Config.ARGB_8888 : Bitmap.Config.RGB_565;
        options.inPreferredConfig = config;
        if (config == Bitmap.Config.RGB_565) {
            options.inDither = true;
        }
    }

    /* renamed from: d */
    public InterfaceC24630u<Bitmap> m137173d(ParcelFileDescriptor parcelFileDescriptor, int i14, int i15, C8015g c8015g) throws IOException {
        return m137176g(new InterfaceC43701r.c(parcelFileDescriptor, this.f174948d, this.f174947c), i14, i15, c8015g, f174942l);
    }

    /* renamed from: e */
    public InterfaceC24630u<Bitmap> m137174e(InputStream inputStream, int i14, int i15, C8015g c8015g, b bVar) throws IOException {
        return m137176g(new InterfaceC43701r.b(inputStream, this.f174948d, this.f174947c), i14, i15, c8015g, bVar);
    }

    /* renamed from: f */
    public InterfaceC24630u<Bitmap> m137175f(ByteBuffer byteBuffer, int i14, int i15, C8015g c8015g) throws IOException {
        return m137176g(new InterfaceC43701r.a(byteBuffer, this.f174948d, this.f174947c), i14, i15, c8015g, f174942l);
    }

    /* renamed from: g */
    public final InterfaceC24630u<Bitmap> m137176g(InterfaceC43701r interfaceC43701r, int i14, int i15, C8015g c8015g, b bVar) throws IOException {
        byte[] bArr = (byte[]) this.f174947c.mo80236c(65536, byte[].class);
        BitmapFactory.Options optionsM137160k = m137160k();
        optionsM137160k.inTempStorage = bArr;
        EnumC8010b enumC8010b = (EnumC8010b) c8015g.m33020c(f174936f);
        EnumC8016h enumC8016h = (EnumC8016h) c8015g.m33020c(f174937g);
        AbstractC43694k abstractC43694k = (AbstractC43694k) c8015g.m33020c(AbstractC43694k.f174931h);
        boolean zBooleanValue = ((Boolean) c8015g.m33020c(f174939i)).booleanValue();
        C8014f<Boolean> c8014f = f174940j;
        try {
            return C43688e.m137147d(m137177h(interfaceC43701r, optionsM137160k, abstractC43694k, enumC8010b, enumC8016h, c8015g.m33020c(c8014f) != null && ((Boolean) c8015g.m33020c(c8014f)).booleanValue(), i14, i15, zBooleanValue, bVar), this.f174945a);
        } finally {
            m137168v(optionsM137160k);
            this.f174947c.put(bArr);
        }
    }

    /* renamed from: h */
    public final Bitmap m137177h(InterfaceC43701r interfaceC43701r, BitmapFactory.Options options, AbstractC43694k abstractC43694k, EnumC8010b enumC8010b, EnumC8016h enumC8016h, boolean z14, int i14, int i15, boolean z15, b bVar) throws IOException {
        int i16;
        String str;
        ColorSpace colorSpace;
        int iRound;
        int i17;
        long jM260862b = C82583g.m260862b();
        int[] iArrM137162m = m137162m(interfaceC43701r, options, bVar, this.f174945a);
        int i18 = iArrM137162m[0];
        int i19 = iArrM137162m[1];
        String str2 = options.outMimeType;
        boolean z16 = (i18 == -1 || i19 == -1) ? false : z14;
        int iMo137198b = interfaceC43701r.mo137198b();
        int iM137222g = C43708y.m137222g(iMo137198b);
        boolean zM137225j = C43708y.m137225j(iMo137198b);
        int i24 = i14;
        if (i24 != Integer.MIN_VALUE) {
            i16 = i15;
        } else if (m137164r(iM137222g)) {
            i16 = i15;
            i24 = i19;
        } else {
            i16 = i15;
            i24 = i18;
        }
        if (i16 == Integer.MIN_VALUE) {
            i16 = m137164r(iM137222g) ? i18 : i19;
        }
        ImageHeaderParser.ImageType imageTypeMo137200d = interfaceC43701r.mo137200d();
        m137157c(imageTypeMo137200d, interfaceC43701r, bVar, this.f174945a, abstractC43694k, iM137222g, i18, i19, i24, i16, options);
        int i25 = i24;
        int i26 = i16;
        m137172b(interfaceC43701r, enumC8010b, z16, zM137225j, options, i25, i26);
        if (m137181z(imageTypeMo137200d)) {
            if (i18 < 0 || i19 < 0 || !z15) {
                float f14 = m137165s(options) ? options.inTargetDensity / options.inDensity : 1.0f;
                int i27 = options.inSampleSize;
                float f15 = i18;
                float f16 = i27;
                int iCeil = (int) Math.ceil(f15 / f16);
                int iCeil2 = (int) Math.ceil(i19 / f16);
                int iRound2 = Math.round(iCeil * f14);
                iRound = Math.round(iCeil2 * f14);
                str = "Downsampler";
                if (Log.isLoggable(str, 2)) {
                    StringBuilder sb4 = new StringBuilder();
                    sb4.append("Calculated target [");
                    sb4.append(iRound2);
                    sb4.append("x");
                    sb4.append(iRound);
                    i17 = iRound2;
                    sb4.append("] for source [");
                    sb4.append(i18);
                    sb4.append("x");
                    sb4.append(i19);
                    sb4.append("], sampleSize: ");
                    sb4.append(i27);
                    sb4.append(", targetDensity: ");
                    sb4.append(options.inTargetDensity);
                    sb4.append(", density: ");
                    sb4.append(options.inDensity);
                    sb4.append(", density multiplier: ");
                    sb4.append(f14);
                    Log.v(str, sb4.toString());
                } else {
                    i17 = iRound2;
                }
                i25 = i17;
            } else {
                str = "Downsampler";
                iRound = i26;
            }
            if (i25 > 0 && iRound > 0) {
                m137171y(options, this.f174945a, i25, iRound);
            }
        } else {
            str = "Downsampler";
        }
        if (enumC8016h != null) {
            options.inPreferredColorSpace = ColorSpace.get((enumC8016h == EnumC8016h.DISPLAY_P3 && (colorSpace = options.outColorSpace) != null && colorSpace.isWideGamut()) ? ColorSpace.Named.DISPLAY_P3 : ColorSpace.Named.SRGB);
        }
        Bitmap bitmapM137158i = m137158i(interfaceC43701r, options, bVar, this.f174945a);
        bVar.mo137183b(this.f174945a, bitmapM137158i);
        if (Log.isLoggable(str, 2)) {
            m137166t(i18, i19, str2, options, bitmapM137158i, i14, i15, jM260862b);
        }
        if (bitmapM137158i == null) {
            return null;
        }
        bitmapM137158i.setDensity(this.f174946b.densityDpi);
        Bitmap bitmapM137226k = C43708y.m137226k(this.f174945a, bitmapM137158i, iMo137198b);
        if (!bitmapM137158i.equals(bitmapM137226k)) {
            this.f174945a.mo80243c(bitmapM137158i);
        }
        return bitmapM137226k;
    }

    /* renamed from: o */
    public boolean m137178o(ParcelFileDescriptor parcelFileDescriptor) {
        return ParcelFileDescriptorRewinder.m35253b();
    }

    /* renamed from: p */
    public boolean m137179p(InputStream inputStream) {
        return true;
    }

    /* renamed from: q */
    public boolean m137180q(ByteBuffer byteBuffer) {
        return true;
    }

    /* renamed from: z */
    public final boolean m137181z(ImageHeaderParser.ImageType imageType) {
        return true;
    }

    /* compiled from: Downsampler.java */
    /* renamed from: le0.l$a */
    public class a implements b {
        @Override // le0.C43695l.b
        /* renamed from: a */
        public void mo137182a() {
        }

        @Override // le0.C43695l.b
        /* renamed from: b */
        public void mo137183b(InterfaceC27041d interfaceC27041d, Bitmap bitmap) {
        }
    }
}
