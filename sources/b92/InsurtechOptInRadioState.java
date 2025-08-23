package b92;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: InsurtechOptInRadioState.kt */
@Metadata(m122959d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0017\b\u0087\b\u0018\u00002\u00020\u0001B/\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\t\u0010\nJ<\u0010\u000b\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0006HÆ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\r\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u000f\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u001a\u0010\u0012\u001a\u00020\u00042\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0012\u0010\u0013R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u000b\u0010\u0014\u001a\u0004\b\u0015\u0010\u0010R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019R\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001a\u0010\u000eR\u0019\u0010\b\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u001b\u001a\u0004\b\u001c\u0010\u000e¨\u0006\u001d"}, m122960d2 = {"Lb92/c;", "", "", "selectedRadioIndex", "", "isRadioGroupLoading", "", "errorMessage", "serverErrorMessage", "<init>", "(IZLjava/lang/String;Ljava/lang/String;)V", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(IZLjava/lang/String;Ljava/lang/String;)Lb92/c;", "toString", "()Ljava/lang/String;", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", "I", "d", "b", "Z", PhoneLaunchActivity.TAG, "()Z", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Ljava/lang/String;", "e", "insurtech_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: b92.c, reason: from toString */
/* loaded from: classes19.dex */
public final /* data */ class InsurtechOptInRadioState {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    public final int selectedRadioIndex;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    public final boolean isRadioGroupLoading;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    public final String errorMessage;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    public final String serverErrorMessage;

    public InsurtechOptInRadioState(int i14, boolean z14, String str, String str2) {
        this.selectedRadioIndex = i14;
        this.isRadioGroupLoading = z14;
        this.errorMessage = str;
        this.serverErrorMessage = str2;
    }

    /* renamed from: b */
    public static /* synthetic */ InsurtechOptInRadioState m27486b(InsurtechOptInRadioState insurtechOptInRadioState, int i14, boolean z14, String str, String str2, int i15, Object obj) {
        if ((i15 & 1) != 0) {
            i14 = insurtechOptInRadioState.selectedRadioIndex;
        }
        if ((i15 & 2) != 0) {
            z14 = insurtechOptInRadioState.isRadioGroupLoading;
        }
        if ((i15 & 4) != 0) {
            str = insurtechOptInRadioState.errorMessage;
        }
        if ((i15 & 8) != 0) {
            str2 = insurtechOptInRadioState.serverErrorMessage;
        }
        return insurtechOptInRadioState.m27487a(i14, z14, str, str2);
    }

    @NotNull
    /* renamed from: a */
    public final InsurtechOptInRadioState m27487a(int selectedRadioIndex, boolean isRadioGroupLoading, String errorMessage, String serverErrorMessage) {
        return new InsurtechOptInRadioState(selectedRadioIndex, isRadioGroupLoading, errorMessage, serverErrorMessage);
    }

    /* renamed from: c, reason: from getter */
    public final String getErrorMessage() {
        return this.errorMessage;
    }

    /* renamed from: d, reason: from getter */
    public final int getSelectedRadioIndex() {
        return this.selectedRadioIndex;
    }

    /* renamed from: e, reason: from getter */
    public final String getServerErrorMessage() {
        return this.serverErrorMessage;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof InsurtechOptInRadioState)) {
            return false;
        }
        InsurtechOptInRadioState insurtechOptInRadioState = (InsurtechOptInRadioState) other;
        return this.selectedRadioIndex == insurtechOptInRadioState.selectedRadioIndex && this.isRadioGroupLoading == insurtechOptInRadioState.isRadioGroupLoading && Intrinsics.m123810e(this.errorMessage, insurtechOptInRadioState.errorMessage) && Intrinsics.m123810e(this.serverErrorMessage, insurtechOptInRadioState.serverErrorMessage);
    }

    /* renamed from: f, reason: from getter */
    public final boolean getIsRadioGroupLoading() {
        return this.isRadioGroupLoading;
    }

    public int hashCode() {
        int iHashCode = ((Integer.hashCode(this.selectedRadioIndex) * 31) + Boolean.hashCode(this.isRadioGroupLoading)) * 31;
        String str = this.errorMessage;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.serverErrorMessage;
        return iHashCode2 + (str2 != null ? str2.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "InsurtechOptInRadioState(selectedRadioIndex=" + this.selectedRadioIndex + ", isRadioGroupLoading=" + this.isRadioGroupLoading + ", errorMessage=" + this.errorMessage + ", serverErrorMessage=" + this.serverErrorMessage + ")";
    }

    public /* synthetic */ InsurtechOptInRadioState(int i14, boolean z14, String str, String str2, int i15, DefaultConstructorMarker defaultConstructorMarker) {
        this(i14, z14, (i15 & 4) != 0 ? null : str, (i15 & 8) != 0 ? null : str2);
    }
}
