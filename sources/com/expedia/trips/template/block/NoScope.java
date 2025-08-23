package com.expedia.trips.template.block;

import kotlin.Metadata;
import kotlin.Unit;
import org.jetbrains.annotations.NotNull;

/* compiled from: TripsTemplateBlock.kt */
@Metadata(m122959d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0007\bÁ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004R\u0016\u0010\u0005\u001a\u00020\u0002X\u0096\u0004¢\u0006\n\n\u0002\u0010\b\u001a\u0004\b\u0006\u0010\u0007¨\u0006\t"}, m122960d2 = {"Lcom/expedia/trips/template/block/NoScope;", "Lcom/expedia/trips/template/block/TripsTemplateContainerScope;", "", "<init>", "()V", "scope", "getScope", "()Lkotlin/Unit;", "Lkotlin/Unit;", "trips_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes6.dex */
public final class NoScope implements TripsTemplateContainerScope<Unit> {
    public static final int $stable = 0;

    @NotNull
    public static final NoScope INSTANCE = new NoScope();

    @NotNull
    private static final Unit scope = Unit.f159932a;

    private NoScope() {
    }

    @Override // com.expedia.trips.template.block.TripsTemplateContainerScope
    @NotNull
    public Unit getScope() {
        return scope;
    }
}
