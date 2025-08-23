package androidx.compose.material3;

import androidx.compose.foundation.shape.AbstractC2325a;
import androidx.compose.foundation.shape.C2329e;
import androidx.compose.foundation.shape.CornerSizeKt;
import androidx.compose.p019ui.graphics.C3220s1;
import androidx.compose.p019ui.graphics.InterfaceC3172f2;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expedia.p125lx.common.MapConstants;
import kotlin.AbstractC53500u1;
import kotlin.C53482q;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.JvmName;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import p394l0.EnumC42553n;
import p396l2.C42759h;

/* compiled from: Shapes.kt */
@Metadata(m122959d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\u001a\u0013\u0010\u0001\u001a\u00020\u0000*\u00020\u0000H\u0000¢\u0006\u0004\b\u0001\u0010\u0002\u001a\u0013\u0010\u0003\u001a\u00020\u0000*\u00020\u0000H\u0000¢\u0006\u0004\b\u0003\u0010\u0002\u001a\u001b\u0010\b\u001a\u00020\u0007*\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u0005H\u0000¢\u0006\u0004\b\b\u0010\t\" \u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00040\n8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u000b\u001a\u0004\b\f\u0010\r\"\u0018\u0010\u0006\u001a\u00020\u0007*\u00020\u00058AX\u0080\u0004¢\u0006\u0006\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u0011"}, m122960d2 = {"Landroidx/compose/foundation/shape/a;", "e", "(Landroidx/compose/foundation/shape/a;)Landroidx/compose/foundation/shape/a;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Landroidx/compose/material3/w0;", "Ll0/n;", "value", "Landroidx/compose/ui/graphics/f2;", "b", "(Landroidx/compose/material3/w0;Ll0/n;)Landroidx/compose/ui/graphics/f2;", "Ln0/u1;", "Ln0/u1;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()Ln0/u1;", "LocalShapes", "d", "(Ll0/n;Landroidx/compose/runtime/a;I)Landroidx/compose/ui/graphics/f2;", "material3_release"}, m122961k = 2, m122962mv = {1, 8, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: androidx.compose.material3.x0 */
/* loaded from: classes.dex */
public final class C3012x0 {

    /* renamed from: a */
    @NotNull
    public static final AbstractC53500u1<Shapes> f17533a = C53482q.m167590f(a.f17534d);

    /* compiled from: Shapes.kt */
    @Metadata(m122959d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m122960d2 = {"Landroidx/compose/material3/w0;", "g", "()Landroidx/compose/material3/w0;"}, m122961k = 3, m122962mv = {1, 8, 0})
    /* renamed from: androidx.compose.material3.x0$a */
    public static final class a extends Lambda implements Function0<Shapes> {

        /* renamed from: d */
        public static final a f17534d = new a();

        public a() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        @NotNull
        /* renamed from: g, reason: merged with bridge method [inline-methods] */
        public final Shapes invoke() {
            return new Shapes(null, null, null, null, null, 31, null);
        }
    }

    /* compiled from: Shapes.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 8, 0}, m122964xi = 48)
    /* renamed from: androidx.compose.material3.x0$b */
    public /* synthetic */ class b {

        /* renamed from: a */
        public static final /* synthetic */ int[] f17535a;

        static {
            int[] iArr = new int[EnumC42553n.values().length];
            try {
                iArr[EnumC42553n.CornerExtraLarge.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[EnumC42553n.CornerExtraLargeTop.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[EnumC42553n.CornerExtraSmall.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[EnumC42553n.CornerExtraSmallTop.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[EnumC42553n.CornerFull.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[EnumC42553n.CornerLarge.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr[EnumC42553n.CornerLargeEnd.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                iArr[EnumC42553n.CornerLargeTop.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                iArr[EnumC42553n.CornerMedium.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                iArr[EnumC42553n.CornerNone.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                iArr[EnumC42553n.CornerSmall.ordinal()] = 11;
            } catch (NoSuchFieldError unused11) {
            }
            f17535a = iArr;
        }
    }

    @NotNull
    /* renamed from: a */
    public static final AbstractC2325a m12107a(@NotNull AbstractC2325a abstractC2325a) {
        float f14 = (float) MapConstants.DEFAULT_COORDINATE;
        return AbstractC2325a.m8708d(abstractC2325a, CornerSizeKt.m8705c(C42759h.m134762p(f14)), null, null, CornerSizeKt.m8705c(C42759h.m134762p(f14)), 6, null);
    }

    @NotNull
    /* renamed from: b */
    public static final InterfaceC3172f2 m12108b(@NotNull Shapes shapes, @NotNull EnumC42553n enumC42553n) {
        switch (b.f17535a[enumC42553n.ordinal()]) {
            case 1:
                return shapes.getExtraLarge();
            case 2:
                return m12111e(shapes.getExtraLarge());
            case 3:
                return shapes.getExtraSmall();
            case 4:
                return m12111e(shapes.getExtraSmall());
            case 5:
                return C2329e.m8723g();
            case 6:
                return shapes.getLarge();
            case 7:
                return m12107a(shapes.getLarge());
            case 8:
                return m12111e(shapes.getLarge());
            case 9:
                return shapes.getMedium();
            case 10:
                return C3220s1.m13574a();
            case 11:
                return shapes.getSmall();
            default:
                throw new NoWhenBranchMatchedException();
        }
    }

    @NotNull
    /* renamed from: c */
    public static final AbstractC53500u1<Shapes> m12109c() {
        return f17533a;
    }

    @JvmName
    @NotNull
    /* renamed from: d */
    public static final InterfaceC3172f2 m12110d(@NotNull EnumC42553n enumC42553n, InterfaceC3048a interfaceC3048a, int i14) {
        if (C3049b.m12463J()) {
            C3049b.m12472S(1629172543, i14, -1, "androidx.compose.material3.<get-value> (Shapes.kt:191)");
        }
        InterfaceC3172f2 interfaceC3172f2M12108b = m12108b(C3004v.f17500a.m12078b(interfaceC3048a, 6), enumC42553n);
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        return interfaceC3172f2M12108b;
    }

    @NotNull
    /* renamed from: e */
    public static final AbstractC2325a m12111e(@NotNull AbstractC2325a abstractC2325a) {
        float f14 = (float) MapConstants.DEFAULT_COORDINATE;
        return AbstractC2325a.m8708d(abstractC2325a, null, null, CornerSizeKt.m8705c(C42759h.m134762p(f14)), CornerSizeKt.m8705c(C42759h.m134762p(f14)), 3, null);
    }
}
