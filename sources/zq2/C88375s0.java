package zq2;

import ad3.EGDSRadioButtonAttributes;
import androidx.compose.foundation.layout.C2043r1;
import androidx.compose.foundation.layout.C2049t1;
import androidx.compose.p019ui.Modifier;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import ar2.InterfaceC5119b;
import ar2.OptionSelection;
import com.expedia.bookingservicing.changeBooking.flight.utils.UrlParamsAndKeys;
import com.expedia.flights.fdo.presentation.FlightDetailSideSheetViewModelImpl;
import com.expediagroup.egds.components.core.composables.C18443m0;
import com.expediagroup.egds.tokens.C18518c;
import cr2.C20539a;
import cr2.C20550l;
import du3.C23268a;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import jr2.C37919a;
import jr2.C37920b;
import ke.ClientSideAnalytics;
import kotlin.C53498u;
import kotlin.C53512x1;
import kotlin.C53513x2;
import kotlin.C90423g0;
import kotlin.InterfaceC53449i1;
import kotlin.InterfaceC53450i2;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.C41064g;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.C41123b;
import kotlin.text.StringsKt;
import kr2.BasicFilterPayload;
import kr2.C41583c;
import kr2.InterfaceC41584d;
import md0.vk3;
import md0.vr0;
import md0.xk3;
import or2.C58282h;
import org.jetbrains.annotations.NotNull;
import p813zj.ShoppingMutexField;
import p813zj.ShoppingSelectableFilterOption;
import p813zj.ShoppingSortAndFilterOptionFields;
import p813zj.ShoppingTextInputField;
import rz2.C66903q;
import tz2.InterfaceC74590v;
import tz2.InterfaceC74591w;
import vj0.InterfaceC77835d;
import xv3.C84086k;
import xv3.InterfaceC84046b2;
import xv3.InterfaceC84103o0;
import zq2.C88375s0;

/* compiled from: ShoppingMutexField.kt */
@Metadata(m122959d1 = {"\u0000\u0080\u0001\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010%\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\u001ad\u0010\u0011\u001a\u00020\u00062\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0016\u0010\b\u001a\u0012\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u0004j\u0002`\u00072+\u0010\u0010\u001a'\u0012\u0004\u0012\u00020\n\u0012\u0013\u0012\u00110\u000b¢\u0006\f\b\f\u0012\b\b\r\u0012\u0004\b\b(\u000e\u0012\u0004\u0012\u00020\u00060\tj\u0002`\u000fH\u0001¢\u0006\u0004\b\u0011\u0010\u0012\u001aO\u0010!\u001a\u00020\u00062\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0016\u001a\u00020\u00152\u0012\u0010\u001a\u001a\u000e\u0012\u0004\u0012\u00020\u0018\u0012\u0004\u0012\u00020\u00190\u00172\f\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u001c0\u001b2\f\u0010 \u001a\b\u0012\u0004\u0012\u00020\u001f0\u001eH\u0002¢\u0006\u0004\b!\u0010\"\u001aM\u0010'\u001a\u00020\u00062\f\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u001c0\u001b2\u0006\u0010#\u001a\u00020\u001f2\u0006\u0010$\u001a\u00020\u001f2\u0006\u0010&\u001a\u00020%2\u0016\u0010\b\u001a\u0012\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u0004j\u0002`\u0007H\u0002¢\u0006\u0004\b'\u0010(\u001a\u001f\u0010-\u001a\u00020,2\u0006\u0010)\u001a\u00020\u001c2\u0006\u0010+\u001a\u00020*H\u0002¢\u0006\u0004\b-\u0010.\u001a5\u0010/\u001a\u00020\u00062\f\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u001c0\u001b2\u0006\u0010#\u001a\u00020\u001f2\u0006\u0010$\u001a\u00020\u001f2\u0006\u0010\u0016\u001a\u00020\u0015H\u0002¢\u0006\u0004\b/\u00100*$\b\u0000\u0010\b\"\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u00042\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u0004¨\u00061"}, m122960d2 = {"Lzj/o5;", "mutexField", "Lor2/h;", "viewModel", "Lkotlin/Function1;", "Lar2/b;", "", "Lcom/eg/shareduicomponents/sortandfilter/onMutexFieldChanged;", "onMutexFieldChanged", "Lkotlin/Function2;", "Lzj/wb;", "Lzq2/h;", "Lkotlin/ParameterName;", "name", "inputType", "Lcom/eg/shareduicomponents/sortandfilter/OnTextInputFieldClicked;", "onTextInputFieldClicked", "d", "(Lzj/o5;Lor2/h;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/a;I)V", "Lxv3/o0;", "scope", "Lvj0/d;", "signalProvider", "", "", "Lxv3/b2;", "signalJobs", "", "Lzj/o5$a;", UrlParamsAndKeys.optionsParam, "Ln0/i1;", "", FlightDetailSideSheetViewModelImpl.FLIGHT_DETAIL_SELECTED_INDEX, "k", "(Lxv3/o0;Lvj0/d;Ljava/util/Map;Ljava/util/List;Ln0/i1;)V", "selectedValue", "prevSelection", "Ltz2/v;", "tracking", "j", "(Ljava/util/List;IILtz2/v;Lkotlin/jvm/functions/Function1;)V", "option", "", "isSelected", "Lar2/e;", "h", "(Lzj/o5$a;Z)Lar2/e;", "i", "(Ljava/util/List;IILvj0/d;)V", "sort-and-filter_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: zq2.s0 */
/* loaded from: classes2.dex */
public final class C88375s0 {

    /* compiled from: ShoppingMutexField.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.sortandfilter.ShoppingMutexFieldKt$signalReceiver$1$1", m123675f = "ShoppingMutexField.kt", m123676l = {}, m123677m = "invokeSuspend")
    @SourceDebugExtension
    /* renamed from: zq2.s0$a */
    public static final class a extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f365746d;

        /* renamed from: e */
        public /* synthetic */ Object f365747e;

        /* renamed from: f */
        public final /* synthetic */ InterfaceC77835d f365748f;

        /* renamed from: g */
        public final /* synthetic */ List<String> f365749g;

        /* renamed from: h */
        public final /* synthetic */ InterfaceC53449i1<Integer> f365750h;

        /* renamed from: i */
        public final /* synthetic */ List<ShoppingMutexField.Option> f365751i;

        /* compiled from: ShoppingMutexField.kt */
        @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
        /* renamed from: zq2.s0$a$a, reason: collision with other inner class name */
        public /* synthetic */ class C90385a {

            /* renamed from: a */
            public static final /* synthetic */ int[] f365752a;

            static {
                int[] iArr = new int[vk3.values().length];
                try {
                    iArr[vk3.f204795h.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                f365752a = iArr;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(InterfaceC77835d interfaceC77835d, List<String> list, InterfaceC53449i1<Integer> interfaceC53449i1, List<ShoppingMutexField.Option> list2, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f365748f = interfaceC77835d;
            this.f365749g = list;
            this.f365750h = interfaceC53449i1;
            this.f365751i = list2;
        }

        /* renamed from: n */
        public static final Unit m278087n(List list, InterfaceC53449i1 interfaceC53449i1, List list2, C41583c c41583c) {
            if (list.contains(c41583c.getTopic())) {
                InterfaceC41584d payload = c41583c.getPayload();
                if (payload instanceof BasicFilterPayload) {
                    if (C90385a.f365752a[((BasicFilterPayload) payload).getType().ordinal()] == 1) {
                        Iterator it = list2.iterator();
                        int i14 = 0;
                        while (true) {
                            if (!it.hasNext()) {
                                i14 = -1;
                                break;
                            }
                            if (C20550l.m59985h((ShoppingMutexField.Option) it.next())) {
                                break;
                            }
                            i14++;
                        }
                        interfaceC53449i1.setValue(Integer.valueOf(C41123b.m123969g(i14, 0)));
                    }
                }
            }
            return Unit.f159932a;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            a aVar = new a(this.f365748f, this.f365749g, this.f365750h, this.f365751i, continuation);
            aVar.f365747e = obj;
            return aVar;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            C23268a.m68194g();
            if (this.f365746d != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m122984b(obj);
            InterfaceC84103o0 interfaceC84103o0 = (InterfaceC84103o0) this.f365747e;
            InterfaceC77835d interfaceC77835d = this.f365748f;
            final List<String> list = this.f365749g;
            final InterfaceC53449i1<Integer> interfaceC53449i1 = this.f365750h;
            final List<ShoppingMutexField.Option> list2 = this.f365751i;
            C37920b.m113646f(interfaceC77835d, interfaceC84103o0, new Function1() { // from class: zq2.r0
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj2) {
                    return C88375s0.a.m278087n(list, interfaceC53449i1, list2, (C41583c) obj2);
                }
            });
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((a) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* renamed from: d */
    public static final void m278078d(@NotNull final ShoppingMutexField mutexField, @NotNull final C58282h viewModel, @NotNull final Function1<? super InterfaceC5119b, Unit> onMutexFieldChanged, @NotNull final Function2<? super ShoppingTextInputField, ? super AbstractC88319h, Unit> onTextInputFieldClicked, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        boolean z14;
        Object obj;
        List<ShoppingMutexField.Option> list;
        Intrinsics.checkNotNullParameter(mutexField, "mutexField");
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        Intrinsics.checkNotNullParameter(onMutexFieldChanged, "onMutexFieldChanged");
        Intrinsics.checkNotNullParameter(onTextInputFieldClicked, "onTextInputFieldClicked");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-1798876156);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(mutexField) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(viewModel) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(onMutexFieldChanged) ? 256 : 128;
        }
        if ((i14 & 3072) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(onTextInputFieldClicked) ? 2048 : 1024;
        }
        int i16 = i15;
        if ((i16 & 1171) == 1170 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1798876156, i16, -1, "com.eg.shareduicomponents.sortandfilter.ShoppingMutexField (ShoppingMutexField.kt:44)");
            }
            final List<ShoppingMutexField.Option> listM275801d = mutexField.m275801d();
            if (listM275801d != null) {
                if (listM275801d.isEmpty()) {
                    if (C3049b.m12463J()) {
                        C3049b.m12471R();
                    }
                    InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
                    if (interfaceC53450i2Mo12181F != null) {
                        interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: zq2.o0
                            @Override // kotlin.jvm.functions.Function2
                            public final Object invoke(Object obj2, Object obj3) {
                                return C88375s0.m278079e(mutexField, viewModel, onMutexFieldChanged, onTextInputFieldClicked, i14, (InterfaceC3048a) obj2, ((Integer) obj3).intValue());
                            }
                        });
                        return;
                    }
                    return;
                }
                interfaceC3048aMo12172C.mo12271u(982074981);
                boolean z15 = false;
                C88399x1.m278106e(mutexField.getShoppingSortAndFilterCommonFields(), null, interfaceC3048aMo12172C, 0, 2);
                interfaceC3048aMo12172C.mo12262r();
                Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
                InterfaceC3048a.Companion companion = InterfaceC3048a.INSTANCE;
                if (objMo12199O == companion.m12453a()) {
                    C53498u c53498u = new C53498u(C90423g0.m167431k(EmptyCoroutineContext.f160155d, interfaceC3048aMo12172C));
                    interfaceC3048aMo12172C.mo12187I(c53498u);
                    objMo12199O = c53498u;
                }
                InterfaceC84103o0 coroutineScope = ((C53498u) objMo12199O).getCoroutineScope();
                Object objMo12231e = interfaceC3048aMo12172C.mo12231e(C66903q.m209713L());
                if (objMo12231e == null) {
                    throw new IllegalArgumentException("Required value was null.");
                }
                final InterfaceC77835d interfaceC77835d = (InterfaceC77835d) objMo12231e;
                interfaceC3048aMo12172C.mo12271u(259091527);
                Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
                if (objMo12199O2 == companion.m12453a()) {
                    objMo12199O2 = new LinkedHashMap();
                    interfaceC3048aMo12172C.mo12187I(objMo12199O2);
                }
                Map map = (Map) objMo12199O2;
                interfaceC3048aMo12172C.mo12262r();
                Object objMo12231e2 = interfaceC3048aMo12172C.mo12231e(C66903q.m209722U());
                if (objMo12231e2 == null) {
                    throw new IllegalArgumentException("Required value was null.");
                }
                final InterfaceC74590v tracking = ((InterfaceC74591w) objMo12231e2).getTracking();
                Iterator<ShoppingMutexField.Option> it = listM275801d.iterator();
                int i17 = 0;
                while (true) {
                    if (!it.hasNext()) {
                        i17 = -1;
                        break;
                    } else if (it.next().getShoppingMutexFieldOption().getMutexValue().getShoppingSelectableFilterOption().getSelected()) {
                        break;
                    } else {
                        i17++;
                    }
                }
                if (i17 == -1) {
                    i17 = 0;
                }
                InterfaceC53449i1 interfaceC53449i1M167685f = C53513x2.m167685f(Integer.valueOf(i17), null, 2, null);
                final int iIntValue = ((Number) interfaceC53449i1M167685f.getValue()).intValue();
                interfaceC3048aMo12172C.mo12271u(259106733);
                boolean zMo12268t = interfaceC3048aMo12172C.mo12268t(listM275801d);
                Object objMo12199O3 = interfaceC3048aMo12172C.mo12199O();
                if (zMo12268t || objMo12199O3 == InterfaceC3048a.INSTANCE.m12453a()) {
                    List<ShoppingMutexField.Option> list2 = listM275801d;
                    ArrayList arrayList = new ArrayList(C41064g.m123540y(list2, 10));
                    Iterator<T> it4 = list2.iterator();
                    while (it4.hasNext()) {
                        ShoppingSelectableFilterOption shoppingSelectableFilterOption = ((ShoppingMutexField.Option) it4.next()).getShoppingMutexFieldOption().getMutexValue().getShoppingSelectableFilterOption();
                        ShoppingSortAndFilterOptionFields shoppingSortAndFilterOptionFields = shoppingSelectableFilterOption.getShoppingSortAndFilterOptionFields();
                        String primary = shoppingSortAndFilterOptionFields.getPrimary();
                        String secondary = shoppingSortAndFilterOptionFields.getSecondary();
                        String str = (secondary == null || StringsKt.m130339n0(secondary)) ? null : secondary;
                        String description = shoppingSelectableFilterOption.getDescription();
                        String description2 = shoppingSelectableFilterOption.getDescription();
                        arrayList.add(new EGDSRadioButtonAttributes(primary, str, !((description2 == null || StringsKt.m130339n0(description2)) ? true : z15) ? description : null, !shoppingSelectableFilterOption.getDisabled()));
                        z15 = false;
                    }
                    z14 = true;
                    interfaceC3048aMo12172C.mo12187I(arrayList);
                    obj = arrayList;
                } else {
                    z14 = true;
                    obj = objMo12199O3;
                }
                List list3 = (List) obj;
                interfaceC3048aMo12172C.mo12262r();
                m278085k(coroutineScope, interfaceC77835d, map, listM275801d, interfaceC53449i1M167685f);
                interfaceC3048aMo12172C.mo12271u(259135621);
                boolean zMo12203Q = interfaceC3048aMo12172C.mo12203Q(listM275801d) | interfaceC3048aMo12172C.mo12283y(iIntValue) | interfaceC3048aMo12172C.mo12203Q(tracking) | ((i16 & 896) == 256 ? z14 : false) | interfaceC3048aMo12172C.mo12203Q(interfaceC77835d);
                Object objMo12199O4 = interfaceC3048aMo12172C.mo12199O();
                if (zMo12203Q || objMo12199O4 == InterfaceC3048a.INSTANCE.m12453a()) {
                    Function1 function1 = new Function1() { // from class: zq2.p0
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj2) {
                            return C88375s0.m278080f(listM275801d, iIntValue, tracking, onMutexFieldChanged, interfaceC77835d, ((Integer) obj2).intValue());
                        }
                    };
                    list = listM275801d;
                    interfaceC3048aMo12172C.mo12187I(function1);
                    objMo12199O4 = function1;
                } else {
                    list = listM275801d;
                }
                interfaceC3048aMo12172C.mo12262r();
                C18443m0.m46090d(list3, null, (Function1) objMo12199O4, null, interfaceC53449i1M167685f, interfaceC3048aMo12172C, 0, 10);
                C2049t1.m7612a(C2043r1.m7574i(Modifier.INSTANCE, C18518c.f60317a.m48128C5(interfaceC3048aMo12172C, C18518c.f60318b)), interfaceC3048aMo12172C, 0);
                C88367q2.m278013x(list.get(((Number) interfaceC53449i1M167685f.getValue()).intValue()).getShoppingMutexFieldOption().getMutexOption().getShoppingSortAndFilterField(), onMutexFieldChanged, viewModel, onTextInputFieldClicked, list.get(((Number) interfaceC53449i1M167685f.getValue()).intValue()).getShoppingMutexFieldOption().getMutexValue().getShoppingSelectableFilterOption().getShoppingSortAndFilterOptionFields().getPrimary(), null, interfaceC3048aMo12172C, ((i16 >> 3) & 112) | ((i16 << 3) & 896) | (i16 & 7168), 32);
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F2 = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F2 != null) {
            interfaceC53450i2Mo12181F2.mo12535a(new Function2() { // from class: zq2.q0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj2, Object obj3) {
                    return C88375s0.m278081g(mutexField, viewModel, onMutexFieldChanged, onTextInputFieldClicked, i14, (InterfaceC3048a) obj2, ((Integer) obj3).intValue());
                }
            });
        }
    }

    /* renamed from: e */
    public static final Unit m278079e(ShoppingMutexField shoppingMutexField, C58282h c58282h, Function1 function1, Function2 function2, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m278078d(shoppingMutexField, c58282h, function1, function2, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: f */
    public static final Unit m278080f(List list, int i14, InterfaceC74590v interfaceC74590v, Function1 function1, InterfaceC77835d interfaceC77835d, int i15) {
        m278084j(list, i15, i14, interfaceC74590v, function1);
        m278083i(list, i15, i14, interfaceC77835d);
        return Unit.f159932a;
    }

    /* renamed from: g */
    public static final Unit m278081g(ShoppingMutexField shoppingMutexField, C58282h c58282h, Function1 function1, Function2 function2, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m278078d(shoppingMutexField, c58282h, function1, function2, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: h */
    public static final OptionSelection m278082h(ShoppingMutexField.Option option, boolean z14) {
        return new OptionSelection(ShoppingSelectableFilterOption.m275361b(option.getShoppingMutexFieldOption().getMutexValue().getShoppingSelectableFilterOption(), null, null, null, null, z14, false, false, null, null, null, null, null, 4079, null));
    }

    /* renamed from: i */
    public static final void m278083i(List<ShoppingMutexField.Option> list, int i14, int i15, InterfaceC77835d interfaceC77835d) {
        C37919a.m113638d(interfaceC77835d, C20550l.m59974A(list.get(i15)), xk3.f206184k, 0, null, null, 28, null);
        C37919a.m113638d(interfaceC77835d, C20550l.m59974A(list.get(i14)), xk3.f206183j, 0, null, null, 28, null);
    }

    /* renamed from: j */
    public static final void m278084j(List<ShoppingMutexField.Option> list, int i14, int i15, InterfaceC74590v interfaceC74590v, Function1<? super InterfaceC5119b, Unit> function1) {
        String rawValue;
        ShoppingMutexField.Option option = list.get(i14);
        ShoppingMutexField.Option option2 = list.get(i15);
        ShoppingSelectableFilterOption shoppingSelectableFilterOption = option.getShoppingMutexFieldOption().getMutexValue().getShoppingSelectableFilterOption();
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
        function1.invoke(companion.m24122a(m278082h(option, true)));
        function1.invoke(companion.m24122a(m278082h(option2, false)));
    }

    /* renamed from: k */
    public static final void m278085k(InterfaceC84103o0 interfaceC84103o0, InterfaceC77835d interfaceC77835d, Map<String, InterfaceC84046b2> map, List<ShoppingMutexField.Option> list, InterfaceC53449i1<Integer> interfaceC53449i1) {
        for (ShoppingMutexField.Option option : list) {
            List<ShoppingSelectableFilterOption.Receiver> listM59994q = C20550l.m59994q(option);
            ArrayList arrayList = new ArrayList(C41064g.m123540y(listM59994q, 10));
            Iterator<T> it = listM59994q.iterator();
            while (it.hasNext()) {
                arrayList.add(C20550l.m60003z((ShoppingSelectableFilterOption.Receiver) it.next()));
            }
            InterfaceC84046b2 interfaceC84046b2 = map.get(C20550l.m59977D(option));
            if (interfaceC84046b2 != null) {
                InterfaceC84046b2.a.m264439a(interfaceC84046b2, null, 1, null);
            }
            map.put(C20550l.m59977D(option), C84086k.m264625d(interfaceC84103o0, null, null, new a(interfaceC77835d, arrayList, interfaceC53449i1, list, null), 3, null));
        }
    }
}
