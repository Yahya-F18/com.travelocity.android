package iy1;

import androidx.compose.foundation.layout.InterfaceC2021k;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expediagroup.egds.components.core.composables.C18449p0;
import dd3.AbstractC21638a;
import dd3.EnumC21639b;
import dd3.EnumC21643f;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import p658v0.C76975c;

/* compiled from: TravelShopLoading.kt */
@Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: iy1.b */
/* loaded from: classes18.dex */
public final class C35754b {

    /* renamed from: a */
    @NotNull
    public static final C35754b f136864a = new C35754b();

    /* renamed from: b */
    @NotNull
    public static Function4<InterfaceC2021k, Integer, InterfaceC3048a, Integer, Unit> f136865b = C76975c.m241306c(337422296, false, a.f136866d);

    /* compiled from: TravelShopLoading.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: iy1.b$a */
    public static final class a implements Function4<InterfaceC2021k, Integer, InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public static final a f136866d = new a();

        /* renamed from: a */
        public final void m106952a(InterfaceC2021k EGDSCarousel, int i14, InterfaceC3048a interfaceC3048a, int i15) {
            Intrinsics.checkNotNullParameter(EGDSCarousel, "$this$EGDSCarousel");
            if ((i15 & 129) == 128 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(337422296, i15, -1, "com.eg.shareduicomponents.destination.collections.entrypoint.ComposableSingletons$TravelShopLoadingKt.lambda-1.<anonymous> (TravelShopLoading.kt:102)");
            }
            C18449p0.m46231a(EnumC21643f.f74848f, EnumC21639b.f74831e, new AbstractC21638a.FillMaximumSize(0.0f, 1, null), interfaceC3048a, (AbstractC21638a.FillMaximumSize.f74825b << 6) | 54, 0);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function4
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC2021k interfaceC2021k, Integer num, InterfaceC3048a interfaceC3048a, Integer num2) {
            m106952a(interfaceC2021k, num.intValue(), interfaceC3048a, num2.intValue());
            return Unit.f159932a;
        }
    }

    @NotNull
    /* renamed from: a */
    public final Function4<InterfaceC2021k, Integer, InterfaceC3048a, Integer, Unit> m106951a() {
        return f136865b;
    }
}
