package md0;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import ma.AbstractC46506w0;
import org.jetbrains.annotations.NotNull;

/* compiled from: TripOverviewInput.kt */
@Metadata(m122959d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\n\b\u0086\b\u0018\u00002\u00020\u0001BK\u0012\u0010\b\u0002\u0010\u0004\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u0002\u0012\u0010\b\u0002\u0010\u0005\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u0002\u0012\u0016\b\u0002\u0010\u0007\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00060\u0002\u0012\u0006\u0010\b\u001a\u00020\u0003¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u000b\u001a\u00020\u0003HÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u000e\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u001a\u0010\u0012\u001a\u00020\u00112\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0012\u0010\u0013R\u001f\u0010\u0004\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u00028\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0014\u0010\u0016R\u001f\u0010\u0005\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u00028\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0015\u001a\u0004\b\u0017\u0010\u0016R%\u0010\u0007\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00060\u00028\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0015\u001a\u0004\b\u0018\u0010\u0016R\u0017\u0010\b\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u0019\u0010\f¨\u0006\u001b"}, m122960d2 = {"Lmd0/pr3;", "", "Lma/w0;", "", "filter", "inviteId", "", "segments", "tripViewId", "<init>", "(Lma/w0;Lma/w0;Lma/w0;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lma/w0;", "()Lma/w0;", "b", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "d", "Ljava/lang/String;", "bex-api-schema_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: md0.pr3, reason: from toString */
/* loaded from: classes17.dex */
public final /* data */ class TripOverviewInput {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final AbstractC46506w0<String> filter;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    public final AbstractC46506w0<String> inviteId;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    @NotNull
    public final AbstractC46506w0<List<String>> segments;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    @NotNull
    public final String tripViewId;

    /* JADX WARN: Multi-variable type inference failed */
    public TripOverviewInput(@NotNull AbstractC46506w0<String> filter, @NotNull AbstractC46506w0<String> inviteId, @NotNull AbstractC46506w0<? extends List<String>> segments, @NotNull String tripViewId) {
        Intrinsics.checkNotNullParameter(filter, "filter");
        Intrinsics.checkNotNullParameter(inviteId, "inviteId");
        Intrinsics.checkNotNullParameter(segments, "segments");
        Intrinsics.checkNotNullParameter(tripViewId, "tripViewId");
        this.filter = filter;
        this.inviteId = inviteId;
        this.segments = segments;
        this.tripViewId = tripViewId;
    }

    @NotNull
    /* renamed from: a */
    public final AbstractC46506w0<String> m155777a() {
        return this.filter;
    }

    @NotNull
    /* renamed from: b */
    public final AbstractC46506w0<String> m155778b() {
        return this.inviteId;
    }

    @NotNull
    /* renamed from: c */
    public final AbstractC46506w0<List<String>> m155779c() {
        return this.segments;
    }

    @NotNull
    /* renamed from: d, reason: from getter */
    public final String getTripViewId() {
        return this.tripViewId;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof TripOverviewInput)) {
            return false;
        }
        TripOverviewInput tripOverviewInput = (TripOverviewInput) other;
        return Intrinsics.m123810e(this.filter, tripOverviewInput.filter) && Intrinsics.m123810e(this.inviteId, tripOverviewInput.inviteId) && Intrinsics.m123810e(this.segments, tripOverviewInput.segments) && Intrinsics.m123810e(this.tripViewId, tripOverviewInput.tripViewId);
    }

    public int hashCode() {
        return (((((this.filter.hashCode() * 31) + this.inviteId.hashCode()) * 31) + this.segments.hashCode()) * 31) + this.tripViewId.hashCode();
    }

    @NotNull
    public String toString() {
        return "TripOverviewInput(filter=" + this.filter + ", inviteId=" + this.inviteId + ", segments=" + this.segments + ", tripViewId=" + this.tripViewId + ")";
    }

    public /* synthetic */ TripOverviewInput(AbstractC46506w0 abstractC46506w0, AbstractC46506w0 abstractC46506w02, AbstractC46506w0 abstractC46506w03, String str, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this((i14 & 1) != 0 ? AbstractC46506w0.a.f186573b : abstractC46506w0, (i14 & 2) != 0 ? AbstractC46506w0.a.f186573b : abstractC46506w02, (i14 & 4) != 0 ? AbstractC46506w0.a.f186573b : abstractC46506w03, str);
    }
}
