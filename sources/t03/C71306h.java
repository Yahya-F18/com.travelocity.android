package t03;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import o03.ClickstreamAnalyticsData;
import org.jetbrains.annotations.NotNull;

/* compiled from: ULEvent.kt */
@Metadata(m122959d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0016\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\u0006\u0010\b¨\u0006\t"}, m122960d2 = {"Lt03/h;", "Lt03/k;", "Lo03/p;", "clickStreamAnalytics", "<init>", "(Lo03/p;)V", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lo03/p;", "()Lo03/p;", "networking_release"}, m122961k = 1, m122962mv = {1, 9, 0}, m122964xi = 48)
/* renamed from: t03.h */
/* loaded from: classes3.dex */
public class C71306h implements InterfaceC71309k {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final ClickstreamAnalyticsData clickStreamAnalytics;

    public C71306h(@NotNull ClickstreamAnalyticsData clickStreamAnalytics) {
        Intrinsics.checkNotNullParameter(clickStreamAnalytics, "clickStreamAnalytics");
        this.clickStreamAnalytics = clickStreamAnalytics;
    }

    @NotNull
    /* renamed from: a, reason: from getter */
    public final ClickstreamAnalyticsData getClickStreamAnalytics() {
        return this.clickStreamAnalytics;
    }
}
