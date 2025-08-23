package com.expedia.bookings.data.abacus;

import java.util.HashMap;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: AbacusAndFeatureConfigResponse.kt */
@Metadata(m122959d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B?\u0012(\u0010\u0002\u001a$\u0012 \u0012\u001e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u0004j\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0006`\u00070\u0003\u0012\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\t0\u0003¢\u0006\u0004\b\n\u0010\u000bJ+\u0010\u000f\u001a$\u0012 \u0012\u001e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u0004j\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0006`\u00070\u0003HÆ\u0003J\u000f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\t0\u0003HÆ\u0003JE\u0010\u0011\u001a\u00020\u00002*\b\u0002\u0010\u0002\u001a$\u0012 \u0012\u001e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u0004j\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0006`\u00070\u00032\u000e\b\u0002\u0010\b\u001a\b\u0012\u0004\u0012\u00020\t0\u0003HÆ\u0001J\u0013\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0015\u001a\u00020\u0005HÖ\u0001J\t\u0010\u0016\u001a\u00020\tHÖ\u0001R3\u0010\u0002\u001a$\u0012 \u0012\u001e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u0004j\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0006`\u00070\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0017\u0010\b\u001a\b\u0012\u0004\u0012\u00020\t0\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\r¨\u0006\u0017"}, m122960d2 = {"Lcom/expedia/bookings/data/abacus/AbacusAndFeatureConfigResponse;", "", "abTest", "", "Ljava/util/HashMap;", "", "Lcom/expedia/bookings/data/abacus/AbacusDetails;", "Lkotlin/collections/HashMap;", "flags", "", "<init>", "(Ljava/util/List;Ljava/util/List;)V", "getAbTest", "()Ljava/util/List;", "getFlags", "component1", "component2", "copy", "equals", "", "other", "hashCode", "toString", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final /* data */ class AbacusAndFeatureConfigResponse {

    @NotNull
    private final List<HashMap<Integer, AbacusDetails>> abTest;

    @NotNull
    private final List<String> flags;

    /* JADX WARN: Multi-variable type inference failed */
    public AbacusAndFeatureConfigResponse(@NotNull List<? extends HashMap<Integer, AbacusDetails>> abTest, @NotNull List<String> flags) {
        Intrinsics.checkNotNullParameter(abTest, "abTest");
        Intrinsics.checkNotNullParameter(flags, "flags");
        this.abTest = abTest;
        this.flags = flags;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ AbacusAndFeatureConfigResponse copy$default(AbacusAndFeatureConfigResponse abacusAndFeatureConfigResponse, List list, List list2, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            list = abacusAndFeatureConfigResponse.abTest;
        }
        if ((i14 & 2) != 0) {
            list2 = abacusAndFeatureConfigResponse.flags;
        }
        return abacusAndFeatureConfigResponse.copy(list, list2);
    }

    @NotNull
    public final List<HashMap<Integer, AbacusDetails>> component1() {
        return this.abTest;
    }

    @NotNull
    public final List<String> component2() {
        return this.flags;
    }

    @NotNull
    public final AbacusAndFeatureConfigResponse copy(@NotNull List<? extends HashMap<Integer, AbacusDetails>> abTest, @NotNull List<String> flags) {
        Intrinsics.checkNotNullParameter(abTest, "abTest");
        Intrinsics.checkNotNullParameter(flags, "flags");
        return new AbacusAndFeatureConfigResponse(abTest, flags);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof AbacusAndFeatureConfigResponse)) {
            return false;
        }
        AbacusAndFeatureConfigResponse abacusAndFeatureConfigResponse = (AbacusAndFeatureConfigResponse) other;
        return Intrinsics.m123810e(this.abTest, abacusAndFeatureConfigResponse.abTest) && Intrinsics.m123810e(this.flags, abacusAndFeatureConfigResponse.flags);
    }

    @NotNull
    public final List<HashMap<Integer, AbacusDetails>> getAbTest() {
        return this.abTest;
    }

    @NotNull
    public final List<String> getFlags() {
        return this.flags;
    }

    public int hashCode() {
        return (this.abTest.hashCode() * 31) + this.flags.hashCode();
    }

    @NotNull
    public String toString() {
        return "AbacusAndFeatureConfigResponse(abTest=" + this.abTest + ", flags=" + this.flags + ")";
    }
}
