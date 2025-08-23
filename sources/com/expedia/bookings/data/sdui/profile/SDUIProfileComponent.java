package com.expedia.bookings.data.sdui.profile;

import com.expedia.bookings.data.sdui.SDUIImpressionEventTracking;
import com.expedia.bookings.data.sdui.element.SDUIElement;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: SDUIProfileComponent.kt */
@Metadata(m122959d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u001f\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\u000b\u0010\u000e\u001a\u0004\u0018\u00010\u0006HÆ\u0003J%\u0010\u000f\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006HÆ\u0001J\u0013\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001J\t\u0010\u0015\u001a\u00020\u0016HÖ\u0001R\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f¨\u0006\u0017"}, m122960d2 = {"Lcom/expedia/bookings/data/sdui/profile/SDUIProfileComponent;", "", "elements", "", "Lcom/expedia/bookings/data/sdui/element/SDUIElement;", "impressionEventTracking", "Lcom/expedia/bookings/data/sdui/SDUIImpressionEventTracking;", "<init>", "(Ljava/util/List;Lcom/expedia/bookings/data/sdui/SDUIImpressionEventTracking;)V", "getElements", "()Ljava/util/List;", "getImpressionEventTracking", "()Lcom/expedia/bookings/data/sdui/SDUIImpressionEventTracking;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final /* data */ class SDUIProfileComponent {

    @NotNull
    private final List<SDUIElement> elements;
    private final SDUIImpressionEventTracking impressionEventTracking;

    /* JADX WARN: Multi-variable type inference failed */
    public SDUIProfileComponent(@NotNull List<? extends SDUIElement> elements, SDUIImpressionEventTracking sDUIImpressionEventTracking) {
        Intrinsics.checkNotNullParameter(elements, "elements");
        this.elements = elements;
        this.impressionEventTracking = sDUIImpressionEventTracking;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ SDUIProfileComponent copy$default(SDUIProfileComponent sDUIProfileComponent, List list, SDUIImpressionEventTracking sDUIImpressionEventTracking, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            list = sDUIProfileComponent.elements;
        }
        if ((i14 & 2) != 0) {
            sDUIImpressionEventTracking = sDUIProfileComponent.impressionEventTracking;
        }
        return sDUIProfileComponent.copy(list, sDUIImpressionEventTracking);
    }

    @NotNull
    public final List<SDUIElement> component1() {
        return this.elements;
    }

    /* renamed from: component2, reason: from getter */
    public final SDUIImpressionEventTracking getImpressionEventTracking() {
        return this.impressionEventTracking;
    }

    @NotNull
    public final SDUIProfileComponent copy(@NotNull List<? extends SDUIElement> elements, SDUIImpressionEventTracking impressionEventTracking) {
        Intrinsics.checkNotNullParameter(elements, "elements");
        return new SDUIProfileComponent(elements, impressionEventTracking);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SDUIProfileComponent)) {
            return false;
        }
        SDUIProfileComponent sDUIProfileComponent = (SDUIProfileComponent) other;
        return Intrinsics.m123810e(this.elements, sDUIProfileComponent.elements) && Intrinsics.m123810e(this.impressionEventTracking, sDUIProfileComponent.impressionEventTracking);
    }

    @NotNull
    public final List<SDUIElement> getElements() {
        return this.elements;
    }

    public final SDUIImpressionEventTracking getImpressionEventTracking() {
        return this.impressionEventTracking;
    }

    public int hashCode() {
        int iHashCode = this.elements.hashCode() * 31;
        SDUIImpressionEventTracking sDUIImpressionEventTracking = this.impressionEventTracking;
        return iHashCode + (sDUIImpressionEventTracking == null ? 0 : sDUIImpressionEventTracking.hashCode());
    }

    @NotNull
    public String toString() {
        return "SDUIProfileComponent(elements=" + this.elements + ", impressionEventTracking=" + this.impressionEventTracking + ")";
    }
}
