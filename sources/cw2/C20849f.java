package cw2;

import a03.C0083j;
import androidx.compose.runtime.InterfaceC3048a;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.salesforce.marketingcloud.storage.p158db.C20314k;
import du3.C23268a;
import e60.TripsUIItemCardMenu;
import e60.TripsUIItemCardMenuItem;
import g60.TripsUIItemCardMenuItemChangeDates;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.C53512x1;
import kotlin.InterfaceC53449i1;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import t50.TripsUIDatePickerAttributes;
import tv2.AbstractC74249l0;
import tv2.C74242i;
import tz2.InterfaceC74590v;
import vj0.InterfaceC77835d;
import xv3.InterfaceC84103o0;
import zz2.C89027h;

/* compiled from: TripItemCalendar.kt */
@Metadata(m122959d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\u001a9\u0010\t\u001a\u00020\u00072\u0006\u0010\u0001\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006H\u0001¢\u0006\u0004\b\t\u0010\n\u001ay\u0010\u0016\u001a\u00020\u00072\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0005\u001a\u00020\u00042\"\b\u0002\u0010\u000f\u001a\u001c\u0012\u0006\u0012\u0004\u0018\u00010\f\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u000e0\r0\u000b2\b\b\u0002\u0010\u0011\u001a\u00020\u00102\u001c\u0010\u0014\u001a\u0018\u0012\u000e\u0012\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00130\u0012\u0012\u0004\u0012\u00020\u00070\u000b2\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006H\u0001¢\u0006\u0004\b\u0016\u0010\u0017\u001a\u001f\u0010\u001a\u001a\u0004\u0018\u00010\u00002\f\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00180\u0012H\u0000¢\u0006\u0004\b\u001a\u0010\u001b¨\u0006\u001e²\u0006\u000e\u0010\u001d\u001a\u00020\u001c8\n@\nX\u008a\u008e\u0002"}, m122960d2 = {"Lt50/q1;", C20314k.a.f69536h, "Lvj0/d;", "egSignalProvider", "La03/j;", "mutationsViewModel", "Lkotlin/Function0;", "", "signalReceived", "h", "(Lt50/q1;Lvj0/d;La03/j;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/a;II)V", "Lkotlin/Function1;", "", "", "", "getDuration", "Ltz2/v;", "tracking", "", "Ltv2/l0;", "onResult", "onDismissCalendar", PhoneLaunchActivity.TAG, "(Lt50/q1;La03/j;Lkotlin/jvm/functions/Function1;Ltz2/v;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/a;II)V", "Le60/o2$a;", "items", "o", "(Ljava/util/List;)Lt50/q1;", "", "displayCalendar", "trips_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: cw2.f */
/* loaded from: classes2.dex */
public final class C20849f {

    /* compiled from: TripItemCalendar.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: cw2.f$a */
    public /* synthetic */ class a extends FunctionReferenceImpl implements Function1<Long, Map<String, ? extends String>> {

        /* renamed from: d */
        public static final a f71842d = new a();

        public a() {
            super(1, C89027h.class, "getLoadingDurationData", "getLoadingDurationData(Ljava/lang/Long;)Ljava/util/Map;", 1);
        }

        @Override // kotlin.jvm.functions.Function1
        /* renamed from: r, reason: merged with bridge method [inline-methods] */
        public final Map<String, String> invoke(Long l14) {
            return C89027h.m279694a(l14);
        }
    }

    /* compiled from: SignalExtensions.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.android.core.signals.SignalExtensionsKt$subscribeComposable$1$1", m123675f = "SignalExtensions.kt", m123676l = {}, m123677m = "invokeSuspend")
    @SourceDebugExtension
    /* renamed from: cw2.f$b */
    public static final class b extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f71843d;

        /* renamed from: e */
        public /* synthetic */ Object f71844e;

        /* renamed from: f */
        public final /* synthetic */ InterfaceC77835d f71845f;

        /* renamed from: g */
        public final /* synthetic */ CoroutineContext f71846g;

        /* renamed from: h */
        public final /* synthetic */ Function1 f71847h;

        /* renamed from: i */
        public final /* synthetic */ Function1 f71848i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(InterfaceC77835d interfaceC77835d, CoroutineContext coroutineContext, Function1 function1, Function1 function12, Continuation continuation) {
            super(2, continuation);
            this.f71845f = interfaceC77835d;
            this.f71846g = coroutineContext;
            this.f71847h = function1;
            this.f71848i = function12;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            b bVar = new b(this.f71845f, this.f71846g, this.f71847h, this.f71848i, continuation);
            bVar.f71844e = obj;
            return bVar;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            C23268a.m68194g();
            if (this.f71843d != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m122984b(obj);
            InterfaceC84103o0 interfaceC84103o0 = (InterfaceC84103o0) this.f71844e;
            this.f71845f.subscribe(Reflection.m123839c(C74242i.class), interfaceC84103o0, this.f71846g, this.f71847h, this.f71848i);
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((b) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:103:0x0187  */
    /* JADX WARN: Removed duplicated region for block: B:105:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0079  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x008e  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x0094  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x0097  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x00ad  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x00af  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x00d6  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x00ef  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x00f1  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x0110  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x0115  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x0129  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x0134  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x017b  */
    /* renamed from: f */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m60966f(@org.jetbrains.annotations.NotNull final t50.TripsUIDatePickerAttributes r14, @org.jetbrains.annotations.NotNull final a03.C0083j r15, kotlin.jvm.functions.Function1<? super java.lang.Long, ? extends java.util.Map<java.lang.String, java.lang.String>> r16, tz2.InterfaceC74590v r17, @org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function1<? super java.util.List<? extends tv2.AbstractC74249l0<?>>, kotlin.Unit> r18, @org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function0<kotlin.Unit> r19, androidx.compose.runtime.InterfaceC3048a r20, final int r21, final int r22) {
        /*
            Method dump skipped, instructions count: 409
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: cw2.C20849f.m60966f(t50.q1, a03.j, kotlin.jvm.functions.Function1, tz2.v, kotlin.jvm.functions.Function1, kotlin.jvm.functions.Function0, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: g */
    public static final Unit m60967g(TripsUIDatePickerAttributes tripsUIDatePickerAttributes, C0083j c0083j, Function1 function1, InterfaceC74590v interfaceC74590v, Function1 function12, Function0 function0, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m60966f(tripsUIDatePickerAttributes, c0083j, function1, interfaceC74590v, function12, function0, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:101:0x01a7  */
    /* JADX WARN: Removed duplicated region for block: B:112:0x0203  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0069  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x00da  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x0107  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x0125  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x0127  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x0135  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x0182  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x0188  */
    /* renamed from: h */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m60968h(@org.jetbrains.annotations.NotNull final t50.TripsUIDatePickerAttributes r19, vj0.InterfaceC77835d r20, a03.C0083j r21, @org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function0<kotlin.Unit> r22, androidx.compose.runtime.InterfaceC3048a r23, final int r24, final int r25) {
        /*
            Method dump skipped, instructions count: 542
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: cw2.C20849f.m60968h(t50.q1, vj0.d, a03.j, kotlin.jvm.functions.Function0, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: i */
    public static final boolean m60969i(InterfaceC53449i1<Boolean> interfaceC53449i1) {
        return interfaceC53449i1.getValue().booleanValue();
    }

    /* renamed from: j */
    public static final void m60970j(InterfaceC53449i1<Boolean> interfaceC53449i1, boolean z14) {
        interfaceC53449i1.setValue(Boolean.valueOf(z14));
    }

    /* renamed from: k */
    public static final Unit m60971k(C74242i.Payload payload, Function0 function0, InterfaceC53449i1 interfaceC53449i1, C74242i signal) {
        Intrinsics.checkNotNullParameter(signal, "signal");
        if (Intrinsics.m123810e(payload, signal.getPayload())) {
            function0.invoke();
            m60970j(interfaceC53449i1, true);
        }
        return Unit.f159932a;
    }

    /* renamed from: l */
    public static final Unit m60972l(InterfaceC77835d interfaceC77835d, List signals) {
        Intrinsics.checkNotNullParameter(signals, "signals");
        Iterator it = signals.iterator();
        while (it.hasNext()) {
            interfaceC77835d.publish((AbstractC74249l0) it.next());
        }
        return Unit.f159932a;
    }

    /* renamed from: m */
    public static final Unit m60973m(InterfaceC53449i1 interfaceC53449i1) {
        m60970j(interfaceC53449i1, false);
        return Unit.f159932a;
    }

    /* renamed from: n */
    public static final Unit m60974n(TripsUIDatePickerAttributes tripsUIDatePickerAttributes, InterfaceC77835d interfaceC77835d, C0083j c0083j, Function0 function0, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m60968h(tripsUIDatePickerAttributes, interfaceC77835d, c0083j, function0, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: o */
    public static final TripsUIDatePickerAttributes m60975o(@NotNull List<TripsUIItemCardMenu.Item> items) {
        Object next;
        TripsUIItemCardMenuItem tripsUIItemCardMenuItem;
        TripsUIItemCardMenuItemChangeDates tripsUIItemCardMenuItemChangeDates;
        TripsUIItemCardMenuItemChangeDates.DatePickerAttributes datePickerAttributes;
        Intrinsics.checkNotNullParameter(items, "items");
        Iterator<T> it = items.iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            if (((TripsUIItemCardMenu.Item) next).getTripsUIItemCardMenuItem().getTripsUIItemCardMenuItemChangeDates() != null) {
                break;
            }
        }
        TripsUIItemCardMenu.Item item = (TripsUIItemCardMenu.Item) next;
        if (item == null || (tripsUIItemCardMenuItem = item.getTripsUIItemCardMenuItem()) == null || (tripsUIItemCardMenuItemChangeDates = tripsUIItemCardMenuItem.getTripsUIItemCardMenuItemChangeDates()) == null || (datePickerAttributes = tripsUIItemCardMenuItemChangeDates.getDatePickerAttributes()) == null) {
            return null;
        }
        return datePickerAttributes.getTripsUIDatePickerAttributes();
    }
}
