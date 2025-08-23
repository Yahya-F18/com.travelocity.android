package jw2;

import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import du3.C23268a;
import dw2.C23604k;
import g60.TripsUIItemCardMenuItemMoveConnectedItem;
import g60.TripsUIMoveConnectedItemButton;
import g60.TripsUIMoveConnectedItemDialog;
import g60.TripsUIMoveConnectedItemDialogFooter;
import g60.TripsUITripPlanningSheet;
import java.util.Iterator;
import java.util.List;
import jw2.C38347e1;
import ke.UisPrimeClientSideAnalytics;
import kotlin.C20520z;
import kotlin.C53512x1;
import kotlin.FullScreenDialogData;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.SourceDebugExtension;
import p658v0.C76975c;
import t50.TripsUIButton;
import t50.TripsUICloseDialogButton;
import tv2.AbstractC74249l0;
import tz2.InterfaceC74590v;
import xv2.C84037a;
import xv3.C84086k;
import xv3.InterfaceC84103o0;

/* compiled from: TripsUIMoveConnectedItemDialog.kt */
@Metadata(m122959d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\u001aT\u0010\f\u001a\u00020\b2\u0006\u0010\u0001\u001a\u00020\u00002+\u0010\t\u001a'\u0012\u001d\u0012\u001b\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00040\u0003¢\u0006\f\b\u0005\u0012\b\b\u0006\u0012\u0004\b\b(\u0007\u0012\u0004\u0012\u00020\b0\u00022\u000e\b\u0002\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\b0\nH\u0007¢\u0006\u0004\b\f\u0010\r\u001a\u0015\u0010\u0010\u001a\u0004\u0018\u00010\u000f*\u00020\u000eH\u0002¢\u0006\u0004\b\u0010\u0010\u0011\u001a\u0015\u0010\u0013\u001a\u0004\u0018\u00010\u0012*\u00020\u000eH\u0002¢\u0006\u0004\b\u0013\u0010\u0014\u001a\u0015\u0010\u0016\u001a\u0004\u0018\u00010\u0015*\u00020\u000fH\u0002¢\u0006\u0004\b\u0016\u0010\u0017\u001a\u0015\u0010\u0018\u001a\u0004\u0018\u00010\u0015*\u00020\u0012H\u0002¢\u0006\u0004\b\u0018\u0010\u0019\"\u001a\u0010\u001d\u001a\u0004\u0018\u00010\u001a*\u00020\u00008BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u001b\u0010\u001c¨\u0006\u001e"}, m122960d2 = {"Lg60/y;", "item", "Lkotlin/Function1;", "", "Ltv2/l0;", "Lkotlin/ParameterName;", "name", "signals", "", "onResult", "Lkotlin/Function0;", "onDismiss", PhoneLaunchActivity.TAG, "(Lg60/y;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/a;II)V", "Lg60/m1$b;", "Lt50/h1;", "p", "(Lg60/m1$b;)Lt50/h1;", "Lg60/i1;", "q", "(Lg60/m1$b;)Lg60/i1;", "Lke/m4;", "n", "(Lt50/h1;)Lke/m4;", "m", "(Lg60/i1;)Lke/m4;", "Lg60/o3;", "o", "(Lg60/y;)Lg60/o3;", "planningSheet", "trips_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: jw2.e1 */
/* loaded from: classes2.dex */
public final class C38347e1 {

    /* compiled from: TripsUIMoveConnectedItemDialog.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.trips.tripItems.menu.menuItems.TripsUIMoveConnectedItemDialogKt$TripsUIMoveConnectedItemDialog$buttonAttributes$2$1$1$1", m123675f = "TripsUIMoveConnectedItemDialog.kt", m123676l = {}, m123677m = "invokeSuspend")
    /* renamed from: jw2.e1$a */
    public static final class a extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f148138d;

        /* renamed from: e */
        public final /* synthetic */ C20520z f148139e;

        /* renamed from: f */
        public final /* synthetic */ TripsUIItemCardMenuItemMoveConnectedItem f148140f;

        /* renamed from: g */
        public final /* synthetic */ Function0<Unit> f148141g;

        /* renamed from: h */
        public final /* synthetic */ Function1<List<? extends AbstractC74249l0<?>>, Unit> f148142h;

        /* compiled from: TripsUIMoveConnectedItemDialog.kt */
        @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
        @SourceDebugExtension
        /* renamed from: jw2.e1$a$a, reason: collision with other inner class name */
        public static final class C89871a implements Function2<InterfaceC3048a, Integer, Unit> {

            /* renamed from: d */
            public final /* synthetic */ TripsUIItemCardMenuItemMoveConnectedItem f148143d;

            /* renamed from: e */
            public final /* synthetic */ C20520z f148144e;

            /* renamed from: f */
            public final /* synthetic */ Function0<Unit> f148145f;

            /* renamed from: g */
            public final /* synthetic */ Function1<List<? extends AbstractC74249l0<?>>, Unit> f148146g;

            /* JADX WARN: Multi-variable type inference failed */
            public C89871a(TripsUIItemCardMenuItemMoveConnectedItem tripsUIItemCardMenuItemMoveConnectedItem, C20520z c20520z, Function0<Unit> function0, Function1<? super List<? extends AbstractC74249l0<?>>, Unit> function1) {
                this.f148143d = tripsUIItemCardMenuItemMoveConnectedItem;
                this.f148144e = c20520z;
                this.f148145f = function0;
                this.f148146g = function1;
            }

            /* renamed from: h */
            public static final Unit m114742h(C20520z c20520z, Function0 function0) {
                c20520z.m59847g();
                function0.invoke();
                return Unit.f159932a;
            }

            /* renamed from: g */
            public final void m114743g(InterfaceC3048a interfaceC3048a, int i14) {
                if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                    interfaceC3048a.mo12256p();
                    return;
                }
                if (C3049b.m12463J()) {
                    C3049b.m12472S(2092580546, i14, -1, "com.eg.shareduicomponents.trips.tripItems.menu.menuItems.TripsUIMoveConnectedItemDialog.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (TripsUIMoveConnectedItemDialog.kt:63)");
                }
                TripsUITripPlanningSheet tripsUITripPlanningSheetM114736o = C38347e1.m114736o(this.f148143d);
                if (tripsUITripPlanningSheetM114736o != null) {
                    final C20520z c20520z = this.f148144e;
                    final Function0<Unit> function0 = this.f148145f;
                    Function1<List<? extends AbstractC74249l0<?>>, Unit> function1 = this.f148146g;
                    interfaceC3048a.mo12271u(-495944541);
                    boolean zMo12203Q = interfaceC3048a.mo12203Q(c20520z) | interfaceC3048a.mo12268t(function0);
                    Object objMo12199O = interfaceC3048a.mo12199O();
                    if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                        objMo12199O = new Function0() { // from class: jw2.d1
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return C38347e1.a.C89871a.m114742h(c20520z, function0);
                            }
                        };
                        interfaceC3048a.mo12187I(objMo12199O);
                    }
                    interfaceC3048a.mo12262r();
                    C23604k.m69394u(tripsUITripPlanningSheetM114736o, "MoveConnectedItemMutation", (Function0) objMo12199O, function1, interfaceC3048a, 48);
                }
                if (C3049b.m12463J()) {
                    C3049b.m12471R();
                }
            }

            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
                m114743g(interfaceC3048a, num.intValue());
                return Unit.f159932a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public a(C20520z c20520z, TripsUIItemCardMenuItemMoveConnectedItem tripsUIItemCardMenuItemMoveConnectedItem, Function0<Unit> function0, Function1<? super List<? extends AbstractC74249l0<?>>, Unit> function1, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f148139e = c20520z;
            this.f148140f = tripsUIItemCardMenuItemMoveConnectedItem;
            this.f148141g = function0;
            this.f148142h = function1;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: n */
        public static final Unit m114740n() {
            return Unit.f159932a;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new a(this.f148139e, this.f148140f, this.f148141g, this.f148142h, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            C23268a.m68194g();
            if (this.f148138d != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m122984b(obj);
            this.f148139e.m59848h(new FullScreenDialogData(null, null, null, null, null, new Function0() { // from class: jw2.c1
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return C38347e1.a.m114740n();
                }
            }, C76975c.m241306c(2092580546, true, new C89871a(this.f148140f, this.f148139e, this.f148141g, this.f148142h)), 0, null, 407, null));
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((a) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:105:0x022a  */
    /* JADX WARN: Removed duplicated region for block: B:110:0x0237  */
    /* JADX WARN: Removed duplicated region for block: B:113:0x0256  */
    /* JADX WARN: Removed duplicated region for block: B:117:0x0260  */
    /* JADX WARN: Removed duplicated region for block: B:119:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:41:0x0079  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x007b  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x00a1  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x00da  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x00df  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x00f7  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x010b  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x0118  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x0155  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x0157  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x019b  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x01a0  */
    /* renamed from: f */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m114727f(@org.jetbrains.annotations.NotNull final g60.TripsUIItemCardMenuItemMoveConnectedItem r18, @org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function1<? super java.util.List<? extends tv2.AbstractC74249l0<?>>, kotlin.Unit> r19, kotlin.jvm.functions.Function0<kotlin.Unit> r20, androidx.compose.runtime.InterfaceC3048a r21, final int r22, final int r23) {
        /*
            Method dump skipped, instructions count: 624
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: jw2.C38347e1.m114727f(g60.y, kotlin.jvm.functions.Function1, kotlin.jvm.functions.Function0, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: g */
    public static final Unit m114728g() {
        return Unit.f159932a;
    }

    /* renamed from: h */
    public static final Unit m114729h(Function0 function0) {
        function0.invoke();
        return Unit.f159932a;
    }

    /* renamed from: i */
    public static final Unit m114730i(TripsUIItemCardMenuItemMoveConnectedItem tripsUIItemCardMenuItemMoveConnectedItem, Function1 function1, Function0 function0, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m114727f(tripsUIItemCardMenuItemMoveConnectedItem, function1, function0, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: j */
    public static final Unit m114731j(Function0 function0, InterfaceC74590v interfaceC74590v, TripsUICloseDialogButton tripsUICloseDialogButton) {
        function0.invoke();
        C84037a.m264407d(interfaceC74590v, m114735n(tripsUICloseDialogButton), null, null, 6, null);
        return Unit.f159932a;
    }

    /* renamed from: k */
    public static final Unit m114732k(InterfaceC74590v interfaceC74590v, TripsUIMoveConnectedItemButton tripsUIMoveConnectedItemButton, InterfaceC84103o0 interfaceC84103o0, C20520z c20520z, TripsUIItemCardMenuItemMoveConnectedItem tripsUIItemCardMenuItemMoveConnectedItem, Function0 function0, Function1 function1) {
        C84037a.m264407d(interfaceC74590v, m114734m(tripsUIMoveConnectedItemButton), null, null, 6, null);
        C84086k.m264625d(interfaceC84103o0, null, null, new a(c20520z, tripsUIItemCardMenuItemMoveConnectedItem, function0, function1, null), 3, null);
        return Unit.f159932a;
    }

    /* renamed from: m */
    public static final UisPrimeClientSideAnalytics m114734m(TripsUIMoveConnectedItemButton tripsUIMoveConnectedItemButton) {
        TripsUIButton.ClickAnalytics clickAnalytics = tripsUIMoveConnectedItemButton.getButton().getTripsUIButton().getClickAnalytics();
        if (clickAnalytics != null) {
            return clickAnalytics.getUisPrimeClientSideAnalytics();
        }
        return null;
    }

    /* renamed from: n */
    public static final UisPrimeClientSideAnalytics m114735n(TripsUICloseDialogButton tripsUICloseDialogButton) {
        TripsUIButton.ClickAnalytics clickAnalytics = tripsUICloseDialogButton.getButton().getTripsUIButton().getClickAnalytics();
        if (clickAnalytics != null) {
            return clickAnalytics.getUisPrimeClientSideAnalytics();
        }
        return null;
    }

    /* renamed from: o */
    public static final TripsUITripPlanningSheet m114736o(TripsUIItemCardMenuItemMoveConnectedItem tripsUIItemCardMenuItemMoveConnectedItem) {
        TripsUIMoveConnectedItemButton.PlanningSheet planningSheet;
        TripsUIMoveConnectedItemButton tripsUIMoveConnectedItemButtonM114738q = m114738q(tripsUIItemCardMenuItemMoveConnectedItem.getDialog().getTripsUIMoveConnectedItemDialog().getFooterButtons());
        if (tripsUIMoveConnectedItemButtonM114738q == null || (planningSheet = tripsUIMoveConnectedItemButtonM114738q.getPlanningSheet()) == null) {
            return null;
        }
        return planningSheet.getTripsUITripPlanningSheet();
    }

    /* renamed from: p */
    public static final TripsUICloseDialogButton m114737p(TripsUIMoveConnectedItemDialog.FooterButtons footerButtons) {
        Object next;
        Iterator<T> it = footerButtons.getTripsUIMoveConnectedItemDialogFooter().m86316a().iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            TripsUIMoveConnectedItemDialogFooter.Button button = (TripsUIMoveConnectedItemDialogFooter.Button) next;
            if (button.getTripsUICloseDialogButton() != null && button.getTripsUICloseDialogButton().getButton().getTripsUIButton().getPrimary() != null) {
                break;
            }
        }
        TripsUIMoveConnectedItemDialogFooter.Button button2 = (TripsUIMoveConnectedItemDialogFooter.Button) next;
        if (button2 != null) {
            return button2.getTripsUICloseDialogButton();
        }
        return null;
    }

    /* renamed from: q */
    public static final TripsUIMoveConnectedItemButton m114738q(TripsUIMoveConnectedItemDialog.FooterButtons footerButtons) {
        Object next;
        Iterator<T> it = footerButtons.getTripsUIMoveConnectedItemDialogFooter().m86316a().iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            TripsUIMoveConnectedItemDialogFooter.Button button = (TripsUIMoveConnectedItemDialogFooter.Button) next;
            if (button.getTripsUIMoveConnectedItemButton() != null && button.getTripsUIMoveConnectedItemButton().getButton().getTripsUIButton().getPrimary() != null) {
                break;
            }
        }
        TripsUIMoveConnectedItemDialogFooter.Button button2 = (TripsUIMoveConnectedItemDialogFooter.Button) next;
        if (button2 != null) {
            return button2.getTripsUIMoveConnectedItemButton();
        }
        return null;
    }
}
