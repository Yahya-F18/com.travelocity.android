package com.expedia.bookings.stories;

import kotlin.Metadata;
import kotlin.jvm.JvmInline;

/* compiled from: StoriesComposables.kt */
@Metadata(m122959d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0087@\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u001a\u0010\b\u001a\u00020\t2\b\u0010\n\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\r\u001a\u00020\u0003HÖ\u0001¢\u0006\u0004\b\u000e\u0010\u0005J\u0010\u0010\u000f\u001a\u00020\u0010HÖ\u0001¢\u0006\u0004\b\u0011\u0010\u0012R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007\u0088\u0001\u0002¨\u0006\u0013"}, m122960d2 = {"Lcom/expedia/bookings/stories/LottieAnimationIterations;", "", "iterations", "", "constructor-impl", "(I)I", "getIterations", "()I", "equals", "", "other", "equals-impl", "(ILjava/lang/Object;)Z", "hashCode", "hashCode-impl", "toString", "", "toString-impl", "(I)Ljava/lang/String;", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@JvmInline
/* loaded from: classes5.dex */
public final class LottieAnimationIterations {
    private final int iterations;

    private /* synthetic */ LottieAnimationIterations(int i14) {
        this.iterations = i14;
    }

    /* renamed from: box-impl, reason: not valid java name */
    public static final /* synthetic */ LottieAnimationIterations m279924boximpl(int i14) {
        return new LottieAnimationIterations(i14);
    }

    /* renamed from: equals-impl, reason: not valid java name */
    public static boolean m279926equalsimpl(int i14, Object obj) {
        return (obj instanceof LottieAnimationIterations) && i14 == ((LottieAnimationIterations) obj).m279930unboximpl();
    }

    /* renamed from: equals-impl0, reason: not valid java name */
    public static final boolean m279927equalsimpl0(int i14, int i15) {
        return i14 == i15;
    }

    /* renamed from: hashCode-impl, reason: not valid java name */
    public static int m279928hashCodeimpl(int i14) {
        return Integer.hashCode(i14);
    }

    /* renamed from: toString-impl, reason: not valid java name */
    public static String m279929toStringimpl(int i14) {
        return "LottieAnimationIterations(iterations=" + i14 + ")";
    }

    public boolean equals(Object obj) {
        return m279926equalsimpl(this.iterations, obj);
    }

    public final int getIterations() {
        return this.iterations;
    }

    public int hashCode() {
        return m279928hashCodeimpl(this.iterations);
    }

    public String toString() {
        return m279929toStringimpl(this.iterations);
    }

    /* renamed from: unbox-impl, reason: not valid java name */
    public final /* synthetic */ int m279930unboximpl() {
        return this.iterations;
    }

    /* renamed from: constructor-impl, reason: not valid java name */
    public static int m279925constructorimpl(int i14) {
        return i14;
    }
}
