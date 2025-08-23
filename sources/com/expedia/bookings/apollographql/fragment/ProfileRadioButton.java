package com.expedia.bookings.apollographql.fragment;

import com.expediagroup.p150ui.platform.mojo.protocol.model.PillElement;
import com.expediagroup.p150ui.platform.mojo.protocol.model.UisPrimeTrackingAction;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import ma.InterfaceC46486m0;
import org.jetbrains.annotations.NotNull;

/* compiled from: ProfileRadioButton.kt */
@Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\t\b\u0086\b\u0018\u00002\u00020\u0001:\u0001\u001eB!\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\t\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u000b\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u000b\u0010\nJ\u0012\u0010\f\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0004\b\f\u0010\rJ0\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u00022\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005HÆ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0010\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0010\u0010\nJ\u0010\u0010\u0012\u001a\u00020\u0011HÖ\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u001a\u0010\u0017\u001a\u00020\u00162\b\u0010\u0015\u001a\u0004\u0018\u00010\u0014HÖ\u0003¢\u0006\u0004\b\u0017\u0010\u0018R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0019\u001a\u0004\b\u001a\u0010\nR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0004\u0010\u0019\u001a\u0004\b\u001b\u0010\nR\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u001c\u001a\u0004\b\u001d\u0010\r¨\u0006\u001f"}, m122960d2 = {"Lcom/expedia/bookings/apollographql/fragment/ProfileRadioButton;", "Lma/m0;", "", "value", PillElement.JSON_PROPERTY_LABEL, "Lcom/expedia/bookings/apollographql/fragment/ProfileRadioButton$SubmitAnalytics;", "submitAnalytics", "<init>", "(Ljava/lang/String;Ljava/lang/String;Lcom/expedia/bookings/apollographql/fragment/ProfileRadioButton$SubmitAnalytics;)V", "component1", "()Ljava/lang/String;", "component2", "component3", "()Lcom/expedia/bookings/apollographql/fragment/ProfileRadioButton$SubmitAnalytics;", "copy", "(Ljava/lang/String;Ljava/lang/String;Lcom/expedia/bookings/apollographql/fragment/ProfileRadioButton$SubmitAnalytics;)Lcom/expedia/bookings/apollographql/fragment/ProfileRadioButton;", "toString", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getValue", "getLabel", "Lcom/expedia/bookings/apollographql/fragment/ProfileRadioButton$SubmitAnalytics;", "getSubmitAnalytics", "SubmitAnalytics", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final /* data */ class ProfileRadioButton implements InterfaceC46486m0 {

    @NotNull
    private final String label;
    private final SubmitAnalytics submitAnalytics;

    @NotNull
    private final String value;

    /* compiled from: ProfileRadioButton.kt */
    @Metadata(m122959d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\t\u0010\n\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000b\u001a\u00020\u0003HÆ\u0003J\u001d\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001J\t\u0010\u0012\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\b¨\u0006\u0013"}, m122960d2 = {"Lcom/expedia/bookings/apollographql/fragment/ProfileRadioButton$SubmitAnalytics;", "", UisPrimeTrackingAction.JSON_PROPERTY_LINK_NAME, "", UisPrimeTrackingAction.JSON_PROPERTY_REFERRER_ID, "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "getLinkName", "()Ljava/lang/String;", "getReferrerId", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final /* data */ class SubmitAnalytics {

        @NotNull
        private final String linkName;

        @NotNull
        private final String referrerId;

        public SubmitAnalytics(@NotNull String linkName, @NotNull String referrerId) {
            Intrinsics.checkNotNullParameter(linkName, "linkName");
            Intrinsics.checkNotNullParameter(referrerId, "referrerId");
            this.linkName = linkName;
            this.referrerId = referrerId;
        }

        public static /* synthetic */ SubmitAnalytics copy$default(SubmitAnalytics submitAnalytics, String str, String str2, int i14, Object obj) {
            if ((i14 & 1) != 0) {
                str = submitAnalytics.linkName;
            }
            if ((i14 & 2) != 0) {
                str2 = submitAnalytics.referrerId;
            }
            return submitAnalytics.copy(str, str2);
        }

        @NotNull
        /* renamed from: component1, reason: from getter */
        public final String getLinkName() {
            return this.linkName;
        }

        @NotNull
        /* renamed from: component2, reason: from getter */
        public final String getReferrerId() {
            return this.referrerId;
        }

        @NotNull
        public final SubmitAnalytics copy(@NotNull String linkName, @NotNull String referrerId) {
            Intrinsics.checkNotNullParameter(linkName, "linkName");
            Intrinsics.checkNotNullParameter(referrerId, "referrerId");
            return new SubmitAnalytics(linkName, referrerId);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof SubmitAnalytics)) {
                return false;
            }
            SubmitAnalytics submitAnalytics = (SubmitAnalytics) other;
            return Intrinsics.m123810e(this.linkName, submitAnalytics.linkName) && Intrinsics.m123810e(this.referrerId, submitAnalytics.referrerId);
        }

        @NotNull
        public final String getLinkName() {
            return this.linkName;
        }

        @NotNull
        public final String getReferrerId() {
            return this.referrerId;
        }

        public int hashCode() {
            return (this.linkName.hashCode() * 31) + this.referrerId.hashCode();
        }

        @NotNull
        public String toString() {
            return "SubmitAnalytics(linkName=" + this.linkName + ", referrerId=" + this.referrerId + ")";
        }
    }

    public ProfileRadioButton(@NotNull String value, @NotNull String label, SubmitAnalytics submitAnalytics) {
        Intrinsics.checkNotNullParameter(value, "value");
        Intrinsics.checkNotNullParameter(label, "label");
        this.value = value;
        this.label = label;
        this.submitAnalytics = submitAnalytics;
    }

    public static /* synthetic */ ProfileRadioButton copy$default(ProfileRadioButton profileRadioButton, String str, String str2, SubmitAnalytics submitAnalytics, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            str = profileRadioButton.value;
        }
        if ((i14 & 2) != 0) {
            str2 = profileRadioButton.label;
        }
        if ((i14 & 4) != 0) {
            submitAnalytics = profileRadioButton.submitAnalytics;
        }
        return profileRadioButton.copy(str, str2, submitAnalytics);
    }

    @NotNull
    /* renamed from: component1, reason: from getter */
    public final String getValue() {
        return this.value;
    }

    @NotNull
    /* renamed from: component2, reason: from getter */
    public final String getLabel() {
        return this.label;
    }

    /* renamed from: component3, reason: from getter */
    public final SubmitAnalytics getSubmitAnalytics() {
        return this.submitAnalytics;
    }

    @NotNull
    public final ProfileRadioButton copy(@NotNull String value, @NotNull String label, SubmitAnalytics submitAnalytics) {
        Intrinsics.checkNotNullParameter(value, "value");
        Intrinsics.checkNotNullParameter(label, "label");
        return new ProfileRadioButton(value, label, submitAnalytics);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ProfileRadioButton)) {
            return false;
        }
        ProfileRadioButton profileRadioButton = (ProfileRadioButton) other;
        return Intrinsics.m123810e(this.value, profileRadioButton.value) && Intrinsics.m123810e(this.label, profileRadioButton.label) && Intrinsics.m123810e(this.submitAnalytics, profileRadioButton.submitAnalytics);
    }

    @NotNull
    public final String getLabel() {
        return this.label;
    }

    public final SubmitAnalytics getSubmitAnalytics() {
        return this.submitAnalytics;
    }

    @NotNull
    public final String getValue() {
        return this.value;
    }

    public int hashCode() {
        int iHashCode = ((this.value.hashCode() * 31) + this.label.hashCode()) * 31;
        SubmitAnalytics submitAnalytics = this.submitAnalytics;
        return iHashCode + (submitAnalytics == null ? 0 : submitAnalytics.hashCode());
    }

    @NotNull
    public String toString() {
        return "ProfileRadioButton(value=" + this.value + ", label=" + this.label + ", submitAnalytics=" + this.submitAnalytics + ")";
    }
}
