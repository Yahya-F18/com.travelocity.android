package com.expedia.bookings.data.sdui.trips;

import com.expedia.bookings.data.sdui.SDUIAnalytics;
import com.expedia.bookings.data.sdui.SDUIAnalyticsKt;
import com.expedia.bookings.data.sdui.SDUIClickstreamAnalytics;
import com.expedia.bookings.data.sdui.SDUIIntentArgument;
import com.expedia.bookings.data.sdui.SDUIToast;
import com.expedia.bookings.data.sdui.trips.SDUITripsAction;
import java.util.ArrayList;
import java.util.List;
import ke.ClientSideIncludeUISPrimeAnalytics;
import kotlin.Metadata;
import kotlin.collections.C41063f;
import kotlin.collections.C41064g;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import md0.cr3;
import md0.zl2;
import org.jetbrains.annotations.NotNull;
import s30.ClientSideImpressionAnalytics;
import s30.CopyToClipboardAction;
import s30.TripsAddToWalletAction;
import s30.TripsChangeItemDatesAction;
import s30.TripsInfoToast;
import s30.TripsNavigateToViewAction;
import s30.TripsOpenChangeDatesDatePickerAction;
import s30.TripsOpenEditTripDrawerAction;
import s30.TripsOpenEmailDrawerAction;
import s30.TripsOpenInviteTripItemDrawerAction;
import s30.TripsOpenMoveTripItemDrawerAction;
import s30.TripsOpenSaveToTripDrawerAction;
import s30.TripsSaveItemToTripAction;
import s30.TripsVirtualAgentInitAction;

/* compiled from: SDUITripsActionExtensions.kt */
@Metadata(m122959d1 = {"\u0000\u0088\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a!\u0010\u0006\u001a\u00020\u0005*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0006\u0010\u0007\u001a!\u0010\u0006\u001a\u00020\t*\u00020\b2\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0006\u0010\n\u001a!\u0010\u0006\u001a\u00020\f*\u00020\u000b2\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0006\u0010\r\u001a!\u0010\u0006\u001a\u00020\u000f*\u00020\u000e2\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0006\u0010\u0010\u001a!\u0010\u0006\u001a\u00020\u0012*\u00020\u00112\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0006\u0010\u0013\u001a!\u0010\u0006\u001a\u00020\u0015*\u00020\u00142\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0006\u0010\u0016\u001a!\u0010\u0006\u001a\u00020\u0018*\u00020\u00172\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0006\u0010\u0019\u001a!\u0010\u0006\u001a\u00020\u001b*\u00020\u001a2\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0006\u0010\u001c\u001a!\u0010\u0006\u001a\u00020\u001e*\u00020\u001d2\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0006\u0010\u001f\u001a!\u0010\u0006\u001a\u00020!*\u00020 2\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0006\u0010\"\u001a!\u0010\u0006\u001a\u00020$*\u00020#2\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0006\u0010%\u001a!\u0010(\u001a\u00020'*\u00020&2\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b(\u0010)¨\u0006*"}, m122960d2 = {"Ls30/l4;", "Lcom/expedia/bookings/data/sdui/SDUIAnalytics;", "analytics", "", "enabledForOfflineView", "Lcom/expedia/bookings/data/sdui/trips/SDUITripsAction$ChangeItemDatesAction;", "toSDUITripsAction", "(Ls30/l4;Lcom/expedia/bookings/data/sdui/SDUIAnalytics;Z)Lcom/expedia/bookings/data/sdui/trips/SDUITripsAction$ChangeItemDatesAction;", "Ls30/zf;", "Lcom/expedia/bookings/data/sdui/trips/SDUITripsAction$NavigateToViewAction;", "(Ls30/zf;Lcom/expedia/bookings/data/sdui/SDUIAnalytics;Z)Lcom/expedia/bookings/data/sdui/trips/SDUITripsAction$NavigateToViewAction;", "Ls30/pk;", "Lcom/expedia/bookings/data/sdui/trips/SDUITripsAction$SaveTripItemAction;", "(Ls30/pk;Lcom/expedia/bookings/data/sdui/SDUIAnalytics;Z)Lcom/expedia/bookings/data/sdui/trips/SDUITripsAction$SaveTripItemAction;", "Ls30/zg;", "Lcom/expedia/bookings/data/sdui/trips/SDUITripsAction$OpenEmailDrawerAction;", "(Ls30/zg;Lcom/expedia/bookings/data/sdui/SDUIAnalytics;Z)Lcom/expedia/bookings/data/sdui/trips/SDUITripsAction$OpenEmailDrawerAction;", "Ls30/wg;", "Lcom/expedia/bookings/data/sdui/trips/SDUITripsAction$OpenEditTripDrawerAction;", "(Ls30/wg;Lcom/expedia/bookings/data/sdui/SDUIAnalytics;Z)Lcom/expedia/bookings/data/sdui/trips/SDUITripsAction$OpenEditTripDrawerAction;", "Ls30/oh;", "Lcom/expedia/bookings/data/sdui/trips/SDUITripsAction$OpenMoveTripItemDrawerAction;", "(Ls30/oh;Lcom/expedia/bookings/data/sdui/SDUIAnalytics;Z)Lcom/expedia/bookings/data/sdui/trips/SDUITripsAction$OpenMoveTripItemDrawerAction;", "Ls30/uh;", "Lcom/expedia/bookings/data/sdui/trips/SDUITripsAction$OpenSaveToTripDrawerAction;", "(Ls30/uh;Lcom/expedia/bookings/data/sdui/SDUIAnalytics;Z)Lcom/expedia/bookings/data/sdui/trips/SDUITripsAction$OpenSaveToTripDrawerAction;", "Ls30/r2;", "Lcom/expedia/bookings/data/sdui/trips/SDUITripsAction$TripsAddToWalletAction;", "(Ls30/r2;Lcom/expedia/bookings/data/sdui/SDUIAnalytics;Z)Lcom/expedia/bookings/data/sdui/trips/SDUITripsAction$TripsAddToWalletAction;", "Ls30/eg;", "Lcom/expedia/bookings/data/sdui/trips/SDUITripsAction$OpenChangeDatesDatePickerAction;", "(Ls30/eg;Lcom/expedia/bookings/data/sdui/SDUIAnalytics;Z)Lcom/expedia/bookings/data/sdui/trips/SDUITripsAction$OpenChangeDatesDatePickerAction;", "Ls30/fq;", "Lcom/expedia/bookings/data/sdui/trips/SDUITripsAction$VirtualAgentAction;", "(Ls30/fq;Lcom/expedia/bookings/data/sdui/SDUIAnalytics;Z)Lcom/expedia/bookings/data/sdui/trips/SDUITripsAction$VirtualAgentAction;", "Ls30/ih;", "Lcom/expedia/bookings/data/sdui/trips/SDUITripsAction$SDUITripsOpenInviteTripItemDrawerAction;", "(Ls30/ih;Lcom/expedia/bookings/data/sdui/SDUIAnalytics;Z)Lcom/expedia/bookings/data/sdui/trips/SDUITripsAction$SDUITripsOpenInviteTripItemDrawerAction;", "Ls30/l;", "Lcom/expedia/bookings/data/sdui/trips/SDUITripsAction$CopyToClipboardAction;", "toSDUICopyToClipboardAction", "(Ls30/l;Lcom/expedia/bookings/data/sdui/SDUIAnalytics;Z)Lcom/expedia/bookings/data/sdui/trips/SDUITripsAction$CopyToClipboardAction;", "ExpediaBookings_release"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes4.dex */
public final class SDUITripsActionExtensionsKt {
    @NotNull
    public static final SDUITripsAction.CopyToClipboardAction toSDUICopyToClipboardAction(@NotNull CopyToClipboardAction copyToClipboardAction, @NotNull SDUIAnalytics analytics, boolean z14) {
        TripsInfoToast tripsInfoToast;
        ClientSideImpressionAnalytics clientSideImpressionAnalytics;
        ClientSideImpressionAnalytics.UisPrimeAnalytics uisPrimeAnalytics;
        ClientSideIncludeUISPrimeAnalytics clientSideIncludeUISPrimeAnalytics;
        Intrinsics.checkNotNullParameter(copyToClipboardAction, "<this>");
        Intrinsics.checkNotNullParameter(analytics, "analytics");
        CopyToClipboardAction.Toast toast = copyToClipboardAction.getToast();
        SDUIToast.SDUIInfoToast sDUIInfoToast = null;
        sDUIAnalytics = null;
        sDUIAnalytics = null;
        sDUIAnalytics = null;
        SDUIAnalytics sDUIAnalytics = null;
        sDUIInfoToast = null;
        if (toast != null && (tripsInfoToast = toast.getTripsInfoToast()) != null) {
            TripsInfoToast.ImpressionTracking impressionTracking = tripsInfoToast.getImpressionTracking();
            if (impressionTracking != null && (clientSideImpressionAnalytics = impressionTracking.getClientSideImpressionAnalytics()) != null && (uisPrimeAnalytics = clientSideImpressionAnalytics.getUisPrimeAnalytics()) != null && (clientSideIncludeUISPrimeAnalytics = uisPrimeAnalytics.getClientSideIncludeUISPrimeAnalytics()) != null) {
                sDUIAnalytics = new SDUIAnalytics(clientSideIncludeUISPrimeAnalytics.getLinkName(), clientSideIncludeUISPrimeAnalytics.getReferrerId(), SDUIAnalyticsKt.toSDUIEventType(clientSideIncludeUISPrimeAnalytics.getEventType()), (String) null, (List) null, (SDUIClickstreamAnalytics) null, 56, (DefaultConstructorMarker) null);
            }
            sDUIInfoToast = new SDUIToast.SDUIInfoToast(sDUIAnalytics, tripsInfoToast.getPrimary());
        }
        return new SDUITripsAction.CopyToClipboardAction(analytics, z14, copyToClipboardAction.getValue(), sDUIInfoToast);
    }

    @NotNull
    public static final SDUITripsAction.ChangeItemDatesAction toSDUITripsAction(@NotNull TripsChangeItemDatesAction tripsChangeItemDatesAction, @NotNull SDUIAnalytics analytics, boolean z14) {
        Intrinsics.checkNotNullParameter(tripsChangeItemDatesAction, "<this>");
        Intrinsics.checkNotNullParameter(analytics, "analytics");
        return new SDUITripsAction.ChangeItemDatesAction(analytics, z14, new SDUITripItem(tripsChangeItemDatesAction.getItem().getTripItemId(), tripsChangeItemDatesAction.getItem().getTripViewId(), tripsChangeItemDatesAction.getItem().getFilter(), (SDUITripEntity) null, (List) null, 24, (DefaultConstructorMarker) null), tripsChangeItemDatesAction.getTripEntity());
    }

    @NotNull
    public static final SDUITripsAction.NavigateToViewAction toSDUITripsAction(@NotNull TripsNavigateToViewAction tripsNavigateToViewAction, @NotNull SDUIAnalytics analytics, boolean z14) {
        Intrinsics.checkNotNullParameter(tripsNavigateToViewAction, "<this>");
        Intrinsics.checkNotNullParameter(analytics, "analytics");
        TripsNavigateToViewAction.EssentialInfoItem essentialInfoItem = tripsNavigateToViewAction.getEssentialInfoItem();
        String itemId = essentialInfoItem != null ? essentialInfoItem.getItemId() : null;
        String tripItemId = tripsNavigateToViewAction.getTripItemId();
        String tripViewId = tripsNavigateToViewAction.getTripViewId();
        TripsNavigateToViewAction.ViewFilter viewFilter = tripsNavigateToViewAction.getViewFilter();
        return new SDUITripsAction.NavigateToViewAction(analytics, z14, itemId, tripsNavigateToViewAction.getInviteId(), tripItemId, tripViewId, viewFilter != null ? viewFilter.getFilter() : null, tripsNavigateToViewAction.getViewType(), tripsNavigateToViewAction.getUpdateHistory(), tripsNavigateToViewAction.getViewUrl(), tripsNavigateToViewAction.getDisplayMode());
    }

    @NotNull
    public static final SDUITripsAction.SaveTripItemAction toSDUITripsAction(@NotNull TripsSaveItemToTripAction c67607pk, @NotNull SDUIAnalytics analytics, boolean z14) {
        TripsSaveItemToTripAction.Attributes bVarM212142a;
        Intrinsics.checkNotNullParameter(c67607pk, "<this>");
        Intrinsics.checkNotNullParameter(analytics, "analytics");
        String strM212114d = c67607pk.getTripId();
        TripsSaveItemToTripAction.SaveItemInput kVarM212113c = c67607pk.getSaveItemInput();
        SDUITripsSaveItemAttributes sDUITripsItemAttributes = null;
        String strM212143b = kVarM212113c != null ? kVarM212113c.getItemId() : null;
        if (strM212143b == null) {
            strM212143b = "";
        }
        zl2 zl2VarM212144c = kVarM212113c != null ? kVarM212113c.getPageLocation() : null;
        if (kVarM212113c != null && (bVarM212142a = kVarM212113c.getAttributes()) != null) {
            sDUITripsItemAttributes = SDUITripsSaveItemAttributesKt.toSDUITripsItemAttributes(bVarM212142a);
        }
        return new SDUITripsAction.SaveTripItemAction(analytics, z14, strM212114d, new SDUITripPlan(strM212143b, zl2VarM212144c, sDUITripsItemAttributes));
    }

    @NotNull
    public static final SDUITripsAction.OpenEmailDrawerAction toSDUITripsAction(@NotNull TripsOpenEmailDrawerAction tripsOpenEmailDrawerAction, @NotNull SDUIAnalytics analytics, boolean z14) {
        Intrinsics.checkNotNullParameter(tripsOpenEmailDrawerAction, "<this>");
        Intrinsics.checkNotNullParameter(analytics, "analytics");
        TripsOpenEmailDrawerAction.Item item = tripsOpenEmailDrawerAction.getItem();
        return new SDUITripsAction.OpenEmailDrawerAction(analytics, z14, new SDUITripItem(item.getTripItemId(), item.getTripViewId(), item.getFilter(), (SDUITripEntity) null, (List) null, 24, (DefaultConstructorMarker) null));
    }

    @NotNull
    public static final SDUITripsAction.OpenEditTripDrawerAction toSDUITripsAction(@NotNull TripsOpenEditTripDrawerAction tripsOpenEditTripDrawerAction, @NotNull SDUIAnalytics analytics, boolean z14) {
        Intrinsics.checkNotNullParameter(tripsOpenEditTripDrawerAction, "<this>");
        Intrinsics.checkNotNullParameter(analytics, "analytics");
        return new SDUITripsAction.OpenEditTripDrawerAction(analytics, z14, new SDUITripOverviewItem(tripsOpenEditTripDrawerAction.getOverview().getTripViewId(), tripsOpenEditTripDrawerAction.getOverview().getFilter(), (String) null, (List) null, 12, (DefaultConstructorMarker) null));
    }

    @NotNull
    public static final SDUITripsAction.OpenMoveTripItemDrawerAction toSDUITripsAction(@NotNull TripsOpenMoveTripItemDrawerAction c67577oh, @NotNull SDUIAnalytics analytics, boolean z14) {
        Intrinsics.checkNotNullParameter(c67577oh, "<this>");
        Intrinsics.checkNotNullParameter(analytics, "analytics");
        TripsOpenMoveTripItemDrawerAction.Item aVarM211982a = c67577oh.getItem();
        String strM211985c = aVarM211982a.getTripItemId();
        String strM211986d = aVarM211982a.getTripViewId();
        String strM211983a = aVarM211982a.getFilter();
        cr3 cr3VarM211984b = aVarM211982a.getTripEntity();
        return new SDUITripsAction.OpenMoveTripItemDrawerAction(analytics, z14, new SDUITripItem(strM211985c, strM211986d, strM211983a, cr3VarM211984b != null ? SDUITripEntityKt.toSDUITripEntity(cr3VarM211984b) : null, (List) null, 16, (DefaultConstructorMarker) null));
    }

    @NotNull
    public static final SDUITripsAction.OpenSaveToTripDrawerAction toSDUITripsAction(@NotNull TripsOpenSaveToTripDrawerAction c67739uh, @NotNull SDUIAnalytics analytics, boolean z14) {
        Intrinsics.checkNotNullParameter(c67739uh, "<this>");
        Intrinsics.checkNotNullParameter(analytics, "analytics");
        TripsOpenSaveToTripDrawerAction.Input fVarM212561a = c67739uh.getInput();
        String strM212580b = fVarM212561a.getItemId();
        zl2 zl2VarM212581c = fVarM212561a.getPageLocation();
        TripsOpenSaveToTripDrawerAction.Attributes aVarM212579a = fVarM212561a.getAttributes();
        return new SDUITripsAction.OpenSaveToTripDrawerAction(analytics, z14, new SDUITripPlan(strM212580b, zl2VarM212581c, aVarM212579a != null ? SDUITripsSaveItemAttributesKt.toSDUITripsItemAttributes(aVarM212579a) : null));
    }

    @NotNull
    public static final SDUITripsAction.TripsAddToWalletAction toSDUITripsAction(@NotNull TripsAddToWalletAction tripsAddToWalletAction, @NotNull SDUIAnalytics analytics, boolean z14) {
        Intrinsics.checkNotNullParameter(tripsAddToWalletAction, "<this>");
        Intrinsics.checkNotNullParameter(analytics, "analytics");
        return new SDUITripsAction.TripsAddToWalletAction(analytics, z14, tripsAddToWalletAction.getPointOfSaleOrderReferenceNumber());
    }

    @NotNull
    public static final SDUITripsAction.OpenChangeDatesDatePickerAction toSDUITripsAction(@NotNull TripsOpenChangeDatesDatePickerAction tripsOpenChangeDatesDatePickerAction, @NotNull SDUIAnalytics analytics, boolean z14) {
        Intrinsics.checkNotNullParameter(tripsOpenChangeDatesDatePickerAction, "<this>");
        Intrinsics.checkNotNullParameter(analytics, "analytics");
        return new SDUITripsAction.OpenChangeDatesDatePickerAction(analytics, z14, SDUITripsDatePickerAttributesKt.toSDUITripsDatePickerAttributes(tripsOpenChangeDatesDatePickerAction.getAttributes()), toSDUITripsAction(tripsOpenChangeDatesDatePickerAction.getAttributes().getOnTripsDatePickerAttributes().getChangeDatesAction().getTripsChangeItemDatesAction(), analytics, z14));
    }

    @NotNull
    public static final SDUITripsAction.VirtualAgentAction toSDUITripsAction(@NotNull TripsVirtualAgentInitAction tripsVirtualAgentInitAction, @NotNull SDUIAnalytics analytics, boolean z14) {
        List listM123527n;
        List<TripsVirtualAgentInitAction.IntentArgument> listM211158a;
        Intrinsics.checkNotNullParameter(tripsVirtualAgentInitAction, "<this>");
        Intrinsics.checkNotNullParameter(analytics, "analytics");
        TripsVirtualAgentInitAction.ClientOverrides clientOverrides = tripsVirtualAgentInitAction.getClientOverrides();
        if (clientOverrides == null || (listM211158a = clientOverrides.m211158a()) == null) {
            listM123527n = null;
        } else {
            List<TripsVirtualAgentInitAction.IntentArgument> list = listM211158a;
            listM123527n = new ArrayList(C41064g.m123540y(list, 10));
            for (TripsVirtualAgentInitAction.IntentArgument intentArgument : list) {
                listM123527n.add(new SDUIIntentArgument(intentArgument.getId(), intentArgument.getValue()));
            }
        }
        if (listM123527n == null) {
            listM123527n = C41063f.m123527n();
        }
        return new SDUITripsAction.VirtualAgentAction(analytics, z14, tripsVirtualAgentInitAction.getTitle(), tripsVirtualAgentInitAction.getPageName(), listM123527n);
    }

    @NotNull
    public static final SDUITripsAction.SDUITripsOpenInviteTripItemDrawerAction toSDUITripsAction(@NotNull TripsOpenInviteTripItemDrawerAction tripsOpenInviteTripItemDrawerAction, @NotNull SDUIAnalytics analytics, boolean z14) {
        Intrinsics.checkNotNullParameter(tripsOpenInviteTripItemDrawerAction, "<this>");
        Intrinsics.checkNotNullParameter(analytics, "analytics");
        return new SDUITripsAction.SDUITripsOpenInviteTripItemDrawerAction(analytics, tripsOpenInviteTripItemDrawerAction.getItem().getTripItemId(), tripsOpenInviteTripItemDrawerAction.getItem().getTripViewId(), z14);
    }
}
