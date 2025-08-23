package wv2;

import c60.TripsUIThirdPartyConsentSheet;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import ke.Image;
import kotlin.Metadata;
import kotlin.collections.C41064g;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import md0.EnumC46996bm;
import org.jetbrains.annotations.NotNull;
import t50.TripsUISheetToolbar;

/* compiled from: TripsUIThirdPartyConsentSheetData.kt */
@Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u0011\u0010\u0002\u001a\u00020\u0001*\u00020\u0000¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, m122960d2 = {"Lc60/a;", "Lwv2/s;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lc60/a;)Lwv2/s;", "trips_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: wv2.t */
/* loaded from: classes2.dex */
public final class C80987t {
    @NotNull
    /* renamed from: a */
    public static final TripsUIThirdPartyConsentSheetData m256201a(@NotNull TripsUIThirdPartyConsentSheet tripsUIThirdPartyConsentSheet) {
        Intrinsics.checkNotNullParameter(tripsUIThirdPartyConsentSheet, "<this>");
        TripsUISheetToolbar tripsUISheetToolbar = tripsUIThirdPartyConsentSheet.getToolbar().getTripsUISheetToolbar();
        Image image = new Image(EnumC46996bm.f188595g, tripsUIThirdPartyConsentSheet.getImage().getDescription(), tripsUIThirdPartyConsentSheet.getImage().getUrl(), null);
        String primary = tripsUIThirdPartyConsentSheet.getPrimary();
        List<TripsUIThirdPartyConsentSheet.RedirectInstruction> listM31563g = tripsUIThirdPartyConsentSheet.m31563g();
        ArrayList arrayList = new ArrayList(C41064g.m123540y(listM31563g, 10));
        Iterator<T> it = listM31563g.iterator();
        while (it.hasNext()) {
            arrayList.add(((TripsUIThirdPartyConsentSheet.RedirectInstruction) it.next()).getEgdsPlainText());
        }
        return new TripsUIThirdPartyConsentSheetData(tripsUISheetToolbar, image, primary, arrayList, tripsUIThirdPartyConsentSheet.getFooter().getEgdsPlainText(), tripsUIThirdPartyConsentSheet.getConsentButton().getTripsUILinkActionButton(), tripsUIThirdPartyConsentSheet.getAnalytics().getTripsUIClickstreamAnalytics());
    }
}
