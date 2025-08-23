package p469o9;

import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.internal.http2.Http2;
import okio.Segment;
import org.jetbrains.annotations.NotNull;
import p509p9.EnumC59712e;
import p600s9.InterfaceC68085c;
import p615t9.C71915m;
import xv3.AbstractC84087k0;
import xv3.C84060e1;

/* compiled from: DefaultRequestOptions.kt */
@Metadata(m122959d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\b\n\u0002\b \u0018\u00002\u00020\u0001B£\u0001\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0002\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007\u0012\b\b\u0002\u0010\n\u001a\u00020\t\u0012\b\b\u0002\u0010\f\u001a\u00020\u000b\u0012\b\b\u0002\u0010\u000e\u001a\u00020\r\u0012\b\b\u0002\u0010\u000f\u001a\u00020\r\u0012\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u0010\u0012\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u0010\u0012\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u0010\u0012\b\b\u0002\u0010\u0015\u001a\u00020\u0014\u0012\b\b\u0002\u0010\u0016\u001a\u00020\u0014\u0012\b\b\u0002\u0010\u0017\u001a\u00020\u0014¢\u0006\u0004\b\u0018\u0010\u0019J\u001a\u0010\u001b\u001a\u00020\r2\b\u0010\u001a\u001a\u0004\u0018\u00010\u0001H\u0096\u0002¢\u0006\u0004\b\u001b\u0010\u001cJ\u000f\u0010\u001e\u001a\u00020\u001dH\u0016¢\u0006\u0004\b\u001e\u0010\u001fR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b \u0010!\u001a\u0004\b\"\u0010#R\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b$\u0010!\u001a\u0004\b%\u0010#R\u0017\u0010\u0005\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b&\u0010!\u001a\u0004\b'\u0010#R\u0017\u0010\u0006\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b'\u0010!\u001a\u0004\b(\u0010#R\u0017\u0010\b\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b)\u0010*\u001a\u0004\b+\u0010,R\u0017\u0010\n\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b-\u0010.\u001a\u0004\b/\u00100R\u0017\u0010\f\u001a\u00020\u000b8\u0006¢\u0006\f\n\u0004\b1\u00102\u001a\u0004\b&\u00103R\u0017\u0010\u000e\u001a\u00020\r8\u0006¢\u0006\f\n\u0004\b%\u00104\u001a\u0004\b \u00105R\u0017\u0010\u000f\u001a\u00020\r8\u0006¢\u0006\f\n\u0004\b\"\u00104\u001a\u0004\b$\u00105R\u0019\u0010\u0011\u001a\u0004\u0018\u00010\u00108\u0006¢\u0006\f\n\u0004\b6\u00107\u001a\u0004\b8\u00109R\u0019\u0010\u0012\u001a\u0004\u0018\u00010\u00108\u0006¢\u0006\f\n\u0004\b:\u00107\u001a\u0004\b-\u00109R\u0019\u0010\u0013\u001a\u0004\u0018\u00010\u00108\u0006¢\u0006\f\n\u0004\b8\u00107\u001a\u0004\b1\u00109R\u0017\u0010\u0015\u001a\u00020\u00148\u0006¢\u0006\f\n\u0004\b/\u0010;\u001a\u0004\b6\u0010<R\u0017\u0010\u0016\u001a\u00020\u00148\u0006¢\u0006\f\n\u0004\b(\u0010;\u001a\u0004\b)\u0010<R\u0017\u0010\u0017\u001a\u00020\u00148\u0006¢\u0006\f\n\u0004\b+\u0010;\u001a\u0004\b:\u0010<¨\u0006="}, m122960d2 = {"Lo9/c;", "", "Lxv3/k0;", "interceptorDispatcher", "fetcherDispatcher", "decoderDispatcher", "transformationDispatcher", "Ls9/c$a;", "transitionFactory", "Lp9/e;", "precision", "Landroid/graphics/Bitmap$Config;", "bitmapConfig", "", "allowHardware", "allowRgb565", "Landroid/graphics/drawable/Drawable;", "placeholder", "error", "fallback", "Lo9/b;", "memoryCachePolicy", "diskCachePolicy", "networkCachePolicy", "<init>", "(Lxv3/k0;Lxv3/k0;Lxv3/k0;Lxv3/k0;Ls9/c$a;Lp9/e;Landroid/graphics/Bitmap$Config;ZZLandroid/graphics/drawable/Drawable;Landroid/graphics/drawable/Drawable;Landroid/graphics/drawable/Drawable;Lo9/b;Lo9/b;Lo9/b;)V", "other", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lxv3/k0;", "i", "()Lxv3/k0;", "b", "h", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "d", "n", "e", "Ls9/c$a;", "o", "()Ls9/c$a;", PhoneLaunchActivity.TAG, "Lp9/e;", "m", "()Lp9/e;", "g", "Landroid/graphics/Bitmap$Config;", "()Landroid/graphics/Bitmap$Config;", "Z", "()Z", "j", "Landroid/graphics/drawable/Drawable;", "l", "()Landroid/graphics/drawable/Drawable;", "k", "Lo9/b;", "()Lo9/b;", "coil-base_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
/* renamed from: o9.c */
/* loaded from: classes12.dex */
public final class C57172c {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final AbstractC84087k0 interceptorDispatcher;

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final AbstractC84087k0 fetcherDispatcher;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public final AbstractC84087k0 decoderDispatcher;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final AbstractC84087k0 transformationDispatcher;

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC68085c.a transitionFactory;

    /* renamed from: f, reason: from kotlin metadata */
    @NotNull
    public final EnumC59712e precision;

    /* renamed from: g, reason: from kotlin metadata */
    @NotNull
    public final Bitmap.Config bitmapConfig;

    /* renamed from: h, reason: from kotlin metadata */
    public final boolean allowHardware;

    /* renamed from: i, reason: from kotlin metadata */
    public final boolean allowRgb565;

    /* renamed from: j, reason: from kotlin metadata */
    public final Drawable placeholder;

    /* renamed from: k, reason: from kotlin metadata */
    public final Drawable error;

    /* renamed from: l, reason: from kotlin metadata */
    public final Drawable fallback;

    /* renamed from: m, reason: from kotlin metadata */
    @NotNull
    public final EnumC57171b memoryCachePolicy;

    /* renamed from: n, reason: from kotlin metadata */
    @NotNull
    public final EnumC57171b diskCachePolicy;

    /* renamed from: o, reason: from kotlin metadata */
    @NotNull
    public final EnumC57171b networkCachePolicy;

    public C57172c() {
        this(null, null, null, null, null, null, null, false, false, null, null, null, null, null, null, 32767, null);
    }

    /* renamed from: a, reason: from getter */
    public final boolean getAllowHardware() {
        return this.allowHardware;
    }

    /* renamed from: b, reason: from getter */
    public final boolean getAllowRgb565() {
        return this.allowRgb565;
    }

    @NotNull
    /* renamed from: c, reason: from getter */
    public final Bitmap.Config getBitmapConfig() {
        return this.bitmapConfig;
    }

    @NotNull
    /* renamed from: d, reason: from getter */
    public final AbstractC84087k0 getDecoderDispatcher() {
        return this.decoderDispatcher;
    }

    @NotNull
    /* renamed from: e, reason: from getter */
    public final EnumC57171b getDiskCachePolicy() {
        return this.diskCachePolicy;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof C57172c)) {
            return false;
        }
        C57172c c57172c = (C57172c) other;
        return Intrinsics.m123810e(this.interceptorDispatcher, c57172c.interceptorDispatcher) && Intrinsics.m123810e(this.fetcherDispatcher, c57172c.fetcherDispatcher) && Intrinsics.m123810e(this.decoderDispatcher, c57172c.decoderDispatcher) && Intrinsics.m123810e(this.transformationDispatcher, c57172c.transformationDispatcher) && Intrinsics.m123810e(this.transitionFactory, c57172c.transitionFactory) && this.precision == c57172c.precision && this.bitmapConfig == c57172c.bitmapConfig && this.allowHardware == c57172c.allowHardware && this.allowRgb565 == c57172c.allowRgb565 && Intrinsics.m123810e(this.placeholder, c57172c.placeholder) && Intrinsics.m123810e(this.error, c57172c.error) && Intrinsics.m123810e(this.fallback, c57172c.fallback) && this.memoryCachePolicy == c57172c.memoryCachePolicy && this.diskCachePolicy == c57172c.diskCachePolicy && this.networkCachePolicy == c57172c.networkCachePolicy;
    }

    /* renamed from: f, reason: from getter */
    public final Drawable getError() {
        return this.error;
    }

    /* renamed from: g, reason: from getter */
    public final Drawable getFallback() {
        return this.fallback;
    }

    @NotNull
    /* renamed from: h, reason: from getter */
    public final AbstractC84087k0 getFetcherDispatcher() {
        return this.fetcherDispatcher;
    }

    public int hashCode() {
        int iHashCode = ((((((((((((((((this.interceptorDispatcher.hashCode() * 31) + this.fetcherDispatcher.hashCode()) * 31) + this.decoderDispatcher.hashCode()) * 31) + this.transformationDispatcher.hashCode()) * 31) + this.transitionFactory.hashCode()) * 31) + this.precision.hashCode()) * 31) + this.bitmapConfig.hashCode()) * 31) + Boolean.hashCode(this.allowHardware)) * 31) + Boolean.hashCode(this.allowRgb565)) * 31;
        Drawable drawable = this.placeholder;
        int iHashCode2 = (iHashCode + (drawable != null ? drawable.hashCode() : 0)) * 31;
        Drawable drawable2 = this.error;
        int iHashCode3 = (iHashCode2 + (drawable2 != null ? drawable2.hashCode() : 0)) * 31;
        Drawable drawable3 = this.fallback;
        return ((((((iHashCode3 + (drawable3 != null ? drawable3.hashCode() : 0)) * 31) + this.memoryCachePolicy.hashCode()) * 31) + this.diskCachePolicy.hashCode()) * 31) + this.networkCachePolicy.hashCode();
    }

    @NotNull
    /* renamed from: i, reason: from getter */
    public final AbstractC84087k0 getInterceptorDispatcher() {
        return this.interceptorDispatcher;
    }

    @NotNull
    /* renamed from: j, reason: from getter */
    public final EnumC57171b getMemoryCachePolicy() {
        return this.memoryCachePolicy;
    }

    @NotNull
    /* renamed from: k, reason: from getter */
    public final EnumC57171b getNetworkCachePolicy() {
        return this.networkCachePolicy;
    }

    /* renamed from: l, reason: from getter */
    public final Drawable getPlaceholder() {
        return this.placeholder;
    }

    @NotNull
    /* renamed from: m, reason: from getter */
    public final EnumC59712e getPrecision() {
        return this.precision;
    }

    @NotNull
    /* renamed from: n, reason: from getter */
    public final AbstractC84087k0 getTransformationDispatcher() {
        return this.transformationDispatcher;
    }

    @NotNull
    /* renamed from: o, reason: from getter */
    public final InterfaceC68085c.a getTransitionFactory() {
        return this.transitionFactory;
    }

    public C57172c(@NotNull AbstractC84087k0 abstractC84087k0, @NotNull AbstractC84087k0 abstractC84087k02, @NotNull AbstractC84087k0 abstractC84087k03, @NotNull AbstractC84087k0 abstractC84087k04, @NotNull InterfaceC68085c.a aVar, @NotNull EnumC59712e enumC59712e, @NotNull Bitmap.Config config, boolean z14, boolean z15, Drawable drawable, Drawable drawable2, Drawable drawable3, @NotNull EnumC57171b enumC57171b, @NotNull EnumC57171b enumC57171b2, @NotNull EnumC57171b enumC57171b3) {
        this.interceptorDispatcher = abstractC84087k0;
        this.fetcherDispatcher = abstractC84087k02;
        this.decoderDispatcher = abstractC84087k03;
        this.transformationDispatcher = abstractC84087k04;
        this.transitionFactory = aVar;
        this.precision = enumC59712e;
        this.bitmapConfig = config;
        this.allowHardware = z14;
        this.allowRgb565 = z15;
        this.placeholder = drawable;
        this.error = drawable2;
        this.fallback = drawable3;
        this.memoryCachePolicy = enumC57171b;
        this.diskCachePolicy = enumC57171b2;
        this.networkCachePolicy = enumC57171b3;
    }

    public /* synthetic */ C57172c(AbstractC84087k0 abstractC84087k0, AbstractC84087k0 abstractC84087k02, AbstractC84087k0 abstractC84087k03, AbstractC84087k0 abstractC84087k04, InterfaceC68085c.a aVar, EnumC59712e enumC59712e, Bitmap.Config config, boolean z14, boolean z15, Drawable drawable, Drawable drawable2, Drawable drawable3, EnumC57171b enumC57171b, EnumC57171b enumC57171b2, EnumC57171b enumC57171b3, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this((i14 & 1) != 0 ? C84060e1.m264496c().mo270681K0() : abstractC84087k0, (i14 & 2) != 0 ? C84060e1.m264495b() : abstractC84087k02, (i14 & 4) != 0 ? C84060e1.m264495b() : abstractC84087k03, (i14 & 8) != 0 ? C84060e1.m264495b() : abstractC84087k04, (i14 & 16) != 0 ? InterfaceC68085c.a.f272325b : aVar, (i14 & 32) != 0 ? EnumC59712e.AUTOMATIC : enumC59712e, (i14 & 64) != 0 ? C71915m.m224464f() : config, (i14 & 128) != 0 ? true : z14, (i14 & 256) != 0 ? false : z15, (i14 & 512) != 0 ? null : drawable, (i14 & 1024) != 0 ? null : drawable2, (i14 & 2048) == 0 ? drawable3 : null, (i14 & 4096) != 0 ? EnumC57171b.ENABLED : enumC57171b, (i14 & Segment.SIZE) != 0 ? EnumC57171b.ENABLED : enumC57171b2, (i14 & Http2.INITIAL_MAX_FRAME_SIZE) != 0 ? EnumC57171b.ENABLED : enumC57171b3);
    }
}
