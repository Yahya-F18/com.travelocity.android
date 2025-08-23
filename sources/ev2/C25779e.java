package ev2;

import a03.C0083j;
import android.content.Context;
import android.content.res.Resources;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.p063eg.shareduicomponents.trips.C9483R;
import e80.SharedUIAndroid_UpdateTripItemTripMutation;
import java.util.List;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.collections.C41062e;
import kotlin.collections.C41063f;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import ma.AbstractC46506w0;
import md0.ContextInput;
import md0.TripsUISaveActivityCriteriaInput;
import md0.TripsUISaveActivityProductCriteriaInput;
import md0.TripsUISaveTripItemsCriteriaInput;
import md0.zl2;
import org.jetbrains.annotations.NotNull;
import tv2.AbstractC74249l0;
import tv2.AbstractC74267u0;
import tv2.C74226a;
import tv2.C74247k0;
import tv2.C74262s;
import tv2.TripsToastSignalPayload;
import u90.TripsUISaveItineraryItem;
import u90.TripsUIUnsaveItineraryItem;
import uz2.AbstractC76863d;
import vu2.InterfaceC78415a;
import w90.SharedUIAndroid_SaveTripItemsMutation;

/* compiled from: SaveUnsaveTripItemMutation.kt */
@Metadata(m122959d1 = {"\u0000^\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0002\u0018\u00002\u00020\u0001BK\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u001c\u0010\r\u001a\u0018\u0012\u000e\u0012\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u000b0\n\u0012\u0004\u0012\u00020\f0\t\u0012\u0006\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b\u0010\u0010\u0011J\u000f\u0010\u0012\u001a\u00020\fH\u0016¢\u0006\u0004\b\u0012\u0010\u0013J'\u0010\u0019\u001a\u00020\f2\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0018\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u0019\u0010\u001aJ\u0013\u0010\u001c\u001a\u00020\u001b*\u00020\u0016H\u0002¢\u0006\u0004\b\u001c\u0010\u001dJ\u001f\u0010\u001f\u001a\u00020\f2\u0006\u0010\u0017\u001a\u00020\u001e2\u0006\u0010\u0018\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u001f\u0010 R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b!\u0010\"R\u001a\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b#\u0010$R\u0014\u0010\b\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b%\u0010&R*\u0010\r\u001a\u0018\u0012\u000e\u0012\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u000b0\n\u0012\u0004\u0012\u00020\f0\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010'R\u0014\u0010+\u001a\u00020(8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b)\u0010*¨\u0006,"}, m122960d2 = {"Lev2/e;", "Lvu2/a;", "Ltv2/u0;", "payload", "Lkotlin/Function0;", "Lmd0/u40;", "contextInputProvider", "La03/j;", "mutationsViewModel", "Lkotlin/Function1;", "", "Ltv2/l0;", "", "signalsEmitter", "Landroid/content/Context;", "context", "<init>", "(Ltv2/u0;Lkotlin/jvm/functions/Function0;La03/j;Lkotlin/jvm/functions/Function1;Landroid/content/Context;)V", "execute", "()V", "", "tripId", "Lu90/i6$a;", "primer", "contextInput", "d", "(Ljava/lang/String;Lu90/i6$a;Lmd0/u40;)V", "Lmd0/sk4;", PhoneLaunchActivity.TAG, "(Lu90/i6$a;)Lmd0/sk4;", "Lu90/t6$a;", "g", "(Lu90/t6$a;Lmd0/u40;)V", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ltv2/u0;", "b", "Lkotlin/jvm/functions/Function0;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "La03/j;", "Lkotlin/jvm/functions/Function1;", "Ltv2/s0;", "e", "Ltv2/s0;", "errorToastPayload", "trips_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: ev2.e */
/* loaded from: classes2.dex */
public final class C25779e implements InterfaceC78415a {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final AbstractC74267u0 payload;

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final Function0<ContextInput> contextInputProvider;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public final C0083j mutationsViewModel;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final Function1<List<? extends AbstractC74249l0<?>>, Unit> signalsEmitter;

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public final TripsToastSignalPayload errorToastPayload;

    /* JADX WARN: Multi-variable type inference failed */
    public C25779e(@NotNull AbstractC74267u0 payload, @NotNull Function0<ContextInput> contextInputProvider, @NotNull C0083j mutationsViewModel, @NotNull Function1<? super List<? extends AbstractC74249l0<?>>, Unit> signalsEmitter, @NotNull Context context) throws Resources.NotFoundException {
        Intrinsics.checkNotNullParameter(payload, "payload");
        Intrinsics.checkNotNullParameter(contextInputProvider, "contextInputProvider");
        Intrinsics.checkNotNullParameter(mutationsViewModel, "mutationsViewModel");
        Intrinsics.checkNotNullParameter(signalsEmitter, "signalsEmitter");
        Intrinsics.checkNotNullParameter(context, "context");
        this.payload = payload;
        this.contextInputProvider = contextInputProvider;
        this.mutationsViewModel = mutationsViewModel;
        this.signalsEmitter = signalsEmitter;
        Resources resources = context.getResources();
        String string = resources.getString(C9483R.string.error_message_try_again);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        this.errorToastPayload = new TripsToastSignalPayload(string, resources.getString(C9483R.string.ok_text), null, null, null, null, false, null, 252, null);
    }

    /* renamed from: e */
    public static final Unit m76539e(C25779e c25779e, AbstractC76863d result) {
        Intrinsics.checkNotNullParameter(result, "result");
        if (result instanceof AbstractC76863d.Loading) {
            c25779e.signalsEmitter.invoke(C41062e.m123518e(C74226a.f299965a.m233938f()));
        } else if (result instanceof AbstractC76863d.Success) {
            AbstractC76863d.Success success = (AbstractC76863d.Success) result;
            c25779e.signalsEmitter.invoke(C41063f.m123532s(C74226a.f299965a.m233936d(), C25776b.m76532q((SharedUIAndroid_SaveTripItemsMutation.Data) success.mo240752a()), C25776b.m76530o((SharedUIAndroid_SaveTripItemsMutation.Data) success.mo240752a()), new C74262s()));
        } else {
            if (!(result instanceof AbstractC76863d.Error)) {
                throw new NoWhenBranchMatchedException();
            }
            c25779e.signalsEmitter.invoke(C41063f.m123532s(C74226a.f299965a.m233937e(), new C74247k0(c25779e.errorToastPayload)));
        }
        return Unit.f159932a;
    }

    /* renamed from: h */
    public static final Unit m76540h(C25779e c25779e, AbstractC76863d result) {
        Intrinsics.checkNotNullParameter(result, "result");
        if (result instanceof AbstractC76863d.Loading) {
            c25779e.signalsEmitter.invoke(C41062e.m123518e(C74226a.f299965a.m233938f()));
        } else if (result instanceof AbstractC76863d.Success) {
            AbstractC76863d.Success success = (AbstractC76863d.Success) result;
            c25779e.signalsEmitter.invoke(C41063f.m123532s(C74226a.f299965a.m233936d(), C25776b.m76531p((SharedUIAndroid_UpdateTripItemTripMutation.Data) success.mo240752a()), C25776b.m76529n((SharedUIAndroid_UpdateTripItemTripMutation.Data) success.mo240752a()), new C74262s()));
        } else {
            if (!(result instanceof AbstractC76863d.Error)) {
                throw new NoWhenBranchMatchedException();
            }
            c25779e.signalsEmitter.invoke(C41063f.m123532s(C74226a.f299965a.m233937e(), new C74247k0(c25779e.errorToastPayload)));
        }
        return Unit.f159932a;
    }

    /* renamed from: d */
    public final void m76541d(String tripId, TripsUISaveItineraryItem.Primer primer, ContextInput contextInput) {
        C0083j.m233s3(this.mutationsViewModel, new SharedUIAndroid_SaveTripItemsMutation(contextInput, m76542f(primer), tripId, AbstractC46506w0.INSTANCE.m146518b(zl2.f207719o)), null, new Function1() { // from class: ev2.c
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return C25779e.m76539e(this.f93204d, (AbstractC76863d) obj);
            }
        }, 2, null);
    }

    @Override // vu2.InterfaceC78415a
    public void execute() {
        AbstractC74267u0 abstractC74267u0 = this.payload;
        if (abstractC74267u0 instanceof AbstractC74267u0.Save) {
            m76541d(abstractC74267u0.getTripId(), ((AbstractC74267u0.Save) this.payload).getPrimer(), this.contextInputProvider.invoke());
        } else {
            if (!(abstractC74267u0 instanceof AbstractC74267u0.Unsave)) {
                throw new NoWhenBranchMatchedException();
            }
            m76543g(((AbstractC74267u0.Unsave) abstractC74267u0).getPrimer(), this.contextInputProvider.invoke());
        }
    }

    /* renamed from: f */
    public final TripsUISaveTripItemsCriteriaInput m76542f(TripsUISaveItineraryItem.Primer primer) {
        AbstractC46506w0.Companion companion = AbstractC46506w0.INSTANCE;
        return new TripsUISaveTripItemsCriteriaInput(companion.m146518b(new TripsUISaveActivityCriteriaInput(companion.m146518b(C41062e.m123518e(new TripsUISaveActivityProductCriteriaInput(companion.m146519c(C25776b.m76523h(primer.getTripsUISaveTripItemsPrimer())), primer.getTripsUISaveTripItemsPrimer().getItemId(), companion.m146519c(primer.getTripsUISaveTripItemsPrimer().getRegionId())))))), null, null, null, 14, null);
    }

    /* renamed from: g */
    public final void m76543g(TripsUIUnsaveItineraryItem.Primer primer, ContextInput contextInput) {
        C0083j.m233s3(this.mutationsViewModel, new SharedUIAndroid_UpdateTripItemTripMutation(contextInput, primer.getTripsUIUpdateTripItemTripPrimer().getItemId(), C25776b.m76528m(primer.getTripsUIUpdateTripItemTripPrimer().getTripContext()), primer.getTripsUIUpdateTripItemTripPrimer().getOperationType(), AbstractC46506w0.INSTANCE.m146518b(zl2.f207719o)), null, new Function1() { // from class: ev2.d
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return C25779e.m76540h(this.f93205d, (AbstractC76863d) obj);
            }
        }, 2, null);
    }
}
