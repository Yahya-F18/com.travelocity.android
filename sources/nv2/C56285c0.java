package nv2;

import a03.InterfaceC0087n;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import du3.C23268a;
import java.util.UUID;
import kotlin.C90423g0;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import ma.AbstractC46506w0;
import md0.ContextInput;
import md0.TripsUIRideShareDeviceInfoInput;
import md0.TripsUIRideShareLocationInput;
import org.jetbrains.annotations.NotNull;
import p662v4.C77246a;
import rz2.C66892f0;
import t80.SharedUIAndroid_TripItemRideShareOffersQuery;
import uz2.AbstractC76863d;
import uz2.EnumC76865f;
import vz2.AbstractC78634e;
import wz2.EnumC81214a;
import xv3.InterfaceC84103o0;

/* compiled from: RideShareOfferCardsComponentView.kt */
@Metadata(m122959d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\u001a¡\u0001\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00170\u00162\b\b\u0002\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u00022\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00072\b\b\u0002\u0010\n\u001a\u00020\u00022\b\b\u0002\u0010\f\u001a\u00020\u000b2\b\b\u0002\u0010\u000e\u001a\u00020\r2\b\b\u0002\u0010\u000f\u001a\u00020\u00022\b\b\u0002\u0010\u0011\u001a\u00020\u00102\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00130\u00122\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00130\u0012H\u0007¢\u0006\u0004\b\u0018\u0010\u0019\u001a'\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00170\u00162\u0006\u0010\u000f\u001a\u00020\u00022\b\b\u0002\u0010\u0011\u001a\u00020\u0010H\u0007¢\u0006\u0004\b\u001a\u0010\u001b¨\u0006\u001c"}, m122960d2 = {"Lmd0/u40;", "context", "", "tripId", "tripItemId", "Lmd0/zj4;", "deviceInfo", "Lmd0/ak4;", "pickupLocation", "dropOffLocation", "refreshKey", "Lwz2/a;", "cacheStrategy", "Luz2/f;", "fetchStrategy", "viewModelKey", "Lvz2/e;", "batching", "Lkotlin/Function0;", "", "onComplete", "onError", "La03/n;", "Lt80/b$b;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lmd0/u40;Ljava/lang/String;Ljava/lang/String;Lmd0/zj4;Lmd0/ak4;Lmd0/ak4;Ljava/lang/String;Lwz2/a;Luz2/f;Ljava/lang/String;Lvz2/e;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/a;III)La03/n;", "b", "(Ljava/lang/String;Lvz2/e;Landroidx/compose/runtime/a;II)La03/n;", "trips_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: nv2.c0 */
/* loaded from: classes2.dex */
public final class C56285c0 {

    /* compiled from: RideShareOfferCardsComponentView.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.trips.rideshare.RideShareOfferCardsComponentViewKt$fetchRideShareOffersComponent$1$1", m123675f = "RideShareOfferCardsComponentView.kt", m123676l = {}, m123677m = "invokeSuspend")
    /* renamed from: nv2.c0$a */
    public static final class a extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f223205d;

        /* renamed from: e */
        public final /* synthetic */ InterfaceC0087n<SharedUIAndroid_TripItemRideShareOffersQuery.Data> f223206e;

        /* renamed from: f */
        public final /* synthetic */ SharedUIAndroid_TripItemRideShareOffersQuery f223207f;

        /* renamed from: g */
        public final /* synthetic */ EnumC81214a f223208g;

        /* renamed from: h */
        public final /* synthetic */ EnumC76865f f223209h;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(InterfaceC0087n<SharedUIAndroid_TripItemRideShareOffersQuery.Data> interfaceC0087n, SharedUIAndroid_TripItemRideShareOffersQuery sharedUIAndroid_TripItemRideShareOffersQuery, EnumC81214a enumC81214a, EnumC76865f enumC76865f, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f223206e = interfaceC0087n;
            this.f223207f = sharedUIAndroid_TripItemRideShareOffersQuery;
            this.f223208g = enumC81214a;
            this.f223209h = enumC76865f;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new a(this.f223206e, this.f223207f, this.f223208g, this.f223209h, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            C23268a.m68194g();
            if (this.f223205d != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m122984b(obj);
            this.f223206e.mo241L2(this.f223207f, this.f223208g, this.f223209h, true);
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((a) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    @NotNull
    /* renamed from: a */
    public static final InterfaceC0087n<SharedUIAndroid_TripItemRideShareOffersQuery.Data> m175407a(ContextInput contextInput, @NotNull String tripId, @NotNull String tripItemId, TripsUIRideShareDeviceInfoInput tripsUIRideShareDeviceInfoInput, TripsUIRideShareLocationInput tripsUIRideShareLocationInput, TripsUIRideShareLocationInput tripsUIRideShareLocationInput2, String str, EnumC81214a enumC81214a, EnumC76865f enumC76865f, String str2, AbstractC78634e abstractC78634e, @NotNull Function0<Unit> onComplete, @NotNull Function0<Unit> onError, InterfaceC3048a interfaceC3048a, int i14, int i15, int i16) {
        InterfaceC0087n<SharedUIAndroid_TripItemRideShareOffersQuery.Data> interfaceC0087n;
        Intrinsics.checkNotNullParameter(tripId, "tripId");
        Intrinsics.checkNotNullParameter(tripItemId, "tripItemId");
        Intrinsics.checkNotNullParameter(onComplete, "onComplete");
        Intrinsics.checkNotNullParameter(onError, "onError");
        interfaceC3048a.mo12271u(-1655097209);
        ContextInput contextInputM209675E = (i16 & 1) != 0 ? C66892f0.m209675E(interfaceC3048a, 0) : contextInput;
        TripsUIRideShareDeviceInfoInput tripsUIRideShareDeviceInfoInput2 = (i16 & 8) != 0 ? null : tripsUIRideShareDeviceInfoInput;
        TripsUIRideShareLocationInput tripsUIRideShareLocationInput3 = (i16 & 16) != 0 ? null : tripsUIRideShareLocationInput;
        TripsUIRideShareLocationInput tripsUIRideShareLocationInput4 = (i16 & 32) == 0 ? tripsUIRideShareLocationInput2 : null;
        String string = (i16 & 64) != 0 ? UUID.randomUUID().toString() : str;
        EnumC81214a enumC81214a2 = (i16 & 128) != 0 ? EnumC81214a.f335356f : enumC81214a;
        EnumC76865f enumC76865f2 = (i16 & 256) != 0 ? EnumC76865f.f311916h : enumC76865f;
        String string2 = (i16 & 512) != 0 ? UUID.randomUUID().toString() : str2;
        AbstractC78634e abstractC78634e2 = (i16 & 1024) != 0 ? AbstractC78634e.b.f322201b : abstractC78634e;
        if (C3049b.m12463J()) {
            C3049b.m12472S(-1655097209, i14, i15, "com.eg.shareduicomponents.trips.rideshare.fetchRideShareOffersComponent (RideShareOfferCardsComponentView.kt:36)");
        }
        SharedUIAndroid_TripItemRideShareOffersQuery sharedUIAndroid_TripItemRideShareOffersQuery = new SharedUIAndroid_TripItemRideShareOffersQuery(contextInputM209675E, tripId, tripItemId, AbstractC46506w0.INSTANCE.m146519c(tripsUIRideShareDeviceInfoInput2), new AbstractC46506w0.Present(tripsUIRideShareLocationInput3), new AbstractC46506w0.Present(tripsUIRideShareLocationInput4));
        InterfaceC0087n<SharedUIAndroid_TripItemRideShareOffersQuery.Data> interfaceC0087nM175408b = m175408b(string2, abstractC78634e2, interfaceC3048a, ((i15 << 3) & 112) | ((i14 >> 27) & 14) | (AbstractC78634e.f322198a << 3), 0);
        AbstractC76863d abstractC76863d = (AbstractC76863d) C77246a.m242495c(interfaceC0087nM175408b.getState(), null, null, null, interfaceC3048a, 0, 7).getValue();
        if (abstractC76863d instanceof AbstractC76863d.Error) {
            onError.invoke();
        } else if (abstractC76863d instanceof AbstractC76863d.Success) {
            onComplete.invoke();
        }
        interfaceC3048a.mo12271u(-1470229666);
        boolean zMo12203Q = interfaceC3048a.mo12203Q(interfaceC0087nM175408b) | interfaceC3048a.mo12203Q(sharedUIAndroid_TripItemRideShareOffersQuery) | ((((29360128 & i14) ^ 12582912) > 8388608 && interfaceC3048a.mo12268t(enumC81214a2)) || (i14 & 12582912) == 8388608) | ((((234881024 & i14) ^ 100663296) > 67108864 && interfaceC3048a.mo12268t(enumC76865f2)) || (i14 & 100663296) == 67108864);
        Object objMo12199O = interfaceC3048a.mo12199O();
        if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
            objMo12199O = new a(interfaceC0087nM175408b, sharedUIAndroid_TripItemRideShareOffersQuery, enumC81214a2, enumC76865f2, null);
            interfaceC0087n = interfaceC0087nM175408b;
            interfaceC3048a.mo12187I(objMo12199O);
        } else {
            interfaceC0087n = interfaceC0087nM175408b;
        }
        interfaceC3048a.mo12262r();
        C90423g0.m167427g(string, (Function2) objMo12199O, interfaceC3048a, (i14 >> 18) & 14);
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
        return interfaceC0087n;
    }

    @NotNull
    /* renamed from: b */
    public static final InterfaceC0087n<SharedUIAndroid_TripItemRideShareOffersQuery.Data> m175408b(@NotNull String viewModelKey, AbstractC78634e abstractC78634e, InterfaceC3048a interfaceC3048a, int i14, int i15) {
        Intrinsics.checkNotNullParameter(viewModelKey, "viewModelKey");
        interfaceC3048a.mo12271u(1676604003);
        if ((i15 & 2) != 0) {
            abstractC78634e = AbstractC78634e.b.f322201b;
        }
        AbstractC78634e abstractC78634e2 = abstractC78634e;
        if (C3049b.m12463J()) {
            C3049b.m12472S(1676604003, i14, -1, "com.eg.shareduicomponents.trips.rideshare.getRideShareOfferCardsSharedUIModel (RideShareOfferCardsComponentView.kt:86)");
        }
        InterfaceC0087n<SharedUIAndroid_TripItemRideShareOffersQuery.Data> interfaceC0087nM209701z = C66892f0.m209701z(abstractC78634e2, false, false, viewModelKey, interfaceC3048a, AbstractC78634e.f322198a | ((i14 >> 3) & 14) | ((i14 << 9) & 7168), 6);
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
        return interfaceC0087nM209701z;
    }
}
