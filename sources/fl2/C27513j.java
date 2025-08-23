package fl2;

import android.content.Context;
import android.content.res.Resources;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.p019ui.platform.C3519q2;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expediagroup.egds.components.core.composables.C18412c0;
import ge.EgdsOrderedList;
import ge.EgdsTextStandardListItem;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.C53512x1;
import kotlin.InterfaceC53450i2;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import oq1.C58215c;
import oq1.C58217e;
import org.jetbrains.annotations.NotNull;
import p587rx.AdditionalInformationPopoverListSection;
import p587rx.EgdsPriceUnorderedList;
import s72.C68028d;
import uc3.AbstractC75458j;
import uc3.EGDSListAttributes;

/* compiled from: AdditionalInformationPopoverListSection.kt */
@Metadata(m122959d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\u001a!\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0001\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u0002H\u0007¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, m122960d2 = {"Lrx/s7;", "data", "Landroidx/compose/ui/Modifier;", "modifier", "", "b", "(Lrx/s7;Landroidx/compose/ui/Modifier;Landroidx/compose/runtime/a;II)V", "pricing_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: fl2.j */
/* loaded from: classes2.dex */
public final class C27513j {
    /* renamed from: b */
    public static final void m81850b(@NotNull final AdditionalInformationPopoverListSection data, final Modifier modifier, InterfaceC3048a interfaceC3048a, final int i14, final int i15) throws Resources.NotFoundException {
        int i16;
        Intrinsics.checkNotNullParameter(data, "data");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-672189232);
        if ((i15 & 1) != 0) {
            i16 = i14 | 6;
        } else if ((i14 & 6) == 0) {
            i16 = (interfaceC3048aMo12172C.mo12203Q(data) ? 4 : 2) | i14;
        } else {
            i16 = i14;
        }
        int i17 = i15 & 2;
        if (i17 != 0) {
            i16 |= 48;
        } else if ((i14 & 48) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12268t(modifier) ? 32 : 16;
        }
        if ((i16 & 19) == 18 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (i17 != 0) {
                modifier = Modifier.INSTANCE;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-672189232, i16, -1, "com.eg.shareduicomponents.pricedetails.popover.AdditionalInformationPopoverListSection (AdditionalInformationPopoverListSection.kt:19)");
            }
            EgdsOrderedList egdsOrderedList = data.getContent().getEgdsOrderedList();
            interfaceC3048aMo12172C.mo12271u(-698413019);
            if (egdsOrderedList != null) {
                EgdsOrderedList egdsOrderedList2 = data.getContent().getEgdsOrderedList();
                Intrinsics.m123812g(egdsOrderedList2);
                C58217e.m182119b(egdsOrderedList2, C3519q2.m15206a(modifier, "egdsOrderedList"), interfaceC3048aMo12172C, 0, 0);
                Unit unit = Unit.f159932a;
            }
            interfaceC3048aMo12172C.mo12262r();
            EgdsPriceUnorderedList egdsPriceUnorderedList = data.getContent().getEgdsPriceUnorderedList();
            if (egdsPriceUnorderedList != null) {
                Context context = (Context) interfaceC3048aMo12172C.mo12231e(AndroidCompositionLocals_androidKt.m14820g());
                ArrayList arrayList = new ArrayList();
                Iterator<T> it = egdsPriceUnorderedList.m208675a().iterator();
                while (it.hasNext()) {
                    EgdsTextStandardListItem egdsTextStandardListItem = ((EgdsPriceUnorderedList.ListItem) it.next()).getEgdsTextStandardListItem();
                    if (egdsTextStandardListItem != null) {
                        arrayList.addAll(C58215c.m182115a(egdsTextStandardListItem, context));
                    }
                }
                C18412c0.m45797c(new EGDSListAttributes(C68028d.m213498b(egdsPriceUnorderedList.getSize()), new AbstractC75458j.d(arrayList)), C3519q2.m15206a(modifier, "egdsUnorderedList"), interfaceC3048aMo12172C, 0, 0);
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: fl2.i
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C27513j.m81851c(data, modifier, i14, i15, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: c */
    public static final Unit m81851c(AdditionalInformationPopoverListSection additionalInformationPopoverListSection, Modifier modifier, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) throws Resources.NotFoundException {
        m81850b(additionalInformationPopoverListSection, modifier, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }
}
