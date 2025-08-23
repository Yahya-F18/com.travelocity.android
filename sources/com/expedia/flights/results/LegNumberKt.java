package com.expedia.flights.results;

import kotlin.Metadata;

/* compiled from: LegNumber.kt */
@Metadata(m122959d1 = {"\u0000\u0014\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a\u000e\u0010\u0002\u001a\u00020\u0003*\u00060\u0001j\u0002`\u0004\u001a\u000e\u0010\u0005\u001a\u00020\u0003*\u00060\u0001j\u0002`\u0004*\n\u0010\u0000\"\u00020\u00012\u00020\u0001¨\u0006\u0006"}, m122960d2 = {"LegNumber", "", "isFirstLeg", "", "Lcom/expedia/flights/results/LegNumber;", "isSecondLeg", "flights_release"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public final class LegNumberKt {
    public static final boolean isFirstLeg(int i14) {
        return i14 == 0;
    }

    public static final boolean isSecondLeg(int i14) {
        return i14 == 1;
    }
}
