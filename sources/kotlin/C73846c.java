package kotlin;

import a71.PriceAlertOptInSucceeded;
import b71.PriceAlertOptOutDeclineSelected;
import com.expedia.analytics.clickstream.ClickstreamConstants;
import com.expedia.bookings.data.SuggestionResultType;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.p063eg.clickstream.schema_v5.Event;
import d71.PriceAlertOptOutSelected;
import f71.PriceAlertOptOutSucceeded;
import g71.Experience;
import g71.PriceAlertTurnOffPresented;
import java.util.Map;
import ke.ClickStreamEventFragment;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.C41077t;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import p587rx.APIRetryTrackingDialog;
import p587rx.PriceInsightsCloseDialogButtonAction;
import p587rx.PriceInsightsDialog;
import p587rx.PriceInsightsOptOutDialogButtonAction;
import p587rx.PriceInsightsTrackingToast;
import p587rx.PriceInsightsUIPrimaryButton;
import p587rx.PriceInsightsUITertiaryButton;
import v61.PriceAlertErrorPresented;
import w61.PriceAlertOnboardingMessageClosed;
import x61.PriceAlertOnboardingMessagePresented;

/* compiled from: Extensions.kt */
@Metadata(m122959d1 = {"\u0000r\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010$\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a!\u0010\u0004\u001a\u0012\u0012\u0004\u0012\u00020\u0002\u0012\u0006\u0012\u0004\u0018\u00010\u0003\u0018\u00010\u0001*\u00020\u0000¢\u0006\u0004\b\u0004\u0010\u0005\u001a!\u0010\u0007\u001a\u0012\u0012\u0004\u0012\u00020\u0002\u0012\u0006\u0012\u0004\u0018\u00010\u0003\u0018\u00010\u0001*\u00020\u0006¢\u0006\u0004\b\u0007\u0010\b\u001a!\u0010\n\u001a\u0012\u0012\u0004\u0012\u00020\u0002\u0012\u0006\u0012\u0004\u0018\u00010\u0003\u0018\u00010\u0001*\u00020\t¢\u0006\u0004\b\n\u0010\u000b\u001a!\u0010\r\u001a\u0012\u0012\u0004\u0012\u00020\u0002\u0012\u0006\u0012\u0004\u0018\u00010\u0003\u0018\u00010\u0001*\u00020\f¢\u0006\u0004\b\r\u0010\u000e\u001a!\u0010\u0010\u001a\u0012\u0012\u0004\u0012\u00020\u0002\u0012\u0006\u0012\u0004\u0018\u00010\u0003\u0018\u00010\u0001*\u00020\u000f¢\u0006\u0004\b\u0010\u0010\u0011\u001a#\u0010\u0013\u001a\u0012\u0012\u0004\u0012\u00020\u0002\u0012\u0006\u0012\u0004\u0018\u00010\u0003\u0018\u00010\u0001*\u00020\u0012H\u0002¢\u0006\u0004\b\u0013\u0010\u0014\u001a#\u0010\u0016\u001a\u0012\u0012\u0004\u0012\u00020\u0002\u0012\u0006\u0012\u0004\u0018\u00010\u0003\u0018\u00010\u0001*\u00020\u0015H\u0002¢\u0006\u0004\b\u0016\u0010\u0017\u001a#\u0010\u0018\u001a\u0012\u0012\u0004\u0012\u00020\u0002\u0012\u0006\u0012\u0004\u0018\u00010\u0003\u0018\u00010\u0001*\u0004\u0018\u00010\f¢\u0006\u0004\b\u0018\u0010\u000e\" \u0010\u001b\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00020\u00198\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0018\u0010\u001a*\n\u0010\u001d\"\u00020\u001c2\u00020\u001c*\n\u0010\u001f\"\u00020\u001e2\u00020\u001e*\n\u0010!\"\u00020 2\u00020 *\n\u0010#\"\u00020\"2\u00020\"*\n\u0010%\"\u00020$2\u00020$*\n\u0010'\"\u00020&2\u00020&¨\u0006("}, m122960d2 = {"Lrx/wb;", "Lkotlin/Pair;", "Lcom/eg/clickstream/schema_v5/Event;", "", "e", "(Lrx/wb;)Lkotlin/Pair;", "Lrx/ac;", PhoneLaunchActivity.TAG, "(Lrx/ac;)Lkotlin/Pair;", "Lrx/sa;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Lrx/sa;)Lkotlin/Pair;", "Lrx/pb;", "d", "(Lrx/pb;)Lkotlin/Pair;", "Lrx/d6;", "b", "(Lrx/d6;)Lkotlin/Pair;", "Lrx/db;", "h", "(Lrx/db;)Lkotlin/Pair;", "Lrx/na;", "g", "(Lrx/na;)Lkotlin/Pair;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "", "Ljava/util/Map;", "eventMap", "Lx61/a;", "PriceAlertOnboardingPresentedEvent", "Lw61/a;", "PriceAlertOnboardingClosedEvent", "La71/a;", "PriceAlertOptInSucceededEvent", "Lx61/b;", "PriceAlertOnboardingPresentedExperience", "Lw61/b;", "PriceAlertOnboardingClosedExperience", "La71/b;", "PriceAlertOptInSucceededExperience", "pricing_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: tp1.c */
/* loaded from: classes18.dex */
public final class C73846c {

    /* renamed from: a */
    @NotNull
    public static final Map<String, Event> f298373a = C41077t.m123594n(TuplesKt.m122991a("price_alert_turn_off.presented", new PriceAlertTurnOffPresented(new g71.Event(null, null, null, null, null, null, null, null, SuggestionResultType.REGION, null), new Experience(ClickstreamConstants.SEARCH_RESULTS_PAGE, null, 2, null))), TuplesKt.m122991a("price_alert_opt_out.selected", new PriceAlertOptOutSelected(new d71.Event(null, null, null, null, null, null, null, null, SuggestionResultType.REGION, null), new d71.Experience(ClickstreamConstants.SEARCH_RESULTS_PAGE, null, 2, null))), TuplesKt.m122991a("price_alert_opt_out_decline.selected", new PriceAlertOptOutDeclineSelected(new b71.Event(null, null, null, null, null, null, null, null, SuggestionResultType.REGION, null), new b71.Experience(ClickstreamConstants.SEARCH_RESULTS_PAGE, null, 2, null))), TuplesKt.m122991a("price_alert_opt_out.succeeded", new PriceAlertOptOutSucceeded(new f71.Event(null, null, null, null, null, null, null, null, SuggestionResultType.REGION, null), new f71.Experience(ClickstreamConstants.SEARCH_RESULTS_PAGE, null, 2, null))), TuplesKt.m122991a("price_alert_opt_in.succeeded", new PriceAlertOptInSucceeded(new a71.Event(null, null, null, null, null, null, null, null, SuggestionResultType.REGION, null), new a71.Experience(ClickstreamConstants.SEARCH_RESULTS_PAGE, null, 2, null))), TuplesKt.m122991a("price_alert_error.presented", new PriceAlertErrorPresented(new v61.Event(null, null, null, null, null, null, null, null, SuggestionResultType.REGION, null), new v61.Experience(ClickstreamConstants.SEARCH_RESULTS_PAGE, null, 2, null))), TuplesKt.m122991a("price_alert_onboarding_message.presented", new PriceAlertOnboardingMessagePresented(new x61.Event(null, null, null, null, null, null, null, null, SuggestionResultType.REGION, null), new x61.Experience(ClickstreamConstants.SEARCH_RESULTS_PAGE, null, 2, null))), TuplesKt.m122991a("price_alert_onboarding_message.closed", new PriceAlertOnboardingMessageClosed(new w61.Event(null, null, null, null, null, null, null, null, SuggestionResultType.REGION, null), new w61.Experience(ClickstreamConstants.SEARCH_RESULTS_PAGE, null, 2, null))));

    /* renamed from: a */
    public static final Pair<Event, String> m232934a(PriceInsightsTrackingToast priceInsightsTrackingToast) {
        PriceInsightsTrackingToast.ActionAnalytics actionAnalytics;
        PriceInsightsTrackingToast.Event1 event;
        ClickStreamEventFragment clickStreamEventFragment;
        Event event2;
        if (priceInsightsTrackingToast == null || (actionAnalytics = priceInsightsTrackingToast.getActionAnalytics()) == null || (event = actionAnalytics.getEvent()) == null || (clickStreamEventFragment = event.getClickStreamEventFragment()) == null || (event2 = f298373a.get(clickStreamEventFragment.getEventName())) == null) {
            return null;
        }
        PriceInsightsTrackingToast.ActionAnalytics actionAnalytics2 = priceInsightsTrackingToast.getActionAnalytics();
        return new Pair<>(event2, String.valueOf(actionAnalytics2 != null ? actionAnalytics2.getPayload() : null));
    }

    /* renamed from: b */
    public static final Pair<Event, String> m232935b(@NotNull APIRetryTrackingDialog aPIRetryTrackingDialog) {
        APIRetryTrackingDialog.Event event;
        ClickStreamEventFragment clickStreamEventFragment;
        Event event2;
        Intrinsics.checkNotNullParameter(aPIRetryTrackingDialog, "<this>");
        APIRetryTrackingDialog.EgcsAnalytics egcsAnalytics = aPIRetryTrackingDialog.getEgcsAnalytics();
        if (egcsAnalytics == null || (event = egcsAnalytics.getEvent()) == null || (clickStreamEventFragment = event.getClickStreamEventFragment()) == null || (event2 = f298373a.get(clickStreamEventFragment.getEventName())) == null) {
            return null;
        }
        APIRetryTrackingDialog.EgcsAnalytics egcsAnalytics2 = aPIRetryTrackingDialog.getEgcsAnalytics();
        return new Pair<>(event2, String.valueOf(egcsAnalytics2 != null ? egcsAnalytics2.getPayload() : null));
    }

    /* renamed from: c */
    public static final Pair<Event, String> m232936c(@NotNull PriceInsightsDialog priceInsightsDialog) {
        PriceInsightsDialog.Event event;
        ClickStreamEventFragment clickStreamEventFragment;
        Event event2;
        Intrinsics.checkNotNullParameter(priceInsightsDialog, "<this>");
        PriceInsightsDialog.EgcsAnalytics egcsAnalytics = priceInsightsDialog.getEgcsAnalytics();
        if (egcsAnalytics == null || (event = egcsAnalytics.getEvent()) == null || (clickStreamEventFragment = event.getClickStreamEventFragment()) == null || (event2 = f298373a.get(clickStreamEventFragment.getEventName())) == null) {
            return null;
        }
        PriceInsightsDialog.EgcsAnalytics egcsAnalytics2 = priceInsightsDialog.getEgcsAnalytics();
        return new Pair<>(event2, String.valueOf(egcsAnalytics2 != null ? egcsAnalytics2.getPayload() : null));
    }

    /* renamed from: d */
    public static final Pair<Event, String> m232937d(@NotNull PriceInsightsTrackingToast priceInsightsTrackingToast) {
        Intrinsics.checkNotNullParameter(priceInsightsTrackingToast, "<this>");
        Event event = f298373a.get(priceInsightsTrackingToast.getEgcsAnalytics().getEvent().getClickStreamEventFragment().getEventName());
        if (event != null) {
            return new Pair<>(event, priceInsightsTrackingToast.getEgcsAnalytics().getPayload().toString());
        }
        return null;
    }

    /* renamed from: e */
    public static final Pair<Event, String> m232938e(@NotNull PriceInsightsUIPrimaryButton priceInsightsUIPrimaryButton) {
        Intrinsics.checkNotNullParameter(priceInsightsUIPrimaryButton, "<this>");
        PriceInsightsOptOutDialogButtonAction priceInsightsOptOutDialogButtonAction = priceInsightsUIPrimaryButton.getAction().getPriceInsightsOptOutDialogButtonAction();
        PriceInsightsCloseDialogButtonAction priceInsightsCloseDialogButtonAction = priceInsightsUIPrimaryButton.getAction().getPriceInsightsCloseDialogButtonAction();
        if (priceInsightsOptOutDialogButtonAction != null) {
            return m232941h(priceInsightsOptOutDialogButtonAction);
        }
        if (priceInsightsCloseDialogButtonAction != null) {
            return m232940g(priceInsightsCloseDialogButtonAction);
        }
        return null;
    }

    /* renamed from: f */
    public static final Pair<Event, String> m232939f(@NotNull PriceInsightsUITertiaryButton priceInsightsUITertiaryButton) {
        Intrinsics.checkNotNullParameter(priceInsightsUITertiaryButton, "<this>");
        PriceInsightsOptOutDialogButtonAction priceInsightsOptOutDialogButtonAction = priceInsightsUITertiaryButton.getAction().getPriceInsightsOptOutDialogButtonAction();
        PriceInsightsCloseDialogButtonAction priceInsightsCloseDialogButtonAction = priceInsightsUITertiaryButton.getAction().getPriceInsightsCloseDialogButtonAction();
        if (priceInsightsOptOutDialogButtonAction != null) {
            return m232941h(priceInsightsOptOutDialogButtonAction);
        }
        if (priceInsightsCloseDialogButtonAction != null) {
            return m232940g(priceInsightsCloseDialogButtonAction);
        }
        return null;
    }

    /* renamed from: g */
    public static final Pair<Event, String> m232940g(PriceInsightsCloseDialogButtonAction priceInsightsCloseDialogButtonAction) {
        PriceInsightsCloseDialogButtonAction.Event event;
        ClickStreamEventFragment clickStreamEventFragment;
        Event event2;
        PriceInsightsCloseDialogButtonAction.EgcsAnalytics egcsAnalytics = priceInsightsCloseDialogButtonAction.getEgcsAnalytics();
        if (egcsAnalytics == null || (event = egcsAnalytics.getEvent()) == null || (clickStreamEventFragment = event.getClickStreamEventFragment()) == null || (event2 = f298373a.get(clickStreamEventFragment.getEventName())) == null) {
            return null;
        }
        PriceInsightsCloseDialogButtonAction.EgcsAnalytics egcsAnalytics2 = priceInsightsCloseDialogButtonAction.getEgcsAnalytics();
        return new Pair<>(event2, String.valueOf(egcsAnalytics2 != null ? egcsAnalytics2.getPayload() : null));
    }

    /* renamed from: h */
    public static final Pair<Event, String> m232941h(PriceInsightsOptOutDialogButtonAction priceInsightsOptOutDialogButtonAction) {
        PriceInsightsOptOutDialogButtonAction.Event event;
        ClickStreamEventFragment clickStreamEventFragment;
        Event event2;
        PriceInsightsOptOutDialogButtonAction.EgcsAnalytics egcsAnalytics = priceInsightsOptOutDialogButtonAction.getEgcsAnalytics();
        if (egcsAnalytics == null || (event = egcsAnalytics.getEvent()) == null || (clickStreamEventFragment = event.getClickStreamEventFragment()) == null || (event2 = f298373a.get(clickStreamEventFragment.getEventName())) == null) {
            return null;
        }
        PriceInsightsOptOutDialogButtonAction.EgcsAnalytics egcsAnalytics2 = priceInsightsOptOutDialogButtonAction.getEgcsAnalytics();
        return new Pair<>(event2, String.valueOf(egcsAnalytics2 != null ? egcsAnalytics2.getPayload() : null));
    }
}
