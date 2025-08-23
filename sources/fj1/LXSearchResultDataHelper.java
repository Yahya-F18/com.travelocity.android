package fj1;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.bookings.utils.Constants;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import gj1.AbstractC30192a;
import java.util.List;
import kotlin.InterfaceC53426d3;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import md0.ActivityDateRangeInput;
import md0.ActivityDestinationInput;
import md0.ActivitySearchFiltersInput;
import md0.EnumC49377n4;
import md0.EnumC50008q4;
import md0.EnumC50603t1;
import md0.EnumC51026v4;
import md0.PaginationInput;
import org.jetbrains.annotations.NotNull;
import p604sw.AndroidOneKeyLoyaltyBannerQuery;
import uz2.AbstractC76863d;

/* compiled from: LXSearchResultDataHelper.kt */
@Metadata(m122959d1 = {"\u0000r\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u001d\b\u0087\b\u0018\u00002\u00020\u0001B\u0093\u0001\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\n\u0012\u000e\u0010\u000e\u001a\n\u0012\u0004\u0012\u00020\r\u0018\u00010\f\u0012\u000e\u0010\u0010\u001a\n\u0012\u0004\u0012\u00020\u000f\u0018\u00010\f\u0012\u000e\u0010\u0012\u001a\n\u0012\u0004\u0012\u00020\u0011\u0018\u00010\f\u0012\u0012\u0010\u0016\u001a\u000e\u0012\u0004\u0012\u00020\u0014\u0012\u0004\u0012\u00020\u00150\u0013\u0012\u0016\b\u0002\u0010\u001a\u001a\u0010\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00190\u0018\u0018\u00010\u0017¢\u0006\u0004\b\u001b\u0010\u001cJ\u0010\u0010\u001e\u001a\u00020\u001dHÖ\u0001¢\u0006\u0004\b\u001e\u0010\u001fJ\u0010\u0010!\u001a\u00020 HÖ\u0001¢\u0006\u0004\b!\u0010\"J\u001a\u0010%\u001a\u00020$2\b\u0010#\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b%\u0010&R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b'\u0010(\u001a\u0004\b)\u0010*R\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b+\u0010,\u001a\u0004\b-\u0010.R\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b)\u0010/\u001a\u0004\b0\u00101R\u0019\u0010\t\u001a\u0004\u0018\u00010\b8\u0006¢\u0006\f\n\u0004\b2\u00103\u001a\u0004\b2\u00104R\u0019\u0010\u000b\u001a\u0004\u0018\u00010\n8\u0006¢\u0006\f\n\u0004\b-\u00105\u001a\u0004\b6\u00107R\u001f\u0010\u000e\u001a\n\u0012\u0004\u0012\u00020\r\u0018\u00010\f8\u0006¢\u0006\f\n\u0004\b8\u00109\u001a\u0004\b:\u0010;R\u001f\u0010\u0010\u001a\n\u0012\u0004\u0012\u00020\u000f\u0018\u00010\f8\u0006¢\u0006\f\n\u0004\b0\u00109\u001a\u0004\b'\u0010;R\u001f\u0010\u0012\u001a\n\u0012\u0004\u0012\u00020\u0011\u0018\u00010\f8\u0006¢\u0006\f\n\u0004\b:\u00109\u001a\u0004\b<\u0010;R#\u0010\u0016\u001a\u000e\u0012\u0004\u0012\u00020\u0014\u0012\u0004\u0012\u00020\u00150\u00138\u0006¢\u0006\f\n\u0004\b<\u0010=\u001a\u0004\b+\u0010>R%\u0010\u001a\u001a\u0010\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00190\u0018\u0018\u00010\u00178\u0006¢\u0006\f\n\u0004\b6\u0010?\u001a\u0004\b8\u0010@¨\u0006A"}, m122960d2 = {"Lfj1/i;", "", "Lmd0/d1;", "dateRange", "Lmd0/m4;", "filters", "Lmd0/fm2;", "pagination", "Lmd0/e1;", "destination", "Lmd0/v4;", Constants.HOTEL_FILTER_SORT_KEY, "", "Lmd0/n4;", "searchOptions", "Lmd0/t1;", "activityGroupTypes", "Lmd0/q4;", "searchViewOptions", "Lkotlin/Function1;", "Lgj1/a;", "", "compactCardInteractions", "Ln0/d3;", "Luz2/d;", "Lsw/a$b;", "oneKeyState", "<init>", "(Lmd0/d1;Lmd0/m4;Lmd0/fm2;Lmd0/e1;Lmd0/v4;Ljava/util/List;Ljava/util/List;Ljava/util/List;Lkotlin/jvm/functions/Function1;Ln0/d3;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lmd0/d1;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()Lmd0/d1;", "b", "Lmd0/m4;", "e", "()Lmd0/m4;", "Lmd0/fm2;", "g", "()Lmd0/fm2;", "d", "Lmd0/e1;", "()Lmd0/e1;", "Lmd0/v4;", "j", "()Lmd0/v4;", PhoneLaunchActivity.TAG, "Ljava/util/List;", "h", "()Ljava/util/List;", "i", "Lkotlin/jvm/functions/Function1;", "()Lkotlin/jvm/functions/Function1;", "Ln0/d3;", "()Ln0/d3;", "activities_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: fj1.i, reason: from toString */
/* loaded from: classes18.dex */
public final /* data */ class LXSearchResultDataHelper {

    /* renamed from: k */
    public static final int f100575k = 8;

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final ActivityDateRangeInput dateRange;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    public final ActivitySearchFiltersInput filters;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    public final PaginationInput pagination;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    public final ActivityDestinationInput destination;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    public final EnumC51026v4 sort;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    public final List<EnumC49377n4> searchOptions;

    /* renamed from: g, reason: from kotlin metadata and from toString */
    public final List<EnumC50603t1> activityGroupTypes;

    /* renamed from: h, reason: from kotlin metadata and from toString */
    public final List<EnumC50008q4> searchViewOptions;

    /* renamed from: i, reason: from kotlin metadata and from toString */
    @NotNull
    public final Function1<AbstractC30192a, Unit> compactCardInteractions;

    /* renamed from: j, reason: from kotlin metadata and from toString */
    public final InterfaceC53426d3<AbstractC76863d<AndroidOneKeyLoyaltyBannerQuery.Data>> oneKeyState;

    /* JADX WARN: Multi-variable type inference failed */
    public LXSearchResultDataHelper(@NotNull ActivityDateRangeInput dateRange, ActivitySearchFiltersInput activitySearchFiltersInput, PaginationInput paginationInput, ActivityDestinationInput activityDestinationInput, EnumC51026v4 enumC51026v4, List<? extends EnumC49377n4> list, List<? extends EnumC50603t1> list2, List<? extends EnumC50008q4> list3, @NotNull Function1<? super AbstractC30192a, Unit> compactCardInteractions, InterfaceC53426d3<? extends AbstractC76863d<AndroidOneKeyLoyaltyBannerQuery.Data>> interfaceC53426d3) {
        Intrinsics.checkNotNullParameter(dateRange, "dateRange");
        Intrinsics.checkNotNullParameter(compactCardInteractions, "compactCardInteractions");
        this.dateRange = dateRange;
        this.filters = activitySearchFiltersInput;
        this.pagination = paginationInput;
        this.destination = activityDestinationInput;
        this.sort = enumC51026v4;
        this.searchOptions = list;
        this.activityGroupTypes = list2;
        this.searchViewOptions = list3;
        this.compactCardInteractions = compactCardInteractions;
        this.oneKeyState = interfaceC53426d3;
    }

    /* renamed from: a */
    public final List<EnumC50603t1> m81292a() {
        return this.activityGroupTypes;
    }

    @NotNull
    /* renamed from: b */
    public final Function1<AbstractC30192a, Unit> m81293b() {
        return this.compactCardInteractions;
    }

    @NotNull
    /* renamed from: c, reason: from getter */
    public final ActivityDateRangeInput getDateRange() {
        return this.dateRange;
    }

    /* renamed from: d, reason: from getter */
    public final ActivityDestinationInput getDestination() {
        return this.destination;
    }

    /* renamed from: e, reason: from getter */
    public final ActivitySearchFiltersInput getFilters() {
        return this.filters;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof LXSearchResultDataHelper)) {
            return false;
        }
        LXSearchResultDataHelper lXSearchResultDataHelper = (LXSearchResultDataHelper) other;
        return Intrinsics.m123810e(this.dateRange, lXSearchResultDataHelper.dateRange) && Intrinsics.m123810e(this.filters, lXSearchResultDataHelper.filters) && Intrinsics.m123810e(this.pagination, lXSearchResultDataHelper.pagination) && Intrinsics.m123810e(this.destination, lXSearchResultDataHelper.destination) && this.sort == lXSearchResultDataHelper.sort && Intrinsics.m123810e(this.searchOptions, lXSearchResultDataHelper.searchOptions) && Intrinsics.m123810e(this.activityGroupTypes, lXSearchResultDataHelper.activityGroupTypes) && Intrinsics.m123810e(this.searchViewOptions, lXSearchResultDataHelper.searchViewOptions) && Intrinsics.m123810e(this.compactCardInteractions, lXSearchResultDataHelper.compactCardInteractions) && Intrinsics.m123810e(this.oneKeyState, lXSearchResultDataHelper.oneKeyState);
    }

    /* renamed from: f */
    public final InterfaceC53426d3<AbstractC76863d<AndroidOneKeyLoyaltyBannerQuery.Data>> m81297f() {
        return this.oneKeyState;
    }

    /* renamed from: g, reason: from getter */
    public final PaginationInput getPagination() {
        return this.pagination;
    }

    /* renamed from: h */
    public final List<EnumC49377n4> m81299h() {
        return this.searchOptions;
    }

    public int hashCode() {
        int iHashCode = this.dateRange.hashCode() * 31;
        ActivitySearchFiltersInput activitySearchFiltersInput = this.filters;
        int iHashCode2 = (iHashCode + (activitySearchFiltersInput == null ? 0 : activitySearchFiltersInput.hashCode())) * 31;
        PaginationInput paginationInput = this.pagination;
        int iHashCode3 = (iHashCode2 + (paginationInput == null ? 0 : paginationInput.hashCode())) * 31;
        ActivityDestinationInput activityDestinationInput = this.destination;
        int iHashCode4 = (iHashCode3 + (activityDestinationInput == null ? 0 : activityDestinationInput.hashCode())) * 31;
        EnumC51026v4 enumC51026v4 = this.sort;
        int iHashCode5 = (iHashCode4 + (enumC51026v4 == null ? 0 : enumC51026v4.hashCode())) * 31;
        List<EnumC49377n4> list = this.searchOptions;
        int iHashCode6 = (iHashCode5 + (list == null ? 0 : list.hashCode())) * 31;
        List<EnumC50603t1> list2 = this.activityGroupTypes;
        int iHashCode7 = (iHashCode6 + (list2 == null ? 0 : list2.hashCode())) * 31;
        List<EnumC50008q4> list3 = this.searchViewOptions;
        int iHashCode8 = (((iHashCode7 + (list3 == null ? 0 : list3.hashCode())) * 31) + this.compactCardInteractions.hashCode()) * 31;
        InterfaceC53426d3<AbstractC76863d<AndroidOneKeyLoyaltyBannerQuery.Data>> interfaceC53426d3 = this.oneKeyState;
        return iHashCode8 + (interfaceC53426d3 != null ? interfaceC53426d3.hashCode() : 0);
    }

    /* renamed from: i */
    public final List<EnumC50008q4> m81300i() {
        return this.searchViewOptions;
    }

    /* renamed from: j, reason: from getter */
    public final EnumC51026v4 getSort() {
        return this.sort;
    }

    @NotNull
    public String toString() {
        return "LXSearchResultDataHelper(dateRange=" + this.dateRange + ", filters=" + this.filters + ", pagination=" + this.pagination + ", destination=" + this.destination + ", sort=" + this.sort + ", searchOptions=" + this.searchOptions + ", activityGroupTypes=" + this.activityGroupTypes + ", searchViewOptions=" + this.searchViewOptions + ", compactCardInteractions=" + this.compactCardInteractions + ", oneKeyState=" + this.oneKeyState + ")";
    }
}
