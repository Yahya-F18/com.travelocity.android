package com.expedia.bookings.itin.confirmation.flight.factory;

import com.expedia.bookings.data.tnl.TnLMVTValue;
import com.expedia.bookings.itin.confirmation.pricingRewards.ItinConfirmationPricingRewardsLinkViewModel;
import com.expedia.bookings.itin.confirmation.timingInfo.ItinConfirmationTimingInfoViewModel;
import com.expedia.bookings.itin.confirmation.tracking.ItinConfirmationTracking;
import com.expedia.bookings.itin.confirmation.utils.ItinConfirmationRepository;
import com.expedia.bookings.itin.helpers.TripsFeatureEligibilityChecker;
import com.expedia.bookings.itin.triplist.tripfolderoverview.banner.ImageChevronBannerViewModel;
import com.expedia.bookings.itin.tripstore.data.AttachCard;
import com.expedia.bookings.itin.tripstore.data.AttachCardAction;
import com.expedia.bookings.itin.tripstore.data.AttachCardContent;
import com.expedia.bookings.itin.tripstore.data.AttachCardTemplate;
import com.expedia.bookings.itin.tripstore.data.AttachCardTemplateActionType;
import com.expedia.bookings.itin.tripstore.data.Itin;
import com.expedia.bookings.itin.tripstore.data.ItinFlight;
import com.expedia.bookings.itin.tripstore.data.ItinLeg;
import com.expedia.bookings.itin.tripstore.data.TripFolder;
import com.expedia.bookings.tnl.TnLEvaluator;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.C41063f;
import kotlin.jvm.JvmSuppressWildcards;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* compiled from: FlightItinConfirmationViewModelFactoryImpl.kt */
@Metadata(m122959d1 = {"\u0000d\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0010\u0000\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001By\b\u0007\u0012\u0018\u0010\u0002\u001a\u0014\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u0003\u0012\u001a\u0010\u0007\u001a\u0016\u0012\u0004\u0012\u00020\b\u0012\u0006\u0012\u0004\u0018\u00010\t\u0012\u0004\u0012\u00020\n0\u0003\u0012\u0018\u0010\u000b\u001a\u0014\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u000e0\u0003\u0012\u0006\u0010\u000f\u001a\u00020\u0010\u0012\u0006\u0010\u0011\u001a\u00020\u0012\u0012\u0006\u0010\u0013\u001a\u00020\u0014\u0012\u0006\u0010\u0015\u001a\u00020\u0016¢\u0006\u0004\b\u0017\u0010\u0018J$\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u001b0\u001a2\u0006\u0010\u001c\u001a\u00020\b2\f\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u00040\u001aH\u0016J\u001a\u0010!\u001a\u0004\u0018\u00010\u000e2\u000e\u0010\"\u001a\n\u0012\u0004\u0012\u00020#\u0018\u00010\u001aH\u0002R \u0010\u0002\u001a\u0014\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\"\u0010\u0007\u001a\u0016\u0012\u0004\u0012\u00020\b\u0012\u0006\u0012\u0004\u0018\u00010\t\u0012\u0004\u0012\u00020\n0\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R \u0010\u000b\u001a\u0014\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u000e0\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0010X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0012X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\u0014X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0015\u001a\u00020\u0016X\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\u001e\u001a\u0004\u0018\u00010\u000e8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u001f\u0010 ¨\u0006$"}, m122960d2 = {"Lcom/expedia/bookings/itin/confirmation/flight/factory/FlightItinConfirmationViewModelFactoryImpl;", "Lcom/expedia/bookings/itin/confirmation/flight/factory/FlightItinConfirmationViewModelFactory;", "timingInfoViewModelFactory", "Lkotlin/Function2;", "Lcom/expedia/bookings/itin/tripstore/data/ItinFlight;", "", "Lcom/expedia/bookings/itin/confirmation/timingInfo/ItinConfirmationTimingInfoViewModel;", "pricingRewardsLinkViewModelFactory", "Lcom/expedia/bookings/itin/tripstore/data/Itin;", "", "Lcom/expedia/bookings/itin/confirmation/pricingRewards/ItinConfirmationPricingRewardsLinkViewModel;", "airAttachBannerViewModelFactory", "Lcom/expedia/bookings/itin/tripstore/data/AttachCardContent;", "Lcom/expedia/bookings/itin/tripstore/data/AttachCardAction;", "Lcom/expedia/bookings/itin/triplist/tripfolderoverview/banner/ImageChevronBannerViewModel;", "eligibilityChecker", "Lcom/expedia/bookings/itin/helpers/TripsFeatureEligibilityChecker;", "confirmationTracking", "Lcom/expedia/bookings/itin/confirmation/tracking/ItinConfirmationTracking;", "repository", "Lcom/expedia/bookings/itin/confirmation/utils/ItinConfirmationRepository;", "tnlEvaluator", "Lcom/expedia/bookings/tnl/TnLEvaluator;", "<init>", "(Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lcom/expedia/bookings/itin/helpers/TripsFeatureEligibilityChecker;Lcom/expedia/bookings/itin/confirmation/tracking/ItinConfirmationTracking;Lcom/expedia/bookings/itin/confirmation/utils/ItinConfirmationRepository;Lcom/expedia/bookings/tnl/TnLEvaluator;)V", "getFlightProductInfoViewModels", "", "", "itin", "flights", "airAttachBannerViewModel", "getAirAttachBannerViewModel", "()Lcom/expedia/bookings/itin/triplist/tripfolderoverview/banner/ImageChevronBannerViewModel;", "getBannerViewModel", "attachCards", "Lcom/expedia/bookings/itin/tripstore/data/AttachCard;", "trips_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@JvmSuppressWildcards
@SourceDebugExtension
/* loaded from: classes4.dex */
public final class FlightItinConfirmationViewModelFactoryImpl implements FlightItinConfirmationViewModelFactory {
    public static final int $stable = 8;

    @NotNull
    private final Function2<AttachCardContent, AttachCardAction, ImageChevronBannerViewModel> airAttachBannerViewModelFactory;

    @NotNull
    private final ItinConfirmationTracking confirmationTracking;

    @NotNull
    private final TripsFeatureEligibilityChecker eligibilityChecker;

    @NotNull
    private final Function2<Itin, String, ItinConfirmationPricingRewardsLinkViewModel> pricingRewardsLinkViewModelFactory;

    @NotNull
    private final ItinConfirmationRepository repository;

    @NotNull
    private final Function2<ItinFlight, Integer, ItinConfirmationTimingInfoViewModel> timingInfoViewModelFactory;

    @NotNull
    private final TnLEvaluator tnlEvaluator;

    public FlightItinConfirmationViewModelFactoryImpl(@NotNull Function2<ItinFlight, Integer, ItinConfirmationTimingInfoViewModel> timingInfoViewModelFactory, @NotNull Function2<Itin, String, ItinConfirmationPricingRewardsLinkViewModel> pricingRewardsLinkViewModelFactory, @NotNull Function2<AttachCardContent, AttachCardAction, ImageChevronBannerViewModel> airAttachBannerViewModelFactory, @NotNull TripsFeatureEligibilityChecker eligibilityChecker, @NotNull ItinConfirmationTracking confirmationTracking, @NotNull ItinConfirmationRepository repository, @NotNull TnLEvaluator tnlEvaluator) {
        Intrinsics.checkNotNullParameter(timingInfoViewModelFactory, "timingInfoViewModelFactory");
        Intrinsics.checkNotNullParameter(pricingRewardsLinkViewModelFactory, "pricingRewardsLinkViewModelFactory");
        Intrinsics.checkNotNullParameter(airAttachBannerViewModelFactory, "airAttachBannerViewModelFactory");
        Intrinsics.checkNotNullParameter(eligibilityChecker, "eligibilityChecker");
        Intrinsics.checkNotNullParameter(confirmationTracking, "confirmationTracking");
        Intrinsics.checkNotNullParameter(repository, "repository");
        Intrinsics.checkNotNullParameter(tnlEvaluator, "tnlEvaluator");
        this.timingInfoViewModelFactory = timingInfoViewModelFactory;
        this.pricingRewardsLinkViewModelFactory = pricingRewardsLinkViewModelFactory;
        this.airAttachBannerViewModelFactory = airAttachBannerViewModelFactory;
        this.eligibilityChecker = eligibilityChecker;
        this.confirmationTracking = confirmationTracking;
        this.repository = repository;
        this.tnlEvaluator = tnlEvaluator;
    }

    private final ImageChevronBannerViewModel getBannerViewModel(List<AttachCard> attachCards) {
        Object next;
        List<AttachCardAction> actions;
        Object next2;
        if (attachCards != null) {
            Iterator<T> it = attachCards.iterator();
            while (true) {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
                if (((AttachCard) next).getTemplate() == AttachCardTemplate.IMG_CHEVRON) {
                    break;
                }
            }
            AttachCard attachCard = (AttachCard) next;
            if (attachCard != null && (actions = attachCard.getContent().getActions()) != null) {
                Iterator<T> it4 = actions.iterator();
                while (true) {
                    if (!it4.hasNext()) {
                        next2 = null;
                        break;
                    }
                    next2 = it4.next();
                    if (((AttachCardAction) next2).getType() == AttachCardTemplateActionType.BANNER) {
                        break;
                    }
                }
                AttachCardAction attachCardAction = (AttachCardAction) next2;
                if (attachCardAction != null) {
                    return this.airAttachBannerViewModelFactory.invoke(attachCard.getContent(), attachCardAction);
                }
            }
        }
        return null;
    }

    @Override // com.expedia.bookings.itin.confirmation.flight.factory.FlightItinConfirmationViewModelFactory
    public ImageChevronBannerViewModel getAirAttachBannerViewModel() {
        TripFolder folder = this.repository.getFolder();
        if (folder == null || !TripsFeatureEligibilityChecker.DefaultImpls.isEligibleForHotelAttachCard$default(this.eligibilityChecker, folder, null, 2, null) || !TnLEvaluator.DefaultImpls.isControl$default(this.tnlEvaluator, TnLMVTValue.TRIPS_ATTACH_SAVINGS_CONFIRMATION_TEST, false, 2, null)) {
            return null;
        }
        this.confirmationTracking.trackAirAttachEligible();
        return getBannerViewModel(folder.getAttachCards());
    }

    @Override // com.expedia.bookings.itin.confirmation.flight.factory.FlightItinConfirmationViewModelFactory
    @NotNull
    public List<Object> getFlightProductInfoViewModels(@NotNull Itin itin, @NotNull List<ItinFlight> flights) {
        Intrinsics.checkNotNullParameter(itin, "itin");
        Intrinsics.checkNotNullParameter(flights, "flights");
        ArrayList arrayList = new ArrayList();
        for (ItinFlight itinFlight : flights) {
            List<ItinLeg> legs = itinFlight.getLegs();
            List<ItinLeg> list = legs;
            if (list != null && !list.isEmpty()) {
                int i14 = 0;
                for (Object obj : legs) {
                    int i15 = i14 + 1;
                    if (i14 < 0) {
                        C41063f.m123537x();
                    }
                    arrayList.add(this.timingInfoViewModelFactory.invoke(itinFlight, Integer.valueOf(i14)));
                    i14 = i15;
                }
                arrayList.add(this.pricingRewardsLinkViewModelFactory.invoke(itin, itinFlight.getUniqueID()));
            }
        }
        return arrayList;
    }
}
