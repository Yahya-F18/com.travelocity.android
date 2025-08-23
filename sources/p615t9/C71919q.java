package p615t9;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;
import p283h9.EnumC31559j;

/* compiled from: ImageLoaderOptions.kt */
@Metadata(m122959d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000f\b\u0000\u0018\u00002\u00020\u0001B9\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006\u0012\b\b\u0002\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\f\u0010\u000eR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u000f\u0010\r\u001a\u0004\b\u0010\u0010\u000eR\u0017\u0010\u0005\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\r\u001a\u0004\b\u0012\u0010\u000eR\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0013\u001a\u0004\b\u0011\u0010\u0014R\u0017\u0010\t\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0015\u001a\u0004\b\u000f\u0010\u0016¨\u0006\u0017"}, m122960d2 = {"Lt9/q;", "", "", "addLastModifiedToFileCacheKey", "networkObserverEnabled", "respectCacheHeaders", "", "bitmapFactoryMaxParallelism", "Lh9/j;", "bitmapFactoryExifOrientationPolicy", "<init>", "(ZZZILh9/j;)V", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Z", "()Z", "b", "d", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "e", "I", "()I", "Lh9/j;", "()Lh9/j;", "coil-base_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
/* renamed from: t9.q */
/* loaded from: classes12.dex */
public final class C71919q {

    /* renamed from: a, reason: from kotlin metadata */
    public final boolean addLastModifiedToFileCacheKey;

    /* renamed from: b, reason: from kotlin metadata */
    public final boolean networkObserverEnabled;

    /* renamed from: c, reason: from kotlin metadata */
    public final boolean respectCacheHeaders;

    /* renamed from: d, reason: from kotlin metadata */
    public final int bitmapFactoryMaxParallelism;

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public final EnumC31559j bitmapFactoryExifOrientationPolicy;

    public C71919q(boolean z14, boolean z15, boolean z16, int i14, @NotNull EnumC31559j enumC31559j) {
        this.addLastModifiedToFileCacheKey = z14;
        this.networkObserverEnabled = z15;
        this.respectCacheHeaders = z16;
        this.bitmapFactoryMaxParallelism = i14;
        this.bitmapFactoryExifOrientationPolicy = enumC31559j;
    }

    /* renamed from: a, reason: from getter */
    public final boolean getAddLastModifiedToFileCacheKey() {
        return this.addLastModifiedToFileCacheKey;
    }

    @NotNull
    /* renamed from: b, reason: from getter */
    public final EnumC31559j getBitmapFactoryExifOrientationPolicy() {
        return this.bitmapFactoryExifOrientationPolicy;
    }

    /* renamed from: c, reason: from getter */
    public final int getBitmapFactoryMaxParallelism() {
        return this.bitmapFactoryMaxParallelism;
    }

    /* renamed from: d, reason: from getter */
    public final boolean getNetworkObserverEnabled() {
        return this.networkObserverEnabled;
    }

    /* renamed from: e, reason: from getter */
    public final boolean getRespectCacheHeaders() {
        return this.respectCacheHeaders;
    }

    public /* synthetic */ C71919q(boolean z14, boolean z15, boolean z16, int i14, EnumC31559j enumC31559j, int i15, DefaultConstructorMarker defaultConstructorMarker) {
        this((i15 & 1) != 0 ? true : z14, (i15 & 2) != 0 ? true : z15, (i15 & 4) != 0 ? true : z16, (i15 & 8) != 0 ? 4 : i14, (i15 & 16) != 0 ? EnumC31559j.RESPECT_PERFORMANCE : enumC31559j);
    }
}
