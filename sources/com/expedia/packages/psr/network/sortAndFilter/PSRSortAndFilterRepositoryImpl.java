package com.expedia.packages.psr.network.sortAndFilter;

import aw3.InterfaceC5604i;
import com.expedia.packages.utils.NetworkResult;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;
import md0.MultiItemSearchContextInput;
import org.jetbrains.annotations.NotNull;
import p699wb.PackageSearchSortAndFilterQuery;

/* compiled from: PSRSortAndFilterRepositoryImpl.kt */
@Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0017\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J$\u0010\u000b\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\n0\t0\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0096@¢\u0006\u0004\b\u000b\u0010\fR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\r¨\u0006\u000e"}, m122960d2 = {"Lcom/expedia/packages/psr/network/sortAndFilter/PSRSortAndFilterRepositoryImpl;", "Lcom/expedia/packages/psr/network/sortAndFilter/PSRSortAndFilterRepository;", "Lcom/expedia/packages/psr/network/sortAndFilter/PSRSortAndFilterNetworkDataSource;", "networkDataSource", "<init>", "(Lcom/expedia/packages/psr/network/sortAndFilter/PSRSortAndFilterNetworkDataSource;)V", "Lmd0/nd2;", "multiItemSearchContextInput", "Law3/i;", "Lcom/expedia/packages/utils/NetworkResult;", "Lwb/u0$b;", "fetchSortAndFilters", "(Lmd0/nd2;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/expedia/packages/psr/network/sortAndFilter/PSRSortAndFilterNetworkDataSource;", "packages_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes6.dex */
public class PSRSortAndFilterRepositoryImpl implements PSRSortAndFilterRepository {
    public static final int $stable = 8;

    @NotNull
    private final PSRSortAndFilterNetworkDataSource networkDataSource;

    public PSRSortAndFilterRepositoryImpl(@NotNull PSRSortAndFilterNetworkDataSource networkDataSource) {
        Intrinsics.checkNotNullParameter(networkDataSource, "networkDataSource");
        this.networkDataSource = networkDataSource;
    }

    public static /* synthetic */ Object fetchSortAndFilters$suspendImpl(PSRSortAndFilterRepositoryImpl pSRSortAndFilterRepositoryImpl, MultiItemSearchContextInput multiItemSearchContextInput, Continuation<? super InterfaceC5604i<NetworkResult<PackageSearchSortAndFilterQuery.Data>>> continuation) {
        return pSRSortAndFilterRepositoryImpl.networkDataSource.fetchSortAndFilters(multiItemSearchContextInput, continuation);
    }

    @Override // com.expedia.packages.psr.network.sortAndFilter.PSRSortAndFilterRepository
    public Object fetchSortAndFilters(@NotNull MultiItemSearchContextInput multiItemSearchContextInput, @NotNull Continuation<? super InterfaceC5604i<NetworkResult<PackageSearchSortAndFilterQuery.Data>>> continuation) {
        return fetchSortAndFilters$suspendImpl(this, multiItemSearchContextInput, continuation);
    }
}
