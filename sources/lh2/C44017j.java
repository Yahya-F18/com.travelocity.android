package lh2;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import tz2.InterfaceC74590v;
import va1.ReviewsSearchInitiated;
import wa1.Event;
import wa1.Experience;
import wa1.ReviewsSearchSubmitted;
import za1.ReviewsViewed;

/* compiled from: TrackReviewSearch.kt */
@Metadata(m122959d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\u001a\u001b\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\b\u0010\u0002\u001a\u0004\u0018\u00010\u0001¢\u0006\u0004\b\u0004\u0010\u0005\u001a\u001b\u0010\u0006\u001a\u00020\u0003*\u00020\u00002\b\u0010\u0002\u001a\u0004\u0018\u00010\u0001¢\u0006\u0004\b\u0006\u0010\u0005\u001a\u001b\u0010\u0007\u001a\u00020\u0003*\u00020\u00002\b\u0010\u0002\u001a\u0004\u0018\u00010\u0001¢\u0006\u0004\b\u0007\u0010\u0005¨\u0006\b"}, m122960d2 = {"Ltz2/v;", "", "payload", "", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Ltz2/v;Ljava/lang/String;)V", "b", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "lodging_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: lh2.j */
/* loaded from: classes19.dex */
public final class C44017j {
    /* renamed from: a */
    public static final void m138412a(@NotNull InterfaceC74590v interfaceC74590v, String str) {
        Intrinsics.checkNotNullParameter(interfaceC74590v, "<this>");
        if (str == null) {
            return;
        }
        interfaceC74590v.track(ReviewsSearchSubmitted.INSTANCE.m248122a(new Event(null, null, null, 7, null), new Experience("Product Details")).m248121a(), str);
    }

    /* renamed from: b */
    public static final void m138413b(@NotNull InterfaceC74590v interfaceC74590v, String str) {
        Intrinsics.checkNotNullParameter(interfaceC74590v, "<this>");
        if (str == null) {
            return;
        }
        interfaceC74590v.track(ReviewsViewed.INSTANCE.m272977a(new za1.Event(null, null, null, 7, null), new za1.Experience("Product Details")).m272976a(), str);
    }

    /* renamed from: c */
    public static final void m138414c(@NotNull InterfaceC74590v interfaceC74590v, String str) {
        Intrinsics.checkNotNullParameter(interfaceC74590v, "<this>");
        if (str == null) {
            return;
        }
        interfaceC74590v.track(ReviewsSearchInitiated.INSTANCE.m243238a(new va1.Event(null, null, null, 7, null), new va1.Experience("Product Details")).m243237a(), str);
    }
}
