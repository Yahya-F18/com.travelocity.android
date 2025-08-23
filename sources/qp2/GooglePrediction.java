package qp2;

import com.eg.sharedui.NoTestCoverageGenerated;
import com.expedia.destination.navigation.ScreenKt;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: GooglePrediction.kt */
@NoTestCoverageGenerated
@Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\f\b\u0087\b\u0018\u00002\u00020\u0001B5\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0002\u0012\u0006\u0010\u0007\u001a\u00020\u0002\u0012\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\f\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000e\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u001a\u0010\u0012\u001a\u00020\u00112\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0012\u0010\u0013R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0014\u0010\rR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0016\u0010\u000fR\u0017\u0010\u0006\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0015\u001a\u0004\b\u0018\u0010\rR\u0017\u0010\u0007\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u0015\u001a\u0004\b\u0019\u0010\rR\u001d\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00020\b8\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001a\u0010\u001c¨\u0006\u001d"}, m122960d2 = {"Lqp2/f;", "", "", "description", "", "distanceMeters", "id", ScreenKt.TRAVEL_GUIDE_ARGUMENT_NAME, "", "types", "<init>", "(Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;Ljava/util/List;)V", "toString", "()Ljava/lang/String;", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "I", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "d", "e", "Ljava/util/List;", "()Ljava/util/List;", "search-tools_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: qp2.f, reason: from toString */
/* loaded from: classes2.dex */
public final /* data */ class GooglePrediction {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final String description;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    public final int distanceMeters;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    @NotNull
    public final String id;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    @NotNull
    public final String placeId;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    @NotNull
    public final List<String> types;

    public GooglePrediction(@NotNull String description, int i14, @NotNull String id4, @NotNull String placeId, @NotNull List<String> types) {
        Intrinsics.checkNotNullParameter(description, "description");
        Intrinsics.checkNotNullParameter(id4, "id");
        Intrinsics.checkNotNullParameter(placeId, "placeId");
        Intrinsics.checkNotNullParameter(types, "types");
        this.description = description;
        this.distanceMeters = i14;
        this.id = id4;
        this.placeId = placeId;
        this.types = types;
    }

    @NotNull
    /* renamed from: a, reason: from getter */
    public final String getDescription() {
        return this.description;
    }

    /* renamed from: b, reason: from getter */
    public final int getDistanceMeters() {
        return this.distanceMeters;
    }

    @NotNull
    /* renamed from: c, reason: from getter */
    public final String getId() {
        return this.id;
    }

    @NotNull
    /* renamed from: d, reason: from getter */
    public final String getPlaceId() {
        return this.placeId;
    }

    @NotNull
    /* renamed from: e */
    public final List<String> m195815e() {
        return this.types;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof GooglePrediction)) {
            return false;
        }
        GooglePrediction googlePrediction = (GooglePrediction) other;
        return Intrinsics.m123810e(this.description, googlePrediction.description) && this.distanceMeters == googlePrediction.distanceMeters && Intrinsics.m123810e(this.id, googlePrediction.id) && Intrinsics.m123810e(this.placeId, googlePrediction.placeId) && Intrinsics.m123810e(this.types, googlePrediction.types);
    }

    public int hashCode() {
        return (((((((this.description.hashCode() * 31) + Integer.hashCode(this.distanceMeters)) * 31) + this.id.hashCode()) * 31) + this.placeId.hashCode()) * 31) + this.types.hashCode();
    }

    @NotNull
    public String toString() {
        return "GooglePrediction(description=" + this.description + ", distanceMeters=" + this.distanceMeters + ", id=" + this.id + ", placeId=" + this.placeId + ", types=" + this.types + ")";
    }
}
