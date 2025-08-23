package pu2;

import a03.InterfaceC0087n;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import du3.C23268a;
import iz2.InterfaceC35841c;
import java.util.UUID;
import k70.AndroidSharedUI_TripBookingSummaryQuery;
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
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import ma.AbstractC46506w0;
import md0.ContextInput;
import md0.TripViewIdInput;
import md0.ds3;
import org.jetbrains.annotations.NotNull;
import rz2.C66892f0;
import uz2.EnumC76865f;
import vz2.AbstractC78634e;
import wt2.InterfaceC80868c;
import wz2.EnumC81214a;
import xv3.InterfaceC84103o0;

/* compiled from: TripsBookingSummaryComponentView.kt */
@Metadata(m122959d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\f\u001ao\u0010\u0011\u001a\u00020\u000b2\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u00002\u0006\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\b\u001a\u00020\u00072\u0014\b\u0002\u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u000b0\t2\b\b\u0002\u0010\u000e\u001a\u00020\r2\u0014\b\u0002\u0010\u0010\u001a\u000e\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u000b0\tH\u0007¢\u0006\u0004\b\u0011\u0010\u0012\u001ae\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u00010\u00002\b\b\u0002\u0010\u0014\u001a\u00020\u00132\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u00152\u0006\u0010\u0017\u001a\u00020\u00152\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\b\u001a\u00020\u00072\b\b\u0002\u0010\u0019\u001a\u00020\u00182\b\b\u0002\u0010\u001a\u001a\u00020\u00152\b\b\u0002\u0010\u001b\u001a\u00020\u0015H\u0007¢\u0006\u0004\b\u001c\u0010\u001d\u001a-\u0010\u001e\u001a\u00020\u00032\b\b\u0002\u0010\u0014\u001a\u00020\u00132\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u00152\u0006\u0010\u0017\u001a\u00020\u0015H\u0007¢\u0006\u0004\b\u001e\u0010\u001f\u001a'\u0010 \u001a\b\u0012\u0004\u0012\u00020\u00010\u00002\u0006\u0010\u001a\u001a\u00020\u00152\b\b\u0002\u0010\u0019\u001a\u00020\u0018H\u0007¢\u0006\u0004\b \u0010!\u001a?\u0010\"\u001a\u00020\u000b2\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u00152\u0006\u0010\u0017\u001a\u00020\u00152\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\b\u001a\u00020\u00072\b\b\u0002\u0010\u0019\u001a\u00020\u0018¢\u0006\u0004\b\"\u0010#¨\u0006$"}, m122960d2 = {"La03/n;", "Lk70/a$b;", "viewModel", "Lk70/a;", "query", "Lwz2/a;", "cacheStrategy", "Luz2/f;", "fetchStrategy", "Lkotlin/Function1;", "Lwt2/c;", "", "navAction", "", "isRequiredComponent", "", "onError", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(La03/n;Lk70/a;Lwz2/a;Luz2/f;Lkotlin/jvm/functions/Function1;ZLkotlin/jvm/functions/Function3;Landroidx/compose/runtime/a;II)V", "Lmd0/u40;", "context", "", "tripItemId", "tripViewId", "Lvz2/e;", "batching", "viewModelKey", "refreshKey", PhoneLaunchActivity.TAG, "(Lmd0/u40;Ljava/lang/String;Ljava/lang/String;Lwz2/a;Luz2/f;Lvz2/e;Ljava/lang/String;Ljava/lang/String;Landroidx/compose/runtime/a;II)La03/n;", "i", "(Lmd0/u40;Ljava/lang/String;Ljava/lang/String;Landroidx/compose/runtime/a;II)Lk70/a;", "j", "(Ljava/lang/String;Lvz2/e;Landroidx/compose/runtime/a;II)La03/n;", "g", "(Ljava/lang/String;Ljava/lang/String;Lwz2/a;Luz2/f;Lvz2/e;)V", "trips_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: pu2.v */
/* loaded from: classes2.dex */
public final class C61050v {

    /* compiled from: TripsBookingSummaryComponentView.kt */
    @Metadata(m122959d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0018\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0096\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\u0005\u001a\u00020\u0004H\u0096\u0002¢\u0006\u0004\b\u0005\u0010\u0007¨\u0006\b"}, m122960d2 = {"pu2/v$a", "Liz2/c;", "Luz2/f;", "fetchStrategy", "", "invoke", "(Luz2/f;)V", "()V", "trips_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: pu2.v$a */
    public static final class a implements InterfaceC35841c {

        /* renamed from: a */
        public final /* synthetic */ InterfaceC0087n<AndroidSharedUI_TripBookingSummaryQuery.Data> f242869a;

        /* renamed from: b */
        public final /* synthetic */ AndroidSharedUI_TripBookingSummaryQuery f242870b;

        /* renamed from: c */
        public final /* synthetic */ EnumC81214a f242871c;

        /* renamed from: d */
        public final /* synthetic */ EnumC76865f f242872d;

        public a(InterfaceC0087n<AndroidSharedUI_TripBookingSummaryQuery.Data> interfaceC0087n, AndroidSharedUI_TripBookingSummaryQuery androidSharedUI_TripBookingSummaryQuery, EnumC81214a enumC81214a, EnumC76865f enumC76865f) {
            this.f242869a = interfaceC0087n;
            this.f242870b = androidSharedUI_TripBookingSummaryQuery;
            this.f242871c = enumC81214a;
            this.f242872d = enumC76865f;
        }

        @Override // iz2.InterfaceC35841c
        public void invoke(EnumC76865f fetchStrategy) {
            Intrinsics.checkNotNullParameter(fetchStrategy, "fetchStrategy");
            this.f242869a.mo241L2(this.f242870b, this.f242871c, fetchStrategy, true);
        }

        @Override // iz2.InterfaceC35841c
        public void invoke() {
            this.f242869a.mo241L2(this.f242870b, this.f242871c, this.f242872d, true);
        }
    }

    /* compiled from: TripsBookingSummaryComponentView.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.trips.itemdetails.bookingsummary.TripsBookingSummaryComponentViewKt$fetchTripTripBookingSummaryView$1$1", m123675f = "TripsBookingSummaryComponentView.kt", m123676l = {}, m123677m = "invokeSuspend")
    /* renamed from: pu2.v$b */
    public static final class b extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f242873d;

        /* renamed from: e */
        public final /* synthetic */ InterfaceC0087n<AndroidSharedUI_TripBookingSummaryQuery.Data> f242874e;

        /* renamed from: f */
        public final /* synthetic */ AndroidSharedUI_TripBookingSummaryQuery f242875f;

        /* renamed from: g */
        public final /* synthetic */ EnumC81214a f242876g;

        /* renamed from: h */
        public final /* synthetic */ EnumC76865f f242877h;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(InterfaceC0087n<AndroidSharedUI_TripBookingSummaryQuery.Data> interfaceC0087n, AndroidSharedUI_TripBookingSummaryQuery androidSharedUI_TripBookingSummaryQuery, EnumC81214a enumC81214a, EnumC76865f enumC76865f, Continuation<? super b> continuation) {
            super(2, continuation);
            this.f242874e = interfaceC0087n;
            this.f242875f = androidSharedUI_TripBookingSummaryQuery;
            this.f242876g = enumC81214a;
            this.f242877h = enumC76865f;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new b(this.f242874e, this.f242875f, this.f242876g, this.f242877h, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            C23268a.m68194g();
            if (this.f242873d != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m122984b(obj);
            this.f242874e.mo241L2(this.f242875f, this.f242876g, this.f242877h, true);
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((b) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:100:0x0121  */
    /* JADX WARN: Removed duplicated region for block: B:101:0x0128  */
    /* JADX WARN: Removed duplicated region for block: B:104:0x012f  */
    /* JADX WARN: Removed duplicated region for block: B:107:0x014a  */
    /* JADX WARN: Removed duplicated region for block: B:110:0x0187  */
    /* JADX WARN: Removed duplicated region for block: B:114:0x0196  */
    /* JADX WARN: Removed duplicated region for block: B:116:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0066  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x006b  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0081  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0086  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x009e  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x00a2  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x00b9  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x00bd  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x00db  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x00ec  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x00ee  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x00f1  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x00f4  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x00f9  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x0119  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x011c  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x011e  */
    /* renamed from: c */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m190700c(@org.jetbrains.annotations.NotNull final a03.InterfaceC0087n<k70.AndroidSharedUI_TripBookingSummaryQuery.Data> r17, @org.jetbrains.annotations.NotNull final k70.AndroidSharedUI_TripBookingSummaryQuery r18, wz2.EnumC81214a r19, uz2.EnumC76865f r20, kotlin.jvm.functions.Function1<? super wt2.InterfaceC80868c, kotlin.Unit> r21, boolean r22, kotlin.jvm.functions.Function3<? super java.lang.Throwable, ? super androidx.compose.runtime.InterfaceC3048a, ? super java.lang.Integer, kotlin.Unit> r23, androidx.compose.runtime.InterfaceC3048a r24, final int r25, final int r26) {
        /*
            Method dump skipped, instructions count: 417
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: pu2.C61050v.m190700c(a03.n, k70.a, wz2.a, uz2.f, kotlin.jvm.functions.Function1, boolean, kotlin.jvm.functions.Function3, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: d */
    public static final Unit m190701d(InterfaceC80868c it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.f159932a;
    }

    /* renamed from: e */
    public static final Unit m190702e(InterfaceC0087n interfaceC0087n, AndroidSharedUI_TripBookingSummaryQuery androidSharedUI_TripBookingSummaryQuery, EnumC81214a enumC81214a, EnumC76865f enumC76865f, Function1 function1, boolean z14, Function3 function3, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m190700c(interfaceC0087n, androidSharedUI_TripBookingSummaryQuery, enumC81214a, enumC76865f, function1, z14, function3, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    @NotNull
    /* renamed from: f */
    public static final InterfaceC0087n<AndroidSharedUI_TripBookingSummaryQuery.Data> m190703f(ContextInput contextInput, String str, @NotNull String tripViewId, EnumC81214a enumC81214a, EnumC76865f enumC76865f, AbstractC78634e abstractC78634e, String str2, String str3, InterfaceC3048a interfaceC3048a, int i14, int i15) {
        InterfaceC0087n<AndroidSharedUI_TripBookingSummaryQuery.Data> interfaceC0087n;
        Intrinsics.checkNotNullParameter(tripViewId, "tripViewId");
        interfaceC3048a.mo12271u(1491107587);
        if ((i15 & 1) != 0) {
            contextInput = C66892f0.m209675E(interfaceC3048a, 0);
        }
        if ((i15 & 2) != 0) {
            str = null;
        }
        EnumC81214a enumC81214a2 = (i15 & 8) != 0 ? EnumC81214a.f335354d : enumC81214a;
        EnumC76865f enumC76865f2 = (i15 & 16) != 0 ? EnumC76865f.f311913e : enumC76865f;
        AbstractC78634e abstractC78634e2 = (i15 & 32) != 0 ? AbstractC78634e.b.f322201b : abstractC78634e;
        String string = (i15 & 64) != 0 ? UUID.randomUUID().toString() : str2;
        String string2 = (i15 & 128) != 0 ? UUID.randomUUID().toString() : str3;
        if (C3049b.m12463J()) {
            C3049b.m12472S(1491107587, i14, -1, "com.eg.shareduicomponents.trips.itemdetails.bookingsummary.fetchTripTripBookingSummaryView (TripsBookingSummaryComponentView.kt:64)");
        }
        AndroidSharedUI_TripBookingSummaryQuery androidSharedUI_TripBookingSummaryQueryM190706i = m190706i(contextInput, str, tripViewId, interfaceC3048a, i14 & 1022, 0);
        InterfaceC0087n<AndroidSharedUI_TripBookingSummaryQuery.Data> interfaceC0087nM190707j = m190707j(string, abstractC78634e2, interfaceC3048a, ((i14 >> 18) & 14) | (AbstractC78634e.f322198a << 3) | ((i14 >> 12) & 112), 0);
        interfaceC3048a.mo12271u(799398560);
        boolean zMo12203Q = interfaceC3048a.mo12203Q(interfaceC0087nM190707j) | interfaceC3048a.mo12203Q(androidSharedUI_TripBookingSummaryQueryM190706i) | ((((i14 & 7168) ^ 3072) > 2048 && interfaceC3048a.mo12268t(enumC81214a2)) || (i14 & 3072) == 2048) | ((((57344 & i14) ^ 24576) > 16384 && interfaceC3048a.mo12268t(enumC76865f2)) || (i14 & 24576) == 16384);
        Object objMo12199O = interfaceC3048a.mo12199O();
        if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
            objMo12199O = new b(interfaceC0087nM190707j, androidSharedUI_TripBookingSummaryQueryM190706i, enumC81214a2, enumC76865f2, null);
            interfaceC0087n = interfaceC0087nM190707j;
            interfaceC3048a.mo12187I(objMo12199O);
        } else {
            interfaceC0087n = interfaceC0087nM190707j;
        }
        interfaceC3048a.mo12262r();
        C90423g0.m167427g(string2, (Function2) objMo12199O, interfaceC3048a, (i14 >> 21) & 14);
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
        return interfaceC0087n;
    }

    /* renamed from: g */
    public static final void m190704g(String str, @NotNull String tripViewId, @NotNull EnumC81214a cacheStrategy, @NotNull EnumC76865f fetchStrategy, @NotNull AbstractC78634e batching) {
        Intrinsics.checkNotNullParameter(tripViewId, "tripViewId");
        Intrinsics.checkNotNullParameter(cacheStrategy, "cacheStrategy");
        Intrinsics.checkNotNullParameter(fetchStrategy, "fetchStrategy");
        Intrinsics.checkNotNullParameter(batching, "batching");
        C66892f0.m209688m(batching, false, false, 6, null).mo241L2(new AndroidSharedUI_TripBookingSummaryQuery(new TripViewIdInput(tripViewId, ds3.f190014h), AbstractC46506w0.INSTANCE.m146519c(str != null ? new TripViewIdInput(str, ds3.f190013g) : null), C66892f0.m209689n().contextInput()), cacheStrategy, fetchStrategy, true);
    }

    /* renamed from: h */
    public static /* synthetic */ void m190705h(String str, String str2, EnumC81214a enumC81214a, EnumC76865f enumC76865f, AbstractC78634e abstractC78634e, int i14, Object obj) {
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
        m190704g(str, str2, enumC81214a, enumC76865f, abstractC78634e);
    }

    @NotNull
    /* renamed from: i */
    public static final AndroidSharedUI_TripBookingSummaryQuery m190706i(ContextInput contextInput, String str, @NotNull String tripViewId, InterfaceC3048a interfaceC3048a, int i14, int i15) {
        Intrinsics.checkNotNullParameter(tripViewId, "tripViewId");
        interfaceC3048a.mo12271u(1970485949);
        if ((i15 & 1) != 0) {
            contextInput = C66892f0.m209675E(interfaceC3048a, 0);
        }
        if ((i15 & 2) != 0) {
            str = null;
        }
        if (C3049b.m12463J()) {
            C3049b.m12472S(1970485949, i14, -1, "com.eg.shareduicomponents.trips.itemdetails.bookingsummary.getTripBookingSummaryQuery (TripsBookingSummaryComponentView.kt:87)");
        }
        AndroidSharedUI_TripBookingSummaryQuery androidSharedUI_TripBookingSummaryQuery = new AndroidSharedUI_TripBookingSummaryQuery(new TripViewIdInput(tripViewId, ds3.f190014h), AbstractC46506w0.INSTANCE.m146519c(str != null ? new TripViewIdInput(str, ds3.f190013g) : null), contextInput);
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
        return androidSharedUI_TripBookingSummaryQuery;
    }

    @NotNull
    /* renamed from: j */
    public static final InterfaceC0087n<AndroidSharedUI_TripBookingSummaryQuery.Data> m190707j(@NotNull String viewModelKey, AbstractC78634e abstractC78634e, InterfaceC3048a interfaceC3048a, int i14, int i15) {
        Intrinsics.checkNotNullParameter(viewModelKey, "viewModelKey");
        interfaceC3048a.mo12271u(1325150533);
        if ((i15 & 2) != 0) {
            abstractC78634e = AbstractC78634e.b.f322201b;
        }
        AbstractC78634e abstractC78634e2 = abstractC78634e;
        if (C3049b.m12463J()) {
            C3049b.m12472S(1325150533, i14, -1, "com.eg.shareduicomponents.trips.itemdetails.bookingsummary.getTripBookingSummarySharedUIModel (TripsBookingSummaryComponentView.kt:112)");
        }
        InterfaceC0087n<AndroidSharedUI_TripBookingSummaryQuery.Data> interfaceC0087nM209701z = C66892f0.m209701z(abstractC78634e2, false, false, viewModelKey, interfaceC3048a, AbstractC78634e.f322198a | ((i14 >> 3) & 14) | ((i14 << 9) & 7168), 6);
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
        return interfaceC0087nM209701z;
    }
}
