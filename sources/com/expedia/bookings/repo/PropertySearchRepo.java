package com.expedia.bookings.repo;

import com.expedia.bookings.apollographql.PropertySearchQuery;
import com.expedia.bookings.p090vo.PropertyListing;
import com.expedia.bookings.platformfeatures.result.EGResult;
import java.util.List;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.joda.time.LocalDate;
import ws3.AbstractC80849q;

/* compiled from: PropertySearchRepo.kt */
@Metadata(m122959d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001JM\u0010\u000f\u001a\u0014\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000e0\r0\f0\u000b2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u00042\b\b\u0002\u0010\b\u001a\u00020\u00072\b\b\u0002\u0010\n\u001a\u00020\tH&¢\u0006\u0004\b\u000f\u0010\u0010¨\u0006\u0011"}, m122960d2 = {"Lcom/expedia/bookings/repo/PropertySearchRepo;", "", "", "gaiaId", "Lorg/joda/time/LocalDate;", "startDate", "endDate", "", "maxResults", "", "forceFetch", "Lws3/q;", "Lcom/expedia/bookings/platformfeatures/result/EGResult;", "", "Lcom/expedia/bookings/vo/PropertyListing;", PropertySearchQuery.OPERATION_NAME, "(Ljava/lang/String;Lorg/joda/time/LocalDate;Lorg/joda/time/LocalDate;IZ)Lws3/q;", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public interface PropertySearchRepo {

    /* compiled from: PropertySearchRepo.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final class DefaultImpls {
        public static /* synthetic */ AbstractC80849q propertySearch$default(PropertySearchRepo propertySearchRepo, String str, LocalDate localDate, LocalDate localDate2, int i14, boolean z14, int i15, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: propertySearch");
            }
            if ((i15 & 8) != 0) {
                i14 = 6;
            }
            int i16 = i14;
            if ((i15 & 16) != 0) {
                z14 = false;
            }
            return propertySearchRepo.propertySearch(str, localDate, localDate2, i16, z14);
        }
    }

    @NotNull
    AbstractC80849q<EGResult<List<PropertyListing>>> propertySearch(@NotNull String gaiaId, @NotNull LocalDate startDate, @NotNull LocalDate endDate, int maxResults, boolean forceFetch);
}
