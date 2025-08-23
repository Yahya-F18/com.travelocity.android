package com.expedia.packages.psr.network.primers;

import aw3.InterfaceC5604i;
import com.expedia.packages.utils.NetworkResult;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import p699wb.PackageDetailsPrimersQuery;

/* compiled from: PSRPrimersRepositoryImpl.kt */
@Metadata(m122959d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J.\u0010\f\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000b0\n0\t2\u0006\u0010\u0007\u001a\u00020\u00062\b\u0010\b\u001a\u0004\u0018\u00010\u0006H\u0096@¢\u0006\u0004\b\f\u0010\rR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u000e¨\u0006\u000f"}, m122960d2 = {"Lcom/expedia/packages/psr/network/primers/PSRPrimersRepositoryImpl;", "Lcom/expedia/packages/psr/network/primers/PSRPrimersRepository;", "Lcom/expedia/packages/psr/network/primers/PSRPrimersNetworkDataSource;", "networkDataSource", "<init>", "(Lcom/expedia/packages/psr/network/primers/PSRPrimersNetworkDataSource;)V", "", "sessionId", "priceToken", "Law3/i;", "Lcom/expedia/packages/utils/NetworkResult;", "Lwb/r0$m;", "primers", "(Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/expedia/packages/psr/network/primers/PSRPrimersNetworkDataSource;", "packages_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes6.dex */
public final class PSRPrimersRepositoryImpl implements PSRPrimersRepository {
    public static final int $stable = 8;

    @NotNull
    private final PSRPrimersNetworkDataSource networkDataSource;

    public PSRPrimersRepositoryImpl(@NotNull PSRPrimersNetworkDataSource networkDataSource) {
        Intrinsics.checkNotNullParameter(networkDataSource, "networkDataSource");
        this.networkDataSource = networkDataSource;
    }

    @Override // com.expedia.packages.psr.network.primers.PSRPrimersRepository
    public Object primers(@NotNull String str, String str2, @NotNull Continuation<? super InterfaceC5604i<NetworkResult<PackageDetailsPrimersQuery.Data>>> continuation) {
        return this.networkDataSource.primers(str, str2, continuation);
    }
}
