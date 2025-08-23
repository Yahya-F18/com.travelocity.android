package com.expedia.bookings.launch.referral;

import android.content.Context;
import android.content.SharedPreferences;
import android.net.Uri;
import androidx.view.C4089e1;
import aw3.C5629u0;
import aw3.InterfaceC5597e0;
import aw3.InterfaceC5625s0;
import com.expedia.bookings.androidcommon.pos.PointOfSaleSource;
import com.expedia.bookings.androidcommon.signin.AccountTab;
import com.expedia.bookings.androidcommon.signin.SignInLauncher;
import com.expedia.bookings.androidcommon.signin.SignInOptions;
import com.expedia.bookings.data.referral.ReferralConfigResponse;
import com.expedia.bookings.extensions.DisposableExtensionsKt;
import com.expedia.bookings.loyalty.onboarding.onekeyonboarding.OneKeyOnboardingFlags;
import com.expedia.bookings.platformfeatures.pos.PointOfSaleId;
import com.expedia.bookings.platformfeatures.user.IBaseUserStateManager;
import com.expedia.bookings.platformfeatures.user.UserLoginClosedListener;
import com.expedia.bookings.platformfeatures.user.UserLoginStateChangeListener;
import com.expedia.bookings.utils.NetworkError;
import com.expedia.bookings.utils.WhiteListedPOSKt;
import com.expedia.flights.results.oneKeyLoyalty.presentation.view.OneKeyLoyaltyFragment;
import com.expedia.referral.ReferralCodeServiceManager;
import du3.C23268a;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import vt3.C78332b;
import xs3.C83961b;
import xs3.InterfaceC83962c;
import xv3.C84086k;
import xv3.InterfaceC84103o0;
import zs3.InterfaceC88517g;

/* compiled from: ShortJourneyViewModelImpl.kt */
@Metadata(m122959d1 = {"\u0000¾\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0014\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0007\u0018\u0000 u2\u00020\u0001:\u0001uBY\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\f\u0012\u0006\u0010\u000f\u001a\u00020\u000e\u0012\u0006\u0010\u0011\u001a\u00020\u0010\u0012\u0006\u0010\u0013\u001a\u00020\u0012\u0012\u0006\u0010\u0015\u001a\u00020\u0014¢\u0006\u0004\b\u0016\u0010\u0017J\u000f\u0010\u0019\u001a\u00020\u0018H\u0002¢\u0006\u0004\b\u0019\u0010\u001aJ\u000f\u0010\u001c\u001a\u00020\u001bH\u0002¢\u0006\u0004\b\u001c\u0010\u001dJ\u000f\u0010\u001e\u001a\u00020\u0018H\u0002¢\u0006\u0004\b\u001e\u0010\u001aJ\u0017\u0010!\u001a\u00020\u001b2\u0006\u0010 \u001a\u00020\u001fH\u0002¢\u0006\u0004\b!\u0010\"J\u0017\u0010#\u001a\u00020\u001b2\u0006\u0010 \u001a\u00020\u001fH\u0002¢\u0006\u0004\b#\u0010\"J\u0017\u0010$\u001a\u00020\u00182\u0006\u0010 \u001a\u00020\u001fH\u0002¢\u0006\u0004\b$\u0010%J\u0011\u0010&\u001a\u0004\u0018\u00010\u001fH\u0016¢\u0006\u0004\b&\u0010'J\u0011\u0010(\u001a\u0004\u0018\u00010\u001fH\u0016¢\u0006\u0004\b(\u0010'J\u000f\u0010)\u001a\u00020\u001bH\u0016¢\u0006\u0004\b)\u0010\u001dJ\u0017\u0010,\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010+0*H\u0016¢\u0006\u0004\b,\u0010-J\u0017\u0010/\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010.0*H\u0016¢\u0006\u0004\b/\u0010-J\u000f\u00100\u001a\u00020\u0018H\u0016¢\u0006\u0004\b0\u0010\u001aJ\u0017\u0010\u000b\u001a\u00020\u00182\u0006\u00102\u001a\u000201H\u0016¢\u0006\u0004\b\u000b\u00103J\u0017\u00104\u001a\u00020\u00182\u0006\u0010 \u001a\u00020\u001fH\u0016¢\u0006\u0004\b4\u0010%J\u000f\u00105\u001a\u00020\u001bH\u0016¢\u0006\u0004\b5\u0010\u001dJ\u000f\u00106\u001a\u00020\u0018H\u0016¢\u0006\u0004\b6\u0010\u001aJ\u000f\u00107\u001a\u00020\u001bH\u0016¢\u0006\u0004\b7\u0010\u001dJ\u000f\u00108\u001a\u00020\u0018H\u0016¢\u0006\u0004\b8\u0010\u001aJ\u000f\u00109\u001a\u00020\u0018H\u0016¢\u0006\u0004\b9\u0010\u001aJ\u000f\u0010:\u001a\u00020\u0018H\u0016¢\u0006\u0004\b:\u0010\u001aJ\u000f\u0010;\u001a\u00020\u0018H\u0016¢\u0006\u0004\b;\u0010\u001aJ\u000f\u0010<\u001a\u00020\u0018H\u0016¢\u0006\u0004\b<\u0010\u001aJ\u000f\u0010=\u001a\u00020\u001bH\u0016¢\u0006\u0004\b=\u0010\u001dJ\u000f\u0010>\u001a\u00020\u0018H\u0016¢\u0006\u0004\b>\u0010\u001aJ\u0019\u0010A\u001a\u00020\u001b2\b\u0010@\u001a\u0004\u0018\u00010?H\u0016¢\u0006\u0004\bA\u0010BJE\u0010G\u001a\u00020\u00182\b\u0010C\u001a\u0004\u0018\u00010?2\u0014\u0010E\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010.\u0012\u0004\u0012\u00020\u00180D2\u0014\u0010F\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010?\u0012\u0004\u0012\u00020\u00180DH\u0016¢\u0006\u0004\bG\u0010HJ=\u0010K\u001a\u00020\u00182\b\u0010C\u001a\u0004\u0018\u00010?2\u0014\u0010F\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010?\u0012\u0004\u0012\u00020\u00180D2\f\u0010J\u001a\b\u0012\u0004\u0012\u00020\u00180IH\u0016¢\u0006\u0004\bK\u0010LJL\u0010R\u001a\u00020\u00182\b\u0010M\u001a\u0004\u0018\u00010?2#\u0010P\u001a\u001f\u0012\u0015\u0012\u0013\u0018\u00010?¢\u0006\f\bN\u0012\b\bO\u0012\u0004\b\b(M\u0012\u0004\u0012\u00020\u00180D2\f\u0010Q\u001a\b\u0012\u0004\u0012\u00020\u00180IH\u0016¢\u0006\u0004\bR\u0010LJ5\u0010T\u001a\u00020\u00182\b\u0010C\u001a\u0004\u0018\u00010?2\f\u0010S\u001a\b\u0012\u0004\u0012\u00020\u00180I2\f\u0010Q\u001a\b\u0012\u0004\u0012\u00020\u00180IH\u0016¢\u0006\u0004\bT\u0010UJL\u0010V\u001a\u00020\u00182\b\u0010C\u001a\u0004\u0018\u00010?2#\u0010P\u001a\u001f\u0012\u0015\u0012\u0013\u0018\u00010?¢\u0006\f\bN\u0012\b\bO\u0012\u0004\b\b(M\u0012\u0004\u0012\u00020\u00180D2\f\u0010Q\u001a\b\u0012\u0004\u0012\u00020\u00180IH\u0016¢\u0006\u0004\bV\u0010LJ\u000f\u0010W\u001a\u00020\u0018H\u0014¢\u0006\u0004\bW\u0010\u001aJ\r\u0010X\u001a\u00020\u0018¢\u0006\u0004\bX\u0010\u001aR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010YR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010ZR\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010[R\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\\R\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010]R\u0014\u0010\r\u001a\u00020\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010^R\u0014\u0010\u000f\u001a\u00020\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010_R\u0014\u0010\u0011\u001a\u00020\u00108\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010`R\u0014\u0010\u0013\u001a\u00020\u00128\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010aR\u0014\u0010\u0015\u001a\u00020\u00148\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010bR\u001c\u0010d\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010+0c8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bd\u0010eR\u0014\u0010g\u001a\u00020f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bg\u0010hR\u001d\u0010k\u001a\b\u0012\u0004\u0012\u00020j0i8\u0006¢\u0006\f\n\u0004\bk\u0010l\u001a\u0004\bm\u0010nR\u001d\u0010p\u001a\b\u0012\u0004\u0012\u00020o0i8\u0006¢\u0006\f\n\u0004\bp\u0010l\u001a\u0004\bq\u0010nR\u001d\u0010r\u001a\b\u0012\u0004\u0012\u00020\u00180i8\u0006¢\u0006\f\n\u0004\br\u0010l\u001a\u0004\bs\u0010nR\u001c\u0010t\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010.0c8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bt\u0010e¨\u0006v"}, m122960d2 = {"Lcom/expedia/bookings/launch/referral/ShortJourneyViewModelImpl;", "Lcom/expedia/bookings/launch/referral/ShortJourneyViewModel;", "Lcom/expedia/bookings/androidcommon/pos/PointOfSaleSource;", "pointOfSaleSource", "Lcom/expedia/referral/ReferralCodeServiceManager;", "referralCodeServiceManager", "Lcom/expedia/bookings/platformfeatures/user/UserLoginStateChangeListener;", "userLoginStateChangeListener", "Landroid/content/SharedPreferences;", "sharedPreferences", "Lcom/expedia/bookings/androidcommon/signin/SignInLauncher;", "signInLauncher", "Lcom/expedia/bookings/platformfeatures/user/IBaseUserStateManager;", "userStateManager", "Lcom/expedia/bookings/loyalty/onboarding/onekeyonboarding/OneKeyOnboardingFlags;", "oneKeyOnboardingFlags", "Lcom/expedia/bookings/platformfeatures/user/UserLoginClosedListener;", "userLoginClosedListener", "Lcom/expedia/bookings/launch/referral/FriendReferralOmnitureTracking;", "friendReferralOmnitureTracking", "Lcom/expedia/bookings/launch/referral/RAFProvider;", "rafProvider", "<init>", "(Lcom/expedia/bookings/androidcommon/pos/PointOfSaleSource;Lcom/expedia/referral/ReferralCodeServiceManager;Lcom/expedia/bookings/platformfeatures/user/UserLoginStateChangeListener;Landroid/content/SharedPreferences;Lcom/expedia/bookings/androidcommon/signin/SignInLauncher;Lcom/expedia/bookings/platformfeatures/user/IBaseUserStateManager;Lcom/expedia/bookings/loyalty/onboarding/onekeyonboarding/OneKeyOnboardingFlags;Lcom/expedia/bookings/platformfeatures/user/UserLoginClosedListener;Lcom/expedia/bookings/launch/referral/FriendReferralOmnitureTracking;Lcom/expedia/bookings/launch/referral/RAFProvider;)V", "", "loginCloseSubscriber", "()V", "", "hasSeenOneKeyOnboarding", "()Z", "signInChangeSubscriber", "", ShortJourneyConstants.SHORT_JOURNEY_PAGE_TITLE, "shouldShowLandingPage", "(Ljava/lang/String;)Z", "shouldShowConfirmationPage", "checkErrorScenarios", "(Ljava/lang/String;)V", "getScenario", "()Ljava/lang/String;", "getRafCode", "isPOSValid", "Law3/s0;", "Lcom/expedia/bookings/launch/referral/ShortJourneyData;", "listenContentType", "()Law3/s0;", "Lcom/expedia/bookings/launch/referral/NextPageType;", "listenNextPageType", "initNextPage", "Landroid/content/Context;", "context", "(Landroid/content/Context;)V", "setContentBasedOnType", "isAuthenticated", "clearRAFData", "isPoSUS", "trackFriendLandingGetStarted", "trackFriendLandingClose", "trackConfirmationGetStarted", "trackAlreadyMemberErrorClose", "trackTechnicalErrorClose", "isBucketedToV2Onboarding", "removeRafDataWhenUserClosesSignInFlow", "Landroid/net/Uri;", "uri", "isTripInviteFlow", "(Landroid/net/Uri;)Z", "deepLinkUri", "Lkotlin/Function1;", "handleNextPageNavigation", "setDeepLinkToOnBoarding", "onLandingPageButtonClick", "(Landroid/net/Uri;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;)V", "Lkotlin/Function0;", "startOnboarding", "onLandingPageCloseClick", "(Landroid/net/Uri;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;)V", "deepLinkData", "Lkotlin/ParameterName;", "name", "startNextScreenUsingDeeplink", "goToLaunchScreen", "onConfirmationPageClick", "startOnBoarding", "onInvalidPosCloseClick", "(Landroid/net/Uri;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;)V", "onExistingMemberCloseClick", "onCleared", "getReferralConfig", "Lcom/expedia/bookings/androidcommon/pos/PointOfSaleSource;", "Lcom/expedia/referral/ReferralCodeServiceManager;", "Lcom/expedia/bookings/platformfeatures/user/UserLoginStateChangeListener;", "Landroid/content/SharedPreferences;", "Lcom/expedia/bookings/androidcommon/signin/SignInLauncher;", "Lcom/expedia/bookings/platformfeatures/user/IBaseUserStateManager;", "Lcom/expedia/bookings/loyalty/onboarding/onekeyonboarding/OneKeyOnboardingFlags;", "Lcom/expedia/bookings/platformfeatures/user/UserLoginClosedListener;", "Lcom/expedia/bookings/launch/referral/FriendReferralOmnitureTracking;", "Lcom/expedia/bookings/launch/referral/RAFProvider;", "Law3/e0;", "rafState", "Law3/e0;", "Lxs3/b;", "compositeDisposable", "Lxs3/b;", "Lvt3/b;", "Lcom/expedia/bookings/data/referral/ReferralConfigResponse;", "referralConfigSuccessHandler", "Lvt3/b;", "getReferralConfigSuccessHandler", "()Lvt3/b;", "Lcom/expedia/bookings/utils/NetworkError;", "referralConfigErrorHandler", "getReferralConfigErrorHandler", "apiErrorHandler", "getApiErrorHandler", "nextPage", "Companion", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final class ShortJourneyViewModelImpl extends ShortJourneyViewModel {

    @NotNull
    private static final String TRIP_INVITE_PATH = "/trips/invite";

    @NotNull
    private final C78332b<Unit> apiErrorHandler;

    @NotNull
    private final C83961b compositeDisposable;

    @NotNull
    private final FriendReferralOmnitureTracking friendReferralOmnitureTracking;

    @NotNull
    private final InterfaceC5597e0<NextPageType> nextPage;

    @NotNull
    private final OneKeyOnboardingFlags oneKeyOnboardingFlags;

    @NotNull
    private final PointOfSaleSource pointOfSaleSource;

    @NotNull
    private final RAFProvider rafProvider;

    @NotNull
    private final InterfaceC5597e0<ShortJourneyData> rafState;

    @NotNull
    private final ReferralCodeServiceManager referralCodeServiceManager;

    @NotNull
    private final C78332b<NetworkError> referralConfigErrorHandler;

    @NotNull
    private final C78332b<ReferralConfigResponse> referralConfigSuccessHandler;

    @NotNull
    private final SharedPreferences sharedPreferences;

    @NotNull
    private final SignInLauncher signInLauncher;

    @NotNull
    private final UserLoginClosedListener userLoginClosedListener;

    @NotNull
    private final UserLoginStateChangeListener userLoginStateChangeListener;

    @NotNull
    private final IBaseUserStateManager userStateManager;
    public static final int $stable = 8;

    /* compiled from: ShortJourneyViewModelImpl.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.expedia.bookings.launch.referral.ShortJourneyViewModelImpl$1", m123675f = "ShortJourneyViewModelImpl.kt", m123676l = {}, m123677m = "invokeSuspend")
    /* renamed from: com.expedia.bookings.launch.referral.ShortJourneyViewModelImpl$1 */
    public static final class C118071 extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {
        int label;

        public C118071(Continuation<? super C118071> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return ShortJourneyViewModelImpl.this.new C118071(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            C23268a.m68194g();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m122984b(obj);
            C78332b<ReferralConfigResponse> referralConfigSuccessHandler = ShortJourneyViewModelImpl.this.getReferralConfigSuccessHandler();
            final ShortJourneyViewModelImpl shortJourneyViewModelImpl = ShortJourneyViewModelImpl.this;
            referralConfigSuccessHandler.subscribe(new InterfaceC88517g() { // from class: com.expedia.bookings.launch.referral.ShortJourneyViewModelImpl.1.1
                @Override // zs3.InterfaceC88517g
                public final void accept(ReferralConfigResponse referralConfigResponse) {
                    shortJourneyViewModelImpl.rafState.mo25601h(new ShortJourneyData(ShortJourneyContentType.ERROR_EXISTING_MEMBER, referralConfigResponse.getDiscountPlaceholderString()));
                }
            });
            C78332b<NetworkError> referralConfigErrorHandler = ShortJourneyViewModelImpl.this.getReferralConfigErrorHandler();
            final ShortJourneyViewModelImpl shortJourneyViewModelImpl2 = ShortJourneyViewModelImpl.this;
            referralConfigErrorHandler.subscribe(new InterfaceC88517g() { // from class: com.expedia.bookings.launch.referral.ShortJourneyViewModelImpl.1.2
                @Override // zs3.InterfaceC88517g
                public final void accept(NetworkError networkError) {
                    shortJourneyViewModelImpl2.rafState.mo25601h(new ShortJourneyData(ShortJourneyContentType.ERROR_EXISTING_MEMBER, ShortJourneyConstants.SHORT_JOURNEY_ERROR_DEFAULT_AMT));
                }
            });
            C78332b<Unit> apiErrorHandler = ShortJourneyViewModelImpl.this.getApiErrorHandler();
            final ShortJourneyViewModelImpl shortJourneyViewModelImpl3 = ShortJourneyViewModelImpl.this;
            apiErrorHandler.subscribe(new InterfaceC88517g() { // from class: com.expedia.bookings.launch.referral.ShortJourneyViewModelImpl.1.3
                @Override // zs3.InterfaceC88517g
                public final void accept(Unit unit) {
                    shortJourneyViewModelImpl3.rafState.mo25601h(new ShortJourneyData(ShortJourneyContentType.ERROR_EXISTING_MEMBER, ShortJourneyConstants.SHORT_JOURNEY_ERROR_DEFAULT_AMT));
                }
            });
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((C118071) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: ShortJourneyViewModelImpl.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.expedia.bookings.launch.referral.ShortJourneyViewModelImpl$checkErrorScenarios$1", m123675f = "ShortJourneyViewModelImpl.kt", m123676l = {276, 286, 290}, m123677m = "invokeSuspend")
    /* renamed from: com.expedia.bookings.launch.referral.ShortJourneyViewModelImpl$checkErrorScenarios$1 */
    public static final class C118081 extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {
        final /* synthetic */ String $page;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C118081(String str, Continuation<? super C118081> continuation) {
            super(2, continuation);
            this.$page = str;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return ShortJourneyViewModelImpl.this.new C118081(this.$page, continuation);
        }

        /* JADX WARN: Code restructure failed: missing block: B:15:0x0042, code lost:
        
            if (r7.emit(r2, r6) == r0) goto L33;
         */
        /* JADX WARN: Code restructure failed: missing block: B:27:0x008e, code lost:
        
            if (r7.emit(r2, r6) == r0) goto L33;
         */
        /* JADX WARN: Code restructure failed: missing block: B:32:0x00ae, code lost:
        
            if (r7.emit(r3, r6) == r0) goto L33;
         */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r7) {
            /*
                r6 = this;
                java.lang.Object r0 = du3.C23268a.m68194g()
                int r1 = r6.label
                r2 = 3
                r3 = 1
                r4 = 2
                if (r1 == 0) goto L23
                if (r1 == r3) goto L1f
                if (r1 == r4) goto L1a
                if (r1 != r2) goto L12
                goto L1a
            L12:
                java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
                java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
                r6.<init>(r7)
                throw r6
            L1a:
                kotlin.ResultKt.m122984b(r7)
                goto Lb1
            L1f:
                kotlin.ResultKt.m122984b(r7)
                goto L45
            L23:
                kotlin.ResultKt.m122984b(r7)
                com.expedia.bookings.launch.referral.ShortJourneyViewModelImpl r7 = com.expedia.bookings.launch.referral.ShortJourneyViewModelImpl.this
                boolean r7 = r7.isPOSValid()
                r1 = 0
                if (r7 != 0) goto L4b
                com.expedia.bookings.launch.referral.ShortJourneyViewModelImpl r7 = com.expedia.bookings.launch.referral.ShortJourneyViewModelImpl.this
                aw3.e0 r7 = com.expedia.bookings.launch.referral.ShortJourneyViewModelImpl.access$getRafState$p(r7)
                com.expedia.bookings.launch.referral.ShortJourneyData r2 = new com.expedia.bookings.launch.referral.ShortJourneyData
                com.expedia.bookings.launch.referral.ShortJourneyContentType r5 = com.expedia.bookings.launch.referral.ShortJourneyContentType.ERROR_INVALID_POS
                r2.<init>(r5, r1, r4, r1)
                r6.label = r3
                java.lang.Object r7 = r7.emit(r2, r6)
                if (r7 != r0) goto L45
                goto Lb0
            L45:
                com.expedia.bookings.launch.referral.ShortJourneyViewModelImpl r6 = com.expedia.bookings.launch.referral.ShortJourneyViewModelImpl.this
                r6.clearRAFData()
                goto Lb1
            L4b:
                com.expedia.bookings.launch.referral.ShortJourneyViewModelImpl r7 = com.expedia.bookings.launch.referral.ShortJourneyViewModelImpl.this
                java.lang.String r7 = r7.getScenario()
                java.lang.String r3 = "SIGN_IN"
                boolean r7 = kotlin.jvm.internal.Intrinsics.m123810e(r7, r3)
                if (r7 == 0) goto L5f
                com.expedia.bookings.launch.referral.ShortJourneyViewModelImpl r6 = com.expedia.bookings.launch.referral.ShortJourneyViewModelImpl.this
                r6.getReferralConfig()
                goto Lb1
            L5f:
                java.lang.String r7 = r6.$page
                java.lang.String r3 = "LANDING"
                boolean r7 = kotlin.jvm.internal.Intrinsics.m123810e(r7, r3)
                if (r7 == 0) goto L91
                com.expedia.bookings.launch.referral.ShortJourneyViewModelImpl r7 = com.expedia.bookings.launch.referral.ShortJourneyViewModelImpl.this
                com.expedia.bookings.platformfeatures.user.IBaseUserStateManager r7 = com.expedia.bookings.launch.referral.ShortJourneyViewModelImpl.access$getUserStateManager$p(r7)
                boolean r7 = r7.isUserAuthenticated()
                if (r7 == 0) goto L7b
                com.expedia.bookings.launch.referral.ShortJourneyViewModelImpl r6 = com.expedia.bookings.launch.referral.ShortJourneyViewModelImpl.this
                r6.getReferralConfig()
                goto Lb1
            L7b:
                com.expedia.bookings.launch.referral.ShortJourneyViewModelImpl r7 = com.expedia.bookings.launch.referral.ShortJourneyViewModelImpl.this
                aw3.e0 r7 = com.expedia.bookings.launch.referral.ShortJourneyViewModelImpl.access$getRafState$p(r7)
                com.expedia.bookings.launch.referral.ShortJourneyData r2 = new com.expedia.bookings.launch.referral.ShortJourneyData
                com.expedia.bookings.launch.referral.ShortJourneyContentType r3 = com.expedia.bookings.launch.referral.ShortJourneyContentType.LANDING
                r2.<init>(r3, r1, r4, r1)
                r6.label = r4
                java.lang.Object r6 = r7.emit(r2, r6)
                if (r6 != r0) goto Lb1
                goto Lb0
            L91:
                java.lang.String r7 = r6.$page
                java.lang.String r3 = "CONFIRMATION"
                boolean r7 = kotlin.jvm.internal.Intrinsics.m123810e(r7, r3)
                if (r7 == 0) goto Lb1
                com.expedia.bookings.launch.referral.ShortJourneyViewModelImpl r7 = com.expedia.bookings.launch.referral.ShortJourneyViewModelImpl.this
                aw3.e0 r7 = com.expedia.bookings.launch.referral.ShortJourneyViewModelImpl.access$getRafState$p(r7)
                com.expedia.bookings.launch.referral.ShortJourneyData r3 = new com.expedia.bookings.launch.referral.ShortJourneyData
                com.expedia.bookings.launch.referral.ShortJourneyContentType r5 = com.expedia.bookings.launch.referral.ShortJourneyContentType.CONFIRMATION
                r3.<init>(r5, r1, r4, r1)
                r6.label = r2
                java.lang.Object r6 = r7.emit(r3, r6)
                if (r6 != r0) goto Lb1
            Lb0:
                return r0
            Lb1:
                kotlin.Unit r6 = kotlin.Unit.f159932a
                return r6
            */
            throw new UnsupportedOperationException("Method not decompiled: com.expedia.bookings.launch.referral.ShortJourneyViewModelImpl.C118081.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((C118081) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: ShortJourneyViewModelImpl.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.expedia.bookings.launch.referral.ShortJourneyViewModelImpl$initNextPage$1", m123675f = "ShortJourneyViewModelImpl.kt", m123676l = {104, 106}, m123677m = "invokeSuspend")
    /* renamed from: com.expedia.bookings.launch.referral.ShortJourneyViewModelImpl$initNextPage$1 */
    public static final class C118091 extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {
        int label;

        public C118091(Continuation<? super C118091> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return ShortJourneyViewModelImpl.this.new C118091(continuation);
        }

        /* JADX WARN: Code restructure failed: missing block: B:15:0x003c, code lost:
        
            if (r5.emit(r1, r4) == r0) goto L21;
         */
        /* JADX WARN: Code restructure failed: missing block: B:20:0x0059, code lost:
        
            if (r5.emit(r1, r4) == r0) goto L21;
         */
        /* JADX WARN: Code restructure failed: missing block: B:21:0x005b, code lost:
        
            return r0;
         */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r5) {
            /*
                r4 = this;
                java.lang.Object r0 = du3.C23268a.m68194g()
                int r1 = r4.label
                r2 = 2
                r3 = 1
                if (r1 == 0) goto L1b
                if (r1 == r3) goto L17
                if (r1 != r2) goto Lf
                goto L17
            Lf:
                java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
                java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
                r4.<init>(r5)
                throw r4
            L17:
                kotlin.ResultKt.m122984b(r5)
                goto L5c
            L1b:
                kotlin.ResultKt.m122984b(r5)
                com.expedia.bookings.launch.referral.ShortJourneyViewModelImpl r5 = com.expedia.bookings.launch.referral.ShortJourneyViewModelImpl.this
                boolean r5 = r5.isPOSValid()
                if (r5 == 0) goto L3f
                com.expedia.bookings.launch.referral.ShortJourneyViewModelImpl r5 = com.expedia.bookings.launch.referral.ShortJourneyViewModelImpl.this
                boolean r5 = com.expedia.bookings.launch.referral.ShortJourneyViewModelImpl.access$hasSeenOneKeyOnboarding(r5)
                if (r5 != 0) goto L3f
                com.expedia.bookings.launch.referral.ShortJourneyViewModelImpl r5 = com.expedia.bookings.launch.referral.ShortJourneyViewModelImpl.this
                aw3.e0 r5 = com.expedia.bookings.launch.referral.ShortJourneyViewModelImpl.access$getNextPage$p(r5)
                com.expedia.bookings.launch.referral.NextPageType r1 = com.expedia.bookings.launch.referral.NextPageType.ONBOARDING_FLOW
                r4.label = r3
                java.lang.Object r4 = r5.emit(r1, r4)
                if (r4 != r0) goto L5c
                goto L5b
            L3f:
                com.expedia.bookings.launch.referral.ShortJourneyViewModelImpl r5 = com.expedia.bookings.launch.referral.ShortJourneyViewModelImpl.this
                com.expedia.bookings.platformfeatures.user.IBaseUserStateManager r5 = com.expedia.bookings.launch.referral.ShortJourneyViewModelImpl.access$getUserStateManager$p(r5)
                boolean r5 = r5.isUserAuthenticated()
                if (r5 != 0) goto L5c
                com.expedia.bookings.launch.referral.ShortJourneyViewModelImpl r5 = com.expedia.bookings.launch.referral.ShortJourneyViewModelImpl.this
                aw3.e0 r5 = com.expedia.bookings.launch.referral.ShortJourneyViewModelImpl.access$getNextPage$p(r5)
                com.expedia.bookings.launch.referral.NextPageType r1 = com.expedia.bookings.launch.referral.NextPageType.SIGN_IN_LAUNCHER
                r4.label = r2
                java.lang.Object r4 = r5.emit(r1, r4)
                if (r4 != r0) goto L5c
            L5b:
                return r0
            L5c:
                kotlin.Unit r4 = kotlin.Unit.f159932a
                return r4
            */
            throw new UnsupportedOperationException("Method not decompiled: com.expedia.bookings.launch.referral.ShortJourneyViewModelImpl.C118091.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((C118091) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: ShortJourneyViewModelImpl.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.expedia.bookings.launch.referral.ShortJourneyViewModelImpl$setContentBasedOnType$1", m123675f = "ShortJourneyViewModelImpl.kt", m123676l = {}, m123677m = "invokeSuspend")
    /* renamed from: com.expedia.bookings.launch.referral.ShortJourneyViewModelImpl$setContentBasedOnType$1 */
    public static final class C118121 extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {
        final /* synthetic */ String $page;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C118121(String str, Continuation<? super C118121> continuation) {
            super(2, continuation);
            this.$page = str;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return ShortJourneyViewModelImpl.this.new C118121(this.$page, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            C23268a.m68194g();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m122984b(obj);
            if (ShortJourneyViewModelImpl.this.shouldShowLandingPage(this.$page) || ShortJourneyViewModelImpl.this.shouldShowConfirmationPage(this.$page)) {
                ShortJourneyViewModelImpl.this.checkErrorScenarios(this.$page);
            }
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((C118121) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    public ShortJourneyViewModelImpl(@NotNull PointOfSaleSource pointOfSaleSource, @NotNull ReferralCodeServiceManager referralCodeServiceManager, @NotNull UserLoginStateChangeListener userLoginStateChangeListener, @NotNull SharedPreferences sharedPreferences, @NotNull SignInLauncher signInLauncher, @NotNull IBaseUserStateManager userStateManager, @NotNull OneKeyOnboardingFlags oneKeyOnboardingFlags, @NotNull UserLoginClosedListener userLoginClosedListener, @NotNull FriendReferralOmnitureTracking friendReferralOmnitureTracking, @NotNull RAFProvider rafProvider) {
        Intrinsics.checkNotNullParameter(pointOfSaleSource, "pointOfSaleSource");
        Intrinsics.checkNotNullParameter(referralCodeServiceManager, "referralCodeServiceManager");
        Intrinsics.checkNotNullParameter(userLoginStateChangeListener, "userLoginStateChangeListener");
        Intrinsics.checkNotNullParameter(sharedPreferences, "sharedPreferences");
        Intrinsics.checkNotNullParameter(signInLauncher, "signInLauncher");
        Intrinsics.checkNotNullParameter(userStateManager, "userStateManager");
        Intrinsics.checkNotNullParameter(oneKeyOnboardingFlags, "oneKeyOnboardingFlags");
        Intrinsics.checkNotNullParameter(userLoginClosedListener, "userLoginClosedListener");
        Intrinsics.checkNotNullParameter(friendReferralOmnitureTracking, "friendReferralOmnitureTracking");
        Intrinsics.checkNotNullParameter(rafProvider, "rafProvider");
        this.pointOfSaleSource = pointOfSaleSource;
        this.referralCodeServiceManager = referralCodeServiceManager;
        this.userLoginStateChangeListener = userLoginStateChangeListener;
        this.sharedPreferences = sharedPreferences;
        this.signInLauncher = signInLauncher;
        this.userStateManager = userStateManager;
        this.oneKeyOnboardingFlags = oneKeyOnboardingFlags;
        this.userLoginClosedListener = userLoginClosedListener;
        this.friendReferralOmnitureTracking = friendReferralOmnitureTracking;
        this.rafProvider = rafProvider;
        this.rafState = C5629u0.m25784a(null);
        this.compositeDisposable = new C83961b();
        C78332b<ReferralConfigResponse> c78332bM246056c = C78332b.m246056c();
        Intrinsics.checkNotNullExpressionValue(c78332bM246056c, "create(...)");
        this.referralConfigSuccessHandler = c78332bM246056c;
        C78332b<NetworkError> c78332bM246056c2 = C78332b.m246056c();
        Intrinsics.checkNotNullExpressionValue(c78332bM246056c2, "create(...)");
        this.referralConfigErrorHandler = c78332bM246056c2;
        C78332b<Unit> c78332bM246056c3 = C78332b.m246056c();
        Intrinsics.checkNotNullExpressionValue(c78332bM246056c3, "create(...)");
        this.apiErrorHandler = c78332bM246056c3;
        this.nextPage = C5629u0.m25784a(null);
        C84086k.m264625d(C4089e1.m18680a(this), null, null, new C118071(null), 3, null);
        loginCloseSubscriber();
        signInChangeSubscriber();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void checkErrorScenarios(String page) {
        C84086k.m264625d(C4089e1.m18680a(this), null, null, new C118081(page, null), 3, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean hasSeenOneKeyOnboarding() {
        return this.oneKeyOnboardingFlags.hasUserSeenGenericOnboarding();
    }

    private final void loginCloseSubscriber() {
        this.userLoginClosedListener.getClosed().subscribe(new InterfaceC88517g() { // from class: com.expedia.bookings.launch.referral.ShortJourneyViewModelImpl.loginCloseSubscriber.1
            @Override // zs3.InterfaceC88517g
            public final void accept(Unit it) {
                Intrinsics.checkNotNullParameter(it, "it");
                if (!ShortJourneyViewModelImpl.this.userStateManager.isUserAuthenticated()) {
                    ShortJourneyViewModelImpl.this.rafState.mo25601h(new ShortJourneyData(ShortJourneyContentType.HOME, null, 2, null));
                } else if (Intrinsics.m123810e(ShortJourneyViewModelImpl.this.getScenario(), OneKeyLoyaltyFragment.SIGN_IN)) {
                    ShortJourneyViewModelImpl.this.nextPage.mo25601h(NextPageType.INVITE_FRIEND);
                }
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean shouldShowConfirmationPage(String page) {
        return Intrinsics.m123810e(page, ShortJourneyConstants.SHORT_JOURNEY_PAGE_CONFIRMATION);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean shouldShowLandingPage(String page) {
        return Intrinsics.m123810e(page, ShortJourneyConstants.SHORT_JOURNEY_PAGE_LANDING);
    }

    private final void signInChangeSubscriber() {
        InterfaceC83962c interfaceC83962cSubscribe = this.userLoginStateChangeListener.getUserLoginStateChanged().distinct().subscribe(new InterfaceC88517g() { // from class: com.expedia.bookings.launch.referral.ShortJourneyViewModelImpl.signInChangeSubscriber.1
            @Override // zs3.InterfaceC88517g
            public final void accept(Boolean isLoggedIn) {
                Intrinsics.checkNotNullParameter(isLoggedIn, "isLoggedIn");
                if (!isLoggedIn.booleanValue()) {
                    ShortJourneyViewModelImpl.this.clearRAFData();
                    return;
                }
                if (Intrinsics.m123810e(ShortJourneyViewModelImpl.this.getScenario(), OneKeyLoyaltyFragment.SIGN_IN)) {
                    ShortJourneyViewModelImpl.this.getReferralConfig();
                } else if (Intrinsics.m123810e(ShortJourneyViewModelImpl.this.getScenario(), "SIGN_UP")) {
                    ShortJourneyViewModelImpl.this.rafState.mo25601h(new ShortJourneyData(ShortJourneyContentType.CONFIRMATION, null, 2, null));
                } else if (Intrinsics.m123810e(ShortJourneyViewModelImpl.this.getScenario(), "UNKNOWN__")) {
                    ShortJourneyViewModelImpl.this.rafState.mo25601h(new ShortJourneyData(ShortJourneyContentType.CONFIRMATION, null, 2, null));
                }
            }
        });
        Intrinsics.checkNotNullExpressionValue(interfaceC83962cSubscribe, "subscribe(...)");
        DisposableExtensionsKt.addTo(interfaceC83962cSubscribe, this.compositeDisposable);
    }

    @Override // com.expedia.bookings.launch.referral.ShortJourneyViewModel
    public void clearRAFData() {
        this.sharedPreferences.edit().remove(ShortJourneyConstants.SHORT_JOURNEY_RAF_CODE).apply();
    }

    @NotNull
    public final C78332b<Unit> getApiErrorHandler() {
        return this.apiErrorHandler;
    }

    @Override // com.expedia.bookings.launch.referral.ShortJourneyViewModel
    public String getRafCode() {
        return this.sharedPreferences.getString(ShortJourneyConstants.SHORT_JOURNEY_RAF_CODE, null);
    }

    public final void getReferralConfig() {
        DisposableExtensionsKt.addTo(this.referralCodeServiceManager.getReferralConfig(String.valueOf(this.pointOfSaleSource.getPointOfSale().getSiteId()), this.referralConfigSuccessHandler, this.referralConfigErrorHandler, this.apiErrorHandler), this.compositeDisposable);
    }

    @NotNull
    public final C78332b<NetworkError> getReferralConfigErrorHandler() {
        return this.referralConfigErrorHandler;
    }

    @NotNull
    public final C78332b<ReferralConfigResponse> getReferralConfigSuccessHandler() {
        return this.referralConfigSuccessHandler;
    }

    @Override // com.expedia.bookings.launch.referral.ShortJourneyViewModel
    public String getScenario() {
        return this.sharedPreferences.getString(ShortJourneyConstants.SHORT_JOURNEY_UL_SCENARIO, "UNKNOWN__");
    }

    @Override // com.expedia.bookings.launch.referral.ShortJourneyViewModel
    public void initNextPage() {
        C84086k.m264625d(C4089e1.m18680a(this), null, null, new C118091(null), 3, null);
    }

    @Override // com.expedia.bookings.launch.referral.ShortJourneyViewModel
    public boolean isAuthenticated() {
        return this.userStateManager.isUserAuthenticated();
    }

    @Override // com.expedia.bookings.launch.referral.ShortJourneyViewModel
    public boolean isBucketedToV2Onboarding() {
        return this.rafProvider.isBucketedToV2Onboarding();
    }

    @Override // com.expedia.bookings.launch.referral.ShortJourneyViewModel
    public boolean isPOSValid() {
        return WhiteListedPOSKt.getWhiteListedPoS().contains(this.pointOfSaleSource.getPointOfSale().getPointOfSaleId());
    }

    @Override // com.expedia.bookings.launch.referral.ShortJourneyViewModel
    public boolean isPoSUS() {
        return this.pointOfSaleSource.getPointOfSale().getPointOfSaleId() == PointOfSaleId.UNITED_STATES;
    }

    @Override // com.expedia.bookings.launch.referral.ShortJourneyViewModel
    public boolean isTripInviteFlow(Uri uri) {
        return uri != null && Intrinsics.m123810e(uri.getPath(), TRIP_INVITE_PATH);
    }

    @Override // com.expedia.bookings.launch.referral.ShortJourneyViewModel
    @NotNull
    public InterfaceC5625s0<ShortJourneyData> listenContentType() {
        return this.rafState;
    }

    @Override // com.expedia.bookings.launch.referral.ShortJourneyViewModel
    @NotNull
    public InterfaceC5625s0<NextPageType> listenNextPageType() {
        return this.nextPage;
    }

    @Override // androidx.view.AbstractC4086d1
    public void onCleared() {
        super.onCleared();
        this.compositeDisposable.m264282e();
    }

    @Override // com.expedia.bookings.launch.referral.ShortJourneyViewModel
    public void onConfirmationPageClick(Uri deepLinkData, @NotNull Function1<? super Uri, Unit> startNextScreenUsingDeeplink, @NotNull Function0<Unit> goToLaunchScreen) {
        Intrinsics.checkNotNullParameter(startNextScreenUsingDeeplink, "startNextScreenUsingDeeplink");
        Intrinsics.checkNotNullParameter(goToLaunchScreen, "goToLaunchScreen");
        clearRAFData();
        if (deepLinkData == null) {
            goToLaunchScreen.invoke();
        } else {
            startNextScreenUsingDeeplink.invoke(deepLinkData);
        }
    }

    @Override // com.expedia.bookings.launch.referral.ShortJourneyViewModel
    public void onExistingMemberCloseClick(Uri deepLinkUri, @NotNull Function1<? super Uri, Unit> startNextScreenUsingDeeplink, @NotNull Function0<Unit> goToLaunchScreen) {
        Intrinsics.checkNotNullParameter(startNextScreenUsingDeeplink, "startNextScreenUsingDeeplink");
        Intrinsics.checkNotNullParameter(goToLaunchScreen, "goToLaunchScreen");
        trackAlreadyMemberErrorClose();
        clearRAFData();
        if (deepLinkUri == null) {
            goToLaunchScreen.invoke();
        } else {
            startNextScreenUsingDeeplink.invoke(deepLinkUri);
        }
    }

    @Override // com.expedia.bookings.launch.referral.ShortJourneyViewModel
    public void onInvalidPosCloseClick(Uri deepLinkUri, @NotNull Function0<Unit> startOnBoarding, @NotNull Function0<Unit> goToLaunchScreen) {
        Intrinsics.checkNotNullParameter(startOnBoarding, "startOnBoarding");
        Intrinsics.checkNotNullParameter(goToLaunchScreen, "goToLaunchScreen");
        clearRAFData();
        if (deepLinkUri == null) {
            goToLaunchScreen.invoke();
        } else {
            startOnBoarding.invoke();
        }
    }

    @Override // com.expedia.bookings.launch.referral.ShortJourneyViewModel
    public void onLandingPageButtonClick(Uri deepLinkUri, @NotNull Function1<? super NextPageType, Unit> handleNextPageNavigation, @NotNull Function1<? super Uri, Unit> setDeepLinkToOnBoarding) {
        Intrinsics.checkNotNullParameter(handleNextPageNavigation, "handleNextPageNavigation");
        Intrinsics.checkNotNullParameter(setDeepLinkToOnBoarding, "setDeepLinkToOnBoarding");
        setDeepLinkToOnBoarding.invoke(deepLinkUri);
        trackFriendLandingGetStarted();
        handleNextPageNavigation.invoke(this.nextPage.getValue());
    }

    @Override // com.expedia.bookings.launch.referral.ShortJourneyViewModel
    public void onLandingPageCloseClick(Uri deepLinkUri, @NotNull Function1<? super Uri, Unit> setDeepLinkToOnBoarding, @NotNull Function0<Unit> startOnboarding) {
        Intrinsics.checkNotNullParameter(setDeepLinkToOnBoarding, "setDeepLinkToOnBoarding");
        Intrinsics.checkNotNullParameter(startOnboarding, "startOnboarding");
        setDeepLinkToOnBoarding.invoke(deepLinkUri);
        trackFriendLandingClose();
        clearRAFData();
        startOnboarding.invoke();
    }

    @Override // com.expedia.bookings.launch.referral.ShortJourneyViewModel
    public void removeRafDataWhenUserClosesSignInFlow() {
        InterfaceC83962c interfaceC83962cSubscribe = this.userLoginClosedListener.getClosed().subscribe(new InterfaceC88517g() { // from class: com.expedia.bookings.launch.referral.ShortJourneyViewModelImpl.removeRafDataWhenUserClosesSignInFlow.1
            @Override // zs3.InterfaceC88517g
            public final void accept(Unit it) {
                Intrinsics.checkNotNullParameter(it, "it");
                ShortJourneyViewModelImpl.this.clearRAFData();
            }
        });
        Intrinsics.checkNotNullExpressionValue(interfaceC83962cSubscribe, "subscribe(...)");
        DisposableExtensionsKt.addTo(interfaceC83962cSubscribe, this.compositeDisposable);
    }

    @Override // com.expedia.bookings.launch.referral.ShortJourneyViewModel
    public void setContentBasedOnType(@NotNull String page) {
        Intrinsics.checkNotNullParameter(page, "page");
        C84086k.m264625d(C4089e1.m18680a(this), null, null, new C118121(page, null), 3, null);
    }

    @Override // com.expedia.bookings.launch.referral.ShortJourneyViewModel
    public void signInLauncher(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.signInLauncher.goToSignIn(context, new SignInOptions(false, false, AccountTab.CREATE_ACCOUNT, false, null, null, 50, null));
    }

    @Override // com.expedia.bookings.launch.referral.ShortJourneyViewModel
    public void trackAlreadyMemberErrorClose() {
        this.friendReferralOmnitureTracking.trackFriendLandingAlreadyMemberErrorClose();
    }

    @Override // com.expedia.bookings.launch.referral.ShortJourneyViewModel
    public void trackConfirmationGetStarted() {
        this.friendReferralOmnitureTracking.trackFriendLandingConfirmationGetStarted();
    }

    @Override // com.expedia.bookings.launch.referral.ShortJourneyViewModel
    public void trackFriendLandingClose() {
        this.friendReferralOmnitureTracking.trackFriendLandingClose();
    }

    @Override // com.expedia.bookings.launch.referral.ShortJourneyViewModel
    public void trackFriendLandingGetStarted() {
        this.friendReferralOmnitureTracking.trackFriendLandingGetStarted();
    }

    @Override // com.expedia.bookings.launch.referral.ShortJourneyViewModel
    public void trackTechnicalErrorClose() {
        this.friendReferralOmnitureTracking.trackFriendLandingTechnicalErrorClose();
    }
}
