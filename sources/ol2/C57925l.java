package ol2;

import androidx.view.AbstractC4086d1;
import androidx.view.C4089e1;
import aw3.C5608k;
import aw3.C5609k0;
import aw3.C5629u0;
import aw3.InterfaceC5595d0;
import aw3.InterfaceC5597e0;
import aw3.InterfaceC5605i0;
import aw3.InterfaceC5606j;
import aw3.InterfaceC5617o0;
import aw3.InterfaceC5625s0;
import com.expedia.bookings.utils.Constants;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.GraphQLAction;
import com.p063eg.clickstream.schema_v5.Event;
import du3.C23268a;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import kotlin.C73846c;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.C41063f;
import kotlin.collections.C41064g;
import kotlin.collections.C41077t;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import ll2.PriceInsightsEGDSToastData;
import ma.AbstractC46506w0;
import md0.ContextInput;
import md0.FlightSearchCriteriaInput;
import md0.PriceInsightsDeepLinkQueryParamInput;
import md0.PriceInsightsDisableMutationDataInput;
import md0.PriceInsightsSearchContextInput;
import md0.PriceInsightsUpdateMutationDataInput;
import md0.SelectedValueInput;
import md0.ShoppingSearchCriteriaInput;
import md0.cu2;
import md0.mf2;
import nl2.C55409b;
import nl2.EnumC55408a;
import nl2.ToggleRetryDialogOption;
import org.jetbrains.annotations.NotNull;
import p392kx.AndroidPriceInsightsTrackingViewQuery;
import p587rx.APIClientSideErrorRepresentationDialog;
import p587rx.APICreatePriceInsightsTrackingAction;
import p587rx.APIPriceInsightsExistingDialogButtonAction;
import p587rx.APIPriceInsightsToggleActionData;
import p587rx.APIPriceInsightsToggleOffAction;
import p587rx.APIRetryTrackingDialog;
import p587rx.PriceInsightsOptOutDialogButtonAction;
import p587rx.PriceInsightsUIPrimaryButton;
import p624tx.CreatePriceTrackingMutation;
import p624tx.DisablePriceTrackingMutation;
import p624tx.UpdatePriceTrackingMutation;
import pz2.InterfaceC61717d;
import tz2.AbstractC74583o;
import tz2.InterfaceC74590v;
import uz2.AbstractC76863d;
import uz2.InterfaceC76873n;
import vz2.AbstractC78634e;
import w12.EnumC78671a;
import xv3.C84086k;
import xv3.InterfaceC84103o0;

/* compiled from: PriceInsightsToggleViewModel.kt */
@Metadata(m122959d1 = {"\u0000\u0088\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0016\b\u0017\u0018\u0000 \u0091\u00012\u00020\u0001:\u0002\u0092\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u001f\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\b\u0010\tJP\u0010\u0016\u001a\u00020\u00122\u0006\u0010\u000b\u001a\u00020\n2'\u0010\u0013\u001a#\u0012\u0019\u0012\u0017\u0012\u0004\u0012\u00020\u000e0\r¢\u0006\f\b\u000f\u0012\b\b\u0010\u0012\u0004\b\b(\u0011\u0012\u0004\u0012\u00020\u00120\f2\u000e\b\u0002\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00120\u0014H\u0002¢\u0006\u0004\b\u0016\u0010\u0017JP\u0010\u001a\u001a\u00020\u00122\u0006\u0010\u000b\u001a\u00020\u00182'\u0010\u0013\u001a#\u0012\u0019\u0012\u0017\u0012\u0004\u0012\u00020\u00190\r¢\u0006\f\b\u000f\u0012\b\b\u0010\u0012\u0004\b\b(\u0011\u0012\u0004\u0012\u00020\u00120\f2\u000e\b\u0002\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00120\u0014H\u0002¢\u0006\u0004\b\u001a\u0010\u001bJP\u0010\u001e\u001a\u00020\u00122\u0006\u0010\u000b\u001a\u00020\u001c2'\u0010\u0013\u001a#\u0012\u0019\u0012\u0017\u0012\u0004\u0012\u00020\u001d0\r¢\u0006\f\b\u000f\u0012\b\b\u0010\u0012\u0004\b\b(\u0011\u0012\u0004\u0012\u00020\u00120\f2\u000e\b\u0002\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00120\u0014H\u0002¢\u0006\u0004\b\u001e\u0010\u001fJ\u0017\u0010\"\u001a\u00020\u00122\u0006\u0010!\u001a\u00020 H\u0002¢\u0006\u0004\b\"\u0010#J)\u0010)\u001a\u0004\u0018\u00010(2\n\b\u0002\u0010%\u001a\u0004\u0018\u00010$2\n\b\u0002\u0010'\u001a\u0004\u0018\u00010&H\u0002¢\u0006\u0004\b)\u0010*J5\u00105\u001a\u00020\u00122\u0006\u0010,\u001a\u00020+2\u0006\u0010.\u001a\u00020-2\u0006\u00100\u001a\u00020/2\u0006\u00102\u001a\u0002012\u0006\u00104\u001a\u000203¢\u0006\u0004\b5\u00106J'\u0010;\u001a\u00020\u00122\u0006\u00108\u001a\u0002072\u0006\u00109\u001a\u00020\u00042\b\b\u0002\u0010:\u001a\u00020\u0004¢\u0006\u0004\b;\u0010<J\r\u0010=\u001a\u00020\u0012¢\u0006\u0004\b=\u0010\u0003J\r\u0010>\u001a\u00020\u0012¢\u0006\u0004\b>\u0010\u0003J\r\u0010?\u001a\u00020\u0012¢\u0006\u0004\b?\u0010\u0003J\r\u0010@\u001a\u00020\u0012¢\u0006\u0004\b@\u0010\u0003J\u0015\u0010B\u001a\u00020\u00122\u0006\u0010A\u001a\u00020\u0004¢\u0006\u0004\bB\u0010CJ\u0019\u0010F\u001a\u00020\u00122\n\b\u0002\u0010E\u001a\u0004\u0018\u00010D¢\u0006\u0004\bF\u0010GJ\u0015\u0010I\u001a\u00020\u00122\u0006\u0010E\u001a\u00020H¢\u0006\u0004\bI\u0010JJ\u0019\u0010L\u001a\u00020\u00122\n\b\u0002\u0010E\u001a\u0004\u0018\u00010K¢\u0006\u0004\bL\u0010MJ\u0019\u0010O\u001a\u00020\u00122\n\b\u0002\u0010E\u001a\u0004\u0018\u00010N¢\u0006\u0004\bO\u0010PJ\r\u0010Q\u001a\u00020\u0012¢\u0006\u0004\bQ\u0010\u0003J\r\u0010R\u001a\u00020\u0012¢\u0006\u0004\bR\u0010\u0003J\u001d\u0010U\u001a\u00020\u00122\u0006\u0010S\u001a\u00020\u00042\u0006\u0010T\u001a\u00020\u0004¢\u0006\u0004\bU\u0010VJ\r\u0010W\u001a\u00020\u0012¢\u0006\u0004\bW\u0010\u0003J\u0015\u0010Z\u001a\u00020\u00122\u0006\u0010Y\u001a\u00020X¢\u0006\u0004\bZ\u0010[J#\u0010`\u001a\u00020\u00122\u0014\u0010_\u001a\u0010\u0012\u0004\u0012\u00020]\u0012\u0006\u0012\u0004\u0018\u00010^0\\¢\u0006\u0004\b`\u0010aR\u001d\u0010c\u001a\b\u0012\u0004\u0012\u00020\u00040b8\u0006¢\u0006\f\n\u0004\bc\u0010d\u001a\u0004\be\u0010fR\u001d\u0010g\u001a\b\u0012\u0004\u0012\u00020\u00040b8\u0006¢\u0006\f\n\u0004\bg\u0010d\u001a\u0004\bh\u0010fR\"\u0010j\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020i\u0018\u00010\r0b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bj\u0010dR%\u0010l\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020i\u0018\u00010\r0k8\u0006¢\u0006\f\n\u0004\bl\u0010m\u001a\u0004\bn\u0010oR\u001a\u0010p\u001a\b\u0012\u0004\u0012\u00020\u00040b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bp\u0010dR\u001d\u0010q\u001a\b\u0012\u0004\u0012\u00020\u00040k8\u0006¢\u0006\f\n\u0004\bq\u0010m\u001a\u0004\br\u0010oR\u001c\u0010t\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010s0b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bt\u0010dR\u001f\u0010u\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010s0k8\u0006¢\u0006\f\n\u0004\bu\u0010m\u001a\u0004\bv\u0010oR\u001c\u0010w\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00040b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bw\u0010dR\u001f\u0010x\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00040k8\u0006¢\u0006\f\n\u0004\bx\u0010m\u001a\u0004\by\u0010oR\u001c\u0010{\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010 0z8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b{\u0010|R!\u0010~\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010 0}8\u0006¢\u0006\u000e\n\u0004\b~\u0010\u007f\u001a\u0006\b\u0080\u0001\u0010\u0081\u0001R*\u0010\u0082\u0001\u001a\u0016\u0012\u0012\u0012\u0010\u0012\u0004\u0012\u00020]\u0012\u0006\u0012\u0004\u0018\u00010^0\\0b8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\u0082\u0001\u0010dR,\u0010_\u001a\u0016\u0012\u0012\u0012\u0010\u0012\u0004\u0012\u00020]\u0012\u0006\u0012\u0004\u0018\u00010^0\\0k8\u0006¢\u0006\r\n\u0004\b_\u0010m\u001a\u0005\b\u0083\u0001\u0010oR\u001c\u0010\u0084\u0001\u001a\b\u0012\u0004\u0012\u00020\u00040b8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\u0084\u0001\u0010dR \u0010\u0085\u0001\u001a\b\u0012\u0004\u0012\u00020\u00040k8\u0006¢\u0006\u000e\n\u0005\b\u0085\u0001\u0010m\u001a\u0005\b\u0086\u0001\u0010oR\u0019\u0010,\u001a\u0004\u0018\u00010+8\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b,\u0010\u0087\u0001R\u0019\u00100\u001a\u0004\u0018\u00010/8\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b0\u0010\u0088\u0001R\u0019\u0010.\u001a\u0004\u0018\u00010-8\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b.\u0010\u0089\u0001R\u0019\u00102\u001a\u0004\u0018\u0001018\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b2\u0010\u008a\u0001R\u001b\u0010\u008b\u0001\u001a\u0004\u0018\u00010X8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u008b\u0001\u0010\u008c\u0001R\u0019\u00104\u001a\u0004\u0018\u0001038\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b4\u0010\u008d\u0001R\u0019\u0010\u008e\u0001\u001a\u00020\u00048\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u008e\u0001\u0010\u008f\u0001R\u0019\u0010\u0090\u0001\u001a\u00020\u00048\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0090\u0001\u0010\u008f\u0001¨\u0006\u0093\u0001"}, m122960d2 = {"Lol2/l;", "Landroidx/lifecycle/d1;", "<init>", "()V", "", "externalOptInCompleted", "", "Lmd0/mt2;", "getDeeplinkFromSearchContext", "(Z)Ljava/util/List;", "Ltx/a;", "mutation", "Lkotlin/Function1;", "Luz2/d;", "Ltx/a$c;", "Lkotlin/ParameterName;", "name", "result", "", "onSuccess", "Lkotlin/Function0;", "onError", "requestCreateSubscription", "(Ltx/a;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;)V", "Ltx/b;", "Ltx/b$b;", "requestDeleteSubscription", "(Ltx/b;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;)V", "Ltx/c;", "Ltx/c$b;", "requestUpdateSubscription", "(Ltx/c;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;)V", "Lll2/a;", "priceInsightsEGDSToastData", "notifyToastUpdate", "(Lll2/a;)V", "Lrx/d6;", "apiRetryTrackingDialog", "Lrx/e;", "clientSideErrorRepresentationDialog", "Lnl2/f$a;", "getDialogModel", "(Lrx/d6;Lrx/e;)Lnl2/f$a;", "Luz2/n;", "sharedUIRepo", "Lmd0/u40;", "contextInput", "Lmd0/eu2;", "searchContext", "Ltz2/v;", "tracking", "Ltz2/o;", "experiment", "init", "(Luz2/n;Lmd0/u40;Lmd0/eu2;Ltz2/v;Ltz2/o;)V", "Lvz2/e;", "batching", "allowPartialSuccess", "refreshAfterSignIn", "getTrackingViewQueryResponse", "(Lvz2/e;ZZ)V", "checkExternalAutoOptIn", "resetAutoSubscribe", "resetExternalAutoOptIn", "resetExternalOptIn", "enabled", "enableToggleUI", "(Z)V", "Lrx/q;", "action", "createSubscription", "(Lrx/q;)V", "Lrx/wb$a;", "deleteEmailSubscription", "(Lrx/wb$a;)V", "Lrx/n5;", "deleteSubscription", "(Lrx/n5;)V", "Lrx/x2;", "updateSubscription", "(Lrx/x2;)V", "onRetryDialogDismissed", "resetToastState", "isCardLoaded", "isToggleLoaded", "toggleComponentVisibility", "(ZZ)V", "resetComponentVisibility", "Lrx/l5;", "apiPriceInsightsToggleActionData", "setToggleActionData", "(Lrx/l5;)V", "", "", "", GraphQLAction.JSON_PROPERTY_EXTENSIONS, "setExtensions", "(Ljava/util/Map;)V", "Law3/e0;", "autoSubscribeStateFlow", "Law3/e0;", "getAutoSubscribeStateFlow", "()Law3/e0;", "externalAutoOptInFlow", "getExternalAutoOptInFlow", "Lkx/a$b;", "_toggleTrackingViewResponse", "Law3/s0;", "toggleTrackingViewResponse", "Law3/s0;", "getToggleTrackingViewResponse", "()Law3/s0;", "_uiStateEnabled", "uiStateEnabled", "getUiStateEnabled", "Lnl2/f;", "_toggleRetryDialogOption", "toggleRetryDialogOption", "getToggleRetryDialogOption", "_toggleState", "toggleState", "getToggleState", "Law3/d0;", "_toastState", "Law3/d0;", "Law3/i0;", "toastState", "Law3/i0;", "getToastState", "()Law3/i0;", "_extensions", "getExtensions", "_shouldShowComponent", "shouldShowComponent", "getShouldShowComponent", "Luz2/n;", "Lmd0/eu2;", "Lmd0/u40;", "Ltz2/v;", "toggleActionData", "Lrx/l5;", "Ltz2/o;", "externalOptInPending", "Z", "initialFetchCompleted", "Companion", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "pricing_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: ol2.l */
/* loaded from: classes2.dex */
public class C57925l extends AbstractC4086d1 {

    @NotNull
    private static final String DEEPLINK_KEY_SOURCE = "src";

    @NotNull
    private final InterfaceC5597e0<Map<String, Object>> _extensions;

    @NotNull
    private final InterfaceC5597e0<Boolean> _shouldShowComponent;

    @NotNull
    private final InterfaceC5595d0<PriceInsightsEGDSToastData> _toastState;

    @NotNull
    private final InterfaceC5597e0<ToggleRetryDialogOption> _toggleRetryDialogOption;

    @NotNull
    private final InterfaceC5597e0<Boolean> _toggleState;

    @NotNull
    private final InterfaceC5597e0<AbstractC76863d<AndroidPriceInsightsTrackingViewQuery.Data>> _toggleTrackingViewResponse;

    @NotNull
    private final InterfaceC5597e0<Boolean> _uiStateEnabled;

    @NotNull
    private final InterfaceC5597e0<Boolean> autoSubscribeStateFlow;
    private ContextInput contextInput;
    private AbstractC74583o experiment;

    @NotNull
    private final InterfaceC5625s0<Map<String, Object>> extensions;

    @NotNull
    private final InterfaceC5597e0<Boolean> externalAutoOptInFlow;
    private boolean externalOptInPending;
    private boolean initialFetchCompleted;
    private PriceInsightsSearchContextInput searchContext;
    private InterfaceC76873n sharedUIRepo;

    @NotNull
    private final InterfaceC5625s0<Boolean> shouldShowComponent;

    @NotNull
    private final InterfaceC5605i0<PriceInsightsEGDSToastData> toastState;
    private APIPriceInsightsToggleActionData toggleActionData;

    @NotNull
    private final InterfaceC5625s0<ToggleRetryDialogOption> toggleRetryDialogOption;

    @NotNull
    private final InterfaceC5625s0<Boolean> toggleState;

    @NotNull
    private final InterfaceC5625s0<AbstractC76863d<AndroidPriceInsightsTrackingViewQuery.Data>> toggleTrackingViewResponse;
    private InterfaceC74590v tracking;

    @NotNull
    private final InterfaceC5625s0<Boolean> uiStateEnabled;

    /* renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;

    @NotNull
    private static final String EMAIL_SHOP = "email_shop";

    @NotNull
    private static final String INSIGHT_ACTION = "insightAction";

    @NotNull
    private static final String PRICE_TRACKING_AUTO_OPT_IN = "ptoi";

    @NotNull
    private static final List<SelectedValueInput> externalOptInSelectionParams = C41063f.m123530q(new SelectedValueInput("src", EMAIL_SHOP), new SelectedValueInput(INSIGHT_ACTION, PRICE_TRACKING_AUTO_OPT_IN));

    /* compiled from: PriceInsightsToggleViewModel.kt */
    @Metadata(m122959d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0006\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001d\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\tR\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u000b\u0010\fR\u0014\u0010\r\u001a\u00020\n8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\r\u0010\fR\u0014\u0010\u000e\u001a\u00020\n8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u000e\u0010\fR\u0014\u0010\u000f\u001a\u00020\n8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u000f\u0010\f¨\u0006\u0010"}, m122960d2 = {"Lol2/l$a;", "", "<init>", "()V", "", "Lmd0/t93;", "externalOptInSelectionParams", "Ljava/util/List;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ljava/util/List;", "", "DEEPLINK_KEY_SOURCE", "Ljava/lang/String;", "EMAIL_SHOP", "INSIGHT_ACTION", "PRICE_TRACKING_AUTO_OPT_IN", "pricing_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: ol2.l$a, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        /* renamed from: a */
        public final List<SelectedValueInput> m181147a() {
            return C57925l.externalOptInSelectionParams;
        }

        public Companion() {
        }
    }

    /* compiled from: PriceInsightsToggleViewModel.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.priceinsights.viewModel.PriceInsightsToggleViewModel$getTrackingViewQueryResponse$1$1$1", m123675f = "PriceInsightsToggleViewModel.kt", m123676l = {137, 141}, m123677m = "invokeSuspend")
    /* renamed from: ol2.l$b */
    public static final class b extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f230302d;

        /* renamed from: f */
        public final /* synthetic */ AndroidPriceInsightsTrackingViewQuery f230304f;

        /* renamed from: g */
        public final /* synthetic */ AbstractC78634e f230305g;

        /* renamed from: h */
        public final /* synthetic */ boolean f230306h;

        /* renamed from: i */
        public final /* synthetic */ boolean f230307i;

        /* compiled from: PriceInsightsToggleViewModel.kt */
        @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
        /* renamed from: ol2.l$b$a */
        public static final class a<T> implements InterfaceC5606j {

            /* renamed from: d */
            public final /* synthetic */ boolean f230308d;

            /* renamed from: e */
            public final /* synthetic */ C57925l f230309e;

            public a(boolean z14, C57925l c57925l) {
                this.f230308d = z14;
                this.f230309e = c57925l;
            }

            @Override // aw3.InterfaceC5606j
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Object emit(AbstractC76863d<AndroidPriceInsightsTrackingViewQuery.Data> abstractC76863d, Continuation<? super Unit> continuation) {
                AndroidPriceInsightsTrackingViewQuery.PriceInsights cVarM133401a;
                AndroidPriceInsightsTrackingViewQuery.PriceInsightsTrackingView dVarM133402a;
                PriceInsightsEGDSToastData priceInsightsEGDSToastDataM172567s;
                InterfaceC74590v interfaceC74590v;
                if (!this.f230308d) {
                    this.f230309e.checkExternalAutoOptIn();
                }
                this.f230309e.initialFetchCompleted = true;
                this.f230309e._toggleTrackingViewResponse.mo25601h(abstractC76863d);
                if ((abstractC76863d instanceof AbstractC76863d.Success) && (cVarM133401a = ((AndroidPriceInsightsTrackingViewQuery.Data) ((AbstractC76863d.Success) abstractC76863d).mo240752a()).getPriceInsights()) != null && (dVarM133402a = cVarM133401a.getPriceInsightsTrackingView()) != null && (priceInsightsEGDSToastDataM172567s = C55409b.m172567s(dVarM133402a)) != null) {
                    C57925l c57925l = this.f230309e;
                    Pair<Event, String> pairM139658g = priceInsightsEGDSToastDataM172567s.m139658g();
                    if (pairM139658g != null && (interfaceC74590v = c57925l.tracking) != null) {
                        interfaceC74590v.track(pairM139658g.m122970e(), pairM139658g.m122971f());
                    }
                    Object objEmit = c57925l._toastState.emit(priceInsightsEGDSToastDataM172567s, continuation);
                    if (objEmit == C23268a.m68194g()) {
                        return objEmit;
                    }
                }
                return Unit.f159932a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(AndroidPriceInsightsTrackingViewQuery c42336a, AbstractC78634e abstractC78634e, boolean z14, boolean z15, Continuation<? super b> continuation) {
            super(2, continuation);
            this.f230304f = c42336a;
            this.f230305g = abstractC78634e;
            this.f230306h = z14;
            this.f230307i = z15;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return C57925l.this.new b(this.f230304f, this.f230305g, this.f230306h, this.f230307i, continuation);
        }

        /* JADX WARN: Code restructure failed: missing block: B:18:0x0053, code lost:
        
            if (r15.collect(r14, r11) == r0) goto L19;
         */
        /* JADX WARN: Removed duplicated region for block: B:17:0x0044  */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r15) {
            /*
                r14 = this;
                java.lang.Object r0 = du3.C23268a.m68194g()
                int r1 = r14.f230302d
                r2 = 2
                r3 = 1
                if (r1 == 0) goto L1f
                if (r1 == r3) goto L1a
                if (r1 != r2) goto L12
                kotlin.ResultKt.m122984b(r15)
                goto L56
            L12:
                java.lang.IllegalStateException r14 = new java.lang.IllegalStateException
                java.lang.String r15 = "call to 'resume' before 'invoke' with coroutine"
                r14.<init>(r15)
                throw r14
            L1a:
                kotlin.ResultKt.m122984b(r15)
                r11 = r14
                goto L40
            L1f:
                kotlin.ResultKt.m122984b(r15)
                ol2.l r15 = ol2.C57925l.this
                uz2.n r4 = ol2.C57925l.access$getSharedUIRepo$p(r15)
                if (r4 == 0) goto L56
                kx.a r5 = r14.f230304f
                vz2.e r6 = r14.f230305g
                boolean r9 = r14.f230306h
                r14.f230302d = r3
                r7 = 0
                r8 = 0
                r10 = 0
                r12 = 44
                r13 = 0
                r11 = r14
                java.lang.Object r15 = uz2.InterfaceC76873n.a.m240799a(r4, r5, r6, r7, r8, r9, r10, r11, r12, r13)
                if (r15 != r0) goto L40
                goto L55
            L40:
                aw3.i r15 = (aw3.InterfaceC5604i) r15
                if (r15 == 0) goto L56
                ol2.l$b$a r14 = new ol2.l$b$a
                boolean r1 = r11.f230307i
                ol2.l r3 = ol2.C57925l.this
                r14.<init>(r1, r3)
                r11.f230302d = r2
                java.lang.Object r14 = r15.collect(r14, r11)
                if (r14 != r0) goto L56
            L55:
                return r0
            L56:
                kotlin.Unit r14 = kotlin.Unit.f159932a
                return r14
            */
            throw new UnsupportedOperationException("Method not decompiled: ol2.C57925l.b.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((b) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: PriceInsightsToggleViewModel.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.priceinsights.viewModel.PriceInsightsToggleViewModel$notifyToastUpdate$1", m123675f = "PriceInsightsToggleViewModel.kt", m123676l = {566}, m123677m = "invokeSuspend")
    /* renamed from: ol2.l$c */
    public static final class c extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f230310d;

        /* renamed from: f */
        public final /* synthetic */ PriceInsightsEGDSToastData f230312f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(PriceInsightsEGDSToastData priceInsightsEGDSToastData, Continuation<? super c> continuation) {
            super(2, continuation);
            this.f230312f = priceInsightsEGDSToastData;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return C57925l.this.new c(this.f230312f, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objM68194g = C23268a.m68194g();
            int i14 = this.f230310d;
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                InterfaceC5595d0 interfaceC5595d0 = C57925l.this._toastState;
                PriceInsightsEGDSToastData priceInsightsEGDSToastData = this.f230312f;
                this.f230310d = 1;
                if (interfaceC5595d0.emit(priceInsightsEGDSToastData, this) == objM68194g) {
                    return objM68194g;
                }
            } else {
                if (i14 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.m122984b(obj);
            }
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((c) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: PriceInsightsToggleViewModel.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.priceinsights.viewModel.PriceInsightsToggleViewModel$requestCreateSubscription$2", m123675f = "PriceInsightsToggleViewModel.kt", m123676l = {Constants.LX_EXIT_LOB_RESULT_CODE, Constants.LX_EXIT_LOB_RESULT_CODE}, m123677m = "invokeSuspend")
    /* renamed from: ol2.l$d */
    public static final class d extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f230313d;

        /* renamed from: f */
        public final /* synthetic */ CreatePriceTrackingMutation f230315f;

        /* renamed from: g */
        public final /* synthetic */ Function1<AbstractC76863d<CreatePriceTrackingMutation.Data>, Unit> f230316g;

        /* renamed from: h */
        public final /* synthetic */ Function0<Unit> f230317h;

        /* compiled from: PriceInsightsToggleViewModel.kt */
        @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
        /* renamed from: ol2.l$d$a */
        public static final class a<T> implements InterfaceC5606j {

            /* renamed from: d */
            public final /* synthetic */ C57925l f230318d;

            /* renamed from: e */
            public final /* synthetic */ Function1<AbstractC76863d<CreatePriceTrackingMutation.Data>, Unit> f230319e;

            /* renamed from: f */
            public final /* synthetic */ Function0<Unit> f230320f;

            /* JADX WARN: Multi-variable type inference failed */
            public a(C57925l c57925l, Function1<? super AbstractC76863d<CreatePriceTrackingMutation.Data>, Unit> function1, Function0<Unit> function0) {
                this.f230318d = c57925l;
                this.f230319e = function1;
                this.f230320f = function0;
            }

            @Override // aw3.InterfaceC5606j
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Object emit(AbstractC76863d<CreatePriceTrackingMutation.Data> abstractC76863d, Continuation<? super Unit> continuation) {
                if (abstractC76863d instanceof AbstractC76863d.Success) {
                    this.f230318d.enableToggleUI(true);
                    this.f230319e.invoke(abstractC76863d);
                } else if (abstractC76863d instanceof AbstractC76863d.Error) {
                    this.f230318d.enableToggleUI(true);
                    this.f230320f.invoke();
                }
                return Unit.f159932a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public d(CreatePriceTrackingMutation c74367a, Function1<? super AbstractC76863d<CreatePriceTrackingMutation.Data>, Unit> function1, Function0<Unit> function0, Continuation<? super d> continuation) {
            super(2, continuation);
            this.f230315f = c74367a;
            this.f230316g = function1;
            this.f230317h = function0;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return C57925l.this.new d(this.f230315f, this.f230316g, this.f230317h, continuation);
        }

        /* JADX WARN: Code restructure failed: missing block: B:18:0x004e, code lost:
        
            if (r11.collect(r10, r7) == r0) goto L19;
         */
        /* JADX WARN: Removed duplicated region for block: B:17:0x003d  */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r11) {
            /*
                r10 = this;
                java.lang.Object r0 = du3.C23268a.m68194g()
                int r1 = r10.f230313d
                r2 = 2
                r3 = 1
                if (r1 == 0) goto L1f
                if (r1 == r3) goto L1a
                if (r1 != r2) goto L12
                kotlin.ResultKt.m122984b(r11)
                goto L51
            L12:
                java.lang.IllegalStateException r10 = new java.lang.IllegalStateException
                java.lang.String r11 = "call to 'resume' before 'invoke' with coroutine"
                r10.<init>(r11)
                throw r10
            L1a:
                kotlin.ResultKt.m122984b(r11)
                r7 = r10
                goto L39
            L1f:
                kotlin.ResultKt.m122984b(r11)
                ol2.l r11 = ol2.C57925l.this
                uz2.n r4 = ol2.C57925l.access$getSharedUIRepo$p(r11)
                if (r4 == 0) goto L51
                tx.a r5 = r10.f230315f
                r10.f230313d = r3
                r6 = 0
                r8 = 2
                r9 = 0
                r7 = r10
                java.lang.Object r11 = uz2.InterfaceC76873n.a.m240801c(r4, r5, r6, r7, r8, r9)
                if (r11 != r0) goto L39
                goto L50
            L39:
                aw3.i r11 = (aw3.InterfaceC5604i) r11
                if (r11 == 0) goto L51
                ol2.l$d$a r10 = new ol2.l$d$a
                ol2.l r1 = ol2.C57925l.this
                kotlin.jvm.functions.Function1<uz2.d<tx.a$c>, kotlin.Unit> r3 = r7.f230316g
                kotlin.jvm.functions.Function0<kotlin.Unit> r4 = r7.f230317h
                r10.<init>(r1, r3, r4)
                r7.f230313d = r2
                java.lang.Object r10 = r11.collect(r10, r7)
                if (r10 != r0) goto L51
            L50:
                return r0
            L51:
                kotlin.Unit r10 = kotlin.Unit.f159932a
                return r10
            */
            throw new UnsupportedOperationException("Method not decompiled: ol2.C57925l.d.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((d) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: PriceInsightsToggleViewModel.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.priceinsights.viewModel.PriceInsightsToggleViewModel$requestDeleteSubscription$2", m123675f = "PriceInsightsToggleViewModel.kt", m123676l = {445, 445}, m123677m = "invokeSuspend")
    /* renamed from: ol2.l$e */
    public static final class e extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f230321d;

        /* renamed from: f */
        public final /* synthetic */ DisablePriceTrackingMutation f230323f;

        /* renamed from: g */
        public final /* synthetic */ Function1<AbstractC76863d<DisablePriceTrackingMutation.Data>, Unit> f230324g;

        /* renamed from: h */
        public final /* synthetic */ Function0<Unit> f230325h;

        /* compiled from: PriceInsightsToggleViewModel.kt */
        @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
        /* renamed from: ol2.l$e$a */
        public static final class a<T> implements InterfaceC5606j {

            /* renamed from: d */
            public final /* synthetic */ C57925l f230326d;

            /* renamed from: e */
            public final /* synthetic */ Function1<AbstractC76863d<DisablePriceTrackingMutation.Data>, Unit> f230327e;

            /* renamed from: f */
            public final /* synthetic */ Function0<Unit> f230328f;

            /* JADX WARN: Multi-variable type inference failed */
            public a(C57925l c57925l, Function1<? super AbstractC76863d<DisablePriceTrackingMutation.Data>, Unit> function1, Function0<Unit> function0) {
                this.f230326d = c57925l;
                this.f230327e = function1;
                this.f230328f = function0;
            }

            @Override // aw3.InterfaceC5606j
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Object emit(AbstractC76863d<DisablePriceTrackingMutation.Data> abstractC76863d, Continuation<? super Unit> continuation) {
                if (abstractC76863d instanceof AbstractC76863d.Success) {
                    this.f230326d.enableToggleUI(true);
                    this.f230327e.invoke(abstractC76863d);
                } else if (abstractC76863d instanceof AbstractC76863d.Error) {
                    this.f230326d.enableToggleUI(true);
                    this.f230328f.invoke();
                }
                return Unit.f159932a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public e(DisablePriceTrackingMutation c74368b, Function1<? super AbstractC76863d<DisablePriceTrackingMutation.Data>, Unit> function1, Function0<Unit> function0, Continuation<? super e> continuation) {
            super(2, continuation);
            this.f230323f = c74368b;
            this.f230324g = function1;
            this.f230325h = function0;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return C57925l.this.new e(this.f230323f, this.f230324g, this.f230325h, continuation);
        }

        /* JADX WARN: Code restructure failed: missing block: B:18:0x004e, code lost:
        
            if (r11.collect(r10, r7) == r0) goto L19;
         */
        /* JADX WARN: Removed duplicated region for block: B:17:0x003d  */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r11) {
            /*
                r10 = this;
                java.lang.Object r0 = du3.C23268a.m68194g()
                int r1 = r10.f230321d
                r2 = 2
                r3 = 1
                if (r1 == 0) goto L1f
                if (r1 == r3) goto L1a
                if (r1 != r2) goto L12
                kotlin.ResultKt.m122984b(r11)
                goto L51
            L12:
                java.lang.IllegalStateException r10 = new java.lang.IllegalStateException
                java.lang.String r11 = "call to 'resume' before 'invoke' with coroutine"
                r10.<init>(r11)
                throw r10
            L1a:
                kotlin.ResultKt.m122984b(r11)
                r7 = r10
                goto L39
            L1f:
                kotlin.ResultKt.m122984b(r11)
                ol2.l r11 = ol2.C57925l.this
                uz2.n r4 = ol2.C57925l.access$getSharedUIRepo$p(r11)
                if (r4 == 0) goto L51
                tx.b r5 = r10.f230323f
                r10.f230321d = r3
                r6 = 0
                r8 = 2
                r9 = 0
                r7 = r10
                java.lang.Object r11 = uz2.InterfaceC76873n.a.m240801c(r4, r5, r6, r7, r8, r9)
                if (r11 != r0) goto L39
                goto L50
            L39:
                aw3.i r11 = (aw3.InterfaceC5604i) r11
                if (r11 == 0) goto L51
                ol2.l$e$a r10 = new ol2.l$e$a
                ol2.l r1 = ol2.C57925l.this
                kotlin.jvm.functions.Function1<uz2.d<tx.b$b>, kotlin.Unit> r3 = r7.f230324g
                kotlin.jvm.functions.Function0<kotlin.Unit> r4 = r7.f230325h
                r10.<init>(r1, r3, r4)
                r7.f230321d = r2
                java.lang.Object r10 = r11.collect(r10, r7)
                if (r10 != r0) goto L51
            L50:
                return r0
            L51:
                kotlin.Unit r10 = kotlin.Unit.f159932a
                return r10
            */
            throw new UnsupportedOperationException("Method not decompiled: ol2.C57925l.e.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((e) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: PriceInsightsToggleViewModel.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.priceinsights.viewModel.PriceInsightsToggleViewModel$requestUpdateSubscription$2", m123675f = "PriceInsightsToggleViewModel.kt", m123676l = {545, 545}, m123677m = "invokeSuspend")
    /* renamed from: ol2.l$f */
    public static final class f extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f230329d;

        /* renamed from: f */
        public final /* synthetic */ UpdatePriceTrackingMutation f230331f;

        /* renamed from: g */
        public final /* synthetic */ Function1<AbstractC76863d<UpdatePriceTrackingMutation.Data>, Unit> f230332g;

        /* renamed from: h */
        public final /* synthetic */ Function0<Unit> f230333h;

        /* compiled from: PriceInsightsToggleViewModel.kt */
        @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
        /* renamed from: ol2.l$f$a */
        public static final class a<T> implements InterfaceC5606j {

            /* renamed from: d */
            public final /* synthetic */ C57925l f230334d;

            /* renamed from: e */
            public final /* synthetic */ Function1<AbstractC76863d<UpdatePriceTrackingMutation.Data>, Unit> f230335e;

            /* renamed from: f */
            public final /* synthetic */ Function0<Unit> f230336f;

            /* JADX WARN: Multi-variable type inference failed */
            public a(C57925l c57925l, Function1<? super AbstractC76863d<UpdatePriceTrackingMutation.Data>, Unit> function1, Function0<Unit> function0) {
                this.f230334d = c57925l;
                this.f230335e = function1;
                this.f230336f = function0;
            }

            @Override // aw3.InterfaceC5606j
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Object emit(AbstractC76863d<UpdatePriceTrackingMutation.Data> abstractC76863d, Continuation<? super Unit> continuation) {
                if (abstractC76863d instanceof AbstractC76863d.Success) {
                    this.f230334d.enableToggleUI(true);
                    this.f230335e.invoke(abstractC76863d);
                } else if (abstractC76863d instanceof AbstractC76863d.Error) {
                    this.f230334d.enableToggleUI(true);
                    this.f230336f.invoke();
                }
                return Unit.f159932a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public f(UpdatePriceTrackingMutation c74369c, Function1<? super AbstractC76863d<UpdatePriceTrackingMutation.Data>, Unit> function1, Function0<Unit> function0, Continuation<? super f> continuation) {
            super(2, continuation);
            this.f230331f = c74369c;
            this.f230332g = function1;
            this.f230333h = function0;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return C57925l.this.new f(this.f230331f, this.f230332g, this.f230333h, continuation);
        }

        /* JADX WARN: Code restructure failed: missing block: B:18:0x004e, code lost:
        
            if (r11.collect(r10, r7) == r0) goto L19;
         */
        /* JADX WARN: Removed duplicated region for block: B:17:0x003d  */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r11) {
            /*
                r10 = this;
                java.lang.Object r0 = du3.C23268a.m68194g()
                int r1 = r10.f230329d
                r2 = 2
                r3 = 1
                if (r1 == 0) goto L1f
                if (r1 == r3) goto L1a
                if (r1 != r2) goto L12
                kotlin.ResultKt.m122984b(r11)
                goto L51
            L12:
                java.lang.IllegalStateException r10 = new java.lang.IllegalStateException
                java.lang.String r11 = "call to 'resume' before 'invoke' with coroutine"
                r10.<init>(r11)
                throw r10
            L1a:
                kotlin.ResultKt.m122984b(r11)
                r7 = r10
                goto L39
            L1f:
                kotlin.ResultKt.m122984b(r11)
                ol2.l r11 = ol2.C57925l.this
                uz2.n r4 = ol2.C57925l.access$getSharedUIRepo$p(r11)
                if (r4 == 0) goto L51
                tx.c r5 = r10.f230331f
                r10.f230329d = r3
                r6 = 0
                r8 = 2
                r9 = 0
                r7 = r10
                java.lang.Object r11 = uz2.InterfaceC76873n.a.m240801c(r4, r5, r6, r7, r8, r9)
                if (r11 != r0) goto L39
                goto L50
            L39:
                aw3.i r11 = (aw3.InterfaceC5604i) r11
                if (r11 == 0) goto L51
                ol2.l$f$a r10 = new ol2.l$f$a
                ol2.l r1 = ol2.C57925l.this
                kotlin.jvm.functions.Function1<uz2.d<tx.c$b>, kotlin.Unit> r3 = r7.f230332g
                kotlin.jvm.functions.Function0<kotlin.Unit> r4 = r7.f230333h
                r10.<init>(r1, r3, r4)
                r7.f230329d = r2
                java.lang.Object r10 = r11.collect(r10, r7)
                if (r10 != r0) goto L51
            L50:
                return r0
            L51:
                kotlin.Unit r10 = kotlin.Unit.f159932a
                return r10
            */
            throw new UnsupportedOperationException("Method not decompiled: ol2.C57925l.f.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((f) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: PriceInsightsToggleViewModel.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.priceinsights.viewModel.PriceInsightsToggleViewModel$resetToastState$1", m123675f = "PriceInsightsToggleViewModel.kt", m123676l = {576}, m123677m = "invokeSuspend")
    /* renamed from: ol2.l$g */
    public static final class g extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f230337d;

        public g(Continuation<? super g> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return C57925l.this.new g(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objM68194g = C23268a.m68194g();
            int i14 = this.f230337d;
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                InterfaceC5595d0 interfaceC5595d0 = C57925l.this._toastState;
                this.f230337d = 1;
                if (interfaceC5595d0.emit(null, this) == objM68194g) {
                    return objM68194g;
                }
            } else {
                if (i14 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.m122984b(obj);
            }
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((g) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: PriceInsightsToggleViewModel.kt */
    @Metadata(m122959d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u00032\u000e\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m122960d2 = {"Luz2/d;", "Lkx/a$b;", "it", "", "<anonymous>", "(Luz2/d;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.priceinsights.viewModel.PriceInsightsToggleViewModel$toggleTrackingViewResponse$1", m123675f = "PriceInsightsToggleViewModel.kt", m123676l = {}, m123677m = "invokeSuspend")
    /* renamed from: ol2.l$h */
    public static final class h extends SuspendLambda implements Function2<AbstractC76863d<? extends AndroidPriceInsightsTrackingViewQuery.Data>, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f230339d;

        /* renamed from: e */
        public /* synthetic */ Object f230340e;

        public h(Continuation<? super h> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            h hVar = C57925l.this.new h(continuation);
            hVar.f230340e = obj;
            return hVar;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Object invoke(AbstractC76863d<? extends AndroidPriceInsightsTrackingViewQuery.Data> abstractC76863d, Continuation<? super Unit> continuation) {
            return invoke2((AbstractC76863d<AndroidPriceInsightsTrackingViewQuery.Data>) abstractC76863d, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            C23268a.m68194g();
            if (this.f230339d != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m122984b(obj);
            AbstractC76863d abstractC76863d = (AbstractC76863d) this.f230340e;
            C57925l.this._toggleState.mo25601h(C55409b.m172536C(abstractC76863d != null ? (AndroidPriceInsightsTrackingViewQuery.Data) abstractC76863d.mo240752a() : null));
            return Unit.f159932a;
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final Object invoke2(AbstractC76863d<AndroidPriceInsightsTrackingViewQuery.Data> abstractC76863d, Continuation<? super Unit> continuation) {
            return ((h) create(abstractC76863d, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    public C57925l() {
        Boolean bool = Boolean.FALSE;
        this.autoSubscribeStateFlow = C5629u0.m25784a(bool);
        this.externalAutoOptInFlow = C5629u0.m25784a(bool);
        InterfaceC5597e0<AbstractC76863d<AndroidPriceInsightsTrackingViewQuery.Data>> interfaceC5597e0M25784a = C5629u0.m25784a(null);
        this._toggleTrackingViewResponse = interfaceC5597e0M25784a;
        this.toggleTrackingViewResponse = C5608k.m25683d0(C5608k.m25669T(interfaceC5597e0M25784a, new h(null)), C4089e1.m18680a(this), InterfaceC5617o0.Companion.m25746b(InterfaceC5617o0.INSTANCE, 5000L, 0L, 2, null), null);
        Boolean bool2 = Boolean.TRUE;
        InterfaceC5597e0<Boolean> interfaceC5597e0M25784a2 = C5629u0.m25784a(bool2);
        this._uiStateEnabled = interfaceC5597e0M25784a2;
        this.uiStateEnabled = C5608k.m25678b(interfaceC5597e0M25784a2);
        InterfaceC5597e0<ToggleRetryDialogOption> interfaceC5597e0M25784a3 = C5629u0.m25784a(null);
        this._toggleRetryDialogOption = interfaceC5597e0M25784a3;
        this.toggleRetryDialogOption = C5608k.m25678b(interfaceC5597e0M25784a3);
        InterfaceC5597e0<Boolean> interfaceC5597e0M25784a4 = C5629u0.m25784a(null);
        this._toggleState = interfaceC5597e0M25784a4;
        this.toggleState = C5608k.m25678b(interfaceC5597e0M25784a4);
        InterfaceC5595d0<PriceInsightsEGDSToastData> interfaceC5595d0M25715b = C5609k0.m25715b(0, 0, null, 7, null);
        this._toastState = interfaceC5595d0M25715b;
        this.toastState = C5608k.m25676a(interfaceC5595d0M25715b);
        InterfaceC5597e0<Map<String, Object>> interfaceC5597e0M25784a5 = C5629u0.m25784a(C41077t.m123590j());
        this._extensions = interfaceC5597e0M25784a5;
        this.extensions = C5608k.m25678b(interfaceC5597e0M25784a5);
        InterfaceC5597e0<Boolean> interfaceC5597e0M25784a6 = C5629u0.m25784a(bool2);
        this._shouldShowComponent = interfaceC5597e0M25784a6;
        this.shouldShowComponent = C5608k.m25678b(interfaceC5597e0M25784a6);
    }

    public static /* synthetic */ void createSubscription$default(C57925l c57925l, APICreatePriceInsightsTrackingAction c66564q, int i14, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: createSubscription");
        }
        if ((i14 & 1) != 0) {
            c66564q = null;
        }
        c57925l.createSubscription(c66564q);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit createSubscription$lambda$12$lambda$11$lambda$10(C57925l c57925l) {
        AndroidPriceInsightsTrackingViewQuery.Data bVarMo240752a;
        c57925l.externalOptInPending = false;
        AbstractC76863d<AndroidPriceInsightsTrackingViewQuery.Data> value = c57925l.toggleTrackingViewResponse.getValue();
        c57925l._toggleRetryDialogOption.mo25601h(new ToggleRetryDialogOption(EnumC55408a.f219433d, getDialogModel$default(c57925l, null, (value == null || (bVarMo240752a = value.mo240752a()) == null) ? null : C55409b.m172559k(bVarMo240752a), 1, null)));
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit createSubscription$lambda$12$lambda$11$lambda$8(C57925l c57925l, InterfaceC61717d interfaceC61717d, AbstractC76863d result) {
        CreatePriceTrackingMutation.CreatePriceTracking bVarM234341a;
        PriceInsightsEGDSToastData priceInsightsEGDSToastDataM172568t;
        CreatePriceTrackingMutation.CreatePriceTracking bVarM234341a2;
        Intrinsics.checkNotNullParameter(result, "result");
        c57925l.externalOptInPending = false;
        CreatePriceTrackingMutation.Data cVar = (CreatePriceTrackingMutation.Data) result.mo240752a();
        APIRetryTrackingDialog c66366d6M172565q = (cVar == null || (bVarM234341a2 = cVar.getCreatePriceTracking()) == null) ? null : C55409b.m172565q(bVarM234341a2);
        if (c66366d6M172565q != null) {
            c57925l._toggleRetryDialogOption.mo25601h(new ToggleRetryDialogOption(EnumC55408a.f219433d, getDialogModel$default(c57925l, c66366d6M172565q, null, 2, null)));
        } else {
            CreatePriceTrackingMutation.Data cVar2 = (CreatePriceTrackingMutation.Data) result.mo240752a();
            if (cVar2 != null && (bVarM234341a = cVar2.getCreatePriceTracking()) != null && (priceInsightsEGDSToastDataM172568t = C55409b.m172568t(bVarM234341a)) != null) {
                if (interfaceC61717d == null || !interfaceC61717d.isVariant1()) {
                    c57925l.notifyToastUpdate(priceInsightsEGDSToastDataM172568t);
                } else {
                    c57925l.notifyToastUpdate(PriceInsightsEGDSToastData.m139652b(priceInsightsEGDSToastDataM172568t, null, null, null, null, null, true, 31, null));
                }
            }
            AndroidPriceInsightsTrackingViewQuery.Data bVarM172544K = C55409b.m172544K((CreatePriceTrackingMutation.Data) result.mo240752a());
            if (bVarM172544K != null) {
                c57925l._toggleTrackingViewResponse.mo25601h(new AbstractC76863d.Success(bVarM172544K, false, null, null, 14, null));
            }
        }
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit deleteEmailSubscription$lambda$20$lambda$19$lambda$17(C57925l c57925l, AbstractC76863d result) {
        PriceInsightsEGDSToastData priceInsightsEGDSToastDataM172563o;
        PriceInsightsEGDSToastData priceInsightsEGDSToastDataM172563o2;
        Pair<Event, String> pairM139658g;
        InterfaceC74590v interfaceC74590v;
        InterfaceC74590v interfaceC74590v2;
        Intrinsics.checkNotNullParameter(result, "result");
        DisablePriceTrackingMutation.Data bVar = (DisablePriceTrackingMutation.Data) result.mo240752a();
        APIRetryTrackingDialog c66366d6M172541H = bVar != null ? C55409b.m172541H(bVar) : null;
        if (c66366d6M172541H != null) {
            Pair<Event, String> pairM232935b = C73846c.m232935b(c66366d6M172541H);
            if (pairM232935b != null && (interfaceC74590v2 = c57925l.tracking) != null) {
                interfaceC74590v2.track(pairM232935b.m122970e(), pairM232935b.m122971f());
            }
            c57925l._toggleRetryDialogOption.mo25601h(new ToggleRetryDialogOption(EnumC55408a.f219435f, getDialogModel$default(c57925l, c66366d6M172541H, null, 2, null)));
        } else {
            DisablePriceTrackingMutation.Data bVar2 = (DisablePriceTrackingMutation.Data) result.mo240752a();
            if (bVar2 != null && (priceInsightsEGDSToastDataM172563o2 = C55409b.m172563o(bVar2)) != null && (pairM139658g = priceInsightsEGDSToastDataM172563o2.m139658g()) != null && (interfaceC74590v = c57925l.tracking) != null) {
                interfaceC74590v.track(pairM139658g.m122970e(), pairM139658g.m122971f());
            }
            DisablePriceTrackingMutation.Data bVar3 = (DisablePriceTrackingMutation.Data) result.mo240752a();
            if (bVar3 != null && (priceInsightsEGDSToastDataM172563o = C55409b.m172563o(bVar3)) != null) {
                c57925l.notifyToastUpdate(priceInsightsEGDSToastDataM172563o);
            }
        }
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit deleteEmailSubscription$lambda$20$lambda$19$lambda$18(C57925l c57925l) {
        AndroidPriceInsightsTrackingViewQuery.Data bVarMo240752a;
        AbstractC76863d<AndroidPriceInsightsTrackingViewQuery.Data> value = c57925l.toggleTrackingViewResponse.getValue();
        c57925l._toggleRetryDialogOption.mo25601h(new ToggleRetryDialogOption(EnumC55408a.f219435f, getDialogModel$default(c57925l, null, (value == null || (bVarMo240752a = value.mo240752a()) == null) ? null : C55409b.m172561m(bVarMo240752a), 1, null)));
        return Unit.f159932a;
    }

    public static /* synthetic */ void deleteSubscription$default(C57925l c57925l, APIPriceInsightsToggleOffAction c66525n5, int i14, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: deleteSubscription");
        }
        if ((i14 & 1) != 0) {
            c66525n5 = null;
        }
        c57925l.deleteSubscription(c66525n5);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit deleteSubscription$lambda$26$lambda$25$lambda$23(C57925l c57925l, AbstractC76863d result) {
        DisablePriceTrackingMutation.DisablePriceTracking cVarM234348a;
        PriceInsightsEGDSToastData priceInsightsEGDSToastDataM172569u;
        Intrinsics.checkNotNullParameter(result, "result");
        DisablePriceTrackingMutation.Data bVar = (DisablePriceTrackingMutation.Data) result.mo240752a();
        APIRetryTrackingDialog c66366d6M172541H = bVar != null ? C55409b.m172541H(bVar) : null;
        if (c66366d6M172541H != null) {
            c57925l._toggleRetryDialogOption.mo25601h(new ToggleRetryDialogOption(EnumC55408a.f219434e, c57925l.getDialogModel(c66366d6M172541H, null)));
        } else {
            DisablePriceTrackingMutation.Data bVar2 = (DisablePriceTrackingMutation.Data) result.mo240752a();
            if (bVar2 != null && (cVarM234348a = bVar2.getDisablePriceTracking()) != null && (priceInsightsEGDSToastDataM172569u = C55409b.m172569u(cVarM234348a)) != null) {
                c57925l.notifyToastUpdate(priceInsightsEGDSToastDataM172569u);
            }
            AndroidPriceInsightsTrackingViewQuery.Data bVarM172545L = C55409b.m172545L((DisablePriceTrackingMutation.Data) result.mo240752a());
            if (bVarM172545L != null) {
                c57925l._toggleTrackingViewResponse.mo25601h(new AbstractC76863d.Success(bVarM172545L, false, null, null, 14, null));
            }
        }
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit deleteSubscription$lambda$26$lambda$25$lambda$24(C57925l c57925l) {
        AndroidPriceInsightsTrackingViewQuery.Data bVarMo240752a;
        AbstractC76863d<AndroidPriceInsightsTrackingViewQuery.Data> value = c57925l.toggleTrackingViewResponse.getValue();
        c57925l._toggleRetryDialogOption.mo25601h(new ToggleRetryDialogOption(EnumC55408a.f219434e, c57925l.getDialogModel(null, (value == null || (bVarMo240752a = value.mo240752a()) == null) ? null : C55409b.m172560l(bVarMo240752a))));
        return Unit.f159932a;
    }

    private final List<PriceInsightsDeepLinkQueryParamInput> getDeeplinkFromSearchContext(boolean externalOptInCompleted) {
        AbstractC46506w0<FlightSearchCriteriaInput> abstractC46506w0M149617b;
        FlightSearchCriteriaInput uy0VarM146515a;
        AbstractC46506w0<ShoppingSearchCriteriaInput> abstractC46506w0M159432b;
        ShoppingSearchCriteriaInput shoppingSearchCriteriaInputM146515a;
        AbstractC46506w0<List<SelectedValueInput>> abstractC46506w0M150482g;
        List<SelectedValueInput> listM146515a;
        PriceInsightsSearchContextInput eu2Var = this.searchContext;
        if (eu2Var == null || (abstractC46506w0M149617b = eu2Var.m149617b()) == null || (uy0VarM146515a = abstractC46506w0M149617b.m146515a()) == null || (abstractC46506w0M159432b = uy0VarM146515a.m159432b()) == null || (shoppingSearchCriteriaInputM146515a = abstractC46506w0M159432b.m146515a()) == null || (abstractC46506w0M150482g = shoppingSearchCriteriaInputM146515a.m150482g()) == null || (listM146515a = abstractC46506w0M150482g.m146515a()) == null) {
            return null;
        }
        ArrayList<SelectedValueInput> arrayList = new ArrayList();
        for (Object obj : listM146515a) {
            SelectedValueInput t93Var = (SelectedValueInput) obj;
            if (!externalOptInCompleted || !externalOptInSelectionParams.contains(t93Var)) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = new ArrayList(C41064g.m123540y(arrayList, 10));
        for (SelectedValueInput t93Var2 : arrayList) {
            arrayList2.add(new PriceInsightsDeepLinkQueryParamInput(t93Var2.getId(), t93Var2.getValue()));
        }
        return arrayList2;
    }

    private final ToggleRetryDialogOption.PriceInsightsDialogUiModel getDialogModel(APIRetryTrackingDialog apiRetryTrackingDialog, APIClientSideErrorRepresentationDialog clientSideErrorRepresentationDialog) {
        ToggleRetryDialogOption.PriceInsightsDialogUiModel aVarM172548O;
        if (apiRetryTrackingDialog != null && (aVarM172548O = C55409b.m172548O(apiRetryTrackingDialog)) != null) {
            return aVarM172548O;
        }
        if (clientSideErrorRepresentationDialog != null) {
            return C55409b.m172547N(clientSideErrorRepresentationDialog);
        }
        return null;
    }

    public static /* synthetic */ ToggleRetryDialogOption.PriceInsightsDialogUiModel getDialogModel$default(C57925l c57925l, APIRetryTrackingDialog c66366d6, APIClientSideErrorRepresentationDialog c66375e, int i14, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: getDialogModel");
        }
        if ((i14 & 1) != 0) {
            c66366d6 = null;
        }
        if ((i14 & 2) != 0) {
            c66375e = null;
        }
        return c57925l.getDialogModel(c66366d6, c66375e);
    }

    public static /* synthetic */ void getTrackingViewQueryResponse$default(C57925l c57925l, AbstractC78634e abstractC78634e, boolean z14, boolean z15, int i14, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: getTrackingViewQueryResponse");
        }
        if ((i14 & 4) != 0) {
            z15 = false;
        }
        c57925l.getTrackingViewQueryResponse(abstractC78634e, z14, z15);
    }

    private final void notifyToastUpdate(PriceInsightsEGDSToastData priceInsightsEGDSToastData) {
        C84086k.m264625d(C4089e1.m18680a(this), null, null, new c(priceInsightsEGDSToastData, null), 3, null);
    }

    private final void requestCreateSubscription(CreatePriceTrackingMutation mutation, Function1<? super AbstractC76863d<CreatePriceTrackingMutation.Data>, Unit> onSuccess, Function0<Unit> onError) {
        C84086k.m264625d(C4089e1.m18680a(this), null, null, new d(mutation, onSuccess, onError, null), 3, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void requestCreateSubscription$default(C57925l c57925l, CreatePriceTrackingMutation c74367a, Function1 function1, Function0 function0, int i14, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: requestCreateSubscription");
        }
        if ((i14 & 4) != 0) {
            function0 = new Function0() { // from class: ol2.b
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return Unit.f159932a;
                }
            };
        }
        c57925l.requestCreateSubscription(c74367a, function1, function0);
    }

    private final void requestDeleteSubscription(DisablePriceTrackingMutation mutation, Function1<? super AbstractC76863d<DisablePriceTrackingMutation.Data>, Unit> onSuccess, Function0<Unit> onError) {
        C84086k.m264625d(C4089e1.m18680a(this), null, null, new e(mutation, onSuccess, onError, null), 3, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void requestDeleteSubscription$default(C57925l c57925l, DisablePriceTrackingMutation c74368b, Function1 function1, Function0 function0, int i14, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: requestDeleteSubscription");
        }
        if ((i14 & 4) != 0) {
            function0 = new Function0() { // from class: ol2.a
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return Unit.f159932a;
                }
            };
        }
        c57925l.requestDeleteSubscription(c74368b, function1, function0);
    }

    private final void requestUpdateSubscription(UpdatePriceTrackingMutation mutation, Function1<? super AbstractC76863d<UpdatePriceTrackingMutation.Data>, Unit> onSuccess, Function0<Unit> onError) {
        C84086k.m264625d(C4089e1.m18680a(this), null, null, new f(mutation, onSuccess, onError, null), 3, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void requestUpdateSubscription$default(C57925l c57925l, UpdatePriceTrackingMutation c74369c, Function1 function1, Function0 function0, int i14, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: requestUpdateSubscription");
        }
        if ((i14 & 4) != 0) {
            function0 = new Function0() { // from class: ol2.i
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return Unit.f159932a;
                }
            };
        }
        c57925l.requestUpdateSubscription(c74369c, function1, function0);
    }

    public static /* synthetic */ void updateSubscription$default(C57925l c57925l, APIPriceInsightsExistingDialogButtonAction c66672x2, int i14, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: updateSubscription");
        }
        if ((i14 & 1) != 0) {
            c66672x2 = null;
        }
        c57925l.updateSubscription(c66672x2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit updateSubscription$lambda$34$lambda$33$lambda$32$lambda$30(C57925l c57925l, InterfaceC61717d interfaceC61717d, AbstractC76863d result) {
        UpdatePriceTrackingMutation.UpdatePriceTracking cVarM234358a;
        PriceInsightsEGDSToastData priceInsightsEGDSToastDataM172570v;
        Intrinsics.checkNotNullParameter(result, "result");
        c57925l.externalOptInPending = false;
        UpdatePriceTrackingMutation.Data bVar = (UpdatePriceTrackingMutation.Data) result.mo240752a();
        APIRetryTrackingDialog c66366d6M172566r = C55409b.m172566r(bVar != null ? bVar.getUpdatePriceTracking() : null);
        if (c66366d6M172566r != null) {
            c57925l._toggleRetryDialogOption.mo25601h(new ToggleRetryDialogOption(EnumC55408a.f219433d, getDialogModel$default(c57925l, c66366d6M172566r, null, 2, null)));
        } else {
            UpdatePriceTrackingMutation.Data bVar2 = (UpdatePriceTrackingMutation.Data) result.mo240752a();
            if (bVar2 != null && (cVarM234358a = bVar2.getUpdatePriceTracking()) != null && (priceInsightsEGDSToastDataM172570v = C55409b.m172570v(cVarM234358a)) != null) {
                if (interfaceC61717d == null || !interfaceC61717d.isVariant1()) {
                    c57925l.notifyToastUpdate(priceInsightsEGDSToastDataM172570v);
                } else {
                    c57925l.notifyToastUpdate(PriceInsightsEGDSToastData.m139652b(priceInsightsEGDSToastDataM172570v, null, null, null, null, null, true, 31, null));
                }
            }
            AndroidPriceInsightsTrackingViewQuery.Data bVarM172546M = C55409b.m172546M((UpdatePriceTrackingMutation.Data) result.mo240752a());
            if (bVarM172546M != null) {
                c57925l._toggleTrackingViewResponse.mo25601h(new AbstractC76863d.Success(bVarM172546M, false, null, null, 14, null));
            }
        }
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit updateSubscription$lambda$34$lambda$33$lambda$32$lambda$31(C57925l c57925l) {
        AndroidPriceInsightsTrackingViewQuery.Data bVarMo240752a;
        c57925l.externalOptInPending = false;
        AbstractC76863d<AndroidPriceInsightsTrackingViewQuery.Data> value = c57925l.toggleTrackingViewResponse.getValue();
        c57925l._toggleRetryDialogOption.mo25601h(new ToggleRetryDialogOption(EnumC55408a.f219433d, getDialogModel$default(c57925l, null, (value == null || (bVarMo240752a = value.mo240752a()) == null) ? null : C55409b.m172535B(bVarMo240752a), 1, null)));
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:32:0x0066  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void checkExternalAutoOptIn() {
        /*
            r5 = this;
            boolean r0 = r5.initialFetchCompleted
            if (r0 == 0) goto L6
            goto L77
        L6:
            md0.eu2 r0 = r5.searchContext
            r1 = 0
            if (r0 == 0) goto L66
            ma.w0 r0 = r0.m149617b()
            if (r0 == 0) goto L66
            java.lang.Object r0 = r0.m146515a()
            md0.uy0 r0 = (md0.FlightSearchCriteriaInput) r0
            if (r0 == 0) goto L66
            ma.w0 r0 = r0.m159432b()
            if (r0 == 0) goto L66
            java.lang.Object r0 = r0.m146515a()
            md0.ge3 r0 = (md0.ShoppingSearchCriteriaInput) r0
            if (r0 == 0) goto L66
            ma.w0 r0 = r0.m150482g()
            if (r0 == 0) goto L66
            java.lang.Object r0 = r0.m146515a()
            java.util.List r0 = (java.util.List) r0
            if (r0 == 0) goto L66
            java.lang.Iterable r0 = (java.lang.Iterable) r0
            boolean r2 = r0 instanceof java.util.Collection
            if (r2 == 0) goto L45
            r2 = r0
            java.util.Collection r2 = (java.util.Collection) r2
            boolean r2 = r2.isEmpty()
            if (r2 == 0) goto L45
            goto L66
        L45:
            java.util.Iterator r0 = r0.iterator()
            r2 = r1
        L4a:
            boolean r3 = r0.hasNext()
            if (r3 == 0) goto L67
            java.lang.Object r3 = r0.next()
            md0.t93 r3 = (md0.SelectedValueInput) r3
            java.util.List<md0.t93> r4 = ol2.C57925l.externalOptInSelectionParams
            boolean r3 = r4.contains(r3)
            if (r3 == 0) goto L4a
            int r2 = r2 + 1
            if (r2 >= 0) goto L4a
            kotlin.collections.C41063f.m123536w()
            goto L4a
        L66:
            r2 = r1
        L67:
            r0 = 2
            r3 = 1
            if (r2 != r0) goto L6c
            r1 = r3
        L6c:
            if (r1 == 0) goto L77
            r5.externalOptInPending = r3
            aw3.e0<java.lang.Boolean> r5 = r5.externalAutoOptInFlow
            java.lang.Boolean r0 = java.lang.Boolean.TRUE
            r5.mo25601h(r0)
        L77:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: ol2.C57925l.checkExternalAutoOptIn():void");
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x0065  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x006f  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x007f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void createSubscription(p587rx.APICreatePriceInsightsTrackingAction r11) {
        /*
            r10 = this;
            md0.u40 r1 = r10.contextInput
            if (r1 == 0) goto L96
            md0.eu2 r3 = r10.searchContext
            if (r3 == 0) goto L96
            r0 = 0
            r10.enableToggleUI(r0)
            rx.l5 r2 = r10.toggleActionData
            r7 = 0
            if (r2 == 0) goto L35
            md0.lt2 r4 = new md0.lt2
            ma.w0$b r5 = ma.AbstractC46506w0.INSTANCE
            java.lang.Double r6 = r2.getLowestPredictedPrice()
            ma.w0 r6 = r5.m146519c(r6)
            java.lang.String r8 = r2.getLowestPredictedPriceDate()
            ma.w0 r8 = r5.m146519c(r8)
            java.lang.String r9 = r2.getPriceTrend()
            ma.w0 r5 = r5.m146519c(r9)
            int r2 = r2.getTimeSeriesTierShown()
            r4.<init>(r6, r8, r5, r2)
            goto L36
        L35:
            r4 = r7
        L36:
            ma.w0$b r2 = ma.AbstractC46506w0.INSTANCE
            if (r11 == 0) goto L3f
            java.lang.String r5 = r11.getPriceShown()
            goto L40
        L3f:
            r5 = r7
        L40:
            ma.w0$c r5 = r2.m146518b(r5)
            rx.l5 r6 = r10.toggleActionData
            if (r6 == 0) goto L51
            int r11 = r6.getTimeSeriesTierShown()
        L4c:
            java.lang.Integer r11 = java.lang.Integer.valueOf(r11)
            goto L59
        L51:
            if (r11 == 0) goto L58
            int r11 = r11.getTimeSeriesTierShown()
            goto L4c
        L58:
            r11 = r7
        L59:
            ma.w0 r11 = r2.m146519c(r11)
            ma.w0 r6 = r2.m146519c(r4)
            boolean r4 = r10.externalOptInPending
            if (r4 == 0) goto L6f
            java.util.List r0 = r10.getDeeplinkFromSearchContext(r0)
            ma.w0 r0 = r2.m146519c(r0)
        L6d:
            r2 = r0
            goto L74
        L6f:
            ma.w0$a r0 = r2.m146517a()
            goto L6d
        L74:
            tx.a r0 = new tx.a
            r4 = r5
            r5 = r11
            r0.<init>(r1, r2, r3, r4, r5, r6)
            tz2.o r11 = r10.experiment
            if (r11 == 0) goto L89
            w12.a r1 = w12.EnumC78671a.f322566s1
            java.lang.String r1 = r1.getId()
            pz2.d r7 = r11.resolveExperimentAndLog(r1)
        L89:
            ol2.e r11 = new ol2.e
            r11.<init>()
            ol2.f r1 = new ol2.f
            r1.<init>()
            r10.requestCreateSubscription(r0, r11, r1)
        L96:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: ol2.C57925l.createSubscription(rx.q):void");
    }

    public final void deleteEmailSubscription(@NotNull PriceInsightsUIPrimaryButton.Action action) {
        PriceInsightsOptOutDialogButtonAction c66371dbM209138b;
        Intrinsics.checkNotNullParameter(action, "action");
        ContextInput u40Var = this.contextInput;
        if (u40Var == null || !Intrinsics.m123810e(action.get__typename(), cu2.INSTANCE.m148517a().getName()) || (c66371dbM209138b = action.getPriceInsightsOptOutDialogButtonAction()) == null) {
            return;
        }
        enableToggleUI(false);
        requestDeleteSubscription(new DisablePriceTrackingMutation(u40Var, AbstractC46506w0.INSTANCE.m146518b(mf2.f195715g), null, C55409b.m172539F(c66371dbM209138b).getSubscriptionId(), null, 20, null), new Function1() { // from class: ol2.c
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return C57925l.deleteEmailSubscription$lambda$20$lambda$19$lambda$17(this.f230292d, (AbstractC76863d) obj);
            }
        }, new Function0() { // from class: ol2.d
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return C57925l.deleteEmailSubscription$lambda$20$lambda$19$lambda$18(this.f230293d);
            }
        });
    }

    public final void deleteSubscription(APIPriceInsightsToggleOffAction action) {
        ContextInput u40Var = this.contextInput;
        if (u40Var == null || action == null) {
            return;
        }
        enableToggleUI(false);
        AbstractC46506w0.Companion bVar = AbstractC46506w0.INSTANCE;
        APIPriceInsightsToggleActionData c66493l5 = this.toggleActionData;
        AbstractC46506w0 abstractC46506w0M146519c = bVar.m146519c(c66493l5 != null ? c66493l5.getLowestPredictedPrice() : null);
        APIPriceInsightsToggleActionData c66493l52 = this.toggleActionData;
        AbstractC46506w0 abstractC46506w0M146519c2 = bVar.m146519c(c66493l52 != null ? c66493l52.getLowestPredictedPriceDate() : null);
        APIPriceInsightsToggleActionData c66493l53 = this.toggleActionData;
        AbstractC46506w0 abstractC46506w0M146519c3 = bVar.m146519c(c66493l53 != null ? c66493l53.getPriceTrend() : null);
        APIPriceInsightsToggleActionData c66493l54 = this.toggleActionData;
        requestDeleteSubscription(new DisablePriceTrackingMutation(u40Var, null, bVar.m146518b(action.getPriceShown()), action.getSubscriptionId(), bVar.m146519c(new PriceInsightsDisableMutationDataInput(abstractC46506w0M146519c, abstractC46506w0M146519c2, abstractC46506w0M146519c3, c66493l54 != null ? c66493l54.getTimeSeriesTierShown() : action.getTimeSeriesTierShown())), 2, null), new Function1() { // from class: ol2.j
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return C57925l.deleteSubscription$lambda$26$lambda$25$lambda$23(this.f230300d, (AbstractC76863d) obj);
            }
        }, new Function0() { // from class: ol2.k
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return C57925l.deleteSubscription$lambda$26$lambda$25$lambda$24(this.f230301d);
            }
        });
    }

    public final void enableToggleUI(boolean enabled) {
        this._uiStateEnabled.mo25601h(Boolean.valueOf(enabled));
    }

    @NotNull
    public final InterfaceC5597e0<Boolean> getAutoSubscribeStateFlow() {
        return this.autoSubscribeStateFlow;
    }

    @NotNull
    public final InterfaceC5625s0<Map<String, Object>> getExtensions() {
        return this.extensions;
    }

    @NotNull
    public final InterfaceC5597e0<Boolean> getExternalAutoOptInFlow() {
        return this.externalAutoOptInFlow;
    }

    @NotNull
    public final InterfaceC5625s0<Boolean> getShouldShowComponent() {
        return this.shouldShowComponent;
    }

    @NotNull
    public final InterfaceC5605i0<PriceInsightsEGDSToastData> getToastState() {
        return this.toastState;
    }

    @NotNull
    public final InterfaceC5625s0<ToggleRetryDialogOption> getToggleRetryDialogOption() {
        return this.toggleRetryDialogOption;
    }

    @NotNull
    public final InterfaceC5625s0<Boolean> getToggleState() {
        return this.toggleState;
    }

    @NotNull
    public final InterfaceC5625s0<AbstractC76863d<AndroidPriceInsightsTrackingViewQuery.Data>> getToggleTrackingViewResponse() {
        return this.toggleTrackingViewResponse;
    }

    public final void getTrackingViewQueryResponse(@NotNull AbstractC78634e batching, boolean allowPartialSuccess, boolean refreshAfterSignIn) {
        PriceInsightsSearchContextInput eu2Var;
        Intrinsics.checkNotNullParameter(batching, "batching");
        if (refreshAfterSignIn) {
            this.initialFetchCompleted = false;
        }
        ContextInput u40Var = this.contextInput;
        if (u40Var == null || (eu2Var = this.searchContext) == null) {
            return;
        }
        C84086k.m264625d(C4089e1.m18680a(this), null, null, new b(new AndroidPriceInsightsTrackingViewQuery(u40Var, eu2Var, AbstractC46506w0.INSTANCE.m146519c(getDeeplinkFromSearchContext(this.initialFetchCompleted))), batching, allowPartialSuccess, refreshAfterSignIn, null), 3, null);
    }

    @NotNull
    public final InterfaceC5625s0<Boolean> getUiStateEnabled() {
        return this.uiStateEnabled;
    }

    public final void init(@NotNull InterfaceC76873n sharedUIRepo, @NotNull ContextInput contextInput, @NotNull PriceInsightsSearchContextInput searchContext, @NotNull InterfaceC74590v tracking, @NotNull AbstractC74583o experiment) {
        Intrinsics.checkNotNullParameter(sharedUIRepo, "sharedUIRepo");
        Intrinsics.checkNotNullParameter(contextInput, "contextInput");
        Intrinsics.checkNotNullParameter(searchContext, "searchContext");
        Intrinsics.checkNotNullParameter(tracking, "tracking");
        Intrinsics.checkNotNullParameter(experiment, "experiment");
        this.sharedUIRepo = sharedUIRepo;
        this.contextInput = contextInput;
        this.searchContext = searchContext;
        this.tracking = tracking;
        this.experiment = experiment;
    }

    public final void onRetryDialogDismissed() {
        this._toggleRetryDialogOption.mo25601h(null);
    }

    public final void resetAutoSubscribe() {
        this.autoSubscribeStateFlow.mo25601h(Boolean.FALSE);
    }

    public final void resetComponentVisibility() {
        this._shouldShowComponent.mo25601h(Boolean.FALSE);
    }

    public final void resetExternalAutoOptIn() {
        this.externalAutoOptInFlow.mo25601h(Boolean.FALSE);
    }

    public final void resetExternalOptIn() {
        this.externalOptInPending = false;
    }

    public final void resetToastState() {
        C84086k.m264625d(C4089e1.m18680a(this), null, null, new g(null), 3, null);
    }

    public final void setExtensions(@NotNull Map<String, ? extends Object> extensions) {
        Intrinsics.checkNotNullParameter(extensions, "extensions");
        Object obj = extensions.get("analytics");
        if (obj != null) {
            List list = obj instanceof List ? (List) obj : null;
            Map<String, Object> map = list != null ? (Map) CollectionsKt.firstOrNull(list) : null;
            if (map != null) {
                this._extensions.mo25601h(map);
            }
        }
    }

    public final void setToggleActionData(@NotNull APIPriceInsightsToggleActionData apiPriceInsightsToggleActionData) {
        Intrinsics.checkNotNullParameter(apiPriceInsightsToggleActionData, "apiPriceInsightsToggleActionData");
        this.toggleActionData = apiPriceInsightsToggleActionData;
    }

    public final void toggleComponentVisibility(boolean isCardLoaded, boolean isToggleLoaded) {
        if (isCardLoaded && isToggleLoaded) {
            this._shouldShowComponent.mo25601h(Boolean.TRUE);
        }
    }

    public final void updateSubscription(APIPriceInsightsExistingDialogButtonAction action) {
        PriceInsightsSearchContextInput eu2Var;
        ContextInput u40Var = this.contextInput;
        if (u40Var == null || (eu2Var = this.searchContext) == null) {
            return;
        }
        enableToggleUI(false);
        if (action != null) {
            AbstractC46506w0.Companion bVar = AbstractC46506w0.INSTANCE;
            APIPriceInsightsToggleActionData c66493l5 = this.toggleActionData;
            AbstractC46506w0 abstractC46506w0M146519c = bVar.m146519c(c66493l5 != null ? c66493l5.getLowestPredictedPrice() : null);
            APIPriceInsightsToggleActionData c66493l52 = this.toggleActionData;
            AbstractC46506w0 abstractC46506w0M146519c2 = bVar.m146519c(c66493l52 != null ? c66493l52.getLowestPredictedPriceDate() : null);
            APIPriceInsightsToggleActionData c66493l53 = this.toggleActionData;
            AbstractC46506w0 abstractC46506w0M146519c3 = bVar.m146519c(c66493l53 != null ? c66493l53.getPriceTrend() : null);
            APIPriceInsightsToggleActionData c66493l54 = this.toggleActionData;
            PriceInsightsUpdateMutationDataInput uu2Var = new PriceInsightsUpdateMutationDataInput(abstractC46506w0M146519c, abstractC46506w0M146519c2, abstractC46506w0M146519c3, c66493l54 != null ? c66493l54.getTimeSeriesTierShown() : action.getTimeSeriesTierShown());
            String strM209209e = action.getPriceShown();
            String strM209211g = action.getSubscriptionId();
            UpdatePriceTrackingMutation c74369c = new UpdatePriceTrackingMutation(u40Var, this.externalOptInPending ? bVar.m146519c(getDeeplinkFromSearchContext(false)) : bVar.m146517a(), eu2Var, bVar.m146519c(uu2Var), strM209209e, strM209211g);
            AbstractC74583o abstractC74583o = this.experiment;
            final InterfaceC61717d interfaceC61717dResolveExperimentAndLog = abstractC74583o != null ? abstractC74583o.resolveExperimentAndLog(EnumC78671a.f322566s1.getId()) : null;
            requestUpdateSubscription(c74369c, new Function1() { // from class: ol2.g
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return C57925l.updateSubscription$lambda$34$lambda$33$lambda$32$lambda$30(this.f230297d, interfaceC61717dResolveExperimentAndLog, (AbstractC76863d) obj);
                }
            }, new Function0() { // from class: ol2.h
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return C57925l.updateSubscription$lambda$34$lambda$33$lambda$32$lambda$31(this.f230299d);
                }
            });
        }
    }
}
