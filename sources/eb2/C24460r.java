package eb2;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import eb2.AbstractC24458p;
import kb2.C39076i1;
import kb2.TripItem;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import s30.TripCreationMetadata;
import s30.TripsAction;
import s30.TripsFormAction;
import s30.TripsLinkAction;
import s30.TripsNavigateToViewAction;
import s30.TripsOpenCreateNewTripDrawerForItemAction;
import s30.TripsOpenRequestSystemNotificationDialogAction;
import s30.TripsOpenSaveToTripDrawerAction;
import s30.TripsSaveItemToTripAction;
import s30.TripsShareTripAction;
import s30.TripsUnsaveItemFromTripAction;
import za2.AbstractC86996p;
import za2.C86982b;
import za2.C86997q;
import za2.ClientSideAnalytics;
import za2.UisPrimeClientSideAnalytics;

/* compiled from: TripsActionFactory.kt */
@Metadata(m122959d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÁ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\bJ!\u0010\u000e\u001a\u0004\u0018\u00010\r2\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u001f\u0010\u0013\u001a\u00020\u00122\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0011\u001a\u00020\u0010H\u0002¢\u0006\u0004\b\u0013\u0010\u0014J\u0017\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0005\u001a\u00020\u0015H\u0002¢\u0006\u0004\b\u0017\u0010\u0018J\u0017\u0010\u001a\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0019H\u0002¢\u0006\u0004\b\u001a\u0010\u001b¨\u0006\u001c"}, m122960d2 = {"Leb2/r;", "", "<init>", "()V", "Ls30/d2;", "action", "Leb2/p;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ls30/d2;)Leb2/p;", "Ls30/td;", "linkAction", "Lza2/r;", "analytics", "Leb2/p$b;", "d", "(Ls30/td;Lza2/r;)Leb2/p$b;", "Ls30/uh;", "openSaveToTripDrawerAction", "Leb2/i;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Lza2/r;Ls30/uh;)Leb2/i;", "Ls30/rh;", "Leb2/p$d;", "b", "(Ls30/rh;)Leb2/p$d;", "Ls30/am;", "e", "(Ls30/am;)Leb2/p;", "trips_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: eb2.r */
/* loaded from: classes19.dex */
public final class C24460r {

    /* renamed from: a */
    @NotNull
    public static final C24460r f87075a = new C24460r();

    /* renamed from: a */
    public AbstractC24458p m72254a(TripsAction action) {
        TripCreationMetadata tripCreationMetadata;
        TripCreationMetadata.SaveItemInput saveItemInput;
        if (action == null) {
            return null;
        }
        UisPrimeClientSideAnalytics uisPrimeClientSideAnalyticsM272980a = C86982b.m272980a(action.getTripsActionFields().getAnalytics().getUisPrimeClientSideAnalytics());
        TripsSaveItemToTripAction tripsSaveItemToTripAction = action.getTripsSaveItemToTripAction();
        TripsOpenCreateNewTripDrawerForItemAction tripsOpenCreateNewTripDrawerForItemAction = action.getTripsOpenCreateNewTripDrawerForItemAction();
        boolean zM123810e = Intrinsics.m123810e(action.get__typename(), "TripsDismissDrawerAction");
        TripsFormAction tripsFormAction = action.getTripsFormAction();
        TripsUnsaveItemFromTripAction tripsUnsaveItemFromTripAction = action.getTripsUnsaveItemFromTripAction();
        TripsNavigateToViewAction tripsNavigateToViewAction = action.getTripsNavigateToViewAction();
        TripsLinkAction tripsLinkAction = action.getTripsLinkAction();
        TripsOpenSaveToTripDrawerAction tripsOpenSaveToTripDrawerAction = action.getTripsOpenSaveToTripDrawerAction();
        TripsOpenRequestSystemNotificationDialogAction tripsOpenRequestSystemNotificationDialogAction = action.getTripsOpenRequestSystemNotificationDialogAction();
        TripsShareTripAction tripsShareTripAction = action.getTripsShareTripAction();
        if (tripsSaveItemToTripAction != null) {
            ClientSideAnalytics clientSideAnalyticsM272982c = C86982b.m272982c(uisPrimeClientSideAnalyticsM272980a);
            TripsSaveItemToTripAction.SaveItemInput saveItemInput2 = tripsSaveItemToTripAction.getSaveItemInput();
            TripsPlan tripsPlanM72230b = saveItemInput2 != null ? C24453m.m72230b(saveItemInput2) : null;
            String tripId = tripsSaveItemToTripAction.getTripId();
            TripsSaveItemToTripAction.Accessibility accessibility = tripsSaveItemToTripAction.getAccessibility();
            return new SaveItemToTripAction(clientSideAnalyticsM272982c, accessibility != null ? accessibility.getLabel() : null, tripsPlanM72230b, tripId);
        }
        if (tripsOpenCreateNewTripDrawerForItemAction != null) {
            TripsOpenCreateNewTripDrawerForItemAction.CreateTripMetadata createTripMetadata = tripsOpenCreateNewTripDrawerForItemAction.getCreateTripMetadata();
            if (createTripMetadata == null || (tripCreationMetadata = createTripMetadata.getTripCreationMetadata()) == null || (saveItemInput = tripCreationMetadata.getSaveItemInput()) == null) {
                return null;
            }
            return new OpenCreateNewTripDrawerForItemAction(C86982b.m272982c(uisPrimeClientSideAnalyticsM272980a), new TripCreationMetadata(C24439f.m72183b(saveItemInput)));
        }
        if (zM123810e) {
            return new AbstractC24458p.DismissDrawerAction(C86982b.m272982c(uisPrimeClientSideAnalyticsM272980a));
        }
        if (tripsFormAction != null) {
            return C24438e0.f86948a.m72181a(tripsFormAction);
        }
        if (tripsUnsaveItemFromTripAction != null) {
            ClientSideAnalytics clientSideAnalyticsM272982c2 = C86982b.m272982c(uisPrimeClientSideAnalyticsM272980a);
            TripItem tripItemM72277g = C24463u.m72277g(tripsUnsaveItemFromTripAction.getTripItem());
            EnumC24457o enumC24457oM72273c = C24463u.m72273c(tripsUnsaveItemFromTripAction.getTripEntity());
            TripsUnsaveItemFromTripAction.Accessibility accessibility2 = tripsUnsaveItemFromTripAction.getAccessibility();
            return new AbstractC24458p.UnsaveItemFromTripAction(clientSideAnalyticsM272982c2, accessibility2 != null ? accessibility2.getLabel() : null, tripItemM72277g, enumC24457oM72273c);
        }
        if (tripsNavigateToViewAction != null) {
            ClientSideAnalytics clientSideAnalyticsM272982c3 = C86982b.m272982c(uisPrimeClientSideAnalyticsM272980a);
            TripsNavigateToViewAction.EssentialInfoItem essentialInfoItem = tripsNavigateToViewAction.getEssentialInfoItem();
            EssentialInfoItemData essentialInfoItemDataM72271a = essentialInfoItem != null ? C24463u.m72271a(essentialInfoItem) : null;
            String inviteId = tripsNavigateToViewAction.getInviteId();
            String tripItemId = tripsNavigateToViewAction.getTripItemId();
            String tripViewId = tripsNavigateToViewAction.getTripViewId();
            TripsNavigateToViewAction.ViewFilter viewFilter = tripsNavigateToViewAction.getViewFilter();
            return new AbstractC24458p.NavigateToViewAction(clientSideAnalyticsM272982c3, essentialInfoItemDataM72271a, inviteId, tripItemId, tripViewId, viewFilter != null ? C24463u.m72275e(viewFilter) : null, C24463u.m72276f(tripsNavigateToViewAction.getViewType()), tripsNavigateToViewAction.getViewUrl(), tripsNavigateToViewAction.getDisplayMode());
        }
        if (tripsLinkAction != null) {
            return m72257d(tripsLinkAction, uisPrimeClientSideAnalyticsM272980a);
        }
        if (tripsOpenSaveToTripDrawerAction != null) {
            return m72256c(uisPrimeClientSideAnalyticsM272980a, tripsOpenSaveToTripDrawerAction);
        }
        if (tripsOpenRequestSystemNotificationDialogAction != null) {
            return m72255b(tripsOpenRequestSystemNotificationDialogAction);
        }
        if (tripsShareTripAction != null) {
            return m72258e(tripsShareTripAction);
        }
        return null;
    }

    /* renamed from: b */
    public final AbstractC24458p.RequestSystemNotificationAction m72255b(TripsOpenRequestSystemNotificationDialogAction action) {
        return new AbstractC24458p.RequestSystemNotificationAction(C39076i1.m116693a(action.getAnalytics().getClientSideAnalytics()));
    }

    /* renamed from: c */
    public final OpenSaveToTripDrawerAction m72256c(UisPrimeClientSideAnalytics analytics, TripsOpenSaveToTripDrawerAction openSaveToTripDrawerAction) {
        return new OpenSaveToTripDrawerAction(C86982b.m272982c(analytics), C24447j.m72211b(openSaveToTripDrawerAction.getInput()));
    }

    /* renamed from: d */
    public final AbstractC24458p.LinkAction m72257d(TripsLinkAction linkAction, UisPrimeClientSideAnalytics analytics) {
        AbstractC86996p abstractC86996pM273010a = C86997q.m273010a(linkAction.getResource().getUri());
        if (abstractC86996pM273010a != null) {
            return new AbstractC24458p.LinkAction(C86982b.m272982c(analytics), abstractC86996pM273010a, C24463u.m72274d(linkAction.getTarget()));
        }
        return null;
    }

    /* renamed from: e */
    public final AbstractC24458p m72258e(TripsShareTripAction action) {
        return new AbstractC24458p.TripsShareTripAction(C39076i1.m116693a(action.getAnalytics().getClientSideAnalytics()), action.getEnabledForOfflineView(), action.getTripId(), C24463u.m72272b(action.getPageId()));
    }
}
