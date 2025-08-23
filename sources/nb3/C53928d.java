package nb3;

import androidx.compose.p019ui.graphics.Color;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.MutablePropertyReference2Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;
import org.jetbrains.annotations.NotNull;
import p659v1.C77037v;
import p659v1.InterfaceC77038w;

/* compiled from: Semantics.kt */
@Metadata(m122959d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001d\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\tR5\u0010\n\u001a\u00020\u0005*\u00020\u000b2\u0006\u0010\f\u001a\u00020\u00058F@FX\u0086\u008e\u0002ø\u0001\u0000ø\u0001\u0001¢\u0006\u0012\n\u0004\b\r\u0010\u0007\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\u0011\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u0006\u0012"}, m122960d2 = {"Lnb3/d;", "", "<init>", "()V", "Lv1/v;", "Landroidx/compose/ui/graphics/Color;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Lv1/v;", "getSeatIconColorKey", "()Lv1/v;", "seatIconColorKey", "Lv1/w;", "<set-?>", "d", "getSeatIconColorKey-vNxB06k", "(Lv1/w;)J", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lv1/w;J)V", "core_travelocityRelease"}, m122961k = 1, m122962mv = {1, 9, 0}, m122964xi = 48)
/* renamed from: nb3.d */
/* loaded from: classes7.dex */
public final class C53928d {

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public static final C77037v<Color> seatIconColorKey;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public static final C77037v seatIconColorKey;

    /* renamed from: e */
    public static final int f216212e;

    /* renamed from: b */
    public static final /* synthetic */ KProperty<Object>[] f216209b = {Reflection.m123845i(new MutablePropertyReference2Impl(C53928d.class, "seatIconColorKey", "getSeatIconColorKey-vNxB06k(Landroidx/compose/ui/semantics/SemanticsPropertyReceiver;)J", 0))};

    /* renamed from: a */
    @NotNull
    public static final C53928d f216208a = new C53928d();

    static {
        C77037v<Color> c77037v = new C77037v<>("colorFilter", null, 2, null);
        seatIconColorKey = c77037v;
        seatIconColorKey = c77037v;
        f216212e = C77037v.f312934d;
    }

    /* renamed from: a */
    public final void m168947a(@NotNull InterfaceC77038w seatIconColorKey2, long j14) {
        Intrinsics.checkNotNullParameter(seatIconColorKey2, "$this$seatIconColorKey");
        seatIconColorKey.m241682d(seatIconColorKey2, f216209b[0], Color.m13116j(j14));
    }
}
