package jw2;

import androidx.compose.runtime.InterfaceC3048a;
import bp0.Event;
import bp0.RemoveInfoPresented;
import e80.SharedUIAndroid_RemoveTripItemMutation;
import g60.TripsUIItemCardMenuItemRemoveItemFromTrip;
import g60.TripsUIRemoveItemFromTripDialogFooter;
import java.util.Iterator;
import java.util.List;
import k50.TripsUIClickstreamAnalytics;
import ke.ClientSideAnalytics;
import kotlin.C53512x1;
import kotlin.InterfaceC53449i1;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.collections.C41062e;
import kotlin.collections.C41063f;
import kotlin.collections.C41077t;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import lp0.SuccessMessagePresented;
import md0.vr0;
import org.jetbrains.annotations.NotNull;
import p659v1.C77024i;
import p659v1.C77035t;
import p659v1.InterfaceC77038w;
import pp0.TripMenuItemSelected;
import s72.C68042r;
import t50.TripsUIButton;
import t50.TripsUICloseDialogButton;
import t50.TripsUIToast;
import tv2.AbstractC74249l0;
import tv2.C74247k0;
import tv2.C74250m;
import tv2.C74258q;
import tv2.C74273y;
import tv2.InterfaceC74271w0;
import tv2.TripsToastSignalPayload;
import tz2.InterfaceC74589u;
import tz2.InterfaceC74590v;
import vj0.InterfaceC77835d;
import vv2.C78448h;
import xn0.ErrorMessagePresented;
import za2.C86982b;
import zz2.C89027h;

/* compiled from: RemoveItemFromTrip.kt */
@Metadata(m122959d1 = {"\u0000^\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000b\u001aR\u0010\f\u001a\u00020\u00032\u0006\u0010\u0001\u001a\u00020\u00002\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022+\u0010\u000b\u001a'\u0012\u001d\u0012\u001b\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00070\u0006¢\u0006\f\b\b\u0012\b\b\t\u0012\u0004\b\b(\n\u0012\u0004\u0012\u00020\u00030\u0005H\u0007¢\u0006\u0004\b\f\u0010\r\u001aK\u0010\u0013\u001a\u00020\u00032\u0010\u0010\n\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00070\u00062\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\u0012\u0010\u0010\u001a\u000e\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u00030\u00052\u0006\u0010\u0012\u001a\u00020\u0011H\u0002¢\u0006\u0004\b\u0013\u0010\u0014\u001a'\u0010\u0016\u001a\u00020\u00032\u0006\u0010\u0001\u001a\u00020\u00002\u000e\b\u0002\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H\u0007¢\u0006\u0004\b\u0016\u0010\u0017\u001a\u0013\u0010\u001a\u001a\u00020\u0019*\u00020\u0018H\u0002¢\u0006\u0004\b\u001a\u0010\u001b\u001a\u0013\u0010\u001d\u001a\u00020\u001c*\u00020\u0018H\u0000¢\u0006\u0004\b\u001d\u0010\u001e\u001a\u0013\u0010 \u001a\u00020\u001f*\u00020\u0018H\u0000¢\u0006\u0004\b \u0010!\"\u0018\u0010%\u001a\u00020\"*\u00020\u00008BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b#\u0010$\"\u0018\u0010)\u001a\u00020\"*\u00020&8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b'\u0010(\"\u001a\u0010,\u001a\u0004\u0018\u00010\u0018*\u00020&8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b*\u0010+\"\u0018\u0010.\u001a\u00020\u0018*\u00020&8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b-\u0010+¨\u00061²\u0006\u000e\u0010/\u001a\u00020\u000f8\n@\nX\u008a\u008e\u0002²\u0006\u000e\u00100\u001a\u00020\u000f8\n@\nX\u008a\u008e\u0002"}, m122960d2 = {"Lg60/i0;", "item", "Lkotlin/Function0;", "", "dismissMenu", "Lkotlin/Function1;", "", "Ltv2/l0;", "Lkotlin/ParameterName;", "name", "signals", "onResult", "n", "(Lg60/i0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;I)V", "onDismissDialog", "", "onShowLoadingSpinner", "Lvj0/d;", "egSignalProvider", "K", "(Ljava/util/List;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;Lvj0/d;)V", "onClick", "B", "(Lg60/i0;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/a;II)V", "Lk50/c;", "Lbp0/b;", "L", "(Lk50/c;)Lbp0/b;", "Llp0/b;", "M", "(Lk50/c;)Llp0/b;", "Lxn0/a;", "N", "(Lk50/c;)Lxn0/a;", "Lke/l;", "I", "(Lg60/i0;)Lke/l;", "closeAnalytics", "Lg60/i0$b;", "G", "(Lg60/i0$b;)Lke/l;", "analytics", "H", "(Lg60/i0$b;)Lk50/c;", "cancelFooterClickstreamAnalytics", "J", "impressionClickstreamAnalytics", "showDialog", "showLoadingSpinner", "trips_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: jw2.x */
/* loaded from: classes2.dex */
public final class C38397x {
    /* renamed from: A */
    public static final Unit m114851A(InterfaceC74590v interfaceC74590v, TripsUIItemCardMenuItemRemoveItemFromTrip tripsUIItemCardMenuItemRemoveItemFromTrip, InterfaceC53449i1 interfaceC53449i1) {
        C68042r.m213549l(interfaceC74590v, tripsUIItemCardMenuItemRemoveItemFromTrip.getAnalytics().getClientSideAnalytics());
        C68042r.m213549l(interfaceC74590v, m114857G(tripsUIItemCardMenuItemRemoveItemFromTrip.getDialog()));
        InterfaceC74590v.a.m234668b(interfaceC74590v, m114862L(m114860J(tripsUIItemCardMenuItemRemoveItemFromTrip.getDialog())), null, 2, null);
        m114886v(interfaceC53449i1, true);
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x0058  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x005a  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x007b  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0082  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x00a8  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x00cf  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x00f4  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x00f6  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x0103  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x014e  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x015a  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x015e  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x018b  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x01aa  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x01ad  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x0235  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x0240  */
    /* JADX WARN: Removed duplicated region for block: B:87:? A[RETURN, SYNTHETIC] */
    /* renamed from: B */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m114852B(@org.jetbrains.annotations.NotNull final g60.TripsUIItemCardMenuItemRemoveItemFromTrip r24, kotlin.jvm.functions.Function0<kotlin.Unit> r25, androidx.compose.runtime.InterfaceC3048a r26, final int r27, final int r28) {
        /*
            Method dump skipped, instructions count: 585
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: jw2.C38397x.m114852B(g60.i0, kotlin.jvm.functions.Function0, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: C */
    public static final Unit m114853C() {
        return Unit.f159932a;
    }

    /* renamed from: D */
    public static final Unit m114854D(InterfaceC77038w semantics) {
        Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
        C77035t.m241654o0(semantics, C77024i.INSTANCE.m241445a());
        return Unit.f159932a;
    }

    /* renamed from: E */
    public static final Unit m114855E(Function0 function0) {
        function0.invoke();
        return Unit.f159932a;
    }

    /* renamed from: F */
    public static final Unit m114856F(TripsUIItemCardMenuItemRemoveItemFromTrip tripsUIItemCardMenuItemRemoveItemFromTrip, Function0 function0, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m114852B(tripsUIItemCardMenuItemRemoveItemFromTrip, function0, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: G */
    public static final ClientSideAnalytics m114857G(TripsUIItemCardMenuItemRemoveItemFromTrip.Dialog dialog) {
        return C86982b.m272981b(dialog.getTripsUIRemoveItemFromTripDialog().getDialog().getTripsUIDialog().getAnalytics().getClientSideImpressionEventAnalytics(), vr0.f205001h);
    }

    /* renamed from: H */
    public static final TripsUIClickstreamAnalytics m114858H(TripsUIItemCardMenuItemRemoveItemFromTrip.Dialog dialog) {
        TripsUICloseDialogButton tripsUICloseDialogButton;
        TripsUICloseDialogButton.Button button;
        TripsUIButton tripsUIButton;
        TripsUIButton.ClickstreamAnalytics clickstreamAnalytics;
        TripsUIRemoveItemFromTripDialogFooter.Button button2 = (TripsUIRemoveItemFromTripDialogFooter.Button) CollectionsKt.firstOrNull(dialog.getTripsUIRemoveItemFromTripDialog().getFooter().getTripsUIRemoveItemFromTripDialogFooter().m86111a());
        if (button2 == null || (tripsUICloseDialogButton = button2.getTripsUICloseDialogButton()) == null || (button = tripsUICloseDialogButton.getButton()) == null || (tripsUIButton = button.getTripsUIButton()) == null || (clickstreamAnalytics = tripsUIButton.getClickstreamAnalytics()) == null) {
            return null;
        }
        return clickstreamAnalytics.getTripsUIClickstreamAnalytics();
    }

    /* renamed from: I */
    public static final ClientSideAnalytics m114859I(TripsUIItemCardMenuItemRemoveItemFromTrip tripsUIItemCardMenuItemRemoveItemFromTrip) {
        return tripsUIItemCardMenuItemRemoveItemFromTrip.getDialog().getTripsUIRemoveItemFromTripDialog().getDialog().getTripsUIDialog().getCloseAnalytics().getClientSideAnalytics();
    }

    /* renamed from: J */
    public static final TripsUIClickstreamAnalytics m114860J(TripsUIItemCardMenuItemRemoveItemFromTrip.Dialog dialog) {
        return dialog.getTripsUIRemoveItemFromTripDialog().getDialog().getTripsUIDialog().getImpressionClickstreamAnalytics().getTripsUIClickstreamAnalytics();
    }

    /* renamed from: K */
    public static final void m114861K(List<? extends AbstractC74249l0<?>> list, Function0<Unit> function0, Function1<? super Boolean, Unit> function1, InterfaceC77835d interfaceC77835d) {
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            AbstractC74249l0 abstractC74249l0 = (AbstractC74249l0) it.next();
            if (abstractC74249l0 instanceof C74273y) {
                InterfaceC74271w0 payload = ((C74273y) abstractC74249l0).getPayload();
                if (Intrinsics.m123810e(payload, InterfaceC74271w0.b.f300124a) || Intrinsics.m123810e(payload, InterfaceC74271w0.a.f300123a)) {
                    function1.invoke(Boolean.FALSE);
                } else {
                    if (!Intrinsics.m123810e(payload, InterfaceC74271w0.c.f300125a)) {
                        throw new NoWhenBranchMatchedException();
                    }
                    function0.invoke();
                    function1.invoke(Boolean.TRUE);
                }
            } else {
                interfaceC77835d.publish(abstractC74249l0);
            }
        }
    }

    /* renamed from: L */
    public static final RemoveInfoPresented m114862L(TripsUIClickstreamAnalytics tripsUIClickstreamAnalytics) {
        return new RemoveInfoPresented(new Event(tripsUIClickstreamAnalytics.getClickstreamEvent().getTripsUIEGClickstreamEvent().getEventType(), tripsUIClickstreamAnalytics.getClickstreamEvent().getTripsUIEGClickstreamEvent().getEventCategory(), tripsUIClickstreamAnalytics.getClickstreamEvent().getTripsUIEGClickstreamEvent().getEventName(), tripsUIClickstreamAnalytics.getClickstreamEvent().getTripsUIEGClickstreamEvent().getEventVersion(), tripsUIClickstreamAnalytics.getClickstreamEvent().getTripsUIEGClickstreamEvent().getActionLocation(), null, null, null, 224, null));
    }

    @NotNull
    /* renamed from: M */
    public static final SuccessMessagePresented m114863M(@NotNull TripsUIClickstreamAnalytics tripsUIClickstreamAnalytics) {
        Intrinsics.checkNotNullParameter(tripsUIClickstreamAnalytics, "<this>");
        return new SuccessMessagePresented(new lp0.Event(tripsUIClickstreamAnalytics.getClickstreamEvent().getTripsUIEGClickstreamEvent().getEventType(), tripsUIClickstreamAnalytics.getClickstreamEvent().getTripsUIEGClickstreamEvent().getEventCategory(), tripsUIClickstreamAnalytics.getClickstreamEvent().getTripsUIEGClickstreamEvent().getEventName(), tripsUIClickstreamAnalytics.getClickstreamEvent().getTripsUIEGClickstreamEvent().getEventVersion(), tripsUIClickstreamAnalytics.getClickstreamEvent().getTripsUIEGClickstreamEvent().getActionLocation(), null, null, null, 224, null));
    }

    @NotNull
    /* renamed from: N */
    public static final ErrorMessagePresented m114864N(@NotNull TripsUIClickstreamAnalytics tripsUIClickstreamAnalytics) {
        Intrinsics.checkNotNullParameter(tripsUIClickstreamAnalytics, "<this>");
        return new ErrorMessagePresented(new xn0.Event(tripsUIClickstreamAnalytics.getClickstreamEvent().getTripsUIEGClickstreamEvent().getEventType(), tripsUIClickstreamAnalytics.getClickstreamEvent().getTripsUIEGClickstreamEvent().getEventCategory(), tripsUIClickstreamAnalytics.getClickstreamEvent().getTripsUIEGClickstreamEvent().getEventName(), tripsUIClickstreamAnalytics.getClickstreamEvent().getTripsUIEGClickstreamEvent().getEventVersion(), tripsUIClickstreamAnalytics.getClickstreamEvent().getTripsUIEGClickstreamEvent().getActionLocation(), null, null, null, 224, null));
    }

    /* JADX WARN: Removed duplicated region for block: B:79:0x01ef  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x01f2  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x020b  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x022a  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x022d  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x0245  */
    /* renamed from: n */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m114878n(@org.jetbrains.annotations.NotNull final g60.TripsUIItemCardMenuItemRemoveItemFromTrip r21, @org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function0<kotlin.Unit> r22, @org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function1<? super java.util.List<? extends tv2.AbstractC74249l0<?>>, kotlin.Unit> r23, androidx.compose.runtime.InterfaceC3048a r24, final int r25) {
        /*
            Method dump skipped, instructions count: 629
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: jw2.C38397x.m114878n(g60.i0, kotlin.jvm.functions.Function0, kotlin.jvm.functions.Function1, androidx.compose.runtime.a, int):void");
    }

    /* renamed from: o */
    public static final boolean m114879o(InterfaceC53449i1<Boolean> interfaceC53449i1) {
        return interfaceC53449i1.getValue().booleanValue();
    }

    /* renamed from: p */
    public static final Unit m114880p(InterfaceC77835d interfaceC77835d, final InterfaceC53449i1 interfaceC53449i1, final InterfaceC53449i1 interfaceC53449i12, List signals) {
        Intrinsics.checkNotNullParameter(signals, "signals");
        m114861K(signals, new Function0() { // from class: jw2.m
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return C38397x.m114882r(interfaceC53449i1);
            }
        }, new Function1() { // from class: jw2.n
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return C38397x.m114881q(interfaceC53449i12, ((Boolean) obj).booleanValue());
            }
        }, interfaceC77835d);
        return Unit.f159932a;
    }

    /* renamed from: q */
    public static final Unit m114881q(InterfaceC53449i1 interfaceC53449i1, boolean z14) {
        m114890z(interfaceC53449i1, z14);
        return Unit.f159932a;
    }

    /* renamed from: r */
    public static final Unit m114882r(InterfaceC53449i1 interfaceC53449i1) {
        m114886v(interfaceC53449i1, false);
        return Unit.f159932a;
    }

    /* renamed from: s */
    public static final Unit m114883s(InterfaceC74589u interfaceC74589u, InterfaceC53449i1 interfaceC53449i1, InterfaceC53449i1 interfaceC53449i12, InterfaceC53449i1 interfaceC53449i13) {
        m114886v(interfaceC53449i12, false);
        m114890z(interfaceC53449i13, true);
        C89027h.m279702i(interfaceC74589u, "RemoveTripItemMutation", C78448h.m246334a());
        interfaceC53449i1.setValue(Long.valueOf(System.currentTimeMillis()));
        return Unit.f159932a;
    }

    /* renamed from: t */
    public static final Unit m114884t(InterfaceC74590v interfaceC74590v, Function1 function1, InterfaceC74589u interfaceC74589u, InterfaceC53449i1 interfaceC53449i1, InterfaceC53449i1 interfaceC53449i12, SharedUIAndroid_RemoveTripItemMutation.RemoveTripItem response) {
        TripsUIClickstreamAnalytics tripsUIClickstreamAnalytics;
        SuccessMessagePresented successMessagePresentedM114863M;
        Intrinsics.checkNotNullParameter(response, "response");
        String linkName = response.getToast().getAnalytics().getLinkName();
        if (linkName == null) {
            linkName = "";
        }
        InterfaceC74590v.a.m234672f(interfaceC74590v, response.getToast().getAnalytics().getReferrerId(), linkName, null, null, 12, null);
        SharedUIAndroid_RemoveTripItemMutation.ClickstreamAnalytics clickstreamAnalytics = response.getToast().getClickstreamAnalytics();
        if (clickstreamAnalytics != null && (tripsUIClickstreamAnalytics = clickstreamAnalytics.getTripsUIClickstreamAnalytics()) != null && (successMessagePresentedM114863M = m114863M(tripsUIClickstreamAnalytics)) != null) {
            InterfaceC74590v.a.m234668b(interfaceC74590v, successMessagePresentedM114863M, null, 2, null);
        }
        m114890z(interfaceC53449i12, false);
        function1.invoke(C41063f.m123530q(new C74247k0(new TripsToastSignalPayload(response.getToast().getText(), null, null, null, null, null, false, null, 254, null)), new C74250m(), new C74258q(new TripsToastSignalPayload(response.getToast().getText(), null, null, null, null, null, false, null, 254, null))));
        C89027h.m279703j(interfaceC74589u, "RemoveTripItemMutation", C41077t.m123597q(C89027h.m279694a((Long) interfaceC53449i1.getValue()), C78448h.m246334a()));
        interfaceC53449i1.setValue(null);
        return Unit.f159932a;
    }

    /* renamed from: u */
    public static final Unit m114885u(InterfaceC74590v interfaceC74590v, Function1 function1, InterfaceC74589u interfaceC74589u, InterfaceC53449i1 interfaceC53449i1, InterfaceC53449i1 interfaceC53449i12, String msg) {
        TripsUIClickstreamAnalytics tripsUIClickstreamAnalytics;
        ErrorMessagePresented errorMessagePresentedM114864N;
        Intrinsics.checkNotNullParameter(msg, "msg");
        m114886v(interfaceC53449i12, false);
        TripsUIToast.ClickstreamAnalytics clickstreamAnalytics = new TripsToastSignalPayload(msg, null, null, null, null, null, false, null, 254, null).getClickstreamAnalytics();
        if (clickstreamAnalytics != null && (tripsUIClickstreamAnalytics = clickstreamAnalytics.getTripsUIClickstreamAnalytics()) != null && (errorMessagePresentedM114864N = m114864N(tripsUIClickstreamAnalytics)) != null) {
            InterfaceC74590v.a.m234668b(interfaceC74590v, errorMessagePresentedM114864N, null, 2, null);
        }
        function1.invoke(C41062e.m123518e(new C74247k0(new TripsToastSignalPayload(msg, null, null, null, null, null, false, null, 254, null))));
        C89027h.m279697d(interfaceC74589u, "RemoveTripItemMutation", msg, C41077t.m123597q(C89027h.m279694a((Long) interfaceC53449i1.getValue()), C78448h.m246334a()));
        interfaceC53449i1.setValue(null);
        return Unit.f159932a;
    }

    /* renamed from: v */
    public static final void m114886v(InterfaceC53449i1<Boolean> interfaceC53449i1, boolean z14) {
        interfaceC53449i1.setValue(Boolean.valueOf(z14));
    }

    /* renamed from: w */
    public static final Unit m114887w(Function0 function0, InterfaceC74590v interfaceC74590v, TripsUIItemCardMenuItemRemoveItemFromTrip tripsUIItemCardMenuItemRemoveItemFromTrip, InterfaceC53449i1 interfaceC53449i1) {
        TripMenuItemSelected tripMenuItemSelectedM114766h;
        function0.invoke();
        C68042r.m213549l(interfaceC74590v, m114859I(tripsUIItemCardMenuItemRemoveItemFromTrip));
        TripsUIClickstreamAnalytics tripsUIClickstreamAnalyticsM114858H = m114858H(tripsUIItemCardMenuItemRemoveItemFromTrip.getDialog());
        if (tripsUIClickstreamAnalyticsM114858H != null && (tripMenuItemSelectedM114766h = C38359i1.m114766h(tripsUIClickstreamAnalyticsM114858H)) != null) {
            InterfaceC74590v.a.m234668b(interfaceC74590v, tripMenuItemSelectedM114766h, null, 2, null);
        }
        m114886v(interfaceC53449i1, false);
        return Unit.f159932a;
    }

    /* renamed from: x */
    public static final Unit m114888x(TripsUIItemCardMenuItemRemoveItemFromTrip tripsUIItemCardMenuItemRemoveItemFromTrip, Function0 function0, Function1 function1, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m114878n(tripsUIItemCardMenuItemRemoveItemFromTrip, function0, function1, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: y */
    public static final boolean m114889y(InterfaceC53449i1<Boolean> interfaceC53449i1) {
        return interfaceC53449i1.getValue().booleanValue();
    }

    /* renamed from: z */
    public static final void m114890z(InterfaceC53449i1<Boolean> interfaceC53449i1, boolean z14) {
        interfaceC53449i1.setValue(Boolean.valueOf(z14));
    }
}
