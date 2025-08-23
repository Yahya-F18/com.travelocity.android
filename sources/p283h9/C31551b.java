package p283h9;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.drawable.BitmapDrawable;
import com.expedia.bookingservicing.changeBooking.flight.utils.UrlParamsAndKeys;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import iw3.C35710l;
import iw3.InterfaceC35706h;
import ju3.C38171b;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.p385io.CloseableKt;
import kotlin.ranges.C41123b;
import okio.Buffer;
import okio.BufferedSource;
import okio.ForwardingSource;
import okio.Okio;
import okio.Source;
import org.jetbrains.annotations.NotNull;
import p265g9.InterfaceC29139e;
import p283h9.AbstractC31567r;
import p283h9.InterfaceC31556g;
import p340j9.C36281l;
import p469o9.C57182m;
import p509p9.C59709b;
import p509p9.Size;
import p615t9.C71903a;
import p615t9.C71915m;

/* compiled from: BitmapFactoryDecoder.kt */
@Metadata(m122959d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\t\u0018\u0000 \u00102\u00020\u0001:\u0003\r\u0019\u0015B+\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006\u0012\b\b\u0002\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ\u0013\u0010\r\u001a\u00020\fH\u0096@ø\u0001\u0000¢\u0006\u0004\b\r\u0010\u000eJ\u0013\u0010\u0010\u001a\u00020\f*\u00020\u000fH\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\u001b\u0010\u0015\u001a\u00020\u0014*\u00020\u000f2\u0006\u0010\u0013\u001a\u00020\u0012H\u0002¢\u0006\u0004\b\u0015\u0010\u0016J\u001b\u0010\u0017\u001a\u00020\u0014*\u00020\u000f2\u0006\u0010\u0013\u001a\u00020\u0012H\u0002¢\u0006\u0004\b\u0017\u0010\u0016R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u0018R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010\u001aR\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u001bR\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010\u001c\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\u001d"}, m122960d2 = {"Lh9/b;", "Lh9/g;", "Lh9/r;", "source", "Lo9/m;", UrlParamsAndKeys.optionsParam, "Liw3/h;", "parallelismLock", "Lh9/j;", "exifOrientationPolicy", "<init>", "(Lh9/r;Lo9/m;Liw3/h;Lh9/j;)V", "Lh9/e;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Landroid/graphics/BitmapFactory$Options;", "e", "(Landroid/graphics/BitmapFactory$Options;)Lh9/e;", "Lh9/h;", "exifData", "", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Landroid/graphics/BitmapFactory$Options;Lh9/h;)V", "d", "Lh9/r;", "b", "Lo9/m;", "Liw3/h;", "Lh9/j;", "coil-base_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: h9.b */
/* loaded from: classes12.dex */
public final class C31551b implements InterfaceC31556g {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final AbstractC31567r source;

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final C57182m options;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC35706h parallelismLock;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final EnumC31559j exifOrientationPolicy;

    /* compiled from: BitmapFactoryDecoder.kt */
    @Metadata(m122959d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0002\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001f\u0010\n\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\n\u0010\u000bR4\u0010\u0013\u001a\n\u0018\u00010\fj\u0004\u0018\u0001`\r2\u000e\u0010\u000e\u001a\n\u0018\u00010\fj\u0004\u0018\u0001`\r8\u0006@BX\u0086\u000e¢\u0006\f\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012¨\u0006\u0014"}, m122960d2 = {"Lh9/b$b;", "Lokio/ForwardingSource;", "Lokio/Source;", "delegate", "<init>", "(Lokio/Source;)V", "Lokio/Buffer;", "sink", "", "byteCount", "read", "(Lokio/Buffer;J)J", "Ljava/lang/Exception;", "Lkotlin/Exception;", "<set-?>", "d", "Ljava/lang/Exception;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ljava/lang/Exception;", "exception", "coil-base_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
    /* renamed from: h9.b$b */
    public static final class b extends ForwardingSource {

        /* renamed from: d, reason: from kotlin metadata */
        public Exception exception;

        public b(@NotNull Source source) {
            super(source);
        }

        /* renamed from: a, reason: from getter */
        public final Exception getException() {
            return this.exception;
        }

        @Override // okio.ForwardingSource, okio.Source
        public long read(@NotNull Buffer sink, long byteCount) throws Exception {
            try {
                return super.read(sink, byteCount);
            } catch (Exception e14) {
                this.exception = e14;
                throw e14;
            }
        }
    }

    /* compiled from: BitmapFactoryDecoder.kt */
    @Metadata(m122959d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u001b\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\fH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u001a\u0010\u0014\u001a\u00020\u00132\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011H\u0096\u0002¢\u0006\u0004\b\u0014\u0010\u0015J\u000f\u0010\u0016\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0016\u0010\u0017R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0018R\u0014\u0010\u001c\u001a\u00020\u00198\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001a\u0010\u001b¨\u0006\u001d"}, m122960d2 = {"Lh9/b$c;", "Lh9/g$a;", "", "maxParallelism", "Lh9/j;", "exifOrientationPolicy", "<init>", "(ILh9/j;)V", "Lj9/l;", "result", "Lo9/m;", UrlParamsAndKeys.optionsParam, "Lg9/e;", "imageLoader", "Lh9/g;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lj9/l;Lo9/m;Lg9/e;)Lh9/g;", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "hashCode", "()I", "Lh9/j;", "Liw3/h;", "b", "Liw3/h;", "parallelismLock", "coil-base_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
    /* renamed from: h9.b$c */
    public static final class c implements InterfaceC31556g.a {

        /* renamed from: a, reason: from kotlin metadata */
        @NotNull
        public final EnumC31559j exifOrientationPolicy;

        /* renamed from: b, reason: from kotlin metadata */
        @NotNull
        public final InterfaceC35706h parallelismLock;

        public c(int i14, @NotNull EnumC31559j enumC31559j) {
            this.exifOrientationPolicy = enumC31559j;
            this.parallelismLock = C35710l.m106841b(i14, 0, 2, null);
        }

        @Override // p283h9.InterfaceC31556g.a
        @NotNull
        /* renamed from: a */
        public InterfaceC31556g mo93742a(@NotNull C36281l result, @NotNull C57182m options, @NotNull InterfaceC29139e imageLoader) {
            return new C31551b(result.getSource(), options, this.parallelismLock, this.exifOrientationPolicy);
        }

        public boolean equals(Object other) {
            return other instanceof c;
        }

        public int hashCode() {
            return c.class.hashCode();
        }
    }

    /* compiled from: BitmapFactoryDecoder.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 8, 0}, m122964xi = 48)
    @DebugMetadata(m123674c = "coil.decode.BitmapFactoryDecoder", m123675f = "BitmapFactoryDecoder.kt", m123676l = {232, 46}, m123677m = "decode")
    /* renamed from: h9.b$d */
    public static final class d extends ContinuationImpl {

        /* renamed from: d */
        public Object f118514d;

        /* renamed from: e */
        public Object f118515e;

        /* renamed from: f */
        public /* synthetic */ Object f118516f;

        /* renamed from: h */
        public int f118518h;

        public d(Continuation<? super d> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(@NotNull Object obj) {
            this.f118516f = obj;
            this.f118518h |= Integer.MIN_VALUE;
            return C31551b.this.mo93737a(this);
        }
    }

    /* compiled from: BitmapFactoryDecoder.kt */
    @Metadata(m122959d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m122960d2 = {"Lh9/e;", "g", "()Lh9/e;"}, m122961k = 3, m122962mv = {1, 8, 0})
    /* renamed from: h9.b$e */
    public static final class e extends Lambda implements Function0<C31554e> {
        public e() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        @NotNull
        /* renamed from: g, reason: merged with bridge method [inline-methods] */
        public final C31554e invoke() {
            return C31551b.this.m93740e(new BitmapFactory.Options());
        }
    }

    public C31551b(@NotNull AbstractC31567r abstractC31567r, @NotNull C57182m c57182m, @NotNull InterfaceC35706h interfaceC35706h, @NotNull EnumC31559j enumC31559j) {
        this.source = abstractC31567r;
        this.options = c57182m;
        this.parallelismLock = interfaceC35706h;
        this.exifOrientationPolicy = enumC31559j;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // p283h9.InterfaceC31556g
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object mo93737a(@org.jetbrains.annotations.NotNull kotlin.coroutines.Continuation<? super p283h9.C31554e> r7) throws java.lang.Throwable {
        /*
            r6 = this;
            boolean r0 = r7 instanceof p283h9.C31551b.d
            if (r0 == 0) goto L13
            r0 = r7
            h9.b$d r0 = (p283h9.C31551b.d) r0
            int r1 = r0.f118518h
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f118518h = r1
            goto L18
        L13:
            h9.b$d r0 = new h9.b$d
            r0.<init>(r7)
        L18:
            java.lang.Object r7 = r0.f118516f
            java.lang.Object r1 = du3.C23268a.m68194g()
            int r2 = r0.f118518h
            r3 = 2
            r4 = 1
            if (r2 == 0) goto L48
            if (r2 == r4) goto L3a
            if (r2 != r3) goto L32
            java.lang.Object r6 = r0.f118514d
            iw3.h r6 = (iw3.InterfaceC35706h) r6
            kotlin.ResultKt.m122984b(r7)     // Catch: java.lang.Throwable -> L30
            goto L70
        L30:
            r7 = move-exception
            goto L7a
        L32:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r7)
            throw r6
        L3a:
            java.lang.Object r6 = r0.f118515e
            iw3.h r6 = (iw3.InterfaceC35706h) r6
            java.lang.Object r2 = r0.f118514d
            h9.b r2 = (p283h9.C31551b) r2
            kotlin.ResultKt.m122984b(r7)
            r7 = r6
            r6 = r2
            goto L5a
        L48:
            kotlin.ResultKt.m122984b(r7)
            iw3.h r7 = r6.parallelismLock
            r0.f118514d = r6
            r0.f118515e = r7
            r0.f118518h = r4
            java.lang.Object r2 = r7.m106819c(r0)
            if (r2 != r1) goto L5a
            goto L6c
        L5a:
            h9.b$e r2 = new h9.b$e     // Catch: java.lang.Throwable -> L76
            r2.<init>()     // Catch: java.lang.Throwable -> L76
            r0.f118514d = r7     // Catch: java.lang.Throwable -> L76
            r6 = 0
            r0.f118515e = r6     // Catch: java.lang.Throwable -> L76
            r0.f118518h = r3     // Catch: java.lang.Throwable -> L76
            java.lang.Object r6 = xv3.C84144y1.m264766c(r6, r2, r0, r4, r6)     // Catch: java.lang.Throwable -> L76
            if (r6 != r1) goto L6d
        L6c:
            return r1
        L6d:
            r5 = r7
            r7 = r6
            r6 = r5
        L70:
            h9.e r7 = (p283h9.C31554e) r7     // Catch: java.lang.Throwable -> L30
            r6.release()
            return r7
        L76:
            r6 = move-exception
            r5 = r7
            r7 = r6
            r6 = r5
        L7a:
            r6.release()
            throw r7
        */
        throw new UnsupportedOperationException("Method not decompiled: p283h9.C31551b.mo93737a(kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* renamed from: c */
    public final void m93738c(BitmapFactory.Options options, C31557h c31557h) {
        Bitmap.Config config = this.options.getConfig();
        if (c31557h.getIsFlipped() || C31561l.m93758a(c31557h)) {
            config = C71903a.m224430e(config);
        }
        if (this.options.getAllowRgb565() && config == Bitmap.Config.ARGB_8888 && Intrinsics.m123810e(options.outMimeType, "image/jpeg")) {
            config = Bitmap.Config.RGB_565;
        }
        Bitmap.Config config2 = options.outConfig;
        Bitmap.Config config3 = Bitmap.Config.RGBA_F16;
        if (config2 == config3 && config != Bitmap.Config.HARDWARE) {
            config = config3;
        }
        options.inPreferredConfig = config;
    }

    /* renamed from: d */
    public final void m93739d(BitmapFactory.Options options, C31557h c31557h) {
        AbstractC31567r.a aVar = this.source.getCom.eg.clickstream.serde.Key.METADATA java.lang.String();
        if ((aVar instanceof C31569t) && C59709b.m186674b(this.options.getSize())) {
            options.inSampleSize = 1;
            options.inScaled = true;
            options.inDensity = ((C31569t) aVar).getDensity();
            options.inTargetDensity = this.options.getContext().getResources().getDisplayMetrics().densityDpi;
            return;
        }
        if (options.outWidth <= 0 || options.outHeight <= 0) {
            options.inSampleSize = 1;
            options.inScaled = false;
            return;
        }
        int i14 = C31561l.m93759b(c31557h) ? options.outHeight : options.outWidth;
        int i15 = C31561l.m93759b(c31557h) ? options.outWidth : options.outHeight;
        Size size = this.options.getSize();
        int iM224484z = C59709b.m186674b(size) ? i14 : C71915m.m224484z(size.m186681d(), this.options.getScale());
        Size size2 = this.options.getSize();
        int iM224484z2 = C59709b.m186674b(size2) ? i15 : C71915m.m224484z(size2.m186680c(), this.options.getScale());
        int iM93748a = C31555f.m93748a(i14, i15, iM224484z, iM224484z2, this.options.getScale());
        options.inSampleSize = iM93748a;
        double dM93749b = C31555f.m93749b(i14 / iM93748a, i15 / iM93748a, iM224484z, iM224484z2, this.options.getScale());
        if (this.options.getAllowInexactSize()) {
            dM93749b = C41123b.m123972j(dM93749b, 1.0d);
        }
        boolean z14 = dM93749b == 1.0d;
        options.inScaled = !z14;
        if (z14) {
            return;
        }
        if (dM93749b > 1.0d) {
            options.inDensity = C38171b.m114354c(Integer.MAX_VALUE / dM93749b);
            options.inTargetDensity = Integer.MAX_VALUE;
        } else {
            options.inDensity = Integer.MAX_VALUE;
            options.inTargetDensity = C38171b.m114354c(Integer.MAX_VALUE * dM93749b);
        }
    }

    /* renamed from: e */
    public final C31554e m93740e(BitmapFactory.Options options) throws Exception {
        b bVar = new b(this.source.mo93764d());
        BufferedSource bufferedSourceBuffer = Okio.buffer(bVar);
        boolean z14 = true;
        options.inJustDecodeBounds = true;
        BitmapFactory.decodeStream(bufferedSourceBuffer.peek().inputStream(), null, options);
        Exception exception = bVar.getException();
        if (exception != null) {
            throw exception;
        }
        options.inJustDecodeBounds = false;
        C31560k c31560k = C31560k.f118540a;
        C31557h c31557hM93756a = c31560k.m93756a(options.outMimeType, bufferedSourceBuffer, this.exifOrientationPolicy);
        Exception exception2 = bVar.getException();
        if (exception2 != null) {
            throw exception2;
        }
        options.inMutable = false;
        if (this.options.getColorSpace() != null) {
            options.inPreferredColorSpace = this.options.getColorSpace();
        }
        options.inPremultiplied = this.options.getPremultipliedAlpha();
        m93738c(options, c31557hM93756a);
        m93739d(options, c31557hM93756a);
        try {
            Bitmap bitmapDecodeStream = BitmapFactory.decodeStream(bufferedSourceBuffer.inputStream(), null, options);
            CloseableKt.m123703a(bufferedSourceBuffer, null);
            Exception exception3 = bVar.getException();
            if (exception3 != null) {
                throw exception3;
            }
            if (bitmapDecodeStream == null) {
                throw new IllegalStateException("BitmapFactory returned a null bitmap. Often this means BitmapFactory could not decode the image data read from the input source (e.g. network, disk, or memory) as it's not encoded as a valid image format.");
            }
            bitmapDecodeStream.setDensity(this.options.getContext().getResources().getDisplayMetrics().densityDpi);
            BitmapDrawable bitmapDrawable = new BitmapDrawable(this.options.getContext().getResources(), c31560k.m93757b(bitmapDecodeStream, c31557hM93756a));
            if (options.inSampleSize <= 1 && !options.inScaled) {
                z14 = false;
            }
            return new C31554e(bitmapDrawable, z14);
        } finally {
        }
    }
}
