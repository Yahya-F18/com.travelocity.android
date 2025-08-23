package com.expedia.bookings.itin.confirmation.p078lx;

import com.expedia.android.trips.C9867R;
import com.expedia.bookings.androidcommon.utils.WebViewLauncher;
import com.expedia.bookings.androidcommon.utils.stringFetcher.StringSource;
import com.expedia.bookings.data.tnl.TnLMVTValue;
import com.expedia.bookings.itin.confirmation.pricingRewards.ItinConfirmationPricingRewardsLinkViewModel;
import com.expedia.bookings.itin.confirmation.tracking.ItinConfirmationTracking;
import com.expedia.bookings.itin.confirmation.utils.ItinConfirmationRepository;
import com.expedia.bookings.itin.helpers.GuestAndSharedHelper;
import com.expedia.bookings.itin.tripstore.data.Itin;
import com.expedia.bookings.itin.tripstore.data.ItinLx;
import com.expedia.bookings.itin.utils.navigation.ItinIdentifier;
import com.expedia.bookings.itin.utils.navigation.ItinIdentifierImpl;
import com.expedia.bookings.platformfeatures.systemevent.SystemEvent;
import com.expedia.bookings.platformfeatures.systemevent.SystemEventLogger;
import com.expedia.bookings.platformfeatures.user.IBaseUserStateManager;
import com.expedia.bookings.platformfeatures.user.IUser;
import com.expedia.bookings.tnl.TnLEvaluator;
import java.util.List;
import kotlin.Metadata;
import kotlin.TuplesKt;
import kotlin.collections.C41077t;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;

/* compiled from: LXItinConfirmationPricingRewardsLinkViewModelImpl.kt */
@Metadata(m122959d1 = {"\u0000f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0010\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001Be\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u000b\u0012\b\b\u0001\u0010\f\u001a\u00020\r\u0012\u0006\u0010\u000e\u001a\u00020\u000f\u0012\u0006\u0010\u0010\u001a\u00020\u0011\u0012\u0006\u0010\u0012\u001a\u00020\u0013\u0012\b\b\u0001\u0010\u0014\u001a\u00020\u0015\u0012\u0006\u0010\u0016\u001a\u00020\u0017¢\u0006\u0004\b\u0018\u0010\u0019J\b\u0010)\u001a\u00020*H\u0016J\b\u0010+\u001a\u00020!H\u0016R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u000fX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0011X\u0082\u0004¢\u0006\u0002\n\u0000R\u0011\u0010\u0012\u001a\u00020\u0013¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u001bR\u000e\u0010\u0014\u001a\u00020\u0015X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0016\u001a\u00020\u0017X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u001c\u001a\u0004\u0018\u00010\u001dX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u001e\u001a\u00020\u0015X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u001f\u001a\u00020\u0015X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010 \u001a\u00020!X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\"\u001a\u00020!X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010#\u001a\u0004\u0018\u00010\u0015X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010$\u001a\u00020!X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010%\u001a\u00020!X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010&\u001a\u00020\u00158VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b'\u0010(¨\u0006,"}, m122960d2 = {"Lcom/expedia/bookings/itin/confirmation/lx/LXItinConfirmationPricingRewardsLinkViewModelImpl;", "Lcom/expedia/bookings/itin/confirmation/pricingRewards/ItinConfirmationPricingRewardsLinkViewModel;", "repository", "Lcom/expedia/bookings/itin/confirmation/utils/ItinConfirmationRepository;", "userStateSource", "Lcom/expedia/bookings/platformfeatures/user/IBaseUserStateManager;", "stringSource", "Lcom/expedia/bookings/androidcommon/utils/stringFetcher/StringSource;", "itinIdentifier", "Lcom/expedia/bookings/itin/utils/navigation/ItinIdentifier;", "itinConfirmationTracking", "Lcom/expedia/bookings/itin/confirmation/tracking/ItinConfirmationTracking;", "rewardsLinkAvailabilityEvent", "Lcom/expedia/bookings/platformfeatures/systemevent/SystemEvent;", "systemEventLogger", "Lcom/expedia/bookings/platformfeatures/systemevent/SystemEventLogger;", "webviewLauncher", "Lcom/expedia/bookings/androidcommon/utils/WebViewLauncher;", "guestAndSharedHelper", "Lcom/expedia/bookings/itin/helpers/GuestAndSharedHelper;", "urlAnchor", "", "tnLEvaluator", "Lcom/expedia/bookings/tnl/TnLEvaluator;", "<init>", "(Lcom/expedia/bookings/itin/confirmation/utils/ItinConfirmationRepository;Lcom/expedia/bookings/platformfeatures/user/IBaseUserStateManager;Lcom/expedia/bookings/androidcommon/utils/stringFetcher/StringSource;Lcom/expedia/bookings/itin/utils/navigation/ItinIdentifier;Lcom/expedia/bookings/itin/confirmation/tracking/ItinConfirmationTracking;Lcom/expedia/bookings/platformfeatures/systemevent/SystemEvent;Lcom/expedia/bookings/platformfeatures/systemevent/SystemEventLogger;Lcom/expedia/bookings/androidcommon/utils/WebViewLauncher;Lcom/expedia/bookings/itin/helpers/GuestAndSharedHelper;Ljava/lang/String;Lcom/expedia/bookings/tnl/TnLEvaluator;)V", "getGuestAndSharedHelper", "()Lcom/expedia/bookings/itin/helpers/GuestAndSharedHelper;", "itin", "Lcom/expedia/bookings/itin/tripstore/data/Itin;", "uniqueId", "webDetailsUrl", "hasWebDetailsUrl", "", "hasUniqueId", "loyaltyTier", "isAuthenticated", "hasRequiredData", "linkText", "getLinkText", "()Ljava/lang/String;", "goToPricingAndRewards", "", "shouldDisplayPricingRewardsLink", "trips_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final class LXItinConfirmationPricingRewardsLinkViewModelImpl implements ItinConfirmationPricingRewardsLinkViewModel {
    public static final int $stable = 8;

    @NotNull
    private final GuestAndSharedHelper guestAndSharedHelper;
    private final boolean hasRequiredData;
    private final boolean hasUniqueId;
    private final boolean hasWebDetailsUrl;
    private final boolean isAuthenticated;
    private final Itin itin;

    @NotNull
    private final ItinConfirmationTracking itinConfirmationTracking;

    @NotNull
    private final ItinIdentifier itinIdentifier;
    private final String loyaltyTier;

    @NotNull
    private final SystemEvent rewardsLinkAvailabilityEvent;

    @NotNull
    private final StringSource stringSource;

    @NotNull
    private final SystemEventLogger systemEventLogger;

    @NotNull
    private final TnLEvaluator tnLEvaluator;

    @NotNull
    private final String uniqueId;

    @NotNull
    private final String urlAnchor;

    @NotNull
    private final IBaseUserStateManager userStateSource;

    @NotNull
    private final String webDetailsUrl;

    @NotNull
    private final WebViewLauncher webviewLauncher;

    public LXItinConfirmationPricingRewardsLinkViewModelImpl(@NotNull ItinConfirmationRepository repository, @NotNull IBaseUserStateManager userStateSource, @NotNull StringSource stringSource, @NotNull ItinIdentifier itinIdentifier, @NotNull ItinConfirmationTracking itinConfirmationTracking, @NotNull SystemEvent rewardsLinkAvailabilityEvent, @NotNull SystemEventLogger systemEventLogger, @NotNull WebViewLauncher webviewLauncher, @NotNull GuestAndSharedHelper guestAndSharedHelper, @NotNull String urlAnchor, @NotNull TnLEvaluator tnLEvaluator) {
        List<ItinLx> activities;
        ItinLx itinLx;
        Intrinsics.checkNotNullParameter(repository, "repository");
        Intrinsics.checkNotNullParameter(userStateSource, "userStateSource");
        Intrinsics.checkNotNullParameter(stringSource, "stringSource");
        Intrinsics.checkNotNullParameter(itinIdentifier, "itinIdentifier");
        Intrinsics.checkNotNullParameter(itinConfirmationTracking, "itinConfirmationTracking");
        Intrinsics.checkNotNullParameter(rewardsLinkAvailabilityEvent, "rewardsLinkAvailabilityEvent");
        Intrinsics.checkNotNullParameter(systemEventLogger, "systemEventLogger");
        Intrinsics.checkNotNullParameter(webviewLauncher, "webviewLauncher");
        Intrinsics.checkNotNullParameter(guestAndSharedHelper, "guestAndSharedHelper");
        Intrinsics.checkNotNullParameter(urlAnchor, "urlAnchor");
        Intrinsics.checkNotNullParameter(tnLEvaluator, "tnLEvaluator");
        this.userStateSource = userStateSource;
        this.stringSource = stringSource;
        this.itinIdentifier = itinIdentifier;
        this.itinConfirmationTracking = itinConfirmationTracking;
        this.rewardsLinkAvailabilityEvent = rewardsLinkAvailabilityEvent;
        this.systemEventLogger = systemEventLogger;
        this.webviewLauncher = webviewLauncher;
        this.guestAndSharedHelper = guestAndSharedHelper;
        this.urlAnchor = urlAnchor;
        this.tnLEvaluator = tnLEvaluator;
        Itin itin = repository.getItin();
        this.itin = itin;
        String uniqueID = (itin == null || (activities = itin.getActivities()) == null || (itinLx = (ItinLx) CollectionsKt.firstOrNull(activities)) == null) ? null : itinLx.getUniqueID();
        uniqueID = uniqueID == null ? "" : uniqueID;
        this.uniqueId = uniqueID;
        String webDetailsURL = itin != null ? itin.getWebDetailsURL() : null;
        String str = webDetailsURL != null ? webDetailsURL : "";
        this.webDetailsUrl = str;
        boolean zN0 = StringsKt.m130339n0(str);
        this.hasWebDetailsUrl = !zN0;
        boolean zN02 = StringsKt.m130339n0(uniqueID);
        this.hasUniqueId = !zN02;
        this.loyaltyTier = userStateSource.getLoyaltyTierApiValue();
        boolean zIsUserAuthenticated = userStateSource.isUserAuthenticated();
        this.isAuthenticated = zIsUserAuthenticated;
        this.hasRequiredData = (zN0 || zN02 || !zIsUserAuthenticated) ? false : true;
    }

    @NotNull
    public final GuestAndSharedHelper getGuestAndSharedHelper() {
        return this.guestAndSharedHelper;
    }

    @Override // com.expedia.bookings.itin.confirmation.pricingRewards.ItinConfirmationPricingRewardsLinkViewModel
    @NotNull
    public String getLinkText() {
        boolean z14 = this.hasRequiredData;
        if (z14 && this.loyaltyTier == null) {
            return this.stringSource.fetch(C9867R.string.itin_confirmation_view_price_details_text);
        }
        if (z14 && this.loyaltyTier != null) {
            return this.stringSource.fetch(C9867R.string.itin_confirmation_view_pricing_and_rewards_text);
        }
        if (!this.isAuthenticated && this.hasWebDetailsUrl && this.hasUniqueId) {
            return this.stringSource.fetch(C9867R.string.itin_confirmation_view_price_details_text);
        }
        SystemEventLogger.DefaultImpls.log$default(this.systemEventLogger, this.rewardsLinkAvailabilityEvent, C41077t.m123594n(TuplesKt.m122991a("hasUniqueId", String.valueOf(this.hasUniqueId)), TuplesKt.m122991a("isAuthenticated", String.valueOf(this.isAuthenticated)), TuplesKt.m122991a("webDetailsUrl", this.webDetailsUrl)), null, 4, null);
        return "";
    }

    @Override // com.expedia.bookings.itin.confirmation.pricingRewards.ItinConfirmationPricingRewardsLinkViewModel
    public void goToPricingAndRewards() {
        if (this.itin != null) {
            this.itinConfirmationTracking.trackViewPricingAndRewardsClick();
            WebViewLauncher.DefaultImpls.launchWebViewActivity$default(this.webviewLauncher, C9867R.string.itin_price_summary_text, this.webDetailsUrl, this.urlAnchor, false, this.guestAndSharedHelper.isProductGuestOrShared(new ItinIdentifierImpl(this.itinIdentifier.getItinId(), this.uniqueId, null)), false, false, 104, null);
        }
    }

    @Override // com.expedia.bookings.itin.confirmation.pricingRewards.ItinConfirmationPricingRewardsLinkViewModel
    public boolean shouldDisplayPricingRewardsLink() {
        IUser user;
        return (TnLEvaluator.DefaultImpls.isVariant$default(this.tnLEvaluator, TnLMVTValue.OneKeyLoyaltyFeatureToggle, false, 2, null) && (user = this.userStateSource.getUserSource().getUser()) != null && user.getOneKeyUserInfo()) ? false : true;
    }
}
