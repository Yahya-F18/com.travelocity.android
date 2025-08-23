package p183dn;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import ma.InterfaceC46486m0;
import md0.uh1;
import org.jetbrains.annotations.NotNull;

/* compiled from: DestinationRecommendationIcon.kt */
@Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\r\b\u0086\b\u0018\u00002\u00020\u0001B)\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0012\u001a\u00020\u00112\b\u0010\u0010\u001a\u0004\u0018\u00010\u000fHÖ\u0003¢\u0006\u0004\b\u0012\u0010\u0013R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u000bR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0015\u001a\u0004\b\u0014\u0010\u000bR\u0017\u0010\u0005\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0015\u001a\u0004\b\u0019\u0010\u000bR\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001c\u0010\u001d¨\u0006\u001e"}, m122960d2 = {"Ldn/p3;", "Lma/m0;", "", "id", "token", "description", "Lmd0/uh1;", "size", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lmd0/uh1;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "d", "Ljava/lang/String;", "b", "e", PhoneLaunchActivity.TAG, PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "g", "Lmd0/uh1;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()Lmd0/uh1;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: dn.p3, reason: from toString */
/* loaded from: classes14.dex */
public final /* data */ class DestinationRecommendationIcon implements InterfaceC46486m0 {

    /* renamed from: d, reason: from kotlin metadata and from toString */
    @NotNull
    public final String id;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    @NotNull
    public final String token;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    @NotNull
    public final String description;

    /* renamed from: g, reason: from kotlin metadata and from toString */
    public final uh1 size;

    public DestinationRecommendationIcon(@NotNull String id4, @NotNull String token, @NotNull String description, uh1 uh1Var) {
        Intrinsics.checkNotNullParameter(id4, "id");
        Intrinsics.checkNotNullParameter(token, "token");
        Intrinsics.checkNotNullParameter(description, "description");
        this.id = id4;
        this.token = token;
        this.description = description;
        this.size = uh1Var;
    }

    @NotNull
    /* renamed from: a, reason: from getter */
    public final String getDescription() {
        return this.description;
    }

    @NotNull
    /* renamed from: b, reason: from getter */
    public final String getId() {
        return this.id;
    }

    /* renamed from: c, reason: from getter */
    public final uh1 getSize() {
        return this.size;
    }

    @NotNull
    /* renamed from: d, reason: from getter */
    public final String getToken() {
        return this.token;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof DestinationRecommendationIcon)) {
            return false;
        }
        DestinationRecommendationIcon destinationRecommendationIcon = (DestinationRecommendationIcon) other;
        return Intrinsics.m123810e(this.id, destinationRecommendationIcon.id) && Intrinsics.m123810e(this.token, destinationRecommendationIcon.token) && Intrinsics.m123810e(this.description, destinationRecommendationIcon.description) && this.size == destinationRecommendationIcon.size;
    }

    public int hashCode() {
        int iHashCode = ((((this.id.hashCode() * 31) + this.token.hashCode()) * 31) + this.description.hashCode()) * 31;
        uh1 uh1Var = this.size;
        return iHashCode + (uh1Var == null ? 0 : uh1Var.hashCode());
    }

    @NotNull
    public String toString() {
        return "DestinationRecommendationIcon(id=" + this.id + ", token=" + this.token + ", description=" + this.description + ", size=" + this.size + ")";
    }
}
