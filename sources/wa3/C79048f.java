package wa3;

import androidx.compose.foundation.C2258n;
import androidx.compose.foundation.InterfaceC1966l0;
import androidx.compose.p019ui.Modifier;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import p002a0.C0015k;
import p002a0.InterfaceC0016l;
import p659v1.C77024i;

/* compiled from: OptionalClickable.kt */
@Metadata(m122959d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a@\u0010\u0007\u001a\u00020\u0000*\u00020\u00002\u000e\u0010\u0003\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u00012\u000e\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u00012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005ø\u0001\u0000¢\u0006\u0004\b\u0007\u0010\b\u001a0\u0010\t\u001a\u00020\u0000*\u00020\u00002\u000e\u0010\u0003\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u00012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005ø\u0001\u0000¢\u0006\u0004\b\t\u0010\n\u001a^\u0010\u0013\u001a\u00020\u0000*\u00020\u00002\b\b\u0002\u0010\f\u001a\u00020\u000b2\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\r2\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u000f2\b\b\u0002\u0010\u0012\u001a\u00020\u00112\u000e\u0010\u0003\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u0001H\u0007ø\u0001\u0000¢\u0006\u0004\b\u0013\u0010\u0014\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u0006\u0015"}, m122960d2 = {"Landroidx/compose/ui/Modifier;", "Lkotlin/Function0;", "", "onClick", "onLongClick", "Lv1/i;", "role", "b", "(Landroidx/compose/ui/Modifier;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lv1/i;)Landroidx/compose/ui/Modifier;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Landroidx/compose/ui/Modifier;Lkotlin/jvm/functions/Function0;Lv1/i;)Landroidx/compose/ui/Modifier;", "", "enabled", "", "onClickLabel", "Landroidx/compose/foundation/l0;", "indication", "La0/l;", "interactionSource", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Landroidx/compose/ui/Modifier;ZLjava/lang/String;Lv1/i;Landroidx/compose/foundation/l0;La0/l;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/a;II)Landroidx/compose/ui/Modifier;", "core_travelocityRelease"}, m122961k = 2, m122962mv = {1, 9, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: wa3.f */
/* loaded from: classes7.dex */
public final class C79048f {
    @NotNull
    /* renamed from: a */
    public static final Modifier m248147a(@NotNull Modifier optionalClick, boolean z14, String str, C77024i c77024i, InterfaceC1966l0 interfaceC1966l0, InterfaceC0016l interfaceC0016l, Function0<Unit> function0, InterfaceC3048a interfaceC3048a, int i14, int i15) {
        InterfaceC0016l interfaceC0016l2;
        Intrinsics.checkNotNullParameter(optionalClick, "$this$optionalClick");
        interfaceC3048a.mo12271u(-1758620926);
        if ((i15 & 1) != 0) {
            z14 = true;
        }
        boolean z15 = z14;
        String str2 = (i15 & 2) != 0 ? null : str;
        C77024i c77024i2 = (i15 & 4) != 0 ? null : c77024i;
        InterfaceC1966l0 interfaceC1966l02 = (i15 & 8) != 0 ? null : interfaceC1966l0;
        if ((i15 & 16) != 0) {
            interfaceC3048a.mo12271u(490164247);
            Object objMo12199O = interfaceC3048a.mo12199O();
            if (objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = C0015k.m16a();
                interfaceC3048a.mo12187I(objMo12199O);
            }
            interfaceC3048a.mo12262r();
            interfaceC0016l2 = (InterfaceC0016l) objMo12199O;
        } else {
            interfaceC0016l2 = interfaceC0016l;
        }
        if (C3049b.m12463J()) {
            C3049b.m12472S(-1758620926, i14, -1, "com.expediagroup.egds.components.core.composables.modifiers.optionalClick (OptionalClickable.kt:60)");
        }
        if (function0 != null) {
            optionalClick = C2258n.m8468a(optionalClick, interfaceC0016l2, interfaceC1966l02, z15, str2, c77024i2, function0);
        }
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
        return optionalClick;
    }

    @NotNull
    /* renamed from: b */
    public static final Modifier m248148b(@NotNull Modifier optionalClickable, Function0<Unit> function0, Function0<Unit> function02, C77024i c77024i) {
        Intrinsics.checkNotNullParameter(optionalClickable, "$this$optionalClickable");
        return (function0 == null || function02 == null) ? function0 != null ? m248149c(optionalClickable, function0, c77024i) : optionalClickable : C2258n.m8475h(optionalClickable, false, null, c77024i, null, function02, null, function0, 43, null);
    }

    @NotNull
    /* renamed from: c */
    public static final Modifier m248149c(@NotNull Modifier optionalClickable, Function0<Unit> function0, C77024i c77024i) {
        Intrinsics.checkNotNullParameter(optionalClickable, "$this$optionalClickable");
        return function0 != null ? C2258n.m8475h(optionalClickable, false, null, c77024i, null, null, null, function0, 43, null) : optionalClickable;
    }

    /* renamed from: d */
    public static /* synthetic */ Modifier m248150d(Modifier modifier, Function0 function0, C77024i c77024i, int i14, Object obj) {
        if ((i14 & 2) != 0) {
            c77024i = null;
        }
        return m248149c(modifier, function0, c77024i);
    }
}
