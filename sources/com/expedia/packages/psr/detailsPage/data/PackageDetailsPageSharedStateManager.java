package com.expedia.packages.psr.detailsPage.data;

import aw3.InterfaceC5625s0;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import org.jetbrains.annotations.NotNull;

/* compiled from: PackageDetailsPageSharedStateManager.kt */
@Metadata(m122959d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\bf\u0018\u00002\u00020\u0001J\u0018\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H¦@¢\u0006\u0004\b\u0005\u0010\u0006R\u001a\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00020\u00078&X¦\u0004¢\u0006\u0006\u001a\u0004\b\b\u0010\t¨\u0006\u000b"}, m122960d2 = {"Lcom/expedia/packages/psr/detailsPage/data/PackageDetailsPageSharedStateManager;", "", "Lcom/expedia/packages/psr/detailsPage/data/PackageDetailsPageSharedState;", "updatedState", "", "setDetailState", "(Lcom/expedia/packages/psr/detailsPage/data/PackageDetailsPageSharedState;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Law3/s0;", "getState", "()Law3/s0;", "state", "packages_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes6.dex */
public interface PackageDetailsPageSharedStateManager {
    @NotNull
    InterfaceC5625s0<PackageDetailsPageSharedState> getState();

    Object setDetailState(@NotNull PackageDetailsPageSharedState packageDetailsPageSharedState, @NotNull Continuation<? super Unit> continuation);
}
