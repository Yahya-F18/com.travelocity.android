package com.p063eg.shareduicomponents.sortandfilter;

import android.content.res.Resources;
import androidx.compose.p019ui.focus.C3143y;
import androidx.compose.p019ui.focus.InterfaceC3127m;
import androidx.compose.p019ui.platform.C3448c1;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import ar2.InterfaceC5119b;
import ar2.OptionSelection;
import com.expedia.bookings.launch.referral.landing.IdentifiersLandingPage;
import com.expedia.bookings.utils.Constants;
import com.expedia.bookingservicing.changeBooking.flight.utils.UrlParamsAndKeys;
import com.expedia.flights.fdo.presentation.FlightDetailSideSheetViewModelImpl;
import com.expediagroup.egds.components.core.composables.C18462u;
import com.google.android.gms.dynamite.descriptors.com.google.android.gms.measurement.dynamite.ModuleDescriptor;
import com.p063eg.shareduicomponents.sortandfilter.C9478d;
import cr2.C20539a;
import du3.C23268a;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import ke.ClientSideAnalytics;
import kotlin.C53512x1;
import kotlin.C53513x2;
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
import md0.vr0;
import nr2.C55920a;
import oc3.ExpandoPeekLink;
import okhttp3.internal.http2.Http2;
import okio.Segment;
import or2.C58282h;
import org.jetbrains.annotations.NotNull;
import p607t1.C71330i;
import p658v0.C76975c;
import p813zj.ShoppingSelectableFilterOption;
import p813zj.ShoppingSelectionExpando;
import p813zj.ShoppingSelectionField;
import rz2.C66903q;
import tc3.EnumC72105i;
import tz2.InterfaceC74589u;
import tz2.InterfaceC74590v;
import tz2.InterfaceC74591w;
import xv3.C84143y0;
import xv3.InterfaceC84103o0;
import zq2.C88399x1;

/* compiled from: ShoppingSelectionField.kt */
@Metadata(m122959d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\u0003\u001a7\u0010\t\u001a\u00020\u00062\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0016\u0010\b\u001a\u0012\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u0004j\u0002`\u0007H\u0001¢\u0006\u0004\b\t\u0010\n\u001a\u0081\u0001\u0010\u001b\u001a\u00020\u00062\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\r2\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00100\u000f2\u0006\u0010\u0013\u001a\u00020\u00122\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00140\u000f2\u0016\u0010\b\u001a\u0012\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u0004j\u0002`\u00072\u0006\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0018\u001a\u00020\u00122\f\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00120\u00192\u0006\u0010\u0003\u001a\u00020\u0002H\u0001¢\u0006\u0004\b\u001b\u0010\u001c\u001ac\u0010\u001d\u001a\u00020\u00062\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00140\u000f2\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00100\u000f2\u0016\u0010\b\u001a\u0012\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u0004j\u0002`\u00072\u0006\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0018\u001a\u00020\u00122\u0006\u0010\u001a\u001a\u00020\u00122\u0006\u0010\u0003\u001a\u00020\u0002H\u0003¢\u0006\u0004\b\u001d\u0010\u001e\u001aM\u0010 \u001a\u00020\u00062\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00140\u000f2\u0006\u0010\u001f\u001a\u00020\u00122\u0006\u0010\u0018\u001a\u00020\u00122\u0006\u0010\u0017\u001a\u00020\u00162\u0016\u0010\b\u001a\u0012\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u0004j\u0002`\u0007H\u0002¢\u0006\u0004\b \u0010!*$\b\u0000\u0010\b\"\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u00042\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u0004¨\u0006%²\u0006\u000e\u0010#\u001a\u00020\"8\n@\nX\u008a\u008e\u0002²\u0006\f\u0010$\u001a\u00020\"8\nX\u008a\u0084\u0002"}, m122960d2 = {"Lzj/f8;", "selectionField", "Lor2/h;", "viewModel", "Lkotlin/Function1;", "Lar2/b;", "", "Lcom/eg/shareduicomponents/sortandfilter/onRadioButtonClicked;", "onRadioButtonClicked", "g", "(Lzj/f8;Lor2/h;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;I)V", "Lzj/b8;", "expando", "Landroidx/compose/ui/focus/m;", "focusManager", "", "Landroidx/compose/ui/focus/y;", "focusRequesters", "", "threshold", "Lzj/f8$b;", UrlParamsAndKeys.optionsParam, "Ltz2/v;", "tracking", "prevSelection", "Ln0/i1;", FlightDetailSideSheetViewModelImpl.FLIGHT_DETAIL_SELECTED_INDEX, "n", "(Lzj/b8;Landroidx/compose/ui/focus/m;Ljava/util/List;ILjava/util/List;Lkotlin/jvm/functions/Function1;Ltz2/v;ILn0/i1;Lor2/h;Landroidx/compose/runtime/a;I)V", "j", "(Ljava/util/List;Ljava/util/List;Lkotlin/jvm/functions/Function1;Ltz2/v;IILor2/h;Landroidx/compose/runtime/a;I)V", "selectedValue", "u", "(Ljava/util/List;IILtz2/v;Lkotlin/jvm/functions/Function1;)V", "", "expanded", IdentifiersLandingPage.TEST_TAG_LOADING, "sort-and-filter_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: com.eg.shareduicomponents.sortandfilter.d */
/* loaded from: classes2.dex */
public final class C9478d {

    /* compiled from: ShoppingSelectionField.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: com.eg.shareduicomponents.sortandfilter.d$a */
    public static final class a implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ List<ShoppingSelectionField.Option> f46259d;

        /* renamed from: e */
        public final /* synthetic */ int f46260e;

        /* renamed from: f */
        public final /* synthetic */ List<C3143y> f46261f;

        /* renamed from: g */
        public final /* synthetic */ Function1<InterfaceC5119b, Unit> f46262g;

        /* renamed from: h */
        public final /* synthetic */ InterfaceC74590v f46263h;

        /* renamed from: i */
        public final /* synthetic */ int f46264i;

        /* renamed from: j */
        public final /* synthetic */ InterfaceC53449i1<Integer> f46265j;

        /* renamed from: k */
        public final /* synthetic */ C58282h f46266k;

        /* JADX WARN: Multi-variable type inference failed */
        public a(List<ShoppingSelectionField.Option> list, int i14, List<C3143y> list2, Function1<? super InterfaceC5119b, Unit> function1, InterfaceC74590v interfaceC74590v, int i15, InterfaceC53449i1<Integer> interfaceC53449i1, C58282h c58282h) {
            this.f46259d = list;
            this.f46260e = i14;
            this.f46261f = list2;
            this.f46262g = function1;
            this.f46263h = interfaceC74590v;
            this.f46264i = i15;
            this.f46265j = interfaceC53449i1;
            this.f46266k = c58282h;
        }

        /* renamed from: a */
        public final void m37109a(InterfaceC3048a interfaceC3048a, int i14) {
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1954046637, i14, -1, "com.eg.shareduicomponents.sortandfilter.ShoppingSelectionOptionExpando.<anonymous> (ShoppingSelectionField.kt:145)");
            }
            C9478d.m37097j(CollectionsKt.m123336i1(this.f46259d, this.f46260e), this.f46261f, this.f46262g, this.f46263h, this.f46264i, this.f46265j.getValue().intValue(), this.f46266k, interfaceC3048a, 0);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            m37109a(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: ShoppingSelectionField.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: com.eg.shareduicomponents.sortandfilter.d$b */
    public static final class b implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ List<ShoppingSelectionField.Option> f46267d;

        /* renamed from: e */
        public final /* synthetic */ List<C3143y> f46268e;

        /* renamed from: f */
        public final /* synthetic */ Function1<InterfaceC5119b, Unit> f46269f;

        /* renamed from: g */
        public final /* synthetic */ InterfaceC74590v f46270g;

        /* renamed from: h */
        public final /* synthetic */ int f46271h;

        /* renamed from: i */
        public final /* synthetic */ InterfaceC53449i1<Integer> f46272i;

        /* renamed from: j */
        public final /* synthetic */ C58282h f46273j;

        /* renamed from: k */
        public final /* synthetic */ InterfaceC3127m f46274k;

        /* renamed from: l */
        public final /* synthetic */ int f46275l;

        /* renamed from: m */
        public final /* synthetic */ InterfaceC74589u f46276m;

        /* renamed from: n */
        public final /* synthetic */ InterfaceC53449i1<Boolean> f46277n;

        /* compiled from: ShoppingSelectionField.kt */
        @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
        @DebugMetadata(m123674c = "com.eg.shareduicomponents.sortandfilter.ShoppingSelectionFieldKt$ShoppingSelectionOptionExpando$3$1$1", m123675f = "ShoppingSelectionField.kt", m123676l = {ModuleDescriptor.MODULE_VERSION}, m123677m = "invokeSuspend")
        /* renamed from: com.eg.shareduicomponents.sortandfilter.d$b$a */
        public static final class a extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

            /* renamed from: d */
            public int f46278d;

            /* renamed from: e */
            public final /* synthetic */ InterfaceC3127m f46279e;

            /* renamed from: f */
            public final /* synthetic */ List<C3143y> f46280f;

            /* renamed from: g */
            public final /* synthetic */ int f46281g;

            /* renamed from: h */
            public final /* synthetic */ InterfaceC74589u f46282h;

            /* renamed from: i */
            public final /* synthetic */ InterfaceC53449i1<Boolean> f46283i;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(InterfaceC3127m interfaceC3127m, List<C3143y> list, int i14, InterfaceC74589u interfaceC74589u, InterfaceC53449i1<Boolean> interfaceC53449i1, Continuation<? super a> continuation) {
                super(2, continuation);
                this.f46279e = interfaceC3127m;
                this.f46280f = list;
                this.f46281g = i14;
                this.f46282h = interfaceC74589u;
                this.f46283i = interfaceC53449i1;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new a(this.f46279e, this.f46280f, this.f46281g, this.f46282h, this.f46283i, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                Object objM68194g = C23268a.m68194g();
                int i14 = this.f46278d;
                if (i14 == 0) {
                    ResultKt.m122984b(obj);
                    if (C9478d.m37104q(this.f46283i)) {
                        this.f46279e.mo12901p(true);
                        this.f46278d = 1;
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
                C55920a.m174482a(this.f46280f, this.f46281g, Reflection.m123839c(ShoppingSelectionField.class).mo123794y(), this.f46282h);
                return Unit.f159932a;
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
                return ((a) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        public b(List<ShoppingSelectionField.Option> list, List<C3143y> list2, Function1<? super InterfaceC5119b, Unit> function1, InterfaceC74590v interfaceC74590v, int i14, InterfaceC53449i1<Integer> interfaceC53449i1, C58282h c58282h, InterfaceC3127m interfaceC3127m, int i15, InterfaceC74589u interfaceC74589u, InterfaceC53449i1<Boolean> interfaceC53449i12) {
            this.f46267d = list;
            this.f46268e = list2;
            this.f46269f = function1;
            this.f46270g = interfaceC74590v;
            this.f46271h = i14;
            this.f46272i = interfaceC53449i1;
            this.f46273j = c58282h;
            this.f46274k = interfaceC3127m;
            this.f46275l = i15;
            this.f46276m = interfaceC74589u;
            this.f46277n = interfaceC53449i12;
        }

        /* renamed from: a */
        public final void m37110a(InterfaceC3048a interfaceC3048a, int i14) {
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-156596174, i14, -1, "com.eg.shareduicomponents.sortandfilter.ShoppingSelectionOptionExpando.<anonymous> (ShoppingSelectionField.kt:120)");
            }
            C9478d.m37097j(this.f46267d, this.f46268e, this.f46269f, this.f46270g, this.f46271h, this.f46272i.getValue().intValue(), this.f46273j, interfaceC3048a, 0);
            Boolean boolValueOf = Boolean.valueOf(C9478d.m37104q(this.f46277n));
            interfaceC3048a.mo12271u(802273862);
            boolean zMo12203Q = interfaceC3048a.mo12203Q(this.f46274k) | interfaceC3048a.mo12203Q(this.f46268e) | interfaceC3048a.mo12283y(this.f46275l) | interfaceC3048a.mo12203Q(this.f46276m);
            InterfaceC3127m interfaceC3127m = this.f46274k;
            List<C3143y> list = this.f46268e;
            int i15 = this.f46275l;
            InterfaceC74589u interfaceC74589u = this.f46276m;
            InterfaceC53449i1<Boolean> interfaceC53449i1 = this.f46277n;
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
            m37110a(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* renamed from: g */
    public static final void m37094g(@NotNull final ShoppingSelectionField selectionField, @NotNull C58282h c58282h, @NotNull Function1<? super InterfaceC5119b, Unit> function1, InterfaceC3048a interfaceC3048a, final int i14) {
        final C58282h viewModel = c58282h;
        final Function1<? super InterfaceC5119b, Unit> onRadioButtonClicked = function1;
        Intrinsics.checkNotNullParameter(selectionField, "selectionField");
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        Intrinsics.checkNotNullParameter(onRadioButtonClicked, "onRadioButtonClicked");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(38613731);
        int i15 = (i14 & 6) == 0 ? (interfaceC3048aMo12172C.mo12203Q(selectionField) ? 4 : 2) | i14 : i14;
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(viewModel) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(onRadioButtonClicked) ? 256 : 128;
        }
        if ((i15 & 147) == 146 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(38613731, i15, -1, "com.eg.shareduicomponents.sortandfilter.ShoppingSelectionField (ShoppingSelectionField.kt:40)");
            }
            List<ShoppingSelectionField.Option> listM275240d = selectionField.m275240d();
            if (listM275240d != null && listM275240d.isEmpty()) {
                if (C3049b.m12463J()) {
                    C3049b.m12471R();
                }
                InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
                if (interfaceC53450i2Mo12181F != null) {
                    interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: zq2.p1
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return C9478d.m37095h(selectionField, viewModel, onRadioButtonClicked, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                        }
                    });
                    return;
                }
                return;
            }
            interfaceC3048aMo12172C.mo12271u(-1509844405);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            if (objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                List<ShoppingSelectionField.Option> listM275240d2 = selectionField.m275240d();
                if (listM275240d2 != null) {
                    List<ShoppingSelectionField.Option> list = listM275240d2;
                    ArrayList arrayList = new ArrayList(C41064g.m123540y(list, 10));
                    for (ShoppingSelectionField.Option option : list) {
                        arrayList.add(new C3143y());
                    }
                    objMo12199O = arrayList;
                } else {
                    objMo12199O = C41063f.m123527n();
                }
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            List list2 = (List) objMo12199O;
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048aMo12172C.mo12271u(-1509839802);
            C88399x1.m278106e(selectionField.getShoppingSortAndFilterCommonFields(), null, interfaceC3048aMo12172C, 0, 2);
            interfaceC3048aMo12172C.mo12262r();
            List<ShoppingSelectionField.Option> listM275240d3 = selectionField.m275240d();
            if (listM275240d3 != null) {
                Object objMo12231e = interfaceC3048aMo12172C.mo12231e(C66903q.m209722U());
                if (objMo12231e == null) {
                    throw new IllegalArgumentException("Required value was null.");
                }
                InterfaceC74590v tracking = ((InterfaceC74591w) objMo12231e).getTracking();
                Iterator<ShoppingSelectionField.Option> it = listM275240d3.iterator();
                int i16 = 0;
                while (true) {
                    if (!it.hasNext()) {
                        i16 = -1;
                        break;
                    } else if (it.next().getShoppingSelectableFilterOption().getSelected()) {
                        break;
                    } else {
                        i16++;
                    }
                }
                InterfaceC53449i1 interfaceC53449i1M167685f = C53513x2.m167685f(Integer.valueOf(i16 != -1 ? i16 : 0), null, 2, null);
                int iIntValue = ((Number) interfaceC53449i1M167685f.getValue()).intValue();
                ShoppingSelectionField.Expando expando = selectionField.getExpando();
                ShoppingSelectionExpando shoppingSelectionExpando = expando != null ? expando.getShoppingSelectionExpando() : null;
                Integer threshold = shoppingSelectionExpando != null ? shoppingSelectionExpando.getThreshold() : null;
                InterfaceC3127m interfaceC3127m = (InterfaceC3127m) interfaceC3048aMo12172C.mo12231e(C3448c1.m14927h());
                if (threshold == null || listM275240d3.size() <= threshold.intValue()) {
                    interfaceC3048aMo12172C.mo12271u(1841146569);
                    viewModel = c58282h;
                    onRadioButtonClicked = function1;
                    m37097j(listM275240d3, list2, onRadioButtonClicked, tracking, iIntValue, ((Number) interfaceC53449i1M167685f.getValue()).intValue(), viewModel, interfaceC3048aMo12172C, (i15 & 896) | ((i15 << 15) & 3670016));
                    interfaceC3048aMo12172C.mo12262r();
                } else {
                    interfaceC3048aMo12172C.mo12271u(1841539463);
                    m37101n(shoppingSelectionExpando, interfaceC3127m, list2, threshold.intValue(), listM275240d3, onRadioButtonClicked, tracking, iIntValue, interfaceC53449i1M167685f, viewModel, interfaceC3048aMo12172C, ((i15 << 24) & 1879048192) | ((i15 << 9) & 458752));
                    interfaceC3048aMo12172C.mo12262r();
                    viewModel = c58282h;
                    onRadioButtonClicked = function1;
                }
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F2 = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F2 != null) {
            interfaceC53450i2Mo12181F2.mo12535a(new Function2() { // from class: zq2.q1
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C9478d.m37096i(selectionField, viewModel, onRadioButtonClicked, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: h */
    public static final Unit m37095h(ShoppingSelectionField shoppingSelectionField, C58282h c58282h, Function1 function1, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m37094g(shoppingSelectionField, c58282h, function1, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: i */
    public static final Unit m37096i(ShoppingSelectionField shoppingSelectionField, C58282h c58282h, Function1 function1, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m37094g(shoppingSelectionField, c58282h, function1, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:67:0x00e5  */
    /* renamed from: j */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m37097j(final java.util.List<p813zj.ShoppingSelectionField.Option> r30, final java.util.List<androidx.compose.p019ui.focus.C3143y> r31, final kotlin.jvm.functions.Function1<? super ar2.InterfaceC5119b, kotlin.Unit> r32, final tz2.InterfaceC74590v r33, final int r34, final int r35, final or2.C58282h r36, androidx.compose.runtime.InterfaceC3048a r37, final int r38) {
        /*
            Method dump skipped, instructions count: 464
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.p063eg.shareduicomponents.sortandfilter.C9478d.m37097j(java.util.List, java.util.List, kotlin.jvm.functions.Function1, tz2.v, int, int, or2.h, androidx.compose.runtime.a, int):void");
    }

    /* renamed from: k */
    public static final boolean m37098k(InterfaceC53426d3<Boolean> interfaceC53426d3) {
        return interfaceC53426d3.getValue().booleanValue();
    }

    /* renamed from: l */
    public static final Unit m37099l(List list, int i14, InterfaceC74590v interfaceC74590v, Function1 function1, int i15) {
        m37108u(list, i15, i14, interfaceC74590v, function1);
        return Unit.f159932a;
    }

    /* renamed from: m */
    public static final Unit m37100m(List list, List list2, Function1 function1, InterfaceC74590v interfaceC74590v, int i14, int i15, C58282h c58282h, int i16, InterfaceC3048a interfaceC3048a, int i17) {
        m37097j(list, list2, function1, interfaceC74590v, i14, i15, c58282h, interfaceC3048a, C53512x1.m167679a(i16 | 1));
        return Unit.f159932a;
    }

    /* renamed from: n */
    public static final void m37101n(@NotNull final ShoppingSelectionExpando expando, @NotNull final InterfaceC3127m focusManager, @NotNull final List<C3143y> focusRequesters, final int i14, @NotNull final List<ShoppingSelectionField.Option> options, @NotNull final Function1<? super InterfaceC5119b, Unit> onRadioButtonClicked, @NotNull final InterfaceC74590v tracking, final int i15, @NotNull final InterfaceC53449i1<Integer> selectedIndex, @NotNull final C58282h viewModel, InterfaceC3048a interfaceC3048a, final int i16) throws Resources.NotFoundException {
        int i17;
        int i18;
        int i19;
        InterfaceC3048a interfaceC3048a2;
        Intrinsics.checkNotNullParameter(expando, "expando");
        Intrinsics.checkNotNullParameter(focusManager, "focusManager");
        Intrinsics.checkNotNullParameter(focusRequesters, "focusRequesters");
        Intrinsics.checkNotNullParameter(options, "options");
        Intrinsics.checkNotNullParameter(onRadioButtonClicked, "onRadioButtonClicked");
        Intrinsics.checkNotNullParameter(tracking, "tracking");
        Intrinsics.checkNotNullParameter(selectedIndex, "selectedIndex");
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(2082889539);
        if ((i16 & 6) == 0) {
            i17 = (interfaceC3048aMo12172C.mo12203Q(expando) ? 4 : 2) | i16;
        } else {
            i17 = i16;
        }
        if ((i16 & 48) == 0) {
            i17 |= interfaceC3048aMo12172C.mo12203Q(focusManager) ? 32 : 16;
        }
        if ((i16 & 384) == 0) {
            i17 |= interfaceC3048aMo12172C.mo12203Q(focusRequesters) ? 256 : 128;
        }
        if ((i16 & 3072) == 0) {
            i18 = i14;
            i17 |= interfaceC3048aMo12172C.mo12283y(i18) ? 2048 : 1024;
        } else {
            i18 = i14;
        }
        if ((i16 & 24576) == 0) {
            i17 |= interfaceC3048aMo12172C.mo12203Q(options) ? Http2.INITIAL_MAX_FRAME_SIZE : Segment.SIZE;
        }
        if ((196608 & i16) == 0) {
            i17 |= interfaceC3048aMo12172C.mo12203Q(onRadioButtonClicked) ? 131072 : 65536;
        }
        if ((1572864 & i16) == 0) {
            i17 |= interfaceC3048aMo12172C.mo12203Q(tracking) ? Constants.DEFAULT_MAX_CACHE_SIZE : 524288;
        }
        if ((12582912 & i16) == 0) {
            i19 = i15;
            i17 |= interfaceC3048aMo12172C.mo12283y(i19) ? 8388608 : 4194304;
        } else {
            i19 = i15;
        }
        if ((100663296 & i16) == 0) {
            i17 |= interfaceC3048aMo12172C.mo12268t(selectedIndex) ? 67108864 : 33554432;
        }
        if ((805306368 & i16) == 0) {
            i17 |= interfaceC3048aMo12172C.mo12203Q(viewModel) ? 536870912 : 268435456;
        }
        if ((306783379 & i17) == 306783378 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            interfaceC3048a2 = interfaceC3048aMo12172C;
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(2082889539, i17, -1, "com.eg.shareduicomponents.sortandfilter.ShoppingSelectionOptionExpando (ShoppingSelectionField.kt:101)");
            }
            interfaceC3048aMo12172C.mo12271u(1155577691);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            InterfaceC3048a.Companion companion = InterfaceC3048a.INSTANCE;
            if (objMo12199O == companion.m12453a()) {
                objMo12199O = C53513x2.m167685f(Boolean.FALSE, null, 2, null);
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            final InterfaceC53449i1 interfaceC53449i1 = (InterfaceC53449i1) objMo12199O;
            interfaceC3048aMo12172C.mo12262r();
            InterfaceC74589u interfaceC74589u = (InterfaceC74589u) interfaceC3048aMo12172C.mo12231e(C66903q.m209721T());
            boolean zM37104q = m37104q(interfaceC53449i1);
            String collapseLabel = expando.getCollapseLabel();
            interfaceC3048aMo12172C.mo12271u(1155584044);
            if (collapseLabel == null) {
                collapseLabel = C71330i.m223057b(C9474R.string.expando_show_less, interfaceC3048aMo12172C, 0);
            }
            String str = collapseLabel;
            interfaceC3048aMo12172C.mo12262r();
            String expandLabel = expando.getExpandLabel();
            interfaceC3048aMo12172C.mo12271u(1155587594);
            if (expandLabel == null) {
                expandLabel = C71330i.m223057b(C9474R.string.expando_show_more, interfaceC3048aMo12172C, 0);
            }
            interfaceC3048aMo12172C.mo12262r();
            ExpandoPeekLink expandoPeekLink = new ExpandoPeekLink(EnumC72105i.f289076g, expandLabel, str, expando.getExpandAccessibilityLabel(), expando.getCollapseAccessibilityLabel());
            interfaceC3048aMo12172C.mo12271u(1155597336);
            Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
            if (objMo12199O2 == companion.m12453a()) {
                objMo12199O2 = new Function1() { // from class: zq2.t1
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C9478d.m37102o(interfaceC53449i1, ((Boolean) obj).booleanValue());
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O2);
            }
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048a2 = interfaceC3048aMo12172C;
            C18462u.m46435b(zM37104q, (Function1) objMo12199O2, expandoPeekLink, false, C76975c.m241308e(-1954046637, true, new a(options, i18, focusRequesters, onRadioButtonClicked, tracking, i19, selectedIndex, viewModel), interfaceC3048aMo12172C, 54), C76975c.m241308e(-156596174, true, new b(options, focusRequesters, onRadioButtonClicked, tracking, i15, selectedIndex, viewModel, focusManager, i14, interfaceC74589u, interfaceC53449i1), interfaceC3048aMo12172C, 54), interfaceC3048a2, (ExpandoPeekLink.f227343f << 6) | 221232, 8);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048a2.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: zq2.u1
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C9478d.m37103p(expando, focusManager, focusRequesters, i14, options, onRadioButtonClicked, tracking, i15, selectedIndex, viewModel, i16, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: o */
    public static final Unit m37102o(InterfaceC53449i1 interfaceC53449i1, boolean z14) {
        m37105r(interfaceC53449i1, z14);
        return Unit.f159932a;
    }

    /* renamed from: p */
    public static final Unit m37103p(ShoppingSelectionExpando shoppingSelectionExpando, InterfaceC3127m interfaceC3127m, List list, int i14, List list2, Function1 function1, InterfaceC74590v interfaceC74590v, int i15, InterfaceC53449i1 interfaceC53449i1, C58282h c58282h, int i16, InterfaceC3048a interfaceC3048a, int i17) throws Resources.NotFoundException {
        m37101n(shoppingSelectionExpando, interfaceC3127m, list, i14, list2, function1, interfaceC74590v, i15, interfaceC53449i1, c58282h, interfaceC3048a, C53512x1.m167679a(i16 | 1));
        return Unit.f159932a;
    }

    /* renamed from: q */
    public static final boolean m37104q(InterfaceC53449i1<Boolean> interfaceC53449i1) {
        return interfaceC53449i1.getValue().booleanValue();
    }

    /* renamed from: r */
    public static final void m37105r(InterfaceC53449i1<Boolean> interfaceC53449i1, boolean z14) {
        interfaceC53449i1.setValue(Boolean.valueOf(z14));
    }

    /* renamed from: u */
    public static final void m37108u(List<ShoppingSelectionField.Option> list, int i14, int i15, InterfaceC74590v interfaceC74590v, Function1<? super InterfaceC5119b, Unit> function1) {
        String rawValue;
        ShoppingSelectionField.Option option = list.get(i14);
        ShoppingSelectionField.Option option2 = list.get(i15);
        ShoppingSelectableFilterOption shoppingSelectableFilterOption = option.getShoppingSelectableFilterOption();
        if (shoppingSelectableFilterOption.getSelected()) {
            return;
        }
        ClientSideAnalytics clientSideAnalytics = shoppingSelectableFilterOption.getSelectAnalytics().getClientSideAnalytics();
        String referrerId = clientSideAnalytics.getReferrerId();
        String linkName = clientSideAnalytics.getLinkName();
        vr0 eventType = clientSideAnalytics.getEventType();
        if (eventType == null || (rawValue = eventType.getRawValue()) == null) {
            rawValue = vr0.f205000g.getRawValue();
        }
        interfaceC74590v.trackEvent(referrerId, linkName, rawValue, C20539a.m59950a(shoppingSelectableFilterOption.getSelectAnalytics().getUisPrimeMessages().m275781a()));
        InterfaceC5119b.Companion companion = InterfaceC5119b.INSTANCE;
        function1.invoke(companion.m24122a(new OptionSelection(ShoppingSelectableFilterOption.m275361b(option.getShoppingSelectableFilterOption(), null, null, null, null, true, false, false, null, null, null, null, null, 4079, null))));
        function1.invoke(companion.m24122a(new OptionSelection(ShoppingSelectableFilterOption.m275361b(option2.getShoppingSelectableFilterOption(), null, null, null, null, false, false, false, null, null, null, null, null, 4079, null))));
    }
}
