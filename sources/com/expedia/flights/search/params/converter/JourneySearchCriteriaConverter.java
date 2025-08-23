package com.expedia.flights.search.params.converter;

import com.expedia.flights.data.FlightsSearchQueryParams;
import java.util.List;
import kotlin.Metadata;
import ma.AbstractC46506w0;
import md0.InsuranceCriteriaInput;
import md0.JourneyFlightSelectionInput;
import md0.PaginationInput;
import md0.SideSheetQueryContextInput;
import md0.b41;
import md0.q91;
import org.jetbrains.annotations.NotNull;
import p415lq.FlightsJourneySearchCriteria;

/* compiled from: JourneySearchCriteriaConverter.kt */
@Metadata(m122959d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J\u0091\u0001\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u000e\b\u0002\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\u000e\b\u0002\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\u00062\u000e\b\u0002\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\u00062\b\b\u0002\u0010\u000e\u001a\u00020\r2\u000e\b\u0002\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\r0\u00062\u000e\b\u0002\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00100\u00062\u000e\b\u0002\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00120\u00062\u0006\u0010\u0014\u001a\u00020\rH&¢\u0006\u0004\b\u0016\u0010\u0017J'\u0010\u001c\u001a\n\u0012\u0004\u0012\u00020\u001b\u0018\u00010\u00182\u000e\u0010\u001a\u001a\n\u0012\u0004\u0012\u00020\u0019\u0018\u00010\u0018H&¢\u0006\u0004\b\u001c\u0010\u001d¨\u0006\u001e"}, m122960d2 = {"Lcom/expedia/flights/search/params/converter/JourneySearchCriteriaConverter;", "", "Llq/aa;", "flightsJourneySearchCriteria", "", "regionId", "Lma/w0;", "Lmd0/fm2;", "searchPagination", "Lmd0/b41;", "faresSeparationType", "Lmd0/hq1;", "insuranceCriteriaInput", "", "includeCarryOverFilter", "faresOnSearchResultsEnabled", "Lmd0/ff3;", "sideSheetQueryContext", "Lmd0/q91;", "flightsSearchExperienceType", "hideDetailsExpando", "Lcom/expedia/flights/data/FlightsSearchQueryParams;", "toFlightSearchQuery", "(Llq/aa;Ljava/lang/String;Lma/w0;Lma/w0;Lma/w0;ZLma/w0;Lma/w0;Lma/w0;Z)Lcom/expedia/flights/data/FlightsSearchQueryParams;", "", "Llq/aa$d;", "previousFlightSelections", "Lmd0/hx1;", "toPreviousFlightSelections", "(Ljava/util/List;)Ljava/util/List;", "flights_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public interface JourneySearchCriteriaConverter {

    /* compiled from: JourneySearchCriteriaConverter.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final class DefaultImpls {
        public static /* synthetic */ FlightsSearchQueryParams toFlightSearchQuery$default(JourneySearchCriteriaConverter journeySearchCriteriaConverter, FlightsJourneySearchCriteria flightsJourneySearchCriteria, String str, AbstractC46506w0 abstractC46506w0, AbstractC46506w0 abstractC46506w02, AbstractC46506w0 abstractC46506w03, boolean z14, AbstractC46506w0 abstractC46506w04, AbstractC46506w0 abstractC46506w05, AbstractC46506w0 abstractC46506w06, boolean z15, int i14, Object obj) {
            if (obj == null) {
                return journeySearchCriteriaConverter.toFlightSearchQuery(flightsJourneySearchCriteria, str, (i14 & 4) != 0 ? AbstractC46506w0.INSTANCE.m146517a() : abstractC46506w0, (i14 & 8) != 0 ? AbstractC46506w0.INSTANCE.m146517a() : abstractC46506w02, (i14 & 16) != 0 ? AbstractC46506w0.INSTANCE.m146517a() : abstractC46506w03, (i14 & 32) != 0 ? false : z14, (i14 & 64) != 0 ? AbstractC46506w0.INSTANCE.m146517a() : abstractC46506w04, (i14 & 128) != 0 ? AbstractC46506w0.a.f186573b : abstractC46506w05, (i14 & 256) != 0 ? AbstractC46506w0.a.f186573b : abstractC46506w06, z15);
            }
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: toFlightSearchQuery");
        }
    }

    @NotNull
    FlightsSearchQueryParams toFlightSearchQuery(@NotNull FlightsJourneySearchCriteria flightsJourneySearchCriteria, @NotNull String regionId, @NotNull AbstractC46506w0<PaginationInput> searchPagination, @NotNull AbstractC46506w0<? extends b41> faresSeparationType, @NotNull AbstractC46506w0<InsuranceCriteriaInput> insuranceCriteriaInput, boolean includeCarryOverFilter, @NotNull AbstractC46506w0<Boolean> faresOnSearchResultsEnabled, @NotNull AbstractC46506w0<SideSheetQueryContextInput> sideSheetQueryContext, @NotNull AbstractC46506w0<? extends q91> flightsSearchExperienceType, boolean hideDetailsExpando);

    List<JourneyFlightSelectionInput> toPreviousFlightSelections(List<FlightsJourneySearchCriteria.PreviousFlightSelection> previousFlightSelections);
}
