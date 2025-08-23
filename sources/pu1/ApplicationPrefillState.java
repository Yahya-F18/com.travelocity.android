package pu1;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import ke.UiBanner;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import nu1.TextInputFieldState;
import org.jetbrains.annotations.NotNull;

/* compiled from: ApplicationPrefillState.kt */
@Metadata(m122959d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0012\b\u0081\b\u0018\u00002\u00020\u0001B?\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\n\u0010\u000bJH\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u00022\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\bHÆ\u0001¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000f\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0012\u001a\u00020\u0011HÖ\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u001a\u0010\u0015\u001a\u00020\u00022\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0015\u0010\u0016R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\f\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019R\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u0017\u001a\u0004\b\u001b\u0010\u0019R\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001c\u0010\u001eR\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00058\u0006¢\u0006\f\n\u0004\b\u001f\u0010\u001d\u001a\u0004\b\u001f\u0010\u001eR\u0019\u0010\t\u001a\u0004\u0018\u00010\b8\u0006¢\u0006\f\n\u0004\b \u0010!\u001a\u0004\b \u0010\"¨\u0006#"}, m122960d2 = {"Lpu1/a;", "", "", "isEarlyExitDialogVisible", "isLoading", "Lnu1/b;", "phoneNumberInputState", "ssnLastFourInputState", "Lke/h3;", "uiBanner", "<init>", "(ZZLnu1/b;Lnu1/b;Lke/h3;)V", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(ZZLnu1/b;Lnu1/b;Lke/h3;)Lpu1/a;", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", "Z", PhoneLaunchActivity.TAG, "()Z", "b", "g", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Lnu1/b;", "()Lnu1/b;", "d", "e", "Lke/h3;", "()Lke/h3;", "credit-card_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: pu1.a, reason: from toString */
/* loaded from: classes18.dex */
public final /* data */ class ApplicationPrefillState {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    public final boolean isEarlyExitDialogVisible;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    public final boolean isLoading;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    public final TextInputFieldState phoneNumberInputState;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    public final TextInputFieldState ssnLastFourInputState;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    public final UiBanner uiBanner;

    public ApplicationPrefillState() {
        this(false, false, null, null, null, 31, null);
    }

    /* renamed from: b */
    public static /* synthetic */ ApplicationPrefillState m190564b(ApplicationPrefillState applicationPrefillState, boolean z14, boolean z15, TextInputFieldState textInputFieldState, TextInputFieldState textInputFieldState2, UiBanner uiBanner, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            z14 = applicationPrefillState.isEarlyExitDialogVisible;
        }
        if ((i14 & 2) != 0) {
            z15 = applicationPrefillState.isLoading;
        }
        if ((i14 & 4) != 0) {
            textInputFieldState = applicationPrefillState.phoneNumberInputState;
        }
        if ((i14 & 8) != 0) {
            textInputFieldState2 = applicationPrefillState.ssnLastFourInputState;
        }
        if ((i14 & 16) != 0) {
            uiBanner = applicationPrefillState.uiBanner;
        }
        UiBanner uiBanner2 = uiBanner;
        TextInputFieldState textInputFieldState3 = textInputFieldState;
        return applicationPrefillState.m190565a(z14, z15, textInputFieldState3, textInputFieldState2, uiBanner2);
    }

    @NotNull
    /* renamed from: a */
    public final ApplicationPrefillState m190565a(boolean isEarlyExitDialogVisible, boolean isLoading, TextInputFieldState phoneNumberInputState, TextInputFieldState ssnLastFourInputState, UiBanner uiBanner) {
        return new ApplicationPrefillState(isEarlyExitDialogVisible, isLoading, phoneNumberInputState, ssnLastFourInputState, uiBanner);
    }

    /* renamed from: c, reason: from getter */
    public final TextInputFieldState getPhoneNumberInputState() {
        return this.phoneNumberInputState;
    }

    /* renamed from: d, reason: from getter */
    public final TextInputFieldState getSsnLastFourInputState() {
        return this.ssnLastFourInputState;
    }

    /* renamed from: e, reason: from getter */
    public final UiBanner getUiBanner() {
        return this.uiBanner;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ApplicationPrefillState)) {
            return false;
        }
        ApplicationPrefillState applicationPrefillState = (ApplicationPrefillState) other;
        return this.isEarlyExitDialogVisible == applicationPrefillState.isEarlyExitDialogVisible && this.isLoading == applicationPrefillState.isLoading && Intrinsics.m123810e(this.phoneNumberInputState, applicationPrefillState.phoneNumberInputState) && Intrinsics.m123810e(this.ssnLastFourInputState, applicationPrefillState.ssnLastFourInputState) && Intrinsics.m123810e(this.uiBanner, applicationPrefillState.uiBanner);
    }

    /* renamed from: f, reason: from getter */
    public final boolean getIsEarlyExitDialogVisible() {
        return this.isEarlyExitDialogVisible;
    }

    /* renamed from: g, reason: from getter */
    public final boolean getIsLoading() {
        return this.isLoading;
    }

    public int hashCode() {
        int iHashCode = ((Boolean.hashCode(this.isEarlyExitDialogVisible) * 31) + Boolean.hashCode(this.isLoading)) * 31;
        TextInputFieldState textInputFieldState = this.phoneNumberInputState;
        int iHashCode2 = (iHashCode + (textInputFieldState == null ? 0 : textInputFieldState.hashCode())) * 31;
        TextInputFieldState textInputFieldState2 = this.ssnLastFourInputState;
        int iHashCode3 = (iHashCode2 + (textInputFieldState2 == null ? 0 : textInputFieldState2.hashCode())) * 31;
        UiBanner uiBanner = this.uiBanner;
        return iHashCode3 + (uiBanner != null ? uiBanner.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "ApplicationPrefillState(isEarlyExitDialogVisible=" + this.isEarlyExitDialogVisible + ", isLoading=" + this.isLoading + ", phoneNumberInputState=" + this.phoneNumberInputState + ", ssnLastFourInputState=" + this.ssnLastFourInputState + ", uiBanner=" + this.uiBanner + ")";
    }

    public ApplicationPrefillState(boolean z14, boolean z15, TextInputFieldState textInputFieldState, TextInputFieldState textInputFieldState2, UiBanner uiBanner) {
        this.isEarlyExitDialogVisible = z14;
        this.isLoading = z15;
        this.phoneNumberInputState = textInputFieldState;
        this.ssnLastFourInputState = textInputFieldState2;
        this.uiBanner = uiBanner;
    }

    public /* synthetic */ ApplicationPrefillState(boolean z14, boolean z15, TextInputFieldState textInputFieldState, TextInputFieldState textInputFieldState2, UiBanner uiBanner, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this((i14 & 1) != 0 ? false : z14, (i14 & 2) != 0 ? false : z15, (i14 & 4) != 0 ? null : textInputFieldState, (i14 & 8) != 0 ? null : textInputFieldState2, (i14 & 16) != 0 ? null : uiBanner);
    }
}
