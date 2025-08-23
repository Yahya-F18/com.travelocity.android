package p485oo;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import ma.InterfaceC46486m0;
import md0.hl3;
import org.jetbrains.annotations.NotNull;

/* compiled from: ExperimentalPadding.kt */
@Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\f\b\u0087\b\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0012\u001a\u00020\u00112\b\u0010\u0010\u001a\u0004\u0018\u00010\u000fHÖ\u0003¢\u0006\u0004\b\u0012\u0010\u0013R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017R\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0015\u001a\u0004\b\u0019\u0010\u0017R\u0017\u0010\u0005\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u0015\u001a\u0004\b\u001b\u0010\u0017R\u0017\u0010\u0006\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u0015\u001a\u0004\b\u0014\u0010\u0017¨\u0006\u001d"}, m122960d2 = {"Loo/s3;", "Lma/m0;", "Lmd0/hl3;", "bottom", "end", "start", "top", "<init>", "(Lmd0/hl3;Lmd0/hl3;Lmd0/hl3;Lmd0/hl3;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "d", "Lmd0/hl3;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Lmd0/hl3;", "e", "b", PhoneLaunchActivity.TAG, PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "g", "fast-track_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: oo.s3, reason: from toString */
/* loaded from: classes14.dex */
public final /* data */ class ExperimentalPadding implements InterfaceC46486m0 {

    /* renamed from: d, reason: from kotlin metadata and from toString */
    @NotNull
    public final hl3 bottom;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    @NotNull
    public final hl3 end;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    @NotNull
    public final hl3 start;

    /* renamed from: g, reason: from kotlin metadata and from toString */
    @NotNull
    public final hl3 top;

    public ExperimentalPadding(@NotNull hl3 bottom, @NotNull hl3 end, @NotNull hl3 start, @NotNull hl3 top) {
        Intrinsics.checkNotNullParameter(bottom, "bottom");
        Intrinsics.checkNotNullParameter(end, "end");
        Intrinsics.checkNotNullParameter(start, "start");
        Intrinsics.checkNotNullParameter(top, "top");
        this.bottom = bottom;
        this.end = end;
        this.start = start;
        this.top = top;
    }

    @NotNull
    /* renamed from: a, reason: from getter */
    public final hl3 getBottom() {
        return this.bottom;
    }

    @NotNull
    /* renamed from: b, reason: from getter */
    public final hl3 getEnd() {
        return this.end;
    }

    @NotNull
    /* renamed from: c, reason: from getter */
    public final hl3 getStart() {
        return this.start;
    }

    @NotNull
    /* renamed from: d, reason: from getter */
    public final hl3 getTop() {
        return this.top;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ExperimentalPadding)) {
            return false;
        }
        ExperimentalPadding experimentalPadding = (ExperimentalPadding) other;
        return this.bottom == experimentalPadding.bottom && this.end == experimentalPadding.end && this.start == experimentalPadding.start && this.top == experimentalPadding.top;
    }

    public int hashCode() {
        return (((((this.bottom.hashCode() * 31) + this.end.hashCode()) * 31) + this.start.hashCode()) * 31) + this.top.hashCode();
    }

    @NotNull
    public String toString() {
        return "ExperimentalPadding(bottom=" + this.bottom + ", end=" + this.end + ", start=" + this.start + ", top=" + this.top + ")";
    }
}
