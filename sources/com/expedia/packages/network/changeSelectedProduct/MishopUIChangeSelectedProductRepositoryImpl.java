package com.expedia.packages.network.changeSelectedProduct;

import aw3.InterfaceC5604i;
import com.expedia.cars.search.suggestion.CarSuggestionAdapterViewModel;
import com.expedia.packages.utils.NetworkResult;
import java.util.List;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;
import md0.CarNaturalKeyInput;
import md0.FlightNaturalKeyInput;
import md0.PropertyNaturalKeyInput;
import md0.rd2;
import org.jetbrains.annotations.NotNull;
import p699wb.AndroidMishopSharedUIChangeSelectedProductMutation;

/* compiled from: MishopUIChangeSelectedProductRepositoryImpl.kt */
@Metadata(m122959d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0017\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005Jd\u0010\u0015\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00140\u00130\u00122\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u00062\u000e\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\t2\u000e\u0010\r\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\t2\u000e\u0010\u000f\u001a\n\u0012\u0004\u0012\u00020\u000e\u0018\u00010\t2\u0006\u0010\u0011\u001a\u00020\u0010H\u0096@¢\u0006\u0004\b\u0015\u0010\u0016R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0017¨\u0006\u0018"}, m122960d2 = {"Lcom/expedia/packages/network/changeSelectedProduct/MishopUIChangeSelectedProductRepositoryImpl;", "Lcom/expedia/packages/network/changeSelectedProduct/MishopUIChangeSelectedProductRepository;", "Lcom/expedia/packages/network/changeSelectedProduct/MishopUIChangeSelectedProductNetworkDataSource;", "networkDataSource", "<init>", "(Lcom/expedia/packages/network/changeSelectedProduct/MishopUIChangeSelectedProductNetworkDataSource;)V", "", "sessionId", "priceToken", "", "Lmd0/t13;", "properties", "Lmd0/pw;", CarSuggestionAdapterViewModel.LINE_OF_BUSINESS, "Lmd0/py0;", "flights", "Lmd0/rd2;", "changeAction", "Law3/i;", "Lcom/expedia/packages/utils/NetworkResult;", "Lwb/c$c;", "changeSelectedProduct", "(Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/util/List;Ljava/util/List;Lmd0/rd2;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/expedia/packages/network/changeSelectedProduct/MishopUIChangeSelectedProductNetworkDataSource;", "packages_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes6.dex */
public class MishopUIChangeSelectedProductRepositoryImpl implements MishopUIChangeSelectedProductRepository {
    public static final int $stable = 8;

    @NotNull
    private final MishopUIChangeSelectedProductNetworkDataSource networkDataSource;

    public MishopUIChangeSelectedProductRepositoryImpl(@NotNull MishopUIChangeSelectedProductNetworkDataSource networkDataSource) {
        Intrinsics.checkNotNullParameter(networkDataSource, "networkDataSource");
        this.networkDataSource = networkDataSource;
    }

    public static /* synthetic */ Object changeSelectedProduct$suspendImpl(MishopUIChangeSelectedProductRepositoryImpl mishopUIChangeSelectedProductRepositoryImpl, String str, String str2, List<PropertyNaturalKeyInput> list, List<CarNaturalKeyInput> list2, List<FlightNaturalKeyInput> list3, rd2 rd2Var, Continuation<? super InterfaceC5604i<NetworkResult<AndroidMishopSharedUIChangeSelectedProductMutation.Data>>> continuation) {
        return mishopUIChangeSelectedProductRepositoryImpl.networkDataSource.changeSelectedProduct(str, str2, list, list2, list3, rd2Var, continuation);
    }

    @Override // com.expedia.packages.network.changeSelectedProduct.MishopUIChangeSelectedProductRepository
    public Object changeSelectedProduct(@NotNull String str, @NotNull String str2, List<PropertyNaturalKeyInput> list, List<CarNaturalKeyInput> list2, List<FlightNaturalKeyInput> list3, @NotNull rd2 rd2Var, @NotNull Continuation<? super InterfaceC5604i<NetworkResult<AndroidMishopSharedUIChangeSelectedProductMutation.Data>>> continuation) {
        return changeSelectedProduct$suspendImpl(this, str, str2, list, list2, list3, rd2Var, continuation);
    }
}
