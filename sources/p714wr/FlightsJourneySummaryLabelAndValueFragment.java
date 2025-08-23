package p714wr;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.PillElement;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import ma.InterfaceC46486m0;
import org.jetbrains.annotations.NotNull;

/* compiled from: FlightsJourneySummaryLabelAndValueFragment.kt */
@Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000b\b\u0086\b\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\t\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u000eHÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\nR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0014\u001a\u0004\b\u0017\u0010\nR\u0017\u0010\u0005\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0014\u001a\u0004\b\u0019\u0010\nR\u0017\u0010\u0006\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u0014\u001a\u0004\b\u0013\u0010\n¨\u0006\u001b"}, m122960d2 = {"Lwr/aa;", "Lma/m0;", "", PillElement.JSON_PROPERTY_LABEL, "accessibilityMessage", "value", "__typename", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "d", "Ljava/lang/String;", "b", "e", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, PhoneLaunchActivity.TAG, PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "g", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: wr.aa, reason: from toString */
/* loaded from: classes14.dex */
public final /* data */ class FlightsJourneySummaryLabelAndValueFragment implements InterfaceC46486m0 {

    /* renamed from: d, reason: from kotlin metadata and from toString */
    @NotNull
    public final String label;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    @NotNull
    public final String accessibilityMessage;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    @NotNull
    public final String value;

    /* renamed from: g, reason: from kotlin metadata and from toString */
    @NotNull
    public final String __typename;

    public FlightsJourneySummaryLabelAndValueFragment(@NotNull String label, @NotNull String accessibilityMessage, @NotNull String value, @NotNull String __typename) {
        Intrinsics.checkNotNullParameter(label, "label");
        Intrinsics.checkNotNullParameter(accessibilityMessage, "accessibilityMessage");
        Intrinsics.checkNotNullParameter(value, "value");
        Intrinsics.checkNotNullParameter(__typename, "__typename");
        this.label = label;
        this.accessibilityMessage = accessibilityMessage;
        this.value = value;
        this.__typename = __typename;
    }

    @NotNull
    /* renamed from: a, reason: from getter */
    public final String getAccessibilityMessage() {
        return this.accessibilityMessage;
    }

    @NotNull
    /* renamed from: b, reason: from getter */
    public final String getLabel() {
        return this.label;
    }

    @NotNull
    /* renamed from: c, reason: from getter */
    public final String getValue() {
        return this.value;
    }

    @NotNull
    /* renamed from: d, reason: from getter */
    public final String get__typename() {
        return this.__typename;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof FlightsJourneySummaryLabelAndValueFragment)) {
            return false;
        }
        FlightsJourneySummaryLabelAndValueFragment flightsJourneySummaryLabelAndValueFragment = (FlightsJourneySummaryLabelAndValueFragment) other;
        return Intrinsics.m123810e(this.label, flightsJourneySummaryLabelAndValueFragment.label) && Intrinsics.m123810e(this.accessibilityMessage, flightsJourneySummaryLabelAndValueFragment.accessibilityMessage) && Intrinsics.m123810e(this.value, flightsJourneySummaryLabelAndValueFragment.value) && Intrinsics.m123810e(this.__typename, flightsJourneySummaryLabelAndValueFragment.__typename);
    }

    public int hashCode() {
        return (((((this.label.hashCode() * 31) + this.accessibilityMessage.hashCode()) * 31) + this.value.hashCode()) * 31) + this.__typename.hashCode();
    }

    @NotNull
    public String toString() {
        return "FlightsJourneySummaryLabelAndValueFragment(label=" + this.label + ", accessibilityMessage=" + this.accessibilityMessage + ", value=" + this.value + ", __typename=" + this.__typename + ")";
    }
}
