package xt2;

import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.platform.C3519q2;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import ge.EgdsBasicOption;
import ge.EgdsBasicSelect;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.C53512x1;
import kotlin.C53513x2;
import kotlin.C75354a;
import kotlin.InterfaceC53449i1;
import kotlin.InterfaceC53450i2;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.C41063f;
import kotlin.collections.C41064g;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import qr1.C62963h;
import re.IconFragment;
import sb3.IconData;
import sb3.Option;

/* compiled from: SelectInput.kt */
@Metadata(m122959d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\u001a=\u0010\n\u001a\u00020\b2\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0014\u0010\t\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u0007\u0012\u0004\u0012\u00020\b0\u0006H\u0007¢\u0006\u0004\b\n\u0010\u000b¨\u0006\f"}, m122960d2 = {"Lge/v0;", "data", "", "fallbackIcon", "", "testTag", "Lkotlin/Function1;", "Lge/c0;", "", "onDataChanged", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Lge/v0;ILjava/lang/String;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;I)V", "trips_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: xt2.c */
/* loaded from: classes2.dex */
public final class C83973c {
    /* renamed from: c */
    public static final void m264299c(@NotNull final EgdsBasicSelect data, final int i14, @NotNull final String testTag, @NotNull final Function1<? super EgdsBasicOption, Unit> onDataChanged, InterfaceC3048a interfaceC3048a, final int i15) {
        int i16;
        InterfaceC3048a interfaceC3048a2;
        IconFragment iconFragment;
        int i17;
        String label;
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(testTag, "testTag");
        Intrinsics.checkNotNullParameter(onDataChanged, "onDataChanged");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-2125973393);
        int i18 = (i15 & 6) == 0 ? (interfaceC3048aMo12172C.mo12203Q(data) ? 4 : 2) | i15 : i15;
        if ((i15 & 48) == 0) {
            i16 = i14;
            i18 |= interfaceC3048aMo12172C.mo12283y(i16) ? 32 : 16;
        } else {
            i16 = i14;
        }
        if ((i15 & 384) == 0) {
            i18 |= interfaceC3048aMo12172C.mo12268t(testTag) ? 256 : 128;
        }
        if ((i15 & 3072) == 0) {
            i18 |= interfaceC3048aMo12172C.mo12203Q(onDataChanged) ? 2048 : 1024;
        }
        if ((i18 & 1171) == 1170 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            interfaceC3048a2 = interfaceC3048aMo12172C;
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-2125973393, i18, -1, "com.eg.shareduicomponents.trips.common.selectInput.SelectInput (SelectInput.kt:21)");
            }
            interfaceC3048aMo12172C.mo12271u(1886811277);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            if (objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = C53513x2.m167685f(Boolean.FALSE, null, 2, null);
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            final InterfaceC53449i1 interfaceC53449i1 = (InterfaceC53449i1) objMo12199O;
            interfaceC3048aMo12172C.mo12262r();
            List<EgdsBasicSelect.Option> listM88343g = data.m88343g();
            ArrayList arrayList = new ArrayList(C41064g.m123540y(listM88343g, 10));
            int i19 = 0;
            for (Object obj : listM88343g) {
                int i24 = i19 + 1;
                if (i19 < 0) {
                    C41063f.m123537x();
                }
                EgdsBasicOption egdsBasicOption = ((EgdsBasicSelect.Option) obj).getEgdsBasicOption();
                if (egdsBasicOption == null || (label = egdsBasicOption.getLabel()) == null) {
                    label = "";
                }
                arrayList.add(new Option(label, String.valueOf(i19)));
                i19 = i24;
            }
            interfaceC3048aMo12172C.mo12271u(1886817378);
            Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
            if (objMo12199O2 == InterfaceC3048a.INSTANCE.m12453a()) {
                Iterator<EgdsBasicSelect.Option> it = data.m88343g().iterator();
                int i25 = 0;
                while (true) {
                    if (!it.hasNext()) {
                        i17 = -1;
                        break;
                    }
                    EgdsBasicOption egdsBasicOption2 = it.next().getEgdsBasicOption();
                    if (egdsBasicOption2 != null ? Intrinsics.m123810e(egdsBasicOption2.getSelected(), Boolean.TRUE) : false) {
                        i17 = i25;
                        break;
                    }
                    i25++;
                }
                Option option = (Option) CollectionsKt.m123365x0(arrayList, i17);
                if (option == null) {
                    option = (Option) CollectionsKt.firstOrNull(arrayList);
                }
                objMo12199O2 = C53513x2.m167685f(option, null, 2, null);
                interfaceC3048aMo12172C.mo12187I(objMo12199O2);
            }
            final InterfaceC53449i1 interfaceC53449i12 = (InterfaceC53449i1) objMo12199O2;
            interfaceC3048aMo12172C.mo12262r();
            EgdsBasicSelect.Icon icon = data.getIcon();
            String token = (icon == null || (iconFragment = icon.getIconFragment()) == null) ? null : iconFragment.getToken();
            interfaceC3048aMo12172C.mo12271u(1886824660);
            Integer numM195972m = token != null ? C62963h.m195972m(token, "icon__", interfaceC3048aMo12172C, 48, 0) : null;
            interfaceC3048aMo12172C.mo12262r();
            int iIntValue = numM195972m != null ? numM195972m.intValue() : i16;
            String label2 = data.getLabel();
            IconData iconData = new IconData(iIntValue, null, null, 6, null);
            Option option2 = (Option) interfaceC53449i12.getValue();
            Modifier modifierM15206a = C3519q2.m15206a(Modifier.INSTANCE, testTag);
            interfaceC3048aMo12172C.mo12271u(1886832793);
            boolean zMo12203Q = interfaceC3048aMo12172C.mo12203Q(data) | ((i18 & 7168) == 2048);
            Object objMo12199O3 = interfaceC3048aMo12172C.mo12199O();
            if (zMo12203Q || objMo12199O3 == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O3 = new Function1() { // from class: xt2.a
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj2) {
                        return C83973c.m264300d(interfaceC53449i12, interfaceC53449i1, onDataChanged, data, (Option) obj2);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O3);
            }
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048a2 = interfaceC3048aMo12172C;
            C75354a.m236218b(arrayList, option2, (Function1) objMo12199O3, interfaceC53449i1, modifierM15206a, null, label2, null, iconData, false, null, false, false, null, interfaceC3048a2, (IconData.f272847d << 24) | 3072, 0, 16032);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048a2.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: xt2.b
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj2, Object obj3) {
                    return C83973c.m264301e(data, i14, testTag, onDataChanged, i15, (InterfaceC3048a) obj2, ((Integer) obj3).intValue());
                }
            });
        }
    }

    /* renamed from: d */
    public static final Unit m264300d(InterfaceC53449i1 interfaceC53449i1, InterfaceC53449i1 interfaceC53449i12, Function1 function1, EgdsBasicSelect egdsBasicSelect, Option it) {
        Intrinsics.checkNotNullParameter(it, "it");
        interfaceC53449i1.setValue(it);
        interfaceC53449i12.setValue(Boolean.FALSE);
        List<EgdsBasicSelect.Option> listM88343g = egdsBasicSelect.m88343g();
        Integer intOrNull = StringsKt.toIntOrNull(it.getIdentifier());
        function1.invoke(listM88343g.get(intOrNull != null ? intOrNull.intValue() : 0).getEgdsBasicOption());
        return Unit.f159932a;
    }

    /* renamed from: e */
    public static final Unit m264301e(EgdsBasicSelect egdsBasicSelect, int i14, String str, Function1 function1, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m264299c(egdsBasicSelect, i14, str, function1, interfaceC3048a, C53512x1.m167679a(i15 | 1));
        return Unit.f159932a;
    }
}
