package hv1;

import androidx.compose.foundation.layout.C2043r1;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.platform.C3519q2;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expedia.productdetails.navigation.ProductDetailsNavigationKt;
import com.expediagroup.egds.components.core.composables.C18399a0;
import db3.C21575f;
import fd3.EnumC27031b;
import ke.Image;
import kotlin.C53512x1;
import kotlin.InterfaceC53450i2;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import p396l2.C42759h;
import p658v0.C76975c;
import qc3.AbstractC62205g;
import qc3.AbstractC62206h;
import qc3.EnumC62199a;
import qc3.EnumC62201c;
import su1.C69763j0;
import su1.C69811z0;
import va3.C77519b;

/* compiled from: RewardsActivityCardHeader.kt */
@Metadata(m122959d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\u001a!\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0002H\u0001¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, m122960d2 = {"Landroidx/compose/ui/Modifier;", "modifier", "Lke/c2;", ProductDetailsNavigationKt.PRODUCT_DETAILS_IMAGE_ARG, "", "b", "(Landroidx/compose/ui/Modifier;Lke/c2;Landroidx/compose/runtime/a;II)V", "credit-card_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: hv1.d */
/* loaded from: classes18.dex */
public final class C33138d {

    /* compiled from: RewardsActivityCardHeader.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: hv1.d$a */
    public static final class a implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ Modifier f124877d;

        /* renamed from: e */
        public final /* synthetic */ Image f124878e;

        /* compiled from: RewardsActivityCardHeader.kt */
        @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
        @SourceDebugExtension
        /* renamed from: hv1.d$a$a, reason: collision with other inner class name */
        public static final class C89769a implements Function2<InterfaceC3048a, Integer, Unit> {

            /* renamed from: d */
            public final /* synthetic */ Image f124879d;

            public C89769a(Image image) {
                this.f124879d = image;
            }

            /* renamed from: a */
            public final void m98242a(InterfaceC3048a interfaceC3048a, int i14) {
                if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                    interfaceC3048a.mo12256p();
                    return;
                }
                if (C3049b.m12463J()) {
                    C3049b.m12472S(1387342465, i14, -1, "com.eg.shareduicomponents.creditcard.presentation.composables.rewards.activity.common.RewardsActivityCardHeader.<anonymous>.<anonymous> (RewardsActivityCardHeader.kt:37)");
                }
                C18399a0.m45666b(new AbstractC62206h.Remote(this.f124879d.m120543g(), true, null, false, 12, null), C2043r1.m7574i(C3519q2.m15206a(C2043r1.m7571f(Modifier.INSTANCE, 0.0f, 1, null), "rewardsActivityCardImage"), C42759h.m134762p(138)), this.f124879d.m120541e(), new AbstractC62205g.FillMaximumSize(0.0f, 1, null), EnumC62199a.f247576m, null, EnumC62201c.f247586d, 0, false, null, null, null, null, interfaceC3048a, 1597488, 0, 8096);
                if (C3049b.m12463J()) {
                    C3049b.m12471R();
                }
            }

            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
                m98242a(interfaceC3048a, num.intValue());
                return Unit.f159932a;
            }
        }

        public a(Modifier modifier, Image image) {
            this.f124877d = modifier;
            this.f124878e = image;
        }

        /* renamed from: a */
        public final void m98241a(InterfaceC3048a interfaceC3048a, int i14) {
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(294531439, i14, -1, "com.eg.shareduicomponents.creditcard.presentation.composables.rewards.activity.common.RewardsActivityCardHeader.<anonymous> (RewardsActivityCardHeader.kt:30)");
            }
            C77519b.m243252a(C69763j0.m217833a(interfaceC3048a, 0), EnumC27031b.f99097d, C2043r1.m7574i(C2043r1.m7573h(this.f124877d, 0.0f, 1, null), C42759h.m134762p(186)), null, null, null, C76975c.m241308e(1387342465, true, new C89769a(this.f124878e), interfaceC3048a, 54), interfaceC3048a, 1572912, 56);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            m98241a(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* renamed from: b */
    public static final void m98239b(final Modifier modifier, @NotNull final Image image, InterfaceC3048a interfaceC3048a, final int i14, final int i15) {
        int i16;
        Intrinsics.checkNotNullParameter(image, "image");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(1737044131);
        int i17 = i15 & 1;
        if (i17 != 0) {
            i16 = i14 | 6;
        } else if ((i14 & 6) == 0) {
            i16 = (interfaceC3048aMo12172C.mo12268t(modifier) ? 4 : 2) | i14;
        } else {
            i16 = i14;
        }
        if ((i15 & 2) != 0) {
            i16 |= 48;
        } else if ((i14 & 48) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12203Q(image) ? 32 : 16;
        }
        if ((i16 & 19) == 18 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (i17 != 0) {
                modifier = Modifier.INSTANCE;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(1737044131, i16, -1, "com.eg.shareduicomponents.creditcard.presentation.composables.rewards.activity.common.RewardsActivityCardHeader (RewardsActivityCardHeader.kt:28)");
            }
            C21575f.m63405d(C69811z0.m217926a(interfaceC3048aMo12172C, 0), C76975c.m241308e(294531439, true, new a(modifier, image), interfaceC3048aMo12172C, 54), interfaceC3048aMo12172C, 48, 0);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: hv1.c
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C33138d.m98240c(modifier, image, i14, i15, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: c */
    public static final Unit m98240c(Modifier modifier, Image image, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m98239b(modifier, image, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }
}
