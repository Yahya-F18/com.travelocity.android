package com.p063eg.shareduicomponents.sortandfilter;

import android.content.Context;
import android.content.res.Resources;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.focus.C3143y;
import androidx.compose.p019ui.focus.InterfaceC3127m;
import androidx.compose.p019ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.p019ui.platform.C3448c1;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import ar2.InterfaceC5119b;
import ar2.OptionSelection;
import com.bex.graphqlmodels.egds.fragment.Icon;
import com.expedia.bookings.launch.referral.landing.IdentifiersLandingPage;
import com.expedia.bookings.utils.Constants;
import com.expedia.bookingservicing.changeBooking.flight.utils.UrlParamsAndKeys;
import com.p063eg.shareduicomponents.sortandfilter.C9477c;
import cr2.C20539a;
import du3.C23268a;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import jc3.C36494c;
import jr2.C37919a;
import jr2.C37920b;
import ke.ClientSideAnalytics;
import kotlin.C53512x1;
import kotlin.C90423g0;
import kotlin.InterfaceC53426d3;
import kotlin.InterfaceC53449i1;
import kotlin.InterfaceC53450i2;
import kotlin.Metadata;
import kotlin.ResultKt;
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
import p813zj.ShoppingMultiSelectionTileField;
import p813zj.ShoppingSelectableFilterOption;
import p813zj.ShoppingSelectionExpando;
import p813zj.ShoppingSortAndFilterOptionFields;
import p813zj.UisPrimeMessages;
import qr1.C62963h;
import rz2.C66903q;
import s72.C68042r;
import tz2.InterfaceC74589u;
import tz2.InterfaceC74590v;
import tz2.InterfaceC74591w;
import vj0.InterfaceC77835d;
import xv3.C84143y0;
import xv3.InterfaceC84103o0;
import zq2.ButtonToggleData;
import zq2.C88299d;
import zq2.C88399x1;

/* compiled from: ShoppingMultiSelectionTileField.kt */
@Metadata(m122959d1 = {"\u0000^\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\u001a7\u0010\t\u001a\u00020\u00062\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0016\u0010\b\u001a\u0012\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u0004j\u0002`\u0007H\u0001¢\u0006\u0004\b\t\u0010\n\u001ac\u0010\u0016\u001a\u00020\u00062\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\f0\u000b2\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u000e0\u000b2\u0016\u0010\b\u001a\u0012\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u0004j\u0002`\u00072\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0003\u001a\u00020\u0002H\u0001¢\u0006\u0004\b\u0016\u0010\u0017\u001a_\u0010!\u001a\u00020\u00062\b\u0010\u0019\u001a\u0004\u0018\u00010\u00182\u0006\u0010\u001b\u001a\u00020\u001a2\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u000e0\u000b2\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u001d\u001a\u00020\u001c2\u000e\b\u0002\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u00060\u001e2\u000e\b\u0002\u0010 \u001a\b\u0012\u0004\u0012\u00020\u00060\u001eH\u0001¢\u0006\u0004\b!\u0010\"*$\b\u0000\u0010#\"\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u00042\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u0004¨\u0006%²\u0006\f\u0010$\u001a\u00020\u00128\nX\u008a\u0084\u0002²\u0006\u000e\u0010\u0013\u001a\u00020\u00128\n@\nX\u008a\u008e\u0002"}, m122960d2 = {"Lzj/k5;", "field", "Lor2/h;", "viewModel", "Lkotlin/Function1;", "Lar2/b;", "", "Lcom/eg/shareduicomponents/sortandfilter/OnButtonToggleClicked;", "onButtonToggleClicked", "l", "(Lzj/k5;Lor2/h;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;I)V", "", "Lzj/k5$b;", UrlParamsAndKeys.optionsParam, "Landroidx/compose/ui/focus/y;", "focusRequesters", "", "threshold", "", "expanded", "Lvj0/d;", "signalProvider", "n", "(Ljava/util/List;Ljava/util/List;Lkotlin/jvm/functions/Function1;IZLvj0/d;Lor2/h;Landroidx/compose/runtime/a;I)V", "Lzj/b8;", "expando", "Landroidx/compose/ui/focus/m;", "focusManager", "Ltz2/v;", "tracking", "Lkotlin/Function0;", "collapsedContent", "expandedContent", "g", "(Lzj/b8;Landroidx/compose/ui/focus/m;Ljava/util/List;ILtz2/v;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/a;II)V", "OnButtonToggleClicked", IdentifiersLandingPage.TEST_TAG_LOADING, "sort-and-filter_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: com.eg.shareduicomponents.sortandfilter.c */
/* loaded from: classes2.dex */
public final class C9477c {

    /* compiled from: ShoppingMultiSelectionTileField.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: com.eg.shareduicomponents.sortandfilter.c$a */
    public static final class a implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ Function2<InterfaceC3048a, Integer, Unit> f46230d;

        /* renamed from: e */
        public final /* synthetic */ InterfaceC3127m f46231e;

        /* renamed from: f */
        public final /* synthetic */ List<C3143y> f46232f;

        /* renamed from: g */
        public final /* synthetic */ int f46233g;

        /* renamed from: h */
        public final /* synthetic */ InterfaceC74589u f46234h;

        /* renamed from: i */
        public final /* synthetic */ InterfaceC53449i1<Boolean> f46235i;

        /* compiled from: ShoppingMultiSelectionTileField.kt */
        @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
        @DebugMetadata(m123674c = "com.eg.shareduicomponents.sortandfilter.ShoppingMultiSelectionTileFieldKt$ShoppingMultiSelectFieldExpando$2$1$1", m123675f = "ShoppingMultiSelectionTileField.kt", m123676l = {259}, m123677m = "invokeSuspend")
        /* renamed from: com.eg.shareduicomponents.sortandfilter.c$a$a, reason: collision with other inner class name */
        public static final class C89380a extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

            /* renamed from: d */
            public int f46236d;

            /* renamed from: e */
            public final /* synthetic */ InterfaceC3127m f46237e;

            /* renamed from: f */
            public final /* synthetic */ List<C3143y> f46238f;

            /* renamed from: g */
            public final /* synthetic */ int f46239g;

            /* renamed from: h */
            public final /* synthetic */ InterfaceC74589u f46240h;

            /* renamed from: i */
            public final /* synthetic */ InterfaceC53449i1<Boolean> f46241i;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C89380a(InterfaceC3127m interfaceC3127m, List<C3143y> list, int i14, InterfaceC74589u interfaceC74589u, InterfaceC53449i1<Boolean> interfaceC53449i1, Continuation<? super C89380a> continuation) {
                super(2, continuation);
                this.f46237e = interfaceC3127m;
                this.f46238f = list;
                this.f46239g = i14;
                this.f46240h = interfaceC74589u;
                this.f46241i = interfaceC53449i1;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new C89380a(this.f46237e, this.f46238f, this.f46239g, this.f46240h, this.f46241i, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                Object objM68194g = C23268a.m68194g();
                int i14 = this.f46236d;
                if (i14 == 0) {
                    ResultKt.m122984b(obj);
                    if (C9477c.m37069h(this.f46241i)) {
                        this.f46237e.mo12901p(true);
                        this.f46236d = 1;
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
                C55920a.m174482a(this.f46238f, this.f46239g, Reflection.m123839c(ShoppingMultiSelectionTileField.class).mo123794y(), this.f46240h);
                return Unit.f159932a;
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
                return ((C89380a) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        public a(Function2<? super InterfaceC3048a, ? super Integer, Unit> function2, InterfaceC3127m interfaceC3127m, List<C3143y> list, int i14, InterfaceC74589u interfaceC74589u, InterfaceC53449i1<Boolean> interfaceC53449i1) {
            this.f46230d = function2;
            this.f46231e = interfaceC3127m;
            this.f46232f = list;
            this.f46233g = i14;
            this.f46234h = interfaceC74589u;
            this.f46235i = interfaceC53449i1;
        }

        /* renamed from: a */
        public final void m37081a(InterfaceC3048a interfaceC3048a, int i14) {
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1595736367, i14, -1, "com.eg.shareduicomponents.sortandfilter.ShoppingMultiSelectFieldExpando.<anonymous> (ShoppingMultiSelectionTileField.kt:253)");
            }
            this.f46230d.invoke(interfaceC3048a, 0);
            Boolean boolValueOf = Boolean.valueOf(C9477c.m37069h(this.f46235i));
            interfaceC3048a.mo12271u(1291332491);
            boolean zMo12203Q = interfaceC3048a.mo12203Q(this.f46231e) | interfaceC3048a.mo12203Q(this.f46232f) | interfaceC3048a.mo12283y(this.f46233g) | interfaceC3048a.mo12203Q(this.f46234h);
            InterfaceC3127m interfaceC3127m = this.f46231e;
            List<C3143y> list = this.f46232f;
            int i15 = this.f46233g;
            InterfaceC74589u interfaceC74589u = this.f46234h;
            InterfaceC53449i1<Boolean> interfaceC53449i1 = this.f46235i;
            Object objMo12199O = interfaceC3048a.mo12199O();
            if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                C89380a c89380a = new C89380a(interfaceC3127m, list, i15, interfaceC74589u, interfaceC53449i1, null);
                interfaceC3048a.mo12187I(c89380a);
                objMo12199O = c89380a;
            }
            interfaceC3048a.mo12262r();
            C90423g0.m167427g(boolValueOf, (Function2) objMo12199O, interfaceC3048a, 0);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            m37081a(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: ShoppingMultiSelectionTileField.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: com.eg.shareduicomponents.sortandfilter.c$b */
    public static final class b implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ List<ShoppingMultiSelectionTileField.TileMultiSelectionOption> f46242d;

        /* renamed from: e */
        public final /* synthetic */ List<C3143y> f46243e;

        /* renamed from: f */
        public final /* synthetic */ Function1<InterfaceC5119b, Unit> f46244f;

        /* renamed from: g */
        public final /* synthetic */ int f46245g;

        /* renamed from: h */
        public final /* synthetic */ InterfaceC77835d f46246h;

        /* renamed from: i */
        public final /* synthetic */ C58282h f46247i;

        /* JADX WARN: Multi-variable type inference failed */
        public b(List<ShoppingMultiSelectionTileField.TileMultiSelectionOption> list, List<C3143y> list2, Function1<? super InterfaceC5119b, Unit> function1, int i14, InterfaceC77835d interfaceC77835d, C58282h c58282h) {
            this.f46242d = list;
            this.f46243e = list2;
            this.f46244f = function1;
            this.f46245g = i14;
            this.f46246h = interfaceC77835d;
            this.f46247i = c58282h;
        }

        /* renamed from: a */
        public final void m37082a(InterfaceC3048a interfaceC3048a, int i14) {
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-738053550, i14, -1, "com.eg.shareduicomponents.sortandfilter.ShoppingMultiSelectionTileField.<anonymous> (ShoppingMultiSelectionTileField.kt:109)");
            }
            C9477c.m37075n(this.f46242d, this.f46243e, this.f46244f, this.f46245g, false, this.f46246h, this.f46247i, interfaceC3048a, 24576);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            m37082a(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: ShoppingMultiSelectionTileField.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: com.eg.shareduicomponents.sortandfilter.c$c */
    public static final class c implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ List<ShoppingMultiSelectionTileField.TileMultiSelectionOption> f46248d;

        /* renamed from: e */
        public final /* synthetic */ List<C3143y> f46249e;

        /* renamed from: f */
        public final /* synthetic */ Function1<InterfaceC5119b, Unit> f46250f;

        /* renamed from: g */
        public final /* synthetic */ InterfaceC77835d f46251g;

        /* renamed from: h */
        public final /* synthetic */ C58282h f46252h;

        /* JADX WARN: Multi-variable type inference failed */
        public c(List<ShoppingMultiSelectionTileField.TileMultiSelectionOption> list, List<C3143y> list2, Function1<? super InterfaceC5119b, Unit> function1, InterfaceC77835d interfaceC77835d, C58282h c58282h) {
            this.f46248d = list;
            this.f46249e = list2;
            this.f46250f = function1;
            this.f46251g = interfaceC77835d;
            this.f46252h = c58282h;
        }

        /* renamed from: a */
        public final void m37083a(InterfaceC3048a interfaceC3048a, int i14) {
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-855690319, i14, -1, "com.eg.shareduicomponents.sortandfilter.ShoppingMultiSelectionTileField.<anonymous> (ShoppingMultiSelectionTileField.kt:120)");
            }
            C9477c.m37075n(this.f46248d, this.f46249e, this.f46250f, Integer.MAX_VALUE, true, this.f46251g, this.f46252h, interfaceC3048a, 27648);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            m37083a(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: ShoppingMultiSelectionTileField.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.sortandfilter.ShoppingMultiSelectionTileFieldKt$ShoppingMultiSelectionTileField$optionsAndStates$1$1$1", m123675f = "ShoppingMultiSelectionTileField.kt", m123676l = {}, m123677m = "invokeSuspend")
    @SourceDebugExtension
    /* renamed from: com.eg.shareduicomponents.sortandfilter.c$d */
    public static final class d extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f46253d;

        /* renamed from: e */
        public /* synthetic */ Object f46254e;

        /* renamed from: f */
        public final /* synthetic */ ShoppingSelectableFilterOption f46255f;

        /* renamed from: g */
        public final /* synthetic */ InterfaceC77835d f46256g;

        /* renamed from: h */
        public final /* synthetic */ Function1<InterfaceC5119b, Unit> f46257h;

        /* renamed from: i */
        public final /* synthetic */ InterfaceC53449i1<EnumC78664a> f46258i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public d(ShoppingSelectableFilterOption shoppingSelectableFilterOption, InterfaceC77835d interfaceC77835d, Function1<? super InterfaceC5119b, Unit> function1, InterfaceC53449i1<EnumC78664a> interfaceC53449i1, Continuation<? super d> continuation) {
            super(2, continuation);
            this.f46255f = shoppingSelectableFilterOption;
            this.f46256g = interfaceC77835d;
            this.f46257h = function1;
            this.f46258i = interfaceC53449i1;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: w */
        public static final Unit m37086w(List list, ShoppingSelectableFilterOption shoppingSelectableFilterOption, Function1 function1, final InterfaceC53449i1 interfaceC53449i1, C41583c c41583c) {
            if (list.contains(c41583c.getTopic())) {
                C37920b.m113643c(shoppingSelectableFilterOption, c41583c, new Function1() { // from class: zq2.n0
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C9477c.d.m37087x(interfaceC53449i1, (EnumC78664a) obj);
                    }
                }, function1);
            }
            return Unit.f159932a;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: x */
        public static final Unit m37087x(InterfaceC53449i1 interfaceC53449i1, EnumC78664a enumC78664a) {
            interfaceC53449i1.setValue(enumC78664a);
            return Unit.f159932a;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            d dVar = new d(this.f46255f, this.f46256g, this.f46257h, this.f46258i, continuation);
            dVar.f46254e = obj;
            return dVar;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            C23268a.m68194g();
            if (this.f46253d != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m122984b(obj);
            InterfaceC84103o0 interfaceC84103o0 = (InterfaceC84103o0) this.f46254e;
            List<ShoppingSelectableFilterOption.Receiver> listM275369i = this.f46255f.m275369i();
            if (listM275369i != null) {
                List<ShoppingSelectableFilterOption.Receiver> list = listM275369i;
                final ArrayList arrayList = new ArrayList(C41064g.m123540y(list, 10));
                Iterator<T> it = list.iterator();
                while (it.hasNext()) {
                    arrayList.add(((ShoppingSelectableFilterOption.Receiver) it.next()).getSortAndFilterSignalReceiver().getSignalId());
                }
                InterfaceC77835d interfaceC77835d = this.f46256g;
                final ShoppingSelectableFilterOption shoppingSelectableFilterOption = this.f46255f;
                final Function1<InterfaceC5119b, Unit> function1 = this.f46257h;
                final InterfaceC53449i1<EnumC78664a> interfaceC53449i1 = this.f46258i;
                C37920b.m113646f(interfaceC77835d, interfaceC84103o0, new Function1() { // from class: zq2.m0
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj2) {
                        return C9477c.d.m37086w(arrayList, shoppingSelectableFilterOption, function1, interfaceC53449i1, (C41583c) obj2);
                    }
                });
            }
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((d) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:102:0x015e  */
    /* JADX WARN: Removed duplicated region for block: B:103:0x0163  */
    /* JADX WARN: Removed duplicated region for block: B:106:0x016c  */
    /* JADX WARN: Removed duplicated region for block: B:109:0x017a  */
    /* JADX WARN: Removed duplicated region for block: B:110:0x0181  */
    /* JADX WARN: Removed duplicated region for block: B:112:0x0185  */
    /* JADX WARN: Removed duplicated region for block: B:113:0x018c  */
    /* JADX WARN: Removed duplicated region for block: B:118:0x01ac  */
    /* JADX WARN: Removed duplicated region for block: B:121:0x01ef  */
    /* JADX WARN: Removed duplicated region for block: B:125:0x01fa  */
    /* JADX WARN: Removed duplicated region for block: B:127:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:46:0x0087  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x008a  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x00a0  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x00a4  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x00bc  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x00c1  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x00de  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x00ee  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x00f0  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x00f9  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x0106  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x011f  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x0142  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x0147  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x0151  */
    /* renamed from: g */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m37068g(final p813zj.ShoppingSelectionExpando r22, @org.jetbrains.annotations.NotNull final androidx.compose.p019ui.focus.InterfaceC3127m r23, @org.jetbrains.annotations.NotNull final java.util.List<androidx.compose.p019ui.focus.C3143y> r24, final int r25, @org.jetbrains.annotations.NotNull final tz2.InterfaceC74590v r26, kotlin.jvm.functions.Function2<? super androidx.compose.runtime.InterfaceC3048a, ? super java.lang.Integer, kotlin.Unit> r27, kotlin.jvm.functions.Function2<? super androidx.compose.runtime.InterfaceC3048a, ? super java.lang.Integer, kotlin.Unit> r28, androidx.compose.runtime.InterfaceC3048a r29, final int r30, final int r31) throws android.content.res.Resources.NotFoundException {
        /*
            Method dump skipped, instructions count: 526
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.p063eg.shareduicomponents.sortandfilter.C9477c.m37068g(zj.b8, androidx.compose.ui.focus.m, java.util.List, int, tz2.v, kotlin.jvm.functions.Function2, kotlin.jvm.functions.Function2, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: h */
    public static final boolean m37069h(InterfaceC53449i1<Boolean> interfaceC53449i1) {
        return interfaceC53449i1.getValue().booleanValue();
    }

    /* renamed from: i */
    public static final void m37070i(InterfaceC53449i1<Boolean> interfaceC53449i1, boolean z14) {
        interfaceC53449i1.setValue(Boolean.valueOf(z14));
    }

    /* renamed from: j */
    public static final Unit m37071j(InterfaceC74590v interfaceC74590v, ShoppingSelectionExpando shoppingSelectionExpando, InterfaceC53449i1 interfaceC53449i1, boolean z14) {
        ShoppingSelectionExpando.CollapseAnalytics collapseAnalytics;
        ShoppingSelectionExpando.ExpandAnalytics expandAnalytics;
        m37070i(interfaceC53449i1, z14);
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

    /* renamed from: k */
    public static final Unit m37072k(ShoppingSelectionExpando shoppingSelectionExpando, InterfaceC3127m interfaceC3127m, List list, int i14, InterfaceC74590v interfaceC74590v, Function2 function2, Function2 function22, int i15, int i16, InterfaceC3048a interfaceC3048a, int i17) throws Resources.NotFoundException {
        m37068g(shoppingSelectionExpando, interfaceC3127m, list, i14, interfaceC74590v, function2, function22, interfaceC3048a, C53512x1.m167679a(i15 | 1), i16);
        return Unit.f159932a;
    }

    /* renamed from: l */
    public static final void m37073l(@NotNull final ShoppingMultiSelectionTileField field, @NotNull C58282h viewModel, @NotNull Function1<? super InterfaceC5119b, Unit> function1, InterfaceC3048a interfaceC3048a, final int i14) {
        final C58282h c58282h;
        Object dVar;
        int i15;
        List list;
        ArrayList arrayList;
        ShoppingMultiSelectionTileField.TileMultiSelectionOption tileMultiSelectionOption;
        int i16;
        InterfaceC77835d interfaceC77835d;
        Integer threshold;
        final Function1<? super InterfaceC5119b, Unit> onButtonToggleClicked = function1;
        Intrinsics.checkNotNullParameter(field, "field");
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        Intrinsics.checkNotNullParameter(onButtonToggleClicked, "onButtonToggleClicked");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-521433258);
        int i17 = (i14 & 6) == 0 ? (interfaceC3048aMo12172C.mo12203Q(field) ? 4 : 2) | i14 : i14;
        if ((i14 & 48) == 0) {
            i17 |= interfaceC3048aMo12172C.mo12203Q(viewModel) ? 32 : 16;
        }
        int i18 = 256;
        if ((i14 & 384) == 0) {
            i17 |= interfaceC3048aMo12172C.mo12203Q(onButtonToggleClicked) ? 256 : 128;
        }
        int i19 = i17;
        if ((i19 & 147) == 146 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            c58282h = viewModel;
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-521433258, i19, -1, "com.eg.shareduicomponents.sortandfilter.ShoppingMultiSelectionTileField (ShoppingMultiSelectionTileField.kt:50)");
            }
            ShoppingMultiSelectionTileField.Expando expando = field.getExpando();
            ShoppingSelectionExpando shoppingSelectionExpando = expando != null ? expando.getShoppingSelectionExpando() : null;
            Object objMo12231e = interfaceC3048aMo12172C.mo12231e(C66903q.m209722U());
            if (objMo12231e == null) {
                throw new IllegalArgumentException("Required value was null.");
            }
            InterfaceC74590v tracking = ((InterfaceC74591w) objMo12231e).getTracking();
            int iIntValue = (shoppingSelectionExpando == null || (threshold = shoppingSelectionExpando.getThreshold()) == null) ? Integer.MAX_VALUE : threshold.intValue();
            interfaceC3048aMo12172C.mo12271u(189239685);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            if (objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                List<ShoppingMultiSelectionTileField.TileMultiSelectionOption> listM275563e = field.m275563e();
                ArrayList arrayList2 = new ArrayList(C41064g.m123540y(listM275563e, 10));
                for (ShoppingMultiSelectionTileField.TileMultiSelectionOption tileMultiSelectionOption2 : listM275563e) {
                    arrayList2.add(new C3143y());
                }
                interfaceC3048aMo12172C.mo12187I(arrayList2);
                objMo12199O = arrayList2;
            }
            List list2 = (List) objMo12199O;
            interfaceC3048aMo12172C.mo12262r();
            InterfaceC3127m interfaceC3127m = (InterfaceC3127m) interfaceC3048aMo12172C.mo12231e(C3448c1.m14927h());
            Object objMo12231e2 = interfaceC3048aMo12172C.mo12231e(C66903q.m209713L());
            if (objMo12231e2 == null) {
                throw new IllegalArgumentException("Required value was null.");
            }
            InterfaceC77835d interfaceC77835d2 = (InterfaceC77835d) objMo12231e2;
            interfaceC3048aMo12172C.mo12271u(189248901);
            List<ShoppingMultiSelectionTileField.TileMultiSelectionOption> listM275563e2 = field.m275563e();
            ArrayList arrayList3 = new ArrayList(C41064g.m123540y(listM275563e2, 10));
            for (ShoppingMultiSelectionTileField.TileMultiSelectionOption tileMultiSelectionOption3 : listM275563e2) {
                tileMultiSelectionOption3.getShoppingSelectableFilterOption().getShoppingSortAndFilterOptionFields();
                ArrayList arrayList4 = arrayList3;
                ShoppingSelectableFilterOption shoppingSelectableFilterOption = tileMultiSelectionOption3.getShoppingSelectableFilterOption();
                InterfaceC53449i1<EnumC78664a> interfaceC53449i1M109052c = shoppingSelectableFilterOption.getSelected() ? C36494c.m109052c() : C36494c.m109051b();
                interfaceC3048aMo12172C.mo12271u(-1444975134);
                boolean zMo12203Q = interfaceC3048aMo12172C.mo12203Q(shoppingSelectableFilterOption) | interfaceC3048aMo12172C.mo12203Q(interfaceC77835d2) | interfaceC3048aMo12172C.mo12268t(interfaceC53449i1M109052c) | ((i19 & 896) == i18);
                Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
                if (zMo12203Q || objMo12199O2 == InterfaceC3048a.INSTANCE.m12453a()) {
                    i15 = iIntValue;
                    list = list2;
                    arrayList = arrayList4;
                    tileMultiSelectionOption = tileMultiSelectionOption3;
                    i16 = 0;
                    dVar = new d(shoppingSelectableFilterOption, interfaceC77835d2, onButtonToggleClicked, interfaceC53449i1M109052c, null);
                    interfaceC77835d = interfaceC77835d2;
                    interfaceC3048aMo12172C.mo12187I(dVar);
                } else {
                    interfaceC77835d = interfaceC77835d2;
                    list = list2;
                    dVar = objMo12199O2;
                    arrayList = arrayList4;
                    tileMultiSelectionOption = tileMultiSelectionOption3;
                    i16 = 0;
                    i15 = iIntValue;
                }
                interfaceC3048aMo12172C.mo12262r();
                C90423g0.m167427g(shoppingSelectableFilterOption, (Function2) dVar, interfaceC3048aMo12172C, i16);
                arrayList.add(tileMultiSelectionOption);
                onButtonToggleClicked = function1;
                interfaceC77835d2 = interfaceC77835d;
                arrayList3 = arrayList;
                iIntValue = i15;
                list2 = list;
                i18 = 256;
            }
            ArrayList arrayList5 = arrayList3;
            InterfaceC77835d interfaceC77835d3 = interfaceC77835d2;
            int i24 = iIntValue;
            List list3 = list2;
            interfaceC3048aMo12172C.mo12262r();
            List listI1 = CollectionsKt.m123336i1(arrayList5, i24);
            interfaceC3048aMo12172C.mo12271u(189279757);
            C88399x1.m278106e(field.getShoppingSortAndFilterCommonFields(), null, interfaceC3048aMo12172C, 0, 2);
            interfaceC3048aMo12172C.mo12262r();
            if (field.m275563e().size() <= i24) {
                interfaceC3048aMo12172C.mo12271u(1572830785);
                m37075n(listI1, list3, function1, i24, false, interfaceC77835d3, viewModel, interfaceC3048aMo12172C, (i19 & 896) | 24576 | ((i19 << 15) & 3670016));
                interfaceC3048aMo12172C.mo12262r();
                c58282h = viewModel;
                onButtonToggleClicked = function1;
            } else {
                interfaceC3048aMo12172C.mo12271u(1573189114);
                onButtonToggleClicked = function1;
                InterfaceC76973a interfaceC76973aM241308e = C76975c.m241308e(-738053550, true, new b(listI1, list3, onButtonToggleClicked, i24, interfaceC77835d3, viewModel), interfaceC3048aMo12172C, 54);
                c58282h = viewModel;
                m37068g(shoppingSelectionExpando, interfaceC3127m, list3, i24, tracking, interfaceC76973aM241308e, C76975c.m241308e(-855690319, true, new c(arrayList5, list3, onButtonToggleClicked, interfaceC77835d3, c58282h), interfaceC3048aMo12172C, 54), interfaceC3048aMo12172C, 1769472, 0);
                interfaceC3048aMo12172C.mo12262r();
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: zq2.g0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C9477c.m37074m(field, c58282h, onButtonToggleClicked, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: m */
    public static final Unit m37074m(ShoppingMultiSelectionTileField shoppingMultiSelectionTileField, C58282h c58282h, Function1 function1, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m37073l(shoppingMultiSelectionTileField, c58282h, function1, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: n */
    public static final void m37075n(@NotNull final List<ShoppingMultiSelectionTileField.TileMultiSelectionOption> options, @NotNull final List<C3143y> focusRequesters, @NotNull final Function1<? super InterfaceC5119b, Unit> onButtonToggleClicked, final int i14, final boolean z14, @NotNull final InterfaceC77835d signalProvider, @NotNull final C58282h viewModel, InterfaceC3048a interfaceC3048a, final int i15) {
        int i16;
        boolean z15;
        List<ShoppingMultiSelectionTileField.TileMultiSelectionOption> list;
        List<C3143y> list2;
        Icon icon;
        String id4;
        InterfaceC3048a interfaceC3048a2;
        Intrinsics.checkNotNullParameter(options, "options");
        Intrinsics.checkNotNullParameter(focusRequesters, "focusRequesters");
        Intrinsics.checkNotNullParameter(onButtonToggleClicked, "onButtonToggleClicked");
        Intrinsics.checkNotNullParameter(signalProvider, "signalProvider");
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-487932003);
        int i17 = (i15 & 6) == 0 ? (interfaceC3048aMo12172C.mo12203Q(options) ? 4 : 2) | i15 : i15;
        if ((i15 & 48) == 0) {
            i17 |= interfaceC3048aMo12172C.mo12203Q(focusRequesters) ? 32 : 16;
        }
        if ((i15 & 384) == 0) {
            i17 |= interfaceC3048aMo12172C.mo12203Q(onButtonToggleClicked) ? 256 : 128;
        }
        if ((i15 & 3072) == 0) {
            i16 = i14;
            i17 |= interfaceC3048aMo12172C.mo12283y(i16) ? 2048 : 1024;
        } else {
            i16 = i14;
        }
        if ((i15 & 24576) == 0) {
            z15 = z14;
            i17 |= interfaceC3048aMo12172C.mo12274v(z15) ? Http2.INITIAL_MAX_FRAME_SIZE : Segment.SIZE;
        } else {
            z15 = z14;
        }
        if ((196608 & i15) == 0) {
            i17 |= interfaceC3048aMo12172C.mo12203Q(signalProvider) ? 131072 : 65536;
        }
        if ((1572864 & i15) == 0) {
            i17 |= interfaceC3048aMo12172C.mo12203Q(viewModel) ? Constants.DEFAULT_MAX_CACHE_SIZE : 524288;
        }
        int i18 = i17;
        if ((599187 & i18) == 599186 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            list = options;
            list2 = focusRequesters;
            interfaceC3048a2 = interfaceC3048aMo12172C;
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-487932003, i18, -1, "com.eg.shareduicomponents.sortandfilter.TileMultiSelectionOptions (ShoppingMultiSelectionTileField.kt:144)");
            }
            if (options.isEmpty()) {
                if (C3049b.m12463J()) {
                    C3049b.m12471R();
                }
                InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
                if (interfaceC53450i2Mo12181F != null) {
                    final int i19 = i16;
                    final boolean z16 = z15;
                    interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: zq2.j0
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return C9477c.m37078q(options, focusRequesters, onButtonToggleClicked, i19, z16, signalProvider, viewModel, i15, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                        }
                    });
                    return;
                }
                return;
            }
            list = options;
            list2 = focusRequesters;
            Object objMo12231e = interfaceC3048aMo12172C.mo12231e(C66903q.m209722U());
            if (objMo12231e == null) {
                throw new IllegalArgumentException("Required value was null.");
            }
            final InterfaceC74590v tracking = ((InterfaceC74591w) objMo12231e).getTracking();
            InterfaceC74589u interfaceC74589u = (InterfaceC74589u) interfaceC3048aMo12172C.mo12231e(C66903q.m209721T());
            Context context = (Context) interfaceC3048aMo12172C.mo12231e(AndroidCompositionLocals_androidKt.m14820g());
            InterfaceC53426d3<Boolean> interfaceC53426d3M182384o4 = viewModel.m182384o4();
            boolean zM37079r = m37079r(interfaceC53426d3M182384o4);
            interfaceC3048aMo12172C.mo12271u(-33967177);
            boolean zMo12274v = interfaceC3048aMo12172C.mo12274v(zM37079r) | interfaceC3048aMo12172C.mo12268t(list);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            if (zMo12274v || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                List<ShoppingMultiSelectionTileField.TileMultiSelectionOption> list3 = list;
                ArrayList arrayList = new ArrayList(C41064g.m123540y(list3, 10));
                int i24 = 0;
                for (Object obj : list3) {
                    int i25 = i24 + 1;
                    if (i24 < 0) {
                        C41063f.m123537x();
                    }
                    final ShoppingMultiSelectionTileField.TileMultiSelectionOption tileMultiSelectionOption = (ShoppingMultiSelectionTileField.TileMultiSelectionOption) obj;
                    ShoppingSortAndFilterOptionFields shoppingSortAndFilterOptionFields = tileMultiSelectionOption.getShoppingSelectableFilterOption().getShoppingSortAndFilterOptionFields();
                    final ShoppingSelectableFilterOption shoppingSelectableFilterOption = tileMultiSelectionOption.getShoppingSelectableFilterOption();
                    Modifier modifierM174483b = C55920a.m174483b(Modifier.INSTANCE, i24, list2, Reflection.m123839c(ShoppingMultiSelectionTileField.class).mo123794y(), interfaceC74589u);
                    String primary = shoppingSortAndFilterOptionFields.getPrimary();
                    String secondary = shoppingSortAndFilterOptionFields.getSecondary();
                    ShoppingSortAndFilterOptionFields.Icon icon2 = shoppingSortAndFilterOptionFields.getIcon();
                    arrayList.add(new ButtonToggleData(primary, secondary, (icon2 == null || (icon = icon2.getIcon()) == null || (id4 = icon.getId()) == null) ? null : C62963h.m195971l(id4, context, "icon__"), (shoppingSelectableFilterOption.getDisabled() || m37079r(interfaceC53426d3M182384o4)) ? false : true, true, shoppingSelectableFilterOption.getSelected(), modifierM174483b, new Function2() { // from class: zq2.k0
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj2, Object obj3) {
                            return C9477c.m37076o(shoppingSelectableFilterOption, onButtonToggleClicked, signalProvider, tileMultiSelectionOption, tracking, ((Boolean) obj2).booleanValue(), (String) obj3);
                        }
                    }));
                    i24 = i25;
                }
                interfaceC3048aMo12172C.mo12187I(arrayList);
                objMo12199O = arrayList;
            }
            interfaceC3048aMo12172C.mo12262r();
            int i26 = i18 >> 3;
            interfaceC3048a2 = interfaceC3048aMo12172C;
            C88299d.m277866c((List) objMo12199O, false, i14, z14, interfaceC3048a2, (i26 & 896) | 48 | (i26 & 7168));
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F2 = interfaceC3048a2.mo12181F();
        if (interfaceC53450i2Mo12181F2 != null) {
            final List<ShoppingMultiSelectionTileField.TileMultiSelectionOption> list4 = list;
            final List<C3143y> list5 = list2;
            interfaceC53450i2Mo12181F2.mo12535a(new Function2() { // from class: zq2.l0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj2, Object obj3) {
                    return C9477c.m37077p(list4, list5, onButtonToggleClicked, i14, z14, signalProvider, viewModel, i15, (InterfaceC3048a) obj2, ((Integer) obj3).intValue());
                }
            });
        }
    }

    /* renamed from: o */
    public static final Unit m37076o(ShoppingSelectableFilterOption shoppingSelectableFilterOption, Function1 function1, InterfaceC77835d interfaceC77835d, ShoppingMultiSelectionTileField.TileMultiSelectionOption tileMultiSelectionOption, InterfaceC74590v interfaceC74590v, boolean z14, String str) {
        String rawValue;
        List listM123527n;
        Intrinsics.checkNotNullParameter(str, "<unused var>");
        ClientSideAnalytics clientSideAnalytics = z14 ? shoppingSelectableFilterOption.getSelectAnalytics().getClientSideAnalytics() : shoppingSelectableFilterOption.getDeselectAnalytics().getClientSideAnalytics();
        UisPrimeMessages uisPrimeMessages = z14 ? shoppingSelectableFilterOption.getSelectAnalytics().getUisPrimeMessages() : shoppingSelectableFilterOption.getDeselectAnalytics().getUisPrimeMessages();
        String referrerId = clientSideAnalytics.getReferrerId();
        String linkName = clientSideAnalytics.getLinkName();
        vr0 eventType = clientSideAnalytics.getEventType();
        if (eventType == null || (rawValue = eventType.getRawValue()) == null) {
            rawValue = vr0.f205000g.getRawValue();
        }
        interfaceC74590v.trackEvent(referrerId, linkName, rawValue, C20539a.m59950a(uisPrimeMessages.m275781a()));
        function1.invoke(InterfaceC5119b.INSTANCE.m24122a(new OptionSelection(ShoppingSelectableFilterOption.m275361b(shoppingSelectableFilterOption, null, null, null, null, z14, false, false, null, null, null, null, null, 4079, null))));
        List<ShoppingSelectableFilterOption.Emitter> listM275368h = tileMultiSelectionOption.getShoppingSelectableFilterOption().m275368h();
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

    /* renamed from: p */
    public static final Unit m37077p(List list, List list2, Function1 function1, int i14, boolean z14, InterfaceC77835d interfaceC77835d, C58282h c58282h, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m37075n(list, list2, function1, i14, z14, interfaceC77835d, c58282h, interfaceC3048a, C53512x1.m167679a(i15 | 1));
        return Unit.f159932a;
    }

    /* renamed from: q */
    public static final Unit m37078q(List list, List list2, Function1 function1, int i14, boolean z14, InterfaceC77835d interfaceC77835d, C58282h c58282h, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m37075n(list, list2, function1, i14, z14, interfaceC77835d, c58282h, interfaceC3048a, C53512x1.m167679a(i15 | 1));
        return Unit.f159932a;
    }

    /* renamed from: r */
    public static final boolean m37079r(InterfaceC53426d3<Boolean> interfaceC53426d3) {
        return interfaceC53426d3.getValue().booleanValue();
    }
}
