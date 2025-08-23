package com.expedia.packages.psr.network.selectPackages;

import aw3.InterfaceC5604i;
import com.expedia.packages.utils.NetworkResult;
import kotlin.Metadata;
import kotlin.PackageSearchCardAction;
import kotlin.coroutines.Continuation;
import org.jetbrains.annotations.NotNull;
import p699wb.AndroidPackageSearchSelectPackagesMutation;

/* compiled from: PSRSelectPackagesRepository.kt */
@Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\bf\u0018\u00002\u00020\u0001J$\u0010\u0007\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u00050\u00042\u0006\u0010\u0003\u001a\u00020\u0002H¦@¢\u0006\u0004\b\u0007\u0010\bJ,\u0010\u0007\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u00050\u00042\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\tH¦@¢\u0006\u0004\b\u0007\u0010\f¨\u0006\r"}, m122960d2 = {"Lcom/expedia/packages/psr/network/selectPackages/PSRSelectPackagesRepository;", "", "Ldh1/l;", "packageSearchCardAction", "Law3/i;", "Lcom/expedia/packages/utils/NetworkResult;", "Lwb/e$c;", "selectPackages", "(Ldh1/l;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "sessionID", "packageOfferID", "(Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "packages_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes6.dex */
public interface PSRSelectPackagesRepository {
    Object selectPackages(@NotNull PackageSearchCardAction packageSearchCardAction, @NotNull Continuation<? super InterfaceC5604i<NetworkResult<AndroidPackageSearchSelectPackagesMutation.Data>>> continuation);

    Object selectPackages(@NotNull String str, @NotNull String str2, @NotNull Continuation<? super InterfaceC5604i<NetworkResult<AndroidPackageSearchSelectPackagesMutation.Data>>> continuation);
}
