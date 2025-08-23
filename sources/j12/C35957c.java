package j12;

import androidx.compose.foundation.layout.C2043r1;
import androidx.compose.foundation.layout.InterfaceC2021k;
import androidx.compose.p019ui.InterfaceC3070c;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.platform.C3519q2;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expediagroup.egds.tokens.C18518c;
import i12.EGMagazineData;
import kotlin.C53512x1;
import kotlin.InterfaceC53450i2;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.Intrinsics;
import ma3.C46540c;
import na3.AbstractC53901a;
import na3.CarouselFreeScrollItemSpacingStyle;
import na3.CarouselFreeScrollPeekStyle;
import na3.CarouselFreeScrollVisibleItemStyle;
import org.jetbrains.annotations.NotNull;
import p658v0.C76975c;

/* compiled from: EGMagazineCarousel.kt */
@Metadata(m122959d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\u001a:\u0010\t\u001a\u00020\u00072\u0006\u0010\u0001\u001a\u00020\u00002!\u0010\b\u001a\u001d\u0012\u0013\u0012\u00110\u0003¢\u0006\f\b\u0004\u0012\b\b\u0005\u0012\u0004\b\b(\u0006\u0012\u0004\u0012\u00020\u00070\u0002H\u0001¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, m122960d2 = {"Li12/c;", "data", "Lkotlin/Function1;", "", "Lkotlin/ParameterName;", "name", "url", "", "onAction", "b", "(Li12/c;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;I)V", "engagement_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: j12.c */
/* loaded from: classes19.dex */
public final class C35957c {

    /* compiled from: EGMagazineCarousel.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: j12.c$a */
    public static final class a implements Function4<InterfaceC2021k, Integer, InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ EGMagazineData f137807d;

        /* renamed from: e */
        public final /* synthetic */ Function1<String, Unit> f137808e;

        /* JADX WARN: Multi-variable type inference failed */
        public a(EGMagazineData eGMagazineData, Function1<? super String, Unit> function1) {
            this.f137807d = eGMagazineData;
            this.f137808e = function1;
        }

        /* renamed from: a */
        public final void m107634a(InterfaceC2021k EGDSCarousel, int i14, InterfaceC3048a interfaceC3048a, int i15) {
            Intrinsics.checkNotNullParameter(EGDSCarousel, "$this$EGDSCarousel");
            if ((i15 & 48) == 0) {
                i15 |= interfaceC3048a.mo12283y(i14) ? 32 : 16;
            }
            if ((i15 & 145) == 144 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-272248350, i15, -1, "com.eg.shareduicomponents.engagement.magazine.ui.EGMagazineCarousel.<anonymous> (EGMagazineCarousel.kt:38)");
            }
            C35984s.m107664C(this.f137807d.m99382b().get(i14), this.f137808e, interfaceC3048a, 0);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function4
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC2021k interfaceC2021k, Integer num, InterfaceC3048a interfaceC3048a, Integer num2) {
            m107634a(interfaceC2021k, num.intValue(), interfaceC3048a, num2.intValue());
            return Unit.f159932a;
        }
    }

    /* renamed from: b */
    public static final void m107632b(@NotNull final EGMagazineData data, @NotNull final Function1<? super String, Unit> onAction, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        InterfaceC3048a interfaceC3048a2;
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(onAction, "onAction");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(161617068);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(data) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(onAction) ? 32 : 16;
        }
        if ((i15 & 19) == 18 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            interfaceC3048a2 = interfaceC3048aMo12172C;
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(161617068, i15, -1, "com.eg.shareduicomponents.engagement.magazine.ui.EGMagazineCarousel (EGMagazineCarousel.kt:20)");
            }
            Modifier modifierM15206a = C3519q2.m15206a(C2043r1.m7573h(Modifier.INSTANCE, 0.0f, 1, null), "EgMagazineCarousel");
            int size = data.m99382b().size();
            CarouselFreeScrollVisibleItemStyle carouselFreeScrollVisibleItemStyle = new CarouselFreeScrollVisibleItemStyle(1, 1, 3);
            InterfaceC3070c.c cVarM12809l = InterfaceC3070c.INSTANCE.m12809l();
            C18518c c18518c = C18518c.f60317a;
            int i16 = C18518c.f60318b;
            interfaceC3048a2 = interfaceC3048aMo12172C;
            C46540c.m146583h(size, modifierM15206a, cVarM12809l, null, new CarouselFreeScrollItemSpacingStyle(c18518c.m48128C5(interfaceC3048aMo12172C, i16), null), carouselFreeScrollVisibleItemStyle, new CarouselFreeScrollPeekStyle(c18518c.m48493w5(interfaceC3048aMo12172C, i16), null), new AbstractC53901a.a(c18518c.m48144E5(interfaceC3048aMo12172C, i16), null), null, false, false, null, null, null, null, C76975c.m241308e(-272248350, true, new a(data, onAction), interfaceC3048aMo12172C, 54), interfaceC3048a2, (CarouselFreeScrollItemSpacingStyle.f216060d << 12) | 432 | (CarouselFreeScrollVisibleItemStyle.f216068d << 15) | (CarouselFreeScrollPeekStyle.f216064d << 18) | (AbstractC53901a.a.f216054e << 21), 196608, 32520);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048a2.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: j12.b
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C35957c.m107633c(data, onAction, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: c */
    public static final Unit m107633c(EGMagazineData eGMagazineData, Function1 function1, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m107632b(eGMagazineData, function1, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }
}
