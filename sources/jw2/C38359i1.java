package jw2;

import androidx.compose.runtime.InterfaceC3048a;
import g60.TripsUIMenuItemLink;
import k50.TripsUIClickstreamAnalytics;
import ke.UiLinkAction;
import kotlin.C53512x1;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import p659v1.C77024i;
import p659v1.C77035t;
import p659v1.InterfaceC77038w;
import pp0.Event;
import pp0.TripMenuItemSelected;
import s72.C68042r;
import tz2.InterfaceC74590v;
import wt2.C80871f;
import wt2.InterfaceC80867b;
import x60.TripsUILinkAction;

/* compiled from: ViewAndBookItem.kt */
@Metadata(m122959d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a/\u0010\u0007\u001a\u00020\u00052\u0006\u0010\u0001\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\b\u001a\u0013\u0010\u000b\u001a\u00020\n*\u00020\tH\u0000¢\u0006\u0004\b\u000b\u0010\f¨\u0006\r"}, m122960d2 = {"Lg60/d1;", "item", "Lwt2/b;", "navigator", "Lkotlin/Function0;", "", "dismissMenu", "d", "(Lg60/d1;Lwt2/b;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/a;II)V", "Lk50/c;", "Lpp0/b;", "h", "(Lk50/c;)Lpp0/b;", "trips_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: jw2.i1 */
/* loaded from: classes2.dex */
public final class C38359i1 {
    /* JADX WARN: Removed duplicated region for block: B:105:0x0292  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x004c  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x00a9  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x00dd  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x0104  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x0127  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x0129  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x0150  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x0156  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x01a1  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x01ad  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x01b1  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x01de  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x01fd  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x0200  */
    /* renamed from: d */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m114762d(@org.jetbrains.annotations.NotNull final g60.TripsUIMenuItemLink r25, wt2.InterfaceC80867b r26, @org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function0<kotlin.Unit> r27, androidx.compose.runtime.InterfaceC3048a r28, final int r29, final int r30) {
        /*
            Method dump skipped, instructions count: 682
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: jw2.C38359i1.m114762d(g60.d1, wt2.b, kotlin.jvm.functions.Function0, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: e */
    public static final Unit m114763e(InterfaceC77038w semantics) {
        Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
        C77035t.m241654o0(semantics, C77024i.INSTANCE.m241445a());
        return Unit.f159932a;
    }

    /* renamed from: f */
    public static final Unit m114764f(Function0 function0, TripsUIMenuItemLink tripsUIMenuItemLink, InterfaceC74590v interfaceC74590v, InterfaceC80867b interfaceC80867b) {
        function0.invoke();
        UiLinkAction uiLinkAction = tripsUIMenuItemLink.getAction().getUiLinkAction();
        TripsUILinkAction tripsUILinkAction = tripsUIMenuItemLink.getLinkAction().getTripsUILinkAction();
        C68042r.m213549l(interfaceC74590v, uiLinkAction.getAnalytics().getClientSideAnalytics());
        InterfaceC74590v.a.m234668b(interfaceC74590v, m114766h(tripsUILinkAction.getAnalytics().getTripsUIClickstreamAnalytics()), null, 2, null);
        interfaceC80867b.navigate(C80871f.m255877h(uiLinkAction));
        return Unit.f159932a;
    }

    /* renamed from: g */
    public static final Unit m114765g(TripsUIMenuItemLink tripsUIMenuItemLink, InterfaceC80867b interfaceC80867b, Function0 function0, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m114762d(tripsUIMenuItemLink, interfaceC80867b, function0, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    @NotNull
    /* renamed from: h */
    public static final TripMenuItemSelected m114766h(@NotNull TripsUIClickstreamAnalytics tripsUIClickstreamAnalytics) {
        Intrinsics.checkNotNullParameter(tripsUIClickstreamAnalytics, "<this>");
        return new TripMenuItemSelected(new Event(tripsUIClickstreamAnalytics.getClickstreamEvent().getTripsUIEGClickstreamEvent().getEventType(), tripsUIClickstreamAnalytics.getClickstreamEvent().getTripsUIEGClickstreamEvent().getEventCategory(), tripsUIClickstreamAnalytics.getClickstreamEvent().getTripsUIEGClickstreamEvent().getEventName(), tripsUIClickstreamAnalytics.getClickstreamEvent().getTripsUIEGClickstreamEvent().getEventVersion(), tripsUIClickstreamAnalytics.getClickstreamEvent().getTripsUIEGClickstreamEvent().getActionLocation(), null, null, null, 224, null));
    }
}
