package com.expedia.cars.detail;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: DetailViewState.kt */
@Metadata(m122959d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u000b\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u001d\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\u000b\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\f\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u001f\u0010\r\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005HÆ\u0001J\u0013\u0010\u000e\u001a\u00020\u00032\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001J\t\u0010\u0012\u001a\u00020\u0005HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0002\u0010\bR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\n¨\u0006\u0013"}, m122960d2 = {"Lcom/expedia/cars/detail/ExtrasUpdate;", "", "isPriceLoading", "", "error", "", "<init>", "(ZLjava/lang/String;)V", "()Z", "getError", "()Ljava/lang/String;", "component1", "component2", "copy", "equals", "other", "hashCode", "", "toString", "cars_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public final /* data */ class ExtrasUpdate {
    public static final int $stable = 0;
    private final String error;
    private final boolean isPriceLoading;

    /* JADX WARN: Multi-variable type inference failed */
    public ExtrasUpdate() {
        this(false, null, 3, 0 == true ? 1 : 0);
    }

    public static /* synthetic */ ExtrasUpdate copy$default(ExtrasUpdate extrasUpdate, boolean z14, String str, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            z14 = extrasUpdate.isPriceLoading;
        }
        if ((i14 & 2) != 0) {
            str = extrasUpdate.error;
        }
        return extrasUpdate.copy(z14, str);
    }

    /* renamed from: component1, reason: from getter */
    public final boolean getIsPriceLoading() {
        return this.isPriceLoading;
    }

    /* renamed from: component2, reason: from getter */
    public final String getError() {
        return this.error;
    }

    @NotNull
    public final ExtrasUpdate copy(boolean isPriceLoading, String error) {
        return new ExtrasUpdate(isPriceLoading, error);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ExtrasUpdate)) {
            return false;
        }
        ExtrasUpdate extrasUpdate = (ExtrasUpdate) other;
        return this.isPriceLoading == extrasUpdate.isPriceLoading && Intrinsics.m123810e(this.error, extrasUpdate.error);
    }

    public final String getError() {
        return this.error;
    }

    public int hashCode() {
        int iHashCode = Boolean.hashCode(this.isPriceLoading) * 31;
        String str = this.error;
        return iHashCode + (str == null ? 0 : str.hashCode());
    }

    public final boolean isPriceLoading() {
        return this.isPriceLoading;
    }

    @NotNull
    public String toString() {
        return "ExtrasUpdate(isPriceLoading=" + this.isPriceLoading + ", error=" + this.error + ")";
    }

    public ExtrasUpdate(boolean z14, String str) {
        this.isPriceLoading = z14;
        this.error = str;
    }

    public /* synthetic */ ExtrasUpdate(boolean z14, String str, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this((i14 & 1) != 0 ? false : z14, (i14 & 2) != 0 ? null : str);
    }
}
