package com.expedia.bookings.data.sdui.trips;

import com.expedia.cars.utils.ReqResponseLog;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.C41063f;
import kotlin.collections.C41064g;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import p703wg.RecentCarouselSearchesQuery;
import p775yg.TripsRecentSearchesCarouselResponseSuccess;
import s30.TripsCarouselContainer;
import s30.TripsSlimCard;

/* compiled from: SDUITripsRecentSearchesCarouselFactory.kt */
@Metadata(m122959d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\t\u0010\nR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u000b¨\u0006\f"}, m122960d2 = {"Lcom/expedia/bookings/data/sdui/trips/SDUITripsRecentSearchesCarouselFactoryImpl;", "Lcom/expedia/bookings/data/sdui/trips/SDUITripsRecentSearchesCarouselFactory;", "Lcom/expedia/bookings/data/sdui/trips/SDUITripsSlimCardFactory;", "sduiTripsSlimCardFactory", "<init>", "(Lcom/expedia/bookings/data/sdui/trips/SDUITripsSlimCardFactory;)V", "Lwg/v$c;", ReqResponseLog.KEY_RESPONSE, "Lcom/expedia/bookings/data/sdui/trips/SDUITripsRecentSearches;", "createRecentSearchesCarousel", "(Lwg/v$c;)Lcom/expedia/bookings/data/sdui/trips/SDUITripsRecentSearches;", "Lcom/expedia/bookings/data/sdui/trips/SDUITripsSlimCardFactory;", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes4.dex */
public final class SDUITripsRecentSearchesCarouselFactoryImpl implements SDUITripsRecentSearchesCarouselFactory {

    @NotNull
    private final SDUITripsSlimCardFactory sduiTripsSlimCardFactory;

    public SDUITripsRecentSearchesCarouselFactoryImpl(@NotNull SDUITripsSlimCardFactory sduiTripsSlimCardFactory) {
        Intrinsics.checkNotNullParameter(sduiTripsSlimCardFactory, "sduiTripsSlimCardFactory");
        this.sduiTripsSlimCardFactory = sduiTripsSlimCardFactory;
    }

    @Override // com.expedia.bookings.data.sdui.trips.SDUITripsRecentSearchesCarouselFactory
    @NotNull
    public SDUITripsRecentSearches createRecentSearchesCarousel(@NotNull RecentCarouselSearchesQuery.RecentSearches response) {
        Intrinsics.checkNotNullParameter(response, "response");
        TripsRecentSearchesCarouselResponseSuccess tripsRecentSearchesCarouselResponseSuccess = response.getTripsRecentSearchesCarouselResponseSuccess();
        TripsRecentSearchesCarouselResponseSuccess.Carousel carousel = tripsRecentSearchesCarouselResponseSuccess != null ? tripsRecentSearchesCarouselResponseSuccess.getCarousel() : null;
        if (carousel == null) {
            throw new IllegalArgumentException("Must be either Success or Error State");
        }
        TripsRecentSearchesCarouselResponseSuccess tripsRecentSearchesCarouselResponseSuccess2 = response.getTripsRecentSearchesCarouselResponseSuccess();
        String heading = tripsRecentSearchesCarouselResponseSuccess2 != null ? tripsRecentSearchesCarouselResponseSuccess2.getHeading() : null;
        if (heading == null) {
            heading = "";
        }
        List listM123527n = C41063f.m123527n();
        List<TripsCarouselContainer.Element> listM210949a = carousel.getTripsCarouselContainer().m210949a();
        ArrayList arrayList = new ArrayList(C41064g.m123540y(listM210949a, 10));
        for (TripsCarouselContainer.Element element : listM210949a) {
            SDUITripsSlimCardFactory sDUITripsSlimCardFactory = this.sduiTripsSlimCardFactory;
            TripsSlimCard tripsSlimCard = element.getTripsSlimCard();
            Intrinsics.m123812g(tripsSlimCard);
            arrayList.add(sDUITripsSlimCardFactory.create(tripsSlimCard));
        }
        return new SDUITripsRecentSearchesSuccess(heading, listM123527n, arrayList);
    }
}
