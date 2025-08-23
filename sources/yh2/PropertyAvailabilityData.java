package yh2;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: PropertyAvailabilityData.kt */
@Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\t\b\u0081\b\u0018\u00002\u00020\u0001B#\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u0004¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016R#\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u00048\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0017\u001a\u0004\b\u0013\u0010\u0018¨\u0006\u0019"}, m122960d2 = {"Lyh2/h;", "", "Lyh2/c;", "defaults", "", "", "Lyh2/b;", "days", "<init>", "(Lyh2/c;Ljava/util/Map;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lyh2/c;", "b", "()Lyh2/c;", "Ljava/util/Map;", "()Ljava/util/Map;", "lodging_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: yh2.h, reason: from toString */
/* loaded from: classes19.dex */
public final /* data */ class PropertyAvailabilityData {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final AvailabilityDefaults defaults;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    public final Map<String, AvailabilityDay> days;

    public PropertyAvailabilityData(@NotNull AvailabilityDefaults defaults, @NotNull Map<String, AvailabilityDay> days) {
        Intrinsics.checkNotNullParameter(defaults, "defaults");
        Intrinsics.checkNotNullParameter(days, "days");
        this.defaults = defaults;
        this.days = days;
    }

    @NotNull
    /* renamed from: a */
    public final Map<String, AvailabilityDay> m268477a() {
        return this.days;
    }

    @NotNull
    /* renamed from: b, reason: from getter */
    public final AvailabilityDefaults getDefaults() {
        return this.defaults;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PropertyAvailabilityData)) {
            return false;
        }
        PropertyAvailabilityData propertyAvailabilityData = (PropertyAvailabilityData) other;
        return Intrinsics.m123810e(this.defaults, propertyAvailabilityData.defaults) && Intrinsics.m123810e(this.days, propertyAvailabilityData.days);
    }

    public int hashCode() {
        return (this.defaults.hashCode() * 31) + this.days.hashCode();
    }

    @NotNull
    public String toString() {
        return "PropertyAvailabilityData(defaults=" + this.defaults + ", days=" + this.days + ")";
    }
}
