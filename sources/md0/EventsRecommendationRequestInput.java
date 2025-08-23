package md0;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import ma.AbstractC46506w0;
import org.jetbrains.annotations.NotNull;

/* compiled from: EventsRecommendationRequestInput.kt */
@Metadata(m122959d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\f\b\u0086\b\u0018\u00002\u00020\u0001B;\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0010\b\u0002\u0010\u0007\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u0006\u0012\u0010\b\u0002\u0010\b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00040\u0006¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u000b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u000e\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u001a\u0010\u0012\u001a\u00020\u00112\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0012\u0010\u0013R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0014\u0010\fR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0016\u0010\u0018R\u001f\u0010\u0007\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u0019\u0010\u001bR\u001f\u0010\b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00040\u00068\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u001a\u001a\u0004\b\u001c\u0010\u001b¨\u0006\u001d"}, m122960d2 = {"Lmd0/lt0;", "", "", "primaryId", "Lmd0/kt0;", "primaryIdType", "Lma/w0;", "secondaryId", "secondaryIdType", "<init>", "(Ljava/lang/String;Lmd0/kt0;Lma/w0;Lma/w0;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lmd0/kt0;", "()Lmd0/kt0;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Lma/w0;", "()Lma/w0;", "d", "bex-api-schema_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: md0.lt0, reason: from toString */
/* loaded from: classes17.dex */
public final /* data */ class EventsRecommendationRequestInput {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final String primaryId;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    public final kt0 primaryIdType;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    @NotNull
    public final AbstractC46506w0<String> secondaryId;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    @NotNull
    public final AbstractC46506w0<kt0> secondaryIdType;

    /* JADX WARN: Multi-variable type inference failed */
    public EventsRecommendationRequestInput(@NotNull String primaryId, @NotNull kt0 primaryIdType, @NotNull AbstractC46506w0<String> secondaryId, @NotNull AbstractC46506w0<? extends kt0> secondaryIdType) {
        Intrinsics.checkNotNullParameter(primaryId, "primaryId");
        Intrinsics.checkNotNullParameter(primaryIdType, "primaryIdType");
        Intrinsics.checkNotNullParameter(secondaryId, "secondaryId");
        Intrinsics.checkNotNullParameter(secondaryIdType, "secondaryIdType");
        this.primaryId = primaryId;
        this.primaryIdType = primaryIdType;
        this.secondaryId = secondaryId;
        this.secondaryIdType = secondaryIdType;
    }

    @NotNull
    /* renamed from: a, reason: from getter */
    public final String getPrimaryId() {
        return this.primaryId;
    }

    @NotNull
    /* renamed from: b, reason: from getter */
    public final kt0 getPrimaryIdType() {
        return this.primaryIdType;
    }

    @NotNull
    /* renamed from: c */
    public final AbstractC46506w0<String> m153449c() {
        return this.secondaryId;
    }

    @NotNull
    /* renamed from: d */
    public final AbstractC46506w0<kt0> m153450d() {
        return this.secondaryIdType;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof EventsRecommendationRequestInput)) {
            return false;
        }
        EventsRecommendationRequestInput eventsRecommendationRequestInput = (EventsRecommendationRequestInput) other;
        return Intrinsics.m123810e(this.primaryId, eventsRecommendationRequestInput.primaryId) && this.primaryIdType == eventsRecommendationRequestInput.primaryIdType && Intrinsics.m123810e(this.secondaryId, eventsRecommendationRequestInput.secondaryId) && Intrinsics.m123810e(this.secondaryIdType, eventsRecommendationRequestInput.secondaryIdType);
    }

    public int hashCode() {
        return (((((this.primaryId.hashCode() * 31) + this.primaryIdType.hashCode()) * 31) + this.secondaryId.hashCode()) * 31) + this.secondaryIdType.hashCode();
    }

    @NotNull
    public String toString() {
        return "EventsRecommendationRequestInput(primaryId=" + this.primaryId + ", primaryIdType=" + this.primaryIdType + ", secondaryId=" + this.secondaryId + ", secondaryIdType=" + this.secondaryIdType + ")";
    }
}
