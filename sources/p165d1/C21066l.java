package p165d1;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* compiled from: RoundRect.kt */
@Metadata(m122959d1 = {"\u0000(\n\u0002\u0010\u0007\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0004\u001a=\u0010\b\u001a\u00020\u00072\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00002\u0006\u0010\u0004\u001a\u00020\u00002\u0006\u0010\u0005\u001a\u00020\u00002\u0006\u0010\u0006\u001a\u00020\u0000¢\u0006\u0004\b\b\u0010\t\u001a8\u0010\f\u001a\u00020\u00072\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00002\u0006\u0010\u0004\u001a\u00020\u00002\u0006\u0010\u000b\u001a\u00020\nø\u0001\u0000¢\u0006\u0004\b\f\u0010\r\u001a@\u0010\u0014\u001a\u00020\u00072\u0006\u0010\u000f\u001a\u00020\u000e2\b\b\u0002\u0010\u0010\u001a\u00020\n2\b\b\u0002\u0010\u0011\u001a\u00020\n2\b\b\u0002\u0010\u0012\u001a\u00020\n2\b\b\u0002\u0010\u0013\u001a\u00020\nø\u0001\u0000¢\u0006\u0004\b\u0014\u0010\u0015\"\u0015\u0010\u0018\u001a\u00020\u000e*\u00020\u00078F¢\u0006\u0006\u001a\u0004\b\u0016\u0010\u0017\"\u0015\u0010\u001c\u001a\u00020\u0019*\u00020\u00078F¢\u0006\u0006\u001a\u0004\b\u001a\u0010\u001b\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u0006\u001d"}, m122960d2 = {"", "left", "top", "right", "bottom", "radiusX", "radiusY", "Ld1/k;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(FFFFFF)Ld1/k;", "Ld1/a;", "cornerRadius", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(FFFFJ)Ld1/k;", "Ld1/i;", "rect", "topLeft", "topRight", "bottomRight", "bottomLeft", "b", "(Ld1/i;JJJJ)Ld1/k;", "d", "(Ld1/k;)Ld1/i;", "boundingRect", "", "e", "(Ld1/k;)Z", "isSimple", "ui-geometry_release"}, m122961k = 2, m122962mv = {1, 8, 0}, m122964xi = 48)
/* renamed from: d1.l */
/* loaded from: classes.dex */
public final class C21066l {
    @NotNull
    /* renamed from: a */
    public static final C21065k m61955a(float f14, float f15, float f16, float f17, float f18, float f19) {
        long jM61868a = C21056b.m61868a(f18, f19);
        return new C21065k(f14, f15, f16, f17, jM61868a, jM61868a, jM61868a, jM61868a, null);
    }

    @NotNull
    /* renamed from: b */
    public static final C21065k m61956b(@NotNull C21063i c21063i, long j14, long j15, long j16, long j17) {
        return new C21065k(c21063i.m61930o(), c21063i.m61933r(), c21063i.m61931p(), c21063i.m61924i(), j14, j15, j16, j17, null);
    }

    @NotNull
    /* renamed from: c */
    public static final C21065k m61957c(float f14, float f15, float f16, float f17, long j14) {
        return m61955a(f14, f15, f16, f17, C21055a.m61862f(j14), C21055a.m61863g(j14));
    }

    @NotNull
    /* renamed from: d */
    public static final C21063i m61958d(@NotNull C21065k c21065k) {
        return new C21063i(c21065k.getLeft(), c21065k.getTop(), c21065k.getRight(), c21065k.getBottom());
    }

    /* renamed from: e */
    public static final boolean m61959e(@NotNull C21065k c21065k) {
        return C21055a.m61862f(c21065k.getTopLeftCornerRadius()) == C21055a.m61863g(c21065k.getTopLeftCornerRadius()) && C21055a.m61862f(c21065k.getTopLeftCornerRadius()) == C21055a.m61862f(c21065k.getTopRightCornerRadius()) && C21055a.m61862f(c21065k.getTopLeftCornerRadius()) == C21055a.m61863g(c21065k.getTopRightCornerRadius()) && C21055a.m61862f(c21065k.getTopLeftCornerRadius()) == C21055a.m61862f(c21065k.getBottomRightCornerRadius()) && C21055a.m61862f(c21065k.getTopLeftCornerRadius()) == C21055a.m61863g(c21065k.getBottomRightCornerRadius()) && C21055a.m61862f(c21065k.getTopLeftCornerRadius()) == C21055a.m61862f(c21065k.getBottomLeftCornerRadius()) && C21055a.m61862f(c21065k.getTopLeftCornerRadius()) == C21055a.m61863g(c21065k.getBottomLeftCornerRadius());
    }
}
