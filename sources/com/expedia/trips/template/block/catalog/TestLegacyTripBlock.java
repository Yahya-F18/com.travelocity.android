package com.expedia.trips.template.block.catalog;

import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expedia.bookings.data.template.TemplateComponent;
import com.expedia.cars.utils.CarsTestingTags;
import com.expedia.trips.template.block.TripsTemplateContainerScope;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: LegacyTripBlock.kt */
@Metadata(m122959d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J'\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0007\u001a\u00020\u00062\u000e\u0010\n\u001a\n\u0012\u0006\b\u0001\u0012\u00020\t0\bH\u0017¢\u0006\u0004\b\f\u0010\r¨\u0006\u000e"}, m122960d2 = {"Lcom/expedia/trips/template/block/catalog/TestLegacyTripBlock;", "Lcom/expedia/trips/template/block/catalog/LegacyTripBlock;", "", "blockId", "<init>", "(Ljava/lang/String;)V", "Lcom/expedia/bookings/data/template/TemplateComponent;", CarsTestingTags.CHECKBOX_COMPONENT, "Lcom/expedia/trips/template/block/TripsTemplateContainerScope;", "", "scope", "", "compose", "(Lcom/expedia/bookings/data/template/TemplateComponent;Lcom/expedia/trips/template/block/TripsTemplateContainerScope;Landroidx/compose/runtime/a;I)V", "trips_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes6.dex */
public final class TestLegacyTripBlock extends LegacyTripBlock {
    public static final int $stable = 0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TestLegacyTripBlock(@NotNull String blockId) {
        super(blockId, null);
        Intrinsics.checkNotNullParameter(blockId, "blockId");
    }

    @Override // com.expedia.trips.template.block.TripsTemplateBlock
    public void compose(@NotNull TemplateComponent component, @NotNull TripsTemplateContainerScope<? extends Object> scope, InterfaceC3048a interfaceC3048a, int i14) {
        Intrinsics.checkNotNullParameter(component, "component");
        Intrinsics.checkNotNullParameter(scope, "scope");
        interfaceC3048a.mo12271u(1814470125);
        if (C3049b.m12463J()) {
            C3049b.m12472S(1814470125, i14, -1, "com.expedia.trips.template.block.catalog.TestLegacyTripBlock.compose (LegacyTripBlock.kt:270)");
        }
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
    }
}
