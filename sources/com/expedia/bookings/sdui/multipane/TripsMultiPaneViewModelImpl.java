package com.expedia.bookings.sdui.multipane;

import androidx.view.C4089e1;
import aw3.C5608k;
import aw3.C5629u0;
import aw3.InterfaceC5597e0;
import aw3.InterfaceC5617o0;
import aw3.InterfaceC5625s0;
import com.expedia.analytics.tracking.GrowthTracking;
import com.expedia.bookings.tabletmap.TripData;
import du3.C23268a;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: TripsMultiPaneViewModel.kt */
@Metadata(m122959d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\t\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\t\u0010\bJ!\u0010\r\u001a\u00020\u00062\u0006\u0010\u000b\u001a\u00020\n2\b\u0010\f\u001a\u0004\u0018\u00010\nH\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0011\u001a\u00020\u00062\u0006\u0010\u0010\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010\u0013\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0013\u0010\bR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0014R\u001a\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u000f0\u00158\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017R \u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u000f0\u00188\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u0019\u0010\u001bR\u001a\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u000f0\u00158\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001c\u0010\u0017R \u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u000f0\u00188\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u001d\u0010\u001a\u001a\u0004\b\u001d\u0010\u001bR\u001a\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u001e0\u00158\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001f\u0010\u0017R \u0010 \u001a\b\u0012\u0004\u0012\u00020\u001e0\u00188\u0016X\u0096\u0004¢\u0006\f\n\u0004\b \u0010\u001a\u001a\u0004\b!\u0010\u001b¨\u0006\""}, m122960d2 = {"Lcom/expedia/bookings/sdui/multipane/TripsMultiPaneViewModelImpl;", "Lcom/expedia/bookings/sdui/multipane/TripsMultiPaneViewModel;", "Lcom/expedia/analytics/tracking/GrowthTracking;", "growthTracking", "<init>", "(Lcom/expedia/analytics/tracking/GrowthTracking;)V", "", "closeSecondaryPane", "()V", "supportSecondaryPane", "", "tripId", "tripItemId", "setTripsDataForMap", "(Ljava/lang/String;Ljava/lang/String;)V", "", "visible", "setSecondaryPaneAvailability", "(Z)V", "trackInviteToYourTripError", "Lcom/expedia/analytics/tracking/GrowthTracking;", "Law3/e0;", "_isMultiPaneApplicableForPage", "Law3/e0;", "Law3/s0;", "isMultiPaneApplicableForPage", "Law3/s0;", "()Law3/s0;", "_isSecondaryPaneAvailable", "isMultiPaneEnabled", "Lcom/expedia/bookings/tabletmap/TripData;", "_tripData", "tripData", "getTripData", "trips_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes3.dex */
public final class TripsMultiPaneViewModelImpl extends TripsMultiPaneViewModel {
    public static final int $stable = 8;

    @NotNull
    private final InterfaceC5597e0<Boolean> _isMultiPaneApplicableForPage;

    @NotNull
    private final InterfaceC5597e0<Boolean> _isSecondaryPaneAvailable;

    @NotNull
    private final InterfaceC5597e0<TripData> _tripData;

    @NotNull
    private final GrowthTracking growthTracking;

    @NotNull
    private final InterfaceC5625s0<Boolean> isMultiPaneApplicableForPage;

    @NotNull
    private final InterfaceC5625s0<Boolean> isMultiPaneEnabled;

    @NotNull
    private final InterfaceC5625s0<TripData> tripData;

    /* compiled from: TripsMultiPaneViewModel.kt */
    @Metadata(m122959d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0003\u001a\u00020\u0001H\n"}, m122960d2 = {"<anonymous>", "", "isMultiPaneApplicableForPage", "isSecondaryPaneAvailable"}, m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @DebugMetadata(m123674c = "com.expedia.bookings.sdui.multipane.TripsMultiPaneViewModelImpl$isMultiPaneEnabled$1", m123675f = "TripsMultiPaneViewModel.kt", m123676l = {}, m123677m = "invokeSuspend")
    /* renamed from: com.expedia.bookings.sdui.multipane.TripsMultiPaneViewModelImpl$isMultiPaneEnabled$1 */
    public static final class C123341 extends SuspendLambda implements Function3<Boolean, Boolean, Continuation<? super Boolean>, Object> {
        /* synthetic */ boolean Z$0;
        /* synthetic */ boolean Z$1;
        int label;

        public C123341(Continuation<? super C123341> continuation) {
            super(3, continuation);
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Object invoke(Boolean bool, Boolean bool2, Continuation<? super Boolean> continuation) {
            return invoke(bool.booleanValue(), bool2.booleanValue(), continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            C23268a.m68194g();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m122984b(obj);
            return Boxing.m123669a(this.Z$0 && this.Z$1);
        }

        public final Object invoke(boolean z14, boolean z15, Continuation<? super Boolean> continuation) {
            C123341 c123341 = new C123341(continuation);
            c123341.Z$0 = z14;
            c123341.Z$1 = z15;
            return c123341.invokeSuspend(Unit.f159932a);
        }
    }

    public TripsMultiPaneViewModelImpl(@NotNull GrowthTracking growthTracking) {
        Intrinsics.checkNotNullParameter(growthTracking, "growthTracking");
        this.growthTracking = growthTracking;
        Boolean bool = Boolean.FALSE;
        InterfaceC5597e0<Boolean> interfaceC5597e0M25784a = C5629u0.m25784a(bool);
        this._isMultiPaneApplicableForPage = interfaceC5597e0M25784a;
        this.isMultiPaneApplicableForPage = interfaceC5597e0M25784a;
        InterfaceC5597e0<Boolean> interfaceC5597e0M25784a2 = C5629u0.m25784a(bool);
        this._isSecondaryPaneAvailable = interfaceC5597e0M25784a2;
        this.isMultiPaneEnabled = C5608k.m25683d0(C5608k.m25702o(interfaceC5597e0M25784a, interfaceC5597e0M25784a2, new C123341(null)), C4089e1.m18680a(this), InterfaceC5617o0.INSTANCE.m25748c(), bool);
        InterfaceC5597e0<TripData> interfaceC5597e0M25784a3 = C5629u0.m25784a(TripData.INSTANCE.getEMPTY());
        this._tripData = interfaceC5597e0M25784a3;
        this.tripData = interfaceC5597e0M25784a3;
    }

    @Override // com.expedia.bookings.sdui.multipane.TripsMultiPaneViewModel
    public void closeSecondaryPane() {
        this._isMultiPaneApplicableForPage.mo25601h(Boolean.FALSE);
    }

    @Override // com.expedia.bookings.sdui.multipane.TripsMultiPaneViewModel
    @NotNull
    public InterfaceC5625s0<TripData> getTripData() {
        return this.tripData;
    }

    @Override // com.expedia.bookings.sdui.multipane.TripsMultiPaneViewModel
    @NotNull
    public InterfaceC5625s0<Boolean> isMultiPaneApplicableForPage() {
        return this.isMultiPaneApplicableForPage;
    }

    @Override // com.expedia.bookings.sdui.multipane.TripsMultiPaneViewModel
    @NotNull
    public InterfaceC5625s0<Boolean> isMultiPaneEnabled() {
        return this.isMultiPaneEnabled;
    }

    @Override // com.expedia.bookings.sdui.multipane.TripsMultiPaneViewModel
    public void setSecondaryPaneAvailability(boolean visible) {
        this._isSecondaryPaneAvailable.mo25601h(Boolean.valueOf(visible));
    }

    @Override // com.expedia.bookings.sdui.multipane.TripsMultiPaneViewModel
    public void setTripsDataForMap(@NotNull String tripId, String tripItemId) {
        Intrinsics.checkNotNullParameter(tripId, "tripId");
        this._tripData.mo25601h(new TripData(tripId, tripItemId));
    }

    @Override // com.expedia.bookings.sdui.multipane.TripsMultiPaneViewModel
    public void supportSecondaryPane() {
        this._isMultiPaneApplicableForPage.mo25601h(Boolean.TRUE);
    }

    @Override // com.expedia.bookings.sdui.multipane.TripsMultiPaneViewModel
    public void trackInviteToYourTripError() {
        this.growthTracking.trackInviteToYourTripError();
    }
}
