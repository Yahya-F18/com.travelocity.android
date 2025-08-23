package gn2;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import hq0.AdditionalReviewsSelected;
import hq0.Event;
import hq0.Experience;
import ja1.ReportSubmitted;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import ra1.ReviewPresented;
import tz2.InterfaceC74590v;
import va1.ReviewsSearchInitiated;
import wa1.ReviewsSearchSubmitted;
import za1.ReviewsViewed;

/* compiled from: ProductReviewsTracking.kt */
@Metadata(m122959d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\t\u001a\u001d\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\b\u0010\u0002\u001a\u0004\u0018\u00010\u0001H\u0000¢\u0006\u0004\b\u0004\u0010\u0005\u001a\u001d\u0010\u0006\u001a\u00020\u0003*\u00020\u00002\b\u0010\u0002\u001a\u0004\u0018\u00010\u0001H\u0000¢\u0006\u0004\b\u0006\u0010\u0005\u001a\u001d\u0010\u0007\u001a\u00020\u0003*\u00020\u00002\b\u0010\u0002\u001a\u0004\u0018\u00010\u0001H\u0000¢\u0006\u0004\b\u0007\u0010\u0005\u001a\u001d\u0010\b\u001a\u00020\u0003*\u00020\u00002\b\u0010\u0002\u001a\u0004\u0018\u00010\u0001H\u0000¢\u0006\u0004\b\b\u0010\u0005\u001a\u001d\u0010\t\u001a\u00020\u0003*\u00020\u00002\b\u0010\u0002\u001a\u0004\u0018\u00010\u0001H\u0000¢\u0006\u0004\b\t\u0010\u0005\u001a!\u0010\u000b\u001a\u00020\u00032\u0006\u0010\n\u001a\u00020\u00002\b\u0010\u0002\u001a\u0004\u0018\u00010\u0001H\u0000¢\u0006\u0004\b\u000b\u0010\u0005¨\u0006\f"}, m122960d2 = {"Ltz2/v;", "", "payload", "", PhoneLaunchActivity.TAG, "(Ltz2/v;Ljava/lang/String;)V", "e", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "d", "b", "tracking", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "product_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: gn2.b */
/* loaded from: classes2.dex */
public final class C30410b {
    /* renamed from: a */
    public static final void m90841a(@NotNull InterfaceC74590v tracking, String str) {
        Intrinsics.checkNotNullParameter(tracking, "tracking");
        tracking.track(AdditionalReviewsSelected.INSTANCE.m96926a(new Event(null, null, null, null, 15, null), new Experience("Product Details")).m96925a(), str);
    }

    /* renamed from: b */
    public static final void m90842b(@NotNull InterfaceC74590v interfaceC74590v, String str) {
        Intrinsics.checkNotNullParameter(interfaceC74590v, "<this>");
        if (str == null) {
            return;
        }
        interfaceC74590v.track(ReportSubmitted.INSTANCE.m108730a(new ja1.Event(null, null, null, null, 15, null), new ja1.Experience("Product Details")).m108729a(), str);
    }

    /* renamed from: c */
    public static final void m90843c(@NotNull InterfaceC74590v interfaceC74590v, String str) {
        Intrinsics.checkNotNullParameter(interfaceC74590v, "<this>");
        interfaceC74590v.track(ReviewPresented.INSTANCE.m198787a(new ra1.Event(null, null, null, "reviews_overlay", null, 23, null), new ra1.Experience("Product Details")).m198786a(), str);
    }

    /* renamed from: d */
    public static final void m90844d(@NotNull InterfaceC74590v interfaceC74590v, String str) {
        Intrinsics.checkNotNullParameter(interfaceC74590v, "<this>");
        if (str == null) {
            return;
        }
        interfaceC74590v.track(ReviewsSearchSubmitted.INSTANCE.m248122a(new wa1.Event(null, null, null, 7, null), new wa1.Experience("Product Details")).m248121a(), str);
    }

    /* renamed from: e */
    public static final void m90845e(@NotNull InterfaceC74590v interfaceC74590v, String str) {
        Intrinsics.checkNotNullParameter(interfaceC74590v, "<this>");
        if (str == null) {
            return;
        }
        interfaceC74590v.track(ReviewsViewed.INSTANCE.m272977a(new za1.Event(null, null, null, 7, null), new za1.Experience("Product Details")).m272976a(), str);
    }

    /* renamed from: f */
    public static final void m90846f(@NotNull InterfaceC74590v interfaceC74590v, String str) {
        Intrinsics.checkNotNullParameter(interfaceC74590v, "<this>");
        if (str == null) {
            return;
        }
        interfaceC74590v.track(ReviewsSearchInitiated.INSTANCE.m243238a(new va1.Event(null, null, null, 7, null), new va1.Experience("Product Details")).m243237a(), str);
    }
}
