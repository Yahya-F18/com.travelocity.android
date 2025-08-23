package com.expedia.packages.psr.network.details;

import aw3.InterfaceC5604i;
import com.expedia.packages.shared.data.ShoppingPathPrimers;
import com.expedia.packages.utils.NetworkResult;
import eg.PackageDetailsQuery;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import org.jetbrains.annotations.NotNull;

/* compiled from: PSRDetailsPageRepository.kt */
@Metadata(m122959d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J,\u0010\t\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\b0\u00070\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H¦@¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, m122960d2 = {"Lcom/expedia/packages/psr/network/details/PSRDetailsPageRepository;", "", "Lcom/expedia/packages/shared/data/ShoppingPathPrimers;", "shoppingPathPrimers", "", "priceToken", "Law3/i;", "Lcom/expedia/packages/utils/NetworkResult;", "Leg/d$b;", "packageDetails", "(Lcom/expedia/packages/shared/data/ShoppingPathPrimers;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "packages_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes6.dex */
public interface PSRDetailsPageRepository {
    Object packageDetails(@NotNull ShoppingPathPrimers shoppingPathPrimers, @NotNull String str, @NotNull Continuation<? super InterfaceC5604i<NetworkResult<PackageDetailsQuery.Data>>> continuation);
}
