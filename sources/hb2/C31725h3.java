package hb2;

import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import eb2.AbstractC24458p;
import eb2.C24462t;
import java.util.Iterator;
import java.util.Map;
import kb2.TripsToolbarActionItem;
import kb2.TripsToolbarVM;
import kotlin.C53512x1;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import nd3.EGDSToolBarActionItem;
import qr1.C62959d;
import qr1.C62963h;
import zz2.C89027h;

/* compiled from: TripsToolbar.kt */
@Metadata(m122959d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a'\u0010\u0005\u001a\u00020\u00032\u0006\u0010\u0001\u001a\u00020\u00002\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H\u0001¢\u0006\u0004\b\u0005\u0010\u0006\u001a\u0013\u0010\t\u001a\u00020\b*\u00020\u0007H\u0003¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, m122960d2 = {"Lkb2/g2;", "data", "Lkotlin/Function0;", "", "onNavigationItemClick", "e", "(Lkb2/g2;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/a;II)V", "Lkb2/f2;", "Lnd3/e;", "j", "(Lkb2/f2;Landroidx/compose/runtime/a;I)Lnd3/e;", "trips_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: hb2.h3 */
/* loaded from: classes19.dex */
public final class C31725h3 {
    /* JADX WARN: Removed duplicated region for block: B:30:0x005a  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x005c  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0082  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x00cd  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x0140 A[LOOP:0: B:42:0x013a->B:44:0x0140, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0174  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x01a3  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x01ac  */
    /* JADX WARN: Removed duplicated region for block: B:58:? A[RETURN, SYNTHETIC] */
    /* renamed from: e */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m94196e(@org.jetbrains.annotations.NotNull final kb2.TripsToolbarVM r22, kotlin.jvm.functions.Function0<kotlin.Unit> r23, androidx.compose.runtime.InterfaceC3048a r24, final int r25, final int r26) {
        /*
            Method dump skipped, instructions count: 437
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: hb2.C31725h3.m94196e(kb2.g2, kotlin.jvm.functions.Function0, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: f */
    public static final Unit m94197f() {
        return Unit.f159932a;
    }

    /* renamed from: g */
    public static final Map m94198g(Long l14) {
        return C89027h.m279694a(l14);
    }

    /* renamed from: h */
    public static final Unit m94199h(TripsToolbarVM tripsToolbarVM, C24462t c24462t, EGDSToolBarActionItem toolbarActionItem) {
        Object next;
        Intrinsics.checkNotNullParameter(toolbarActionItem, "toolbarActionItem");
        Iterator<T> it = tripsToolbarVM.m116658a().iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            if (Intrinsics.m123810e(String.valueOf(((TripsToolbarActionItem) next).hashCode()), toolbarActionItem.getId())) {
                break;
            }
        }
        TripsToolbarActionItem tripsToolbarActionItem = (TripsToolbarActionItem) next;
        AbstractC24458p action = tripsToolbarActionItem != null ? tripsToolbarActionItem.getAction() : null;
        if (action != null) {
            c24462t.mo72259a(action);
        }
        return Unit.f159932a;
    }

    /* renamed from: i */
    public static final Unit m94200i(TripsToolbarVM tripsToolbarVM, Function0 function0, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m94196e(tripsToolbarVM, function0, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: j */
    public static final EGDSToolBarActionItem m94201j(TripsToolbarActionItem tripsToolbarActionItem, InterfaceC3048a interfaceC3048a, int i14) {
        interfaceC3048a.mo12271u(1162117467);
        if (C3049b.m12463J()) {
            C3049b.m12472S(1162117467, i14, -1, "com.eg.shareduicomponents.legacy.trips.composables.toEGDSToolbarActionItem (TripsToolbar.kt:61)");
        }
        String strValueOf = String.valueOf(tripsToolbarActionItem.hashCode());
        C62959d icon = tripsToolbarActionItem.getIcon();
        String token = icon != null ? icon.getToken() : null;
        EGDSToolBarActionItem eGDSToolBarActionItem = new EGDSToolBarActionItem(strValueOf, token != null ? C62963h.m195972m(token, null, interfaceC3048a, 0, 1) : null, tripsToolbarActionItem.getTitle(), tripsToolbarActionItem.getContentDescription(), null, false, null, 112, null);
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
        return eGDSToolBarActionItem;
    }
}
