package cw3;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import cw3.AbstractC20909z;
import kotlin.Metadata;
import kotlin.jvm.JvmInline;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: ConcurrentLinkedList.kt */
@Metadata(m122959d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\t\b\u0081@\u0018\u0000*\u000e\b\u0000\u0010\u0002*\b\u0012\u0004\u0012\u00028\u00000\u00012\u00020\u0003B\u0011\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0005\u0010\u0006R\u0011\u0010\n\u001a\u00020\u00078F¢\u0006\u0006\u001a\u0004\b\b\u0010\tR\u0017\u0010\u000f\u001a\u00028\u00008F¢\u0006\f\u0012\u0004\b\r\u0010\u000e\u001a\u0004\b\u000b\u0010\f\u0088\u0001\u0004\u0092\u0001\u0004\u0018\u00010\u0003¨\u0006\u0010"}, m122960d2 = {"Lcw3/a0;", "Lcw3/z;", "S", "", "value", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ljava/lang/Object;)Ljava/lang/Object;", "", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Ljava/lang/Object;)Z", "isClosed", "b", "(Ljava/lang/Object;)Lcw3/z;", "getSegment$annotations", "()V", "segment", "kotlinx-coroutines-core"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@JvmInline
/* renamed from: cw3.a0 */
/* loaded from: classes11.dex */
public final class C20871a0<S extends AbstractC20909z<S>> {
    @NotNull
    /* renamed from: b */
    public static final S m61027b(Object obj) {
        if (obj == C20870a.f71938a) {
            throw new IllegalStateException("Does not contain segment");
        }
        Intrinsics.m123813h(obj, "null cannot be cast to non-null type S of kotlinx.coroutines.internal.SegmentOrClosed");
        return (S) obj;
    }

    /* renamed from: c */
    public static final boolean m61028c(Object obj) {
        return obj == C20870a.f71938a;
    }

    @NotNull
    /* renamed from: a */
    public static <S extends AbstractC20909z<S>> Object m61026a(Object obj) {
        return obj;
    }
}
