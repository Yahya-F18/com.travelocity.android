package fu2;

import android.content.Context;
import androidx.compose.foundation.C2258n;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.C1998d1;
import androidx.compose.foundation.layout.C2008g;
import androidx.compose.foundation.layout.C2024l;
import androidx.compose.foundation.layout.C2036p;
import androidx.compose.foundation.layout.C2043r1;
import androidx.compose.foundation.layout.C2044s;
import androidx.compose.foundation.layout.C2049t1;
import androidx.compose.foundation.layout.InterfaceC2021k;
import androidx.compose.foundation.lazy.C2079a0;
import androidx.compose.foundation.lazy.LazyListState;
import androidx.compose.p019ui.C3093f;
import androidx.compose.p019ui.InterfaceC3070c;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.layout.InterfaceC3321k0;
import androidx.compose.p019ui.node.InterfaceC3377c;
import androidx.compose.p019ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.p019ui.platform.C3519q2;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import aw3.C5608k;
import aw3.InterfaceC5604i;
import aw3.InterfaceC5606j;
import com.expedia.bookings.utils.Constants;
import com.expediagroup.egds.components.core.composables.AbstractC18442m;
import com.expediagroup.egds.components.core.composables.C18444n;
import com.expediagroup.egds.components.core.composables.C18465v0;
import com.expediagroup.egds.components.core.composables.EGDSButtonKt;
import com.expediagroup.egds.tokens.C18515R;
import com.expediagroup.egds.tokens.C18518c;
import db2.C21541d;
import du3.C23268a;
import fu2.C28045w;
import ge.EgdsHeading;
import ic3.EnumC34049a;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import ke.ClientSideAnalytics;
import ke.UiLinkAction;
import kotlin.C53447i;
import kotlin.C53451i3;
import kotlin.C53493s2;
import kotlin.C53512x1;
import kotlin.C53513x2;
import kotlin.C90423g0;
import kotlin.InterfaceC53426d3;
import kotlin.InterfaceC53449i1;
import kotlin.InterfaceC53450i2;
import kotlin.InterfaceC53486r;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.C41064g;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import md0.um0;
import md3.AbstractC52073a;
import md3.EnumC52076d;
import o50.SharedUIAndroid_EventsRecommendationQuery;
import okhttp3.internal.p482ws.WebSocketProtocol;
import org.jetbrains.annotations.NotNull;
import org.joda.time.DateTimeConstants;
import p658v0.C76975c;
import p658v0.InterfaceC76973a;
import p659v1.C77024i;
import p659v1.C77028m;
import p659v1.C77035t;
import p659v1.InterfaceC77038w;
import pq1.C60875j;
import qq1.C62931l;
import rz2.C66903q;
import s72.C68042r;
import tz2.C74592x;
import tz2.InterfaceC74590v;
import tz2.InterfaceC74591w;
import uz2.AbstractC76863d;
import vq1.C78226i;
import xb3.AbstractC82436f;
import xb3.AbstractC82441k;
import xb3.EGDSButtonAttributes;
import xb3.EnumC82438h;
import xv3.InterfaceC84103o0;

/* compiled from: EventRecommendationCarousel.kt */
@Metadata(m122959d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0003\u001ae\u0010\u000f\u001a\u00020\r2\u0012\u0010\u0003\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00020\u00010\u00002\b\b\u0002\u0010\u0005\u001a\u00020\u000426\u0010\u000e\u001a2\u0012\u0013\u0012\u00110\u0007¢\u0006\f\b\b\u0012\b\b\t\u0012\u0004\b\b(\n\u0012\u0013\u0012\u00110\u000b¢\u0006\f\b\b\u0012\b\b\t\u0012\u0004\b\b(\f\u0012\u0004\u0012\u00020\r0\u0006H\u0007¢\u0006\u0004\b\u000f\u0010\u0010\u001aO\u0010\u0013\u001a\u00020\r2\u0006\u0010\u0012\u001a\u00020\u001126\u0010\u000e\u001a2\u0012\u0013\u0012\u00110\u0007¢\u0006\f\b\b\u0012\b\b\t\u0012\u0004\b\b(\n\u0012\u0013\u0012\u00110\u000b¢\u0006\f\b\b\u0012\b\b\t\u0012\u0004\b\b(\f\u0012\u0004\u0012\u00020\r0\u0006H\u0003¢\u0006\u0004\b\u0013\u0010\u0014\u001a\u0017\u0010\u0015\u001a\u00020\r2\u0006\u0010\u0012\u001a\u00020\u0011H\u0003¢\u0006\u0004\b\u0015\u0010\u0016\u001aO\u0010\u0017\u001a\u00020\r2\u0006\u0010\u0012\u001a\u00020\u001126\u0010\u000e\u001a2\u0012\u0013\u0012\u00110\u0007¢\u0006\f\b\b\u0012\b\b\t\u0012\u0004\b\b(\n\u0012\u0013\u0012\u00110\u000b¢\u0006\f\b\b\u0012\b\b\t\u0012\u0004\b\b(\f\u0012\u0004\u0012\u00020\r0\u0006H\u0003¢\u0006\u0004\b\u0017\u0010\u0014\u001a_\u0010\u001a\u001a\u00020\r2\u0006\u0010\u0012\u001a\u00020\u001126\u0010\u000e\u001a2\u0012\u0013\u0012\u00110\u0007¢\u0006\f\b\b\u0012\b\b\t\u0012\u0004\b\b(\n\u0012\u0013\u0012\u00110\u000b¢\u0006\f\b\b\u0012\b\b\t\u0012\u0004\b\b(\f\u0012\u0004\u0012\u00020\r0\u00062\u0006\u0010\n\u001a\u00020\u00072\u0006\u0010\u0019\u001a\u00020\u0018H\u0000¢\u0006\u0004\b\u001a\u0010\u001b\u001aW\u0010\u001c\u001a\u00020\r2\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0005\u001a\u00020\u000426\u0010\u000e\u001a2\u0012\u0013\u0012\u00110\u0007¢\u0006\f\b\b\u0012\b\b\t\u0012\u0004\b\b(\n\u0012\u0013\u0012\u00110\u000b¢\u0006\f\b\b\u0012\b\b\t\u0012\u0004\b\b(\f\u0012\u0004\u0012\u00020\r0\u0006H\u0007¢\u0006\u0004\b\u001c\u0010\u001d\u001a\u000f\u0010\u001e\u001a\u00020\rH\u0003¢\u0006\u0004\b\u001e\u0010\u001f\u001a\u000f\u0010 \u001a\u00020\rH\u0003¢\u0006\u0004\b \u0010\u001f\u001a\u000f\u0010!\u001a\u00020\rH\u0003¢\u0006\u0004\b!\u0010\u001f¨\u0006'²\u0006\u000e\u0010#\u001a\u00020\"8\n@\nX\u008a\u008e\u0002²\u0006\u000e\u0010%\u001a\u00020$8\n@\nX\u008a\u008e\u0002²\u0006\u000e\u0010&\u001a\u00020$8\n@\nX\u008a\u008e\u0002"}, m122960d2 = {"Ln0/d3;", "Luz2/d;", "Lo50/a$e;", "state", "Landroidx/compose/ui/Modifier;", "modifier", "Lkotlin/Function2;", "Landroid/content/Context;", "Lkotlin/ParameterName;", "name", "context", "Lfu2/a;", "action", "", "openUrl", "I", "(Ln0/d3;Landroidx/compose/ui/Modifier;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/a;II)V", "Lo50/a$f;", "tripEventsRecommendation", "s", "(Lo50/a$f;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/a;I)V", "B", "(Lo50/a$f;Landroidx/compose/runtime/a;I)V", "D", "Ltz2/v;", "tracking", "S", "(Lo50/a$f;Lkotlin/jvm/functions/Function2;Landroid/content/Context;Ltz2/v;)V", "q", "(Lo50/a$f;Landroidx/compose/ui/Modifier;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/a;I)V", "m", "(Landroidx/compose/runtime/a;I)V", "o", "K", "", "isVisible", "", "previousScrollPosition", "currentScrollPosition", "trips_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: fu2.w */
/* loaded from: classes2.dex */
public final class C28045w {

    /* compiled from: EventRecommendationCarousel.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: fu2.w$a */
    public static final class a implements Function4<InterfaceC2021k, Integer, InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ List<TripsEventRecommendationData> f103953d;

        /* renamed from: e */
        public final /* synthetic */ Function2<Context, Action, Unit> f103954e;

        /* renamed from: f */
        public final /* synthetic */ Context f103955f;

        /* renamed from: g */
        public final /* synthetic */ InterfaceC74590v f103956g;

        /* JADX WARN: Multi-variable type inference failed */
        public a(List<TripsEventRecommendationData> list, Function2<? super Context, ? super Action, Unit> function2, Context context, InterfaceC74590v interfaceC74590v) {
            this.f103953d = list;
            this.f103954e = function2;
            this.f103955f = context;
            this.f103956g = interfaceC74590v;
        }

        /* renamed from: h */
        public static final Unit m83510h(Function2 function2, Context context, TripsEventRecommendationData tripsEventRecommendationData, InterfaceC74590v interfaceC74590v) {
            function2.invoke(context, tripsEventRecommendationData.getAction());
            C68042r.m213549l(interfaceC74590v, tripsEventRecommendationData.getActionAnalytics());
            return Unit.f159932a;
        }

        /* renamed from: g */
        public final void m83511g(InterfaceC2021k EGDSCarousel, int i14, InterfaceC3048a interfaceC3048a, int i15) {
            Intrinsics.checkNotNullParameter(EGDSCarousel, "$this$EGDSCarousel");
            if ((i15 & 48) == 0) {
                i15 |= interfaceC3048a.mo12283y(i14) ? 32 : 16;
            }
            if ((i15 & 145) == 144 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1317406716, i15, -1, "com.eg.shareduicomponents.trips.eventsrecommendations.EventCarouselSuccessCarousel.<anonymous> (EventRecommendationCarousel.kt:126)");
            }
            final TripsEventRecommendationData tripsEventRecommendationData = this.f103953d.get(i14);
            interfaceC3048a.mo12271u(983713823);
            boolean zMo12268t = interfaceC3048a.mo12268t(this.f103954e) | interfaceC3048a.mo12203Q(this.f103955f) | interfaceC3048a.mo12203Q(tripsEventRecommendationData) | interfaceC3048a.mo12203Q(this.f103956g);
            final Function2<Context, Action, Unit> function2 = this.f103954e;
            final Context context = this.f103955f;
            final InterfaceC74590v interfaceC74590v = this.f103956g;
            Object objMo12199O = interfaceC3048a.mo12199O();
            if (zMo12268t || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function0() { // from class: fu2.v
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return C28045w.a.m83510h(function2, context, tripsEventRecommendationData, interfaceC74590v);
                    }
                };
                interfaceC3048a.mo12187I(objMo12199O);
            }
            interfaceC3048a.mo12262r();
            C28031i.m83458e(tripsEventRecommendationData, null, (Function0) objMo12199O, interfaceC3048a, 0, 2);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function4
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC2021k interfaceC2021k, Integer num, InterfaceC3048a interfaceC3048a, Integer num2) {
            m83511g(interfaceC2021k, num.intValue(), interfaceC3048a, num2.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: EventRecommendationCarousel.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.trips.eventsrecommendations.EventRecommendationCarouselKt$EventCarouselSuccessCarousel$3$1", m123675f = "EventRecommendationCarousel.kt", m123676l = {141}, m123677m = "invokeSuspend")
    /* renamed from: fu2.w$b */
    public static final class b extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f103957d;

        /* renamed from: e */
        public final /* synthetic */ LazyListState f103958e;

        /* renamed from: f */
        public final /* synthetic */ InterfaceC74590v f103959f;

        /* renamed from: g */
        public final /* synthetic */ SharedUIAndroid_EventsRecommendationQuery.EventsRecommendation f103960g;

        /* renamed from: h */
        public final /* synthetic */ InterfaceC53449i1<Float> f103961h;

        /* renamed from: i */
        public final /* synthetic */ InterfaceC53449i1<Float> f103962i;

        /* compiled from: EventRecommendationCarousel.kt */
        @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
        /* renamed from: fu2.w$b$a */
        public static final class a<T> implements InterfaceC5606j {

            /* renamed from: d */
            public final /* synthetic */ InterfaceC74590v f103963d;

            /* renamed from: e */
            public final /* synthetic */ SharedUIAndroid_EventsRecommendationQuery.EventsRecommendation f103964e;

            /* renamed from: f */
            public final /* synthetic */ InterfaceC53449i1<Float> f103965f;

            /* renamed from: g */
            public final /* synthetic */ InterfaceC53449i1<Float> f103966g;

            public a(InterfaceC74590v interfaceC74590v, SharedUIAndroid_EventsRecommendationQuery.EventsRecommendation eventsRecommendation, InterfaceC53449i1<Float> interfaceC53449i1, InterfaceC53449i1<Float> interfaceC53449i12) {
                this.f103963d = interfaceC74590v;
                this.f103964e = eventsRecommendation;
                this.f103965f = interfaceC53449i1;
                this.f103966g = interfaceC53449i12;
            }

            /* renamed from: a */
            public final Object m83514a(int i14, Continuation<? super Unit> continuation) {
                C28045w.m83502t(this.f103965f, i14);
                String str = C28045w.m83464A(this.f103965f) > C28045w.m83507y(this.f103966g) ? EnumC28026d.f103903d : C28045w.m83464A(this.f103965f) < C28045w.m83507y(this.f103966g) ? EnumC28026d.f103904e : "";
                C28045w.m83508z(this.f103966g, C28045w.m83464A(this.f103965f));
                if (str == EnumC28026d.f103904e) {
                    C68042r.m213549l(this.f103963d, C21541d.m63275c(this.f103964e));
                } else if (str == EnumC28026d.f103903d) {
                    C68042r.m213549l(this.f103963d, C21541d.m63277e(this.f103964e));
                }
                return Unit.f159932a;
            }

            @Override // aw3.InterfaceC5606j
            public /* bridge */ /* synthetic */ Object emit(Object obj, Continuation continuation) {
                return m83514a(((Number) obj).intValue(), continuation);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(LazyListState lazyListState, InterfaceC74590v interfaceC74590v, SharedUIAndroid_EventsRecommendationQuery.EventsRecommendation eventsRecommendation, InterfaceC53449i1<Float> interfaceC53449i1, InterfaceC53449i1<Float> interfaceC53449i12, Continuation<? super b> continuation) {
            super(2, continuation);
            this.f103958e = lazyListState;
            this.f103959f = interfaceC74590v;
            this.f103960g = eventsRecommendation;
            this.f103961h = interfaceC53449i1;
            this.f103962i = interfaceC53449i12;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: n */
        public static final int m83513n(LazyListState lazyListState) {
            return lazyListState.m7713o();
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new b(this.f103958e, this.f103959f, this.f103960g, this.f103961h, this.f103962i, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objM68194g = C23268a.m68194g();
            int i14 = this.f103957d;
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                final LazyListState lazyListState = this.f103958e;
                InterfaceC5604i interfaceC5604iM25705r = C5608k.m25705r(C53493s2.m167632s(new Function0() { // from class: fu2.x
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return Integer.valueOf(C28045w.b.m83513n(lazyListState));
                    }
                }), 200L);
                a aVar = new a(this.f103959f, this.f103960g, this.f103961h, this.f103962i);
                this.f103957d = 1;
                if (interfaceC5604iM25705r.collect(aVar, this) == objM68194g) {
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
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((b) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: EventRecommendationCarousel.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.trips.eventsrecommendations.EventRecommendationCarouselKt$EventCarouselSuccessCarousel$4$1", m123675f = "EventRecommendationCarousel.kt", m123676l = {DateTimeConstants.HOURS_PER_WEEK}, m123677m = "invokeSuspend")
    /* renamed from: fu2.w$c */
    public static final class c extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f103967d;

        /* renamed from: e */
        public final /* synthetic */ SharedUIAndroid_EventsRecommendationQuery.EventsRecommendation f103968e;

        /* renamed from: f */
        public final /* synthetic */ InterfaceC74590v f103969f;

        /* renamed from: g */
        public final /* synthetic */ LazyListState f103970g;

        /* renamed from: h */
        public final /* synthetic */ int f103971h;

        /* renamed from: i */
        public final /* synthetic */ List<TripsEventRecommendationData> f103972i;

        /* renamed from: j */
        public final /* synthetic */ InterfaceC53449i1<Boolean> f103973j;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(SharedUIAndroid_EventsRecommendationQuery.EventsRecommendation eventsRecommendation, InterfaceC74590v interfaceC74590v, LazyListState lazyListState, int i14, List<TripsEventRecommendationData> list, InterfaceC53449i1<Boolean> interfaceC53449i1, Continuation<? super c> continuation) {
            super(2, continuation);
            this.f103968e = eventsRecommendation;
            this.f103969f = interfaceC74590v;
            this.f103970g = lazyListState;
            this.f103971h = i14;
            this.f103972i = list;
            this.f103973j = interfaceC53449i1;
        }

        /* renamed from: n */
        public static final ClientSideAnalytics m83516n(TripsEventRecommendationData tripsEventRecommendationData) {
            return tripsEventRecommendationData.getImpressionAnalytics();
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new c(this.f103968e, this.f103969f, this.f103970g, this.f103971h, this.f103972i, this.f103973j, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objM68194g = C23268a.m68194g();
            int i14 = this.f103967d;
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                if (C28045w.m83505w(this.f103973j)) {
                    C68042r.m213549l(this.f103969f, C21541d.m63274b(this.f103968e));
                    InterfaceC74590v interfaceC74590v = this.f103969f;
                    LazyListState lazyListState = this.f103970g;
                    int i15 = this.f103971h;
                    List<TripsEventRecommendationData> list = this.f103972i;
                    Function1 function1 = new Function1() { // from class: fu2.y
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj2) {
                            return C28045w.c.m83516n((TripsEventRecommendationData) obj2);
                        }
                    };
                    this.f103967d = 1;
                    if (C68042r.m213544g(interfaceC74590v, lazyListState, i15, list, function1, this) == objM68194g) {
                        return objM68194g;
                    }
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
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((c) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* renamed from: A */
    public static final float m83464A(InterfaceC53449i1<Float> interfaceC53449i1) {
        return interfaceC53449i1.getValue().floatValue();
    }

    /* renamed from: B */
    public static final void m83465B(final SharedUIAndroid_EventsRecommendationQuery.EventsRecommendation eventsRecommendation, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        InterfaceC3048a interfaceC3048a2;
        InterfaceC3048a interfaceC3048a3;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(366175801);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(eventsRecommendation) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i15 & 3) == 2 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            interfaceC3048a3 = interfaceC3048aMo12172C;
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(366175801, i15, -1, "com.eg.shareduicomponents.trips.eventsrecommendations.EventCarouselSuccessHeaders (EventRecommendationCarousel.kt:186)");
            }
            String header = eventsRecommendation.getHeader();
            interfaceC3048aMo12172C.mo12271u(-1211287418);
            if (header == null) {
                interfaceC3048a2 = interfaceC3048aMo12172C;
            } else {
                interfaceC3048a2 = interfaceC3048aMo12172C;
                C18465v0.m46468a(header, new AbstractC52073a.f(EnumC52076d.f208149f, null, 0, null, 14, null), C1998d1.m7352o(Modifier.INSTANCE, 0.0f, 0.0f, 0.0f, C18518c.f60317a.m48144E5(interfaceC3048aMo12172C, C18518c.f60318b), 7, null), 0, 0, null, interfaceC3048a2, AbstractC52073a.f.f208130f << 3, 56);
                Unit unit = Unit.f159932a;
            }
            interfaceC3048a2.mo12262r();
            InterfaceC3048a interfaceC3048a4 = interfaceC3048a2;
            C62931l.m195906b(C1998d1.m7352o(Modifier.INSTANCE, 0.0f, 0.0f, 0.0f, C18518c.f60317a.m48112A5(interfaceC3048a2, C18518c.f60318b), 7, null), new EgdsHeading(eventsRecommendation.getSubHeader(), um0.f202304k), null, null, 0, interfaceC3048a4, 0, 28);
            interfaceC3048a3 = interfaceC3048a4;
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048a3.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: fu2.s
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C28045w.m83466C(eventsRecommendation, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: C */
    public static final Unit m83466C(SharedUIAndroid_EventsRecommendationQuery.EventsRecommendation eventsRecommendation, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m83465B(eventsRecommendation, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: D */
    public static final void m83467D(final SharedUIAndroid_EventsRecommendationQuery.EventsRecommendation eventsRecommendation, final Function2<? super Context, ? super Action, Unit> function2, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(1982150682);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(eventsRecommendation) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(function2) ? 32 : 16;
        }
        if ((i15 & 19) == 18 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(1982150682, i15, -1, "com.eg.shareduicomponents.trips.eventsrecommendations.EventCarouselSuccessMoreButton (EventRecommendationCarousel.kt:211)");
            }
            final Context context = (Context) interfaceC3048aMo12172C.mo12231e(AndroidCompositionLocals_androidKt.m14820g());
            final InterfaceC74590v interfaceC74590vM234673a = C74592x.m234673a((InterfaceC74591w) interfaceC3048aMo12172C.mo12231e(C66903q.m209722U()));
            EGDSButtonAttributes eGDSButtonAttributes = new EGDSButtonAttributes(new AbstractC82441k.Secondary(EnumC82438h.f340253g), new AbstractC82436f.Trailing(C18515R.drawable.icon__open_in_new, null, 2, null), eventsRecommendation.getSeeAllEventsCta().getTripsUILinkButton().getButton().getTripsUIButton().getPrimary(), false, false, false, null, Constants.SWIPE_MIN_DISTANCE, null);
            interfaceC3048aMo12172C.mo12271u(-1711549220);
            int i16 = i15 & 112;
            boolean zMo12203Q = interfaceC3048aMo12172C.mo12203Q(eventsRecommendation) | (i16 == 32) | interfaceC3048aMo12172C.mo12203Q(context) | interfaceC3048aMo12172C.mo12203Q(interfaceC74590vM234673a);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function0() { // from class: fu2.t
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return C28045w.m83468E(eventsRecommendation, function2, context, interfaceC74590vM234673a);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            Function0 function0 = (Function0) objMo12199O;
            interfaceC3048aMo12172C.mo12262r();
            Modifier modifierM7352o = C1998d1.m7352o(C2043r1.m7573h(Modifier.INSTANCE, 0.0f, 1, null), 0.0f, C18518c.f60317a.m48517z5(interfaceC3048aMo12172C, C18518c.f60318b), 0.0f, 0.0f, 13, null);
            interfaceC3048aMo12172C.mo12271u(-1711542040);
            boolean zMo12203Q2 = interfaceC3048aMo12172C.mo12203Q(eventsRecommendation) | (i16 == 32) | interfaceC3048aMo12172C.mo12203Q(context) | interfaceC3048aMo12172C.mo12203Q(interfaceC74590vM234673a);
            Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
            if (zMo12203Q2 || objMo12199O2 == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O2 = new Function0() { // from class: fu2.u
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return C28045w.m83469F(eventsRecommendation, function2, context, interfaceC74590vM234673a);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O2);
            }
            interfaceC3048aMo12172C.mo12262r();
            Modifier modifierM8471d = C2258n.m8471d(modifierM7352o, false, null, null, (Function0) objMo12199O2, 7, null);
            interfaceC3048aMo12172C.mo12271u(-1711538359);
            boolean zMo12203Q3 = interfaceC3048aMo12172C.mo12203Q(eventsRecommendation);
            Object objMo12199O3 = interfaceC3048aMo12172C.mo12199O();
            if (zMo12203Q3 || objMo12199O3 == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O3 = new Function1() { // from class: fu2.k
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C28045w.m83470G(eventsRecommendation, (InterfaceC77038w) obj);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O3);
            }
            interfaceC3048aMo12172C.mo12262r();
            EGDSButtonKt.m45617f(eGDSButtonAttributes, function0, C77028m.m241495c(modifierM8471d, (Function1) objMo12199O3), null, interfaceC3048aMo12172C, 0, 8);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: fu2.l
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C28045w.m83471H(eventsRecommendation, function2, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: E */
    public static final Unit m83468E(SharedUIAndroid_EventsRecommendationQuery.EventsRecommendation eventsRecommendation, Function2 function2, Context context, InterfaceC74590v interfaceC74590v) {
        m83482S(eventsRecommendation, function2, context, interfaceC74590v);
        return Unit.f159932a;
    }

    /* renamed from: F */
    public static final Unit m83469F(SharedUIAndroid_EventsRecommendationQuery.EventsRecommendation eventsRecommendation, Function2 function2, Context context, InterfaceC74590v interfaceC74590v) {
        m83482S(eventsRecommendation, function2, context, interfaceC74590v);
        return Unit.f159932a;
    }

    /* renamed from: G */
    public static final Unit m83470G(SharedUIAndroid_EventsRecommendationQuery.EventsRecommendation eventsRecommendation, InterfaceC77038w clearAndSetSemantics) {
        Intrinsics.checkNotNullParameter(clearAndSetSemantics, "$this$clearAndSetSemantics");
        C77035t.m241654o0(clearAndSetSemantics, C77024i.INSTANCE.m241445a());
        String strM63276d = C21541d.m63276d(eventsRecommendation);
        if (strM63276d != null) {
            C77035t.m241632d0(clearAndSetSemantics, strM63276d);
        }
        return Unit.f159932a;
    }

    /* renamed from: H */
    public static final Unit m83471H(SharedUIAndroid_EventsRecommendationQuery.EventsRecommendation eventsRecommendation, Function2 function2, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m83467D(eventsRecommendation, function2, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: I */
    public static final void m83472I(@NotNull final InterfaceC53426d3<? extends AbstractC76863d<SharedUIAndroid_EventsRecommendationQuery.Data>> state, Modifier modifier, @NotNull final Function2<? super Context, ? super Action, Unit> openUrl, InterfaceC3048a interfaceC3048a, final int i14, final int i15) {
        int i16;
        Intrinsics.checkNotNullParameter(state, "state");
        Intrinsics.checkNotNullParameter(openUrl, "openUrl");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-560712415);
        if ((i15 & 1) != 0) {
            i16 = i14 | 6;
        } else if ((i14 & 6) == 0) {
            i16 = (interfaceC3048aMo12172C.mo12268t(state) ? 4 : 2) | i14;
        } else {
            i16 = i14;
        }
        int i17 = i15 & 2;
        if (i17 != 0) {
            i16 |= 48;
        } else if ((i14 & 48) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12268t(modifier) ? 32 : 16;
        }
        if ((i15 & 4) != 0) {
            i16 |= 384;
        } else if ((i14 & 384) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12203Q(openUrl) ? 256 : 128;
        }
        if ((i16 & 147) == 146 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (i17 != 0) {
                modifier = Modifier.INSTANCE;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-560712415, i16, -1, "com.eg.shareduicomponents.trips.eventsrecommendations.EventRecommendationCarousel (EventRecommendationCarousel.kt:69)");
            }
            AbstractC76863d<SharedUIAndroid_EventsRecommendationQuery.Data> value = state.getValue();
            if (value instanceof AbstractC76863d.Loading) {
                interfaceC3048aMo12172C.mo12271u(938547790);
                m83497o(interfaceC3048aMo12172C, 0);
                interfaceC3048aMo12172C.mo12262r();
            } else if (value instanceof AbstractC76863d.Success) {
                interfaceC3048aMo12172C.mo12271u(938627863);
                m83499q(((SharedUIAndroid_EventsRecommendationQuery.Data) ((AbstractC76863d.Success) value).mo240752a()).getEventsRecommendation(), modifier, openUrl, interfaceC3048aMo12172C, i16 & 1008);
                interfaceC3048aMo12172C.mo12262r();
            } else {
                if (!(value instanceof AbstractC76863d.Error)) {
                    interfaceC3048aMo12172C.mo12271u(1000105136);
                    interfaceC3048aMo12172C.mo12262r();
                    throw new NoWhenBranchMatchedException();
                }
                interfaceC3048aMo12172C.mo12271u(938757040);
                m83495m(interfaceC3048aMo12172C, 0);
                interfaceC3048aMo12172C.mo12262r();
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        final Modifier modifier2 = modifier;
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: fu2.j
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C28045w.m83473J(state, modifier2, openUrl, i14, i15, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: J */
    public static final Unit m83473J(InterfaceC53426d3 interfaceC53426d3, Modifier modifier, Function2 function2, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m83472I(interfaceC53426d3, modifier, function2, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: K */
    public static final void m83474K(InterfaceC3048a interfaceC3048a, final int i14) {
        InterfaceC3048a interfaceC3048a2;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-1642740169);
        if (i14 == 0 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            interfaceC3048a2 = interfaceC3048aMo12172C;
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1642740169, i14, -1, "com.eg.shareduicomponents.trips.eventsrecommendations.LoadingSkeleton (EventRecommendationCarousel.kt:317)");
            }
            C18518c c18518c = C18518c.f60317a;
            int i15 = C18518c.f60318b;
            float fM48127C4 = c18518c.m48127C4(interfaceC3048aMo12172C, i15);
            Modifier.Companion companion = Modifier.INSTANCE;
            C2008g.m mVarM7427h = C2008g.f10113a.m7427h();
            InterfaceC3070c.Companion companion2 = InterfaceC3070c.INSTANCE;
            InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(mVarM7427h, companion2.m12808k(), interfaceC3048aMo12172C, 0);
            int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048aMo12172C, companion);
            InterfaceC3377c.Companion companion3 = InterfaceC3377c.INSTANCE;
            Function0<InterfaceC3377c> function0M14357a = companion3.m14357a();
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
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7539a, companion3.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion3.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion3.m14358b();
            if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
            }
            C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion3.m14362f());
            C2044s c2044s = C2044s.f10280a;
            Modifier modifierM7574i = C2043r1.m7574i(C2043r1.m7573h(companion, 0.0f, 1, null), fM48127C4);
            InterfaceC3321k0 interfaceC3321k0M7207h = BoxKt.m7207h(companion2.m12812o(), false);
            int iM167445a2 = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i2 = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f2 = C3093f.m12883f(interfaceC3048aMo12172C, modifierM7574i);
            Function0<InterfaceC3377c> function0M14357a2 = companion3.m14357a();
            if (interfaceC3048aMo12172C.mo12178E() == null) {
                C53447i.m167447c();
            }
            interfaceC3048aMo12172C.mo12250n();
            if (interfaceC3048aMo12172C.getInserting()) {
                interfaceC3048aMo12172C.mo12213V(function0M14357a2);
            } else {
                interfaceC3048aMo12172C.mo12241j();
            }
            InterfaceC3048a interfaceC3048aM167455a2 = C53451i3.m167455a(interfaceC3048aMo12172C);
            C53451i3.m167457c(interfaceC3048aM167455a2, interfaceC3321k0M7207h, companion3.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a2, interfaceC53486rMo12239i2, companion3.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b2 = companion3.m14358b();
            if (interfaceC3048aM167455a2.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a2.mo12199O(), Integer.valueOf(iM167445a2))) {
                interfaceC3048aM167455a2.mo12187I(Integer.valueOf(iM167445a2));
                interfaceC3048aM167455a2.mo12235g(Integer.valueOf(iM167445a2), function2M14358b2);
            }
            C53451i3.m167457c(interfaceC3048aM167455a2, modifierM12883f2, companion3.m14362f());
            C2024l c2024l = C2024l.f10204a;
            C60875j.m190233i(C3519q2.m15206a(C2043r1.m7574i(companion, fM48127C4), "TripLoadingSkeletonBox"), null, 0.0f, fM48127C4, 0.0f, Float.valueOf(1.0f), false, null, interfaceC3048aMo12172C, 196608, 214);
            interfaceC3048aMo12172C.mo12244l();
            C2049t1.m7612a(C2043r1.m7574i(companion, c18518c.m48120B5(interfaceC3048aMo12172C, i15)), interfaceC3048aMo12172C, 0);
            C60875j.m190242r(C2043r1.m7557A(C3519q2.m15206a(companion, "TripLoadingSkeletonLines"), c18518c.m48508y4(interfaceC3048aMo12172C, i15)), null, null, null, null, 0.0f, null, interfaceC3048aMo12172C, 0, WebSocketProtocol.PAYLOAD_SHORT);
            interfaceC3048a2 = interfaceC3048aMo12172C;
            interfaceC3048a2.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048a2.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: fu2.p
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C28045w.m83475L(i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: L */
    public static final Unit m83475L(int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m83474K(interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: S */
    public static final void m83482S(@NotNull SharedUIAndroid_EventsRecommendationQuery.EventsRecommendation tripEventsRecommendation, @NotNull Function2<? super Context, ? super Action, Unit> openUrl, @NotNull Context context, @NotNull InterfaceC74590v tracking) {
        Intrinsics.checkNotNullParameter(tripEventsRecommendation, "tripEventsRecommendation");
        Intrinsics.checkNotNullParameter(openUrl, "openUrl");
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(tracking, "tracking");
        UiLinkAction uiLinkAction = tripEventsRecommendation.getSeeAllEventsCta().getTripsUILinkButton().getAction().getUiLinkAction();
        openUrl.invoke(context, new Action(uiLinkAction.getResource().getUri().getValue(), uiLinkAction.getTarget()));
        C68042r.m213549l(tracking, C21541d.m63273a(uiLinkAction));
    }

    /* renamed from: m */
    public static final void m83495m(InterfaceC3048a interfaceC3048a, final int i14) {
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-167402568);
        if (i14 == 0 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-167402568, i14, -1, "com.eg.shareduicomponents.trips.eventsrecommendations.EventCarouselError (EventRecommendationCarousel.kt:284)");
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: fu2.n
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C28045w.m83496n(i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: n */
    public static final Unit m83496n(int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m83495m(interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: o */
    public static final void m83497o(InterfaceC3048a interfaceC3048a, final int i14) {
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(821464044);
        if (i14 == 0 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(821464044, i14, -1, "com.eg.shareduicomponents.trips.eventsrecommendations.EventCarouselLoading (EventRecommendationCarousel.kt:289)");
            }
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
            AbstractC18442m.b bVar = new AbstractC18442m.b(true, false, 0.0f, new AbstractC18442m.VisibleItemsConfig(0, 0, 0, 0, 0, 31, null), 6, null);
            Modifier modifierM15206a = C3519q2.m15206a(companion, "TripLoadingSkeletonLines");
            C18518c c18518c = C18518c.f60317a;
            int i15 = C18518c.f60318b;
            C60875j.m190242r(C1998d1.m7352o(C2043r1.m7557A(modifierM15206a, c18518c.m48508y4(interfaceC3048aMo12172C, i15)), 0.0f, 0.0f, 0.0f, c18518c.m48120B5(interfaceC3048aMo12172C, i15), 7, null), null, null, null, null, 0.0f, null, interfaceC3048aMo12172C, 0, WebSocketProtocol.PAYLOAD_SHORT);
            C18444n.m46133a(3, C1998d1.m7352o(companion, 0.0f, c18518c.m48517z5(interfaceC3048aMo12172C, i15), 0.0f, 0.0f, 13, null), 0, null, EnumC34049a.f129297f, bVar, C28022b.f103888a.m83440a(), null, interfaceC3048aMo12172C, (AbstractC18442m.b.f57332f << 15) | 1597446, 140);
            interfaceC3048aMo12172C = interfaceC3048aMo12172C;
            interfaceC3048aMo12172C.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: fu2.o
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C28045w.m83498p(i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: p */
    public static final Unit m83498p(int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m83497o(interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: q */
    public static final void m83499q(@NotNull final SharedUIAndroid_EventsRecommendationQuery.EventsRecommendation tripEventsRecommendation, @NotNull final Modifier modifier, @NotNull final Function2<? super Context, ? super Action, Unit> openUrl, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        Intrinsics.checkNotNullParameter(tripEventsRecommendation, "tripEventsRecommendation");
        Intrinsics.checkNotNullParameter(modifier, "modifier");
        Intrinsics.checkNotNullParameter(openUrl, "openUrl");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-1223747722);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(tripEventsRecommendation) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(modifier) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(openUrl) ? 256 : 128;
        }
        if ((i15 & 147) == 146 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1223747722, i15, -1, "com.eg.shareduicomponents.trips.eventsrecommendations.EventCarouselSuccess (EventRecommendationCarousel.kt:259)");
            }
            int i16 = i15 >> 3;
            InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(C2008g.f10113a.m7421b(), InterfaceC3070c.INSTANCE.m12808k(), interfaceC3048aMo12172C, 54);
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
            int i17 = i15 & 14;
            m83465B(tripEventsRecommendation, interfaceC3048aMo12172C, i17);
            List<String> listM177815b = tripEventsRecommendation.m177815b();
            interfaceC3048aMo12172C.mo12271u(1296137120);
            if (listM177815b != null) {
                interfaceC3048aMo12172C.mo12271u(1296138319);
                Iterator<T> it = listM177815b.iterator();
                while (it.hasNext()) {
                    C18465v0.m46468a((String) it.next(), new AbstractC52073a.c(EnumC52076d.f208148e, null, 0, null, 14, null), C1998d1.m7352o(Modifier.INSTANCE, 0.0f, 0.0f, 0.0f, C18518c.f60317a.m48112A5(interfaceC3048aMo12172C, C18518c.f60318b), 7, null), 0, 0, null, interfaceC3048aMo12172C, AbstractC52073a.c.f208127f << 3, 56);
                }
                interfaceC3048aMo12172C.mo12262r();
            }
            interfaceC3048aMo12172C.mo12262r();
            int i18 = i17 | (i16 & 112);
            m83501s(tripEventsRecommendation, openUrl, interfaceC3048aMo12172C, i18);
            m83467D(tripEventsRecommendation, openUrl, interfaceC3048aMo12172C, i18);
            interfaceC3048aMo12172C.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: fu2.m
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C28045w.m83500r(tripEventsRecommendation, modifier, openUrl, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: r */
    public static final Unit m83500r(SharedUIAndroid_EventsRecommendationQuery.EventsRecommendation eventsRecommendation, Modifier modifier, Function2 function2, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m83499q(eventsRecommendation, modifier, function2, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: s */
    public static final void m83501s(SharedUIAndroid_EventsRecommendationQuery.EventsRecommendation eventsRecommendation, final Function2<? super Context, ? super Action, Unit> function2, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        ArrayList arrayList;
        InterfaceC3048a interfaceC3048a2;
        ArrayList arrayList2;
        InterfaceC53449i1 interfaceC53449i1;
        int i16;
        List<SharedUIAndroid_EventsRecommendationQuery.Content> listM177807b;
        final SharedUIAndroid_EventsRecommendationQuery.EventsRecommendation eventsRecommendation2 = eventsRecommendation;
        Float fValueOf = Float.valueOf(0.0f);
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-458023405);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(eventsRecommendation2) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(function2) ? 32 : 16;
        }
        if ((i15 & 19) == 18 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            interfaceC3048a2 = interfaceC3048aMo12172C;
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-458023405, i15, -1, "com.eg.shareduicomponents.trips.eventsrecommendations.EventCarouselSuccessCarousel (EventRecommendationCarousel.kt:90)");
            }
            InterfaceC74590v interfaceC74590vM234673a = C74592x.m234673a((InterfaceC74591w) interfaceC3048aMo12172C.mo12231e(C66903q.m209722U()));
            Context context = (Context) interfaceC3048aMo12172C.mo12231e(AndroidCompositionLocals_androidKt.m14820g());
            final LazyListState lazyListStateM7737c = C2079a0.m7737c(0, 0, interfaceC3048aMo12172C, 0, 3);
            AbstractC18442m.b bVar = new AbstractC18442m.b(true, false, 0.0f, new AbstractC18442m.VisibleItemsConfig(0, 0, 0, 0, 0, 31, null), 6, null);
            interfaceC3048aMo12172C.mo12271u(1913572120);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            if (objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = C53513x2.m167685f(Boolean.FALSE, null, 2, null);
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            final InterfaceC53449i1 interfaceC53449i12 = (InterfaceC53449i1) objMo12199O;
            interfaceC3048aMo12172C.mo12262r();
            SharedUIAndroid_EventsRecommendationQuery.AlbumCarousel albumCarousel = eventsRecommendation2.getAlbumCarousel();
            if (albumCarousel == null || (listM177807b = albumCarousel.m177807b()) == null) {
                arrayList = null;
            } else {
                List<SharedUIAndroid_EventsRecommendationQuery.Content> list = listM177807b;
                ArrayList arrayList3 = new ArrayList(C41064g.m123540y(list, 10));
                Iterator<T> it = list.iterator();
                while (it.hasNext()) {
                    arrayList3.add(C28025c0.m83452a(((SharedUIAndroid_EventsRecommendationQuery.Content) it.next()).getERTripsAlbumCardFragment()));
                }
                arrayList = arrayList3;
            }
            interfaceC3048aMo12172C.mo12271u(1913579413);
            Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
            InterfaceC3048a.Companion companion = InterfaceC3048a.INSTANCE;
            if (objMo12199O2 == companion.m12453a()) {
                objMo12199O2 = C53513x2.m167685f(fValueOf, null, 2, null);
                interfaceC3048aMo12172C.mo12187I(objMo12199O2);
            }
            final InterfaceC53449i1 interfaceC53449i13 = (InterfaceC53449i1) objMo12199O2;
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048aMo12172C.mo12271u(1913581493);
            Object objMo12199O3 = interfaceC3048aMo12172C.mo12199O();
            if (objMo12199O3 == companion.m12453a()) {
                objMo12199O3 = C53513x2.m167685f(fValueOf, null, 2, null);
                interfaceC3048aMo12172C.mo12187I(objMo12199O3);
            }
            final InterfaceC53449i1 interfaceC53449i14 = (InterfaceC53449i1) objMo12199O3;
            interfaceC3048aMo12172C.mo12262r();
            if (arrayList == null || arrayList.isEmpty()) {
                interfaceC3048a2 = interfaceC3048aMo12172C;
            } else {
                Modifier.Companion companion2 = Modifier.INSTANCE;
                interfaceC3048aMo12172C.mo12271u(1913590338);
                boolean zMo12268t = interfaceC3048aMo12172C.mo12268t(lazyListStateM7737c);
                Object objMo12199O4 = interfaceC3048aMo12172C.mo12199O();
                if (zMo12268t || objMo12199O4 == companion.m12453a()) {
                    objMo12199O4 = new Function0() { // from class: fu2.q
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return C28045w.m83503u(lazyListStateM7737c, interfaceC53449i12, interfaceC53449i13, interfaceC53449i14);
                        }
                    };
                    interfaceC3048aMo12172C.mo12187I(objMo12199O4);
                }
                interfaceC3048aMo12172C.mo12262r();
                Modifier modifierM7352o = C1998d1.m7352o(C3519q2.m15206a(C78226i.m245677h(companion2, "EventRecommendationCarouselVisibility", false, false, (Function0) objMo12199O4, 4, null), "EventRecommendationCarousel"), 0.0f, C18518c.f60317a.m48517z5(interfaceC3048aMo12172C, C18518c.f60318b), 0.0f, 0.0f, 13, null);
                EnumC34049a enumC34049a = EnumC34049a.f129297f;
                int size = arrayList.size();
                InterfaceC76973a interfaceC76973aM241308e = C76975c.m241308e(-1317406716, true, new a(arrayList, function2, context, interfaceC74590vM234673a), interfaceC3048aMo12172C, 54);
                int i17 = AbstractC18442m.b.f57332f;
                ArrayList arrayList4 = arrayList;
                C18444n.m46133a(size, modifierM7352o, 0, lazyListStateM7737c, enumC34049a, bVar, interfaceC76973aM241308e, null, interfaceC3048aMo12172C, (i17 << 15) | 1597440, 132);
                interfaceC3048a2 = interfaceC3048aMo12172C;
                interfaceC3048a2.mo12271u(1913625467);
                boolean zMo12268t2 = interfaceC3048a2.mo12268t(lazyListStateM7737c) | interfaceC3048a2.mo12203Q(interfaceC74590vM234673a) | interfaceC3048a2.mo12203Q(eventsRecommendation2);
                Object objMo12199O5 = interfaceC3048a2.mo12199O();
                if (zMo12268t2 || objMo12199O5 == companion.m12453a()) {
                    arrayList2 = arrayList4;
                    interfaceC53449i1 = interfaceC53449i12;
                    b bVar2 = new b(lazyListStateM7737c, interfaceC74590vM234673a, eventsRecommendation2, interfaceC53449i14, interfaceC53449i13, null);
                    eventsRecommendation2 = eventsRecommendation2;
                    interfaceC3048a2.mo12187I(bVar2);
                    objMo12199O5 = bVar2;
                } else {
                    arrayList2 = arrayList4;
                    interfaceC53449i1 = interfaceC53449i12;
                }
                interfaceC3048a2.mo12262r();
                C90423g0.m167427g(lazyListStateM7737c, (Function2) objMo12199O5, interfaceC3048a2, 0);
                int iMo46078c = bVar.mo46078c(interfaceC3048a2, i17);
                Boolean boolValueOf = Boolean.valueOf(m83505w(interfaceC53449i1));
                Integer numValueOf = Integer.valueOf(arrayList2.hashCode());
                interfaceC3048a2.mo12271u(1913662664);
                boolean zMo12203Q = interfaceC3048a2.mo12203Q(eventsRecommendation2) | interfaceC3048a2.mo12203Q(interfaceC74590vM234673a) | interfaceC3048a2.mo12268t(lazyListStateM7737c) | interfaceC3048a2.mo12283y(iMo46078c) | interfaceC3048a2.mo12203Q(arrayList2);
                Object objMo12199O6 = interfaceC3048a2.mo12199O();
                if (zMo12203Q || objMo12199O6 == companion.m12453a()) {
                    InterfaceC53449i1 interfaceC53449i15 = interfaceC53449i1;
                    i16 = 0;
                    c cVar = new c(eventsRecommendation2, interfaceC74590vM234673a, lazyListStateM7737c, iMo46078c, arrayList2, interfaceC53449i15, null);
                    interfaceC3048a2.mo12187I(cVar);
                    objMo12199O6 = cVar;
                } else {
                    i16 = 0;
                }
                interfaceC3048a2.mo12262r();
                C90423g0.m167426f(boolValueOf, numValueOf, (Function2) objMo12199O6, interfaceC3048a2, i16);
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048a2.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: fu2.r
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C28045w.m83504v(eventsRecommendation2, function2, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: t */
    public static final void m83502t(InterfaceC53449i1<Float> interfaceC53449i1, float f14) {
        interfaceC53449i1.setValue(Float.valueOf(f14));
    }

    /* renamed from: u */
    public static final Unit m83503u(LazyListState lazyListState, InterfaceC53449i1 interfaceC53449i1, InterfaceC53449i1 interfaceC53449i12, InterfaceC53449i1 interfaceC53449i13) {
        m83506x(interfaceC53449i1, true);
        float fM7713o = lazyListState.m7713o();
        m83508z(interfaceC53449i12, fM7713o);
        m83502t(interfaceC53449i13, fM7713o);
        return Unit.f159932a;
    }

    /* renamed from: v */
    public static final Unit m83504v(SharedUIAndroid_EventsRecommendationQuery.EventsRecommendation eventsRecommendation, Function2 function2, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m83501s(eventsRecommendation, function2, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: w */
    public static final boolean m83505w(InterfaceC53449i1<Boolean> interfaceC53449i1) {
        return interfaceC53449i1.getValue().booleanValue();
    }

    /* renamed from: x */
    public static final void m83506x(InterfaceC53449i1<Boolean> interfaceC53449i1, boolean z14) {
        interfaceC53449i1.setValue(Boolean.valueOf(z14));
    }

    /* renamed from: y */
    public static final float m83507y(InterfaceC53449i1<Float> interfaceC53449i1) {
        return interfaceC53449i1.getValue().floatValue();
    }

    /* renamed from: z */
    public static final void m83508z(InterfaceC53449i1<Float> interfaceC53449i1, float f14) {
        interfaceC53449i1.setValue(Float.valueOf(f14));
    }
}
