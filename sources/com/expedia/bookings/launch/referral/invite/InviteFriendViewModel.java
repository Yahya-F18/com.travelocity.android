package com.expedia.bookings.launch.referral.invite;

import android.content.Context;
import android.text.SpannableStringBuilder;
import androidx.view.AbstractC4086d1;
import androidx.view.C4103j0;
import com.expedia.account.user.IUserStateManager;
import com.expedia.bookings.C9869R;
import com.expedia.bookings.androidcommon.pos.PointOfSaleSource;
import com.expedia.bookings.androidcommon.socialshare.data.GrowthConstants;
import com.expedia.bookings.androidcommon.utils.fetchresource.IFetchResources;
import com.expedia.bookings.androidcommon.utils.stringFetcher.StringSource;
import com.expedia.bookings.data.referral.ReferralCodeParams;
import com.expedia.bookings.data.referral.ReferralCodeResponse;
import com.expedia.bookings.data.referral.ReferralConfigResponse;
import com.expedia.bookings.extensions.DisposableExtensionsKt;
import com.expedia.bookings.features.FeatureSource;
import com.expedia.bookings.features.Features;
import com.expedia.bookings.itin.utils.IUserLoginStateProvider;
import com.expedia.bookings.launch.referral.FriendReferralOmnitureTracking;
import com.expedia.bookings.platformfeatures.duaid.DeviceUserAgentIdProvider;
import com.expedia.bookings.platformfeatures.p085di.AppString;
import com.expedia.bookings.platformfeatures.p085di.AppStrings;
import com.expedia.bookings.platformfeatures.user.UserLoginStateChangeListener;
import com.expedia.bookings.utils.BranchConstants;
import com.expedia.bookings.utils.Constants;
import com.expedia.bookings.utils.LegalClickableSpan;
import com.expedia.bookings.utils.NetworkError;
import com.expedia.flights.shared.FlightsConstants;
import com.expedia.referral.ReferralCodeServiceManager;
import com.expediagroup.egds.tokens.C18515R;
import io.branch.indexing.BranchUniversalObject;
import io.branch.referral.util.LinkProperties;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import vt3.C78332b;
import xs3.C83961b;
import xs3.InterfaceC83962c;
import zs3.InterfaceC88517g;
import zs3.InterfaceC88527q;

/* compiled from: InviteFriendViewModel.kt */
@Metadata(m122959d1 = {"\u0000¶\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0011\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001Bk\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\f\u0012\u0006\u0010\u000f\u001a\u00020\u000e\u0012\u0006\u0010\u0011\u001a\u00020\u0010\u0012\u0006\u0010\u0013\u001a\u00020\u0012\u0012\u0006\u0010\u0015\u001a\u00020\u0014\u0012\u0006\u0010\u0017\u001a\u00020\u0016\u0012\b\b\u0001\u0010\u0019\u001a\u00020\u0018¢\u0006\u0004\b\u001a\u0010\u001bJ\u000f\u0010\u001d\u001a\u00020\u001cH\u0002¢\u0006\u0004\b\u001d\u0010\u001eJ\u000f\u0010 \u001a\u00020\u001fH\u0002¢\u0006\u0004\b \u0010!J\u000f\u0010\"\u001a\u00020\u001fH\u0002¢\u0006\u0004\b\"\u0010!J\u000f\u0010$\u001a\u00020#H\u0002¢\u0006\u0004\b$\u0010%J\u000f\u0010&\u001a\u00020\u001fH\u0002¢\u0006\u0004\b&\u0010!J\u0019\u0010(\u001a\u00020\u00182\b\u0010'\u001a\u0004\u0018\u00010\u0018H\u0002¢\u0006\u0004\b(\u0010)J\u0017\u0010+\u001a\u00020\u00182\u0006\u0010*\u001a\u00020\u0018H\u0002¢\u0006\u0004\b+\u0010)J\u0017\u0010,\u001a\u00020\u00182\u0006\u0010\u0019\u001a\u00020\u0018H\u0002¢\u0006\u0004\b,\u0010)J\u0017\u0010-\u001a\u00020\u00182\u0006\u0010*\u001a\u00020\u0018H\u0002¢\u0006\u0004\b-\u0010)J\u0017\u0010.\u001a\u00020\u00182\u0006\u0010\u0019\u001a\u00020\u0018H\u0002¢\u0006\u0004\b.\u0010)J\u000f\u0010/\u001a\u00020\u001fH\u0014¢\u0006\u0004\b/\u0010!J\r\u00100\u001a\u00020\u001f¢\u0006\u0004\b0\u0010!J\r\u00101\u001a\u00020\u001f¢\u0006\u0004\b1\u0010!J\r\u00102\u001a\u00020\u001f¢\u0006\u0004\b2\u0010!J\u001f\u00106\u001a\u0002052\u0006\u00103\u001a\u00020\u00182\b\b\u0002\u00104\u001a\u00020#¢\u0006\u0004\b6\u00107J\r\u00108\u001a\u00020#¢\u0006\u0004\b8\u0010%J\r\u00109\u001a\u00020\u001f¢\u0006\u0004\b9\u0010!J\r\u0010:\u001a\u00020\u001f¢\u0006\u0004\b:\u0010!J\r\u0010;\u001a\u00020\u001f¢\u0006\u0004\b;\u0010!J\u0015\u0010=\u001a\u00020\u001f2\u0006\u0010<\u001a\u00020\u0018¢\u0006\u0004\b=\u0010>J\r\u0010?\u001a\u00020\u001f¢\u0006\u0004\b?\u0010!J\r\u0010@\u001a\u00020\u001f¢\u0006\u0004\b@\u0010!J\r\u0010A\u001a\u00020\u001f¢\u0006\u0004\bA\u0010!J\u0015\u0010D\u001a\u00020\u00182\u0006\u0010C\u001a\u00020B¢\u0006\u0004\bD\u0010EJ\r\u0010F\u001a\u00020\u001f¢\u0006\u0004\bF\u0010!J-\u0010J\u001a\u0004\u0018\u00010\u00182\u0006\u0010H\u001a\u00020G2\b\u0010I\u001a\u0004\u0018\u00010\u00182\n\b\u0002\u0010'\u001a\u0004\u0018\u00010\u0018¢\u0006\u0004\bJ\u0010KR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010LR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010MR\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010NR\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010OR\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010PR\u0014\u0010\r\u001a\u00020\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010QR\u0014\u0010\u000f\u001a\u00020\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010RR\u0014\u0010\u0011\u001a\u00020\u00108\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010SR\u0014\u0010\u0015\u001a\u00020\u00148\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010TR\u0014\u0010\u0017\u001a\u00020\u00168\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010UR\u0014\u0010\u0019\u001a\u00020\u00188\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010VR\"\u0010X\u001a\u00020W8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\bX\u0010Y\u001a\u0004\bZ\u0010[\"\u0004\b\\\u0010]R\u001d\u0010`\u001a\b\u0012\u0004\u0012\u00020_0^8\u0006¢\u0006\f\n\u0004\b`\u0010a\u001a\u0004\bb\u0010cR\u001d\u0010e\u001a\b\u0012\u0004\u0012\u00020d0^8\u0006¢\u0006\f\n\u0004\be\u0010a\u001a\u0004\bf\u0010cR\u001d\u0010g\u001a\b\u0012\u0004\u0012\u00020\u001f0^8\u0006¢\u0006\f\n\u0004\bg\u0010a\u001a\u0004\bh\u0010cR\u001d\u0010j\u001a\b\u0012\u0004\u0012\u00020i0^8\u0006¢\u0006\f\n\u0004\bj\u0010a\u001a\u0004\bk\u0010cR\u001d\u0010l\u001a\b\u0012\u0004\u0012\u00020d0^8\u0006¢\u0006\f\n\u0004\bl\u0010a\u001a\u0004\bm\u0010cR\u001d\u0010n\u001a\b\u0012\u0004\u0012\u00020\u001f0^8\u0006¢\u0006\f\n\u0004\bn\u0010a\u001a\u0004\bo\u0010cR\u001d\u0010q\u001a\b\u0012\u0004\u0012\u00020\u00180p8\u0006¢\u0006\f\n\u0004\bq\u0010r\u001a\u0004\bs\u0010tR(\u0010u\u001a\b\u0012\u0004\u0012\u00020#0p8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bu\u0010r\u001a\u0004\bu\u0010t\"\u0004\bv\u0010wR(\u0010x\u001a\b\u0012\u0004\u0012\u00020#0p8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bx\u0010r\u001a\u0004\by\u0010t\"\u0004\bz\u0010wR(\u0010{\u001a\b\u0012\u0004\u0012\u00020#0p8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b{\u0010r\u001a\u0004\b|\u0010t\"\u0004\b}\u0010wR\u0015\u0010\u007f\u001a\u00020~8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\u007f\u0010\u0080\u0001¨\u0006\u0081\u0001"}, m122960d2 = {"Lcom/expedia/bookings/launch/referral/invite/InviteFriendViewModel;", "Landroidx/lifecycle/d1;", "Lcom/expedia/referral/ReferralCodeServiceManager;", "referralCodeServiceManager", "Lcom/expedia/account/user/IUserStateManager;", "userStateManager", "Lcom/expedia/bookings/itin/utils/IUserLoginStateProvider;", "userLoginStateProvider", "Lcom/expedia/bookings/androidcommon/pos/PointOfSaleSource;", "pointOfSaleSource", "Lcom/expedia/bookings/launch/referral/FriendReferralOmnitureTracking;", "friendReferralOmnitureTracking", "Lcom/expedia/bookings/androidcommon/utils/stringFetcher/StringSource;", "stringSource", "Lcom/expedia/bookings/androidcommon/utils/fetchresource/IFetchResources;", "fetchResources", "Lcom/expedia/bookings/features/FeatureSource;", "featureSource", "Lcom/expedia/bookings/platformfeatures/user/UserLoginStateChangeListener;", "userLoginStateChangeListener", "Lio/branch/indexing/BranchUniversalObject;", "branchUniversalObject", "Lio/branch/referral/util/LinkProperties;", "linkProperties", "", "brand", "<init>", "(Lcom/expedia/referral/ReferralCodeServiceManager;Lcom/expedia/account/user/IUserStateManager;Lcom/expedia/bookings/itin/utils/IUserLoginStateProvider;Lcom/expedia/bookings/androidcommon/pos/PointOfSaleSource;Lcom/expedia/bookings/launch/referral/FriendReferralOmnitureTracking;Lcom/expedia/bookings/androidcommon/utils/stringFetcher/StringSource;Lcom/expedia/bookings/androidcommon/utils/fetchresource/IFetchResources;Lcom/expedia/bookings/features/FeatureSource;Lcom/expedia/bookings/platformfeatures/user/UserLoginStateChangeListener;Lio/branch/indexing/BranchUniversalObject;Lio/branch/referral/util/LinkProperties;Ljava/lang/String;)V", "Lcom/expedia/bookings/data/referral/ReferralCodeParams;", "getReferralCodeParam", "()Lcom/expedia/bookings/data/referral/ReferralCodeParams;", "", "trackInvitePageLoadLogIn", "()V", "trackInvitePageLoadLogOutMode", "", "isLogin", "()Z", "addUserToAccountManager", "pageLocation", "constructCustomerPlacementId", "(Ljava/lang/String;)Ljava/lang/String;", "brandName", "customerAdSetName", "getBrandNameForCustomerAdSetName", "createAdName", "getBrandNameForCustomerAdName", "onCleared", "shouldShowTnC", "inviteButtonText", "getReferralConfig", "tncUrl", "isTermsConditionsFooter", "Landroid/text/SpannableStringBuilder;", "getSpannableText", "(Ljava/lang/String;Z)Landroid/text/SpannableStringBuilder;", "shouldShowTncWithConsentCopy", "getReferralCode", "trackInvitePageLoad", "trackInviteButtonClicked", Constants.RAF_INVITE_OPTION, "trackInviteButtonClickedSuccess", "(Ljava/lang/String;)V", "trackSignInButtonClicked", "trackTnCClicked", "onClickInviteButton", "", "tpid", "getMinimumSpent", "(I)Ljava/lang/String;", "shouldOpenSignInScreen", "Landroid/content/Context;", "context", "url", "getReferralURL", "(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;", "Lcom/expedia/referral/ReferralCodeServiceManager;", "Lcom/expedia/account/user/IUserStateManager;", "Lcom/expedia/bookings/itin/utils/IUserLoginStateProvider;", "Lcom/expedia/bookings/androidcommon/pos/PointOfSaleSource;", "Lcom/expedia/bookings/launch/referral/FriendReferralOmnitureTracking;", "Lcom/expedia/bookings/androidcommon/utils/stringFetcher/StringSource;", "Lcom/expedia/bookings/androidcommon/utils/fetchresource/IFetchResources;", "Lcom/expedia/bookings/features/FeatureSource;", "Lio/branch/indexing/BranchUniversalObject;", "Lio/branch/referral/util/LinkProperties;", "Ljava/lang/String;", "Lcom/expedia/bookings/platformfeatures/duaid/DeviceUserAgentIdProvider;", "deviceUserAgentIdProvider", "Lcom/expedia/bookings/platformfeatures/duaid/DeviceUserAgentIdProvider;", "getDeviceUserAgentIdProvider", "()Lcom/expedia/bookings/platformfeatures/duaid/DeviceUserAgentIdProvider;", "setDeviceUserAgentIdProvider", "(Lcom/expedia/bookings/platformfeatures/duaid/DeviceUserAgentIdProvider;)V", "Lvt3/b;", "Lcom/expedia/bookings/data/referral/ReferralConfigResponse;", "referralConfigSuccessHandler", "Lvt3/b;", "getReferralConfigSuccessHandler", "()Lvt3/b;", "Lcom/expedia/bookings/utils/NetworkError;", "referralConfigErrorHandler", "getReferralConfigErrorHandler", "apiErrorHandler", "getApiErrorHandler", "Lcom/expedia/bookings/data/referral/ReferralCodeResponse;", "referralCodeSuccessHandler", "getReferralCodeSuccessHandler", "referralCodeErrorHandler", "getReferralCodeErrorHandler", "referralCodeApiErrorHandler", "getReferralCodeApiErrorHandler", "Landroidx/lifecycle/j0;", "btnInviteStringLiveData", "Landroidx/lifecycle/j0;", "getBtnInviteStringLiveData", "()Landroidx/lifecycle/j0;", "isLoginLiveData", "setLoginLiveData", "(Landroidx/lifecycle/j0;)V", "onClickInviteLiveData", "getOnClickInviteLiveData", "setOnClickInviteLiveData", "tncLiveData", "getTncLiveData", "setTncLiveData", "Lxs3/b;", "compositeDisposable", "Lxs3/b;", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final class InviteFriendViewModel extends AbstractC4086d1 {
    public static final int $stable = 8;

    @NotNull
    private final C78332b<Unit> apiErrorHandler;

    @NotNull
    private final BranchUniversalObject branchUniversalObject;

    @NotNull
    private final String brand;

    @NotNull
    private final C4103j0<String> btnInviteStringLiveData;

    @NotNull
    private final C83961b compositeDisposable;
    public DeviceUserAgentIdProvider deviceUserAgentIdProvider;

    @NotNull
    private final FeatureSource featureSource;

    @NotNull
    private final IFetchResources fetchResources;

    @NotNull
    private final FriendReferralOmnitureTracking friendReferralOmnitureTracking;

    @NotNull
    private C4103j0<Boolean> isLoginLiveData;

    @NotNull
    private final LinkProperties linkProperties;

    @NotNull
    private C4103j0<Boolean> onClickInviteLiveData;

    @NotNull
    private final PointOfSaleSource pointOfSaleSource;

    @NotNull
    private final C78332b<Unit> referralCodeApiErrorHandler;

    @NotNull
    private final C78332b<NetworkError> referralCodeErrorHandler;

    @NotNull
    private final ReferralCodeServiceManager referralCodeServiceManager;

    @NotNull
    private final C78332b<ReferralCodeResponse> referralCodeSuccessHandler;

    @NotNull
    private final C78332b<NetworkError> referralConfigErrorHandler;

    @NotNull
    private final C78332b<ReferralConfigResponse> referralConfigSuccessHandler;

    @NotNull
    private final StringSource stringSource;

    @NotNull
    private C4103j0<Boolean> tncLiveData;

    @NotNull
    private final IUserLoginStateProvider userLoginStateProvider;

    @NotNull
    private final IUserStateManager userStateManager;

    public InviteFriendViewModel(@NotNull ReferralCodeServiceManager referralCodeServiceManager, @NotNull IUserStateManager userStateManager, @NotNull IUserLoginStateProvider userLoginStateProvider, @NotNull PointOfSaleSource pointOfSaleSource, @NotNull FriendReferralOmnitureTracking friendReferralOmnitureTracking, @NotNull StringSource stringSource, @NotNull IFetchResources fetchResources, @NotNull FeatureSource featureSource, @NotNull UserLoginStateChangeListener userLoginStateChangeListener, @NotNull BranchUniversalObject branchUniversalObject, @NotNull LinkProperties linkProperties, @AppString(AppStrings.BRAND) @NotNull String brand) {
        Intrinsics.checkNotNullParameter(referralCodeServiceManager, "referralCodeServiceManager");
        Intrinsics.checkNotNullParameter(userStateManager, "userStateManager");
        Intrinsics.checkNotNullParameter(userLoginStateProvider, "userLoginStateProvider");
        Intrinsics.checkNotNullParameter(pointOfSaleSource, "pointOfSaleSource");
        Intrinsics.checkNotNullParameter(friendReferralOmnitureTracking, "friendReferralOmnitureTracking");
        Intrinsics.checkNotNullParameter(stringSource, "stringSource");
        Intrinsics.checkNotNullParameter(fetchResources, "fetchResources");
        Intrinsics.checkNotNullParameter(featureSource, "featureSource");
        Intrinsics.checkNotNullParameter(userLoginStateChangeListener, "userLoginStateChangeListener");
        Intrinsics.checkNotNullParameter(branchUniversalObject, "branchUniversalObject");
        Intrinsics.checkNotNullParameter(linkProperties, "linkProperties");
        Intrinsics.checkNotNullParameter(brand, "brand");
        this.referralCodeServiceManager = referralCodeServiceManager;
        this.userStateManager = userStateManager;
        this.userLoginStateProvider = userLoginStateProvider;
        this.pointOfSaleSource = pointOfSaleSource;
        this.friendReferralOmnitureTracking = friendReferralOmnitureTracking;
        this.stringSource = stringSource;
        this.fetchResources = fetchResources;
        this.featureSource = featureSource;
        this.branchUniversalObject = branchUniversalObject;
        this.linkProperties = linkProperties;
        this.brand = brand;
        C78332b<ReferralConfigResponse> c78332bM246056c = C78332b.m246056c();
        Intrinsics.checkNotNullExpressionValue(c78332bM246056c, "create(...)");
        this.referralConfigSuccessHandler = c78332bM246056c;
        C78332b<NetworkError> c78332bM246056c2 = C78332b.m246056c();
        Intrinsics.checkNotNullExpressionValue(c78332bM246056c2, "create(...)");
        this.referralConfigErrorHandler = c78332bM246056c2;
        C78332b<Unit> c78332bM246056c3 = C78332b.m246056c();
        Intrinsics.checkNotNullExpressionValue(c78332bM246056c3, "create(...)");
        this.apiErrorHandler = c78332bM246056c3;
        C78332b<ReferralCodeResponse> c78332bM246056c4 = C78332b.m246056c();
        Intrinsics.checkNotNullExpressionValue(c78332bM246056c4, "create(...)");
        this.referralCodeSuccessHandler = c78332bM246056c4;
        C78332b<NetworkError> c78332bM246056c5 = C78332b.m246056c();
        Intrinsics.checkNotNullExpressionValue(c78332bM246056c5, "create(...)");
        this.referralCodeErrorHandler = c78332bM246056c5;
        C78332b<Unit> c78332bM246056c6 = C78332b.m246056c();
        Intrinsics.checkNotNullExpressionValue(c78332bM246056c6, "create(...)");
        this.referralCodeApiErrorHandler = c78332bM246056c6;
        this.btnInviteStringLiveData = new C4103j0<>();
        this.isLoginLiveData = new C4103j0<>();
        this.onClickInviteLiveData = new C4103j0<>();
        this.tncLiveData = new C4103j0<>();
        C83961b c83961b = new C83961b();
        this.compositeDisposable = c83961b;
        InterfaceC83962c interfaceC83962cSubscribe = userLoginStateChangeListener.getUserLoginStateChanged().distinctUntilChanged().filter(new InterfaceC88527q() { // from class: com.expedia.bookings.launch.referral.invite.InviteFriendViewModel$userLoginStateChangedDisposable$1
            @Override // zs3.InterfaceC88527q
            public final boolean test(Boolean it) {
                Intrinsics.checkNotNullParameter(it, "it");
                return it.booleanValue() && this.this$0.userStateManager.isUserAuthenticated();
            }
        }).subscribe(new InterfaceC88517g() { // from class: com.expedia.bookings.launch.referral.invite.InviteFriendViewModel$userLoginStateChangedDisposable$2
            @Override // zs3.InterfaceC88517g
            public final void accept(Boolean it) {
                Intrinsics.checkNotNullParameter(it, "it");
                this.this$0.addUserToAccountManager();
            }
        });
        Intrinsics.checkNotNullExpressionValue(interfaceC83962cSubscribe, "subscribe(...)");
        c83961b.mo25118a(interfaceC83962cSubscribe);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void addUserToAccountManager() {
        this.userStateManager.addUserToAccountManager(this.userStateManager.getUserSource().getUser());
        inviteButtonText();
        shouldShowTnC();
    }

    private final String constructCustomerPlacementId(String pageLocation) {
        if (pageLocation == null) {
            return BranchConstants.RAF_SHARELINK;
        }
        return GrowthConstants.APP_SHARE_PREFIX + pageLocation + "RAFSHARELINK-AND";
    }

    private final String createAdName(String brandName) {
        String upperCase = brandName.toUpperCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(upperCase, "toUpperCase(...)");
        return BranchConstants.BRAND_PREFIX + upperCase + ".OWNED.BRANCH.DEFAULT.APP-SHARELINK";
    }

    private final String customerAdSetName(String brandName) {
        Locale locale = Locale.ROOT;
        String upperCase = brandName.toUpperCase(locale);
        Intrinsics.checkNotNullExpressionValue(upperCase, "toUpperCase(...)");
        String twoLetterCountryCode = this.pointOfSaleSource.getPointOfSale().getTwoLetterCountryCode();
        Intrinsics.checkNotNullExpressionValue(twoLetterCountryCode, "getTwoLetterCountryCode(...)");
        String upperCase2 = twoLetterCountryCode.toUpperCase(locale);
        Intrinsics.checkNotNullExpressionValue(upperCase2, "toUpperCase(...)");
        return upperCase + FlightsConstants.MINUS_OPERATOR + upperCase2;
    }

    private final String getBrandNameForCustomerAdName(String brand) {
        return Intrinsics.m123810e(brand, "Hotels.com") ? "Hcom" : brand;
    }

    private final String getBrandNameForCustomerAdSetName(String brand) {
        return Intrinsics.m123810e(brand, "Hotels.com") ? "Hotels" : brand;
    }

    private final ReferralCodeParams getReferralCodeParam() {
        String strValueOf = String.valueOf(this.pointOfSaleSource.getPointOfSale().getSiteId());
        String expediaUserId = this.userStateManager.getExpediaUserId();
        if (expediaUserId == null) {
            expediaUserId = "";
        }
        String usersFirstName = this.userLoginStateProvider.getUsersFirstName();
        return new ReferralCodeParams(Constants.API_PAYLOAD_MOBILEAPP, strValueOf, expediaUserId, usersFirstName != null ? usersFirstName : "");
    }

    public static /* synthetic */ String getReferralURL$default(InviteFriendViewModel inviteFriendViewModel, Context context, String str, String str2, int i14, Object obj) {
        if ((i14 & 4) != 0) {
            str2 = null;
        }
        return inviteFriendViewModel.getReferralURL(context, str, str2);
    }

    public static /* synthetic */ SpannableStringBuilder getSpannableText$default(InviteFriendViewModel inviteFriendViewModel, String str, boolean z14, int i14, Object obj) {
        if ((i14 & 2) != 0) {
            z14 = false;
        }
        return inviteFriendViewModel.getSpannableText(str, z14);
    }

    private final boolean isLogin() {
        return this.userLoginStateProvider.isUserAuthenticated();
    }

    private final void trackInvitePageLoadLogIn() {
        this.friendReferralOmnitureTracking.trackInviteFriendPageLoading();
    }

    private final void trackInvitePageLoadLogOutMode() {
        this.friendReferralOmnitureTracking.trackInviteFriendPageLoadingLogOutMode();
    }

    @NotNull
    public final C78332b<Unit> getApiErrorHandler() {
        return this.apiErrorHandler;
    }

    @NotNull
    public final C4103j0<String> getBtnInviteStringLiveData() {
        return this.btnInviteStringLiveData;
    }

    @NotNull
    public final DeviceUserAgentIdProvider getDeviceUserAgentIdProvider() {
        DeviceUserAgentIdProvider deviceUserAgentIdProvider = this.deviceUserAgentIdProvider;
        if (deviceUserAgentIdProvider != null) {
            return deviceUserAgentIdProvider;
        }
        Intrinsics.m123828w("deviceUserAgentIdProvider");
        return null;
    }

    @NotNull
    public final String getMinimumSpent(int tpid) {
        return tpid != 1 ? tpid != 12 ? tpid != 20 ? tpid != 3 ? tpid != 4 ? "" : "$230 CAD" : "£200" : "€230" : "$3200 MXN" : "$230";
    }

    @NotNull
    public final C4103j0<Boolean> getOnClickInviteLiveData() {
        return this.onClickInviteLiveData;
    }

    public final void getReferralCode() {
        DisposableExtensionsKt.addTo(this.referralCodeServiceManager.getReferralCode(getReferralCodeParam(), this.referralCodeSuccessHandler, this.referralCodeErrorHandler, this.referralCodeApiErrorHandler), this.compositeDisposable);
    }

    @NotNull
    public final C78332b<Unit> getReferralCodeApiErrorHandler() {
        return this.referralCodeApiErrorHandler;
    }

    @NotNull
    public final C78332b<NetworkError> getReferralCodeErrorHandler() {
        return this.referralCodeErrorHandler;
    }

    @NotNull
    public final C78332b<ReferralCodeResponse> getReferralCodeSuccessHandler() {
        return this.referralCodeSuccessHandler;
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

    public final String getReferralURL(@NotNull Context context, String url, String pageLocation) {
        Intrinsics.checkNotNullParameter(context, "context");
        String brandNameForCustomerAdSetName = getBrandNameForCustomerAdSetName(this.brand);
        String brandNameForCustomerAdName = getBrandNameForCustomerAdName(this.brand);
        this.branchUniversalObject.m104765j(url);
        this.linkProperties.m105239a("$desktop_url", url);
        this.linkProperties.m105239a("$canonical_url", url);
        this.linkProperties.m105239a(BranchConstants.CUSTOM_WEB_ATTRIBUTE_LABEL, getDeviceUserAgentIdProvider().getGuid());
        this.linkProperties.m105239a("~customer_placement", constructCustomerPlacementId(pageLocation));
        this.linkProperties.m105239a(BranchConstants.CUSTOMER_CAMPAIGN_LABEL, BranchConstants.BRAND_KEYWORD);
        this.linkProperties.m105239a("~customer_ad_set_name", customerAdSetName(brandNameForCustomerAdSetName));
        this.linkProperties.m105239a("~customer_ad_name", createAdName(brandNameForCustomerAdName));
        return this.branchUniversalObject.m104762g(context, this.linkProperties);
    }

    @NotNull
    public final SpannableStringBuilder getSpannableText(@NotNull String tncUrl, boolean isTermsConditionsFooter) {
        Intrinsics.checkNotNullParameter(tncUrl, "tncUrl");
        return LegalClickableSpan.INSTANCE.getSpannableTextByColor(this.stringSource.template(isTermsConditionsFooter ? C9869R.string.terms_and_conditions_TEMPLATE : C9869R.string.by_clicking_on_link_u_acknowledge_tnc_with_consent_TEMPLATE).put("tnc_url", tncUrl).format().toString(), this.fetchResources.color(C18515R.color.accent__2), false);
    }

    @NotNull
    public final C4103j0<Boolean> getTncLiveData() {
        return this.tncLiveData;
    }

    public final void inviteButtonText() {
        if (isLogin()) {
            this.btnInviteStringLiveData.mo18675p(this.stringSource.fetch(C9869R.string.invite_friend));
        } else {
            this.btnInviteStringLiveData.mo18675p(this.stringSource.fetch(C9869R.string.sign_in_or_signup_to_start));
        }
    }

    @NotNull
    public final C4103j0<Boolean> isLoginLiveData() {
        return this.isLoginLiveData;
    }

    @Override // androidx.view.AbstractC4086d1
    public void onCleared() {
        super.onCleared();
        this.compositeDisposable.m264282e();
        this.referralCodeServiceManager.dispose();
    }

    public final void onClickInviteButton() {
        this.onClickInviteLiveData.mo18675p(Boolean.valueOf(isLogin()));
    }

    public final void setDeviceUserAgentIdProvider(@NotNull DeviceUserAgentIdProvider deviceUserAgentIdProvider) {
        Intrinsics.checkNotNullParameter(deviceUserAgentIdProvider, "<set-?>");
        this.deviceUserAgentIdProvider = deviceUserAgentIdProvider;
    }

    public final void setLoginLiveData(@NotNull C4103j0<Boolean> c4103j0) {
        Intrinsics.checkNotNullParameter(c4103j0, "<set-?>");
        this.isLoginLiveData = c4103j0;
    }

    public final void setOnClickInviteLiveData(@NotNull C4103j0<Boolean> c4103j0) {
        Intrinsics.checkNotNullParameter(c4103j0, "<set-?>");
        this.onClickInviteLiveData = c4103j0;
    }

    public final void setTncLiveData(@NotNull C4103j0<Boolean> c4103j0) {
        Intrinsics.checkNotNullParameter(c4103j0, "<set-?>");
        this.tncLiveData = c4103j0;
    }

    public final void shouldOpenSignInScreen() {
        if (isLogin()) {
            return;
        }
        this.isLoginLiveData.mo18675p(Boolean.valueOf(isLogin()));
    }

    public final void shouldShowTnC() {
        this.tncLiveData.mo18675p(Boolean.valueOf(isLogin()));
    }

    public final boolean shouldShowTncWithConsentCopy() {
        return this.featureSource.isFeatureEnabled(Features.INSTANCE.getAll().getEnableAPACConsentForRAFFeature());
    }

    public final void trackInviteButtonClicked() {
        this.friendReferralOmnitureTracking.trackInviteFriendButtonClick();
    }

    public final void trackInviteButtonClickedSuccess(@NotNull String inviteOption) {
        Intrinsics.checkNotNullParameter(inviteOption, "inviteOption");
        this.friendReferralOmnitureTracking.trackInviteFriendButtonClickSuccess(inviteOption);
    }

    public final void trackInvitePageLoad() {
        if (isLogin()) {
            trackInvitePageLoadLogIn();
        } else {
            trackInvitePageLoadLogOutMode();
        }
    }

    public final void trackSignInButtonClicked() {
        this.friendReferralOmnitureTracking.trackSignInButtonClick();
    }

    public final void trackTnCClicked() {
        this.friendReferralOmnitureTracking.trackTermsAndConditionClick();
    }
}
