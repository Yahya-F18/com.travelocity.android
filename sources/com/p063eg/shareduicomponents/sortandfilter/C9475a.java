package com.p063eg.shareduicomponents.sortandfilter;

import android.content.res.Resources;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.focus.C3143y;
import androidx.compose.p019ui.focus.InterfaceC3127m;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import ar2.InterfaceC5119b;
import ar2.OptionSelection;
import com.expedia.bookings.launch.referral.landing.IdentifiersLandingPage;
import com.expedia.bookingservicing.changeBooking.flight.utils.UrlParamsAndKeys;
import com.expediagroup.egds.components.core.composables.C18446o;
import com.p063eg.shareduicomponents.sortandfilter.C9475a;
import cr2.C20539a;
import du3.C23268a;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import jc3.C36494c;
import jc3.EGDSCheckboxComposableAttributes;
import jr2.C37919a;
import jr2.C37920b;
import ke.ClientSideAnalytics;
import kotlin.C53512x1;
import kotlin.C90423g0;
import kotlin.InterfaceC53426d3;
import kotlin.InterfaceC53449i1;
import kotlin.InterfaceC53450i2;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.C41063f;
import kotlin.collections.C41064g;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kr2.C41583c;
import md0.vr0;
import md0.xk3;
import nr2.C55920a;
import okhttp3.internal.http2.Http2;
import okio.Segment;
import or2.C58282h;
import org.jetbrains.annotations.NotNull;
import p658v0.C76975c;
import p658v0.InterfaceC76973a;
import p689w1.EnumC78664a;
import p813zj.ShoppingMultiSelectionField;
import p813zj.ShoppingSelectableFilterOption;
import p813zj.ShoppingSelectionExpando;
import p813zj.ShoppingSortAndFilterOptionFields;
import p813zj.UisPrimeMessages;
import rz2.C66903q;
import s72.C68042r;
import tz2.InterfaceC74589u;
import tz2.InterfaceC74590v;
import tz2.InterfaceC74591w;
import vj0.InterfaceC77835d;
import xv3.C84143y0;
import xv3.InterfaceC84103o0;
import zq2.C88399x1;

/* compiled from: ShoppingMultiSelectionField.kt */
@Metadata(m122959d1 = {"\u0000f\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0003\u001a7\u0010\t\u001a\u00020\u00062\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0016\u0010\b\u001a\u0012\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u0004j\u0002`\u0007H\u0001¢\u0006\u0004\b\t\u0010\n\u001am\u0010\u0017\u001a\u00020\u00062\u001e\u0010\u0010\u001a\u001a\u0012\u0016\u0012\u0014\u0012\u0004\u0012\u00020\r\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000f0\u000e0\f0\u000b2\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00110\u000b2\u0016\u0010\b\u001a\u0012\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u0004j\u0002`\u00072\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0003\u001a\u00020\u0002H\u0001¢\u0006\u0004\b\u0017\u0010\u0018\u001aW\u0010 \u001a\u00020\u00062\b\u0010\u001a\u001a\u0004\u0018\u00010\u00192\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00110\u000b2\u0006\u0010\u001c\u001a\u00020\u001b2\u0006\u0010\u0016\u001a\u00020\u00152\u000e\b\u0002\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u00060\u001d2\u000e\b\u0002\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u00060\u001dH\u0001¢\u0006\u0004\b \u0010!*$\b\u0000\u0010\b\"\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u00042\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u0004¨\u0006%²\u0006\f\u0010#\u001a\u00020\"8\nX\u008a\u0084\u0002²\u0006\u000e\u0010$\u001a\u00020\"8\n@\nX\u008a\u008e\u0002"}, m122960d2 = {"Lzj/c5;", "selectionField", "Lor2/h;", "viewModel", "Lkotlin/Function1;", "Lar2/b;", "", "Lcom/eg/shareduicomponents/sortandfilter/onCheckBoxClicked;", "onCheckBoxClicked", "g", "(Lzj/c5;Lor2/h;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;I)V", "", "Lkotlin/Pair;", "Lzj/c5$b;", "Ln0/i1;", "Lw1/a;", UrlParamsAndKeys.optionsParam, "Landroidx/compose/ui/focus/y;", "focusRequesters", "Lvj0/d;", "signalProvider", "Ltz2/v;", "tracking", "j", "(Ljava/util/List;Ljava/util/List;Lkotlin/jvm/functions/Function1;Lvj0/d;Ltz2/v;Lor2/h;Landroidx/compose/runtime/a;I)V", "Lzj/b8;", "expando", "", "focusIndex", "Lkotlin/Function0;", "expandedContent", "collapsedContent", "n", "(Lzj/b8;Ljava/util/List;ILtz2/v;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/a;II)V", "", IdentifiersLandingPage.TEST_TAG_LOADING, "expanded", "sort-and-filter_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: com.eg.shareduicomponents.sortandfilter.a */
/* loaded from: classes2.dex */
public final class C9475a {

    /* compiled from: ShoppingMultiSelectionField.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: com.eg.shareduicomponents.sortandfilter.a$a */
    public static final class a implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ List<Pair<ShoppingMultiSelectionField.MultiSelectionOption, InterfaceC53449i1<EnumC78664a>>> f46171d;

        /* renamed from: e */
        public final /* synthetic */ List<C3143y> f46172e;

        /* renamed from: f */
        public final /* synthetic */ Function1<InterfaceC5119b, Unit> f46173f;

        /* renamed from: g */
        public final /* synthetic */ InterfaceC77835d f46174g;

        /* renamed from: h */
        public final /* synthetic */ InterfaceC74590v f46175h;

        /* renamed from: i */
        public final /* synthetic */ C58282h f46176i;

        /* JADX WARN: Multi-variable type inference failed */
        public a(List<? extends Pair<ShoppingMultiSelectionField.MultiSelectionOption, ? extends InterfaceC53449i1<EnumC78664a>>> list, List<C3143y> list2, Function1<? super InterfaceC5119b, Unit> function1, InterfaceC77835d interfaceC77835d, InterfaceC74590v interfaceC74590v, C58282h c58282h) {
            this.f46171d = list;
            this.f46172e = list2;
            this.f46173f = function1;
            this.f46174g = interfaceC77835d;
            this.f46175h = interfaceC74590v;
            this.f46176i = c58282h;
        }

        /* renamed from: a */
        public final void m37026a(InterfaceC3048a interfaceC3048a, int i14) {
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-115197598, i14, -1, "com.eg.shareduicomponents.sortandfilter.ShoppingMultiSelectionField.<anonymous>.<anonymous> (ShoppingMultiSelectionField.kt:115)");
            }
            C9475a.m37016j(this.f46171d, this.f46172e, this.f46173f, this.f46174g, this.f46175h, this.f46176i, interfaceC3048a, 0);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            m37026a(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: ShoppingMultiSelectionField.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: com.eg.shareduicomponents.sortandfilter.a$b */
    public static final class b implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ List<Pair<ShoppingMultiSelectionField.MultiSelectionOption, InterfaceC53449i1<EnumC78664a>>> f46177d;

        /* renamed from: e */
        public final /* synthetic */ List<C3143y> f46178e;

        /* renamed from: f */
        public final /* synthetic */ Function1<InterfaceC5119b, Unit> f46179f;

        /* renamed from: g */
        public final /* synthetic */ InterfaceC77835d f46180g;

        /* renamed from: h */
        public final /* synthetic */ InterfaceC74590v f46181h;

        /* renamed from: i */
        public final /* synthetic */ C58282h f46182i;

        /* JADX WARN: Multi-variable type inference failed */
        public b(List<? extends Pair<ShoppingMultiSelectionField.MultiSelectionOption, ? extends InterfaceC53449i1<EnumC78664a>>> list, List<C3143y> list2, Function1<? super InterfaceC5119b, Unit> function1, InterfaceC77835d interfaceC77835d, InterfaceC74590v interfaceC74590v, C58282h c58282h) {
            this.f46177d = list;
            this.f46178e = list2;
            this.f46179f = function1;
            this.f46180g = interfaceC77835d;
            this.f46181h = interfaceC74590v;
            this.f46182i = c58282h;
        }

        /* renamed from: a */
        public final void m37027a(InterfaceC3048a interfaceC3048a, int i14) {
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(1110468195, i14, -1, "com.eg.shareduicomponents.sortandfilter.ShoppingMultiSelectionField.<anonymous>.<anonymous> (ShoppingMultiSelectionField.kt:125)");
            }
            C9475a.m37016j(this.f46177d, this.f46178e, this.f46179f, this.f46180g, this.f46181h, this.f46182i, interfaceC3048a, 0);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            m37027a(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: ShoppingMultiSelectionField.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.sortandfilter.ShoppingMultiSelectionFieldKt$ShoppingMultiSelectionField$3$optionsAndStates$1$1$1", m123675f = "ShoppingMultiSelectionField.kt", m123676l = {}, m123677m = "invokeSuspend")
    @SourceDebugExtension
    /* renamed from: com.eg.shareduicomponents.sortandfilter.a$c */
    public static final class c extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f46183d;

        /* renamed from: e */
        public /* synthetic */ Object f46184e;

        /* renamed from: f */
        public final /* synthetic */ ShoppingSelectableFilterOption f46185f;

        /* renamed from: g */
        public final /* synthetic */ InterfaceC77835d f46186g;

        /* renamed from: h */
        public final /* synthetic */ Function1<InterfaceC5119b, Unit> f46187h;

        /* renamed from: i */
        public final /* synthetic */ InterfaceC53449i1<EnumC78664a> f46188i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public c(ShoppingSelectableFilterOption shoppingSelectableFilterOption, InterfaceC77835d interfaceC77835d, Function1<? super InterfaceC5119b, Unit> function1, InterfaceC53449i1<EnumC78664a> interfaceC53449i1, Continuation<? super c> continuation) {
            super(2, continuation);
            this.f46185f = shoppingSelectableFilterOption;
            this.f46186g = interfaceC77835d;
            this.f46187h = function1;
            this.f46188i = interfaceC53449i1;
        }

        /* renamed from: w */
        public static final Unit m37030w(List list, ShoppingSelectableFilterOption shoppingSelectableFilterOption, Function1 function1, final InterfaceC53449i1 interfaceC53449i1, C41583c c41583c) {
            if (list.contains(c41583c.getTopic())) {
                C37920b.m113643c(shoppingSelectableFilterOption, c41583c, new Function1() { // from class: zq2.w
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C9475a.c.m37031x(interfaceC53449i1, (EnumC78664a) obj);
                    }
                }, function1);
            }
            return Unit.f159932a;
        }

        /* renamed from: x */
        public static final Unit m37031x(InterfaceC53449i1 interfaceC53449i1, EnumC78664a enumC78664a) {
            interfaceC53449i1.setValue(enumC78664a);
            return Unit.f159932a;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            c cVar = new c(this.f46185f, this.f46186g, this.f46187h, this.f46188i, continuation);
            cVar.f46184e = obj;
            return cVar;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            C23268a.m68194g();
            if (this.f46183d != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m122984b(obj);
            InterfaceC84103o0 interfaceC84103o0 = (InterfaceC84103o0) this.f46184e;
            List<ShoppingSelectableFilterOption.Receiver> listM275369i = this.f46185f.m275369i();
            if (listM275369i != null) {
                List<ShoppingSelectableFilterOption.Receiver> list = listM275369i;
                final ArrayList arrayList = new ArrayList(C41064g.m123540y(list, 10));
                Iterator<T> it = list.iterator();
                while (it.hasNext()) {
                    arrayList.add(((ShoppingSelectableFilterOption.Receiver) it.next()).getSortAndFilterSignalReceiver().getSignalId());
                }
                InterfaceC77835d interfaceC77835d = this.f46186g;
                final ShoppingSelectableFilterOption shoppingSelectableFilterOption = this.f46185f;
                final Function1<InterfaceC5119b, Unit> function1 = this.f46187h;
                final InterfaceC53449i1<EnumC78664a> interfaceC53449i1 = this.f46188i;
                C37920b.m113646f(interfaceC77835d, interfaceC84103o0, new Function1() { // from class: zq2.v
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj2) {
                        return C9475a.c.m37030w(arrayList, shoppingSelectableFilterOption, function1, interfaceC53449i1, (C41583c) obj2);
                    }
                });
            }
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((c) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: ShoppingMultiSelectionField.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: com.eg.shareduicomponents.sortandfilter.a$d */
    public static final class d implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ Function2<InterfaceC3048a, Integer, Unit> f46189d;

        /* renamed from: e */
        public final /* synthetic */ InterfaceC3127m f46190e;

        /* renamed from: f */
        public final /* synthetic */ List<C3143y> f46191f;

        /* renamed from: g */
        public final /* synthetic */ int f46192g;

        /* renamed from: h */
        public final /* synthetic */ InterfaceC74589u f46193h;

        /* renamed from: i */
        public final /* synthetic */ InterfaceC53449i1<Boolean> f46194i;

        /* compiled from: ShoppingMultiSelectionField.kt */
        @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
        @DebugMetadata(m123674c = "com.eg.shareduicomponents.sortandfilter.ShoppingMultiSelectionFieldKt$ShoppingMultiSelectionOptionExpando$2$1$1", m123675f = "ShoppingMultiSelectionField.kt", m123676l = {257}, m123677m = "invokeSuspend")
        /* renamed from: com.eg.shareduicomponents.sortandfilter.a$d$a */
        public static final class a extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

            /* renamed from: d */
            public int f46195d;

            /* renamed from: e */
            public final /* synthetic */ InterfaceC3127m f46196e;

            /* renamed from: f */
            public final /* synthetic */ List<C3143y> f46197f;

            /* renamed from: g */
            public final /* synthetic */ int f46198g;

            /* renamed from: h */
            public final /* synthetic */ InterfaceC74589u f46199h;

            /* renamed from: i */
            public final /* synthetic */ InterfaceC53449i1<Boolean> f46200i;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(InterfaceC3127m interfaceC3127m, List<C3143y> list, int i14, InterfaceC74589u interfaceC74589u, InterfaceC53449i1<Boolean> interfaceC53449i1, Continuation<? super a> continuation) {
                super(2, continuation);
                this.f46196e = interfaceC3127m;
                this.f46197f = list;
                this.f46198g = i14;
                this.f46199h = interfaceC74589u;
                this.f46200i = interfaceC53449i1;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new a(this.f46196e, this.f46197f, this.f46198g, this.f46199h, this.f46200i, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                Object objM68194g = C23268a.m68194g();
                int i14 = this.f46195d;
                if (i14 == 0) {
                    ResultKt.m122984b(obj);
                    if (C9475a.m37021o(this.f46200i)) {
                        this.f46196e.mo12901p(true);
                        this.f46195d = 1;
                        if (C84143y0.m264760b(300L, this) == objM68194g) {
                            return objM68194g;
                        }
                    }
                    return Unit.f159932a;
                }
                if (i14 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.m122984b(obj);
                C55920a.m174482a(this.f46197f, this.f46198g, Reflection.m123839c(ShoppingMultiSelectionField.class).mo123794y(), this.f46199h);
                return Unit.f159932a;
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
                return ((a) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        public d(Function2<? super InterfaceC3048a, ? super Integer, Unit> function2, InterfaceC3127m interfaceC3127m, List<C3143y> list, int i14, InterfaceC74589u interfaceC74589u, InterfaceC53449i1<Boolean> interfaceC53449i1) {
            this.f46189d = function2;
            this.f46190e = interfaceC3127m;
            this.f46191f = list;
            this.f46192g = i14;
            this.f46193h = interfaceC74589u;
            this.f46194i = interfaceC53449i1;
        }

        /* renamed from: a */
        public final void m37032a(InterfaceC3048a interfaceC3048a, int i14) {
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1461480799, i14, -1, "com.eg.shareduicomponents.sortandfilter.ShoppingMultiSelectionOptionExpando.<anonymous> (ShoppingMultiSelectionField.kt:249)");
            }
            this.f46189d.invoke(interfaceC3048a, 0);
            Boolean boolValueOf = Boolean.valueOf(C9475a.m37021o(this.f46194i));
            interfaceC3048a.mo12271u(208309595);
            boolean zMo12203Q = interfaceC3048a.mo12203Q(this.f46190e) | interfaceC3048a.mo12203Q(this.f46191f) | interfaceC3048a.mo12283y(this.f46192g) | interfaceC3048a.mo12203Q(this.f46193h);
            InterfaceC3127m interfaceC3127m = this.f46190e;
            List<C3143y> list = this.f46191f;
            int i15 = this.f46192g;
            InterfaceC74589u interfaceC74589u = this.f46193h;
            InterfaceC53449i1<Boolean> interfaceC53449i1 = this.f46194i;
            Object objMo12199O = interfaceC3048a.mo12199O();
            if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                a aVar = new a(interfaceC3127m, list, i15, interfaceC74589u, interfaceC53449i1, null);
                interfaceC3048a.mo12187I(aVar);
                objMo12199O = aVar;
            }
            interfaceC3048a.mo12262r();
            C90423g0.m167427g(boolValueOf, (Function2) objMo12199O, interfaceC3048a, 0);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            m37032a(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v22, types: [java.util.List] */
    /* renamed from: g */
    public static final void m37013g(@NotNull final ShoppingMultiSelectionField selectionField, @NotNull C58282h c58282h, @NotNull Function1<? super InterfaceC5119b, Unit> function1, InterfaceC3048a interfaceC3048a, final int i14) {
        InterfaceC3048a interfaceC3048a2;
        ?? I1;
        ShoppingMultiSelectionField.MultiSelectionOption multiSelectionOption;
        Object cVar;
        ArrayList arrayList;
        InterfaceC77835d interfaceC77835d;
        final C58282h viewModel = c58282h;
        final Function1<? super InterfaceC5119b, Unit> onCheckBoxClicked = function1;
        Intrinsics.checkNotNullParameter(selectionField, "selectionField");
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        Intrinsics.checkNotNullParameter(onCheckBoxClicked, "onCheckBoxClicked");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-1328552540);
        int i15 = (i14 & 6) == 0 ? (interfaceC3048aMo12172C.mo12203Q(selectionField) ? 4 : 2) | i14 : i14;
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(viewModel) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(onCheckBoxClicked) ? 256 : 128;
        }
        int i16 = i15;
        if ((i16 & 147) == 146 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            interfaceC3048a2 = interfaceC3048aMo12172C;
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1328552540, i16, -1, "com.eg.shareduicomponents.sortandfilter.ShoppingMultiSelectionField (ShoppingMultiSelectionField.kt:53)");
            }
            List<ShoppingMultiSelectionField.MultiSelectionOption> listM275005d = selectionField.m275005d();
            if (listM275005d != null && listM275005d.isEmpty()) {
                if (C3049b.m12463J()) {
                    C3049b.m12471R();
                }
                InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
                if (interfaceC53450i2Mo12181F != null) {
                    interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: zq2.p
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return C9475a.m37014h(selectionField, viewModel, onCheckBoxClicked, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                        }
                    });
                    return;
                }
                return;
            }
            interfaceC3048aMo12172C.mo12271u(-2035188888);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            if (objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                List<ShoppingMultiSelectionField.MultiSelectionOption> listM275005d2 = selectionField.m275005d();
                if (listM275005d2 != null) {
                    List<ShoppingMultiSelectionField.MultiSelectionOption> list = listM275005d2;
                    ArrayList arrayList2 = new ArrayList(C41064g.m123540y(list, 10));
                    for (ShoppingMultiSelectionField.MultiSelectionOption multiSelectionOption2 : list) {
                        arrayList2.add(new C3143y());
                    }
                    objMo12199O = arrayList2;
                } else {
                    objMo12199O = C41063f.m123527n();
                }
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            List list2 = (List) objMo12199O;
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048aMo12172C.mo12271u(-2035183851);
            C88399x1.m278106e(selectionField.getShoppingSortAndFilterCommonFields(), null, interfaceC3048aMo12172C, 0, 2);
            interfaceC3048aMo12172C.mo12262r();
            List<ShoppingMultiSelectionField.MultiSelectionOption> listM275005d3 = selectionField.m275005d();
            if (listM275005d3 == null) {
                interfaceC3048a2 = interfaceC3048aMo12172C;
            } else {
                ShoppingMultiSelectionField.Expando expando = selectionField.getExpando();
                ShoppingSelectionExpando shoppingSelectionExpando = expando != null ? expando.getShoppingSelectionExpando() : null;
                Integer threshold = shoppingSelectionExpando != null ? shoppingSelectionExpando.getThreshold() : null;
                Object objMo12231e = interfaceC3048aMo12172C.mo12231e(C66903q.m209722U());
                if (objMo12231e == null) {
                    throw new IllegalArgumentException("Required value was null.");
                }
                InterfaceC74590v tracking = ((InterfaceC74591w) objMo12231e).getTracking();
                InterfaceC77835d interfaceC77835d2 = (InterfaceC77835d) interfaceC3048aMo12172C.mo12231e(C66903q.m209713L());
                interfaceC3048aMo12172C.mo12271u(-2035167505);
                List<ShoppingMultiSelectionField.MultiSelectionOption> list3 = listM275005d3;
                ArrayList arrayList3 = new ArrayList(C41064g.m123540y(list3, 10));
                for (ShoppingMultiSelectionField.MultiSelectionOption multiSelectionOption3 : list3) {
                    multiSelectionOption3.getShoppingSelectableFilterOption().getShoppingSortAndFilterOptionFields();
                    ArrayList arrayList4 = arrayList3;
                    ShoppingSelectableFilterOption shoppingSelectableFilterOption = multiSelectionOption3.getShoppingSelectableFilterOption();
                    InterfaceC53449i1<EnumC78664a> interfaceC53449i1M109052c = shoppingSelectableFilterOption.getSelected() ? C36494c.m109052c() : C36494c.m109051b();
                    interfaceC3048aMo12172C.mo12271u(892390466);
                    boolean zMo12203Q = interfaceC3048aMo12172C.mo12203Q(shoppingSelectableFilterOption) | interfaceC3048aMo12172C.mo12203Q(interfaceC77835d2) | interfaceC3048aMo12172C.mo12268t(interfaceC53449i1M109052c) | ((i16 & 896) == 256);
                    Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
                    if (zMo12203Q || objMo12199O2 == InterfaceC3048a.INSTANCE.m12453a()) {
                        multiSelectionOption = multiSelectionOption3;
                        arrayList = arrayList4;
                        InterfaceC53449i1<EnumC78664a> interfaceC53449i1 = interfaceC53449i1M109052c;
                        cVar = new c(shoppingSelectableFilterOption, interfaceC77835d2, onCheckBoxClicked, interfaceC53449i1, null);
                        interfaceC53449i1M109052c = interfaceC53449i1;
                        interfaceC77835d = interfaceC77835d2;
                        interfaceC3048aMo12172C.mo12187I(cVar);
                    } else {
                        multiSelectionOption = multiSelectionOption3;
                        cVar = objMo12199O2;
                        arrayList = arrayList4;
                        interfaceC77835d = interfaceC77835d2;
                    }
                    interfaceC3048aMo12172C.mo12262r();
                    C90423g0.m167427g(shoppingSelectableFilterOption, (Function2) cVar, interfaceC3048aMo12172C, 0);
                    arrayList.add(TuplesKt.m122991a(multiSelectionOption, interfaceC53449i1M109052c));
                    onCheckBoxClicked = function1;
                    arrayList3 = arrayList;
                    interfaceC77835d2 = interfaceC77835d;
                }
                ArrayList arrayList5 = arrayList3;
                InterfaceC77835d interfaceC77835d3 = interfaceC77835d2;
                interfaceC3048aMo12172C.mo12262r();
                ArrayList arrayList6 = (threshold == null || (I1 = CollectionsKt.m123336i1(arrayList5, threshold.intValue())) == 0) ? arrayList5 : I1;
                if (threshold == null || listM275005d3.size() <= threshold.intValue()) {
                    interfaceC3048aMo12172C.mo12271u(1196556078);
                    m37016j(arrayList6, list2, function1, interfaceC77835d3, tracking, c58282h, interfaceC3048aMo12172C, (i16 & 896) | ((i16 << 12) & 458752));
                    onCheckBoxClicked = function1;
                    interfaceC3048a2 = interfaceC3048aMo12172C;
                    viewModel = c58282h;
                    interfaceC3048a2.mo12262r();
                } else {
                    interfaceC3048aMo12172C.mo12271u(1195251877);
                    int iIntValue = threshold.intValue();
                    onCheckBoxClicked = function1;
                    InterfaceC76973a interfaceC76973aM241308e = C76975c.m241308e(-115197598, true, new a(arrayList5, list2, onCheckBoxClicked, interfaceC77835d3, tracking, viewModel), interfaceC3048aMo12172C, 54);
                    InterfaceC76973a interfaceC76973aM241308e2 = C76975c.m241308e(1110468195, true, new b(arrayList6, list2, onCheckBoxClicked, interfaceC77835d3, tracking, c58282h), interfaceC3048aMo12172C, 54);
                    ShoppingSelectionExpando shoppingSelectionExpando2 = shoppingSelectionExpando;
                    interfaceC3048a2 = interfaceC3048aMo12172C;
                    m37020n(shoppingSelectionExpando2, list2, iIntValue, tracking, interfaceC76973aM241308e, interfaceC76973aM241308e2, interfaceC3048a2, 221184, 0);
                    interfaceC3048a2.mo12262r();
                    viewModel = c58282h;
                }
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F2 = interfaceC3048a2.mo12181F();
        if (interfaceC53450i2Mo12181F2 != null) {
            interfaceC53450i2Mo12181F2.mo12535a(new Function2() { // from class: zq2.q
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C9475a.m37015i(selectionField, viewModel, onCheckBoxClicked, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: h */
    public static final Unit m37014h(ShoppingMultiSelectionField shoppingMultiSelectionField, C58282h c58282h, Function1 function1, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m37013g(shoppingMultiSelectionField, c58282h, function1, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: i */
    public static final Unit m37015i(ShoppingMultiSelectionField shoppingMultiSelectionField, C58282h c58282h, Function1 function1, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m37013g(shoppingMultiSelectionField, c58282h, function1, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: j */
    public static final void m37016j(@NotNull final List<? extends Pair<ShoppingMultiSelectionField.MultiSelectionOption, ? extends InterfaceC53449i1<EnumC78664a>>> options, @NotNull final List<C3143y> focusRequesters, @NotNull final Function1<? super InterfaceC5119b, Unit> function1, @NotNull final InterfaceC77835d signalProvider, @NotNull final InterfaceC74590v interfaceC74590v, @NotNull final C58282h viewModel, InterfaceC3048a interfaceC3048a, final int i14) {
        Function1<? super InterfaceC5119b, Unit> onCheckBoxClicked = function1;
        final InterfaceC74590v tracking = interfaceC74590v;
        Intrinsics.checkNotNullParameter(options, "options");
        Intrinsics.checkNotNullParameter(focusRequesters, "focusRequesters");
        Intrinsics.checkNotNullParameter(onCheckBoxClicked, "onCheckBoxClicked");
        Intrinsics.checkNotNullParameter(signalProvider, "signalProvider");
        Intrinsics.checkNotNullParameter(tracking, "tracking");
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-794334221);
        int i15 = (i14 & 6) == 0 ? (interfaceC3048aMo12172C.mo12203Q(options) ? 4 : 2) | i14 : i14;
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(focusRequesters) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(onCheckBoxClicked) ? 256 : 128;
        }
        if ((i14 & 3072) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(signalProvider) ? 2048 : 1024;
        }
        if ((i14 & 24576) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(tracking) ? Http2.INITIAL_MAX_FRAME_SIZE : Segment.SIZE;
        }
        if ((196608 & i14) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(viewModel) ? 131072 : 65536;
        }
        if ((74899 & i15) == 74898 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-794334221, i15, -1, "com.eg.shareduicomponents.sortandfilter.ShoppingMultiSelectionOptionContent (ShoppingMultiSelectionField.kt:157)");
            }
            InterfaceC74589u interfaceC74589u = (InterfaceC74589u) interfaceC3048aMo12172C.mo12231e(C66903q.m209721T());
            InterfaceC53426d3<Boolean> interfaceC53426d3M182384o4 = viewModel.m182384o4();
            boolean zM37019m = m37019m(interfaceC53426d3M182384o4);
            interfaceC3048aMo12172C.mo12271u(1257758748);
            boolean zMo12274v = interfaceC3048aMo12172C.mo12274v(zM37019m) | interfaceC3048aMo12172C.mo12268t(options);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            if (zMo12274v || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                List<? extends Pair<ShoppingMultiSelectionField.MultiSelectionOption, ? extends InterfaceC53449i1<EnumC78664a>>> list = options;
                ArrayList arrayList = new ArrayList(C41064g.m123540y(list, 10));
                int i16 = 0;
                for (Object obj : list) {
                    int i17 = i16 + 1;
                    if (i16 < 0) {
                        C41063f.m123537x();
                    }
                    Pair pair = (Pair) obj;
                    final ShoppingMultiSelectionField.MultiSelectionOption multiSelectionOption = (ShoppingMultiSelectionField.MultiSelectionOption) pair.m122967a();
                    InterfaceC53449i1 interfaceC53449i1 = (InterfaceC53449i1) pair.m122968b();
                    ShoppingSortAndFilterOptionFields shoppingSortAndFilterOptionFields = multiSelectionOption.getShoppingSelectableFilterOption().getShoppingSortAndFilterOptionFields();
                    final ShoppingSelectableFilterOption shoppingSelectableFilterOption = multiSelectionOption.getShoppingSelectableFilterOption();
                    Modifier modifierM174483b = C55920a.m174483b(Modifier.INSTANCE, i16, focusRequesters, Reflection.m123839c(ShoppingMultiSelectionField.class).mo123794y(), interfaceC74589u);
                    final Function1<? super InterfaceC5119b, Unit> function12 = onCheckBoxClicked;
                    arrayList.add(new EGDSCheckboxComposableAttributes(shoppingSortAndFilterOptionFields.getPrimary(), interfaceC53449i1, (shoppingSelectableFilterOption.getDisabled() || m37019m(interfaceC53426d3M182384o4)) ? false : true, shoppingSortAndFilterOptionFields.getSecondary(), shoppingSelectableFilterOption.getDescription(), false, null, new Function1() { // from class: zq2.t
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj2) {
                            return C9475a.m37017k(shoppingSelectableFilterOption, function12, multiSelectionOption, signalProvider, tracking, (EnumC78664a) obj2);
                        }
                    }, null, modifierM174483b, 352, null));
                    onCheckBoxClicked = function1;
                    tracking = interfaceC74590v;
                    i16 = i17;
                }
                interfaceC3048aMo12172C.mo12187I(arrayList);
                objMo12199O = arrayList;
            }
            interfaceC3048aMo12172C.mo12262r();
            C18446o.m46182c((List) objMo12199O, null, null, null, interfaceC3048aMo12172C, 0, 14);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: zq2.u
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj2, Object obj3) {
                    return C9475a.m37018l(options, focusRequesters, function1, signalProvider, interfaceC74590v, viewModel, i14, (InterfaceC3048a) obj2, ((Integer) obj3).intValue());
                }
            });
        }
    }

    /* renamed from: k */
    public static final Unit m37017k(ShoppingSelectableFilterOption shoppingSelectableFilterOption, Function1 function1, ShoppingMultiSelectionField.MultiSelectionOption multiSelectionOption, InterfaceC77835d interfaceC77835d, InterfaceC74590v interfaceC74590v, EnumC78664a state) {
        String rawValue;
        List listM123527n;
        Intrinsics.checkNotNullParameter(state, "state");
        boolean z14 = state == EnumC78664a.On;
        ClientSideAnalytics clientSideAnalytics = z14 ? shoppingSelectableFilterOption.getSelectAnalytics().getClientSideAnalytics() : shoppingSelectableFilterOption.getDeselectAnalytics().getClientSideAnalytics();
        UisPrimeMessages uisPrimeMessages = z14 ? shoppingSelectableFilterOption.getSelectAnalytics().getUisPrimeMessages() : shoppingSelectableFilterOption.getDeselectAnalytics().getUisPrimeMessages();
        String referrerId = clientSideAnalytics.getReferrerId();
        String linkName = clientSideAnalytics.getLinkName();
        vr0 eventType = clientSideAnalytics.getEventType();
        if (eventType == null || (rawValue = eventType.getRawValue()) == null) {
            rawValue = vr0.f205000g.getRawValue();
        }
        interfaceC74590v.trackEvent(referrerId, linkName, rawValue, C20539a.m59950a(uisPrimeMessages.m275781a()));
        function1.invoke(InterfaceC5119b.INSTANCE.m24122a(new OptionSelection(ShoppingSelectableFilterOption.m275361b(multiSelectionOption.getShoppingSelectableFilterOption(), null, null, null, null, z14, false, false, null, null, null, null, null, 4079, null))));
        List<ShoppingSelectableFilterOption.Emitter> listM275368h = multiSelectionOption.getShoppingSelectableFilterOption().m275368h();
        if (listM275368h != null) {
            List<ShoppingSelectableFilterOption.Emitter> list = listM275368h;
            listM123527n = new ArrayList(C41064g.m123540y(list, 10));
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                listM123527n.add(((ShoppingSelectableFilterOption.Emitter) it.next()).getSortAndFilterSignalEmitter());
            }
        } else {
            listM123527n = null;
        }
        if (listM123527n == null) {
            listM123527n = C41063f.m123527n();
        }
        C37919a.m113638d(interfaceC77835d, listM123527n, z14 ? xk3.f206183j : xk3.f206184k, 0, null, null, 28, null);
        return Unit.f159932a;
    }

    /* renamed from: l */
    public static final Unit m37018l(List list, List list2, Function1 function1, InterfaceC77835d interfaceC77835d, InterfaceC74590v interfaceC74590v, C58282h c58282h, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m37016j(list, list2, function1, interfaceC77835d, interfaceC74590v, c58282h, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: m */
    public static final boolean m37019m(InterfaceC53426d3<Boolean> interfaceC53426d3) {
        return interfaceC53426d3.getValue().booleanValue();
    }

    /* JADX WARN: Removed duplicated region for block: B:100:0x016b  */
    /* JADX WARN: Removed duplicated region for block: B:102:0x016f  */
    /* JADX WARN: Removed duplicated region for block: B:103:0x0176  */
    /* JADX WARN: Removed duplicated region for block: B:108:0x0199  */
    /* JADX WARN: Removed duplicated region for block: B:111:0x01db  */
    /* JADX WARN: Removed duplicated region for block: B:115:0x01e6  */
    /* JADX WARN: Removed duplicated region for block: B:117:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0069  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x006c  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x0080  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0085  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x009d  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x00a2  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x00be  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x00ce  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x00d0  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x00d9  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x00e6  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x00ff  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x012b  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x0130  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x013d  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x0148  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x014d  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x0156  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x0164  */
    /* renamed from: n */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m37020n(final p813zj.ShoppingSelectionExpando r22, @org.jetbrains.annotations.NotNull final java.util.List<androidx.compose.p019ui.focus.C3143y> r23, final int r24, @org.jetbrains.annotations.NotNull final tz2.InterfaceC74590v r25, kotlin.jvm.functions.Function2<? super androidx.compose.runtime.InterfaceC3048a, ? super java.lang.Integer, kotlin.Unit> r26, kotlin.jvm.functions.Function2<? super androidx.compose.runtime.InterfaceC3048a, ? super java.lang.Integer, kotlin.Unit> r27, androidx.compose.runtime.InterfaceC3048a r28, final int r29, final int r30) throws android.content.res.Resources.NotFoundException {
        /*
            Method dump skipped, instructions count: 504
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.p063eg.shareduicomponents.sortandfilter.C9475a.m37020n(zj.b8, java.util.List, int, tz2.v, kotlin.jvm.functions.Function2, kotlin.jvm.functions.Function2, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: o */
    public static final boolean m37021o(InterfaceC53449i1<Boolean> interfaceC53449i1) {
        return interfaceC53449i1.getValue().booleanValue();
    }

    /* renamed from: p */
    public static final void m37022p(InterfaceC53449i1<Boolean> interfaceC53449i1, boolean z14) {
        interfaceC53449i1.setValue(Boolean.valueOf(z14));
    }

    /* renamed from: q */
    public static final Unit m37023q(InterfaceC74590v interfaceC74590v, ShoppingSelectionExpando shoppingSelectionExpando, InterfaceC53449i1 interfaceC53449i1, boolean z14) {
        ShoppingSelectionExpando.CollapseAnalytics collapseAnalytics;
        ShoppingSelectionExpando.ExpandAnalytics expandAnalytics;
        m37022p(interfaceC53449i1, z14);
        ClientSideAnalytics clientSideAnalytics = null;
        if (z14) {
            if (shoppingSelectionExpando != null && (expandAnalytics = shoppingSelectionExpando.getExpandAnalytics()) != null) {
                clientSideAnalytics = expandAnalytics.getClientSideAnalytics();
            }
            C68042r.m213549l(interfaceC74590v, clientSideAnalytics);
        } else {
            if (shoppingSelectionExpando != null && (collapseAnalytics = shoppingSelectionExpando.getCollapseAnalytics()) != null) {
                clientSideAnalytics = collapseAnalytics.getClientSideAnalytics();
            }
            C68042r.m213549l(interfaceC74590v, clientSideAnalytics);
        }
        return Unit.f159932a;
    }

    /* renamed from: r */
    public static final Unit m37024r(ShoppingSelectionExpando shoppingSelectionExpando, List list, int i14, InterfaceC74590v interfaceC74590v, Function2 function2, Function2 function22, int i15, int i16, InterfaceC3048a interfaceC3048a, int i17) throws Resources.NotFoundException {
        m37020n(shoppingSelectionExpando, list, i14, interfaceC74590v, function2, function22, interfaceC3048a, C53512x1.m167679a(i15 | 1), i16);
        return Unit.f159932a;
    }
}
