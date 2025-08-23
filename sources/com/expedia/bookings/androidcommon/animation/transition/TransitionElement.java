package com.expedia.bookings.androidcommon.animation.transition;

import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: TransitionElement.kt */
@Metadata(m122959d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0087\b\u0018\u0000 \u0016*\u0004\b\u0000\u0010\u00012\u00020\u0002:\u0001\u0016B\u0017\u0012\u0006\u0010\u0003\u001a\u00028\u0000\u0012\u0006\u0010\u0004\u001a\u00028\u0000¢\u0006\u0004\b\u0005\u0010\u0006J\u000e\u0010\u000b\u001a\u00028\u0000HÆ\u0003¢\u0006\u0002\u0010\bJ\u000e\u0010\f\u001a\u00028\u0000HÆ\u0003¢\u0006\u0002\u0010\bJ(\u0010\r\u001a\b\u0012\u0004\u0012\u00028\u00000\u00002\b\b\u0002\u0010\u0003\u001a\u00028\u00002\b\b\u0002\u0010\u0004\u001a\u00028\u0000HÆ\u0001¢\u0006\u0002\u0010\u000eJ\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0002HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0015HÖ\u0001R\u0013\u0010\u0003\u001a\u00028\u0000¢\u0006\n\n\u0002\u0010\t\u001a\u0004\b\u0007\u0010\bR\u0013\u0010\u0004\u001a\u00028\u0000¢\u0006\n\n\u0002\u0010\t\u001a\u0004\b\n\u0010\b¨\u0006\u0017"}, m122960d2 = {"Lcom/expedia/bookings/androidcommon/animation/transition/TransitionElement;", "T", "", "start", "end", "<init>", "(Ljava/lang/Object;Ljava/lang/Object;)V", "getStart", "()Ljava/lang/Object;", "Ljava/lang/Object;", "getEnd", "component1", "component2", "copy", "(Ljava/lang/Object;Ljava/lang/Object;)Lcom/expedia/bookings/androidcommon/animation/transition/TransitionElement;", "equals", "", "other", "hashCode", "", "toString", "", "Companion", "AndroidCommon_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes3.dex */
public final /* data */ class TransitionElement<T> {
    public static final int $stable = 0;

    /* renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);
    private final T end;
    private final T start;

    /* compiled from: TransitionElement.kt */
    @Metadata(m122959d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J \u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0005H\u0007¨\u0006\t"}, m122960d2 = {"Lcom/expedia/bookings/androidcommon/animation/transition/TransitionElement$Companion;", "", "<init>", "()V", "calculateStep", "", "start", "end", "percent", "AndroidCommon_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @JvmStatic
        public final float calculateStep(float start, float end, float percent) {
            return start + (percent * (end - start));
        }

        private Companion() {
        }
    }

    public TransitionElement(T t14, T t15) {
        this.start = t14;
        this.end = t15;
    }

    @JvmStatic
    public static final float calculateStep(float f14, float f15, float f16) {
        return INSTANCE.calculateStep(f14, f15, f16);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ TransitionElement copy$default(TransitionElement transitionElement, Object obj, Object obj2, int i14, Object obj3) {
        if ((i14 & 1) != 0) {
            obj = transitionElement.start;
        }
        if ((i14 & 2) != 0) {
            obj2 = transitionElement.end;
        }
        return transitionElement.copy(obj, obj2);
    }

    public final T component1() {
        return this.start;
    }

    public final T component2() {
        return this.end;
    }

    @NotNull
    public final TransitionElement<T> copy(T start, T end) {
        return new TransitionElement<>(start, end);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof TransitionElement)) {
            return false;
        }
        TransitionElement transitionElement = (TransitionElement) other;
        return Intrinsics.m123810e(this.start, transitionElement.start) && Intrinsics.m123810e(this.end, transitionElement.end);
    }

    public final T getEnd() {
        return this.end;
    }

    public final T getStart() {
        return this.start;
    }

    public int hashCode() {
        T t14 = this.start;
        int iHashCode = (t14 == null ? 0 : t14.hashCode()) * 31;
        T t15 = this.end;
        return iHashCode + (t15 != null ? t15.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "TransitionElement(start=" + this.start + ", end=" + this.end + ")";
    }
}
