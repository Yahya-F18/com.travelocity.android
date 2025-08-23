package cn2;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import qb1.Event;
import qb1.Experience;
import qb1.SeeAllPhotosSelected;
import tb1.SeeMorePhotosSelected;
import tz2.InterfaceC74590v;
import ul2.C75957a;

/* compiled from: GuestImagesTracking.kt */
@Metadata(m122959d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0007\u001a)\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0001\u001a\u00020\u00002\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0000¢\u0006\u0004\b\u0007\u0010\b\u001a!\u0010\t\u001a\u00020\u00062\u0006\u0010\u0001\u001a\u00020\u00002\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0000¢\u0006\u0004\b\t\u0010\n\u001a!\u0010\u000b\u001a\u00020\u00062\u0006\u0010\u0001\u001a\u00020\u00002\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0000¢\u0006\u0004\b\u000b\u0010\n\u001a!\u0010\f\u001a\u00020\u00062\u0006\u0010\u0001\u001a\u00020\u00002\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0000¢\u0006\u0004\b\f\u0010\n¨\u0006\r"}, m122960d2 = {"Ltz2/v;", "tracking", "", "analyticsPayload", "", "galleryPosition", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ltz2/v;Ljava/lang/String;I)V", "b", "(Ltz2/v;Ljava/lang/String;)V", "d", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "product_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: cn2.r */
/* loaded from: classes2.dex */
public final class C8418r {
    /* renamed from: a */
    public static final void m34344a(@NotNull InterfaceC74590v tracking, String str, int i14) {
        Intrinsics.checkNotNullParameter(tracking, "tracking");
        C75957a.m237970a(tracking, str, i14, "Product Details Page", "guest_photos_image");
    }

    /* renamed from: b */
    public static final void m34345b(@NotNull InterfaceC74590v tracking, String str) {
        Intrinsics.checkNotNullParameter(tracking, "tracking");
        C75957a.m237976g(tracking, "Product Details Page", str);
    }

    /* renamed from: c */
    public static final void m34346c(@NotNull InterfaceC74590v tracking, String str) {
        Intrinsics.checkNotNullParameter(tracking, "tracking");
        tracking.track(SeeAllPhotosSelected.INSTANCE.m193759a(new Event(null, null, null, null, 15, null), new Experience("Product Details Page")).m193758a(), str);
    }

    /* renamed from: d */
    public static final void m34347d(@NotNull InterfaceC74590v tracking, String str) {
        Intrinsics.checkNotNullParameter(tracking, "tracking");
        tracking.track(SeeMorePhotosSelected.INSTANCE.m224859a(new tb1.Event(null, null, null, null, 15, null), new tb1.Experience("Product Details Page")).m224858a(), str);
    }
}
