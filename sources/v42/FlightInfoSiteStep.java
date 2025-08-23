package v42;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import ge.EgdsTextWrapper;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import md0.mc1;
import org.jetbrains.annotations.NotNull;

/* compiled from: FlightInfoSiteStepIndicator.kt */
@Metadata(m122959d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0012\b\u0087\b\u0018\u00002\u00020\u0001B/\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\b\u001a\u00020\u0006\u0012\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\r\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u0010\u001a\u00020\u000fHÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u001a\u0010\u0013\u001a\u00020\u00042\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0013\u0010\u0014R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u001b\u0010\u001cR\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u001d\u001a\u0004\b\u0015\u0010\u000eR\u0017\u0010\b\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u001e\u0010\u001d\u001a\u0004\b\u0019\u0010\u000eR\u0017\u0010\n\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u001f\u001a\u0004\b\u001e\u0010 ¨\u0006!"}, m122960d2 = {"Lv42/a;", "", "Lge/sa;", "stepIndicatorItemHeading", "", "currentStep", "", "accessibilityMessage", "activeAccessibilityMessage", "Lmd0/mc1;", "step", "<init>", "(Lge/sa;ZLjava/lang/String;Ljava/lang/String;Lmd0/mc1;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lge/sa;", "e", "()Lge/sa;", "b", "Z", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()Z", "Ljava/lang/String;", "d", "Lmd0/mc1;", "()Lmd0/mc1;", "flights_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: v42.a, reason: from toString */
/* loaded from: classes19.dex */
public final /* data */ class FlightInfoSiteStep {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final EgdsTextWrapper stepIndicatorItemHeading;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    public final boolean currentStep;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    @NotNull
    public final String accessibilityMessage;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    @NotNull
    public final String activeAccessibilityMessage;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    @NotNull
    public final mc1 step;

    public FlightInfoSiteStep(@NotNull EgdsTextWrapper stepIndicatorItemHeading, boolean z14, @NotNull String accessibilityMessage, @NotNull String activeAccessibilityMessage, @NotNull mc1 step) {
        Intrinsics.checkNotNullParameter(stepIndicatorItemHeading, "stepIndicatorItemHeading");
        Intrinsics.checkNotNullParameter(accessibilityMessage, "accessibilityMessage");
        Intrinsics.checkNotNullParameter(activeAccessibilityMessage, "activeAccessibilityMessage");
        Intrinsics.checkNotNullParameter(step, "step");
        this.stepIndicatorItemHeading = stepIndicatorItemHeading;
        this.currentStep = z14;
        this.accessibilityMessage = accessibilityMessage;
        this.activeAccessibilityMessage = activeAccessibilityMessage;
        this.step = step;
    }

    @NotNull
    /* renamed from: a, reason: from getter */
    public final String getAccessibilityMessage() {
        return this.accessibilityMessage;
    }

    @NotNull
    /* renamed from: b, reason: from getter */
    public final String getActiveAccessibilityMessage() {
        return this.activeAccessibilityMessage;
    }

    /* renamed from: c, reason: from getter */
    public final boolean getCurrentStep() {
        return this.currentStep;
    }

    @NotNull
    /* renamed from: d, reason: from getter */
    public final mc1 getStep() {
        return this.step;
    }

    @NotNull
    /* renamed from: e, reason: from getter */
    public final EgdsTextWrapper getStepIndicatorItemHeading() {
        return this.stepIndicatorItemHeading;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof FlightInfoSiteStep)) {
            return false;
        }
        FlightInfoSiteStep flightInfoSiteStep = (FlightInfoSiteStep) other;
        return Intrinsics.m123810e(this.stepIndicatorItemHeading, flightInfoSiteStep.stepIndicatorItemHeading) && this.currentStep == flightInfoSiteStep.currentStep && Intrinsics.m123810e(this.accessibilityMessage, flightInfoSiteStep.accessibilityMessage) && Intrinsics.m123810e(this.activeAccessibilityMessage, flightInfoSiteStep.activeAccessibilityMessage) && this.step == flightInfoSiteStep.step;
    }

    public int hashCode() {
        return (((((((this.stepIndicatorItemHeading.hashCode() * 31) + Boolean.hashCode(this.currentStep)) * 31) + this.accessibilityMessage.hashCode()) * 31) + this.activeAccessibilityMessage.hashCode()) * 31) + this.step.hashCode();
    }

    @NotNull
    public String toString() {
        return "FlightInfoSiteStep(stepIndicatorItemHeading=" + this.stepIndicatorItemHeading + ", currentStep=" + this.currentStep + ", accessibilityMessage=" + this.accessibilityMessage + ", activeAccessibilityMessage=" + this.activeAccessibilityMessage + ", step=" + this.step + ")";
    }
}
