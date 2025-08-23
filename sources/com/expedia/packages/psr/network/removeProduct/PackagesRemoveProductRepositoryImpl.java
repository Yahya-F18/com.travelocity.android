package com.expedia.packages.psr.network.removeProduct;

import aw3.InterfaceC5604i;
import com.expedia.cars.search.suggestion.CarSuggestionAdapterViewModel;
import com.expedia.packages.utils.NetworkResult;
import java.util.List;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;
import md0.ActivityNaturalKeyInput;
import md0.CarNaturalKeyInput;
import md0.GroundTransfersNaturalKeyInput;
import org.jetbrains.annotations.NotNull;
import p699wb.PackagesRemoveProductMutation;

/* compiled from: PackagesRemoveProductRepositoryImpl.kt */
@Metadata(m122959d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0017\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005JT\u0010\u0012\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00110\u00100\u000f2\u0006\u0010\u0007\u001a\u00020\u00062\u000e\u0010\n\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\b2\u000e\u0010\f\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\b2\u000e\u0010\u000e\u001a\n\u0012\u0004\u0012\u00020\r\u0018\u00010\bH\u0096@¢\u0006\u0004\b\u0012\u0010\u0013R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0014¨\u0006\u0015"}, m122960d2 = {"Lcom/expedia/packages/psr/network/removeProduct/PackagesRemoveProductRepositoryImpl;", "Lcom/expedia/packages/psr/network/removeProduct/PackagesRemoveProductRepository;", "Lcom/expedia/packages/psr/network/removeProduct/PackagesRemoveProductNetworkDataSource;", "networkDataSource", "<init>", "(Lcom/expedia/packages/psr/network/removeProduct/PackagesRemoveProductNetworkDataSource;)V", "", "multiItemSessionId", "", "Lmd0/pw;", CarSuggestionAdapterViewModel.LINE_OF_BUSINESS, "Lmd0/t2;", "activities", "Lmd0/kf1;", "groundTransfers", "Law3/i;", "Lcom/expedia/packages/utils/NetworkResult;", "Lwb/x0$b;", "removeProduct", "(Ljava/lang/String;Ljava/util/List;Ljava/util/List;Ljava/util/List;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/expedia/packages/psr/network/removeProduct/PackagesRemoveProductNetworkDataSource;", "packages_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes6.dex */
public class PackagesRemoveProductRepositoryImpl implements PackagesRemoveProductRepository {
    public static final int $stable = 8;

    @NotNull
    private final PackagesRemoveProductNetworkDataSource networkDataSource;

    public PackagesRemoveProductRepositoryImpl(@NotNull PackagesRemoveProductNetworkDataSource networkDataSource) {
        Intrinsics.checkNotNullParameter(networkDataSource, "networkDataSource");
        this.networkDataSource = networkDataSource;
    }

    public static /* synthetic */ Object removeProduct$suspendImpl(PackagesRemoveProductRepositoryImpl packagesRemoveProductRepositoryImpl, String str, List<CarNaturalKeyInput> list, List<ActivityNaturalKeyInput> list2, List<GroundTransfersNaturalKeyInput> list3, Continuation<? super InterfaceC5604i<NetworkResult<PackagesRemoveProductMutation.Data>>> continuation) {
        return packagesRemoveProductRepositoryImpl.networkDataSource.removeProduct(str, list, list2, list3, continuation);
    }

    @Override // com.expedia.packages.psr.network.removeProduct.PackagesRemoveProductRepository
    public Object removeProduct(@NotNull String str, List<CarNaturalKeyInput> list, List<ActivityNaturalKeyInput> list2, List<GroundTransfersNaturalKeyInput> list3, @NotNull Continuation<? super InterfaceC5604i<NetworkResult<PackagesRemoveProductMutation.Data>>> continuation) {
        return removeProduct$suspendImpl(this, str, list, list2, list3, continuation);
    }
}
