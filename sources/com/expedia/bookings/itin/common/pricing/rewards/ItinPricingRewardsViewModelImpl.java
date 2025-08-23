package com.expedia.bookings.itin.common.pricing.rewards;

import com.expedia.android.trips.C9867R;
import com.expedia.bookings.androidcommon.C10001R;
import com.expedia.bookings.androidcommon.utils.IDialogLauncher;
import com.expedia.bookings.androidcommon.utils.WebViewLauncher;
import com.expedia.bookings.androidcommon.utils.stringFetcher.StringSource;
import com.expedia.bookings.data.DrawableResource;
import com.expedia.bookings.itin.helpers.GuestAndSharedHelper;
import com.expedia.bookings.itin.helpers.TripsFeatureEligibilityChecker;
import com.expedia.bookings.itin.tripstore.data.Itin;
import com.expedia.bookings.itin.tripstore.data.PointsDetails;
import com.expedia.bookings.itin.tripstore.data.Reward;
import com.expedia.bookings.itin.utils.BrandConfigProvider;
import com.expedia.bookings.itin.utils.navigation.ItinIdentifier;
import com.expedia.bookings.itin.utils.tracking.ITripsTracking;
import com.expedia.bookings.platformfeatures.user.UserState;
import com.expedia.bookings.server.EndpointProviderInterface;
import com.expediagroup.p150ui.platform.mojo.protocol.model.ConditionArgument;
import io.ably.lib.util.AgentHeaderCreator;
import java.util.ArrayList;
import java.util.List;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.C41076s;
import kotlin.collections.C41077t;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import vt3.C78331a;
import vt3.C78332b;
import zs3.InterfaceC88513c;
import zs3.InterfaceC88517g;

/* compiled from: ItinPricingRewardsViewModelImpl.kt */
@Deprecated
@Metadata(m122959d1 = {"\u0000\u0082\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010 \n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u000b\b\u0007\u0018\u00002\u00020\u0001Bq\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\b\b\u0001\u0010\u000b\u001a\u00020\n\u0012\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\r0\f\u0012\u0006\u0010\u0010\u001a\u00020\u000f\u0012\u0006\u0010\u0012\u001a\u00020\u0011\u0012\u0006\u0010\u0014\u001a\u00020\u0013\u0012\u0006\u0010\u0016\u001a\u00020\u0015\u0012\u0006\u0010\u0018\u001a\u00020\u0017\u0012\u0006\u0010\u001a\u001a\u00020\u0019¢\u0006\u0004\b\u001b\u0010\u001cR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u001dR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u001eR\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\u001fR\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010 R\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010!R\u0014\u0010\u0010\u001a\u00020\u000f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010\"R\u0014\u0010\u0014\u001a\u00020\u00138\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010#R\u0014\u0010\u0016\u001a\u00020\u00158\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010$R\u0014\u0010\u0018\u001a\u00020\u00178\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0018\u0010%R\u0014\u0010\u001a\u001a\u00020\u00198\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001a\u0010&R \u0010)\u001a\b\u0012\u0004\u0012\u00020(0'8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b)\u0010*\u001a\u0004\b+\u0010,R \u0010.\u001a\b\u0012\u0004\u0012\u00020-0'8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b.\u0010*\u001a\u0004\b/\u0010,R \u00100\u001a\b\u0012\u0004\u0012\u00020-0'8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b0\u0010*\u001a\u0004\b1\u0010,R \u00102\u001a\b\u0012\u0004\u0012\u00020\n0'8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b2\u0010*\u001a\u0004\b3\u0010,R \u00105\u001a\b\u0012\u0004\u0012\u0002040'8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b5\u0010*\u001a\u0004\b6\u0010,R \u00107\u001a\b\u0012\u0004\u0012\u00020\n0'8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b7\u0010*\u001a\u0004\b8\u0010,R \u00109\u001a\b\u0012\u0004\u0012\u00020\n0'8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b9\u0010*\u001a\u0004\b:\u0010,R \u0010;\u001a\b\u0012\u0004\u0012\u00020\n0'8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b;\u0010*\u001a\u0004\b<\u0010,R \u0010=\u001a\b\u0012\u0004\u0012\u00020\n0'8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b=\u0010*\u001a\u0004\b>\u0010,R \u0010?\u001a\b\u0012\u0004\u0012\u00020\n0'8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b?\u0010*\u001a\u0004\b@\u0010,R&\u0010B\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\n0A0'8\u0016X\u0096\u0004¢\u0006\f\n\u0004\bB\u0010*\u001a\u0004\bC\u0010,R&\u0010D\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\n0A0'8\u0016X\u0096\u0004¢\u0006\f\n\u0004\bD\u0010*\u001a\u0004\bE\u0010,R,\u0010G\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\n0F0'8\u0016X\u0096\u0004¢\u0006\f\n\u0004\bG\u0010*\u001a\u0004\bH\u0010,R \u0010I\u001a\b\u0012\u0004\u0012\u00020(0\f8\u0016X\u0096\u0004¢\u0006\f\n\u0004\bI\u0010J\u001a\u0004\bK\u0010LR \u0010M\u001a\b\u0012\u0004\u0012\u00020(0\f8\u0016X\u0096\u0004¢\u0006\f\n\u0004\bM\u0010J\u001a\u0004\bN\u0010LR \u0010O\u001a\b\u0012\u0004\u0012\u00020(0\f8\u0016X\u0096\u0004¢\u0006\f\n\u0004\bO\u0010J\u001a\u0004\bP\u0010L¨\u0006Q"}, m122960d2 = {"Lcom/expedia/bookings/itin/common/pricing/rewards/ItinPricingRewardsViewModelImpl;", "Lcom/expedia/bookings/itin/common/pricing/rewards/ItinPricingRewardsViewModel;", "Lcom/expedia/bookings/androidcommon/utils/stringFetcher/StringSource;", "strings", "Lcom/expedia/bookings/itin/utils/tracking/ITripsTracking;", "tripsTracking", "Lcom/expedia/bookings/androidcommon/utils/WebViewLauncher;", "webViewLauncher", "Lcom/expedia/bookings/server/EndpointProviderInterface;", "endpointProvider", "", "type", "Lvt3/a;", "Lcom/expedia/bookings/itin/tripstore/data/Itin;", "itinSubject", "Lcom/expedia/bookings/androidcommon/utils/IDialogLauncher;", "dialogLauncher", "Lcom/expedia/bookings/itin/utils/BrandConfigProvider;", "brandConfiguration", "Lcom/expedia/bookings/itin/helpers/GuestAndSharedHelper;", "guestAndSharedHelper", "Lcom/expedia/bookings/itin/utils/navigation/ItinIdentifier;", ConditionArgument.JSON_PROPERTY_IDENTIFIER, "Lcom/expedia/bookings/platformfeatures/user/UserState;", "userState", "Lcom/expedia/bookings/itin/helpers/TripsFeatureEligibilityChecker;", "tripsFeatureEligibilityChecker", "<init>", "(Lcom/expedia/bookings/androidcommon/utils/stringFetcher/StringSource;Lcom/expedia/bookings/itin/utils/tracking/ITripsTracking;Lcom/expedia/bookings/androidcommon/utils/WebViewLauncher;Lcom/expedia/bookings/server/EndpointProviderInterface;Ljava/lang/String;Lvt3/a;Lcom/expedia/bookings/androidcommon/utils/IDialogLauncher;Lcom/expedia/bookings/itin/utils/BrandConfigProvider;Lcom/expedia/bookings/itin/helpers/GuestAndSharedHelper;Lcom/expedia/bookings/itin/utils/navigation/ItinIdentifier;Lcom/expedia/bookings/platformfeatures/user/UserState;Lcom/expedia/bookings/itin/helpers/TripsFeatureEligibilityChecker;)V", "Lcom/expedia/bookings/androidcommon/utils/stringFetcher/StringSource;", "Lcom/expedia/bookings/itin/utils/tracking/ITripsTracking;", "Lcom/expedia/bookings/androidcommon/utils/WebViewLauncher;", "Lcom/expedia/bookings/server/EndpointProviderInterface;", "Ljava/lang/String;", "Lcom/expedia/bookings/androidcommon/utils/IDialogLauncher;", "Lcom/expedia/bookings/itin/helpers/GuestAndSharedHelper;", "Lcom/expedia/bookings/itin/utils/navigation/ItinIdentifier;", "Lcom/expedia/bookings/platformfeatures/user/UserState;", "Lcom/expedia/bookings/itin/helpers/TripsFeatureEligibilityChecker;", "Lvt3/b;", "", "showWidgetSubject", "Lvt3/b;", "getShowWidgetSubject", "()Lvt3/b;", "", "rewardsButtonClickSubject", "getRewardsButtonClickSubject", "pendingPointsButtonClickSubject", "getPendingPointsButtonClickSubject", "logoSubject", "getLogoSubject", "Lcom/expedia/bookings/data/DrawableResource;", "scalableLogoSubject", "getScalableLogoSubject", "totalPointsTextSubject", "getTotalPointsTextSubject", "earnedPointsSubject", "getEarnedPointsSubject", "earnedPointsTextSubject", "getEarnedPointsTextSubject", "basePointsSubject", "getBasePointsSubject", "basePointsTextSubject", "getBasePointsTextSubject", "", "bonusPointsSubject", "getBonusPointsSubject", "bonusPointsTextSubject", "getBonusPointsTextSubject", "Lkotlin/Pair;", "rewardsSummaryLaunchParamsSubject", "getRewardsSummaryLaunchParamsSubject", "pendingPointsVisibilitySubject", "Lvt3/a;", "getPendingPointsVisibilitySubject", "()Lvt3/a;", "basePointsVisibilitySubject", "getBasePointsVisibilitySubject", "basePointsTextVisibilitySubject", "getBasePointsTextVisibilitySubject", "trips_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final class ItinPricingRewardsViewModelImpl implements ItinPricingRewardsViewModel {
    public static final int $stable = 8;

    @NotNull
    private final C78332b<String> basePointsSubject;

    @NotNull
    private final C78332b<String> basePointsTextSubject;

    @NotNull
    private final C78331a<Boolean> basePointsTextVisibilitySubject;

    @NotNull
    private final C78331a<Boolean> basePointsVisibilitySubject;

    @NotNull
    private final C78332b<List<String>> bonusPointsSubject;

    @NotNull
    private final C78332b<List<String>> bonusPointsTextSubject;

    @NotNull
    private final IDialogLauncher dialogLauncher;

    @NotNull
    private final C78332b<String> earnedPointsSubject;

    @NotNull
    private final C78332b<String> earnedPointsTextSubject;

    @NotNull
    private final EndpointProviderInterface endpointProvider;

    @NotNull
    private final GuestAndSharedHelper guestAndSharedHelper;

    @NotNull
    private final ItinIdentifier identifier;

    @NotNull
    private final C78332b<String> logoSubject;

    @NotNull
    private final C78332b<Unit> pendingPointsButtonClickSubject;

    @NotNull
    private final C78331a<Boolean> pendingPointsVisibilitySubject;

    @NotNull
    private final C78332b<Unit> rewardsButtonClickSubject;

    @NotNull
    private final C78332b<Pair<Itin, String>> rewardsSummaryLaunchParamsSubject;

    @NotNull
    private final C78332b<DrawableResource> scalableLogoSubject;

    @NotNull
    private final C78332b<Boolean> showWidgetSubject;

    @NotNull
    private final StringSource strings;

    @NotNull
    private final C78332b<String> totalPointsTextSubject;

    @NotNull
    private final TripsFeatureEligibilityChecker tripsFeatureEligibilityChecker;

    @NotNull
    private final ITripsTracking tripsTracking;

    @NotNull
    private final String type;

    @NotNull
    private final UserState userState;

    @NotNull
    private final WebViewLauncher webViewLauncher;

    public ItinPricingRewardsViewModelImpl(@NotNull StringSource strings, @NotNull ITripsTracking tripsTracking, @NotNull WebViewLauncher webViewLauncher, @NotNull EndpointProviderInterface endpointProvider, @NotNull String type, @NotNull C78331a<Itin> itinSubject, @NotNull IDialogLauncher dialogLauncher, @NotNull final BrandConfigProvider brandConfiguration, @NotNull GuestAndSharedHelper guestAndSharedHelper, @NotNull ItinIdentifier identifier, @NotNull UserState userState, @NotNull TripsFeatureEligibilityChecker tripsFeatureEligibilityChecker) {
        Intrinsics.checkNotNullParameter(strings, "strings");
        Intrinsics.checkNotNullParameter(tripsTracking, "tripsTracking");
        Intrinsics.checkNotNullParameter(webViewLauncher, "webViewLauncher");
        Intrinsics.checkNotNullParameter(endpointProvider, "endpointProvider");
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(itinSubject, "itinSubject");
        Intrinsics.checkNotNullParameter(dialogLauncher, "dialogLauncher");
        Intrinsics.checkNotNullParameter(brandConfiguration, "brandConfiguration");
        Intrinsics.checkNotNullParameter(guestAndSharedHelper, "guestAndSharedHelper");
        Intrinsics.checkNotNullParameter(identifier, "identifier");
        Intrinsics.checkNotNullParameter(userState, "userState");
        Intrinsics.checkNotNullParameter(tripsFeatureEligibilityChecker, "tripsFeatureEligibilityChecker");
        this.strings = strings;
        this.tripsTracking = tripsTracking;
        this.webViewLauncher = webViewLauncher;
        this.endpointProvider = endpointProvider;
        this.type = type;
        this.dialogLauncher = dialogLauncher;
        this.guestAndSharedHelper = guestAndSharedHelper;
        this.identifier = identifier;
        this.userState = userState;
        this.tripsFeatureEligibilityChecker = tripsFeatureEligibilityChecker;
        C78332b<Boolean> c78332bM246056c = C78332b.m246056c();
        Intrinsics.checkNotNullExpressionValue(c78332bM246056c, "create(...)");
        this.showWidgetSubject = c78332bM246056c;
        C78332b<Unit> c78332bM246056c2 = C78332b.m246056c();
        Intrinsics.checkNotNullExpressionValue(c78332bM246056c2, "create(...)");
        this.rewardsButtonClickSubject = c78332bM246056c2;
        C78332b<Unit> c78332bM246056c3 = C78332b.m246056c();
        Intrinsics.checkNotNullExpressionValue(c78332bM246056c3, "create(...)");
        this.pendingPointsButtonClickSubject = c78332bM246056c3;
        C78332b<String> c78332bM246056c4 = C78332b.m246056c();
        Intrinsics.checkNotNullExpressionValue(c78332bM246056c4, "create(...)");
        this.logoSubject = c78332bM246056c4;
        C78332b<DrawableResource> c78332bM246056c5 = C78332b.m246056c();
        Intrinsics.checkNotNullExpressionValue(c78332bM246056c5, "create(...)");
        this.scalableLogoSubject = c78332bM246056c5;
        C78332b<String> c78332bM246056c6 = C78332b.m246056c();
        Intrinsics.checkNotNullExpressionValue(c78332bM246056c6, "create(...)");
        this.totalPointsTextSubject = c78332bM246056c6;
        C78332b<String> c78332bM246056c7 = C78332b.m246056c();
        Intrinsics.checkNotNullExpressionValue(c78332bM246056c7, "create(...)");
        this.earnedPointsSubject = c78332bM246056c7;
        C78332b<String> c78332bM246056c8 = C78332b.m246056c();
        Intrinsics.checkNotNullExpressionValue(c78332bM246056c8, "create(...)");
        this.earnedPointsTextSubject = c78332bM246056c8;
        C78332b<String> c78332bM246056c9 = C78332b.m246056c();
        Intrinsics.checkNotNullExpressionValue(c78332bM246056c9, "create(...)");
        this.basePointsSubject = c78332bM246056c9;
        C78332b<String> c78332bM246056c10 = C78332b.m246056c();
        Intrinsics.checkNotNullExpressionValue(c78332bM246056c10, "create(...)");
        this.basePointsTextSubject = c78332bM246056c10;
        C78332b<List<String>> c78332bM246056c11 = C78332b.m246056c();
        Intrinsics.checkNotNullExpressionValue(c78332bM246056c11, "create(...)");
        this.bonusPointsSubject = c78332bM246056c11;
        C78332b<List<String>> c78332bM246056c12 = C78332b.m246056c();
        Intrinsics.checkNotNullExpressionValue(c78332bM246056c12, "create(...)");
        this.bonusPointsTextSubject = c78332bM246056c12;
        C78332b<Pair<Itin, String>> c78332bM246056c13 = C78332b.m246056c();
        Intrinsics.checkNotNullExpressionValue(c78332bM246056c13, "create(...)");
        this.rewardsSummaryLaunchParamsSubject = c78332bM246056c13;
        C78331a<Boolean> c78331aM246046c = C78331a.m246046c();
        Intrinsics.checkNotNullExpressionValue(c78331aM246046c, "create(...)");
        this.pendingPointsVisibilitySubject = c78331aM246046c;
        C78331a<Boolean> c78331aM246046c2 = C78331a.m246046c();
        Intrinsics.checkNotNullExpressionValue(c78331aM246046c2, "create(...)");
        this.basePointsVisibilitySubject = c78331aM246046c2;
        C78331a<Boolean> c78331aM246046c3 = C78331a.m246046c();
        Intrinsics.checkNotNullExpressionValue(c78331aM246046c3, "create(...)");
        this.basePointsTextVisibilitySubject = c78331aM246046c3;
        itinSubject.subscribe(new InterfaceC88517g() { // from class: com.expedia.bookings.itin.common.pricing.rewards.ItinPricingRewardsViewModelImpl.1
            @Override // zs3.InterfaceC88517g
            public final void accept(Itin itin) {
                Reward reward;
                if (!ItinPricingRewardsViewModelImpl.this.userState.isUserAuthenticated()) {
                    ItinPricingRewardsViewModelImpl.this.getShowWidgetSubject().onNext(Boolean.FALSE);
                    return;
                }
                List<Reward> rewardList = itin.getRewardList();
                if (rewardList == null || (reward = (Reward) CollectionsKt.firstOrNull(rewardList)) == null) {
                    ItinPricingRewardsViewModelImpl.this.getShowWidgetSubject().onNext(Boolean.FALSE);
                    return;
                }
                ItinPricingRewardsViewModelImpl itinPricingRewardsViewModelImpl = ItinPricingRewardsViewModelImpl.this;
                BrandConfigProvider brandConfigProvider = brandConfiguration;
                String strG0 = StringsKt.m130283G0(itinPricingRewardsViewModelImpl.endpointProvider.getE3EndpointUrl(), AgentHeaderCreator.AGENT_DIVIDER);
                String completeLogoUrl = reward.getCompleteLogoUrl();
                String scalableLogoUrl = reward.getScalableLogoUrl();
                String totalPointsText = reward.getTotalPointsText();
                if (!itinPricingRewardsViewModelImpl.tripsFeatureEligibilityChecker.shouldShowEarnedMessaging(itin) || scalableLogoUrl == null || scalableLogoUrl.length() == 0 || totalPointsText == null || totalPointsText.length() == 0) {
                    if (completeLogoUrl != null) {
                        itinPricingRewardsViewModelImpl.getLogoSubject().onNext(completeLogoUrl);
                    }
                    String totalPoints = reward.getTotalPoints();
                    String programName = reward.getProgramName();
                    if (totalPoints != null && programName != null) {
                        itinPricingRewardsViewModelImpl.getEarnedPointsSubject().onNext(itinPricingRewardsViewModelImpl.strings.fetchWithPhrase(C9867R.string.itin_details_price_summary_rewards_earned_points_TEMPLATE, C41076s.m123584f(TuplesKt.m122991a("points", totalPoints))));
                    }
                } else {
                    itinPricingRewardsViewModelImpl.getScalableLogoSubject().onNext(new DrawableResource.UrlHolder(scalableLogoUrl, null, false, 4, null));
                    itinPricingRewardsViewModelImpl.getTotalPointsTextSubject().onNext(totalPointsText);
                }
                if (totalPointsText != null) {
                    itinPricingRewardsViewModelImpl.getEarnedPointsTextSubject().onNext(totalPointsText);
                }
                String basePoints = reward.getBasePoints();
                if (basePoints != null) {
                    itinPricingRewardsViewModelImpl.getBasePointsSubject().onNext(itinPricingRewardsViewModelImpl.strings.fetchWithPhrase(C9867R.string.itin_details_price_summary_rewards_base_points_TEMPLATE, C41076s.m123584f(TuplesKt.m122991a("points", basePoints))));
                }
                itinPricingRewardsViewModelImpl.getBasePointsVisibilitySubject().onNext(Boolean.valueOf(brandConfigProvider.shouldShowItinBasePoints()));
                String basePointsText = reward.getBasePointsText();
                if (basePointsText != null) {
                    itinPricingRewardsViewModelImpl.getBasePointsTextSubject().onNext("• " + basePointsText);
                }
                itinPricingRewardsViewModelImpl.getBasePointsTextVisibilitySubject().onNext(Boolean.valueOf(brandConfigProvider.shouldShowItinBasePoints()));
                List<PointsDetails> bonusPoints = reward.getBonusPoints();
                ArrayList arrayList = new ArrayList();
                ArrayList arrayList2 = new ArrayList();
                if (bonusPoints != null) {
                    for (PointsDetails pointsDetails : bonusPoints) {
                        String m_pointValue = pointsDetails.getM_pointValue();
                        String m_pointDescription = pointsDetails.getM_pointDescription();
                        if (m_pointValue != null && !StringsKt.m130339n0(m_pointValue) && m_pointDescription != null && !StringsKt.m130339n0(m_pointDescription)) {
                            arrayList.add(itinPricingRewardsViewModelImpl.strings.fetchWithPhrase(C9867R.string.itin_details_price_summary_rewards_bonus_points_TEMPLATE, C41077t.m123594n(TuplesKt.m122991a("points", m_pointValue), TuplesKt.m122991a("program", m_pointDescription))));
                        }
                        String m_bonusPointsText = pointsDetails.getM_bonusPointsText();
                        if (m_bonusPointsText != null) {
                            arrayList2.add("• " + m_bonusPointsText);
                        }
                    }
                }
                if (!arrayList.isEmpty()) {
                    itinPricingRewardsViewModelImpl.getBonusPointsSubject().onNext(arrayList);
                }
                if (!arrayList2.isEmpty()) {
                    itinPricingRewardsViewModelImpl.getBonusPointsTextSubject().onNext(arrayList2);
                }
                itinPricingRewardsViewModelImpl.getRewardsSummaryLaunchParamsSubject().onNext(new Pair<>(itin, strG0 + reward.getViewStatementURL()));
            }
        });
        getPendingPointsVisibilitySubject().onNext(Boolean.valueOf(brandConfiguration.shouldShowItinPendingPoints()));
        getPendingPointsButtonClickSubject().subscribe(new InterfaceC88517g() { // from class: com.expedia.bookings.itin.common.pricing.rewards.ItinPricingRewardsViewModelImpl.2
            @Override // zs3.InterfaceC88517g
            public final void accept(Unit unit) {
                ItinPricingRewardsViewModelImpl.this.dialogLauncher.show(ItinPricingRewardsViewModelImpl.this.dialogLauncher.createPendingPointsDialogFragment(ItinPricingRewardsViewModelImpl.this.strings.fetch(C10001R.string.pending_points_dialog_title)), "fragment_dialog_pending_points");
                ItinPricingRewardsViewModelImpl.this.tripsTracking.trackItinPricingPendingPointsClick(ItinPricingRewardsViewModelImpl.this.type);
            }
        });
        getRewardsButtonClickSubject().withLatestFrom(getRewardsSummaryLaunchParamsSubject(), new InterfaceC88513c() { // from class: com.expedia.bookings.itin.common.pricing.rewards.ItinPricingRewardsViewModelImpl.3
            @Override // zs3.InterfaceC88513c
            public /* bridge */ /* synthetic */ Object apply(Object obj, Object obj2) {
                apply((Unit) obj, (Pair<Itin, String>) obj2);
                return Unit.f159932a;
            }

            public final void apply(Unit unit, Pair<Itin, String> pair) {
                String strM122968b = pair.m122968b();
                if (StringsKt.m130339n0(strM122968b)) {
                    return;
                }
                WebViewLauncher.DefaultImpls.launchWebViewActivity$default(ItinPricingRewardsViewModelImpl.this.webViewLauncher, C9867R.string.itin_details_price_summary_rewards_title, strM122968b, null, true, ItinPricingRewardsViewModelImpl.this.guestAndSharedHelper.isProductGuestOrShared(ItinPricingRewardsViewModelImpl.this.identifier), false, false, 96, null);
                ItinPricingRewardsViewModelImpl.this.tripsTracking.trackItinViewRewards(ItinPricingRewardsViewModelImpl.this.type);
            }
        }).subscribe();
    }

    @Override // com.expedia.bookings.itin.common.pricing.rewards.ItinPricingRewardsViewModel
    @NotNull
    public C78332b<String> getBasePointsSubject() {
        return this.basePointsSubject;
    }

    @Override // com.expedia.bookings.itin.common.pricing.rewards.ItinPricingRewardsViewModel
    @NotNull
    public C78332b<String> getBasePointsTextSubject() {
        return this.basePointsTextSubject;
    }

    @Override // com.expedia.bookings.itin.common.pricing.rewards.ItinPricingRewardsViewModel
    @NotNull
    public C78331a<Boolean> getBasePointsTextVisibilitySubject() {
        return this.basePointsTextVisibilitySubject;
    }

    @Override // com.expedia.bookings.itin.common.pricing.rewards.ItinPricingRewardsViewModel
    @NotNull
    public C78331a<Boolean> getBasePointsVisibilitySubject() {
        return this.basePointsVisibilitySubject;
    }

    @Override // com.expedia.bookings.itin.common.pricing.rewards.ItinPricingRewardsViewModel
    @NotNull
    public C78332b<List<String>> getBonusPointsSubject() {
        return this.bonusPointsSubject;
    }

    @Override // com.expedia.bookings.itin.common.pricing.rewards.ItinPricingRewardsViewModel
    @NotNull
    public C78332b<List<String>> getBonusPointsTextSubject() {
        return this.bonusPointsTextSubject;
    }

    @Override // com.expedia.bookings.itin.common.pricing.rewards.ItinPricingRewardsViewModel
    @NotNull
    public C78332b<String> getEarnedPointsSubject() {
        return this.earnedPointsSubject;
    }

    @Override // com.expedia.bookings.itin.common.pricing.rewards.ItinPricingRewardsViewModel
    @NotNull
    public C78332b<String> getEarnedPointsTextSubject() {
        return this.earnedPointsTextSubject;
    }

    @Override // com.expedia.bookings.itin.common.pricing.rewards.ItinPricingRewardsViewModel
    @NotNull
    public C78332b<String> getLogoSubject() {
        return this.logoSubject;
    }

    @Override // com.expedia.bookings.itin.common.pricing.rewards.ItinPricingRewardsViewModel
    @NotNull
    public C78332b<Unit> getPendingPointsButtonClickSubject() {
        return this.pendingPointsButtonClickSubject;
    }

    @Override // com.expedia.bookings.itin.common.pricing.rewards.ItinPricingRewardsViewModel
    @NotNull
    public C78331a<Boolean> getPendingPointsVisibilitySubject() {
        return this.pendingPointsVisibilitySubject;
    }

    @Override // com.expedia.bookings.itin.common.pricing.rewards.ItinPricingRewardsViewModel
    @NotNull
    public C78332b<Unit> getRewardsButtonClickSubject() {
        return this.rewardsButtonClickSubject;
    }

    @Override // com.expedia.bookings.itin.common.pricing.rewards.ItinPricingRewardsViewModel
    @NotNull
    public C78332b<Pair<Itin, String>> getRewardsSummaryLaunchParamsSubject() {
        return this.rewardsSummaryLaunchParamsSubject;
    }

    @Override // com.expedia.bookings.itin.common.pricing.rewards.ItinPricingRewardsViewModel
    @NotNull
    public C78332b<DrawableResource> getScalableLogoSubject() {
        return this.scalableLogoSubject;
    }

    @Override // com.expedia.bookings.itin.common.pricing.rewards.ItinPricingRewardsViewModel
    @NotNull
    public C78332b<Boolean> getShowWidgetSubject() {
        return this.showWidgetSubject;
    }

    @Override // com.expedia.bookings.itin.common.pricing.rewards.ItinPricingRewardsViewModel
    @NotNull
    public C78332b<String> getTotalPointsTextSubject() {
        return this.totalPointsTextSubject;
    }
}
