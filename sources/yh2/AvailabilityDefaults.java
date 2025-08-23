package yh2;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import md0.EnumC51616xz;
import org.jetbrains.annotations.NotNull;

/* compiled from: PropertyAvailabilityData.kt */
@Metadata(m122959d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0015\b\u0081\b\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u000f\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u001a\u0010\u0012\u001a\u00020\u00062\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0012\u0010\u0013R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0014\u0010\u0016R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u0010R\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u0017\u0010\u001cR\u0017\u0010\t\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001f\u0010 ¨\u0006!"}, m122960d2 = {"Lyh2/c;", "", "Lyh2/g;", "availability", "", "minStay", "", "isSelectable", "Lmd0/xz;", "selectabilityMessage", "<init>", "(Lyh2/g;IZLmd0/xz;)V", "", "toString", "()Ljava/lang/String;", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lyh2/g;", "()Lyh2/g;", "b", "I", "getMinStay", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Z", "()Z", "d", "Lmd0/xz;", "getSelectabilityMessage", "()Lmd0/xz;", "lodging_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: yh2.c, reason: from toString */
/* loaded from: classes19.dex */
public final /* data */ class AvailabilityDefaults {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final EnumC85449g availability;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    public final int minStay;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    public final boolean isSelectable;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    @NotNull
    public final EnumC51616xz selectabilityMessage;

    public AvailabilityDefaults(@NotNull EnumC85449g availability, int i14, boolean z14, @NotNull EnumC51616xz selectabilityMessage) {
        Intrinsics.checkNotNullParameter(availability, "availability");
        Intrinsics.checkNotNullParameter(selectabilityMessage, "selectabilityMessage");
        this.availability = availability;
        this.minStay = i14;
        this.isSelectable = z14;
        this.selectabilityMessage = selectabilityMessage;
    }

    @NotNull
    /* renamed from: a, reason: from getter */
    public final EnumC85449g getAvailability() {
        return this.availability;
    }

    /* renamed from: b, reason: from getter */
    public final boolean getIsSelectable() {
        return this.isSelectable;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof AvailabilityDefaults)) {
            return false;
        }
        AvailabilityDefaults availabilityDefaults = (AvailabilityDefaults) other;
        return this.availability == availabilityDefaults.availability && this.minStay == availabilityDefaults.minStay && this.isSelectable == availabilityDefaults.isSelectable && this.selectabilityMessage == availabilityDefaults.selectabilityMessage;
    }

    public int hashCode() {
        return (((((this.availability.hashCode() * 31) + Integer.hashCode(this.minStay)) * 31) + Boolean.hashCode(this.isSelectable)) * 31) + this.selectabilityMessage.hashCode();
    }

    @NotNull
    public String toString() {
        return "AvailabilityDefaults(availability=" + this.availability + ", minStay=" + this.minStay + ", isSelectable=" + this.isSelectable + ", selectabilityMessage=" + this.selectabilityMessage + ")";
    }
}
