package com.expedia.search.utils;

import com.expedia.bookings.data.p075lx.LxSearchParams;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import ma.AbstractC46506w0;
import md0.ActivityDestinationInput;
import md0.ActivitySearchCriteriaDateRangeInput;
import md0.ActivitySearchCriteriaLocationInput;
import md0.CoordinatesInput;
import md0.DateInput;
import org.jetbrains.annotations.NotNull;
import org.joda.time.LocalDate;

/* compiled from: ActivitySearchFormUtils.kt */
@Metadata(m122959d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0001*\u00020\u0000¢\u0006\u0004\b\u0002\u0010\u0003\u001a\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0004*\u00020\u0000¢\u0006\u0004\b\u0005\u0010\u0006\u001a\u0011\u0010\t\u001a\u00020\b*\u00020\u0007¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, m122960d2 = {"Lcom/expedia/bookings/data/lx/LxSearchParams;", "Lmd0/j4;", "toActivitySearchCriteriaDateRangeInput", "(Lcom/expedia/bookings/data/lx/LxSearchParams;)Lmd0/j4;", "Lmd0/k4;", "toActivitySearchCriteriaLocationInput", "(Lcom/expedia/bookings/data/lx/LxSearchParams;)Lmd0/k4;", "Lorg/joda/time/LocalDate;", "Lmd0/fc0;", "toDateInput", "(Lorg/joda/time/LocalDate;)Lmd0/fc0;", "search_release"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes6.dex */
public final class ActivitySearchFormUtilsKt {
    public static final ActivitySearchCriteriaDateRangeInput toActivitySearchCriteriaDateRangeInput(@NotNull LxSearchParams lxSearchParams) {
        Intrinsics.checkNotNullParameter(lxSearchParams, "<this>");
        return new ActivitySearchCriteriaDateRangeInput(toDateInput(lxSearchParams.getActivityEndDate()), toDateInput(lxSearchParams.getActivityStartDate()));
    }

    public static final ActivitySearchCriteriaLocationInput toActivitySearchCriteriaLocationInput(@NotNull LxSearchParams lxSearchParams) {
        AbstractC46506w0<CoordinatesInput> abstractC46506w0M146517a;
        AbstractC46506w0<String> abstractC46506w0M146517a2;
        AbstractC46506w0<String> abstractC46506w0M146517a3;
        AbstractC46506w0<String> abstractC46506w0M146517a4;
        AbstractC46506w0<String> abstractC46506w0M146517a5;
        AbstractC46506w0<String> abstractC46506w0M146517a6;
        Intrinsics.checkNotNullParameter(lxSearchParams, "<this>");
        ActivityDestinationInput activityDestinationInput = lxSearchParams.getActivityDestinationInput();
        if (activityDestinationInput == null || (abstractC46506w0M146517a = activityDestinationInput.m149172a()) == null) {
            abstractC46506w0M146517a = AbstractC46506w0.INSTANCE.m146517a();
        }
        AbstractC46506w0<CoordinatesInput> abstractC46506w0 = abstractC46506w0M146517a;
        ActivityDestinationInput activityDestinationInput2 = lxSearchParams.getActivityDestinationInput();
        if (activityDestinationInput2 == null || (abstractC46506w0M146517a2 = activityDestinationInput2.m149173b()) == null) {
            abstractC46506w0M146517a2 = AbstractC46506w0.INSTANCE.m146517a();
        }
        AbstractC46506w0<String> abstractC46506w02 = abstractC46506w0M146517a2;
        ActivityDestinationInput activityDestinationInput3 = lxSearchParams.getActivityDestinationInput();
        if (activityDestinationInput3 == null || (abstractC46506w0M146517a3 = activityDestinationInput3.m149174c()) == null) {
            abstractC46506w0M146517a3 = AbstractC46506w0.INSTANCE.m146517a();
        }
        AbstractC46506w0<String> abstractC46506w03 = abstractC46506w0M146517a3;
        ActivityDestinationInput activityDestinationInput4 = lxSearchParams.getActivityDestinationInput();
        if (activityDestinationInput4 == null || (abstractC46506w0M146517a4 = activityDestinationInput4.m149175d()) == null) {
            abstractC46506w0M146517a4 = AbstractC46506w0.INSTANCE.m146517a();
        }
        AbstractC46506w0<String> abstractC46506w04 = abstractC46506w0M146517a4;
        ActivityDestinationInput activityDestinationInput5 = lxSearchParams.getActivityDestinationInput();
        if (activityDestinationInput5 == null || (abstractC46506w0M146517a5 = activityDestinationInput5.m149176e()) == null) {
            abstractC46506w0M146517a5 = AbstractC46506w0.INSTANCE.m146517a();
        }
        AbstractC46506w0<String> abstractC46506w05 = abstractC46506w0M146517a5;
        ActivityDestinationInput activityDestinationInput6 = lxSearchParams.getActivityDestinationInput();
        if (activityDestinationInput6 == null || (abstractC46506w0M146517a6 = activityDestinationInput6.m149177f()) == null) {
            abstractC46506w0M146517a6 = AbstractC46506w0.INSTANCE.m146517a();
        }
        return new ActivitySearchCriteriaLocationInput(abstractC46506w0, abstractC46506w02, abstractC46506w03, abstractC46506w04, abstractC46506w05, abstractC46506w0M146517a6);
    }

    @NotNull
    public static final DateInput toDateInput(@NotNull LocalDate localDate) {
        Intrinsics.checkNotNullParameter(localDate, "<this>");
        return new DateInput(localDate.getDayOfMonth(), localDate.getMonthOfYear(), localDate.getYear());
    }
}
