package ir2;

import android.content.Context;
import android.content.res.Resources;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityManager;
import androidx.compose.foundation.layout.C1997d0;
import androidx.compose.foundation.layout.C2008g;
import androidx.compose.foundation.layout.C2043r1;
import androidx.compose.foundation.layout.C2049t1;
import androidx.compose.foundation.layout.InterfaceC2022k0;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.focus.C3111e;
import androidx.compose.p019ui.focus.InterfaceC3127m;
import androidx.compose.p019ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.p019ui.platform.C3519q2;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import ar2.InterfaceC5119b;
import ar2.ResetFilterByIdSelection;
import ar2.SelectedFiltersSelection;
import ar2.SuggestedFilterSelection;
import com.bex.graphqlmodels.egds.fragment.Icon;
import com.expedia.bookings.utils.Constants;
import com.expediagroup.egds.components.core.composables.C18439k0;
import com.expediagroup.egds.tokens.C18518c;
import cr2.C20554p;
import du3.C23268a;
import ge.EgdsBasicPill;
import ge.EgdsBasicRemovablePill;
import ge.EgdsPillCommonFields;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.function.Predicate;
import java.util.function.UnaryOperator;
import jr2.C37919a;
import jr2.C37920b;
import kotlin.C53493s2;
import kotlin.C53512x1;
import kotlin.C90423g0;
import kotlin.InterfaceC53450i2;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.C41063f;
import kotlin.collections.C41064g;
import kotlin.collections.C41067j;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kr2.BasicFilterPayload;
import kr2.C41583c;
import kr2.InterfaceC41584d;
import kr2.SelectedFilterPillPayload;
import md0.vk3;
import md0.xk3;
import okhttp3.internal.http2.Http2;
import okio.Segment;
import org.jetbrains.annotations.NotNull;
import p658v0.C76975c;
import p760y0.SnapshotStateList;
import p813zj.ShoppingSelectedFilter;
import p813zj.ShoppingSelectedFiltersField;
import qr1.C62963h;
import rz2.C66903q;
import s72.C68042r;
import tz2.InterfaceC74590v;
import tz2.InterfaceC74591w;
import vj0.InterfaceC77835d;
import xv3.InterfaceC84103o0;
import zc3.AbstractC87105b;
import zc3.EGDSPillAttributes;
import zq2.C88399x1;

/* compiled from: ShoppingSelectedFiltersField.kt */
@Metadata(m122959d1 = {"\u0000p\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010!\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0003\u001a/\u0010\u0007\u001a\u00020\u00042\u0006\u0010\u0001\u001a\u00020\u00002\u0016\u0010\u0006\u001a\u0012\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u0002j\u0002`\u0005H\u0001¢\u0006\u0004\b\u0007\u0010\b\u001ai\u0010\u0014\u001a\u00020\u00042\u0006\u0010\t\u001a\u00020\u00002\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\f2\u001a\u0010\u0011\u001a\u0016\u0012\u0004\u0012\u00020\u000f\u0018\u00010\u000ej\n\u0012\u0004\u0012\u00020\u000f\u0018\u0001`\u00102\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u000f0\u00122\u0016\u0010\u0006\u001a\u0012\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u0002j\u0002`\u0005H\u0002¢\u0006\u0004\b\u0014\u0010\u0015\u001a=\u0010\u0016\u001a\u00020\u00042\u0016\u0010\u0006\u001a\u0012\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u0002j\u0002`\u00052\u0006\u0010\t\u001a\u00020\u00002\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u000f0\u0012H\u0002¢\u0006\u0004\b\u0016\u0010\u0017\u001aM\u0010\u001b\u001a\u00020\u00042\u0006\u0010\u0001\u001a\u00020\u00002\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u000f0\u00182\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\u001a\u001a\u00020\u00192\u0016\u0010\u0006\u001a\u0012\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u0002j\u0002`\u0005H\u0003¢\u0006\u0004\b\u001b\u0010\u001c\u001a7\u0010 \u001a\u00020\u00042\u0006\u0010\u001e\u001a\u00020\u001d2\u0016\u0010\u001f\u001a\u0012\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u0002j\u0002`\u00052\u0006\u0010\u001a\u001a\u00020\u0019H\u0003¢\u0006\u0004\b \u0010!\u001aq\u0010)\u001a\u00020\u00042\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u000f0\u00182\u0006\u0010\u001e\u001a\u00020\u001d2\u000e\u0010$\u001a\n\u0012\u0004\u0012\u00020#\u0018\u00010\"2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\u001a\u001a\u00020\u00192\u0016\u0010\u0006\u001a\u0012\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u0002j\u0002`\u00052\b\u0010&\u001a\u0004\u0018\u00010%2\b\b\u0002\u0010(\u001a\u00020'H\u0003¢\u0006\u0004\b)\u0010*\u001a!\u0010-\u001a\u00020,*\b\u0012\u0004\u0012\u00020'0\"2\u0006\u0010+\u001a\u00020'H\u0002¢\u0006\u0004\b-\u0010.*$\b\u0000\u0010\u0006\"\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u00022\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u0002¨\u0006/"}, m122960d2 = {"Lzj/x7;", "data", "Lkotlin/Function1;", "Lar2/b;", "", "Lcom/eg/shareduicomponents/sortandfilter/shoppingSelectedFiltersField/onFilterSelectionChange;", "onFilterSelectionChange", "B", "(Lzj/x7;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;I)V", "shoppingData", "Lvj0/d;", "signalProvider", "Lxv3/o0;", "scope", "Ljava/util/Comparator;", "Lzj/x7$b;", "Lkotlin/Comparator;", "comparator", "", "selectedFilters", "P", "(Lzj/x7;Lvj0/d;Lxv3/o0;Ljava/util/Comparator;Ljava/util/List;Lkotlin/jvm/functions/Function1;)V", "O", "(Lkotlin/jvm/functions/Function1;Lzj/x7;Ljava/util/List;)V", "Ly0/v;", "Ltz2/v;", "tracking", "y", "(Lzj/x7;Ly0/v;Lvj0/d;Ltz2/v;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;I)V", "Lzj/m7;", "selectedFilter", "filterAction", "E", "(Lzj/m7;Lkotlin/jvm/functions/Function1;Ltz2/v;Landroidx/compose/runtime/a;I)V", "", "Lzj/mc;", "emitters", "Landroid/view/accessibility/AccessibilityManager;", "accessibilityManager", "", "filterRemoved", "s", "(Ly0/v;Lzj/m7;Ljava/util/List;Lvj0/d;Ltz2/v;Lkotlin/jvm/functions/Function1;Landroid/view/accessibility/AccessibilityManager;Ljava/lang/String;Landroidx/compose/runtime/a;II)V", "value", "", "N", "(Ljava/util/List;Ljava/lang/String;)I", "sort-and-filter_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: ir2.s */
/* loaded from: classes2.dex */
public final class C35449s {

    /* compiled from: ShoppingSelectedFiltersField.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: ir2.s$a */
    public static final class a implements Function3<InterfaceC2022k0, InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ SnapshotStateList<ShoppingSelectedFiltersField.ShoppingSelectedFilter> f135445d;

        /* renamed from: e */
        public final /* synthetic */ InterfaceC77835d f135446e;

        /* renamed from: f */
        public final /* synthetic */ InterfaceC74590v f135447f;

        /* renamed from: g */
        public final /* synthetic */ Function1<InterfaceC5119b, Unit> f135448g;

        /* renamed from: h */
        public final /* synthetic */ AccessibilityManager f135449h;

        /* JADX WARN: Multi-variable type inference failed */
        public a(SnapshotStateList<ShoppingSelectedFiltersField.ShoppingSelectedFilter> snapshotStateList, InterfaceC77835d interfaceC77835d, InterfaceC74590v interfaceC74590v, Function1<? super InterfaceC5119b, Unit> function1, AccessibilityManager accessibilityManager) {
            this.f135445d = snapshotStateList;
            this.f135446e = interfaceC77835d;
            this.f135447f = interfaceC74590v;
            this.f135448g = function1;
            this.f135449h = accessibilityManager;
        }

        /* renamed from: a */
        public final void m105874a(InterfaceC2022k0 FlowRow, InterfaceC3048a interfaceC3048a, int i14) throws Resources.NotFoundException {
            ArrayList arrayList;
            Intrinsics.checkNotNullParameter(FlowRow, "$this$FlowRow");
            if ((i14 & 17) == 16 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-381708397, i14, -1, "com.eg.shareduicomponents.sortandfilter.shoppingSelectedFiltersField.SelectedFiltersFieldContent.<anonymous> (ShoppingSelectedFiltersField.kt:200)");
            }
            SnapshotStateList<ShoppingSelectedFiltersField.ShoppingSelectedFilter> snapshotStateList = this.f135445d;
            InterfaceC77835d interfaceC77835d = this.f135446e;
            InterfaceC74590v interfaceC74590v = this.f135447f;
            Function1<InterfaceC5119b, Unit> function1 = this.f135448g;
            AccessibilityManager accessibilityManager = this.f135449h;
            int i15 = 0;
            for (ShoppingSelectedFiltersField.ShoppingSelectedFilter shoppingSelectedFilter : snapshotStateList) {
                int i16 = i15 + 1;
                if (i15 < 0) {
                    C41063f.m123537x();
                }
                ShoppingSelectedFilter shoppingSelectedFilter2 = shoppingSelectedFilter.getShoppingSelectedFilter();
                List<ShoppingSelectedFilter.Emitter> listM275649a = shoppingSelectedFilter2.m275649a();
                if (listM275649a != null) {
                    List<ShoppingSelectedFilter.Emitter> list = listM275649a;
                    arrayList = new ArrayList(C41064g.m123540y(list, 10));
                    Iterator<T> it = list.iterator();
                    while (it.hasNext()) {
                        arrayList.add(((ShoppingSelectedFilter.Emitter) it.next()).getSortAndFilterSignalEmitter());
                    }
                } else {
                    arrayList = null;
                }
                ArrayList arrayList2 = arrayList;
                if (C20554p.m60021g(shoppingSelectedFilter2) != null) {
                    interfaceC3048a.mo12271u(601403756);
                    C35449s.m105866s(snapshotStateList, shoppingSelectedFilter2, arrayList2, interfaceC77835d, interfaceC74590v, function1, accessibilityManager, null, interfaceC3048a, 0, 128);
                    interfaceC3048a.mo12262r();
                } else if (C20554p.m60015a(shoppingSelectedFilter2) != null) {
                    interfaceC3048a.mo12271u(601935747);
                    C35449s.m105832E(shoppingSelectedFilter2, function1, interfaceC74590v, interfaceC3048a, 0);
                    interfaceC3048a.mo12262r();
                } else {
                    interfaceC3048a.mo12271u(602193605);
                    interfaceC3048a.mo12262r();
                }
                i15 = i16;
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC2022k0 interfaceC2022k0, InterfaceC3048a interfaceC3048a, Integer num) throws Resources.NotFoundException {
            m105874a(interfaceC2022k0, interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: ShoppingSelectedFiltersField.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.sortandfilter.shoppingSelectedFiltersField.ShoppingSelectedFiltersFieldKt$ShoppingSelectedFiltersField$1$1", m123675f = "ShoppingSelectedFiltersField.kt", m123676l = {}, m123677m = "invokeSuspend")
    /* renamed from: ir2.s$b */
    public static final class b extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f135450d;

        /* renamed from: e */
        public /* synthetic */ Object f135451e;

        /* renamed from: f */
        public final /* synthetic */ ShoppingSelectedFiltersField f135452f;

        /* renamed from: g */
        public final /* synthetic */ InterfaceC77835d f135453g;

        /* renamed from: h */
        public final /* synthetic */ Comparator<ShoppingSelectedFiltersField.ShoppingSelectedFilter> f135454h;

        /* renamed from: i */
        public final /* synthetic */ SnapshotStateList<ShoppingSelectedFiltersField.ShoppingSelectedFilter> f135455i;

        /* renamed from: j */
        public final /* synthetic */ Function1<InterfaceC5119b, Unit> f135456j;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public b(ShoppingSelectedFiltersField shoppingSelectedFiltersField, InterfaceC77835d interfaceC77835d, Comparator<ShoppingSelectedFiltersField.ShoppingSelectedFilter> comparator, SnapshotStateList<ShoppingSelectedFiltersField.ShoppingSelectedFilter> snapshotStateList, Function1<? super InterfaceC5119b, Unit> function1, Continuation<? super b> continuation) {
            super(2, continuation);
            this.f135452f = shoppingSelectedFiltersField;
            this.f135453g = interfaceC77835d;
            this.f135454h = comparator;
            this.f135455i = snapshotStateList;
            this.f135456j = function1;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            b bVar = new b(this.f135452f, this.f135453g, this.f135454h, this.f135455i, this.f135456j, continuation);
            bVar.f135451e = obj;
            return bVar;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            C23268a.m68194g();
            if (this.f135450d != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m122984b(obj);
            C35449s.m105843P(this.f135452f, this.f135453g, (InterfaceC84103o0) this.f135451e, this.f135454h, this.f135455i, this.f135456j);
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((b) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* renamed from: A */
    public static final Unit m105828A(ShoppingSelectedFiltersField shoppingSelectedFiltersField, SnapshotStateList snapshotStateList, InterfaceC77835d interfaceC77835d, InterfaceC74590v interfaceC74590v, Function1 function1, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m105872y(shoppingSelectedFiltersField, snapshotStateList, interfaceC77835d, interfaceC74590v, function1, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: B */
    public static final void m105829B(@NotNull final ShoppingSelectedFiltersField data, @NotNull final Function1<? super InterfaceC5119b, Unit> onFilterSelectionChange, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        Comparator comparator;
        SnapshotStateList snapshotStateList;
        InterfaceC3048a interfaceC3048a2;
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(onFilterSelectionChange, "onFilterSelectionChange");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-163350902);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(data) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(onFilterSelectionChange) ? 32 : 16;
        }
        int i16 = i15;
        if ((i16 & 19) == 18 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            interfaceC3048a2 = interfaceC3048aMo12172C;
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-163350902, i16, -1, "com.eg.shareduicomponents.sortandfilter.shoppingSelectedFiltersField.ShoppingSelectedFiltersField (ShoppingSelectedFiltersField.kt:76)");
            }
            Object objM276332e = data.m276332e();
            if (objM276332e == null) {
                objM276332e = C41063f.m123527n();
            }
            interfaceC3048aMo12172C.mo12271u(858192411);
            boolean zMo12268t = interfaceC3048aMo12172C.mo12268t(objM276332e);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            if (zMo12268t || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = C53493s2.m167634u((Collection) objM276332e);
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            SnapshotStateList snapshotStateList2 = (SnapshotStateList) objMo12199O;
            interfaceC3048aMo12172C.mo12262r();
            Object objMo12231e = interfaceC3048aMo12172C.mo12231e(C66903q.m209722U());
            if (objMo12231e == null) {
                throw new IllegalArgumentException("Required value was null.");
            }
            InterfaceC74590v tracking = ((InterfaceC74591w) objMo12231e).getTracking();
            Object objMo12231e2 = interfaceC3048aMo12172C.mo12231e(C66903q.m209713L());
            if (objMo12231e2 == null) {
                throw new IllegalArgumentException("Required value was null.");
            }
            InterfaceC77835d interfaceC77835d = (InterfaceC77835d) objMo12231e2;
            final List<String> listM276331d = data.m276331d();
            interfaceC3048aMo12172C.mo12271u(858201923);
            if (listM276331d == null) {
                comparator = null;
            } else {
                interfaceC3048aMo12172C.mo12271u(-346942750);
                boolean zMo12203Q = interfaceC3048aMo12172C.mo12203Q(listM276331d);
                Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
                if (zMo12203Q || objMo12199O2 == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O2 = new Comparator() { // from class: ir2.k
                        @Override // java.util.Comparator
                        public final int compare(Object obj, Object obj2) {
                            return C35449s.m105830C(listM276331d, (ShoppingSelectedFiltersField.ShoppingSelectedFilter) obj, (ShoppingSelectedFiltersField.ShoppingSelectedFilter) obj2);
                        }
                    };
                    interfaceC3048aMo12172C.mo12187I(objMo12199O2);
                }
                comparator = (Comparator) objMo12199O2;
                interfaceC3048aMo12172C.mo12262r();
            }
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048aMo12172C.mo12271u(858214100);
            boolean zMo12203Q2 = ((i16 & 112) == 32) | interfaceC3048aMo12172C.mo12203Q(data) | interfaceC3048aMo12172C.mo12203Q(interfaceC77835d) | interfaceC3048aMo12172C.mo12268t(comparator) | interfaceC3048aMo12172C.mo12268t(snapshotStateList2);
            Object objMo12199O3 = interfaceC3048aMo12172C.mo12199O();
            if (zMo12203Q2 || objMo12199O3 == InterfaceC3048a.INSTANCE.m12453a()) {
                snapshotStateList = snapshotStateList2;
                Object bVar = new b(data, interfaceC77835d, comparator, snapshotStateList, onFilterSelectionChange, null);
                interfaceC3048aMo12172C.mo12187I(bVar);
                objMo12199O3 = bVar;
            } else {
                snapshotStateList = snapshotStateList2;
            }
            interfaceC3048aMo12172C.mo12262r();
            int i17 = i16 & 14;
            C90423g0.m167426f(data, snapshotStateList, (Function2) objMo12199O3, interfaceC3048aMo12172C, i17);
            interfaceC3048a2 = interfaceC3048aMo12172C;
            m105872y(data, snapshotStateList, interfaceC77835d, tracking, onFilterSelectionChange, interfaceC3048a2, i17 | ((i16 << 9) & 57344));
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048a2.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: ir2.l
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C35449s.m105831D(data, onFilterSelectionChange, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: C */
    public static final int m105830C(List list, ShoppingSelectedFiltersField.ShoppingSelectedFilter shoppingSelectedFilter, ShoppingSelectedFiltersField.ShoppingSelectedFilter shoppingSelectedFilter2) {
        Intrinsics.m123812g(shoppingSelectedFilter);
        int iM105841N = m105841N(list, C20554p.m60020f(shoppingSelectedFilter));
        Intrinsics.m123812g(shoppingSelectedFilter2);
        return Intrinsics.m123814i(iM105841N, m105841N(list, C20554p.m60020f(shoppingSelectedFilter2)));
    }

    /* renamed from: D */
    public static final Unit m105831D(ShoppingSelectedFiltersField shoppingSelectedFiltersField, Function1 function1, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m105829B(shoppingSelectedFiltersField, function1, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: E */
    public static final void m105832E(final ShoppingSelectedFilter shoppingSelectedFilter, final Function1<? super InterfaceC5119b, Unit> function1, final InterfaceC74590v interfaceC74590v, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        EgdsPillCommonFields egdsPillCommonFields;
        final String id4;
        final String value;
        EgdsPillCommonFields egdsPillCommonFields2;
        EgdsPillCommonFields.Icon icon;
        Icon icon2;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(1032079994);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(shoppingSelectedFilter) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(function1) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(interfaceC74590v) ? 256 : 128;
        }
        if ((i15 & 147) == 146 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(1032079994, i15, -1, "com.eg.shareduicomponents.sortandfilter.shoppingSelectedFiltersField.StandardPill (ShoppingSelectedFiltersField.kt:241)");
            }
            String strM60017c = C20554p.m60017c(shoppingSelectedFilter);
            if (strM60017c == null) {
                if (C3049b.m12463J()) {
                    C3049b.m12471R();
                }
                InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
                if (interfaceC53450i2Mo12181F != null) {
                    interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: ir2.p
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return C35449s.m105833F(shoppingSelectedFilter, function1, interfaceC74590v, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                        }
                    });
                    return;
                }
                return;
            }
            EgdsBasicPill egdsBasicPillM60015a = C20554p.m60015a(shoppingSelectedFilter);
            if (egdsBasicPillM60015a == null || (egdsPillCommonFields = egdsBasicPillM60015a.getEgdsPillCommonFields()) == null || (id4 = egdsPillCommonFields.getId()) == null) {
                if (C3049b.m12463J()) {
                    C3049b.m12471R();
                }
                InterfaceC53450i2 interfaceC53450i2Mo12181F2 = interfaceC3048aMo12172C.mo12181F();
                if (interfaceC53450i2Mo12181F2 != null) {
                    interfaceC53450i2Mo12181F2.mo12535a(new Function2() { // from class: ir2.q
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return C35449s.m105834G(shoppingSelectedFilter, function1, interfaceC74590v, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                        }
                    });
                    return;
                }
                return;
            }
            EgdsBasicPill egdsBasicPillM60015a2 = C20554p.m60015a(shoppingSelectedFilter);
            if (egdsBasicPillM60015a2 == null || (value = egdsBasicPillM60015a2.getValue()) == null) {
                if (C3049b.m12463J()) {
                    C3049b.m12471R();
                }
                InterfaceC53450i2 interfaceC53450i2Mo12181F3 = interfaceC3048aMo12172C.mo12181F();
                if (interfaceC53450i2Mo12181F3 != null) {
                    interfaceC53450i2Mo12181F3.mo12535a(new Function2() { // from class: ir2.r
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return C35449s.m105835H(shoppingSelectedFilter, function1, interfaceC74590v, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                        }
                    });
                    return;
                }
                return;
            }
            EgdsBasicPill egdsBasicPillM60015a3 = C20554p.m60015a(shoppingSelectedFilter);
            String token = (egdsBasicPillM60015a3 == null || (egdsPillCommonFields2 = egdsBasicPillM60015a3.getEgdsPillCommonFields()) == null || (icon = egdsPillCommonFields2.getIcon()) == null || (icon2 = icon.getIcon()) == null) ? null : icon2.getToken();
            interfaceC3048aMo12172C.mo12271u(-799730541);
            Integer numM195972m = token != null ? C62963h.m195972m(token, null, interfaceC3048aMo12172C, 0, 1) : null;
            interfaceC3048aMo12172C.mo12262r();
            Modifier modifierM15206a = C3519q2.m15206a(Modifier.INSTANCE, strM60017c);
            EGDSPillAttributes eGDSPillAttributes = new EGDSPillAttributes(strM60017c, numM195972m, AbstractC87105b.b.f360155b, true);
            interfaceC3048aMo12172C.mo12271u(-799720711);
            boolean zMo12203Q = interfaceC3048aMo12172C.mo12203Q(interfaceC74590v) | interfaceC3048aMo12172C.mo12203Q(shoppingSelectedFilter) | ((i15 & 112) == 32) | interfaceC3048aMo12172C.mo12268t(id4) | interfaceC3048aMo12172C.mo12268t(value);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                Function0 function0 = new Function0() { // from class: ir2.b
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return C35449s.m105836I(interfaceC74590v, shoppingSelectedFilter, function1, id4, value);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(function0);
                objMo12199O = function0;
            }
            interfaceC3048aMo12172C.mo12262r();
            C18439k0.m46045d(eGDSPillAttributes, modifierM15206a, (Function0) objMo12199O, null, false, strM60017c, null, interfaceC3048aMo12172C, 0, 88);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F4 = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F4 != null) {
            interfaceC53450i2Mo12181F4.mo12535a(new Function2() { // from class: ir2.c
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C35449s.m105837J(shoppingSelectedFilter, function1, interfaceC74590v, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: F */
    public static final Unit m105833F(ShoppingSelectedFilter shoppingSelectedFilter, Function1 function1, InterfaceC74590v interfaceC74590v, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m105832E(shoppingSelectedFilter, function1, interfaceC74590v, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: G */
    public static final Unit m105834G(ShoppingSelectedFilter shoppingSelectedFilter, Function1 function1, InterfaceC74590v interfaceC74590v, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m105832E(shoppingSelectedFilter, function1, interfaceC74590v, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: H */
    public static final Unit m105835H(ShoppingSelectedFilter shoppingSelectedFilter, Function1 function1, InterfaceC74590v interfaceC74590v, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m105832E(shoppingSelectedFilter, function1, interfaceC74590v, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: I */
    public static final Unit m105836I(InterfaceC74590v interfaceC74590v, ShoppingSelectedFilter shoppingSelectedFilter, Function1 function1, String str, String str2) {
        C68042r.m213549l(interfaceC74590v, C20554p.m60016b(shoppingSelectedFilter));
        function1.invoke(InterfaceC5119b.INSTANCE.m24122a(new SuggestedFilterSelection(str, str2)));
        return Unit.f159932a;
    }

    /* renamed from: J */
    public static final Unit m105837J(ShoppingSelectedFilter shoppingSelectedFilter, Function1 function1, InterfaceC74590v interfaceC74590v, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m105832E(shoppingSelectedFilter, function1, interfaceC74590v, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: N */
    public static final int m105841N(List<String> list, String str) {
        int iIndexOf = list.indexOf(str);
        if (iIndexOf == -1) {
            return Integer.MAX_VALUE;
        }
        return iIndexOf;
    }

    /* renamed from: O */
    public static final void m105842O(Function1<? super InterfaceC5119b, Unit> function1, ShoppingSelectedFiltersField shoppingSelectedFiltersField, List<ShoppingSelectedFiltersField.ShoppingSelectedFilter> list) {
        List<ShoppingSelectedFiltersField.ShoppingSelectedFilter> listM276332e = shoppingSelectedFiltersField.m276332e();
        if (listM276332e == null || listM276332e.containsAll(list)) {
            return;
        }
        function1.invoke(InterfaceC5119b.INSTANCE.m24122a(new SelectedFiltersSelection(ShoppingSelectedFiltersField.m276328b(shoppingSelectedFiltersField, null, null, null, list, null, 23, null))));
    }

    /* renamed from: P */
    public static final void m105843P(final ShoppingSelectedFiltersField shoppingSelectedFiltersField, InterfaceC77835d interfaceC77835d, InterfaceC84103o0 interfaceC84103o0, final Comparator<ShoppingSelectedFiltersField.ShoppingSelectedFilter> comparator, final List<ShoppingSelectedFiltersField.ShoppingSelectedFilter> list, final Function1<? super InterfaceC5119b, Unit> function1) {
        List<ShoppingSelectedFiltersField.Receiver> listM276330c = shoppingSelectedFiltersField.m276330c();
        if (listM276330c != null) {
            List<ShoppingSelectedFiltersField.Receiver> list2 = listM276330c;
            final ArrayList arrayList = new ArrayList(C41064g.m123540y(list2, 10));
            Iterator<T> it = list2.iterator();
            while (it.hasNext()) {
                arrayList.add(((ShoppingSelectedFiltersField.Receiver) it.next()).getSortAndFilterSignalReceiver().getSignalId());
            }
            C37920b.m113646f(interfaceC77835d, interfaceC84103o0, new Function1() { // from class: ir2.m
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return C35449s.m105844Q(arrayList, list, comparator, function1, shoppingSelectedFiltersField, (C41583c) obj);
                }
            });
        }
    }

    /* renamed from: Q */
    public static final Unit m105844Q(List list, List list2, Comparator comparator, Function1 function1, ShoppingSelectedFiltersField shoppingSelectedFiltersField, C41583c signal) {
        Object next;
        Intrinsics.checkNotNullParameter(signal, "signal");
        if (list.contains(signal.getTopic())) {
            final InterfaceC41584d payload = signal.getPayload();
            if (payload instanceof SelectedFilterPillPayload) {
                SelectedFilterPillPayload selectedFilterPillPayload = (SelectedFilterPillPayload) payload;
                EgdsBasicRemovablePill filter = selectedFilterPillPayload.getFilter();
                String deselectionSignalId = selectedFilterPillPayload.getDeselectionSignalId();
                if (deselectionSignalId == null) {
                    deselectionSignalId = "";
                }
                final ShoppingSelectedFiltersField.ShoppingSelectedFilter shoppingSelectedFilterM60024j = C20554p.m60024j(filter, deselectionSignalId);
                Iterator it = list2.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        next = null;
                        break;
                    }
                    next = it.next();
                    if (Intrinsics.m123810e(C20554p.m60020f((ShoppingSelectedFiltersField.ShoppingSelectedFilter) next), selectedFilterPillPayload.getFilter().getEgdsPillCommonFields().getId())) {
                        break;
                    }
                }
                final ShoppingSelectedFiltersField.ShoppingSelectedFilter shoppingSelectedFilter = (ShoppingSelectedFiltersField.ShoppingSelectedFilter) next;
                if (shoppingSelectedFilter != null) {
                    list2.replaceAll(new UnaryOperator() { // from class: ir2.d
                        @Override // java.util.function.Function
                        public final Object apply(Object obj) {
                            return C35449s.m105847T(shoppingSelectedFilter, shoppingSelectedFilterM60024j, (ShoppingSelectedFiltersField.ShoppingSelectedFilter) obj);
                        }
                    });
                } else {
                    list2.add(shoppingSelectedFilterM60024j);
                }
                if (comparator != null) {
                    C41067j.m123543D(list2, comparator);
                }
                m105842O(function1, shoppingSelectedFiltersField, list2);
            } else if (payload instanceof BasicFilterPayload) {
                if (((BasicFilterPayload) payload).getType() != vk3.f204795h) {
                    return Unit.f159932a;
                }
                final Function1 function12 = new Function1() { // from class: ir2.e
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return Boolean.valueOf(C35449s.m105845R(payload, (ShoppingSelectedFiltersField.ShoppingSelectedFilter) obj));
                    }
                };
                list2.removeIf(new Predicate() { // from class: ir2.f
                    @Override // java.util.function.Predicate
                    public final boolean test(Object obj) {
                        return C35449s.m105846S(function12, obj);
                    }
                });
                m105842O(function1, shoppingSelectedFiltersField, list2);
            }
        }
        return Unit.f159932a;
    }

    /* renamed from: R */
    public static final boolean m105845R(InterfaceC41584d interfaceC41584d, ShoppingSelectedFiltersField.ShoppingSelectedFilter it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Intrinsics.m123810e(C20554p.m60020f(it), ((BasicFilterPayload) interfaceC41584d).getFilterId());
    }

    /* renamed from: S */
    public static final boolean m105846S(Function1 function1, Object obj) {
        return ((Boolean) function1.invoke(obj)).booleanValue();
    }

    /* renamed from: T */
    public static final ShoppingSelectedFiltersField.ShoppingSelectedFilter m105847T(ShoppingSelectedFiltersField.ShoppingSelectedFilter shoppingSelectedFilter, ShoppingSelectedFiltersField.ShoppingSelectedFilter shoppingSelectedFilter2, ShoppingSelectedFiltersField.ShoppingSelectedFilter it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Intrinsics.m123810e(it, shoppingSelectedFilter) ? shoppingSelectedFilter2 : it;
    }

    /* JADX WARN: Removed duplicated region for block: B:100:0x011b  */
    /* JADX WARN: Removed duplicated region for block: B:102:0x011f  */
    /* JADX WARN: Removed duplicated region for block: B:105:0x0135  */
    /* JADX WARN: Removed duplicated region for block: B:108:0x0141  */
    /* JADX WARN: Removed duplicated region for block: B:115:0x015a  */
    /* JADX WARN: Removed duplicated region for block: B:149:0x0228  */
    /* JADX WARN: Removed duplicated region for block: B:152:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:66:0x00b4  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x00b6  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x00ce  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x00e4  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x00fd  */
    /* renamed from: s */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m105866s(final p760y0.SnapshotStateList<p813zj.ShoppingSelectedFiltersField.ShoppingSelectedFilter> r26, final p813zj.ShoppingSelectedFilter r27, final java.util.List<p813zj.SortAndFilterSignalEmitter> r28, final vj0.InterfaceC77835d r29, final tz2.InterfaceC74590v r30, final kotlin.jvm.functions.Function1<? super ar2.InterfaceC5119b, kotlin.Unit> r31, final android.view.accessibility.AccessibilityManager r32, java.lang.String r33, androidx.compose.runtime.InterfaceC3048a r34, final int r35, final int r36) throws android.content.res.Resources.NotFoundException {
        /*
            Method dump skipped, instructions count: 580
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: ir2.C35449s.m105866s(y0.v, zj.m7, java.util.List, vj0.d, tz2.v, kotlin.jvm.functions.Function1, android.view.accessibility.AccessibilityManager, java.lang.String, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: t */
    public static final Unit m105867t(SnapshotStateList snapshotStateList, ShoppingSelectedFilter shoppingSelectedFilter, List list, InterfaceC77835d interfaceC77835d, InterfaceC74590v interfaceC74590v, Function1 function1, AccessibilityManager accessibilityManager, String str, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) throws Resources.NotFoundException {
        m105866s(snapshotStateList, shoppingSelectedFilter, list, interfaceC77835d, interfaceC74590v, function1, accessibilityManager, str, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: u */
    public static final Unit m105868u(String str, SnapshotStateList snapshotStateList, InterfaceC77835d interfaceC77835d, List list, InterfaceC74590v interfaceC74590v, final ShoppingSelectedFilter shoppingSelectedFilter, Function1 function1, AccessibilityManager accessibilityManager, String str2, InterfaceC3127m interfaceC3127m) {
        if (str != null) {
            function1.invoke(InterfaceC5119b.INSTANCE.m24122a(new ResetFilterByIdSelection(str)));
        }
        final Function1 function12 = new Function1() { // from class: ir2.a
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Boolean.valueOf(C35449s.m105869v(shoppingSelectedFilter, (ShoppingSelectedFiltersField.ShoppingSelectedFilter) obj));
            }
        };
        snapshotStateList.removeIf(new Predicate() { // from class: ir2.j
            @Override // java.util.function.Predicate
            public final boolean test(Object obj) {
                return C35449s.m105870w(function12, obj);
            }
        });
        if (accessibilityManager != null && accessibilityManager.isEnabled()) {
            AccessibilityEvent accessibilityEventObtain = AccessibilityEvent.obtain();
            accessibilityEventObtain.setEventType(Http2.INITIAL_MAX_FRAME_SIZE);
            accessibilityEventObtain.getText().add(str2);
            accessibilityManager.sendAccessibilityEvent(accessibilityEventObtain);
        }
        interfaceC3127m.mo12894i(C3111e.INSTANCE.m12957a());
        if (list == null) {
            list = C41063f.m123527n();
        }
        C37919a.m113638d(interfaceC77835d, list, xk3.f206184k, 0, null, null, 28, null);
        C68042r.m213549l(interfaceC74590v, C20554p.m60022h(shoppingSelectedFilter));
        return Unit.f159932a;
    }

    /* renamed from: v */
    public static final boolean m105869v(ShoppingSelectedFilter shoppingSelectedFilter, ShoppingSelectedFiltersField.ShoppingSelectedFilter it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Intrinsics.m123810e(it.getShoppingSelectedFilter(), shoppingSelectedFilter);
    }

    /* renamed from: w */
    public static final boolean m105870w(Function1 function1, Object obj) {
        return ((Boolean) function1.invoke(obj)).booleanValue();
    }

    /* renamed from: x */
    public static final Unit m105871x(SnapshotStateList snapshotStateList, ShoppingSelectedFilter shoppingSelectedFilter, List list, InterfaceC77835d interfaceC77835d, InterfaceC74590v interfaceC74590v, Function1 function1, AccessibilityManager accessibilityManager, String str, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) throws Resources.NotFoundException {
        m105866s(snapshotStateList, shoppingSelectedFilter, list, interfaceC77835d, interfaceC74590v, function1, accessibilityManager, str, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: y */
    public static final void m105872y(final ShoppingSelectedFiltersField shoppingSelectedFiltersField, final SnapshotStateList<ShoppingSelectedFiltersField.ShoppingSelectedFilter> snapshotStateList, final InterfaceC77835d interfaceC77835d, final InterfaceC74590v interfaceC74590v, final Function1<? super InterfaceC5119b, Unit> function1, InterfaceC3048a interfaceC3048a, final int i14) {
        final ShoppingSelectedFiltersField shoppingSelectedFiltersField2;
        int i15;
        final InterfaceC74590v interfaceC74590v2;
        final Function1<? super InterfaceC5119b, Unit> function12;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-300875794);
        if ((i14 & 6) == 0) {
            shoppingSelectedFiltersField2 = shoppingSelectedFiltersField;
            i15 = (interfaceC3048aMo12172C.mo12203Q(shoppingSelectedFiltersField2) ? 4 : 2) | i14;
        } else {
            shoppingSelectedFiltersField2 = shoppingSelectedFiltersField;
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(snapshotStateList) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(interfaceC77835d) ? 256 : 128;
        }
        if ((i14 & 3072) == 0) {
            interfaceC74590v2 = interfaceC74590v;
            i15 |= interfaceC3048aMo12172C.mo12203Q(interfaceC74590v2) ? 2048 : 1024;
        } else {
            interfaceC74590v2 = interfaceC74590v;
        }
        if ((i14 & 24576) == 0) {
            function12 = function1;
            i15 |= interfaceC3048aMo12172C.mo12203Q(function12) ? Http2.INITIAL_MAX_FRAME_SIZE : Segment.SIZE;
        } else {
            function12 = function1;
        }
        if ((i15 & 9363) == 9362 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-300875794, i15, -1, "com.eg.shareduicomponents.sortandfilter.shoppingSelectedFiltersField.SelectedFiltersFieldContent (ShoppingSelectedFiltersField.kt:188)");
            }
            if (snapshotStateList.isEmpty()) {
                if (C3049b.m12463J()) {
                    C3049b.m12471R();
                }
                InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
                if (interfaceC53450i2Mo12181F != null) {
                    interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: ir2.n
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return C35449s.m105873z(shoppingSelectedFiltersField2, snapshotStateList, interfaceC77835d, interfaceC74590v2, function12, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                        }
                    });
                    return;
                }
                return;
            }
            Object systemService = ((Context) interfaceC3048aMo12172C.mo12231e(AndroidCompositionLocals_androidKt.m14820g())).getSystemService(Constants.HOTEL_FILTER_ACCESSIBILITY);
            AccessibilityManager accessibilityManager = systemService instanceof AccessibilityManager ? (AccessibilityManager) systemService : null;
            C88399x1.m278106e(shoppingSelectedFiltersField.getShoppingSortAndFilterCommonFields(), null, interfaceC3048aMo12172C, 0, 2);
            Modifier.Companion companion = Modifier.INSTANCE;
            Modifier modifierM15206a = C3519q2.m15206a(companion, "Selected Filters Rows Test Tag");
            C2008g c2008g = C2008g.f10113a;
            C18518c c18518c = C18518c.f60317a;
            int i16 = C18518c.f60318b;
            C1997d0.m7318a(modifierM15206a, c2008g.m7434o(c18518c.m48112A5(interfaceC3048aMo12172C, i16)), c2008g.m7434o(c18518c.m48112A5(interfaceC3048aMo12172C, i16)), 0, 0, null, C76975c.m241308e(-381708397, true, new a(snapshotStateList, interfaceC77835d, interfaceC74590v, function1, accessibilityManager), interfaceC3048aMo12172C, 54), interfaceC3048aMo12172C, 1572870, 56);
            C2049t1.m7612a(C2043r1.m7574i(companion, c18518c.m48144E5(interfaceC3048aMo12172C, i16)), interfaceC3048aMo12172C, 0);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F2 = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F2 != null) {
            interfaceC53450i2Mo12181F2.mo12535a(new Function2() { // from class: ir2.o
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C35449s.m105828A(shoppingSelectedFiltersField, snapshotStateList, interfaceC77835d, interfaceC74590v, function1, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: z */
    public static final Unit m105873z(ShoppingSelectedFiltersField shoppingSelectedFiltersField, SnapshotStateList snapshotStateList, InterfaceC77835d interfaceC77835d, InterfaceC74590v interfaceC74590v, Function1 function1, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m105872y(shoppingSelectedFiltersField, snapshotStateList, interfaceC77835d, interfaceC74590v, function1, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }
}
