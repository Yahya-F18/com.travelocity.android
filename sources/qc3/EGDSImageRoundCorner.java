package qc3;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.C41062e;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: EGDSImageAttributes.kt */
@Metadata(m122959d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\t\b\u0087\b\u0018\u00002\u00020\u0001B!\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016R\u001d\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0017\u001a\u0004\b\u0013\u0010\u0018¨\u0006\u0019"}, m122960d2 = {"Lqc3/f;", "", "Lqc3/e;", "radiusType", "", "Lqc3/d;", "position", "<init>", "(Lqc3/e;Ljava/util/List;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lqc3/e;", "b", "()Lqc3/e;", "Ljava/util/List;", "()Ljava/util/List;", "core_travelocityRelease"}, m122961k = 1, m122962mv = {1, 9, 0}, m122964xi = 48)
/* renamed from: qc3.f, reason: from toString */
/* loaded from: classes7.dex */
public final /* data */ class EGDSImageRoundCorner {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final EnumC62203e radiusType;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    public final List<EnumC62202d> position;

    /* JADX WARN: Multi-variable type inference failed */
    public EGDSImageRoundCorner() {
        this(null, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0);
    }

    @NotNull
    /* renamed from: a */
    public final List<EnumC62202d> m193791a() {
        return this.position;
    }

    @NotNull
    /* renamed from: b, reason: from getter */
    public final EnumC62203e getRadiusType() {
        return this.radiusType;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof EGDSImageRoundCorner)) {
            return false;
        }
        EGDSImageRoundCorner eGDSImageRoundCorner = (EGDSImageRoundCorner) other;
        return this.radiusType == eGDSImageRoundCorner.radiusType && Intrinsics.m123810e(this.position, eGDSImageRoundCorner.position);
    }

    public int hashCode() {
        return (this.radiusType.hashCode() * 31) + this.position.hashCode();
    }

    @NotNull
    public String toString() {
        return "EGDSImageRoundCorner(radiusType=" + this.radiusType + ", position=" + this.position + ")";
    }

    /* JADX WARN: Multi-variable type inference failed */
    public EGDSImageRoundCorner(@NotNull EnumC62203e radiusType, @NotNull List<? extends EnumC62202d> position) {
        Intrinsics.checkNotNullParameter(radiusType, "radiusType");
        Intrinsics.checkNotNullParameter(position, "position");
        this.radiusType = radiusType;
        this.position = position;
    }

    public /* synthetic */ EGDSImageRoundCorner(EnumC62203e enumC62203e, List list, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this((i14 & 1) != 0 ? EnumC62203e.f247604e : enumC62203e, (i14 & 2) != 0 ? C41062e.m123518e(EnumC62202d.f247593d) : list);
    }
}
