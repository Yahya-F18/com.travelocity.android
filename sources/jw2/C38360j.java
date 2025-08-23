package jw2;

import a03.C0083j;
import androidx.compose.runtime.InterfaceC3048a;
import com.expedia.cars.utils.ReqResponseLog;
import com.expediagroup.p150ui.platform.mojo.protocol.model.TextNodeElement;
import e80.SharedUIAndroid_RemoveTripItemMutation;
import g60.TripsUIItemCardMenuItemRemoveItemFromTrip;
import g60.TripsUIRemoveItemFromTripButton;
import g60.TripsUIRemoveItemFromTripDialog;
import g60.TripsUIRemoveItemFromTripDialogFooter;
import g60.TripsUIUpdateTripItemTripButton;
import io.ably.lib.transport.Defaults;
import java.util.Iterator;
import java.util.List;
import kotlin.C53512x1;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import md0.ContextInput;
import org.jetbrains.annotations.NotNull;
import t50.TripsUICloseDialogButton;
import uz2.AbstractC76863d;
import vu2.InterfaceC78415a;

/* compiled from: RemoveItemFromTripDialog.kt */
@Metadata(m122959d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a®\u0001\u0010\u0013\u001a\u00020\b2\u0006\u0010\u0001\u001a\u00020\u00002+\u0010\t\u001a'\u0012\u001d\u0012\u001b\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00040\u0003¢\u0006\f\b\u0005\u0012\b\b\u0006\u0012\u0004\b\b(\u0007\u0012\u0004\u0012\u00020\b0\u00022\u000e\b\u0002\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\b0\n2#\b\u0002\u0010\u000e\u001a\u001d\u0012\u0013\u0012\u00110\f¢\u0006\f\b\u0005\u0012\b\b\u0006\u0012\u0004\b\b(\r\u0012\u0004\u0012\u00020\b0\u00022#\b\u0002\u0010\u0011\u001a\u001d\u0012\u0013\u0012\u00110\u000f¢\u0006\f\b\u0005\u0012\b\b\u0006\u0012\u0004\b\b(\u0010\u0012\u0004\u0012\u00020\b0\u00022\u000e\b\u0002\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\b0\nH\u0007¢\u0006\u0004\b\u0013\u0010\u0014\u001a¬\u0001\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00170\u00032\u0006\u0010\u0016\u001a\u00020\u00152\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\b0\n2!\u0010\u000e\u001a\u001d\u0012\u0013\u0012\u00110\f¢\u0006\f\b\u0005\u0012\b\b\u0006\u0012\u0004\b\b(\r\u0012\u0004\u0012\u00020\b0\u00022!\u0010\u0011\u001a\u001d\u0012\u0013\u0012\u00110\u000f¢\u0006\f\b\u0005\u0012\b\b\u0006\u0012\u0004\b\b(\u0010\u0012\u0004\u0012\u00020\b0\u00022\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\b0\n2+\u0010\t\u001a'\u0012\u001d\u0012\u001b\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00040\u0003¢\u0006\f\b\u0005\u0012\b\b\u0006\u0012\u0004\b\b(\u0007\u0012\u0004\u0012\u00020\b0\u0002H\u0003¢\u0006\u0004\b\u0018\u0010\u0019\u001a\u0013\u0010\u001b\u001a\u0004\u0018\u00010\u001a*\u00020\u0015¢\u0006\u0004\b\u001b\u0010\u001c\u001a\u0013\u0010\u001e\u001a\u0004\u0018\u00010\u001d*\u00020\u0015¢\u0006\u0004\b\u001e\u0010\u001f\u001a\u0013\u0010!\u001a\u0004\u0018\u00010 *\u00020\u0015¢\u0006\u0004\b!\u0010\"¨\u0006#"}, m122960d2 = {"Lg60/i0;", "item", "Lkotlin/Function1;", "", "Ltv2/l0;", "Lkotlin/ParameterName;", "name", "signals", "", "onUpdateTripItem", "Lkotlin/Function0;", "onMutationStart", "Le80/k$e;", ReqResponseLog.KEY_RESPONSE, "onMutationSuccess", "", TextNodeElement.JSON_PROPERTY_TEXT, "onMutationError", "onDismiss", "j", "(Lg60/i0;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/a;II)V", "Lg60/a2$b;", "dialogFooter", "Lmc3/b;", "p", "(Lg60/a2$b;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;I)Ljava/util/List;", "Lt50/h1;", "u", "(Lg60/a2$b;)Lt50/h1;", "Lg60/w1;", Defaults.ABLY_VERSION_PARAM, "(Lg60/a2$b;)Lg60/w1;", "Lg60/y3;", "w", "(Lg60/a2$b;)Lg60/y3;", "trips_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: jw2.j */
/* loaded from: classes2.dex */
public final class C38360j {
    /* JADX WARN: Removed duplicated region for block: B:100:0x0160  */
    /* JADX WARN: Removed duplicated region for block: B:103:0x0179  */
    /* JADX WARN: Removed duplicated region for block: B:104:0x017e  */
    /* JADX WARN: Removed duplicated region for block: B:109:0x01bd  */
    /* JADX WARN: Removed duplicated region for block: B:114:0x0220  */
    /* JADX WARN: Removed duplicated region for block: B:118:0x022e  */
    /* JADX WARN: Removed duplicated region for block: B:120:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0066  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x006b  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0081  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0086  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x009e  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x00a3  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x00be  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x00ce  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x00d0  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x00f0  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x00f3  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x0113  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x0116  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x0136  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x0139  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x0159  */
    /* renamed from: j */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m114776j(@org.jetbrains.annotations.NotNull final g60.TripsUIItemCardMenuItemRemoveItemFromTrip r18, @org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function1<? super java.util.List<? extends tv2.AbstractC74249l0<?>>, kotlin.Unit> r19, kotlin.jvm.functions.Function0<kotlin.Unit> r20, kotlin.jvm.functions.Function1<? super e80.SharedUIAndroid_RemoveTripItemMutation.RemoveTripItem, kotlin.Unit> r21, kotlin.jvm.functions.Function1<? super java.lang.String, kotlin.Unit> r22, kotlin.jvm.functions.Function0<kotlin.Unit> r23, androidx.compose.runtime.InterfaceC3048a r24, final int r25, final int r26) {
        /*
            Method dump skipped, instructions count: 573
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: jw2.C38360j.m114776j(g60.i0, kotlin.jvm.functions.Function1, kotlin.jvm.functions.Function0, kotlin.jvm.functions.Function1, kotlin.jvm.functions.Function1, kotlin.jvm.functions.Function0, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: k */
    public static final Unit m114777k() {
        return Unit.f159932a;
    }

    /* renamed from: l */
    public static final Unit m114778l(SharedUIAndroid_RemoveTripItemMutation.RemoveTripItem it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.f159932a;
    }

    /* renamed from: m */
    public static final Unit m114779m(String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.f159932a;
    }

    /* renamed from: n */
    public static final Unit m114780n() {
        return Unit.f159932a;
    }

    /* renamed from: o */
    public static final Unit m114781o(TripsUIItemCardMenuItemRemoveItemFromTrip tripsUIItemCardMenuItemRemoveItemFromTrip, Function1 function1, Function0 function0, Function1 function12, Function1 function13, Function0 function02, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m114776j(tripsUIItemCardMenuItemRemoveItemFromTrip, function1, function0, function12, function13, function02, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:64:0x0108 A[PHI: r8
  0x0108: PHI (r8v10 kotlin.jvm.functions.Function0<kotlin.Unit>) = (r8v8 kotlin.jvm.functions.Function0<kotlin.Unit>), (r8v11 kotlin.jvm.functions.Function0<kotlin.Unit>) binds: [B:63:0x0106, B:59:0x00ff] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:68:0x0114  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x011d  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x0123 A[PHI: r9
  0x0123: PHI (r9v10 kotlin.jvm.functions.Function1<? super e80.k$e, kotlin.Unit>) = 
  (r9v8 kotlin.jvm.functions.Function1<? super e80.k$e, kotlin.Unit>)
  (r9v11 kotlin.jvm.functions.Function1<? super e80.k$e, kotlin.Unit>)
 binds: [B:73:0x0121, B:69:0x011a] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:75:0x0125  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x012f  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x0138  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x013e A[PHI: r10
  0x013e: PHI (r10v20 kotlin.jvm.functions.Function1<? super java.lang.String, kotlin.Unit>) = 
  (r10v18 kotlin.jvm.functions.Function1<? super java.lang.String, kotlin.Unit>)
  (r10v21 kotlin.jvm.functions.Function1<? super java.lang.String, kotlin.Unit>)
 binds: [B:83:0x013c, B:79:0x0135] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:87:0x0147  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x014f  */
    /* renamed from: p */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.util.List<mc3.EGDSDialogButtonAttributes> m114782p(g60.TripsUIRemoveItemFromTripDialog.Footer r17, kotlin.jvm.functions.Function0<kotlin.Unit> r18, kotlin.jvm.functions.Function1<? super e80.SharedUIAndroid_RemoveTripItemMutation.RemoveTripItem, kotlin.Unit> r19, kotlin.jvm.functions.Function1<? super java.lang.String, kotlin.Unit> r20, kotlin.jvm.functions.Function0<kotlin.Unit> r21, final kotlin.jvm.functions.Function1<? super java.util.List<? extends tv2.AbstractC74249l0<?>>, kotlin.Unit> r22, androidx.compose.runtime.InterfaceC3048a r23, int r24) {
        /*
            Method dump skipped, instructions count: 426
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: jw2.C38360j.m114782p(g60.a2$b, kotlin.jvm.functions.Function0, kotlin.jvm.functions.Function1, kotlin.jvm.functions.Function1, kotlin.jvm.functions.Function0, kotlin.jvm.functions.Function1, androidx.compose.runtime.a, int):java.util.List");
    }

    /* renamed from: q */
    public static final Unit m114783q(Function1 function1, List signals) {
        Intrinsics.checkNotNullParameter(signals, "signals");
        function1.invoke(signals);
        return Unit.f159932a;
    }

    /* renamed from: r */
    public static final Unit m114784r(C0083j c0083j, ContextInput contextInput, TripsUIRemoveItemFromTripButton tripsUIRemoveItemFromTripButton, final Function0 function0, final Function1 function1, final Function1 function12) {
        C0083j.m233s3(c0083j, new SharedUIAndroid_RemoveTripItemMutation(contextInput, tripsUIRemoveItemFromTripButton.getPrimer().getTripsUIRemoveItemFromTripPrimer().getItemId(), tripsUIRemoveItemFromTripButton.getPrimer().getTripsUIRemoveItemFromTripPrimer().getTripId()), null, new Function1() { // from class: jw2.i
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return C38360j.m114785s(function0, function1, function12, (AbstractC76863d) obj);
            }
        }, 2, null);
        return Unit.f159932a;
    }

    /* renamed from: s */
    public static final Unit m114785s(Function0 function0, Function1 function1, Function1 function12, AbstractC76863d it) {
        String message;
        Intrinsics.checkNotNullParameter(it, "it");
        if (it instanceof AbstractC76863d.Loading) {
            function0.invoke();
        } else if (it instanceof AbstractC76863d.Success) {
            function1.invoke(((SharedUIAndroid_RemoveTripItemMutation.Data) ((AbstractC76863d.Success) it).mo240752a()).getRemoveTripItem());
        } else if ((it instanceof AbstractC76863d.Error) && (message = ((AbstractC76863d.Error) it).getThrowable().getMessage()) != null) {
            function12.invoke(message);
        }
        return Unit.f159932a;
    }

    /* renamed from: t */
    public static final Unit m114786t(InterfaceC78415a interfaceC78415a) {
        interfaceC78415a.execute();
        return Unit.f159932a;
    }

    /* renamed from: u */
    public static final TripsUICloseDialogButton m114787u(@NotNull TripsUIRemoveItemFromTripDialog.Footer footer) {
        Object next;
        Intrinsics.checkNotNullParameter(footer, "<this>");
        Iterator<T> it = footer.getTripsUIRemoveItemFromTripDialogFooter().m86111a().iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            TripsUIRemoveItemFromTripDialogFooter.Button button = (TripsUIRemoveItemFromTripDialogFooter.Button) next;
            if (button.getTripsUICloseDialogButton() != null && button.getTripsUICloseDialogButton().getButton().getTripsUIButton().getPrimary() != null) {
                break;
            }
        }
        TripsUIRemoveItemFromTripDialogFooter.Button button2 = (TripsUIRemoveItemFromTripDialogFooter.Button) next;
        if (button2 != null) {
            return button2.getTripsUICloseDialogButton();
        }
        return null;
    }

    /* renamed from: v */
    public static final TripsUIRemoveItemFromTripButton m114788v(@NotNull TripsUIRemoveItemFromTripDialog.Footer footer) {
        Object next;
        Intrinsics.checkNotNullParameter(footer, "<this>");
        Iterator<T> it = footer.getTripsUIRemoveItemFromTripDialogFooter().m86111a().iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            TripsUIRemoveItemFromTripDialogFooter.Button button = (TripsUIRemoveItemFromTripDialogFooter.Button) next;
            if (button.getTripsUIRemoveItemFromTripButton() != null && button.getTripsUIRemoveItemFromTripButton().getButton().getTripsUIButton().getPrimary() != null) {
                break;
            }
        }
        TripsUIRemoveItemFromTripDialogFooter.Button button2 = (TripsUIRemoveItemFromTripDialogFooter.Button) next;
        if (button2 != null) {
            return button2.getTripsUIRemoveItemFromTripButton();
        }
        return null;
    }

    /* renamed from: w */
    public static final TripsUIUpdateTripItemTripButton m114789w(@NotNull TripsUIRemoveItemFromTripDialog.Footer footer) {
        Object next;
        Intrinsics.checkNotNullParameter(footer, "<this>");
        Iterator<T> it = footer.getTripsUIRemoveItemFromTripDialogFooter().m86111a().iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            TripsUIRemoveItemFromTripDialogFooter.Button button = (TripsUIRemoveItemFromTripDialogFooter.Button) next;
            if (button.getTripsUIUpdateTripItemTripButton() != null && button.getTripsUIUpdateTripItemTripButton().getButton().getTripsUIButton().getPrimary() != null) {
                break;
            }
        }
        TripsUIRemoveItemFromTripDialogFooter.Button button2 = (TripsUIRemoveItemFromTripDialogFooter.Button) next;
        if (button2 != null) {
            return button2.getTripsUIUpdateTripItemTripButton();
        }
        return null;
    }
}
