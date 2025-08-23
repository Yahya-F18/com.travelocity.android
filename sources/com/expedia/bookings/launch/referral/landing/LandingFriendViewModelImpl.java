package com.expedia.bookings.launch.referral.landing;

import android.content.Context;
import android.util.Log;
import androidx.view.AbstractC4086d1;
import androidx.view.C4089e1;
import aw3.C5608k;
import aw3.C5629u0;
import aw3.InterfaceC5597e0;
import aw3.InterfaceC5606j;
import aw3.InterfaceC5625s0;
import com.expedia.account.user.IUserStateManager;
import com.expedia.bookings.androidcommon.pos.PointOfSaleSource;
import com.expedia.bookings.androidcommon.signin.AccountTab;
import com.expedia.bookings.androidcommon.signin.SignInLauncher;
import com.expedia.bookings.androidcommon.signin.SignInOptions;
import com.expedia.bookings.androidcommon.utils.chromestab.ChromeTabsHelper;
import com.expedia.bookings.data.referral.ReferralConfigResponse;
import com.expedia.bookings.launch.referral.FriendReferralLauncher;
import com.expedia.bookings.launch.referral.ShortJourneyConstants;
import com.expedia.bookings.launch.referral.landing.LandingFriendViewModelImpl;
import com.expedia.bookings.platformfeatures.user.UserLoginStateChangeListener;
import com.expedia.bookings.utils.navigation.NavUtils;
import com.expedia.referral.ReferralCodeServiceManager;
import du3.C23268a;
import java.util.Map;
import kotlin.KotlinNothingValueException;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.C41077t;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import xv3.C84086k;
import xv3.InterfaceC84103o0;
import zs3.InterfaceC88517g;
import zs3.InterfaceC88527q;

/* compiled from: LandingFriendViewModelImpl.kt */
@Metadata(m122959d1 = {"\u0000z\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0018\n\u0002\u0018\u0002\n\u0002\u0010$\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\n\b\u0007\u0018\u00002\u00020\u00012\u00020\u0002B9\b\u0007\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\n\u001a\u00020\t\u0012\u0006\u0010\f\u001a\u00020\u000b\u0012\u0006\u0010\u000e\u001a\u00020\r¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0012\u001a\u00020\u0011H\u0002¢\u0006\u0004\b\u0012\u0010\u0013J\u000f\u0010\u0015\u001a\u00020\u0014H\u0016¢\u0006\u0004\b\u0015\u0010\u0016J\u0017\u0010\u0019\u001a\u00020\u00142\u0006\u0010\u0018\u001a\u00020\u0017H\u0016¢\u0006\u0004\b\u0019\u0010\u001aJ\r\u0010\u001c\u001a\u00020\u001b¢\u0006\u0004\b\u001c\u0010\u001dJ\r\u0010\u001f\u001a\u00020\u001e¢\u0006\u0004\b\u001f\u0010 J\u0017\u0010\f\u001a\u00020\u00142\u0006\u0010\u0018\u001a\u00020\u0017H\u0016¢\u0006\u0004\b\f\u0010\u001aJ\r\u0010!\u001a\u00020\u0014¢\u0006\u0004\b!\u0010\u0016J%\u0010$\u001a\u00020\u00142\f\u0010#\u001a\b\u0012\u0004\u0012\u00020\u00140\"2\u0006\u0010\u0018\u001a\u00020\u0017H\u0016¢\u0006\u0004\b$\u0010%J\u0017\u0010&\u001a\u00020\u00142\u0006\u0010\u0018\u001a\u00020\u0017H\u0016¢\u0006\u0004\b&\u0010\u001aJ\r\u0010'\u001a\u00020\u0014¢\u0006\u0004\b'\u0010\u0016J\r\u0010(\u001a\u00020\u0014¢\u0006\u0004\b(\u0010\u0016J\r\u0010)\u001a\u00020\u0014¢\u0006\u0004\b)\u0010\u0016R\u0014\u0010\u0004\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0004\u0010*R\u0014\u0010\u0006\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010+R\u0014\u0010\b\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u0010,R\u0014\u0010\n\u001a\u00020\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010-R\u0014\u0010\f\u001a\u00020\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010.R\u0014\u0010\u000e\u001a\u00020\r8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010/R\"\u00100\u001a\u00020\u001b8\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\b0\u00101\u001a\u0004\b2\u0010\u001d\"\u0004\b3\u00104R\"\u00105\u001a\u00020\u001b8\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\b5\u00101\u001a\u0004\b6\u0010\u001d\"\u0004\b7\u00104R\"\u00108\u001a\u00020\u001b8\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\b8\u00101\u001a\u0004\b9\u0010\u001d\"\u0004\b:\u00104R&\u0010>\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u001b\u0012\u0004\u0012\u00020=0<0;8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b>\u0010?R,\u0010A\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u001b\u0012\u0004\u0012\u00020=0<0@8\u0016X\u0096\u0004¢\u0006\f\n\u0004\bA\u0010B\u001a\u0004\bC\u0010DR\u001a\u0010E\u001a\b\u0012\u0004\u0012\u00020\u001e0;8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bE\u0010?R(\u0010F\u001a\b\u0012\u0004\u0012\u00020\u001e0@8\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\bF\u0010B\u001a\u0004\bG\u0010D\"\u0004\bH\u0010I¨\u0006J"}, m122960d2 = {"Lcom/expedia/bookings/launch/referral/landing/LandingFriendViewModelImpl;", "Lcom/expedia/bookings/launch/referral/landing/LandingFriendViewModel;", "Landroidx/lifecycle/d1;", "Lcom/expedia/bookings/platformfeatures/user/UserLoginStateChangeListener;", "userLoginStateChangeListener", "Lcom/expedia/bookings/androidcommon/pos/PointOfSaleSource;", "pointOfSaleSource", "Lcom/expedia/referral/ReferralCodeServiceManager;", "referralCodeServiceManager", "Lcom/expedia/account/user/IUserStateManager;", "userStateManager", "Lcom/expedia/bookings/androidcommon/signin/SignInLauncher;", "signInLauncher", "Lcom/expedia/bookings/launch/referral/FriendReferralLauncher;", "friendReferralLauncher", "<init>", "(Lcom/expedia/bookings/platformfeatures/user/UserLoginStateChangeListener;Lcom/expedia/bookings/androidcommon/pos/PointOfSaleSource;Lcom/expedia/referral/ReferralCodeServiceManager;Lcom/expedia/account/user/IUserStateManager;Lcom/expedia/bookings/androidcommon/signin/SignInLauncher;Lcom/expedia/bookings/launch/referral/FriendReferralLauncher;)V", "", "isAuthenticated", "()Z", "", "getReferralConfig", "()V", "Landroid/content/Context;", "context", "goToHomeScreen", "(Landroid/content/Context;)V", "", "getMinimumSpentForCountry", "()Ljava/lang/String;", "Lcom/expedia/bookings/launch/referral/landing/Page;", "showPage", "()Lcom/expedia/bookings/launch/referral/landing/Page;", "userLoginStateChanged", "Lkotlin/Function0;", "onError", "openTnCInBrowser", "(Lkotlin/jvm/functions/Function0;Landroid/content/Context;)V", "onClickReferAFriend", "onConfirmationPage", "onNetworkError", "onApiError", "Lcom/expedia/bookings/platformfeatures/user/UserLoginStateChangeListener;", "Lcom/expedia/bookings/androidcommon/pos/PointOfSaleSource;", "Lcom/expedia/referral/ReferralCodeServiceManager;", "Lcom/expedia/account/user/IUserStateManager;", "Lcom/expedia/bookings/androidcommon/signin/SignInLauncher;", "Lcom/expedia/bookings/launch/referral/FriendReferralLauncher;", "termsAndConditionUrl", "Ljava/lang/String;", "getTermsAndConditionUrl", "setTermsAndConditionUrl", "(Ljava/lang/String;)V", "couponDiscount", "getCouponDiscount", "setCouponDiscount", "minimumSpent", "getMinimumSpent", "setMinimumSpent", "Law3/e0;", "", "", "_stringsPage", "Law3/e0;", "Law3/s0;", "stringsPage", "Law3/s0;", "getStringsPage", "()Law3/s0;", "_page", ShortJourneyConstants.SHORT_JOURNEY_PAGE_TITLE, "getPage", "setPage", "(Law3/s0;)V", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final class LandingFriendViewModelImpl extends AbstractC4086d1 implements LandingFriendViewModel {
    public static final int $stable = 8;

    @NotNull
    private final InterfaceC5597e0<Page> _page;

    @NotNull
    private final InterfaceC5597e0<Map<String, Integer>> _stringsPage;

    @NotNull
    private String couponDiscount;

    @NotNull
    private final FriendReferralLauncher friendReferralLauncher;

    @NotNull
    private String minimumSpent;

    @NotNull
    private InterfaceC5625s0<? extends Page> page;

    @NotNull
    private final PointOfSaleSource pointOfSaleSource;

    @NotNull
    private final ReferralCodeServiceManager referralCodeServiceManager;

    @NotNull
    private final SignInLauncher signInLauncher;

    @NotNull
    private final InterfaceC5625s0<Map<String, Integer>> stringsPage;

    @NotNull
    private String termsAndConditionUrl;

    @NotNull
    private final UserLoginStateChangeListener userLoginStateChangeListener;

    @NotNull
    private final IUserStateManager userStateManager;

    /* compiled from: LandingFriendViewModelImpl.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.expedia.bookings.launch.referral.landing.LandingFriendViewModelImpl$getReferralConfig$1", m123675f = "LandingFriendViewModelImpl.kt", m123676l = {57}, m123677m = "invokeSuspend")
    /* renamed from: com.expedia.bookings.launch.referral.landing.LandingFriendViewModelImpl$getReferralConfig$1 */
    public static final class C118531 extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {
        int label;

        public C118531(Continuation<? super C118531> continuation) {
            super(2, continuation);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invokeSuspend$lambda$0(LandingFriendViewModelImpl landingFriendViewModelImpl) {
            landingFriendViewModelImpl.onNetworkError();
            return Unit.f159932a;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invokeSuspend$lambda$1(LandingFriendViewModelImpl landingFriendViewModelImpl) {
            landingFriendViewModelImpl.onApiError();
            return Unit.f159932a;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return LandingFriendViewModelImpl.this.new C118531(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objM68194g = C23268a.m68194g();
            int i14 = this.label;
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                ReferralCodeServiceManager referralCodeServiceManager = LandingFriendViewModelImpl.this.referralCodeServiceManager;
                final LandingFriendViewModelImpl landingFriendViewModelImpl = LandingFriendViewModelImpl.this;
                Function0<Unit> function0 = new Function0() { // from class: com.expedia.bookings.launch.referral.landing.v
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return LandingFriendViewModelImpl.C118531.invokeSuspend$lambda$0(landingFriendViewModelImpl);
                    }
                };
                final LandingFriendViewModelImpl landingFriendViewModelImpl2 = LandingFriendViewModelImpl.this;
                referralCodeServiceManager.getReferralConfig(function0, new Function0() { // from class: com.expedia.bookings.launch.referral.landing.w
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return LandingFriendViewModelImpl.C118531.invokeSuspend$lambda$1(landingFriendViewModelImpl2);
                    }
                });
                InterfaceC5597e0<ReferralConfigResponse> referralConfig = LandingFriendViewModelImpl.this.referralCodeServiceManager.getReferralConfig();
                final LandingFriendViewModelImpl landingFriendViewModelImpl3 = LandingFriendViewModelImpl.this;
                InterfaceC5606j<? super ReferralConfigResponse> interfaceC5606j = new InterfaceC5606j() { // from class: com.expedia.bookings.launch.referral.landing.LandingFriendViewModelImpl.getReferralConfig.1.3
                    @Override // aw3.InterfaceC5606j
                    public /* bridge */ /* synthetic */ Object emit(Object obj2, Continuation continuation) {
                        return emit((ReferralConfigResponse) obj2, (Continuation<? super Unit>) continuation);
                    }

                    public final Object emit(ReferralConfigResponse referralConfigResponse, Continuation<? super Unit> continuation) {
                        if (referralConfigResponse != null) {
                            LandingFriendViewModelImpl landingFriendViewModelImpl4 = landingFriendViewModelImpl3;
                            landingFriendViewModelImpl4.setMinimumSpent(landingFriendViewModelImpl4.getMinimumSpentForCountry());
                            landingFriendViewModelImpl3.setTermsAndConditionUrl(referralConfigResponse.getTermsAndConditionsUrl());
                            String discountPlaceholderString = referralConfigResponse.getDiscountPlaceholderString();
                            if (discountPlaceholderString == null || StringsKt.m130339n0(discountPlaceholderString)) {
                                landingFriendViewModelImpl3.setCouponDiscount(String.valueOf(referralConfigResponse.getCouponDiscount()));
                                landingFriendViewModelImpl3._stringsPage.setValue(LandingFriendStringsIdentifierHelper.INSTANCE.getLandingFriendStringsForPercent());
                            } else {
                                landingFriendViewModelImpl3.setCouponDiscount(String.valueOf(referralConfigResponse.getDiscountPlaceholderString()));
                                landingFriendViewModelImpl3._stringsPage.setValue(LandingFriendStringsIdentifierHelper.INSTANCE.getLandingFriendStringsForAmount());
                            }
                            landingFriendViewModelImpl3._page.setValue(landingFriendViewModelImpl3.showPage());
                        }
                        return Unit.f159932a;
                    }
                };
                this.label = 1;
                if (referralConfig.collect(interfaceC5606j, this) == objM68194g) {
                    return objM68194g;
                }
            } else {
                if (i14 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.m122984b(obj);
            }
            throw new KotlinNothingValueException();
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((C118531) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    public LandingFriendViewModelImpl(@NotNull UserLoginStateChangeListener userLoginStateChangeListener, @NotNull PointOfSaleSource pointOfSaleSource, @NotNull ReferralCodeServiceManager referralCodeServiceManager, @NotNull IUserStateManager userStateManager, @NotNull SignInLauncher signInLauncher, @NotNull FriendReferralLauncher friendReferralLauncher) {
        Intrinsics.checkNotNullParameter(userLoginStateChangeListener, "userLoginStateChangeListener");
        Intrinsics.checkNotNullParameter(pointOfSaleSource, "pointOfSaleSource");
        Intrinsics.checkNotNullParameter(referralCodeServiceManager, "referralCodeServiceManager");
        Intrinsics.checkNotNullParameter(userStateManager, "userStateManager");
        Intrinsics.checkNotNullParameter(signInLauncher, "signInLauncher");
        Intrinsics.checkNotNullParameter(friendReferralLauncher, "friendReferralLauncher");
        this.userLoginStateChangeListener = userLoginStateChangeListener;
        this.pointOfSaleSource = pointOfSaleSource;
        this.referralCodeServiceManager = referralCodeServiceManager;
        this.userStateManager = userStateManager;
        this.signInLauncher = signInLauncher;
        this.friendReferralLauncher = friendReferralLauncher;
        this.termsAndConditionUrl = "";
        this.couponDiscount = "";
        this.minimumSpent = "";
        InterfaceC5597e0<Map<String, Integer>> interfaceC5597e0M25784a = C5629u0.m25784a(C41077t.m123590j());
        this._stringsPage = interfaceC5597e0M25784a;
        this.stringsPage = C5608k.m25678b(interfaceC5597e0M25784a);
        InterfaceC5597e0<Page> interfaceC5597e0M25784a2 = C5629u0.m25784a(Page.LOADING);
        this._page = interfaceC5597e0M25784a2;
        this.page = C5608k.m25678b(interfaceC5597e0M25784a2);
        Page pageShowPage = showPage();
        Page page = Page.INVALID_POS_ERROR;
        if (pageShowPage == page) {
            interfaceC5597e0M25784a2.setValue(page);
        } else {
            getReferralConfig();
            userLoginStateChanged();
        }
    }

    private final boolean isAuthenticated() {
        return this.userStateManager.isUserAuthenticated();
    }

    @Override // com.expedia.bookings.launch.referral.landing.LandingFriendViewModel
    @NotNull
    public String getCouponDiscount() {
        return this.couponDiscount;
    }

    @Override // com.expedia.bookings.launch.referral.landing.LandingFriendViewModel
    @NotNull
    public String getMinimumSpent() {
        return this.minimumSpent;
    }

    @NotNull
    public final String getMinimumSpentForCountry() {
        int tpid = this.pointOfSaleSource.getPointOfSale().getTpid();
        return tpid != 1 ? tpid != 12 ? tpid != 20 ? tpid != 3 ? tpid != 4 ? "" : "$230 CAD" : "£200" : "€230" : "$3200 MXN" : "$230";
    }

    @Override // com.expedia.bookings.launch.referral.landing.LandingFriendViewModel
    @NotNull
    public InterfaceC5625s0<Page> getPage() {
        return this.page;
    }

    @Override // com.expedia.bookings.launch.referral.landing.LandingFriendViewModel
    public void getReferralConfig() {
        C84086k.m264625d(C4089e1.m18680a(this), null, null, new C118531(null), 3, null);
    }

    @Override // com.expedia.bookings.launch.referral.landing.LandingFriendViewModel
    @NotNull
    public InterfaceC5625s0<Map<String, Integer>> getStringsPage() {
        return this.stringsPage;
    }

    @Override // com.expedia.bookings.launch.referral.landing.LandingFriendViewModel
    @NotNull
    public String getTermsAndConditionUrl() {
        return this.termsAndConditionUrl;
    }

    @Override // com.expedia.bookings.launch.referral.landing.LandingFriendViewModel
    public void goToHomeScreen(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        NavUtils.goToLaunchScreen(context);
    }

    public final void onApiError() {
        this._page.setValue(Page.API_ERROR);
    }

    @Override // com.expedia.bookings.launch.referral.landing.LandingFriendViewModel
    public void onClickReferAFriend(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        FriendReferralLauncher.DefaultImpls.goToInviteActivity$default(this.friendReferralLauncher, context, null, 2, null);
    }

    public final void onConfirmationPage() {
        this._page.setValue(Page.CONFIRMATION_PAGE);
    }

    public final void onNetworkError() {
        this._page.setValue(Page.NETWORK_ERROR);
    }

    @Override // com.expedia.bookings.launch.referral.landing.LandingFriendViewModel
    public void openTnCInBrowser(@NotNull Function0<Unit> onError, @NotNull Context context) {
        Intrinsics.checkNotNullParameter(onError, "onError");
        Intrinsics.checkNotNullParameter(context, "context");
        try {
            new ChromeTabsHelper(getTermsAndConditionUrl()).showInfoInChromeTab(context);
        } catch (Exception e14) {
            Log.e("error", "Error : " + e14);
        }
    }

    @Override // com.expedia.bookings.launch.referral.landing.LandingFriendViewModel
    public void setCouponDiscount(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.couponDiscount = str;
    }

    @Override // com.expedia.bookings.launch.referral.landing.LandingFriendViewModel
    public void setMinimumSpent(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.minimumSpent = str;
    }

    public void setPage(@NotNull InterfaceC5625s0<? extends Page> interfaceC5625s0) {
        Intrinsics.checkNotNullParameter(interfaceC5625s0, "<set-?>");
        this.page = interfaceC5625s0;
    }

    @Override // com.expedia.bookings.launch.referral.landing.LandingFriendViewModel
    public void setTermsAndConditionUrl(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.termsAndConditionUrl = str;
    }

    @NotNull
    public final Page showPage() {
        return (this.pointOfSaleSource.getPointOfSale().getTpid() == 3 || this.pointOfSaleSource.getPointOfSale().getTpid() == 20 || this.pointOfSaleSource.getPointOfSale().getTpid() == 12 || this.pointOfSaleSource.getPointOfSale().getTpid() == 4 || this.pointOfSaleSource.getPointOfSale().getTpid() == 1) ? !isAuthenticated() ? Page.FRIEND_LANDING : Page.EXISTING_USERS_ONLY_ERROR : Page.INVALID_POS_ERROR;
    }

    @Override // com.expedia.bookings.launch.referral.landing.LandingFriendViewModel
    public void signInLauncher(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.signInLauncher.goToSignIn(context, new SignInOptions(false, false, AccountTab.CREATE_ACCOUNT, false, null, null, 50, null));
    }

    public final void userLoginStateChanged() {
        this.userLoginStateChangeListener.getUserLoginStateChanged().distinctUntilChanged().filter(new InterfaceC88527q() { // from class: com.expedia.bookings.launch.referral.landing.LandingFriendViewModelImpl.userLoginStateChanged.1
            @Override // zs3.InterfaceC88527q
            public final boolean test(Boolean it) {
                Intrinsics.checkNotNullParameter(it, "it");
                return LandingFriendViewModelImpl.this.userStateManager.isUserAuthenticated();
            }
        }).subscribe(new InterfaceC88517g() { // from class: com.expedia.bookings.launch.referral.landing.LandingFriendViewModelImpl.userLoginStateChanged.2
            @Override // zs3.InterfaceC88517g
            public final void accept(Boolean it) {
                Intrinsics.checkNotNullParameter(it, "it");
                LandingFriendViewModelImpl.this.onConfirmationPage();
            }
        });
    }
}
