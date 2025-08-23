package pw2;

import a03.C0083j;
import android.content.Context;
import android.content.res.Resources;
import androidx.compose.p019ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.p063eg.shareduicomponents.trips.C9483R;
import du3.C23268a;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import ke.ClientSideImpressionEventAnalytics;
import ke.UiLinkAction;
import kotlin.C53493s2;
import kotlin.C53498u;
import kotlin.C90423g0;
import kotlin.InterfaceC53426d3;
import kotlin.InterfaceC53492s1;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.C41062e;
import kotlin.collections.C41063f;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.EmptyCoroutineContext;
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
import md0.wj4;
import org.jetbrains.annotations.NotNull;
import pt2.C60976f;
import pt2.TripsUINavigationAction;
import rz2.C66903q;
import t50.TripsUIToast;
import tv2.AbstractC74249l0;
import tv2.C74226a;
import tv2.C74247k0;
import tv2.C74251m0;
import tv2.C74268v;
import tv2.C74273y;
import tv2.TripsToastSignalPayload;
import tz2.InterfaceC74575g;
import u90.RefreshItineraryItem;
import u90.RemoveItineraryItem;
import uz2.AbstractC76863d;
import vj0.InterfaceC77834c;
import vj0.InterfaceC77835d;
import vu2.InterfaceC78415a;
import w90.SharedUIAndroid_TripsRefreshItineraryItemMutation;
import w90.SharedUIAndroid_TripsRemoveItineraryItemMutation;
import xv3.InterfaceC84046b2;
import xv3.InterfaceC84103o0;

/* compiled from: RefreshRemoveItineraryItemMutation.kt */
@Metadata(m122959d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a-\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u00042\b\b\u0002\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0002H\u0007¢\u0006\u0004\b\u0007\u0010\b\u001a\u0019\u0010\n\u001a\u00020\t2\b\b\u0002\u0010\u0001\u001a\u00020\u0000H\u0007¢\u0006\u0004\b\n\u0010\u000b\u001aS\u0010\u0017\u001a\u00020\u00132\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\r0\f2\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0003\u001a\u00020\u00022\u001c\u0010\u0014\u001a\u0018\u0012\u000e\u0012\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00120\u0011\u0012\u0004\u0012\u00020\u00130\u00042\u0006\u0010\u0016\u001a\u00020\u0015H\u0002¢\u0006\u0004\b\u0017\u0010\u0018\u001aS\u0010\u001a\u001a\u00020\u00132\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\r0\f2\u0006\u0010\u0010\u001a\u00020\u00192\u0006\u0010\u0003\u001a\u00020\u00022\u001c\u0010\u0014\u001a\u0018\u0012\u000e\u0012\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00120\u0011\u0012\u0004\u0012\u00020\u00130\u00042\u0006\u0010\u0016\u001a\u00020\u0015H\u0000¢\u0006\u0004\b\u001a\u0010\u001b¨\u0006\u001c"}, m122960d2 = {"Lvj0/d;", "egSignalProvider", "La03/j;", "mutationsViewModel", "Lkotlin/Function1;", "Lpw2/e;", "Lvu2/a;", "h", "(Lvj0/d;La03/j;Landroidx/compose/runtime/a;II)Lkotlin/jvm/functions/Function1;", "", "e", "(Lvj0/d;Landroidx/compose/runtime/a;II)Z", "Lkotlin/Function0;", "Lmd0/u40;", "contextInput", "Lu90/j$c;", "primer", "", "Ltv2/l0;", "", "signalsEmitter", "Landroid/content/Context;", "context", PhoneLaunchActivity.TAG, "(Lkotlin/jvm/functions/Function0;Lu90/j$c;La03/j;Lkotlin/jvm/functions/Function1;Landroid/content/Context;)V", "Lu90/o$c;", "j", "(Lkotlin/jvm/functions/Function0;Lu90/o$c;La03/j;Lkotlin/jvm/functions/Function1;Landroid/content/Context;)V", "trips_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: pw2.i */
/* loaded from: classes2.dex */
public final class C61397i {

    /* compiled from: TripsEGSignalProcessing.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: pw2.i$a */
    public static final class a implements Function1<C74273y, Boolean> {

        /* renamed from: d */
        public final /* synthetic */ Collection f244175d;

        public a(Collection collection) {
            this.f244175d = collection;
        }

        @Override // kotlin.jvm.functions.Function1
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Boolean invoke(C74273y receivedSignal) {
            Intrinsics.checkNotNullParameter(receivedSignal, "receivedSignal");
            Collection collection = this.f244175d;
            boolean z14 = false;
            if (!(collection instanceof Collection) || !collection.isEmpty()) {
                Iterator it = collection.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        break;
                    }
                    InterfaceC77834c interfaceC77834c = (InterfaceC77834c) it.next();
                    if (Intrinsics.m123810e(receivedSignal.getTopic(), interfaceC77834c.getTopic()) && Intrinsics.m123810e(receivedSignal.getPayload(), interfaceC77834c.getPayload())) {
                        z14 = true;
                        break;
                    }
                }
            }
            return Boolean.valueOf(z14);
        }
    }

    /* compiled from: TripsEGSignalProcessing.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: pw2.i$b */
    public static final class b implements Function1<C74273y, Boolean> {

        /* renamed from: d */
        public final /* synthetic */ Collection f244176d;

        public b(Collection collection) {
            this.f244176d = collection;
        }

        @Override // kotlin.jvm.functions.Function1
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Boolean invoke(C74273y receivedSignal) {
            Intrinsics.checkNotNullParameter(receivedSignal, "receivedSignal");
            Collection collection = this.f244176d;
            boolean z14 = false;
            if (!(collection instanceof Collection) || !collection.isEmpty()) {
                Iterator it = collection.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        break;
                    }
                    InterfaceC77834c interfaceC77834c = (InterfaceC77834c) it.next();
                    if (Intrinsics.m123810e(receivedSignal.getTopic(), interfaceC77834c.getTopic()) && Intrinsics.m123810e(receivedSignal.getPayload(), interfaceC77834c.getPayload())) {
                        z14 = true;
                        break;
                    }
                }
            }
            return Boolean.valueOf(z14);
        }
    }

    /* compiled from: TripsEGSignalProcessing.kt */
    @Metadata(m122959d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u0002*\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m122960d2 = {"Ln0/s1;", "", "", "<anonymous>", "(Ln0/s1;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.trips.signals.TripsEGSignalProcessingKt$isProcessing$currentlyInProgress$2$1", m123675f = "TripsEGSignalProcessing.kt", m123676l = {83}, m123677m = "invokeSuspend")
    /* renamed from: pw2.i$c */
    public static final class c extends SuspendLambda implements Function2<InterfaceC53492s1<Integer>, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f244177d;

        /* renamed from: e */
        public /* synthetic */ Object f244178e;

        /* renamed from: f */
        public final /* synthetic */ InterfaceC77835d f244179f;

        /* renamed from: g */
        public final /* synthetic */ InterfaceC84103o0 f244180g;

        /* renamed from: h */
        public final /* synthetic */ InterfaceC53426d3 f244181h;

        /* renamed from: i */
        public final /* synthetic */ InterfaceC53426d3 f244182i;

        /* compiled from: TripsEGSignalProcessing.kt */
        @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
        /* renamed from: pw2.i$c$a */
        public static final class a implements Function1<C74273y, Unit> {

            /* renamed from: d */
            public final /* synthetic */ InterfaceC53492s1<Integer> f244183d;

            /* renamed from: e */
            public final /* synthetic */ InterfaceC53426d3 f244184e;

            /* renamed from: f */
            public final /* synthetic */ InterfaceC53426d3 f244185f;

            public a(InterfaceC53492s1 interfaceC53492s1, InterfaceC53426d3 interfaceC53426d3, InterfaceC53426d3 interfaceC53426d32) {
                this.f244184e = interfaceC53426d3;
                this.f244185f = interfaceC53426d32;
                this.f244183d = interfaceC53492s1;
            }

            /* renamed from: a */
            public final void m191840a(C74273y signal) {
                Intrinsics.checkNotNullParameter(signal, "signal");
                if (((Boolean) C74251m0.m233996d(this.f244184e).invoke(signal)).booleanValue()) {
                    this.f244183d.setValue(Integer.valueOf(this.f244183d.getValue().intValue() + 1));
                } else if (this.f244183d.getValue().intValue() != 0 && ((Boolean) C74251m0.m233997e(this.f244185f).invoke(signal)).booleanValue()) {
                    this.f244183d.setValue(Integer.valueOf(this.f244183d.getValue().intValue() - 1));
                }
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(C74273y c74273y) {
                m191840a(c74273y);
                return Unit.f159932a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(InterfaceC77835d interfaceC77835d, InterfaceC84103o0 interfaceC84103o0, InterfaceC53426d3 interfaceC53426d3, InterfaceC53426d3 interfaceC53426d32, Continuation continuation) {
            super(2, continuation);
            this.f244179f = interfaceC77835d;
            this.f244180g = interfaceC84103o0;
            this.f244181h = interfaceC53426d3;
            this.f244182i = interfaceC53426d32;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            c cVar = new c(this.f244179f, this.f244180g, this.f244181h, this.f244182i, continuation);
            cVar.f244178e = obj;
            return cVar;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objM68194g = C23268a.m68194g();
            int i14 = this.f244177d;
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                InterfaceC84046b2 interfaceC84046b2M244739a = InterfaceC77835d.a.m244739a(this.f244179f, Reflection.m123839c(C74273y.class), this.f244180g, null, null, new a((InterfaceC53492s1) this.f244178e, this.f244181h, this.f244182i), 12, null);
                this.f244177d = 1;
                if (interfaceC84046b2M244739a.mo264435l0(this) == objM68194g) {
                    return objM68194g;
                }
            } else {
                if (i14 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.m122984b(obj);
            }
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC53492s1<Integer> interfaceC53492s1, Continuation<? super Unit> continuation) {
            return ((c) create(interfaceC53492s1, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: RefreshRemoveItineraryItemMutation.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: pw2.i$d */
    public /* synthetic */ class d extends FunctionReferenceImpl implements Function0<ContextInput> {
        public d(Object obj) {
            super(0, obj, InterfaceC74575g.class, "contextInput", "contextInput()Lcom/bex/graphqlmodels/type/ContextInput;", 0);
        }

        @Override // kotlin.jvm.functions.Function0
        /* renamed from: r, reason: merged with bridge method [inline-methods] */
        public final ContextInput invoke() {
            return ((InterfaceC74575g) this.receiver).contextInput();
        }
    }

    /* renamed from: e */
    public static final boolean m191831e(InterfaceC77835d interfaceC77835d, InterfaceC3048a interfaceC3048a, int i14, int i15) {
        interfaceC3048a.mo12271u(-1603817326);
        if ((i15 & 1) != 0) {
            interfaceC77835d = (InterfaceC77835d) interfaceC3048a.mo12231e(C66903q.m209713L());
        }
        InterfaceC77835d interfaceC77835d2 = interfaceC77835d;
        if (C3049b.m12463J()) {
            C3049b.m12472S(-1603817326, i14, -1, "com.eg.shareduicomponents.trips.tripItinerary.isRefreshRemoveTripItemMutationProcessing (RefreshRemoveItineraryItemMutation.kt:53)");
        }
        C74226a c74226a = C74226a.f299965a;
        List listM123518e = C41062e.m123518e(c74226a.m233935c());
        List listM123530q = C41063f.m123530q(c74226a.m233933a(), c74226a.m233934b());
        interfaceC3048a.mo12271u(-1205619408);
        C74251m0.m233999g(listM123518e, listM123530q);
        interfaceC3048a.mo12271u(-94604666);
        boolean zMo12203Q = interfaceC3048a.mo12203Q(listM123518e);
        Object objMo12199O = interfaceC3048a.mo12199O();
        if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
            objMo12199O = new a(listM123518e);
            interfaceC3048a.mo12187I(objMo12199O);
        }
        Function1 function1 = (Function1) objMo12199O;
        interfaceC3048a.mo12262r();
        interfaceC3048a.mo12271u(-94598394);
        boolean zMo12203Q2 = interfaceC3048a.mo12203Q(listM123530q);
        Object objMo12199O2 = interfaceC3048a.mo12199O();
        if (zMo12203Q2 || objMo12199O2 == InterfaceC3048a.INSTANCE.m12453a()) {
            objMo12199O2 = new b(listM123530q);
            interfaceC3048a.mo12187I(objMo12199O2);
        }
        Function1 function12 = (Function1) objMo12199O2;
        interfaceC3048a.mo12262r();
        interfaceC3048a.mo12271u(-1523871414);
        Object objMo12199O3 = interfaceC3048a.mo12199O();
        InterfaceC3048a.Companion companion = InterfaceC3048a.INSTANCE;
        if (objMo12199O3 == companion.m12453a()) {
            Object c53498u = new C53498u(C90423g0.m167431k(EmptyCoroutineContext.f160155d, interfaceC3048a));
            interfaceC3048a.mo12187I(c53498u);
            objMo12199O3 = c53498u;
        }
        InterfaceC84103o0 coroutineScope = ((C53498u) objMo12199O3).getCoroutineScope();
        InterfaceC53426d3 interfaceC53426d3M167631r = C53493s2.m167631r(function1, interfaceC3048a, 0);
        InterfaceC53426d3 interfaceC53426d3M167631r2 = C53493s2.m167631r(function12, interfaceC3048a, 0);
        interfaceC3048a.mo12271u(-94548711);
        boolean zMo12203Q3 = interfaceC3048a.mo12203Q(interfaceC77835d2) | interfaceC3048a.mo12203Q(coroutineScope) | interfaceC3048a.mo12268t(interfaceC53426d3M167631r) | interfaceC3048a.mo12268t(interfaceC53426d3M167631r2);
        Object objMo12199O4 = interfaceC3048a.mo12199O();
        if (zMo12203Q3 || objMo12199O4 == companion.m12453a()) {
            objMo12199O4 = new c(interfaceC77835d2, coroutineScope, interfaceC53426d3M167631r, interfaceC53426d3M167631r2, null);
            interfaceC3048a.mo12187I(objMo12199O4);
        }
        interfaceC3048a.mo12262r();
        boolean z14 = C74251m0.m233998f(C53493s2.m167628o(0, (Function2) objMo12199O4, interfaceC3048a, 6)) > 0;
        interfaceC3048a.mo12262r();
        interfaceC3048a.mo12262r();
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
        return z14;
    }

    /* renamed from: f */
    public static final void m191832f(Function0<ContextInput> function0, RefreshItineraryItem.Primer primer, C0083j c0083j, final Function1<? super List<? extends AbstractC74249l0<?>>, Unit> function1, final Context context) {
        C0083j.m233s3(c0083j, new SharedUIAndroid_TripsRefreshItineraryItemMutation(function0.invoke(), primer.getItineraryId(), primer.getItineraryItemId()), null, new Function1() { // from class: pw2.g
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return C61397i.m191833g(function1, context, (AbstractC76863d) obj);
            }
        }, 2, null);
    }

    /* renamed from: g */
    public static final Unit m191833g(Function1 function1, Context context, AbstractC76863d result) throws Resources.NotFoundException {
        String string;
        String string2;
        TripsUIToast.Analytics analytics;
        TripsUIToast.Action action;
        UiLinkAction uiLinkAction;
        SharedUIAndroid_TripsRefreshItineraryItemMutation.TripsRefreshItineraryItem dVarM248032a;
        UiLinkAction uiLinkAction2;
        Intrinsics.checkNotNullParameter(result, "result");
        ClientSideImpressionEventAnalytics clientSideImpressionEventAnalytics = null;
        tripsUINavigationActionM190426a = null;
        TripsUINavigationAction tripsUINavigationActionM190426a = null;
        clientSideImpressionEventAnalytics = null;
        if (result instanceof AbstractC76863d.Success) {
            function1.invoke(C41062e.m123518e(C74226a.f299965a.m233933a()));
            AbstractC76863d.Success success = (AbstractC76863d.Success) result;
            if (((SharedUIAndroid_TripsRefreshItineraryItemMutation.Data) success.mo240752a()).getTripsRefreshItineraryItem().getStatus() == wj4.f205465h) {
                function1.invoke(C41062e.m123518e(new C74268v()));
            }
            TripsUIToast tripsUIToastM191752p = C61364d1.m191752p(((SharedUIAndroid_TripsRefreshItineraryItemMutation.Data) success.mo240752a()).getTripsRefreshItineraryItem());
            if (tripsUIToastM191752p != null) {
                String text = tripsUIToastM191752p.getText();
                String actionText = tripsUIToastM191752p.getActionText();
                TripsUIToast.Action action2 = tripsUIToastM191752p.getAction();
                if (action2 != null && (uiLinkAction2 = action2.getUiLinkAction()) != null) {
                    tripsUINavigationActionM190426a = C60976f.m190426a(uiLinkAction2);
                }
                function1.invoke(C41062e.m123518e(new C74247k0(new TripsToastSignalPayload(text, actionText, tripsUINavigationActionM190426a, null, null, tripsUIToastM191752p.getAnalytics().getClientSideImpressionEventAnalytics(), false, null, 216, null))));
            }
        } else if (result instanceof AbstractC76863d.Loading) {
            function1.invoke(C41062e.m123518e(C74226a.f299965a.m233935c()));
        } else {
            if (!(result instanceof AbstractC76863d.Error)) {
                throw new NoWhenBranchMatchedException();
            }
            function1.invoke(C41062e.m123518e(C74226a.f299965a.m233934b()));
            Resources resources = context.getResources();
            SharedUIAndroid_TripsRefreshItineraryItemMutation.Data bVar = (SharedUIAndroid_TripsRefreshItineraryItemMutation.Data) ((AbstractC76863d.Error) result).mo240752a();
            TripsUIToast tripsUIToastM191752p2 = (bVar == null || (dVarM248032a = bVar.getTripsRefreshItineraryItem()) == null) ? null : C61364d1.m191752p(dVarM248032a);
            if (tripsUIToastM191752p2 == null || (string = tripsUIToastM191752p2.getText()) == null) {
                string = resources.getString(C9483R.string.error_message_try_again);
                Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            }
            if (tripsUIToastM191752p2 == null || (string2 = tripsUIToastM191752p2.getActionText()) == null) {
                string2 = resources.getString(C9483R.string.ok_text);
                Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
            }
            TripsUINavigationAction tripsUINavigationActionM190426a2 = (tripsUIToastM191752p2 == null || (action = tripsUIToastM191752p2.getAction()) == null || (uiLinkAction = action.getUiLinkAction()) == null) ? null : C60976f.m190426a(uiLinkAction);
            if (tripsUIToastM191752p2 != null && (analytics = tripsUIToastM191752p2.getAnalytics()) != null) {
                clientSideImpressionEventAnalytics = analytics.getClientSideImpressionEventAnalytics();
            }
            function1.invoke(C41062e.m123518e(new C74247k0(new TripsToastSignalPayload(string, string2, tripsUINavigationActionM190426a2, null, null, clientSideImpressionEventAnalytics, false, null, 216, null))));
        }
        return Unit.f159932a;
    }

    @NotNull
    /* renamed from: h */
    public static final Function1<RefreshRemoveItineraryItemInput, InterfaceC78415a> m191834h(final InterfaceC77835d interfaceC77835d, @NotNull C0083j mutationsViewModel, InterfaceC3048a interfaceC3048a, int i14, int i15) {
        Intrinsics.checkNotNullParameter(mutationsViewModel, "mutationsViewModel");
        interfaceC3048a.mo12271u(1954529075);
        boolean z14 = true;
        if ((i15 & 1) != 0) {
            interfaceC77835d = (InterfaceC77835d) interfaceC3048a.mo12231e(C66903q.m209713L());
        }
        if (C3049b.m12463J()) {
            C3049b.m12472S(1954529075, i14, -1, "com.eg.shareduicomponents.trips.tripItinerary.refreshRemoveItineraryItemMutation (RefreshRemoveItineraryItemMutation.kt:33)");
        }
        InterfaceC74575g interfaceC74575g = (InterfaceC74575g) interfaceC3048a.mo12231e(C66903q.m209712K());
        Context context = (Context) interfaceC3048a.mo12231e(AndroidCompositionLocals_androidKt.m14820g());
        interfaceC3048a.mo12271u(-46785772);
        boolean zMo12268t = interfaceC3048a.mo12268t(interfaceC74575g);
        if ((((i14 & 112) ^ 48) <= 32 || !interfaceC3048a.mo12268t(mutationsViewModel)) && (i14 & 48) != 32) {
            z14 = false;
        }
        boolean z15 = zMo12268t | z14;
        Object objMo12199O = interfaceC3048a.mo12199O();
        if (z15 || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
            objMo12199O = new C61411k(mutationsViewModel, new d(interfaceC74575g), new Function1() { // from class: pw2.f
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return C61397i.m191835i(interfaceC77835d, (List) obj);
                }
            }, context);
            interfaceC3048a.mo12187I(objMo12199O);
        }
        C61411k c61411k = (C61411k) objMo12199O;
        interfaceC3048a.mo12262r();
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
        return c61411k;
    }

    /* renamed from: i */
    public static final Unit m191835i(InterfaceC77835d interfaceC77835d, List signals) {
        Intrinsics.checkNotNullParameter(signals, "signals");
        Iterator it = signals.iterator();
        while (it.hasNext()) {
            interfaceC77835d.publish((AbstractC74249l0) it.next());
        }
        return Unit.f159932a;
    }

    /* renamed from: j */
    public static final void m191836j(@NotNull Function0<ContextInput> contextInput, @NotNull RemoveItineraryItem.Primer primer, @NotNull C0083j mutationsViewModel, @NotNull final Function1<? super List<? extends AbstractC74249l0<?>>, Unit> signalsEmitter, @NotNull final Context context) {
        Intrinsics.checkNotNullParameter(contextInput, "contextInput");
        Intrinsics.checkNotNullParameter(primer, "primer");
        Intrinsics.checkNotNullParameter(mutationsViewModel, "mutationsViewModel");
        Intrinsics.checkNotNullParameter(signalsEmitter, "signalsEmitter");
        Intrinsics.checkNotNullParameter(context, "context");
        C0083j.m233s3(mutationsViewModel, new SharedUIAndroid_TripsRemoveItineraryItemMutation(contextInput.invoke(), primer.getItineraryId(), primer.getItineraryItemId()), null, new Function1() { // from class: pw2.h
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return C61397i.m191837k(signalsEmitter, context, (AbstractC76863d) obj);
            }
        }, 2, null);
    }

    /* renamed from: k */
    public static final Unit m191837k(Function1 function1, Context context, AbstractC76863d result) throws Resources.NotFoundException {
        String string;
        String string2;
        TripsUIToast.Analytics analytics;
        TripsUIToast.Action action;
        UiLinkAction uiLinkAction;
        SharedUIAndroid_TripsRemoveItineraryItemMutation.TripsRemoveItineraryItem dVarM248041a;
        UiLinkAction uiLinkAction2;
        Intrinsics.checkNotNullParameter(result, "result");
        ClientSideImpressionEventAnalytics clientSideImpressionEventAnalytics = null;
        tripsUINavigationActionM190426a = null;
        TripsUINavigationAction tripsUINavigationActionM190426a = null;
        clientSideImpressionEventAnalytics = null;
        if (result instanceof AbstractC76863d.Success) {
            function1.invoke(C41062e.m123518e(C74226a.f299965a.m233933a()));
            AbstractC76863d.Success success = (AbstractC76863d.Success) result;
            if (((SharedUIAndroid_TripsRemoveItineraryItemMutation.Data) success.mo240752a()).getTripsRemoveItineraryItem().getStatus() == wj4.f205465h) {
                function1.invoke(C41062e.m123518e(new C74268v()));
            }
            TripsUIToast tripsUIToastM191753q = C61364d1.m191753q(((SharedUIAndroid_TripsRemoveItineraryItemMutation.Data) success.mo240752a()).getTripsRemoveItineraryItem());
            if (tripsUIToastM191753q != null) {
                String text = tripsUIToastM191753q.getText();
                String actionText = tripsUIToastM191753q.getActionText();
                TripsUIToast.Action action2 = tripsUIToastM191753q.getAction();
                if (action2 != null && (uiLinkAction2 = action2.getUiLinkAction()) != null) {
                    tripsUINavigationActionM190426a = C60976f.m190426a(uiLinkAction2);
                }
                function1.invoke(C41062e.m123518e(new C74247k0(new TripsToastSignalPayload(text, actionText, tripsUINavigationActionM190426a, null, null, tripsUIToastM191753q.getAnalytics().getClientSideImpressionEventAnalytics(), false, null, 216, null))));
            }
        } else if (result instanceof AbstractC76863d.Loading) {
            function1.invoke(C41062e.m123518e(C74226a.f299965a.m233935c()));
        } else {
            if (!(result instanceof AbstractC76863d.Error)) {
                throw new NoWhenBranchMatchedException();
            }
            function1.invoke(C41062e.m123518e(C74226a.f299965a.m233934b()));
            Resources resources = context.getResources();
            SharedUIAndroid_TripsRemoveItineraryItemMutation.Data bVar = (SharedUIAndroid_TripsRemoveItineraryItemMutation.Data) ((AbstractC76863d.Error) result).mo240752a();
            TripsUIToast tripsUIToastM191753q2 = (bVar == null || (dVarM248041a = bVar.getTripsRemoveItineraryItem()) == null) ? null : C61364d1.m191753q(dVarM248041a);
            if (tripsUIToastM191753q2 == null || (string = tripsUIToastM191753q2.getText()) == null) {
                string = resources.getString(C9483R.string.error_message_try_again);
                Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            }
            if (tripsUIToastM191753q2 == null || (string2 = tripsUIToastM191753q2.getActionText()) == null) {
                string2 = resources.getString(C9483R.string.ok_text);
                Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
            }
            TripsUINavigationAction tripsUINavigationActionM190426a2 = (tripsUIToastM191753q2 == null || (action = tripsUIToastM191753q2.getAction()) == null || (uiLinkAction = action.getUiLinkAction()) == null) ? null : C60976f.m190426a(uiLinkAction);
            if (tripsUIToastM191753q2 != null && (analytics = tripsUIToastM191753q2.getAnalytics()) != null) {
                clientSideImpressionEventAnalytics = analytics.getClientSideImpressionEventAnalytics();
            }
            function1.invoke(C41062e.m123518e(new C74247k0(new TripsToastSignalPayload(string, string2, tripsUINavigationActionM190426a2, null, null, clientSideImpressionEventAnalytics, false, null, 216, null))));
        }
        return Unit.f159932a;
    }
}
