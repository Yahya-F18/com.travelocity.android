package md0;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import ma.AbstractC46506w0;
import org.jetbrains.annotations.NotNull;

/* compiled from: PrimaryCarCriteriaInput.kt */
@Metadata(m122959d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u000e\b\u0086\b\u0018\u00002\u00020\u0001B1\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0010\b\u0002\u0010\u0006\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0002\u0012\u0006\u0010\b\u001a\u00020\u0005¢\u0006\u0004\b\t\u0010\nJ@\u0010\u000b\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\u0010\b\u0002\u0010\u0006\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u00022\b\b\u0002\u0010\b\u001a\u00020\u0005HÆ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u000e\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0011\u001a\u00020\u0010HÖ\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u001a\u0010\u0015\u001a\u00020\u00142\b\u0010\u0013\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0015\u0010\u0016R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u000b\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019R\u001f\u0010\u0006\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u00048\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001c\u0010\u001dR\u0017\u0010\u0007\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0017\u001a\u0004\b\u001e\u0010\u0019R\u0017\u0010\b\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u001f\u001a\u0004\b \u0010!¨\u0006\""}, m122960d2 = {"Lmd0/wv2;", "", "Lmd0/oc0;", "dropOffDateTime", "Lma/w0;", "Lmd0/vx;", "dropOffLocation", "pickUpDateTime", "pickUpLocation", "<init>", "(Lmd0/oc0;Lma/w0;Lmd0/oc0;Lmd0/vx;)V", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lmd0/oc0;Lma/w0;Lmd0/oc0;Lmd0/vx;)Lmd0/wv2;", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Lmd0/oc0;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()Lmd0/oc0;", "b", "Lma/w0;", "d", "()Lma/w0;", "e", "Lmd0/vx;", PhoneLaunchActivity.TAG, "()Lmd0/vx;", "bex-api-schema_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: md0.wv2, reason: from toString */
/* loaded from: classes17.dex */
public final /* data */ class PrimaryCarCriteriaInput {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final DateTimeInput dropOffDateTime;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    public final AbstractC46506w0<CarRentalLocationInput> dropOffLocation;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    @NotNull
    public final DateTimeInput pickUpDateTime;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    @NotNull
    public final CarRentalLocationInput pickUpLocation;

    public PrimaryCarCriteriaInput(@NotNull DateTimeInput dropOffDateTime, @NotNull AbstractC46506w0<CarRentalLocationInput> dropOffLocation, @NotNull DateTimeInput pickUpDateTime, @NotNull CarRentalLocationInput pickUpLocation) {
        Intrinsics.checkNotNullParameter(dropOffDateTime, "dropOffDateTime");
        Intrinsics.checkNotNullParameter(dropOffLocation, "dropOffLocation");
        Intrinsics.checkNotNullParameter(pickUpDateTime, "pickUpDateTime");
        Intrinsics.checkNotNullParameter(pickUpLocation, "pickUpLocation");
        this.dropOffDateTime = dropOffDateTime;
        this.dropOffLocation = dropOffLocation;
        this.pickUpDateTime = pickUpDateTime;
        this.pickUpLocation = pickUpLocation;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: b */
    public static /* synthetic */ PrimaryCarCriteriaInput m161938b(PrimaryCarCriteriaInput primaryCarCriteriaInput, DateTimeInput oc0Var, AbstractC46506w0 abstractC46506w0, DateTimeInput oc0Var2, CarRentalLocationInput c51189vx, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            oc0Var = primaryCarCriteriaInput.dropOffDateTime;
        }
        if ((i14 & 2) != 0) {
            abstractC46506w0 = primaryCarCriteriaInput.dropOffLocation;
        }
        if ((i14 & 4) != 0) {
            oc0Var2 = primaryCarCriteriaInput.pickUpDateTime;
        }
        if ((i14 & 8) != 0) {
            c51189vx = primaryCarCriteriaInput.pickUpLocation;
        }
        return primaryCarCriteriaInput.m161939a(oc0Var, abstractC46506w0, oc0Var2, c51189vx);
    }

    @NotNull
    /* renamed from: a */
    public final PrimaryCarCriteriaInput m161939a(@NotNull DateTimeInput dropOffDateTime, @NotNull AbstractC46506w0<CarRentalLocationInput> dropOffLocation, @NotNull DateTimeInput pickUpDateTime, @NotNull CarRentalLocationInput pickUpLocation) {
        Intrinsics.checkNotNullParameter(dropOffDateTime, "dropOffDateTime");
        Intrinsics.checkNotNullParameter(dropOffLocation, "dropOffLocation");
        Intrinsics.checkNotNullParameter(pickUpDateTime, "pickUpDateTime");
        Intrinsics.checkNotNullParameter(pickUpLocation, "pickUpLocation");
        return new PrimaryCarCriteriaInput(dropOffDateTime, dropOffLocation, pickUpDateTime, pickUpLocation);
    }

    @NotNull
    /* renamed from: c, reason: from getter */
    public final DateTimeInput getDropOffDateTime() {
        return this.dropOffDateTime;
    }

    @NotNull
    /* renamed from: d */
    public final AbstractC46506w0<CarRentalLocationInput> m161941d() {
        return this.dropOffLocation;
    }

    @NotNull
    /* renamed from: e, reason: from getter */
    public final DateTimeInput getPickUpDateTime() {
        return this.pickUpDateTime;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PrimaryCarCriteriaInput)) {
            return false;
        }
        PrimaryCarCriteriaInput primaryCarCriteriaInput = (PrimaryCarCriteriaInput) other;
        return Intrinsics.m123810e(this.dropOffDateTime, primaryCarCriteriaInput.dropOffDateTime) && Intrinsics.m123810e(this.dropOffLocation, primaryCarCriteriaInput.dropOffLocation) && Intrinsics.m123810e(this.pickUpDateTime, primaryCarCriteriaInput.pickUpDateTime) && Intrinsics.m123810e(this.pickUpLocation, primaryCarCriteriaInput.pickUpLocation);
    }

    @NotNull
    /* renamed from: f, reason: from getter */
    public final CarRentalLocationInput getPickUpLocation() {
        return this.pickUpLocation;
    }

    public int hashCode() {
        return (((((this.dropOffDateTime.hashCode() * 31) + this.dropOffLocation.hashCode()) * 31) + this.pickUpDateTime.hashCode()) * 31) + this.pickUpLocation.hashCode();
    }

    @NotNull
    public String toString() {
        return "PrimaryCarCriteriaInput(dropOffDateTime=" + this.dropOffDateTime + ", dropOffLocation=" + this.dropOffLocation + ", pickUpDateTime=" + this.pickUpDateTime + ", pickUpLocation=" + this.pickUpLocation + ")";
    }

    public /* synthetic */ PrimaryCarCriteriaInput(DateTimeInput oc0Var, AbstractC46506w0 abstractC46506w0, DateTimeInput oc0Var2, CarRentalLocationInput c51189vx, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this(oc0Var, (i14 & 2) != 0 ? AbstractC46506w0.a.f186573b : abstractC46506w0, oc0Var2, c51189vx);
    }
}
