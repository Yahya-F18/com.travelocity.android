package com.expedia.packages.psr.network.selectFare;

import aw3.InterfaceC5604i;
import com.expedia.packages.utils.NetworkResult;
import java.util.List;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import md0.ActivityUpdateInput;
import md0.FlightNaturalKeyInput;
import org.jetbrains.annotations.NotNull;
import p699wb.AndroidMishopSharedUIUpdateProductMutation;

/* compiled from: PSRMishopUIUpdateProductRepository.kt */
@Metadata(m122959d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001JH\u0010\r\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\f0\u000b0\n2\u0006\u0010\u0003\u001a\u00020\u00022\b\u0010\u0004\u001a\u0004\u0018\u00010\u00022\u000e\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u00052\b\u0010\t\u001a\u0004\u0018\u00010\bH¦@¢\u0006\u0004\b\r\u0010\u000e¨\u0006\u000f"}, m122960d2 = {"Lcom/expedia/packages/psr/network/selectFare/PSRMishopUIUpdateProductRepository;", "", "", "multiItemSessionId", "priceToken", "", "Lmd0/py0;", "flights", "Lmd0/k5;", "activity", "Law3/i;", "Lcom/expedia/packages/utils/NetworkResult;", "Lwb/d$b;", "updateProduct", "(Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Lmd0/k5;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "packages_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes6.dex */
public interface PSRMishopUIUpdateProductRepository {
    Object updateProduct(@NotNull String str, String str2, List<FlightNaturalKeyInput> list, ActivityUpdateInput activityUpdateInput, @NotNull Continuation<? super InterfaceC5604i<NetworkResult<AndroidMishopSharedUIUpdateProductMutation.Data>>> continuation);
}
