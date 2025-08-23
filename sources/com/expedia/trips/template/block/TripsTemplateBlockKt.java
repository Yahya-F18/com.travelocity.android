package com.expedia.trips.template.block;

import androidx.compose.foundation.layout.InterfaceC2021k;
import androidx.compose.foundation.layout.InterfaceC2035o1;
import androidx.compose.foundation.layout.InterfaceC2039q;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: TripsTemplateBlock.kt */
@Metadata(m122959d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a<\u0010\b\u001a\u00020\u00052\u000e\u0010\u0002\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00010\u00002\u0017\u0010\u0007\u001a\u0013\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003¢\u0006\u0002\b\u0006H\u0086\bø\u0001\u0000¢\u0006\u0004\b\b\u0010\t\u001a<\u0010\u000b\u001a\u00020\u00052\u000e\u0010\u0002\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00010\u00002\u0017\u0010\u0007\u001a\u0013\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u00050\u0003¢\u0006\u0002\b\u0006H\u0086\bø\u0001\u0000¢\u0006\u0004\b\u000b\u0010\t\u001a<\u0010\r\u001a\u00020\u00052\u000e\u0010\u0002\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00010\u00002\u0017\u0010\u0007\u001a\u0013\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\u00050\u0003¢\u0006\u0002\b\u0006H\u0086\bø\u0001\u0000¢\u0006\u0004\b\r\u0010\t\u0082\u0002\u0007\n\u0005\b\u009920\u0001¨\u0006\u000e"}, m122960d2 = {"Lcom/expedia/trips/template/block/TripsTemplateContainerScope;", "", "scope", "Lkotlin/Function1;", "Landroidx/compose/foundation/layout/q;", "", "Lkotlin/ExtensionFunctionType;", "content", "withColumnScope", "(Lcom/expedia/trips/template/block/TripsTemplateContainerScope;Lkotlin/jvm/functions/Function1;)V", "Landroidx/compose/foundation/layout/o1;", "withRowScope", "Landroidx/compose/foundation/layout/k;", "withBoxScope", "trips_release"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes6.dex */
public final class TripsTemplateBlockKt {
    public static final void withBoxScope(@NotNull TripsTemplateContainerScope<? extends Object> scope, @NotNull Function1<? super InterfaceC2021k, Unit> content) {
        Intrinsics.checkNotNullParameter(scope, "scope");
        Intrinsics.checkNotNullParameter(content, "content");
        if (scope.getScope() instanceof InterfaceC2021k) {
            Object scope2 = scope.getScope();
            Intrinsics.m123813h(scope2, "null cannot be cast to non-null type androidx.compose.foundation.layout.BoxScope");
            content.invoke((InterfaceC2021k) scope2);
        }
    }

    public static final void withColumnScope(@NotNull TripsTemplateContainerScope<? extends Object> scope, @NotNull Function1<? super InterfaceC2039q, Unit> content) {
        Intrinsics.checkNotNullParameter(scope, "scope");
        Intrinsics.checkNotNullParameter(content, "content");
        if (scope.getScope() instanceof InterfaceC2039q) {
            Object scope2 = scope.getScope();
            Intrinsics.m123813h(scope2, "null cannot be cast to non-null type androidx.compose.foundation.layout.ColumnScope");
            content.invoke((InterfaceC2039q) scope2);
        }
    }

    public static final void withRowScope(@NotNull TripsTemplateContainerScope<? extends Object> scope, @NotNull Function1<? super InterfaceC2035o1, Unit> content) {
        Intrinsics.checkNotNullParameter(scope, "scope");
        Intrinsics.checkNotNullParameter(content, "content");
        if (scope.getScope() instanceof InterfaceC2035o1) {
            Object scope2 = scope.getScope();
            Intrinsics.m123813h(scope2, "null cannot be cast to non-null type androidx.compose.foundation.layout.RowScope");
            content.invoke((InterfaceC2035o1) scope2);
        }
    }
}
