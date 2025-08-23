package nl2;

import com.eg.sharedui.NoTestCoverageGenerated;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.bookings.launch.profilecompleteness.ProfileCompletenessDataTransformerKt;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import io.ably.lib.transport.Defaults;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import ke.ClientSideAnalytics;
import kotlin.Metadata;
import kotlin.collections.C41064g;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import ll2.C44341b;
import ll2.PriceInsightsEGDSToastData;
import md0.tu2;
import md0.vr0;
import md0.zf0;
import nl2.ToggleRetryDialogOption;
import org.jetbrains.annotations.NotNull;
import p392kx.AndroidPriceInsightsTrackingViewQuery;
import p587rx.APIClientAnalytics;
import p587rx.APIClientSideErrorRepresentationDialog;
import p587rx.APIClientSideErrorRepresentationDialogFooter;
import p587rx.APIClientSideErrorRepresentationDialogFooterButtonAction;
import p587rx.APICreatePriceInsightsTrackingAction;
import p587rx.APIExistingTrackingDialog;
import p587rx.APIPriceInsightsDialogFooter;
import p587rx.APIPriceInsightsExistingDialogButtonAction;
import p587rx.APIPriceInsightsRetryDialogButtonAction;
import p587rx.APIPriceInsightsToggleOffAction;
import p587rx.APIPriceInsightsTrackingToggle;
import p587rx.APIPriceInsightsTrackingView;
import p587rx.APIRetryTrackingDialog;
import p587rx.APISystemNotificationPermissionsDisabledAction;
import p587rx.APIValidateTravelerLoggedInAction;
import p587rx.PriceInsightsDialog;
import p587rx.PriceInsightsOptOutDialogButtonAction;
import p587rx.PriceInsightsOptOutOperationData;
import p587rx.PriceInsightsTrackingDialogFooter;
import p587rx.PriceInsightsTrackingToast;
import p587rx.PriceInsightsUIPrimaryButton;
import p624tx.CreatePriceTrackingMutation;
import p624tx.DisablePriceTrackingMutation;
import p624tx.UpdatePriceTrackingMutation;

/* compiled from: PriceInsightsExtensions.kt */
@Metadata(m122959d1 = {"\u0000Ü\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\u001a\u0015\u0010\u0002\u001a\u0004\u0018\u00010\u0001*\u00020\u0000H\u0007¢\u0006\u0004\b\u0002\u0010\u0003\u001a\u0013\u0010\u0006\u001a\u00020\u0005*\u00020\u0004H\u0007¢\u0006\u0004\b\u0006\u0010\u0007\u001a\u0015\u0010\n\u001a\u0004\u0018\u00010\t*\u00020\bH\u0007¢\u0006\u0004\b\n\u0010\u000b\u001a\u0015\u0010\r\u001a\u0004\u0018\u00010\t*\u00020\fH\u0007¢\u0006\u0004\b\r\u0010\u000e\u001a\u0013\u0010\u0010\u001a\u00020\t*\u00020\u000fH\u0007¢\u0006\u0004\b\u0010\u0010\u0011\u001a\u0013\u0010\u0013\u001a\u00020\t*\u00020\u0012H\u0007¢\u0006\u0004\b\u0013\u0010\u0014\u001a\u0013\u0010\u0016\u001a\u00020\t*\u00020\u0015H\u0007¢\u0006\u0004\b\u0016\u0010\u0017\u001a\u0013\u0010\u0019\u001a\u00020\t*\u00020\u0018H\u0007¢\u0006\u0004\b\u0019\u0010\u001a\u001a\u0015\u0010\u001c\u001a\u00020\u0005*\u0004\u0018\u00010\u001bH\u0007¢\u0006\u0004\b\u001c\u0010\u001d\u001a\u0015\u0010 \u001a\u0004\u0018\u00010\u001f*\u00020\u001eH\u0007¢\u0006\u0004\b \u0010!\u001a\u0015\u0010\"\u001a\u0004\u0018\u00010\u001f*\u00020\u001eH\u0007¢\u0006\u0004\b\"\u0010!\u001a\u0015\u0010#\u001a\u0004\u0018\u00010\u001f*\u00020\u001eH\u0007¢\u0006\u0004\b#\u0010!\u001a\u0015\u0010$\u001a\u0004\u0018\u00010\u001f*\u00020\u001eH\u0007¢\u0006\u0004\b$\u0010!\u001a\u0015\u0010%\u001a\u0004\u0018\u00010\u0000*\u00020\u001eH\u0007¢\u0006\u0004\b%\u0010&\u001a\u0015\u0010'\u001a\u0004\u0018\u00010\u0012*\u00020\u0000H\u0007¢\u0006\u0004\b'\u0010(\u001a\u0015\u0010*\u001a\u0004\u0018\u00010)*\u00020\u0000H\u0007¢\u0006\u0004\b*\u0010+\u001a\u0015\u0010-\u001a\u0004\u0018\u00010,*\u00020\u0000H\u0007¢\u0006\u0004\b-\u0010.\u001a\u0015\u00101\u001a\u0004\u0018\u000100*\u00020/H\u0007¢\u0006\u0004\b1\u00102\u001a\u0015\u00104\u001a\u0004\u0018\u000103*\u00020/H\u0007¢\u0006\u0004\b4\u00105\u001a\u0013\u00107\u001a\u000206*\u00020\u001fH\u0007¢\u0006\u0004\b7\u00108\u001a\u0013\u00109\u001a\u000206*\u000200H\u0007¢\u0006\u0004\b9\u0010:\u001a\u0013\u0010=\u001a\u00020<*\u00020;H\u0007¢\u0006\u0004\b=\u0010>\u001a\u0015\u0010A\u001a\u0004\u0018\u00010@*\u00020?H\u0007¢\u0006\u0004\bA\u0010B\u001a\u0015\u0010C\u001a\u0004\u0018\u00010\t*\u00020\u0004H\u0002¢\u0006\u0004\bC\u0010D\u001a\u0015\u0010E\u001a\u0004\u0018\u00010\t*\u00020\u001bH\u0007¢\u0006\u0004\bE\u0010F\u001a\u0015\u0010G\u001a\u0004\u0018\u00010\t*\u00020)H\u0007¢\u0006\u0004\bG\u0010H\u001a\u0013\u0010I\u001a\u00020\t*\u00020,H\u0007¢\u0006\u0004\bI\u0010J\u001a\u0013\u0010K\u001a\u00020\t*\u00020\u0001H\u0007¢\u0006\u0004\bK\u0010L\u001a\u0013\u0010N\u001a\u00020\t*\u00020MH\u0007¢\u0006\u0004\bN\u0010O\u001a\u0017\u0010P\u001a\u0004\u0018\u00010\u0005*\u0004\u0018\u00010\u001eH\u0007¢\u0006\u0004\bP\u0010Q\u001a\u0017\u0010S\u001a\u0004\u0018\u00010\u001e*\u0004\u0018\u00010RH\u0007¢\u0006\u0004\bS\u0010T\u001a\u0017\u0010U\u001a\u0004\u0018\u00010\u001e*\u0004\u0018\u00010/H\u0007¢\u0006\u0004\bU\u0010V\u001a\u0017\u0010X\u001a\u0004\u0018\u00010\u001e*\u0004\u0018\u00010WH\u0007¢\u0006\u0004\bX\u0010Y\u001a\u0017\u0010[\u001a\u0004\u0018\u000100*\u0004\u0018\u00010ZH\u0007¢\u0006\u0004\b[\u0010\\\u001a\u0015\u0010]\u001a\u0004\u0018\u000103*\u00020\u0000H\u0007¢\u0006\u0004\b]\u0010^\u001a\u0015\u0010`\u001a\u0004\u0018\u000100*\u00020_H\u0007¢\u0006\u0004\b`\u0010a\u001a\u0015\u0010b\u001a\u0004\u0018\u000103*\u00020_H\u0007¢\u0006\u0004\bb\u0010c\u001a\u0017\u0010e\u001a\u0004\u0018\u000103*\u0004\u0018\u00010dH\u0007¢\u0006\u0004\be\u0010f\u001a\u0017\u0010g\u001a\u0004\u0018\u000103*\u0004\u0018\u00010ZH\u0007¢\u0006\u0004\bg\u0010h\u001a\u0015\u0010j\u001a\u0004\u0018\u00010?*\u00020iH\u0007¢\u0006\u0004\bj\u0010k\u001a\u0015\u0010l\u001a\u0004\u0018\u00010@*\u00020\u0000H\u0007¢\u0006\u0004\bl\u0010m¨\u0006n"}, m122960d2 = {"Lkx/a$d;", "Lrx/r5;", "I", "(Lkx/a$d;)Lrx/r5;", "Lrx/t2$b;", "", "E", "(Lrx/t2$b;)Z", "Lrx/q$c;", "Lke/l;", "b", "(Lrx/q$c;)Lke/l;", "Lrx/q$d;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Lrx/q$d;)Lke/l;", "Lrx/m6;", "g", "(Lrx/m6;)Lke/l;", "Lrx/q;", PhoneLaunchActivity.TAG, "(Lrx/q;)Lke/l;", "Lrx/x2;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lrx/x2;)Lke/l;", "Lrx/r5$a;", "d", "(Lrx/r5$a;)Lke/l;", "Lrx/f$b;", "D", "(Lrx/f$b;)Z", "Lkx/a$b;", "Lrx/e;", "k", "(Lkx/a$b;)Lrx/e;", "B", "l", "m", "p", "(Lkx/a$b;)Lkx/a$d;", "h", "(Lkx/a$d;)Lrx/q;", "Lrx/r5$c;", "y", "(Lkx/a$d;)Lrx/r5$c;", "Lrx/r5$b;", "w", "(Lkx/a$d;)Lrx/r5$b;", "Ltx/b$b;", "Lrx/d6;", "H", "(Ltx/b$b;)Lrx/d6;", "Lll2/a;", "o", "(Ltx/b$b;)Lll2/a;", "Lnl2/f$a;", "N", "(Lrx/e;)Lnl2/f$a;", "O", "(Lrx/d6;)Lnl2/f$a;", "Lrx/db;", "Lrx/kb;", "F", "(Lrx/db;)Lrx/kb;", "Lrx/sa;", "Lrx/wb$a;", "G", "(Lrx/sa;)Lrx/wb$a;", "j", "(Lrx/t2$b;)Lke/l;", "i", "(Lrx/f$b;)Lke/l;", "z", "(Lrx/r5$c;)Lke/l;", "x", "(Lrx/r5$b;)Lke/l;", "J", "(Lrx/r5;)Lke/l;", "Lrx/r5$d;", "e", "(Lrx/r5$d;)Lke/l;", "C", "(Lkx/a$b;)Ljava/lang/Boolean;", "Ltx/a$c;", "K", "(Ltx/a$c;)Lkx/a$b;", "L", "(Ltx/b$b;)Lkx/a$b;", "Ltx/c$b;", "M", "(Ltx/c$b;)Lkx/a$b;", "Ltx/c$c;", "r", "(Ltx/c$c;)Lrx/d6;", "s", "(Lkx/a$d;)Lll2/a;", "Ltx/a$b;", "q", "(Ltx/a$b;)Lrx/d6;", "t", "(Ltx/a$b;)Lll2/a;", "Ltx/b$c;", "u", "(Ltx/b$c;)Lll2/a;", Defaults.ABLY_VERSION_PARAM, "(Ltx/c$c;)Lll2/a;", "Lrx/x5;", "n", "(Lrx/x5;)Lrx/sa;", "A", "(Lkx/a$d;)Lrx/wb$a;", "pricing_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: nl2.b */
/* loaded from: classes2.dex */
public final class C55409b {
    @NoTestCoverageGenerated
    /* renamed from: A */
    public static final PriceInsightsUIPrimaryButton.Action m172534A(@NotNull AndroidPriceInsightsTrackingViewQuery.PriceInsightsTrackingView priceInsightsTrackingView) {
        PriceInsightsDialog priceInsightsDialog;
        Intrinsics.checkNotNullParameter(priceInsightsTrackingView, "<this>");
        APIPriceInsightsTrackingView.TrackingDialog trackingDialog = priceInsightsTrackingView.getAPIPriceInsightsTrackingView().getTrackingDialog();
        if (trackingDialog == null || (priceInsightsDialog = trackingDialog.getPriceInsightsDialog()) == null) {
            return null;
        }
        return m172540G(priceInsightsDialog);
    }

    @NoTestCoverageGenerated
    /* renamed from: B */
    public static final APIClientSideErrorRepresentationDialog m172535B(@NotNull AndroidPriceInsightsTrackingViewQuery.Data data) {
        AndroidPriceInsightsTrackingViewQuery.PriceInsightsTrackingView priceInsightsTrackingView;
        APIPriceInsightsTrackingToggle aPIPriceInsightsTrackingToggleM172542I;
        APICreatePriceInsightsTrackingAction aPICreatePriceInsightsTrackingAction;
        APICreatePriceInsightsTrackingAction.ExistingTrackingDialog existingTrackingDialog;
        APIExistingTrackingDialog aPIExistingTrackingDialog;
        Object next;
        APIPriceInsightsDialogFooter.Action action;
        APIPriceInsightsExistingDialogButtonAction aPIPriceInsightsExistingDialogButtonAction;
        APIPriceInsightsExistingDialogButtonAction.ClientSideErrorRepresentationDialog clientSideErrorRepresentationDialog;
        Intrinsics.checkNotNullParameter(data, "<this>");
        AndroidPriceInsightsTrackingViewQuery.PriceInsights priceInsights = data.getPriceInsights();
        if (priceInsights != null && (priceInsightsTrackingView = priceInsights.getPriceInsightsTrackingView()) != null && (aPIPriceInsightsTrackingToggleM172542I = m172542I(priceInsightsTrackingView)) != null && (aPICreatePriceInsightsTrackingAction = aPIPriceInsightsTrackingToggleM172542I.getToggleOnAction().getAPICreatePriceInsightsTrackingAction()) != null && (existingTrackingDialog = aPICreatePriceInsightsTrackingAction.getExistingTrackingDialog()) != null && (aPIExistingTrackingDialog = existingTrackingDialog.getAPIExistingTrackingDialog()) != null) {
            Iterator<T> it = aPIExistingTrackingDialog.getDialogFooter().getAPIPriceInsightsDialogFooter().m208990a().iterator();
            while (true) {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
                if (m172538E((APIPriceInsightsDialogFooter.Button) next)) {
                    break;
                }
            }
            APIPriceInsightsDialogFooter.Button button = (APIPriceInsightsDialogFooter.Button) next;
            if (button != null && (action = button.getAction()) != null && (aPIPriceInsightsExistingDialogButtonAction = action.getAPIPriceInsightsExistingDialogButtonAction()) != null && (clientSideErrorRepresentationDialog = aPIPriceInsightsExistingDialogButtonAction.getClientSideErrorRepresentationDialog()) != null) {
                return clientSideErrorRepresentationDialog.getAPIClientSideErrorRepresentationDialog();
            }
        }
        return null;
    }

    @NoTestCoverageGenerated
    /* renamed from: C */
    public static final Boolean m172536C(AndroidPriceInsightsTrackingViewQuery.Data data) {
        AndroidPriceInsightsTrackingViewQuery.PriceInsights priceInsights;
        AndroidPriceInsightsTrackingViewQuery.PriceInsightsTrackingView priceInsightsTrackingView;
        APIPriceInsightsTrackingView aPIPriceInsightsTrackingView;
        APIPriceInsightsTrackingView.PriceTrackingToggle priceTrackingToggle;
        APIPriceInsightsTrackingToggle aPIPriceInsightsTrackingToggle;
        if (data == null || (priceInsights = data.getPriceInsights()) == null || (priceInsightsTrackingView = priceInsights.getPriceInsightsTrackingView()) == null || (aPIPriceInsightsTrackingView = priceInsightsTrackingView.getAPIPriceInsightsTrackingView()) == null || (priceTrackingToggle = aPIPriceInsightsTrackingView.getPriceTrackingToggle()) == null || (aPIPriceInsightsTrackingToggle = priceTrackingToggle.getAPIPriceInsightsTrackingToggle()) == null) {
            return null;
        }
        return Boolean.valueOf(aPIPriceInsightsTrackingToggle.getChecked());
    }

    @NoTestCoverageGenerated
    /* renamed from: D */
    public static final boolean m172537D(APIClientSideErrorRepresentationDialogFooter.Button button) {
        APIClientSideErrorRepresentationDialogFooter.Action action;
        APIClientSideErrorRepresentationDialogFooterButtonAction aPIClientSideErrorRepresentationDialogFooterButtonAction;
        zf0 actionType = (button == null || (action = button.getAction()) == null || (aPIClientSideErrorRepresentationDialogFooterButtonAction = action.getAPIClientSideErrorRepresentationDialogFooterButtonAction()) == null) ? null : aPIClientSideErrorRepresentationDialogFooterButtonAction.getActionType();
        return zf0.f207589i == actionType || zf0.f207588h == actionType || zf0.f207591k == actionType || zf0.f207590j == actionType;
    }

    @NoTestCoverageGenerated
    /* renamed from: E */
    public static final boolean m172538E(@NotNull APIPriceInsightsDialogFooter.Button button) {
        Intrinsics.checkNotNullParameter(button, "<this>");
        return Intrinsics.m123810e(ProfileCompletenessDataTransformerKt.PRIMARY_BUTTON_TYPE, button.get__typename());
    }

    @NoTestCoverageGenerated
    @NotNull
    /* renamed from: F */
    public static final PriceInsightsOptOutOperationData m172539F(@NotNull PriceInsightsOptOutDialogButtonAction priceInsightsOptOutDialogButtonAction) {
        Intrinsics.checkNotNullParameter(priceInsightsOptOutDialogButtonAction, "<this>");
        return priceInsightsOptOutDialogButtonAction.getOperationData().getPriceInsightsOptOutOperationData();
    }

    @NoTestCoverageGenerated
    /* renamed from: G */
    public static final PriceInsightsUIPrimaryButton.Action m172540G(@NotNull PriceInsightsDialog priceInsightsDialog) {
        Object next;
        PriceInsightsUIPrimaryButton priceInsightsUIPrimaryButton;
        Intrinsics.checkNotNullParameter(priceInsightsDialog, "<this>");
        Iterator<T> it = priceInsightsDialog.getFooter().getPriceInsightsTrackingDialogFooter().m208578a().iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            if (Intrinsics.m123810e(((PriceInsightsTrackingDialogFooter.Button) next).get__typename(), tu2.INSTANCE.m158784a().getName())) {
                break;
            }
        }
        PriceInsightsTrackingDialogFooter.Button button = (PriceInsightsTrackingDialogFooter.Button) next;
        if (button == null || (priceInsightsUIPrimaryButton = button.getPriceInsightsUIPrimaryButton()) == null) {
            return null;
        }
        return priceInsightsUIPrimaryButton.getAction();
    }

    @NoTestCoverageGenerated
    /* renamed from: H */
    public static final APIRetryTrackingDialog m172541H(@NotNull DisablePriceTrackingMutation.Data data) {
        Intrinsics.checkNotNullParameter(data, "<this>");
        APIPriceInsightsTrackingView.RetryTrackingDialog retryTrackingDialog = data.getDisablePriceTracking().getAPIPriceInsightsTrackingView().getRetryTrackingDialog();
        if (retryTrackingDialog != null) {
            return retryTrackingDialog.getAPIRetryTrackingDialog();
        }
        return null;
    }

    @NoTestCoverageGenerated
    /* renamed from: I */
    public static final APIPriceInsightsTrackingToggle m172542I(@NotNull AndroidPriceInsightsTrackingViewQuery.PriceInsightsTrackingView priceInsightsTrackingView) {
        Intrinsics.checkNotNullParameter(priceInsightsTrackingView, "<this>");
        APIPriceInsightsTrackingView.PriceTrackingToggle priceTrackingToggle = priceInsightsTrackingView.getAPIPriceInsightsTrackingView().getPriceTrackingToggle();
        if (priceTrackingToggle != null) {
            return priceTrackingToggle.getAPIPriceInsightsTrackingToggle();
        }
        return null;
    }

    @NoTestCoverageGenerated
    @NotNull
    /* renamed from: J */
    public static final ClientSideAnalytics m172543J(@NotNull APIPriceInsightsTrackingToggle aPIPriceInsightsTrackingToggle) {
        Intrinsics.checkNotNullParameter(aPIPriceInsightsTrackingToggle, "<this>");
        return aPIPriceInsightsTrackingToggle.getChecked() ? new ClientSideAnalytics("Flights Price Alert Impression On", "App.Flights.PriceAlert.Impression.On", vr0.f205001h) : new ClientSideAnalytics("Flights Price Alert Impression Off", "App.Flights.PriceAlert.Impression.Off", vr0.f205001h);
    }

    @NoTestCoverageGenerated
    /* renamed from: K */
    public static final AndroidPriceInsightsTrackingViewQuery.Data m172544K(CreatePriceTrackingMutation.Data data) {
        CreatePriceTrackingMutation.CreatePriceTracking createPriceTracking;
        APIPriceInsightsTrackingView aPIPriceInsightsTrackingView;
        if (data == null || (createPriceTracking = data.getCreatePriceTracking()) == null || (aPIPriceInsightsTrackingView = createPriceTracking.getAPIPriceInsightsTrackingView()) == null) {
            return null;
        }
        return new AndroidPriceInsightsTrackingViewQuery.Data(new AndroidPriceInsightsTrackingViewQuery.PriceInsights(new AndroidPriceInsightsTrackingViewQuery.PriceInsightsTrackingView("", aPIPriceInsightsTrackingView)));
    }

    @NoTestCoverageGenerated
    /* renamed from: L */
    public static final AndroidPriceInsightsTrackingViewQuery.Data m172545L(DisablePriceTrackingMutation.Data data) {
        DisablePriceTrackingMutation.DisablePriceTracking disablePriceTracking;
        APIPriceInsightsTrackingView aPIPriceInsightsTrackingView;
        if (data == null || (disablePriceTracking = data.getDisablePriceTracking()) == null || (aPIPriceInsightsTrackingView = disablePriceTracking.getAPIPriceInsightsTrackingView()) == null) {
            return null;
        }
        return new AndroidPriceInsightsTrackingViewQuery.Data(new AndroidPriceInsightsTrackingViewQuery.PriceInsights(new AndroidPriceInsightsTrackingViewQuery.PriceInsightsTrackingView("", aPIPriceInsightsTrackingView)));
    }

    @NoTestCoverageGenerated
    /* renamed from: M */
    public static final AndroidPriceInsightsTrackingViewQuery.Data m172546M(UpdatePriceTrackingMutation.Data data) {
        UpdatePriceTrackingMutation.UpdatePriceTracking updatePriceTracking;
        APIPriceInsightsTrackingView aPIPriceInsightsTrackingView;
        if (data == null || (updatePriceTracking = data.getUpdatePriceTracking()) == null || (aPIPriceInsightsTrackingView = updatePriceTracking.getAPIPriceInsightsTrackingView()) == null) {
            return null;
        }
        return new AndroidPriceInsightsTrackingViewQuery.Data(new AndroidPriceInsightsTrackingViewQuery.PriceInsights(new AndroidPriceInsightsTrackingViewQuery.PriceInsightsTrackingView("", aPIPriceInsightsTrackingView)));
    }

    @NoTestCoverageGenerated
    @NotNull
    /* renamed from: N */
    public static final ToggleRetryDialogOption.PriceInsightsDialogUiModel m172547N(@NotNull APIClientSideErrorRepresentationDialog aPIClientSideErrorRepresentationDialog) {
        Intrinsics.checkNotNullParameter(aPIClientSideErrorRepresentationDialog, "<this>");
        String heading = aPIClientSideErrorRepresentationDialog.getHeading();
        String paragraph = aPIClientSideErrorRepresentationDialog.getParagraph();
        List<APIClientSideErrorRepresentationDialogFooter.Button> listM208189a = aPIClientSideErrorRepresentationDialog.getDialogFooter().getAPIClientSideErrorRepresentationDialogFooter().m208189a();
        ArrayList arrayList = new ArrayList(C41064g.m123540y(listM208189a, 10));
        for (APIClientSideErrorRepresentationDialogFooter.Button button : listM208189a) {
            arrayList.add(new ToggleRetryDialogOption.PriceInsightsDialogUiModel.PriceInsightsButtonUiModel(button.getPrimary(), button.getDisabled(), button.getAccessibility(), m172557i(button), m172537D(button)));
        }
        APIClientSideErrorRepresentationDialog.DisplayAnalytics displayAnalytics = aPIClientSideErrorRepresentationDialog.getDisplayAnalytics();
        return new ToggleRetryDialogOption.PriceInsightsDialogUiModel(heading, paragraph, arrayList, displayAnalytics != null ? new ClientSideAnalytics(displayAnalytics.getEvent(), displayAnalytics.getReferrerId(), vr0.f205001h) : null);
    }

    @NoTestCoverageGenerated
    @NotNull
    /* renamed from: O */
    public static final ToggleRetryDialogOption.PriceInsightsDialogUiModel m172548O(@NotNull APIRetryTrackingDialog aPIRetryTrackingDialog) {
        Intrinsics.checkNotNullParameter(aPIRetryTrackingDialog, "<this>");
        String content = aPIRetryTrackingDialog.getContent();
        List<APIPriceInsightsDialogFooter.Button> listM208990a = aPIRetryTrackingDialog.getDialogFooter().getAPIPriceInsightsDialogFooter().m208990a();
        ArrayList arrayList = new ArrayList(C41064g.m123540y(listM208990a, 10));
        for (APIPriceInsightsDialogFooter.Button button : listM208990a) {
            arrayList.add(new ToggleRetryDialogOption.PriceInsightsDialogUiModel.PriceInsightsButtonUiModel(button.getPrimary(), button.getDisabled(), button.getAccessibility(), m172558j(button), m172538E(button)));
        }
        APIRetryTrackingDialog.DisplayAnalytics displayAnalytics = aPIRetryTrackingDialog.getDisplayAnalytics();
        return new ToggleRetryDialogOption.PriceInsightsDialogUiModel("", content, arrayList, displayAnalytics != null ? new ClientSideAnalytics(displayAnalytics.getEvent(), displayAnalytics.getReferrerId(), vr0.f205001h) : null);
    }

    @NoTestCoverageGenerated
    @NotNull
    /* renamed from: a */
    public static final ClientSideAnalytics m172549a(@NotNull APIPriceInsightsExistingDialogButtonAction aPIPriceInsightsExistingDialogButtonAction) {
        Intrinsics.checkNotNullParameter(aPIPriceInsightsExistingDialogButtonAction, "<this>");
        return new ClientSideAnalytics(aPIPriceInsightsExistingDialogButtonAction.getAnalytics().getLinkName(), aPIPriceInsightsExistingDialogButtonAction.getAnalytics().getReferrerId(), vr0.f205000g);
    }

    @NoTestCoverageGenerated
    /* renamed from: b */
    public static final ClientSideAnalytics m172550b(@NotNull APICreatePriceInsightsTrackingAction.ExistingTrackingDialog existingTrackingDialog) {
        Intrinsics.checkNotNullParameter(existingTrackingDialog, "<this>");
        APIExistingTrackingDialog.DisplayAnalytics displayAnalytics = existingTrackingDialog.getAPIExistingTrackingDialog().getDisplayAnalytics();
        if (displayAnalytics != null) {
            return new ClientSideAnalytics(displayAnalytics.getEvent(), displayAnalytics.getReferrerId(), vr0.f205001h);
        }
        return null;
    }

    @NoTestCoverageGenerated
    /* renamed from: c */
    public static final ClientSideAnalytics m172551c(@NotNull APICreatePriceInsightsTrackingAction.SystemNotificationPermissionsDisabledAction systemNotificationPermissionsDisabledAction) {
        Intrinsics.checkNotNullParameter(systemNotificationPermissionsDisabledAction, "<this>");
        APISystemNotificationPermissionsDisabledAction.DisplayAnalytics displayAnalytics = systemNotificationPermissionsDisabledAction.getAPISystemNotificationPermissionsDisabledAction().getDisplayAnalytics();
        if (displayAnalytics != null) {
            return new ClientSideAnalytics(displayAnalytics.getEvent(), displayAnalytics.getReferrerId(), vr0.f205001h);
        }
        return null;
    }

    @NoTestCoverageGenerated
    @NotNull
    /* renamed from: d */
    public static final ClientSideAnalytics m172552d(@NotNull APIPriceInsightsTrackingToggle.CheckedAnalytics checkedAnalytics) {
        Intrinsics.checkNotNullParameter(checkedAnalytics, "<this>");
        return new ClientSideAnalytics(checkedAnalytics.getLinkName(), checkedAnalytics.getReferrerId(), vr0.f205000g);
    }

    @NoTestCoverageGenerated
    @NotNull
    /* renamed from: e */
    public static final ClientSideAnalytics m172553e(@NotNull APIPriceInsightsTrackingToggle.UncheckedAnalytics uncheckedAnalytics) {
        Intrinsics.checkNotNullParameter(uncheckedAnalytics, "<this>");
        return new ClientSideAnalytics(uncheckedAnalytics.getLinkName(), uncheckedAnalytics.getReferrerId(), vr0.f205001h);
    }

    @NoTestCoverageGenerated
    @NotNull
    /* renamed from: f */
    public static final ClientSideAnalytics m172554f(@NotNull APICreatePriceInsightsTrackingAction aPICreatePriceInsightsTrackingAction) {
        Intrinsics.checkNotNullParameter(aPICreatePriceInsightsTrackingAction, "<this>");
        APIClientAnalytics aPIClientAnalytics = aPICreatePriceInsightsTrackingAction.getAnalytics().getAPIClientAnalytics();
        return new ClientSideAnalytics(aPIClientAnalytics.getLinkName(), aPIClientAnalytics.getReferrerId(), vr0.f205000g);
    }

    @NoTestCoverageGenerated
    @NotNull
    /* renamed from: g */
    public static final ClientSideAnalytics m172555g(@NotNull APIValidateTravelerLoggedInAction aPIValidateTravelerLoggedInAction) {
        Intrinsics.checkNotNullParameter(aPIValidateTravelerLoggedInAction, "<this>");
        APIClientAnalytics aPIClientAnalytics = aPIValidateTravelerLoggedInAction.getAnalytics().getAPIClientAnalytics();
        return new ClientSideAnalytics(aPIClientAnalytics.getLinkName(), aPIClientAnalytics.getReferrerId(), vr0.f205000g);
    }

    @NoTestCoverageGenerated
    /* renamed from: h */
    public static final APICreatePriceInsightsTrackingAction m172556h(@NotNull AndroidPriceInsightsTrackingViewQuery.PriceInsightsTrackingView priceInsightsTrackingView) {
        APIPriceInsightsTrackingToggle.ToggleOnAction toggleOnAction;
        Intrinsics.checkNotNullParameter(priceInsightsTrackingView, "<this>");
        APIPriceInsightsTrackingToggle aPIPriceInsightsTrackingToggleM172542I = m172542I(priceInsightsTrackingView);
        if (aPIPriceInsightsTrackingToggleM172542I == null || (toggleOnAction = aPIPriceInsightsTrackingToggleM172542I.getToggleOnAction()) == null) {
            return null;
        }
        return toggleOnAction.getAPICreatePriceInsightsTrackingAction();
    }

    @NoTestCoverageGenerated
    /* renamed from: i */
    public static final ClientSideAnalytics m172557i(@NotNull APIClientSideErrorRepresentationDialogFooter.Button button) {
        Intrinsics.checkNotNullParameter(button, "<this>");
        APIClientSideErrorRepresentationDialogFooterButtonAction.Analytics analytics = button.getAction().getAPIClientSideErrorRepresentationDialogFooterButtonAction().getAnalytics();
        if (analytics == null) {
            return null;
        }
        APIClientAnalytics aPIClientAnalytics = analytics.getAPIClientAnalytics();
        return new ClientSideAnalytics(aPIClientAnalytics.getLinkName(), aPIClientAnalytics.getReferrerId(), vr0.f205000g);
    }

    /* renamed from: j */
    public static final ClientSideAnalytics m172558j(APIPriceInsightsDialogFooter.Button button) {
        APIPriceInsightsRetryDialogButtonAction aPIPriceInsightsRetryDialogButtonAction;
        APIPriceInsightsExistingDialogButtonAction aPIPriceInsightsExistingDialogButtonAction;
        ClientSideAnalytics clientSideAnalyticsM172549a;
        APIPriceInsightsDialogFooter.Action action = button.getAction();
        if (action != null && (aPIPriceInsightsExistingDialogButtonAction = action.getAPIPriceInsightsExistingDialogButtonAction()) != null && (clientSideAnalyticsM172549a = m172549a(aPIPriceInsightsExistingDialogButtonAction)) != null) {
            return clientSideAnalyticsM172549a;
        }
        APIPriceInsightsDialogFooter.Action action2 = button.getAction();
        if (action2 == null || (aPIPriceInsightsRetryDialogButtonAction = action2.getAPIPriceInsightsRetryDialogButtonAction()) == null) {
            return null;
        }
        APIClientAnalytics aPIClientAnalytics = aPIPriceInsightsRetryDialogButtonAction.getAnalytics().getAPIClientAnalytics();
        return new ClientSideAnalytics(aPIClientAnalytics.getLinkName(), aPIClientAnalytics.getReferrerId(), vr0.f205000g);
    }

    @NoTestCoverageGenerated
    /* renamed from: k */
    public static final APIClientSideErrorRepresentationDialog m172559k(@NotNull AndroidPriceInsightsTrackingViewQuery.Data data) {
        AndroidPriceInsightsTrackingViewQuery.PriceInsightsTrackingView priceInsightsTrackingView;
        APIPriceInsightsTrackingToggle aPIPriceInsightsTrackingToggleM172542I;
        APICreatePriceInsightsTrackingAction aPICreatePriceInsightsTrackingAction;
        APICreatePriceInsightsTrackingAction.ClientSideErrorRepresentationDialog clientSideErrorRepresentationDialog;
        Intrinsics.checkNotNullParameter(data, "<this>");
        AndroidPriceInsightsTrackingViewQuery.PriceInsights priceInsights = data.getPriceInsights();
        if (priceInsights == null || (priceInsightsTrackingView = priceInsights.getPriceInsightsTrackingView()) == null || (aPIPriceInsightsTrackingToggleM172542I = m172542I(priceInsightsTrackingView)) == null || (aPICreatePriceInsightsTrackingAction = aPIPriceInsightsTrackingToggleM172542I.getToggleOnAction().getAPICreatePriceInsightsTrackingAction()) == null || (clientSideErrorRepresentationDialog = aPICreatePriceInsightsTrackingAction.getClientSideErrorRepresentationDialog()) == null) {
            return null;
        }
        return clientSideErrorRepresentationDialog.getAPIClientSideErrorRepresentationDialog();
    }

    @NoTestCoverageGenerated
    /* renamed from: l */
    public static final APIClientSideErrorRepresentationDialog m172560l(@NotNull AndroidPriceInsightsTrackingViewQuery.Data data) {
        AndroidPriceInsightsTrackingViewQuery.PriceInsightsTrackingView priceInsightsTrackingView;
        APIPriceInsightsTrackingToggle aPIPriceInsightsTrackingToggleM172542I;
        APIPriceInsightsTrackingToggle.ToggleOffAction toggleOffAction;
        APIPriceInsightsToggleOffAction aPIPriceInsightsToggleOffAction;
        APIPriceInsightsToggleOffAction.ClientSideErrorRepresentationDialog clientSideErrorRepresentationDialog;
        Intrinsics.checkNotNullParameter(data, "<this>");
        AndroidPriceInsightsTrackingViewQuery.PriceInsights priceInsights = data.getPriceInsights();
        if (priceInsights == null || (priceInsightsTrackingView = priceInsights.getPriceInsightsTrackingView()) == null || (aPIPriceInsightsTrackingToggleM172542I = m172542I(priceInsightsTrackingView)) == null || (toggleOffAction = aPIPriceInsightsTrackingToggleM172542I.getToggleOffAction()) == null || (aPIPriceInsightsToggleOffAction = toggleOffAction.getAPIPriceInsightsToggleOffAction()) == null || (clientSideErrorRepresentationDialog = aPIPriceInsightsToggleOffAction.getClientSideErrorRepresentationDialog()) == null) {
            return null;
        }
        return clientSideErrorRepresentationDialog.getAPIClientSideErrorRepresentationDialog();
    }

    @NoTestCoverageGenerated
    /* renamed from: m */
    public static final APIClientSideErrorRepresentationDialog m172561m(@NotNull AndroidPriceInsightsTrackingViewQuery.Data data) {
        AndroidPriceInsightsTrackingViewQuery.PriceInsightsTrackingView priceInsightsTrackingView;
        APIPriceInsightsTrackingView aPIPriceInsightsTrackingView;
        APIPriceInsightsTrackingView.TrackingDialog trackingDialog;
        PriceInsightsDialog priceInsightsDialog;
        PriceInsightsUIPrimaryButton.Action actionM172540G;
        PriceInsightsOptOutDialogButtonAction priceInsightsOptOutDialogButtonAction;
        PriceInsightsOptOutDialogButtonAction.ClientSideErrorRepresentationDialog clientSideErrorRepresentationDialog;
        Intrinsics.checkNotNullParameter(data, "<this>");
        AndroidPriceInsightsTrackingViewQuery.PriceInsights priceInsights = data.getPriceInsights();
        if (priceInsights == null || (priceInsightsTrackingView = priceInsights.getPriceInsightsTrackingView()) == null || (aPIPriceInsightsTrackingView = priceInsightsTrackingView.getAPIPriceInsightsTrackingView()) == null || (trackingDialog = aPIPriceInsightsTrackingView.getTrackingDialog()) == null || (priceInsightsDialog = trackingDialog.getPriceInsightsDialog()) == null || (actionM172540G = m172540G(priceInsightsDialog)) == null || (priceInsightsOptOutDialogButtonAction = actionM172540G.getPriceInsightsOptOutDialogButtonAction()) == null || (clientSideErrorRepresentationDialog = priceInsightsOptOutDialogButtonAction.getClientSideErrorRepresentationDialog()) == null) {
            return null;
        }
        return clientSideErrorRepresentationDialog.getAPIClientSideErrorRepresentationDialog();
    }

    @NoTestCoverageGenerated
    /* renamed from: n */
    public static final PriceInsightsDialog m172562n(@NotNull APIPriceInsightsTrackingView aPIPriceInsightsTrackingView) {
        Intrinsics.checkNotNullParameter(aPIPriceInsightsTrackingView, "<this>");
        APIPriceInsightsTrackingView.TrackingDialog trackingDialog = aPIPriceInsightsTrackingView.getTrackingDialog();
        if (trackingDialog != null) {
            return trackingDialog.getPriceInsightsDialog();
        }
        return null;
    }

    @NoTestCoverageGenerated
    /* renamed from: o */
    public static final PriceInsightsEGDSToastData m172563o(@NotNull DisablePriceTrackingMutation.Data data) {
        PriceInsightsTrackingToast priceInsightsTrackingToast;
        Intrinsics.checkNotNullParameter(data, "<this>");
        APIPriceInsightsTrackingView.PriceInsightsTrackingToast priceInsightsTrackingToast2 = data.getDisablePriceTracking().getAPIPriceInsightsTrackingView().getPriceInsightsTrackingToast();
        if (priceInsightsTrackingToast2 == null || (priceInsightsTrackingToast = priceInsightsTrackingToast2.getPriceInsightsTrackingToast()) == null) {
            return null;
        }
        return C44341b.m139660a(priceInsightsTrackingToast);
    }

    @NoTestCoverageGenerated
    /* renamed from: p */
    public static final AndroidPriceInsightsTrackingViewQuery.PriceInsightsTrackingView m172564p(@NotNull AndroidPriceInsightsTrackingViewQuery.Data data) {
        Intrinsics.checkNotNullParameter(data, "<this>");
        AndroidPriceInsightsTrackingViewQuery.PriceInsights priceInsights = data.getPriceInsights();
        if (priceInsights != null) {
            return priceInsights.getPriceInsightsTrackingView();
        }
        return null;
    }

    @NoTestCoverageGenerated
    /* renamed from: q */
    public static final APIRetryTrackingDialog m172565q(@NotNull CreatePriceTrackingMutation.CreatePriceTracking createPriceTracking) {
        Intrinsics.checkNotNullParameter(createPriceTracking, "<this>");
        APIPriceInsightsTrackingView.RetryTrackingDialog retryTrackingDialog = createPriceTracking.getAPIPriceInsightsTrackingView().getRetryTrackingDialog();
        if (retryTrackingDialog != null) {
            return retryTrackingDialog.getAPIRetryTrackingDialog();
        }
        return null;
    }

    @NoTestCoverageGenerated
    /* renamed from: r */
    public static final APIRetryTrackingDialog m172566r(UpdatePriceTrackingMutation.UpdatePriceTracking updatePriceTracking) {
        APIPriceInsightsTrackingView aPIPriceInsightsTrackingView;
        APIPriceInsightsTrackingView.RetryTrackingDialog retryTrackingDialog;
        if (updatePriceTracking == null || (aPIPriceInsightsTrackingView = updatePriceTracking.getAPIPriceInsightsTrackingView()) == null || (retryTrackingDialog = aPIPriceInsightsTrackingView.getRetryTrackingDialog()) == null) {
            return null;
        }
        return retryTrackingDialog.getAPIRetryTrackingDialog();
    }

    @NoTestCoverageGenerated
    /* renamed from: s */
    public static final PriceInsightsEGDSToastData m172567s(@NotNull AndroidPriceInsightsTrackingViewQuery.PriceInsightsTrackingView priceInsightsTrackingView) {
        PriceInsightsTrackingToast priceInsightsTrackingToast;
        Intrinsics.checkNotNullParameter(priceInsightsTrackingView, "<this>");
        APIPriceInsightsTrackingView.PriceInsightsTrackingToast priceInsightsTrackingToast2 = priceInsightsTrackingView.getAPIPriceInsightsTrackingView().getPriceInsightsTrackingToast();
        if (priceInsightsTrackingToast2 == null || (priceInsightsTrackingToast = priceInsightsTrackingToast2.getPriceInsightsTrackingToast()) == null) {
            return null;
        }
        return C44341b.m139660a(priceInsightsTrackingToast);
    }

    @NoTestCoverageGenerated
    /* renamed from: t */
    public static final PriceInsightsEGDSToastData m172568t(@NotNull CreatePriceTrackingMutation.CreatePriceTracking createPriceTracking) {
        PriceInsightsTrackingToast priceInsightsTrackingToast;
        Intrinsics.checkNotNullParameter(createPriceTracking, "<this>");
        APIPriceInsightsTrackingView.PriceInsightsTrackingToast priceInsightsTrackingToast2 = createPriceTracking.getAPIPriceInsightsTrackingView().getPriceInsightsTrackingToast();
        if (priceInsightsTrackingToast2 == null || (priceInsightsTrackingToast = priceInsightsTrackingToast2.getPriceInsightsTrackingToast()) == null) {
            return null;
        }
        return C44341b.m139660a(priceInsightsTrackingToast);
    }

    @NoTestCoverageGenerated
    /* renamed from: u */
    public static final PriceInsightsEGDSToastData m172569u(DisablePriceTrackingMutation.DisablePriceTracking disablePriceTracking) {
        APIPriceInsightsTrackingView aPIPriceInsightsTrackingView;
        APIPriceInsightsTrackingView.PriceInsightsTrackingToast priceInsightsTrackingToast;
        PriceInsightsTrackingToast priceInsightsTrackingToast2;
        if (disablePriceTracking == null || (aPIPriceInsightsTrackingView = disablePriceTracking.getAPIPriceInsightsTrackingView()) == null || (priceInsightsTrackingToast = aPIPriceInsightsTrackingView.getPriceInsightsTrackingToast()) == null || (priceInsightsTrackingToast2 = priceInsightsTrackingToast.getPriceInsightsTrackingToast()) == null) {
            return null;
        }
        return C44341b.m139660a(priceInsightsTrackingToast2);
    }

    @NoTestCoverageGenerated
    /* renamed from: v */
    public static final PriceInsightsEGDSToastData m172570v(UpdatePriceTrackingMutation.UpdatePriceTracking updatePriceTracking) {
        APIPriceInsightsTrackingView aPIPriceInsightsTrackingView;
        APIPriceInsightsTrackingView.PriceInsightsTrackingToast priceInsightsTrackingToast;
        PriceInsightsTrackingToast priceInsightsTrackingToast2;
        if (updatePriceTracking == null || (aPIPriceInsightsTrackingView = updatePriceTracking.getAPIPriceInsightsTrackingView()) == null || (priceInsightsTrackingToast = aPIPriceInsightsTrackingView.getPriceInsightsTrackingToast()) == null || (priceInsightsTrackingToast2 = priceInsightsTrackingToast.getPriceInsightsTrackingToast()) == null) {
            return null;
        }
        return C44341b.m139660a(priceInsightsTrackingToast2);
    }

    @NoTestCoverageGenerated
    /* renamed from: w */
    public static final APIPriceInsightsTrackingToggle.ToggleOffAction m172571w(@NotNull AndroidPriceInsightsTrackingViewQuery.PriceInsightsTrackingView priceInsightsTrackingView) {
        APIPriceInsightsTrackingToggle aPIPriceInsightsTrackingToggle;
        Intrinsics.checkNotNullParameter(priceInsightsTrackingView, "<this>");
        APIPriceInsightsTrackingView.PriceTrackingToggle priceTrackingToggle = priceInsightsTrackingView.getAPIPriceInsightsTrackingView().getPriceTrackingToggle();
        if (priceTrackingToggle == null || (aPIPriceInsightsTrackingToggle = priceTrackingToggle.getAPIPriceInsightsTrackingToggle()) == null) {
            return null;
        }
        return aPIPriceInsightsTrackingToggle.getToggleOffAction();
    }

    @NoTestCoverageGenerated
    @NotNull
    /* renamed from: x */
    public static final ClientSideAnalytics m172572x(@NotNull APIPriceInsightsTrackingToggle.ToggleOffAction toggleOffAction) {
        Intrinsics.checkNotNullParameter(toggleOffAction, "<this>");
        APIClientAnalytics aPIClientAnalytics = toggleOffAction.getAPIPriceInsightsToggleOffAction().getAnalytics().getAPIClientAnalytics();
        return new ClientSideAnalytics(aPIClientAnalytics.getLinkName(), aPIClientAnalytics.getReferrerId(), vr0.f205000g);
    }

    @NoTestCoverageGenerated
    /* renamed from: y */
    public static final APIPriceInsightsTrackingToggle.ToggleOnAction m172573y(@NotNull AndroidPriceInsightsTrackingViewQuery.PriceInsightsTrackingView priceInsightsTrackingView) {
        APIPriceInsightsTrackingToggle aPIPriceInsightsTrackingToggle;
        Intrinsics.checkNotNullParameter(priceInsightsTrackingView, "<this>");
        APIPriceInsightsTrackingView.PriceTrackingToggle priceTrackingToggle = priceInsightsTrackingView.getAPIPriceInsightsTrackingView().getPriceTrackingToggle();
        if (priceTrackingToggle == null || (aPIPriceInsightsTrackingToggle = priceTrackingToggle.getAPIPriceInsightsTrackingToggle()) == null) {
            return null;
        }
        return aPIPriceInsightsTrackingToggle.getToggleOnAction();
    }

    @NoTestCoverageGenerated
    /* renamed from: z */
    public static final ClientSideAnalytics m172574z(@NotNull APIPriceInsightsTrackingToggle.ToggleOnAction toggleOnAction) {
        ClientSideAnalytics clientSideAnalyticsM172554f;
        Intrinsics.checkNotNullParameter(toggleOnAction, "<this>");
        APICreatePriceInsightsTrackingAction aPICreatePriceInsightsTrackingAction = toggleOnAction.getAPICreatePriceInsightsTrackingAction();
        if (aPICreatePriceInsightsTrackingAction != null && (clientSideAnalyticsM172554f = m172554f(aPICreatePriceInsightsTrackingAction)) != null) {
            return clientSideAnalyticsM172554f;
        }
        APIValidateTravelerLoggedInAction aPIValidateTravelerLoggedInAction = toggleOnAction.getAPIValidateTravelerLoggedInAction();
        if (aPIValidateTravelerLoggedInAction != null) {
            return m172555g(aPIValidateTravelerLoggedInAction);
        }
        return null;
    }
}
