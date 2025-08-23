package zv2;

import a03.InterfaceC0087n;
import android.content.res.Resources;
import androidx.compose.p019ui.Modifier;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import d90.SharedUIAndroid_TripAssistGoalQuery;
import du3.C23268a;
import iz2.InterfaceC35841c;
import java.util.UUID;
import kotlin.C53512x1;
import kotlin.C90423g0;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import md0.ContextInput;
import md0.aq3;
import org.jetbrains.annotations.NotNull;
import rz2.C66892f0;
import uz2.EnumC76865f;
import vz2.AbstractC78634e;
import wt2.InterfaceC80868c;
import wz2.EnumC81214a;
import xv3.InterfaceC84103o0;

/* compiled from: TripAssistGoalComponentView.kt */
@Metadata(m122959d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\u001aa\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000e2\b\b\u0002\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\t\u001a\u00020\b2\b\b\u0002\u0010\u000b\u001a\u00020\n2\b\b\u0002\u0010\f\u001a\u00020\u00022\b\b\u0002\u0010\r\u001a\u00020\u0002H\u0007¢\u0006\u0004\b\u0010\u0010\u0011\u001a)\u0010\u0013\u001a\u00020\u00122\b\b\u0002\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0013\u0010\u0014\u001a'\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000e2\u0006\u0010\f\u001a\u00020\u00022\b\b\u0002\u0010\u000b\u001a\u00020\nH\u0007¢\u0006\u0004\b\u0015\u0010\u0016\u001aU\u0010\u001f\u001a\u00020\u001d2\b\b\u0002\u0010\u0018\u001a\u00020\u00172\f\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000e2\u0006\u0010\u001a\u001a\u00020\u00122\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\u0014\b\u0002\u0010\u001e\u001a\u000e\u0012\u0004\u0012\u00020\u001c\u0012\u0004\u0012\u00020\u001d0\u001bH\u0007¢\u0006\u0004\b\u001f\u0010 ¨\u0006!"}, m122960d2 = {"Lmd0/u40;", "context", "", "tripViewId", "Lmd0/aq3;", "tripAssistGoalType", "Lwz2/a;", "cacheStrategy", "Luz2/f;", "fetchStrategy", "Lvz2/e;", "batching", "viewModelKey", "refreshKey", "La03/n;", "Ld90/a$b;", PhoneLaunchActivity.TAG, "(Lmd0/u40;Ljava/lang/String;Lmd0/aq3;Lwz2/a;Luz2/f;Lvz2/e;Ljava/lang/String;Ljava/lang/String;Landroidx/compose/runtime/a;II)La03/n;", "Ld90/a;", "g", "(Lmd0/u40;Ljava/lang/String;Lmd0/aq3;Landroidx/compose/runtime/a;II)Ld90/a;", "h", "(Ljava/lang/String;Lvz2/e;Landroidx/compose/runtime/a;II)La03/n;", "Landroidx/compose/ui/Modifier;", "modifier", "viewModel", "query", "Lkotlin/Function1;", "Lwt2/c;", "", "navAction", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Landroidx/compose/ui/Modifier;La03/n;Ld90/a;Lwz2/a;Luz2/f;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;II)V", "trips_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: zv2.i */
/* loaded from: classes2.dex */
public final class C88724i {

    /* compiled from: TripAssistGoalComponentView.kt */
    @Metadata(m122959d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0018\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0096\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\u0005\u001a\u00020\u0004H\u0096\u0002¢\u0006\u0004\b\u0005\u0010\u0007¨\u0006\b"}, m122960d2 = {"zv2/i$a", "Liz2/c;", "Luz2/f;", "fetchStrategy", "", "invoke", "(Luz2/f;)V", "()V", "trips_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: zv2.i$a */
    public static final class a implements InterfaceC35841c {

        /* renamed from: a */
        public final /* synthetic */ InterfaceC0087n<SharedUIAndroid_TripAssistGoalQuery.Data> f366946a;

        /* renamed from: b */
        public final /* synthetic */ SharedUIAndroid_TripAssistGoalQuery f366947b;

        /* renamed from: c */
        public final /* synthetic */ EnumC81214a f366948c;

        /* renamed from: d */
        public final /* synthetic */ EnumC76865f f366949d;

        public a(InterfaceC0087n<SharedUIAndroid_TripAssistGoalQuery.Data> interfaceC0087n, SharedUIAndroid_TripAssistGoalQuery sharedUIAndroid_TripAssistGoalQuery, EnumC81214a enumC81214a, EnumC76865f enumC76865f) {
            this.f366946a = interfaceC0087n;
            this.f366947b = sharedUIAndroid_TripAssistGoalQuery;
            this.f366948c = enumC81214a;
            this.f366949d = enumC76865f;
        }

        @Override // iz2.InterfaceC35841c
        public void invoke(EnumC76865f fetchStrategy) {
            Intrinsics.checkNotNullParameter(fetchStrategy, "fetchStrategy");
            this.f366946a.mo241L2(this.f366947b, this.f366948c, fetchStrategy, true);
        }

        @Override // iz2.InterfaceC35841c
        public void invoke() {
            this.f366946a.mo241L2(this.f366947b, this.f366948c, this.f366949d, true);
        }
    }

    /* compiled from: TripAssistGoalComponentView.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.trips.tripAssist.TripAssistGoalComponentViewKt$fetchTripAssistGoalComponentView$3$1", m123675f = "TripAssistGoalComponentView.kt", m123676l = {}, m123677m = "invokeSuspend")
    /* renamed from: zv2.i$b */
    public static final class b extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f366950d;

        /* renamed from: e */
        public final /* synthetic */ InterfaceC0087n<SharedUIAndroid_TripAssistGoalQuery.Data> f366951e;

        /* renamed from: f */
        public final /* synthetic */ SharedUIAndroid_TripAssistGoalQuery f366952f;

        /* renamed from: g */
        public final /* synthetic */ EnumC81214a f366953g;

        /* renamed from: h */
        public final /* synthetic */ EnumC76865f f366954h;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(InterfaceC0087n<SharedUIAndroid_TripAssistGoalQuery.Data> interfaceC0087n, SharedUIAndroid_TripAssistGoalQuery sharedUIAndroid_TripAssistGoalQuery, EnumC81214a enumC81214a, EnumC76865f enumC76865f, Continuation<? super b> continuation) {
            super(2, continuation);
            this.f366951e = interfaceC0087n;
            this.f366952f = sharedUIAndroid_TripAssistGoalQuery;
            this.f366953g = enumC81214a;
            this.f366954h = enumC76865f;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new b(this.f366951e, this.f366952f, this.f366953g, this.f366954h, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            C23268a.m68194g();
            if (this.f366950d != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m122984b(obj);
            this.f366951e.mo241L2(this.f366952f, this.f366953g, this.f366954h, true);
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((b) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:71:0x00d5  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x00d7  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x00da  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x00dd  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x00fd  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x0104  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x011c  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x014d  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x0158  */
    /* JADX WARN: Removed duplicated region for block: B:94:? A[RETURN, SYNTHETIC] */
    /* renamed from: c */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m278712c(androidx.compose.p019ui.Modifier r16, @org.jetbrains.annotations.NotNull final a03.InterfaceC0087n<d90.SharedUIAndroid_TripAssistGoalQuery.Data> r17, @org.jetbrains.annotations.NotNull final d90.SharedUIAndroid_TripAssistGoalQuery r18, @org.jetbrains.annotations.NotNull final wz2.EnumC81214a r19, @org.jetbrains.annotations.NotNull final uz2.EnumC76865f r20, kotlin.jvm.functions.Function1<? super wt2.InterfaceC80868c, kotlin.Unit> r21, androidx.compose.runtime.InterfaceC3048a r22, final int r23, final int r24) throws android.content.res.Resources.NotFoundException {
        /*
            Method dump skipped, instructions count: 355
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: zv2.C88724i.m278712c(androidx.compose.ui.Modifier, a03.n, d90.a, wz2.a, uz2.f, kotlin.jvm.functions.Function1, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: d */
    public static final Unit m278713d(InterfaceC80868c it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.f159932a;
    }

    /* renamed from: e */
    public static final Unit m278714e(Modifier modifier, InterfaceC0087n interfaceC0087n, SharedUIAndroid_TripAssistGoalQuery sharedUIAndroid_TripAssistGoalQuery, EnumC81214a enumC81214a, EnumC76865f enumC76865f, Function1 function1, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) throws Resources.NotFoundException {
        m278712c(modifier, interfaceC0087n, sharedUIAndroid_TripAssistGoalQuery, enumC81214a, enumC76865f, function1, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    @NotNull
    /* renamed from: f */
    public static final InterfaceC0087n<SharedUIAndroid_TripAssistGoalQuery.Data> m278715f(ContextInput contextInput, @NotNull String tripViewId, @NotNull aq3 tripAssistGoalType, EnumC81214a enumC81214a, EnumC76865f enumC76865f, AbstractC78634e abstractC78634e, String str, String str2, InterfaceC3048a interfaceC3048a, int i14, int i15) {
        InterfaceC0087n<SharedUIAndroid_TripAssistGoalQuery.Data> interfaceC0087n;
        Intrinsics.checkNotNullParameter(tripViewId, "tripViewId");
        Intrinsics.checkNotNullParameter(tripAssistGoalType, "tripAssistGoalType");
        interfaceC3048a.mo12271u(1021496098);
        if ((i15 & 1) != 0) {
            contextInput = C66892f0.m209675E(interfaceC3048a, 0);
        }
        EnumC81214a enumC81214a2 = (i15 & 8) != 0 ? EnumC81214a.f335354d : enumC81214a;
        EnumC76865f enumC76865f2 = (i15 & 16) != 0 ? EnumC76865f.f311913e : enumC76865f;
        AbstractC78634e abstractC78634e2 = (i15 & 32) != 0 ? AbstractC78634e.b.f322201b : abstractC78634e;
        String string = (i15 & 64) != 0 ? UUID.randomUUID().toString() : str;
        String string2 = (i15 & 128) != 0 ? UUID.randomUUID().toString() : str2;
        if (C3049b.m12463J()) {
            C3049b.m12472S(1021496098, i14, -1, "com.eg.shareduicomponents.trips.tripAssist.fetchTripAssistGoalComponentView (TripAssistGoalComponentView.kt:56)");
        }
        SharedUIAndroid_TripAssistGoalQuery sharedUIAndroid_TripAssistGoalQueryM278716g = m278716g(contextInput, tripViewId, tripAssistGoalType, interfaceC3048a, i14 & 1022, 0);
        InterfaceC0087n<SharedUIAndroid_TripAssistGoalQuery.Data> interfaceC0087nM278717h = m278717h(string, abstractC78634e2, interfaceC3048a, ((i14 >> 18) & 14) | (AbstractC78634e.f322198a << 3) | ((i14 >> 12) & 112), 0);
        interfaceC3048a.mo12271u(1877147827);
        boolean zMo12203Q = interfaceC3048a.mo12203Q(interfaceC0087nM278717h) | interfaceC3048a.mo12203Q(sharedUIAndroid_TripAssistGoalQueryM278716g) | ((((i14 & 7168) ^ 3072) > 2048 && interfaceC3048a.mo12268t(enumC81214a2)) || (i14 & 3072) == 2048) | ((((57344 & i14) ^ 24576) > 16384 && interfaceC3048a.mo12268t(enumC76865f2)) || (i14 & 24576) == 16384);
        Object objMo12199O = interfaceC3048a.mo12199O();
        if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
            Object bVar = new b(interfaceC0087nM278717h, sharedUIAndroid_TripAssistGoalQueryM278716g, enumC81214a2, enumC76865f2, null);
            interfaceC0087n = interfaceC0087nM278717h;
            interfaceC3048a.mo12187I(bVar);
            objMo12199O = bVar;
        } else {
            interfaceC0087n = interfaceC0087nM278717h;
        }
        interfaceC3048a.mo12262r();
        C90423g0.m167427g(string2, (Function2) objMo12199O, interfaceC3048a, (i14 >> 21) & 14);
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
        return interfaceC0087n;
    }

    @NotNull
    /* renamed from: g */
    public static final SharedUIAndroid_TripAssistGoalQuery m278716g(ContextInput contextInput, @NotNull String tripViewId, @NotNull aq3 tripAssistGoalType, InterfaceC3048a interfaceC3048a, int i14, int i15) {
        Intrinsics.checkNotNullParameter(tripViewId, "tripViewId");
        Intrinsics.checkNotNullParameter(tripAssistGoalType, "tripAssistGoalType");
        interfaceC3048a.mo12271u(747603475);
        boolean z14 = true;
        if ((i15 & 1) != 0) {
            contextInput = C66892f0.m209675E(interfaceC3048a, 0);
        }
        if (C3049b.m12463J()) {
            C3049b.m12472S(747603475, i14, -1, "com.eg.shareduicomponents.trips.tripAssist.getTripAssistGoalQuery (TripAssistGoalComponentView.kt:79)");
        }
        interfaceC3048a.mo12271u(-1288460661);
        boolean zMo12268t = interfaceC3048a.mo12268t(contextInput);
        if ((((i14 & 112) ^ 48) <= 32 || !interfaceC3048a.mo12268t(tripViewId)) && (i14 & 48) != 32) {
            z14 = false;
        }
        boolean z15 = zMo12268t | z14;
        Object objMo12199O = interfaceC3048a.mo12199O();
        if (z15 || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
            objMo12199O = new SharedUIAndroid_TripAssistGoalQuery(contextInput, tripAssistGoalType, tripViewId);
            interfaceC3048a.mo12187I(objMo12199O);
        }
        SharedUIAndroid_TripAssistGoalQuery sharedUIAndroid_TripAssistGoalQuery = (SharedUIAndroid_TripAssistGoalQuery) objMo12199O;
        interfaceC3048a.mo12262r();
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
        return sharedUIAndroid_TripAssistGoalQuery;
    }

    @NotNull
    /* renamed from: h */
    public static final InterfaceC0087n<SharedUIAndroid_TripAssistGoalQuery.Data> m278717h(@NotNull String viewModelKey, AbstractC78634e abstractC78634e, InterfaceC3048a interfaceC3048a, int i14, int i15) {
        Intrinsics.checkNotNullParameter(viewModelKey, "viewModelKey");
        interfaceC3048a.mo12271u(-693006510);
        if ((i15 & 2) != 0) {
            abstractC78634e = AbstractC78634e.b.f322201b;
        }
        AbstractC78634e abstractC78634e2 = abstractC78634e;
        if (C3049b.m12463J()) {
            C3049b.m12472S(-693006510, i14, -1, "com.eg.shareduicomponents.trips.tripAssist.getTripAssistGoalSharedUIModel (TripAssistGoalComponentView.kt:89)");
        }
        InterfaceC0087n<SharedUIAndroid_TripAssistGoalQuery.Data> interfaceC0087nM209701z = C66892f0.m209701z(abstractC78634e2, false, false, viewModelKey, interfaceC3048a, AbstractC78634e.f322198a | ((i14 >> 3) & 14) | ((i14 << 9) & 7168), 6);
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
        return interfaceC0087nM209701z;
    }
}
