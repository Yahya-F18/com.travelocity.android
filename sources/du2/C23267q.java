package du2;

import a03.InterfaceC0087n;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import du3.C23268a;
import java.util.UUID;
import kotlin.C53512x1;
import kotlin.C90423g0;
import kotlin.InterfaceC53450i2;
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
import md0.CoordinatesInput;
import org.jetbrains.annotations.NotNull;
import p662v4.C77246a;
import p701wd.TripItemContextualCardsQuery;
import rz2.C66892f0;
import uz2.EnumC76865f;
import vz2.AbstractC78634e;
import wt2.InterfaceC80868c;
import wz2.EnumC81214a;
import xv3.InterfaceC84103o0;

/* compiled from: TripItemContextualCardsView.kt */
@Metadata(m122959d1 = {"\u0000P\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a?\u0010\n\u001a\u00020\t2\u0006\u0010\u0001\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00002\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\n\u0010\u000b\u001aq\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00130\u00122\b\b\u0002\u0010\r\u001a\u00020\f2\u0006\u0010\u0001\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00002\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u000e2\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\b\u001a\u00020\u00072\b\b\u0002\u0010\u0010\u001a\u00020\u00002\b\b\u0002\u0010\u0011\u001a\u00020\u0000H\u0007¢\u0006\u0004\b\u0014\u0010\u0015\u001a9\u0010\u0017\u001a\u00020\u00162\b\b\u0002\u0010\r\u001a\u00020\f2\u0006\u0010\u0001\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00002\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u000eH\u0007¢\u0006\u0004\b\u0017\u0010\u0018\u001a'\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00130\u00122\u0006\u0010\u0010\u001a\u00020\u00002\b\b\u0002\u0010\b\u001a\u00020\u0007H\u0007¢\u0006\u0004\b\u0019\u0010\u001a\u001a;\u0010 \u001a\u00020\t2\f\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u00130\u00122\b\b\u0002\u0010\u001c\u001a\u00020\u00002\u0012\u0010\u001f\u001a\u000e\u0012\u0004\u0012\u00020\u001e\u0012\u0004\u0012\u00020\t0\u001dH\u0007¢\u0006\u0004\b \u0010!¨\u0006\""}, m122960d2 = {"", "tripItemId", "tripViewId", "Lwz2/a;", "cacheStrategy", "Luz2/f;", "fetchStrategy", "Lvz2/e;", "batching", "", "d", "(Ljava/lang/String;Ljava/lang/String;Lwz2/a;Luz2/f;Lvz2/e;)V", "Lmd0/u40;", "context", "Lmd0/m50;", "recentLocation", "viewModelKey", "refreshKey", "La03/n;", "Lwd/a$b;", PhoneLaunchActivity.TAG, "(Lmd0/u40;Ljava/lang/String;Ljava/lang/String;Lmd0/m50;Lwz2/a;Luz2/f;Lvz2/e;Ljava/lang/String;Ljava/lang/String;Landroidx/compose/runtime/a;II)La03/n;", "Lwd/a;", "g", "(Lmd0/u40;Ljava/lang/String;Ljava/lang/String;Lmd0/m50;Landroidx/compose/runtime/a;II)Lwd/a;", "h", "(Ljava/lang/String;Lvz2/e;Landroidx/compose/runtime/a;II)La03/n;", "viewModel", "imageUrl", "Lkotlin/Function1;", "Lwt2/c;", "navAction", "b", "(La03/n;Ljava/lang/String;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;II)V", "trips_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: du2.q */
/* loaded from: classes2.dex */
public final class C23267q {

    /* compiled from: TripItemContextualCardsView.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.trips.contextualcard.TripItemContextualCardsViewKt$fetchContextualCardsView$1$1", m123675f = "TripItemContextualCardsView.kt", m123676l = {}, m123677m = "invokeSuspend")
    /* renamed from: du2.q$a */
    public static final class a extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f81145d;

        /* renamed from: e */
        public final /* synthetic */ InterfaceC0087n<TripItemContextualCardsQuery.Data> f81146e;

        /* renamed from: f */
        public final /* synthetic */ TripItemContextualCardsQuery f81147f;

        /* renamed from: g */
        public final /* synthetic */ EnumC81214a f81148g;

        /* renamed from: h */
        public final /* synthetic */ EnumC76865f f81149h;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(InterfaceC0087n<TripItemContextualCardsQuery.Data> interfaceC0087n, TripItemContextualCardsQuery tripItemContextualCardsQuery, EnumC81214a enumC81214a, EnumC76865f enumC76865f, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f81146e = interfaceC0087n;
            this.f81147f = tripItemContextualCardsQuery;
            this.f81148g = enumC81214a;
            this.f81149h = enumC76865f;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new a(this.f81146e, this.f81147f, this.f81148g, this.f81149h, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            C23268a.m68194g();
            if (this.f81145d != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m122984b(obj);
            this.f81146e.mo241L2(this.f81147f, this.f81148g, this.f81149h, true);
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((a) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* renamed from: b */
    public static final void m68187b(@NotNull final InterfaceC0087n<TripItemContextualCardsQuery.Data> viewModel, String str, @NotNull final Function1<? super InterfaceC80868c, Unit> navAction, InterfaceC3048a interfaceC3048a, final int i14, final int i15) {
        int i16;
        InterfaceC3048a interfaceC3048a2;
        final String str2;
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        Intrinsics.checkNotNullParameter(navAction, "navAction");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-1913327716);
        if ((i15 & 1) != 0) {
            i16 = i14 | 6;
        } else if ((i14 & 6) == 0) {
            i16 = (interfaceC3048aMo12172C.mo12203Q(viewModel) ? 4 : 2) | i14;
        } else {
            i16 = i14;
        }
        int i17 = i15 & 2;
        if (i17 != 0) {
            i16 |= 48;
        } else if ((i14 & 48) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12268t(str) ? 32 : 16;
        }
        if ((i15 & 4) != 0) {
            i16 |= 384;
        } else if ((i14 & 384) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12203Q(navAction) ? 256 : 128;
        }
        if ((i16 & 147) == 146 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            str2 = str;
            interfaceC3048a2 = interfaceC3048aMo12172C;
        } else {
            if (i17 != 0) {
                str = "";
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1913327716, i16, -1, "com.eg.shareduicomponents.trips.contextualcard.ContextualCardsView (TripItemContextualCardsView.kt:97)");
            }
            String str3 = str;
            C23264n.m68174h(C77246a.m242495c(viewModel.getState(), null, null, null, interfaceC3048aMo12172C, 0, 7), str3, navAction, interfaceC3048aMo12172C, i16 & 1008, 0);
            interfaceC3048a2 = interfaceC3048aMo12172C;
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
            str2 = str3;
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048a2.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: du2.p
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C23267q.m68188c(viewModel, str2, navAction, i14, i15, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: c */
    public static final Unit m68188c(InterfaceC0087n interfaceC0087n, String str, Function1 function1, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m68187b(interfaceC0087n, str, function1, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: d */
    public static final void m68189d(@NotNull String tripItemId, String str, @NotNull EnumC81214a cacheStrategy, @NotNull EnumC76865f fetchStrategy, @NotNull AbstractC78634e batching) {
        Intrinsics.checkNotNullParameter(tripItemId, "tripItemId");
        Intrinsics.checkNotNullParameter(cacheStrategy, "cacheStrategy");
        Intrinsics.checkNotNullParameter(fetchStrategy, "fetchStrategy");
        Intrinsics.checkNotNullParameter(batching, "batching");
        C66892f0.m209688m(batching, false, false, 6, null).mo241L2(new TripItemContextualCardsQuery(C66892f0.m209689n().contextInput(), tripItemId, AbstractC46506w0.INSTANCE.m146519c(str), null, 8, null), cacheStrategy, fetchStrategy, true);
    }

    /* renamed from: e */
    public static /* synthetic */ void m68190e(String str, String str2, EnumC81214a enumC81214a, EnumC76865f enumC76865f, AbstractC78634e abstractC78634e, int i14, Object obj) {
        if ((i14 & 2) != 0) {
            str2 = null;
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
        m68189d(str, str2, enumC81214a, enumC76865f, abstractC78634e);
    }

    @NotNull
    /* renamed from: f */
    public static final InterfaceC0087n<TripItemContextualCardsQuery.Data> m68191f(ContextInput contextInput, @NotNull String tripItemId, String str, CoordinatesInput coordinatesInput, EnumC81214a enumC81214a, EnumC76865f enumC76865f, AbstractC78634e abstractC78634e, String str2, String str3, InterfaceC3048a interfaceC3048a, int i14, int i15) {
        InterfaceC0087n<TripItemContextualCardsQuery.Data> interfaceC0087n;
        Intrinsics.checkNotNullParameter(tripItemId, "tripItemId");
        interfaceC3048a.mo12271u(-969925278);
        if ((i15 & 1) != 0) {
            contextInput = C66892f0.m209675E(interfaceC3048a, 0);
        }
        String str4 = (i15 & 4) != 0 ? null : str;
        CoordinatesInput coordinatesInput2 = (i15 & 8) == 0 ? coordinatesInput : null;
        EnumC81214a enumC81214a2 = (i15 & 16) != 0 ? EnumC81214a.f335354d : enumC81214a;
        EnumC76865f enumC76865f2 = (i15 & 32) != 0 ? EnumC76865f.f311913e : enumC76865f;
        AbstractC78634e abstractC78634e2 = (i15 & 64) != 0 ? AbstractC78634e.b.f322201b : abstractC78634e;
        String string = (i15 & 128) != 0 ? UUID.randomUUID().toString() : str2;
        String string2 = (i15 & 256) != 0 ? UUID.randomUUID().toString() : str3;
        if (C3049b.m12463J()) {
            C3049b.m12472S(-969925278, i14, -1, "com.eg.shareduicomponents.trips.contextualcard.fetchContextualCardsView (TripItemContextualCardsView.kt:48)");
        }
        TripItemContextualCardsQuery tripItemContextualCardsQueryM68192g = m68192g(contextInput, tripItemId, str4, coordinatesInput2, interfaceC3048a, i14 & 8190, 0);
        InterfaceC0087n<TripItemContextualCardsQuery.Data> interfaceC0087nM68193h = m68193h(string, abstractC78634e2, interfaceC3048a, ((i14 >> 21) & 14) | (AbstractC78634e.f322198a << 3) | ((i14 >> 15) & 112), 0);
        interfaceC3048a.mo12271u(2110766262);
        boolean zMo12203Q = interfaceC3048a.mo12203Q(interfaceC0087nM68193h) | interfaceC3048a.mo12203Q(tripItemContextualCardsQueryM68192g) | ((((57344 & i14) ^ 24576) > 16384 && interfaceC3048a.mo12268t(enumC81214a2)) || (i14 & 24576) == 16384) | ((((458752 & i14) ^ 196608) > 131072 && interfaceC3048a.mo12268t(enumC76865f2)) || (i14 & 196608) == 131072);
        Object objMo12199O = interfaceC3048a.mo12199O();
        if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
            objMo12199O = new a(interfaceC0087nM68193h, tripItemContextualCardsQueryM68192g, enumC81214a2, enumC76865f2, null);
            interfaceC0087n = interfaceC0087nM68193h;
            interfaceC3048a.mo12187I(objMo12199O);
        } else {
            interfaceC0087n = interfaceC0087nM68193h;
        }
        interfaceC3048a.mo12262r();
        C90423g0.m167427g(string2, (Function2) objMo12199O, interfaceC3048a, (i14 >> 24) & 14);
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
        return interfaceC0087n;
    }

    @NotNull
    /* renamed from: g */
    public static final TripItemContextualCardsQuery m68192g(ContextInput contextInput, @NotNull String tripItemId, String str, CoordinatesInput coordinatesInput, InterfaceC3048a interfaceC3048a, int i14, int i15) {
        Intrinsics.checkNotNullParameter(tripItemId, "tripItemId");
        interfaceC3048a.mo12271u(1506004106);
        if ((i15 & 1) != 0) {
            contextInput = C66892f0.m209675E(interfaceC3048a, 0);
        }
        if ((i15 & 4) != 0) {
            str = null;
        }
        if ((i15 & 8) != 0) {
            coordinatesInput = null;
        }
        if (C3049b.m12463J()) {
            C3049b.m12472S(1506004106, i14, -1, "com.eg.shareduicomponents.trips.contextualcard.getContextualCardsQuery (TripItemContextualCardsView.kt:73)");
        }
        interfaceC3048a.mo12271u(-1501875647);
        boolean zMo12268t = interfaceC3048a.mo12268t(contextInput) | ((((i14 & 896) ^ 384) > 256 && interfaceC3048a.mo12268t(str)) || (i14 & 384) == 256);
        Object objMo12199O = interfaceC3048a.mo12199O();
        if (zMo12268t || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
            AbstractC46506w0.Companion companion = AbstractC46506w0.INSTANCE;
            objMo12199O = new TripItemContextualCardsQuery(contextInput, tripItemId, companion.m146519c(str), companion.m146519c(coordinatesInput));
            interfaceC3048a.mo12187I(objMo12199O);
        }
        TripItemContextualCardsQuery tripItemContextualCardsQuery = (TripItemContextualCardsQuery) objMo12199O;
        interfaceC3048a.mo12262r();
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
        return tripItemContextualCardsQuery;
    }

    @NotNull
    /* renamed from: h */
    public static final InterfaceC0087n<TripItemContextualCardsQuery.Data> m68193h(@NotNull String viewModelKey, AbstractC78634e abstractC78634e, InterfaceC3048a interfaceC3048a, int i14, int i15) {
        Intrinsics.checkNotNullParameter(viewModelKey, "viewModelKey");
        interfaceC3048a.mo12271u(1488225448);
        if ((i15 & 2) != 0) {
            abstractC78634e = AbstractC78634e.b.f322201b;
        }
        AbstractC78634e abstractC78634e2 = abstractC78634e;
        if (C3049b.m12463J()) {
            C3049b.m12472S(1488225448, i14, -1, "com.eg.shareduicomponents.trips.contextualcard.getContextualCardsSharedUIModel (TripItemContextualCardsView.kt:88)");
        }
        InterfaceC0087n<TripItemContextualCardsQuery.Data> interfaceC0087nM209701z = C66892f0.m209701z(abstractC78634e2, false, false, viewModelKey, interfaceC3048a, AbstractC78634e.f322198a | ((i14 >> 3) & 14) | ((i14 << 9) & 7168), 6);
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
        return interfaceC0087nM209701z;
    }
}
