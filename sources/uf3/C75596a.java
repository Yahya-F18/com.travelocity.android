package uf3;

import com.expedia.analytics.tracking.data.UISPrimeData;
import com.expedia.cars.utils.CarConstants;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import tz2.InterfaceC74590v;
import vf3.AbstractC77759a;
import vf3.C77760b;

/* compiled from: ExperiencesChangeYourFlightModule.kt */
@Metadata(m122959d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001f\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0007¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, m122960d2 = {"Luf3/a;", "", "<init>", "()V", "Ltz2/v;", "bexTracking", "Lcom/expedia/analytics/tracking/data/UISPrimeData$PageIdentity;", CarConstants.KEY_PAGE_IDENTITY, "Lvf3/a;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ltz2/v;Lcom/expedia/analytics/tracking/data/UISPrimeData$PageIdentity;)Lvf3/a;", "change-your-flight_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: uf3.a */
/* loaded from: classes6.dex */
public final class C75596a {

    /* renamed from: a */
    @NotNull
    public static final C75596a f306258a = new C75596a();

    @NotNull
    /* renamed from: a */
    public final AbstractC77759a m236877a(@NotNull InterfaceC74590v bexTracking, @NotNull UISPrimeData.PageIdentity pageIdentity) {
        Intrinsics.checkNotNullParameter(bexTracking, "bexTracking");
        Intrinsics.checkNotNullParameter(pageIdentity, "pageIdentity");
        return new C77760b(bexTracking, pageIdentity);
    }
}
