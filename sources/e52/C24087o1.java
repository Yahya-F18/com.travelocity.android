package e52;

import android.content.res.Resources;
import androidx.compose.foundation.layout.C1998d1;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.platform.C3519q2;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expediagroup.egds.components.core.composables.C18412c0;
import com.expediagroup.egds.tokens.C18518c;
import com.expediagroup.p150ui.platform.mojo.protocol.model.ModuleResponse;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.C53512x1;
import kotlin.InterfaceC53450i2;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import p415lq.DialogBulletedList;
import p415lq.PriceDropProtectionDialogContent;
import p415lq.TextStandardListItem;
import p659v1.InterfaceC77038w;
import p760y0.SnapshotStateMap;
import uc3.AbstractC75457i;
import uc3.AbstractC75458j;
import uc3.EGDSListAttributes;
import uc3.EGDSListItem;

/* compiled from: FlightsPriceDropProtectionDialogDrawer.kt */
@Metadata(m122959d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u001aE\u0010\u000b\u001a\u00020\n2\b\b\u0002\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00042\u0016\b\u0002\u0010\t\u001a\u0010\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b\u0018\u00010\u0006H\u0007¢\u0006\u0004\b\u000b\u0010\f\u001a\u0017\u0010\u000f\u001a\u00020\n2\u0006\u0010\u000e\u001a\u00020\rH\u0001¢\u0006\u0004\b\u000f\u0010\u0010\u001a\u001d\u0010\u0015\u001a\u00020\u00142\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00120\u0011H\u0002¢\u0006\u0004\b\u0015\u0010\u0016¨\u0006\u0017"}, m122960d2 = {"Landroidx/compose/ui/Modifier;", "modifier", "Llq/ng;", ModuleResponse.JSON_PROPERTY_ELEMENT, "Le52/h;", "actionHandler", "Ly0/x;", "", "", "dialogState", "", PhoneLaunchActivity.TAG, "(Landroidx/compose/ui/Modifier;Llq/ng;Le52/h;Ly0/x;Landroidx/compose/runtime/a;II)V", "Llq/s;", "data", "d", "(Llq/s;Landroidx/compose/runtime/a;I)V", "", "Llq/s$a;", "list", "Luc3/j;", "i", "(Ljava/util/List;)Luc3/j;", "flights_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: e52.o1 */
/* loaded from: classes19.dex */
public final class C24087o1 {
    /* renamed from: d */
    public static final void m70985d(@NotNull final DialogBulletedList data, InterfaceC3048a interfaceC3048a, final int i14) throws Resources.NotFoundException {
        int i15;
        Intrinsics.checkNotNullParameter(data, "data");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-631743127);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(data) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i15 & 3) == 2 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-631743127, i15, -1, "com.eg.shareduicomponents.flights.internal.DialogBulletedList (FlightsPriceDropProtectionDialogDrawer.kt:94)");
            }
            List<DialogBulletedList.ListItem> listM141649a = data.m141649a();
            interfaceC3048aMo12172C.mo12271u(643433793);
            boolean zMo12268t = interfaceC3048aMo12172C.mo12268t(listM141649a);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            if (zMo12268t || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = m70990i(data.m141649a());
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            interfaceC3048aMo12172C.mo12262r();
            C18412c0.m45797c(new EGDSListAttributes(new AbstractC75457i.List1(false, 1, null), (AbstractC75458j) objMo12199O), C3519q2.m15206a(C1998d1.m7352o(Modifier.INSTANCE, 0.0f, C18518c.f60317a.m48128C5(interfaceC3048aMo12172C, C18518c.f60318b), 0.0f, 0.0f, 13, null), "flightsDialogBulletedList"), interfaceC3048aMo12172C, 0, 0);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: e52.n1
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C24087o1.m70986e(data, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: e */
    public static final Unit m70986e(DialogBulletedList dialogBulletedList, int i14, InterfaceC3048a interfaceC3048a, int i15) throws Resources.NotFoundException {
        m70985d(dialogBulletedList, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:103:0x0243  */
    /* JADX WARN: Removed duplicated region for block: B:105:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0066  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x006b  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0083  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x0092  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x0094  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x0097  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x009b  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x009e  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x00a2  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x00a5  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x00ad  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x00c0  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x0145  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x017b  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x01a8  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x01bd  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x01c1  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x01f4  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x01f7  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x0236  */
    /* renamed from: f */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m70987f(androidx.compose.p019ui.Modifier r33, @org.jetbrains.annotations.NotNull final p415lq.PriceDropProtectionDialogContent r34, e52.C24064h r35, p760y0.SnapshotStateMap<java.lang.String, java.lang.Boolean> r36, androidx.compose.runtime.InterfaceC3048a r37, final int r38, final int r39) throws android.content.res.Resources.NotFoundException {
        /*
            Method dump skipped, instructions count: 590
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: e52.C24087o1.m70987f(androidx.compose.ui.Modifier, lq.ng, e52.h, y0.x, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: g */
    public static final Unit m70988g(InterfaceC77038w clearAndSetSemantics) {
        Intrinsics.checkNotNullParameter(clearAndSetSemantics, "$this$clearAndSetSemantics");
        return Unit.f159932a;
    }

    /* renamed from: h */
    public static final Unit m70989h(Modifier modifier, PriceDropProtectionDialogContent priceDropProtectionDialogContent, C24064h c24064h, SnapshotStateMap snapshotStateMap, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) throws Resources.NotFoundException {
        m70987f(modifier, priceDropProtectionDialogContent, c24064h, snapshotStateMap, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: i */
    public static final AbstractC75458j m70990i(List<DialogBulletedList.ListItem> list) {
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            TextStandardListItem textStandardListItem = ((DialogBulletedList.ListItem) it.next()).getTextListItem().getTextStandardListItem();
            String text = textStandardListItem != null ? textStandardListItem.getText() : null;
            if (text == null) {
                text = "";
            }
            arrayList.add(new EGDSListItem(text, null, 2, null));
        }
        return new AbstractC75458j.a(arrayList);
    }
}
