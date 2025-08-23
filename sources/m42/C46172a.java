package m42;

import com.bex.graphqlmodels.egds.fragment.Icon;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import g42.InterfaceC28873a;
import java.util.List;
import ke.ClientSideAnalytics;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.C41062e;
import kotlin.collections.CollectionsKt;
import nu.InsurtechDialogTriggerAction;
import nu.InsurtechExperienceDialogTrigger;
import org.jetbrains.annotations.NotNull;
import p415lq.FlightsSwitchToggle;
import p415lq.PriceDropProtectionPresentation;
import p415lq.PriceMatchPromiseContentSection;
import p415lq.PriceMatchPromiseHeadingSection;
import p415lq.UIGraphicFragment;
import p649up.FlightsInfoSitePriceMatchPromiseQuery;
import uz2.AbstractC76863d;

/* compiled from: PriceDropProtectionResponseMapper.kt */
@Metadata(m122959d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0007\u0018\u00002\u0010\u0012\u0004\u0012\u00020\u0002\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u0001B\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u001b\u0010\u0007\u001a\u0004\u0018\u00010\u00032\b\u0010\u0006\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u0015\u0010\t\u001a\u0004\u0018\u00010\u0003*\u00020\u0002H\u0002¢\u0006\u0004\b\t\u0010\bJ%\u0010\u000e\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\r0\f0\u000b*\u00020\nH\u0002¢\u0006\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, m122960d2 = {"Lm42/a;", "Lg42/a;", "Lup/c$b;", "Lm42/c;", "<init>", "()V", "remote", "d", "(Lup/c$b;)Lm42/c;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Lke/l;", "", "Lkotlin/Pair;", "", "b", "(Lke/l;)Ljava/util/List;", "flights_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: m42.a */
/* loaded from: classes19.dex */
public final class C46172a implements InterfaceC28873a<FlightsInfoSitePriceMatchPromiseQuery.Data, PriceDropProtectionToggleCard> {
    /* renamed from: b */
    public final List<Pair<String, String>> m145610b(ClientSideAnalytics clientSideAnalytics) {
        return C41062e.m123518e(TuplesKt.m122991a(clientSideAnalytics.getReferrerId(), clientSideAnalytics.getLinkName()));
    }

    /* renamed from: c */
    public final PriceDropProtectionToggleCard m145611c(FlightsInfoSitePriceMatchPromiseQuery.Data data) {
        PriceDropProtectionPresentation.OnPriceMatchPromiseToggleableCard onPriceMatchPromiseToggleableCard;
        PriceDropProtectionPresentation.HeadingSection headingSection;
        PriceDropProtectionPresentation.OnPriceMatchPromiseToggleableCard onPriceMatchPromiseToggleableCard2;
        PriceDropProtectionPresentation.ContentSection contentSection;
        FlightsSwitchToggle flightsSwitchToggle;
        InsurtechExperienceDialogTrigger.ClientAction clientAction;
        InsurtechDialogTriggerAction insurtechDialogTriggerAction;
        InsurtechDialogTriggerAction.Analytics analytics;
        List<PriceDropProtectionPresentation.OnDisplayAnalytic> listM141901c;
        PriceDropProtectionPresentation.OnDisplayAnalytic onDisplayAnalytic;
        ClientSideAnalytics clientSideAnalytics;
        UIGraphicFragment uIGraphicFragment;
        UIGraphicFragment.OnIcon onIcon;
        FlightsInfoSitePriceMatchPromiseQuery.FlightsInformationPriceMatchPromise flightsInformationPriceMatchPromise = data.getFlightsDetail().getOnFlightsInformationResponse().getFlightsInformationPriceMatchPromise();
        FlightsInfoSitePriceMatchPromiseQuery.PlacementCard placementCard = flightsInformationPriceMatchPromise != null ? flightsInformationPriceMatchPromise.getPlacementCard() : null;
        if (placementCard == null || (onPriceMatchPromiseToggleableCard = placementCard.getPriceDropProtectionPresentation().getOnPriceMatchPromiseToggleableCard()) == null || (headingSection = onPriceMatchPromiseToggleableCard.getHeadingSection()) == null || (onPriceMatchPromiseToggleableCard2 = placementCard.getPriceDropProtectionPresentation().getOnPriceMatchPromiseToggleableCard()) == null || (contentSection = onPriceMatchPromiseToggleableCard2.getContentSection()) == null) {
            return null;
        }
        PriceMatchPromiseContentSection.InfoDialogTrigger infoDialogTrigger = contentSection.getPriceMatchPromiseContentSection().getInfoDialogTrigger();
        InsurtechExperienceDialogTrigger insurtechExperienceDialogTrigger = infoDialogTrigger != null ? infoDialogTrigger.getInsurtechExperienceDialogTrigger() : null;
        String strValueOf = String.valueOf(headingSection.getPriceMatchPromiseHeadingSection().getTitle());
        PriceMatchPromiseHeadingSection.Graphic graphic = headingSection.getPriceMatchPromiseHeadingSection().getGraphic();
        Icon icon = (graphic == null || (uIGraphicFragment = graphic.getUIGraphicFragment()) == null || (onIcon = uIGraphicFragment.getOnIcon()) == null) ? null : onIcon.getIcon();
        String description = contentSection.getPriceMatchPromiseContentSection().getDescription();
        String strValueOf2 = String.valueOf(contentSection.getPriceMatchPromiseContentSection().getPrice());
        String primary = insurtechExperienceDialogTrigger != null ? insurtechExperienceDialogTrigger.getPrimary() : null;
        String str = primary == null ? "" : primary;
        String accessibility = insurtechExperienceDialogTrigger != null ? insurtechExperienceDialogTrigger.getAccessibility() : null;
        String str2 = accessibility == null ? "" : accessibility;
        PriceDropProtectionPresentation.OnPriceMatchPromiseToggleableCard onPriceMatchPromiseToggleableCard3 = placementCard.getPriceDropProtectionPresentation().getOnPriceMatchPromiseToggleableCard();
        List<Pair<String, String>> listM145610b = (onPriceMatchPromiseToggleableCard3 == null || (listM141901c = onPriceMatchPromiseToggleableCard3.m141901c()) == null || (onDisplayAnalytic = (PriceDropProtectionPresentation.OnDisplayAnalytic) CollectionsKt.firstOrNull(listM141901c)) == null || (clientSideAnalytics = onDisplayAnalytic.getClientSideAnalytics()) == null) ? null : m145610b(clientSideAnalytics);
        ClientSideAnalytics clientSideAnalytics2 = (insurtechExperienceDialogTrigger == null || (clientAction = insurtechExperienceDialogTrigger.getClientAction()) == null || (insurtechDialogTriggerAction = clientAction.getInsurtechDialogTriggerAction()) == null || (analytics = insurtechDialogTriggerAction.getAnalytics()) == null) ? null : analytics.getClientSideAnalytics();
        String insurtechDialogId = insurtechExperienceDialogTrigger != null ? insurtechExperienceDialogTrigger.getInsurtechDialogId() : null;
        PriceMatchPromiseContentSection.AttachSwitchToggle attachSwitchToggle = contentSection.getPriceMatchPromiseContentSection().getAttachSwitchToggle();
        if (attachSwitchToggle == null || (flightsSwitchToggle = attachSwitchToggle.getFlightsSwitchToggle()) == null) {
            flightsSwitchToggle = contentSection.getPriceMatchPromiseContentSection().getSwitchToggle().getFlightsSwitchToggle();
        }
        return new PriceDropProtectionToggleCard(strValueOf, icon, description, strValueOf2, str, str2, flightsSwitchToggle, listM145610b, clientSideAnalytics2, insurtechDialogId);
    }

    @Override // g42.InterfaceC28873a
    /* renamed from: d, reason: merged with bridge method [inline-methods] */
    public PriceDropProtectionToggleCard mo62401a(FlightsInfoSitePriceMatchPromiseQuery.Data remote) {
        if (remote != null) {
            return m145611c(remote);
        }
        return null;
    }

    @NotNull
    /* renamed from: e */
    public AbstractC76863d<PriceDropProtectionToggleCard> m145613e(@NotNull AbstractC76863d<FlightsInfoSitePriceMatchPromiseQuery.Data> abstractC76863d) {
        return InterfaceC28873a.a.m85999a(this, abstractC76863d);
    }
}
