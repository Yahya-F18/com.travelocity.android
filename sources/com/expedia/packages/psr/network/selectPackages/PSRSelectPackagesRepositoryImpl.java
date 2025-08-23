package com.expedia.packages.psr.network.selectPackages;

import aw3.InterfaceC5604i;
import com.expedia.packages.utils.NetworkResult;
import kotlin.Metadata;
import kotlin.PackageSearchCardAction;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import p699wb.AndroidPackageSearchSelectPackagesMutation;

/* compiled from: PSRSelectPackagesRepositoryImpl.kt */
@Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\b\u0017\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J$\u0010\u000b\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\n0\t0\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0096@¢\u0006\u0004\b\u000b\u0010\fJ,\u0010\u000b\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\n0\t0\b2\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u000f\u001a\u00020\rH\u0096@¢\u0006\u0004\b\u000b\u0010\u0010R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0011¨\u0006\u0012"}, m122960d2 = {"Lcom/expedia/packages/psr/network/selectPackages/PSRSelectPackagesRepositoryImpl;", "Lcom/expedia/packages/psr/network/selectPackages/PSRSelectPackagesRepository;", "Lcom/expedia/packages/psr/network/selectPackages/PSRSelectPackagesNetworkDataSource;", "networkDataSource", "<init>", "(Lcom/expedia/packages/psr/network/selectPackages/PSRSelectPackagesNetworkDataSource;)V", "Ldh1/l;", "packageSearchCardAction", "Law3/i;", "Lcom/expedia/packages/utils/NetworkResult;", "Lwb/e$c;", "selectPackages", "(Ldh1/l;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "sessionID", "packageOfferID", "(Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/expedia/packages/psr/network/selectPackages/PSRSelectPackagesNetworkDataSource;", "packages_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes6.dex */
public class PSRSelectPackagesRepositoryImpl implements PSRSelectPackagesRepository {
    public static final int $stable = 8;

    @NotNull
    private final PSRSelectPackagesNetworkDataSource networkDataSource;

    public PSRSelectPackagesRepositoryImpl(@NotNull PSRSelectPackagesNetworkDataSource networkDataSource) {
        Intrinsics.checkNotNullParameter(networkDataSource, "networkDataSource");
        this.networkDataSource = networkDataSource;
    }

    public static /* synthetic */ Object selectPackages$suspendImpl(PSRSelectPackagesRepositoryImpl pSRSelectPackagesRepositoryImpl, PackageSearchCardAction packageSearchCardAction, Continuation<? super InterfaceC5604i<NetworkResult<AndroidPackageSearchSelectPackagesMutation.Data>>> continuation) {
        return pSRSelectPackagesRepositoryImpl.networkDataSource.selectPackages(packageSearchCardAction, continuation);
    }

    @Override // com.expedia.packages.psr.network.selectPackages.PSRSelectPackagesRepository
    public Object selectPackages(@NotNull PackageSearchCardAction packageSearchCardAction, @NotNull Continuation<? super InterfaceC5604i<NetworkResult<AndroidPackageSearchSelectPackagesMutation.Data>>> continuation) {
        return selectPackages$suspendImpl(this, packageSearchCardAction, continuation);
    }

    public static /* synthetic */ Object selectPackages$suspendImpl(PSRSelectPackagesRepositoryImpl pSRSelectPackagesRepositoryImpl, String str, String str2, Continuation<? super InterfaceC5604i<NetworkResult<AndroidPackageSearchSelectPackagesMutation.Data>>> continuation) {
        return pSRSelectPackagesRepositoryImpl.networkDataSource.selectPackages(str, str2, continuation);
    }

    @Override // com.expedia.packages.psr.network.selectPackages.PSRSelectPackagesRepository
    public Object selectPackages(@NotNull String str, @NotNull String str2, @NotNull Continuation<? super InterfaceC5604i<NetworkResult<AndroidPackageSearchSelectPackagesMutation.Data>>> continuation) {
        return selectPackages$suspendImpl(this, str, str2, continuation);
    }
}
