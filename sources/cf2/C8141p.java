package cf2;

import androidx.compose.foundation.FocusableKt;
import androidx.compose.foundation.layout.C1998d1;
import androidx.compose.foundation.layout.C2008g;
import androidx.compose.foundation.layout.C2036p;
import androidx.compose.foundation.layout.C2043r1;
import androidx.compose.foundation.layout.C2044s;
import androidx.compose.material.C2733e2;
import androidx.compose.material.C2738f2;
import androidx.compose.material.EnumC2743g2;
import androidx.compose.p019ui.C3093f;
import androidx.compose.p019ui.InterfaceC3070c;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.focus.C3143y;
import androidx.compose.p019ui.focus.C3144z;
import androidx.compose.p019ui.layout.C3343t0;
import androidx.compose.p019ui.layout.InterfaceC3321k0;
import androidx.compose.p019ui.layout.InterfaceC3348w;
import androidx.compose.p019ui.node.InterfaceC3377c;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import cd3.AbstractC7990d;
import cf2.C8141p;
import com.expedia.analytics.clickstream.ClickstreamConstants;
import com.expediagroup.egds.tokens.C18518c;
import com.p063eg.shareduicomponents.lodging.propertyListing.threedotsmenu.data.CompareButtonState;
import com.p063eg.shareduicomponents.lodging.propertyListing.threedotsmenu.data.ThreeDotsMenuActionsData;
import com.p063eg.shareduicomponents.lodging.propertyListing.threedotsmenu.data.ThreeDotsMenuItem;
import com.p063eg.shareduicomponents.lodging.propertyListing.threedotsmenu.data.ThreeDotsMenuItemType;
import du3.C23268a;
import f81.ProductMenuClosed;
import g81.Event;
import g81.Experience;
import g81.ProductMenuSelected;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;
import kotlin.BottomSheetDialogData;
import kotlin.C20475j;
import kotlin.C53447i;
import kotlin.C53451i3;
import kotlin.C53498u;
import kotlin.C53512x1;
import kotlin.C53513x2;
import kotlin.C90423g0;
import kotlin.InterfaceC53449i1;
import kotlin.InterfaceC53450i2;
import kotlin.InterfaceC53486r;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.C41063f;
import kotlin.collections.C41081x;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.joda.time.DateTimeConstants;
import p163d.C21020d;
import p658v0.C76975c;
import p659v1.C77024i;
import p659v1.C77035t;
import p659v1.InterfaceC77038w;
import tz2.InterfaceC74590v;
import xv3.C84086k;
import xv3.C84143y0;
import xv3.InterfaceC84103o0;
import za3.C87004d;

/* compiled from: ThreeDotsMenusBottomSheetView.kt */
@Metadata(m122959d1 = {"\u00000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a=\u0010\b\u001a\u00020\u00042\u0006\u0010\u0001\u001a\u00020\u00002\u0014\b\u0002\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u00022\u000e\b\u0002\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00040\u0006H\u0007¢\u0006\u0004\b\b\u0010\t\u001aH\u0010\u0010\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\u00002!\u0010\u0005\u001a\u001d\u0012\u0013\u0012\u00110\u000b¢\u0006\f\b\f\u0012\b\b\r\u0012\u0004\b\b(\u000e\u0012\u0004\u0012\u00020\u00040\u00022\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00040\u0006H\u0003¢\u0006\u0004\b\u0010\u0010\u0011\u001a:\u0010\u0013\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\u00002!\u0010\u0012\u001a\u001d\u0012\u0013\u0012\u00110\u000b¢\u0006\f\b\f\u0012\b\b\r\u0012\u0004\b\b(\u000e\u0012\u0004\u0012\u00020\u00040\u0002H\u0007¢\u0006\u0004\b\u0013\u0010\u0014\u001aD\u0010\u0018\u001a\u00020\u00042\u0006\u0010\u0015\u001a\u00020\u000b2\b\b\u0002\u0010\u0017\u001a\u00020\u00162!\u0010\u0012\u001a\u001d\u0012\u0013\u0012\u00110\u000b¢\u0006\f\b\f\u0012\b\b\r\u0012\u0004\b\b(\u000e\u0012\u0004\u0012\u00020\u00040\u0002H\u0007¢\u0006\u0004\b\u0018\u0010\u0019¨\u0006\u001a"}, m122960d2 = {"Lcom/eg/shareduicomponents/lodging/propertyListing/threedotsmenu/data/ThreeDotsMenuActionsData;", "threeDotsMenuData", "Lkotlin/Function1;", "Lcom/eg/shareduicomponents/lodging/propertyListing/threedotsmenu/data/ThreeDotsMenuItemType;", "", "menuItemClick", "Lkotlin/Function0;", "onClose", "w", "(Lcom/eg/shareduicomponents/lodging/propertyListing/threedotsmenu/data/ThreeDotsMenuActionsData;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/a;II)V", "menuData", "Lcom/eg/shareduicomponents/lodging/propertyListing/threedotsmenu/data/ThreeDotsMenuItem;", "Lkotlin/ParameterName;", "name", "menuItem", "onCloseClick", "t", "(Lcom/eg/shareduicomponents/lodging/propertyListing/threedotsmenu/data/ThreeDotsMenuActionsData;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/a;I)V", "menuItemClicked", "l", "(Lcom/eg/shareduicomponents/lodging/propertyListing/threedotsmenu/data/ThreeDotsMenuActionsData;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;I)V", "menu", "Landroidx/compose/ui/Modifier;", "modifier", "p", "(Lcom/eg/shareduicomponents/lodging/propertyListing/threedotsmenu/data/ThreeDotsMenuItem;Landroidx/compose/ui/Modifier;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;II)V", "lodging_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: cf2.p */
/* loaded from: classes19.dex */
public final class C8141p {

    /* compiled from: ThreeDotsMenusBottomSheetView.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.lodging.propertyListing.threedotsmenu.ThreeDotsMenusBottomSheetViewKt$MenuContent$1$1", m123675f = "ThreeDotsMenusBottomSheetView.kt", m123676l = {DateTimeConstants.HOURS_PER_WEEK}, m123677m = "invokeSuspend")
    /* renamed from: cf2.p$a */
    public static final class a extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f41774d;

        /* renamed from: e */
        public final /* synthetic */ InterfaceC53449i1<Boolean> f41775e;

        /* renamed from: f */
        public final /* synthetic */ C3143y f41776f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(InterfaceC53449i1<Boolean> interfaceC53449i1, C3143y c3143y, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f41775e = interfaceC53449i1;
            this.f41776f = c3143y;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new a(this.f41775e, this.f41776f, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objM68194g = C23268a.m68194g();
            int i14 = this.f41774d;
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                if (this.f41775e.getValue().booleanValue()) {
                    this.f41774d = 1;
                    if (C84143y0.m264760b(1000L, this) == objM68194g) {
                        return objM68194g;
                    }
                }
                return Unit.f159932a;
            }
            if (i14 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m122984b(obj);
            this.f41776f.m13095g();
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((a) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: ThreeDotsMenusBottomSheetView.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.lodging.propertyListing.threedotsmenu.ThreeDotsMenusBottomSheetViewKt$ThreeDotsMenusBottomSheet$1$1", m123675f = "ThreeDotsMenusBottomSheetView.kt", m123676l = {116}, m123677m = "invokeSuspend")
    /* renamed from: cf2.p$b */
    public static final class b extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f41777d;

        /* renamed from: e */
        public final /* synthetic */ C2738f2 f41778e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(C2738f2 c2738f2, Continuation<? super b> continuation) {
            super(2, continuation);
            this.f41778e = c2738f2;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new b(this.f41778e, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objM68194g = C23268a.m68194g();
            int i14 = this.f41777d;
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                C2738f2 c2738f2 = this.f41778e;
                this.f41777d = 1;
                if (c2738f2.m10814n(this) == objM68194g) {
                    return objM68194g;
                }
            } else {
                if (i14 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.m122984b(obj);
            }
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((b) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: ThreeDotsMenusBottomSheetView.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: cf2.p$c */
    public static final class c implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ ThreeDotsMenuActionsData f41779d;

        /* renamed from: e */
        public final /* synthetic */ Function1<ThreeDotsMenuItem, Unit> f41780e;

        /* renamed from: f */
        public final /* synthetic */ InterfaceC84103o0 f41781f;

        /* renamed from: g */
        public final /* synthetic */ C2738f2 f41782g;

        /* compiled from: ThreeDotsMenusBottomSheetView.kt */
        @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
        @DebugMetadata(m123674c = "com.eg.shareduicomponents.lodging.propertyListing.threedotsmenu.ThreeDotsMenusBottomSheetViewKt$ThreeDotsMenusBottomSheet$2$1$1$1", m123675f = "ThreeDotsMenusBottomSheetView.kt", m123676l = {128}, m123677m = "invokeSuspend")
        /* renamed from: cf2.p$c$a */
        public static final class a extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

            /* renamed from: d */
            public int f41783d;

            /* renamed from: e */
            public final /* synthetic */ C2738f2 f41784e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(C2738f2 c2738f2, Continuation<? super a> continuation) {
                super(2, continuation);
                this.f41784e = c2738f2;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new a(this.f41784e, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                Object objM68194g = C23268a.m68194g();
                int i14 = this.f41783d;
                if (i14 == 0) {
                    ResultKt.m122984b(obj);
                    C2738f2 c2738f2 = this.f41784e;
                    this.f41783d = 1;
                    if (c2738f2.m10810j(this) == objM68194g) {
                        return objM68194g;
                    }
                } else {
                    if (i14 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.m122984b(obj);
                }
                return Unit.f159932a;
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
                return ((a) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        public c(ThreeDotsMenuActionsData threeDotsMenuActionsData, Function1<? super ThreeDotsMenuItem, Unit> function1, InterfaceC84103o0 interfaceC84103o0, C2738f2 c2738f2) {
            this.f41779d = threeDotsMenuActionsData;
            this.f41780e = function1;
            this.f41781f = interfaceC84103o0;
            this.f41782g = c2738f2;
        }

        /* renamed from: h */
        public static final Unit m33428h(Function1 function1, InterfaceC84103o0 interfaceC84103o0, C2738f2 c2738f2, ThreeDotsMenuItem actionType) {
            Intrinsics.checkNotNullParameter(actionType, "actionType");
            function1.invoke(actionType);
            C84086k.m264625d(interfaceC84103o0, null, null, new a(c2738f2, null), 3, null);
            return Unit.f159932a;
        }

        /* renamed from: g */
        public final void m33429g(InterfaceC3048a interfaceC3048a, int i14) {
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-450586435, i14, -1, "com.eg.shareduicomponents.lodging.propertyListing.threedotsmenu.ThreeDotsMenusBottomSheet.<anonymous> (ThreeDotsMenusBottomSheetView.kt:125)");
            }
            ThreeDotsMenuActionsData threeDotsMenuActionsData = this.f41779d;
            interfaceC3048a.mo12271u(228833196);
            boolean zMo12268t = interfaceC3048a.mo12268t(this.f41780e) | interfaceC3048a.mo12203Q(this.f41781f) | interfaceC3048a.mo12203Q(this.f41782g);
            final Function1<ThreeDotsMenuItem, Unit> function1 = this.f41780e;
            final InterfaceC84103o0 interfaceC84103o0 = this.f41781f;
            final C2738f2 c2738f2 = this.f41782g;
            Object objMo12199O = interfaceC3048a.mo12199O();
            if (zMo12268t || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function1() { // from class: cf2.q
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C8141p.c.m33428h(function1, interfaceC84103o0, c2738f2, (ThreeDotsMenuItem) obj);
                    }
                };
                interfaceC3048a.mo12187I(objMo12199O);
            }
            interfaceC3048a.mo12262r();
            C8141p.m33412l(threeDotsMenuActionsData, (Function1) objMo12199O, interfaceC3048a, 0);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            m33429g(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: ThreeDotsMenusBottomSheetView.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.lodging.propertyListing.threedotsmenu.ThreeDotsMenusBottomSheetViewKt$ThreeDotsMenusBottomSheetView$3$1", m123675f = "ThreeDotsMenusBottomSheetView.kt", m123676l = {}, m123677m = "invokeSuspend")
    /* renamed from: cf2.p$d */
    public static final class d extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f41785d;

        /* renamed from: e */
        public final /* synthetic */ ThreeDotsMenuActionsData f41786e;

        /* renamed from: f */
        public final /* synthetic */ C20475j f41787f;

        /* renamed from: g */
        public final /* synthetic */ InterfaceC74590v f41788g;

        /* renamed from: h */
        public final /* synthetic */ Function1<ThreeDotsMenuItemType, Unit> f41789h;

        /* renamed from: i */
        public final /* synthetic */ Function0<Unit> f41790i;

        /* compiled from: ThreeDotsMenusBottomSheetView.kt */
        @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
        @SourceDebugExtension
        /* renamed from: cf2.p$d$a */
        public static final class a implements Function2<InterfaceC3048a, Integer, Unit> {

            /* renamed from: d */
            public final /* synthetic */ ThreeDotsMenuActionsData f41791d;

            /* renamed from: e */
            public final /* synthetic */ InterfaceC74590v f41792e;

            /* renamed from: f */
            public final /* synthetic */ Function1<ThreeDotsMenuItemType, Unit> f41793f;

            /* renamed from: g */
            public final /* synthetic */ C20475j f41794g;

            /* renamed from: h */
            public final /* synthetic */ Function0<Unit> f41795h;

            /* JADX WARN: Multi-variable type inference failed */
            public a(ThreeDotsMenuActionsData threeDotsMenuActionsData, InterfaceC74590v interfaceC74590v, Function1<? super ThreeDotsMenuItemType, Unit> function1, C20475j c20475j, Function0<Unit> function0) {
                this.f41791d = threeDotsMenuActionsData;
                this.f41792e = interfaceC74590v;
                this.f41793f = function1;
                this.f41794g = c20475j;
                this.f41795h = function0;
            }

            /* renamed from: i */
            public static final Unit m33432i(InterfaceC74590v interfaceC74590v, Function1 function1, ThreeDotsMenuItem menuItem) {
                Intrinsics.checkNotNullParameter(menuItem, "menuItem");
                interfaceC74590v.track(ProductMenuSelected.INSTANCE.m86700a(new Event(null, null, null, null, 15, null), new Experience(ClickstreamConstants.SEARCH_RESULTS_PAGE)).m86699a(), menuItem.getAnalyticsPayload());
                function1.invoke(menuItem.getEventType());
                return Unit.f159932a;
            }

            /* renamed from: k */
            public static final Unit m33433k(InterfaceC74590v interfaceC74590v, ThreeDotsMenuActionsData threeDotsMenuActionsData, C20475j c20475j, Function0 function0) {
                interfaceC74590v.track(ProductMenuClosed.INSTANCE.m78901a(new f81.Event(null, null, null, null, 15, null), new f81.Experience(ClickstreamConstants.SEARCH_RESULTS_PAGE)).m78900a(), threeDotsMenuActionsData.getMenu().getCloseAnalytics());
                c20475j.m59708g();
                function0.invoke();
                return Unit.f159932a;
            }

            /* renamed from: h */
            public final void m33434h(InterfaceC3048a interfaceC3048a, int i14) {
                if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                    interfaceC3048a.mo12256p();
                    return;
                }
                if (C3049b.m12463J()) {
                    C3049b.m12472S(-2129208808, i14, -1, "com.eg.shareduicomponents.lodging.propertyListing.threedotsmenu.ThreeDotsMenusBottomSheetView.<anonymous>.<anonymous>.<anonymous> (ThreeDotsMenusBottomSheetView.kt:69)");
                }
                ThreeDotsMenuActionsData threeDotsMenuActionsData = this.f41791d;
                interfaceC3048a.mo12271u(318895822);
                boolean zMo12203Q = interfaceC3048a.mo12203Q(this.f41792e) | interfaceC3048a.mo12268t(this.f41793f);
                final InterfaceC74590v interfaceC74590v = this.f41792e;
                final Function1<ThreeDotsMenuItemType, Unit> function1 = this.f41793f;
                Object objMo12199O = interfaceC3048a.mo12199O();
                if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O = new Function1() { // from class: cf2.r
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return C8141p.d.a.m33432i(interfaceC74590v, function1, (ThreeDotsMenuItem) obj);
                        }
                    };
                    interfaceC3048a.mo12187I(objMo12199O);
                }
                Function1 function12 = (Function1) objMo12199O;
                interfaceC3048a.mo12262r();
                interfaceC3048a.mo12271u(318873781);
                boolean zMo12203Q2 = interfaceC3048a.mo12203Q(this.f41792e) | interfaceC3048a.mo12203Q(this.f41791d) | interfaceC3048a.mo12203Q(this.f41794g) | interfaceC3048a.mo12268t(this.f41795h);
                final InterfaceC74590v interfaceC74590v2 = this.f41792e;
                final ThreeDotsMenuActionsData threeDotsMenuActionsData2 = this.f41791d;
                final C20475j c20475j = this.f41794g;
                final Function0<Unit> function0 = this.f41795h;
                Object objMo12199O2 = interfaceC3048a.mo12199O();
                if (zMo12203Q2 || objMo12199O2 == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O2 = new Function0() { // from class: cf2.s
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return C8141p.d.a.m33433k(interfaceC74590v2, threeDotsMenuActionsData2, c20475j, function0);
                        }
                    };
                    interfaceC3048a.mo12187I(objMo12199O2);
                }
                interfaceC3048a.mo12262r();
                C8141p.m33420t(threeDotsMenuActionsData, function12, (Function0) objMo12199O2, interfaceC3048a, 0);
                if (C3049b.m12463J()) {
                    C3049b.m12471R();
                }
            }

            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
                m33434h(interfaceC3048a, num.intValue());
                return Unit.f159932a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public d(ThreeDotsMenuActionsData threeDotsMenuActionsData, C20475j c20475j, InterfaceC74590v interfaceC74590v, Function1<? super ThreeDotsMenuItemType, Unit> function1, Function0<Unit> function0, Continuation<? super d> continuation) {
            super(2, continuation);
            this.f41786e = threeDotsMenuActionsData;
            this.f41787f = c20475j;
            this.f41788g = interfaceC74590v;
            this.f41789h = function1;
            this.f41790i = function0;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new d(this.f41786e, this.f41787f, this.f41788g, this.f41789h, this.f41790i, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            C23268a.m68194g();
            if (this.f41785d != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m122984b(obj);
            if (this.f41786e.getShowBottomSheet()) {
                C20475j.m59705i(this.f41787f, new BottomSheetDialogData(null, C76975c.m241306c(-2129208808, true, new a(this.f41786e, this.f41788g, this.f41789h, this.f41787f, this.f41790i)), 0, 5, null), false, false, 6, null);
            }
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((d) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: ThreeDotsMenusBottomSheetView.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: cf2.p$e */
    public /* synthetic */ class e {

        /* renamed from: a */
        public static final /* synthetic */ int[] f41796a;

        static {
            int[] iArr = new int[CompareButtonState.values().length];
            try {
                iArr[CompareButtonState.COMPARE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[CompareButtonState.SELECTED.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[CompareButtonState.UNSELECTED.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            f41796a = iArr;
        }
    }

    /* renamed from: l */
    public static final void m33412l(@NotNull final ThreeDotsMenuActionsData menuData, @NotNull final Function1<? super ThreeDotsMenuItem, Unit> menuItemClicked, InterfaceC3048a interfaceC3048a, final int i14) {
        Set setM123634j;
        InterfaceC3048a interfaceC3048a2;
        C3143y c3143y;
        boolean z14;
        int i15;
        InterfaceC53449i1 interfaceC53449i1;
        InterfaceC3048a interfaceC3048a3;
        Intrinsics.checkNotNullParameter(menuData, "menuData");
        Intrinsics.checkNotNullParameter(menuItemClicked, "menuItemClicked");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(1328566998);
        int i16 = (i14 & 6) == 0 ? (interfaceC3048aMo12172C.mo12203Q(menuData) ? 4 : 2) | i14 : i14;
        if ((i14 & 48) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12203Q(menuItemClicked) ? 32 : 16;
        }
        int i17 = i16;
        if ((i17 & 19) == 18 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            interfaceC3048a2 = interfaceC3048aMo12172C;
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(1328566998, i17, -1, "com.eg.shareduicomponents.lodging.propertyListing.threedotsmenu.MenuContent (ThreeDotsMenusBottomSheetView.kt:145)");
            }
            interfaceC3048aMo12172C.mo12271u(-281213601);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            InterfaceC3048a.Companion companion = InterfaceC3048a.INSTANCE;
            if (objMo12199O == companion.m12453a()) {
                objMo12199O = new C3143y();
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            C3143y c3143y2 = (C3143y) objMo12199O;
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048aMo12172C.mo12271u(-281211932);
            Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
            if (objMo12199O2 == companion.m12453a()) {
                objMo12199O2 = C53513x2.m167685f(Boolean.FALSE, null, 2, null);
                interfaceC3048aMo12172C.mo12187I(objMo12199O2);
            }
            final InterfaceC53449i1 interfaceC53449i12 = (InterfaceC53449i1) objMo12199O2;
            interfaceC3048aMo12172C.mo12262r();
            int i18 = e.f41796a[menuData.getCompareButtonState().ordinal()];
            boolean z15 = true;
            if (i18 == 1) {
                setM123634j = C41081x.m123634j(ThreeDotsMenuItemType.COMPARE_UNSELECT, ThreeDotsMenuItemType.COMPARE_SELECT);
            } else if (i18 == 2) {
                setM123634j = C41081x.m123634j(ThreeDotsMenuItemType.COMPARE_SELECT, ThreeDotsMenuItemType.COMPARE);
            } else {
                if (i18 != 3) {
                    throw new NoWhenBranchMatchedException();
                }
                setM123634j = C41081x.m123634j(ThreeDotsMenuItemType.COMPARE_UNSELECT, ThreeDotsMenuItemType.COMPARE);
            }
            List<ThreeDotsMenuItem> items = menuData.getMenu().getItems();
            ArrayList arrayList = new ArrayList();
            for (Object obj : items) {
                if (!setM123634j.contains(((ThreeDotsMenuItem) obj).getEventType())) {
                    arrayList.add(obj);
                }
            }
            Boolean bool = Boolean.TRUE;
            interfaceC3048aMo12172C.mo12271u(-281189802);
            Object objMo12199O3 = interfaceC3048aMo12172C.mo12199O();
            if (objMo12199O3 == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O3 = new a(interfaceC53449i12, c3143y2, null);
                interfaceC3048aMo12172C.mo12187I(objMo12199O3);
            }
            interfaceC3048aMo12172C.mo12262r();
            C90423g0.m167427g(bool, (Function2) objMo12199O3, interfaceC3048aMo12172C, 6);
            Modifier modifierM7350m = C1998d1.m7350m(C2043r1.m7573h(Modifier.INSTANCE, 0.0f, 1, null), 0.0f, C18518c.f60317a.m48120B5(interfaceC3048aMo12172C, C18518c.f60318b), 1, null);
            InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(C2008g.f10113a.m7427h(), InterfaceC3070c.INSTANCE.m12808k(), interfaceC3048aMo12172C, 0);
            int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048aMo12172C, modifierM7350m);
            InterfaceC3377c.Companion companion2 = InterfaceC3377c.INSTANCE;
            Function0<InterfaceC3377c> function0M14357a = companion2.m14357a();
            if (interfaceC3048aMo12172C.mo12178E() == null) {
                C53447i.m167447c();
            }
            interfaceC3048aMo12172C.mo12250n();
            if (interfaceC3048aMo12172C.getInserting()) {
                interfaceC3048aMo12172C.mo12213V(function0M14357a);
            } else {
                interfaceC3048aMo12172C.mo12241j();
            }
            InterfaceC3048a interfaceC3048aM167455a = C53451i3.m167455a(interfaceC3048aMo12172C);
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7539a, companion2.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion2.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion2.m14358b();
            if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
            }
            C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion2.m14362f());
            C2044s c2044s = C2044s.f10280a;
            interfaceC3048aMo12172C.mo12271u(-1111690412);
            int i19 = 0;
            for (Object obj2 : arrayList) {
                int i24 = i19 + 1;
                if (i19 < 0) {
                    C41063f.m123537x();
                }
                ThreeDotsMenuItem threeDotsMenuItem = (ThreeDotsMenuItem) obj2;
                if (i19 == 0) {
                    interfaceC3048aMo12172C.mo12271u(978416187);
                    Modifier modifierM6657c = FocusableKt.m6657c(C3144z.m13102a(Modifier.INSTANCE, c3143y2), z15, null, 2, null);
                    interfaceC3048aMo12172C.mo12271u(-1492449604);
                    Object objMo12199O4 = interfaceC3048aMo12172C.mo12199O();
                    if (objMo12199O4 == InterfaceC3048a.INSTANCE.m12453a()) {
                        objMo12199O4 = new Function1() { // from class: cf2.k
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj3) {
                                return C8141p.m33413m(interfaceC53449i12, (InterfaceC3348w) obj3);
                            }
                        };
                        interfaceC3048aMo12172C.mo12187I(objMo12199O4);
                    }
                    interfaceC3048aMo12172C.mo12262r();
                    m33416p(threeDotsMenuItem, C3343t0.m14150a(modifierM6657c, (Function1) objMo12199O4), menuItemClicked, interfaceC3048aMo12172C, (i17 << 3) & 896, 0);
                    interfaceC3048aMo12172C.mo12262r();
                    i15 = i17;
                    c3143y = c3143y2;
                    interfaceC53449i1 = interfaceC53449i12;
                    z14 = z15;
                    interfaceC3048a3 = interfaceC3048aMo12172C;
                } else {
                    interfaceC3048aMo12172C.mo12271u(978770114);
                    interfaceC3048aMo12172C.mo12271u(-1492445641);
                    boolean z16 = (i17 & 112) == 32 ? z15 : false;
                    Object objMo12199O5 = interfaceC3048aMo12172C.mo12199O();
                    if (z16 || objMo12199O5 == InterfaceC3048a.INSTANCE.m12453a()) {
                        objMo12199O5 = new Function1() { // from class: cf2.l
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj3) {
                                return C8141p.m33414n(menuItemClicked, (ThreeDotsMenuItem) obj3);
                            }
                        };
                        interfaceC3048aMo12172C.mo12187I(objMo12199O5);
                    }
                    Function1 function1 = (Function1) objMo12199O5;
                    interfaceC3048aMo12172C.mo12262r();
                    c3143y = c3143y2;
                    z14 = z15;
                    i15 = i17;
                    interfaceC53449i1 = interfaceC53449i12;
                    interfaceC3048a3 = interfaceC3048aMo12172C;
                    m33416p(threeDotsMenuItem, null, function1, interfaceC3048a3, 0, 2);
                    interfaceC3048a3.mo12262r();
                }
                i17 = i15;
                z15 = z14;
                interfaceC3048aMo12172C = interfaceC3048a3;
                c3143y2 = c3143y;
                interfaceC53449i12 = interfaceC53449i1;
                i19 = i24;
            }
            interfaceC3048a2 = interfaceC3048aMo12172C;
            interfaceC3048a2.mo12262r();
            interfaceC3048a2.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048a2.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: cf2.m
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj3, Object obj4) {
                    return C8141p.m33415o(menuData, menuItemClicked, i14, (InterfaceC3048a) obj3, ((Integer) obj4).intValue());
                }
            });
        }
    }

    /* renamed from: m */
    public static final Unit m33413m(InterfaceC53449i1 interfaceC53449i1, InterfaceC3348w it) {
        Intrinsics.checkNotNullParameter(it, "it");
        interfaceC53449i1.setValue(Boolean.TRUE);
        return Unit.f159932a;
    }

    /* renamed from: n */
    public static final Unit m33414n(Function1 function1, ThreeDotsMenuItem it) {
        Intrinsics.checkNotNullParameter(it, "it");
        function1.invoke(it);
        return Unit.f159932a;
    }

    /* renamed from: o */
    public static final Unit m33415o(ThreeDotsMenuActionsData threeDotsMenuActionsData, Function1 function1, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m33412l(threeDotsMenuActionsData, function1, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x0051  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0054  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x0076  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x0078  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x007c  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x0083  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x00b0  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x00b3  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x00ce  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x00d0  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x00e4  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x0117  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x014c  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x0158  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x015c  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x0189  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x01ba  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x01c0  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x0234  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x023e  */
    /* JADX WARN: Removed duplicated region for block: B:88:? A[RETURN, SYNTHETIC] */
    /* renamed from: p */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m33416p(@org.jetbrains.annotations.NotNull final com.p063eg.shareduicomponents.lodging.propertyListing.threedotsmenu.data.ThreeDotsMenuItem r24, androidx.compose.p019ui.Modifier r25, @org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function1<? super com.p063eg.shareduicomponents.lodging.propertyListing.threedotsmenu.data.ThreeDotsMenuItem, kotlin.Unit> r26, androidx.compose.runtime.InterfaceC3048a r27, final int r28, final int r29) {
        /*
            Method dump skipped, instructions count: 585
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: cf2.C8141p.m33416p(com.eg.shareduicomponents.lodging.propertyListing.threedotsmenu.data.ThreeDotsMenuItem, androidx.compose.ui.Modifier, kotlin.jvm.functions.Function1, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: q */
    public static final Unit m33417q(Function1 function1, ThreeDotsMenuItem threeDotsMenuItem) {
        function1.invoke(threeDotsMenuItem);
        return Unit.f159932a;
    }

    /* renamed from: r */
    public static final Unit m33418r(ThreeDotsMenuItem threeDotsMenuItem, InterfaceC77038w clearAndSetSemantics) {
        Intrinsics.checkNotNullParameter(clearAndSetSemantics, "$this$clearAndSetSemantics");
        C77035t.m241632d0(clearAndSetSemantics, threeDotsMenuItem.getItem().getAccessibility());
        C77035t.m241654o0(clearAndSetSemantics, C77024i.INSTANCE.m241445a());
        C77035t.m241666u0(clearAndSetSemantics, threeDotsMenuItem.getItem().getPrimary());
        return Unit.f159932a;
    }

    /* renamed from: s */
    public static final Unit m33419s(ThreeDotsMenuItem threeDotsMenuItem, Modifier modifier, Function1 function1, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m33416p(threeDotsMenuItem, modifier, function1, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: t */
    public static final void m33420t(final ThreeDotsMenuActionsData threeDotsMenuActionsData, final Function1<? super ThreeDotsMenuItem, Unit> function1, final Function0<Unit> function0, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        int i16;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(1167317752);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(threeDotsMenuActionsData) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(function1) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(function0) ? 256 : 128;
        }
        int i17 = i15;
        if ((i17 & 147) == 146 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(1167317752, i17, -1, "com.eg.shareduicomponents.lodging.propertyListing.threedotsmenu.ThreeDotsMenusBottomSheet (ThreeDotsMenusBottomSheetView.kt:108)");
            }
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            InterfaceC3048a.Companion companion = InterfaceC3048a.INSTANCE;
            if (objMo12199O == companion.m12453a()) {
                C53498u c53498u = new C53498u(C90423g0.m167431k(EmptyCoroutineContext.f160155d, interfaceC3048aMo12172C));
                interfaceC3048aMo12172C.mo12187I(c53498u);
                objMo12199O = c53498u;
            }
            InterfaceC84103o0 coroutineScope = ((C53498u) objMo12199O).getCoroutineScope();
            EnumC2743g2 enumC2743g2 = EnumC2743g2.Expanded;
            C2738f2 c2738f2M10779j = C2733e2.m10779j(enumC2743g2, null, null, false, interfaceC3048aMo12172C, 6, 14);
            Boolean bool = Boolean.TRUE;
            interfaceC3048aMo12172C.mo12271u(-600468276);
            boolean zMo12203Q = interfaceC3048aMo12172C.mo12203Q(c2738f2M10779j);
            Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
            if (zMo12203Q || objMo12199O2 == companion.m12453a()) {
                objMo12199O2 = new b(c2738f2M10779j, null);
                interfaceC3048aMo12172C.mo12187I(objMo12199O2);
            }
            interfaceC3048aMo12172C.mo12262r();
            C90423g0.m167427g(bool, (Function2) objMo12199O2, interfaceC3048aMo12172C, 6);
            interfaceC3048aMo12172C.mo12271u(-600466679);
            if (c2738f2M10779j.m10805e() == enumC2743g2) {
                i16 = i17;
                C87004d.m273024e(new AbstractC7990d.c(false, C76975c.m241308e(-450586435, true, new c(threeDotsMenuActionsData, function1, coroutineScope, c2738f2M10779j), interfaceC3048aMo12172C, 54)), null, c2738f2M10779j, false, false, false, null, interfaceC3048aMo12172C, AbstractC7990d.c.f41033d | 24576 | (C2738f2.f14586e << 6), 106);
            } else {
                i16 = i17;
                function0.invoke();
            }
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048aMo12172C.mo12271u(-600449419);
            boolean z14 = (i16 & 896) == 256;
            Object objMo12199O3 = interfaceC3048aMo12172C.mo12199O();
            if (z14 || objMo12199O3 == companion.m12453a()) {
                objMo12199O3 = new Function0() { // from class: cf2.i
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return C8141p.m33421u(function0);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O3);
            }
            interfaceC3048aMo12172C.mo12262r();
            C21020d.m61607a(false, (Function0) objMo12199O3, interfaceC3048aMo12172C, 0, 1);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: cf2.j
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C8141p.m33422v(threeDotsMenuActionsData, function1, function0, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: u */
    public static final Unit m33421u(Function0 function0) {
        function0.invoke();
        return Unit.f159932a;
    }

    /* renamed from: v */
    public static final Unit m33422v(ThreeDotsMenuActionsData threeDotsMenuActionsData, Function1 function1, Function0 function0, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m33420t(threeDotsMenuActionsData, function1, function0, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x004b  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0050  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0067  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x0075  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x0077  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x0097  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x009a  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x00ba  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x00c1  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x00df  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x0124  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x0126  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x012d  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x013c  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x015a  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x0165  */
    /* JADX WARN: Removed duplicated region for block: B:82:? A[RETURN, SYNTHETIC] */
    /* renamed from: w */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m33423w(@org.jetbrains.annotations.NotNull final com.p063eg.shareduicomponents.lodging.propertyListing.threedotsmenu.data.ThreeDotsMenuActionsData r16, kotlin.jvm.functions.Function1<? super com.p063eg.shareduicomponents.lodging.propertyListing.threedotsmenu.data.ThreeDotsMenuItemType, kotlin.Unit> r17, kotlin.jvm.functions.Function0<kotlin.Unit> r18, androidx.compose.runtime.InterfaceC3048a r19, final int r20, final int r21) {
        /*
            Method dump skipped, instructions count: 371
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: cf2.C8141p.m33423w(com.eg.shareduicomponents.lodging.propertyListing.threedotsmenu.data.ThreeDotsMenuActionsData, kotlin.jvm.functions.Function1, kotlin.jvm.functions.Function0, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: x */
    public static final Unit m33424x(ThreeDotsMenuItemType it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.f159932a;
    }

    /* renamed from: y */
    public static final Unit m33425y() {
        return Unit.f159932a;
    }

    /* renamed from: z */
    public static final Unit m33426z(ThreeDotsMenuActionsData threeDotsMenuActionsData, Function1 function1, Function0 function0, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m33423w(threeDotsMenuActionsData, function1, function0, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }
}
