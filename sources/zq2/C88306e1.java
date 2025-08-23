package zq2;

import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityManager;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import ar2.InterfaceC5119b;
import ar2.RangeSelection;
import com.expedia.analytics.appsflyer.AppsFlyerConstants;
import com.expediagroup.p150ui.platform.mojo.protocol.model.ConditionalElement;
import com.expediagroup.p150ui.platform.mojo.protocol.model.Element;
import com.expediagroup.p150ui.platform.mojo.protocol.model.PillElement;
import com.p063eg.shareduicomponents.common.typeahead.TypeaheadConstants;
import cr2.C20539a;
import du3.C23268a;
import ie.RangeValue;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.Set;
import java.util.TreeMap;
import jr2.C37919a;
import jr2.C37920b;
import ju3.C38171b;
import ke.ClientSideAnalytics;
import kotlin.C53512x1;
import kotlin.InterfaceC53449i1;
import kotlin.InterfaceC53450i2;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.C41063f;
import kotlin.collections.C41064g;
import kotlin.collections.C41077t;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.ClosedFloatingPointRange;
import kr2.C41583c;
import lu3.C45420c;
import md0.xk3;
import okhttp3.internal.http2.Http2;
import org.jetbrains.annotations.NotNull;
import p813zj.ShoppingRangeCharacteristics;
import p813zj.ShoppingRangeField;
import p813zj.ShoppingRangeFilterOption;
import p813zj.ShoppingSortAndFilterCommonFields;
import p813zj.ShoppingSortAndFilterOptionFields;
import p813zj.UisPrimeMessages;
import tz2.InterfaceC74590v;
import vj0.InterfaceC77835d;
import xv3.InterfaceC84103o0;
import zq2.C88306e1;

/* compiled from: ShoppingRangeField.kt */
@Metadata(m122959d1 = {"\u0000\u009a\u0001\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\b\b\n\u0002\u0010'\n\u0002\b\u0003\n\u0002\u0010\"\n\u0002\b\u0003\n\u0002\u0010$\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0013\u001a;\u0010\t\u001a\u00020\u00062\u0006\u0010\u0001\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0016\u0010\b\u001a\u0012\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u0004j\u0002`\u0007H\u0001¢\u0006\u0004\b\t\u0010\n\u001aG\u0010\u000f\u001a\u00020\u00062\u0006\u0010\f\u001a\u00020\u000b2\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\r2\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0016\u0010\b\u001a\u0012\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u0004j\u0002`\u0007H\u0001¢\u0006\u0004\b\u000f\u0010\u0010\u001aM\u0010\u0013\u001a\u00020\u00062\u0006\u0010\f\u001a\u00020\u000b2\b\u0010\u000e\u001a\u0004\u0018\u00010\r2\u0016\u0010\b\u001a\u0012\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u0004j\u0002`\u00072\u0006\u0010\u0012\u001a\u00020\u00112\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0003¢\u0006\u0004\b\u0013\u0010\u0014\u001a\u009b\u0001\u0010\"\u001a\u00020\u00062\u0006\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0018\u001a\u00020\u00172\u0012\u0010\u001b\u001a\u000e\u0012\u0004\u0012\u00020\u001a\u0012\u0004\u0012\u00020\u00020\u00192\u0006\u0010\u001c\u001a\u00020\u001a2\u0018\u0010\u001f\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u001a\u0012\u0004\u0012\u00020\u001a0\u001e0\u001d2\u0006\u0010!\u001a\u00020 2\u0006\u0010\f\u001a\u00020\u000b2\b\u0010\u000e\u001a\u0004\u0018\u00010\r2\u0016\u0010\b\u001a\u0012\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u0004j\u0002`\u00072\u0006\u0010\u0012\u001a\u00020\u00112\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0003¢\u0006\u0004\b\"\u0010#\u001a\u009b\u0001\u0010$\u001a\u00020\u00062\u0006\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0018\u001a\u00020\u00172\u0012\u0010\u001b\u001a\u000e\u0012\u0004\u0012\u00020\u001a\u0012\u0004\u0012\u00020\u00020\u00192\u0006\u0010\u001c\u001a\u00020\u001a2\u0018\u0010\u001f\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u001a\u0012\u0004\u0012\u00020\u001a0\u001e0\u001d2\u0006\u0010!\u001a\u00020 2\u0006\u0010\f\u001a\u00020\u000b2\b\u0010\u000e\u001a\u0004\u0018\u00010\r2\u0016\u0010\b\u001a\u0012\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u0004j\u0002`\u00072\u0006\u0010\u0012\u001a\u00020\u00112\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0003¢\u0006\u0004\b$\u0010#\u001aa\u0010/\u001a\u00020\u00062\u0006\u0010&\u001a\u00020%2\u0006\u0010(\u001a\u00020'2\u0006\u0010)\u001a\u00020'2\f\u0010,\u001a\b\u0012\u0004\u0012\u00020+0*2\u0012\u0010\u001b\u001a\u000e\u0012\u0004\u0012\u00020\u001a\u0012\u0004\u0012\u00020\u00020\u00192\u0006\u0010-\u001a\u00020\u001a2\u0006\u0010.\u001a\u00020\u001a2\u0006\u0010\f\u001a\u00020\u000bH\u0002¢\u0006\u0004\b/\u00100\u001aC\u00105\u001a\u0010\u0012\u0004\u0012\u00020\u001a\u0012\u0004\u0012\u00020\u0002\u0018\u0001042\u0006\u00101\u001a\u00020\u001a2\u0014\u00102\u001a\u0010\u0012\u0004\u0012\u00020\u001a\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u00192\u0006\u00103\u001a\u00020'H\u0002¢\u0006\u0004\b5\u00106\u001a%\u0010:\u001a\u00020+2\u0006\u00107\u001a\u00020\u001a2\f\u00109\u001a\b\u0012\u0004\u0012\u00020\u001a08H\u0002¢\u0006\u0004\b:\u0010;\u001a\u0099\u0001\u0010?\u001a\u00020\u00062\u0006\u0010\f\u001a\u00020\u000b2\u0016\u0010\b\u001a\u0012\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u0004j\u0002`\u00072\u0006\u0010\u0012\u001a\u00020\u00112\f\u0010,\u001a\b\u0012\u0004\u0012\u00020+0*2\u0006\u0010!\u001a\u00020 2\u0018\u0010\u001f\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u001a\u0012\u0004\u0012\u00020\u001a0\u001e0\u001d2\u0014\u0010\u001b\u001a\u0010\u0012\u0004\u0012\u00020\u001a\u0012\u0004\u0012\u00020\u0002\u0018\u00010<2\u0012\u0010=\u001a\u000e\u0012\u0004\u0012\u00020\u001a\u0012\u0004\u0012\u00020\u001a0\u001e2\u0006\u0010>\u001a\u00020'H\u0002¢\u0006\u0004\b?\u0010@\u001aO\u0010E\u001a\u00020\u00062\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010B\u001a\u00020A2\u0012\u0010C\u001a\u000e\u0012\u0004\u0012\u00020\u001a\u0012\u0004\u0012\u00020\u001a0\u001e2\u0012\u0010D\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00020\u001eH\u0002¢\u0006\u0004\bE\u0010F\u001ac\u0010G\u001a\u00020\u00062\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010!\u001a\u00020 2\u0012\u0010=\u001a\u000e\u0012\u0004\u0012\u00020\u001a\u0012\u0004\u0012\u00020\u001a0\u001e2\u0012\u0010C\u001a\u000e\u0012\u0004\u0012\u00020\u001a\u0012\u0004\u0012\u00020\u001a0\u001e2\u0012\u0010D\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00020\u001e2\u0006\u0010>\u001a\u00020'H\u0002¢\u0006\u0004\bG\u0010H\u001a?\u0010K\u001a\u00020\u00062\u0006\u0010\f\u001a\u00020\u000b2\u0016\u0010\b\u001a\u0012\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u0004j\u0002`\u00072\u0006\u0010I\u001a\u00020\u001a2\u0006\u0010J\u001a\u00020\u001aH\u0002¢\u0006\u0004\bK\u0010L\u001aK\u0010P\u001a\u00020A2\u0012\u0010M\u001a\u000e\u0012\u0004\u0012\u00020\u001a\u0012\u0004\u0012\u00020\u001a0\u001e2\u0012\u0010N\u001a\u000e\u0012\u0004\u0012\u00020\u001a\u0012\u0004\u0012\u00020\u001a0\u001e2\u0012\u0010O\u001a\u000e\u0012\u0004\u0012\u00020\u001a\u0012\u0004\u0012\u00020\u001a0\u001eH\u0002¢\u0006\u0004\bP\u0010Q*$\b\u0000\u0010R\"\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u00042\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u0004¨\u0006T²\u0006\u000e\u0010S\u001a\u00020+8\n@\nX\u008a\u008e\u0002"}, m122960d2 = {"Lzj/b6;", "rangeField", "", "mutexTitle", "Lkotlin/Function1;", "Lar2/b;", "", "Lcom/eg/shareduicomponents/sortandfilter/OnValueChanged;", "onValueChanged", "p", "(Lzj/b6;Ljava/lang/String;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;II)V", "Lzj/e6;", "shoppingRangeFilterOption", "Lzj/d9;", "shoppingRangeCommonFields", "r", "(Lzj/e6;Lzj/d9;Ljava/lang/String;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;II)V", "Lvj0/d;", "signalProvider", "n", "(Lzj/e6;Lzj/d9;Lkotlin/jvm/functions/Function1;Lvj0/d;Ljava/lang/String;Landroidx/compose/runtime/a;II)V", "Lie/t0;", "rangeSelected", "Lzj/y5;", "characteristics", "Ljava/util/TreeMap;", "", "valueMap", "steps", "Ln0/i1;", "Lkotlin/Pair;", "cachedRange", "Ltz2/v;", "tracking", "t", "(Lie/t0;Lzj/y5;Ljava/util/TreeMap;ILn0/i1;Ltz2/v;Lzj/e6;Lzj/d9;Lkotlin/jvm/functions/Function1;Lvj0/d;Ljava/lang/String;Landroidx/compose/runtime/a;III)V", "j", "Landroid/view/accessibility/AccessibilityManager;", "accessibilityManager", "", "isStartValueChange", "isEndValueChange", "Lkotlin/ranges/ClosedFloatingPointRange;", "", "rangeSliderValue", "min", "max", "z", "(Landroid/view/accessibility/AccessibilityManager;ZZLkotlin/ranges/ClosedFloatingPointRange;Ljava/util/TreeMap;IILzj/e6;)V", Element.JSON_PROPERTY_KEY, "tree", "start", "", "C", "(ILjava/util/TreeMap;Z)Ljava/util/Map$Entry;", AppsFlyerConstants.PRICE, "", "predefinedPrices", "D", "(ILjava/util/Set;)F", "", "range", "isDual", "E", "(Lzj/e6;Lkotlin/jvm/functions/Function1;Lvj0/d;Lkotlin/ranges/ClosedFloatingPointRange;Ltz2/v;Ln0/i1;Ljava/util/Map;Lkotlin/Pair;Z)V", "Lmd0/xk3;", ConditionalElement.JSON_PROPERTY_CONDITION, "value", PillElement.JSON_PROPERTY_LABEL, "B", "(Lzj/e6;Lvj0/d;Lmd0/xk3;Lkotlin/Pair;Lkotlin/Pair;)V", "G", "(Lzj/e6;Ltz2/v;Lkotlin/Pair;Lkotlin/Pair;Lkotlin/Pair;Z)V", "startValue", "endValue", "F", "(Lzj/e6;Lkotlin/jvm/functions/Function1;II)V", "default", "prev", "current", "A", "(Lkotlin/Pair;Lkotlin/Pair;Lkotlin/Pair;)Lmd0/xk3;", "OnValueChanged", "singleInvisibleTickedSliderValue", "sort-and-filter_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: zq2.e1 */
/* loaded from: classes2.dex */
public final class C88306e1 {

    /* compiled from: ShoppingRangeField.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.sortandfilter.ShoppingRangeFieldKt$ShoppingRangeFilterOption$1$1", m123675f = "ShoppingRangeField.kt", m123676l = {}, m123677m = "invokeSuspend")
    @SourceDebugExtension
    /* renamed from: zq2.e1$a */
    public static final class a extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f365429d;

        /* renamed from: e */
        public /* synthetic */ Object f365430e;

        /* renamed from: f */
        public final /* synthetic */ ShoppingRangeFilterOption f365431f;

        /* renamed from: g */
        public final /* synthetic */ InterfaceC77835d f365432g;

        /* renamed from: h */
        public final /* synthetic */ Function1<InterfaceC5119b, Unit> f365433h;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public a(ShoppingRangeFilterOption shoppingRangeFilterOption, InterfaceC77835d interfaceC77835d, Function1<? super InterfaceC5119b, Unit> function1, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f365431f = shoppingRangeFilterOption;
            this.f365432g = interfaceC77835d;
            this.f365433h = function1;
        }

        /* renamed from: n */
        public static final Unit m277915n(List list, ShoppingRangeFilterOption shoppingRangeFilterOption, Function1 function1, C41583c c41583c) {
            if (list.contains(c41583c.getTopic())) {
                C37920b.m113641a(shoppingRangeFilterOption, c41583c, function1);
            }
            return Unit.f159932a;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            a aVar = new a(this.f365431f, this.f365432g, this.f365433h, continuation);
            aVar.f365430e = obj;
            return aVar;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            C23268a.m68194g();
            if (this.f365429d != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m122984b(obj);
            InterfaceC84103o0 interfaceC84103o0 = (InterfaceC84103o0) this.f365430e;
            List<ShoppingRangeFilterOption.Receiver> listM275180h = this.f365431f.m275180h();
            if (listM275180h != null) {
                List<ShoppingRangeFilterOption.Receiver> list = listM275180h;
                final ArrayList arrayList = new ArrayList(C41064g.m123540y(list, 10));
                Iterator<T> it = list.iterator();
                while (it.hasNext()) {
                    arrayList.add(((ShoppingRangeFilterOption.Receiver) it.next()).getSortAndFilterSignalReceiver().getSignalId());
                }
                InterfaceC77835d interfaceC77835d = this.f365432g;
                final ShoppingRangeFilterOption shoppingRangeFilterOption = this.f365431f;
                final Function1<InterfaceC5119b, Unit> function1 = this.f365433h;
                C37920b.m113646f(interfaceC77835d, interfaceC84103o0, new Function1() { // from class: zq2.d1
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj2) {
                        return C88306e1.a.m277915n(arrayList, shoppingRangeFilterOption, function1, (C41583c) obj2);
                    }
                });
            }
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((a) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* renamed from: A */
    public static final xk3 m277881A(Pair<Integer, Integer> pair, Pair<Integer, Integer> pair2, Pair<Integer, Integer> pair3) {
        return (!Intrinsics.m123810e(pair, pair2) || Intrinsics.m123810e(pair, pair3)) ? (Intrinsics.m123810e(pair, pair2) || !Intrinsics.m123810e(pair, pair3)) ? xk3.f206182i : xk3.f206181h : xk3.f206180g;
    }

    /* renamed from: B */
    public static final void m277882B(ShoppingRangeFilterOption shoppingRangeFilterOption, InterfaceC77835d interfaceC77835d, xk3 xk3Var, Pair<Integer, Integer> pair, Pair<String, String> pair2) {
        List listM123527n;
        List<ShoppingRangeFilterOption.Emitter> listM275177e = shoppingRangeFilterOption.m275177e();
        if (listM275177e != null) {
            List<ShoppingRangeFilterOption.Emitter> list = listM275177e;
            listM123527n = new ArrayList(C41064g.m123540y(list, 10));
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                listM123527n.add(((ShoppingRangeFilterOption.Emitter) it.next()).getSortAndFilterSignalEmitter());
            }
        } else {
            listM123527n = null;
        }
        if (listM123527n == null) {
            listM123527n = C41063f.m123527n();
        }
        C37919a.m113638d(interfaceC77835d, listM123527n, xk3Var, 0, new ShoppingPriceRange(pair2.m122970e(), pair.m122970e().intValue(), pair2.m122971f(), pair.m122971f().intValue()), null, 20, null);
    }

    /* renamed from: C */
    public static final Map.Entry<Integer, String> m277883C(int i14, TreeMap<Integer, String> treeMap, boolean z14) {
        if (z14) {
            if (treeMap != null) {
                return treeMap.ceilingEntry(Integer.valueOf(i14));
            }
            return null;
        }
        if (treeMap != null) {
            return treeMap.floorEntry(Integer.valueOf(i14));
        }
        return null;
    }

    /* renamed from: D */
    public static final float m277884D(int i14, Set<Integer> set) {
        if (set.contains(Integer.valueOf(i14))) {
            return i14;
        }
        Iterator<T> it = set.iterator();
        if (!it.hasNext()) {
            throw new NoSuchElementException();
        }
        Object next = it.next();
        if (it.hasNext()) {
            int iAbs = Math.abs(i14 - ((Number) next).intValue());
            do {
                Object next2 = it.next();
                int iAbs2 = Math.abs(i14 - ((Number) next2).intValue());
                if (iAbs > iAbs2) {
                    next = next2;
                    iAbs = iAbs2;
                }
            } while (it.hasNext());
        }
        return ((Number) next).intValue();
    }

    /* renamed from: E */
    public static final void m277885E(ShoppingRangeFilterOption shoppingRangeFilterOption, Function1<? super InterfaceC5119b, Unit> function1, InterfaceC77835d interfaceC77835d, ClosedFloatingPointRange<Float> closedFloatingPointRange, InterfaceC74590v interfaceC74590v, InterfaceC53449i1<Pair<Integer, Integer>> interfaceC53449i1, Map<Integer, String> map, Pair<Integer, Integer> pair, boolean z14) {
        String strValueOf;
        String strValueOf2;
        int iM114355d = C38171b.m114355d(closedFloatingPointRange.getStart().floatValue());
        int iM114355d2 = C38171b.m114355d(closedFloatingPointRange.mo123923k().floatValue());
        if (map == null || (strValueOf = map.get(Integer.valueOf(iM114355d))) == null) {
            strValueOf = String.valueOf(iM114355d);
        }
        if (map == null || (strValueOf2 = map.get(Integer.valueOf(iM114355d2))) == null) {
            strValueOf2 = String.valueOf(iM114355d2);
        }
        m277887G(shoppingRangeFilterOption, interfaceC74590v, pair, new Pair(Integer.valueOf(iM114355d), Integer.valueOf(iM114355d2)), new Pair(strValueOf, strValueOf2), z14);
        m277882B(shoppingRangeFilterOption, interfaceC77835d, m277881A(pair, interfaceC53449i1.getValue(), new Pair(Integer.valueOf(iM114355d), Integer.valueOf(iM114355d2))), new Pair(Integer.valueOf(iM114355d), Integer.valueOf(iM114355d2)), new Pair(strValueOf, strValueOf2));
        m277886F(shoppingRangeFilterOption, function1, iM114355d, iM114355d2);
        interfaceC53449i1.setValue(new Pair<>(Integer.valueOf(iM114355d), Integer.valueOf(iM114355d2)));
    }

    /* renamed from: F */
    public static final void m277886F(ShoppingRangeFilterOption shoppingRangeFilterOption, Function1<? super InterfaceC5119b, Unit> function1, int i14, int i15) {
        function1.invoke(InterfaceC5119b.INSTANCE.m24122a(new RangeSelection(ShoppingRangeFilterOption.m275173b(shoppingRangeFilterOption, null, null, new ShoppingRangeFilterOption.Selected("Selected", new RangeValue(shoppingRangeFilterOption.getSelected().getRangeValue().getId(), i14, i15)), null, null, null, null, null, null, null, 1019, null))));
    }

    /* renamed from: G */
    public static final void m277887G(ShoppingRangeFilterOption shoppingRangeFilterOption, InterfaceC74590v interfaceC74590v, Pair<Integer, Integer> pair, Pair<Integer, Integer> pair2, Pair<String, String> pair3, boolean z14) {
        String strValueOf;
        String strM122971f;
        Map<String, String> mapM123590j;
        List<UisPrimeMessages.UisPrimeMessage> listM275781a;
        ShoppingSortAndFilterOptionFields.Analytics analytics = shoppingRangeFilterOption.getShoppingSortAndFilterOptionFields().getAnalytics();
        ClientSideAnalytics clientSideAnalytics = analytics != null ? analytics.getClientSideAnalytics() : null;
        ShoppingSortAndFilterOptionFields.Analytics analytics2 = shoppingRangeFilterOption.getShoppingSortAndFilterOptionFields().getAnalytics();
        UisPrimeMessages uisPrimeMessages = analytics2 != null ? analytics2.getUisPrimeMessages() : null;
        boolean z15 = (pair.m122970e().intValue() == pair2.m122970e().intValue() && pair.m122971f().intValue() == pair2.m122971f().intValue()) ? false : true;
        if (z14) {
            strValueOf = pair2.m122970e() + "," + pair2.m122971f();
        } else {
            strValueOf = String.valueOf(pair2.m122971f().intValue());
        }
        if (z14) {
            strM122971f = ((Object) pair3.m122970e()) + TypeaheadConstants.DOT_VALUE + ((Object) pair3.m122971f());
        } else {
            strM122971f = pair3.m122971f();
        }
        String str = (clientSideAnalytics != null ? clientSideAnalytics.getReferrerId() : null) + z15 + TypeaheadConstants.DOT_VALUE + strValueOf;
        String str2 = (clientSideAnalytics != null ? clientSideAnalytics.getLinkName() : null) + strM122971f;
        if (uisPrimeMessages == null || (listM275781a = uisPrimeMessages.m275781a()) == null || (mapM123590j = C20539a.m59950a(listM275781a)) == null) {
            mapM123590j = C41077t.m123590j();
        }
        InterfaceC74590v.a.m234672f(interfaceC74590v, str, str2, null, mapM123590j, 4, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:101:0x010d  */
    /* JADX WARN: Removed duplicated region for block: B:109:0x0122  */
    /* JADX WARN: Removed duplicated region for block: B:110:0x012b  */
    /* JADX WARN: Removed duplicated region for block: B:120:0x0153  */
    /* JADX WARN: Removed duplicated region for block: B:126:0x0167  */
    /* JADX WARN: Removed duplicated region for block: B:127:0x0169  */
    /* JADX WARN: Removed duplicated region for block: B:128:0x016c  */
    /* JADX WARN: Removed duplicated region for block: B:131:0x0174  */
    /* JADX WARN: Removed duplicated region for block: B:138:0x01af  */
    /* JADX WARN: Removed duplicated region for block: B:150:0x0211  */
    /* JADX WARN: Removed duplicated region for block: B:154:0x021d  */
    /* JADX WARN: Removed duplicated region for block: B:159:0x023f  */
    /* JADX WARN: Removed duplicated region for block: B:160:0x0242  */
    /* JADX WARN: Removed duplicated region for block: B:163:0x0263  */
    /* JADX WARN: Removed duplicated region for block: B:167:0x026d  */
    /* JADX WARN: Removed duplicated region for block: B:168:0x026f  */
    /* JADX WARN: Removed duplicated region for block: B:169:0x0272  */
    /* JADX WARN: Removed duplicated region for block: B:172:0x02c4  */
    /* JADX WARN: Removed duplicated region for block: B:173:0x02c7  */
    /* JADX WARN: Removed duplicated region for block: B:180:0x0302  */
    /* JADX WARN: Removed duplicated region for block: B:183:0x0330  */
    /* JADX WARN: Removed duplicated region for block: B:184:0x0332  */
    /* JADX WARN: Removed duplicated region for block: B:187:0x0341  */
    /* JADX WARN: Removed duplicated region for block: B:188:0x0343  */
    /* JADX WARN: Removed duplicated region for block: B:195:0x0379  */
    /* JADX WARN: Removed duplicated region for block: B:198:0x03c3  */
    /* JADX WARN: Removed duplicated region for block: B:202:0x03ce  */
    /* JADX WARN: Removed duplicated region for block: B:204:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0053  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0056  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x006a  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x006d  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x0081  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0086  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x009f  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x00a2  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x00b9  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x00bc  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x00d3  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x00d6  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x00ec  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x00f1  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x0108  */
    /* renamed from: j */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m277897j(final ie.RangeValue r38, final p813zj.ShoppingRangeCharacteristics r39, final java.util.TreeMap<java.lang.Integer, java.lang.String> r40, final int r41, final kotlin.InterfaceC53449i1<kotlin.Pair<java.lang.Integer, java.lang.Integer>> r42, final tz2.InterfaceC74590v r43, final p813zj.ShoppingRangeFilterOption r44, final p813zj.ShoppingSortAndFilterCommonFields r45, final kotlin.jvm.functions.Function1<? super ar2.InterfaceC5119b, kotlin.Unit> r46, final vj0.InterfaceC77835d r47, java.lang.String r48, androidx.compose.runtime.InterfaceC3048a r49, final int r50, final int r51, final int r52) {
        /*
            Method dump skipped, instructions count: 1010
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: zq2.C88306e1.m277897j(ie.t0, zj.y5, java.util.TreeMap, int, n0.i1, tz2.v, zj.e6, zj.d9, kotlin.jvm.functions.Function1, vj0.d, java.lang.String, androidx.compose.runtime.a, int, int, int):void");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: k */
    public static final Unit m277898k(InterfaceC53449i1 interfaceC53449i1, InterfaceC53449i1 interfaceC53449i12, AccessibilityManager accessibilityManager, TreeMap treeMap, int i14, int i15, ShoppingRangeFilterOption shoppingRangeFilterOption, ClosedFloatingPointRange it) {
        Intrinsics.checkNotNullParameter(it, "it");
        interfaceC53449i1.setValue(it);
        boolean z14 = C38171b.m114355d(((Number) ((ClosedFloatingPointRange) interfaceC53449i1.getValue()).getStart()).floatValue()) != ((Number) ((Pair) interfaceC53449i12.getValue()).m122970e()).intValue();
        boolean z15 = C38171b.m114355d(((Number) ((ClosedFloatingPointRange) interfaceC53449i1.getValue()).mo123923k()).floatValue()) != ((Number) ((Pair) interfaceC53449i12.getValue()).m122971f()).intValue();
        if (accessibilityManager != null && accessibilityManager.isEnabled() && (z14 || z15)) {
            m277913z(accessibilityManager, z14, z15, (ClosedFloatingPointRange) interfaceC53449i1.getValue(), treeMap, i14, i15, shoppingRangeFilterOption);
        }
        return Unit.f159932a;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: l */
    public static final Unit m277899l(TreeMap treeMap, InterfaceC53449i1 interfaceC53449i1, InterfaceC53449i1 interfaceC53449i12, ShoppingRangeFilterOption shoppingRangeFilterOption, Function1 function1, InterfaceC77835d interfaceC77835d, InterfaceC74590v interfaceC74590v, int i14, int i15, AccessibilityManager accessibilityManager, int i16, int i17) {
        int iM114355d = C38171b.m114355d(((Number) ((ClosedFloatingPointRange) interfaceC53449i1.getValue()).getStart()).floatValue());
        Set setKeySet = treeMap.keySet();
        Intrinsics.checkNotNullExpressionValue(setKeySet, "<get-keys>(...)");
        float fM277884D = m277884D(iM114355d, setKeySet);
        int iM114355d2 = C38171b.m114355d(((Number) ((ClosedFloatingPointRange) interfaceC53449i1.getValue()).mo123923k()).floatValue());
        Set setKeySet2 = treeMap.keySet();
        Intrinsics.checkNotNullExpressionValue(setKeySet2, "<get-keys>(...)");
        interfaceC53449i1.setValue(C45420c.m143229b(fM277884D, m277884D(iM114355d2, setKeySet2)));
        boolean z14 = C38171b.m114355d(((Number) ((ClosedFloatingPointRange) interfaceC53449i1.getValue()).getStart()).floatValue()) != ((Number) ((Pair) interfaceC53449i12.getValue()).m122970e()).intValue();
        boolean z15 = C38171b.m114355d(((Number) ((ClosedFloatingPointRange) interfaceC53449i1.getValue()).mo123923k()).floatValue()) != ((Number) ((Pair) interfaceC53449i12.getValue()).m122971f()).intValue();
        m277885E(shoppingRangeFilterOption, function1, interfaceC77835d, (ClosedFloatingPointRange) interfaceC53449i1.getValue(), interfaceC74590v, interfaceC53449i12, treeMap, new Pair(Integer.valueOf(i14), Integer.valueOf(i15)), true);
        if (accessibilityManager != null && accessibilityManager.isEnabled() && (z14 || z15)) {
            accessibilityManager.interrupt();
            m277913z(accessibilityManager, z14, z15, (ClosedFloatingPointRange) interfaceC53449i1.getValue(), treeMap, i16, i17, shoppingRangeFilterOption);
        }
        return Unit.f159932a;
    }

    /* renamed from: m */
    public static final Unit m277900m(RangeValue rangeValue, ShoppingRangeCharacteristics shoppingRangeCharacteristics, TreeMap treeMap, int i14, InterfaceC53449i1 interfaceC53449i1, InterfaceC74590v interfaceC74590v, ShoppingRangeFilterOption shoppingRangeFilterOption, ShoppingSortAndFilterCommonFields shoppingSortAndFilterCommonFields, Function1 function1, InterfaceC77835d interfaceC77835d, String str, int i15, int i16, int i17, InterfaceC3048a interfaceC3048a, int i18) {
        m277897j(rangeValue, shoppingRangeCharacteristics, treeMap, i14, interfaceC53449i1, interfaceC74590v, shoppingRangeFilterOption, shoppingSortAndFilterCommonFields, function1, interfaceC77835d, str, interfaceC3048a, C53512x1.m167679a(i15 | 1), C53512x1.m167679a(i16), i17);
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:103:0x0250  */
    /* JADX WARN: Removed duplicated region for block: B:106:0x0258  */
    /* JADX WARN: Removed duplicated region for block: B:110:0x0263  */
    /* JADX WARN: Removed duplicated region for block: B:113:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:46:0x007c  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0081  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x0099  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x00a8  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x00ab  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x00ae  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x00b6  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x00d2  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x00f4  */
    /* renamed from: n */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m277901n(final p813zj.ShoppingRangeFilterOption r22, final p813zj.ShoppingSortAndFilterCommonFields r23, final kotlin.jvm.functions.Function1<? super ar2.InterfaceC5119b, kotlin.Unit> r24, final vj0.InterfaceC77835d r25, java.lang.String r26, androidx.compose.runtime.InterfaceC3048a r27, final int r28, final int r29) {
        /*
            Method dump skipped, instructions count: 630
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: zq2.C88306e1.m277901n(zj.e6, zj.d9, kotlin.jvm.functions.Function1, vj0.d, java.lang.String, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: o */
    public static final Unit m277902o(ShoppingRangeFilterOption shoppingRangeFilterOption, ShoppingSortAndFilterCommonFields shoppingSortAndFilterCommonFields, Function1 function1, InterfaceC77835d interfaceC77835d, String str, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m277901n(shoppingRangeFilterOption, shoppingSortAndFilterCommonFields, function1, interfaceC77835d, str, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: p */
    public static final void m277903p(@NotNull final ShoppingRangeField rangeField, String str, @NotNull final Function1<? super InterfaceC5119b, Unit> onValueChanged, InterfaceC3048a interfaceC3048a, final int i14, final int i15) {
        int i16;
        String str2;
        final String str3;
        Intrinsics.checkNotNullParameter(rangeField, "rangeField");
        Intrinsics.checkNotNullParameter(onValueChanged, "onValueChanged");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(1938057010);
        if ((i15 & 1) != 0) {
            i16 = i14 | 6;
        } else if ((i14 & 6) == 0) {
            i16 = (interfaceC3048aMo12172C.mo12203Q(rangeField) ? 4 : 2) | i14;
        } else {
            i16 = i14;
        }
        int i17 = i15 & 2;
        if (i17 != 0) {
            i16 |= 48;
        } else if ((i14 & 48) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12268t(str) ? 32 : 16;
        }
        if ((i15 & 4) != 0) {
            i16 |= 384;
        } else if ((i14 & 384) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12203Q(onValueChanged) ? 256 : 128;
        }
        if ((i16 & 147) == 146 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            str3 = str;
        } else {
            String str4 = i17 != 0 ? null : str;
            if (C3049b.m12463J()) {
                C3049b.m12472S(1938057010, i16, -1, "com.eg.shareduicomponents.sortandfilter.ShoppingRangeField (ShoppingRangeField.kt:51)");
            }
            interfaceC3048aMo12172C.mo12271u(2017297787);
            C88399x1.m278106e(rangeField.getShoppingSortAndFilterCommonFields(), null, interfaceC3048aMo12172C, 0, 2);
            interfaceC3048aMo12172C.mo12262r();
            ShoppingRangeField.Range range = rangeField.getRange();
            ShoppingRangeFilterOption shoppingRangeFilterOption = range != null ? range.getShoppingRangeFilterOption() : null;
            if (shoppingRangeFilterOption == null) {
                str2 = str4;
            } else {
                int i18 = (i16 << 3) & 8064;
                str2 = str4;
                m277905r(shoppingRangeFilterOption, rangeField.getShoppingSortAndFilterCommonFields(), str2, onValueChanged, interfaceC3048aMo12172C, i18, 0);
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
            str3 = str2;
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: zq2.a1
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C88306e1.m277904q(rangeField, str3, onValueChanged, i14, i15, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: q */
    public static final Unit m277904q(ShoppingRangeField shoppingRangeField, String str, Function1 function1, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m277903p(shoppingRangeField, str, function1, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:112:0x0220  */
    /* JADX WARN: Removed duplicated region for block: B:114:0x0230  */
    /* JADX WARN: Removed duplicated region for block: B:118:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0050  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0055  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x006d  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0070  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0085  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x0093  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x0095  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x0098  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x009a  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x00a1  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x00eb  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x012a  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x012d  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x0139  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x013e  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x0141  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x014d  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x0151  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x015c  */
    /* renamed from: r */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m277905r(@org.jetbrains.annotations.NotNull final p813zj.ShoppingRangeFilterOption r23, p813zj.ShoppingSortAndFilterCommonFields r24, java.lang.String r25, @org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function1<? super ar2.InterfaceC5119b, kotlin.Unit> r26, androidx.compose.runtime.InterfaceC3048a r27, final int r28, final int r29) {
        /*
            Method dump skipped, instructions count: 568
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: zq2.C88306e1.m277905r(zj.e6, zj.d9, java.lang.String, kotlin.jvm.functions.Function1, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: s */
    public static final Unit m277906s(ShoppingRangeFilterOption shoppingRangeFilterOption, ShoppingSortAndFilterCommonFields shoppingSortAndFilterCommonFields, String str, Function1 function1, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m277905r(shoppingRangeFilterOption, shoppingSortAndFilterCommonFields, str, function1, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:100:0x010f  */
    /* JADX WARN: Removed duplicated region for block: B:108:0x0124  */
    /* JADX WARN: Removed duplicated region for block: B:109:0x012d  */
    /* JADX WARN: Removed duplicated region for block: B:119:0x0155  */
    /* JADX WARN: Removed duplicated region for block: B:125:0x0169  */
    /* JADX WARN: Removed duplicated region for block: B:126:0x016b  */
    /* JADX WARN: Removed duplicated region for block: B:127:0x016e  */
    /* JADX WARN: Removed duplicated region for block: B:130:0x0176  */
    /* JADX WARN: Removed duplicated region for block: B:137:0x01ad  */
    /* JADX WARN: Removed duplicated region for block: B:147:0x0203  */
    /* JADX WARN: Removed duplicated region for block: B:149:0x0209  */
    /* JADX WARN: Removed duplicated region for block: B:150:0x020b  */
    /* JADX WARN: Removed duplicated region for block: B:151:0x020d  */
    /* JADX WARN: Removed duplicated region for block: B:156:0x0238  */
    /* JADX WARN: Removed duplicated region for block: B:159:0x0268  */
    /* JADX WARN: Removed duplicated region for block: B:160:0x026a  */
    /* JADX WARN: Removed duplicated region for block: B:163:0x027f  */
    /* JADX WARN: Removed duplicated region for block: B:164:0x0282  */
    /* JADX WARN: Removed duplicated region for block: B:169:0x029e  */
    /* JADX WARN: Removed duplicated region for block: B:174:0x02e4  */
    /* JADX WARN: Removed duplicated region for block: B:178:0x02ef  */
    /* JADX WARN: Removed duplicated region for block: B:180:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0056  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0059  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x006d  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0070  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x0084  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0089  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x00a2  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x00a5  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x00bc  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x00bf  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x00d6  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x00d9  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x00ef  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x00f4  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x010b  */
    /* renamed from: t */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m277907t(final ie.RangeValue r37, final p813zj.ShoppingRangeCharacteristics r38, final java.util.TreeMap<java.lang.Integer, java.lang.String> r39, final int r40, final kotlin.InterfaceC53449i1<kotlin.Pair<java.lang.Integer, java.lang.Integer>> r41, final tz2.InterfaceC74590v r42, final p813zj.ShoppingRangeFilterOption r43, final p813zj.ShoppingSortAndFilterCommonFields r44, final kotlin.jvm.functions.Function1<? super ar2.InterfaceC5119b, kotlin.Unit> r45, final vj0.InterfaceC77835d r46, java.lang.String r47, androidx.compose.runtime.InterfaceC3048a r48, final int r49, final int r50, final int r51) {
        /*
            Method dump skipped, instructions count: 783
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: zq2.C88306e1.m277907t(ie.t0, zj.y5, java.util.TreeMap, int, n0.i1, tz2.v, zj.e6, zj.d9, kotlin.jvm.functions.Function1, vj0.d, java.lang.String, androidx.compose.runtime.a, int, int, int):void");
    }

    /* renamed from: u */
    public static final float m277908u(InterfaceC53449i1<Float> interfaceC53449i1) {
        return interfaceC53449i1.getValue().floatValue();
    }

    /* renamed from: v */
    public static final void m277909v(InterfaceC53449i1<Float> interfaceC53449i1, float f14) {
        interfaceC53449i1.setValue(Float.valueOf(f14));
    }

    /* renamed from: w */
    public static final Unit m277910w(InterfaceC53449i1 interfaceC53449i1, float f14) {
        m277909v(interfaceC53449i1, f14);
        return Unit.f159932a;
    }

    /* renamed from: x */
    public static final Unit m277911x(TreeMap treeMap, int i14, ShoppingRangeFilterOption shoppingRangeFilterOption, Function1 function1, InterfaceC77835d interfaceC77835d, InterfaceC74590v interfaceC74590v, InterfaceC53449i1 interfaceC53449i1, int i15, int i16, InterfaceC53449i1 interfaceC53449i12) {
        Set setKeySet = treeMap.keySet();
        Intrinsics.checkNotNullExpressionValue(setKeySet, "<get-keys>(...)");
        float fM277884D = m277884D(i14, setKeySet);
        int iM277908u = (int) m277908u(interfaceC53449i12);
        Set setKeySet2 = treeMap.keySet();
        Intrinsics.checkNotNullExpressionValue(setKeySet2, "<get-keys>(...)");
        m277885E(shoppingRangeFilterOption, function1, interfaceC77835d, C45420c.m143229b(fM277884D, m277884D(iM277908u, setKeySet2)), interfaceC74590v, interfaceC53449i1, treeMap, new Pair(Integer.valueOf(i15), Integer.valueOf(i16)), false);
        return Unit.f159932a;
    }

    /* renamed from: y */
    public static final Unit m277912y(RangeValue rangeValue, ShoppingRangeCharacteristics shoppingRangeCharacteristics, TreeMap treeMap, int i14, InterfaceC53449i1 interfaceC53449i1, InterfaceC74590v interfaceC74590v, ShoppingRangeFilterOption shoppingRangeFilterOption, ShoppingSortAndFilterCommonFields shoppingSortAndFilterCommonFields, Function1 function1, InterfaceC77835d interfaceC77835d, String str, int i15, int i16, int i17, InterfaceC3048a interfaceC3048a, int i18) {
        m277907t(rangeValue, shoppingRangeCharacteristics, treeMap, i14, interfaceC53449i1, interfaceC74590v, shoppingRangeFilterOption, shoppingSortAndFilterCommonFields, function1, interfaceC77835d, str, interfaceC3048a, C53512x1.m167679a(i15 | 1), C53512x1.m167679a(i16), i17);
        return Unit.f159932a;
    }

    /* renamed from: z */
    public static final void m277913z(AccessibilityManager accessibilityManager, boolean z14, boolean z15, ClosedFloatingPointRange<Float> closedFloatingPointRange, TreeMap<Integer, String> treeMap, int i14, int i15, ShoppingRangeFilterOption shoppingRangeFilterOption) {
        String value;
        String value2;
        AccessibilityEvent accessibilityEventObtain = AccessibilityEvent.obtain();
        accessibilityEventObtain.setEventType(Http2.INITIAL_MAX_FRAME_SIZE);
        if (z14) {
            Map.Entry<Integer, String> entryM277883C = m277883C(C38171b.m114355d(closedFloatingPointRange.getStart().floatValue()), treeMap, true);
            if ((entryM277883C == null || (value2 = entryM277883C.getValue()) == null) && (value2 = treeMap.get(Integer.valueOf(i14))) == null) {
                value2 = "";
            }
            List<CharSequence> text = accessibilityEventObtain.getText();
            String minAccessibility = shoppingRangeFilterOption.getMinAccessibility();
            text.add((minAccessibility != null ? minAccessibility : "") + " " + value2);
        } else if (z15) {
            Map.Entry<Integer, String> entryM277883C2 = m277883C(C38171b.m114355d(closedFloatingPointRange.mo123923k().floatValue()), treeMap, false);
            if ((entryM277883C2 == null || (value = entryM277883C2.getValue()) == null) && (value = treeMap.get(Integer.valueOf(i15))) == null) {
                value = "";
            }
            List<CharSequence> text2 = accessibilityEventObtain.getText();
            String maxAccessibility = shoppingRangeFilterOption.getMaxAccessibility();
            text2.add((maxAccessibility != null ? maxAccessibility : "") + " " + value);
        }
        accessibilityManager.sendAccessibilityEvent(accessibilityEventObtain);
    }
}
