package androidx.compose.foundation.gestures;

import androidx.compose.animation.C1851z0;
import androidx.compose.foundation.C1871c;
import androidx.compose.foundation.InterfaceC1870b1;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.ListElement;
import kotlin.InterfaceC76970z;
import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import p396l2.EnumC42771t;

/* compiled from: Scrollable.kt */
@Metadata(m122959d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\b\u001a\u00020\u0007H\u0007¢\u0006\u0004\b\b\u0010\tJ%\u0010\u0010\u001a\u00020\u000e2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b\u0010\u0010\u0011¨\u0006\u0012"}, m122960d2 = {"Landroidx/compose/foundation/gestures/j0;", "", "<init>", "()V", "Landroidx/compose/foundation/gestures/z;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Landroidx/compose/runtime/a;I)Landroidx/compose/foundation/gestures/z;", "Landroidx/compose/foundation/b1;", "b", "(Landroidx/compose/runtime/a;I)Landroidx/compose/foundation/b1;", "Ll2/t;", "layoutDirection", "Landroidx/compose/foundation/gestures/c0;", ListElement.JSON_PROPERTY_ORIENTATION, "", "reverseScrolling", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Ll2/t;Landroidx/compose/foundation/gestures/c0;Z)Z", "foundation_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: androidx.compose.foundation.gestures.j0 */
/* loaded from: classes.dex */
public final class C1920j0 {

    /* renamed from: a */
    @NotNull
    public static final C1920j0 f9366a = new C1920j0();

    /* renamed from: b */
    public static final int f9367b = 0;

    @NotNull
    /* renamed from: a */
    public final InterfaceC1951z m6923a(InterfaceC3048a interfaceC3048a, int i14) {
        if (C3049b.m12463J()) {
            C3049b.m12472S(1107739818, i14, -1, "androidx.compose.foundation.gestures.ScrollableDefaults.flingBehavior (Scrollable.kt:570)");
        }
        InterfaceC76970z interfaceC76970zM6638b = C1851z0.m6638b(interfaceC3048a, 0);
        boolean zMo12268t = interfaceC3048a.mo12268t(interfaceC76970zM6638b);
        Object objMo12199O = interfaceC3048a.mo12199O();
        if (zMo12268t || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
            objMo12199O = new C1923l(interfaceC76970zM6638b, null, 2, null);
            interfaceC3048a.mo12187I(objMo12199O);
        }
        C1923l c1923l = (C1923l) objMo12199O;
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        return c1923l;
    }

    @NotNull
    /* renamed from: b */
    public final InterfaceC1870b1 m6924b(InterfaceC3048a interfaceC3048a, int i14) {
        if (C3049b.m12463J()) {
            C3049b.m12472S(1809802212, i14, -1, "androidx.compose.foundation.gestures.ScrollableDefaults.overscrollEffect (Scrollable.kt:583)");
        }
        InterfaceC1870b1 interfaceC1870b1M6734a = C1871c.m6734a(interfaceC3048a, 0);
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        return interfaceC1870b1M6734a;
    }

    /* renamed from: c */
    public final boolean m6925c(@NotNull EnumC42771t layoutDirection, @NotNull EnumC1906c0 orientation, boolean reverseScrolling) {
        return (layoutDirection != EnumC42771t.Rtl || orientation == EnumC1906c0.Vertical) ? !reverseScrolling : reverseScrolling;
    }
}
