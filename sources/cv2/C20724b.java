package cv2;

import a03.C0083j;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import bu2.C7025a;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.cars.utils.ReqResponseLog;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import cv2.C20724b;
import e80.SharedUIAndroid_ManageTripParticipantMutation;
import g80.TripsUILeaveTripSuccessResponse;
import g80.TripsUIManageTripParticipantResponse;
import g80.TripsUIRemoveTripParticipantSuccessResponse;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import ke.ClientSideImpressionEventAnalytics;
import ke.HttpURI;
import kotlin.C53513x2;
import kotlin.InterfaceC53449i1;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.collections.C41062e;
import kotlin.collections.C41063f;
import kotlin.collections.C41064g;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import md0.ContextInput;
import org.jetbrains.annotations.NotNull;
import rz2.C66892f0;
import rz2.C66903q;
import t50.TripsUIToast;
import tv2.AbstractC74249l0;
import tv2.C74228b;
import tv2.C74230c;
import tv2.C74234e;
import tv2.C74247k0;
import tv2.C74273y;
import tv2.InterfaceC74271w0;
import tv2.TripsToastSignalPayload;
import tz2.C74592x;
import tz2.InterfaceC74589u;
import tz2.InterfaceC74590v;
import tz2.InterfaceC74591w;
import uz2.AbstractC76863d;
import vu2.InterfaceC78415a;
import vv2.C78441a;

/* compiled from: manageTripParticipantMutation.kt */
@Metadata(m122959d1 = {"\u00008\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a\\\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00002\u0006\u0010\u0004\u001a\u00020\u00002+\u0010\f\u001a'\u0012\u001d\u0012\u001b\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00070\u0006¢\u0006\f\b\b\u0012\b\b\t\u0012\u0004\b\b(\n\u0012\u0004\u0012\u00020\u000b0\u0005H\u0001¢\u0006\u0004\b\u000e\u0010\u000f\u001aL\u0010\u0014\u001a\u00020\u000b2\u0006\u0010\u0011\u001a\u00020\u00102+\u0010\f\u001a'\u0012\u001d\u0012\u001b\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00070\u0006¢\u0006\f\b\b\u0012\b\b\t\u0012\u0004\b\b(\n\u0012\u0004\u0012\u00020\u000b0\u00052\u0006\u0010\u0013\u001a\u00020\u0012H\u0002¢\u0006\u0004\b\u0014\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"", "operationType", "tripId", "userId", "telemetryComponentName", "Lkotlin/Function1;", "", "Ltv2/l0;", "Lkotlin/ParameterName;", "name", "signals", "", "onResult", "Lvu2/a;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;I)Lvu2/a;", "Lg80/p0;", ReqResponseLog.KEY_RESPONSE, "Ltz2/v;", "tracking", "b", "(Lg80/p0;Lkotlin/jvm/functions/Function1;Ltz2/v;)V", "trips_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: cv2.b */
/* loaded from: classes2.dex */
public final class C20724b {

    /* compiled from: manageTripParticipantMutation.kt */
    @Metadata(m122959d1 = {"\u0000E\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004R\u0017\u0010\n\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\tR\u001f\u0010\u0011\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\f0\u000b8\u0006¢\u0006\f\n\u0004\b\r\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0017\u001a\u00020\u00128\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016R\u0017\u0010\u001d\u001a\u00020\u00188\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u001b\u0010\u001cR\u0017\u0010#\u001a\u00020\u001e8\u0006¢\u0006\f\n\u0004\b\u001f\u0010 \u001a\u0004\b!\u0010\"R\u0017\u0010)\u001a\u00020$8\u0006¢\u0006\f\n\u0004\b%\u0010&\u001a\u0004\b'\u0010(¨\u0006*"}, m122960d2 = {"cv2/b$a", "Lvu2/a;", "", "execute", "()V", "Ltz2/u;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ltz2/u;", "getTelemetryProvider", "()Ltz2/u;", "telemetryProvider", "Ln0/i1;", "", "b", "Ln0/i1;", "getStartTime", "()Ln0/i1;", "startTime", "La03/j;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "La03/j;", "getSharedUIMutationsViewModel", "()La03/j;", "sharedUIMutationsViewModel", "", "d", "Ljava/lang/String;", "getComponentName", "()Ljava/lang/String;", "componentName", "Lmd0/u40;", "e", "Lmd0/u40;", "getContextInput", "()Lmd0/u40;", "contextInput", "Ltz2/v;", PhoneLaunchActivity.TAG, "Ltz2/v;", "getTracking", "()Ltz2/v;", "tracking", "trips_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: cv2.b$a */
    public static final class a implements InterfaceC78415a {

        /* renamed from: a, reason: from kotlin metadata */
        public final InterfaceC74589u telemetryProvider;

        /* renamed from: b, reason: from kotlin metadata */
        public final InterfaceC53449i1<Long> startTime;

        /* renamed from: c, reason: from kotlin metadata */
        public final C0083j sharedUIMutationsViewModel;

        /* renamed from: d, reason: from kotlin metadata */
        public final String componentName;

        /* renamed from: e, reason: from kotlin metadata */
        public final ContextInput contextInput;

        /* renamed from: f, reason: from kotlin metadata */
        public final InterfaceC74590v tracking;

        /* renamed from: g */
        public final /* synthetic */ String f71481g;

        /* renamed from: h */
        public final /* synthetic */ String f71482h;

        /* renamed from: i */
        public final /* synthetic */ String f71483i;

        /* renamed from: j */
        public final /* synthetic */ Function1<List<? extends AbstractC74249l0<?>>, Unit> f71484j;

        /* JADX WARN: Multi-variable type inference failed */
        public a(InterfaceC3048a interfaceC3048a, String str, String str2, String str3, String str4, Function1<? super List<? extends AbstractC74249l0<?>>, Unit> function1) {
            this.f71481g = str2;
            this.f71482h = str3;
            this.f71483i = str4;
            this.f71484j = function1;
            this.telemetryProvider = (InterfaceC74589u) interfaceC3048a.mo12231e(C66903q.m209721T());
            interfaceC3048a.mo12271u(355726128);
            Object objMo12199O = interfaceC3048a.mo12199O();
            if (objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = C53513x2.m167685f(null, null, 2, null);
                interfaceC3048a.mo12187I(objMo12199O);
            }
            interfaceC3048a.mo12262r();
            this.startTime = (InterfaceC53449i1) objMo12199O;
            this.sharedUIMutationsViewModel = C66892f0.m209696u(interfaceC3048a, 0);
            this.componentName = str + "_ManageTripParticipantMutation";
            this.contextInput = C66892f0.m209675E(interfaceC3048a, 0);
            this.tracking = C74592x.m234673a((InterfaceC74591w) interfaceC3048a.mo12231e(C66903q.m209722U()));
        }

        /* renamed from: c */
        public static final Unit m60708c(a aVar, Function1 function1, AbstractC76863d result) {
            Intrinsics.checkNotNullParameter(result, "result");
            C78441a.m246313a(result, aVar.startTime.getValue(), aVar.componentName, aVar.telemetryProvider);
            if (result instanceof AbstractC76863d.Error) {
                aVar.startTime.setValue(null);
                function1.invoke(C41062e.m123518e(new C74273y(InterfaceC74271w0.a.f300123a, null, 2, null)));
            } else if (result instanceof AbstractC76863d.Loading) {
                aVar.startTime.setValue(Long.valueOf(System.currentTimeMillis()));
                function1.invoke(C41062e.m123518e(new C74273y(InterfaceC74271w0.c.f300125a, null, 2, null)));
            } else {
                if (!(result instanceof AbstractC76863d.Success)) {
                    throw new NoWhenBranchMatchedException();
                }
                aVar.startTime.setValue(null);
                C20724b.m60705b(((SharedUIAndroid_ManageTripParticipantMutation.Data) ((AbstractC76863d.Success) result).mo240752a()).getManageTripParticipant().getTripsUIManageTripParticipantResponse(), function1, aVar.tracking);
            }
            return Unit.f159932a;
        }

        @Override // vu2.InterfaceC78415a
        public void execute() {
            C0083j c0083j = this.sharedUIMutationsViewModel;
            SharedUIAndroid_ManageTripParticipantMutation sharedUIAndroid_ManageTripParticipantMutation = new SharedUIAndroid_ManageTripParticipantMutation(this.contextInput, this.f71481g, this.f71482h, this.f71483i);
            final Function1<List<? extends AbstractC74249l0<?>>, Unit> function1 = this.f71484j;
            C0083j.m233s3(c0083j, sharedUIAndroid_ManageTripParticipantMutation, null, new Function1() { // from class: cv2.a
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return C20724b.a.m60708c(this.f71473d, function1, (AbstractC76863d) obj);
                }
            }, 2, null);
        }
    }

    /* renamed from: b */
    public static final void m60705b(TripsUIManageTripParticipantResponse tripsUIManageTripParticipantResponse, Function1<? super List<? extends AbstractC74249l0<?>>, Unit> function1, InterfaceC74590v interfaceC74590v) {
        HttpURI httpURI;
        if (tripsUIManageTripParticipantResponse.getTripsUIManageTripParticipantFailureResponse() != null) {
            TripsUIToast tripsUIToast = tripsUIManageTripParticipantResponse.getTripsUIManageTripParticipantFailureResponse().getToast().getTripsUIToast();
            ClientSideImpressionEventAnalytics clientSideImpressionEventAnalyticsM30038a = C7025a.m30038a(tripsUIManageTripParticipantResponse.getTripsUIManageTripParticipantFailureResponse().getToast().getTripsUIToast());
            if (clientSideImpressionEventAnalyticsM30038a != null) {
                InterfaceC74590v.a.m234672f(interfaceC74590v, clientSideImpressionEventAnalyticsM30038a.getEvent(), clientSideImpressionEventAnalyticsM30038a.getLinkName(), clientSideImpressionEventAnalyticsM30038a.getReferrerId(), null, 8, null);
            }
            function1.invoke(C41063f.m123530q(new C74273y(InterfaceC74271w0.a.f300123a, null, 2, null), new C74247k0(new TripsToastSignalPayload(tripsUIToast.getText(), null, null, null, null, C7025a.m30038a(tripsUIToast), false, null, 222, null))));
            return;
        }
        if (tripsUIManageTripParticipantResponse.getTripsUIRemoveTripParticipantSuccessResponse() == null) {
            if (tripsUIManageTripParticipantResponse.getTripsUILeaveTripSuccessResponse() != null) {
                TripsUIToast tripsUIToast2 = tripsUIManageTripParticipantResponse.getTripsUILeaveTripSuccessResponse().getToast().getTripsUIToast();
                ClientSideImpressionEventAnalytics clientSideImpressionEventAnalyticsM30038a2 = C7025a.m30038a(tripsUIManageTripParticipantResponse.getTripsUILeaveTripSuccessResponse().getToast().getTripsUIToast());
                if (clientSideImpressionEventAnalyticsM30038a2 != null) {
                    InterfaceC74590v.a.m234672f(interfaceC74590v, clientSideImpressionEventAnalyticsM30038a2.getEvent(), clientSideImpressionEventAnalyticsM30038a2.getLinkName(), clientSideImpressionEventAnalyticsM30038a2.getReferrerId(), null, 8, null);
                }
                TripsUILeaveTripSuccessResponse.Link link = tripsUIManageTripParticipantResponse.getTripsUILeaveTripSuccessResponse().getLink();
                function1.invoke(C41063f.m123530q(new C74273y(InterfaceC74271w0.a.f300123a, null, 2, null), new C74228b((link == null || (httpURI = link.getHttpURI()) == null) ? null : httpURI.getValue()), new C74247k0(new TripsToastSignalPayload(tripsUIToast2.getText(), null, null, null, null, C7025a.m30038a(tripsUIToast2), false, null, 222, null))));
                return;
            }
            return;
        }
        TripsUIToast tripsUIToast3 = tripsUIManageTripParticipantResponse.getTripsUIRemoveTripParticipantSuccessResponse().getToast().getTripsUIToast();
        ClientSideImpressionEventAnalytics clientSideImpressionEventAnalyticsM30038a3 = C7025a.m30038a(tripsUIManageTripParticipantResponse.getTripsUIRemoveTripParticipantSuccessResponse().getToast().getTripsUIToast());
        if (clientSideImpressionEventAnalyticsM30038a3 != null) {
            InterfaceC74590v.a.m234672f(interfaceC74590v, clientSideImpressionEventAnalyticsM30038a3.getEvent(), clientSideImpressionEventAnalyticsM30038a3.getLinkName(), clientSideImpressionEventAnalyticsM30038a3.getReferrerId(), null, 8, null);
        }
        List<TripsUIRemoveTripParticipantSuccessResponse.Section> listM86644a = tripsUIManageTripParticipantResponse.getTripsUIRemoveTripParticipantSuccessResponse().m86644a();
        ArrayList arrayList = new ArrayList(C41064g.m123540y(listM86644a, 10));
        Iterator<T> it = listM86644a.iterator();
        while (it.hasNext()) {
            arrayList.add(((TripsUIRemoveTripParticipantSuccessResponse.Section) it.next()).getTripsUIManageParticipantsSheetSection());
        }
        function1.invoke(C41063f.m123530q(new C74273y(InterfaceC74271w0.a.f300123a, null, 2, null), new C74230c(arrayList), new C74247k0(new TripsToastSignalPayload(tripsUIToast3.getText(), null, null, null, null, C7025a.m30038a(tripsUIToast3), false, null, 222, null)), new C74234e()));
    }

    @NotNull
    /* renamed from: c */
    public static final InterfaceC78415a m60706c(@NotNull String operationType, @NotNull String tripId, @NotNull String userId, @NotNull String telemetryComponentName, @NotNull Function1<? super List<? extends AbstractC74249l0<?>>, Unit> onResult, InterfaceC3048a interfaceC3048a, int i14) {
        Intrinsics.checkNotNullParameter(operationType, "operationType");
        Intrinsics.checkNotNullParameter(tripId, "tripId");
        Intrinsics.checkNotNullParameter(userId, "userId");
        Intrinsics.checkNotNullParameter(telemetryComponentName, "telemetryComponentName");
        Intrinsics.checkNotNullParameter(onResult, "onResult");
        interfaceC3048a.mo12271u(1534283482);
        if (C3049b.m12463J()) {
            C3049b.m12472S(1534283482, i14, -1, "com.eg.shareduicomponents.trips.mutation.manageTripParticipant.manageTripParticipantMutation (manageTripParticipantMutation.kt:33)");
        }
        a aVar = new a(interfaceC3048a, telemetryComponentName, operationType, tripId, userId, onResult);
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
        return aVar;
    }
}
