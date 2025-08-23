package androidx.compose.foundation.shape;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import p396l2.C42759h;

/* compiled from: RoundedCornerShape.kt */
@Metadata(m122959d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\b\n\u0002\b\u000e\u001a\u0015\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000¢\u0006\u0004\b\u0003\u0010\u0004\u001a\u0018\u0010\u0007\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u0005ø\u0001\u0000¢\u0006\u0004\b\u0007\u0010\b\u001a\u0015\u0010\n\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\t¢\u0006\u0004\b\n\u0010\b\u001a\u0015\u0010\r\u001a\u00020\u00022\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u000e\u001a8\u0010\u0013\u001a\u00020\u00022\b\b\u0002\u0010\u000f\u001a\u00020\u00052\b\b\u0002\u0010\u0010\u001a\u00020\u00052\b\b\u0002\u0010\u0011\u001a\u00020\u00052\b\b\u0002\u0010\u0012\u001a\u00020\u0005ø\u0001\u0000¢\u0006\u0004\b\u0013\u0010\u0014\"\u0017\u0010\u0018\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\n\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u0006\u0019"}, m122960d2 = {"Landroidx/compose/foundation/shape/b;", "corner", "Landroidx/compose/foundation/shape/d;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Landroidx/compose/foundation/shape/b;)Landroidx/compose/foundation/shape/d;", "Ll2/h;", "size", "d", "(F)Landroidx/compose/foundation/shape/d;", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "", "percent", "b", "(I)Landroidx/compose/foundation/shape/d;", "topStart", "topEnd", "bottomEnd", "bottomStart", "e", "(FFFF)Landroidx/compose/foundation/shape/d;", "Landroidx/compose/foundation/shape/d;", "g", "()Landroidx/compose/foundation/shape/d;", "CircleShape", "foundation_release"}, m122961k = 2, m122962mv = {1, 8, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: androidx.compose.foundation.shape.e */
/* loaded from: classes.dex */
public final class C2329e {

    /* renamed from: a */
    @NotNull
    public static final RoundedCornerShape f11739a = m8718b(50);

    @NotNull
    /* renamed from: a */
    public static final RoundedCornerShape m8717a(float f14) {
        return m8719c(CornerSizeKt.m8703a(f14));
    }

    @NotNull
    /* renamed from: b */
    public static final RoundedCornerShape m8718b(int i14) {
        return m8719c(CornerSizeKt.m8704b(i14));
    }

    @NotNull
    /* renamed from: c */
    public static final RoundedCornerShape m8719c(@NotNull InterfaceC2326b interfaceC2326b) {
        return new RoundedCornerShape(interfaceC2326b, interfaceC2326b, interfaceC2326b, interfaceC2326b);
    }

    @NotNull
    /* renamed from: d */
    public static final RoundedCornerShape m8720d(float f14) {
        return m8719c(CornerSizeKt.m8705c(f14));
    }

    @NotNull
    /* renamed from: e */
    public static final RoundedCornerShape m8721e(float f14, float f15, float f16, float f17) {
        return new RoundedCornerShape(CornerSizeKt.m8705c(f14), CornerSizeKt.m8705c(f15), CornerSizeKt.m8705c(f16), CornerSizeKt.m8705c(f17));
    }

    /* renamed from: f */
    public static /* synthetic */ RoundedCornerShape m8722f(float f14, float f15, float f16, float f17, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            f14 = C42759h.m134762p(0);
        }
        if ((i14 & 2) != 0) {
            f15 = C42759h.m134762p(0);
        }
        if ((i14 & 4) != 0) {
            f16 = C42759h.m134762p(0);
        }
        if ((i14 & 8) != 0) {
            f17 = C42759h.m134762p(0);
        }
        return m8721e(f14, f15, f16, f17);
    }

    @NotNull
    /* renamed from: g */
    public static final RoundedCornerShape m8723g() {
        return f11739a;
    }
}
