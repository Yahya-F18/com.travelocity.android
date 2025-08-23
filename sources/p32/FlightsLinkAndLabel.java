package p32;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.PillElement;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import p714wr.FlightExperienceActionLinkFragment;
import p714wr.FlightResourceLinkActionFragment;

/* compiled from: FlightsJourneyDetails.kt */
@Metadata(m122959d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0010\b\u0087\b\u0018\u00002\u00020\u0001BS\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0002\u0012\u0006\u0010\u0007\u001a\u00020\u0002\u0012\u0006\u0010\b\u001a\u00020\u0002\u0012\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\t\u0012\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\f0\t¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0010\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0013\u001a\u00020\u0012HÖ\u0001¢\u0006\u0004\b\u0013\u0010\u0014J\u001a\u0010\u0017\u001a\u00020\u00162\b\u0010\u0015\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0017\u0010\u0018R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u001b\u0010\u0011R\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u001a\u001a\u0004\b\u001d\u0010\u0011R\u0017\u0010\u0005\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u001a\u001a\u0004\b\u001e\u0010\u0011R\u0017\u0010\u0006\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001f\u0010\u001a\u001a\u0004\b \u0010\u0011R\u0017\u0010\u0007\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b!\u0010\u001a\u001a\u0004\b!\u0010\u0011R\u0017\u0010\b\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001e\u0010\u001a\u001a\u0004\b\u001f\u0010\u0011R\u001d\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\t8\u0006¢\u0006\f\n\u0004\b\"\u0010#\u001a\u0004\b\u001c\u0010$R\u001d\u0010\r\u001a\b\u0012\u0004\u0012\u00020\f0\t8\u0006¢\u0006\f\n\u0004\b%\u0010#\u001a\u0004\b\u0019\u0010$¨\u0006&"}, m122960d2 = {"Lp32/p;", "", "", PillElement.JSON_PROPERTY_LABEL, "labelAccessibility", "linkValue", "linkIconToken", "linkLabel", "linkAccessibility", "", "Lwr/r2$b;", "displayAnalytics", "Lwr/f3$a;", "clickAnalytics", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/util/List;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "b", "getLabelAccessibility", PhoneLaunchActivity.TAG, "d", "getLinkIconToken", "e", "g", "Ljava/util/List;", "()Ljava/util/List;", "h", "flights_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: p32.p, reason: from toString */
/* loaded from: classes19.dex */
public final /* data */ class FlightsLinkAndLabel {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final String label;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    public final String labelAccessibility;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    @NotNull
    public final String linkValue;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    @NotNull
    public final String linkIconToken;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    @NotNull
    public final String linkLabel;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    @NotNull
    public final String linkAccessibility;

    /* renamed from: g, reason: from kotlin metadata and from toString */
    @NotNull
    public final List<FlightExperienceActionLinkFragment.EgcsOnClickAnalytic> displayAnalytics;

    /* renamed from: h, reason: from kotlin metadata and from toString */
    @NotNull
    public final List<FlightResourceLinkActionFragment.EgcsAnalytic> clickAnalytics;

    public FlightsLinkAndLabel(@NotNull String label, @NotNull String labelAccessibility, @NotNull String linkValue, @NotNull String linkIconToken, @NotNull String linkLabel, @NotNull String linkAccessibility, @NotNull List<FlightExperienceActionLinkFragment.EgcsOnClickAnalytic> displayAnalytics, @NotNull List<FlightResourceLinkActionFragment.EgcsAnalytic> clickAnalytics) {
        Intrinsics.checkNotNullParameter(label, "label");
        Intrinsics.checkNotNullParameter(labelAccessibility, "labelAccessibility");
        Intrinsics.checkNotNullParameter(linkValue, "linkValue");
        Intrinsics.checkNotNullParameter(linkIconToken, "linkIconToken");
        Intrinsics.checkNotNullParameter(linkLabel, "linkLabel");
        Intrinsics.checkNotNullParameter(linkAccessibility, "linkAccessibility");
        Intrinsics.checkNotNullParameter(displayAnalytics, "displayAnalytics");
        Intrinsics.checkNotNullParameter(clickAnalytics, "clickAnalytics");
        this.label = label;
        this.labelAccessibility = labelAccessibility;
        this.linkValue = linkValue;
        this.linkIconToken = linkIconToken;
        this.linkLabel = linkLabel;
        this.linkAccessibility = linkAccessibility;
        this.displayAnalytics = displayAnalytics;
        this.clickAnalytics = clickAnalytics;
    }

    @NotNull
    /* renamed from: a */
    public final List<FlightResourceLinkActionFragment.EgcsAnalytic> m185920a() {
        return this.clickAnalytics;
    }

    @NotNull
    /* renamed from: b */
    public final List<FlightExperienceActionLinkFragment.EgcsOnClickAnalytic> m185921b() {
        return this.displayAnalytics;
    }

    @NotNull
    /* renamed from: c, reason: from getter */
    public final String getLabel() {
        return this.label;
    }

    @NotNull
    /* renamed from: d, reason: from getter */
    public final String getLinkAccessibility() {
        return this.linkAccessibility;
    }

    @NotNull
    /* renamed from: e, reason: from getter */
    public final String getLinkLabel() {
        return this.linkLabel;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof FlightsLinkAndLabel)) {
            return false;
        }
        FlightsLinkAndLabel flightsLinkAndLabel = (FlightsLinkAndLabel) other;
        return Intrinsics.m123810e(this.label, flightsLinkAndLabel.label) && Intrinsics.m123810e(this.labelAccessibility, flightsLinkAndLabel.labelAccessibility) && Intrinsics.m123810e(this.linkValue, flightsLinkAndLabel.linkValue) && Intrinsics.m123810e(this.linkIconToken, flightsLinkAndLabel.linkIconToken) && Intrinsics.m123810e(this.linkLabel, flightsLinkAndLabel.linkLabel) && Intrinsics.m123810e(this.linkAccessibility, flightsLinkAndLabel.linkAccessibility) && Intrinsics.m123810e(this.displayAnalytics, flightsLinkAndLabel.displayAnalytics) && Intrinsics.m123810e(this.clickAnalytics, flightsLinkAndLabel.clickAnalytics);
    }

    @NotNull
    /* renamed from: f, reason: from getter */
    public final String getLinkValue() {
        return this.linkValue;
    }

    public int hashCode() {
        return (((((((((((((this.label.hashCode() * 31) + this.labelAccessibility.hashCode()) * 31) + this.linkValue.hashCode()) * 31) + this.linkIconToken.hashCode()) * 31) + this.linkLabel.hashCode()) * 31) + this.linkAccessibility.hashCode()) * 31) + this.displayAnalytics.hashCode()) * 31) + this.clickAnalytics.hashCode();
    }

    @NotNull
    public String toString() {
        return "FlightsLinkAndLabel(label=" + this.label + ", labelAccessibility=" + this.labelAccessibility + ", linkValue=" + this.linkValue + ", linkIconToken=" + this.linkIconToken + ", linkLabel=" + this.linkLabel + ", linkAccessibility=" + this.linkAccessibility + ", displayAnalytics=" + this.displayAnalytics + ", clickAnalytics=" + this.clickAnalytics + ")";
    }
}
