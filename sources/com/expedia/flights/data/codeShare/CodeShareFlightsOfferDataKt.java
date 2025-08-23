package com.expedia.flights.data.codeShare;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.C41063f;
import kotlin.collections.C41064g;
import kotlin.collections.C41077t;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import p676vo.CodeShareFlightsStandardOffer;
import p714wr.FlightsDetailsAndFaresPresentation;
import p714wr.FlightsStandardOffer;
import to.AndroidFlightsSearchCodeShareResultsQuery;
import uz2.AbstractC76863d;

/* compiled from: CodeShareFlightsOfferData.kt */
@Metadata(m122959d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u001f\u0010\u0004\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030\u00020\u0001*\u0004\u0018\u00010\u0000¢\u0006\u0004\b\u0004\u0010\u0005\u001a\u0015\u0010\u0007\u001a\u0004\u0018\u00010\u0003*\u00020\u0006H\u0002¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, m122960d2 = {"Lto/a$b;", "Luz2/d;", "", "Lcom/expedia/flights/data/codeShare/CodeShareFlightsOfferData;", "transformToFlightsOfferData", "(Lto/a$b;)Luz2/d;", "Lto/a$d;", "toCodeShareFlightsOfferData", "(Lto/a$d;)Lcom/expedia/flights/data/codeShare/CodeShareFlightsOfferData;", "flights_release"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes5.dex */
public final class CodeShareFlightsOfferDataKt {
    private static final CodeShareFlightsOfferData toCodeShareFlightsOfferData(AndroidFlightsSearchCodeShareResultsQuery.Listing listing) {
        List<CodeShareFlightsStandardOffer.Journey> listM245445b;
        CodeShareFlightsStandardOffer.Journey journey;
        CodeShareFlightsStandardOffer.DetailsAndFares detailsAndFares;
        FlightsDetailsAndFaresPresentation flightsDetailsAndFaresPresentation;
        List<CodeShareFlightsStandardOffer.Journey> listM245445b2;
        CodeShareFlightsStandardOffer.Journey journey2;
        List<CodeShareFlightsStandardOffer.Airline> listM245451a;
        CodeShareFlightsStandardOffer codeShareFlightsStandardOffer = listing.getCodeShareFlightsStandardOffer();
        ArrayList arrayList = null;
        if (codeShareFlightsStandardOffer == null || (listM245445b = codeShareFlightsStandardOffer.m245445b()) == null || (journey = (CodeShareFlightsStandardOffer.Journey) CollectionsKt.firstOrNull(listM245445b)) == null || (detailsAndFares = journey.getDetailsAndFares()) == null || (flightsDetailsAndFaresPresentation = detailsAndFares.getFlightsDetailsAndFaresPresentation()) == null) {
            return null;
        }
        CodeShareFlightsStandardOffer codeShareFlightsStandardOffer2 = listing.getCodeShareFlightsStandardOffer();
        String strValueOf = String.valueOf(codeShareFlightsStandardOffer2 != null ? codeShareFlightsStandardOffer2.getJourneyContinuationId() : null);
        CodeShareFlightsStandardOffer codeShareFlightsStandardOffer3 = listing.getCodeShareFlightsStandardOffer();
        if (codeShareFlightsStandardOffer3 != null && (listM245445b2 = codeShareFlightsStandardOffer3.m245445b()) != null && (journey2 = (CodeShareFlightsStandardOffer.Journey) CollectionsKt.firstOrNull(listM245445b2)) != null && (listM245451a = journey2.m245451a()) != null) {
            List<CodeShareFlightsStandardOffer.Airline> list = listM245451a;
            arrayList = new ArrayList(C41064g.m123540y(list, 10));
            for (CodeShareFlightsStandardOffer.Airline airline : list) {
                arrayList.add(new FlightsStandardOffer.Airline(airline.getText(), new FlightsStandardOffer.Image(airline.getImage().getUrl())));
            }
        }
        return new CodeShareFlightsOfferData(flightsDetailsAndFaresPresentation, strValueOf, arrayList);
    }

    @NotNull
    public static final AbstractC76863d<List<CodeShareFlightsOfferData>> transformToFlightsOfferData(AndroidFlightsSearchCodeShareResultsQuery.Data data) {
        List listM123527n;
        AndroidFlightsSearchCodeShareResultsQuery.FlightsSearch flightsSearch;
        AndroidFlightsSearchCodeShareResultsQuery.ListingResult listingResult;
        AndroidFlightsSearchCodeShareResultsQuery.OnFlightsLoadedListingResult onFlightsLoadedListingResult;
        List<AndroidFlightsSearchCodeShareResultsQuery.Listing> listM232764a;
        if (data == null || (flightsSearch = data.getFlightsSearch()) == null || (listingResult = flightsSearch.getListingResult()) == null || (onFlightsLoadedListingResult = listingResult.getOnFlightsLoadedListingResult()) == null || (listM232764a = onFlightsLoadedListingResult.m232764a()) == null) {
            listM123527n = null;
        } else {
            listM123527n = new ArrayList();
            Iterator<T> it = listM232764a.iterator();
            while (it.hasNext()) {
                CodeShareFlightsOfferData codeShareFlightsOfferData = toCodeShareFlightsOfferData((AndroidFlightsSearchCodeShareResultsQuery.Listing) it.next());
                if (codeShareFlightsOfferData != null) {
                    listM123527n.add(codeShareFlightsOfferData);
                }
            }
        }
        if (listM123527n == null) {
            listM123527n = C41063f.m123527n();
        }
        return new AbstractC76863d.Success(listM123527n, false, null, null, C41077t.m123590j(), 14, null);
    }
}
