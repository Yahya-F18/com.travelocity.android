package lm2;

import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import androidx.constraintlayout.compose.C3662g;
import androidx.constraintlayout.compose.ConstraintLayoutScope;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import p658v0.C76975c;

/* compiled from: GroupImage.kt */
@Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: lm2.a */
/* loaded from: classes2.dex */
public final class C44374a {

    /* renamed from: a */
    @NotNull
    public static final C44374a f178104a = new C44374a();

    /* renamed from: b */
    @NotNull
    public static Function4<ConstraintLayoutScope, C3662g, InterfaceC3048a, Integer, Unit> f178105b = C76975c.m241306c(287226831, false, a.f178106d);

    /* compiled from: GroupImage.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: lm2.a$a */
    public static final class a implements Function4<ConstraintLayoutScope, C3662g, InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public static final a f178106d = new a();

        /* renamed from: a */
        public final void m139725a(ConstraintLayoutScope constraintLayoutScope, C3662g it, InterfaceC3048a interfaceC3048a, int i14) {
            Intrinsics.checkNotNullParameter(constraintLayoutScope, "<this>");
            Intrinsics.checkNotNullParameter(it, "it");
            if ((i14 & 129) == 128 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(287226831, i14, -1, "com.eg.shareduicomponents.product.gallery.photoGalleryList.components.ComposableSingletons$GroupImageKt.lambda-1.<anonymous> (GroupImage.kt:44)");
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function4
        public /* bridge */ /* synthetic */ Unit invoke(ConstraintLayoutScope constraintLayoutScope, C3662g c3662g, InterfaceC3048a interfaceC3048a, Integer num) {
            m139725a(constraintLayoutScope, c3662g, interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    @NotNull
    /* renamed from: a */
    public final Function4<ConstraintLayoutScope, C3662g, InterfaceC3048a, Integer, Unit> m139724a() {
        return f178105b;
    }
}
