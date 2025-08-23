package kotlin.ranges;

import java.lang.Comparable;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.OpenEndRange;
import org.jetbrains.annotations.NotNull;

/* compiled from: Ranges.kt */
@Metadata(m122959d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u000f\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\t\b\u0012\u0018\u0000*\u000e\b\u0000\u0010\u0002*\b\u0012\u0004\u0012\u00028\u00000\u00012\b\u0012\u0004\u0012\u00028\u00000\u0003B\u0017\u0012\u0006\u0010\u0004\u001a\u00028\u0000\u0012\u0006\u0010\u0005\u001a\u00028\u0000¢\u0006\u0004\b\u0006\u0010\u0007J\u001a\u0010\u000b\u001a\u00020\n2\b\u0010\t\u001a\u0004\u0018\u00010\bH\u0096\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\u000e\u001a\u00020\rH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0011\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u0011\u0010\u0012R\u001a\u0010\u0004\u001a\u00028\u00008\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016R\u001a\u0010\u0005\u001a\u00028\u00008\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0017\u0010\u0014\u001a\u0004\b\u0018\u0010\u0016¨\u0006\u0019"}, m122960d2 = {"Lkotlin/ranges/a;", "", "T", "Lkotlin/ranges/OpenEndRange;", "start", "endExclusive", "<init>", "(Ljava/lang/Comparable;Ljava/lang/Comparable;)V", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "", "toString", "()Ljava/lang/String;", "d", "Ljava/lang/Comparable;", "getStart", "()Ljava/lang/Comparable;", "e", "n", "kotlin-stdlib"}, m122961k = 1, m122962mv = {1, 9, 0}, m122964xi = 48)
/* renamed from: kotlin.ranges.a */
/* loaded from: classes11.dex */
public class C41122a<T extends Comparable<? super T>> implements OpenEndRange<T> {

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final T start;

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public final T endExclusive;

    public C41122a(@NotNull T start, @NotNull T endExclusive) {
        Intrinsics.checkNotNullParameter(start, "start");
        Intrinsics.checkNotNullParameter(endExclusive, "endExclusive");
        this.start = start;
        this.endExclusive = endExclusive;
    }

    /* renamed from: a */
    public boolean m123962a() {
        return OpenEndRange.DefaultImpls.m123949b(this);
    }

    @Override // kotlin.ranges.OpenEndRange
    /* renamed from: b */
    public boolean mo123922b(@NotNull T t14) {
        return OpenEndRange.DefaultImpls.m123948a(this, t14);
    }

    public boolean equals(Object other) {
        if (!(other instanceof C41122a)) {
            return false;
        }
        if (m123962a() && ((C41122a) other).m123962a()) {
            return true;
        }
        C41122a c41122a = (C41122a) other;
        return Intrinsics.m123810e(getStart(), c41122a.getStart()) && Intrinsics.m123810e(mo123924n(), c41122a.mo123924n());
    }

    @Override // kotlin.ranges.OpenEndRange
    @NotNull
    public T getStart() {
        return this.start;
    }

    public int hashCode() {
        if (m123962a()) {
            return -1;
        }
        return (getStart().hashCode() * 31) + mo123924n().hashCode();
    }

    @Override // kotlin.ranges.OpenEndRange
    @NotNull
    /* renamed from: n */
    public T mo123924n() {
        return this.endExclusive;
    }

    @NotNull
    public String toString() {
        return getStart() + "..<" + mo123924n();
    }
}
