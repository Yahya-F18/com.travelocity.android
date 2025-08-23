package md0;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import ma.AbstractC46506w0;
import org.jetbrains.annotations.NotNull;

/* compiled from: OptionalDateTimeRangeInput.kt */
@Metadata(m122959d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0086\b\u0018\u00002\u00020\u0001B+\u0012\u0010\b\u0002\u0010\u0004\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u0002\u0012\u0010\b\u0002\u0010\u0005\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u0002¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011R\u001f\u0010\u0004\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0012\u0010\u0014R\u001f\u0010\u0005\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u00028\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0013\u001a\u0004\b\u0015\u0010\u0014¨\u0006\u0016"}, m122960d2 = {"Lmd0/dj2;", "", "Lma/w0;", "Lmd0/oc0;", "end", "start", "<init>", "(Lma/w0;Lma/w0;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lma/w0;", "()Lma/w0;", "b", "bex-api-schema_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: md0.dj2, reason: from toString */
/* loaded from: classes17.dex */
public final /* data */ class OptionalDateTimeRangeInput {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final AbstractC46506w0<DateTimeInput> end;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    public final AbstractC46506w0<DateTimeInput> start;

    /* JADX WARN: Multi-variable type inference failed */
    public OptionalDateTimeRangeInput() {
        this(null, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0);
    }

    @NotNull
    /* renamed from: a */
    public final AbstractC46506w0<DateTimeInput> m148877a() {
        return this.end;
    }

    @NotNull
    /* renamed from: b */
    public final AbstractC46506w0<DateTimeInput> m148878b() {
        return this.start;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof OptionalDateTimeRangeInput)) {
            return false;
        }
        OptionalDateTimeRangeInput optionalDateTimeRangeInput = (OptionalDateTimeRangeInput) other;
        return Intrinsics.m123810e(this.end, optionalDateTimeRangeInput.end) && Intrinsics.m123810e(this.start, optionalDateTimeRangeInput.start);
    }

    public int hashCode() {
        return (this.end.hashCode() * 31) + this.start.hashCode();
    }

    @NotNull
    public String toString() {
        return "OptionalDateTimeRangeInput(end=" + this.end + ", start=" + this.start + ")";
    }

    public OptionalDateTimeRangeInput(@NotNull AbstractC46506w0<DateTimeInput> end, @NotNull AbstractC46506w0<DateTimeInput> start) {
        Intrinsics.checkNotNullParameter(end, "end");
        Intrinsics.checkNotNullParameter(start, "start");
        this.end = end;
        this.start = start;
    }

    public /* synthetic */ OptionalDateTimeRangeInput(AbstractC46506w0 abstractC46506w0, AbstractC46506w0 abstractC46506w02, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this((i14 & 1) != 0 ? AbstractC46506w0.a.f186573b : abstractC46506w0, (i14 & 2) != 0 ? AbstractC46506w0.a.f186573b : abstractC46506w02);
    }
}
