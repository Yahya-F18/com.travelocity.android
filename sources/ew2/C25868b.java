package ew2;

import au3.C5427b;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.google.gson.C19427e;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import ma.AbstractC46506w0;
import md0.TripItemsToCompareInput;
import okhttp3.HttpUrl;
import org.jetbrains.annotations.NotNull;
import t50.TripsUISheetToolbar;
import tz2.InterfaceC74589u;
import ub0.TripsUICompareItemsPrimer;
import ub0.TripsUICompareItemsSheet;
import zz2.C89027h;

/* compiled from: TripsCompareDeepLinkCreator.kt */
@Metadata(m122959d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a)\u0010\u0006\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0000¢\u0006\u0004\b\u0006\u0010\u0007\"\u0018\u0010\f\u001a\u00020\t*\u00020\b8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\n\u0010\u000b\"\u0018\u0010\u0011\u001a\u00020\u000e*\u00020\r8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u0012"}, m122960d2 = {"Lub0/c0;", "sheet", "", "baseUrl", "Ltz2/u;", "telemetryProvider", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lub0/c0;Ljava/lang/String;Ltz2/u;)Ljava/lang/String;", "Lt50/g4;", "Lew2/a;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Lt50/g4;)Lew2/a;", "toParam", "Lub0/a0;", "Lmd0/kr3;", "b", "(Lub0/a0;)Lmd0/kr3;", "toInput", "trips_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: ew2.b */
/* loaded from: classes2.dex */
public final class C25868b {
    /* renamed from: a */
    public static final String m76672a(@NotNull TripsUICompareItemsSheet sheet, @NotNull String baseUrl, @NotNull InterfaceC74589u telemetryProvider) {
        Intrinsics.checkNotNullParameter(sheet, "sheet");
        Intrinsics.checkNotNullParameter(baseUrl, "baseUrl");
        Intrinsics.checkNotNullParameter(telemetryProvider, "telemetryProvider");
        try {
            HttpUrl httpUrl = HttpUrl.INSTANCE.parse(baseUrl);
            HttpUrl.Builder builderNewBuilder = httpUrl != null ? httpUrl.newBuilder() : null;
            if (builderNewBuilder != null) {
                C19427e c19427e = new C19427e();
                builderNewBuilder.addEncodedPathSegment("compare-properties");
                builderNewBuilder.addQueryParameter("tripId", m76673b(sheet.getPrimer().getTripsUICompareItemsPrimer()).getTripId());
                builderNewBuilder.addQueryParameter("tripItemIds", CollectionsKt.m123302E0(sheet.getPrimer().getTripsUICompareItemsPrimer().m236409a(), ",", null, null, 0, null, null, 62, null));
                builderNewBuilder.addQueryParameter("toolbar", c19427e.m53917x(m76674c(sheet.getToolbar().getTripsUISheetToolbar())));
                return builderNewBuilder.build().getUrl();
            }
        } catch (Exception e14) {
            C89027h.m279699f(telemetryProvider, "TripsCompareTable", C5427b.m25158c(e14), null, 4, null);
        }
        return null;
    }

    /* renamed from: b */
    public static final TripItemsToCompareInput m76673b(TripsUICompareItemsPrimer tripsUICompareItemsPrimer) {
        return new TripItemsToCompareInput(tripsUICompareItemsPrimer.getTripId(), AbstractC46506w0.INSTANCE.m146518b(tripsUICompareItemsPrimer.m236409a()));
    }

    /* renamed from: c */
    public static final SheetToolbar m76674c(TripsUISheetToolbar tripsUISheetToolbar) {
        return new SheetToolbar(tripsUISheetToolbar.getTitle(), tripsUISheetToolbar.getCloseAccessibility(), tripsUISheetToolbar.getCloseAnalytics().getClientSideAnalytics());
    }
}
