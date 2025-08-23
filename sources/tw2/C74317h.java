package tw2;

import a03.InterfaceC0087n;
import a60.TripsUITab;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import du3.C23268a;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.UUID;
import kd3.EGDSTab;
import ke.ClientSideAnalytics;
import ke.ClientSideImpressionEventAnalytics;
import kotlin.C90423g0;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.C41064g;
import kotlin.collections.C41081x;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import ma.AbstractC46506w0;
import md0.ContextInput;
import okhttp3.internal.p482ws.WebSocketProtocol;
import org.jetbrains.annotations.NotNull;
import p662v4.C77246a;
import rz2.C66892f0;
import uc0.SharedUIAndroid_TripListTabsQuery;
import uz2.AbstractC76863d;
import uz2.EnumC76865f;
import vz2.AbstractC78634e;
import wc0.TripsUIListTabs;
import wz2.EnumC81214a;
import xv3.InterfaceC84103o0;

/* compiled from: TripListTabsUtils.kt */
@Metadata(m122959d1 = {"\u0000v\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\"\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a#\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0001\u001a\u00020\u00002\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0007¢\u0006\u0004\b\u0005\u0010\u0006\u001a'\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\n2\u0006\u0010\u0007\u001a\u00020\u00022\b\b\u0002\u0010\t\u001a\u00020\bH\u0007¢\u0006\u0004\b\f\u0010\r\u001a\u0083\u0001\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u000b0\n2\b\b\u0002\u0010\u0001\u001a\u00020\u00002\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\b\b\u0002\u0010\u000f\u001a\u00020\u000e2\b\b\u0002\u0010\u0011\u001a\u00020\u00102\b\b\u0002\u0010\t\u001a\u00020\b2\b\b\u0002\u0010\u0007\u001a\u00020\u00022\b\b\u0002\u0010\u0012\u001a\u00020\u00022\u0018\u0010\u0016\u001a\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00020\u0014\u0012\u0004\u0012\u00020\u00150\u00132\f\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00150\u0017H\u0007¢\u0006\u0004\b\u0019\u0010\u001a\u001a5\u0010\u001b\u001a\u00020\u00152\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\b\b\u0002\u0010\u000f\u001a\u00020\u000e2\b\b\u0002\u0010\u0011\u001a\u00020\u00102\b\b\u0002\u0010\t\u001a\u00020\b¢\u0006\u0004\b\u001b\u0010\u001c\u001a\u0019\u0010 \u001a\b\u0012\u0004\u0012\u00020\u001f0\u001e*\u00020\u001dH\u0000¢\u0006\u0004\b \u0010!\u001a\u001f\u0010#\u001a\b\u0012\u0004\u0012\u00020\u00020\u0014*\b\u0012\u0004\u0012\u00020\u000b0\"H\u0002¢\u0006\u0004\b#\u0010$\"\u0018\u0010)\u001a\u00020&*\u00020%8@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b'\u0010(\"\u001a\u0010-\u001a\u0004\u0018\u00010**\u00020%8@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b+\u0010,¨\u0006."}, m122960d2 = {"Lmd0/u40;", "context", "", "selectedTabId", "Luc0/a;", "e", "(Lmd0/u40;Ljava/lang/String;Landroidx/compose/runtime/a;II)Luc0/a;", "viewModelKey", "Lvz2/e;", "batching", "La03/n;", "Luc0/a$b;", PhoneLaunchActivity.TAG, "(Ljava/lang/String;Lvz2/e;Landroidx/compose/runtime/a;II)La03/n;", "Lwz2/a;", "cacheStrategy", "Luz2/f;", "fetchStrategy", "refreshKey", "Lkotlin/Function1;", "", "", "onComplete", "Lkotlin/Function0;", "onError", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lmd0/u40;Ljava/lang/String;Lwz2/a;Luz2/f;Lvz2/e;Ljava/lang/String;Ljava/lang/String;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/a;II)La03/n;", "b", "(Ljava/lang/String;Lwz2/a;Luz2/f;Lvz2/e;)V", "Lwc0/a;", "", "Lkd3/a;", "g", "(Lwc0/a;)Ljava/util/List;", "Luz2/d$c;", "h", "(Luz2/d$c;)Ljava/util/Set;", "Lwc0/a$a;", "Lke/l;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Lwc0/a$a;)Lke/l;", "analytics", "Lke/n;", "d", "(Lwc0/a$a;)Lke/n;", "impressionAnalytics", "trips_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: tw2.h */
/* loaded from: classes2.dex */
public final class C74317h {

    /* compiled from: TripListTabsUtils.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.trips.tripListTabs.TripListTabsUtilsKt$fetchTripListTabsData$1$1", m123675f = "TripListTabsUtils.kt", m123676l = {}, m123677m = "invokeSuspend")
    /* renamed from: tw2.h$a */
    public static final class a extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f300251d;

        /* renamed from: e */
        public final /* synthetic */ InterfaceC0087n<SharedUIAndroid_TripListTabsQuery.Data> f300252e;

        /* renamed from: f */
        public final /* synthetic */ SharedUIAndroid_TripListTabsQuery f300253f;

        /* renamed from: g */
        public final /* synthetic */ EnumC81214a f300254g;

        /* renamed from: h */
        public final /* synthetic */ EnumC76865f f300255h;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(InterfaceC0087n<SharedUIAndroid_TripListTabsQuery.Data> interfaceC0087n, SharedUIAndroid_TripListTabsQuery sharedUIAndroid_TripListTabsQuery, EnumC81214a enumC81214a, EnumC76865f enumC76865f, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f300252e = interfaceC0087n;
            this.f300253f = sharedUIAndroid_TripListTabsQuery;
            this.f300254g = enumC81214a;
            this.f300255h = enumC76865f;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new a(this.f300252e, this.f300253f, this.f300254g, this.f300255h, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            C23268a.m68194g();
            if (this.f300251d != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m122984b(obj);
            this.f300252e.mo241L2(this.f300253f, this.f300254g, this.f300255h, true);
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((a) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    @NotNull
    /* renamed from: a */
    public static final InterfaceC0087n<SharedUIAndroid_TripListTabsQuery.Data> m234101a(ContextInput contextInput, String str, EnumC81214a enumC81214a, EnumC76865f enumC76865f, AbstractC78634e abstractC78634e, String str2, String str3, @NotNull Function1<? super Set<String>, Unit> onComplete, @NotNull Function0<Unit> onError, InterfaceC3048a interfaceC3048a, int i14, int i15) {
        InterfaceC0087n<SharedUIAndroid_TripListTabsQuery.Data> interfaceC0087n;
        Intrinsics.checkNotNullParameter(onComplete, "onComplete");
        Intrinsics.checkNotNullParameter(onError, "onError");
        interfaceC3048a.mo12271u(-1420281466);
        ContextInput contextInputM209675E = (i15 & 1) != 0 ? C66892f0.m209675E(interfaceC3048a, 0) : contextInput;
        EnumC81214a enumC81214a2 = (i15 & 4) != 0 ? EnumC81214a.f335354d : enumC81214a;
        EnumC76865f enumC76865f2 = (i15 & 8) != 0 ? EnumC76865f.f311913e : enumC76865f;
        AbstractC78634e abstractC78634e2 = (i15 & 16) != 0 ? AbstractC78634e.b.f322201b : abstractC78634e;
        String string = (i15 & 32) != 0 ? UUID.randomUUID().toString() : str2;
        String str4 = (i15 & 64) != 0 ? "" : str3;
        if (C3049b.m12463J()) {
            C3049b.m12472S(-1420281466, i14, -1, "com.eg.shareduicomponents.trips.tripListTabs.fetchTripListTabsData (TripListTabsUtils.kt:53)");
        }
        SharedUIAndroid_TripListTabsQuery sharedUIAndroid_TripListTabsQueryM234105e = m234105e(contextInputM209675E, str, interfaceC3048a, i14 & WebSocketProtocol.PAYLOAD_SHORT, 0);
        InterfaceC0087n<SharedUIAndroid_TripListTabsQuery.Data> interfaceC0087nM234106f = m234106f(string, abstractC78634e2, interfaceC3048a, ((i14 >> 15) & 14) | (AbstractC78634e.f322198a << 3) | ((i14 >> 9) & 112), 0);
        AbstractC76863d abstractC76863d = (AbstractC76863d) C77246a.m242495c(interfaceC0087nM234106f.getState(), null, null, null, interfaceC3048a, 0, 7).getValue();
        if (abstractC76863d instanceof AbstractC76863d.Error) {
            onError.invoke();
        } else if (abstractC76863d instanceof AbstractC76863d.Success) {
            onComplete.invoke(m234108h((AbstractC76863d.Success) abstractC76863d));
        }
        interfaceC3048a.mo12271u(-1631186044);
        boolean zMo12203Q = interfaceC3048a.mo12203Q(interfaceC0087nM234106f) | interfaceC3048a.mo12203Q(sharedUIAndroid_TripListTabsQueryM234105e) | ((((i14 & 896) ^ 384) > 256 && interfaceC3048a.mo12268t(enumC81214a2)) || (i14 & 384) == 256) | ((((i14 & 7168) ^ 3072) > 2048 && interfaceC3048a.mo12268t(enumC76865f2)) || (i14 & 3072) == 2048);
        Object objMo12199O = interfaceC3048a.mo12199O();
        if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
            objMo12199O = new a(interfaceC0087nM234106f, sharedUIAndroid_TripListTabsQueryM234105e, enumC81214a2, enumC76865f2, null);
            interfaceC0087n = interfaceC0087nM234106f;
            interfaceC3048a.mo12187I(objMo12199O);
        } else {
            interfaceC0087n = interfaceC0087nM234106f;
        }
        interfaceC3048a.mo12262r();
        C90423g0.m167427g(str4, (Function2) objMo12199O, interfaceC3048a, (i14 >> 18) & 14);
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
        return interfaceC0087n;
    }

    /* renamed from: b */
    public static final void m234102b(String str, @NotNull EnumC81214a cacheStrategy, @NotNull EnumC76865f fetchStrategy, @NotNull AbstractC78634e batching) {
        Intrinsics.checkNotNullParameter(cacheStrategy, "cacheStrategy");
        Intrinsics.checkNotNullParameter(fetchStrategy, "fetchStrategy");
        Intrinsics.checkNotNullParameter(batching, "batching");
        C66892f0.m209688m(batching, false, false, 6, null).mo241L2(new SharedUIAndroid_TripListTabsQuery(C66892f0.m209689n().contextInput(), AbstractC46506w0.INSTANCE.m146519c(str)), cacheStrategy, fetchStrategy, true);
    }

    @NotNull
    /* renamed from: c */
    public static final ClientSideAnalytics m234103c(@NotNull TripsUIListTabs.Tab tab) {
        Intrinsics.checkNotNullParameter(tab, "<this>");
        return tab.getTripsUITab().getAnalytics().getClientSideAnalytics();
    }

    /* renamed from: d */
    public static final ClientSideImpressionEventAnalytics m234104d(@NotNull TripsUIListTabs.Tab tab) {
        Intrinsics.checkNotNullParameter(tab, "<this>");
        TripsUITab.ImpressionAnalytics impressionAnalytics = tab.getTripsUITab().getImpressionAnalytics();
        if (impressionAnalytics != null) {
            return impressionAnalytics.getClientSideImpressionEventAnalytics();
        }
        return null;
    }

    @NotNull
    /* renamed from: e */
    public static final SharedUIAndroid_TripListTabsQuery m234105e(ContextInput contextInput, String str, InterfaceC3048a interfaceC3048a, int i14, int i15) {
        interfaceC3048a.mo12271u(-1548757492);
        boolean z14 = true;
        if ((i15 & 1) != 0) {
            contextInput = C66892f0.m209675E(interfaceC3048a, 0);
        }
        if (C3049b.m12463J()) {
            C3049b.m12472S(-1548757492, i14, -1, "com.eg.shareduicomponents.trips.tripListTabs.getTripListTabsQuery (TripListTabsUtils.kt:28)");
        }
        interfaceC3048a.mo12271u(-269414701);
        boolean zMo12268t = interfaceC3048a.mo12268t(contextInput);
        if ((((i14 & 112) ^ 48) <= 32 || !interfaceC3048a.mo12268t(str)) && (i14 & 48) != 32) {
            z14 = false;
        }
        boolean z15 = zMo12268t | z14;
        Object objMo12199O = interfaceC3048a.mo12199O();
        if (z15 || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
            objMo12199O = new SharedUIAndroid_TripListTabsQuery(contextInput, AbstractC46506w0.INSTANCE.m146519c(str));
            interfaceC3048a.mo12187I(objMo12199O);
        }
        SharedUIAndroid_TripListTabsQuery sharedUIAndroid_TripListTabsQuery = (SharedUIAndroid_TripListTabsQuery) objMo12199O;
        interfaceC3048a.mo12262r();
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
        return sharedUIAndroid_TripListTabsQuery;
    }

    @NotNull
    /* renamed from: f */
    public static final InterfaceC0087n<SharedUIAndroid_TripListTabsQuery.Data> m234106f(@NotNull String viewModelKey, AbstractC78634e abstractC78634e, InterfaceC3048a interfaceC3048a, int i14, int i15) {
        Intrinsics.checkNotNullParameter(viewModelKey, "viewModelKey");
        interfaceC3048a.mo12271u(-1125731941);
        if ((i15 & 2) != 0) {
            abstractC78634e = AbstractC78634e.b.f322201b;
        }
        AbstractC78634e abstractC78634e2 = abstractC78634e;
        if (C3049b.m12463J()) {
            C3049b.m12472S(-1125731941, i14, -1, "com.eg.shareduicomponents.trips.tripListTabs.getTripListTabsSharedUIViewModel (TripListTabsUtils.kt:38)");
        }
        InterfaceC0087n<SharedUIAndroid_TripListTabsQuery.Data> interfaceC0087nM209701z = C66892f0.m209701z(abstractC78634e2, false, false, viewModelKey, interfaceC3048a, AbstractC78634e.f322198a | ((i14 >> 3) & 14) | ((i14 << 9) & 7168), 6);
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
        return interfaceC0087nM209701z;
    }

    @NotNull
    /* renamed from: g */
    public static final List<EGDSTab> m234107g(@NotNull TripsUIListTabs tripsUIListTabs) {
        Intrinsics.checkNotNullParameter(tripsUIListTabs, "<this>");
        List<TripsUIListTabs.Tab> listM249522b = tripsUIListTabs.m249522b();
        ArrayList arrayList = new ArrayList(C41064g.m123540y(listM249522b, 10));
        Iterator<T> it = listM249522b.iterator();
        while (it.hasNext()) {
            arrayList.add(new EGDSTab(((TripsUIListTabs.Tab) it.next()).getTripsUITab().getName(), false, 2, null));
        }
        return arrayList;
    }

    /* renamed from: h */
    public static final Set<String> m234108h(AbstractC76863d.Success<SharedUIAndroid_TripListTabsQuery.Data> success) {
        Set<String> setV1;
        TripsUIListTabs tripsUIListTabs;
        List<TripsUIListTabs.Tab> listM249522b;
        SharedUIAndroid_TripListTabsQuery.TripListTabs tripListTabs = success.mo240752a().getTripListTabs();
        if (tripListTabs == null || (tripsUIListTabs = tripListTabs.getTripsUIListTabs()) == null || (listM249522b = tripsUIListTabs.m249522b()) == null) {
            setV1 = null;
        } else {
            List<TripsUIListTabs.Tab> list = listM249522b;
            ArrayList arrayList = new ArrayList(C41064g.m123540y(list, 10));
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                arrayList.add(((TripsUIListTabs.Tab) it.next()).getTripsUITab().getTabId());
            }
            setV1 = CollectionsKt.m123362v1(arrayList);
        }
        return setV1 == null ? C41081x.m123629e() : setV1;
    }
}
