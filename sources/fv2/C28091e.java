package fv2;

import a03.C0083j;
import aw3.C5608k;
import aw3.C5629u0;
import aw3.InterfaceC5597e0;
import aw3.InterfaceC5625s0;
import com.expedia.bookings.growth.providers.GrowthMobileProviderImpl;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import e80.SharedUIAndroid_SelectPackageMutation;
import fv2.InterfaceC28092f;
import g80.SearchContextCreatedResponse;
import ke.ClientSideAnalytics;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import md0.ContextInput;
import md0.uq4;
import org.jetbrains.annotations.NotNull;
import s72.C68042r;
import tz2.InterfaceC74590v;
import uz2.AbstractC76863d;
import y40.TripsSelectPackagePrimer;

/* compiled from: SelectPackageMutation.kt */
@Metadata(m122959d1 = {"\u0000h\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u00002\u00020\u0001BR\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\b\u0012#\u0010\u0011\u001a\u001f\u0012\u0015\u0012\u0013\u0018\u00010\f¢\u0006\f\b\r\u0012\b\b\u000e\u0012\u0004\b\b(\u000f\u0012\u0004\u0012\u00020\u00100\u000b¢\u0006\u0004\b\u0012\u0010\u0013J\u0019\u0010\u0016\u001a\u00020\u00102\b\u0010\u0015\u001a\u0004\u0018\u00010\u0014H\u0016¢\u0006\u0004\b\u0016\u0010\u0017J\u000f\u0010\u0018\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\u000f\u0010\u001a\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u001a\u0010\u0019J\u001d\u0010\u001e\u001a\u00020\u00102\f\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u001c0\u001bH\u0002¢\u0006\u0004\b\u001e\u0010\u001fJ\u0017\u0010\"\u001a\u00020\u00102\u0006\u0010!\u001a\u00020 H\u0002¢\u0006\u0004\b\"\u0010#R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010$R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b%\u0010&R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b'\u0010(R\u001a\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001e\u0010)R1\u0010\u0011\u001a\u001f\u0012\u0015\u0012\u0013\u0018\u00010\f¢\u0006\f\b\r\u0012\b\b\u000e\u0012\u0004\b\b(\u000f\u0012\u0004\u0012\u00020\u00100\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\"\u0010*R\u001a\u0010.\u001a\b\u0012\u0004\u0012\u00020 0+8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b,\u0010-R \u00104\u001a\b\u0012\u0004\u0012\u00020 0/8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b0\u00101\u001a\u0004\b2\u00103¨\u00065"}, m122960d2 = {"Lfv2/e;", "Lfv2/c;", "Ly40/k;", "primer", "Ltz2/v;", "tracking", "La03/j;", "mutationsViewModel", "Lkotlin/Function0;", "Lmd0/u40;", "contextInputProvider", "Lkotlin/Function1;", "", "Lkotlin/ParameterName;", "name", GrowthMobileProviderImpl.MESSAGE, "", "emitToastSignal", "<init>", "(Ly40/k;Ltz2/v;La03/j;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;)V", "Lke/l;", "analytics", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lke/l;)V", "execute", "()V", "resetState", "Luz2/d$c;", "Le80/n$b;", "result", "d", "(Luz2/d$c;)V", "Lfv2/f;", "payload", "e", "(Lfv2/f;)V", "Ly40/k;", "b", "Ltz2/v;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "La03/j;", "Lkotlin/jvm/functions/Function0;", "Lkotlin/jvm/functions/Function1;", "Law3/e0;", PhoneLaunchActivity.TAG, "Law3/e0;", "_uiState", "Law3/s0;", "g", "Law3/s0;", "getUiState", "()Law3/s0;", "uiState", "trips_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: fv2.e */
/* loaded from: classes2.dex */
public final class C28091e implements InterfaceC28089c {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final TripsSelectPackagePrimer primer;

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC74590v tracking;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public final C0083j mutationsViewModel;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final Function0<ContextInput> contextInputProvider;

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public final Function1<String, Unit> emitToastSignal;

    /* renamed from: f, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC5597e0<InterfaceC28092f> _uiState;

    /* renamed from: g, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC5625s0<InterfaceC28092f> uiState;

    /* JADX WARN: Multi-variable type inference failed */
    public C28091e(@NotNull TripsSelectPackagePrimer primer, @NotNull InterfaceC74590v tracking, @NotNull C0083j mutationsViewModel, @NotNull Function0<ContextInput> contextInputProvider, @NotNull Function1<? super String, Unit> emitToastSignal) {
        Intrinsics.checkNotNullParameter(primer, "primer");
        Intrinsics.checkNotNullParameter(tracking, "tracking");
        Intrinsics.checkNotNullParameter(mutationsViewModel, "mutationsViewModel");
        Intrinsics.checkNotNullParameter(contextInputProvider, "contextInputProvider");
        Intrinsics.checkNotNullParameter(emitToastSignal, "emitToastSignal");
        this.primer = primer;
        this.tracking = tracking;
        this.mutationsViewModel = mutationsViewModel;
        this.contextInputProvider = contextInputProvider;
        this.emitToastSignal = emitToastSignal;
        InterfaceC5597e0<InterfaceC28092f> interfaceC5597e0M25784a = C5629u0.m25784a(InterfaceC28092f.b.f104178a);
        this._uiState = interfaceC5597e0M25784a;
        this.uiState = C5608k.m25678b(interfaceC5597e0M25784a);
    }

    /* renamed from: c */
    public static final Unit m83638c(C28091e c28091e, AbstractC76863d result) {
        Intrinsics.checkNotNullParameter(result, "result");
        if (result instanceof AbstractC76863d.Error) {
            c28091e.m83640e(InterfaceC28092f.a.f104177a);
            c28091e.emitToastSignal.invoke(null);
        } else if (result instanceof AbstractC76863d.Loading) {
            c28091e.m83640e(InterfaceC28092f.c.f104179a);
        } else {
            if (!(result instanceof AbstractC76863d.Success)) {
                throw new NoWhenBranchMatchedException();
            }
            c28091e.m83639d((AbstractC76863d.Success) result);
        }
        return Unit.f159932a;
    }

    @Override // fv2.InterfaceC28089c
    /* renamed from: a */
    public void mo83636a(ClientSideAnalytics analytics) {
        C68042r.m213549l(this.tracking, analytics);
    }

    /* renamed from: d */
    public final void m83639d(AbstractC76863d.Success<SharedUIAndroid_SelectPackageMutation.Data> result) {
        SearchContextCreatedResponse searchContextCreatedResponseM83633f = C28088b.m83633f(result);
        uq4 target = searchContextCreatedResponseM83633f != null ? searchContextCreatedResponseM83633f.getTarget() : null;
        SearchContextCreatedResponse searchContextCreatedResponseM83633f2 = C28088b.m83633f(result);
        String redirectUrl = searchContextCreatedResponseM83633f2 != null ? searchContextCreatedResponseM83633f2.getRedirectUrl() : null;
        if (C28088b.m83633f(result) != null && target != null && redirectUrl != null) {
            m83640e(new InterfaceC28092f.Success(redirectUrl, target));
        } else {
            m83640e(InterfaceC28092f.a.f104177a);
            this.emitToastSignal.invoke(C28088b.m83634g(result));
        }
    }

    /* renamed from: e */
    public final void m83640e(InterfaceC28092f payload) {
        this._uiState.setValue(payload);
    }

    @Override // vu2.InterfaceC78415a
    public void execute() {
        C0083j.m233s3(this.mutationsViewModel, new SharedUIAndroid_SelectPackageMutation(this.contextInputProvider.invoke(), this.primer.getSessionId(), this.primer.getPackageOfferId()), null, new Function1() { // from class: fv2.d
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return C28091e.m83638c(this.f104169d, (AbstractC76863d) obj);
            }
        }, 2, null);
    }

    @Override // fv2.InterfaceC28089c
    @NotNull
    public InterfaceC5625s0<InterfaceC28092f> getUiState() {
        return this.uiState;
    }

    @Override // fv2.InterfaceC28089c
    public void resetState() {
        m83640e(InterfaceC28092f.b.f104178a);
    }
}
