package z22;

import as.FlightAmenitiesFragment;
import as.FlightMediaItemfragment;
import as.FlightSeatDetailsDialogFragment;
import as.FlightsDialogSpannableToolbarFragment;
import as.FlightsExpandableBottomSheetFragment;
import as.FlightsExperienceActionButtonFragment;
import as.FlightsIconFragment;
import as.FlightsInfoMessagingPresentationFragment;
import as.FlightsSeatCarouselFragment;
import as.FlightsSeatCellDetailsLoadedFragment;
import as.FlightsSeatDetailsDialogFragment;
import as.FlightsSeatDetailsDialogSheetFragment;
import as.FlightsSeatFeaturesFragment;
import as.FlightsSeatImagesFragment;
import as.FlightsSpannableDialogFragment;
import as.FlightsToolbarActionItemFragment;
import as.ImageFragment;
import com.bex.graphqlmodels.egds.fragment.Icon;
import com.eg.sharedui.NoTestCoverageGenerated;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import ge.EgdsIconText;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import ke.ClientSideAnalytics;
import kotlin.Metadata;
import kotlin.collections.C41064g;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import md0.vd2;
import md0.vh1;
import md0.vr0;
import o62.C57030a;
import org.jetbrains.annotations.NotNull;
import p415lq.ClientSideAnalyticsFragment;
import p786yr.AndroidSeatCellDetailsLoadedQuery;
import ro.AndroidFlightsAncillarySummaryLoadingQuery;

/* compiled from: SeatDetailsUtils.kt */
@NoTestCoverageGenerated
@Metadata(m122959d1 = {"\u0000|\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\u001a\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0001*\u00020\u0000¢\u0006\u0004\b\u0002\u0010\u0003\u001a\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0001*\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006\u001a\u0013\u0010\b\u001a\u0004\u0018\u00010\u0007*\u00020\u0000¢\u0006\u0004\b\b\u0010\t\u001a\u0013\u0010\f\u001a\u00020\u000b*\u00020\nH\u0000¢\u0006\u0004\b\f\u0010\r\u001a\u0013\u0010\u000e\u001a\u0004\u0018\u00010\u0007*\u00020\u0004¢\u0006\u0004\b\u000e\u0010\u000f\u001a\u0013\u0010\u0011\u001a\u0004\u0018\u00010\u0010*\u00020\u0007¢\u0006\u0004\b\u0011\u0010\u0012\u001a\u0011\u0010\u0014\u001a\u00020\u0013*\u00020\u0010¢\u0006\u0004\b\u0014\u0010\u0015\u001a\u0013\u0010\u0016\u001a\u0004\u0018\u00010\u0010*\u00020\u0007¢\u0006\u0004\b\u0016\u0010\u0012\u001a\u0011\u0010\u0018\u001a\u00020\u0013*\u00020\u0017¢\u0006\u0004\b\u0018\u0010\u0019\u001a\u0011\u0010\u001b\u001a\u00020\u0013*\u00020\u001a¢\u0006\u0004\b\u001b\u0010\u001c\u001a\u0019\u0010\u001f\u001a\n\u0012\u0004\u0012\u00020\u001e\u0018\u00010\u001d*\u00020\u0000¢\u0006\u0004\b\u001f\u0010 \u001a\u001b\u0010!\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0013\u0018\u00010\u001d*\u00020\u0000¢\u0006\u0004\b!\u0010 \u001a\u0013\u0010#\u001a\u0004\u0018\u00010\"*\u00020\u0000¢\u0006\u0004\b#\u0010$\u001a\u0013\u0010&\u001a\u0004\u0018\u00010%*\u00020\u0000¢\u0006\u0004\b&\u0010'\u001a\u0011\u0010*\u001a\u00020)*\u00020(¢\u0006\u0004\b*\u0010+\u001a\u0015\u0010.\u001a\u0004\u0018\u00010-*\u0004\u0018\u00010,¢\u0006\u0004\b.\u0010/\u001a\u0017\u00100\u001a\u0004\u0018\u00010\u000b*\u0004\u0018\u00010\u0000H\u0000¢\u0006\u0004\b0\u00101\u001a\u0017\u00102\u001a\u0004\u0018\u00010\u000b*\u0004\u0018\u00010\u0000H\u0000¢\u0006\u0004\b2\u00101¨\u00063"}, m122960d2 = {"Lyr/a$d;", "Las/t0;", "n", "(Lyr/a$d;)Las/t0;", "Lro/b$t;", "m", "(Lro/b$t;)Las/t0;", "Las/q0;", "p", "(Lyr/a$d;)Las/q0;", "Lro/b$g;", "Lz22/g0;", PhoneLaunchActivity.TAG, "(Lro/b$g;)Lz22/g0;", "o", "(Lro/b$t;)Las/q0;", "Las/q0$a;", "g", "(Las/q0;)Las/q0$a;", "Lke/l;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Las/q0$a;)Lke/l;", "d", "Las/t0$a;", "q", "(Las/t0$a;)Lke/l;", "Las/t0$b;", "r", "(Las/t0$b;)Lke/l;", "", "Las/n2$a;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Lyr/a$d;)Ljava/util/List;", "b", "Las/b4;", "l", "(Lyr/a$d;)Las/b4;", "Las/e0;", "j", "(Lyr/a$d;)Las/e0;", "Las/d1;", "Lge/l4$a;", "h", "(Las/d1;)Lge/l4$a;", "Las/n2$c;", "Las/b6;", "i", "(Las/n2$c;)Las/b6;", "e", "(Lyr/a$d;)Lz22/g0;", "k", "flights_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: z22.h0 */
/* loaded from: classes19.dex */
public final class C86660h0 {
    @NotNull
    /* renamed from: a */
    public static final ClientSideAnalytics m272038a(@NotNull FlightsDialogSpannableToolbarFragment.Action action) {
        ClientSideAnalyticsFragment clientSideAnalyticsFragment;
        ClientSideAnalyticsFragment clientSideAnalyticsFragment2;
        Intrinsics.checkNotNullParameter(action, "<this>");
        FlightsToolbarActionItemFragment.Analytics analytics = action.getFlightsToolbarActionItemFragment().getAnalytics();
        String referrerId = null;
        String linkName = (analytics == null || (clientSideAnalyticsFragment2 = analytics.getClientSideAnalyticsFragment()) == null) ? null : clientSideAnalyticsFragment2.getLinkName();
        if (linkName == null) {
            linkName = "";
        }
        FlightsToolbarActionItemFragment.Analytics analytics2 = action.getFlightsToolbarActionItemFragment().getAnalytics();
        if (analytics2 != null && (clientSideAnalyticsFragment = analytics2.getClientSideAnalyticsFragment()) != null) {
            referrerId = clientSideAnalyticsFragment.getReferrerId();
        }
        return new ClientSideAnalytics(linkName, referrerId != null ? referrerId : "", vr0.f205000g);
    }

    /* renamed from: b */
    public static final List<ClientSideAnalytics> m272039b(@NotNull AndroidSeatCellDetailsLoadedQuery.SeatCellDetails seatCellDetails) {
        FlightsSeatCellDetailsLoadedFragment.Content content;
        FlightsSeatCellDetailsLoadedFragment.OnFlightsSeatAncillaryMediaContentSuccess onFlightsSeatAncillaryMediaContentSuccess;
        List<FlightsSeatCellDetailsLoadedFragment.DisplayAnalytic> listM24802b;
        Intrinsics.checkNotNullParameter(seatCellDetails, "<this>");
        FlightsSeatCellDetailsLoadedFragment flightsSeatCellDetailsLoadedFragment = seatCellDetails.getFlightsSeatCellDetailsLoadedFragment();
        if (flightsSeatCellDetailsLoadedFragment == null || (content = flightsSeatCellDetailsLoadedFragment.getContent()) == null || (onFlightsSeatAncillaryMediaContentSuccess = content.getOnFlightsSeatAncillaryMediaContentSuccess()) == null || (listM24802b = onFlightsSeatAncillaryMediaContentSuccess.m24802b()) == null) {
            return null;
        }
        List<FlightsSeatCellDetailsLoadedFragment.DisplayAnalytic> list = listM24802b;
        ArrayList arrayList = new ArrayList(C41064g.m123540y(list, 10));
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            ClientSideAnalyticsFragment clientSideAnalyticsFragment = ((FlightsSeatCellDetailsLoadedFragment.DisplayAnalytic) it.next()).getClientSideAnalyticsFragment();
            arrayList.add(new ClientSideAnalytics(clientSideAnalyticsFragment.getLinkName(), clientSideAnalyticsFragment.getReferrerId(), vr0.f205001h));
        }
        return arrayList;
    }

    /* renamed from: c */
    public static final List<FlightsSeatCarouselFragment.Item> m272040c(@NotNull AndroidSeatCellDetailsLoadedQuery.SeatCellDetails seatCellDetails) {
        FlightsSeatCellDetailsLoadedFragment.Content content;
        FlightsSeatCellDetailsLoadedFragment.OnFlightsSeatAncillaryMediaContentSuccess onFlightsSeatAncillaryMediaContentSuccess;
        FlightsSeatCellDetailsLoadedFragment.SeatImages seatImages;
        FlightsSeatImagesFragment flightsSeatImagesFragment;
        FlightsSeatImagesFragment.Images images;
        FlightsSeatCarouselFragment flightsSeatCarouselFragment;
        Intrinsics.checkNotNullParameter(seatCellDetails, "<this>");
        FlightsSeatCellDetailsLoadedFragment flightsSeatCellDetailsLoadedFragment = seatCellDetails.getFlightsSeatCellDetailsLoadedFragment();
        if (flightsSeatCellDetailsLoadedFragment == null || (content = flightsSeatCellDetailsLoadedFragment.getContent()) == null || (onFlightsSeatAncillaryMediaContentSuccess = content.getOnFlightsSeatAncillaryMediaContentSuccess()) == null || (seatImages = onFlightsSeatAncillaryMediaContentSuccess.getSeatImages()) == null || (flightsSeatImagesFragment = seatImages.getFlightsSeatImagesFragment()) == null || (images = flightsSeatImagesFragment.getImages()) == null || (flightsSeatCarouselFragment = images.getFlightsSeatCarouselFragment()) == null) {
            return null;
        }
        return flightsSeatCarouselFragment.m24667b();
    }

    /* renamed from: d */
    public static final FlightsDialogSpannableToolbarFragment.Action m272041d(@NotNull FlightsDialogSpannableToolbarFragment flightsDialogSpannableToolbarFragment) {
        Intrinsics.checkNotNullParameter(flightsDialogSpannableToolbarFragment, "<this>");
        List<FlightsDialogSpannableToolbarFragment.Action> listM24729a = flightsDialogSpannableToolbarFragment.m24729a();
        Object obj = null;
        if (listM24729a == null) {
            return null;
        }
        Iterator<T> it = listM24729a.iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            Object next = it.next();
            if (((FlightsDialogSpannableToolbarFragment.Action) next).getFlightsToolbarActionItemFragment().getNavigationType() == vd2.f204683g) {
                obj = next;
                break;
            }
        }
        return (FlightsDialogSpannableToolbarFragment.Action) obj;
    }

    /* renamed from: e */
    public static final SeatDetailsError m272042e(AndroidSeatCellDetailsLoadedQuery.SeatCellDetails seatCellDetails) {
        FlightsSeatCellDetailsLoadedFragment flightsSeatCellDetailsLoadedFragment;
        FlightsSeatCellDetailsLoadedFragment.Content content;
        FlightsSeatCellDetailsLoadedFragment.OnFlightsSeatAncillaryMediaContentSuccess onFlightsSeatAncillaryMediaContentSuccess;
        FlightsSeatCellDetailsLoadedFragment.MediaContentNotAvailable mediaContentNotAvailable;
        FlightsInfoMessagingPresentationFragment flightsInfoMessagingPresentationFragment;
        if (seatCellDetails == null || (flightsSeatCellDetailsLoadedFragment = seatCellDetails.getFlightsSeatCellDetailsLoadedFragment()) == null || (content = flightsSeatCellDetailsLoadedFragment.getContent()) == null || (onFlightsSeatAncillaryMediaContentSuccess = content.getOnFlightsSeatAncillaryMediaContentSuccess()) == null || (mediaContentNotAvailable = onFlightsSeatAncillaryMediaContentSuccess.getMediaContentNotAvailable()) == null || (flightsInfoMessagingPresentationFragment = mediaContentNotAvailable.getFlightsInfoMessagingPresentationFragment()) == null) {
            return null;
        }
        return new SeatDetailsError(flightsInfoMessagingPresentationFragment.getTitle(), flightsInfoMessagingPresentationFragment.getMessage(), flightsInfoMessagingPresentationFragment.getIcon().getFlightsIconFragment(), null, null);
    }

    @NotNull
    /* renamed from: f */
    public static final SeatDetailsError m272043f(@NotNull AndroidFlightsAncillarySummaryLoadingQuery.Error error) {
        ArrayList arrayList;
        Intrinsics.checkNotNullParameter(error, "<this>");
        List<AndroidFlightsAncillarySummaryLoadingQuery.DisplayAnalytic> listM206122a = error.getOnFlightsSeatAncillaryMediaContentError().m206122a();
        ArrayList arrayList2 = null;
        if (listM206122a != null) {
            List<AndroidFlightsAncillarySummaryLoadingQuery.DisplayAnalytic> list = listM206122a;
            ArrayList arrayList3 = new ArrayList(C41064g.m123540y(list, 10));
            for (AndroidFlightsAncillarySummaryLoadingQuery.DisplayAnalytic displayAnalytic : list) {
                arrayList3.add(new FlightsSeatCellDetailsLoadedFragment.DisplayAnalytic1(displayAnalytic.get__typename(), displayAnalytic.getClientSideAnalyticsFragment()));
            }
            arrayList = arrayList3;
        } else {
            arrayList = null;
        }
        FlightsSeatCellDetailsLoadedFragment.OnFlightsSeatAncillaryMediaContentError onFlightsSeatAncillaryMediaContentError = new FlightsSeatCellDetailsLoadedFragment.OnFlightsSeatAncillaryMediaContentError(arrayList, new FlightsSeatCellDetailsLoadedFragment.Icon(error.getOnFlightsSeatAncillaryMediaContentError().getIcon().get__typename(), error.getOnFlightsSeatAncillaryMediaContentError().getIcon().getFlightsIconFragment()), new FlightsSeatCellDetailsLoadedFragment.ReloadButton(error.getOnFlightsSeatAncillaryMediaContentError().getReloadButton().get__typename(), error.getOnFlightsSeatAncillaryMediaContentError().getReloadButton().getFlightsExperienceActionButtonFragment()), error.getOnFlightsSeatAncillaryMediaContentError().getSubText(), error.getOnFlightsSeatAncillaryMediaContentError().getText());
        String text = onFlightsSeatAncillaryMediaContentError.getText();
        String subText = onFlightsSeatAncillaryMediaContentError.getSubText();
        FlightsIconFragment flightsIconFragment = onFlightsSeatAncillaryMediaContentError.getIcon().getFlightsIconFragment();
        FlightsExperienceActionButtonFragment flightsExperienceActionButtonFragment = onFlightsSeatAncillaryMediaContentError.getReloadButton().getFlightsExperienceActionButtonFragment();
        List<FlightsSeatCellDetailsLoadedFragment.DisplayAnalytic1> listM24796a = onFlightsSeatAncillaryMediaContentError.m24796a();
        if (listM24796a != null) {
            List<FlightsSeatCellDetailsLoadedFragment.DisplayAnalytic1> list2 = listM24796a;
            arrayList2 = new ArrayList(C41064g.m123540y(list2, 10));
            Iterator<T> it = list2.iterator();
            while (it.hasNext()) {
                arrayList2.add(C57030a.m177845e(((FlightsSeatCellDetailsLoadedFragment.DisplayAnalytic1) it.next()).getClientSideAnalyticsFragment(), vr0.f205001h));
            }
        }
        return new SeatDetailsError(text, subText, flightsIconFragment, flightsExperienceActionButtonFragment, arrayList2);
    }

    /* renamed from: g */
    public static final FlightsDialogSpannableToolbarFragment.Action m272044g(@NotNull FlightsDialogSpannableToolbarFragment flightsDialogSpannableToolbarFragment) {
        Intrinsics.checkNotNullParameter(flightsDialogSpannableToolbarFragment, "<this>");
        List<FlightsDialogSpannableToolbarFragment.Action> listM24729a = flightsDialogSpannableToolbarFragment.m24729a();
        Object obj = null;
        if (listM24729a == null) {
            return null;
        }
        Iterator<T> it = listM24729a.iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            Object next = it.next();
            if (((FlightsDialogSpannableToolbarFragment.Action) next).getFlightsToolbarActionItemFragment().getNavigationType() == vd2.f204684h) {
                obj = next;
                break;
            }
        }
        return (FlightsDialogSpannableToolbarFragment.Action) obj;
    }

    @NotNull
    /* renamed from: h */
    public static final EgdsIconText.Icon m272045h(@NotNull FlightsIconFragment flightsIconFragment) {
        Intrinsics.checkNotNullParameter(flightsIconFragment, "<this>");
        return new EgdsIconText.Icon("", new Icon(flightsIconFragment.getId(), flightsIconFragment.getDescription(), flightsIconFragment.getSize(), flightsIconFragment.getToken(), flightsIconFragment.getTheme(), flightsIconFragment.getTitle(), vh1.STANDARD));
    }

    /* renamed from: i */
    public static final ImageFragment m272046i(FlightsSeatCarouselFragment.OnEGDSMediaCarouselItem onEGDSMediaCarouselItem) {
        FlightsSeatCarouselFragment.Media media;
        FlightMediaItemfragment flightMediaItemfragment;
        FlightMediaItemfragment.Media media2;
        if (onEGDSMediaCarouselItem == null || (media = onEGDSMediaCarouselItem.getMedia()) == null || (flightMediaItemfragment = media.getFlightMediaItemfragment()) == null || (media2 = flightMediaItemfragment.getMedia()) == null) {
            return null;
        }
        return media2.getImageFragment();
    }

    /* renamed from: j */
    public static final FlightAmenitiesFragment m272047j(@NotNull AndroidSeatCellDetailsLoadedQuery.SeatCellDetails seatCellDetails) {
        FlightsSeatCellDetailsLoadedFragment.Content content;
        FlightsSeatCellDetailsLoadedFragment.OnFlightsSeatAncillaryMediaContentSuccess onFlightsSeatAncillaryMediaContentSuccess;
        FlightsSeatCellDetailsLoadedFragment.AirplaneAmenities airplaneAmenities;
        Intrinsics.checkNotNullParameter(seatCellDetails, "<this>");
        FlightsSeatCellDetailsLoadedFragment flightsSeatCellDetailsLoadedFragment = seatCellDetails.getFlightsSeatCellDetailsLoadedFragment();
        if (flightsSeatCellDetailsLoadedFragment == null || (content = flightsSeatCellDetailsLoadedFragment.getContent()) == null || (onFlightsSeatAncillaryMediaContentSuccess = content.getOnFlightsSeatAncillaryMediaContentSuccess()) == null || (airplaneAmenities = onFlightsSeatAncillaryMediaContentSuccess.getAirplaneAmenities()) == null) {
            return null;
        }
        return airplaneAmenities.getFlightAmenitiesFragment();
    }

    /* renamed from: k */
    public static final SeatDetailsError m272048k(AndroidSeatCellDetailsLoadedQuery.SeatCellDetails seatCellDetails) {
        FlightsSeatCellDetailsLoadedFragment flightsSeatCellDetailsLoadedFragment;
        FlightsSeatCellDetailsLoadedFragment.Content content;
        FlightsSeatCellDetailsLoadedFragment.OnFlightsSeatAncillaryMediaContentError onFlightsSeatAncillaryMediaContentError;
        ArrayList arrayList;
        if (seatCellDetails == null || (flightsSeatCellDetailsLoadedFragment = seatCellDetails.getFlightsSeatCellDetailsLoadedFragment()) == null || (content = flightsSeatCellDetailsLoadedFragment.getContent()) == null || (onFlightsSeatAncillaryMediaContentError = content.getOnFlightsSeatAncillaryMediaContentError()) == null) {
            return m272042e(seatCellDetails);
        }
        String text = onFlightsSeatAncillaryMediaContentError.getText();
        String subText = onFlightsSeatAncillaryMediaContentError.getSubText();
        FlightsIconFragment flightsIconFragment = onFlightsSeatAncillaryMediaContentError.getIcon().getFlightsIconFragment();
        FlightsExperienceActionButtonFragment flightsExperienceActionButtonFragment = onFlightsSeatAncillaryMediaContentError.getReloadButton().getFlightsExperienceActionButtonFragment();
        List<FlightsSeatCellDetailsLoadedFragment.DisplayAnalytic1> listM24796a = onFlightsSeatAncillaryMediaContentError.m24796a();
        if (listM24796a != null) {
            List<FlightsSeatCellDetailsLoadedFragment.DisplayAnalytic1> list = listM24796a;
            arrayList = new ArrayList(C41064g.m123540y(list, 10));
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                arrayList.add(C57030a.m177845e(((FlightsSeatCellDetailsLoadedFragment.DisplayAnalytic1) it.next()).getClientSideAnalyticsFragment(), vr0.f205001h));
            }
        } else {
            arrayList = null;
        }
        return new SeatDetailsError(text, subText, flightsIconFragment, flightsExperienceActionButtonFragment, arrayList);
    }

    /* renamed from: l */
    public static final FlightsSeatFeaturesFragment m272049l(@NotNull AndroidSeatCellDetailsLoadedQuery.SeatCellDetails seatCellDetails) {
        FlightsSeatCellDetailsLoadedFragment.Content content;
        FlightsSeatCellDetailsLoadedFragment.OnFlightsSeatAncillaryMediaContentSuccess onFlightsSeatAncillaryMediaContentSuccess;
        FlightsSeatCellDetailsLoadedFragment.SeatFeatures seatFeatures;
        Intrinsics.checkNotNullParameter(seatCellDetails, "<this>");
        FlightsSeatCellDetailsLoadedFragment flightsSeatCellDetailsLoadedFragment = seatCellDetails.getFlightsSeatCellDetailsLoadedFragment();
        if (flightsSeatCellDetailsLoadedFragment == null || (content = flightsSeatCellDetailsLoadedFragment.getContent()) == null || (onFlightsSeatAncillaryMediaContentSuccess = content.getOnFlightsSeatAncillaryMediaContentSuccess()) == null || (seatFeatures = onFlightsSeatAncillaryMediaContentSuccess.getSeatFeatures()) == null) {
            return null;
        }
        return seatFeatures.getFlightsSeatFeaturesFragment();
    }

    /* renamed from: m */
    public static final FlightsExpandableBottomSheetFragment m272050m(@NotNull AndroidFlightsAncillarySummaryLoadingQuery.SeatDetailsWrapper1 seatDetailsWrapper1) {
        Intrinsics.checkNotNullParameter(seatDetailsWrapper1, "<this>");
        FlightsSeatDetailsDialogSheetFragment.SheetInfo sheetInfo = seatDetailsWrapper1.getFlightsSeatDetailsDialogSheetFragment().getSheetInfo();
        if (sheetInfo != null) {
            return sheetInfo.getFlightsExpandableBottomSheetFragment();
        }
        return null;
    }

    /* renamed from: n */
    public static final FlightsExpandableBottomSheetFragment m272051n(@NotNull AndroidSeatCellDetailsLoadedQuery.SeatCellDetails seatCellDetails) {
        FlightsSeatCellDetailsLoadedFragment.SeatDetailsWrapper seatDetailsWrapper;
        FlightsSeatDetailsDialogSheetFragment flightsSeatDetailsDialogSheetFragment;
        FlightsSeatDetailsDialogSheetFragment.SheetInfo sheetInfo;
        Intrinsics.checkNotNullParameter(seatCellDetails, "<this>");
        FlightsSeatCellDetailsLoadedFragment flightsSeatCellDetailsLoadedFragment = seatCellDetails.getFlightsSeatCellDetailsLoadedFragment();
        if (flightsSeatCellDetailsLoadedFragment == null || (seatDetailsWrapper = flightsSeatCellDetailsLoadedFragment.getSeatDetailsWrapper()) == null || (flightsSeatDetailsDialogSheetFragment = seatDetailsWrapper.getFlightsSeatDetailsDialogSheetFragment()) == null || (sheetInfo = flightsSeatDetailsDialogSheetFragment.getSheetInfo()) == null) {
            return null;
        }
        return sheetInfo.getFlightsExpandableBottomSheetFragment();
    }

    /* renamed from: o */
    public static final FlightsDialogSpannableToolbarFragment m272052o(@NotNull AndroidFlightsAncillarySummaryLoadingQuery.SeatDetailsWrapper1 seatDetailsWrapper1) {
        FlightsSpannableDialogFragment.Toolbar toolbar;
        Intrinsics.checkNotNullParameter(seatDetailsWrapper1, "<this>");
        FlightsSpannableDialogFragment flightsSpannableDialogFragment = seatDetailsWrapper1.getFlightsSeatDetailsDialogSheetFragment().getDialog().getFlightsSeatDetailsDialogFragment().getDialog().getFlightSeatDetailsDialogFragment().getFlightsSpannableDialogFragment();
        if (flightsSpannableDialogFragment == null || (toolbar = flightsSpannableDialogFragment.getToolbar()) == null) {
            return null;
        }
        return toolbar.getFlightsDialogSpannableToolbarFragment();
    }

    /* renamed from: p */
    public static final FlightsDialogSpannableToolbarFragment m272053p(@NotNull AndroidSeatCellDetailsLoadedQuery.SeatCellDetails seatCellDetails) {
        FlightsSeatCellDetailsLoadedFragment.SeatDetailsWrapper seatDetailsWrapper;
        FlightsSeatDetailsDialogSheetFragment flightsSeatDetailsDialogSheetFragment;
        FlightsSeatDetailsDialogSheetFragment.Dialog dialog;
        FlightsSeatDetailsDialogFragment flightsSeatDetailsDialogFragment;
        FlightsSeatDetailsDialogFragment.Dialog dialog2;
        FlightSeatDetailsDialogFragment flightSeatDetailsDialogFragment;
        FlightsSpannableDialogFragment flightsSpannableDialogFragment;
        FlightsSpannableDialogFragment.Toolbar toolbar;
        Intrinsics.checkNotNullParameter(seatCellDetails, "<this>");
        FlightsSeatCellDetailsLoadedFragment flightsSeatCellDetailsLoadedFragment = seatCellDetails.getFlightsSeatCellDetailsLoadedFragment();
        if (flightsSeatCellDetailsLoadedFragment == null || (seatDetailsWrapper = flightsSeatCellDetailsLoadedFragment.getSeatDetailsWrapper()) == null || (flightsSeatDetailsDialogSheetFragment = seatDetailsWrapper.getFlightsSeatDetailsDialogSheetFragment()) == null || (dialog = flightsSeatDetailsDialogSheetFragment.getDialog()) == null || (flightsSeatDetailsDialogFragment = dialog.getFlightsSeatDetailsDialogFragment()) == null || (dialog2 = flightsSeatDetailsDialogFragment.getDialog()) == null || (flightSeatDetailsDialogFragment = dialog2.getFlightSeatDetailsDialogFragment()) == null || (flightsSpannableDialogFragment = flightSeatDetailsDialogFragment.getFlightsSpannableDialogFragment()) == null || (toolbar = flightsSpannableDialogFragment.getToolbar()) == null) {
            return null;
        }
        return toolbar.getFlightsDialogSpannableToolbarFragment();
    }

    @NotNull
    /* renamed from: q */
    public static final ClientSideAnalytics m272054q(@NotNull FlightsExpandableBottomSheetFragment.CollapseAnalytics collapseAnalytics) {
        Intrinsics.checkNotNullParameter(collapseAnalytics, "<this>");
        return new ClientSideAnalytics(collapseAnalytics.getClientSideAnalyticsFragment().getLinkName(), collapseAnalytics.getClientSideAnalyticsFragment().getReferrerId(), vr0.f205001h);
    }

    @NotNull
    /* renamed from: r */
    public static final ClientSideAnalytics m272055r(@NotNull FlightsExpandableBottomSheetFragment.ExpandAnalytics expandAnalytics) {
        Intrinsics.checkNotNullParameter(expandAnalytics, "<this>");
        return new ClientSideAnalytics(expandAnalytics.getClientSideAnalyticsFragment().getLinkName(), expandAnalytics.getClientSideAnalyticsFragment().getReferrerId(), vr0.f205001h);
    }
}
