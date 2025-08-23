package androidx.compose.foundation;

import androidx.compose.foundation.gestures.EnumC1906c0;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.draw.C3080h;
import androidx.compose.p019ui.graphics.AbstractC3179h1;
import androidx.compose.p019ui.graphics.InterfaceC3172f2;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.ListElement;
import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import p165d1.C21063i;
import p165d1.C21067m;
import p396l2.C42759h;
import p396l2.EnumC42771t;
import p396l2.InterfaceC42755d;

/* compiled from: ClipScrollableContainer.kt */
@Metadata(m122959d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\u001a\u001b\u0010\u0003\u001a\u00020\u0000*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\u0007¢\u0006\u0004\b\u0003\u0010\u0004\"\u001a\u0010\t\u001a\u00020\u00058\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0006\u001a\u0004\b\u0007\u0010\b\"\u0014\u0010\u000b\u001a\u00020\u00008\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\n\"\u0014\u0010\r\u001a\u00020\u00008\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010\n¨\u0006\u000e"}, m122960d2 = {"Landroidx/compose/ui/Modifier;", "Landroidx/compose/foundation/gestures/c0;", ListElement.JSON_PROPERTY_ORIENTATION, PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Landroidx/compose/ui/Modifier;Landroidx/compose/foundation/gestures/c0;)Landroidx/compose/ui/Modifier;", "Ll2/h;", "F", "b", "()F", "MaxSupportedElevation", "Landroidx/compose/ui/Modifier;", "HorizontalScrollableClipModifier", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "VerticalScrollableClipModifier", "foundation_release"}, m122961k = 2, m122962mv = {1, 8, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: androidx.compose.foundation.s */
/* loaded from: classes.dex */
public final class C2317s {

    /* renamed from: a */
    public static final float f11686a = C42759h.m134762p(30);

    /* renamed from: b */
    @NotNull
    public static final Modifier f11687b;

    /* renamed from: c */
    @NotNull
    public static final Modifier f11688c;

    /* compiled from: ClipScrollableContainer.kt */
    @Metadata(m122959d1 = {"\u0000#\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J*\u0010\t\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0016ø\u0001\u0000¢\u0006\u0004\b\t\u0010\n\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u0006\u000b"}, m122960d2 = {"androidx/compose/foundation/s$a", "Landroidx/compose/ui/graphics/f2;", "Ld1/m;", "size", "Ll2/t;", "layoutDirection", "Ll2/d;", "density", "Landroidx/compose/ui/graphics/h1;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(JLl2/t;Ll2/d;)Landroidx/compose/ui/graphics/h1;", "foundation_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: androidx.compose.foundation.s$a */
    public static final class a implements InterfaceC3172f2 {
        @Override // androidx.compose.p019ui.graphics.InterfaceC3172f2
        @NotNull
        /* renamed from: a */
        public AbstractC3179h1 mo8675a(long size, @NotNull EnumC42771t layoutDirection, @NotNull InterfaceC42755d density) {
            float fMo6757S0 = density.mo6757S0(C2317s.m8674b());
            return new AbstractC3179h1.b(new C21063i(0.0f, -fMo6757S0, C21067m.m61968i(size), C21067m.m61966g(size) + fMo6757S0));
        }
    }

    /* compiled from: ClipScrollableContainer.kt */
    @Metadata(m122959d1 = {"\u0000#\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J*\u0010\t\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0016ø\u0001\u0000¢\u0006\u0004\b\t\u0010\n\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u0006\u000b"}, m122960d2 = {"androidx/compose/foundation/s$b", "Landroidx/compose/ui/graphics/f2;", "Ld1/m;", "size", "Ll2/t;", "layoutDirection", "Ll2/d;", "density", "Landroidx/compose/ui/graphics/h1;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(JLl2/t;Ll2/d;)Landroidx/compose/ui/graphics/h1;", "foundation_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: androidx.compose.foundation.s$b */
    public static final class b implements InterfaceC3172f2 {
        @Override // androidx.compose.p019ui.graphics.InterfaceC3172f2
        @NotNull
        /* renamed from: a */
        public AbstractC3179h1 mo8675a(long size, @NotNull EnumC42771t layoutDirection, @NotNull InterfaceC42755d density) {
            float fMo6757S0 = density.mo6757S0(C2317s.m8674b());
            return new AbstractC3179h1.b(new C21063i(-fMo6757S0, 0.0f, C21067m.m61968i(size) + fMo6757S0, C21067m.m61966g(size)));
        }
    }

    static {
        Modifier.Companion companion = Modifier.INSTANCE;
        f11687b = C3080h.m12843a(companion, new a());
        f11688c = C3080h.m12843a(companion, new b());
    }

    @NotNull
    /* renamed from: a */
    public static final Modifier m8673a(@NotNull Modifier modifier, @NotNull EnumC1906c0 enumC1906c0) {
        return modifier.then(enumC1906c0 == EnumC1906c0.Vertical ? f11688c : f11687b);
    }

    /* renamed from: b */
    public static final float m8674b() {
        return f11686a;
    }
}
