package v42;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.IconElement;
import iq.FlightStepperFragment;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: FlightInfoSiteStepIndicator.kt */
@Metadata(m122959d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\r\b\u0087\b\u0018\u00002\u00020\u0001B3\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\r\u001a\u00020\u0007HÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u0010\u001a\u00020\u000fHÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u001a\u0010\u0014\u001a\u00020\u00132\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0014\u0010\u0015R\u001d\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019R\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u001a\u001a\u0004\b\u001b\u0010\u001cR\u0017\u0010\b\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u001d\u001a\u0004\b\u001e\u0010\u000eR\u001d\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\u00028\u0006¢\u0006\f\n\u0004\b\u001f\u0010\u0017\u001a\u0004\b\u0016\u0010\u0019¨\u0006 "}, m122960d2 = {"Lv42/b;", "", "", "Lv42/a;", "flightInfoSiteStep", "Lv42/e;", IconElement.JSON_PROPERTY_ICON, "", "accessibilityMessage", "Liq/a$b;", "analytics", "<init>", "(Ljava/util/List;Lv42/e;Ljava/lang/String;Ljava/util/List;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/util/List;", "b", "()Ljava/util/List;", "Lv42/e;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()Lv42/e;", "Ljava/lang/String;", "getAccessibilityMessage", "d", "flights_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: v42.b, reason: from toString */
/* loaded from: classes19.dex */
public final /* data */ class FlightInfoSiteStepIndicator {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final List<FlightInfoSiteStep> flightInfoSiteStep;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    public final FlightStepperIconData icon;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    @NotNull
    public final String accessibilityMessage;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    @NotNull
    public final List<FlightStepperFragment.EgcsDisplayAnalytic> analytics;

    public FlightInfoSiteStepIndicator(@NotNull List<FlightInfoSiteStep> flightInfoSiteStep, @NotNull FlightStepperIconData icon, @NotNull String accessibilityMessage, @NotNull List<FlightStepperFragment.EgcsDisplayAnalytic> analytics) {
        Intrinsics.checkNotNullParameter(flightInfoSiteStep, "flightInfoSiteStep");
        Intrinsics.checkNotNullParameter(icon, "icon");
        Intrinsics.checkNotNullParameter(accessibilityMessage, "accessibilityMessage");
        Intrinsics.checkNotNullParameter(analytics, "analytics");
        this.flightInfoSiteStep = flightInfoSiteStep;
        this.icon = icon;
        this.accessibilityMessage = accessibilityMessage;
        this.analytics = analytics;
    }

    @NotNull
    /* renamed from: a */
    public final List<FlightStepperFragment.EgcsDisplayAnalytic> m242514a() {
        return this.analytics;
    }

    @NotNull
    /* renamed from: b */
    public final List<FlightInfoSiteStep> m242515b() {
        return this.flightInfoSiteStep;
    }

    @NotNull
    /* renamed from: c, reason: from getter */
    public final FlightStepperIconData getIcon() {
        return this.icon;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof FlightInfoSiteStepIndicator)) {
            return false;
        }
        FlightInfoSiteStepIndicator flightInfoSiteStepIndicator = (FlightInfoSiteStepIndicator) other;
        return Intrinsics.m123810e(this.flightInfoSiteStep, flightInfoSiteStepIndicator.flightInfoSiteStep) && Intrinsics.m123810e(this.icon, flightInfoSiteStepIndicator.icon) && Intrinsics.m123810e(this.accessibilityMessage, flightInfoSiteStepIndicator.accessibilityMessage) && Intrinsics.m123810e(this.analytics, flightInfoSiteStepIndicator.analytics);
    }

    public int hashCode() {
        return (((((this.flightInfoSiteStep.hashCode() * 31) + this.icon.hashCode()) * 31) + this.accessibilityMessage.hashCode()) * 31) + this.analytics.hashCode();
    }

    @NotNull
    public String toString() {
        return "FlightInfoSiteStepIndicator(flightInfoSiteStep=" + this.flightInfoSiteStep + ", icon=" + this.icon + ", accessibilityMessage=" + this.accessibilityMessage + ", analytics=" + this.analytics + ")";
    }
}
