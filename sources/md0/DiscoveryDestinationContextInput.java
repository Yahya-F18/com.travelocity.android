package md0;

import com.expedia.destination.navigation.ScreenKt;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import ma.AbstractC46506w0;
import org.jetbrains.annotations.NotNull;

/* compiled from: DiscoveryDestinationContextInput.kt */
@Metadata(m122959d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001BC\u0012\u0016\b\u0002\u0010\u0005\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u00030\u0002\u0012\u0010\b\u0002\u0010\u0006\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00040\u0002\u0012\u0010\b\u0002\u0010\b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u0002¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000f\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u001a\u0010\u0013\u001a\u00020\u00122\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0013\u0010\u0014R%\u0010\u0005\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u00030\u00028\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0015\u0010\u0017R\u001f\u0010\u0006\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00040\u00028\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0016\u001a\u0004\b\u0018\u0010\u0017R\u001f\u0010\b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u00028\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u0016\u001a\u0004\b\u0019\u0010\u0017¨\u0006\u001a"}, m122960d2 = {"Lmd0/rh0;", "", "Lma/w0;", "", "Lmd0/m50;", "mapBounds", "placeCoordinates", "Lmd0/ni0;", ScreenKt.TRAVEL_GUIDE_ARGUMENT_NAME, "<init>", "(Lma/w0;Lma/w0;Lma/w0;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lma/w0;", "()Lma/w0;", "b", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "bex-api-schema_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: md0.rh0, reason: from toString */
/* loaded from: classes17.dex */
public final /* data */ class DiscoveryDestinationContextInput {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final AbstractC46506w0<List<CoordinatesInput>> mapBounds;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    public final AbstractC46506w0<CoordinatesInput> placeCoordinates;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    @NotNull
    public final AbstractC46506w0<DiscoveryPlaceIdInput> placeId;

    public DiscoveryDestinationContextInput() {
        this(null, null, null, 7, null);
    }

    @NotNull
    /* renamed from: a */
    public final AbstractC46506w0<List<CoordinatesInput>> m156777a() {
        return this.mapBounds;
    }

    @NotNull
    /* renamed from: b */
    public final AbstractC46506w0<CoordinatesInput> m156778b() {
        return this.placeCoordinates;
    }

    @NotNull
    /* renamed from: c */
    public final AbstractC46506w0<DiscoveryPlaceIdInput> m156779c() {
        return this.placeId;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof DiscoveryDestinationContextInput)) {
            return false;
        }
        DiscoveryDestinationContextInput discoveryDestinationContextInput = (DiscoveryDestinationContextInput) other;
        return Intrinsics.m123810e(this.mapBounds, discoveryDestinationContextInput.mapBounds) && Intrinsics.m123810e(this.placeCoordinates, discoveryDestinationContextInput.placeCoordinates) && Intrinsics.m123810e(this.placeId, discoveryDestinationContextInput.placeId);
    }

    public int hashCode() {
        return (((this.mapBounds.hashCode() * 31) + this.placeCoordinates.hashCode()) * 31) + this.placeId.hashCode();
    }

    @NotNull
    public String toString() {
        return "DiscoveryDestinationContextInput(mapBounds=" + this.mapBounds + ", placeCoordinates=" + this.placeCoordinates + ", placeId=" + this.placeId + ")";
    }

    /* JADX WARN: Multi-variable type inference failed */
    public DiscoveryDestinationContextInput(@NotNull AbstractC46506w0<? extends List<CoordinatesInput>> mapBounds, @NotNull AbstractC46506w0<CoordinatesInput> placeCoordinates, @NotNull AbstractC46506w0<DiscoveryPlaceIdInput> placeId) {
        Intrinsics.checkNotNullParameter(mapBounds, "mapBounds");
        Intrinsics.checkNotNullParameter(placeCoordinates, "placeCoordinates");
        Intrinsics.checkNotNullParameter(placeId, "placeId");
        this.mapBounds = mapBounds;
        this.placeCoordinates = placeCoordinates;
        this.placeId = placeId;
    }

    public /* synthetic */ DiscoveryDestinationContextInput(AbstractC46506w0 abstractC46506w0, AbstractC46506w0 abstractC46506w02, AbstractC46506w0 abstractC46506w03, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this((i14 & 1) != 0 ? AbstractC46506w0.a.f186573b : abstractC46506w0, (i14 & 2) != 0 ? AbstractC46506w0.a.f186573b : abstractC46506w02, (i14 & 4) != 0 ? AbstractC46506w0.a.f186573b : abstractC46506w03);
    }
}
