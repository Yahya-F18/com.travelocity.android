package o22;

import com.expedia.bookings.androidcommon.mojo.adapters.extension.share.MJExtensionShareKt;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import md0.cl0;
import org.jetbrains.annotations.NotNull;
import p415lq.ClientActionFragment;

/* compiled from: AncillaryDetailsFooterData.kt */
@Metadata(m122959d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0012\b\u0087\b\u0018\u00002\u00020\u0001B3\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0004\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\r\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u0010\u001a\u00020\u000fHÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u001a\u0010\u0013\u001a\u00020\t2\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0013\u0010\u0014R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018R\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u001b\u0010\u000eR\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u001a\u001a\u0004\b\u0015\u0010\u000eR\u0017\u0010\b\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u001c\u001a\u0004\b\u0019\u0010\u001dR\u0017\u0010\n\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b\u001e\u0010 ¨\u0006!"}, m122960d2 = {"Lo22/r;", "", "Llq/j;", "clientActionFragment", "", MJExtensionShareKt.SHARE_TRIP_BUTTON_TEXT, "accessibilityMessage", "Lmd0/cl0;", "buttonStyle", "", "isDisabled", "<init>", "(Llq/j;Ljava/lang/String;Ljava/lang/String;Lmd0/cl0;Z)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Llq/j;", "d", "()Llq/j;", "b", "Ljava/lang/String;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Lmd0/cl0;", "()Lmd0/cl0;", "e", "Z", "()Z", "flights_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: o22.r, reason: from toString */
/* loaded from: classes19.dex */
public final /* data */ class JourneyFooterButton {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final ClientActionFragment clientActionFragment;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    public final String buttonText;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    public final String accessibilityMessage;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    @NotNull
    public final cl0 buttonStyle;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    public final boolean isDisabled;

    public JourneyFooterButton(@NotNull ClientActionFragment clientActionFragment, String str, String str2, @NotNull cl0 buttonStyle, boolean z14) {
        Intrinsics.checkNotNullParameter(clientActionFragment, "clientActionFragment");
        Intrinsics.checkNotNullParameter(buttonStyle, "buttonStyle");
        this.clientActionFragment = clientActionFragment;
        this.buttonText = str;
        this.accessibilityMessage = str2;
        this.buttonStyle = buttonStyle;
        this.isDisabled = z14;
    }

    /* renamed from: a, reason: from getter */
    public final String getAccessibilityMessage() {
        return this.accessibilityMessage;
    }

    @NotNull
    /* renamed from: b, reason: from getter */
    public final cl0 getButtonStyle() {
        return this.buttonStyle;
    }

    /* renamed from: c, reason: from getter */
    public final String getButtonText() {
        return this.buttonText;
    }

    @NotNull
    /* renamed from: d, reason: from getter */
    public final ClientActionFragment getClientActionFragment() {
        return this.clientActionFragment;
    }

    /* renamed from: e, reason: from getter */
    public final boolean getIsDisabled() {
        return this.isDisabled;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof JourneyFooterButton)) {
            return false;
        }
        JourneyFooterButton journeyFooterButton = (JourneyFooterButton) other;
        return Intrinsics.m123810e(this.clientActionFragment, journeyFooterButton.clientActionFragment) && Intrinsics.m123810e(this.buttonText, journeyFooterButton.buttonText) && Intrinsics.m123810e(this.accessibilityMessage, journeyFooterButton.accessibilityMessage) && this.buttonStyle == journeyFooterButton.buttonStyle && this.isDisabled == journeyFooterButton.isDisabled;
    }

    public int hashCode() {
        int iHashCode = this.clientActionFragment.hashCode() * 31;
        String str = this.buttonText;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.accessibilityMessage;
        return ((((iHashCode2 + (str2 != null ? str2.hashCode() : 0)) * 31) + this.buttonStyle.hashCode()) * 31) + Boolean.hashCode(this.isDisabled);
    }

    @NotNull
    public String toString() {
        return "JourneyFooterButton(clientActionFragment=" + this.clientActionFragment + ", buttonText=" + this.buttonText + ", accessibilityMessage=" + this.accessibilityMessage + ", buttonStyle=" + this.buttonStyle + ", isDisabled=" + this.isDisabled + ")";
    }
}
