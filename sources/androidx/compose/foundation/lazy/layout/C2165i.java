package androidx.compose.foundation.lazy.layout;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import p500p0.C59138b;

/* compiled from: LazyLayoutBeyondBoundsInfo.kt */
@Metadata(m122959d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0000\u0018\u00002\u00020\u0001:\u0001\bB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u001d\u0010\b\u001a\u00020\u00072\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u0004¢\u0006\u0004\b\b\u0010\tJ\u0015\u0010\f\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\u0007¢\u0006\u0004\b\f\u0010\rJ\r\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b\u000f\u0010\u0010R\u001a\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00070\u00118\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u0010\u0012R\u0011\u0010\u0005\u001a\u00020\u00048F¢\u0006\u0006\u001a\u0004\b\u0014\u0010\u0015R\u0011\u0010\u0006\u001a\u00020\u00048F¢\u0006\u0006\u001a\u0004\b\u0016\u0010\u0015¨\u0006\u0017"}, m122960d2 = {"Landroidx/compose/foundation/lazy/layout/i;", "", "<init>", "()V", "", "start", "end", "Landroidx/compose/foundation/lazy/layout/i$a;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(II)Landroidx/compose/foundation/lazy/layout/i$a;", "interval", "", "e", "(Landroidx/compose/foundation/lazy/layout/i$a;)V", "", "d", "()Z", "Lp0/b;", "Lp0/b;", "beyondBoundsItems", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()I", "b", "foundation_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: androidx.compose.foundation.lazy.layout.i */
/* loaded from: classes.dex */
public final class C2165i {

    /* renamed from: b */
    public static final int f10827b = C59138b.f235149g;

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final C59138b<Interval> beyondBoundsItems = new C59138b<>(new Interval[16], 0);

    /* compiled from: LazyLayoutBeyondBoundsInfo.kt */
    @Metadata(m122959d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0080\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\b\u001a\u00020\u0007HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\u000bR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0011\u001a\u0004\b\u0010\u0010\u000b¨\u0006\u0013"}, m122960d2 = {"Landroidx/compose/foundation/lazy/layout/i$a;", "", "", "start", "end", "<init>", "(II)V", "", "toString", "()Ljava/lang/String;", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "I", "b", "foundation_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: androidx.compose.foundation.lazy.layout.i$a, reason: from toString */
    public static final /* data */ class Interval {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        public final int start;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final int end;

        public Interval(int i14, int i15) {
            this.start = i14;
            this.end = i15;
            if (i14 < 0) {
                throw new IllegalArgumentException("negative start index");
            }
            if (i15 < i14) {
                throw new IllegalArgumentException("end index greater than start");
            }
        }

        /* renamed from: a, reason: from getter */
        public final int getEnd() {
            return this.end;
        }

        /* renamed from: b, reason: from getter */
        public final int getStart() {
            return this.start;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Interval)) {
                return false;
            }
            Interval interval = (Interval) other;
            return this.start == interval.start && this.end == interval.end;
        }

        public int hashCode() {
            return (Integer.hashCode(this.start) * 31) + Integer.hashCode(this.end);
        }

        @NotNull
        public String toString() {
            return "Interval(start=" + this.start + ", end=" + this.end + ')';
        }
    }

    @NotNull
    /* renamed from: a */
    public final Interval m8072a(int start, int end) {
        Interval interval = new Interval(start, end);
        this.beyondBoundsItems.m185067c(interval);
        return interval;
    }

    /* renamed from: b */
    public final int m8073b() {
        int end = this.beyondBoundsItems.m185077o().getEnd();
        C59138b<Interval> c59138b = this.beyondBoundsItems;
        int size = c59138b.getSize();
        if (size > 0) {
            Interval[] intervalArrM185078p = c59138b.m185078p();
            int i14 = 0;
            do {
                Interval interval = intervalArrM185078p[i14];
                if (interval.getEnd() > end) {
                    end = interval.getEnd();
                }
                i14++;
            } while (i14 < size);
        }
        return end;
    }

    /* renamed from: c */
    public final int m8074c() {
        int start = this.beyondBoundsItems.m185077o().getStart();
        C59138b<Interval> c59138b = this.beyondBoundsItems;
        int size = c59138b.getSize();
        if (size > 0) {
            Interval[] intervalArrM185078p = c59138b.m185078p();
            int i14 = 0;
            do {
                Interval interval = intervalArrM185078p[i14];
                if (interval.getStart() < start) {
                    start = interval.getStart();
                }
                i14++;
            } while (i14 < size);
        }
        if (start >= 0) {
            return start;
        }
        throw new IllegalArgumentException("negative minIndex");
    }

    /* renamed from: d */
    public final boolean m8075d() {
        return this.beyondBoundsItems.m185082t();
    }

    /* renamed from: e */
    public final void m8076e(@NotNull Interval interval) {
        this.beyondBoundsItems.m185085w(interval);
    }
}
