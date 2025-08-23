package com.expedia.flights.results.sponsoredContent;

import com.expedia.flights.shared.FlightsConstants;
import kotlin.Metadata;

/* compiled from: SponsoredContentContextMapperImpl.kt */
@Metadata(m122959d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J3\u0010\f\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\b\u0010\t\u001a\u0004\u0018\u00010\b2\u0006\u0010\n\u001a\u00020\bH\u0016¢\u0006\u0004\b\f\u0010\r¨\u0006\u000e"}, m122960d2 = {"Lcom/expedia/flights/results/sponsoredContent/SponsoredContentContextMapperImpl;", "Lcom/expedia/flights/results/sponsoredContent/SponsoredContentContextMapper;", "<init>", "()V", "Lcom/expedia/bookings/data/BaseSearchParams;", "baseSearchParams", "", FlightsConstants.LEG_NUMBER, "", "pageName", "sponsoredContentId", "Lmd0/sl3;", "toSponsoredContentContext", "(Lcom/expedia/bookings/data/BaseSearchParams;ILjava/lang/String;Ljava/lang/String;)Lmd0/sl3;", "flights_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public final class SponsoredContentContextMapperImpl implements SponsoredContentContextMapper {
    public static final int $stable = 0;

    /* JADX WARN: Removed duplicated region for block: B:19:0x0035 A[PHI: r2
  0x0035: PHI (r2v6 java.lang.String) = 
  (r2v2 java.lang.String)
  (r2v2 java.lang.String)
  (r2v2 java.lang.String)
  (r2v18 java.lang.String)
  (r2v18 java.lang.String)
  (r2v18 java.lang.String)
 binds: [B:29:0x004d, B:31:0x0051, B:33:0x0055, B:13:0x0028, B:15:0x002c, B:17:0x0030] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // com.expedia.flights.results.sponsoredContent.SponsoredContentContextMapper
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public md0.SponsoredContentContextInput toSponsoredContentContext(@org.jetbrains.annotations.NotNull com.expedia.bookings.data.BaseSearchParams r18, int r19, java.lang.String r20, @org.jetbrains.annotations.NotNull java.lang.String r21) {
        /*
            r17 = this;
            java.lang.String r0 = "baseSearchParams"
            r1 = r18
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r1, r0)
            java.lang.String r0 = "sponsoredContentId"
            r3 = r21
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r3, r0)
            r0 = 0
            if (r19 != 0) goto L37
            com.expedia.bookings.data.SuggestionV4 r2 = r1.getOrigin()
            if (r2 == 0) goto L23
            com.expedia.bookings.data.SuggestionV4$HierarchyInfo r2 = r2.hierarchyInfo
            if (r2 == 0) goto L23
            com.expedia.bookings.data.SuggestionV4$Airport r2 = r2.airport
            if (r2 == 0) goto L23
            java.lang.String r2 = r2.airportCode
            goto L24
        L23:
            r2 = r0
        L24:
            com.expedia.bookings.data.SuggestionV4 r4 = r1.getDestination()
            if (r4 == 0) goto L35
            com.expedia.bookings.data.SuggestionV4$HierarchyInfo r4 = r4.hierarchyInfo
            if (r4 == 0) goto L35
            com.expedia.bookings.data.SuggestionV4$Airport r4 = r4.airport
            if (r4 == 0) goto L35
            java.lang.String r4 = r4.airportCode
            goto L59
        L35:
            r4 = r0
            goto L59
        L37:
            com.expedia.bookings.data.SuggestionV4 r2 = r1.getDestination()
            if (r2 == 0) goto L48
            com.expedia.bookings.data.SuggestionV4$HierarchyInfo r2 = r2.hierarchyInfo
            if (r2 == 0) goto L48
            com.expedia.bookings.data.SuggestionV4$Airport r2 = r2.airport
            if (r2 == 0) goto L48
            java.lang.String r2 = r2.airportCode
            goto L49
        L48:
            r2 = r0
        L49:
            com.expedia.bookings.data.SuggestionV4 r4 = r1.getOrigin()
            if (r4 == 0) goto L35
            com.expedia.bookings.data.SuggestionV4$HierarchyInfo r4 = r4.hierarchyInfo
            if (r4 == 0) goto L35
            com.expedia.bookings.data.SuggestionV4$Airport r4 = r4.airport
            if (r4 == 0) goto L35
            java.lang.String r4 = r4.airportCode
        L59:
            ma.w0$b r5 = ma.AbstractC46506w0.INSTANCE
            ma.w0 r14 = r5.m146519c(r2)
            ma.w0 r11 = r5.m146519c(r4)
            md0.wl3 r2 = md0.wl3.f205496h
            ma.w0 r13 = r5.m146519c(r2)
            org.joda.time.LocalDate r2 = r1.getStartDate()
            if (r2 == 0) goto L81
            md0.fc0 r4 = new md0.fc0
            int r6 = r2.getDayOfMonth()
            int r7 = r2.getMonthOfYear()
            int r2 = r2.getYear()
            r4.<init>(r6, r7, r2)
            goto L82
        L81:
            r4 = r0
        L82:
            ma.w0 r10 = r5.m146519c(r4)
            org.joda.time.LocalDate r2 = r1.getEndDate()
            if (r2 == 0) goto L9e
            md0.fc0 r4 = new md0.fc0
            int r6 = r2.getDayOfMonth()
            int r7 = r2.getMonthOfYear()
            int r2 = r2.getYear()
            r4.<init>(r6, r7, r2)
            goto L9f
        L9e:
            r4 = r0
        L9f:
            ma.w0 r9 = r5.m146519c(r4)
            int r2 = r1.getAdults()
            java.lang.Integer r2 = java.lang.Integer.valueOf(r2)
            ma.w0 r7 = r5.m146519c(r2)
            java.util.List r1 = r1.getChildren()
            int r1 = r1.size()
            java.lang.Integer r1 = java.lang.Integer.valueOf(r1)
            ma.w0 r12 = r5.m146519c(r1)
            md0.fm3 r6 = new md0.fm3
            r15 = 2
            r16 = 0
            r8 = 0
            r6.<init>(r7, r8, r9, r10, r11, r12, r13, r14, r15, r16)
            if (r20 == 0) goto Lda
            md0.sl3 r1 = new md0.sl3
            ma.w0$c r4 = r5.m146518b(r6)
            r6 = 8
            r7 = 0
            r5 = 0
            r2 = r20
            r1.<init>(r2, r3, r4, r5, r6, r7)
            return r1
        Lda:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.expedia.flights.results.sponsoredContent.SponsoredContentContextMapperImpl.toSponsoredContentContext(com.expedia.bookings.data.BaseSearchParams, int, java.lang.String, java.lang.String):md0.sl3");
    }
}
