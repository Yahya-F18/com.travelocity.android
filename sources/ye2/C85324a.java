package ye2;

import cd2.CardLinkData;
import cd2.LodgingCardData;
import com.expedia.cars.utils.CarConstants;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expedia.profile.utils.RewardsTrackingProviderFactoryKt;
import java.util.LinkedHashMap;
import js2.C37957e;
import ke.UisPrimeClientSideAnalytics;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import md0.vr0;
import org.jetbrains.annotations.NotNull;
import qr2.AbstractC62980f;
import qr2.EnumC62975a;
import tz2.InterfaceC74590v;
import ud2.C75484a;

/* compiled from: TravelAdAnalytics.kt */
@Metadata(m122959d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\u001a-\u0010\t\u001a\u00020\b2\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, m122960d2 = {"Ltz2/v;", "tracking", "Lcd2/k;", "card", "", "cardIndex", "Lqr2/a;", "actionLocation", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ltz2/v;Lcd2/k;ILqr2/a;)V", "lodging_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: ye2.a */
/* loaded from: classes19.dex */
public final class C85324a {
    /* renamed from: a */
    public static final void m268121a(@NotNull InterfaceC74590v tracking, @NotNull LodgingCardData card, int i14, @NotNull EnumC62975a actionLocation) {
        Intrinsics.checkNotNullParameter(tracking, "tracking");
        Intrinsics.checkNotNullParameter(card, "card");
        Intrinsics.checkNotNullParameter(actionLocation, "actionLocation");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        C75484a c75484a = C75484a.f305671a;
        linkedHashMap.put("allHotelProducts", C37957e.m113776f(c75484a.m236660a(card, i14)));
        linkedHashMap.put(CarConstants.KEY_PAGE_IDENTITY, C37957e.m113776f(c75484a.m236661b()));
        UisPrimeClientSideAnalytics.UisPrimeMessage uisPrimeMessageM236665g = c75484a.m236665g(card);
        String messageContent = uisPrimeMessageM236665g != null ? uisPrimeMessageM236665g.getMessageContent() : null;
        if (messageContent != null) {
            linkedHashMap.put("searchMetaGlobal", messageContent);
        }
        linkedHashMap.put(RewardsTrackingProviderFactoryKt.EVENTS, "analytics.login_banner_tracking");
        AbstractC62980f.Video video = new AbstractC62980f.Video(null, actionLocation, 1, null);
        linkedHashMap.put(video.m196016a(), C37957e.m113776f(video));
        CardLinkData cardLink = card.getCardLink();
        UisPrimeClientSideAnalytics intersectionAnalytics = cardLink != null ? cardLink.getIntersectionAnalytics() : null;
        String linkName = intersectionAnalytics != null ? intersectionAnalytics.getLinkName() : null;
        String referrerId = intersectionAnalytics != null ? intersectionAnalytics.getReferrerId() : null;
        if (referrerId == null) {
            referrerId = "";
        }
        tracking.trackEvent(referrerId, linkName, vr0.f205000g.getRawValue(), linkedHashMap);
    }
}
