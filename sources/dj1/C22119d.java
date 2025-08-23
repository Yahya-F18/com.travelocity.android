package dj1;

import aw3.InterfaceC5604i;
import com.expedia.bookings.utils.Constants;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import ej1.C24952a;
import fj1.ActivityListTile;
import fj1.InterfaceC27350j;
import java.util.List;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import ma.AbstractC46506w0;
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
import p401l7.AbstractC43179n0;
import p401l7.C43171j0;
import p401l7.C43173k0;
import p401l7.C43175l0;
import sk.ActivityNewSearchResultsQuery;
import uz2.InterfaceC76873n;

/* compiled from: LXSearchResultRepositoryImpl.kt */
@Metadata(m122959d1 = {"\u0000h\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B\u0019\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0084\u0001\u0010\u001e\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001d0\u001c0\u001b2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\n2\b\u0010\r\u001a\u0004\u0018\u00010\f2\b\u0010\u000f\u001a\u0004\u0018\u00010\u000e2\b\u0010\u0011\u001a\u0004\u0018\u00010\u00102\b\u0010\u0013\u001a\u0004\u0018\u00010\u00122\u000e\u0010\u0016\u001a\n\u0012\u0004\u0012\u00020\u0015\u0018\u00010\u00142\u000e\u0010\u0018\u001a\n\u0012\u0004\u0012\u00020\u0017\u0018\u00010\u00142\u000e\u0010\u001a\u001a\n\u0012\u0004\u0012\u00020\u0019\u0018\u00010\u0014H\u0096@¢\u0006\u0004\b\u001e\u0010\u001fR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001e\u0010 R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b!\u0010\"R\u0018\u0010&\u001a\u0004\u0018\u00010#8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b$\u0010%¨\u0006'"}, m122960d2 = {"Ldj1/d;", "Lfj1/j;", "Luz2/n;", "sharedUIRepo", "Lej1/a;", "lxSearchResultMapper", "<init>", "(Luz2/n;Lej1/a;)V", "Lmd0/u40;", "contextInput", "Lmd0/d1;", "dateRange", "Lmd0/m4;", "filters", "Lmd0/fm2;", "pagination", "Lmd0/e1;", "destination", "Lmd0/v4;", Constants.HOTEL_FILTER_SORT_KEY, "", "Lmd0/n4;", "searchOptions", "Lmd0/t1;", "activityGroupTypes", "Lmd0/q4;", "searchViewOptions", "Law3/i;", "Ll7/l0;", "Lfj1/d;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lmd0/u40;Lmd0/d1;Lmd0/m4;Lmd0/fm2;Lmd0/e1;Lmd0/v4;Ljava/util/List;Ljava/util/List;Ljava/util/List;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Luz2/n;", "b", "Lej1/a;", "Ldj1/b;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Ldj1/b;", "currentPagingSource", "activities_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: dj1.d */
/* loaded from: classes18.dex */
public final class C22119d implements InterfaceC27350j {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC76873n sharedUIRepo;

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final C24952a lxSearchResultMapper;

    /* renamed from: c, reason: from kotlin metadata */
    public C22117b currentPagingSource;

    public C22119d(@NotNull InterfaceC76873n sharedUIRepo, @NotNull C24952a lxSearchResultMapper) {
        Intrinsics.checkNotNullParameter(sharedUIRepo, "sharedUIRepo");
        Intrinsics.checkNotNullParameter(lxSearchResultMapper, "lxSearchResultMapper");
        this.sharedUIRepo = sharedUIRepo;
        this.lxSearchResultMapper = lxSearchResultMapper;
    }

    /* renamed from: c */
    public static final AbstractC43179n0 m64785c(C22119d c22119d, ActivityNewSearchResultsQuery activityNewSearchResultsQuery) {
        C22117b c22117b = new C22117b(c22119d.sharedUIRepo, activityNewSearchResultsQuery, c22119d.lxSearchResultMapper);
        c22119d.currentPagingSource = c22117b;
        return c22117b;
    }

    @Override // fj1.InterfaceC27350j
    /* renamed from: a */
    public Object mo64786a(@NotNull ContextInput contextInput, @NotNull ActivityDateRangeInput activityDateRangeInput, ActivitySearchFiltersInput activitySearchFiltersInput, PaginationInput paginationInput, ActivityDestinationInput activityDestinationInput, EnumC51026v4 enumC51026v4, List<? extends EnumC49377n4> list, List<? extends EnumC50603t1> list2, List<? extends EnumC50008q4> list3, @NotNull Continuation<? super InterfaceC5604i<C43175l0<ActivityListTile>>> continuation) {
        AbstractC46506w0.Companion companion = AbstractC46506w0.INSTANCE;
        final ActivityNewSearchResultsQuery activityNewSearchResultsQuery = new ActivityNewSearchResultsQuery(contextInput, activityDateRangeInput, companion.m146519c(activitySearchFiltersInput), companion.m146519c(paginationInput), companion.m146519c(activityDestinationInput), companion.m146519c(enumC51026v4), companion.m146519c(list), companion.m146519c(list2), companion.m146519c(list3), null, 512, null);
        return new C43171j0(new C43173k0(50, 1, false, 0, 0, 0, 60, null), null, new Function0() { // from class: dj1.c
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return C22119d.m64785c(this.f76397d, activityNewSearchResultsQuery);
            }
        }, 2, null).m136234a();
    }
}
