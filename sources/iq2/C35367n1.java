package iq2;

import androidx.compose.p019ui.Modifier;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import ap2.C5056k;
import com.p063eg.shareduicomponents.searchtools.forms.internal.typeaheadservice.RegionNames;
import com.p063eg.shareduicomponents.searchtools.forms.internal.typeaheadservice.SuggestionV4;
import com.p063eg.shareduicomponents.searchtools.forms.lodging.p066v2.helpers.MeasureLayoutForPlaybackKt;
import com.p063eg.shareduicomponents.searchtools.forms.lodging.p066v2.state.LodgingPlaybackMode;
import du3.C23268a;
import gq2.EnumC30575c;
import hq2.C32735n;
import hq2.C32739r;
import hq2.InterfaceC32732k;
import hq2.InterfaceC32733l;
import hq2.InterfaceC32736o;
import hq2.LodgingInputFormParams;
import hq2.LodgingResetFormParams;
import hq2.LodgingSearchFormPaddings;
import hq2.LodgingSearchFormUIState;
import hq2.LodgingSupportFallbackConfig;
import java.util.List;
import kotlin.C53473n2;
import kotlin.C53512x1;
import kotlin.C90423g0;
import kotlin.InterfaceC53426d3;
import kotlin.InterfaceC53434f1;
import kotlin.InterfaceC53449i1;
import kotlin.InterfaceC53450i2;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import md0.ContextInput;
import md0.PropertySearchCriteriaInput;
import md0.zl2;
import okhttp3.internal.http2.Http2;
import okio.Segment;
import p659v1.C77036u;
import p659v1.InterfaceC77038w;
import p692w4.AbstractC78835a;
import rz2.C66892f0;
import rz2.C66903q;
import tz2.AbstractC74583o;
import tz2.InterfaceC74589u;
import tz2.InterfaceC74590v;
import vj0.InterfaceC77835d;
import xv3.AbstractC84089k2;
import xv3.C84060e1;
import xv3.InterfaceC84103o0;
import z10.LodgingSearchFormFragment;

/* compiled from: LodgingSearchForm.kt */
@Metadata(m122959d1 = {"\u0000\u0090\u0001\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a©\u0002\u0010)\u001a\u00020 2\b\b\u0002\u0010\u0001\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u00052\b\b\u0002\u0010\t\u001a\u00020\b2\b\b\u0002\u0010\n\u001a\u00020\b2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u000b2\b\b\u0002\u0010\r\u001a\u00020\b2\b\b\u0002\u0010\u000e\u001a\u00020\b2\b\b\u0002\u0010\u0010\u001a\u00020\u000f2\b\b\u0002\u0010\u0011\u001a\u00020\b2\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u00122\b\b\u0002\u0010\u0015\u001a\u00020\u00142\b\b\u0002\u0010\u0016\u001a\u00020\b2\b\b\u0002\u0010\u0017\u001a\u00020\b2\b\b\u0002\u0010\u0018\u001a\u00020\b28\b\u0002\u0010!\u001a2\u0012\u0013\u0012\u00110\u001a¢\u0006\f\b\u001b\u0012\b\b\u001c\u0012\u0004\b\b(\u001d\u0012\u0013\u0012\u00110\u001e¢\u0006\f\b\u001b\u0012\b\b\u001c\u0012\u0004\b\b(\u001f\u0012\u0004\u0012\u00020 0\u00192\u0014\b\u0002\u0010$\u001a\u000e\u0012\u0004\u0012\u00020#\u0012\u0004\u0012\u00020 0\"2\b\b\u0002\u0010\u001f\u001a\u00020\u001e2\b\b\u0002\u0010&\u001a\u00020%2\b\b\u0002\u0010(\u001a\u00020'H\u0007¢\u0006\u0004\b)\u0010*\u001aG\u0010.\u001a\u00020 2\b\b\u0002\u0010\u0001\u001a\u00020\u00002\u0006\u0010\n\u001a\u00020\b2\u0006\u0010+\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u00052\u0006\u0010&\u001a\u00020%2\f\u0010-\u001a\b\u0012\u0004\u0012\u00020 0,H\u0003¢\u0006\u0004\b.\u0010/\u001ac\u00104\u001a\u00020 2\u0006\u00101\u001a\u0002002\u0012\u00103\u001a\u000e\u0012\u0004\u0012\u000202\u0012\u0004\u0012\u00020 0\"26\u0010!\u001a2\u0012\u0013\u0012\u00110\u001a¢\u0006\f\b\u001b\u0012\b\b\u001c\u0012\u0004\b\b(\u001d\u0012\u0013\u0012\u00110\u001e¢\u0006\f\b\u001b\u0012\b\b\u001c\u0012\u0004\b\b(\u001f\u0012\u0004\u0012\u00020 0\u0019H\u0003¢\u0006\u0004\b4\u00105¨\u00068²\u0006\f\u00107\u001a\u0002068\nX\u008a\u0084\u0002"}, m122960d2 = {"Landroidx/compose/ui/Modifier;", "modifier", "Lmd0/w23;", "propertySearchCriteriaInput", "", "", "features", "toolbarTitle", "", "isFullScreen", "usePlayback", "Lcom/eg/shareduicomponents/searchtools/forms/lodging/v2/state/LodgingPlaybackMode;", "playbackMode", "isTypeaheadAutoOpen", "isFlexibilityDateEnabled", "Lhq2/s;", "lodgingSupportFallbackConfig", "supportDataChangeCallback", "Ltz2/u;", "telemetryProvider", "Lgq2/c;", "lodgingSearchFormCalledFrom", "useCustomInputTextFeatures", "isPopularDestinationsOn", "isRecentSearchesWithNights", "Lkotlin/Function2;", "Lhq2/o;", "Lkotlin/ParameterName;", "name", "action", "", "formId", "", "onExternalSignalHandled", "Lkotlin/Function1;", "Lhq2/k;", "lodgingSearchFormPublicAction", "Lmd0/zl2;", "pageLocation", "Lhq2/m;", "formPaddings", "t", "(Landroidx/compose/ui/Modifier;Lmd0/w23;Ljava/util/List;Ljava/lang/String;ZZLcom/eg/shareduicomponents/searchtools/forms/lodging/v2/state/LodgingPlaybackMode;ZZLhq2/s;ZLtz2/u;Lgq2/c;ZZZLkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function1;ILmd0/zl2;Lhq2/m;Landroidx/compose/runtime/a;IIII)V", "collapsedPlayback", "Lkotlin/Function0;", "onNavigationItemClick", "q", "(Landroidx/compose/ui/Modifier;ZZLjava/lang/String;Lmd0/zl2;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/a;II)V", "Lhq2/r;", "viewModel", "Lhq2/l;", "internalAction", "n", "(Lhq2/r;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/a;I)V", "Lhq2/p;", "state", "search-tools_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: iq2.n1 */
/* loaded from: classes2.dex */
public final class C35367n1 {

    /* compiled from: SignalExtensions.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.android.core.signals.SignalExtensionsKt$subscribeComposable$1$1", m123675f = "SignalExtensions.kt", m123676l = {}, m123677m = "invokeSuspend")
    @SourceDebugExtension
    /* renamed from: iq2.n1$a */
    public static final class a extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f135074d;

        /* renamed from: e */
        public /* synthetic */ Object f135075e;

        /* renamed from: f */
        public final /* synthetic */ InterfaceC77835d f135076f;

        /* renamed from: g */
        public final /* synthetic */ CoroutineContext f135077g;

        /* renamed from: h */
        public final /* synthetic */ Function1 f135078h;

        /* renamed from: i */
        public final /* synthetic */ Function1 f135079i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(InterfaceC77835d interfaceC77835d, CoroutineContext coroutineContext, Function1 function1, Function1 function12, Continuation continuation) {
            super(2, continuation);
            this.f135076f = interfaceC77835d;
            this.f135077g = coroutineContext;
            this.f135078h = function1;
            this.f135079i = function12;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            a aVar = new a(this.f135076f, this.f135077g, this.f135078h, this.f135079i, continuation);
            aVar.f135075e = obj;
            return aVar;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            C23268a.m68194g();
            if (this.f135074d != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m122984b(obj);
            InterfaceC84103o0 interfaceC84103o0 = (InterfaceC84103o0) this.f135075e;
            this.f135076f.subscribe(Reflection.m123839c(C32735n.class), interfaceC84103o0, this.f135077g, this.f135078h, this.f135079i);
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((a) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: LodgingSearchForm.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: iq2.n1$b */
    public /* synthetic */ class b extends FunctionReferenceImpl implements Function1<InterfaceC32733l, Unit> {
        public b(Object obj) {
            super(1, obj, C32739r.class, "internalAction", "internalAction(Lcom/eg/shareduicomponents/searchtools/forms/lodging/v2/state/LodgingSearchFormInternalAction;)V", 0);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC32733l interfaceC32733l) {
            m105666r(interfaceC32733l);
            return Unit.f159932a;
        }

        /* renamed from: r */
        public final void m105666r(InterfaceC32733l p04) {
            Intrinsics.checkNotNullParameter(p04, "p0");
            ((C32739r) this.receiver).m97103x3(p04);
        }
    }

    /* compiled from: LodgingSearchForm.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.searchtools.forms.lodging.v2.ui.LodgingSearchFormKt$LodgingSearchForm$3$1", m123675f = "LodgingSearchForm.kt", m123676l = {}, m123677m = "invokeSuspend")
    /* renamed from: iq2.n1$c */
    public static final class c extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f135080d;

        /* renamed from: e */
        public final /* synthetic */ Function1<InterfaceC32732k, Unit> f135081e;

        /* renamed from: f */
        public final /* synthetic */ InterfaceC53426d3<LodgingSearchFormUIState> f135082f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public c(Function1<? super InterfaceC32732k, Unit> function1, InterfaceC53426d3<LodgingSearchFormUIState> interfaceC53426d3, Continuation<? super c> continuation) {
            super(2, continuation);
            this.f135081e = function1;
            this.f135082f = interfaceC53426d3;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new c(this.f135081e, this.f135082f, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            C23268a.m68194g();
            if (this.f135080d != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m122984b(obj);
            this.f135081e.invoke(new InterfaceC32732k.OnPreSearch(C35367n1.m105638D(this.f135082f).m97031i()));
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((c) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: LodgingSearchForm.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: iq2.n1$d */
    public /* synthetic */ class d extends FunctionReferenceImpl implements Function1<InterfaceC32733l, Unit> {
        public d(Object obj) {
            super(1, obj, C32739r.class, "internalAction", "internalAction(Lcom/eg/shareduicomponents/searchtools/forms/lodging/v2/state/LodgingSearchFormInternalAction;)V", 0);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC32733l interfaceC32733l) {
            m105667r(interfaceC32733l);
            return Unit.f159932a;
        }

        /* renamed from: r */
        public final void m105667r(InterfaceC32733l p04) {
            Intrinsics.checkNotNullParameter(p04, "p0");
            ((C32739r) this.receiver).m97103x3(p04);
        }
    }

    /* compiled from: LodgingSearchForm.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.searchtools.forms.lodging.v2.ui.LodgingSearchFormKt$LodgingSearchForm$5$1", m123675f = "LodgingSearchForm.kt", m123676l = {}, m123677m = "invokeSuspend")
    /* renamed from: iq2.n1$e */
    public static final class e extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f135083d;

        /* renamed from: e */
        public final /* synthetic */ C32739r f135084e;

        /* renamed from: f */
        public final /* synthetic */ Function1<InterfaceC32732k, Unit> f135085f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public e(C32739r c32739r, Function1<? super InterfaceC32732k, Unit> function1, Continuation<? super e> continuation) {
            super(2, continuation);
            this.f135084e = c32739r;
            this.f135085f = function1;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new e(this.f135084e, this.f135085f, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            C23268a.m68194g();
            if (this.f135083d != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m122984b(obj);
            this.f135084e.m97106z4(this.f135085f);
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((e) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: LodgingSearchForm.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.searchtools.forms.lodging.v2.ui.LodgingSearchFormKt$LodgingSearchForm$6$1", m123675f = "LodgingSearchForm.kt", m123676l = {}, m123677m = "invokeSuspend")
    /* renamed from: iq2.n1$f */
    public static final class f extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f135086d;

        /* renamed from: e */
        public final /* synthetic */ C32739r f135087e;

        /* renamed from: f */
        public final /* synthetic */ InterfaceC74589u f135088f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public f(C32739r c32739r, InterfaceC74589u interfaceC74589u, Continuation<? super f> continuation) {
            super(2, continuation);
            this.f135087e = c32739r;
            this.f135088f = interfaceC74589u;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new f(this.f135087e, this.f135088f, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            C23268a.m68194g();
            if (this.f135086d != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m122984b(obj);
            this.f135087e.m97084j4(this.f135088f);
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((f) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: LodgingSearchForm.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.searchtools.forms.lodging.v2.ui.LodgingSearchFormKt$LodgingSearchForm$7$1", m123675f = "LodgingSearchForm.kt", m123676l = {}, m123677m = "invokeSuspend")
    /* renamed from: iq2.n1$g */
    public static final class g extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f135089d;

        /* renamed from: e */
        public final /* synthetic */ C32739r f135090e;

        /* renamed from: f */
        public final /* synthetic */ PropertySearchCriteriaInput f135091f;

        /* renamed from: g */
        public final /* synthetic */ List<String> f135092g;

        /* renamed from: h */
        public final /* synthetic */ LodgingSupportFallbackConfig f135093h;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public g(C32739r c32739r, PropertySearchCriteriaInput propertySearchCriteriaInput, List<String> list, LodgingSupportFallbackConfig lodgingSupportFallbackConfig, Continuation<? super g> continuation) {
            super(2, continuation);
            this.f135090e = c32739r;
            this.f135091f = propertySearchCriteriaInput;
            this.f135092g = list;
            this.f135093h = lodgingSupportFallbackConfig;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new g(this.f135090e, this.f135091f, this.f135092g, this.f135093h, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            C23268a.m68194g();
            if (this.f135089d != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m122984b(obj);
            this.f135090e.m97083i4(new LodgingResetFormParams(this.f135091f, this.f135092g, this.f135093h.getIsSupportFallbackDateLess(), this.f135093h.getIsSupportFallbackMultiRooms(), false, 16, null));
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((g) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: LodgingSearchForm.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.searchtools.forms.lodging.v2.ui.LodgingSearchFormKt$LodgingSearchForm$8$1", m123675f = "LodgingSearchForm.kt", m123676l = {}, m123677m = "invokeSuspend")
    /* renamed from: iq2.n1$h */
    public static final class h extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f135094d;

        /* renamed from: e */
        public final /* synthetic */ boolean f135095e;

        /* renamed from: f */
        public final /* synthetic */ C32739r f135096f;

        /* renamed from: g */
        public final /* synthetic */ LodgingPlaybackMode f135097g;

        /* renamed from: h */
        public final /* synthetic */ EnumC30575c f135098h;

        /* renamed from: i */
        public final /* synthetic */ boolean f135099i;

        /* renamed from: j */
        public final /* synthetic */ boolean f135100j;

        /* renamed from: k */
        public final /* synthetic */ LodgingSupportFallbackConfig f135101k;

        /* renamed from: l */
        public final /* synthetic */ PropertySearchCriteriaInput f135102l;

        /* renamed from: m */
        public final /* synthetic */ List<String> f135103m;

        /* renamed from: n */
        public final /* synthetic */ boolean f135104n;

        /* renamed from: o */
        public final /* synthetic */ boolean f135105o;

        /* renamed from: p */
        public final /* synthetic */ boolean f135106p;

        /* renamed from: q */
        public final /* synthetic */ boolean f135107q;

        /* renamed from: r */
        public final /* synthetic */ String f135108r;

        /* renamed from: s */
        public final /* synthetic */ boolean f135109s;

        /* renamed from: t */
        public final /* synthetic */ int f135110t;

        /* renamed from: u */
        public final /* synthetic */ zl2 f135111u;

        /* renamed from: v */
        public final /* synthetic */ LodgingSearchFormPaddings f135112v;

        /* renamed from: w */
        public final /* synthetic */ InterfaceC53449i1<Boolean> f135113w;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public h(boolean z14, C32739r c32739r, LodgingPlaybackMode lodgingPlaybackMode, EnumC30575c enumC30575c, boolean z15, boolean z16, LodgingSupportFallbackConfig lodgingSupportFallbackConfig, PropertySearchCriteriaInput propertySearchCriteriaInput, List<String> list, boolean z17, boolean z18, boolean z19, boolean z24, String str, boolean z25, int i14, zl2 zl2Var, LodgingSearchFormPaddings lodgingSearchFormPaddings, InterfaceC53449i1<Boolean> interfaceC53449i1, Continuation<? super h> continuation) {
            super(2, continuation);
            this.f135095e = z14;
            this.f135096f = c32739r;
            this.f135097g = lodgingPlaybackMode;
            this.f135098h = enumC30575c;
            this.f135099i = z15;
            this.f135100j = z16;
            this.f135101k = lodgingSupportFallbackConfig;
            this.f135102l = propertySearchCriteriaInput;
            this.f135103m = list;
            this.f135104n = z17;
            this.f135105o = z18;
            this.f135106p = z19;
            this.f135107q = z24;
            this.f135108r = str;
            this.f135109s = z25;
            this.f135110t = i14;
            this.f135111u = zl2Var;
            this.f135112v = lodgingSearchFormPaddings;
            this.f135113w = interfaceC53449i1;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new h(this.f135095e, this.f135096f, this.f135097g, this.f135098h, this.f135099i, this.f135100j, this.f135101k, this.f135102l, this.f135103m, this.f135104n, this.f135105o, this.f135106p, this.f135107q, this.f135108r, this.f135109s, this.f135110t, this.f135111u, this.f135112v, this.f135113w, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            C23268a.m68194g();
            if (this.f135094d != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m122984b(obj);
            if (this.f135095e) {
                this.f135096f.m97103x3(this.f135097g instanceof LodgingPlaybackMode.Collapsed ? InterfaceC32733l.f.f123128a : InterfaceC32733l.w.f123149a);
            }
            this.f135096f.m97103x3(new InterfaceC32733l.s(new LodgingInputFormParams(this.f135099i, this.f135098h == EnumC30575c.f114241d, this.f135100j, this.f135101k, this.f135102l, this.f135103m, null, this.f135104n, this.f135105o, this.f135106p, this.f135095e, this.f135107q, this.f135108r, this.f135109s, this.f135110t, this.f135111u, this.f135112v, 64, null)));
            this.f135113w.setValue(Boxing.m123669a(true));
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((h) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: LodgingSearchForm.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: iq2.n1$i */
    public /* synthetic */ class i {

        /* renamed from: a */
        public static final /* synthetic */ int[] f135114a;

        static {
            int[] iArr = new int[EnumC35389v.values().length];
            try {
                iArr[EnumC35389v.f135191d.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[EnumC35389v.f135192e.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            f135114a = iArr;
        }
    }

    /* renamed from: A */
    public static final Unit m105635A(Modifier modifier, PropertySearchCriteriaInput propertySearchCriteriaInput, List list, String str, boolean z14, boolean z15, LodgingPlaybackMode lodgingPlaybackMode, boolean z16, boolean z17, LodgingSupportFallbackConfig lodgingSupportFallbackConfig, boolean z18, InterfaceC74589u interfaceC74589u, EnumC30575c enumC30575c, boolean z19, boolean z24, boolean z25, Function2 function2, Function1 function1, int i14, zl2 zl2Var, LodgingSearchFormPaddings lodgingSearchFormPaddings, int i15, int i16, int i17, int i18, InterfaceC3048a interfaceC3048a, int i19) {
        m105659t(modifier, propertySearchCriteriaInput, list, str, z14, z15, lodgingPlaybackMode, z16, z17, lodgingSupportFallbackConfig, z18, interfaceC74589u, enumC30575c, z19, z24, z25, function2, function1, i14, zl2Var, lodgingSearchFormPaddings, interfaceC3048a, C53512x1.m167679a(i15 | 1), C53512x1.m167679a(i16), C53512x1.m167679a(i17), i18);
        return Unit.f159932a;
    }

    /* renamed from: B */
    public static final Unit m105636B(InterfaceC32732k it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.f159932a;
    }

    /* renamed from: C */
    public static final C32739r m105637C(PropertySearchCriteriaInput propertySearchCriteriaInput, List list, LodgingSupportFallbackConfig lodgingSupportFallbackConfig, ContextInput contextInput, AbstractC74583o abstractC74583o, InterfaceC74589u interfaceC74589u, InterfaceC74590v interfaceC74590v, LodgingInputFormParams c32727f, AbstractC78835a viewModel) {
        Intrinsics.checkNotNullParameter(viewModel, "$this$viewModel");
        return new C32739r(new LodgingResetFormParams(propertySearchCriteriaInput, list, lodgingSupportFallbackConfig.getIsSupportFallbackDateLess(), lodgingSupportFallbackConfig.getIsSupportFallbackMultiRooms(), false, 16, null), abstractC74583o, interfaceC74589u, contextInput, interfaceC74590v, null, new C5056k(contextInput, C66892f0.m209688m(null, false, false, 7, null)), null, null, null, c32727f, 928, null);
    }

    /* renamed from: D */
    public static final LodgingSearchFormUIState m105638D(InterfaceC53426d3<LodgingSearchFormUIState> interfaceC53426d3) {
        return interfaceC53426d3.getValue();
    }

    /* renamed from: n */
    public static final void m105653n(final C32739r c32739r, final Function1<? super InterfaceC32733l, Unit> function1, final Function2<? super InterfaceC32736o, ? super Integer, Unit> function2, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(1062923394);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(c32739r) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(function1) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(function2) ? 256 : 128;
        }
        if ((i15 & 147) == 146 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(1062923394, i15, -1, "com.eg.shareduicomponents.searchtools.forms.lodging.v2.ui.HandleLodgingSearchFormSignals (LodgingSearchForm.kt:257)");
            }
            InterfaceC77835d interfaceC77835d = (InterfaceC77835d) interfaceC3048aMo12172C.mo12231e(C66903q.m209713L());
            interfaceC3048aMo12172C.mo12271u(-183867931);
            boolean zMo12203Q = interfaceC3048aMo12172C.mo12203Q(c32739r) | ((i15 & 112) == 32) | ((i15 & 896) == 256);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function1() { // from class: iq2.m1
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C35367n1.m105654o(c32739r, function1, function2, (C32735n) obj);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            Function1 function12 = (Function1) objMo12199O;
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048aMo12172C.mo12197N(-780939221);
            Unit unit = Unit.f159932a;
            AbstractC84089k2 abstractC84089k2M264496c = C84060e1.m264496c();
            interfaceC3048aMo12172C.mo12197N(-1623276805);
            boolean zMo12203Q2 = interfaceC3048aMo12172C.mo12203Q(interfaceC77835d) | interfaceC3048aMo12172C.mo12203Q(abstractC84089k2M264496c) | interfaceC3048aMo12172C.mo12268t(null) | interfaceC3048aMo12172C.mo12268t(function12);
            Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
            if (zMo12203Q2 || objMo12199O2 == InterfaceC3048a.INSTANCE.m12453a()) {
                Object aVar = new a(interfaceC77835d, abstractC84089k2M264496c, null, function12, null);
                interfaceC3048aMo12172C.mo12187I(aVar);
                objMo12199O2 = aVar;
            }
            interfaceC3048aMo12172C.mo12221Z();
            C90423g0.m167427g(unit, (Function2) objMo12199O2, interfaceC3048aMo12172C, 0);
            interfaceC3048aMo12172C.mo12221Z();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: iq2.b1
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C35367n1.m105655p(c32739r, function1, function2, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: o */
    public static final Unit m105654o(C32739r c32739r, Function1 function1, Function2 function2, C32735n it) {
        RegionNames regionNames;
        Intrinsics.checkNotNullParameter(it, "it");
        LodgingSearchFormUIState value = c32739r.getState().getValue();
        if (it.getPayload().intValue() != value.getFormInput().getFormId()) {
            return Unit.f159932a;
        }
        InterfaceC32736o signal = it.getSignal();
        if (Intrinsics.m123810e(signal, InterfaceC32736o.a.f123161a)) {
            if (value.getShouldLoadForm()) {
                return Unit.f159932a;
            }
            function1.invoke(InterfaceC32733l.b0.f123121a);
        } else {
            if (!(signal instanceof InterfaceC32736o.b)) {
                throw new NoWhenBranchMatchedException();
            }
            int i14 = i.f135114a[((InterfaceC32736o.b) it.getSignal()).getAction().ordinal()];
            if (i14 == 1) {
                SuggestionV4 suggestion = c32739r.getState().getValue().getLocation().getSuggestion();
                String anyDetailedRegionName = (suggestion == null || (regionNames = suggestion.getRegionNames()) == null) ? null : regionNames.getAnyDetailedRegionName();
                if (anyDetailedRegionName == null || anyDetailedRegionName.length() == 0) {
                    function1.invoke(new InterfaceC32733l.d0(((InterfaceC32736o.b) it.getSignal()).getScreen()));
                }
            } else {
                if (i14 != 2) {
                    throw new NoWhenBranchMatchedException();
                }
                function1.invoke(InterfaceC32733l.w.f123149a);
                function1.invoke(new InterfaceC32733l.d0(((InterfaceC32736o.b) it.getSignal()).getScreen()));
            }
        }
        function2.invoke(it.getSignal(), it.getPayload());
        return Unit.f159932a;
    }

    /* renamed from: p */
    public static final Unit m105655p(C32739r c32739r, Function1 function1, Function2 function2, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m105653n(c32739r, function1, function2, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: q */
    public static final void m105656q(Modifier modifier, final boolean z14, final boolean z15, final String str, final zl2 zl2Var, final Function0<Unit> function0, InterfaceC3048a interfaceC3048a, final int i14, final int i15) {
        Modifier modifier2;
        int i16;
        boolean z16;
        boolean z17;
        String str2;
        zl2 zl2Var2;
        Function0<Unit> function02;
        final Modifier modifier3;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-495860000);
        int i17 = i15 & 1;
        if (i17 != 0) {
            i16 = i14 | 6;
            modifier2 = modifier;
        } else if ((i14 & 6) == 0) {
            modifier2 = modifier;
            i16 = (interfaceC3048aMo12172C.mo12268t(modifier2) ? 4 : 2) | i14;
        } else {
            modifier2 = modifier;
            i16 = i14;
        }
        if ((i15 & 2) != 0) {
            i16 |= 48;
            z16 = z14;
        } else {
            z16 = z14;
            if ((i14 & 48) == 0) {
                i16 |= interfaceC3048aMo12172C.mo12274v(z16) ? 32 : 16;
            }
        }
        if ((i15 & 4) != 0) {
            i16 |= 384;
            z17 = z15;
        } else {
            z17 = z15;
            if ((i14 & 384) == 0) {
                i16 |= interfaceC3048aMo12172C.mo12274v(z17) ? 256 : 128;
            }
        }
        if ((i15 & 8) != 0) {
            i16 |= 3072;
            str2 = str;
        } else {
            str2 = str;
            if ((i14 & 3072) == 0) {
                i16 |= interfaceC3048aMo12172C.mo12268t(str2) ? 2048 : 1024;
            }
        }
        if ((i15 & 16) != 0) {
            i16 |= 24576;
            zl2Var2 = zl2Var;
        } else {
            zl2Var2 = zl2Var;
            if ((i14 & 24576) == 0) {
                i16 |= interfaceC3048aMo12172C.mo12268t(zl2Var2) ? Http2.INITIAL_MAX_FRAME_SIZE : Segment.SIZE;
            }
        }
        if ((i15 & 32) != 0) {
            i16 |= 196608;
            function02 = function0;
        } else {
            function02 = function0;
            if ((i14 & 196608) == 0) {
                i16 |= interfaceC3048aMo12172C.mo12203Q(function02) ? 131072 : 65536;
            }
        }
        if ((74899 & i16) == 74898 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            modifier3 = modifier2;
        } else {
            Modifier modifier4 = i17 != 0 ? Modifier.INSTANCE : modifier2;
            if (C3049b.m12463J()) {
                C3049b.m12472S(-495860000, i16, -1, "com.eg.shareduicomponents.searchtools.forms.lodging.v2.ui.LodgingLoading (LodgingSearchForm.kt:234)");
            }
            interfaceC3048aMo12172C.mo12271u(1635219285);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            InterfaceC3048a.Companion companion = InterfaceC3048a.INSTANCE;
            if (objMo12199O == companion.m12453a()) {
                objMo12199O = C53473n2.m167575a(0);
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            final InterfaceC53434f1 interfaceC53434f1 = (InterfaceC53434f1) objMo12199O;
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048aMo12172C.mo12271u(1635221454);
            Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
            if (objMo12199O2 == companion.m12453a()) {
                objMo12199O2 = new Function1() { // from class: iq2.c1
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C35367n1.m105657r(interfaceC53434f1, ((Integer) obj).intValue());
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O2);
            }
            interfaceC3048aMo12172C.mo12262r();
            MeasureLayoutForPlaybackKt.m36986c((Function1) objMo12199O2, interfaceC3048aMo12172C, 6);
            C35368o.m105669b(modifier4, z16, z17, str2, zl2Var2, interfaceC53434f1.getIntValue(), function02, interfaceC3048aMo12172C, (65534 & i16) | ((i16 << 3) & 3670016), 0);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
            modifier3 = modifier4;
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: iq2.d1
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C35367n1.m105658s(modifier3, z14, z15, str, zl2Var, function0, i14, i15, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: r */
    public static final Unit m105657r(InterfaceC53434f1 interfaceC53434f1, int i14) {
        if (interfaceC53434f1.getIntValue() == 0) {
            interfaceC53434f1.setIntValue(i14);
        }
        return Unit.f159932a;
    }

    /* renamed from: s */
    public static final Unit m105658s(Modifier modifier, boolean z14, boolean z15, String str, zl2 zl2Var, Function0 function0, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m105656q(modifier, z14, z15, str, zl2Var, function0, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:103:0x013b  */
    /* JADX WARN: Removed duplicated region for block: B:111:0x0151  */
    /* JADX WARN: Removed duplicated region for block: B:114:0x0157  */
    /* JADX WARN: Removed duplicated region for block: B:115:0x0160  */
    /* JADX WARN: Removed duplicated region for block: B:125:0x0180  */
    /* JADX WARN: Removed duplicated region for block: B:127:0x0187  */
    /* JADX WARN: Removed duplicated region for block: B:137:0x01a6  */
    /* JADX WARN: Removed duplicated region for block: B:138:0x01a9  */
    /* JADX WARN: Removed duplicated region for block: B:147:0x01c8  */
    /* JADX WARN: Removed duplicated region for block: B:148:0x01cb  */
    /* JADX WARN: Removed duplicated region for block: B:158:0x01e9  */
    /* JADX WARN: Removed duplicated region for block: B:160:0x01f0  */
    /* JADX WARN: Removed duplicated region for block: B:168:0x0209  */
    /* JADX WARN: Removed duplicated region for block: B:169:0x020e  */
    /* JADX WARN: Removed duplicated region for block: B:178:0x0225  */
    /* JADX WARN: Removed duplicated region for block: B:179:0x022a  */
    /* JADX WARN: Removed duplicated region for block: B:188:0x0241  */
    /* JADX WARN: Removed duplicated region for block: B:189:0x0246  */
    /* JADX WARN: Removed duplicated region for block: B:197:0x025c  */
    /* JADX WARN: Removed duplicated region for block: B:198:0x0261  */
    /* JADX WARN: Removed duplicated region for block: B:206:0x0275  */
    /* JADX WARN: Removed duplicated region for block: B:208:0x027a  */
    /* JADX WARN: Removed duplicated region for block: B:216:0x028f  */
    /* JADX WARN: Removed duplicated region for block: B:224:0x02a9  */
    /* JADX WARN: Removed duplicated region for block: B:227:0x02b9  */
    /* JADX WARN: Removed duplicated region for block: B:235:0x02f3  */
    /* JADX WARN: Removed duplicated region for block: B:247:0x0336  */
    /* JADX WARN: Removed duplicated region for block: B:248:0x0338  */
    /* JADX WARN: Removed duplicated region for block: B:250:0x033d  */
    /* JADX WARN: Removed duplicated region for block: B:252:0x0340  */
    /* JADX WARN: Removed duplicated region for block: B:254:0x0347  */
    /* JADX WARN: Removed duplicated region for block: B:256:0x034c  */
    /* JADX WARN: Removed duplicated region for block: B:258:0x034f  */
    /* JADX WARN: Removed duplicated region for block: B:260:0x0352  */
    /* JADX WARN: Removed duplicated region for block: B:261:0x0354  */
    /* JADX WARN: Removed duplicated region for block: B:263:0x0358  */
    /* JADX WARN: Removed duplicated region for block: B:264:0x035a  */
    /* JADX WARN: Removed duplicated region for block: B:266:0x035e  */
    /* JADX WARN: Removed duplicated region for block: B:267:0x0360  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0050  */
    /* JADX WARN: Removed duplicated region for block: B:270:0x0366  */
    /* JADX WARN: Removed duplicated region for block: B:271:0x0385  */
    /* JADX WARN: Removed duplicated region for block: B:273:0x0389  */
    /* JADX WARN: Removed duplicated region for block: B:274:0x038b  */
    /* JADX WARN: Removed duplicated region for block: B:276:0x038f  */
    /* JADX WARN: Removed duplicated region for block: B:277:0x0392  */
    /* JADX WARN: Removed duplicated region for block: B:279:0x0396  */
    /* JADX WARN: Removed duplicated region for block: B:280:0x0399  */
    /* JADX WARN: Removed duplicated region for block: B:282:0x039d  */
    /* JADX WARN: Removed duplicated region for block: B:283:0x03a0  */
    /* JADX WARN: Removed duplicated region for block: B:285:0x03a4  */
    /* JADX WARN: Removed duplicated region for block: B:286:0x03a7  */
    /* JADX WARN: Removed duplicated region for block: B:288:0x03ab  */
    /* JADX WARN: Removed duplicated region for block: B:289:0x03ae  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0055  */
    /* JADX WARN: Removed duplicated region for block: B:291:0x03b2  */
    /* JADX WARN: Removed duplicated region for block: B:295:0x03d5  */
    /* JADX WARN: Removed duplicated region for block: B:297:0x03db  */
    /* JADX WARN: Removed duplicated region for block: B:301:0x03fe  */
    /* JADX WARN: Removed duplicated region for block: B:303:0x0404  */
    /* JADX WARN: Removed duplicated region for block: B:304:0x0406  */
    /* JADX WARN: Removed duplicated region for block: B:306:0x040a  */
    /* JADX WARN: Removed duplicated region for block: B:307:0x040d  */
    /* JADX WARN: Removed duplicated region for block: B:310:0x0413  */
    /* JADX WARN: Removed duplicated region for block: B:315:0x045a  */
    /* JADX WARN: Removed duplicated region for block: B:318:0x047d  */
    /* JADX WARN: Removed duplicated region for block: B:320:0x0489  */
    /* JADX WARN: Removed duplicated region for block: B:323:0x0498  */
    /* JADX WARN: Removed duplicated region for block: B:324:0x04a3  */
    /* JADX WARN: Removed duplicated region for block: B:327:0x04bf  */
    /* JADX WARN: Removed duplicated region for block: B:347:0x056c  */
    /* JADX WARN: Removed duplicated region for block: B:350:0x05a2  */
    /* JADX WARN: Removed duplicated region for block: B:367:0x065e  */
    /* JADX WARN: Removed duplicated region for block: B:368:0x066c  */
    /* JADX WARN: Removed duplicated region for block: B:373:0x0689  */
    /* JADX WARN: Removed duplicated region for block: B:376:0x06ad  */
    /* JADX WARN: Removed duplicated region for block: B:377:0x06af  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x006e  */
    /* JADX WARN: Removed duplicated region for block: B:382:0x06bd  */
    /* JADX WARN: Removed duplicated region for block: B:387:0x06ed  */
    /* JADX WARN: Removed duplicated region for block: B:392:0x073a  */
    /* JADX WARN: Removed duplicated region for block: B:397:0x0746  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0073  */
    /* JADX WARN: Removed duplicated region for block: B:400:0x074e  */
    /* JADX WARN: Removed duplicated region for block: B:404:0x0758  */
    /* JADX WARN: Removed duplicated region for block: B:407:0x07d1  */
    /* JADX WARN: Removed duplicated region for block: B:408:0x07d3  */
    /* JADX WARN: Removed duplicated region for block: B:417:0x07ef  */
    /* JADX WARN: Removed duplicated region for block: B:420:0x07f7  */
    /* JADX WARN: Removed duplicated region for block: B:421:0x07f9  */
    /* JADX WARN: Removed duplicated region for block: B:424:0x0800  */
    /* JADX WARN: Removed duplicated region for block: B:425:0x0802  */
    /* JADX WARN: Removed duplicated region for block: B:428:0x080f  */
    /* JADX WARN: Removed duplicated region for block: B:429:0x0811  */
    /* JADX WARN: Removed duplicated region for block: B:440:0x0836  */
    /* JADX WARN: Removed duplicated region for block: B:441:0x0838  */
    /* JADX WARN: Removed duplicated region for block: B:444:0x0840  */
    /* JADX WARN: Removed duplicated region for block: B:445:0x0842  */
    /* JADX WARN: Removed duplicated region for block: B:448:0x084b  */
    /* JADX WARN: Removed duplicated region for block: B:449:0x084d  */
    /* JADX WARN: Removed duplicated region for block: B:452:0x0855  */
    /* JADX WARN: Removed duplicated region for block: B:453:0x0857  */
    /* JADX WARN: Removed duplicated region for block: B:456:0x085f  */
    /* JADX WARN: Removed duplicated region for block: B:457:0x0861  */
    /* JADX WARN: Removed duplicated region for block: B:460:0x086a  */
    /* JADX WARN: Removed duplicated region for block: B:461:0x086c  */
    /* JADX WARN: Removed duplicated region for block: B:464:0x0875  */
    /* JADX WARN: Removed duplicated region for block: B:465:0x0877  */
    /* JADX WARN: Removed duplicated region for block: B:468:0x0880  */
    /* JADX WARN: Removed duplicated region for block: B:469:0x0882  */
    /* JADX WARN: Removed duplicated region for block: B:472:0x088b  */
    /* JADX WARN: Removed duplicated region for block: B:474:0x0891  */
    /* JADX WARN: Removed duplicated region for block: B:480:0x089f  */
    /* JADX WARN: Removed duplicated region for block: B:484:0x08ae  */
    /* JADX WARN: Removed duplicated region for block: B:487:0x0904  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x008c  */
    /* JADX WARN: Removed duplicated region for block: B:501:0x097e  */
    /* JADX WARN: Removed duplicated region for block: B:504:0x098d  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x0091  */
    /* JADX WARN: Removed duplicated region for block: B:520:0x0a63  */
    /* JADX WARN: Removed duplicated region for block: B:543:0x0b5d  */
    /* JADX WARN: Removed duplicated region for block: B:547:0x0b8e  */
    /* JADX WARN: Removed duplicated region for block: B:549:0x0ba6  */
    /* JADX WARN: Removed duplicated region for block: B:551:0x0bae  */
    /* JADX WARN: Removed duplicated region for block: B:553:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:59:0x00ac  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x00b3  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x00d2  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x00d5  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x00f9  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x00fe  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x011b  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x0120  */
    /* renamed from: t */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m105659t(androidx.compose.p019ui.Modifier r54, md0.PropertySearchCriteriaInput r55, java.util.List<java.lang.String> r56, java.lang.String r57, boolean r58, boolean r59, com.p063eg.shareduicomponents.searchtools.forms.lodging.p066v2.state.LodgingPlaybackMode r60, boolean r61, boolean r62, hq2.LodgingSupportFallbackConfig r63, boolean r64, tz2.InterfaceC74589u r65, gq2.EnumC30575c r66, boolean r67, boolean r68, boolean r69, kotlin.jvm.functions.Function2<? super hq2.InterfaceC32736o, ? super java.lang.Integer, kotlin.Unit> r70, kotlin.jvm.functions.Function1<? super hq2.InterfaceC32732k, kotlin.Unit> r71, int r72, md0.zl2 r73, hq2.LodgingSearchFormPaddings r74, androidx.compose.runtime.InterfaceC3048a r75, final int r76, final int r77, final int r78, final int r79) {
        /*
            Method dump skipped, instructions count: 2998
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: iq2.C35367n1.m105659t(androidx.compose.ui.Modifier, md0.w23, java.util.List, java.lang.String, boolean, boolean, com.eg.shareduicomponents.searchtools.forms.lodging.v2.state.LodgingPlaybackMode, boolean, boolean, hq2.s, boolean, tz2.u, gq2.c, boolean, boolean, boolean, kotlin.jvm.functions.Function2, kotlin.jvm.functions.Function1, int, md0.zl2, hq2.m, androidx.compose.runtime.a, int, int, int, int):void");
    }

    /* renamed from: u */
    public static final Unit m105660u(InterfaceC32736o interfaceC32736o, int i14) {
        Intrinsics.checkNotNullParameter(interfaceC32736o, "<unused var>");
        return Unit.f159932a;
    }

    /* renamed from: v */
    public static final Unit m105661v(Function1 function1) {
        function1.invoke(InterfaceC32732k.b.f123115a);
        return Unit.f159932a;
    }

    /* renamed from: w */
    public static final Unit m105662w(C32739r c32739r) {
        c32739r.m97103x3(InterfaceC32733l.u.f123147a);
        return Unit.f159932a;
    }

    /* renamed from: x */
    public static final Unit m105663x(C32739r c32739r, LodgingSearchFormFragment it) {
        Intrinsics.checkNotNullParameter(it, "it");
        c32739r.m97103x3(new InterfaceC32733l.t(it));
        return Unit.f159932a;
    }

    /* renamed from: y */
    public static final Unit m105664y(C32739r c32739r) {
        c32739r.m97103x3(InterfaceC32733l.q.f123142a);
        return Unit.f159932a;
    }

    /* renamed from: z */
    public static final Unit m105665z(InterfaceC77038w semantics) {
        Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
        C77036u.m241678a(semantics, true);
        return Unit.f159932a;
    }
}
