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
import com.p063eg.shareduicomponents.sortandfilter.C9476b;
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
import p689w1.EnumC78664a;
import p813zj.ShoppingMultiSelectionStackedTileField;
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

/* compiled from: ShoppingMultiSelectionStackedTileField.kt */
@Metadata(m122959d1 = {"\u0000r\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\u001a7\u0010\t\u001a\u00020\u00062\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0016\u0010\b\u001a\u0012\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u0004j\u0002`\u0007H\u0001¢\u0006\u0004\b\t\u0010\n\u001aE\u0010\u0012\u001a\u00020\u00062\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\r2\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00100\u000f2\u0016\u0010\b\u001a\u0012\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u0004j\u0002`\u0007H\u0003¢\u0006\u0004\b\u0012\u0010\u0013\u001ac\u0010\u001e\u001a\u00020\u00062\f\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00150\u00142\f\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00170\u00142\u0016\u0010\u0019\u001a\u0012\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u0004j\u0002`\u00072\u0006\u0010\u001b\u001a\u00020\u001a2\u0006\u0010\u001d\u001a\u00020\u001c2\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0003\u001a\u00020\u0002H\u0001¢\u0006\u0004\b\u001e\u0010\u001f\u001a_\u0010)\u001a\u00020\u00062\b\u0010!\u001a\u0004\u0018\u00010 2\u0006\u0010#\u001a\u00020\"2\f\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00170\u00142\u0006\u0010\u001b\u001a\u00020\u001a2\u0006\u0010%\u001a\u00020$2\u000e\b\u0002\u0010'\u001a\b\u0012\u0004\u0012\u00020\u00060&2\u000e\b\u0002\u0010(\u001a\b\u0012\u0004\u0012\u00020\u00060&H\u0001¢\u0006\u0004\b)\u0010**$\b\u0000\u0010+\"\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u00042\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u0004¨\u0006-²\u0006\f\u0010,\u001a\u00020\u001c8\nX\u008a\u0084\u0002²\u0006\u000e\u0010\u001d\u001a\u00020\u001c8\n@\nX\u008a\u008e\u0002"}, m122960d2 = {"Lzj/g5;", "field", "Lor2/h;", "viewModel", "Lkotlin/Function1;", "Lar2/b;", "", "Lcom/eg/shareduicomponents/sortandfilter/OnStackedButtonToggleClicked;", "onStackedButtonToggleClicked", "m", "(Lzj/g5;Lor2/h;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;I)V", "Lzj/g7;", "filterOption", "Lvj0/d;", "signalProvider", "Ln0/i1;", "Lw1/a;", "checkboxState", "o", "(Lzj/g7;Lvj0/d;Ln0/i1;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;I)V", "", "Lzj/g5$b;", UrlParamsAndKeys.optionsParam, "Landroidx/compose/ui/focus/y;", "focusRequesters", "onButtonToggleClicked", "", "threshold", "", "expanded", "q", "(Ljava/util/List;Ljava/util/List;Lkotlin/jvm/functions/Function1;IZLvj0/d;Lor2/h;Landroidx/compose/runtime/a;I)V", "Lzj/b8;", "expando", "Landroidx/compose/ui/focus/m;", "focusManager", "Ltz2/v;", "tracking", "Lkotlin/Function0;", "collapsedContent", "expandedContent", "h", "(Lzj/b8;Landroidx/compose/ui/focus/m;Ljava/util/List;ILtz2/v;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/a;II)V", "OnStackedButtonToggleClicked", IdentifiersLandingPage.TEST_TAG_LOADING, "sort-and-filter_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: com.eg.shareduicomponents.sortandfilter.b */
/* loaded from: classes2.dex */
public final class C9476b {

    /* compiled from: ShoppingMultiSelectionStackedTileField.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: com.eg.shareduicomponents.sortandfilter.b$a */
    public static final class a implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ Function2<InterfaceC3048a, Integer, Unit> f46201d;

        /* renamed from: e */
        public final /* synthetic */ InterfaceC3127m f46202e;

        /* renamed from: f */
        public final /* synthetic */ List<C3143y> f46203f;

        /* renamed from: g */
        public final /* synthetic */ int f46204g;

        /* renamed from: h */
        public final /* synthetic */ InterfaceC74589u f46205h;

        /* renamed from: i */
        public final /* synthetic */ InterfaceC53449i1<Boolean> f46206i;

        /* compiled from: ShoppingMultiSelectionStackedTileField.kt */
        @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
        @DebugMetadata(m123674c = "com.eg.shareduicomponents.sortandfilter.ShoppingMultiSelectionStackedTileFieldKt$ShoppingMultiSelectStackedFieldExpando$2$1$1", m123675f = "ShoppingMultiSelectionStackedTileField.kt", m123676l = {273}, m123677m = "invokeSuspend")
        /* renamed from: com.eg.shareduicomponents.sortandfilter.b$a$a, reason: collision with other inner class name */
        public static final class C89379a extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

            /* renamed from: d */
            public int f46207d;

            /* renamed from: e */
            public final /* synthetic */ InterfaceC3127m f46208e;

            /* renamed from: f */
            public final /* synthetic */ List<C3143y> f46209f;

            /* renamed from: g */
            public final /* synthetic */ int f46210g;

            /* renamed from: h */
            public final /* synthetic */ InterfaceC74589u f46211h;

            /* renamed from: i */
            public final /* synthetic */ InterfaceC53449i1<Boolean> f46212i;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C89379a(InterfaceC3127m interfaceC3127m, List<C3143y> list, int i14, InterfaceC74589u interfaceC74589u, InterfaceC53449i1<Boolean> interfaceC53449i1, Continuation<? super C89379a> continuation) {
                super(2, continuation);
                this.f46208e = interfaceC3127m;
                this.f46209f = list;
                this.f46210g = i14;
                this.f46211h = interfaceC74589u;
                this.f46212i = interfaceC53449i1;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new C89379a(this.f46208e, this.f46209f, this.f46210g, this.f46211h, this.f46212i, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                Object objM68194g = C23268a.m68194g();
                int i14 = this.f46207d;
                if (i14 == 0) {
                    ResultKt.m122984b(obj);
                    if (C9476b.m37041i(this.f46212i)) {
                        this.f46208e.mo12901p(true);
                        this.f46207d = 1;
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
                C55920a.m174482a(this.f46209f, this.f46210g, Reflection.m123839c(ShoppingMultiSelectionStackedTileField.class).mo123794y(), this.f46211h);
                return Unit.f159932a;
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
                return ((C89379a) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        public a(Function2<? super InterfaceC3048a, ? super Integer, Unit> function2, InterfaceC3127m interfaceC3127m, List<C3143y> list, int i14, InterfaceC74589u interfaceC74589u, InterfaceC53449i1<Boolean> interfaceC53449i1) {
            this.f46201d = function2;
            this.f46202e = interfaceC3127m;
            this.f46203f = list;
            this.f46204g = i14;
            this.f46205h = interfaceC74589u;
            this.f46206i = interfaceC53449i1;
        }

        /* renamed from: a */
        public final void m37055a(InterfaceC3048a interfaceC3048a, int i14) {
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(608338615, i14, -1, "com.eg.shareduicomponents.sortandfilter.ShoppingMultiSelectStackedFieldExpando.<anonymous> (ShoppingMultiSelectionStackedTileField.kt:267)");
            }
            this.f46201d.invoke(interfaceC3048a, 0);
            Boolean boolValueOf = Boolean.valueOf(C9476b.m37041i(this.f46206i));
            interfaceC3048a.mo12271u(876704889);
            boolean zMo12203Q = interfaceC3048a.mo12203Q(this.f46202e) | interfaceC3048a.mo12203Q(this.f46203f) | interfaceC3048a.mo12283y(this.f46204g) | interfaceC3048a.mo12203Q(this.f46205h);
            InterfaceC3127m interfaceC3127m = this.f46202e;
            List<C3143y> list = this.f46203f;
            int i15 = this.f46204g;
            InterfaceC74589u interfaceC74589u = this.f46205h;
            InterfaceC53449i1<Boolean> interfaceC53449i1 = this.f46206i;
            Object objMo12199O = interfaceC3048a.mo12199O();
            if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                C89379a c89379a = new C89379a(interfaceC3127m, list, i15, interfaceC74589u, interfaceC53449i1, null);
                interfaceC3048a.mo12187I(c89379a);
                objMo12199O = c89379a;
            }
            interfaceC3048a.mo12262r();
            C90423g0.m167427g(boolValueOf, (Function2) objMo12199O, interfaceC3048a, 0);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            m37055a(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: ShoppingMultiSelectionStackedTileField.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: com.eg.shareduicomponents.sortandfilter.b$b */
    public static final class b implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ List<ShoppingMultiSelectionStackedTileField.TileMultiSelectionOption> f46213d;

        /* renamed from: e */
        public final /* synthetic */ List<C3143y> f46214e;

        /* renamed from: f */
        public final /* synthetic */ Function1<InterfaceC5119b, Unit> f46215f;

        /* renamed from: g */
        public final /* synthetic */ int f46216g;

        /* renamed from: h */
        public final /* synthetic */ InterfaceC77835d f46217h;

        /* renamed from: i */
        public final /* synthetic */ C58282h f46218i;

        /* JADX WARN: Multi-variable type inference failed */
        public b(List<ShoppingMultiSelectionStackedTileField.TileMultiSelectionOption> list, List<C3143y> list2, Function1<? super InterfaceC5119b, Unit> function1, int i14, InterfaceC77835d interfaceC77835d, C58282h c58282h) {
            this.f46213d = list;
            this.f46214e = list2;
            this.f46215f = function1;
            this.f46216g = i14;
            this.f46217h = interfaceC77835d;
            this.f46218i = c58282h;
        }

        /* renamed from: a */
        public final void m37056a(InterfaceC3048a interfaceC3048a, int i14) {
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-94593042, i14, -1, "com.eg.shareduicomponents.sortandfilter.ShoppingMultiSelectionStackedTileField.<anonymous> (ShoppingMultiSelectionStackedTileField.kt:102)");
            }
            C9476b.m37049q(this.f46213d, this.f46214e, this.f46215f, this.f46216g, false, this.f46217h, this.f46218i, interfaceC3048a, 24576);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            m37056a(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: ShoppingMultiSelectionStackedTileField.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: com.eg.shareduicomponents.sortandfilter.b$c */
    public static final class c implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ List<ShoppingMultiSelectionStackedTileField.TileMultiSelectionOption> f46219d;

        /* renamed from: e */
        public final /* synthetic */ List<C3143y> f46220e;

        /* renamed from: f */
        public final /* synthetic */ Function1<InterfaceC5119b, Unit> f46221f;

        /* renamed from: g */
        public final /* synthetic */ InterfaceC77835d f46222g;

        /* renamed from: h */
        public final /* synthetic */ C58282h f46223h;

        /* JADX WARN: Multi-variable type inference failed */
        public c(List<ShoppingMultiSelectionStackedTileField.TileMultiSelectionOption> list, List<C3143y> list2, Function1<? super InterfaceC5119b, Unit> function1, InterfaceC77835d interfaceC77835d, C58282h c58282h) {
            this.f46219d = list;
            this.f46220e = list2;
            this.f46221f = function1;
            this.f46222g = interfaceC77835d;
            this.f46223h = c58282h;
        }

        /* renamed from: a */
        public final void m37057a(InterfaceC3048a interfaceC3048a, int i14) {
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(1784933581, i14, -1, "com.eg.shareduicomponents.sortandfilter.ShoppingMultiSelectionStackedTileField.<anonymous> (ShoppingMultiSelectionStackedTileField.kt:113)");
            }
            C9476b.m37049q(this.f46219d, this.f46220e, this.f46221f, Integer.MAX_VALUE, true, this.f46222g, this.f46223h, interfaceC3048a, 27648);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            m37057a(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: ShoppingMultiSelectionStackedTileField.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.sortandfilter.ShoppingMultiSelectionStackedTileFieldKt$ShoppingMultiSelectionStackedTileFieldSignals$1$1", m123675f = "ShoppingMultiSelectionStackedTileField.kt", m123676l = {}, m123677m = "invokeSuspend")
    @SourceDebugExtension
    /* renamed from: com.eg.shareduicomponents.sortandfilter.b$d */
    public static final class d extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f46224d;

        /* renamed from: e */
        public /* synthetic */ Object f46225e;

        /* renamed from: f */
        public final /* synthetic */ ShoppingSelectableFilterOption f46226f;

        /* renamed from: g */
        public final /* synthetic */ InterfaceC77835d f46227g;

        /* renamed from: h */
        public final /* synthetic */ Function1<InterfaceC5119b, Unit> f46228h;

        /* renamed from: i */
        public final /* synthetic */ InterfaceC53449i1<EnumC78664a> f46229i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public d(ShoppingSelectableFilterOption shoppingSelectableFilterOption, InterfaceC77835d interfaceC77835d, Function1<? super InterfaceC5119b, Unit> function1, InterfaceC53449i1<EnumC78664a> interfaceC53449i1, Continuation<? super d> continuation) {
            super(2, continuation);
            this.f46226f = shoppingSelectableFilterOption;
            this.f46227g = interfaceC77835d;
            this.f46228h = function1;
            this.f46229i = interfaceC53449i1;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: w */
        public static final Unit m37060w(List list, ShoppingSelectableFilterOption shoppingSelectableFilterOption, Function1 function1, final InterfaceC53449i1 interfaceC53449i1, C41583c c41583c) {
            if (list.contains(c41583c.getTopic())) {
                C37920b.m113643c(shoppingSelectableFilterOption, c41583c, new Function1() { // from class: zq2.e0
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C9476b.d.m37061x(interfaceC53449i1, (EnumC78664a) obj);
                    }
                }, function1);
            }
            return Unit.f159932a;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: x */
        public static final Unit m37061x(InterfaceC53449i1 interfaceC53449i1, EnumC78664a enumC78664a) {
            interfaceC53449i1.setValue(enumC78664a);
            return Unit.f159932a;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            d dVar = new d(this.f46226f, this.f46227g, this.f46228h, this.f46229i, continuation);
            dVar.f46225e = obj;
            return dVar;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            C23268a.m68194g();
            if (this.f46224d != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m122984b(obj);
            InterfaceC84103o0 interfaceC84103o0 = (InterfaceC84103o0) this.f46225e;
            List<ShoppingSelectableFilterOption.Receiver> listM275369i = this.f46226f.m275369i();
            if (listM275369i != null) {
                List<ShoppingSelectableFilterOption.Receiver> list = listM275369i;
                final ArrayList arrayList = new ArrayList(C41064g.m123540y(list, 10));
                Iterator<T> it = list.iterator();
                while (it.hasNext()) {
                    arrayList.add(((ShoppingSelectableFilterOption.Receiver) it.next()).getSortAndFilterSignalReceiver().getSignalId());
                }
                InterfaceC77835d interfaceC77835d = this.f46227g;
                final ShoppingSelectableFilterOption shoppingSelectableFilterOption = this.f46226f;
                final Function1<InterfaceC5119b, Unit> function1 = this.f46228h;
                final InterfaceC53449i1<EnumC78664a> interfaceC53449i1 = this.f46229i;
                C37920b.m113646f(interfaceC77835d, interfaceC84103o0, new Function1() { // from class: zq2.f0
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj2) {
                        return C9476b.d.m37060w(arrayList, shoppingSelectableFilterOption, function1, interfaceC53449i1, (C41583c) obj2);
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
    /* renamed from: h */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m37040h(final p813zj.ShoppingSelectionExpando r22, @org.jetbrains.annotations.NotNull final androidx.compose.p019ui.focus.InterfaceC3127m r23, @org.jetbrains.annotations.NotNull final java.util.List<androidx.compose.p019ui.focus.C3143y> r24, final int r25, @org.jetbrains.annotations.NotNull final tz2.InterfaceC74590v r26, kotlin.jvm.functions.Function2<? super androidx.compose.runtime.InterfaceC3048a, ? super java.lang.Integer, kotlin.Unit> r27, kotlin.jvm.functions.Function2<? super androidx.compose.runtime.InterfaceC3048a, ? super java.lang.Integer, kotlin.Unit> r28, androidx.compose.runtime.InterfaceC3048a r29, final int r30, final int r31) throws android.content.res.Resources.NotFoundException {
        /*
            Method dump skipped, instructions count: 526
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.p063eg.shareduicomponents.sortandfilter.C9476b.m37040h(zj.b8, androidx.compose.ui.focus.m, java.util.List, int, tz2.v, kotlin.jvm.functions.Function2, kotlin.jvm.functions.Function2, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: i */
    public static final boolean m37041i(InterfaceC53449i1<Boolean> interfaceC53449i1) {
        return interfaceC53449i1.getValue().booleanValue();
    }

    /* renamed from: j */
    public static final void m37042j(InterfaceC53449i1<Boolean> interfaceC53449i1, boolean z14) {
        interfaceC53449i1.setValue(Boolean.valueOf(z14));
    }

    /* renamed from: k */
    public static final Unit m37043k(InterfaceC74590v interfaceC74590v, ShoppingSelectionExpando shoppingSelectionExpando, InterfaceC53449i1 interfaceC53449i1, boolean z14) {
        ShoppingSelectionExpando.CollapseAnalytics collapseAnalytics;
        ShoppingSelectionExpando.ExpandAnalytics expandAnalytics;
        m37042j(interfaceC53449i1, z14);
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

    /* renamed from: l */
    public static final Unit m37044l(ShoppingSelectionExpando shoppingSelectionExpando, InterfaceC3127m interfaceC3127m, List list, int i14, InterfaceC74590v interfaceC74590v, Function2 function2, Function2 function22, int i15, int i16, InterfaceC3048a interfaceC3048a, int i17) throws Resources.NotFoundException {
        m37040h(shoppingSelectionExpando, interfaceC3127m, list, i14, interfaceC74590v, function2, function22, interfaceC3048a, C53512x1.m167679a(i15 | 1), i16);
        return Unit.f159932a;
    }

    /* renamed from: m */
    public static final void m37045m(@NotNull final ShoppingMultiSelectionStackedTileField field, @NotNull C58282h viewModel, @NotNull Function1<? super InterfaceC5119b, Unit> function1, InterfaceC3048a interfaceC3048a, final int i14) {
        final C58282h c58282h;
        InterfaceC3048a interfaceC3048a2;
        Integer threshold;
        final Function1<? super InterfaceC5119b, Unit> onStackedButtonToggleClicked = function1;
        Intrinsics.checkNotNullParameter(field, "field");
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        Intrinsics.checkNotNullParameter(onStackedButtonToggleClicked, "onStackedButtonToggleClicked");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-296625991);
        int i15 = (i14 & 6) == 0 ? (interfaceC3048aMo12172C.mo12203Q(field) ? 4 : 2) | i14 : i14;
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(viewModel) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(onStackedButtonToggleClicked) ? 256 : 128;
        }
        int i16 = i15;
        if ((i16 & 147) == 146 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            interfaceC3048a2 = interfaceC3048aMo12172C;
            c58282h = viewModel;
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-296625991, i16, -1, "com.eg.shareduicomponents.sortandfilter.ShoppingMultiSelectionStackedTileField (ShoppingMultiSelectionStackedTileField.kt:53)");
            }
            ShoppingMultiSelectionStackedTileField.Expando expando = field.getExpando();
            ShoppingSelectionExpando shoppingSelectionExpando = expando != null ? expando.getShoppingSelectionExpando() : null;
            Object objMo12231e = interfaceC3048aMo12172C.mo12231e(C66903q.m209722U());
            if (objMo12231e == null) {
                throw new IllegalArgumentException("Required value was null.");
            }
            InterfaceC74590v tracking = ((InterfaceC74591w) objMo12231e).getTracking();
            int iIntValue = (shoppingSelectionExpando == null || (threshold = shoppingSelectionExpando.getThreshold()) == null) ? Integer.MAX_VALUE : threshold.intValue();
            interfaceC3048aMo12172C.mo12271u(-1631861874);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            if (objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                List<ShoppingMultiSelectionStackedTileField.TileMultiSelectionOption> listM275351e = field.m275351e();
                ArrayList arrayList = new ArrayList(C41064g.m123540y(listM275351e, 10));
                for (ShoppingMultiSelectionStackedTileField.TileMultiSelectionOption tileMultiSelectionOption : listM275351e) {
                    arrayList.add(new C3143y());
                }
                interfaceC3048aMo12172C.mo12187I(arrayList);
                objMo12199O = arrayList;
            }
            List list = (List) objMo12199O;
            interfaceC3048aMo12172C.mo12262r();
            InterfaceC3127m interfaceC3127m = (InterfaceC3127m) interfaceC3048aMo12172C.mo12231e(C3448c1.m14927h());
            Object objMo12231e2 = interfaceC3048aMo12172C.mo12231e(C66903q.m209713L());
            if (objMo12231e2 == null) {
                throw new IllegalArgumentException("Required value was null.");
            }
            InterfaceC77835d interfaceC77835d = (InterfaceC77835d) objMo12231e2;
            interfaceC3048aMo12172C.mo12271u(-1631853074);
            List<ShoppingMultiSelectionStackedTileField.TileMultiSelectionOption> listM275351e2 = field.m275351e();
            ArrayList arrayList2 = new ArrayList(C41064g.m123540y(listM275351e2, 10));
            for (ShoppingMultiSelectionStackedTileField.TileMultiSelectionOption tileMultiSelectionOption2 : listM275351e2) {
                tileMultiSelectionOption2.getShoppingSelectableFilterOption().getShoppingSortAndFilterOptionFields();
                ShoppingSelectableFilterOption shoppingSelectableFilterOption = tileMultiSelectionOption2.getShoppingSelectableFilterOption();
                ArrayList arrayList3 = arrayList2;
                m37047o(shoppingSelectableFilterOption, interfaceC77835d, shoppingSelectableFilterOption.getSelected() ? C36494c.m109052c() : C36494c.m109051b(), onStackedButtonToggleClicked, interfaceC3048aMo12172C, (i16 << 3) & 7168);
                arrayList3.add(tileMultiSelectionOption2);
                onStackedButtonToggleClicked = function1;
                arrayList2 = arrayList3;
            }
            ArrayList arrayList4 = arrayList2;
            interfaceC3048aMo12172C.mo12262r();
            List listI1 = CollectionsKt.m123336i1(arrayList4, iIntValue);
            interfaceC3048aMo12172C.mo12271u(-1631835146);
            C88399x1.m278106e(field.getShoppingSortAndFilterCommonFields(), null, interfaceC3048aMo12172C, 0, 2);
            interfaceC3048aMo12172C.mo12262r();
            if (field.m275351e().size() <= iIntValue) {
                interfaceC3048aMo12172C.mo12271u(952844074);
                m37049q(listI1, list, function1, iIntValue, false, interfaceC77835d, viewModel, interfaceC3048aMo12172C, (i16 & 896) | 24576 | ((i16 << 15) & 3670016));
                interfaceC3048aMo12172C.mo12262r();
                c58282h = viewModel;
                onStackedButtonToggleClicked = function1;
                interfaceC3048a2 = interfaceC3048aMo12172C;
            } else {
                interfaceC3048aMo12172C.mo12271u(953216942);
                onStackedButtonToggleClicked = function1;
                c58282h = viewModel;
                interfaceC3048a2 = interfaceC3048aMo12172C;
                m37040h(shoppingSelectionExpando, interfaceC3127m, list, iIntValue, tracking, C76975c.m241308e(-94593042, true, new b(listI1, list, onStackedButtonToggleClicked, iIntValue, interfaceC77835d, viewModel), interfaceC3048aMo12172C, 54), C76975c.m241308e(1784933581, true, new c(arrayList4, list, onStackedButtonToggleClicked, interfaceC77835d, c58282h), interfaceC3048aMo12172C, 54), interfaceC3048a2, 1769472, 0);
                interfaceC3048a2.mo12262r();
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048a2.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: zq2.x
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C9476b.m37046n(field, c58282h, onStackedButtonToggleClicked, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: n */
    public static final Unit m37046n(ShoppingMultiSelectionStackedTileField shoppingMultiSelectionStackedTileField, C58282h c58282h, Function1 function1, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m37045m(shoppingMultiSelectionStackedTileField, c58282h, function1, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: o */
    public static final void m37047o(ShoppingSelectableFilterOption shoppingSelectableFilterOption, InterfaceC77835d interfaceC77835d, InterfaceC53449i1<EnumC78664a> interfaceC53449i1, Function1<? super InterfaceC5119b, Unit> function1, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        ShoppingSelectableFilterOption shoppingSelectableFilterOption2;
        InterfaceC77835d interfaceC77835d2;
        final InterfaceC53449i1<EnumC78664a> interfaceC53449i12;
        Function1<? super InterfaceC5119b, Unit> function12;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(303161820);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(shoppingSelectableFilterOption) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(interfaceC77835d) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(interfaceC53449i1) ? 256 : 128;
        }
        if ((i14 & 3072) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(function1) ? 2048 : 1024;
        }
        if ((i15 & 1171) == 1170 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            shoppingSelectableFilterOption2 = shoppingSelectableFilterOption;
            interfaceC77835d2 = interfaceC77835d;
            interfaceC53449i12 = interfaceC53449i1;
            function12 = function1;
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(303161820, i15, -1, "com.eg.shareduicomponents.sortandfilter.ShoppingMultiSelectionStackedTileFieldSignals (ShoppingMultiSelectionStackedTileField.kt:133)");
            }
            interfaceC3048aMo12172C.mo12271u(-399118708);
            boolean zMo12203Q = interfaceC3048aMo12172C.mo12203Q(shoppingSelectableFilterOption) | interfaceC3048aMo12172C.mo12203Q(interfaceC77835d) | ((i15 & 896) == 256) | ((i15 & 7168) == 2048);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                shoppingSelectableFilterOption2 = shoppingSelectableFilterOption;
                interfaceC77835d2 = interfaceC77835d;
                interfaceC53449i12 = interfaceC53449i1;
                function12 = function1;
                d dVar = new d(shoppingSelectableFilterOption2, interfaceC77835d2, function12, interfaceC53449i12, null);
                interfaceC3048aMo12172C.mo12187I(dVar);
                objMo12199O = dVar;
            } else {
                shoppingSelectableFilterOption2 = shoppingSelectableFilterOption;
                interfaceC77835d2 = interfaceC77835d;
                interfaceC53449i12 = interfaceC53449i1;
                function12 = function1;
            }
            interfaceC3048aMo12172C.mo12262r();
            C90423g0.m167427g(shoppingSelectableFilterOption2, (Function2) objMo12199O, interfaceC3048aMo12172C, i15 & 14);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            final Function1<? super InterfaceC5119b, Unit> function13 = function12;
            final InterfaceC77835d interfaceC77835d3 = interfaceC77835d2;
            final ShoppingSelectableFilterOption shoppingSelectableFilterOption3 = shoppingSelectableFilterOption2;
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: zq2.d0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C9476b.m37048p(shoppingSelectableFilterOption3, interfaceC77835d3, interfaceC53449i12, function13, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: p */
    public static final Unit m37048p(ShoppingSelectableFilterOption shoppingSelectableFilterOption, InterfaceC77835d interfaceC77835d, InterfaceC53449i1 interfaceC53449i1, Function1 function1, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m37047o(shoppingSelectableFilterOption, interfaceC77835d, interfaceC53449i1, function1, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: q */
    public static final void m37049q(@NotNull final List<ShoppingMultiSelectionStackedTileField.TileMultiSelectionOption> options, @NotNull final List<C3143y> focusRequesters, @NotNull final Function1<? super InterfaceC5119b, Unit> onButtonToggleClicked, final int i14, final boolean z14, @NotNull final InterfaceC77835d signalProvider, @NotNull final C58282h viewModel, InterfaceC3048a interfaceC3048a, final int i15) {
        int i16;
        boolean z15;
        List<ShoppingMultiSelectionStackedTileField.TileMultiSelectionOption> list;
        List<C3143y> list2;
        Icon icon;
        String token;
        InterfaceC3048a interfaceC3048a2;
        Intrinsics.checkNotNullParameter(options, "options");
        Intrinsics.checkNotNullParameter(focusRequesters, "focusRequesters");
        Intrinsics.checkNotNullParameter(onButtonToggleClicked, "onButtonToggleClicked");
        Intrinsics.checkNotNullParameter(signalProvider, "signalProvider");
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(1622948439);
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
                C3049b.m12472S(1622948439, i18, -1, "com.eg.shareduicomponents.sortandfilter.TileMultiSelectionStackedOptions (ShoppingMultiSelectionStackedTileField.kt:162)");
            }
            if (options.isEmpty()) {
                if (C3049b.m12463J()) {
                    C3049b.m12471R();
                }
                InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
                if (interfaceC53450i2Mo12181F != null) {
                    final int i19 = i16;
                    final boolean z16 = z15;
                    interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: zq2.a0
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return C9476b.m37052t(options, focusRequesters, onButtonToggleClicked, i19, z16, signalProvider, viewModel, i15, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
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
            boolean zM37053u = m37053u(interfaceC53426d3M182384o4);
            interfaceC3048aMo12172C.mo12271u(1798082536);
            boolean zMo12274v = interfaceC3048aMo12172C.mo12274v(zM37053u) | interfaceC3048aMo12172C.mo12268t(list);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            if (zMo12274v || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                List<ShoppingMultiSelectionStackedTileField.TileMultiSelectionOption> list3 = list;
                ArrayList arrayList = new ArrayList(C41064g.m123540y(list3, 10));
                int i24 = 0;
                for (Object obj : list3) {
                    int i25 = i24 + 1;
                    if (i24 < 0) {
                        C41063f.m123537x();
                    }
                    final ShoppingMultiSelectionStackedTileField.TileMultiSelectionOption tileMultiSelectionOption = (ShoppingMultiSelectionStackedTileField.TileMultiSelectionOption) obj;
                    ShoppingSortAndFilterOptionFields shoppingSortAndFilterOptionFields = tileMultiSelectionOption.getShoppingSelectableFilterOption().getShoppingSortAndFilterOptionFields();
                    final ShoppingSelectableFilterOption shoppingSelectableFilterOption = tileMultiSelectionOption.getShoppingSelectableFilterOption();
                    Modifier modifierM174483b = C55920a.m174483b(Modifier.INSTANCE, i24, list2, Reflection.m123839c(ShoppingMultiSelectionStackedTileField.class).mo123794y(), interfaceC74589u);
                    String primary = shoppingSortAndFilterOptionFields.getPrimary();
                    String secondary = shoppingSortAndFilterOptionFields.getSecondary();
                    ShoppingSortAndFilterOptionFields.Icon icon2 = shoppingSortAndFilterOptionFields.getIcon();
                    arrayList.add(new ButtonToggleData(primary, secondary, (icon2 == null || (icon = icon2.getIcon()) == null || (token = icon.getToken()) == null) ? null : C62963h.m195971l(token, context, "icon__"), (shoppingSelectableFilterOption.getDisabled() || m37053u(interfaceC53426d3M182384o4)) ? false : true, shoppingSortAndFilterOptionFields.getSecondary() != null, shoppingSelectableFilterOption.getSelected(), modifierM174483b, new Function2() { // from class: zq2.b0
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj2, Object obj3) {
                            return C9476b.m37050r(shoppingSelectableFilterOption, onButtonToggleClicked, signalProvider, tileMultiSelectionOption, tracking, ((Boolean) obj2).booleanValue(), (String) obj3);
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
            C88299d.m277866c((List) objMo12199O, true, i14, z14, interfaceC3048a2, (i26 & 896) | 48 | (i26 & 7168));
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F2 = interfaceC3048a2.mo12181F();
        if (interfaceC53450i2Mo12181F2 != null) {
            final List<ShoppingMultiSelectionStackedTileField.TileMultiSelectionOption> list4 = list;
            final List<C3143y> list5 = list2;
            interfaceC53450i2Mo12181F2.mo12535a(new Function2() { // from class: zq2.c0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj2, Object obj3) {
                    return C9476b.m37051s(list4, list5, onButtonToggleClicked, i14, z14, signalProvider, viewModel, i15, (InterfaceC3048a) obj2, ((Integer) obj3).intValue());
                }
            });
        }
    }

    /* renamed from: r */
    public static final Unit m37050r(ShoppingSelectableFilterOption shoppingSelectableFilterOption, Function1 function1, InterfaceC77835d interfaceC77835d, ShoppingMultiSelectionStackedTileField.TileMultiSelectionOption tileMultiSelectionOption, InterfaceC74590v interfaceC74590v, boolean z14, String str) {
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

    /* renamed from: s */
    public static final Unit m37051s(List list, List list2, Function1 function1, int i14, boolean z14, InterfaceC77835d interfaceC77835d, C58282h c58282h, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m37049q(list, list2, function1, i14, z14, interfaceC77835d, c58282h, interfaceC3048a, C53512x1.m167679a(i15 | 1));
        return Unit.f159932a;
    }

    /* renamed from: t */
    public static final Unit m37052t(List list, List list2, Function1 function1, int i14, boolean z14, InterfaceC77835d interfaceC77835d, C58282h c58282h, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m37049q(list, list2, function1, i14, z14, interfaceC77835d, c58282h, interfaceC3048a, C53512x1.m167679a(i15 | 1));
        return Unit.f159932a;
    }

    /* renamed from: u */
    public static final boolean m37053u(InterfaceC53426d3<Boolean> interfaceC53426d3) {
        return interfaceC53426d3.getValue().booleanValue();
    }
}
