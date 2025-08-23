package np2;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kp2.BasicSelectionCallback;
import org.jetbrains.annotations.NotNull;

/* compiled from: BasicSelectionVMSavableState.kt */
@Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\f\b\u0081\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u000f\u001a\u00020\u00042\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0011\u0010\u0013R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0014\u0010\u0016¨\u0006\u0017"}, m122960d2 = {"Lnp2/c;", "", "Lkp2/a;", "basicData", "", "isButtonClicked", "<init>", "(Lkp2/a;Z)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lkp2/a;", "()Lkp2/a;", "b", "Z", "()Z", "search-tools_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: np2.c, reason: from toString */
/* loaded from: classes2.dex */
public final /* data */ class BasicSelectionVMSavableState {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final BasicSelectionCallback basicData;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    public final boolean isButtonClicked;

    public BasicSelectionVMSavableState(@NotNull BasicSelectionCallback basicData, boolean z14) {
        Intrinsics.checkNotNullParameter(basicData, "basicData");
        this.basicData = basicData;
        this.isButtonClicked = z14;
    }

    @NotNull
    /* renamed from: a, reason: from getter */
    public final BasicSelectionCallback getBasicData() {
        return this.basicData;
    }

    /* renamed from: b, reason: from getter */
    public final boolean getIsButtonClicked() {
        return this.isButtonClicked;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof BasicSelectionVMSavableState)) {
            return false;
        }
        BasicSelectionVMSavableState basicSelectionVMSavableState = (BasicSelectionVMSavableState) other;
        return Intrinsics.m123810e(this.basicData, basicSelectionVMSavableState.basicData) && this.isButtonClicked == basicSelectionVMSavableState.isButtonClicked;
    }

    public int hashCode() {
        return (this.basicData.hashCode() * 31) + Boolean.hashCode(this.isButtonClicked);
    }

    @NotNull
    public String toString() {
        return "BasicSelectionVMSavableState(basicData=" + this.basicData + ", isButtonClicked=" + this.isButtonClicked + ")";
    }
}
