package dd3;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.MutablePropertyReference2Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;
import org.jetbrains.annotations.NotNull;
import p165d1.C21055a;
import p659v1.C77037v;
import p659v1.InterfaceC77038w;

/* compiled from: EGDSSkeletonTestTags.kt */
@Metadata(m122959d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\b\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R(\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\t\"\u0004\b\n\u0010\u000bR5\u0010\u0014\u001a\u00020\u0005*\u00020\r2\u0006\u0010\u000e\u001a\u00020\u00058F@FX\u0086\u008e\u0002ø\u0001\u0000ø\u0001\u0001¢\u0006\u0012\n\u0004\b\u000f\u0010\u0007\u001a\u0004\b\u0010\u0010\u0011\"\u0004\b\u0012\u0010\u0013\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u0006\u0015"}, m122960d2 = {"Ldd3/e;", "", "<init>", "()V", "Lv1/v;", "Ld1/a;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Lv1/v;", "getSkeletonShapeKey", "()Lv1/v;", "setSkeletonShapeKey", "(Lv1/v;)V", "skeletonShapeKey", "Lv1/w;", "<set-?>", "d", "getShape-Bz7bX_o", "(Lv1/w;)J", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lv1/w;J)V", "shape", "core_travelocityRelease"}, m122961k = 1, m122962mv = {1, 9, 0}, m122964xi = 48)
/* renamed from: dd3.e */
/* loaded from: classes7.dex */
public final class C21642e {

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public static C77037v<C21055a> skeletonShapeKey;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public static final C77037v shape;

    /* renamed from: e */
    public static final int f74845e;

    /* renamed from: b */
    public static final /* synthetic */ KProperty<Object>[] f74842b = {Reflection.m123845i(new MutablePropertyReference2Impl(C21642e.class, "shape", "getShape-Bz7bX_o(Landroidx/compose/ui/semantics/SemanticsPropertyReceiver;)J", 0))};

    /* renamed from: a */
    @NotNull
    public static final C21642e f74841a = new C21642e();

    static {
        C77037v<C21055a> c77037v = new C77037v<>("SkeletonShape", null, 2, null);
        skeletonShapeKey = c77037v;
        shape = c77037v;
        f74845e = 8;
    }

    /* renamed from: a */
    public final void m63568a(@NotNull InterfaceC77038w shape2, long j14) {
        Intrinsics.checkNotNullParameter(shape2, "$this$shape");
        shape.m241682d(shape2, f74842b[0], C21055a.m61858b(j14));
    }
}
