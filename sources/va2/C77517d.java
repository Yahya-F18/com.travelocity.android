package va2;

import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.draw.C3082j;
import androidx.compose.p019ui.graphics.AbstractC3154b0;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.egds.tokens.C18515R;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import p226f1.InterfaceC26241c;
import p226f1.InterfaceC26244f;
import ra2.C63914b;
import ra2.GradientColorStops;

/* compiled from: Scrims.kt */
@Metadata(m122959d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a-\u0010\u0007\u001a\u00020\u0000*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\b\u001a\u000f\u0010\n\u001a\u00020\tH\u0007¢\u0006\u0004\b\n\u0010\u000b\u001a\u000f\u0010\f\u001a\u00020\tH\u0007¢\u0006\u0004\b\f\u0010\u000b¨\u0006\r"}, m122960d2 = {"Landroidx/compose/ui/Modifier;", "Landroidx/compose/ui/graphics/b0;", "brush", "", "alpha", "Landroidx/compose/ui/graphics/w;", "blendMode", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Landroidx/compose/ui/Modifier;Landroidx/compose/ui/graphics/b0;FI)Landroidx/compose/ui/Modifier;", "Lra2/a;", "b", "(Landroidx/compose/runtime/a;I)Lra2/a;", PhoneLaunchActivity.TAG, "common_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: va2.d */
/* loaded from: classes19.dex */
public final class C77517d {
    @NotNull
    /* renamed from: b */
    public static final GradientColorStops m243245b(InterfaceC3048a interfaceC3048a, int i14) {
        interfaceC3048a.mo12271u(-1146500443);
        if (C3049b.m12463J()) {
            C3049b.m12472S(-1146500443, i14, -1, "com.eg.shareduicomponents.internal.composables.scrim.bottomScrimColorStops (Scrims.kt:22)");
        }
        GradientColorStops c63913aM198790a = C63914b.m198790a(C18515R.array.scrim__bottom__gradient_colors, C18515R.array.scrim__bottom__gradient_stops, interfaceC3048a, 0);
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
        return c63913aM198790a;
    }

    @NotNull
    /* renamed from: c */
    public static final Modifier m243246c(@NotNull Modifier scrim, @NotNull final AbstractC3154b0 brush, final float f14, final int i14) {
        Intrinsics.checkNotNullParameter(scrim, "$this$scrim");
        Intrinsics.checkNotNullParameter(brush, "brush");
        return C3082j.m12849d(scrim, new Function1() { // from class: va2.c
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return C77517d.m243248e(brush, f14, i14, (InterfaceC26241c) obj);
            }
        });
    }

    /* renamed from: d */
    public static /* synthetic */ Modifier m243247d(Modifier modifier, AbstractC3154b0 abstractC3154b0, float f14, int i14, int i15, Object obj) {
        if ((i15 & 2) != 0) {
            f14 = 1.0f;
        }
        if ((i15 & 4) != 0) {
            i14 = InterfaceC26244f.INSTANCE.m77896a();
        }
        return m243246c(modifier, abstractC3154b0, f14, i14);
    }

    /* renamed from: e */
    public static final Unit m243248e(AbstractC3154b0 abstractC3154b0, float f14, int i14, InterfaceC26241c drawWithContent) {
        Intrinsics.checkNotNullParameter(drawWithContent, "$this$drawWithContent");
        drawWithContent.mo77875z0();
        InterfaceC26244f.m77878K0(drawWithContent, abstractC3154b0, 0L, 0L, f14, null, null, i14, 54, null);
        return Unit.f159932a;
    }

    @NotNull
    /* renamed from: f */
    public static final GradientColorStops m243249f(InterfaceC3048a interfaceC3048a, int i14) {
        interfaceC3048a.mo12271u(2090046487);
        if (C3049b.m12463J()) {
            C3049b.m12472S(2090046487, i14, -1, "com.eg.shareduicomponents.internal.composables.scrim.topScrimColorStops (Scrims.kt:30)");
        }
        GradientColorStops c63913aM198790a = C63914b.m198790a(C18515R.array.gradient__2_colors, C18515R.array.gradient__1_stops, interfaceC3048a, 0);
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
        return c63913aM198790a;
    }
}
