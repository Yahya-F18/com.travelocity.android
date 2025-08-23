package hw2;

import a03.C0083j;
import com.expedia.cars.utils.ReqResponseLog;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import e80.SharedUIAndroid_UpdateTripItemTripMutation;
import gv2.C30777b;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import md0.ContextInput;
import md0.wj4;
import org.jetbrains.annotations.NotNull;
import tv2.C74247k0;
import tv2.C74250m;
import tv2.C74274z;
import tv2.TripsToastSignalPayload;
import tz2.InterfaceC74590v;
import uz2.AbstractC76863d;
import vj0.InterfaceC77835d;
import xv2.C84037a;
import ya0.TripsUIUpdateTripItemTripPrimer;

/* compiled from: UnSaveTripItemViewModel.kt */
@Metadata(m122959d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\n\b\u0001\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ\u0015\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\f¢\u0006\u0004\b\u000f\u0010\u0010J\u0015\u0010\u0013\u001a\u00020\u000e2\u0006\u0010\u0012\u001a\u00020\u0011¢\u0006\u0004\b\u0013\u0010\u0014R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u0017R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0018R\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010\u001a¨\u0006\u001b"}, m122960d2 = {"Lhw2/k0;", "", "Ltz2/v;", "tracking", "Lmd0/u40;", "contextInput", "Lvj0/d;", "signalProvider", "La03/j;", "mutationsViewModel", "<init>", "(Ltz2/v;Lmd0/u40;Lvj0/d;La03/j;)V", "Lya0/p;", "primer", "", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Lya0/p;)V", "Le80/q$d;", ReqResponseLog.KEY_RESPONSE, "b", "(Le80/q$d;)V", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ltz2/v;", "Lmd0/u40;", "Lvj0/d;", "d", "La03/j;", "trips_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: hw2.k0 */
/* loaded from: classes2.dex */
public final class C33224k0 {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC74590v tracking;

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final ContextInput contextInput;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC77835d signalProvider;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final C0083j mutationsViewModel;

    public C33224k0(@NotNull InterfaceC74590v tracking, @NotNull ContextInput contextInput, @NotNull InterfaceC77835d signalProvider, @NotNull C0083j mutationsViewModel) {
        Intrinsics.checkNotNullParameter(tracking, "tracking");
        Intrinsics.checkNotNullParameter(contextInput, "contextInput");
        Intrinsics.checkNotNullParameter(signalProvider, "signalProvider");
        Intrinsics.checkNotNullParameter(mutationsViewModel, "mutationsViewModel");
        this.tracking = tracking;
        this.contextInput = contextInput;
        this.signalProvider = signalProvider;
        this.mutationsViewModel = mutationsViewModel;
    }

    /* renamed from: d */
    public static final Unit m98383d(C33224k0 c33224k0, AbstractC76863d result) {
        Intrinsics.checkNotNullParameter(result, "result");
        if (result instanceof AbstractC76863d.Loading) {
            c33224k0.signalProvider.publish(C74274z.f300130a.m234048c());
        } else if (result instanceof AbstractC76863d.Error) {
            c33224k0.signalProvider.publish(C74274z.f300130a.m234047b());
        } else {
            if (!(result instanceof AbstractC76863d.Success)) {
                throw new NoWhenBranchMatchedException();
            }
            c33224k0.m98384b(((SharedUIAndroid_UpdateTripItemTripMutation.Data) ((AbstractC76863d.Success) result).mo240752a()).getUpdateTripItemTrip());
            c33224k0.signalProvider.publish(C74274z.f300130a.m234046a());
        }
        return Unit.f159932a;
    }

    /* renamed from: b */
    public final void m98384b(@NotNull SharedUIAndroid_UpdateTripItemTripMutation.UpdateTripItemTrip response) {
        Intrinsics.checkNotNullParameter(response, "response");
        C84037a.m264406c(this.tracking, response.getToast().getTripsUIToast().getAnalytics().getClientSideImpressionEventAnalytics(), null, 2, null);
        this.signalProvider.publish(new C74247k0(new TripsToastSignalPayload(response.getToast().getTripsUIToast().getText(), response.getToast().getTripsUIToast().getActionText(), null, null, null, null, false, null, 252, null)));
        if (response.getStatus() == wj4.f205465h) {
            this.signalProvider.publish(new C74250m());
        }
    }

    /* renamed from: c */
    public final void m98385c(@NotNull TripsUIUpdateTripItemTripPrimer primer) {
        Intrinsics.checkNotNullParameter(primer, "primer");
        C0083j.m233s3(this.mutationsViewModel, new SharedUIAndroid_UpdateTripItemTripMutation(this.contextInput, primer.getItemId(), C30777b.m91861a(primer.getTripContext()), primer.getOperationType(), null, 16, null), null, new Function1() { // from class: hw2.j0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return C33224k0.m98383d(this.f125167d, (AbstractC76863d) obj);
            }
        }, 2, null);
    }
}
