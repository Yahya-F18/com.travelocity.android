package com.expedia.trips.provider;

import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expedia.trips.template.block.TripsTemplateBlock;
import com.expedia.trips.template.block.TripsTemplateBlockType;
import java.util.Map;
import kotlin.AbstractC53500u1;
import kotlin.C53482q;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* compiled from: TripsTemplateBlockProvider.kt */
@Metadata(m122959d1 = {"\u0000\u001c\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\u001a\u001b\u0010\u0003\u001a\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00020\u0000H\u0007¢\u0006\u0004\b\u0003\u0010\u0004\"\u001d\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u00058\u0006¢\u0006\f\n\u0004\b\u0007\u0010\b\u001a\u0004\b\t\u0010\n¨\u0006\u000b"}, m122960d2 = {"", "Lcom/expedia/trips/template/block/TripsTemplateBlockType;", "Lcom/expedia/trips/template/block/TripsTemplateBlock;", "useTripsTemplateBlocks", "(Landroidx/compose/runtime/a;I)Ljava/util/Map;", "Ln0/u1;", "Lcom/expedia/trips/provider/TripsTemplateBlockProvider;", "LocalTripsTemplateBlockProvider", "Ln0/u1;", "getLocalTripsTemplateBlockProvider", "()Ln0/u1;", "trips_release"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes6.dex */
public final class TripsTemplateBlockProviderKt {

    @NotNull
    private static final AbstractC53500u1<TripsTemplateBlockProvider> LocalTripsTemplateBlockProvider = C53482q.m167588d(null, new Function0() { // from class: com.expedia.trips.provider.h
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return TripsTemplateBlockProviderKt.LocalTripsTemplateBlockProvider$lambda$0();
        }
    }, 1, null);

    /* JADX INFO: Access modifiers changed from: private */
    public static final TripsTemplateBlockProvider LocalTripsTemplateBlockProvider$lambda$0() {
        throw new IllegalStateException("No trips template block provider found");
    }

    @NotNull
    public static final AbstractC53500u1<TripsTemplateBlockProvider> getLocalTripsTemplateBlockProvider() {
        return LocalTripsTemplateBlockProvider;
    }

    @NotNull
    public static final Map<TripsTemplateBlockType, TripsTemplateBlock> useTripsTemplateBlocks(InterfaceC3048a interfaceC3048a, int i14) {
        interfaceC3048a.mo12271u(-466772483);
        if (C3049b.m12463J()) {
            C3049b.m12472S(-466772483, i14, -1, "com.expedia.trips.provider.useTripsTemplateBlocks (TripsTemplateBlockProvider.kt:17)");
        }
        Map<TripsTemplateBlockType, TripsTemplateBlock> blocks = ((TripsTemplateBlockProvider) interfaceC3048a.mo12231e(LocalTripsTemplateBlockProvider)).getBlocks();
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
        return blocks;
    }
}
