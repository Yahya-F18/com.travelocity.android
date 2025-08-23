package fj1;

import aw3.InterfaceC5604i;
import com.expedia.bookings.utils.Constants;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.List;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import md0.ActivityDateRangeInput;
import md0.ActivityDestinationInput;
import md0.ActivitySearchFiltersInput;
import md0.ContextInput;
import md0.EnumC49377n4;
import md0.EnumC50008q4;
import md0.EnumC50603t1;
import md0.EnumC51026v4;
import md0.PaginationInput;
import org.jetbrains.annotations.NotNull;
import p401l7.C43175l0;

/* compiled from: LXSearchResultRepository.kt */
@Metadata(m122959d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J\u0084\u0001\u0010\u0018\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00170\u00160\u00152\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\b\u0010\t\u001a\u0004\u0018\u00010\b2\b\u0010\u000b\u001a\u0004\u0018\u00010\n2\b\u0010\r\u001a\u0004\u0018\u00010\f2\u000e\u0010\u0010\u001a\n\u0012\u0004\u0012\u00020\u000f\u0018\u00010\u000e2\u000e\u0010\u0012\u001a\n\u0012\u0004\u0012\u00020\u0011\u0018\u00010\u000e2\u000e\u0010\u0014\u001a\n\u0012\u0004\u0012\u00020\u0013\u0018\u00010\u000eH¦@¢\u0006\u0004\b\u0018\u0010\u0019¨\u0006\u001a"}, m122960d2 = {"Lfj1/j;", "", "Lmd0/u40;", "contextInput", "Lmd0/d1;", "dateRange", "Lmd0/m4;", "filters", "Lmd0/fm2;", "pagination", "Lmd0/e1;", "destination", "Lmd0/v4;", Constants.HOTEL_FILTER_SORT_KEY, "", "Lmd0/n4;", "searchOptions", "Lmd0/t1;", "activityGroupTypes", "Lmd0/q4;", "searchViewOptions", "Law3/i;", "Ll7/l0;", "Lfj1/d;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lmd0/u40;Lmd0/d1;Lmd0/m4;Lmd0/fm2;Lmd0/e1;Lmd0/v4;Ljava/util/List;Ljava/util/List;Ljava/util/List;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "activities_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: fj1.j */
/* loaded from: classes18.dex */
public interface InterfaceC27350j {
    /* renamed from: a */
    Object mo64786a(@NotNull ContextInput contextInput, @NotNull ActivityDateRangeInput activityDateRangeInput, ActivitySearchFiltersInput activitySearchFiltersInput, PaginationInput paginationInput, ActivityDestinationInput activityDestinationInput, EnumC51026v4 enumC51026v4, List<? extends EnumC49377n4> list, List<? extends EnumC50603t1> list2, List<? extends EnumC50008q4> list3, @NotNull Continuation<? super InterfaceC5604i<C43175l0<ActivityListTile>>> continuation);
}
