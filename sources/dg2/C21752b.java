package dg2;

import androidx.compose.foundation.layout.C2043r1;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.platform.C3519q2;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expediagroup.egds.components.core.composables.C18399a0;
import com.expediagroup.egds.components.core.composables.C18465v0;
import com.expediagroup.egds.components.core.composables.EGDSButtonKt;
import hq1.C32718a;
import ke.Image;
import kotlin.C53512x1;
import kotlin.InterfaceC53450i2;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import md3.AbstractC52073a;
import md3.EnumC52076d;
import org.jetbrains.annotations.NotNull;
import p497oy.LodgingCardShoppingButton;
import p519pv.PriceDisplayChangeOnboardingContent;
import qc3.AbstractC62205g;
import qc3.AbstractC62206h;
import qc3.EnumC62199a;
import qc3.EnumC62201c;
import xb3.AbstractC82441k;
import xb3.EnumC82438h;

/* compiled from: PriceDisplayMessageBottomSheet.kt */
@Metadata(m122959d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\u001a%\u0010\u0005\u001a\u00020\u00032\u0006\u0010\u0001\u001a\u00020\u00002\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H\u0007¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, m122960d2 = {"Lpv/p0;", "content", "Lkotlin/Function0;", "", "onClick", "b", "(Lpv/p0;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/a;I)V", "lodging_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: dg2.b */
/* loaded from: classes19.dex */
public final class C21752b {
    /* renamed from: b */
    public static final void m63870b(@NotNull final PriceDisplayChangeOnboardingContent content, @NotNull Function0<Unit> function0, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        LodgingCardShoppingButton lodgingCardShoppingButton;
        Image image;
        Image image2;
        final Function0<Unit> onClick = function0;
        Intrinsics.checkNotNullParameter(content, "content");
        Intrinsics.checkNotNullParameter(onClick, "onClick");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(443338375);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(content) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(onClick) ? 32 : 16;
        }
        int i16 = i15;
        if ((i16 & 19) == 18 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(443338375, i16, -1, "com.eg.shareduicomponents.lodging.propertydetails.priceDisplayMessage.PriceDisplayOnboardingContent (PriceDisplayMessageBottomSheet.kt:36)");
            }
            C18465v0.m46468a(String.valueOf(content.getTitle()), new AbstractC52073a.f(EnumC52076d.f208150g, null, 0, null, 14, null), null, 0, 0, null, interfaceC3048aMo12172C, AbstractC52073a.f.f208130f << 3, 60);
            PriceDisplayChangeOnboardingContent.Image image3 = content.getImage();
            String strM120543g = (image3 == null || (image2 = image3.getImage()) == null) ? null : image2.m120543g();
            if (strM120543g == null) {
                strM120543g = "";
            }
            AbstractC62206h.Remote remote = new AbstractC62206h.Remote(strM120543g, false, null, false, 14, null);
            AbstractC62205g.FillMaxWidth fillMaxWidth = new AbstractC62205g.FillMaxWidth(0.0f, 1, null);
            PriceDisplayChangeOnboardingContent.Image image4 = content.getImage();
            EnumC62199a enumC62199aM96931e = C32718a.m96931e((image4 == null || (image = image4.getImage()) == null) ? null : image.m120540d(), null, 1, null);
            EnumC62201c enumC62201c = EnumC62201c.f247586d;
            Modifier.Companion companion = Modifier.INSTANCE;
            C18399a0.m45666b(remote, C3519q2.m15206a(companion, "Price Display Bottom Sheet Image Tag"), null, fillMaxWidth, enumC62199aM96931e, null, enumC62201c, 0, false, null, null, null, null, interfaceC3048aMo12172C, 1572912, 0, 8100);
            C18465v0.m46468a(String.valueOf(content.getDisclaimer()), new AbstractC52073a.c(null, null, 0, null, 15, null), null, 0, 0, null, interfaceC3048aMo12172C, AbstractC52073a.c.f208127f << 3, 60);
            AbstractC82441k.Primary primary = new AbstractC82441k.Primary(EnumC82438h.f340254h);
            PriceDisplayChangeOnboardingContent.Button button = content.getButton();
            onClick = function0;
            EGDSButtonKt.m45618g(primary, onClick, C3519q2.m15206a(C2043r1.m7573h(companion, 0.0f, 1, null), "Price Display Bottom Sheet Button Tag"), null, (button == null || (lodgingCardShoppingButton = button.getLodgingCardShoppingButton()) == null) ? null : lodgingCardShoppingButton.getPrimary(), null, false, false, false, null, interfaceC3048aMo12172C, (i16 & 112) | 390, 1000);
            interfaceC3048aMo12172C = interfaceC3048aMo12172C;
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: dg2.a
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C21752b.m63871c(content, onClick, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: c */
    public static final Unit m63871c(PriceDisplayChangeOnboardingContent priceDisplayChangeOnboardingContent, Function0 function0, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m63870b(priceDisplayChangeOnboardingContent, function0, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }
}
