package eu2;

import a03.InterfaceC0087n;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import du3.C23268a;
import i60.TripsEducationCardQuery;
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
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import md0.ContextInput;
import org.jetbrains.annotations.NotNull;
import p662v4.C77246a;
import rz2.C66892f0;
import uz2.AbstractC76863d;
import uz2.EnumC76865f;
import vz2.AbstractC78634e;
import wt2.InterfaceC80868c;
import wz2.EnumC81214a;
import xv3.InterfaceC84103o0;

/* compiled from: TripsEducationCardView.kt */
@Metadata(m122959d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u001am\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00100\u000f2\b\b\u0002\u0010\u0001\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\t\u001a\u00020\b2\b\b\u0002\u0010\n\u001a\u00020\b2\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\f0\u000b2\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\f0\u000bH\u0007¢\u0006\u0004\b\u0011\u0010\u0012\u001a+\u0010\u0013\u001a\u00020\f2\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\u0013\u0010\u0014\u001a\u0019\u0010\u0016\u001a\u00020\u00152\b\b\u0002\u0010\u0001\u001a\u00020\u0000H\u0007¢\u0006\u0004\b\u0016\u0010\u0017\u001a'\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00100\u000f2\u0006\u0010\t\u001a\u00020\b2\b\b\u0002\u0010\u0007\u001a\u00020\u0006H\u0007¢\u0006\u0004\b\u0018\u0010\u0019\u001a3\u0010\u001e\u001a\u00020\f2\f\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00100\u000f2\u0014\b\u0002\u0010\u001d\u001a\u000e\u0012\u0004\u0012\u00020\u001c\u0012\u0004\u0012\u00020\f0\u001bH\u0007¢\u0006\u0004\b\u001e\u0010\u001f¨\u0006 "}, m122960d2 = {"Lmd0/u40;", "context", "Lwz2/a;", "cacheStrategy", "Luz2/f;", "fetchStrategy", "Lvz2/e;", "batching", "", "viewModelKey", "refreshKey", "Lkotlin/Function0;", "", "onComplete", "onError", "La03/n;", "Li60/a$d;", "g", "(Lmd0/u40;Lwz2/a;Luz2/f;Lvz2/e;Ljava/lang/String;Ljava/lang/String;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/a;II)La03/n;", PhoneLaunchActivity.TAG, "(Lwz2/a;Luz2/f;Lvz2/e;)V", "Li60/a;", "h", "(Lmd0/u40;Landroidx/compose/runtime/a;II)Li60/a;", "i", "(Ljava/lang/String;Lvz2/e;Landroidx/compose/runtime/a;II)La03/n;", "viewModel", "Lkotlin/Function1;", "Lwt2/c;", "navHandler", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(La03/n;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;II)V", "trips_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: eu2.j0 */
/* loaded from: classes2.dex */
public final class C25724j0 {

    /* compiled from: TripsEducationCardView.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.trips.educationCard.TripsEducationCardViewKt$fetchTripEducationCardView$1$1", m123675f = "TripsEducationCardView.kt", m123676l = {}, m123677m = "invokeSuspend")
    /* renamed from: eu2.j0$a */
    public static final class a extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f93006d;

        /* renamed from: e */
        public final /* synthetic */ InterfaceC0087n<TripsEducationCardQuery.Data> f93007e;

        /* renamed from: f */
        public final /* synthetic */ TripsEducationCardQuery f93008f;

        /* renamed from: g */
        public final /* synthetic */ EnumC81214a f93009g;

        /* renamed from: h */
        public final /* synthetic */ EnumC76865f f93010h;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(InterfaceC0087n<TripsEducationCardQuery.Data> interfaceC0087n, TripsEducationCardQuery tripsEducationCardQuery, EnumC81214a enumC81214a, EnumC76865f enumC76865f, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f93007e = interfaceC0087n;
            this.f93008f = tripsEducationCardQuery;
            this.f93009g = enumC81214a;
            this.f93010h = enumC76865f;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new a(this.f93007e, this.f93008f, this.f93009g, this.f93010h, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            C23268a.m68194g();
            if (this.f93006d != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m122984b(obj);
            this.f93007e.mo241L2(this.f93008f, this.f93009g, this.f93010h, true);
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((a) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* renamed from: c */
    public static final void m76408c(@NotNull final InterfaceC0087n<TripsEducationCardQuery.Data> viewModel, final Function1<? super InterfaceC80868c, Unit> function1, InterfaceC3048a interfaceC3048a, final int i14, final int i15) {
        int i16;
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(1675580747);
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
            i16 |= interfaceC3048aMo12172C.mo12203Q(function1) ? 32 : 16;
        }
        if ((i16 & 19) == 18 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (i17 != 0) {
                interfaceC3048aMo12172C.mo12271u(74278244);
                Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
                if (objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O = new Function1() { // from class: eu2.h0
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return C25724j0.m76409d((InterfaceC80868c) obj);
                        }
                    };
                    interfaceC3048aMo12172C.mo12187I(objMo12199O);
                }
                function1 = (Function1) objMo12199O;
                interfaceC3048aMo12172C.mo12262r();
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(1675580747, i16, -1, "com.eg.shareduicomponents.trips.educationCard.TripEducationCardView (TripsEducationCardView.kt:85)");
            }
            C25710c0.m76344C(C77246a.m242495c(viewModel.getState(), null, null, null, interfaceC3048aMo12172C, 0, 7), function1, interfaceC3048aMo12172C, i16 & 112);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: eu2.i0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C25724j0.m76410e(viewModel, function1, i14, i15, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: d */
    public static final Unit m76409d(InterfaceC80868c it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.f159932a;
    }

    /* renamed from: e */
    public static final Unit m76410e(InterfaceC0087n interfaceC0087n, Function1 function1, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m76408c(interfaceC0087n, function1, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: f */
    public static final void m76411f(@NotNull EnumC81214a cacheStrategy, @NotNull EnumC76865f fetchStrategy, @NotNull AbstractC78634e batching) {
        Intrinsics.checkNotNullParameter(cacheStrategy, "cacheStrategy");
        Intrinsics.checkNotNullParameter(fetchStrategy, "fetchStrategy");
        Intrinsics.checkNotNullParameter(batching, "batching");
        C66892f0.m209688m(batching, false, false, 6, null).mo241L2(new TripsEducationCardQuery(C66892f0.m209689n().contextInput()), cacheStrategy, fetchStrategy, true);
    }

    @NotNull
    /* renamed from: g */
    public static final InterfaceC0087n<TripsEducationCardQuery.Data> m76412g(ContextInput contextInput, EnumC81214a enumC81214a, EnumC76865f enumC76865f, AbstractC78634e abstractC78634e, String str, String str2, @NotNull Function0<Unit> onComplete, @NotNull Function0<Unit> onError, InterfaceC3048a interfaceC3048a, int i14, int i15) {
        Intrinsics.checkNotNullParameter(onComplete, "onComplete");
        Intrinsics.checkNotNullParameter(onError, "onError");
        interfaceC3048a.mo12271u(-1793132143);
        ContextInput contextInputM209675E = (i15 & 1) != 0 ? C66892f0.m209675E(interfaceC3048a, 0) : contextInput;
        EnumC81214a enumC81214a2 = (i15 & 2) != 0 ? EnumC81214a.f335354d : enumC81214a;
        EnumC76865f enumC76865f2 = (i15 & 4) != 0 ? EnumC76865f.f311913e : enumC76865f;
        AbstractC78634e abstractC78634e2 = (i15 & 8) != 0 ? AbstractC78634e.b.f322201b : abstractC78634e;
        String string = (i15 & 16) != 0 ? UUID.randomUUID().toString() : str;
        String string2 = (i15 & 32) != 0 ? UUID.randomUUID().toString() : str2;
        if (C3049b.m12463J()) {
            C3049b.m12472S(-1793132143, i14, -1, "com.eg.shareduicomponents.trips.educationCard.fetchTripEducationCardView (TripsEducationCardView.kt:30)");
        }
        TripsEducationCardQuery tripsEducationCardQueryM76413h = m76413h(contextInputM209675E, interfaceC3048a, i14 & 14, 0);
        InterfaceC0087n<TripsEducationCardQuery.Data> interfaceC0087nM76414i = m76414i(string, abstractC78634e2, interfaceC3048a, ((i14 >> 12) & 14) | (AbstractC78634e.f322198a << 3) | ((i14 >> 6) & 112), 0);
        AbstractC76863d abstractC76863d = (AbstractC76863d) C77246a.m242495c(interfaceC0087nM76414i.getState(), null, null, null, interfaceC3048a, 0, 7).getValue();
        if (abstractC76863d instanceof AbstractC76863d.Error) {
            onError.invoke();
        } else if (abstractC76863d instanceof AbstractC76863d.Success) {
            onComplete.invoke();
        }
        interfaceC3048a.mo12271u(-641960896);
        boolean zMo12203Q = interfaceC3048a.mo12203Q(interfaceC0087nM76414i) | interfaceC3048a.mo12203Q(tripsEducationCardQueryM76413h) | ((((i14 & 112) ^ 48) > 32 && interfaceC3048a.mo12268t(enumC81214a2)) || (i14 & 48) == 32) | ((((i14 & 896) ^ 384) > 256 && interfaceC3048a.mo12268t(enumC76865f2)) || (i14 & 384) == 256);
        Object objMo12199O = interfaceC3048a.mo12199O();
        if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
            objMo12199O = new a(interfaceC0087nM76414i, tripsEducationCardQueryM76413h, enumC81214a2, enumC76865f2, null);
            interfaceC3048a.mo12187I(objMo12199O);
        }
        interfaceC3048a.mo12262r();
        C90423g0.m167427g(string2, (Function2) objMo12199O, interfaceC3048a, (i14 >> 15) & 14);
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
        return interfaceC0087nM76414i;
    }

    @NotNull
    /* renamed from: h */
    public static final TripsEducationCardQuery m76413h(ContextInput contextInput, InterfaceC3048a interfaceC3048a, int i14, int i15) {
        interfaceC3048a.mo12271u(-966019389);
        if ((i15 & 1) != 0) {
            contextInput = C66892f0.m209675E(interfaceC3048a, 0);
        }
        if (C3049b.m12463J()) {
            C3049b.m12472S(-966019389, i14, -1, "com.eg.shareduicomponents.trips.educationCard.getTripEducationCardQuery (TripsEducationCardView.kt:67)");
        }
        interfaceC3048a.mo12271u(-311592393);
        boolean zMo12268t = interfaceC3048a.mo12268t(contextInput);
        Object objMo12199O = interfaceC3048a.mo12199O();
        if (zMo12268t || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
            objMo12199O = new TripsEducationCardQuery(contextInput);
            interfaceC3048a.mo12187I(objMo12199O);
        }
        TripsEducationCardQuery tripsEducationCardQuery = (TripsEducationCardQuery) objMo12199O;
        interfaceC3048a.mo12262r();
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
        return tripsEducationCardQuery;
    }

    @NotNull
    /* renamed from: i */
    public static final InterfaceC0087n<TripsEducationCardQuery.Data> m76414i(@NotNull String viewModelKey, AbstractC78634e abstractC78634e, InterfaceC3048a interfaceC3048a, int i14, int i15) {
        Intrinsics.checkNotNullParameter(viewModelKey, "viewModelKey");
        interfaceC3048a.mo12271u(774533148);
        if ((i15 & 2) != 0) {
            abstractC78634e = AbstractC78634e.b.f322201b;
        }
        AbstractC78634e abstractC78634e2 = abstractC78634e;
        if (C3049b.m12463J()) {
            C3049b.m12472S(774533148, i14, -1, "com.eg.shareduicomponents.trips.educationCard.getTripEducationCardSharedUIModel (TripsEducationCardView.kt:77)");
        }
        InterfaceC0087n<TripsEducationCardQuery.Data> interfaceC0087nM209701z = C66892f0.m209701z(abstractC78634e2, false, false, viewModelKey, interfaceC3048a, AbstractC78634e.f322198a | ((i14 >> 3) & 14) | ((i14 << 9) & 7168), 6);
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
        return interfaceC0087nM209701z;
    }
}
