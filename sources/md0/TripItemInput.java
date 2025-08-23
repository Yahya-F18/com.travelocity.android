package md0;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import ma.AbstractC46506w0;
import org.jetbrains.annotations.NotNull;

/* compiled from: TripItemInput.kt */
@Metadata(m122959d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\f\b\u0086\b\u0018\u00002\u00020\u0001Be\u0012\u0010\b\u0002\u0010\u0004\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u0002\u0012\u0016\b\u0002\u0010\u0006\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00050\u0002\u0012\u0010\b\u0002\u0010\b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u0002\u0012\u0006\u0010\t\u001a\u00020\u0003\u0012\u0006\u0010\n\u001a\u00020\u0003\u0012\u0010\b\u0002\u0010\u000b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u0002¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000e\u001a\u00020\u0003HÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0011\u001a\u00020\u0010HÖ\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u001a\u0010\u0015\u001a\u00020\u00142\b\u0010\u0013\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0015\u0010\u0016R\u001f\u0010\u0004\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u00028\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0017\u0010\u0019R%\u0010\u0006\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00050\u00028\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u0018\u001a\u0004\b\u001a\u0010\u0019R\u001f\u0010\b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u00028\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u0018\u001a\u0004\b\u001b\u0010\u0019R\u0017\u0010\t\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001c\u0010\u000fR\u0017\u0010\n\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b\u001e\u0010\u001d\u001a\u0004\b\u001e\u0010\u000fR\u001f\u0010\u000b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u00028\u0006¢\u0006\f\n\u0004\b\u001f\u0010\u0018\u001a\u0004\b\u001f\u0010\u0019¨\u0006 "}, m122960d2 = {"Lmd0/ir3;", "", "Lma/w0;", "", "filter", "", "segments", "Lmd0/cr3;", "tripEntity", "tripItemId", "tripViewId", "viewType", "<init>", "(Lma/w0;Lma/w0;Lma/w0;Ljava/lang/String;Ljava/lang/String;Lma/w0;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lma/w0;", "()Lma/w0;", "b", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "d", "Ljava/lang/String;", "e", PhoneLaunchActivity.TAG, "bex-api-schema_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: md0.ir3, reason: from toString */
/* loaded from: classes17.dex */
public final /* data */ class TripItemInput {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final AbstractC46506w0<String> filter;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    public final AbstractC46506w0<List<String>> segments;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    @NotNull
    public final AbstractC46506w0<cr3> tripEntity;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    @NotNull
    public final String tripItemId;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    @NotNull
    public final String tripViewId;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    @NotNull
    public final AbstractC46506w0<String> viewType;

    /* JADX WARN: Multi-variable type inference failed */
    public TripItemInput(@NotNull AbstractC46506w0<String> filter, @NotNull AbstractC46506w0<? extends List<String>> segments, @NotNull AbstractC46506w0<? extends cr3> tripEntity, @NotNull String tripItemId, @NotNull String tripViewId, @NotNull AbstractC46506w0<String> viewType) {
        Intrinsics.checkNotNullParameter(filter, "filter");
        Intrinsics.checkNotNullParameter(segments, "segments");
        Intrinsics.checkNotNullParameter(tripEntity, "tripEntity");
        Intrinsics.checkNotNullParameter(tripItemId, "tripItemId");
        Intrinsics.checkNotNullParameter(tripViewId, "tripViewId");
        Intrinsics.checkNotNullParameter(viewType, "viewType");
        this.filter = filter;
        this.segments = segments;
        this.tripEntity = tripEntity;
        this.tripItemId = tripItemId;
        this.tripViewId = tripViewId;
        this.viewType = viewType;
    }

    @NotNull
    /* renamed from: a */
    public final AbstractC46506w0<String> m151756a() {
        return this.filter;
    }

    @NotNull
    /* renamed from: b */
    public final AbstractC46506w0<List<String>> m151757b() {
        return this.segments;
    }

    @NotNull
    /* renamed from: c */
    public final AbstractC46506w0<cr3> m151758c() {
        return this.tripEntity;
    }

    @NotNull
    /* renamed from: d, reason: from getter */
    public final String getTripItemId() {
        return this.tripItemId;
    }

    @NotNull
    /* renamed from: e, reason: from getter */
    public final String getTripViewId() {
        return this.tripViewId;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof TripItemInput)) {
            return false;
        }
        TripItemInput tripItemInput = (TripItemInput) other;
        return Intrinsics.m123810e(this.filter, tripItemInput.filter) && Intrinsics.m123810e(this.segments, tripItemInput.segments) && Intrinsics.m123810e(this.tripEntity, tripItemInput.tripEntity) && Intrinsics.m123810e(this.tripItemId, tripItemInput.tripItemId) && Intrinsics.m123810e(this.tripViewId, tripItemInput.tripViewId) && Intrinsics.m123810e(this.viewType, tripItemInput.viewType);
    }

    @NotNull
    /* renamed from: f */
    public final AbstractC46506w0<String> m151761f() {
        return this.viewType;
    }

    public int hashCode() {
        return (((((((((this.filter.hashCode() * 31) + this.segments.hashCode()) * 31) + this.tripEntity.hashCode()) * 31) + this.tripItemId.hashCode()) * 31) + this.tripViewId.hashCode()) * 31) + this.viewType.hashCode();
    }

    @NotNull
    public String toString() {
        return "TripItemInput(filter=" + this.filter + ", segments=" + this.segments + ", tripEntity=" + this.tripEntity + ", tripItemId=" + this.tripItemId + ", tripViewId=" + this.tripViewId + ", viewType=" + this.viewType + ")";
    }

    public /* synthetic */ TripItemInput(AbstractC46506w0 abstractC46506w0, AbstractC46506w0 abstractC46506w02, AbstractC46506w0 abstractC46506w03, String str, String str2, AbstractC46506w0 abstractC46506w04, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this((i14 & 1) != 0 ? AbstractC46506w0.a.f186573b : abstractC46506w0, (i14 & 2) != 0 ? AbstractC46506w0.a.f186573b : abstractC46506w02, (i14 & 4) != 0 ? AbstractC46506w0.a.f186573b : abstractC46506w03, str, str2, (i14 & 32) != 0 ? AbstractC46506w0.a.f186573b : abstractC46506w04);
    }
}
