package com.expedia.packages.psr.network.removeProduct;

import aw3.InterfaceC5604i;
import com.expedia.cars.search.suggestion.CarSuggestionAdapterViewModel;
import com.expedia.packages.utils.NetworkResult;
import java.util.List;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import md0.ActivityNaturalKeyInput;
import md0.CarNaturalKeyInput;
import md0.GroundTransfersNaturalKeyInput;
import org.jetbrains.annotations.NotNull;
import p699wb.PackagesRemoveProductMutation;

/* compiled from: PackagesRemoveProductRepository.kt */
@Metadata(m122959d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001JT\u0010\u000e\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\r0\f0\u000b2\u0006\u0010\u0003\u001a\u00020\u00022\u000e\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u00042\u000e\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u00042\u000e\u0010\n\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\u0004H¦@¢\u0006\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, m122960d2 = {"Lcom/expedia/packages/psr/network/removeProduct/PackagesRemoveProductRepository;", "", "", "multiItemSessionId", "", "Lmd0/pw;", CarSuggestionAdapterViewModel.LINE_OF_BUSINESS, "Lmd0/t2;", "activities", "Lmd0/kf1;", "groundTransfers", "Law3/i;", "Lcom/expedia/packages/utils/NetworkResult;", "Lwb/x0$b;", "removeProduct", "(Ljava/lang/String;Ljava/util/List;Ljava/util/List;Ljava/util/List;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "packages_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes6.dex */
public interface PackagesRemoveProductRepository {
    Object removeProduct(@NotNull String str, List<CarNaturalKeyInput> list, List<ActivityNaturalKeyInput> list2, List<GroundTransfersNaturalKeyInput> list3, @NotNull Continuation<? super InterfaceC5604i<NetworkResult<PackagesRemoveProductMutation.Data>>> continuation);
}
