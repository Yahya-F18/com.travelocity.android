package p191dw;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import ge.EgdsPlainText;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import ma.InterfaceC46486m0;
import md0.kl0;
import org.jetbrains.annotations.NotNull;
import p251fw.EGDSSpannableText;

/* compiled from: InitialAuthEGDSBasicCheckBox.kt */
@Metadata(m122959d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0013\b\u0087\b\u0018\u00002\u00020\u0001:\u0001#B1\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0004\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\r\u001a\u00020\u0007HÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u0010\u001a\u00020\u000fHÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u001a\u0010\u0014\u001a\u00020\u00042\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012HÖ\u0003¢\u0006\u0004\b\u0014\u0010\u0015R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u001a\u001a\u0004\b\u001b\u0010\u001cR\u0017\u0010\u0006\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u001d\u0010\u001a\u001a\u0004\b\u0016\u0010\u001cR\u0019\u0010\b\u001a\u0004\u0018\u00010\u00078\u0006¢\u0006\f\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b \u0010\u000eR\u0017\u0010\n\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b!\u0010\"\u001a\u0004\b#\u0010$¨\u0006%"}, m122960d2 = {"Ldw/r6;", "Lma/m0;", "Lmd0/kl0;", "state", "", "enabled", "required", "", "errorMessage", "Ldw/r6$a;", "egdsTextLabel", "<init>", "(Lmd0/kl0;ZZLjava/lang/String;Ldw/r6$a;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "equals", "(Ljava/lang/Object;)Z", "d", "Lmd0/kl0;", "e", "()Lmd0/kl0;", "Z", "b", "()Z", PhoneLaunchActivity.TAG, "g", "Ljava/lang/String;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "h", "Ldw/r6$a;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ldw/r6$a;", "identity_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: dw.r6, reason: from toString */
/* loaded from: classes15.dex */
public final /* data */ class InitialAuthEGDSBasicCheckBox implements InterfaceC46486m0 {

    /* renamed from: d, reason: from kotlin metadata and from toString */
    @NotNull
    public final kl0 state;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    public final boolean enabled;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    public final boolean required;

    /* renamed from: g, reason: from kotlin metadata and from toString */
    public final String errorMessage;

    /* renamed from: h, reason: from kotlin metadata and from toString */
    @NotNull
    public final EgdsTextLabel egdsTextLabel;

    /* compiled from: InitialAuthEGDSBasicCheckBox.kt */
    @Metadata(m122959d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u000b\b\u0087\b\u0018\u00002\u00020\u0001B#\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u000bR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0016\u0010\u0018R\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0019\u001a\u0004\b\u0013\u0010\u001a¨\u0006\u001b"}, m122960d2 = {"Ldw/r6$a;", "", "", "__typename", "Lge/p6;", "egdsPlainText", "Lfw/h0;", "eGDSSpannableText", "<init>", "(Ljava/lang/String;Lge/p6;Lfw/h0;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "b", "Lge/p6;", "()Lge/p6;", "Lfw/h0;", "()Lfw/h0;", "identity_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: dw.r6$a, reason: from toString */
    public static final /* data */ class EgdsTextLabel {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final EgdsPlainText egdsPlainText;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        public final EGDSSpannableText eGDSSpannableText;

        public EgdsTextLabel(@NotNull String __typename, EgdsPlainText egdsPlainText, EGDSSpannableText eGDSSpannableText) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            this.__typename = __typename;
            this.egdsPlainText = egdsPlainText;
            this.eGDSSpannableText = eGDSSpannableText;
        }

        /* renamed from: a, reason: from getter */
        public final EGDSSpannableText getEGDSSpannableText() {
            return this.eGDSSpannableText;
        }

        /* renamed from: b, reason: from getter */
        public final EgdsPlainText getEgdsPlainText() {
            return this.egdsPlainText;
        }

        @NotNull
        /* renamed from: c, reason: from getter */
        public final String get__typename() {
            return this.__typename;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof EgdsTextLabel)) {
                return false;
            }
            EgdsTextLabel egdsTextLabel = (EgdsTextLabel) other;
            return Intrinsics.m123810e(this.__typename, egdsTextLabel.__typename) && Intrinsics.m123810e(this.egdsPlainText, egdsTextLabel.egdsPlainText) && Intrinsics.m123810e(this.eGDSSpannableText, egdsTextLabel.eGDSSpannableText);
        }

        public int hashCode() {
            int iHashCode = this.__typename.hashCode() * 31;
            EgdsPlainText egdsPlainText = this.egdsPlainText;
            int iHashCode2 = (iHashCode + (egdsPlainText == null ? 0 : egdsPlainText.hashCode())) * 31;
            EGDSSpannableText eGDSSpannableText = this.eGDSSpannableText;
            return iHashCode2 + (eGDSSpannableText != null ? eGDSSpannableText.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "EgdsTextLabel(__typename=" + this.__typename + ", egdsPlainText=" + this.egdsPlainText + ", eGDSSpannableText=" + this.eGDSSpannableText + ")";
        }
    }

    public InitialAuthEGDSBasicCheckBox(@NotNull kl0 state, boolean z14, boolean z15, String str, @NotNull EgdsTextLabel egdsTextLabel) {
        Intrinsics.checkNotNullParameter(state, "state");
        Intrinsics.checkNotNullParameter(egdsTextLabel, "egdsTextLabel");
        this.state = state;
        this.enabled = z14;
        this.required = z15;
        this.errorMessage = str;
        this.egdsTextLabel = egdsTextLabel;
    }

    @NotNull
    /* renamed from: a, reason: from getter */
    public final EgdsTextLabel getEgdsTextLabel() {
        return this.egdsTextLabel;
    }

    /* renamed from: b, reason: from getter */
    public final boolean getEnabled() {
        return this.enabled;
    }

    /* renamed from: c, reason: from getter */
    public final String getErrorMessage() {
        return this.errorMessage;
    }

    /* renamed from: d, reason: from getter */
    public final boolean getRequired() {
        return this.required;
    }

    @NotNull
    /* renamed from: e, reason: from getter */
    public final kl0 getState() {
        return this.state;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof InitialAuthEGDSBasicCheckBox)) {
            return false;
        }
        InitialAuthEGDSBasicCheckBox initialAuthEGDSBasicCheckBox = (InitialAuthEGDSBasicCheckBox) other;
        return this.state == initialAuthEGDSBasicCheckBox.state && this.enabled == initialAuthEGDSBasicCheckBox.enabled && this.required == initialAuthEGDSBasicCheckBox.required && Intrinsics.m123810e(this.errorMessage, initialAuthEGDSBasicCheckBox.errorMessage) && Intrinsics.m123810e(this.egdsTextLabel, initialAuthEGDSBasicCheckBox.egdsTextLabel);
    }

    public int hashCode() {
        int iHashCode = ((((this.state.hashCode() * 31) + Boolean.hashCode(this.enabled)) * 31) + Boolean.hashCode(this.required)) * 31;
        String str = this.errorMessage;
        return ((iHashCode + (str == null ? 0 : str.hashCode())) * 31) + this.egdsTextLabel.hashCode();
    }

    @NotNull
    public String toString() {
        return "InitialAuthEGDSBasicCheckBox(state=" + this.state + ", enabled=" + this.enabled + ", required=" + this.required + ", errorMessage=" + this.errorMessage + ", egdsTextLabel=" + this.egdsTextLabel + ")";
    }
}
