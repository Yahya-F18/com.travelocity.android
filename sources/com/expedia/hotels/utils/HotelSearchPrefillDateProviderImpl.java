package com.expedia.hotels.utils;

import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.joda.time.LocalDate;

/* compiled from: HotelSearchPrefillDateProvider.kt */
@Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001B\t\b\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u001c\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00060\u00052\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¨\u0006\b"}, m122960d2 = {"Lcom/expedia/hotels/utils/HotelSearchPrefillDateProviderImpl;", "Lcom/expedia/hotels/utils/HotelSearchPrefillDateProvider;", "<init>", "()V", "prefilledDateRange", "Lkotlin/Pair;", "Lorg/joda/time/LocalDate;", "firstAvailableDate", "hotels_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public final class HotelSearchPrefillDateProviderImpl implements HotelSearchPrefillDateProvider {
    public static final int $stable = 0;

    @Override // com.expedia.hotels.utils.HotelSearchPrefillDateProvider
    @NotNull
    public Pair<LocalDate, LocalDate> prefilledDateRange(@NotNull LocalDate firstAvailableDate) {
        Intrinsics.checkNotNullParameter(firstAvailableDate, "firstAvailableDate");
        LocalDate localDatePlusDays = firstAvailableDate.plusDays(14);
        return TuplesKt.m122991a(localDatePlusDays, localDatePlusDays.plusDays(1));
    }
}
