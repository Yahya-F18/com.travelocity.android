package oo2;

import android.content.res.Resources;
import androidx.compose.foundation.layout.C1998d1;
import androidx.compose.foundation.layout.C2008g;
import androidx.compose.foundation.layout.C2032n1;
import androidx.compose.foundation.layout.C2036p;
import androidx.compose.foundation.layout.C2038p1;
import androidx.compose.foundation.layout.C2043r1;
import androidx.compose.foundation.layout.C2044s;
import androidx.compose.foundation.layout.C2049t1;
import androidx.compose.foundation.layout.InterfaceC2006f1;
import androidx.compose.foundation.layout.InterfaceC2035o1;
import androidx.compose.foundation.lazy.C2079a0;
import androidx.compose.foundation.lazy.LazyListState;
import androidx.compose.foundation.text.C2644v;
import androidx.compose.foundation.text.InterfaceC2642u;
import androidx.compose.p019ui.C3093f;
import androidx.compose.p019ui.InterfaceC3070c;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.focus.C3143y;
import androidx.compose.p019ui.layout.InterfaceC3321k0;
import androidx.compose.p019ui.node.InterfaceC3377c;
import androidx.compose.p019ui.platform.C3519q2;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import bp2.DatePickerData;
import com.expediagroup.egds.components.core.composables.C18448p;
import com.expediagroup.egds.tokens.C18518c;
import com.expediagroup.p150ui.platform.mojo.protocol.model.PillElement;
import du3.C23268a;
import ep2.C25398c;
import ge.EgdsBasicSelect;
import j10.EGDSOpenDatePickerActionFragment;
import j10.EgdsSearchFormDatePickerField;
import java.util.List;
import kotlin.AbstractC27767l2;
import kotlin.C27721a0;
import kotlin.C53447i;
import kotlin.C53451i3;
import kotlin.C53512x1;
import kotlin.C53513x2;
import kotlin.C75354a;
import kotlin.C75356c;
import kotlin.C85857x;
import kotlin.C90407h;
import kotlin.C90449p;
import kotlin.InterfaceC53426d3;
import kotlin.InterfaceC53449i1;
import kotlin.InterfaceC53450i2;
import kotlin.InterfaceC53486r;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.TypeaheadData;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.KFunction;
import kotlin.text.StringsKt;
import md0.CarSearchCriteriaInput;
import md0.zl2;
import n10.EgdsSearchFormLocationField;
import okhttp3.internal.http2.Http2;
import okio.Segment;
import oo2.AbstractC58143i;
import org.jetbrains.annotations.NotNull;
import p659v1.C77036u;
import p659v1.InterfaceC77038w;
import p689w1.EnumC78664a;
import p692w4.AbstractC78835a;
import po2.C60761a;
import q10.EGDSBasicCheckBoxFragment;
import rz2.C66892f0;
import sb3.EnumC68191p;
import sb3.Option;
import tz2.AbstractC74583o;
import tz2.InterfaceC74590v;
import uo2.C76118a;
import x00.CarSearchFormDriverAgeCheckFragment;
import x00.CarsSearchFormFragment;
import x00.EGDSCheckBoxFragment;
import x00.EGDSNumberInputFieldFragment;
import xv3.InterfaceC84103o0;

/* compiled from: CarsSearchForm.kt */
@Metadata(m122959d1 = {"\u0000\u0084\u0001\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a\u009d\u0001\u0010\u0016\u001a\u00020\u00112\b\b\u0002\u0010\u0001\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\b\b\u0002\u0010\b\u001a\u00020\u00072\b\b\u0002\u0010\t\u001a\u00020\u00052\b\b\u0002\u0010\n\u001a\u00020\u00052\u000e\b\u0002\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\b\b\u0002\u0010\r\u001a\u00020\f2\b\b\u0002\u0010\u000f\u001a\u00020\u000e2\u0010\b\u0002\u0010\u0012\u001a\n\u0012\u0004\u0012\u00020\u0011\u0018\u00010\u00102\u0012\u0010\u0015\u001a\u000e\u0012\u0004\u0012\u00020\u0014\u0012\u0004\u0012\u00020\u00110\u0013H\u0007¢\u0006\u0004\b\u0016\u0010\u0017\u001aI\u0010\u001d\u001a\u00020\u00112\b\b\u0002\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u001a\u001a\u00020\u00182\u0006\u0010\u001c\u001a\u00020\u001b2\u000e\b\u0002\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\u0006\u0010\t\u001a\u00020\u0005H\u0001¢\u0006\u0004\b\u001d\u0010\u001e\u001ae\u0010&\u001a\u00020\u00112\u0012\u0010\"\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020!0 0\u001f2\u0006\u0010#\u001a\u00020\u00052\u0006\u0010\n\u001a\u00020\u00052\b\b\u0002\u0010\u0001\u001a\u00020\u00002\u0012\u0010\u0015\u001a\u000e\u0012\u0004\u0012\u00020\u0014\u0012\u0004\u0012\u00020\u00110\u00132\u0012\u0010%\u001a\u000e\u0012\u0004\u0012\u00020$\u0012\u0004\u0012\u00020\u00110\u0013H\u0001¢\u0006\u0004\b&\u0010'\u001a\u0017\u0010(\u001a\u00020\u00112\u0006\u0010\u001c\u001a\u00020\u001bH\u0001¢\u0006\u0004\b(\u0010)\u001a!\u0010*\u001a\u00020\u00112\b\b\u0002\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u001c\u001a\u00020\u001bH\u0003¢\u0006\u0004\b*\u0010+\u001a\u0017\u0010,\u001a\u00020\u00112\u0006\u0010\u001c\u001a\u00020\u001bH\u0001¢\u0006\u0004\b,\u0010)\u001aW\u00104\u001a\u00020\u00112\u0006\u0010-\u001a\u00020\u00072\f\u00100\u001a\b\u0012\u0004\u0012\u00020/0.2\f\u00101\u001a\b\u0012\u0004\u0012\u00020/0\u00042\u0012\u00102\u001a\u000e\u0012\u0004\u0012\u00020/\u0012\u0004\u0012\u00020\u00110\u00132\u0006\u00103\u001a\u00020\u00072\u0006\u0010\u0001\u001a\u00020\u0000H\u0003¢\u0006\u0004\b4\u00105\u001a\u0017\u00106\u001a\u00020\u00112\u0006\u0010\u001c\u001a\u00020\u001bH\u0001¢\u0006\u0004\b6\u0010)\u001a)\u0010:\u001a\u00020\u00112\u0006\u0010\u001c\u001a\u00020\u001b2\b\b\u0002\u00107\u001a\u00020\u00052\u0006\u00109\u001a\u000208H\u0002¢\u0006\u0004\b:\u0010;¨\u0006?²\u0006\f\u0010<\u001a\u00020\u00058\nX\u008a\u0084\u0002²\u0006\f\u0010>\u001a\u00020=8\nX\u008a\u0084\u0002"}, m122960d2 = {"Landroidx/compose/ui/Modifier;", "modifier", "Lmd0/fy;", "carsSearchCriteria", "Ln0/i1;", "", "resetForm", "", "searchFormTitle", "fullScreenMode", "supportPlayback", "collapsePlayback", "Lmd0/zl2;", "pageLocation", "Loo2/j0;", "formPaddings", "Lkotlin/Function0;", "", "onNavigationItemClick", "Lkotlin/Function1;", "Loo2/i;", "formAction", "z", "(Landroidx/compose/ui/Modifier;Lmd0/fy;Ln0/i1;Ljava/lang/String;ZZLn0/i1;Lmd0/zl2;Loo2/j0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;III)V", "Landroidx/compose/foundation/layout/f1;", "contentPadding", "searchButtonPadding", "Lpo2/a;", "viewModel", "N", "(Landroidx/compose/ui/Modifier;Landroidx/compose/foundation/layout/f1;Landroidx/compose/foundation/layout/f1;Lpo2/a;Ln0/i1;ZLandroidx/compose/runtime/a;II)V", "Ln0/d3;", "Luz2/d;", "Lv00/a$c;", "state", "isUKPOS", "Lx00/e;", "initForm", "U", "(Ln0/d3;ZZLandroidx/compose/ui/Modifier;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;II)V", "a0", "(Lpo2/a;Landroidx/compose/runtime/a;I)V", "R", "(Landroidx/compose/ui/Modifier;Lpo2/a;Landroidx/compose/runtime/a;II)V", "G", PillElement.JSON_PROPERTY_LABEL, "", "Lsb3/t;", "option", "selectedOption", "onClick", "errorMessage", "f0", "(Ljava/lang/String;Ljava/util/List;Ln0/i1;Lkotlin/jvm/functions/Function1;Ljava/lang/String;Landroidx/compose/ui/Modifier;Landroidx/compose/runtime/a;I)V", "W", "isSmallScreen", "Lfp2/l2;", "action", "i0", "(Lpo2/a;ZLfp2/l2;)V", "isFirstLaunch", "Loo2/l0;", "fullScreenComponentState", "search-tools_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: oo2.i0 */
/* loaded from: classes2.dex */
public final class C58144i0 {

    /* compiled from: CarsSearchForm.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.searchtools.forms.cars.CarsSearchFormKt$CarsSearchForm$1$1", m123675f = "CarsSearchForm.kt", m123676l = {}, m123677m = "invokeSuspend")
    /* renamed from: oo2.i0$a */
    public static final class a extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f231262d;

        /* renamed from: e */
        public final /* synthetic */ C60761a f231263e;

        /* renamed from: f */
        public final /* synthetic */ Function1<AbstractC58143i, Unit> f231264f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public a(C60761a c60761a, Function1<? super AbstractC58143i, Unit> function1, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f231263e = c60761a;
            this.f231264f = function1;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new a(this.f231263e, this.f231264f, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            C23268a.m68194g();
            if (this.f231262d != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m122984b(obj);
            this.f231263e.m189683l4(this.f231264f);
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((a) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: CarsSearchForm.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.searchtools.forms.cars.CarsSearchFormKt$CarsSearchForm$2$1", m123675f = "CarsSearchForm.kt", m123676l = {}, m123677m = "invokeSuspend")
    /* renamed from: oo2.i0$b */
    public static final class b extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f231265d;

        /* renamed from: e */
        public final /* synthetic */ C60761a f231266e;

        /* renamed from: f */
        public final /* synthetic */ boolean f231267f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(C60761a c60761a, boolean z14, Continuation<? super b> continuation) {
            super(2, continuation);
            this.f231266e = c60761a;
            this.f231267f = z14;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new b(this.f231266e, this.f231267f, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            C23268a.m68194g();
            if (this.f231265d != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m122984b(obj);
            this.f231266e.m189687o4(this.f231267f);
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((b) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: CarsSearchForm.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.searchtools.forms.cars.CarsSearchFormKt$CarsSearchForm$3$1", m123675f = "CarsSearchForm.kt", m123676l = {}, m123677m = "invokeSuspend")
    /* renamed from: oo2.i0$c */
    public static final class c extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f231268d;

        /* renamed from: e */
        public final /* synthetic */ C60761a f231269e;

        /* renamed from: f */
        public final /* synthetic */ zl2 f231270f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(C60761a c60761a, zl2 zl2Var, Continuation<? super c> continuation) {
            super(2, continuation);
            this.f231269e = c60761a;
            this.f231270f = zl2Var;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new c(this.f231269e, this.f231270f, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            C23268a.m68194g();
            if (this.f231268d != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m122984b(obj);
            this.f231269e.m189655I3().setValue(this.f231270f);
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((c) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: CarsSearchForm.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: oo2.i0$d */
    public /* synthetic */ class d extends FunctionReferenceImpl implements Function1<String, Unit> {
        public d(Object obj) {
            super(1, obj, C60761a.class, "updateDriverAge", "updateDriverAge(Ljava/lang/String;)V", 0);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(String str) {
            invoke2(str);
            return Unit.f159932a;
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(String p04) {
            Intrinsics.checkNotNullParameter(p04, "p0");
            ((C60761a) this.receiver).m189646D4(p04);
        }
    }

    /* compiled from: CarsSearchForm.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: oo2.i0$e */
    public /* synthetic */ class e {

        /* renamed from: a */
        public static final /* synthetic */ int[] f231271a;

        static {
            int[] iArr = new int[EnumC58150l0.values().length];
            try {
                iArr[EnumC58150l0.f231289d.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[EnumC58150l0.f231290e.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[EnumC58150l0.f231291f.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            f231271a = iArr;
        }
    }

    /* renamed from: A */
    public static final C60761a m181880A(InterfaceC74590v interfaceC74590v, boolean z14, Function1 function1, Resources resources, AbstractC74583o abstractC74583o, AbstractC78835a viewModel) {
        Intrinsics.checkNotNullParameter(viewModel, "$this$viewModel");
        return new C60761a(interfaceC74590v, z14, function1, resources, abstractC74583o);
    }

    /* renamed from: B */
    public static final Unit m181881B() {
        return Unit.f159932a;
    }

    /* renamed from: C */
    public static final Unit m181882C(C60761a c60761a, boolean z14, CarSearchCriteriaInput carSearchCriteriaInput, Function1 function1, CarsSearchFormFragment it) {
        Intrinsics.checkNotNullParameter(it, "it");
        c60761a.m189670X3(it, z14, carSearchCriteriaInput);
        c60761a.m189675c4().setValue(Boolean.FALSE);
        function1.invoke(AbstractC58143i.c.f231261a);
        return Unit.f159932a;
    }

    /* renamed from: D */
    public static final boolean m181883D(InterfaceC53449i1<Boolean> interfaceC53449i1) {
        return interfaceC53449i1.getValue().booleanValue();
    }

    /* renamed from: E */
    public static final Unit m181884E(Modifier modifier, CarSearchCriteriaInput carSearchCriteriaInput, InterfaceC53449i1 interfaceC53449i1, String str, boolean z14, boolean z15, InterfaceC53449i1 interfaceC53449i12, zl2 zl2Var, CarsSearchFormPaddings c58146j0, Function0 function0, Function1 function1, int i14, int i15, int i16, InterfaceC3048a interfaceC3048a, int i17) {
        m181940z(modifier, carSearchCriteriaInput, interfaceC53449i1, str, z14, z15, interfaceC53449i12, zl2Var, c58146j0, function0, function1, interfaceC3048a, C53512x1.m167679a(i14 | 1), C53512x1.m167679a(i15), i16);
        return Unit.f159932a;
    }

    /* renamed from: F */
    public static final Unit m181885F(InterfaceC77038w semantics) {
        Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
        C77036u.m241678a(semantics, true);
        return Unit.f159932a;
    }

    /* renamed from: G */
    public static final void m181886G(@NotNull final C60761a viewModel, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        String label;
        final C60761a c60761a;
        String label2;
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(470654301);
        if ((i14 & 6) == 0) {
            i15 = i14 | (interfaceC3048aMo12172C.mo12203Q(viewModel) ? 4 : 2);
        } else {
            i15 = i14;
        }
        if ((i15 & 3) == 2 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            c60761a = viewModel;
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(470654301, i15, -1, "com.eg.shareduicomponents.searchtools.forms.cars.CarsSearchFormContent (CarsSearchForm.kt:347)");
            }
            interfaceC3048aMo12172C.mo12271u(-1648339999);
            boolean zMo12203Q = interfaceC3048aMo12172C.mo12203Q(viewModel);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function0() { // from class: oo2.o
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return C58144i0.m181887H(viewModel);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            Function0 function0 = (Function0) objMo12199O;
            interfaceC3048aMo12172C.mo12262r();
            EgdsSearchFormLocationField value = viewModel.m189657K3().getValue();
            String strM189656J3 = viewModel.m189667U3().getValue().booleanValue() ? viewModel.m189656J3() : "";
            Modifier.Companion companion = Modifier.INSTANCE;
            C18518c c18518c = C18518c.f60317a;
            int i16 = C18518c.f60318b;
            C90407h.m82683d(function0, value, strM189656J3, C3519q2.m15206a(C1998d1.m7352o(companion, 0.0f, 0.0f, 0.0f, c18518c.m48461s5(interfaceC3048aMo12172C, i16), 7, null), "CarsPickUpLocationField"), false, false, interfaceC3048aMo12172C, 24576, 32);
            String strM189658L3 = viewModel.m189658L3();
            boolean z14 = strM189658L3 != null && StringsKt.m130339n0(strM189658L3);
            interfaceC3048aMo12172C.mo12271u(-1648319038);
            boolean zMo12203Q2 = interfaceC3048aMo12172C.mo12203Q(viewModel);
            Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
            if (zMo12203Q2 || objMo12199O2 == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O2 = new Function0() { // from class: oo2.p
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return C58144i0.m181888I(viewModel);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O2);
            }
            interfaceC3048aMo12172C.mo12262r();
            int i17 = i15;
            C90407h.m82683d((Function0) objMo12199O2, viewModel.m189708z3().getValue(), "", C3519q2.m15206a(C1998d1.m7352o(companion, 0.0f, c18518c.m48120B5(interfaceC3048aMo12172C, i16), 0.0f, c18518c.m48461s5(interfaceC3048aMo12172C, i16), 5, null), "CarsDropOffLocationField"), !z14, z14, interfaceC3048aMo12172C, 384, 0);
            interfaceC3048aMo12172C.mo12271u(-1648299885);
            boolean zMo12203Q3 = interfaceC3048aMo12172C.mo12203Q(viewModel);
            Object objMo12199O3 = interfaceC3048aMo12172C.mo12199O();
            if (zMo12203Q3 || objMo12199O3 == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O3 = new Function0() { // from class: oo2.q
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return C58144i0.m181889J(viewModel);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O3);
            }
            interfaceC3048aMo12172C.mo12262r();
            C90449p.m232852g((Function0) objMo12199O3, viewModel.m189694s3().getValue(), viewModel.m189696t3(), viewModel.m189667U3().getValue().booleanValue(), C3519q2.m15206a(C1998d1.m7352o(C2043r1.m7573h(companion, 0.0f, 1, null), 0.0f, c18518c.m48120B5(interfaceC3048aMo12172C, i16), 0.0f, c18518c.m48461s5(interfaceC3048aMo12172C, i16), 5, null), "DatePickerField"), null, null, null, null, false, interfaceC3048aMo12172C, 0, 992);
            interfaceC3048aMo12172C = interfaceC3048aMo12172C;
            Modifier modifierM7352o = C1998d1.m7352o(companion, 0.0f, c18518c.m48120B5(interfaceC3048aMo12172C, i16), 0.0f, 0.0f, 13, null);
            InterfaceC3321k0 interfaceC3321k0M7537b = C2032n1.m7537b(C2008g.f10113a.m7434o(c18518c.m48120B5(interfaceC3048aMo12172C, i16)), InterfaceC3070c.INSTANCE.m12809l(), interfaceC3048aMo12172C, 0);
            int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048aMo12172C, modifierM7352o);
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
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7537b, companion2.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion2.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion2.m14358b();
            if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
            }
            C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion2.m14362f());
            C2038p1 c2038p1 = C2038p1.f10238a;
            EgdsBasicSelect value2 = viewModel.m189660N3().getValue();
            if (value2 == null || (label = value2.getLabel()) == null) {
                label = "Pick-up time";
            }
            List<Option> listM189661O3 = viewModel.m189661O3();
            InterfaceC53449i1<Option> interfaceC53449i1M189659M3 = viewModel.m189659M3();
            interfaceC3048aMo12172C.mo12271u(-445065582);
            c60761a = viewModel;
            boolean zMo12203Q4 = interfaceC3048aMo12172C.mo12203Q(c60761a);
            Object objMo12199O4 = interfaceC3048aMo12172C.mo12199O();
            if (zMo12203Q4 || objMo12199O4 == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O4 = new Function1() { // from class: oo2.r
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C58144i0.m181890K(c60761a, (Option) obj);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O4);
            }
            interfaceC3048aMo12172C.mo12262r();
            m181917f0(label, listM189661O3, interfaceC53449i1M189659M3, (Function1) objMo12199O4, "", InterfaceC2035o1.m7538e(c2038p1, C2043r1.m7573h(companion, 0.0f, 1, null), 1.0f, false, 2, null), interfaceC3048aMo12172C, 24576);
            EgdsBasicSelect value3 = c60761a.m189643C3().getValue();
            if (value3 == null || (label2 = value3.getLabel()) == null) {
                label2 = "Drop-off time";
            }
            List<Option> listM189645D3 = c60761a.m189645D3();
            InterfaceC53449i1<Option> interfaceC53449i1M189639A3 = c60761a.m189639A3();
            interfaceC3048aMo12172C.mo12271u(-445048844);
            boolean zMo12203Q5 = interfaceC3048aMo12172C.mo12203Q(c60761a);
            Object objMo12199O5 = interfaceC3048aMo12172C.mo12199O();
            if (zMo12203Q5 || objMo12199O5 == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O5 = new Function1() { // from class: oo2.s
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C58144i0.m181891L(c60761a, (Option) obj);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O5);
            }
            Function1 function1 = (Function1) objMo12199O5;
            interfaceC3048aMo12172C.mo12262r();
            m181917f0(label2, listM189645D3, interfaceC53449i1M189639A3, function1, c60761a.m189667U3().getValue().booleanValue() ? c60761a.m189641B3() : "", InterfaceC2035o1.m7538e(c2038p1, C2043r1.m7573h(companion, 0.0f, 1, null), 1.0f, false, 2, null), interfaceC3048aMo12172C, 0);
            interfaceC3048aMo12172C.mo12244l();
            if (c60761a.m189702w3() != null) {
                C2049t1.m7612a(C2043r1.m7574i(companion, c18518c.m48144E5(interfaceC3048aMo12172C, i16)), interfaceC3048aMo12172C, 0);
                m181902W(c60761a, interfaceC3048aMo12172C, i17 & 14);
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: oo2.t
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C58144i0.m181892M(c60761a, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: H */
    public static final Unit m181887H(C60761a c60761a) {
        c60761a.m189682k4(EnumC58150l0.f231289d);
        c60761a.m189701v4();
        return Unit.f159932a;
    }

    /* renamed from: I */
    public static final Unit m181888I(C60761a c60761a) {
        c60761a.m189682k4(EnumC58150l0.f231290e);
        c60761a.m189701v4();
        return Unit.f159932a;
    }

    /* renamed from: J */
    public static final Unit m181889J(C60761a c60761a) {
        c60761a.m189682k4(EnumC58150l0.f231291f);
        return Unit.f159932a;
    }

    /* renamed from: K */
    public static final Unit m181890K(C60761a c60761a, Option it) {
        Intrinsics.checkNotNullParameter(it, "it");
        c60761a.m189703w4();
        c60761a.m189650F4(it);
        c60761a.m189679h4();
        return Unit.f159932a;
    }

    /* renamed from: L */
    public static final Unit m181891L(C60761a c60761a, Option it) {
        Intrinsics.checkNotNullParameter(it, "it");
        c60761a.m189695s4();
        c60761a.m189648E4(it);
        c60761a.m189679h4();
        return Unit.f159932a;
    }

    /* renamed from: M */
    public static final Unit m181892M(C60761a c60761a, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m181886G(c60761a, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:104:0x01a8  */
    /* JADX WARN: Removed duplicated region for block: B:107:0x01c5  */
    /* JADX WARN: Removed duplicated region for block: B:108:0x01e5  */
    /* JADX WARN: Removed duplicated region for block: B:120:0x0289  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x0106  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x011e  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x0138  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x016b  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x0177  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x017b  */
    /* renamed from: N */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m181893N(androidx.compose.p019ui.Modifier r30, @org.jetbrains.annotations.NotNull final androidx.compose.foundation.layout.InterfaceC2006f1 r31, @org.jetbrains.annotations.NotNull final androidx.compose.foundation.layout.InterfaceC2006f1 r32, @org.jetbrains.annotations.NotNull po2.C60761a r33, kotlin.InterfaceC53449i1<java.lang.Boolean> r34, final boolean r35, androidx.compose.runtime.InterfaceC3048a r36, final int r37, final int r38) {
        /*
            Method dump skipped, instructions count: 674
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: oo2.C58144i0.m181893N(androidx.compose.ui.Modifier, androidx.compose.foundation.layout.f1, androidx.compose.foundation.layout.f1, po2.a, n0.i1, boolean, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: O */
    public static final EnumC58150l0 m181894O(InterfaceC53449i1<EnumC58150l0> interfaceC53449i1) {
        return interfaceC53449i1.getValue();
    }

    /* renamed from: P */
    public static final Unit m181895P(C60761a c60761a) {
        c60761a.m189709z4();
        c60761a.m189680i4();
        return Unit.f159932a;
    }

    /* renamed from: Q */
    public static final Unit m181896Q(Modifier modifier, InterfaceC2006f1 interfaceC2006f1, InterfaceC2006f1 interfaceC2006f12, C60761a c60761a, InterfaceC53449i1 interfaceC53449i1, boolean z14, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m181893N(modifier, interfaceC2006f1, interfaceC2006f12, c60761a, interfaceC53449i1, z14, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: R */
    public static final void m181897R(final Modifier modifier, final C60761a c60761a, InterfaceC3048a interfaceC3048a, final int i14, final int i15) {
        int i16;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-2013407180);
        int i17 = i15 & 1;
        if (i17 != 0) {
            i16 = i14 | 6;
        } else if ((i14 & 6) == 0) {
            i16 = (interfaceC3048aMo12172C.mo12268t(modifier) ? 4 : 2) | i14;
        } else {
            i16 = i14;
        }
        if ((i15 & 2) != 0) {
            i16 |= 48;
        } else if ((i14 & 48) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12203Q(c60761a) ? 32 : 16;
        }
        int i18 = i16;
        if ((i18 & 19) == 18 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (i17 != 0) {
                modifier = Modifier.INSTANCE;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-2013407180, i18, -1, "com.eg.shareduicomponents.searchtools.forms.cars.CarsSearchFormMain (CarsSearchForm.kt:315)");
            }
            InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(C2008g.f10113a.m7427h(), InterfaceC3070c.INSTANCE.m12808k(), interfaceC3048aMo12172C, 0);
            int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048aMo12172C, modifier);
            InterfaceC3377c.Companion companion = InterfaceC3377c.INSTANCE;
            Function0<InterfaceC3377c> function0M14357a = companion.m14357a();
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
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7539a, companion.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion.m14358b();
            if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
            }
            C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion.m14362f());
            C2044s c2044s = C2044s.f10280a;
            InterfaceC53449i1<Boolean> interfaceC53449i1M189667U3 = c60761a.m189667U3();
            String strM189647E3 = c60761a.m189647E3();
            C18518c c18518c = C18518c.f60317a;
            int i19 = C18518c.f60318b;
            InterfaceC2006f1 interfaceC2006f1M7341d = C1998d1.m7341d(c18518c.m48461s5(interfaceC3048aMo12172C, i19), c18518c.m48461s5(interfaceC3048aMo12172C, i19), c18518c.m48461s5(interfaceC3048aMo12172C, i19), c18518c.m48120B5(interfaceC3048aMo12172C, i19));
            interfaceC3048aMo12172C.mo12271u(266851665);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            InterfaceC3048a.Companion companion2 = InterfaceC3048a.INSTANCE;
            if (objMo12199O == companion2.m12453a()) {
                objMo12199O = new C3143y();
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            C3143y c3143y = (C3143y) objMo12199O;
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048aMo12172C.mo12271u(266854393);
            boolean zMo12203Q = interfaceC3048aMo12172C.mo12203Q(c60761a);
            Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
            if (zMo12203Q || objMo12199O2 == companion2.m12453a()) {
                objMo12199O2 = new Function0() { // from class: oo2.m
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return C58144i0.m181898S(c60761a);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O2);
            }
            interfaceC3048aMo12172C.mo12262r();
            C25398c.m75322d(interfaceC53449i1M189667U3, strM189647E3, c3143y, null, interfaceC2006f1M7341d, (Function0) objMo12199O2, interfaceC3048aMo12172C, 384, 8);
            m181886G(c60761a, interfaceC3048aMo12172C, (i18 >> 3) & 14);
            interfaceC3048aMo12172C.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: oo2.n
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C58144i0.m181899T(modifier, c60761a, i14, i15, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: S */
    public static final Unit m181898S(C60761a c60761a) {
        c60761a.m189640A4();
        return Unit.f159932a;
    }

    /* renamed from: T */
    public static final Unit m181899T(Modifier modifier, C60761a c60761a, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m181897R(modifier, c60761a, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:46:0x0084  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0087  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x009d  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x009f  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x00c4  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x00c6  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x00ca  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x00d1  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x00e1  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x00fb  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x013f  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x0149  */
    /* JADX WARN: Removed duplicated region for block: B:99:? A[RETURN, SYNTHETIC] */
    /* renamed from: U */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m181900U(@org.jetbrains.annotations.NotNull final kotlin.InterfaceC53426d3<? extends uz2.AbstractC76863d<v00.CarSearchFormQuery.Data>> r14, final boolean r15, final boolean r16, androidx.compose.p019ui.Modifier r17, @org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function1<? super oo2.AbstractC58143i, kotlin.Unit> r18, @org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function1<? super x00.CarsSearchFormFragment, kotlin.Unit> r19, androidx.compose.runtime.InterfaceC3048a r20, final int r21, final int r22) {
        /*
            Method dump skipped, instructions count: 348
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: oo2.C58144i0.m181900U(n0.d3, boolean, boolean, androidx.compose.ui.Modifier, kotlin.jvm.functions.Function1, kotlin.jvm.functions.Function1, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: V */
    public static final Unit m181901V(InterfaceC53426d3 interfaceC53426d3, boolean z14, boolean z15, Modifier modifier, Function1 function1, Function1 function12, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m181900U(interfaceC53426d3, z14, z15, modifier, function1, function12, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: W */
    public static final void m181902W(@NotNull final C60761a viewModel, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        Boolean required;
        EGDSBasicCheckBoxFragment.Label label;
        CarSearchFormDriverAgeCheckFragment.DriverAge driverAge;
        CarSearchFormDriverAgeCheckFragment.DriverAgeRequired driverAgeRequired;
        EGDSCheckBoxFragment eGDSCheckBoxFragment;
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(618102654);
        if ((i14 & 6) == 0) {
            i15 = i14 | (interfaceC3048aMo12172C.mo12203Q(viewModel) ? 4 : 2);
        } else {
            i15 = i14;
        }
        if ((i15 & 3) == 2 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(618102654, i15, -1, "com.eg.shareduicomponents.searchtools.forms.cars.DriverAgeCheck (CarsSearchForm.kt:473)");
            }
            CarSearchFormDriverAgeCheckFragment carSearchFormDriverAgeCheckFragmentM189702w3 = viewModel.m189702w3();
            EGDSBasicCheckBoxFragment eGDSBasicCheckBoxFragment = (carSearchFormDriverAgeCheckFragmentM189702w3 == null || (driverAgeRequired = carSearchFormDriverAgeCheckFragmentM189702w3.getDriverAgeRequired()) == null || (eGDSCheckBoxFragment = driverAgeRequired.getEGDSCheckBoxFragment()) == null) ? null : eGDSCheckBoxFragment.getEGDSBasicCheckBoxFragment();
            CarSearchFormDriverAgeCheckFragment carSearchFormDriverAgeCheckFragmentM189702w32 = viewModel.m189702w3();
            EGDSNumberInputFieldFragment eGDSNumberInputFieldFragment = (carSearchFormDriverAgeCheckFragmentM189702w32 == null || (driverAge = carSearchFormDriverAgeCheckFragmentM189702w32.getDriverAge()) == null) ? null : driverAge.getEGDSNumberInputFieldFragment();
            interfaceC3048aMo12172C.mo12271u(-1623864909);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            InterfaceC3048a.Companion companion = InterfaceC3048a.INSTANCE;
            if (objMo12199O == companion.m12453a()) {
                objMo12199O = viewModel.m189704x3();
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            InterfaceC53449i1 interfaceC53449i1 = (InterfaceC53449i1) objMo12199O;
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048aMo12172C.mo12271u(-1623863002);
            Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
            if (objMo12199O2 == companion.m12453a()) {
                objMo12199O2 = viewModel.m189698u3();
                interfaceC3048aMo12172C.mo12187I(objMo12199O2);
            }
            InterfaceC53449i1 interfaceC53449i12 = (InterfaceC53449i1) objMo12199O2;
            interfaceC3048aMo12172C.mo12262r();
            String text = (eGDSBasicCheckBoxFragment == null || (label = eGDSBasicCheckBoxFragment.getLabel()) == null) ? null : label.getText();
            String strM189700v3 = "";
            if (text == null) {
                text = "";
            }
            Modifier.Companion companion2 = Modifier.INSTANCE;
            C18518c c18518c = C18518c.f60317a;
            int i16 = C18518c.f60318b;
            Modifier modifierM7350m = C1998d1.m7350m(companion2, 0.0f, c18518c.m48112A5(interfaceC3048aMo12172C, i16), 1, null);
            boolean enabled = eGDSBasicCheckBoxFragment != null ? eGDSBasicCheckBoxFragment.getEnabled() : true;
            boolean required2 = eGDSBasicCheckBoxFragment != null ? eGDSBasicCheckBoxFragment.getRequired() : false;
            String description = eGDSBasicCheckBoxFragment != null ? eGDSBasicCheckBoxFragment.getDescription() : null;
            if (description == null) {
                description = "";
            }
            interfaceC3048aMo12172C.mo12271u(-1623850807);
            boolean zMo12203Q = interfaceC3048aMo12172C.mo12203Q(viewModel);
            Object objMo12199O3 = interfaceC3048aMo12172C.mo12199O();
            if (zMo12203Q || objMo12199O3 == companion.m12453a()) {
                objMo12199O3 = new Function1() { // from class: oo2.v
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C58144i0.m181903X(viewModel, (EnumC78664a) obj);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O3);
            }
            interfaceC3048aMo12172C.mo12262r();
            C18448p.m46205g(text, modifierM7350m, interfaceC53449i1, enabled, required2, null, description, null, (Function1) objMo12199O3, null, interfaceC3048aMo12172C, 384, 672);
            String label2 = eGDSNumberInputFieldFragment != null ? eGDSNumberInputFieldFragment.getLabel() : null;
            if (label2 == null) {
                label2 = "";
            }
            Modifier modifierM15206a = C3519q2.m15206a(C1998d1.m7352o(companion2, 0.0f, c18518c.m48120B5(interfaceC3048aMo12172C, i16), 0.0f, 0.0f, 13, null), "DriverAgeCheck");
            EnumC68191p enumC68191p = EnumC68191p.f272823k;
            Integer num = (Integer) interfaceC53449i12.getValue();
            String string = num != null ? num.toString() : null;
            Object value = interfaceC53449i1.getValue();
            EnumC78664a enumC78664a = EnumC78664a.On;
            boolean z14 = value == enumC78664a;
            boolean zBooleanValue = (eGDSNumberInputFieldFragment == null || (required = eGDSNumberInputFieldFragment.getRequired()) == null) ? true : required.booleanValue();
            interfaceC3048aMo12172C.mo12271u(-1623835840);
            boolean zMo12203Q2 = interfaceC3048aMo12172C.mo12203Q(viewModel);
            Object objMo12199O4 = interfaceC3048aMo12172C.mo12199O();
            if (zMo12203Q2 || objMo12199O4 == companion.m12453a()) {
                objMo12199O4 = new d(viewModel);
                interfaceC3048aMo12172C.mo12187I(objMo12199O4);
            }
            KFunction kFunction = (KFunction) objMo12199O4;
            interfaceC3048aMo12172C.mo12262r();
            if (interfaceC53449i1.getValue() == enumC78664a && viewModel.m189667U3().getValue().booleanValue()) {
                strM189700v3 = viewModel.m189700v3();
            }
            interfaceC3048aMo12172C.mo12271u(-1623827735);
            boolean zMo12203Q3 = interfaceC3048aMo12172C.mo12203Q(viewModel);
            Object objMo12199O5 = interfaceC3048aMo12172C.mo12199O();
            if (zMo12203Q3 || objMo12199O5 == companion.m12453a()) {
                objMo12199O5 = new Function1() { // from class: oo2.w
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C58144i0.m181904Y(viewModel, (InterfaceC2642u) obj);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O5);
            }
            interfaceC3048aMo12172C.mo12262r();
            C75356c.m236281d(label2, modifierM15206a, enumC68191p, string, null, strM189700v3, null, null, null, z14, zBooleanValue, false, 0, new C2644v((Function1) objMo12199O5, null, null, null, null, null, 62, null), null, null, null, (Function1) kFunction, interfaceC3048aMo12172C, 384, 0, 121296);
            interfaceC3048aMo12172C = interfaceC3048aMo12172C;
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: oo2.x
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C58144i0.m181905Z(viewModel, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: X */
    public static final Unit m181903X(C60761a c60761a, EnumC78664a it) {
        Intrinsics.checkNotNullParameter(it, "it");
        c60761a.m189679h4();
        return Unit.f159932a;
    }

    /* renamed from: Y */
    public static final Unit m181904Y(C60761a c60761a, InterfaceC2642u KeyboardActions) {
        Intrinsics.checkNotNullParameter(KeyboardActions, "$this$KeyboardActions");
        c60761a.m189679h4();
        return Unit.f159932a;
    }

    /* renamed from: Z */
    public static final Unit m181905Z(C60761a c60761a, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m181902W(c60761a, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: a0 */
    public static final void m181907a0(@NotNull final C60761a viewModel, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        InterfaceC3048a interfaceC3048a2;
        EgdsSearchFormDatePickerField.Action action;
        EGDSOpenDatePickerActionFragment eGDSOpenDatePickerActionFragment;
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-719695127);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(viewModel) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i15 & 3) == 2 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            interfaceC3048a2 = interfaceC3048aMo12172C;
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-719695127, i15, -1, "com.eg.shareduicomponents.searchtools.forms.cars.FullScreenComponent (CarsSearchForm.kt:258)");
            }
            EGDSOpenDatePickerActionFragment.DatePicker datePicker = null;
            Modifier modifierM15206a = C3519q2.m15206a(C2043r1.m7573h(Modifier.INSTANCE, 0.0f, 1, null), "FullScreenComponent");
            InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(C2008g.f10113a.m7427h(), InterfaceC3070c.INSTANCE.m12808k(), interfaceC3048aMo12172C, 0);
            int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048aMo12172C, modifierM15206a);
            InterfaceC3377c.Companion companion = InterfaceC3377c.INSTANCE;
            Function0<InterfaceC3377c> function0M14357a = companion.m14357a();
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
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7539a, companion.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion.m14358b();
            if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
            }
            C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion.m14362f());
            C2044s c2044s = C2044s.f10280a;
            int i16 = e.f231271a[viewModel.m189649F3().getValue().ordinal()];
            if (i16 == 1 || i16 == 2) {
                interfaceC3048aMo12172C.mo12271u(-202063759);
                final boolean zM238297j = C76118a.m238297j(interfaceC3048aMo12172C, 0);
                TypeaheadData c27771m2M189669W3 = viewModel.m189669W3(C66892f0.m209675E(interfaceC3048aMo12172C, 0));
                zl2 value = viewModel.m189655I3().getValue();
                boolean z14 = viewModel.m189649F3().getValue() == EnumC58150l0.f231290e;
                interfaceC3048aMo12172C.mo12271u(-1253440332);
                boolean zMo12203Q = interfaceC3048aMo12172C.mo12203Q(viewModel) | interfaceC3048aMo12172C.mo12274v(zM238297j);
                Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
                if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O = new Function1() { // from class: oo2.g0
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return C58144i0.m181909b0(viewModel, zM238297j, (AbstractC27767l2) obj);
                        }
                    };
                    interfaceC3048aMo12172C.mo12187I(objMo12199O);
                }
                interfaceC3048aMo12172C.mo12262r();
                C27721a0.m82643o(null, (Function1) objMo12199O, c27771m2M189669W3, false, z14, value, interfaceC3048aMo12172C, 0, 9);
                interfaceC3048a2 = interfaceC3048aMo12172C;
                interfaceC3048a2.mo12262r();
            } else {
                if (i16 != 3) {
                    interfaceC3048aMo12172C.mo12271u(-200343724);
                    interfaceC3048aMo12172C.mo12262r();
                } else {
                    interfaceC3048aMo12172C.mo12271u(-201327571);
                    EgdsSearchFormDatePickerField value2 = viewModel.m189694s3().getValue();
                    if (value2 != null && (action = value2.getAction()) != null && (eGDSOpenDatePickerActionFragment = action.getEGDSOpenDatePickerActionFragment()) != null) {
                        datePicker = eGDSOpenDatePickerActionFragment.getDatePicker();
                    }
                    EGDSOpenDatePickerActionFragment.DatePicker datePicker2 = datePicker;
                    if (datePicker2 != null) {
                        DatePickerData datePickerData = new DatePickerData(datePicker2, null, null, 6, null);
                        interfaceC3048aMo12172C.mo12271u(-1950387127);
                        boolean zMo12203Q2 = interfaceC3048aMo12172C.mo12203Q(viewModel);
                        Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
                        if (zMo12203Q2 || objMo12199O2 == InterfaceC3048a.INSTANCE.m12453a()) {
                            objMo12199O2 = new Function0() { // from class: oo2.h0
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return C58144i0.m181911c0(viewModel);
                                }
                            };
                            interfaceC3048aMo12172C.mo12187I(objMo12199O2);
                        }
                        Function0 function0 = (Function0) objMo12199O2;
                        interfaceC3048aMo12172C.mo12262r();
                        interfaceC3048aMo12172C.mo12271u(-1950383016);
                        boolean zMo12203Q3 = interfaceC3048aMo12172C.mo12203Q(viewModel);
                        Object objMo12199O3 = interfaceC3048aMo12172C.mo12199O();
                        if (zMo12203Q3 || objMo12199O3 == InterfaceC3048a.INSTANCE.m12453a()) {
                            objMo12199O3 = new Function3() { // from class: oo2.k
                                @Override // kotlin.jvm.functions.Function3
                                public final Object invoke(Object obj, Object obj2, Object obj3) {
                                    return C58144i0.m181913d0(viewModel, (String) obj, (String) obj2, (DatePickerData) obj3);
                                }
                            };
                            interfaceC3048aMo12172C.mo12187I(objMo12199O3);
                        }
                        interfaceC3048aMo12172C.mo12262r();
                        C85857x.m269490F(null, datePickerData, null, function0, false, false, false, null, (Function3) objMo12199O3, null, false, false, null, interfaceC3048aMo12172C, 0, 0, 7925);
                        interfaceC3048aMo12172C = interfaceC3048aMo12172C;
                        Unit unit = Unit.f159932a;
                    }
                    interfaceC3048aMo12172C.mo12262r();
                }
                interfaceC3048a2 = interfaceC3048aMo12172C;
            }
            interfaceC3048a2.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048a2.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: oo2.l
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C58144i0.m181915e0(viewModel, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: b0 */
    public static final Unit m181909b0(C60761a c60761a, boolean z14, AbstractC27767l2 it) {
        Intrinsics.checkNotNullParameter(it, "it");
        m181923i0(c60761a, z14, it);
        return Unit.f159932a;
    }

    /* renamed from: c0 */
    public static final Unit m181911c0(C60761a c60761a) {
        c60761a.m189682k4(EnumC58150l0.f231292g);
        return Unit.f159932a;
    }

    /* renamed from: d0 */
    public static final Unit m181913d0(C60761a c60761a, String str, String str2, DatePickerData datePickerData) {
        Intrinsics.checkNotNullParameter(datePickerData, "datePickerData");
        EGDSOpenDatePickerActionFragment.DatePicker picker = datePickerData.getPicker();
        if (picker != null) {
            c60761a.m189644C4(picker);
            c60761a.m189679h4();
        }
        if (!c60761a.m189674b4()) {
            c60761a.m189682k4(EnumC58150l0.f231292g);
        }
        return Unit.f159932a;
    }

    /* renamed from: e0 */
    public static final Unit m181915e0(C60761a c60761a, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m181907a0(c60761a, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: f0 */
    public static final void m181917f0(final String str, final List<Option> list, final InterfaceC53449i1<Option> interfaceC53449i1, final Function1<? super Option, Unit> function1, final String str2, final Modifier modifier, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(1799435023);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12268t(str) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(list) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(interfaceC53449i1) ? 256 : 128;
        }
        if ((i14 & 3072) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(function1) ? 2048 : 1024;
        }
        if ((i14 & 24576) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(str2) ? Http2.INITIAL_MAX_FRAME_SIZE : Segment.SIZE;
        }
        if ((196608 & i14) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(modifier) ? 131072 : 65536;
        }
        if ((74899 & i15) == 74898 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(1799435023, i15, -1, "com.eg.shareduicomponents.searchtools.forms.cars.TimeSelector (CarsSearchForm.kt:447)");
            }
            interfaceC3048aMo12172C.mo12271u(-1825602436);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            InterfaceC3048a.Companion companion = InterfaceC3048a.INSTANCE;
            if (objMo12199O == companion.m12453a()) {
                interfaceC3048aMo12172C.mo12187I(interfaceC53449i1);
                objMo12199O = interfaceC53449i1;
            }
            final InterfaceC53449i1 interfaceC53449i12 = (InterfaceC53449i1) objMo12199O;
            interfaceC3048aMo12172C.mo12262r();
            Integer numValueOf = Integer.valueOf(list.indexOf(interfaceC53449i12.getValue()));
            if (numValueOf.intValue() < 0) {
                numValueOf = null;
            }
            LazyListState lazyListStateM7737c = C2079a0.m7737c(numValueOf != null ? numValueOf.intValue() : 0, 0, interfaceC3048aMo12172C, 0, 2);
            interfaceC3048aMo12172C.mo12271u(-1825591645);
            Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
            if (objMo12199O2 == companion.m12453a()) {
                objMo12199O2 = C53513x2.m167685f(Boolean.FALSE, null, 2, null);
                interfaceC3048aMo12172C.mo12187I(objMo12199O2);
            }
            InterfaceC53449i1 interfaceC53449i13 = (InterfaceC53449i1) objMo12199O2;
            interfaceC3048aMo12172C.mo12262r();
            Option option = (Option) interfaceC53449i12.getValue();
            Modifier modifierM7574i = C2043r1.m7574i(Modifier.INSTANCE, C18518c.f60317a.m48380i4(interfaceC3048aMo12172C, C18518c.f60318b));
            interfaceC3048aMo12172C.mo12271u(-1825594676);
            boolean z14 = (i15 & 7168) == 2048;
            Object objMo12199O3 = interfaceC3048aMo12172C.mo12199O();
            if (z14 || objMo12199O3 == companion.m12453a()) {
                objMo12199O3 = new Function1() { // from class: oo2.y
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C58144i0.m181919g0(interfaceC53449i12, function1, (Option) obj);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O3);
            }
            interfaceC3048aMo12172C.mo12262r();
            int i16 = i15 >> 3;
            C75354a.m236217a(list, option, (Function1) objMo12199O3, interfaceC53449i13, modifier, modifierM7574i, null, str, null, null, false, str2, false, false, lazyListStateM7737c, interfaceC3048aMo12172C, (i16 & 57344) | (i16 & 14) | 3072 | ((i15 << 21) & 29360128), ((i15 >> 9) & 112) | 6, 13120);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: oo2.z
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C58144i0.m181921h0(str, list, interfaceC53449i1, function1, str2, modifier, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: g0 */
    public static final Unit m181919g0(InterfaceC53449i1 interfaceC53449i1, Function1 function1, Option it) {
        Intrinsics.checkNotNullParameter(it, "it");
        interfaceC53449i1.setValue(it);
        function1.invoke(it);
        return Unit.f159932a;
    }

    /* renamed from: h0 */
    public static final Unit m181921h0(String str, List list, InterfaceC53449i1 interfaceC53449i1, Function1 function1, String str2, Modifier modifier, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m181917f0(str, list, interfaceC53449i1, function1, str2, modifier, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: i0 */
    public static final void m181923i0(C60761a c60761a, boolean z14, AbstractC27767l2 abstractC27767l2) {
        if (abstractC27767l2 instanceof AbstractC27767l2.a) {
            c60761a.m189654H4(((AbstractC27767l2.a) abstractC27767l2).getSelectedSuggestions());
            c60761a.m189697t4();
            c60761a.m189699u4();
            if (!c60761a.m189674b4() || !z14) {
                c60761a.m189682k4(EnumC58150l0.f231292g);
            }
            c60761a.m189679h4();
            return;
        }
        if (!(abstractC27767l2 instanceof AbstractC27767l2.d)) {
            c60761a.m189699u4();
            c60761a.m189682k4(EnumC58150l0.f231292g);
            return;
        }
        if (((AbstractC27767l2.d) abstractC27767l2).getIsQueryEmpty()) {
            c60761a.m189654H4(null);
            c60761a.m189679h4();
        }
        c60761a.m189697t4();
        c60761a.m189699u4();
        c60761a.m189682k4(EnumC58150l0.f231292g);
    }

    /* JADX WARN: Removed duplicated region for block: B:100:0x011d  */
    /* JADX WARN: Removed duplicated region for block: B:102:0x0124  */
    /* JADX WARN: Removed duplicated region for block: B:111:0x013d  */
    /* JADX WARN: Removed duplicated region for block: B:112:0x0140  */
    /* JADX WARN: Removed duplicated region for block: B:122:0x015e  */
    /* JADX WARN: Removed duplicated region for block: B:128:0x017c  */
    /* JADX WARN: Removed duplicated region for block: B:143:0x01b7  */
    /* JADX WARN: Removed duplicated region for block: B:144:0x01b9  */
    /* JADX WARN: Removed duplicated region for block: B:145:0x01bc  */
    /* JADX WARN: Removed duplicated region for block: B:147:0x01bf  */
    /* JADX WARN: Removed duplicated region for block: B:150:0x01c4  */
    /* JADX WARN: Removed duplicated region for block: B:151:0x01cf  */
    /* JADX WARN: Removed duplicated region for block: B:153:0x01d2  */
    /* JADX WARN: Removed duplicated region for block: B:154:0x01d5  */
    /* JADX WARN: Removed duplicated region for block: B:156:0x01d8  */
    /* JADX WARN: Removed duplicated region for block: B:158:0x01db  */
    /* JADX WARN: Removed duplicated region for block: B:159:0x01dd  */
    /* JADX WARN: Removed duplicated region for block: B:162:0x01e3  */
    /* JADX WARN: Removed duplicated region for block: B:164:0x01ef  */
    /* JADX WARN: Removed duplicated region for block: B:165:0x01f2  */
    /* JADX WARN: Removed duplicated region for block: B:168:0x01f8  */
    /* JADX WARN: Removed duplicated region for block: B:173:0x0224  */
    /* JADX WARN: Removed duplicated region for block: B:175:0x0228  */
    /* JADX WARN: Removed duplicated region for block: B:176:0x0235  */
    /* JADX WARN: Removed duplicated region for block: B:179:0x024a  */
    /* JADX WARN: Removed duplicated region for block: B:182:0x0261  */
    /* JADX WARN: Removed duplicated region for block: B:199:0x02ec  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0051  */
    /* JADX WARN: Removed duplicated region for block: B:289:0x0603  */
    /* JADX WARN: Removed duplicated region for block: B:291:0x0614  */
    /* JADX WARN: Removed duplicated region for block: B:293:0x061c  */
    /* JADX WARN: Removed duplicated region for block: B:295:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0066  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x006c  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0071  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0087  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x008c  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x00a5  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x00aa  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x00c3  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x00d7  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x00e1  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x00e6  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x00ff  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x0115  */
    /* renamed from: z */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m181940z(androidx.compose.p019ui.Modifier r29, md0.CarSearchCriteriaInput r30, kotlin.InterfaceC53449i1<java.lang.Boolean> r31, java.lang.String r32, boolean r33, boolean r34, kotlin.InterfaceC53449i1<java.lang.Boolean> r35, md0.zl2 r36, oo2.CarsSearchFormPaddings r37, kotlin.jvm.functions.Function0<kotlin.Unit> r38, @org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function1<? super oo2.AbstractC58143i, kotlin.Unit> r39, androidx.compose.runtime.InterfaceC3048a r40, final int r41, final int r42, final int r43) {
        /*
            Method dump skipped, instructions count: 1572
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: oo2.C58144i0.m181940z(androidx.compose.ui.Modifier, md0.fy, n0.i1, java.lang.String, boolean, boolean, n0.i1, md0.zl2, oo2.j0, kotlin.jvm.functions.Function0, kotlin.jvm.functions.Function1, androidx.compose.runtime.a, int, int, int):void");
    }
}
