package md0;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import ma.AbstractC46506w0;
import org.jetbrains.annotations.NotNull;

/* compiled from: GroundTransfersLocationInput.kt */
@Metadata(m122959d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u000b\b\u0086\b\u0018\u00002\u00020\u0001BE\u0012\u0010\b\u0002\u0010\u0004\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u0002\u0012\u0010\b\u0002\u0010\u0006\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u0002\u0012\u0010\b\u0002\u0010\u0007\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u0002\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\f\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000f\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u001a\u0010\u0013\u001a\u00020\u00122\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0013\u0010\u0014R\u001f\u0010\u0004\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u00028\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0015\u0010\u0017R\u001f\u0010\u0006\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u00028\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0016\u001a\u0004\b\u0018\u0010\u0017R\u001f\u0010\u0007\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u00028\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u0016\u001a\u0004\b\u0019\u0010\u0017R\u0017\u0010\t\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001a\u0010\u001c¨\u0006\u001d"}, m122960d2 = {"Lmd0/if1;", "", "Lma/w0;", "Lmd0/m50;", "coordinates", "", "id", "name", "Lmd0/we1;", "type", "<init>", "(Lma/w0;Lma/w0;Lma/w0;Lmd0/we1;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lma/w0;", "()Lma/w0;", "b", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "d", "Lmd0/we1;", "()Lmd0/we1;", "bex-api-schema_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: md0.if1, reason: from toString */
/* loaded from: classes17.dex */
public final /* data */ class GroundTransfersLocationInput {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final AbstractC46506w0<CoordinatesInput> coordinates;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    public final AbstractC46506w0<String> id;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    @NotNull
    public final AbstractC46506w0<String> name;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    @NotNull
    public final we1 type;

    public GroundTransfersLocationInput(@NotNull AbstractC46506w0<CoordinatesInput> coordinates, @NotNull AbstractC46506w0<String> id4, @NotNull AbstractC46506w0<String> name, @NotNull we1 type) {
        Intrinsics.checkNotNullParameter(coordinates, "coordinates");
        Intrinsics.checkNotNullParameter(id4, "id");
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(type, "type");
        this.coordinates = coordinates;
        this.id = id4;
        this.name = name;
        this.type = type;
    }

    @NotNull
    /* renamed from: a */
    public final AbstractC46506w0<CoordinatesInput> m151589a() {
        return this.coordinates;
    }

    @NotNull
    /* renamed from: b */
    public final AbstractC46506w0<String> m151590b() {
        return this.id;
    }

    @NotNull
    /* renamed from: c */
    public final AbstractC46506w0<String> m151591c() {
        return this.name;
    }

    @NotNull
    /* renamed from: d, reason: from getter */
    public final we1 getType() {
        return this.type;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof GroundTransfersLocationInput)) {
            return false;
        }
        GroundTransfersLocationInput groundTransfersLocationInput = (GroundTransfersLocationInput) other;
        return Intrinsics.m123810e(this.coordinates, groundTransfersLocationInput.coordinates) && Intrinsics.m123810e(this.id, groundTransfersLocationInput.id) && Intrinsics.m123810e(this.name, groundTransfersLocationInput.name) && this.type == groundTransfersLocationInput.type;
    }

    public int hashCode() {
        return (((((this.coordinates.hashCode() * 31) + this.id.hashCode()) * 31) + this.name.hashCode()) * 31) + this.type.hashCode();
    }

    @NotNull
    public String toString() {
        return "GroundTransfersLocationInput(coordinates=" + this.coordinates + ", id=" + this.id + ", name=" + this.name + ", type=" + this.type + ")";
    }
}
