package com.expedia.packages.network.changeSelectedProduct;

import aw3.InterfaceC5604i;
import com.expedia.cars.search.suggestion.CarSuggestionAdapterViewModel;
import com.expedia.packages.utils.NetworkResult;
import java.util.List;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import md0.CarNaturalKeyInput;
import md0.FlightNaturalKeyInput;
import md0.PropertyNaturalKeyInput;
import md0.rd2;
import org.jetbrains.annotations.NotNull;
import p699wb.AndroidMishopSharedUIChangeSelectedProductMutation;

/* compiled from: MishopUIChangeSelectedProductRepository.kt */
@Metadata(m122959d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001Jd\u0010\u0011\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00100\u000f0\u000e2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u00022\u000e\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u00052\u000e\u0010\t\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u00052\u000e\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\u00052\u0006\u0010\r\u001a\u00020\fH¦@¢\u0006\u0004\b\u0011\u0010\u0012¨\u0006\u0013"}, m122960d2 = {"Lcom/expedia/packages/network/changeSelectedProduct/MishopUIChangeSelectedProductRepository;", "", "", "sessionId", "priceToken", "", "Lmd0/t13;", "properties", "Lmd0/pw;", CarSuggestionAdapterViewModel.LINE_OF_BUSINESS, "Lmd0/py0;", "flights", "Lmd0/rd2;", "changeAction", "Law3/i;", "Lcom/expedia/packages/utils/NetworkResult;", "Lwb/c$c;", "changeSelectedProduct", "(Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/util/List;Ljava/util/List;Lmd0/rd2;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "packages_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes6.dex */
public interface MishopUIChangeSelectedProductRepository {
    Object changeSelectedProduct(@NotNull String str, @NotNull String str2, List<PropertyNaturalKeyInput> list, List<CarNaturalKeyInput> list2, List<FlightNaturalKeyInput> list3, @NotNull rd2 rd2Var, @NotNull Continuation<? super InterfaceC5604i<NetworkResult<AndroidMishopSharedUIChangeSelectedProductMutation.Data>>> continuation);
}
