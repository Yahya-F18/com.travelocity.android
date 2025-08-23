package ij2;

import androidx.compose.foundation.layout.C2043r1;
import androidx.compose.foundation.layout.C2049t1;
import androidx.compose.foundation.lazy.InterfaceC2082c;
import androidx.compose.p019ui.Modifier;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expediagroup.egds.components.core.composables.C18449p0;
import com.expediagroup.egds.tokens.C18518c;
import dd3.AbstractC21638a;
import dd3.EnumC21639b;
import dd3.EnumC21643f;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import p396l2.C42759h;
import p658v0.C76975c;

/* compiled from: VideoExperienceCarouselLoadingView.kt */
@Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: ij2.c */
/* loaded from: classes2.dex */
public final class C34762c {

    /* renamed from: a */
    @NotNull
    public static final C34762c f132136a = new C34762c();

    /* renamed from: b */
    @NotNull
    public static Function4<InterfaceC2082c, Integer, InterfaceC3048a, Integer, Unit> f132137b = C76975c.m241306c(-1478810736, false, a.f132138d);

    /* compiled from: VideoExperienceCarouselLoadingView.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: ij2.c$a */
    public static final class a implements Function4<InterfaceC2082c, Integer, InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public static final a f132138d = new a();

        /* renamed from: a */
        public final void m103554a(InterfaceC2082c items, int i14, InterfaceC3048a interfaceC3048a, int i15) {
            Intrinsics.checkNotNullParameter(items, "$this$items");
            if ((i15 & 129) == 128 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1478810736, i15, -1, "com.eg.shareduicomponents.oneGraphExperience.videoExperience.carousel.ComposableSingletons$VideoExperienceCarouselLoadingViewKt.lambda-1.<anonymous> (VideoExperienceCarouselLoadingView.kt:33)");
            }
            EnumC21643f enumC21643f = EnumC21643f.f74848f;
            EnumC21639b enumC21639b = EnumC21639b.f74831e;
            C18518c c18518c = C18518c.f60317a;
            int i16 = C18518c.f60318b;
            C18449p0.m46231a(enumC21643f, enumC21639b, new AbstractC21638a.SizeValue(C42759h.m134762p(c18518c.m48255S4(interfaceC3048a, i16) - c18518c.m48127C4(interfaceC3048a, i16)), C42759h.m134762p(c18518c.m48175I4(interfaceC3048a, i16) - c18518c.m48143E4(interfaceC3048a, i16)), null), interfaceC3048a, (AbstractC21638a.SizeValue.f74827c << 6) | 54, 0);
            C2049t1.m7612a(C2043r1.m7574i(Modifier.INSTANCE, c18518c.m48128C5(interfaceC3048a, i16)), interfaceC3048a, 0);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function4
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC2082c interfaceC2082c, Integer num, InterfaceC3048a interfaceC3048a, Integer num2) {
            m103554a(interfaceC2082c, num.intValue(), interfaceC3048a, num2.intValue());
            return Unit.f159932a;
        }
    }

    @NotNull
    /* renamed from: a */
    public final Function4<InterfaceC2082c, Integer, InterfaceC3048a, Integer, Unit> m103553a() {
        return f132137b;
    }
}
