package com.expedia.trips.provider;

import com.expedia.trips.template.block.TripsTemplateBlock;
import com.expedia.trips.template.block.TripsTemplateBlockType;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: TripsTemplateBlockProvider.kt */
@Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u001b\u0012\u0012\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\u0015\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003HÆ\u0003J\u001f\u0010\u000b\u001a\u00020\u00002\u0014\b\u0002\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003HÆ\u0001J\u0013\u0010\f\u001a\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u000f\u001a\u00020\u0010HÖ\u0001J\t\u0010\u0011\u001a\u00020\u0012HÖ\u0001R\u001d\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\t¨\u0006\u0013"}, m122960d2 = {"Lcom/expedia/trips/provider/TripsTemplateBlockProvider;", "", "blocks", "", "Lcom/expedia/trips/template/block/TripsTemplateBlockType;", "Lcom/expedia/trips/template/block/TripsTemplateBlock;", "<init>", "(Ljava/util/Map;)V", "getBlocks", "()Ljava/util/Map;", "component1", "copy", "equals", "", "other", "hashCode", "", "toString", "", "trips_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes6.dex */
public final /* data */ class TripsTemplateBlockProvider {
    public static final int $stable = 8;

    @NotNull
    private final Map<TripsTemplateBlockType, TripsTemplateBlock> blocks;

    /* JADX WARN: Multi-variable type inference failed */
    public TripsTemplateBlockProvider(@NotNull Map<TripsTemplateBlockType, ? extends TripsTemplateBlock> blocks) {
        Intrinsics.checkNotNullParameter(blocks, "blocks");
        this.blocks = blocks;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ TripsTemplateBlockProvider copy$default(TripsTemplateBlockProvider tripsTemplateBlockProvider, Map map, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            map = tripsTemplateBlockProvider.blocks;
        }
        return tripsTemplateBlockProvider.copy(map);
    }

    @NotNull
    public final Map<TripsTemplateBlockType, TripsTemplateBlock> component1() {
        return this.blocks;
    }

    @NotNull
    public final TripsTemplateBlockProvider copy(@NotNull Map<TripsTemplateBlockType, ? extends TripsTemplateBlock> blocks) {
        Intrinsics.checkNotNullParameter(blocks, "blocks");
        return new TripsTemplateBlockProvider(blocks);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof TripsTemplateBlockProvider) && Intrinsics.m123810e(this.blocks, ((TripsTemplateBlockProvider) other).blocks);
    }

    @NotNull
    public final Map<TripsTemplateBlockType, TripsTemplateBlock> getBlocks() {
        return this.blocks;
    }

    public int hashCode() {
        return this.blocks.hashCode();
    }

    @NotNull
    public String toString() {
        return "TripsTemplateBlockProvider(blocks=" + this.blocks + ")";
    }
}
