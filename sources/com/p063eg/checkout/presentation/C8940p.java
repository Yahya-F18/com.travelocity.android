package com.p063eg.checkout.presentation;

import androidx.view.AbstractC4086d1;
import androidx.view.C4089e1;
import androidx.view.C4135s0;
import aw3.C5609k0;
import aw3.C5629u0;
import aw3.InterfaceC5595d0;
import aw3.InterfaceC5597e0;
import aw3.InterfaceC5605i0;
import aw3.InterfaceC5625s0;
import com.expedia.bookings.androidcommon.checkout.CheckoutIdentifiers;
import com.expedia.bookings.androidcommon.socialshare.ShareBannerProvider;
import com.expedia.bookings.androidcommon.socialshare.ShareParams;
import com.expedia.bookings.androidcommon.socialshare.utils.IShareUtils;
import com.expedia.bookings.androidcommon.utils.BrandNameSource;
import com.expedia.bookings.data.tnl.TnLMVTValue;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.bookings.platformfeatures.user.IBaseUserStateManager;
import com.expedia.bookings.tnl.EvaluationDataExtensionsKt;
import com.expedia.bookings.tnl.TnLEvaluator;
import com.expedia.bookings.utils.Constants;
import com.expedia.performance.tracker.model.ScreenId;
import com.expediagroup.p150ui.platform.mojo.protocol.model.Element;
import com.google.android.gms.fido.u2f.api.common.RegisterRequest;
import com.p063eg.checkout.presentation.AbstractC8939o;
import du3.C23268a;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import md0.xx1;
import org.jetbrains.annotations.NotNull;
import pk0.AbstractC60450x;
import rk0.C65649d;
import tj0.InterfaceC72640c0;
import tj0.ViewInit;
import xv3.C84086k;
import xv3.InterfaceC84103o0;
import yk0.EnumC85665e;

/* compiled from: CheckoutActivityViewModel.kt */
@Metadata(m122959d1 = {"\u0000\u0092\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0002\b\u0018\n\u0002\u0010%\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0001\u0018\u00002\u00020\u0001BA\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\f\u0012\u0006\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b\u0010\u0010\u0011J\u000f\u0010\u0013\u001a\u00020\u0012H\u0000¢\u0006\u0004\b\u0013\u0010\u0014J!\u0010\u0019\u001a\u00020\u00122\u0006\u0010\u0016\u001a\u00020\u00152\b\u0010\u0018\u001a\u0004\u0018\u00010\u0017H\u0000¢\u0006\u0004\b\u0019\u0010\u001aJ\u0019\u0010\u001b\u001a\u0004\u0018\u00010\u00172\u0006\u0010\u0016\u001a\u00020\u0015H\u0000¢\u0006\u0004\b\u001b\u0010\u001cJ\u000f\u0010\u001e\u001a\u00020\u001dH\u0000¢\u0006\u0004\b\u001e\u0010\u001fJ\u0015\u0010 \u001a\u00020\u00122\u0006\u0010\u0018\u001a\u00020\u001d¢\u0006\u0004\b \u0010!J\r\u0010\"\u001a\u00020\u001d¢\u0006\u0004\b\"\u0010\u001fJ\r\u0010#\u001a\u00020\u0012¢\u0006\u0004\b#\u0010\u0014J\r\u0010$\u001a\u00020\u0012¢\u0006\u0004\b$\u0010\u0014J\u0011\u0010&\u001a\u0004\u0018\u00010%H\u0000¢\u0006\u0004\b&\u0010'J\u000f\u0010(\u001a\u00020%H\u0000¢\u0006\u0004\b(\u0010'J\u000f\u0010)\u001a\u00020\u0012H\u0002¢\u0006\u0004\b)\u0010\u0014R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b*\u0010+\u001a\u0004\b,\u0010-R\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b.\u0010/\u001a\u0004\b0\u00101R\u0017\u0010\t\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b2\u00103\u001a\u0004\b4\u00105R\u0017\u0010\u000b\u001a\u00020\n8\u0006¢\u0006\f\n\u0004\b6\u00107\u001a\u0004\b8\u00109R\u0014\u0010\r\u001a\u00020\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b:\u0010;R\u0014\u0010\u000f\u001a\u00020\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b<\u0010=R\"\u0010A\u001a\u0010\u0012\u0004\u0012\u00020\u0015\u0012\u0006\u0012\u0004\u0018\u00010\u00170>8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b?\u0010@R\u001d\u0010H\u001a\b\u0012\u0004\u0012\u00020C0B8\u0006¢\u0006\f\n\u0004\bD\u0010E\u001a\u0004\bF\u0010GR\u001a\u0010M\u001a\b\u0012\u0004\u0012\u00020J0I8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bK\u0010LR$\u0010U\u001a\u0004\u0018\u00010N8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bO\u0010P\u001a\u0004\bQ\u0010R\"\u0004\bS\u0010TR\u001a\u0010Y\u001a\b\u0012\u0004\u0012\u00020\u001d0V8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bW\u0010XR\u001d\u0010\\\u001a\b\u0012\u0004\u0012\u00020\u001d0B8\u0006¢\u0006\f\n\u0004\bZ\u0010E\u001a\u0004\b[\u0010GR\u0017\u0010`\u001a\b\u0012\u0004\u0012\u00020J0]8F¢\u0006\u0006\u001a\u0004\b^\u0010_R\u0013\u0010b\u001a\u0004\u0018\u00010%8F¢\u0006\u0006\u001a\u0004\ba\u0010'¨\u0006c"}, m122960d2 = {"Lcom/eg/checkout/presentation/p;", "Landroidx/lifecycle/d1;", "Landroidx/lifecycle/s0;", "savedStateHandle", "Lcom/expedia/bookings/androidcommon/socialshare/ShareBannerProvider;", "shareBannerProvider", "Lcom/expedia/bookings/androidcommon/socialshare/utils/IShareUtils;", "shareUtil", "Lcom/expedia/bookings/tnl/TnLEvaluator;", "tnLEvaluator", "Ltj0/c0;", "rumTrackerProvider", "Lcom/expedia/bookings/platformfeatures/user/IBaseUserStateManager;", "baseUserStateManager", "Lcom/expedia/bookings/androidcommon/utils/BrandNameSource;", "brandNameProvider", "<init>", "(Landroidx/lifecycle/s0;Lcom/expedia/bookings/androidcommon/socialshare/ShareBannerProvider;Lcom/expedia/bookings/androidcommon/socialshare/utils/IShareUtils;Lcom/expedia/bookings/tnl/TnLEvaluator;Ltj0/c0;Lcom/expedia/bookings/platformfeatures/user/IBaseUserStateManager;Lcom/expedia/bookings/androidcommon/utils/BrandNameSource;)V", "", "A3", "()V", "Lyk0/e;", Element.JSON_PROPERTY_KEY, "", "value", "D3", "(Lyk0/e;Ljava/lang/Object;)V", "v3", "(Lyk0/e;)Ljava/lang/Object;", "", "y3", "()Z", "E3", "(Z)V", "z3", "B3", "G3", "", "p3", "()Ljava/lang/String;", "x3", "F3", "d", "Lcom/expedia/bookings/androidcommon/socialshare/ShareBannerProvider;", "getShareBannerProvider", "()Lcom/expedia/bookings/androidcommon/socialshare/ShareBannerProvider;", "e", "Lcom/expedia/bookings/androidcommon/socialshare/utils/IShareUtils;", "u3", "()Lcom/expedia/bookings/androidcommon/socialshare/utils/IShareUtils;", PhoneLaunchActivity.TAG, "Lcom/expedia/bookings/tnl/TnLEvaluator;", "getTnLEvaluator", "()Lcom/expedia/bookings/tnl/TnLEvaluator;", "g", "Ltj0/c0;", "getRumTrackerProvider", "()Ltj0/c0;", "h", "Lcom/expedia/bookings/platformfeatures/user/IBaseUserStateManager;", "i", "Lcom/expedia/bookings/androidcommon/utils/BrandNameSource;", "", "j", "Ljava/util/Map;", "sharedData", "Law3/s0;", "Lcom/expedia/bookings/androidcommon/checkout/CheckoutIdentifiers;", "k", "Law3/s0;", "r3", "()Law3/s0;", "checkoutIdentifiersFlow", "Law3/d0;", "Lcom/eg/checkout/presentation/o;", "l", "Law3/d0;", "_checkoutActivityUiEventFlow", "Lcom/expedia/bookings/androidcommon/socialshare/ShareParams;", "m", "Lcom/expedia/bookings/androidcommon/socialshare/ShareParams;", "t3", "()Lcom/expedia/bookings/androidcommon/socialshare/ShareParams;", "C3", "(Lcom/expedia/bookings/androidcommon/socialshare/ShareParams;)V", "shareParams", "Law3/e0;", "n", "Law3/e0;", "_showShareBanner", "o", "w3", "showShareBanner", "Law3/i0;", "q3", "()Law3/i0;", "checkoutActivityUiEventFlow", "s3", "lob", "checkout_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: com.eg.checkout.presentation.p */
/* loaded from: classes17.dex */
public final class C8940p extends AbstractC4086d1 {

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final ShareBannerProvider shareBannerProvider;

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public final IShareUtils shareUtil;

    /* renamed from: f, reason: from kotlin metadata */
    @NotNull
    public final TnLEvaluator tnLEvaluator;

    /* renamed from: g, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC72640c0 rumTrackerProvider;

    /* renamed from: h, reason: from kotlin metadata */
    @NotNull
    public final IBaseUserStateManager baseUserStateManager;

    /* renamed from: i, reason: from kotlin metadata */
    @NotNull
    public final BrandNameSource brandNameProvider;

    /* renamed from: j, reason: from kotlin metadata */
    @NotNull
    public final Map<EnumC85665e, Object> sharedData;

    /* renamed from: k, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC5625s0<CheckoutIdentifiers> checkoutIdentifiersFlow;

    /* renamed from: l, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC5595d0<AbstractC8939o> _checkoutActivityUiEventFlow;

    /* renamed from: m, reason: from kotlin metadata */
    public ShareParams shareParams;

    /* renamed from: n, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC5597e0<Boolean> _showShareBanner;

    /* renamed from: o, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC5625s0<Boolean> showShareBanner;

    /* compiled from: CheckoutActivityViewModel.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: com.eg.checkout.presentation.p$a */
    public /* synthetic */ class a {

        /* renamed from: a */
        public static final /* synthetic */ int[] f44545a;

        static {
            int[] iArr = new int[xx1.values().length];
            try {
                iArr[xx1.f206408l.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[xx1.f206406j.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[xx1.f206403g.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[xx1.f206409m.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            f44545a = iArr;
        }
    }

    /* compiled from: CheckoutActivityViewModel.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.checkout.presentation.CheckoutActivityViewModel$onActivityResultHandled$1", m123675f = "CheckoutActivityViewModel.kt", m123676l = {RegisterRequest.U2F_V1_CHALLENGE_BYTE_LENGTH}, m123677m = "invokeSuspend")
    /* renamed from: com.eg.checkout.presentation.p$b */
    public static final class b extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f44546d;

        public b(Continuation<? super b> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return C8940p.this.new b(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objM68194g = C23268a.m68194g();
            int i14 = this.f44546d;
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                InterfaceC5595d0 interfaceC5595d0 = C8940p.this._checkoutActivityUiEventFlow;
                AbstractC8939o.a aVar = AbstractC8939o.a.f44532a;
                this.f44546d = 1;
                if (interfaceC5595d0.emit(aVar, this) == objM68194g) {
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
            return ((b) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    public C8940p(@NotNull C4135s0 savedStateHandle, @NotNull ShareBannerProvider shareBannerProvider, @NotNull IShareUtils shareUtil, @NotNull TnLEvaluator tnLEvaluator, @NotNull InterfaceC72640c0 rumTrackerProvider, @NotNull IBaseUserStateManager baseUserStateManager, @NotNull BrandNameSource brandNameProvider) {
        Intrinsics.checkNotNullParameter(savedStateHandle, "savedStateHandle");
        Intrinsics.checkNotNullParameter(shareBannerProvider, "shareBannerProvider");
        Intrinsics.checkNotNullParameter(shareUtil, "shareUtil");
        Intrinsics.checkNotNullParameter(tnLEvaluator, "tnLEvaluator");
        Intrinsics.checkNotNullParameter(rumTrackerProvider, "rumTrackerProvider");
        Intrinsics.checkNotNullParameter(baseUserStateManager, "baseUserStateManager");
        Intrinsics.checkNotNullParameter(brandNameProvider, "brandNameProvider");
        this.shareBannerProvider = shareBannerProvider;
        this.shareUtil = shareUtil;
        this.tnLEvaluator = tnLEvaluator;
        this.rumTrackerProvider = rumTrackerProvider;
        this.baseUserStateManager = baseUserStateManager;
        this.brandNameProvider = brandNameProvider;
        m35641F3();
        this.sharedData = new LinkedHashMap();
        this.checkoutIdentifiersFlow = savedStateHandle.m18774h("CHECKOUT_IDENTIFIERS", new CheckoutIdentifiers(null, null, null, null, null, null, null, null, null, 511, null));
        this._checkoutActivityUiEventFlow = C5609k0.m25715b(0, 0, null, 7, null);
        InterfaceC5597e0<Boolean> interfaceC5597e0M25784a = C5629u0.m25784a(Boolean.FALSE);
        this._showShareBanner = interfaceC5597e0M25784a;
        this.showShareBanner = interfaceC5597e0M25784a;
    }

    /* renamed from: A3 */
    public final void m35636A3() {
        C84086k.m264625d(C4089e1.m18680a(this), null, null, new b(null), 3, null);
    }

    /* renamed from: B3 */
    public final void m35637B3() {
        m35640E3(false);
        this.shareBannerProvider.getShareBannerViewModel().trackCloseEvent(Constants.PAGE_NAME_ITIN_CONFIRMATION, m35646s3(), null);
    }

    /* renamed from: C3 */
    public final void m35638C3(ShareParams shareParams) {
        this.shareParams = shareParams;
    }

    /* renamed from: D3 */
    public final void m35639D3(@NotNull EnumC85665e key, Object value) {
        Intrinsics.checkNotNullParameter(key, "key");
        this.sharedData.put(key, value);
    }

    /* renamed from: E3 */
    public final void m35640E3(boolean value) {
        this._showShareBanner.setValue(Boolean.valueOf(value));
    }

    /* renamed from: F3 */
    public final void m35641F3() {
        InterfaceC72640c0 interfaceC72640c0 = this.rumTrackerProvider;
        ScreenId screenId = ScreenId.CHECKOUT_NATIVE;
        interfaceC72640c0.trackEvent(new ViewInit(screenId.getId(), screenId.getId(), C65649d.m205272a(this.tnLEvaluator), null, 8, null));
    }

    /* renamed from: G3 */
    public final void m35642G3() {
        this.shareBannerProvider.getShareBannerViewModel().trackShareEvent(Constants.PAGE_NAME_ITIN_CONFIRMATION, m35646s3(), null);
    }

    @NotNull
    public final ShareBannerProvider getShareBannerProvider() {
        return this.shareBannerProvider;
    }

    /* renamed from: p3 */
    public final String m35643p3() {
        return this.checkoutIdentifiersFlow.getValue().getLaunchScreen();
    }

    @NotNull
    /* renamed from: q3 */
    public final InterfaceC5605i0<AbstractC8939o> m35644q3() {
        return this._checkoutActivityUiEventFlow;
    }

    @NotNull
    /* renamed from: r3 */
    public final InterfaceC5625s0<CheckoutIdentifiers> m35645r3() {
        return this.checkoutIdentifiersFlow;
    }

    /* renamed from: s3 */
    public final String m35646s3() {
        int i14 = a.f44545a[this.checkoutIdentifiersFlow.getValue().getLineOfBusiness().ordinal()];
        if (i14 == 1) {
            return Constants.ITIN_CONFIRMATION_HOTEL_LOB;
        }
        if (i14 == 2) {
            return Constants.ITIN_CONFIRMATION_FLIGHT_LOB;
        }
        if (i14 == 3) {
            return "LX";
        }
        if (i14 != 4) {
            return null;
        }
        return Constants.ITIN_CONFIRMATION_PACKAGES_LOB;
    }

    /* renamed from: t3, reason: from getter */
    public final ShareParams getShareParams() {
        return this.shareParams;
    }

    @NotNull
    /* renamed from: u3, reason: from getter */
    public final IShareUtils getShareUtil() {
        return this.shareUtil;
    }

    /* renamed from: v3 */
    public final Object m35649v3(@NotNull EnumC85665e key) {
        Intrinsics.checkNotNullParameter(key, "key");
        return this.sharedData.get(key);
    }

    @NotNull
    /* renamed from: w3 */
    public final InterfaceC5625s0<Boolean> m35650w3() {
        return this.showShareBanner;
    }

    @NotNull
    /* renamed from: x3 */
    public final String m35651x3() {
        String checkoutUrl = this.checkoutIdentifiersFlow.getValue().getCheckoutUrl();
        if (checkoutUrl != null && checkoutUrl.length() != 0) {
            TnLEvaluator.DefaultImpls.getEvaluationData$default(this.tnLEvaluator, TnLMVTValue.HYBRID_CHECKOUT_TRAFFIC_CONTROLLER, false, 2, null).getBucketValue();
            TnLEvaluator.DefaultImpls.getEvaluationData$default(this.tnLEvaluator, TnLMVTValue.HYBRID_CHECKOUT_NATIVE_CHECKOUT_AA, false, 2, null).getBucketValue();
            TnLEvaluator.DefaultImpls.getEvaluationData$default(this.tnLEvaluator, TnLMVTValue.HYBRID_CHECKOUT_NATIVE_CHECKOUT_AB, false, 2, null).getBucketValue();
            TnLEvaluator.DefaultImpls.getEvaluationData$default(this.tnLEvaluator, TnLMVTValue.NATIVE_CHECKOUT_EXPERIENCE, false, 2, null).getBucketValue();
        }
        String sessionId = this.checkoutIdentifiersFlow.getValue().getSessionId();
        return (sessionId == null || sessionId.length() == 0) ? AbstractC60450x.d.f240379c.getRoute() : (TnLEvaluator.DefaultImpls.isVariantOne$default(this.tnLEvaluator, TnLMVTValue.HYBRID_CHECKOUT_TRAFFIC_CONTROLLER, false, 2, null) || TnLEvaluator.DefaultImpls.isVariantOne$default(this.tnLEvaluator, TnLMVTValue.NATIVE_CHECKOUT_EXPERIENCE, false, 2, null)) ? AbstractC60450x.a.f240376c.getRoute() : AbstractC60450x.d.f240379c.getRoute();
    }

    /* renamed from: y3 */
    public final boolean m35652y3() {
        return EvaluationDataExtensionsKt.isVariant(this.tnLEvaluator.evaluate(TnLMVTValue.CHECKOUT_EXIT_SHEET.getExperimentId()));
    }

    /* renamed from: z3 */
    public final boolean m35653z3() {
        return Intrinsics.m123810e(this.brandNameProvider.getBrandConfigFlavor(), "expedia") && this.baseUserStateManager.isUserAuthenticated();
    }
}
