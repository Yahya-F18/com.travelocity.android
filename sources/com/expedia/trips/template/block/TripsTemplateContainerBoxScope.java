package com.expedia.trips.template.block;

import androidx.compose.foundation.layout.InterfaceC2021k;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: TripsTemplateBlock.kt */
@Metadata(m122959d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u001a\u0010\u0003\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0006\u001a\u0004\b\u0007\u0010\b¨\u0006\t"}, m122960d2 = {"Lcom/expedia/trips/template/block/TripsTemplateContainerBoxScope;", "Lcom/expedia/trips/template/block/TripsTemplateContainerScope;", "Landroidx/compose/foundation/layout/k;", "scope", "<init>", "(Landroidx/compose/foundation/layout/k;)V", "Landroidx/compose/foundation/layout/k;", "getScope", "()Landroidx/compose/foundation/layout/k;", "trips_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes6.dex */
public final class TripsTemplateContainerBoxScope implements TripsTemplateContainerScope<InterfaceC2021k> {
    public static final int $stable = 0;

    @NotNull
    private final InterfaceC2021k scope;

    public TripsTemplateContainerBoxScope(@NotNull InterfaceC2021k scope) {
        Intrinsics.checkNotNullParameter(scope, "scope");
        this.scope = scope;
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.expedia.trips.template.block.TripsTemplateContainerScope
    @NotNull
    public InterfaceC2021k getScope() {
        return this.scope;
    }
}
