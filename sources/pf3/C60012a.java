package pf3;

import android.content.Context;
import androidx.compose.p019ui.C3093f;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.draw.C3073a;
import androidx.compose.p019ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.egds.tokens.C18525j;
import kotlin.Metadata;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.C41123b;
import org.jetbrains.annotations.NotNull;

/* compiled from: Helpers.kt */
@Metadata(m122959d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0006\u001a%\u0010\u0005\u001a\u00020\u0000*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\b\b\u0002\u0010\u0004\u001a\u00020\u0003H\u0001¢\u0006\u0004\b\u0005\u0010\u0006\u001a\u000f\u0010\u0007\u001a\u00020\u0003H\u0001¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, m122960d2 = {"Landroidx/compose/ui/Modifier;", "", "enabled", "", "disabledOpacity", "b", "(Landroidx/compose/ui/Modifier;ZFLandroidx/compose/runtime/a;II)Landroidx/compose/ui/Modifier;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Landroidx/compose/runtime/a;I)F", "app-shell_travelocityRelease"}, m122961k = 2, m122962mv = {1, 9, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: pf3.a */
/* loaded from: classes6.dex */
public final class C60012a {

    /* compiled from: Helpers.kt */
    @Metadata(m122959d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000*\u00020\u0000H\u000b¢\u0006\u0004\b\u0001\u0010\u0002"}, m122960d2 = {"Landroidx/compose/ui/Modifier;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Landroidx/compose/ui/Modifier;Landroidx/compose/runtime/a;I)Landroidx/compose/ui/Modifier;"}, m122961k = 3, m122962mv = {1, 9, 0})
    /* renamed from: pf3.a$a */
    public static final class a extends Lambda implements Function3<Modifier, InterfaceC3048a, Integer, Modifier> {

        /* renamed from: d */
        public final /* synthetic */ boolean f238597d;

        /* renamed from: e */
        public final /* synthetic */ float f238598e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(boolean z14, float f14) {
            super(3);
            this.f238597d = z14;
            this.f238598e = f14;
        }

        @NotNull
        /* renamed from: a */
        public final Modifier m187450a(@NotNull Modifier composed, InterfaceC3048a interfaceC3048a, int i14) {
            Intrinsics.checkNotNullParameter(composed, "$this$composed");
            interfaceC3048a.mo12271u(1423194164);
            if (C3049b.m12463J()) {
                C3049b.m12472S(1423194164, i14, -1, "com.expediagroup.egds.components.util.resolveAlpha.<anonymous> (Helpers.kt:12)");
            }
            boolean z14 = this.f238597d;
            float f14 = this.f238598e;
            if (!z14) {
                composed = C3073a.m12816a(composed, f14);
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
            interfaceC3048a.mo12262r();
            return composed;
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Modifier invoke(Modifier modifier, InterfaceC3048a interfaceC3048a, Integer num) {
            return m187450a(modifier, interfaceC3048a, num.intValue());
        }
    }

    /* renamed from: a */
    public static final float m187448a(InterfaceC3048a interfaceC3048a, int i14) {
        interfaceC3048a.mo12271u(1180249838);
        if (C3049b.m12463J()) {
            C3049b.m12472S(1180249838, i14, -1, "com.expediagroup.egds.components.util.getSystemFontScale (Helpers.kt:18)");
        }
        float fM123968f = 1.0f;
        try {
            fM123968f = C41123b.m123968f(((Context) interfaceC3048a.mo12231e(AndroidCompositionLocals_androidKt.m14820g())).getResources().getConfiguration().fontScale, 1.0f);
        } catch (Exception unused) {
        }
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
        return fM123968f;
    }

    @NotNull
    /* renamed from: b */
    public static final Modifier m187449b(@NotNull Modifier modifier, boolean z14, float f14, InterfaceC3048a interfaceC3048a, int i14, int i15) {
        Intrinsics.checkNotNullParameter(modifier, "<this>");
        interfaceC3048a.mo12271u(-1073564564);
        if ((i15 & 2) != 0) {
            f14 = C18525j.f60330a.m48601i(interfaceC3048a, C18525j.f60331b);
        }
        if (C3049b.m12463J()) {
            C3049b.m12472S(-1073564564, i14, -1, "com.expediagroup.egds.components.util.resolveAlpha (Helpers.kt:11)");
        }
        Modifier modifierM12880c = C3093f.m12880c(modifier, null, new a(z14, f14), 1, null);
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
        return modifierM12880c;
    }
}
