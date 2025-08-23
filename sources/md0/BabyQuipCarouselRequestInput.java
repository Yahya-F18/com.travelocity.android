package md0;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import ma.AbstractC46506w0;
import org.jetbrains.annotations.NotNull;

/* compiled from: BabyQuipCarouselRequestInput.kt */
@Metadata(m122959d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u000b\b\u0086\b\u0018\u00002\u00020\u0001B)\u0012\u0010\b\u0002\u0010\u0004\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0003HÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R\u001f\u0010\u0004\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u00028\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0013\u0010\u0015R\u0017\u0010\u0005\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0016\u0010\u000bR\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u0018\u0010\u001a¨\u0006\u001b"}, m122960d2 = {"Lmd0/wm;", "", "Lma/w0;", "", "encodedTripItemId", "tripId", "Lmd0/z04;", "tripsScreen", "<init>", "(Lma/w0;Ljava/lang/String;Lmd0/z04;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lma/w0;", "()Lma/w0;", "b", "Ljava/lang/String;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Lmd0/z04;", "()Lmd0/z04;", "bex-api-schema_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: md0.wm, reason: from toString */
/* loaded from: classes17.dex */
public final /* data */ class BabyQuipCarouselRequestInput {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final AbstractC46506w0<String> encodedTripItemId;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    public final String tripId;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    @NotNull
    public final z04 tripsScreen;

    public BabyQuipCarouselRequestInput(@NotNull AbstractC46506w0<String> encodedTripItemId, @NotNull String tripId, @NotNull z04 tripsScreen) {
        Intrinsics.checkNotNullParameter(encodedTripItemId, "encodedTripItemId");
        Intrinsics.checkNotNullParameter(tripId, "tripId");
        Intrinsics.checkNotNullParameter(tripsScreen, "tripsScreen");
        this.encodedTripItemId = encodedTripItemId;
        this.tripId = tripId;
        this.tripsScreen = tripsScreen;
    }

    @NotNull
    /* renamed from: a */
    public final AbstractC46506w0<String> m161801a() {
        return this.encodedTripItemId;
    }

    @NotNull
    /* renamed from: b, reason: from getter */
    public final String getTripId() {
        return this.tripId;
    }

    @NotNull
    /* renamed from: c, reason: from getter */
    public final z04 getTripsScreen() {
        return this.tripsScreen;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof BabyQuipCarouselRequestInput)) {
            return false;
        }
        BabyQuipCarouselRequestInput babyQuipCarouselRequestInput = (BabyQuipCarouselRequestInput) other;
        return Intrinsics.m123810e(this.encodedTripItemId, babyQuipCarouselRequestInput.encodedTripItemId) && Intrinsics.m123810e(this.tripId, babyQuipCarouselRequestInput.tripId) && this.tripsScreen == babyQuipCarouselRequestInput.tripsScreen;
    }

    public int hashCode() {
        return (((this.encodedTripItemId.hashCode() * 31) + this.tripId.hashCode()) * 31) + this.tripsScreen.hashCode();
    }

    @NotNull
    public String toString() {
        return "BabyQuipCarouselRequestInput(encodedTripItemId=" + this.encodedTripItemId + ", tripId=" + this.tripId + ", tripsScreen=" + this.tripsScreen + ")";
    }
}
