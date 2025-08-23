package com.expedia.cars.data.search;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;

/* compiled from: SalesUnlocked.kt */
@Metadata(m122959d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\t\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u0011\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u00032\b\u0010\u000b\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\f\u001a\u00020\rHÖ\u0001J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001R\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0002\u0010\u0006\"\u0004\b\u0007\u0010\u0005¨\u0006\u0010"}, m122960d2 = {"Lcom/expedia/cars/data/search/SalesUnlocked;", "", "isSalesUnlocked", "", "<init>", "(Z)V", "()Z", "setSalesUnlocked", "component1", "copy", "equals", "other", "hashCode", "", "toString", "", "cars_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public final /* data */ class SalesUnlocked {
    public static final int $stable = 8;
    private boolean isSalesUnlocked;

    public SalesUnlocked() {
        this(false, 1, null);
    }

    public static /* synthetic */ SalesUnlocked copy$default(SalesUnlocked salesUnlocked, boolean z14, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            z14 = salesUnlocked.isSalesUnlocked;
        }
        return salesUnlocked.copy(z14);
    }

    /* renamed from: component1, reason: from getter */
    public final boolean getIsSalesUnlocked() {
        return this.isSalesUnlocked;
    }

    @NotNull
    public final SalesUnlocked copy(boolean isSalesUnlocked) {
        return new SalesUnlocked(isSalesUnlocked);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof SalesUnlocked) && this.isSalesUnlocked == ((SalesUnlocked) other).isSalesUnlocked;
    }

    public int hashCode() {
        return Boolean.hashCode(this.isSalesUnlocked);
    }

    public final boolean isSalesUnlocked() {
        return this.isSalesUnlocked;
    }

    public final void setSalesUnlocked(boolean z14) {
        this.isSalesUnlocked = z14;
    }

    @NotNull
    public String toString() {
        return "SalesUnlocked(isSalesUnlocked=" + this.isSalesUnlocked + ")";
    }

    public SalesUnlocked(boolean z14) {
        this.isSalesUnlocked = z14;
    }

    public /* synthetic */ SalesUnlocked(boolean z14, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this((i14 & 1) != 0 ? false : z14);
    }
}
