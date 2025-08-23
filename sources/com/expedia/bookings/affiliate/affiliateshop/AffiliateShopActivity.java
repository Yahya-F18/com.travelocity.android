package com.expedia.bookings.affiliate.affiliateshop;

import android.content.Intent;
import android.os.Bundle;
import android.view.Window;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import androidx.view.C4092f1;
import androidx.view.C4095g1;
import androidx.view.C4098h1;
import com.expedia.bookings.affiliate.affiliateshop.AffiliateShopActivity;
import com.expedia.bookings.androidcommon.extensions.BoolExtensionsKt;
import com.expedia.bookings.androidcommon.utils.AffiliateTokenSource;
import com.expedia.bookings.data.tnl.TnLMVTValue;
import com.expedia.bookings.tnl.TnLEvaluator;
import com.expedia.bookings.utils.Constants;
import com.expedia.bookings.utils.systemui.WindowDecorExtensionsKt;
import ij2.C34805x;
import kotlin.AffiliatesClientContextInputConfig;
import kotlin.C36771f4;
import kotlin.C36813ia;
import kotlin.C36823j8;
import kotlin.C53482q;
import kotlin.C53493s2;
import kotlin.C53504v1;
import kotlin.C53513x2;
import kotlin.C69943n5;
import kotlin.C72713u0;
import kotlin.InterfaceC53449i1;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import lk1.C44156b;
import lk1.InterfaceC44157c;
import ma.AbstractC46506w0;
import md0.AffiliatesClientContextInput;
import md0.AffiliatesCuratedTripRequestInput;
import md0.AffiliatesPartnerContextInput;
import md0.AffiliatesTravelerCollectionDetailsRequestInput;
import md0.AffiliatesTravelerShopDetailsRequestInput;
import md0.ContextInput;
import md0.VideoExperienceCarousalRequestInput;
import org.jetbrains.annotations.NotNull;
import p163d.C21021e;
import p658v0.C76975c;
import p692w4.AbstractC78835a;
import rz2.C66892f0;
import sj1.C68884w2;

/* compiled from: AffiliateShopActivity.kt */
@Metadata(m122959d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0012\u0010\u001c\u001a\u00020\u001d2\b\u0010\u001e\u001a\u0004\u0018\u00010\u001fH\u0014J\b\u0010 \u001a\u00020!H\u0002R\u001b\u0010\u0004\u001a\u00020\u00058BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\u0006\u0010\u0007R\u001e\u0010\n\u001a\u00020\u000b8\u0006@\u0006X\u0087.¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000fR\u001e\u0010\u0010\u001a\u00020\u00118\u0006@\u0006X\u0087.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0012\u0010\u0013\"\u0004\b\u0014\u0010\u0015R\u001e\u0010\u0016\u001a\u00020\u00178\u0006@\u0006X\u0087.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0018\u0010\u0019\"\u0004\b\u001a\u0010\u001b¨\u0006\"²\u0006\n\u0010#\u001a\u00020!X\u008a\u008e\u0002"}, m122960d2 = {"Lcom/expedia/bookings/affiliate/affiliateshop/AffiliateShopActivity;", "Lcom/expedia/bookings/androidcommon/ui/AbstractAppCompatActivity;", "<init>", "()V", "viewModel", "Lcom/expedia/bookings/affiliate/affiliateshop/AffiliateShopViewModel;", "getViewModel", "()Lcom/expedia/bookings/affiliate/affiliateshop/AffiliateShopViewModel;", "viewModel$delegate", "Lkotlin/Lazy;", "shopQualtricsSurveyImpl", "Lcom/expedia/bookings/affiliate/affiliateshop/ShopQualtricsSurveyImpl;", "getShopQualtricsSurveyImpl", "()Lcom/expedia/bookings/affiliate/affiliateshop/ShopQualtricsSurveyImpl;", "setShopQualtricsSurveyImpl", "(Lcom/expedia/bookings/affiliate/affiliateshop/ShopQualtricsSurveyImpl;)V", "affiliateTokenSource", "Lcom/expedia/bookings/androidcommon/utils/AffiliateTokenSource;", "getAffiliateTokenSource", "()Lcom/expedia/bookings/androidcommon/utils/AffiliateTokenSource;", "setAffiliateTokenSource", "(Lcom/expedia/bookings/androidcommon/utils/AffiliateTokenSource;)V", "tnLEvaluator", "Lcom/expedia/bookings/tnl/TnLEvaluator;", "getTnLEvaluator", "()Lcom/expedia/bookings/tnl/TnLEvaluator;", "setTnLEvaluator", "(Lcom/expedia/bookings/tnl/TnLEvaluator;)V", "onCreate", "", "savedInstanceState", "Landroid/os/Bundle;", "isViewMoreShopsDeeplink", "", "project_travelocityRelease", "isShowCuratedTrip"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes3.dex */
public final class AffiliateShopActivity extends Hilt_AffiliateShopActivity {
    public static final int $stable = 8;
    public AffiliateTokenSource affiliateTokenSource;
    public ShopQualtricsSurveyImpl shopQualtricsSurveyImpl;
    public TnLEvaluator tnLEvaluator;

    /* renamed from: viewModel$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy viewModel;

    public AffiliateShopActivity() {
        final Function0 function0 = null;
        this.viewModel = new C4092f1(Reflection.m123839c(AffiliateShopViewModel.class), new Function0<C4098h1>() { // from class: com.expedia.bookings.affiliate.affiliateshop.AffiliateShopActivity$special$$inlined$viewModels$default$2
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final C4098h1 invoke() {
                return this.getViewModelStore();
            }
        }, new Function0<C4095g1.c>() { // from class: com.expedia.bookings.affiliate.affiliateshop.AffiliateShopActivity$special$$inlined$viewModels$default$1
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final C4095g1.c invoke() {
                return this.getDefaultViewModelProviderFactory();
            }
        }, new Function0<AbstractC78835a>() { // from class: com.expedia.bookings.affiliate.affiliateshop.AffiliateShopActivity$special$$inlined$viewModels$default$3
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final AbstractC78835a invoke() {
                AbstractC78835a abstractC78835a;
                Function0 function02 = function0;
                return (function02 == null || (abstractC78835a = (AbstractC78835a) function02.invoke()) == null) ? this.getDefaultViewModelCreationExtras() : abstractC78835a;
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final AffiliateShopViewModel getViewModel() {
        return (AffiliateShopViewModel) this.viewModel.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean isViewMoreShopsDeeplink() {
        Intent intent = getIntent();
        return BoolExtensionsKt.orFalse(intent != null ? Boolean.valueOf(intent.getBooleanExtra(Constants.ARG_AFFILIATE_VIEW_MORE_SHOPS_DEEPLINK, false)) : null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean onCreate$lambda$1(InterfaceC53449i1<Boolean> interfaceC53449i1) {
        return interfaceC53449i1.getValue().booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onCreate$lambda$2(InterfaceC53449i1<Boolean> interfaceC53449i1, boolean z14) {
        interfaceC53449i1.setValue(Boolean.valueOf(z14));
    }

    @NotNull
    public final AffiliateTokenSource getAffiliateTokenSource() {
        AffiliateTokenSource affiliateTokenSource = this.affiliateTokenSource;
        if (affiliateTokenSource != null) {
            return affiliateTokenSource;
        }
        Intrinsics.m123828w("affiliateTokenSource");
        return null;
    }

    @NotNull
    public final ShopQualtricsSurveyImpl getShopQualtricsSurveyImpl() {
        ShopQualtricsSurveyImpl shopQualtricsSurveyImpl = this.shopQualtricsSurveyImpl;
        if (shopQualtricsSurveyImpl != null) {
            return shopQualtricsSurveyImpl;
        }
        Intrinsics.m123828w("shopQualtricsSurveyImpl");
        return null;
    }

    @NotNull
    public final TnLEvaluator getTnLEvaluator() {
        TnLEvaluator tnLEvaluator = this.tnLEvaluator;
        if (tnLEvaluator != null) {
            return tnLEvaluator;
        }
        Intrinsics.m123828w("tnLEvaluator");
        return null;
    }

    @Override // com.expedia.bookings.affiliate.affiliateshop.Hilt_AffiliateShopActivity, com.expedia.bookings.androidcommon.p071ui.AbstractAppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        Window window = getWindow();
        window.setStatusBarColor(0);
        window.setNavigationBarColor(0);
        Intrinsics.m123812g(window);
        WindowDecorExtensionsKt.setDecorFullScreenMode(window);
        Intent intent = getIntent();
        final String stringExtra = intent != null ? intent.getStringExtra(Constants.ARG_AFFILIATE_SHOP_NAME) : null;
        Intent intent2 = getIntent();
        String stringExtra2 = intent2 != null ? intent2.getStringExtra(Constants.ARG_AFFILIATE_SHOP_COLLECTION_NAME) : null;
        Intent intent3 = getIntent();
        String stringExtra3 = intent3 != null ? intent3.getStringExtra(Constants.ARG_AFFILIATE_SHOP_VIDEO_ID) : null;
        Intent intent4 = getIntent();
        String stringExtra4 = intent4 != null ? intent4.getStringExtra(Constants.ARG_AFFILIATE_CURATED_TRIP_HANDLE) : null;
        Intent intent5 = getIntent();
        final Boolean boolValueOf = intent5 != null ? Boolean.valueOf(intent5.getBooleanExtra(Constants.ARG_AFFILIATE_SHOP_COLLECTION_CROSS_DISMISS_FLOW, false)) : null;
        getViewModel().processShopDeepLink(stringExtra, stringExtra2, stringExtra3, stringExtra4);
        final InterfaceC53449i1 interfaceC53449i1M167685f = C53513x2.m167685f(Boolean.TRUE, null, 2, null);
        C21021e.m61612b(this, null, C76975c.m241306c(545065015, true, new Function2<InterfaceC3048a, Integer, Unit>() { // from class: com.expedia.bookings.affiliate.affiliateshop.AffiliateShopActivity.onCreate.2

            /* compiled from: AffiliateShopActivity.kt */
            @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
            @SourceDebugExtension
            /* renamed from: com.expedia.bookings.affiliate.affiliateshop.AffiliateShopActivity$onCreate$2$1, reason: invalid class name */
            public static final class AnonymousClass1 implements Function2<InterfaceC3048a, Integer, Unit> {
                final /* synthetic */ Boolean $collectionCrossDimissFlow;
                final /* synthetic */ InterfaceC53449i1<Boolean> $isShowCuratedTrip$delegate;
                final /* synthetic */ String $shopName;
                final /* synthetic */ AffiliateShopActivity this$0;

                public AnonymousClass1(AffiliateShopActivity affiliateShopActivity, Boolean bool, String str, InterfaceC53449i1<Boolean> interfaceC53449i1) {
                    this.this$0 = affiliateShopActivity;
                    this.$collectionCrossDimissFlow = bool;
                    this.$shopName = str;
                    this.$isShowCuratedTrip$delegate = interfaceC53449i1;
                }

                /* JADX INFO: Access modifiers changed from: private */
                public static final Unit invoke$lambda$2$lambda$1$lambda$0(Boolean bool, AffiliateShopActivity affiliateShopActivity) {
                    if (Intrinsics.m123810e(bool, Boolean.TRUE)) {
                        affiliateShopActivity.finish();
                    }
                    return Unit.f159932a;
                }

                /* JADX INFO: Access modifiers changed from: private */
                public static final Unit invoke$lambda$6$lambda$5$lambda$4$lambda$3(AffiliateShopActivity affiliateShopActivity) {
                    affiliateShopActivity.getViewModel().resetVideoExperienceRequestInput();
                    return Unit.f159932a;
                }

                /* JADX INFO: Access modifiers changed from: private */
                public static final Unit invoke$lambda$9$lambda$8$lambda$7(InterfaceC53449i1 interfaceC53449i1) {
                    AffiliateShopActivity.onCreate$lambda$2(interfaceC53449i1, false);
                    return Unit.f159932a;
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
                    invoke(interfaceC3048a, num.intValue());
                    return Unit.f159932a;
                }

                public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
                    C36771f4 c36771f4;
                    InterfaceC3048a interfaceC3048a2 = interfaceC3048a;
                    if ((i14 & 3) == 2 && interfaceC3048a2.mo12229d()) {
                        interfaceC3048a2.mo12256p();
                        return;
                    }
                    if (C3049b.m12463J()) {
                        C3049b.m12472S(593162449, i14, -1, "com.expedia.bookings.affiliate.affiliateshop.AffiliateShopActivity.onCreate.<anonymous>.<anonymous> (AffiliateShopActivity.kt:77)");
                    }
                    C36771f4 c36771f42 = C36771f4.f141304a;
                    c36771f42.m110182m(C66892f0.m209675E(interfaceC3048a2, 0));
                    AbstractC46506w0.Companion companion = AbstractC46506w0.INSTANCE;
                    c36771f42.m110180k(new C36823j8(new AffiliatesClientContextInputConfig(null, null, null, null, companion.m146518b(new AffiliatesPartnerContextInput(companion.m146518b(this.this$0.getAffiliateTokenSource().getToken()))), 15, null)).m110312a());
                    if (this.this$0.isViewMoreShopsDeeplink()) {
                        interfaceC3048a2.mo12271u(1176646250);
                        C72713u0.m229040b(C66892f0.m209675E(interfaceC3048a2, 0), c36771f42.m110173d(), null, null, null, false, null, null, null, interfaceC3048a, 0, 508);
                        interfaceC3048a2 = interfaceC3048a;
                        interfaceC3048a2.mo12262r();
                        c36771f4 = c36771f42;
                    } else {
                        interfaceC3048a2.mo12271u(1176884299);
                        C53504v1<InterfaceC44157c> c53504v1M167645d = C44156b.m138993c().m167645d(this.this$0.getShopQualtricsSurveyImpl());
                        final AffiliateShopActivity affiliateShopActivity = this.this$0;
                        C53482q.m167585a(c53504v1M167645d, C76975c.m241308e(-537902283, true, new Function2<InterfaceC3048a, Integer, Unit>() { // from class: com.expedia.bookings.affiliate.affiliateshop.AffiliateShopActivity.onCreate.2.1.1
                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a3, Integer num) {
                                invoke(interfaceC3048a3, num.intValue());
                                return Unit.f159932a;
                            }

                            public final void invoke(InterfaceC3048a interfaceC3048a3, int i15) {
                                if ((i15 & 3) == 2 && interfaceC3048a3.mo12229d()) {
                                    interfaceC3048a3.mo12256p();
                                    return;
                                }
                                if (C3049b.m12463J()) {
                                    C3049b.m12472S(-537902283, i15, -1, "com.expedia.bookings.affiliate.affiliateshop.AffiliateShopActivity.onCreate.<anonymous>.<anonymous>.<anonymous> (AffiliateShopActivity.kt:98)");
                                }
                                AffiliatesTravelerShopDetailsRequestInput affiliatesTravelerShopDetailsRequestInput = (AffiliatesTravelerShopDetailsRequestInput) C53493s2.m167615b(affiliateShopActivity.getViewModel().getAffiliatesTravelerShopDetailsRequestInput(), null, interfaceC3048a3, 0, 1).getValue();
                                if (affiliatesTravelerShopDetailsRequestInput != null) {
                                    C36813ia.m110290b(C66892f0.m209675E(interfaceC3048a3, 0), C36771f4.f141304a.m110173d(), affiliatesTravelerShopDetailsRequestInput, null, null, null, false, null, null, null, interfaceC3048a3, 0, 1016);
                                }
                                if (C3049b.m12463J()) {
                                    C3049b.m12471R();
                                }
                            }
                        }, interfaceC3048a2, 54), interfaceC3048a2, C53504v1.f214261i | 48);
                        AffiliatesTravelerCollectionDetailsRequestInput affiliatesTravelerCollectionDetailsRequestInput = (AffiliatesTravelerCollectionDetailsRequestInput) C53493s2.m167615b(this.this$0.getViewModel().getAffiliateTravellerCollectionDetailsRequestInput(), null, interfaceC3048a2, 0, 1).getValue();
                        if (affiliatesTravelerCollectionDetailsRequestInput == null) {
                            c36771f4 = c36771f42;
                        } else {
                            final Boolean bool = this.$collectionCrossDimissFlow;
                            final AffiliateShopActivity affiliateShopActivity2 = this.this$0;
                            ContextInput contextInputM209675E = C66892f0.m209675E(interfaceC3048a2, 0);
                            AffiliatesClientContextInput affiliatesClientContextInputM110173d = c36771f42.m110173d();
                            interfaceC3048a2.mo12271u(2062131588);
                            boolean zMo12268t = interfaceC3048a2.mo12268t(bool) | interfaceC3048a2.mo12203Q(affiliateShopActivity2);
                            Object objMo12199O = interfaceC3048a2.mo12199O();
                            if (zMo12268t || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                                objMo12199O = new Function0() { // from class: com.expedia.bookings.affiliate.affiliateshop.a
                                    @Override // kotlin.jvm.functions.Function0
                                    public final Object invoke() {
                                        return AffiliateShopActivity.C99792.AnonymousClass1.invoke$lambda$2$lambda$1$lambda$0(bool, affiliateShopActivity2);
                                    }
                                };
                                interfaceC3048a2.mo12187I(objMo12199O);
                            }
                            interfaceC3048a2.mo12262r();
                            c36771f4 = c36771f42;
                            C68884w2.m215245b(contextInputM209675E, affiliatesClientContextInputM110173d, affiliatesTravelerCollectionDetailsRequestInput, null, null, null, false, null, null, null, (Function0) objMo12199O, interfaceC3048a2, 0, 0, 1016);
                            Unit unit = Unit.f159932a;
                        }
                        interfaceC3048a2.mo12262r();
                    }
                    interfaceC3048a2.mo12271u(1562025568);
                    Object value = C53493s2.m167615b(this.this$0.getViewModel().getVideoExperienceRequestInput(), null, interfaceC3048a2, 0, 1).getValue();
                    String str = this.$shopName;
                    final AffiliateShopActivity affiliateShopActivity3 = this.this$0;
                    VideoExperienceCarousalRequestInput videoExperienceCarousalRequestInput = (VideoExperienceCarousalRequestInput) value;
                    interfaceC3048a2.mo12271u(1562026480);
                    if (videoExperienceCarousalRequestInput != null) {
                        Intrinsics.m123812g(str);
                        interfaceC3048a2.mo12271u(1943702040);
                        boolean zMo12203Q = interfaceC3048a2.mo12203Q(affiliateShopActivity3);
                        Object objMo12199O2 = interfaceC3048a2.mo12199O();
                        if (zMo12203Q || objMo12199O2 == InterfaceC3048a.INSTANCE.m12453a()) {
                            objMo12199O2 = new Function0() { // from class: com.expedia.bookings.affiliate.affiliateshop.b
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return AffiliateShopActivity.C99792.AnonymousClass1.invoke$lambda$6$lambda$5$lambda$4$lambda$3(affiliateShopActivity3);
                                }
                            };
                            interfaceC3048a2.mo12187I(objMo12199O2);
                        }
                        interfaceC3048a2.mo12262r();
                        C34805x.m103715b(null, videoExperienceCarousalRequestInput, null, null, null, false, null, null, null, str, (Function0) objMo12199O2, interfaceC3048a2, 0, 0, 509);
                        Unit unit2 = Unit.f159932a;
                    }
                    interfaceC3048a2.mo12262r();
                    interfaceC3048a2.mo12262r();
                    AffiliatesCuratedTripRequestInput affiliatesCuratedTripRequestInput = (AffiliatesCuratedTripRequestInput) C53493s2.m167615b(this.this$0.getViewModel().getCuratedTripRequestInput(), null, interfaceC3048a2, 0, 1).getValue();
                    if (affiliatesCuratedTripRequestInput != null) {
                        AffiliateShopActivity affiliateShopActivity4 = this.this$0;
                        final InterfaceC53449i1<Boolean> interfaceC53449i1 = this.$isShowCuratedTrip$delegate;
                        interfaceC3048a2.mo12271u(1562043027);
                        if (AffiliateShopActivity.onCreate$lambda$1(interfaceC53449i1) && TnLEvaluator.DefaultImpls.isVariant$default(affiliateShopActivity4.getTnLEvaluator(), TnLMVTValue.CURATED_TRIP_ANDROID, false, 2, null)) {
                            ContextInput contextInputM209675E2 = C66892f0.m209675E(interfaceC3048a2, 0);
                            AffiliatesClientContextInput affiliatesClientContextInputM110173d2 = c36771f4.m110173d();
                            interfaceC3048a2.mo12271u(2062170378);
                            boolean zMo12268t2 = interfaceC3048a2.mo12268t(interfaceC53449i1);
                            Object objMo12199O3 = interfaceC3048a2.mo12199O();
                            if (zMo12268t2 || objMo12199O3 == InterfaceC3048a.INSTANCE.m12453a()) {
                                objMo12199O3 = new Function0() { // from class: com.expedia.bookings.affiliate.affiliateshop.c
                                    @Override // kotlin.jvm.functions.Function0
                                    public final Object invoke() {
                                        return AffiliateShopActivity.C99792.AnonymousClass1.invoke$lambda$9$lambda$8$lambda$7(interfaceC53449i1);
                                    }
                                };
                                interfaceC3048a2.mo12187I(objMo12199O3);
                            }
                            interfaceC3048a2.mo12262r();
                            C69943n5.m218298b(contextInputM209675E2, affiliatesClientContextInputM110173d2, affiliatesCuratedTripRequestInput, null, null, null, false, null, null, null, (Function0) objMo12199O3, interfaceC3048a, 0, 0, 1016);
                        }
                        interfaceC3048a.mo12262r();
                    }
                    if (C3049b.m12463J()) {
                        C3049b.m12471R();
                    }
                }
            }

            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
                invoke(interfaceC3048a, num.intValue());
                return Unit.f159932a;
            }

            public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
                if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                    interfaceC3048a.mo12256p();
                    return;
                }
                if (C3049b.m12463J()) {
                    C3049b.m12472S(545065015, i14, -1, "com.expedia.bookings.affiliate.affiliateshop.AffiliateShopActivity.onCreate.<anonymous> (AffiliateShopActivity.kt:76)");
                }
                kotlin.Function0.m31516e(C76975c.m241308e(593162449, true, new AnonymousClass1(AffiliateShopActivity.this, boolValueOf, stringExtra, interfaceC53449i1M167685f), interfaceC3048a, 54), interfaceC3048a, 6);
                if (C3049b.m12463J()) {
                    C3049b.m12471R();
                }
            }
        }), 1, null);
    }

    public final void setAffiliateTokenSource(@NotNull AffiliateTokenSource affiliateTokenSource) {
        Intrinsics.checkNotNullParameter(affiliateTokenSource, "<set-?>");
        this.affiliateTokenSource = affiliateTokenSource;
    }

    public final void setShopQualtricsSurveyImpl(@NotNull ShopQualtricsSurveyImpl shopQualtricsSurveyImpl) {
        Intrinsics.checkNotNullParameter(shopQualtricsSurveyImpl, "<set-?>");
        this.shopQualtricsSurveyImpl = shopQualtricsSurveyImpl;
    }

    public final void setTnLEvaluator(@NotNull TnLEvaluator tnLEvaluator) {
        Intrinsics.checkNotNullParameter(tnLEvaluator, "<set-?>");
        this.tnLEvaluator = tnLEvaluator;
    }
}
