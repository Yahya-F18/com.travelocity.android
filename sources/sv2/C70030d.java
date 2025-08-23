package sv2;

import androidx.view.AbstractC4086d1;
import androidx.view.C4095g1;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import md0.TripsUIRideShareLocationInput;
import org.jetbrains.annotations.NotNull;
import v80.TripsUITripItemRideShareSummaryResponse;
import vj0.InterfaceC77835d;

/* compiled from: RideShareSummaryViewModelFactory.kt */
@Metadata(m122959d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\b\u0007\u0018\u00002\u00020\u0001B/\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0004\u0012\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ'\u0010\u000f\u001a\u00028\u0000\"\b\b\u0000\u0010\f*\u00020\u000b2\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00028\u00000\rH\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u0012R\u0016\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u0014R\u0016\u0010\u0006\u001a\u0004\u0018\u00010\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u0014R\u0014\u0010\b\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017¨\u0006\u0018"}, m122960d2 = {"Lsv2/d;", "Landroidx/lifecycle/g1$c;", "Lv80/r0;", OTUXParamsKeys.OT_UX_SUMMARY, "Lmd0/ak4;", "pickupLocationInput", "dropOffLocationInput", "Lvj0/d;", "egSignalProvider", "<init>", "(Lv80/r0;Lmd0/ak4;Lmd0/ak4;Lvj0/d;)V", "Landroidx/lifecycle/d1;", "T", "Ljava/lang/Class;", "modelClass", "create", "(Ljava/lang/Class;)Landroidx/lifecycle/d1;", "b", "Lv80/r0;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Lmd0/ak4;", "d", "e", "Lvj0/d;", "trips_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: sv2.d */
/* loaded from: classes2.dex */
public final class C70030d implements C4095g1.c {

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final TripsUITripItemRideShareSummaryResponse summary;

    /* renamed from: c, reason: from kotlin metadata */
    public final TripsUIRideShareLocationInput pickupLocationInput;

    /* renamed from: d, reason: from kotlin metadata */
    public final TripsUIRideShareLocationInput dropOffLocationInput;

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC77835d egSignalProvider;

    public C70030d(@NotNull TripsUITripItemRideShareSummaryResponse summary, TripsUIRideShareLocationInput tripsUIRideShareLocationInput, TripsUIRideShareLocationInput tripsUIRideShareLocationInput2, @NotNull InterfaceC77835d egSignalProvider) {
        Intrinsics.checkNotNullParameter(summary, "summary");
        Intrinsics.checkNotNullParameter(egSignalProvider, "egSignalProvider");
        this.summary = summary;
        this.pickupLocationInput = tripsUIRideShareLocationInput;
        this.dropOffLocationInput = tripsUIRideShareLocationInput2;
        this.egSignalProvider = egSignalProvider;
    }

    @Override // androidx.view.C4095g1.c
    @NotNull
    public <T extends AbstractC4086d1> T create(@NotNull Class<T> modelClass) {
        Intrinsics.checkNotNullParameter(modelClass, "modelClass");
        return new C70029c(this.summary, this.pickupLocationInput, this.dropOffLocationInput, this.egSignalProvider);
    }
}
