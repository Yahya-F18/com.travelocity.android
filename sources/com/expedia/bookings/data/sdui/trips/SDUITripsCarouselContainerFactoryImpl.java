package com.expedia.bookings.data.sdui.trips;

import com.expedia.bookings.data.sdui.SDUIImpressionAnalytics;
import com.expedia.bookings.data.sdui.SDUIImpressionAnalyticsFactory;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import s30.ClientSideImpressionAnalytics;
import s30.TripsCarouselContainer;
import s30.TripsCarouselSubHeader;
import s30.TripsImageTopCard;
import s30.TripsSlimCard;

/* compiled from: SDUITripsCarouselContainerFactory.kt */
@Metadata(m122959d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u00002\u00020\u0001B)\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\fH\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0011R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0012R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\u0013R\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u0014¨\u0006\u0015"}, m122960d2 = {"Lcom/expedia/bookings/data/sdui/trips/SDUITripsCarouselContainerFactoryImpl;", "Lcom/expedia/bookings/data/sdui/trips/SDUITripsCarouselContainerFactory;", "Lcom/expedia/bookings/data/sdui/trips/SDUITripsImageTopCardFactory;", "imageTopCardFactory", "Lcom/expedia/bookings/data/sdui/trips/SDUITripsSlimCardFactory;", "slimCardFactory", "Lcom/expedia/bookings/data/sdui/trips/SDUITripsCarouselSubHeadingFactory;", "carouselSubHeadingFactory", "Lcom/expedia/bookings/data/sdui/SDUIImpressionAnalyticsFactory;", "impressionAnalyticsFactory", "<init>", "(Lcom/expedia/bookings/data/sdui/trips/SDUITripsImageTopCardFactory;Lcom/expedia/bookings/data/sdui/trips/SDUITripsSlimCardFactory;Lcom/expedia/bookings/data/sdui/trips/SDUITripsCarouselSubHeadingFactory;Lcom/expedia/bookings/data/sdui/SDUIImpressionAnalyticsFactory;)V", "Ls30/e4;", "carousel", "Lcom/expedia/bookings/data/sdui/trips/SDUICarouselContainer;", "create", "(Ls30/e4;)Lcom/expedia/bookings/data/sdui/trips/SDUICarouselContainer;", "Lcom/expedia/bookings/data/sdui/trips/SDUITripsImageTopCardFactory;", "Lcom/expedia/bookings/data/sdui/trips/SDUITripsSlimCardFactory;", "Lcom/expedia/bookings/data/sdui/trips/SDUITripsCarouselSubHeadingFactory;", "Lcom/expedia/bookings/data/sdui/SDUIImpressionAnalyticsFactory;", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes4.dex */
public final class SDUITripsCarouselContainerFactoryImpl implements SDUITripsCarouselContainerFactory {

    @NotNull
    private final SDUITripsCarouselSubHeadingFactory carouselSubHeadingFactory;

    @NotNull
    private final SDUITripsImageTopCardFactory imageTopCardFactory;

    @NotNull
    private final SDUIImpressionAnalyticsFactory impressionAnalyticsFactory;

    @NotNull
    private final SDUITripsSlimCardFactory slimCardFactory;

    public SDUITripsCarouselContainerFactoryImpl(@NotNull SDUITripsImageTopCardFactory imageTopCardFactory, @NotNull SDUITripsSlimCardFactory slimCardFactory, @NotNull SDUITripsCarouselSubHeadingFactory carouselSubHeadingFactory, @NotNull SDUIImpressionAnalyticsFactory impressionAnalyticsFactory) {
        Intrinsics.checkNotNullParameter(imageTopCardFactory, "imageTopCardFactory");
        Intrinsics.checkNotNullParameter(slimCardFactory, "slimCardFactory");
        Intrinsics.checkNotNullParameter(carouselSubHeadingFactory, "carouselSubHeadingFactory");
        Intrinsics.checkNotNullParameter(impressionAnalyticsFactory, "impressionAnalyticsFactory");
        this.imageTopCardFactory = imageTopCardFactory;
        this.slimCardFactory = slimCardFactory;
        this.carouselSubHeadingFactory = carouselSubHeadingFactory;
        this.impressionAnalyticsFactory = impressionAnalyticsFactory;
    }

    @Override // com.expedia.bookings.data.sdui.trips.SDUITripsCarouselContainerFactory
    @NotNull
    public SDUICarouselContainer create(@NotNull TripsCarouselContainer carousel) {
        ClientSideImpressionAnalytics clientSideImpressionAnalytics;
        SDUITripsCard sDUITripsCardCreate;
        TripsCarouselSubHeader tripsCarouselSubHeader;
        Intrinsics.checkNotNullParameter(carousel, "carousel");
        String heading = carousel.getHeading();
        TripsCarouselContainer.Subheading subheading = carousel.getSubheading();
        SDUIImpressionAnalytics sDUIImpressionAnalyticsCreate = null;
        SDUICarouselSubHeader sDUICarouselSubHeaderCreate = (subheading == null || (tripsCarouselSubHeader = subheading.getTripsCarouselSubHeader()) == null) ? null : this.carouselSubHeadingFactory.create(tripsCarouselSubHeader);
        List<TripsCarouselContainer.Element> listM210949a = carousel.m210949a();
        ArrayList arrayList = new ArrayList();
        for (TripsCarouselContainer.Element element : listM210949a) {
            TripsImageTopCard tripsImageTopCard = element.getTripsImageTopCard();
            if (tripsImageTopCard == null || (sDUITripsCardCreate = this.imageTopCardFactory.create(tripsImageTopCard)) == null) {
                TripsSlimCard tripsSlimCard = element.getTripsSlimCard();
                sDUITripsCardCreate = tripsSlimCard != null ? this.slimCardFactory.create(tripsSlimCard) : null;
            }
            if (sDUITripsCardCreate != null) {
                arrayList.add(sDUITripsCardCreate);
            }
        }
        TripsCarouselContainer.ImpressionTracking impressionTracking = carousel.getImpressionTracking();
        if (impressionTracking != null && (clientSideImpressionAnalytics = impressionTracking.getClientSideImpressionAnalytics()) != null) {
            sDUIImpressionAnalyticsCreate = this.impressionAnalyticsFactory.create(clientSideImpressionAnalytics);
        }
        return new SDUICarouselContainer(heading, sDUICarouselSubHeaderCreate, arrayList, sDUIImpressionAnalyticsCreate);
    }
}
