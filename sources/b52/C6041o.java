package b52;

import android.content.res.Resources;
import androidx.compose.animation.InterfaceC1813g;
import androidx.compose.foundation.layout.C2008g;
import androidx.compose.foundation.layout.C2036p;
import androidx.compose.foundation.layout.C2044s;
import androidx.compose.p019ui.C3093f;
import androidx.compose.p019ui.InterfaceC3070c;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.layout.InterfaceC3321k0;
import androidx.compose.p019ui.node.InterfaceC3377c;
import androidx.compose.p019ui.platform.C3519q2;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import b52.C6041o;
import com.expediagroup.egds.components.core.composables.C18465v0;
import com.expediagroup.egds.tokens.C18518c;
import d52.C21270a;
import dl2.C22387x1;
import du3.C23268a;
import e52.C24064h;
import e52.C24071j0;
import el2.C25045d;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import ke.ClientSideAnalytics;
import kotlin.C20464f0;
import kotlin.C53447i;
import kotlin.C53451i3;
import kotlin.C53512x1;
import kotlin.FullScreenDialogData;
import kotlin.InterfaceC53449i1;
import kotlin.InterfaceC53450i2;
import kotlin.InterfaceC53486r;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.C41064g;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import md3.AbstractC52073a;
import org.jetbrains.annotations.NotNull;
import p356jr.FlightsPostPriceSummary;
import p415lq.FlightsAnalytics;
import p415lq.StandardMessagingCard;
import p587rx.PricePresentation;
import p587rx.PricePresentationFooter;
import p658v0.C76975c;
import p659v1.InterfaceC77038w;
import p760y0.SnapshotStateMap;
import s72.C68042r;
import tz2.InterfaceC74590v;
import xv3.C84086k;
import xv3.InterfaceC84103o0;

/* compiled from: FlightsPriceSummaryDialog.kt */
@Metadata(m122959d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a\u009a\u0001\u0010\u0018\u001a\u00020\u000e2\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0012\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00050\u00042\u0006\u0010\u0007\u001a\u00020\u00022\u0006\u0010\t\u001a\u00020\b2'\b\u0002\u0010\u000f\u001a!\u0012\u0015\u0012\u0013\u0018\u00010\u0002¢\u0006\f\b\u000b\u0012\b\b\f\u0012\u0004\b\b(\r\u0012\u0004\u0012\u00020\u000e\u0018\u00010\n2\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u00102\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u00122\b\b\u0002\u0010\u0015\u001a\u00020\u00142\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\u0016H\u0007¢\u0006\u0004\b\u0018\u0010\u0019\u001a\u0090\u0001\u0010\u001b\u001a\u00020\u000e2\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0012\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00050\u00042\u0006\u0010\u0007\u001a\u00020\u00022\u0006\u0010\t\u001a\u00020\u001a2'\b\u0002\u0010\u000f\u001a!\u0012\u0015\u0012\u0013\u0018\u00010\u0002¢\u0006\f\b\u000b\u0012\b\b\f\u0012\u0004\b\b(\r\u0012\u0004\u0012\u00020\u000e\u0018\u00010\n2\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u00102\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u00122\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\u0016H\u0007¢\u0006\u0004\b\u001b\u0010\u001c\u001ab\u0010\u001d\u001a\u00020\u000e2\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u00102\u0006\u0010\t\u001a\u00020\b2\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u00122'\b\u0002\u0010\u000f\u001a!\u0012\u0015\u0012\u0013\u0018\u00010\u0002¢\u0006\f\b\u000b\u0012\b\b\f\u0012\u0004\b\b(\r\u0012\u0004\u0012\u00020\u000e\u0018\u00010\n2\b\b\u0002\u0010\u0015\u001a\u00020\u0014H\u0007¢\u0006\u0004\b\u001d\u0010\u001e\u001a\u0017\u0010\u001f\u001a\u00020\u000e2\u0006\u0010\u0015\u001a\u00020\u0014H\u0003¢\u0006\u0004\b\u001f\u0010 \u001aX\u0010!\u001a\u00020\u000e2\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u00102\u0006\u0010\t\u001a\u00020\u001a2\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u00122'\b\u0002\u0010\u000f\u001a!\u0012\u0015\u0012\u0013\u0018\u00010\u0002¢\u0006\f\b\u000b\u0012\b\b\f\u0012\u0004\b\b(\r\u0012\u0004\u0012\u00020\u000e\u0018\u00010\nH\u0003¢\u0006\u0004\b!\u0010\"\u001a!\u0010&\u001a\u00020\u000e2\u0006\u0010#\u001a\u00020\u001a2\b\b\u0002\u0010%\u001a\u00020$H\u0007¢\u0006\u0004\b&\u0010'¨\u0006("}, m122960d2 = {"Llq/q2;", "dismissAnalytics", "", "title", "Ly0/x;", "", "dialogState", "dialogId", "Lrx/sc;", "pricePresentation", "Lkotlin/Function1;", "Lkotlin/ParameterName;", "name", "link", "", "messagingCardOnClick", "Llq/sh;", "signInMessagingCard", "Le52/h;", "actionHandler", "Lb52/a;", "disclaimers", "Lke/l;", "displayAnalytics", "x", "(Llq/q2;Ljava/lang/String;Ly0/x;Ljava/lang/String;Lrx/sc;Lkotlin/jvm/functions/Function1;Llq/sh;Le52/h;Lb52/a;Lke/l;Landroidx/compose/runtime/a;II)V", "Ljr/h1$q;", "p", "(Llq/q2;Ljava/lang/String;Ly0/x;Ljava/lang/String;Ljr/h1$q;Lkotlin/jvm/functions/Function1;Llq/sh;Le52/h;Lke/l;Landroidx/compose/runtime/a;II)V", "C", "(Llq/sh;Lrx/sc;Le52/h;Lkotlin/jvm/functions/Function1;Lb52/a;Landroidx/compose/runtime/a;II)V", "n", "(Lb52/a;Landroidx/compose/runtime/a;I)V", "u", "(Llq/sh;Ljr/h1$q;Le52/h;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;II)V", "data", "Landroidx/compose/ui/Modifier;", "modifier", "G", "(Ljr/h1$q;Landroidx/compose/ui/Modifier;Landroidx/compose/runtime/a;II)V", "flights_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: b52.o */
/* loaded from: classes19.dex */
public final class C6041o {

    /* compiled from: FlightsPriceSummaryDialog.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.flights.flightsinfosite.pricesummary.FlightsPriceSummaryDialogKt$FlightsPostPriceSummaryDialog$2$1", m123675f = "FlightsPriceSummaryDialog.kt", m123676l = {}, m123677m = "invokeSuspend")
    /* renamed from: b52.o$a */
    public static final class a extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f31571d;

        /* renamed from: e */
        public final /* synthetic */ InterfaceC74590v f31572e;

        /* renamed from: f */
        public final /* synthetic */ ClientSideAnalytics f31573f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(InterfaceC74590v interfaceC74590v, ClientSideAnalytics clientSideAnalytics, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f31572e = interfaceC74590v;
            this.f31573f = clientSideAnalytics;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new a(this.f31572e, this.f31573f, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            C23268a.m68194g();
            if (this.f31571d != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m122984b(obj);
            C68042r.m213549l(this.f31572e, this.f31573f);
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((a) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: FlightsPriceSummaryDialog.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.flights.flightsinfosite.pricesummary.FlightsPriceSummaryDialogKt$FlightsPostPriceSummaryDialog$3$1", m123675f = "FlightsPriceSummaryDialog.kt", m123676l = {}, m123677m = "invokeSuspend")
    /* renamed from: b52.o$b */
    public static final class b extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f31574d;

        /* renamed from: e */
        public final /* synthetic */ SnapshotStateMap<String, Boolean> f31575e;

        /* renamed from: f */
        public final /* synthetic */ String f31576f;

        /* renamed from: g */
        public final /* synthetic */ InterfaceC53449i1<Boolean> f31577g;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(SnapshotStateMap<String, Boolean> snapshotStateMap, String str, InterfaceC53449i1<Boolean> interfaceC53449i1, Continuation<? super b> continuation) {
            super(2, continuation);
            this.f31575e = snapshotStateMap;
            this.f31576f = str;
            this.f31577g = interfaceC53449i1;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new b(this.f31575e, this.f31576f, this.f31577g, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            C23268a.m68194g();
            if (this.f31574d != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m122984b(obj);
            if (Intrinsics.m123810e(this.f31575e.get(this.f31576f), Boxing.m123669a(true))) {
                this.f31577g.setValue(Boxing.m123669a(true));
            }
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((b) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: FlightsPriceSummaryDialog.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: b52.o$c */
    public static final class c implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ InterfaceC53449i1<Boolean> f31578d;

        /* renamed from: e */
        public final /* synthetic */ String f31579e;

        /* renamed from: f */
        public final /* synthetic */ InterfaceC74590v f31580f;

        /* renamed from: g */
        public final /* synthetic */ FlightsAnalytics f31581g;

        /* renamed from: h */
        public final /* synthetic */ InterfaceC84103o0 f31582h;

        /* renamed from: i */
        public final /* synthetic */ SnapshotStateMap<String, Boolean> f31583i;

        /* renamed from: j */
        public final /* synthetic */ String f31584j;

        /* renamed from: k */
        public final /* synthetic */ StandardMessagingCard f31585k;

        /* renamed from: l */
        public final /* synthetic */ FlightsPostPriceSummary.PricePresentation f31586l;

        /* renamed from: m */
        public final /* synthetic */ C24064h f31587m;

        /* renamed from: n */
        public final /* synthetic */ Function1<String, Unit> f31588n;

        /* compiled from: FlightsPriceSummaryDialog.kt */
        @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
        @SourceDebugExtension
        /* renamed from: b52.o$c$a */
        public static final class a implements Function3<InterfaceC1813g, InterfaceC3048a, Integer, Unit> {

            /* renamed from: d */
            public final /* synthetic */ String f31589d;

            /* renamed from: e */
            public final /* synthetic */ InterfaceC74590v f31590e;

            /* renamed from: f */
            public final /* synthetic */ FlightsAnalytics f31591f;

            /* renamed from: g */
            public final /* synthetic */ InterfaceC84103o0 f31592g;

            /* renamed from: h */
            public final /* synthetic */ SnapshotStateMap<String, Boolean> f31593h;

            /* renamed from: i */
            public final /* synthetic */ String f31594i;

            /* renamed from: j */
            public final /* synthetic */ InterfaceC53449i1<Boolean> f31595j;

            /* renamed from: k */
            public final /* synthetic */ StandardMessagingCard f31596k;

            /* renamed from: l */
            public final /* synthetic */ FlightsPostPriceSummary.PricePresentation f31597l;

            /* renamed from: m */
            public final /* synthetic */ C24064h f31598m;

            /* renamed from: n */
            public final /* synthetic */ Function1<String, Unit> f31599n;

            /* compiled from: FlightsPriceSummaryDialog.kt */
            @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
            /* renamed from: b52.o$c$a$a, reason: collision with other inner class name */
            public static final class C89312a implements Function2<InterfaceC3048a, Integer, Unit> {

                /* renamed from: d */
                public final /* synthetic */ StandardMessagingCard f31600d;

                /* renamed from: e */
                public final /* synthetic */ FlightsPostPriceSummary.PricePresentation f31601e;

                /* renamed from: f */
                public final /* synthetic */ C24064h f31602f;

                /* renamed from: g */
                public final /* synthetic */ Function1<String, Unit> f31603g;

                /* JADX WARN: Multi-variable type inference failed */
                public C89312a(StandardMessagingCard standardMessagingCard, FlightsPostPriceSummary.PricePresentation pricePresentation, C24064h c24064h, Function1<? super String, Unit> function1) {
                    this.f31600d = standardMessagingCard;
                    this.f31601e = pricePresentation;
                    this.f31602f = c24064h;
                    this.f31603g = function1;
                }

                /* renamed from: a */
                public final void m26857a(InterfaceC3048a interfaceC3048a, int i14) {
                    if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                        interfaceC3048a.mo12256p();
                        return;
                    }
                    if (C3049b.m12463J()) {
                        C3049b.m12472S(1333096580, i14, -1, "com.eg.shareduicomponents.flights.flightsinfosite.pricesummary.FlightsPostPriceSummaryDialog.<anonymous>.<anonymous>.<anonymous> (FlightsPriceSummaryDialog.kt:162)");
                    }
                    C6041o.m26847u(this.f31600d, this.f31601e, this.f31602f, this.f31603g, interfaceC3048a, 0, 0);
                    if (C3049b.m12463J()) {
                        C3049b.m12471R();
                    }
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
                    m26857a(interfaceC3048a, num.intValue());
                    return Unit.f159932a;
                }
            }

            /* JADX WARN: Multi-variable type inference failed */
            public a(String str, InterfaceC74590v interfaceC74590v, FlightsAnalytics flightsAnalytics, InterfaceC84103o0 interfaceC84103o0, SnapshotStateMap<String, Boolean> snapshotStateMap, String str2, InterfaceC53449i1<Boolean> interfaceC53449i1, StandardMessagingCard standardMessagingCard, FlightsPostPriceSummary.PricePresentation pricePresentation, C24064h c24064h, Function1<? super String, Unit> function1) {
                this.f31589d = str;
                this.f31590e = interfaceC74590v;
                this.f31591f = flightsAnalytics;
                this.f31592g = interfaceC84103o0;
                this.f31593h = snapshotStateMap;
                this.f31594i = str2;
                this.f31595j = interfaceC53449i1;
                this.f31596k = standardMessagingCard;
                this.f31597l = pricePresentation;
                this.f31598m = c24064h;
                this.f31599n = function1;
            }

            /* renamed from: h */
            public static final Unit m26855h(InterfaceC74590v interfaceC74590v, FlightsAnalytics flightsAnalytics, InterfaceC84103o0 interfaceC84103o0, InterfaceC53449i1 interfaceC53449i1, SnapshotStateMap snapshotStateMap, String str) {
                C6041o.m26846t(interfaceC74590v, flightsAnalytics, interfaceC84103o0, interfaceC53449i1, snapshotStateMap, str);
                return Unit.f159932a;
            }

            /* renamed from: g */
            public final void m26856g(InterfaceC1813g FullScreenDialogAnimation, InterfaceC3048a interfaceC3048a, int i14) throws Resources.NotFoundException {
                Intrinsics.checkNotNullParameter(FullScreenDialogAnimation, "$this$FullScreenDialogAnimation");
                if (C3049b.m12463J()) {
                    C3049b.m12472S(-1981911404, i14, -1, "com.eg.shareduicomponents.flights.flightsinfosite.pricesummary.FlightsPostPriceSummaryDialog.<anonymous>.<anonymous> (FlightsPriceSummaryDialog.kt:157)");
                }
                String str = this.f31589d;
                interfaceC3048a.mo12271u(1266983609);
                boolean zMo12203Q = interfaceC3048a.mo12203Q(this.f31590e) | interfaceC3048a.mo12203Q(this.f31591f) | interfaceC3048a.mo12203Q(this.f31592g) | interfaceC3048a.mo12268t(this.f31593h) | interfaceC3048a.mo12268t(this.f31594i);
                final InterfaceC74590v interfaceC74590v = this.f31590e;
                final FlightsAnalytics flightsAnalytics = this.f31591f;
                final InterfaceC84103o0 interfaceC84103o0 = this.f31592g;
                final InterfaceC53449i1<Boolean> interfaceC53449i1 = this.f31595j;
                final SnapshotStateMap<String, Boolean> snapshotStateMap = this.f31593h;
                final String str2 = this.f31594i;
                Object objMo12199O = interfaceC3048a.mo12199O();
                if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                    Function0 function0 = new Function0() { // from class: b52.p
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return C6041o.c.a.m26855h(interfaceC74590v, flightsAnalytics, interfaceC84103o0, interfaceC53449i1, snapshotStateMap, str2);
                        }
                    };
                    interfaceC3048a.mo12187I(function0);
                    objMo12199O = function0;
                }
                interfaceC3048a.mo12262r();
                C20464f0.m59693i(new FullScreenDialogData(str, null, null, null, null, (Function0) objMo12199O, C76975c.m241308e(1333096580, true, new C89312a(this.f31596k, this.f31597l, this.f31598m, this.f31599n), interfaceC3048a, 54), 0, null, 414, null), interfaceC3048a, FullScreenDialogData.f70451j);
                if (C3049b.m12463J()) {
                    C3049b.m12471R();
                }
            }

            @Override // kotlin.jvm.functions.Function3
            public /* bridge */ /* synthetic */ Unit invoke(InterfaceC1813g interfaceC1813g, InterfaceC3048a interfaceC3048a, Integer num) throws Resources.NotFoundException {
                m26856g(interfaceC1813g, interfaceC3048a, num.intValue());
                return Unit.f159932a;
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        public c(InterfaceC53449i1<Boolean> interfaceC53449i1, String str, InterfaceC74590v interfaceC74590v, FlightsAnalytics flightsAnalytics, InterfaceC84103o0 interfaceC84103o0, SnapshotStateMap<String, Boolean> snapshotStateMap, String str2, StandardMessagingCard standardMessagingCard, FlightsPostPriceSummary.PricePresentation pricePresentation, C24064h c24064h, Function1<? super String, Unit> function1) {
            this.f31578d = interfaceC53449i1;
            this.f31579e = str;
            this.f31580f = interfaceC74590v;
            this.f31581g = flightsAnalytics;
            this.f31582h = interfaceC84103o0;
            this.f31583i = snapshotStateMap;
            this.f31584j = str2;
            this.f31585k = standardMessagingCard;
            this.f31586l = pricePresentation;
            this.f31587m = c24064h;
            this.f31588n = function1;
        }

        /* renamed from: a */
        public final void m26853a(InterfaceC3048a interfaceC3048a, int i14) {
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(389987896, i14, -1, "com.eg.shareduicomponents.flights.flightsinfosite.pricesummary.FlightsPostPriceSummaryDialog.<anonymous> (FlightsPriceSummaryDialog.kt:156)");
            }
            C24071j0.m70910C(this.f31578d.getValue().booleanValue(), C76975c.m241308e(-1981911404, true, new a(this.f31579e, this.f31580f, this.f31581g, this.f31582h, this.f31583i, this.f31584j, this.f31578d, this.f31585k, this.f31586l, this.f31587m, this.f31588n), interfaceC3048a, 54), interfaceC3048a, 48);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            m26853a(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: FlightsPriceSummaryDialog.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.flights.flightsinfosite.pricesummary.FlightsPriceSummaryDialogKt$FlightsPostPriceSummaryDialog$onDismiss$1", m123675f = "FlightsPriceSummaryDialog.kt", m123676l = {}, m123677m = "invokeSuspend")
    /* renamed from: b52.o$d */
    public static final class d extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f31604d;

        /* renamed from: e */
        public final /* synthetic */ InterfaceC53449i1<Boolean> f31605e;

        /* renamed from: f */
        public final /* synthetic */ SnapshotStateMap<String, Boolean> f31606f;

        /* renamed from: g */
        public final /* synthetic */ String f31607g;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(InterfaceC53449i1<Boolean> interfaceC53449i1, SnapshotStateMap<String, Boolean> snapshotStateMap, String str, Continuation<? super d> continuation) {
            super(2, continuation);
            this.f31605e = interfaceC53449i1;
            this.f31606f = snapshotStateMap;
            this.f31607g = str;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new d(this.f31605e, this.f31606f, this.f31607g, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            C23268a.m68194g();
            if (this.f31604d != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m122984b(obj);
            this.f31605e.setValue(Boxing.m123669a(false));
            this.f31606f.put(this.f31607g, Boxing.m123669a(false));
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((d) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: FlightsPriceSummaryDialog.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.flights.flightsinfosite.pricesummary.FlightsPriceSummaryDialogKt$FlightsPriceSummaryDialog$2$1", m123675f = "FlightsPriceSummaryDialog.kt", m123676l = {}, m123677m = "invokeSuspend")
    /* renamed from: b52.o$e */
    public static final class e extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f31608d;

        /* renamed from: e */
        public final /* synthetic */ ClientSideAnalytics f31609e;

        /* renamed from: f */
        public final /* synthetic */ InterfaceC74590v f31610f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public e(ClientSideAnalytics clientSideAnalytics, InterfaceC74590v interfaceC74590v, Continuation<? super e> continuation) {
            super(2, continuation);
            this.f31609e = clientSideAnalytics;
            this.f31610f = interfaceC74590v;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new e(this.f31609e, this.f31610f, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            C23268a.m68194g();
            if (this.f31608d != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m122984b(obj);
            ClientSideAnalytics clientSideAnalytics = this.f31609e;
            if (clientSideAnalytics != null) {
                C68042r.m213549l(this.f31610f, clientSideAnalytics);
            }
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((e) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: FlightsPriceSummaryDialog.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.flights.flightsinfosite.pricesummary.FlightsPriceSummaryDialogKt$FlightsPriceSummaryDialog$3$1", m123675f = "FlightsPriceSummaryDialog.kt", m123676l = {}, m123677m = "invokeSuspend")
    /* renamed from: b52.o$f */
    public static final class f extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f31611d;

        /* renamed from: e */
        public final /* synthetic */ SnapshotStateMap<String, Boolean> f31612e;

        /* renamed from: f */
        public final /* synthetic */ String f31613f;

        /* renamed from: g */
        public final /* synthetic */ InterfaceC53449i1<Boolean> f31614g;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public f(SnapshotStateMap<String, Boolean> snapshotStateMap, String str, InterfaceC53449i1<Boolean> interfaceC53449i1, Continuation<? super f> continuation) {
            super(2, continuation);
            this.f31612e = snapshotStateMap;
            this.f31613f = str;
            this.f31614g = interfaceC53449i1;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new f(this.f31612e, this.f31613f, this.f31614g, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            C23268a.m68194g();
            if (this.f31611d != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m122984b(obj);
            if (Intrinsics.m123810e(this.f31612e.get(this.f31613f), Boxing.m123669a(true))) {
                this.f31614g.setValue(Boxing.m123669a(true));
            }
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((f) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: FlightsPriceSummaryDialog.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: b52.o$g */
    public static final class g implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ InterfaceC53449i1<Boolean> f31615d;

        /* renamed from: e */
        public final /* synthetic */ String f31616e;

        /* renamed from: f */
        public final /* synthetic */ InterfaceC74590v f31617f;

        /* renamed from: g */
        public final /* synthetic */ FlightsAnalytics f31618g;

        /* renamed from: h */
        public final /* synthetic */ InterfaceC84103o0 f31619h;

        /* renamed from: i */
        public final /* synthetic */ SnapshotStateMap<String, Boolean> f31620i;

        /* renamed from: j */
        public final /* synthetic */ String f31621j;

        /* renamed from: k */
        public final /* synthetic */ StandardMessagingCard f31622k;

        /* renamed from: l */
        public final /* synthetic */ PricePresentation f31623l;

        /* renamed from: m */
        public final /* synthetic */ C24064h f31624m;

        /* renamed from: n */
        public final /* synthetic */ Function1<String, Unit> f31625n;

        /* renamed from: o */
        public final /* synthetic */ DisclaimersCollection f31626o;

        /* compiled from: FlightsPriceSummaryDialog.kt */
        @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
        @SourceDebugExtension
        /* renamed from: b52.o$g$a */
        public static final class a implements Function3<InterfaceC1813g, InterfaceC3048a, Integer, Unit> {

            /* renamed from: d */
            public final /* synthetic */ String f31627d;

            /* renamed from: e */
            public final /* synthetic */ InterfaceC74590v f31628e;

            /* renamed from: f */
            public final /* synthetic */ FlightsAnalytics f31629f;

            /* renamed from: g */
            public final /* synthetic */ InterfaceC84103o0 f31630g;

            /* renamed from: h */
            public final /* synthetic */ SnapshotStateMap<String, Boolean> f31631h;

            /* renamed from: i */
            public final /* synthetic */ String f31632i;

            /* renamed from: j */
            public final /* synthetic */ InterfaceC53449i1<Boolean> f31633j;

            /* renamed from: k */
            public final /* synthetic */ StandardMessagingCard f31634k;

            /* renamed from: l */
            public final /* synthetic */ PricePresentation f31635l;

            /* renamed from: m */
            public final /* synthetic */ C24064h f31636m;

            /* renamed from: n */
            public final /* synthetic */ Function1<String, Unit> f31637n;

            /* renamed from: o */
            public final /* synthetic */ DisclaimersCollection f31638o;

            /* compiled from: FlightsPriceSummaryDialog.kt */
            @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
            /* renamed from: b52.o$g$a$a, reason: collision with other inner class name */
            public static final class C89313a implements Function2<InterfaceC3048a, Integer, Unit> {

                /* renamed from: d */
                public final /* synthetic */ StandardMessagingCard f31639d;

                /* renamed from: e */
                public final /* synthetic */ PricePresentation f31640e;

                /* renamed from: f */
                public final /* synthetic */ C24064h f31641f;

                /* renamed from: g */
                public final /* synthetic */ Function1<String, Unit> f31642g;

                /* renamed from: h */
                public final /* synthetic */ DisclaimersCollection f31643h;

                /* JADX WARN: Multi-variable type inference failed */
                public C89313a(StandardMessagingCard standardMessagingCard, PricePresentation pricePresentation, C24064h c24064h, Function1<? super String, Unit> function1, DisclaimersCollection disclaimersCollection) {
                    this.f31639d = standardMessagingCard;
                    this.f31640e = pricePresentation;
                    this.f31641f = c24064h;
                    this.f31642g = function1;
                    this.f31643h = disclaimersCollection;
                }

                /* renamed from: a */
                public final void m26862a(InterfaceC3048a interfaceC3048a, int i14) {
                    if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                        interfaceC3048a.mo12256p();
                        return;
                    }
                    if (C3049b.m12463J()) {
                        C3049b.m12472S(-536229650, i14, -1, "com.eg.shareduicomponents.flights.flightsinfosite.pricesummary.FlightsPriceSummaryDialog.<anonymous>.<anonymous>.<anonymous> (FlightsPriceSummaryDialog.kt:99)");
                    }
                    C6041o.m26818C(this.f31639d, this.f31640e, this.f31641f, this.f31642g, this.f31643h, interfaceC3048a, 0, 0);
                    if (C3049b.m12463J()) {
                        C3049b.m12471R();
                    }
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
                    m26862a(interfaceC3048a, num.intValue());
                    return Unit.f159932a;
                }
            }

            /* JADX WARN: Multi-variable type inference failed */
            public a(String str, InterfaceC74590v interfaceC74590v, FlightsAnalytics flightsAnalytics, InterfaceC84103o0 interfaceC84103o0, SnapshotStateMap<String, Boolean> snapshotStateMap, String str2, InterfaceC53449i1<Boolean> interfaceC53449i1, StandardMessagingCard standardMessagingCard, PricePresentation pricePresentation, C24064h c24064h, Function1<? super String, Unit> function1, DisclaimersCollection disclaimersCollection) {
                this.f31627d = str;
                this.f31628e = interfaceC74590v;
                this.f31629f = flightsAnalytics;
                this.f31630g = interfaceC84103o0;
                this.f31631h = snapshotStateMap;
                this.f31632i = str2;
                this.f31633j = interfaceC53449i1;
                this.f31634k = standardMessagingCard;
                this.f31635l = pricePresentation;
                this.f31636m = c24064h;
                this.f31637n = function1;
                this.f31638o = disclaimersCollection;
            }

            /* JADX INFO: Access modifiers changed from: private */
            /* renamed from: h */
            public static final Unit m26860h(InterfaceC74590v interfaceC74590v, FlightsAnalytics flightsAnalytics, InterfaceC84103o0 interfaceC84103o0, InterfaceC53449i1 interfaceC53449i1, SnapshotStateMap snapshotStateMap, String str) {
                C6041o.m26817B(interfaceC74590v, flightsAnalytics, interfaceC84103o0, interfaceC53449i1, snapshotStateMap, str);
                return Unit.f159932a;
            }

            /* renamed from: g */
            public final void m26861g(InterfaceC1813g FullScreenDialogAnimation, InterfaceC3048a interfaceC3048a, int i14) throws Resources.NotFoundException {
                Intrinsics.checkNotNullParameter(FullScreenDialogAnimation, "$this$FullScreenDialogAnimation");
                if (C3049b.m12463J()) {
                    C3049b.m12472S(940925694, i14, -1, "com.eg.shareduicomponents.flights.flightsinfosite.pricesummary.FlightsPriceSummaryDialog.<anonymous>.<anonymous> (FlightsPriceSummaryDialog.kt:93)");
                }
                String str = this.f31627d;
                interfaceC3048a.mo12271u(191030745);
                boolean zMo12203Q = interfaceC3048a.mo12203Q(this.f31628e) | interfaceC3048a.mo12203Q(this.f31629f) | interfaceC3048a.mo12203Q(this.f31630g) | interfaceC3048a.mo12268t(this.f31631h) | interfaceC3048a.mo12268t(this.f31632i);
                final InterfaceC74590v interfaceC74590v = this.f31628e;
                final FlightsAnalytics flightsAnalytics = this.f31629f;
                final InterfaceC84103o0 interfaceC84103o0 = this.f31630g;
                final InterfaceC53449i1<Boolean> interfaceC53449i1 = this.f31633j;
                final SnapshotStateMap<String, Boolean> snapshotStateMap = this.f31631h;
                final String str2 = this.f31632i;
                Object objMo12199O = interfaceC3048a.mo12199O();
                if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                    Function0 function0 = new Function0() { // from class: b52.q
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return C6041o.g.a.m26860h(interfaceC74590v, flightsAnalytics, interfaceC84103o0, interfaceC53449i1, snapshotStateMap, str2);
                        }
                    };
                    interfaceC3048a.mo12187I(function0);
                    objMo12199O = function0;
                }
                interfaceC3048a.mo12262r();
                C20464f0.m59693i(new FullScreenDialogData(str, null, null, null, null, (Function0) objMo12199O, C76975c.m241308e(-536229650, true, new C89313a(this.f31634k, this.f31635l, this.f31636m, this.f31637n, this.f31638o), interfaceC3048a, 54), 0, null, 414, null), interfaceC3048a, FullScreenDialogData.f70451j);
                if (C3049b.m12463J()) {
                    C3049b.m12471R();
                }
            }

            @Override // kotlin.jvm.functions.Function3
            public /* bridge */ /* synthetic */ Unit invoke(InterfaceC1813g interfaceC1813g, InterfaceC3048a interfaceC3048a, Integer num) throws Resources.NotFoundException {
                m26861g(interfaceC1813g, interfaceC3048a, num.intValue());
                return Unit.f159932a;
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        public g(InterfaceC53449i1<Boolean> interfaceC53449i1, String str, InterfaceC74590v interfaceC74590v, FlightsAnalytics flightsAnalytics, InterfaceC84103o0 interfaceC84103o0, SnapshotStateMap<String, Boolean> snapshotStateMap, String str2, StandardMessagingCard standardMessagingCard, PricePresentation pricePresentation, C24064h c24064h, Function1<? super String, Unit> function1, DisclaimersCollection disclaimersCollection) {
            this.f31615d = interfaceC53449i1;
            this.f31616e = str;
            this.f31617f = interfaceC74590v;
            this.f31618g = flightsAnalytics;
            this.f31619h = interfaceC84103o0;
            this.f31620i = snapshotStateMap;
            this.f31621j = str2;
            this.f31622k = standardMessagingCard;
            this.f31623l = pricePresentation;
            this.f31624m = c24064h;
            this.f31625n = function1;
            this.f31626o = disclaimersCollection;
        }

        /* renamed from: a */
        public final void m26858a(InterfaceC3048a interfaceC3048a, int i14) {
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-2100915806, i14, -1, "com.eg.shareduicomponents.flights.flightsinfosite.pricesummary.FlightsPriceSummaryDialog.<anonymous> (FlightsPriceSummaryDialog.kt:90)");
            }
            C24071j0.m70910C(this.f31615d.getValue().booleanValue(), C76975c.m241308e(940925694, true, new a(this.f31616e, this.f31617f, this.f31618g, this.f31619h, this.f31620i, this.f31621j, this.f31615d, this.f31622k, this.f31623l, this.f31624m, this.f31625n, this.f31626o), interfaceC3048a, 54), interfaceC3048a, 48);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            m26858a(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: FlightsPriceSummaryDialog.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.flights.flightsinfosite.pricesummary.FlightsPriceSummaryDialogKt$FlightsPriceSummaryDialog$onDismiss$1", m123675f = "FlightsPriceSummaryDialog.kt", m123676l = {}, m123677m = "invokeSuspend")
    /* renamed from: b52.o$h */
    public static final class h extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f31644d;

        /* renamed from: e */
        public final /* synthetic */ InterfaceC53449i1<Boolean> f31645e;

        /* renamed from: f */
        public final /* synthetic */ SnapshotStateMap<String, Boolean> f31646f;

        /* renamed from: g */
        public final /* synthetic */ String f31647g;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public h(InterfaceC53449i1<Boolean> interfaceC53449i1, SnapshotStateMap<String, Boolean> snapshotStateMap, String str, Continuation<? super h> continuation) {
            super(2, continuation);
            this.f31645e = interfaceC53449i1;
            this.f31646f = snapshotStateMap;
            this.f31647g = str;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new h(this.f31645e, this.f31646f, this.f31647g, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            C23268a.m68194g();
            if (this.f31644d != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m122984b(obj);
            this.f31645e.setValue(Boxing.m123669a(false));
            this.f31646f.put(this.f31647g, Boxing.m123669a(false));
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((h) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* renamed from: A */
    public static final Unit m26816A(FlightsAnalytics flightsAnalytics, String str, SnapshotStateMap snapshotStateMap, String str2, PricePresentation pricePresentation, Function1 function1, StandardMessagingCard standardMessagingCard, C24064h c24064h, DisclaimersCollection disclaimersCollection, ClientSideAnalytics clientSideAnalytics, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m26850x(flightsAnalytics, str, snapshotStateMap, str2, pricePresentation, function1, standardMessagingCard, c24064h, disclaimersCollection, clientSideAnalytics, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: B */
    public static final void m26817B(InterfaceC74590v interfaceC74590v, FlightsAnalytics flightsAnalytics, InterfaceC84103o0 interfaceC84103o0, InterfaceC53449i1<Boolean> interfaceC53449i1, SnapshotStateMap<String, Boolean> snapshotStateMap, String str) {
        C68042r.m213549l(interfaceC74590v, C21270a.m62458a(flightsAnalytics));
        C84086k.m264625d(interfaceC84103o0, null, null, new h(interfaceC53449i1, snapshotStateMap, str, null), 3, null);
    }

    /* JADX WARN: Removed duplicated region for block: B:100:0x0234  */
    /* JADX WARN: Removed duplicated region for block: B:104:0x0241  */
    /* JADX WARN: Removed duplicated region for block: B:106:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0066  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x006b  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0081  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x0087  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x00a0  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x00b0  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x00b2  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x00b4  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x00b7  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x00ba  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x00be  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x00e0  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x00f0  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x014a  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x0156  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x015a  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x0187  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x01b0  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x01df  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x01eb  */
    /* renamed from: C */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m26818C(p415lq.StandardMessagingCard r26, @org.jetbrains.annotations.NotNull final p587rx.PricePresentation r27, e52.C24064h r28, kotlin.jvm.functions.Function1<? super java.lang.String, kotlin.Unit> r29, b52.DisclaimersCollection r30, androidx.compose.runtime.InterfaceC3048a r31, final int r32, final int r33) {
        /*
            Method dump skipped, instructions count: 591
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: b52.C6041o.m26818C(lq.sh, rx.sc, e52.h, kotlin.jvm.functions.Function1, b52.a, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: D */
    public static final Unit m26819D(String str) {
        return Unit.f159932a;
    }

    /* renamed from: E */
    public static final Unit m26820E(InterfaceC77038w semantics) {
        Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
        return Unit.f159932a;
    }

    /* renamed from: F */
    public static final Unit m26821F(StandardMessagingCard standardMessagingCard, PricePresentation pricePresentation, C24064h c24064h, Function1 function1, DisclaimersCollection disclaimersCollection, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m26818C(standardMessagingCard, pricePresentation, c24064h, function1, disclaimersCollection, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: G */
    public static final void m26822G(@NotNull final FlightsPostPriceSummary.PricePresentation data, final Modifier modifier, InterfaceC3048a interfaceC3048a, final int i14, final int i15) {
        int i16;
        Intrinsics.checkNotNullParameter(data, "data");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(1406271909);
        if ((i15 & 1) != 0) {
            i16 = i14 | 6;
        } else if ((i14 & 6) == 0) {
            i16 = (interfaceC3048aMo12172C.mo12203Q(data) ? 4 : 2) | i14;
        } else {
            i16 = i14;
        }
        int i17 = i15 & 2;
        if (i17 != 0) {
            i16 |= 48;
        } else if ((i14 & 48) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12268t(modifier) ? 32 : 16;
        }
        if ((i16 & 19) == 18 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (i17 != 0) {
                modifier = Modifier.INSTANCE;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(1406271909, i16, -1, "com.eg.shareduicomponents.flights.flightsinfosite.pricesummary.PostPricePresentation (FlightsPriceSummaryDialog.kt:251)");
            }
            Modifier modifierM15206a = C3519q2.m15206a(modifier, "PricePresentation");
            InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(C2008g.f10113a.m7434o(C18518c.f60317a.m48144E5(interfaceC3048aMo12172C, C18518c.f60318b)), InterfaceC3070c.INSTANCE.m12808k(), interfaceC3048aMo12172C, 0);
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
            C22387x1.m65519e(data.getPricePresentation().m208973c(), 0.0f, 0.0f, interfaceC3048aMo12172C, 0, 6);
            PricePresentation.Footer footer = data.getPricePresentation().getFooter();
            PricePresentationFooter pricePresentationFooter = footer != null ? footer.getPricePresentationFooter() : null;
            interfaceC3048aMo12172C.mo12271u(-1276095280);
            if (pricePresentationFooter != null) {
                C25045d.m74400d(pricePresentationFooter, null, interfaceC3048aMo12172C, 0, 2);
            }
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048aMo12172C.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: b52.j
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C6041o.m26823H(data, modifier, i14, i15, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: H */
    public static final Unit m26823H(FlightsPostPriceSummary.PricePresentation pricePresentation, Modifier modifier, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m26822G(pricePresentation, modifier, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: n */
    public static final void m26840n(final DisclaimersCollection disclaimersCollection, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(1037537802);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12268t(disclaimersCollection) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i15 & 3) == 2 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(1037537802, i15, -1, "com.eg.shareduicomponents.flights.flightsinfosite.pricesummary.Disclaimers (FlightsPriceSummaryDialog.kt:209)");
            }
            List<String> listM26815a = disclaimersCollection.m26815a();
            if (!listM26815a.isEmpty()) {
                Modifier.Companion companion = Modifier.INSTANCE;
                InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(C2008g.f10113a.m7427h(), InterfaceC3070c.INSTANCE.m12808k(), interfaceC3048aMo12172C, 0);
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
                interfaceC3048aMo12172C.mo12271u(-967407939);
                List<String> list = listM26815a;
                ArrayList arrayList = new ArrayList(C41064g.m123540y(list, 10));
                Iterator<T> it = list.iterator();
                while (it.hasNext()) {
                    C18465v0.m46468a((String) it.next(), new AbstractC52073a.a(null, null, 0, null, 15, null), null, 0, 0, null, interfaceC3048aMo12172C, AbstractC52073a.a.f208125f << 3, 60);
                    arrayList.add(Unit.f159932a);
                }
                interfaceC3048aMo12172C.mo12262r();
                interfaceC3048aMo12172C.mo12244l();
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: b52.e
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C6041o.m26841o(disclaimersCollection, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: o */
    public static final Unit m26841o(DisclaimersCollection disclaimersCollection, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m26840n(disclaimersCollection, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:102:0x0139  */
    /* JADX WARN: Removed duplicated region for block: B:103:0x013b  */
    /* JADX WARN: Removed duplicated region for block: B:108:0x015d  */
    /* JADX WARN: Removed duplicated region for block: B:110:0x0160  */
    /* JADX WARN: Removed duplicated region for block: B:111:0x0162  */
    /* JADX WARN: Removed duplicated region for block: B:113:0x0166  */
    /* JADX WARN: Removed duplicated region for block: B:114:0x0168  */
    /* JADX WARN: Removed duplicated region for block: B:117:0x0170  */
    /* JADX WARN: Removed duplicated region for block: B:120:0x0183  */
    /* JADX WARN: Removed duplicated region for block: B:154:0x0272  */
    /* JADX WARN: Removed duplicated region for block: B:155:0x0274  */
    /* JADX WARN: Removed duplicated region for block: B:158:0x027a  */
    /* JADX WARN: Removed duplicated region for block: B:163:0x0289  */
    /* JADX WARN: Removed duplicated region for block: B:174:0x02fb  */
    /* JADX WARN: Removed duplicated region for block: B:176:0x0311  */
    /* JADX WARN: Removed duplicated region for block: B:178:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:66:0x00c4  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x00c9  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x00e2  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x00e7  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x0100  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x0107  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x0126  */
    /* renamed from: p */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m26842p(@org.jetbrains.annotations.NotNull final p415lq.FlightsAnalytics r26, @org.jetbrains.annotations.NotNull final java.lang.String r27, @org.jetbrains.annotations.NotNull final p760y0.SnapshotStateMap<java.lang.String, java.lang.Boolean> r28, @org.jetbrains.annotations.NotNull final java.lang.String r29, @org.jetbrains.annotations.NotNull final p356jr.FlightsPostPriceSummary.PricePresentation r30, kotlin.jvm.functions.Function1<? super java.lang.String, kotlin.Unit> r31, p415lq.StandardMessagingCard r32, e52.C24064h r33, ke.ClientSideAnalytics r34, androidx.compose.runtime.InterfaceC3048a r35, final int r36, final int r37) {
        /*
            Method dump skipped, instructions count: 793
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: b52.C6041o.m26842p(lq.q2, java.lang.String, y0.x, java.lang.String, jr.h1$q, kotlin.jvm.functions.Function1, lq.sh, e52.h, ke.l, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: q */
    public static final Unit m26843q(InterfaceC74590v interfaceC74590v, FlightsAnalytics flightsAnalytics, InterfaceC84103o0 interfaceC84103o0, InterfaceC53449i1 interfaceC53449i1, SnapshotStateMap snapshotStateMap, String str) {
        m26846t(interfaceC74590v, flightsAnalytics, interfaceC84103o0, interfaceC53449i1, snapshotStateMap, str);
        return Unit.f159932a;
    }

    /* renamed from: r */
    public static final Unit m26844r(FlightsAnalytics flightsAnalytics, String str, SnapshotStateMap snapshotStateMap, String str2, FlightsPostPriceSummary.PricePresentation pricePresentation, Function1 function1, StandardMessagingCard standardMessagingCard, C24064h c24064h, ClientSideAnalytics clientSideAnalytics, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m26842p(flightsAnalytics, str, snapshotStateMap, str2, pricePresentation, function1, standardMessagingCard, c24064h, clientSideAnalytics, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: s */
    public static final Unit m26845s(String str) {
        return Unit.f159932a;
    }

    /* renamed from: t */
    public static final void m26846t(InterfaceC74590v interfaceC74590v, FlightsAnalytics flightsAnalytics, InterfaceC84103o0 interfaceC84103o0, InterfaceC53449i1<Boolean> interfaceC53449i1, SnapshotStateMap<String, Boolean> snapshotStateMap, String str) {
        C68042r.m213549l(interfaceC74590v, C21270a.m62458a(flightsAnalytics));
        C84086k.m264625d(interfaceC84103o0, null, null, new d(interfaceC53449i1, snapshotStateMap, str, null), 3, null);
    }

    /* JADX WARN: Removed duplicated region for block: B:36:0x0061  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0066  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x007e  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x008d  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x008f  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x0092  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x0095  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x00bb  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x0115  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x0121  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x0125  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x0152  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x017a  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x017f  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x01b3  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x01bf  */
    /* JADX WARN: Removed duplicated region for block: B:87:? A[RETURN, SYNTHETIC] */
    /* renamed from: u */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m26847u(p415lq.StandardMessagingCard r23, final p356jr.FlightsPostPriceSummary.PricePresentation r24, e52.C24064h r25, kotlin.jvm.functions.Function1<? super java.lang.String, kotlin.Unit> r26, androidx.compose.runtime.InterfaceC3048a r27, final int r28, final int r29) {
        /*
            Method dump skipped, instructions count: 458
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: b52.C6041o.m26847u(lq.sh, jr.h1$q, e52.h, kotlin.jvm.functions.Function1, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: v */
    public static final Unit m26848v(String str) {
        return Unit.f159932a;
    }

    /* renamed from: w */
    public static final Unit m26849w(StandardMessagingCard standardMessagingCard, FlightsPostPriceSummary.PricePresentation pricePresentation, C24064h c24064h, Function1 function1, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m26847u(standardMessagingCard, pricePresentation, c24064h, function1, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:108:0x0148  */
    /* JADX WARN: Removed duplicated region for block: B:113:0x015d  */
    /* JADX WARN: Removed duplicated region for block: B:114:0x015f  */
    /* JADX WARN: Removed duplicated region for block: B:119:0x0181  */
    /* JADX WARN: Removed duplicated region for block: B:121:0x0184  */
    /* JADX WARN: Removed duplicated region for block: B:122:0x0186  */
    /* JADX WARN: Removed duplicated region for block: B:124:0x018a  */
    /* JADX WARN: Removed duplicated region for block: B:125:0x0195  */
    /* JADX WARN: Removed duplicated region for block: B:127:0x0199  */
    /* JADX WARN: Removed duplicated region for block: B:128:0x019b  */
    /* JADX WARN: Removed duplicated region for block: B:131:0x01a3  */
    /* JADX WARN: Removed duplicated region for block: B:134:0x01b6  */
    /* JADX WARN: Removed duplicated region for block: B:165:0x02a2  */
    /* JADX WARN: Removed duplicated region for block: B:166:0x02a4  */
    /* JADX WARN: Removed duplicated region for block: B:169:0x02aa  */
    /* JADX WARN: Removed duplicated region for block: B:174:0x02b9  */
    /* JADX WARN: Removed duplicated region for block: B:185:0x0335  */
    /* JADX WARN: Removed duplicated region for block: B:187:0x034b  */
    /* JADX WARN: Removed duplicated region for block: B:189:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:66:0x00c4  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x00c9  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x00e2  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x00e7  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x0100  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x0107  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x0122  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x0129  */
    /* renamed from: x */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m26850x(@org.jetbrains.annotations.NotNull final p415lq.FlightsAnalytics r25, @org.jetbrains.annotations.NotNull final java.lang.String r26, @org.jetbrains.annotations.NotNull final p760y0.SnapshotStateMap<java.lang.String, java.lang.Boolean> r27, @org.jetbrains.annotations.NotNull final java.lang.String r28, @org.jetbrains.annotations.NotNull final p587rx.PricePresentation r29, kotlin.jvm.functions.Function1<? super java.lang.String, kotlin.Unit> r30, p415lq.StandardMessagingCard r31, e52.C24064h r32, b52.DisclaimersCollection r33, ke.ClientSideAnalytics r34, androidx.compose.runtime.InterfaceC3048a r35, final int r36, final int r37) {
        /*
            Method dump skipped, instructions count: 851
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: b52.C6041o.m26850x(lq.q2, java.lang.String, y0.x, java.lang.String, rx.sc, kotlin.jvm.functions.Function1, lq.sh, e52.h, b52.a, ke.l, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: y */
    public static final Unit m26851y(String str) {
        return Unit.f159932a;
    }

    /* renamed from: z */
    public static final Unit m26852z(InterfaceC74590v interfaceC74590v, FlightsAnalytics flightsAnalytics, InterfaceC84103o0 interfaceC84103o0, InterfaceC53449i1 interfaceC53449i1, SnapshotStateMap snapshotStateMap, String str) {
        m26817B(interfaceC74590v, flightsAnalytics, interfaceC84103o0, interfaceC53449i1, snapshotStateMap, str);
        return Unit.f159932a;
    }
}
