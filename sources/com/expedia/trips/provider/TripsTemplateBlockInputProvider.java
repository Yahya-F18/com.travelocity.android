package com.expedia.trips.provider;

import java.util.List;
import java.util.Set;
import kotlin.Metadata;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: TripsTemplateBlockInputProvider.kt */
@Metadata(m122959d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\"\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0000\n\u0002\u0010 \n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u0015\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u0003¢\u0006\u0004\b\u0004\u0010\u0005B\u001d\b\u0016\u0012\u0012\u0010\u0002\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00010\u0006\"\u00020\u0001¢\u0006\u0004\b\u0004\u0010\u0007B\u0017\b\u0016\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\b¢\u0006\u0004\b\u0004\u0010\tJ\u000f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00010\u0003HÆ\u0003J\u0019\u0010\r\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u0003HÆ\u0001J\u0013\u0010\u000e\u001a\u00020\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0011\u001a\u00020\u0012HÖ\u0001J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001R\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0015"}, m122960d2 = {"Lcom/expedia/trips/provider/TripsTemplateBlockInputProvider;", "", "inputs", "", "<init>", "(Ljava/util/Set;)V", "", "([Ljava/lang/Object;)V", "", "(Ljava/util/List;)V", "getInputs", "()Ljava/util/Set;", "component1", "copy", "equals", "", "other", "hashCode", "", "toString", "", "trips_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes6.dex */
public final /* data */ class TripsTemplateBlockInputProvider {
    public static final int $stable = 8;

    @NotNull
    private final Set<Object> inputs;

    public TripsTemplateBlockInputProvider(@NotNull Set<? extends Object> inputs) {
        Intrinsics.checkNotNullParameter(inputs, "inputs");
        this.inputs = inputs;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ TripsTemplateBlockInputProvider copy$default(TripsTemplateBlockInputProvider tripsTemplateBlockInputProvider, Set set, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            set = tripsTemplateBlockInputProvider.inputs;
        }
        return tripsTemplateBlockInputProvider.copy(set);
    }

    @NotNull
    public final Set<Object> component1() {
        return this.inputs;
    }

    @NotNull
    public final TripsTemplateBlockInputProvider copy(@NotNull Set<? extends Object> inputs) {
        Intrinsics.checkNotNullParameter(inputs, "inputs");
        return new TripsTemplateBlockInputProvider(inputs);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof TripsTemplateBlockInputProvider) && Intrinsics.m123810e(this.inputs, ((TripsTemplateBlockInputProvider) other).inputs);
    }

    @NotNull
    public final Set<Object> getInputs() {
        return this.inputs;
    }

    public int hashCode() {
        return this.inputs.hashCode();
    }

    @NotNull
    public String toString() {
        return "TripsTemplateBlockInputProvider(inputs=" + this.inputs + ")";
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public TripsTemplateBlockInputProvider(@NotNull Object... inputs) {
        this((Set<? extends Object>) ArraysKt___ArraysKt.m123274o1(inputs));
        Intrinsics.checkNotNullParameter(inputs, "inputs");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public TripsTemplateBlockInputProvider(@NotNull List<? extends Object> inputs) {
        this((Set<? extends Object>) CollectionsKt.m123362v1(inputs));
        Intrinsics.checkNotNullParameter(inputs, "inputs");
    }
}
