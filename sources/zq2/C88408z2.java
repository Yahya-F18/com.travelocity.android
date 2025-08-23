package zq2;

import android.annotation.SuppressLint;
import androidx.compose.foundation.layout.C2043r1;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.platform.C3519q2;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import ar2.InterfaceC5119b;
import ar2.StepInputSelection;
import com.expedia.bookings.data.SuggestionResultType;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.egds.components.core.composables.C18455s0;
import com.p063eg.shareduicomponents.common.typeahead.TypeaheadConstants;
import du3.C23268a;
import hd3.EGDSStepInputContentDescription;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import jr2.C37919a;
import jr2.C37920b;
import kotlin.C53512x1;
import kotlin.C53513x2;
import kotlin.C90423g0;
import kotlin.InterfaceC53449i1;
import kotlin.InterfaceC53450i2;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.C41063f;
import kotlin.collections.C41064g;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kr2.C41583c;
import md0.xk3;
import org.jetbrains.annotations.NotNull;
import p813zj.ShoppingStepInputField;
import rz2.C66903q;
import tz2.InterfaceC74590v;
import tz2.InterfaceC74591w;
import vj0.InterfaceC77835d;
import xv3.InterfaceC84103o0;
import zq2.C88408z2;

/* compiled from: ShoppingStepInputField.kt */
@Metadata(m122959d1 = {"\u00002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a/\u0010\u0007\u001a\u00020\u00042\u0006\u0010\u0001\u001a\u00020\u00002\u0016\u0010\u0006\u001a\u0012\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u0002j\u0002`\u0005H\u0001¢\u0006\u0004\b\u0007\u0010\b\u001a/\u0010\u000e\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\t2\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\r\u001a\u00020\fH\u0002¢\u0006\u0004\b\u000e\u0010\u000f\u001a'\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0010\u001a\u00020\t2\u0006\u0010\u0011\u001a\u00020\t2\u0006\u0010\u0012\u001a\u00020\tH\u0002¢\u0006\u0004\b\u0014\u0010\u0015*$\b\u0000\u0010\u0006\"\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u00022\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u0002¨\u0006\u0016"}, m122960d2 = {"Lzj/pb;", "stepInputField", "Lkotlin/Function1;", "Lar2/b;", "", "Lcom/eg/shareduicomponents/sortandfilter/onStepInputChanged;", "onStepInputChanged", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Lzj/pb;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;I)V", "", "new", "old", "Ltz2/v;", "tracking", "g", "(IILzj/pb;Ltz2/v;)V", "default", "prev", "current", "Lmd0/xk3;", PhoneLaunchActivity.TAG, "(III)Lmd0/xk3;", "sort-and-filter_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: zq2.z2 */
/* loaded from: classes2.dex */
public final class C88408z2 {

    /* compiled from: ShoppingStepInputField.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.sortandfilter.ShoppingStepInputFieldKt$ShoppingStepInputField$2$1", m123675f = "ShoppingStepInputField.kt", m123676l = {}, m123677m = "invokeSuspend")
    @SourceDebugExtension
    /* renamed from: zq2.z2$a */
    public static final class a extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f365919d;

        /* renamed from: e */
        public /* synthetic */ Object f365920e;

        /* renamed from: f */
        public final /* synthetic */ ShoppingStepInputField f365921f;

        /* renamed from: g */
        public final /* synthetic */ InterfaceC77835d f365922g;

        /* renamed from: h */
        public final /* synthetic */ Function1<InterfaceC5119b, Unit> f365923h;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public a(ShoppingStepInputField shoppingStepInputField, InterfaceC77835d interfaceC77835d, Function1<? super InterfaceC5119b, Unit> function1, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f365921f = shoppingStepInputField;
            this.f365922g = interfaceC77835d;
            this.f365923h = function1;
        }

        /* renamed from: n */
        public static final Unit m278120n(List list, ShoppingStepInputField shoppingStepInputField, Function1 function1, C41583c c41583c) {
            if (list.contains(c41583c.getTopic())) {
                C37920b.m113644d(shoppingStepInputField, c41583c, function1);
            }
            return Unit.f159932a;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            a aVar = new a(this.f365921f, this.f365922g, this.f365923h, continuation);
            aVar.f365920e = obj;
            return aVar;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            final List listM123527n;
            C23268a.m68194g();
            if (this.f365919d != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m122984b(obj);
            InterfaceC84103o0 interfaceC84103o0 = (InterfaceC84103o0) this.f365920e;
            List<ShoppingStepInputField.Receiver> listM275894e = this.f365921f.m275894e();
            if (listM275894e != null) {
                List<ShoppingStepInputField.Receiver> list = listM275894e;
                listM123527n = new ArrayList(C41064g.m123540y(list, 10));
                Iterator<T> it = list.iterator();
                while (it.hasNext()) {
                    listM123527n.add(((ShoppingStepInputField.Receiver) it.next()).getSortAndFilterSignalReceiver().getSignalId());
                }
            } else {
                listM123527n = null;
            }
            if (listM123527n == null) {
                listM123527n = C41063f.m123527n();
            }
            InterfaceC77835d interfaceC77835d = this.f365922g;
            final ShoppingStepInputField shoppingStepInputField = this.f365921f;
            final Function1<InterfaceC5119b, Unit> function1 = this.f365923h;
            C37920b.m113646f(interfaceC77835d, interfaceC84103o0, new Function1() { // from class: zq2.y2
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj2) {
                    return C88408z2.a.m278120n(listM123527n, shoppingStepInputField, function1, (C41583c) obj2);
                }
            });
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((a) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    @SuppressLint({"UnrememberedMutableState"})
    /* renamed from: c */
    public static final void m278114c(@NotNull final ShoppingStepInputField stepInputField, @NotNull final Function1<? super InterfaceC5119b, Unit> onStepInputChanged, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        InterfaceC3048a interfaceC3048a2;
        Intrinsics.checkNotNullParameter(stepInputField, "stepInputField");
        Intrinsics.checkNotNullParameter(onStepInputChanged, "onStepInputChanged");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(198304394);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(stepInputField) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(onStepInputChanged) ? 32 : 16;
        }
        if ((i15 & 19) == 18 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            interfaceC3048a2 = interfaceC3048aMo12172C;
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(198304394, i15, -1, "com.eg.shareduicomponents.sortandfilter.ShoppingStepInputField (ShoppingStepInputField.kt:29)");
            }
            interfaceC3048aMo12172C.mo12271u(1307184506);
            C88399x1.m278106e(stepInputField.getShoppingSortAndFilterCommonFields(), null, interfaceC3048aMo12172C, 0, 2);
            interfaceC3048aMo12172C.mo12262r();
            Object objMo12231e = interfaceC3048aMo12172C.mo12231e(C66903q.m209722U());
            if (objMo12231e == null) {
                throw new IllegalArgumentException("Required value was null.");
            }
            final InterfaceC74590v tracking = ((InterfaceC74591w) objMo12231e).getTracking();
            InterfaceC53449i1 interfaceC53449i1M167685f = C53513x2.m167685f(Integer.valueOf(stepInputField.getStepInput().getValue()), null, 2, null);
            Object objMo12231e2 = interfaceC3048aMo12172C.mo12231e(C66903q.m209713L());
            if (objMo12231e2 == null) {
                throw new IllegalArgumentException("Required value was null.");
            }
            final InterfaceC77835d interfaceC77835d = (InterfaceC77835d) objMo12231e2;
            interfaceC3048aMo12172C.mo12271u(1307195606);
            int i16 = i15 & 112;
            boolean zMo12203Q = interfaceC3048aMo12172C.mo12203Q(stepInputField) | interfaceC3048aMo12172C.mo12203Q(interfaceC77835d) | (i16 == 32);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new a(stepInputField, interfaceC77835d, onStepInputChanged, null);
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            interfaceC3048aMo12172C.mo12262r();
            C90423g0.m167427g(stepInputField, (Function2) objMo12199O, interfaceC3048aMo12172C, i15 & 14);
            String label = stepInputField.getStepInput().getLabel();
            Integer min = stepInputField.getStepInput().getMin();
            int iIntValue = min != null ? min.intValue() : 0;
            Integer max = stepInputField.getStepInput().getMax();
            int iIntValue2 = max != null ? max.intValue() : 99;
            Modifier modifierM15206a = C3519q2.m15206a(C2043r1.m7573h(Modifier.INSTANCE, 0.0f, 1, null), "ShoppingStepInput");
            String increaseText = stepInputField.getStepInput().getIncreaseText();
            if (increaseText == null) {
                increaseText = "";
            }
            String decreaseText = stepInputField.getStepInput().getDecreaseText();
            EGDSStepInputContentDescription eGDSStepInputContentDescription = new EGDSStepInputContentDescription(increaseText, decreaseText == null ? "" : decreaseText, stepInputField.getAccessibility());
            interfaceC3048aMo12172C.mo12271u(1307228551);
            boolean zMo12203Q2 = (i16 == 32) | interfaceC3048aMo12172C.mo12203Q(stepInputField) | interfaceC3048aMo12172C.mo12203Q(tracking) | interfaceC3048aMo12172C.mo12203Q(interfaceC77835d);
            Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
            if (zMo12203Q2 || objMo12199O2 == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O2 = new Function2() { // from class: zq2.w2
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return C88408z2.m278115d(onStepInputChanged, stepInputField, tracking, interfaceC77835d, ((Integer) obj).intValue(), ((Integer) obj2).intValue());
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O2);
            }
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048a2 = interfaceC3048aMo12172C;
            C18455s0.m46361b(interfaceC53449i1M167685f, label, modifierM15206a, null, false, false, false, eGDSStepInputContentDescription, (Function2) objMo12199O2, iIntValue, iIntValue2, 0, interfaceC3048a2, 3456, 0, 2160);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048a2.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: zq2.x2
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C88408z2.m278116e(stepInputField, onStepInputChanged, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: d */
    public static final Unit m278115d(Function1 function1, ShoppingStepInputField shoppingStepInputField, InterfaceC74590v interfaceC74590v, InterfaceC77835d interfaceC77835d, int i14, int i15) {
        List listM123527n;
        function1.invoke(InterfaceC5119b.INSTANCE.m24122a(new StepInputSelection(ShoppingStepInputField.m275890b(shoppingStepInputField, null, null, null, ShoppingStepInputField.StepInput.m275907b(shoppingStepInputField.getStepInput(), null, null, null, null, null, null, null, null, i15, SuggestionResultType.REGION, null), null, null, null, 119, null))));
        m278118g(i15, i14, shoppingStepInputField, interfaceC74590v);
        Integer min = shoppingStepInputField.getStepInput().getMin();
        xk3 xk3VarM278117f = m278117f(min != null ? min.intValue() : 0, i14, i15);
        List<ShoppingStepInputField.Emitter> listM275893d = shoppingStepInputField.m275893d();
        if (listM275893d != null) {
            List<ShoppingStepInputField.Emitter> list = listM275893d;
            listM123527n = new ArrayList(C41064g.m123540y(list, 10));
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                listM123527n.add(((ShoppingStepInputField.Emitter) it.next()).getSortAndFilterSignalEmitter());
            }
        } else {
            listM123527n = null;
        }
        if (listM123527n == null) {
            listM123527n = C41063f.m123527n();
        }
        C37919a.m113638d(interfaceC77835d, listM123527n, xk3VarM278117f, i15, null, null, 24, null);
        return Unit.f159932a;
    }

    /* renamed from: e */
    public static final Unit m278116e(ShoppingStepInputField shoppingStepInputField, Function1 function1, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m278114c(shoppingStepInputField, function1, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: f */
    public static final xk3 m278117f(int i14, int i15, int i16) {
        return (i14 != i15 || i14 == i16) ? (i14 == i15 || i14 != i16) ? xk3.f206182i : xk3.f206181h : xk3.f206180g;
    }

    /* renamed from: g */
    public static final void m278118g(int i14, int i15, ShoppingStepInputField shoppingStepInputField, InterfaceC74590v interfaceC74590v) {
        Integer min = shoppingStepInputField.getStepInput().getMin();
        if (min == null) {
            min = 0;
        }
        boolean z14 = i14 != min.intValue();
        if (i14 > i15) {
            ShoppingStepInputField.IncreaseAnalytics increaseAnalytics = shoppingStepInputField.getStepInput().getIncreaseAnalytics();
            if (increaseAnalytics != null) {
                InterfaceC74590v.a.m234672f(interfaceC74590v, increaseAnalytics.getClientSideAnalytics().getReferrerId() + TypeaheadConstants.DOT_VALUE + z14, increaseAnalytics.getClientSideAnalytics().getLinkName(), null, null, 12, null);
                return;
            }
            return;
        }
        ShoppingStepInputField.DecreaseAnalytics decreaseAnalytics = shoppingStepInputField.getStepInput().getDecreaseAnalytics();
        if (decreaseAnalytics != null) {
            InterfaceC74590v.a.m234672f(interfaceC74590v, decreaseAnalytics.getClientSideAnalytics().getReferrerId() + TypeaheadConstants.DOT_VALUE + z14, decreaseAnalytics.getClientSideAnalytics().getLinkName(), null, null, 12, null);
        }
    }
}
