package com.expedia.packages.psr.network.sortAndFilter;

import aw3.InterfaceC5604i;
import com.expedia.packages.utils.NetworkResult;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import md0.MultiItemSearchContextInput;
import org.jetbrains.annotations.NotNull;
import p699wb.PackageSearchSortAndFilterQuery;

/* compiled from: PSRSortAndFilterRepository.kt */
@Metadata(m122959d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J$\u0010\u0007\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u00050\u00042\u0006\u0010\u0003\u001a\u00020\u0002H¦@¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, m122960d2 = {"Lcom/expedia/packages/psr/network/sortAndFilter/PSRSortAndFilterRepository;", "", "Lmd0/nd2;", "multiItemSearchContextInput", "Law3/i;", "Lcom/expedia/packages/utils/NetworkResult;", "Lwb/u0$b;", "fetchSortAndFilters", "(Lmd0/nd2;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "packages_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes6.dex */
public interface PSRSortAndFilterRepository {
    Object fetchSortAndFilters(@NotNull MultiItemSearchContextInput multiItemSearchContextInput, @NotNull Continuation<? super InterfaceC5604i<NetworkResult<PackageSearchSortAndFilterQuery.Data>>> continuation);
}
