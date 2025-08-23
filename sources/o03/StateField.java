package o03;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import ma.InterfaceC46486m0;
import org.jetbrains.annotations.NotNull;

/* compiled from: StateField.kt */
@Metadata(m122959d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000b\b\u0086\b\u0018\u00002\u00020\u0001B!\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\t\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u000b\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\rHÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\nR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\fR\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0013\u001a\u0004\b\u0019\u0010\n¨\u0006\u001a"}, m122960d2 = {"Lo03/s9;", "Lma/m0;", "", "strengthIndicator", "", "validationSum", "stateAccessibilityMessage", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "toString", "()Ljava/lang/String;", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "d", "Ljava/lang/String;", "b", "e", "I", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, PhoneLaunchActivity.TAG, PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "networking_release"}, m122961k = 1, m122962mv = {1, 9, 0}, m122964xi = 48)
/* renamed from: o03.s9, reason: from toString */
/* loaded from: classes3.dex */
public final /* data */ class StateField implements InterfaceC46486m0 {

    /* renamed from: d, reason: from kotlin metadata and from toString */
    @NotNull
    public final String strengthIndicator;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    public final int validationSum;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    public final String stateAccessibilityMessage;

    public StateField(@NotNull String strengthIndicator, int i14, String str) {
        Intrinsics.checkNotNullParameter(strengthIndicator, "strengthIndicator");
        this.strengthIndicator = strengthIndicator;
        this.validationSum = i14;
        this.stateAccessibilityMessage = str;
    }

    /* renamed from: a, reason: from getter */
    public final String getStateAccessibilityMessage() {
        return this.stateAccessibilityMessage;
    }

    @NotNull
    /* renamed from: b, reason: from getter */
    public final String getStrengthIndicator() {
        return this.strengthIndicator;
    }

    /* renamed from: c, reason: from getter */
    public final int getValidationSum() {
        return this.validationSum;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof StateField)) {
            return false;
        }
        StateField stateField = (StateField) other;
        return Intrinsics.m123810e(this.strengthIndicator, stateField.strengthIndicator) && this.validationSum == stateField.validationSum && Intrinsics.m123810e(this.stateAccessibilityMessage, stateField.stateAccessibilityMessage);
    }

    public int hashCode() {
        int iHashCode = ((this.strengthIndicator.hashCode() * 31) + Integer.hashCode(this.validationSum)) * 31;
        String str = this.stateAccessibilityMessage;
        return iHashCode + (str == null ? 0 : str.hashCode());
    }

    @NotNull
    public String toString() {
        return "StateField(strengthIndicator=" + this.strengthIndicator + ", validationSum=" + this.validationSum + ", stateAccessibilityMessage=" + this.stateAccessibilityMessage + ")";
    }
}
