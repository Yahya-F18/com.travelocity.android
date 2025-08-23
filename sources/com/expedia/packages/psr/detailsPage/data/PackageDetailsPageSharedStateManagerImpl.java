package com.expedia.packages.psr.detailsPage.data;

import aw3.C5629u0;
import aw3.InterfaceC5597e0;
import aw3.InterfaceC5625s0;
import du3.C23268a;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import org.jetbrains.annotations.NotNull;

/* compiled from: PackageDetailsPageSharedStateManagerImpl.kt */
@Metadata(m122959d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B\t\b\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0018\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0096@¢\u0006\u0004\b\u0007\u0010\bR\u001a\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00040\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010\u000bR\u001a\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00040\f8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\r\u0010\u000e¨\u0006\u0010"}, m122960d2 = {"Lcom/expedia/packages/psr/detailsPage/data/PackageDetailsPageSharedStateManagerImpl;", "Lcom/expedia/packages/psr/detailsPage/data/PackageDetailsPageSharedStateManager;", "<init>", "()V", "Lcom/expedia/packages/psr/detailsPage/data/PackageDetailsPageSharedState;", "updatedState", "", "setDetailState", "(Lcom/expedia/packages/psr/detailsPage/data/PackageDetailsPageSharedState;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Law3/e0;", "_state", "Law3/e0;", "Law3/s0;", "getState", "()Law3/s0;", "state", "packages_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes6.dex */
public final class PackageDetailsPageSharedStateManagerImpl implements PackageDetailsPageSharedStateManager {
    public static final int $stable = 8;

    @NotNull
    private final InterfaceC5597e0<PackageDetailsPageSharedState> _state = C5629u0.m25784a(new PackageDetailsPageSharedState(null, null, null, null, 15, null));

    @Override // com.expedia.packages.psr.detailsPage.data.PackageDetailsPageSharedStateManager
    @NotNull
    public InterfaceC5625s0<PackageDetailsPageSharedState> getState() {
        return this._state;
    }

    @Override // com.expedia.packages.psr.detailsPage.data.PackageDetailsPageSharedStateManager
    public Object setDetailState(@NotNull PackageDetailsPageSharedState packageDetailsPageSharedState, @NotNull Continuation<? super Unit> continuation) {
        Object objEmit = this._state.emit(packageDetailsPageSharedState, continuation);
        return objEmit == C23268a.m68194g() ? objEmit : Unit.f159932a;
    }
}
