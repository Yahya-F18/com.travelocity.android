package com.expedia.flights.rateDetails;

import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: FlightsRateDetailsCachedData.kt */
@Metadata(m122959d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u0019\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, m122960d2 = {"Lcom/expedia/flights/rateDetails/JourneyDetails;", "Lcom/expedia/bookings/tnl/TnLEvaluator;", "tnLEvaluator", "Lc52/d;", "toPreloadedCache", "(Lcom/expedia/flights/rateDetails/JourneyDetails;Lcom/expedia/bookings/tnl/TnLEvaluator;)Lc52/d;", "flights_release"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes5.dex */
public final class FlightsRateDetailsCachedDataKt {
    /* JADX WARN: Removed duplicated region for block: B:15:0x004c  */
    @org.jetbrains.annotations.NotNull
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final c52.FlightsJourneySummaryHeadingData toPreloadedCache(@org.jetbrains.annotations.NotNull com.expedia.flights.rateDetails.JourneyDetails r20, @org.jetbrains.annotations.NotNull com.expedia.bookings.tnl.TnLEvaluator r21) {
        /*
            r0 = r21
            java.lang.String r1 = "<this>"
            r2 = r20
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r2, r1)
            java.lang.String r1 = "tnLEvaluator"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r0, r1)
            com.expedia.bookings.data.tnl.TnLMVTValue r1 = com.expedia.bookings.data.tnl.TnLMVTValue.FLIGHTS_FIS_DATE_FORMATING_TEST
            r3 = 0
            r4 = 2
            r5 = 0
            boolean r0 = com.expedia.bookings.tnl.TnLEvaluator.DefaultImpls.isVariant$default(r0, r1, r3, r4, r5)
            java.util.List r1 = r2.getAirlines()
            java.lang.Object r1 = kotlin.collections.CollectionsKt.firstOrNull(r1)
            wr.cf$b r1 = (p714wr.FlightsStandardOffer.Airline) r1
            if (r1 == 0) goto L4c
            java.lang.String r3 = r1.getText()
            if (r3 == 0) goto L4c
            boolean r4 = kotlin.text.StringsKt.m130339n0(r3)
            if (r4 != 0) goto L31
            goto L32
        L31:
            r3 = r5
        L32:
            if (r3 == 0) goto L4c
            java.lang.StringBuilder r4 = new java.lang.StringBuilder
            r4.<init>(r3)
            if (r0 != 0) goto L47
            java.lang.String r3 = " • "
            r4.append(r3)
            java.lang.String r3 = r2.getJourneyDate()
            r4.append(r3)
        L47:
            java.lang.String r3 = r4.toString()
            goto L4d
        L4c:
            r3 = r5
        L4d:
            java.lang.String r7 = r2.getHeader()
            java.lang.String r4 = r2.getJourneyDate()
            if (r0 == 0) goto L5b
            if (r3 == 0) goto L5b
            r8 = r4
            goto L5c
        L5b:
            r8 = r5
        L5c:
            java.lang.String r13 = r2.getCollapsedLabel()
            if (r3 != 0) goto L66
            java.lang.String r3 = r2.getJourneyDate()
        L66:
            r9 = r3
            if (r1 == 0) goto L88
            wr.cf$m r0 = r1.getImage()
            if (r0 == 0) goto L88
            java.lang.String r15 = r0.getUrl()
            if (r15 == 0) goto L88
            c32.b r14 = new c32.b
            md0.uh1 r0 = md0.uh1.EXTRA_SMALL
            java.lang.String r16 = r0.getRawValue()
            r18 = 4
            r19 = 0
            r17 = 0
            r14.<init>(r15, r16, r17, r18, r19)
            r10 = r14
            goto L89
        L88:
            r10 = r5
        L89:
            java.lang.String r11 = r2.getSubHeading()
            c52.d r6 = new c52.d
            r15 = 160(0xa0, float:2.24E-43)
            r16 = 0
            r12 = 0
            r14 = 0
            r6.<init>(r7, r8, r9, r10, r11, r12, r13, r14, r15, r16)
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.expedia.flights.rateDetails.FlightsRateDetailsCachedDataKt.toPreloadedCache(com.expedia.flights.rateDetails.JourneyDetails, com.expedia.bookings.tnl.TnLEvaluator):c52.d");
    }
}
