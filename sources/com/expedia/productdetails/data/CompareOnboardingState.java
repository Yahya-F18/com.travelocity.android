package com.expedia.productdetails.data;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;

/* compiled from: CompareOnboardingState.kt */
@Metadata(m122959d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000f\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u001b\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\t\u0010\r\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J\u001d\u0010\u000f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u0010\u001a\u00020\u00032\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0015HÖ\u0001R\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\nR\u001a\u0010\u0004\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\b\"\u0004\b\f\u0010\n¨\u0006\u0016"}, m122960d2 = {"Lcom/expedia/productdetails/data/CompareOnboardingState;", "", "compareOnboardingDisabled", "", "comparePeekEnabled", "<init>", "(ZZ)V", "getCompareOnboardingDisabled", "()Z", "setCompareOnboardingDisabled", "(Z)V", "getComparePeekEnabled", "setComparePeekEnabled", "component1", "component2", "copy", "equals", "other", "hashCode", "", "toString", "", "product-details_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes6.dex */
public final /* data */ class CompareOnboardingState {
    public static final int $stable = 8;
    private boolean compareOnboardingDisabled;
    private boolean comparePeekEnabled;

    /* JADX WARN: Illegal instructions before constructor call */
    public CompareOnboardingState() {
        boolean z14 = false;
        this(z14, z14, 3, null);
    }

    public static /* synthetic */ CompareOnboardingState copy$default(CompareOnboardingState compareOnboardingState, boolean z14, boolean z15, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            z14 = compareOnboardingState.compareOnboardingDisabled;
        }
        if ((i14 & 2) != 0) {
            z15 = compareOnboardingState.comparePeekEnabled;
        }
        return compareOnboardingState.copy(z14, z15);
    }

    /* renamed from: component1, reason: from getter */
    public final boolean getCompareOnboardingDisabled() {
        return this.compareOnboardingDisabled;
    }

    /* renamed from: component2, reason: from getter */
    public final boolean getComparePeekEnabled() {
        return this.comparePeekEnabled;
    }

    @NotNull
    public final CompareOnboardingState copy(boolean compareOnboardingDisabled, boolean comparePeekEnabled) {
        return new CompareOnboardingState(compareOnboardingDisabled, comparePeekEnabled);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CompareOnboardingState)) {
            return false;
        }
        CompareOnboardingState compareOnboardingState = (CompareOnboardingState) other;
        return this.compareOnboardingDisabled == compareOnboardingState.compareOnboardingDisabled && this.comparePeekEnabled == compareOnboardingState.comparePeekEnabled;
    }

    public final boolean getCompareOnboardingDisabled() {
        return this.compareOnboardingDisabled;
    }

    public final boolean getComparePeekEnabled() {
        return this.comparePeekEnabled;
    }

    public int hashCode() {
        return (Boolean.hashCode(this.compareOnboardingDisabled) * 31) + Boolean.hashCode(this.comparePeekEnabled);
    }

    public final void setCompareOnboardingDisabled(boolean z14) {
        this.compareOnboardingDisabled = z14;
    }

    public final void setComparePeekEnabled(boolean z14) {
        this.comparePeekEnabled = z14;
    }

    @NotNull
    public String toString() {
        return "CompareOnboardingState(compareOnboardingDisabled=" + this.compareOnboardingDisabled + ", comparePeekEnabled=" + this.comparePeekEnabled + ")";
    }

    public CompareOnboardingState(boolean z14, boolean z15) {
        this.compareOnboardingDisabled = z14;
        this.comparePeekEnabled = z15;
    }

    public /* synthetic */ CompareOnboardingState(boolean z14, boolean z15, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this((i14 & 1) != 0 ? false : z14, (i14 & 2) != 0 ? false : z15);
    }
}
