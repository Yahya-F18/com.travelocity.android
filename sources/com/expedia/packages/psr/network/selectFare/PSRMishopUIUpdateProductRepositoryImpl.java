package com.expedia.packages.psr.network.selectFare;

import aw3.InterfaceC5604i;
import com.expedia.packages.utils.NetworkResult;
import java.util.List;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;
import md0.ActivityUpdateInput;
import md0.FlightNaturalKeyInput;
import org.jetbrains.annotations.NotNull;
import p699wb.AndroidMishopSharedUIUpdateProductMutation;

/* compiled from: PSRMishopUIUpdateProductRepositoryImpl.kt */
@Metadata(m122959d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0017\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005JH\u0010\u0011\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00100\u000f0\u000e2\u0006\u0010\u0007\u001a\u00020\u00062\b\u0010\b\u001a\u0004\u0018\u00010\u00062\u000e\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\t2\b\u0010\r\u001a\u0004\u0018\u00010\fH\u0096@¢\u0006\u0004\b\u0011\u0010\u0012R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0013¨\u0006\u0014"}, m122960d2 = {"Lcom/expedia/packages/psr/network/selectFare/PSRMishopUIUpdateProductRepositoryImpl;", "Lcom/expedia/packages/psr/network/selectFare/PSRMishopUIUpdateProductRepository;", "Lcom/expedia/packages/psr/network/selectFare/PSRMishopUIUpdateProductNetworkDataSource;", "networkDataSource", "<init>", "(Lcom/expedia/packages/psr/network/selectFare/PSRMishopUIUpdateProductNetworkDataSource;)V", "", "multiItemSessionId", "priceToken", "", "Lmd0/py0;", "flights", "Lmd0/k5;", "activity", "Law3/i;", "Lcom/expedia/packages/utils/NetworkResult;", "Lwb/d$b;", "updateProduct", "(Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Lmd0/k5;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/expedia/packages/psr/network/selectFare/PSRMishopUIUpdateProductNetworkDataSource;", "packages_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes6.dex */
public class PSRMishopUIUpdateProductRepositoryImpl implements PSRMishopUIUpdateProductRepository {
    public static final int $stable = 8;

    @NotNull
    private final PSRMishopUIUpdateProductNetworkDataSource networkDataSource;

    public PSRMishopUIUpdateProductRepositoryImpl(@NotNull PSRMishopUIUpdateProductNetworkDataSource networkDataSource) {
        Intrinsics.checkNotNullParameter(networkDataSource, "networkDataSource");
        this.networkDataSource = networkDataSource;
    }

    public static /* synthetic */ Object updateProduct$suspendImpl(PSRMishopUIUpdateProductRepositoryImpl pSRMishopUIUpdateProductRepositoryImpl, String str, String str2, List<FlightNaturalKeyInput> list, ActivityUpdateInput activityUpdateInput, Continuation<? super InterfaceC5604i<NetworkResult<AndroidMishopSharedUIUpdateProductMutation.Data>>> continuation) {
        return pSRMishopUIUpdateProductRepositoryImpl.networkDataSource.updateProduct(str, str2, list, activityUpdateInput, continuation);
    }

    @Override // com.expedia.packages.psr.network.selectFare.PSRMishopUIUpdateProductRepository
    public Object updateProduct(@NotNull String str, String str2, List<FlightNaturalKeyInput> list, ActivityUpdateInput activityUpdateInput, @NotNull Continuation<? super InterfaceC5604i<NetworkResult<AndroidMishopSharedUIUpdateProductMutation.Data>>> continuation) {
        return updateProduct$suspendImpl(this, str, str2, list, activityUpdateInput, continuation);
    }
}
