package b92;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import p390ku.InsurtechRadioGroupWrapper;

/* compiled from: RetryUpdateOperationData.kt */
@Metadata(m122959d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\n\b\u0087\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\f\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u000bR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0012\u0010\rR\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0017\u001a\u0004\b\u0015\u0010\u0018¨\u0006\u0019"}, m122960d2 = {"Lb92/i;", "", "", "value", "", "chosenIndex", "Lku/e6;", "insurtechRadioGroupWrapper", "<init>", "(Ljava/lang/String;ILku/e6;)V", "toString", "()Ljava/lang/String;", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "b", "I", "Lku/e6;", "()Lku/e6;", "insurtech_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: b92.i, reason: from toString */
/* loaded from: classes19.dex */
public final /* data */ class RetryUpdateOperationData {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final String value;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    public final int chosenIndex;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    @NotNull
    public final InsurtechRadioGroupWrapper insurtechRadioGroupWrapper;

    public RetryUpdateOperationData(@NotNull String value, int i14, @NotNull InsurtechRadioGroupWrapper insurtechRadioGroupWrapper) {
        Intrinsics.checkNotNullParameter(value, "value");
        Intrinsics.checkNotNullParameter(insurtechRadioGroupWrapper, "insurtechRadioGroupWrapper");
        this.value = value;
        this.chosenIndex = i14;
        this.insurtechRadioGroupWrapper = insurtechRadioGroupWrapper;
    }

    /* renamed from: a, reason: from getter */
    public final int getChosenIndex() {
        return this.chosenIndex;
    }

    @NotNull
    /* renamed from: b, reason: from getter */
    public final InsurtechRadioGroupWrapper getInsurtechRadioGroupWrapper() {
        return this.insurtechRadioGroupWrapper;
    }

    @NotNull
    /* renamed from: c, reason: from getter */
    public final String getValue() {
        return this.value;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof RetryUpdateOperationData)) {
            return false;
        }
        RetryUpdateOperationData retryUpdateOperationData = (RetryUpdateOperationData) other;
        return Intrinsics.m123810e(this.value, retryUpdateOperationData.value) && this.chosenIndex == retryUpdateOperationData.chosenIndex && Intrinsics.m123810e(this.insurtechRadioGroupWrapper, retryUpdateOperationData.insurtechRadioGroupWrapper);
    }

    public int hashCode() {
        return (((this.value.hashCode() * 31) + Integer.hashCode(this.chosenIndex)) * 31) + this.insurtechRadioGroupWrapper.hashCode();
    }

    @NotNull
    public String toString() {
        return "RetryUpdateOperationData(value=" + this.value + ", chosenIndex=" + this.chosenIndex + ", insurtechRadioGroupWrapper=" + this.insurtechRadioGroupWrapper + ")";
    }
}
