package md0;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import ma.AbstractC46506w0;
import org.jetbrains.annotations.NotNull;

/* compiled from: PropertyRoomInput.kt */
@Metadata(m122959d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010 \n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0010\b\u0086\b\u0018\u00002\u00020\u0001B/\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0010\b\u0002\u0010\b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u0006¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000e\u001a\u00020\u0003HÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u001a\u0010\u0011\u001a\u00020\u00072\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R\u001d\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0013\u0010\u0015R\u0017\u0010\u0005\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0016\u0010\u000fR\u001f\u0010\b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u00068\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u0018\u0010\u001a¨\u0006\u001b"}, m122960d2 = {"Lmd0/u23;", "", "", "", "childAges", "numberOfAdults", "Lma/w0;", "", "pets", "<init>", "(Ljava/util/List;ILma/w0;)V", "", "toString", "()Ljava/lang/String;", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/util/List;", "()Ljava/util/List;", "b", "I", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Lma/w0;", "()Lma/w0;", "bex-api-schema_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: md0.u23, reason: from toString */
/* loaded from: classes17.dex */
public final /* data */ class PropertyRoomInput {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final List<Integer> childAges;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    public final int numberOfAdults;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    @NotNull
    public final AbstractC46506w0<Boolean> pets;

    public PropertyRoomInput(@NotNull List<Integer> childAges, int i14, @NotNull AbstractC46506w0<Boolean> pets) {
        Intrinsics.checkNotNullParameter(childAges, "childAges");
        Intrinsics.checkNotNullParameter(pets, "pets");
        this.childAges = childAges;
        this.numberOfAdults = i14;
        this.pets = pets;
    }

    @NotNull
    /* renamed from: a */
    public final List<Integer> m158913a() {
        return this.childAges;
    }

    /* renamed from: b, reason: from getter */
    public final int getNumberOfAdults() {
        return this.numberOfAdults;
    }

    @NotNull
    /* renamed from: c */
    public final AbstractC46506w0<Boolean> m158915c() {
        return this.pets;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PropertyRoomInput)) {
            return false;
        }
        PropertyRoomInput propertyRoomInput = (PropertyRoomInput) other;
        return Intrinsics.m123810e(this.childAges, propertyRoomInput.childAges) && this.numberOfAdults == propertyRoomInput.numberOfAdults && Intrinsics.m123810e(this.pets, propertyRoomInput.pets);
    }

    public int hashCode() {
        return (((this.childAges.hashCode() * 31) + Integer.hashCode(this.numberOfAdults)) * 31) + this.pets.hashCode();
    }

    @NotNull
    public String toString() {
        return "PropertyRoomInput(childAges=" + this.childAges + ", numberOfAdults=" + this.numberOfAdults + ", pets=" + this.pets + ")";
    }

    public /* synthetic */ PropertyRoomInput(List list, int i14, AbstractC46506w0 abstractC46506w0, int i15, DefaultConstructorMarker defaultConstructorMarker) {
        this(list, i14, (i15 & 4) != 0 ? AbstractC46506w0.a.f186573b : abstractC46506w0);
    }
}
