package vq1;

import android.app.Activity;
import android.content.Context;
import android.content.ContextWrapper;
import androidx.compose.foundation.layout.C1998d1;
import androidx.compose.p019ui.C3093f;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import androidx.fragment.app.FragmentActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.egds.tokens.C18518c;
import kotlin.Metadata;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import n93.C53876a;
import org.jetbrains.annotations.NotNull;
import p420m0.C45722a;
import rz2.C66903q;
import tz2.AbstractC74583o;
import w12.EnumC78671a;

/* compiled from: PageMarginModifier.kt */
@Metadata(m122959d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u0011\u0010\u0001\u001a\u00020\u0000*\u00020\u0000¢\u0006\u0004\b\u0001\u0010\u0002\u001a\u000f\u0010\u0004\u001a\u00020\u0003H\u0007¢\u0006\u0004\b\u0004\u0010\u0005\u001a\u0013\u0010\b\u001a\u00020\u0007*\u00020\u0006H\u0007¢\u0006\u0004\b\b\u0010\t\u001a\u0017\u0010\r\u001a\u0004\u0018\u00010\f2\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\r\u0010\u000e¨\u0006\u000f"}, m122960d2 = {"Landroidx/compose/ui/Modifier;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Landroidx/compose/ui/Modifier;)Landroidx/compose/ui/Modifier;", "Ll2/h;", "b", "(Landroidx/compose/runtime/a;I)F", "Landroid/app/Activity;", "Lm0/d;", "d", "(Landroid/app/Activity;Landroidx/compose/runtime/a;I)I", "Landroid/content/Context;", "incomingContext", "Landroidx/fragment/app/FragmentActivity;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Landroid/content/Context;)Landroidx/fragment/app/FragmentActivity;", "common_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: vq1.t */
/* loaded from: classes18.dex */
public final class C78237t {

    /* compiled from: PageMarginModifier.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: vq1.t$a */
    public static final class a implements Function3<Modifier, InterfaceC3048a, Integer, Modifier> {

        /* renamed from: d */
        public static final a f320521d = new a();

        /* renamed from: a */
        public final Modifier m245751a(Modifier composed, InterfaceC3048a interfaceC3048a, int i14) {
            Intrinsics.checkNotNullParameter(composed, "$this$composed");
            interfaceC3048a.mo12271u(-933034039);
            if (C3049b.m12463J()) {
                C3049b.m12472S(-933034039, i14, -1, "com.eg.shareduicomponents.common.composable.modifier.pageMarginModifier.<anonymous> (PageMarginModifier.kt:20)");
            }
            Modifier modifierThen = composed.then(C1998d1.m7350m(Modifier.INSTANCE, C78237t.m245748b(interfaceC3048a, 0), 0.0f, 2, null));
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
            interfaceC3048a.mo12262r();
            return modifierThen;
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Modifier invoke(Modifier modifier, InterfaceC3048a interfaceC3048a, Integer num) {
            return m245751a(modifier, interfaceC3048a, num.intValue());
        }
    }

    /* renamed from: a */
    public static final FragmentActivity m245747a(@NotNull Context incomingContext) {
        Intrinsics.checkNotNullParameter(incomingContext, "incomingContext");
        while (incomingContext instanceof ContextWrapper) {
            if (incomingContext instanceof FragmentActivity) {
                return (FragmentActivity) incomingContext;
            }
            incomingContext = ((ContextWrapper) incomingContext).getBaseContext();
        }
        return null;
    }

    /* renamed from: b */
    public static final float m245748b(InterfaceC3048a interfaceC3048a, int i14) {
        float fM48144E5;
        interfaceC3048a.mo12271u(-1859091944);
        if (C3049b.m12463J()) {
            C3049b.m12472S(-1859091944, i14, -1, "com.eg.shareduicomponents.common.composable.modifier.horizontalPageMargin (PageMarginModifier.kt:24)");
        }
        boolean zIsVariant1 = ((AbstractC74583o) interfaceC3048a.mo12231e(C66903q.m209714M())).resolveExperiment(EnumC78671a.f322443Q1.getId()).isVariant1();
        FragmentActivity fragmentActivityM245747a = m245747a((Context) interfaceC3048a.mo12231e(AndroidCompositionLocals_androidKt.m14820g()));
        if (!zIsVariant1 || fragmentActivityM245747a == null) {
            interfaceC3048a.mo12271u(953014051);
            fM48144E5 = C18518c.f60317a.m48144E5(interfaceC3048a, C18518c.f60318b);
            interfaceC3048a.mo12262r();
        } else {
            interfaceC3048a.mo12271u(-521405487);
            fM48144E5 = C53876a.m168814a(m245750d(fragmentActivityM245747a, interfaceC3048a, 0), interfaceC3048a, 0);
            interfaceC3048a.mo12262r();
        }
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
        return fM48144E5;
    }

    @NotNull
    /* renamed from: c */
    public static final Modifier m245749c(@NotNull Modifier modifier) {
        Intrinsics.checkNotNullParameter(modifier, "<this>");
        return C3093f.m12880c(modifier, null, a.f320521d, 1, null);
    }

    /* renamed from: d */
    public static final int m245750d(@NotNull Activity activity, InterfaceC3048a interfaceC3048a, int i14) {
        Intrinsics.checkNotNullParameter(activity, "<this>");
        interfaceC3048a.mo12271u(2021867492);
        if (C3049b.m12463J()) {
            C3049b.m12472S(2021867492, i14, -1, "com.eg.shareduicomponents.common.composable.modifier.windowWidthSize (PageMarginModifier.kt:40)");
        }
        int widthSizeClass = C45722a.m144029a(activity, interfaceC3048a, i14 & 14).getWidthSizeClass();
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
        return widthSizeClass;
    }
}
