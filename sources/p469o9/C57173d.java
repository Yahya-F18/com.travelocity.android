package p469o9;

import android.graphics.Bitmap;
import androidx.view.AbstractC4126q;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import p509p9.EnumC59712e;
import p509p9.EnumC59715h;
import p509p9.InterfaceC59717j;
import p600s9.InterfaceC68085c;
import xv3.AbstractC84087k0;

/* compiled from: DefinedRequestOptions.kt */
@Metadata(m122959d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\b\n\u0002\b$\u0018\u00002\u00020\u0001B\u009d\u0001\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b\u0012\b\u0010\n\u001a\u0004\u0018\u00010\b\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\b\u0012\b\u0010\f\u001a\u0004\u0018\u00010\b\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\r\u0012\b\u0010\u0010\u001a\u0004\u0018\u00010\u000f\u0012\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011\u0012\b\u0010\u0014\u001a\u0004\u0018\u00010\u0013\u0012\b\u0010\u0015\u001a\u0004\u0018\u00010\u0013\u0012\b\u0010\u0017\u001a\u0004\u0018\u00010\u0016\u0012\b\u0010\u0018\u001a\u0004\u0018\u00010\u0016\u0012\b\u0010\u0019\u001a\u0004\u0018\u00010\u0016¢\u0006\u0004\b\u001a\u0010\u001bJ\u001a\u0010\u001d\u001a\u00020\u00132\b\u0010\u001c\u001a\u0004\u0018\u00010\u0001H\u0096\u0002¢\u0006\u0004\b\u001d\u0010\u001eJ\u000f\u0010 \u001a\u00020\u001fH\u0016¢\u0006\u0004\b \u0010!R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\"\u0010#\u001a\u0004\b$\u0010%R\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b&\u0010'\u001a\u0004\b(\u0010)R\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b*\u0010+\u001a\u0004\b,\u0010-R\u0019\u0010\t\u001a\u0004\u0018\u00010\b8\u0006¢\u0006\f\n\u0004\b.\u0010/\u001a\u0004\b0\u00101R\u0019\u0010\n\u001a\u0004\u0018\u00010\b8\u0006¢\u0006\f\n\u0004\b2\u0010/\u001a\u0004\b3\u00101R\u0019\u0010\u000b\u001a\u0004\u0018\u00010\b8\u0006¢\u0006\f\n\u0004\b3\u0010/\u001a\u0004\b.\u00101R\u0019\u0010\f\u001a\u0004\u0018\u00010\b8\u0006¢\u0006\f\n\u0004\b0\u0010/\u001a\u0004\b4\u00101R\u0019\u0010\u000e\u001a\u0004\u0018\u00010\r8\u0006¢\u0006\f\n\u0004\b$\u00105\u001a\u0004\b6\u00107R\u0019\u0010\u0010\u001a\u0004\u0018\u00010\u000f8\u0006¢\u0006\f\n\u0004\b8\u00109\u001a\u0004\b:\u0010;R\u0019\u0010\u0012\u001a\u0004\u0018\u00010\u00118\u0006¢\u0006\f\n\u0004\b<\u0010=\u001a\u0004\b*\u0010>R\u0019\u0010\u0014\u001a\u0004\u0018\u00010\u00138\u0006¢\u0006\f\n\u0004\b:\u0010?\u001a\u0004\b\"\u0010@R\u0019\u0010\u0015\u001a\u0004\u0018\u00010\u00138\u0006¢\u0006\f\n\u0004\b,\u0010?\u001a\u0004\b&\u0010@R\u0019\u0010\u0017\u001a\u0004\u0018\u00010\u00168\u0006¢\u0006\f\n\u0004\b(\u0010A\u001a\u0004\b8\u0010BR\u0019\u0010\u0018\u001a\u0004\u0018\u00010\u00168\u0006¢\u0006\f\n\u0004\b4\u0010A\u001a\u0004\b2\u0010BR\u0019\u0010\u0019\u001a\u0004\u0018\u00010\u00168\u0006¢\u0006\f\n\u0004\b6\u0010A\u001a\u0004\b<\u0010B¨\u0006C"}, m122960d2 = {"Lo9/d;", "", "Landroidx/lifecycle/q;", "lifecycle", "Lp9/j;", "sizeResolver", "Lp9/h;", "scale", "Lxv3/k0;", "interceptorDispatcher", "fetcherDispatcher", "decoderDispatcher", "transformationDispatcher", "Ls9/c$a;", "transitionFactory", "Lp9/e;", "precision", "Landroid/graphics/Bitmap$Config;", "bitmapConfig", "", "allowHardware", "allowRgb565", "Lo9/b;", "memoryCachePolicy", "diskCachePolicy", "networkCachePolicy", "<init>", "(Landroidx/lifecycle/q;Lp9/j;Lp9/h;Lxv3/k0;Lxv3/k0;Lxv3/k0;Lxv3/k0;Ls9/c$a;Lp9/e;Landroid/graphics/Bitmap$Config;Ljava/lang/Boolean;Ljava/lang/Boolean;Lo9/b;Lo9/b;Lo9/b;)V", "other", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Landroidx/lifecycle/q;", "h", "()Landroidx/lifecycle/q;", "b", "Lp9/j;", "m", "()Lp9/j;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Lp9/h;", "l", "()Lp9/h;", "d", "Lxv3/k0;", "g", "()Lxv3/k0;", "e", PhoneLaunchActivity.TAG, "n", "Ls9/c$a;", "o", "()Ls9/c$a;", "i", "Lp9/e;", "k", "()Lp9/e;", "j", "Landroid/graphics/Bitmap$Config;", "()Landroid/graphics/Bitmap$Config;", "Ljava/lang/Boolean;", "()Ljava/lang/Boolean;", "Lo9/b;", "()Lo9/b;", "coil-base_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
/* renamed from: o9.d */
/* loaded from: classes12.dex */
public final class C57173d {

    /* renamed from: a, reason: from kotlin metadata */
    public final AbstractC4126q lifecycle;

    /* renamed from: b, reason: from kotlin metadata */
    public final InterfaceC59717j sizeResolver;

    /* renamed from: c, reason: from kotlin metadata */
    public final EnumC59715h scale;

    /* renamed from: d, reason: from kotlin metadata */
    public final AbstractC84087k0 interceptorDispatcher;

    /* renamed from: e, reason: from kotlin metadata */
    public final AbstractC84087k0 fetcherDispatcher;

    /* renamed from: f, reason: from kotlin metadata */
    public final AbstractC84087k0 decoderDispatcher;

    /* renamed from: g, reason: from kotlin metadata */
    public final AbstractC84087k0 transformationDispatcher;

    /* renamed from: h, reason: from kotlin metadata */
    public final InterfaceC68085c.a transitionFactory;

    /* renamed from: i, reason: from kotlin metadata */
    public final EnumC59712e precision;

    /* renamed from: j, reason: from kotlin metadata */
    public final Bitmap.Config bitmapConfig;

    /* renamed from: k, reason: from kotlin metadata */
    public final Boolean allowHardware;

    /* renamed from: l, reason: from kotlin metadata */
    public final Boolean allowRgb565;

    /* renamed from: m, reason: from kotlin metadata */
    public final EnumC57171b memoryCachePolicy;

    /* renamed from: n, reason: from kotlin metadata */
    public final EnumC57171b diskCachePolicy;

    /* renamed from: o, reason: from kotlin metadata */
    public final EnumC57171b networkCachePolicy;

    public C57173d(AbstractC4126q abstractC4126q, InterfaceC59717j interfaceC59717j, EnumC59715h enumC59715h, AbstractC84087k0 abstractC84087k0, AbstractC84087k0 abstractC84087k02, AbstractC84087k0 abstractC84087k03, AbstractC84087k0 abstractC84087k04, InterfaceC68085c.a aVar, EnumC59712e enumC59712e, Bitmap.Config config, Boolean bool, Boolean bool2, EnumC57171b enumC57171b, EnumC57171b enumC57171b2, EnumC57171b enumC57171b3) {
        this.lifecycle = abstractC4126q;
        this.sizeResolver = interfaceC59717j;
        this.scale = enumC59715h;
        this.interceptorDispatcher = abstractC84087k0;
        this.fetcherDispatcher = abstractC84087k02;
        this.decoderDispatcher = abstractC84087k03;
        this.transformationDispatcher = abstractC84087k04;
        this.transitionFactory = aVar;
        this.precision = enumC59712e;
        this.bitmapConfig = config;
        this.allowHardware = bool;
        this.allowRgb565 = bool2;
        this.memoryCachePolicy = enumC57171b;
        this.diskCachePolicy = enumC57171b2;
        this.networkCachePolicy = enumC57171b3;
    }

    /* renamed from: a, reason: from getter */
    public final Boolean getAllowHardware() {
        return this.allowHardware;
    }

    /* renamed from: b, reason: from getter */
    public final Boolean getAllowRgb565() {
        return this.allowRgb565;
    }

    /* renamed from: c, reason: from getter */
    public final Bitmap.Config getBitmapConfig() {
        return this.bitmapConfig;
    }

    /* renamed from: d, reason: from getter */
    public final AbstractC84087k0 getDecoderDispatcher() {
        return this.decoderDispatcher;
    }

    /* renamed from: e, reason: from getter */
    public final EnumC57171b getDiskCachePolicy() {
        return this.diskCachePolicy;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof C57173d)) {
            return false;
        }
        C57173d c57173d = (C57173d) other;
        return Intrinsics.m123810e(this.lifecycle, c57173d.lifecycle) && Intrinsics.m123810e(this.sizeResolver, c57173d.sizeResolver) && this.scale == c57173d.scale && Intrinsics.m123810e(this.interceptorDispatcher, c57173d.interceptorDispatcher) && Intrinsics.m123810e(this.fetcherDispatcher, c57173d.fetcherDispatcher) && Intrinsics.m123810e(this.decoderDispatcher, c57173d.decoderDispatcher) && Intrinsics.m123810e(this.transformationDispatcher, c57173d.transformationDispatcher) && Intrinsics.m123810e(this.transitionFactory, c57173d.transitionFactory) && this.precision == c57173d.precision && this.bitmapConfig == c57173d.bitmapConfig && Intrinsics.m123810e(this.allowHardware, c57173d.allowHardware) && Intrinsics.m123810e(this.allowRgb565, c57173d.allowRgb565) && this.memoryCachePolicy == c57173d.memoryCachePolicy && this.diskCachePolicy == c57173d.diskCachePolicy && this.networkCachePolicy == c57173d.networkCachePolicy;
    }

    /* renamed from: f, reason: from getter */
    public final AbstractC84087k0 getFetcherDispatcher() {
        return this.fetcherDispatcher;
    }

    /* renamed from: g, reason: from getter */
    public final AbstractC84087k0 getInterceptorDispatcher() {
        return this.interceptorDispatcher;
    }

    /* renamed from: h, reason: from getter */
    public final AbstractC4126q getLifecycle() {
        return this.lifecycle;
    }

    public int hashCode() {
        AbstractC4126q abstractC4126q = this.lifecycle;
        int iHashCode = (abstractC4126q != null ? abstractC4126q.hashCode() : 0) * 31;
        InterfaceC59717j interfaceC59717j = this.sizeResolver;
        int iHashCode2 = (iHashCode + (interfaceC59717j != null ? interfaceC59717j.hashCode() : 0)) * 31;
        EnumC59715h enumC59715h = this.scale;
        int iHashCode3 = (iHashCode2 + (enumC59715h != null ? enumC59715h.hashCode() : 0)) * 31;
        AbstractC84087k0 abstractC84087k0 = this.interceptorDispatcher;
        int iHashCode4 = (iHashCode3 + (abstractC84087k0 != null ? abstractC84087k0.hashCode() : 0)) * 31;
        AbstractC84087k0 abstractC84087k02 = this.fetcherDispatcher;
        int iHashCode5 = (iHashCode4 + (abstractC84087k02 != null ? abstractC84087k02.hashCode() : 0)) * 31;
        AbstractC84087k0 abstractC84087k03 = this.decoderDispatcher;
        int iHashCode6 = (iHashCode5 + (abstractC84087k03 != null ? abstractC84087k03.hashCode() : 0)) * 31;
        AbstractC84087k0 abstractC84087k04 = this.transformationDispatcher;
        int iHashCode7 = (iHashCode6 + (abstractC84087k04 != null ? abstractC84087k04.hashCode() : 0)) * 31;
        InterfaceC68085c.a aVar = this.transitionFactory;
        int iHashCode8 = (iHashCode7 + (aVar != null ? aVar.hashCode() : 0)) * 31;
        EnumC59712e enumC59712e = this.precision;
        int iHashCode9 = (iHashCode8 + (enumC59712e != null ? enumC59712e.hashCode() : 0)) * 31;
        Bitmap.Config config = this.bitmapConfig;
        int iHashCode10 = (iHashCode9 + (config != null ? config.hashCode() : 0)) * 31;
        Boolean bool = this.allowHardware;
        int iHashCode11 = (iHashCode10 + (bool != null ? bool.hashCode() : 0)) * 31;
        Boolean bool2 = this.allowRgb565;
        int iHashCode12 = (iHashCode11 + (bool2 != null ? bool2.hashCode() : 0)) * 31;
        EnumC57171b enumC57171b = this.memoryCachePolicy;
        int iHashCode13 = (iHashCode12 + (enumC57171b != null ? enumC57171b.hashCode() : 0)) * 31;
        EnumC57171b enumC57171b2 = this.diskCachePolicy;
        int iHashCode14 = (iHashCode13 + (enumC57171b2 != null ? enumC57171b2.hashCode() : 0)) * 31;
        EnumC57171b enumC57171b3 = this.networkCachePolicy;
        return iHashCode14 + (enumC57171b3 != null ? enumC57171b3.hashCode() : 0);
    }

    /* renamed from: i, reason: from getter */
    public final EnumC57171b getMemoryCachePolicy() {
        return this.memoryCachePolicy;
    }

    /* renamed from: j, reason: from getter */
    public final EnumC57171b getNetworkCachePolicy() {
        return this.networkCachePolicy;
    }

    /* renamed from: k, reason: from getter */
    public final EnumC59712e getPrecision() {
        return this.precision;
    }

    /* renamed from: l, reason: from getter */
    public final EnumC59715h getScale() {
        return this.scale;
    }

    /* renamed from: m, reason: from getter */
    public final InterfaceC59717j getSizeResolver() {
        return this.sizeResolver;
    }

    /* renamed from: n, reason: from getter */
    public final AbstractC84087k0 getTransformationDispatcher() {
        return this.transformationDispatcher;
    }

    /* renamed from: o, reason: from getter */
    public final InterfaceC68085c.a getTransitionFactory() {
        return this.transitionFactory;
    }
}
