package com.expedia.bookings.itin.confirmation.p078lx;

import com.expedia.android.trips.C9867R;
import com.expedia.bookings.androidcommon.utils.stringFetcher.StringSource;
import com.expedia.bookings.deeplink.DeepLinkHandlerUtil;
import com.expedia.bookings.itin.confirmation.tracking.ItinConfirmationTracking;
import com.expedia.bookings.itin.confirmation.utils.ItinConfirmationRepository;
import com.expedia.bookings.itin.tripstore.data.Destination;
import com.expedia.bookings.itin.tripstore.data.RegionId;
import com.expedia.bookings.itin.tripstore.data.TripFolder;
import com.expedia.bookings.platformfeatures.featureconfig.BaseFeatureConfigurationInterface;
import com.expedia.bookings.utils.Constants;
import kotlin.Metadata;
import kotlin.TuplesKt;
import kotlin.collections.C41076s;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.joda.time.format.DateTimeFormat;
import org.joda.time.format.DateTimeFormatter;

/* compiled from: LxConfirmationCrossSellViewModelImpl.kt */
@Metadata(m122959d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001B1\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u000b¢\u0006\u0004\b\f\u0010\rJ\b\u0010\u0017\u001a\u00020\u0018H\u0016J\u0010\u0010\u0019\u001a\u00020\u00112\u0006\u0010\u000e\u001a\u00020\u000fH\u0002R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u000e\u001a\u0004\u0018\u00010\u000fX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0011X\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\u0012\u001a\u00020\u0011X\u0096\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0013\u0010\u0014\"\u0004\b\u0015\u0010\u0016¨\u0006\u001a"}, m122960d2 = {"Lcom/expedia/bookings/itin/confirmation/lx/LxConfirmationCrossSellViewModelImpl;", "Lcom/expedia/bookings/itin/confirmation/lx/LxConfirmationCrossSellViewModel;", "repository", "Lcom/expedia/bookings/itin/confirmation/utils/ItinConfirmationRepository;", "stringSource", "Lcom/expedia/bookings/androidcommon/utils/stringFetcher/StringSource;", "deepLinkHandlerUtil", "Lcom/expedia/bookings/deeplink/DeepLinkHandlerUtil;", "featureConfiguration", "Lcom/expedia/bookings/platformfeatures/featureconfig/BaseFeatureConfigurationInterface;", "confirmationTracking", "Lcom/expedia/bookings/itin/confirmation/tracking/ItinConfirmationTracking;", "<init>", "(Lcom/expedia/bookings/itin/confirmation/utils/ItinConfirmationRepository;Lcom/expedia/bookings/androidcommon/utils/stringFetcher/StringSource;Lcom/expedia/bookings/deeplink/DeepLinkHandlerUtil;Lcom/expedia/bookings/platformfeatures/featureconfig/BaseFeatureConfigurationInterface;Lcom/expedia/bookings/itin/confirmation/tracking/ItinConfirmationTracking;)V", "folder", "Lcom/expedia/bookings/itin/tripstore/data/TripFolder;", "cityName", "", "lxCrossSellText", "getLxCrossSellText", "()Ljava/lang/String;", "setLxCrossSellText", "(Ljava/lang/String;)V", "goToLxSearchResults", "", "buildLxSearchResultsDeeplink", "trips_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final class LxConfirmationCrossSellViewModelImpl implements LxConfirmationCrossSellViewModel {
    public static final int $stable = 8;

    @NotNull
    private final String cityName;

    @NotNull
    private final ItinConfirmationTracking confirmationTracking;

    @NotNull
    private final DeepLinkHandlerUtil deepLinkHandlerUtil;

    @NotNull
    private final BaseFeatureConfigurationInterface featureConfiguration;
    private final TripFolder folder;

    @NotNull
    private String lxCrossSellText;

    public LxConfirmationCrossSellViewModelImpl(@NotNull ItinConfirmationRepository repository, @NotNull StringSource stringSource, @NotNull DeepLinkHandlerUtil deepLinkHandlerUtil, @NotNull BaseFeatureConfigurationInterface featureConfiguration, @NotNull ItinConfirmationTracking confirmationTracking) {
        Destination destination;
        Intrinsics.checkNotNullParameter(repository, "repository");
        Intrinsics.checkNotNullParameter(stringSource, "stringSource");
        Intrinsics.checkNotNullParameter(deepLinkHandlerUtil, "deepLinkHandlerUtil");
        Intrinsics.checkNotNullParameter(featureConfiguration, "featureConfiguration");
        Intrinsics.checkNotNullParameter(confirmationTracking, "confirmationTracking");
        this.deepLinkHandlerUtil = deepLinkHandlerUtil;
        this.featureConfiguration = featureConfiguration;
        this.confirmationTracking = confirmationTracking;
        TripFolder folder = repository.getFolder();
        this.folder = folder;
        String destinationName = (folder == null || (destination = folder.getDestination()) == null) ? null : destination.getDestinationName();
        destinationName = destinationName == null ? "" : destinationName;
        this.cityName = destinationName;
        this.lxCrossSellText = destinationName.length() > 0 ? stringSource.fetchWithPhrase(C9867R.string.itin_lx_confirmation_cross_sell_text_TEMPLATE, C41076s.m123584f(TuplesKt.m122991a("city", destinationName))) : stringSource.fetch(C9867R.string.itin_lx_confirmation_cross_sell_text_fallback);
    }

    private final String buildLxSearchResultsDeeplink(TripFolder folder) {
        RegionId regionId;
        DateTimeFormatter dateTimeFormatterForPattern = DateTimeFormat.forPattern("yyyy-MM-dd");
        String string = folder.getStartTime().toString(dateTimeFormatterForPattern);
        String string2 = folder.getEndTime().toString(dateTimeFormatterForPattern);
        Destination destination = folder.getDestination();
        String gaiaId = null;
        String destinationName = destination != null ? destination.getDestinationName() : null;
        if (destinationName == null) {
            destinationName = "";
        }
        Destination destination2 = folder.getDestination();
        if (destination2 != null && (regionId = destination2.getRegionId()) != null) {
            gaiaId = regionId.getGaiaId();
        }
        String str = gaiaId != null ? gaiaId : "";
        return this.featureConfiguration.getDeeplinkScheme() + "://activitySearch?startDate=" + string + "&endDate=" + string2 + "&location=" + destinationName + "&rid=" + str;
    }

    @Override // com.expedia.bookings.itin.confirmation.p078lx.LxConfirmationCrossSellViewModel
    @NotNull
    public String getLxCrossSellText() {
        return this.lxCrossSellText;
    }

    @Override // com.expedia.bookings.itin.confirmation.p078lx.LxConfirmationCrossSellViewModel
    public void goToLxSearchResults() {
        TripFolder tripFolder = this.folder;
        if (tripFolder != null) {
            String deeplinkScheme = this.featureConfiguration.getDeeplinkScheme();
            if (this.cityName.length() > 0) {
                DeepLinkHandlerUtil.parseAndRouteDeeplink$default(this.deepLinkHandlerUtil, deeplinkScheme, buildLxSearchResultsDeeplink(tripFolder), null, false, null, false, 44, null);
            } else {
                DeepLinkHandlerUtil.parseAndRouteDeeplink$default(this.deepLinkHandlerUtil, deeplinkScheme, deeplinkScheme + ":" + Constants.LX_SEARCH_FORM_DEEPLINK, null, false, null, false, 44, null);
            }
            this.confirmationTracking.trackLxCrossSellClick();
        }
    }

    @Override // com.expedia.bookings.itin.confirmation.p078lx.LxConfirmationCrossSellViewModel
    public void setLxCrossSellText(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.lxCrossSellText = str;
    }
}
