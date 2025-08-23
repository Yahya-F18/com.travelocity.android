package kotlin;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: AnimationVectors.kt */
@Metadata(m122959d1 = {"\u00006\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0003\u001a\u0015\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000¢\u0006\u0004\b\u0003\u0010\u0004\u001a\u001d\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0005\u001a\u00020\u0000¢\u0006\u0004\b\u0007\u0010\b\u001a%\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0005\u001a\u00020\u00002\u0006\u0010\t\u001a\u00020\u0000¢\u0006\u0004\b\u000b\u0010\f\u001a-\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0005\u001a\u00020\u00002\u0006\u0010\t\u001a\u00020\u00002\u0006\u0010\r\u001a\u00020\u0000¢\u0006\u0004\b\u000f\u0010\u0010\u001a\u001d\u0010\u0013\u001a\u00028\u0000\"\b\b\u0000\u0010\u0012*\u00020\u0011*\u00028\u0000H\u0000¢\u0006\u0004\b\u0013\u0010\u0014\u001a\u001d\u0010\u0015\u001a\u00028\u0000\"\b\b\u0000\u0010\u0012*\u00020\u0011*\u00028\u0000H\u0000¢\u0006\u0004\b\u0015\u0010\u0014\u001a%\u0010\u0018\u001a\u00020\u0017\"\b\b\u0000\u0010\u0012*\u00020\u0011*\u00028\u00002\u0006\u0010\u0016\u001a\u00028\u0000H\u0000¢\u0006\u0004\b\u0018\u0010\u0019¨\u0006\u001a"}, m122960d2 = {"", "v1", "Lv/m;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(F)Lv/m;", "v2", "Lv/n;", "b", "(FF)Lv/n;", "v3", "Lv/o;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(FFF)Lv/o;", "v4", "Lv/p;", "d", "(FFFF)Lv/p;", "Lv/q;", "T", "g", "(Lv/q;)Lv/q;", "e", "source", "", PhoneLaunchActivity.TAG, "(Lv/q;Lv/q;)V", "animation-core_release"}, m122961k = 2, m122962mv = {1, 8, 0}, m122964xi = 48)
/* renamed from: v.r */
/* loaded from: classes.dex */
public final class C76946r {
    @NotNull
    /* renamed from: a */
    public static final C76926m m241081a(float f14) {
        return new C76926m(f14);
    }

    @NotNull
    /* renamed from: b */
    public static final C76930n m241082b(float f14, float f15) {
        return new C76930n(f14, f15);
    }

    @NotNull
    /* renamed from: c */
    public static final C76934o m241083c(float f14, float f15, float f16) {
        return new C76934o(f14, f15, f16);
    }

    @NotNull
    /* renamed from: d */
    public static final C76938p m241084d(float f14, float f15, float f16, float f17) {
        return new C76938p(f14, f15, f16, f17);
    }

    @NotNull
    /* renamed from: e */
    public static final <T extends AbstractC76942q> T m241085e(@NotNull T t14) {
        T t15 = (T) m241087g(t14);
        int size = t15.getSize();
        for (int i14 = 0; i14 < size; i14++) {
            t15.mo241036e(i14, t14.mo241032a(i14));
        }
        return t15;
    }

    /* renamed from: f */
    public static final <T extends AbstractC76942q> void m241086f(@NotNull T t14, @NotNull T t15) {
        int size = t14.getSize();
        for (int i14 = 0; i14 < size; i14++) {
            t14.mo241036e(i14, t15.mo241032a(i14));
        }
    }

    @NotNull
    /* renamed from: g */
    public static final <T extends AbstractC76942q> T m241087g(@NotNull T t14) {
        T t15 = (T) t14.mo241034c();
        Intrinsics.m123813h(t15, "null cannot be cast to non-null type T of androidx.compose.animation.core.AnimationVectorsKt.newInstance");
        return t15;
    }
}
