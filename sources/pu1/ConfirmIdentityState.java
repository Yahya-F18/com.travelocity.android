package pu1;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import ke.UiBanner;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import nu1.TextInputFieldState;
import org.jetbrains.annotations.NotNull;

/* compiled from: ConfirmIdentityState.kt */
@Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0012\b\u0081\b\u0018\u00002\u00020\u0001B=\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\n\u0010\u000bJF\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00022\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\bHÆ\u0001¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000f\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0012\u001a\u00020\u0011HÖ\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u001a\u0010\u0015\u001a\u00020\u00022\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0015\u0010\u0016R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\f\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019R\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u0017\u001a\u0004\b\u001b\u0010\u0019R\u0017\u0010\u0005\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u0017\u001a\u0004\b\u001d\u0010\u0019R\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b\u001c\u0010 R\u0019\u0010\t\u001a\u0004\u0018\u00010\b8\u0006¢\u0006\f\n\u0004\b\u0018\u0010!\u001a\u0004\b\u001e\u0010\"¨\u0006#"}, m122960d2 = {"Lpu1/b;", "", "", "isEarlyExitDialogVisible", "isLoading", "isToastVisible", "Lnu1/b;", "securityCodeInputState", "Lke/h3;", "uiBanner", "<init>", "(ZZZLnu1/b;Lke/h3;)V", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(ZZZLnu1/b;Lke/h3;)Lpu1/b;", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", "Z", "e", "()Z", "b", PhoneLaunchActivity.TAG, PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "g", "d", "Lnu1/b;", "()Lnu1/b;", "Lke/h3;", "()Lke/h3;", "credit-card_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: pu1.b, reason: from toString */
/* loaded from: classes18.dex */
public final /* data */ class ConfirmIdentityState {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    public final boolean isEarlyExitDialogVisible;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    public final boolean isLoading;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    public final boolean isToastVisible;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    public final TextInputFieldState securityCodeInputState;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    public final UiBanner uiBanner;

    public ConfirmIdentityState() {
        this(false, false, false, null, null, 31, null);
    }

    /* renamed from: b */
    public static /* synthetic */ ConfirmIdentityState m190571b(ConfirmIdentityState confirmIdentityState, boolean z14, boolean z15, boolean z16, TextInputFieldState textInputFieldState, UiBanner uiBanner, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            z14 = confirmIdentityState.isEarlyExitDialogVisible;
        }
        if ((i14 & 2) != 0) {
            z15 = confirmIdentityState.isLoading;
        }
        if ((i14 & 4) != 0) {
            z16 = confirmIdentityState.isToastVisible;
        }
        if ((i14 & 8) != 0) {
            textInputFieldState = confirmIdentityState.securityCodeInputState;
        }
        if ((i14 & 16) != 0) {
            uiBanner = confirmIdentityState.uiBanner;
        }
        UiBanner uiBanner2 = uiBanner;
        boolean z17 = z16;
        return confirmIdentityState.m190572a(z14, z15, z17, textInputFieldState, uiBanner2);
    }

    @NotNull
    /* renamed from: a */
    public final ConfirmIdentityState m190572a(boolean isEarlyExitDialogVisible, boolean isLoading, boolean isToastVisible, TextInputFieldState securityCodeInputState, UiBanner uiBanner) {
        return new ConfirmIdentityState(isEarlyExitDialogVisible, isLoading, isToastVisible, securityCodeInputState, uiBanner);
    }

    /* renamed from: c, reason: from getter */
    public final TextInputFieldState getSecurityCodeInputState() {
        return this.securityCodeInputState;
    }

    /* renamed from: d, reason: from getter */
    public final UiBanner getUiBanner() {
        return this.uiBanner;
    }

    /* renamed from: e, reason: from getter */
    public final boolean getIsEarlyExitDialogVisible() {
        return this.isEarlyExitDialogVisible;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ConfirmIdentityState)) {
            return false;
        }
        ConfirmIdentityState confirmIdentityState = (ConfirmIdentityState) other;
        return this.isEarlyExitDialogVisible == confirmIdentityState.isEarlyExitDialogVisible && this.isLoading == confirmIdentityState.isLoading && this.isToastVisible == confirmIdentityState.isToastVisible && Intrinsics.m123810e(this.securityCodeInputState, confirmIdentityState.securityCodeInputState) && Intrinsics.m123810e(this.uiBanner, confirmIdentityState.uiBanner);
    }

    /* renamed from: f, reason: from getter */
    public final boolean getIsLoading() {
        return this.isLoading;
    }

    /* renamed from: g, reason: from getter */
    public final boolean getIsToastVisible() {
        return this.isToastVisible;
    }

    public int hashCode() {
        int iHashCode = ((((Boolean.hashCode(this.isEarlyExitDialogVisible) * 31) + Boolean.hashCode(this.isLoading)) * 31) + Boolean.hashCode(this.isToastVisible)) * 31;
        TextInputFieldState textInputFieldState = this.securityCodeInputState;
        int iHashCode2 = (iHashCode + (textInputFieldState == null ? 0 : textInputFieldState.hashCode())) * 31;
        UiBanner uiBanner = this.uiBanner;
        return iHashCode2 + (uiBanner != null ? uiBanner.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "ConfirmIdentityState(isEarlyExitDialogVisible=" + this.isEarlyExitDialogVisible + ", isLoading=" + this.isLoading + ", isToastVisible=" + this.isToastVisible + ", securityCodeInputState=" + this.securityCodeInputState + ", uiBanner=" + this.uiBanner + ")";
    }

    public ConfirmIdentityState(boolean z14, boolean z15, boolean z16, TextInputFieldState textInputFieldState, UiBanner uiBanner) {
        this.isEarlyExitDialogVisible = z14;
        this.isLoading = z15;
        this.isToastVisible = z16;
        this.securityCodeInputState = textInputFieldState;
        this.uiBanner = uiBanner;
    }

    public /* synthetic */ ConfirmIdentityState(boolean z14, boolean z15, boolean z16, TextInputFieldState textInputFieldState, UiBanner uiBanner, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this((i14 & 1) != 0 ? false : z14, (i14 & 2) != 0 ? false : z15, (i14 & 4) != 0 ? false : z16, (i14 & 8) != 0 ? null : textInputFieldState, (i14 & 16) != 0 ? null : uiBanner);
    }
}
