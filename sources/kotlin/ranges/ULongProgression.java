package kotlin.ranges;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.p063eg.shareduicomponents.common.typeahead.TypeaheadConstants;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.SinceKotlin;
import kotlin.ULong;
import kotlin.WasExperimental;
import kotlin.internal.UProgressionUtilKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.markers.KMappedMarker;
import lu3.C45422e;
import org.jetbrains.annotations.NotNull;

/* compiled from: ULongRange.kt */
@SinceKotlin
@Metadata(m122959d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0010\u001c\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010(\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u000f\b\u0017\u0018\u0000 #2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001$B!\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u0016\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00020\tH\u0086\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\r\u001a\u00020\fH\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0011\u001a\u00020\f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u000fH\u0096\u0002¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010\u0014\u001a\u00020\u0013H\u0016¢\u0006\u0004\b\u0014\u0010\u0015J\u000f\u0010\u0017\u001a\u00020\u0016H\u0016¢\u0006\u0004\b\u0017\u0010\u0018R\u001a\u0010\u001d\u001a\u00020\u00028\u0006ø\u0001\u0000¢\u0006\f\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u001b\u0010\u001cR\u001a\u0010 \u001a\u00020\u00028\u0006ø\u0001\u0000¢\u0006\f\n\u0004\b\u001e\u0010\u001a\u001a\u0004\b\u001f\u0010\u001cR\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b!\u0010\u001a\u001a\u0004\b\"\u0010\u001c\u0082\u0002\u0004\n\u0002\b!¨\u0006%"}, m122960d2 = {"Lkotlin/ranges/ULongProgression;", "", "Lkotlin/ULong;", "start", "endInclusive", "", "step", "<init>", "(JJJLkotlin/jvm/internal/DefaultConstructorMarker;)V", "", "iterator", "()Ljava/util/Iterator;", "", "isEmpty", "()Z", "", "other", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "", "toString", "()Ljava/lang/String;", "d", "J", "o", "()J", "first", "e", "p", "last", PhoneLaunchActivity.TAG, "getStep", "g", "Companion", "kotlin-stdlib"}, m122961k = 1, m122962mv = {1, 9, 0}, m122964xi = 48)
@WasExperimental
/* loaded from: classes11.dex */
public class ULongProgression implements Iterable<ULong>, KMappedMarker {

    /* renamed from: d, reason: from kotlin metadata */
    public final long first;

    /* renamed from: e, reason: from kotlin metadata */
    public final long last;

    /* renamed from: f, reason: from kotlin metadata */
    public final long step;

    public /* synthetic */ ULongProgression(long j14, long j15, long j16, DefaultConstructorMarker defaultConstructorMarker) {
        this(j14, j15, j16);
    }

    public boolean equals(Object other) {
        if (!(other instanceof ULongProgression)) {
            return false;
        }
        if (isEmpty() && ((ULongProgression) other).isEmpty()) {
            return true;
        }
        ULongProgression uLongProgression = (ULongProgression) other;
        return this.first == uLongProgression.first && this.last == uLongProgression.last && this.step == uLongProgression.step;
    }

    public int hashCode() {
        if (isEmpty()) {
            return -1;
        }
        long j14 = this.first;
        int iM123039b = ((int) ULong.m123039b(j14 ^ ULong.m123039b(j14 >>> 32))) * 31;
        long j15 = this.last;
        int iM123039b2 = (iM123039b + ((int) ULong.m123039b(j15 ^ ULong.m123039b(j15 >>> 32)))) * 31;
        long j16 = this.step;
        return iM123039b2 + ((int) ((j16 >>> 32) ^ j16));
    }

    public boolean isEmpty() {
        long j14 = this.step;
        int iCompareUnsigned = Long.compareUnsigned(this.first, this.last);
        return j14 > 0 ? iCompareUnsigned > 0 : iCompareUnsigned < 0;
    }

    @Override // java.lang.Iterable
    @NotNull
    public final Iterator<ULong> iterator() {
        return new C45422e(this.first, this.last, this.step, null);
    }

    /* renamed from: o, reason: from getter */
    public final long getFirst() {
        return this.first;
    }

    /* renamed from: p, reason: from getter */
    public final long getLast() {
        return this.last;
    }

    @NotNull
    public String toString() {
        StringBuilder sb4;
        long j14;
        if (this.step > 0) {
            sb4 = new StringBuilder();
            sb4.append((Object) ULong.m123043m(this.first));
            sb4.append(TypeaheadConstants.TWO_DOT_VALUE);
            sb4.append((Object) ULong.m123043m(this.last));
            sb4.append(" step ");
            j14 = this.step;
        } else {
            sb4 = new StringBuilder();
            sb4.append((Object) ULong.m123043m(this.first));
            sb4.append(" downTo ");
            sb4.append((Object) ULong.m123043m(this.last));
            sb4.append(" step ");
            j14 = -this.step;
        }
        sb4.append(j14);
        return sb4.toString();
    }

    public ULongProgression(long j14, long j15, long j16) {
        if (j16 == 0) {
            throw new IllegalArgumentException("Step must be non-zero.");
        }
        if (j16 == Long.MIN_VALUE) {
            throw new IllegalArgumentException("Step must be greater than Long.MIN_VALUE to avoid overflow on negation.");
        }
        this.first = j14;
        this.last = UProgressionUtilKt.m123696c(j14, j15, j16);
        this.step = j16;
    }
}
