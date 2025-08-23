package dl1;

import a03.InterfaceC0087n;
import android.content.res.Resources;
import androidx.compose.foundation.ScrollState;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.C2008g;
import androidx.compose.foundation.layout.C2024l;
import androidx.compose.foundation.layout.C2036p;
import androidx.compose.foundation.layout.C2043r1;
import androidx.compose.foundation.layout.C2044s;
import androidx.compose.p019ui.C3093f;
import androidx.compose.p019ui.InterfaceC3070c;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.focus.C3143y;
import androidx.compose.p019ui.layout.InterfaceC3321k0;
import androidx.compose.p019ui.node.InterfaceC3377c;
import androidx.compose.p019ui.window.AndroidDialog_androidKt;
import androidx.compose.p019ui.window.C3632f;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import aw3.InterfaceC5605i0;
import aw3.InterfaceC5606j;
import com.expedia.bookings.utils.Constants;
import com.expedia.profile.utils.RewardsTrackingProviderFactoryKt;
import com.expediagroup.egds.components.core.composables.C18422e0;
import com.expediagroup.egds.tokens.C18518c;
import dl1.C22303z;
import du3.C23268a;
import el1.C25041m;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import jl1.C37062a;
import ke.UisPrimeClientSideAnalytics;
import kotlin.C53423d0;
import kotlin.C53447i;
import kotlin.C53451i3;
import kotlin.C53512x1;
import kotlin.InterfaceC53418c0;
import kotlin.InterfaceC53426d3;
import kotlin.InterfaceC53449i1;
import kotlin.InterfaceC53450i2;
import kotlin.InterfaceC53486r;
import kotlin.KotlinNothingValueException;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.C41064g;
import kotlin.collections.C41076s;
import kotlin.collections.C41077t;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.C41123b;
import kotlin.reflect.KFunction;
import md0.BookingServicingChangeCriteriaInput;
import md0.ContextInput;
import md0.FlightSearchCriteriaInput;
import md0.vr0;
import ml1.C52458c;
import okhttp3.internal.http2.Http2;
import okio.Segment;
import org.jetbrains.annotations.NotNull;
import p061cj.BookingServiceChangeRedirectQuery;
import p421m1.C45869m0;
import p421m1.InterfaceC45853e0;
import p658v0.C76975c;
import re.BookingServicingButtonFragment;
import re.BookingServicingChangePresentation;
import re.BookingServicingChangeRedirectPresentationFragment;
import re.BookingServicingClientActionFragment;
import re.BookingServicingResourceLinkActionFragment;
import re.BookingServicingRulesAndRestrictionsPresentation;
import rz2.C66903q;
import s72.C68042r;
import tz2.InterfaceC74590v;
import tz2.InterfaceC74591w;
import uz2.AbstractC76863d;
import xb3.AbstractC82441k;
import xb3.EnumC82438h;
import xv3.InterfaceC84103o0;

/* compiled from: BookingChangeLoaded.kt */
@Metadata(m122959d1 = {"\u0000\u009a\u0001\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010$\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\u001a\u008f\u0001\u0010\u0015\u001a\u00020\t2\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u00062\u000e\b\u0002\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\b2\u001a\u0010\u000e\u001a\u0016\u0012\u0004\u0012\u00020\f\u0012\u0006\u0012\u0004\u0018\u00010\r\u0012\u0004\u0012\u00020\t0\u000b2\u000e\b\u0002\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00100\u000f2\u0014\b\u0002\u0010\u0013\u001a\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\t0\u00122\b\b\u0002\u0010\u0014\u001a\u00020\u0010H\u0007¢\u0006\u0004\b\u0015\u0010\u0016\u001ao\u0010\u0018\u001a\u00020\t2\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u001a\u0010\u000e\u001a\u0016\u0012\u0004\u0012\u00020\f\u0012\u0006\u0012\u0004\u0018\u00010\r\u0012\u0004\u0012\u00020\t0\u000b2\f\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00100\u000f2\u000e\b\u0002\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00100\u000f2\u0014\b\u0002\u0010\u0013\u001a\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\t0\u0012H\u0003¢\u0006\u0004\b\u0018\u0010\u0019\u001a\u000f\u0010\u001a\u001a\u00020\tH\u0003¢\u0006\u0004\b\u001a\u0010\u001b\u001a3\u0010!\u001a\u00020\t2\b\u0010\u001d\u001a\u0004\u0018\u00010\u001c2\u000e\u0010 \u001a\n\u0012\u0004\u0012\u00020\u001f\u0018\u00010\u001e2\b\b\u0002\u0010\u0014\u001a\u00020\u0010H\u0003¢\u0006\u0004\b!\u0010\"\u001a+\u0010#\u001a\u00020\t2\u0006\u0010\u0001\u001a\u00020\u00002\u0012\u0010\u000e\u001a\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\t0\u0012H\u0003¢\u0006\u0004\b#\u0010$\u001am\u00100\u001a\u00020\t2\u0006\u0010%\u001a\u00020\r2\u001a\u0010&\u001a\u0016\u0012\u0004\u0012\u00020\f\u0012\u0006\u0012\u0004\u0018\u00010\r\u0012\u0004\u0012\u00020\t0\u000b2\f\u0010(\u001a\b\u0012\u0004\u0012\u00020\r0'2\b\b\u0002\u0010*\u001a\u00020)2\u0018\u0010-\u001a\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020,0+\u0012\u0004\u0012\u00020\t0\u00122\u0006\u0010/\u001a\u00020.H\u0003¢\u0006\u0004\b0\u00101\u001ac\u00108\u001a\u00020\t2\u0006\u00103\u001a\u0002022\u0012\u00105\u001a\u000e\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\t042\f\u00107\u001a\b\u0012\u0004\u0012\u00020\u0010062\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\b2\u001a\u0010\u000e\u001a\u0016\u0012\u0004\u0012\u00020\f\u0012\u0006\u0012\u0004\u0018\u00010\r\u0012\u0004\u0012\u00020\t0\u000bH\u0003¢\u0006\u0004\b8\u00109\u001a%\u0010<\u001a\u000e\u0012\u0004\u0012\u00020\u001c\u0012\u0004\u0012\u00020\u001c0;*\b\u0012\u0004\u0012\u00020:0\u001eH\u0000¢\u0006\u0004\b<\u0010=\u001a\u0019\u0010?\u001a\u00020\u0010*\b\u0012\u0004\u0012\u00020,0>H\u0000¢\u0006\u0004\b?\u0010@\u001a#\u0010B\u001a\u00020\t2\f\u0010A\u001a\b\u0012\u0004\u0012\u00020,0>2\u0006\u0010/\u001a\u00020.¢\u0006\u0004\bB\u0010C¨\u0006E²\u0006\u000e\u0010D\u001a\u00020\r8\n@\nX\u008a\u008e\u0002"}, m122960d2 = {"Lre/l2;", "data", "Ljl1/a;", "viewModel", "Landroidx/compose/ui/Modifier;", "modifier", "Landroidx/compose/foundation/ScrollState;", "scrollState", "Lkotlin/Function0;", "", "onDismiss", "Lkotlin/Function2;", "Lre/g3;", "Lmd0/dp;", "onAction", "Ln0/i1;", "", "onSearchFormFailure", "Lkotlin/Function1;", "onClickLink", "isE2EUIFeatureEnabled", "t", "(Lre/l2;Ljl1/a;Landroidx/compose/ui/Modifier;Landroidx/compose/foundation/ScrollState;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function2;Ln0/i1;Lkotlin/jvm/functions/Function1;ZLandroidx/compose/runtime/a;II)V", "hasDoneSubmit", "E", "(Lre/l2;Ljl1/a;Lkotlin/jvm/functions/Function2;Ln0/i1;Ln0/i1;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;II)V", "K", "(Landroidx/compose/runtime/a;I)V", "", "heading", "", "Lre/l2$f;", "subText", "A", "(Ljava/lang/String;Ljava/util/List;ZLandroidx/compose/runtime/a;II)V", "R", "(Lre/l2;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;I)V", "initialInput", "onActionSuccess", "Law3/i0;", "onSubmitFlow", "Lmd0/u40;", "context", "Luz2/d;", "Lcj/b$c;", "onSetState", "Landroidx/compose/ui/focus/y;", "focusRequester", "M", "(Lmd0/dp;Lkotlin/jvm/functions/Function2;Law3/i0;Lmd0/u40;Lkotlin/jvm/functions/Function1;Landroidx/compose/ui/focus/y;Landroidx/compose/runtime/a;II)V", "Lre/l2$b;", "immediateSheetAction", "Lkotlin/reflect/KFunction1;", "setEnabled", "Ln0/d3;", "showHeadsUp", "C", "(Lre/l2$b;Lkotlin/reflect/KFunction;Ln0/d3;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/a;I)V", "Lke/m4$a;", "", "Z", "(Ljava/util/List;)Ljava/util/Map;", "Luz2/d$c;", "X", "(Luz2/d$c;)Z", "value", "Y", "(Luz2/d$c;Landroidx/compose/ui/focus/y;)V", "lastInput", "booking-servicing_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: dl1.z */
/* loaded from: classes18.dex */
public final class C22303z {

    /* compiled from: BookingChangeLoaded.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: dl1.z$a */
    public /* synthetic */ class a extends FunctionReferenceImpl implements Function1<Boolean, Unit> {
        public a(Object obj) {
            super(1, obj, C37062a.class, "setShowHeadsUp", "setShowHeadsUp(Z)V", 0);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(Boolean bool) {
            invoke(bool.booleanValue());
            return Unit.f159932a;
        }

        public final void invoke(boolean z14) {
            ((C37062a) this.receiver).m110860x3(z14);
        }
    }

    /* compiled from: BookingChangeLoaded.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.bookingservicing.bookingchange.BookingChangeLoadedKt$BookingChangeLoaded$4$1", m123675f = "BookingChangeLoaded.kt", m123676l = {}, m123677m = "invokeSuspend")
    @SourceDebugExtension
    /* renamed from: dl1.z$b */
    public static final class b extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f77057d;

        /* renamed from: e */
        public final /* synthetic */ BookingServicingChangePresentation f77058e;

        /* renamed from: f */
        public final /* synthetic */ InterfaceC74590v f77059f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(BookingServicingChangePresentation bookingServicingChangePresentation, InterfaceC74590v interfaceC74590v, Continuation<? super b> continuation) {
            super(2, continuation);
            this.f77058e = bookingServicingChangePresentation;
            this.f77059f = interfaceC74590v;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new b(this.f77058e, this.f77059f, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            C23268a.m68194g();
            if (this.f77057d != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m122984b(obj);
            List<BookingServicingChangePresentation.DisplayAnalytic> listM201392a = this.f77058e.m201392a();
            if (listM201392a != null) {
                InterfaceC74590v interfaceC74590v = this.f77059f;
                Iterator<T> it = listM201392a.iterator();
                while (it.hasNext()) {
                    C68042r.m213549l(interfaceC74590v, ((BookingServicingChangePresentation.DisplayAnalytic) it.next()).getClientSideAnalytics());
                }
            }
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((b) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: BookingChangeLoaded.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.bookingservicing.bookingchange.BookingChangeLoadedKt$BookingChangeLoaded$5$1", m123675f = "BookingChangeLoaded.kt", m123676l = {94}, m123677m = "invokeSuspend")
    /* renamed from: dl1.z$c */
    public static final class c extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f77060d;

        /* renamed from: e */
        public final /* synthetic */ InterfaceC53426d3<AbstractC76863d<BookingServiceChangeRedirectQuery.Data>> f77061e;

        /* renamed from: f */
        public final /* synthetic */ ScrollState f77062f;

        /* renamed from: g */
        public final /* synthetic */ C3143y f77063g;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public c(InterfaceC53426d3<? extends AbstractC76863d<BookingServiceChangeRedirectQuery.Data>> interfaceC53426d3, ScrollState scrollState, C3143y c3143y, Continuation<? super c> continuation) {
            super(2, continuation);
            this.f77061e = interfaceC53426d3;
            this.f77062f = scrollState;
            this.f77063g = c3143y;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new c(this.f77061e, this.f77062f, this.f77063g, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            c cVar;
            Object objM68194g = C23268a.m68194g();
            int i14 = this.f77060d;
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                if (this.f77061e.getValue() instanceof AbstractC76863d.Success) {
                    ScrollState scrollState = this.f77062f;
                    this.f77060d = 1;
                    cVar = this;
                    if (ScrollState.m6674g(scrollState, 0, null, cVar, 2, null) == objM68194g) {
                        return objM68194g;
                    }
                }
                return Unit.f159932a;
            }
            if (i14 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m122984b(obj);
            cVar = this;
            AbstractC76863d<BookingServiceChangeRedirectQuery.Data> value = cVar.f77061e.getValue();
            Intrinsics.m123813h(value, "null cannot be cast to non-null type com.eg.shareduicore.services.EGResult.Success<com.bex.graphqlmodels.queries.BookingServiceChangeRedirectQuery.Data>");
            C22303z.m65198Y((AbstractC76863d.Success) value, cVar.f77063g);
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((c) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: BookingChangeLoaded.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: dl1.z$d */
    public /* synthetic */ class d extends FunctionReferenceImpl implements Function1<AbstractC76863d<? extends BookingServiceChangeRedirectQuery.Data>, Unit> {
        public d(Object obj) {
            super(1, obj, C37062a.class, "setResponseListener", "setResponseListener(Lcom/eg/shareduicore/services/EGResult;)V", 0);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(AbstractC76863d<? extends BookingServiceChangeRedirectQuery.Data> abstractC76863d) {
            invoke2((AbstractC76863d<BookingServiceChangeRedirectQuery.Data>) abstractC76863d);
            return Unit.f159932a;
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(AbstractC76863d<BookingServiceChangeRedirectQuery.Data> abstractC76863d) {
            ((C37062a) this.receiver).m110859w3(abstractC76863d);
        }
    }

    /* compiled from: Effects.kt */
    @Metadata(m122959d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, m122960d2 = {"dl1/z$e", "Ln0/c0;", "", "dispose", "()V", "runtime_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: dl1.z$e */
    public static final class e implements InterfaceC53418c0 {

        /* renamed from: a */
        public final /* synthetic */ C37062a f77064a;

        public e(C37062a c37062a) {
            this.f77064a = c37062a;
        }

        @Override // kotlin.InterfaceC53418c0
        public void dispose() {
            this.f77064a.m110858v3();
        }
    }

    /* compiled from: BookingChangeLoaded.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: dl1.z$f */
    public static final class f implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ BookingServicingChangePresentation.ImmediateSheetAction f77065d;

        /* renamed from: e */
        public final /* synthetic */ KFunction<Unit> f77066e;

        /* renamed from: f */
        public final /* synthetic */ InterfaceC74590v f77067f;

        /* renamed from: g */
        public final /* synthetic */ UisPrimeClientSideAnalytics f77068g;

        /* renamed from: h */
        public final /* synthetic */ Function2<BookingServicingClientActionFragment, BookingServicingChangeCriteriaInput, Unit> f77069h;

        /* renamed from: i */
        public final /* synthetic */ Function0<Unit> f77070i;

        /* JADX WARN: Multi-variable type inference failed */
        public f(BookingServicingChangePresentation.ImmediateSheetAction immediateSheetAction, KFunction<Unit> kFunction, InterfaceC74590v interfaceC74590v, UisPrimeClientSideAnalytics uisPrimeClientSideAnalytics, Function2<? super BookingServicingClientActionFragment, ? super BookingServicingChangeCriteriaInput, Unit> function2, Function0<Unit> function0) {
            this.f77065d = immediateSheetAction;
            this.f77066e = kFunction;
            this.f77067f = interfaceC74590v;
            this.f77068g = uisPrimeClientSideAnalytics;
            this.f77069h = function2;
            this.f77070i = function0;
        }

        /* renamed from: m */
        public static final Unit m65230m(BookingServicingClientActionFragment it) {
            Intrinsics.checkNotNullParameter(it, "it");
            return Unit.f159932a;
        }

        /* renamed from: n */
        public static final Unit m65231n(KFunction kFunction, InterfaceC74590v interfaceC74590v, UisPrimeClientSideAnalytics uisPrimeClientSideAnalytics, BookingServicingClientActionFragment it) {
            Intrinsics.checkNotNullParameter(it, "it");
            ((Function1) kFunction).invoke(Boolean.FALSE);
            interfaceC74590v.trackEvent(uisPrimeClientSideAnalytics.getReferrerId(), uisPrimeClientSideAnalytics.getLinkName(), vr0.f205000g.getRawValue(), C22303z.m65199Z(uisPrimeClientSideAnalytics.m120756c()));
            return Unit.f159932a;
        }

        /* renamed from: r */
        public static final Unit m65232r(Function2 function2, BookingServicingClientActionFragment it) {
            Intrinsics.checkNotNullParameter(it, "it");
            function2.invoke(it, null);
            return Unit.f159932a;
        }

        /* renamed from: v */
        public static final Unit m65233v(BookingServicingChangePresentation.ImmediateSheetAction immediateSheetAction, Function0 function0, InterfaceC74590v interfaceC74590v) {
            Iterator<T> it = immediateSheetAction.getBookingServicingSheetActionFragment().getDismissAction().getBookingServicingResourceLinkActionFragment().m203604b().iterator();
            while (it.hasNext()) {
                C68042r.m213549l(interfaceC74590v, ((BookingServicingResourceLinkActionFragment.AnalyticsList) it.next()).getClientSideAnalytics());
            }
            function0.invoke();
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            m65234k(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        /* renamed from: k */
        public final void m65234k(InterfaceC3048a interfaceC3048a, int i14) {
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1367442462, i14, -1, "com.eg.shareduicomponents.bookingservicing.bookingchange.HeadsUpPolicyPage.<anonymous> (BookingChangeLoaded.kt:291)");
            }
            BookingServicingRulesAndRestrictionsPresentation bookingServicingRulesAndRestrictionsPresentation = this.f77065d.getBookingServicingSheetActionFragment().getSheetContent().getBookingServicingRulesAndRestrictionsPresentation();
            interfaceC3048a.mo12271u(1164839159);
            Object objMo12199O = interfaceC3048a.mo12199O();
            InterfaceC3048a.Companion companion = InterfaceC3048a.INSTANCE;
            if (objMo12199O == companion.m12453a()) {
                objMo12199O = new Function1() { // from class: dl1.a0
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C22303z.f.m65230m((BookingServicingClientActionFragment) obj);
                    }
                };
                interfaceC3048a.mo12187I(objMo12199O);
            }
            Function1 function1 = (Function1) objMo12199O;
            interfaceC3048a.mo12262r();
            interfaceC3048a.mo12271u(1164840803);
            boolean zMo12268t = interfaceC3048a.mo12268t(this.f77066e) | interfaceC3048a.mo12203Q(this.f77067f) | interfaceC3048a.mo12203Q(this.f77068g);
            final KFunction<Unit> kFunction = this.f77066e;
            final InterfaceC74590v interfaceC74590v = this.f77067f;
            final UisPrimeClientSideAnalytics uisPrimeClientSideAnalytics = this.f77068g;
            Object objMo12199O2 = interfaceC3048a.mo12199O();
            if (zMo12268t || objMo12199O2 == companion.m12453a()) {
                objMo12199O2 = new Function1() { // from class: dl1.b0
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C22303z.f.m65231n(kFunction, interfaceC74590v, uisPrimeClientSideAnalytics, (BookingServicingClientActionFragment) obj);
                    }
                };
                interfaceC3048a.mo12187I(objMo12199O2);
            }
            Function1 function12 = (Function1) objMo12199O2;
            interfaceC3048a.mo12262r();
            interfaceC3048a.mo12271u(1164854158);
            boolean zMo12268t2 = interfaceC3048a.mo12268t(this.f77069h);
            final Function2<BookingServicingClientActionFragment, BookingServicingChangeCriteriaInput, Unit> function2 = this.f77069h;
            Object objMo12199O3 = interfaceC3048a.mo12199O();
            if (zMo12268t2 || objMo12199O3 == companion.m12453a()) {
                objMo12199O3 = new Function1() { // from class: dl1.c0
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C22303z.f.m65232r(function2, (BookingServicingClientActionFragment) obj);
                    }
                };
                interfaceC3048a.mo12187I(objMo12199O3);
            }
            Function1 function13 = (Function1) objMo12199O3;
            interfaceC3048a.mo12262r();
            interfaceC3048a.mo12271u(1164857243);
            boolean zMo12203Q = interfaceC3048a.mo12203Q(this.f77065d) | interfaceC3048a.mo12203Q(this.f77067f) | interfaceC3048a.mo12268t(this.f77070i);
            final BookingServicingChangePresentation.ImmediateSheetAction immediateSheetAction = this.f77065d;
            final Function0<Unit> function0 = this.f77070i;
            final InterfaceC74590v interfaceC74590v2 = this.f77067f;
            Object objMo12199O4 = interfaceC3048a.mo12199O();
            if (zMo12203Q || objMo12199O4 == companion.m12453a()) {
                objMo12199O4 = new Function0() { // from class: dl1.d0
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return C22303z.f.m65233v(immediateSheetAction, function0, interfaceC74590v2);
                    }
                };
                interfaceC3048a.mo12187I(objMo12199O4);
            }
            interfaceC3048a.mo12262r();
            C25041m.m74391d(null, bookingServicingRulesAndRestrictionsPresentation, function1, function12, function13, (Function0) objMo12199O4, interfaceC3048a, 384, 1);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
    }

    /* compiled from: BookingChangeLoaded.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lm1/e0;", "", "<anonymous>", "(Lm1/e0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.bookingservicing.bookingchange.BookingChangeLoadedKt$LoadingSection$1$1", m123675f = "BookingChangeLoaded.kt", m123676l = {}, m123677m = "invokeSuspend")
    /* renamed from: dl1.z$g */
    public static final class g extends SuspendLambda implements Function2<InterfaceC45853e0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f77071d;

        public g(Continuation<? super g> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new g(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            C23268a.m68194g();
            if (this.f77071d != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m122984b(obj);
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC45853e0 interfaceC45853e0, Continuation<? super Unit> continuation) {
            return ((g) create(interfaceC45853e0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: BookingChangeLoaded.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.bookingservicing.bookingchange.BookingChangeLoadedKt$SubmitQuery$1$1", m123675f = "BookingChangeLoaded.kt", m123676l = {Constants.SWIPE_THRESHOLD_VELOCITY}, m123677m = "invokeSuspend")
    /* renamed from: dl1.z$h */
    public static final class h extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f77072d;

        /* renamed from: e */
        public final /* synthetic */ InterfaceC5605i0<BookingServicingChangeCriteriaInput> f77073e;

        /* renamed from: f */
        public final /* synthetic */ InterfaceC0087n<BookingServiceChangeRedirectQuery.Data> f77074f;

        /* renamed from: g */
        public final /* synthetic */ ContextInput f77075g;

        /* renamed from: h */
        public final /* synthetic */ InterfaceC53449i1<BookingServicingChangeCriteriaInput> f77076h;

        /* compiled from: BookingChangeLoaded.kt */
        @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
        /* renamed from: dl1.z$h$a */
        public static final class a<T> implements InterfaceC5606j {

            /* renamed from: d */
            public final /* synthetic */ InterfaceC0087n<BookingServiceChangeRedirectQuery.Data> f77077d;

            /* renamed from: e */
            public final /* synthetic */ ContextInput f77078e;

            /* renamed from: f */
            public final /* synthetic */ InterfaceC53449i1<BookingServicingChangeCriteriaInput> f77079f;

            public a(InterfaceC0087n<BookingServiceChangeRedirectQuery.Data> interfaceC0087n, ContextInput contextInput, InterfaceC53449i1<BookingServicingChangeCriteriaInput> interfaceC53449i1) {
                this.f77077d = interfaceC0087n;
                this.f77078e = contextInput;
                this.f77079f = interfaceC53449i1;
            }

            @Override // aw3.InterfaceC5606j
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Object emit(BookingServicingChangeCriteriaInput bookingServicingChangeCriteriaInput, Continuation<? super Unit> continuation) {
                C22303z.m65188O(this.f77079f, bookingServicingChangeCriteriaInput);
                InterfaceC0087n.a.m243a(this.f77077d, new BookingServiceChangeRedirectQuery(this.f77078e, C22303z.m65187N(this.f77079f)), null, null, true, 6, null);
                return Unit.f159932a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public h(InterfaceC5605i0<BookingServicingChangeCriteriaInput> interfaceC5605i0, InterfaceC0087n<BookingServiceChangeRedirectQuery.Data> interfaceC0087n, ContextInput contextInput, InterfaceC53449i1<BookingServicingChangeCriteriaInput> interfaceC53449i1, Continuation<? super h> continuation) {
            super(2, continuation);
            this.f77073e = interfaceC5605i0;
            this.f77074f = interfaceC0087n;
            this.f77075g = contextInput;
            this.f77076h = interfaceC53449i1;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new h(this.f77073e, this.f77074f, this.f77075g, this.f77076h, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objM68194g = C23268a.m68194g();
            int i14 = this.f77072d;
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                InterfaceC5605i0<BookingServicingChangeCriteriaInput> interfaceC5605i0 = this.f77073e;
                a aVar = new a(this.f77074f, this.f77075g, this.f77076h);
                this.f77072d = 1;
                if (interfaceC5605i0.collect(aVar, this) == objM68194g) {
                    return objM68194g;
                }
            } else {
                if (i14 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.m122984b(obj);
            }
            throw new KotlinNothingValueException();
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((h) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: BookingChangeLoaded.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.bookingservicing.bookingchange.BookingChangeLoadedKt$SubmitQuery$2$1", m123675f = "BookingChangeLoaded.kt", m123676l = {260}, m123677m = "invokeSuspend")
    /* renamed from: dl1.z$i */
    public static final class i extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f77080d;

        /* renamed from: e */
        public final /* synthetic */ InterfaceC0087n<BookingServiceChangeRedirectQuery.Data> f77081e;

        /* renamed from: f */
        public final /* synthetic */ Function1<AbstractC76863d<BookingServiceChangeRedirectQuery.Data>, Unit> f77082f;

        /* compiled from: BookingChangeLoaded.kt */
        @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
        /* renamed from: dl1.z$i$a */
        public static final class a<T> implements InterfaceC5606j {

            /* renamed from: d */
            public final /* synthetic */ Function1<AbstractC76863d<BookingServiceChangeRedirectQuery.Data>, Unit> f77083d;

            /* JADX WARN: Multi-variable type inference failed */
            public a(Function1<? super AbstractC76863d<BookingServiceChangeRedirectQuery.Data>, Unit> function1) {
                this.f77083d = function1;
            }

            @Override // aw3.InterfaceC5606j
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Object emit(AbstractC76863d<BookingServiceChangeRedirectQuery.Data> abstractC76863d, Continuation<? super Unit> continuation) {
                this.f77083d.invoke(abstractC76863d);
                return Unit.f159932a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public i(InterfaceC0087n<BookingServiceChangeRedirectQuery.Data> interfaceC0087n, Function1<? super AbstractC76863d<BookingServiceChangeRedirectQuery.Data>, Unit> function1, Continuation<? super i> continuation) {
            super(2, continuation);
            this.f77081e = interfaceC0087n;
            this.f77082f = function1;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new i(this.f77081e, this.f77082f, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objM68194g = C23268a.m68194g();
            int i14 = this.f77080d;
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                InterfaceC5605i0 state = this.f77081e.getState();
                a aVar = new a(this.f77082f);
                this.f77080d = 1;
                if (state.collect(aVar, this) == objM68194g) {
                    return objM68194g;
                }
            } else {
                if (i14 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.m122984b(obj);
            }
            throw new KotlinNothingValueException();
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((i) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:40:0x006b  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x006e  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x0071  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x0079  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x00b7  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x00c3  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x00c7  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x00f4  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x0113  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x0116  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x0170  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x0232  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x023d  */
    /* JADX WARN: Removed duplicated region for block: B:94:? A[RETURN, SYNTHETIC] */
    /* renamed from: A */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m65174A(final java.lang.String r26, final java.util.List<re.BookingServicingChangePresentation.SubText> r27, boolean r28, androidx.compose.runtime.InterfaceC3048a r29, final int r30, final int r31) throws android.content.res.Resources.NotFoundException {
        /*
            Method dump skipped, instructions count: 589
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: dl1.C22303z.m65174A(java.lang.String, java.util.List, boolean, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: B */
    public static final Unit m65175B(String str, List list, boolean z14, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) throws Resources.NotFoundException {
        m65174A(str, list, z14, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: C */
    public static final void m65176C(final BookingServicingChangePresentation.ImmediateSheetAction immediateSheetAction, final KFunction<Unit> kFunction, final InterfaceC53426d3<Boolean> interfaceC53426d3, final Function0<Unit> function0, final Function2<? super BookingServicingClientActionFragment, ? super BookingServicingChangeCriteriaInput, Unit> function2, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(693816496);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(immediateSheetAction) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(kFunction) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(interfaceC53426d3) ? 256 : 128;
        }
        if ((i14 & 3072) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(function0) ? 2048 : 1024;
        }
        if ((i14 & 24576) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(function2) ? Http2.INITIAL_MAX_FRAME_SIZE : Segment.SIZE;
        }
        if ((i15 & 9363) == 9362 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(693816496, i15, -1, "com.eg.shareduicomponents.bookingservicing.bookingchange.HeadsUpPolicyPage (BookingChangeLoaded.kt:279)");
            }
            Object objMo12231e = interfaceC3048aMo12172C.mo12231e(C66903q.m209722U());
            if (objMo12231e == null) {
                throw new IllegalArgumentException("Required value was null.");
            }
            InterfaceC74590v tracking = ((InterfaceC74591w) objMo12231e).getTracking();
            if (interfaceC53426d3.getValue().booleanValue()) {
                AndroidDialog_androidKt.m15483a(function0, new C3632f(false, false, false, 3, (DefaultConstructorMarker) null), C76975c.m241308e(-1367442462, true, new f(immediateSheetAction, kFunction, tracking, immediateSheetAction.getBookingServicingSheetActionFragment().getSheet().getEgdsSheet().getCloseAnalytics().getUisPrimeClientSideAnalytics(), function2, function0), interfaceC3048aMo12172C, 54), interfaceC3048aMo12172C, ((i15 >> 9) & 14) | 432, 0);
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: dl1.y
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C22303z.m65177D(immediateSheetAction, kFunction, interfaceC53426d3, function0, function2, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: D */
    public static final Unit m65177D(BookingServicingChangePresentation.ImmediateSheetAction immediateSheetAction, KFunction kFunction, InterfaceC53426d3 interfaceC53426d3, Function0 function0, Function2 function2, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m65176C(immediateSheetAction, kFunction, interfaceC53426d3, function0, function2, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:123:0x024d  */
    /* JADX WARN: Removed duplicated region for block: B:127:0x0258  */
    /* JADX WARN: Removed duplicated region for block: B:132:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:71:0x00c5  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x00e7  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x00eb  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x00f4  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x0123  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x0134  */
    /* renamed from: E */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m65178E(re.BookingServicingChangePresentation r24, final jl1.C37062a r25, final kotlin.jvm.functions.Function2<? super re.BookingServicingClientActionFragment, ? super md0.BookingServicingChangeCriteriaInput, kotlin.Unit> r26, final kotlin.InterfaceC53449i1<java.lang.Boolean> r27, kotlin.InterfaceC53449i1<java.lang.Boolean> r28, kotlin.jvm.functions.Function1<? super re.BookingServicingClientActionFragment, kotlin.Unit> r29, androidx.compose.runtime.InterfaceC3048a r30, final int r31, final int r32) {
        /*
            Method dump skipped, instructions count: 611
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: dl1.C22303z.m65178E(re.l2, jl1.a, kotlin.jvm.functions.Function2, n0.i1, n0.i1, kotlin.jvm.functions.Function1, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: F */
    public static final Unit m65179F(BookingServicingClientActionFragment it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.f159932a;
    }

    /* renamed from: G */
    public static final Unit m65180G(Function2 function2, BookingServicingClientActionFragment action) {
        Intrinsics.checkNotNullParameter(action, "action");
        function2.invoke(action, null);
        return Unit.f159932a;
    }

    /* renamed from: H */
    public static final Unit m65181H(C37062a c37062a, List checkboxes, boolean z14) {
        Intrinsics.checkNotNullParameter(checkboxes, "checkboxes");
        c37062a.m110856t3(checkboxes);
        return Unit.f159932a;
    }

    /* renamed from: I */
    public static final Unit m65182I(InterfaceC53449i1 interfaceC53449i1, C37062a c37062a, FlightSearchCriteriaInput flightSearchCriteriaInput) {
        interfaceC53449i1.setValue(Boolean.TRUE);
        c37062a.m110857u3(flightSearchCriteriaInput);
        return Unit.f159932a;
    }

    /* renamed from: J */
    public static final Unit m65183J(BookingServicingChangePresentation bookingServicingChangePresentation, C37062a c37062a, Function2 function2, InterfaceC53449i1 interfaceC53449i1, InterfaceC53449i1 interfaceC53449i12, Function1 function1, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m65178E(bookingServicingChangePresentation, c37062a, function2, interfaceC53449i1, interfaceC53449i12, function1, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: K */
    public static final void m65184K(InterfaceC3048a interfaceC3048a, final int i14) {
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-1852400173);
        if (i14 == 0 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1852400173, i14, -1, "com.eg.shareduicomponents.bookingservicing.bookingchange.LoadingSection (BookingChangeLoaded.kt:165)");
            }
            Modifier modifierM7571f = C2043r1.m7571f(Modifier.INSTANCE, 0.0f, 1, null);
            Unit unit = Unit.f159932a;
            interfaceC3048aMo12172C.mo12271u(-813541723);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            if (objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new g(null);
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            interfaceC3048aMo12172C.mo12262r();
            Modifier modifierM144485d = C45869m0.m144485d(modifierM7571f, unit, (Function2) objMo12199O);
            InterfaceC3321k0 interfaceC3321k0M7207h = BoxKt.m7207h(InterfaceC3070c.INSTANCE.m12802e(), false);
            int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048aMo12172C, modifierM144485d);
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
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7207h, companion.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion.m14358b();
            if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
            }
            C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion.m14362f());
            C2024l c2024l = C2024l.f10204a;
            C18422e0.m45865a(null, null, true, null, interfaceC3048aMo12172C, 384, 11);
            interfaceC3048aMo12172C.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: dl1.x
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C22303z.m65185L(i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: L */
    public static final Unit m65185L(int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m65184K(interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:100:0x0199  */
    /* JADX WARN: Removed duplicated region for block: B:101:0x019c  */
    /* JADX WARN: Removed duplicated region for block: B:106:0x01ab  */
    /* JADX WARN: Removed duplicated region for block: B:109:0x01d4  */
    /* JADX WARN: Removed duplicated region for block: B:110:0x01d7  */
    /* JADX WARN: Removed duplicated region for block: B:115:0x01e5  */
    /* JADX WARN: Removed duplicated region for block: B:118:0x0205  */
    /* JADX WARN: Removed duplicated region for block: B:122:0x020f  */
    /* JADX WARN: Removed duplicated region for block: B:124:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:71:0x00bf  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x00d8  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x00dc  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x00ea  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x0102  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x0130  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x0158  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x0169  */
    /* renamed from: M */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m65186M(final md0.BookingServicingChangeCriteriaInput r21, final kotlin.jvm.functions.Function2<? super re.BookingServicingClientActionFragment, ? super md0.BookingServicingChangeCriteriaInput, kotlin.Unit> r22, final aw3.InterfaceC5605i0<md0.BookingServicingChangeCriteriaInput> r23, md0.ContextInput r24, final kotlin.jvm.functions.Function1<? super uz2.AbstractC76863d<p061cj.BookingServiceChangeRedirectQuery.Data>, kotlin.Unit> r25, final androidx.compose.p019ui.focus.C3143y r26, androidx.compose.runtime.InterfaceC3048a r27, final int r28, final int r29) {
        /*
            Method dump skipped, instructions count: 545
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: dl1.C22303z.m65186M(md0.dp, kotlin.jvm.functions.Function2, aw3.i0, md0.u40, kotlin.jvm.functions.Function1, androidx.compose.ui.focus.y, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: N */
    public static final BookingServicingChangeCriteriaInput m65187N(InterfaceC53449i1<BookingServicingChangeCriteriaInput> interfaceC53449i1) {
        return interfaceC53449i1.getValue();
    }

    /* renamed from: O */
    public static final void m65188O(InterfaceC53449i1<BookingServicingChangeCriteriaInput> interfaceC53449i1, BookingServicingChangeCriteriaInput bookingServicingChangeCriteriaInput) {
        interfaceC53449i1.setValue(bookingServicingChangeCriteriaInput);
    }

    /* renamed from: P */
    public static final Unit m65189P(Function2 function2, InterfaceC53449i1 interfaceC53449i1, BookingServicingClientActionFragment it) {
        Intrinsics.checkNotNullParameter(it, "it");
        function2.invoke(it, m65187N(interfaceC53449i1));
        return Unit.f159932a;
    }

    /* renamed from: Q */
    public static final Unit m65190Q(BookingServicingChangeCriteriaInput bookingServicingChangeCriteriaInput, Function2 function2, InterfaceC5605i0 interfaceC5605i0, ContextInput contextInput, Function1 function1, C3143y c3143y, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m65186M(bookingServicingChangeCriteriaInput, function2, interfaceC5605i0, contextInput, function1, c3143y, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: R */
    public static final void m65191R(final BookingServicingChangePresentation bookingServicingChangePresentation, final Function1<? super BookingServicingClientActionFragment, Unit> function1, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-1692897231);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(bookingServicingChangePresentation) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(function1) ? 32 : 16;
        }
        if ((i15 & 19) == 18 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1692897231, i15, -1, "com.eg.shareduicomponents.bookingservicing.bookingchange.TrailingButtonSection (BookingChangeLoaded.kt:214)");
            }
            C2008g.f fVarM7434o = C2008g.f10113a.m7434o(C18518c.f60317a.m48517z5(interfaceC3048aMo12172C, C18518c.f60318b));
            Modifier.Companion companion = Modifier.INSTANCE;
            InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(fVarM7434o, InterfaceC3070c.INSTANCE.m12808k(), interfaceC3048aMo12172C, 0);
            int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048aMo12172C, companion);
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
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7539a, companion2.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion2.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion2.m14358b();
            if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
            }
            C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion2.m14362f());
            C2044s c2044s = C2044s.f10280a;
            BookingServicingChangePresentation.PrimaryButton primaryButton = bookingServicingChangePresentation.getPrimaryButton();
            interfaceC3048aMo12172C.mo12271u(-909587949);
            if (primaryButton != null) {
                BookingServicingButtonFragment bookingServicingButtonFragment = primaryButton.getBookingServicingButtonFragment();
                interfaceC3048aMo12172C.mo12271u(873040917);
                boolean z14 = (i15 & 112) == 32;
                Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
                if (z14 || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O = new Function1() { // from class: dl1.n
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return C22303z.m65192S(function1, (BookingServicingClientActionFragment) obj);
                        }
                    };
                    interfaceC3048aMo12172C.mo12187I(objMo12199O);
                }
                interfaceC3048aMo12172C.mo12262r();
                C52458c.m164903c(null, bookingServicingButtonFragment, null, (Function1) objMo12199O, interfaceC3048aMo12172C, 0, 5);
            }
            interfaceC3048aMo12172C.mo12262r();
            BookingServicingChangePresentation.SecondaryButton secondaryButton = bookingServicingChangePresentation.getSecondaryButton();
            interfaceC3048aMo12172C.mo12271u(-909582017);
            if (secondaryButton != null) {
                BookingServicingButtonFragment bookingServicingButtonFragment2 = secondaryButton.getBookingServicingButtonFragment();
                AbstractC82441k.Secondary secondary = new AbstractC82441k.Secondary(EnumC82438h.f340253g);
                interfaceC3048aMo12172C.mo12271u(873050197);
                boolean z15 = (i15 & 112) == 32;
                Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
                if (z15 || objMo12199O2 == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O2 = new Function1() { // from class: dl1.o
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return C22303z.m65193T(function1, (BookingServicingClientActionFragment) obj);
                        }
                    };
                    interfaceC3048aMo12172C.mo12187I(objMo12199O2);
                }
                interfaceC3048aMo12172C.mo12262r();
                C52458c.m164903c(null, bookingServicingButtonFragment2, secondary, (Function1) objMo12199O2, interfaceC3048aMo12172C, 384, 1);
            }
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048aMo12172C.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: dl1.p
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C22303z.m65194U(bookingServicingChangePresentation, function1, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: S */
    public static final Unit m65192S(Function1 function1, BookingServicingClientActionFragment action) {
        Intrinsics.checkNotNullParameter(action, "action");
        function1.invoke(action);
        return Unit.f159932a;
    }

    /* renamed from: T */
    public static final Unit m65193T(Function1 function1, BookingServicingClientActionFragment action) {
        Intrinsics.checkNotNullParameter(action, "action");
        function1.invoke(action);
        return Unit.f159932a;
    }

    /* renamed from: U */
    public static final Unit m65194U(BookingServicingChangePresentation bookingServicingChangePresentation, Function1 function1, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m65191R(bookingServicingChangePresentation, function1, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: X */
    public static final boolean m65197X(@NotNull AbstractC76863d.Success<BookingServiceChangeRedirectQuery.Data> success) {
        BookingServiceChangeRedirectQuery.RedirectAction redirectAction;
        BookingServicingChangeRedirectPresentationFragment bookingServicingChangeRedirectPresentationFragment;
        Intrinsics.checkNotNullParameter(success, "<this>");
        BookingServiceChangeRedirectQuery.BookingServicingChange bookingServicingChange = success.mo240752a().getBookingServicingChange();
        return ((bookingServicingChange == null || (redirectAction = bookingServicingChange.getRedirectAction()) == null || (bookingServicingChangeRedirectPresentationFragment = redirectAction.getBookingServicingChangeRedirectPresentationFragment()) == null) ? null : bookingServicingChangeRedirectPresentationFragment.getOnBookingServicingErrorSummary()) != null;
    }

    /* renamed from: Y */
    public static final void m65198Y(@NotNull AbstractC76863d.Success<BookingServiceChangeRedirectQuery.Data> value, @NotNull C3143y focusRequester) {
        Intrinsics.checkNotNullParameter(value, "value");
        Intrinsics.checkNotNullParameter(focusRequester, "focusRequester");
        if (m65197X(value)) {
            focusRequester.m13095g();
        }
    }

    @NotNull
    /* renamed from: Z */
    public static final Map<String, String> m65199Z(@NotNull List<UisPrimeClientSideAnalytics.UisPrimeMessage> list) {
        Intrinsics.checkNotNullParameter(list, "<this>");
        List<UisPrimeClientSideAnalytics.UisPrimeMessage> list2 = list;
        LinkedHashMap linkedHashMap = new LinkedHashMap(C41123b.m123969g(C41076s.m123583e(C41064g.m123540y(list2, 10)), 16));
        for (UisPrimeClientSideAnalytics.UisPrimeMessage uisPrimeMessage : list2) {
            Pair pairM122991a = TuplesKt.m122991a(uisPrimeMessage.getSchemaName(), uisPrimeMessage.getMessageContent());
            linkedHashMap.put(pairM122991a.m122970e(), pairM122991a.m122971f());
        }
        return C41077t.m123598r(linkedHashMap, new Pair(RewardsTrackingProviderFactoryKt.EVENTS, RewardsTrackingProviderFactoryKt.ANALYTICS_MICRO_MESSAGES));
    }

    /* JADX WARN: Removed duplicated region for block: B:103:0x0135  */
    /* JADX WARN: Removed duplicated region for block: B:116:0x0167  */
    /* JADX WARN: Removed duplicated region for block: B:117:0x0169  */
    /* JADX WARN: Removed duplicated region for block: B:120:0x0170  */
    /* JADX WARN: Removed duplicated region for block: B:122:0x0179  */
    /* JADX WARN: Removed duplicated region for block: B:128:0x019d  */
    /* JADX WARN: Removed duplicated region for block: B:129:0x01a8  */
    /* JADX WARN: Removed duplicated region for block: B:131:0x01ab  */
    /* JADX WARN: Removed duplicated region for block: B:136:0x01cd  */
    /* JADX WARN: Removed duplicated region for block: B:138:0x01d5  */
    /* JADX WARN: Removed duplicated region for block: B:141:0x01e1  */
    /* JADX WARN: Removed duplicated region for block: B:144:0x01f4  */
    /* JADX WARN: Removed duplicated region for block: B:245:0x05bd  */
    /* JADX WARN: Removed duplicated region for block: B:247:0x05cd  */
    /* JADX WARN: Removed duplicated region for block: B:249:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:36:0x006f  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x0084  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x008a  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x008f  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x00a9  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x00ac  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x00c1  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x00d7  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x00df  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x00e4  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x00fd  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x0102  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x0121  */
    /* renamed from: t */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m65219t(@org.jetbrains.annotations.NotNull final re.BookingServicingChangePresentation r31, @org.jetbrains.annotations.NotNull final jl1.C37062a r32, androidx.compose.p019ui.Modifier r33, androidx.compose.foundation.ScrollState r34, kotlin.jvm.functions.Function0<kotlin.Unit> r35, @org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function2<? super re.BookingServicingClientActionFragment, ? super md0.BookingServicingChangeCriteriaInput, kotlin.Unit> r36, kotlin.InterfaceC53449i1<java.lang.Boolean> r37, kotlin.jvm.functions.Function1<? super re.BookingServicingClientActionFragment, kotlin.Unit> r38, boolean r39, androidx.compose.runtime.InterfaceC3048a r40, final int r41, final int r42) throws android.content.res.Resources.NotFoundException {
        /*
            Method dump skipped, instructions count: 1493
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: dl1.C22303z.m65219t(re.l2, jl1.a, androidx.compose.ui.Modifier, androidx.compose.foundation.ScrollState, kotlin.jvm.functions.Function0, kotlin.jvm.functions.Function2, n0.i1, kotlin.jvm.functions.Function1, boolean, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: u */
    public static final Unit m65220u() {
        return Unit.f159932a;
    }

    /* renamed from: v */
    public static final Unit m65221v(Function2 function2, BookingServicingClientActionFragment action, BookingServicingChangeCriteriaInput bookingServicingChangeCriteriaInput) {
        Intrinsics.checkNotNullParameter(action, "action");
        function2.invoke(action, bookingServicingChangeCriteriaInput);
        return Unit.f159932a;
    }

    /* renamed from: w */
    public static final Unit m65222w(Function2 function2, BookingServicingClientActionFragment it) {
        Intrinsics.checkNotNullParameter(it, "it");
        function2.invoke(it, null);
        return Unit.f159932a;
    }

    /* renamed from: x */
    public static final InterfaceC53418c0 m65223x(C37062a c37062a, C53423d0 DisposableEffect) {
        Intrinsics.checkNotNullParameter(DisposableEffect, "$this$DisposableEffect");
        return new e(c37062a);
    }

    /* renamed from: y */
    public static final Unit m65224y(BookingServicingChangePresentation bookingServicingChangePresentation, C37062a c37062a, Modifier modifier, ScrollState scrollState, Function0 function0, Function2 function2, InterfaceC53449i1 interfaceC53449i1, Function1 function1, boolean z14, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) throws Resources.NotFoundException {
        m65219t(bookingServicingChangePresentation, c37062a, modifier, scrollState, function0, function2, interfaceC53449i1, function1, z14, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: z */
    public static final Unit m65225z(BookingServicingClientActionFragment it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.f159932a;
    }
}
