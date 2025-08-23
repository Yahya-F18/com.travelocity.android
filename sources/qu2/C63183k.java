package qu2;

import a03.InterfaceC0087n;
import androidx.compose.p019ui.Modifier;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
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
import ma.AbstractC46506w0;
import md0.ContextInput;
import md0.TripViewIdInput;
import md0.ds3;
import org.jetbrains.annotations.NotNull;
import p70.SharedUIAndroid_TripCancellationPolicyQuery;
import rz2.C66892f0;
import uz2.EnumC76865f;
import vz2.AbstractC78634e;
import wt2.InterfaceC80868c;
import wz2.EnumC81214a;
import xv3.InterfaceC84103o0;

/* compiled from: TripsCancellationPolicyComponentView.kt */
@Metadata(m122959d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\f\u001aY\u0010\u000f\u001a\u00020\r2\b\b\u0002\u0010\u0001\u001a\u00020\u00002\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\u0006\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\b\u001a\u00020\u00072\b\b\u0002\u0010\n\u001a\u00020\t2\u0014\b\u0002\u0010\u000e\u001a\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\r0\u000bH\u0007¢\u0006\u0004\b\u000f\u0010\u0010\u001ae\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\b\b\u0002\u0010\u0012\u001a\u00020\u00112\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u00132\u0006\u0010\u0015\u001a\u00020\u00132\b\b\u0002\u0010\b\u001a\u00020\u00072\b\b\u0002\u0010\n\u001a\u00020\t2\b\b\u0002\u0010\u0017\u001a\u00020\u00162\b\b\u0002\u0010\u0018\u001a\u00020\u00132\b\b\u0002\u0010\u0019\u001a\u00020\u0013H\u0007¢\u0006\u0004\b\u001a\u0010\u001b\u001a-\u0010\u001c\u001a\u00020\u00052\b\b\u0002\u0010\u0012\u001a\u00020\u00112\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u00132\u0006\u0010\u0015\u001a\u00020\u0013H\u0007¢\u0006\u0004\b\u001c\u0010\u001d\u001a'\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\u0006\u0010\u0018\u001a\u00020\u00132\b\b\u0002\u0010\u0017\u001a\u00020\u0016H\u0007¢\u0006\u0004\b\u001e\u0010\u001f\u001a?\u0010 \u001a\u00020\r2\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u00132\u0006\u0010\u0015\u001a\u00020\u00132\b\b\u0002\u0010\b\u001a\u00020\u00072\b\b\u0002\u0010\n\u001a\u00020\t2\b\b\u0002\u0010\u0017\u001a\u00020\u0016¢\u0006\u0004\b \u0010!¨\u0006\""}, m122960d2 = {"Landroidx/compose/ui/Modifier;", "modifier", "La03/n;", "Lp70/a$b;", "viewModel", "Lp70/a;", "query", "Lwz2/a;", "cacheStrategy", "Luz2/f;", "fetchStrategy", "Lkotlin/Function1;", "Lwt2/c;", "", "navAction", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Landroidx/compose/ui/Modifier;La03/n;Lp70/a;Lwz2/a;Luz2/f;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;II)V", "Lmd0/u40;", "context", "", "tripItemId", "tripViewId", "Lvz2/e;", "batching", "viewModelKey", "refreshKey", "h", "(Lmd0/u40;Ljava/lang/String;Ljava/lang/String;Lwz2/a;Luz2/f;Lvz2/e;Ljava/lang/String;Ljava/lang/String;Landroidx/compose/runtime/a;II)La03/n;", "i", "(Lmd0/u40;Ljava/lang/String;Ljava/lang/String;Landroidx/compose/runtime/a;II)Lp70/a;", "j", "(Ljava/lang/String;Lvz2/e;Landroidx/compose/runtime/a;II)La03/n;", PhoneLaunchActivity.TAG, "(Ljava/lang/String;Ljava/lang/String;Lwz2/a;Luz2/f;Lvz2/e;)V", "trips_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: qu2.k */
/* loaded from: classes2.dex */
public final class C63183k {

    /* compiled from: TripsCancellationPolicyComponentView.kt */
    @Metadata(m122959d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0018\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0096\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\u0005\u001a\u00020\u0004H\u0096\u0002¢\u0006\u0004\b\u0005\u0010\u0007¨\u0006\b"}, m122960d2 = {"qu2/k$a", "Liz2/c;", "Luz2/f;", "fetchStrategy", "", "invoke", "(Luz2/f;)V", "()V", "trips_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: qu2.k$a */
    public static final class a implements InterfaceC35841c {

        /* renamed from: a */
        public final /* synthetic */ InterfaceC0087n<SharedUIAndroid_TripCancellationPolicyQuery.Data> f251992a;

        /* renamed from: b */
        public final /* synthetic */ SharedUIAndroid_TripCancellationPolicyQuery f251993b;

        /* renamed from: c */
        public final /* synthetic */ EnumC81214a f251994c;

        /* renamed from: d */
        public final /* synthetic */ EnumC76865f f251995d;

        public a(InterfaceC0087n<SharedUIAndroid_TripCancellationPolicyQuery.Data> interfaceC0087n, SharedUIAndroid_TripCancellationPolicyQuery sharedUIAndroid_TripCancellationPolicyQuery, EnumC81214a enumC81214a, EnumC76865f enumC76865f) {
            this.f251992a = interfaceC0087n;
            this.f251993b = sharedUIAndroid_TripCancellationPolicyQuery;
            this.f251994c = enumC81214a;
            this.f251995d = enumC76865f;
        }

        @Override // iz2.InterfaceC35841c
        public void invoke(EnumC76865f fetchStrategy) {
            Intrinsics.checkNotNullParameter(fetchStrategy, "fetchStrategy");
            this.f251992a.mo241L2(this.f251993b, this.f251994c, fetchStrategy, true);
        }

        @Override // iz2.InterfaceC35841c
        public void invoke() {
            this.f251992a.mo241L2(this.f251993b, this.f251994c, this.f251995d, true);
        }
    }

    /* compiled from: TripsCancellationPolicyComponentView.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.trips.itemdetails.cancellationpolicy.TripsCancellationPolicyComponentViewKt$fetchTripCancellationPolicyView$1$1", m123675f = "TripsCancellationPolicyComponentView.kt", m123676l = {}, m123677m = "invokeSuspend")
    /* renamed from: qu2.k$b */
    public static final class b extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f251996d;

        /* renamed from: e */
        public final /* synthetic */ InterfaceC0087n<SharedUIAndroid_TripCancellationPolicyQuery.Data> f251997e;

        /* renamed from: f */
        public final /* synthetic */ SharedUIAndroid_TripCancellationPolicyQuery f251998f;

        /* renamed from: g */
        public final /* synthetic */ EnumC81214a f251999g;

        /* renamed from: h */
        public final /* synthetic */ EnumC76865f f252000h;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(InterfaceC0087n<SharedUIAndroid_TripCancellationPolicyQuery.Data> interfaceC0087n, SharedUIAndroid_TripCancellationPolicyQuery sharedUIAndroid_TripCancellationPolicyQuery, EnumC81214a enumC81214a, EnumC76865f enumC76865f, Continuation<? super b> continuation) {
            super(2, continuation);
            this.f251997e = interfaceC0087n;
            this.f251998f = sharedUIAndroid_TripCancellationPolicyQuery;
            this.f251999g = enumC81214a;
            this.f252000h = enumC76865f;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new b(this.f251997e, this.f251998f, this.f251999g, this.f252000h, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            C23268a.m68194g();
            if (this.f251996d != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m122984b(obj);
            this.f251997e.mo241L2(this.f251998f, this.f251999g, this.f252000h, true);
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((b) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:101:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:46:0x0084  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0089  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x00a1  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x00a5  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x00bf  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x00cf  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x00d1  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x00d4  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x00d7  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x00da  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x00dd  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x00e0  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x00e3  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x0104  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x010b  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x0123  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x0159  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x0165  */
    /* renamed from: c */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m196540c(androidx.compose.p019ui.Modifier r17, @org.jetbrains.annotations.NotNull final a03.InterfaceC0087n<p70.SharedUIAndroid_TripCancellationPolicyQuery.Data> r18, @org.jetbrains.annotations.NotNull final p70.SharedUIAndroid_TripCancellationPolicyQuery r19, wz2.EnumC81214a r20, uz2.EnumC76865f r21, kotlin.jvm.functions.Function1<? super wt2.InterfaceC80868c, kotlin.Unit> r22, androidx.compose.runtime.InterfaceC3048a r23, final int r24, final int r25) {
        /*
            Method dump skipped, instructions count: 368
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: qu2.C63183k.m196540c(androidx.compose.ui.Modifier, a03.n, p70.a, wz2.a, uz2.f, kotlin.jvm.functions.Function1, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: d */
    public static final Unit m196541d(InterfaceC80868c it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.f159932a;
    }

    /* renamed from: e */
    public static final Unit m196542e(Modifier modifier, InterfaceC0087n interfaceC0087n, SharedUIAndroid_TripCancellationPolicyQuery sharedUIAndroid_TripCancellationPolicyQuery, EnumC81214a enumC81214a, EnumC76865f enumC76865f, Function1 function1, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m196540c(modifier, interfaceC0087n, sharedUIAndroid_TripCancellationPolicyQuery, enumC81214a, enumC76865f, function1, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: f */
    public static final void m196543f(String str, @NotNull String tripViewId, @NotNull EnumC81214a cacheStrategy, @NotNull EnumC76865f fetchStrategy, @NotNull AbstractC78634e batching) {
        Intrinsics.checkNotNullParameter(tripViewId, "tripViewId");
        Intrinsics.checkNotNullParameter(cacheStrategy, "cacheStrategy");
        Intrinsics.checkNotNullParameter(fetchStrategy, "fetchStrategy");
        Intrinsics.checkNotNullParameter(batching, "batching");
        C66892f0.m209688m(batching, false, false, 6, null).mo241L2(new SharedUIAndroid_TripCancellationPolicyQuery(C66892f0.m209689n().contextInput(), new TripViewIdInput(tripViewId, ds3.f190014h), AbstractC46506w0.INSTANCE.m146519c(str != null ? new TripViewIdInput(str, ds3.f190013g) : null)), cacheStrategy, fetchStrategy, true);
    }

    /* renamed from: g */
    public static /* synthetic */ void m196544g(String str, String str2, EnumC81214a enumC81214a, EnumC76865f enumC76865f, AbstractC78634e abstractC78634e, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            str = null;
        }
        if ((i14 & 4) != 0) {
            enumC81214a = EnumC81214a.f335356f;
        }
        if ((i14 & 8) != 0) {
            enumC76865f = EnumC76865f.f311913e;
        }
        if ((i14 & 16) != 0) {
            abstractC78634e = AbstractC78634e.b.f322201b;
        }
        m196543f(str, str2, enumC81214a, enumC76865f, abstractC78634e);
    }

    @NotNull
    /* renamed from: h */
    public static final InterfaceC0087n<SharedUIAndroid_TripCancellationPolicyQuery.Data> m196545h(ContextInput contextInput, String str, @NotNull String tripViewId, EnumC81214a enumC81214a, EnumC76865f enumC76865f, AbstractC78634e abstractC78634e, String str2, String str3, InterfaceC3048a interfaceC3048a, int i14, int i15) {
        InterfaceC0087n<SharedUIAndroid_TripCancellationPolicyQuery.Data> interfaceC0087n;
        Intrinsics.checkNotNullParameter(tripViewId, "tripViewId");
        interfaceC3048a.mo12271u(-458209594);
        if ((i15 & 1) != 0) {
            contextInput = C66892f0.m209675E(interfaceC3048a, 0);
        }
        if ((i15 & 2) != 0) {
            str = null;
        }
        EnumC81214a enumC81214a2 = (i15 & 8) != 0 ? EnumC81214a.f335356f : enumC81214a;
        EnumC76865f enumC76865f2 = (i15 & 16) != 0 ? EnumC76865f.f311913e : enumC76865f;
        AbstractC78634e abstractC78634e2 = (i15 & 32) != 0 ? AbstractC78634e.b.f322201b : abstractC78634e;
        String string = (i15 & 64) != 0 ? UUID.randomUUID().toString() : str2;
        String string2 = (i15 & 128) != 0 ? UUID.randomUUID().toString() : str3;
        if (C3049b.m12463J()) {
            C3049b.m12472S(-458209594, i14, -1, "com.eg.shareduicomponents.trips.itemdetails.cancellationpolicy.fetchTripCancellationPolicyView (TripsCancellationPolicyComponentView.kt:64)");
        }
        SharedUIAndroid_TripCancellationPolicyQuery sharedUIAndroid_TripCancellationPolicyQueryM196546i = m196546i(contextInput, str, tripViewId, interfaceC3048a, i14 & 1022, 0);
        InterfaceC0087n<SharedUIAndroid_TripCancellationPolicyQuery.Data> interfaceC0087nM196547j = m196547j(string, abstractC78634e2, interfaceC3048a, ((i14 >> 18) & 14) | (AbstractC78634e.f322198a << 3) | ((i14 >> 12) & 112), 0);
        interfaceC3048a.mo12271u(-415897397);
        boolean zMo12203Q = interfaceC3048a.mo12203Q(interfaceC0087nM196547j) | interfaceC3048a.mo12203Q(sharedUIAndroid_TripCancellationPolicyQueryM196546i) | ((((i14 & 7168) ^ 3072) > 2048 && interfaceC3048a.mo12268t(enumC81214a2)) || (i14 & 3072) == 2048) | ((((57344 & i14) ^ 24576) > 16384 && interfaceC3048a.mo12268t(enumC76865f2)) || (i14 & 24576) == 16384);
        Object objMo12199O = interfaceC3048a.mo12199O();
        if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
            objMo12199O = new b(interfaceC0087nM196547j, sharedUIAndroid_TripCancellationPolicyQueryM196546i, enumC81214a2, enumC76865f2, null);
            interfaceC0087n = interfaceC0087nM196547j;
            interfaceC3048a.mo12187I(objMo12199O);
        } else {
            interfaceC0087n = interfaceC0087nM196547j;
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
    /* renamed from: i */
    public static final SharedUIAndroid_TripCancellationPolicyQuery m196546i(ContextInput contextInput, String str, @NotNull String tripViewId, InterfaceC3048a interfaceC3048a, int i14, int i15) {
        Intrinsics.checkNotNullParameter(tripViewId, "tripViewId");
        interfaceC3048a.mo12271u(1437514539);
        if ((i15 & 1) != 0) {
            contextInput = C66892f0.m209675E(interfaceC3048a, 0);
        }
        if ((i15 & 2) != 0) {
            str = null;
        }
        if (C3049b.m12463J()) {
            C3049b.m12472S(1437514539, i14, -1, "com.eg.shareduicomponents.trips.itemdetails.cancellationpolicy.getTripCancellationPolicyQuery (TripsCancellationPolicyComponentView.kt:88)");
        }
        SharedUIAndroid_TripCancellationPolicyQuery sharedUIAndroid_TripCancellationPolicyQuery = new SharedUIAndroid_TripCancellationPolicyQuery(contextInput, new TripViewIdInput(tripViewId, ds3.f190014h), AbstractC46506w0.INSTANCE.m146519c(str != null ? new TripViewIdInput(str, ds3.f190013g) : null));
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
        return sharedUIAndroid_TripCancellationPolicyQuery;
    }

    @NotNull
    /* renamed from: j */
    public static final InterfaceC0087n<SharedUIAndroid_TripCancellationPolicyQuery.Data> m196547j(@NotNull String viewModelKey, AbstractC78634e abstractC78634e, InterfaceC3048a interfaceC3048a, int i14, int i15) {
        Intrinsics.checkNotNullParameter(viewModelKey, "viewModelKey");
        interfaceC3048a.mo12271u(1115550077);
        if ((i15 & 2) != 0) {
            abstractC78634e = AbstractC78634e.b.f322201b;
        }
        AbstractC78634e abstractC78634e2 = abstractC78634e;
        if (C3049b.m12463J()) {
            C3049b.m12472S(1115550077, i14, -1, "com.eg.shareduicomponents.trips.itemdetails.cancellationpolicy.getTripCancellationPolicySharedUIModel (TripsCancellationPolicyComponentView.kt:110)");
        }
        InterfaceC0087n<SharedUIAndroid_TripCancellationPolicyQuery.Data> interfaceC0087nM209701z = C66892f0.m209701z(abstractC78634e2, false, false, viewModelKey, interfaceC3048a, AbstractC78634e.f322198a | ((i14 >> 3) & 14) | ((i14 << 9) & 7168), 6);
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
        return interfaceC0087nM209701z;
    }
}
