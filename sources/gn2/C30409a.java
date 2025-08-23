package gn2;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import ta1.ReviewsFilterOpened;
import tz2.InterfaceC74590v;
import ua1.ReviewsFilterSelected;
import xa1.ReviewsSortOpened;
import ya1.Event;
import ya1.Experience;
import ya1.ReviewsSortSelected;

/* compiled from: ProductReviewsSortAndFilterTracking.kt */
@Metadata(m122959d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0006\u001a\u001d\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\b\u0010\u0002\u001a\u0004\u0018\u00010\u0001H\u0000¢\u0006\u0004\b\u0004\u0010\u0005\u001a\u001d\u0010\u0006\u001a\u00020\u0003*\u00020\u00002\b\u0010\u0002\u001a\u0004\u0018\u00010\u0001H\u0000¢\u0006\u0004\b\u0006\u0010\u0005\u001a\u001d\u0010\u0007\u001a\u00020\u0003*\u00020\u00002\b\u0010\u0002\u001a\u0004\u0018\u00010\u0001H\u0000¢\u0006\u0004\b\u0007\u0010\u0005\u001a\u001d\u0010\b\u001a\u00020\u0003*\u00020\u00002\b\u0010\u0002\u001a\u0004\u0018\u00010\u0001H\u0000¢\u0006\u0004\b\b\u0010\u0005¨\u0006\t"}, m122960d2 = {"Ltz2/v;", "", "payload", "", "d", "(Ltz2/v;Ljava/lang/String;)V", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "b", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "product_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: gn2.a */
/* loaded from: classes2.dex */
public final class C30409a {
    /* renamed from: a */
    public static final void m90837a(@NotNull InterfaceC74590v interfaceC74590v, String str) {
        Intrinsics.checkNotNullParameter(interfaceC74590v, "<this>");
        interfaceC74590v.track(new ReviewsSortSelected(new Event(null, null, null, null, 15, null), new Experience("Product Details")), str);
    }

    /* renamed from: b */
    public static final void m90838b(@NotNull InterfaceC74590v interfaceC74590v, String str) {
        Intrinsics.checkNotNullParameter(interfaceC74590v, "<this>");
        interfaceC74590v.track(new ReviewsFilterOpened(new ta1.Event(null, null, null, null, 15, null), new ta1.Experience("Product Details")), str);
    }

    /* renamed from: c */
    public static final void m90839c(@NotNull InterfaceC74590v interfaceC74590v, String str) {
        Intrinsics.checkNotNullParameter(interfaceC74590v, "<this>");
        interfaceC74590v.track(new ReviewsFilterSelected(new ua1.Event(null, null, null, null, 15, null), new ua1.Experience("Product Details")), str);
    }

    /* renamed from: d */
    public static final void m90840d(@NotNull InterfaceC74590v interfaceC74590v, String str) {
        Intrinsics.checkNotNullParameter(interfaceC74590v, "<this>");
        interfaceC74590v.track(new ReviewsSortOpened(new xa1.Event(null, null, null, null, 15, null), new xa1.Experience("Product Details")), str);
    }
}
