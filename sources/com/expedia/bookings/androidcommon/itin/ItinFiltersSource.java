package com.expedia.bookings.androidcommon.itin;

import com.expedia.bookings.itin.tripstore.data.Itin;
import com.expedia.bookings.utils.DateTimeSource;
import kotlin.Metadata;
import kotlin.jvm.functions.Function2;
import org.jetbrains.annotations.NotNull;

/* compiled from: ItinFiltersSource.kt */
@Metadata(m122959d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001R$\u0010\u0002\u001a\u0014\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0007\u0010\b¨\u0006\t"}, m122960d2 = {"Lcom/expedia/bookings/androidcommon/itin/ItinFiltersSource;", "", "upcomingAndCurrent", "Lkotlin/Function2;", "Lcom/expedia/bookings/itin/tripstore/data/Itin;", "Lcom/expedia/bookings/utils/DateTimeSource;", "", "getUpcomingAndCurrent", "()Lkotlin/jvm/functions/Function2;", "AndroidCommon_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes3.dex */
public interface ItinFiltersSource {
    @NotNull
    Function2<Itin, DateTimeSource, Boolean> getUpcomingAndCurrent();
}
