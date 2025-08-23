package b62;

import a62.AbstractC0300e;
import a62.AbstractC0302g;
import a62.FlightListingLoadedFlightSearch;
import a62.FlightListingLoadedListingResult;
import a62.FlightListingSliceInfo;
import a62.FlightListingsLoadedSliceCounts;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.flights.shared.FlightsConstants;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.LocalStatePropertyMutation;
import h62.AbstractC31458d;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.TuplesKt;
import kotlin.collections.C41063f;
import kotlin.collections.C41064g;
import kotlin.collections.C41077t;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import ma.AbstractC46506w0;
import md0.PaginationInput;
import md0.b41;
import org.jetbrains.annotations.NotNull;
import p584rr.FlightListingsLoadedQuery;
import p714wr.FlightsDetailsAndFaresPresentation;
import tr.DetailsAndFaresInformation;
import tr.LoadedListingResultFragment;
import uz2.EGError;

/* compiled from: LoadedListingsSlicesHelper.kt */
@Metadata(m122959d1 = {"\u0000\u0088\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010%\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\bÁ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J/\u0010\f\u001a\u00020\u000b2\n\u0010\u0006\u001a\u00060\u0004j\u0002`\u00052\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u00072\u0006\u0010\n\u001a\u00020\u0004¢\u0006\u0004\b\f\u0010\rJA\u0010\u0018\u001a\u00020\u00112\u0006\u0010\u000e\u001a\u00020\b2\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\u00112\b\u0010\u0014\u001a\u0004\u0018\u00010\u00132\u000e\u0010\u0017\u001a\n\u0012\u0004\u0012\u00020\u0016\u0018\u00010\u0015H\u0002¢\u0006\u0004\b\u0018\u0010\u0019J+\u0010\u001c\u001a\u00020\u000b2\n\u0010\u0006\u001a\u00060\u0004j\u0002`\u00052\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u001b\u001a\u00020\u001aH\u0002¢\u0006\u0004\b\u001c\u0010\u001dJ3\u0010\u001e\u001a\u00020\u000b2\n\u0010\u0006\u001a\u00060\u0004j\u0002`\u00052\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u001b\u001a\u00020\u001a2\u0006\u0010\u0014\u001a\u00020\u0013H\u0002¢\u0006\u0004\b\u001e\u0010\u001fJ=\u0010'\u001a\u00020&2\b\u0010!\u001a\u0004\u0018\u00010 2\u001a\u0010$\u001a\u0016\u0012\u0004\u0012\u00020\u0004\u0012\f\u0012\n\u0012\u0004\u0012\u00020#\u0018\u00010\u00150\"2\u0006\u0010%\u001a\u00020\u0004H\u0002¢\u0006\u0004\b'\u0010(J+\u0010.\u001a\u000e\u0012\u0004\u0012\u00020,\u0012\u0004\u0012\u00020-0+2\u000e\u0010*\u001a\n\u0012\u0004\u0012\u00020)\u0018\u00010\u0015H\u0002¢\u0006\u0004\b.\u0010/J1\u00101\u001a\b\u0012\u0004\u0012\u00020#0\u00152\u001a\u00100\u001a\u0016\u0012\u0004\u0012\u00020\u0004\u0012\f\u0012\n\u0012\u0004\u0012\u00020#\u0018\u00010\u00150\"H\u0002¢\u0006\u0004\b1\u00102J\u0017\u00104\u001a\u0002032\u0006\u0010\u0012\u001a\u00020\u0011H\u0002¢\u0006\u0004\b4\u00105¨\u00066"}, m122960d2 = {"Lb62/a;", "", "<init>", "()V", "", "Lcom/eg/shareduicomponents/flights/listing/search/shared/LegNumber;", FlightsConstants.LEG_NUMBER, "", "La62/g;", "slices", "totalSliceCount", "La62/e;", "b", "(I[La62/g;I)La62/e;", "result", "La62/c;", "sliceInfo", "Lb62/b;", "mergedSliceData", "Lh62/d;", "error", "", "Luz2/b;", "egErrors", "g", "(La62/g;La62/c;Lb62/b;Lh62/d;Ljava/util/List;)Lb62/b;", "La62/f;", "sliceCounts", PhoneLaunchActivity.TAG, "(ILb62/b;La62/f;)La62/e;", "d", "(ILb62/b;La62/f;Lh62/d;)La62/e;", "Lmd0/b41;", "faresSeparationType", "", "Ltr/d$c;", "updatedSlices", LocalStatePropertyMutation.JSON_PROPERTY_INDEX, "", "h", "(Lmd0/b41;Ljava/util/Map;I)Z", "Lrr/a$d;", "detailsAndFaresInformation", "", "", "Lwr/k6;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Ljava/util/List;)Ljava/util/Map;", "mapOfResponses", "e", "(Ljava/util/Map;)Ljava/util/List;", "La62/a;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lb62/b;)La62/a;", "flights_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: b62.a */
/* loaded from: classes19.dex */
public final class C6108a {

    /* renamed from: a */
    @NotNull
    public static final C6108a f31956a = new C6108a();

    /* compiled from: LoadedListingsSlicesHelper.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: b62.a$a */
    public /* synthetic */ class a {

        /* renamed from: a */
        public static final /* synthetic */ int[] f31957a;

        static {
            int[] iArr = new int[b41.values().length];
            try {
                iArr[b41.f188337k.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[b41.f188333g.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[b41.f188338l.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[b41.f188339m.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            f31957a = iArr;
        }
    }

    /* renamed from: a */
    public final FlightListingLoadedFlightSearch m27092a(MergedSliceData mergedSliceData) {
        FlightListingsLoadedQuery.NoListingMessaging noListingMessagingM27107h = mergedSliceData.getNoListing();
        List<LoadedListingResultFragment.Listing> listM27101b = mergedSliceData.m27101b();
        if (listM27101b == null) {
            listM27101b = C41063f.m123527n();
        }
        return new FlightListingLoadedFlightSearch(noListingMessagingM27107h, new FlightListingLoadedListingResult(listM27101b, mergedSliceData.getListingAnalytics()), mergedSliceData.m27105f(), mergedSliceData.getPageTitle(), mergedSliceData.getAccessibilityMessage(), mergedSliceData.m27110k());
    }

    @NotNull
    /* renamed from: b */
    public final AbstractC0300e m27093b(int legNumber, @NotNull AbstractC0302g[] slices, int totalSliceCount) {
        Intrinsics.checkNotNullParameter(slices, "slices");
        AbstractC0300e loading = new AbstractC0300e.Loading(legNumber);
        MergedSliceData c6109b = new MergedSliceData(null, null, null, null, null, null, null, null, null, null, null, 2047, null);
        int length = slices.length;
        int i14 = 0;
        MergedSliceData c6109b2 = c6109b;
        int i15 = 0;
        int i16 = 0;
        while (i15 < length) {
            AbstractC0302g abstractC0302g = slices[i15];
            boolean z14 = abstractC0302g instanceof AbstractC0302g.Loading;
            if (!z14) {
                i14++;
            }
            int i17 = i14;
            if (abstractC0302g instanceof AbstractC0302g.Success) {
                C6108a c6108a = f31956a;
                AbstractC0302g.Success success = (AbstractC0302g.Success) abstractC0302g;
                FlightListingSliceInfo sliceInfo = success.getSliceInfo();
                AbstractC31458d.a aVar = AbstractC31458d.a.f117974a;
                MergedSliceData c6109bM27098g = c6108a.m27098g(abstractC0302g, sliceInfo, c6109b2, success.mo865a() == null ? aVar : null, null);
                if (success.mo865a() == null) {
                    i16++;
                    loading = c6108a.m27095d(legNumber, c6109bM27098g, new FlightListingsLoadedSliceCounts(i17, totalSliceCount, i16), aVar);
                } else {
                    loading = c6108a.m27097f(legNumber, c6109bM27098g, new FlightListingsLoadedSliceCounts(i17, totalSliceCount, i16));
                }
                c6109b2 = c6109bM27098g;
            } else if (abstractC0302g instanceof AbstractC0302g.Error) {
                i16++;
                C6108a c6108a2 = f31956a;
                AbstractC0302g.Error error = (AbstractC0302g.Error) abstractC0302g;
                FlightListingSliceInfo sliceInfo2 = error.getSliceInfo();
                AbstractC31458d.b bVar = AbstractC31458d.b.f117975a;
                MergedSliceData c6109bM27098g2 = c6108a2.m27098g(abstractC0302g, sliceInfo2, c6109b2, bVar, error.m868d());
                c6109b2 = c6109bM27098g2;
                loading = c6108a2.m27095d(legNumber, c6109bM27098g2, new FlightListingsLoadedSliceCounts(i17, totalSliceCount, i16), bVar);
            } else if (!z14) {
                throw new NoWhenBranchMatchedException();
            }
            i15++;
            i14 = i17;
        }
        return loading;
    }

    /* renamed from: c */
    public final Map<String, FlightsDetailsAndFaresPresentation> m27094c(List<FlightListingsLoadedQuery.DetailsAndFaresInformation> detailsAndFaresInformation) {
        Map<String, FlightsDetailsAndFaresPresentation> mapM123598r;
        Map<String, FlightsDetailsAndFaresPresentation> mapM123590j = C41077t.m123590j();
        if (detailsAndFaresInformation != null) {
            Map<String, FlightsDetailsAndFaresPresentation> map = mapM123590j;
            for (FlightListingsLoadedQuery.DetailsAndFaresInformation detailsAndFaresInformation2 : detailsAndFaresInformation) {
                DetailsAndFaresInformation.DetailsAndFares detailsAndFares = detailsAndFaresInformation2.getDetailsAndFaresInformation().getDetailsAndFares();
                if (detailsAndFares != null && (mapM123598r = C41077t.m123598r(map, TuplesKt.m122991a(detailsAndFaresInformation2.getDetailsAndFaresInformation().getJourneyContinuationId(), detailsAndFares.getFlightsDetailsAndFaresPresentation()))) != null) {
                    map = mapM123598r;
                }
            }
            if (map != null) {
                return map;
            }
        }
        return mapM123590j;
    }

    /* renamed from: d */
    public final AbstractC0300e m27095d(int legNumber, MergedSliceData mergedSliceData, FlightListingsLoadedSliceCounts sliceCounts, AbstractC31458d error) {
        if (mergedSliceData.m27109j().size() == sliceCounts.getTotalSlices() && sliceCounts.m863a()) {
            return new AbstractC0300e.AllSlicesFailed(legNumber, sliceCounts, error, mergedSliceData.m27109j());
        }
        if (mergedSliceData.m27109j().isEmpty() || !sliceCounts.m863a()) {
            return new AbstractC0300e.SliceError(legNumber, mergedSliceData.m27103d(), m27092a(mergedSliceData), mergedSliceData.m27102c(), sliceCounts, error, mergedSliceData.m27109j());
        }
        return new AbstractC0300e.PartialSuccess(legNumber, m27092a(mergedSliceData), mergedSliceData.m27103d(), mergedSliceData.m27102c(), sliceCounts, error, mergedSliceData.m27109j());
    }

    /* renamed from: e */
    public final List<LoadedListingResultFragment.Listing> m27096e(Map<Integer, List<LoadedListingResultFragment.Listing>> mapOfResponses) {
        List<LoadedListingResultFragment.Listing> listM123527n = C41063f.m123527n();
        for (Map.Entry<Integer, List<LoadedListingResultFragment.Listing>> entry : mapOfResponses.entrySet()) {
            if (entry.getValue() != null) {
                List<LoadedListingResultFragment.Listing> value = entry.getValue();
                Intrinsics.m123812g(value);
                listM123527n = CollectionsKt.m123319V0(listM123527n, value);
            }
        }
        return listM123527n;
    }

    /* renamed from: f */
    public final AbstractC0300e m27097f(int legNumber, MergedSliceData mergedSliceData, FlightListingsLoadedSliceCounts sliceCounts) {
        if (!mergedSliceData.m27109j().isEmpty() && sliceCounts.m863a()) {
            return new AbstractC0300e.PartialSuccess(legNumber, m27092a(mergedSliceData), mergedSliceData.m27103d(), mergedSliceData.m27102c(), sliceCounts, null, mergedSliceData.m27109j());
        }
        if (sliceCounts.m863a()) {
            return new AbstractC0300e.AllSlicesSuccess(legNumber, m27092a(mergedSliceData), mergedSliceData.m27103d(), mergedSliceData.m27102c(), sliceCounts);
        }
        return new AbstractC0300e.SliceSuccess(legNumber, m27092a(mergedSliceData), mergedSliceData.m27103d(), mergedSliceData.m27102c(), sliceCounts, mergedSliceData.m27109j());
    }

    /* renamed from: g */
    public final MergedSliceData m27098g(AbstractC0302g result, FlightListingSliceInfo sliceInfo, MergedSliceData mergedSliceData, AbstractC31458d error, List<EGError> egErrors) {
        List<AbstractC31458d> listM27109j;
        String str;
        List<String> list;
        FlightListingsLoadedQuery.FlightsSearch flightsSearch;
        FlightListingsLoadedQuery.ListingResult listingResult;
        LoadedListingResultFragment loadedListingResultFragment;
        List<LoadedListingResultFragment.Toast> listM233404d;
        FlightListingsLoadedQuery.FlightsSearch flightsSearch2;
        FlightListingsLoadedQuery.ListingResult listingResult2;
        LoadedListingResultFragment loadedListingResultFragment2;
        FlightListingsLoadedQuery.FlightsSearch flightsSearch3;
        FlightListingsLoadedQuery.ListingResult listingResult3;
        LoadedListingResultFragment loadedListingResultFragment3;
        FlightListingsLoadedQuery.FlightsSearch flightsSearch4;
        LoadedListingResultFragment loadedListingResultFragment4;
        AbstractC46506w0<Integer> abstractC46506w0M150057b;
        Integer numM146515a;
        Map<Integer, List<LoadedListingResultFragment.Listing>> mapM123589B = C41077t.m123589B(mergedSliceData.m27106g());
        Map mapM123589B2 = C41077t.m123589B(mergedSliceData.m27105f());
        List<LoadedListingResultFragment.Listing> listM27101b = mergedSliceData.m27101b();
        FlightListingsLoadedQuery.PageTitle pageTitleM27108i = mergedSliceData.getPageTitle();
        FlightListingsLoadedQuery.NoListingMessaging noListingMessagingM27107h = mergedSliceData.getNoListing();
        FlightListingsLoadedQuery.Data data = result.getData();
        if (data != null && (flightsSearch4 = data.getFlightsSearch()) != null) {
            PaginationInput pagingInput = sliceInfo.getPagingConfig().getPagingInput();
            int iIntValue = (pagingInput == null || (abstractC46506w0M150057b = pagingInput.m150057b()) == null || (numM146515a = abstractC46506w0M150057b.m146515a()) == null) ? 0 : numM146515a.intValue();
            b41 faresSeparationType = sliceInfo.getPagingConfig().getFaresSeparationType();
            C6108a c6108a = f31956a;
            if (c6108a.m27099h(faresSeparationType, mapM123589B, iIntValue)) {
                Integer numValueOf = Integer.valueOf(iIntValue);
                FlightListingsLoadedQuery.ListingResult listingResult4 = flightsSearch4.getListingResult();
                mapM123589B.put(numValueOf, (listingResult4 == null || (loadedListingResultFragment4 = listingResult4.getLoadedListingResultFragment()) == null) ? null : loadedListingResultFragment4.m233403c());
                mapM123589B2.putAll(c6108a.m27094c(flightsSearch4.m206842a()));
                listM27101b = c6108a.m27096e(mapM123589B);
            }
            FlightListingsLoadedQuery.PageTitle pageTitle = flightsSearch4.getPageTitle();
            if (pageTitle != null) {
                pageTitleM27108i = pageTitle;
            }
            FlightListingsLoadedQuery.NoListingMessaging noListingMessaging = flightsSearch4.getNoListingMessaging();
            if (noListingMessaging != null) {
                noListingMessagingM27107h = noListingMessaging;
            }
        }
        FlightListingsLoadedQuery.NoListingMessaging noListingMessaging2 = noListingMessagingM27107h;
        List<LoadedListingResultFragment.Listing> list2 = listM27101b;
        FlightListingsLoadedQuery.Data data2 = result.getData();
        LoadedListingResultFragment.FlightsListingsAnalytics flightsListingsAnalytics = (data2 == null || (flightsSearch3 = data2.getFlightsSearch()) == null || (listingResult3 = flightsSearch3.getListingResult()) == null || (loadedListingResultFragment3 = listingResult3.getLoadedListingResultFragment()) == null) ? null : loadedListingResultFragment3.getFlightsListingsAnalytics();
        Map<Integer, List<EGError>> mapM123598r = egErrors != null ? C41077t.m123598r(mergedSliceData.m27102c(), TuplesKt.m122991a(Integer.valueOf(sliceInfo.getPagingConfig().getPagingConfigIndex()), egErrors)) : mergedSliceData.m27102c();
        FlightListingsLoadedQuery.PageTitle pageTitleM27108i2 = mergedSliceData.getPageTitle();
        if (pageTitleM27108i2 != null) {
            pageTitleM27108i = pageTitleM27108i2;
        }
        List listW0 = CollectionsKt.m123320W0(mergedSliceData.m27103d(), result.mo866b());
        if (error == null || (listM27109j = CollectionsKt.m123320W0(mergedSliceData.m27109j(), error)) == null) {
            listM27109j = mergedSliceData.m27109j();
        }
        List<AbstractC31458d> list3 = listM27109j;
        LoadedListingResultFragment.FlightsListingsAnalytics flightsListingsAnalyticsM27104e = mergedSliceData.getListingAnalytics();
        LoadedListingResultFragment.FlightsListingsAnalytics flightsListingsAnalytics2 = flightsListingsAnalyticsM27104e == null ? flightsListingsAnalytics : flightsListingsAnalyticsM27104e;
        String strM27100a = mergedSliceData.getAccessibilityMessage();
        if (strM27100a != null) {
            str = strM27100a;
        } else {
            FlightListingsLoadedQuery.Data data3 = result.getData();
            if (data3 == null || (flightsSearch2 = data3.getFlightsSearch()) == null || (listingResult2 = flightsSearch2.getListingResult()) == null || (loadedListingResultFragment2 = listingResult2.getLoadedListingResultFragment()) == null) {
                str = null;
            } else {
                strM27100a = loadedListingResultFragment2.getAccessibilityMessage();
                str = strM27100a;
            }
        }
        List<String> listM27110k = mergedSliceData.m27110k();
        if (listM27110k == null) {
            FlightListingsLoadedQuery.Data data4 = result.getData();
            if (data4 == null || (flightsSearch = data4.getFlightsSearch()) == null || (listingResult = flightsSearch.getListingResult()) == null || (loadedListingResultFragment = listingResult.getLoadedListingResultFragment()) == null || (listM233404d = loadedListingResultFragment.m233404d()) == null) {
                list = null;
            } else {
                List<LoadedListingResultFragment.Toast> list4 = listM233404d;
                ArrayList arrayList = new ArrayList(C41064g.m123540y(list4, 10));
                Iterator<T> it = list4.iterator();
                while (it.hasNext()) {
                    arrayList.add(((LoadedListingResultFragment.Toast) it.next()).getText());
                }
                list = arrayList;
            }
        } else {
            list = listM27110k;
        }
        return new MergedSliceData(mapM123589B, mapM123589B2, list2, pageTitleM27108i, noListingMessaging2, mapM123598r, listW0, list3, flightsListingsAnalytics2, str, list);
    }

    /* renamed from: h */
    public final boolean m27099h(b41 faresSeparationType, Map<Integer, List<LoadedListingResultFragment.Listing>> updatedSlices, int index) {
        int i14 = faresSeparationType == null ? -1 : a.f31957a[faresSeparationType.ordinal()];
        return i14 != 1 ? i14 == 2 || i14 == 3 || i14 == 4 : updatedSlices.get(Integer.valueOf(index)) == null;
    }
}
