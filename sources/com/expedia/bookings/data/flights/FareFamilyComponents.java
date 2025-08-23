package com.expedia.bookings.data.flights;

import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: UpsellData.kt */
@Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001BC\u0012\u0012\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u0012\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u0012\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\u0004\b\u0007\u0010\bJ\u0015\u0010\r\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\u0015\u0010\u000e\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\u0015\u0010\u000f\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003JK\u0010\u0010\u001a\u00020\u00002\u0014\b\u0002\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00040\u00032\u0014\b\u0002\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00040\u00032\u0014\b\u0002\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0001J\u0013\u0010\u0011\u001a\u00020\u00122\b\u0010\u0013\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0014\u001a\u00020\u0015HÖ\u0001J\t\u0010\u0016\u001a\u00020\u0004HÖ\u0001R\u001d\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u001d\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\nR\u001d\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\n¨\u0006\u0017"}, m122960d2 = {"Lcom/expedia/bookings/data/flights/FareFamilyComponents;", "", "chargeable", "", "", "included", "notoffered", "<init>", "(Ljava/util/Map;Ljava/util/Map;Ljava/util/Map;)V", "getChargeable", "()Ljava/util/Map;", "getIncluded", "getNotoffered", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final /* data */ class FareFamilyComponents {

    @NotNull
    private final Map<String, String> chargeable;

    @NotNull
    private final Map<String, String> included;

    @NotNull
    private final Map<String, String> notoffered;

    public FareFamilyComponents(@NotNull Map<String, String> chargeable, @NotNull Map<String, String> included, @NotNull Map<String, String> notoffered) {
        Intrinsics.checkNotNullParameter(chargeable, "chargeable");
        Intrinsics.checkNotNullParameter(included, "included");
        Intrinsics.checkNotNullParameter(notoffered, "notoffered");
        this.chargeable = chargeable;
        this.included = included;
        this.notoffered = notoffered;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ FareFamilyComponents copy$default(FareFamilyComponents fareFamilyComponents, Map map, Map map2, Map map3, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            map = fareFamilyComponents.chargeable;
        }
        if ((i14 & 2) != 0) {
            map2 = fareFamilyComponents.included;
        }
        if ((i14 & 4) != 0) {
            map3 = fareFamilyComponents.notoffered;
        }
        return fareFamilyComponents.copy(map, map2, map3);
    }

    @NotNull
    public final Map<String, String> component1() {
        return this.chargeable;
    }

    @NotNull
    public final Map<String, String> component2() {
        return this.included;
    }

    @NotNull
    public final Map<String, String> component3() {
        return this.notoffered;
    }

    @NotNull
    public final FareFamilyComponents copy(@NotNull Map<String, String> chargeable, @NotNull Map<String, String> included, @NotNull Map<String, String> notoffered) {
        Intrinsics.checkNotNullParameter(chargeable, "chargeable");
        Intrinsics.checkNotNullParameter(included, "included");
        Intrinsics.checkNotNullParameter(notoffered, "notoffered");
        return new FareFamilyComponents(chargeable, included, notoffered);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof FareFamilyComponents)) {
            return false;
        }
        FareFamilyComponents fareFamilyComponents = (FareFamilyComponents) other;
        return Intrinsics.m123810e(this.chargeable, fareFamilyComponents.chargeable) && Intrinsics.m123810e(this.included, fareFamilyComponents.included) && Intrinsics.m123810e(this.notoffered, fareFamilyComponents.notoffered);
    }

    @NotNull
    public final Map<String, String> getChargeable() {
        return this.chargeable;
    }

    @NotNull
    public final Map<String, String> getIncluded() {
        return this.included;
    }

    @NotNull
    public final Map<String, String> getNotoffered() {
        return this.notoffered;
    }

    public int hashCode() {
        return (((this.chargeable.hashCode() * 31) + this.included.hashCode()) * 31) + this.notoffered.hashCode();
    }

    @NotNull
    public String toString() {
        return "FareFamilyComponents(chargeable=" + this.chargeable + ", included=" + this.included + ", notoffered=" + this.notoffered + ")";
    }
}
