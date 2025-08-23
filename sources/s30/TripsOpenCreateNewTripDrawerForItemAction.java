package s30;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import ma.InterfaceC46486m0;
import org.jetbrains.annotations.NotNull;

/* compiled from: TripsOpenCreateNewTripDrawerForItemAction.kt */
@Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0086\b\u0018\u00002\u00020\u0001:\u0001\u0013B\u0011\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\fHÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, m122960d2 = {"Ls30/mg;", "Lma/m0;", "Ls30/mg$a;", "createTripMetadata", "<init>", "(Ls30/mg$a;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "d", "Ls30/mg$a;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ls30/mg$a;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: s30.mg, reason: from toString */
/* loaded from: classes16.dex */
public final /* data */ class TripsOpenCreateNewTripDrawerForItemAction implements InterfaceC46486m0 {

    /* renamed from: d, reason: from kotlin metadata and from toString */
    public final CreateTripMetadata createTripMetadata;

    /* compiled from: TripsOpenCreateNewTripDrawerForItemAction.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Ls30/mg$a;", "", "", "__typename", "Ls30/v0;", "tripCreationMetadata", "<init>", "(Ljava/lang/String;Ls30/v0;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Ls30/v0;", "()Ls30/v0;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: s30.mg$a, reason: from toString */
    public static final /* data */ class CreateTripMetadata {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final TripCreationMetadata tripCreationMetadata;

        public CreateTripMetadata(@NotNull String __typename, @NotNull TripCreationMetadata tripCreationMetadata) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(tripCreationMetadata, "tripCreationMetadata");
            this.__typename = __typename;
            this.tripCreationMetadata = tripCreationMetadata;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final TripCreationMetadata getTripCreationMetadata() {
            return this.tripCreationMetadata;
        }

        @NotNull
        /* renamed from: b, reason: from getter */
        public final String get__typename() {
            return this.__typename;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof CreateTripMetadata)) {
                return false;
            }
            CreateTripMetadata createTripMetadata = (CreateTripMetadata) other;
            return Intrinsics.m123810e(this.__typename, createTripMetadata.__typename) && Intrinsics.m123810e(this.tripCreationMetadata, createTripMetadata.tripCreationMetadata);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.tripCreationMetadata.hashCode();
        }

        @NotNull
        public String toString() {
            return "CreateTripMetadata(__typename=" + this.__typename + ", tripCreationMetadata=" + this.tripCreationMetadata + ")";
        }
    }

    public TripsOpenCreateNewTripDrawerForItemAction(CreateTripMetadata createTripMetadata) {
        this.createTripMetadata = createTripMetadata;
    }

    /* renamed from: a, reason: from getter */
    public final CreateTripMetadata getCreateTripMetadata() {
        return this.createTripMetadata;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof TripsOpenCreateNewTripDrawerForItemAction) && Intrinsics.m123810e(this.createTripMetadata, ((TripsOpenCreateNewTripDrawerForItemAction) other).createTripMetadata);
    }

    public int hashCode() {
        CreateTripMetadata createTripMetadata = this.createTripMetadata;
        if (createTripMetadata == null) {
            return 0;
        }
        return createTripMetadata.hashCode();
    }

    @NotNull
    public String toString() {
        return "TripsOpenCreateNewTripDrawerForItemAction(createTripMetadata=" + this.createTripMetadata + ")";
    }
}
