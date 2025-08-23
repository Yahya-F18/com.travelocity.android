package com.expedia.bookings.data.sdui.element;

import com.expedia.bookingservicing.changeBooking.flight.utils.UrlParamsAndKeys;
import com.expediagroup.p150ui.platform.mojo.protocol.model.PillElement;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: SDUITravelerSelector.kt */
@Metadata(m122959d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u001d\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\r\u001a\u00020\u0003HÆ\u0003J\u000f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0003J#\u0010\u000f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0001J\u0013\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001J\t\u0010\u0015\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f¨\u0006\u0016"}, m122960d2 = {"Lcom/expedia/bookings/data/sdui/element/SDUIAgeInputConfig;", "", PillElement.JSON_PROPERTY_LABEL, "", UrlParamsAndKeys.optionsParam, "", "Lcom/expedia/bookings/data/sdui/element/SDUIOption;", "<init>", "(Ljava/lang/String;Ljava/util/List;)V", "getLabel", "()Ljava/lang/String;", "getOptions", "()Ljava/util/List;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final /* data */ class SDUIAgeInputConfig {

    @NotNull
    private final String label;

    @NotNull
    private final List<SDUIOption> options;

    public SDUIAgeInputConfig(@NotNull String label, @NotNull List<SDUIOption> options) {
        Intrinsics.checkNotNullParameter(label, "label");
        Intrinsics.checkNotNullParameter(options, "options");
        this.label = label;
        this.options = options;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ SDUIAgeInputConfig copy$default(SDUIAgeInputConfig sDUIAgeInputConfig, String str, List list, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            str = sDUIAgeInputConfig.label;
        }
        if ((i14 & 2) != 0) {
            list = sDUIAgeInputConfig.options;
        }
        return sDUIAgeInputConfig.copy(str, list);
    }

    @NotNull
    /* renamed from: component1, reason: from getter */
    public final String getLabel() {
        return this.label;
    }

    @NotNull
    public final List<SDUIOption> component2() {
        return this.options;
    }

    @NotNull
    public final SDUIAgeInputConfig copy(@NotNull String label, @NotNull List<SDUIOption> options) {
        Intrinsics.checkNotNullParameter(label, "label");
        Intrinsics.checkNotNullParameter(options, "options");
        return new SDUIAgeInputConfig(label, options);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SDUIAgeInputConfig)) {
            return false;
        }
        SDUIAgeInputConfig sDUIAgeInputConfig = (SDUIAgeInputConfig) other;
        return Intrinsics.m123810e(this.label, sDUIAgeInputConfig.label) && Intrinsics.m123810e(this.options, sDUIAgeInputConfig.options);
    }

    @NotNull
    public final String getLabel() {
        return this.label;
    }

    @NotNull
    public final List<SDUIOption> getOptions() {
        return this.options;
    }

    public int hashCode() {
        return (this.label.hashCode() * 31) + this.options.hashCode();
    }

    @NotNull
    public String toString() {
        return "SDUIAgeInputConfig(label=" + this.label + ", options=" + this.options + ")";
    }
}
