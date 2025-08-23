package tg3;

import androidx.compose.material.C2749h3;
import androidx.view.C4089e1;
import aw3.C5629u0;
import aw3.InterfaceC5597e0;
import aw3.InterfaceC5606j;
import aw3.InterfaceC5625s0;
import cg3.C8171a;
import com.expedia.bookings.androidcommon.utils.network.EGNetworkStatusProvider;
import com.expedia.bookings.data.tnl.TnLMVTValue;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.bookings.tnl.TnLEvaluator;
import du3.C23268a;
import eg3.C24734a;
import eg3.C24735b;
import gg3.InterfaceC29957b;
import java.util.List;
import kotlin.KotlinNothingValueException;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.C41063f;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import rg3.InterfaceC65414b;
import xv3.AbstractC84087k0;
import xv3.C84086k;
import xv3.InterfaceC84103o0;

/* compiled from: DiscoverTabFragmentViewModelImpl.kt */
@Metadata(m122959d1 = {"\u0000f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u000e\b\u0007\u0018\u00002\u00020\u0001BO\b\u0007\u0012\b\b\u0001\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0001\u0010\u0004\u001a\u00020\u0002\u0012\b\b\u0001\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\n\u001a\u00020\t\u0012\u0006\u0010\f\u001a\u00020\u000b\u0012\u0006\u0010\u000e\u001a\u00020\r\u0012\u0006\u0010\u0010\u001a\u00020\u000f¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010\u0014\u001a\u00020\u0013H\u0016¢\u0006\u0004\b\u0014\u0010\u0015J\u000f\u0010\u0017\u001a\u00020\u0016H\u0016¢\u0006\u0004\b\u0017\u0010\u0018R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010\u001aR\u0014\u0010\u0004\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010\u001aR\u0014\u0010\u0006\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001c\u0010\u001dR\u001a\u0010\b\u001a\u00020\u00078\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b \u0010!R\u0014\u0010\n\u001a\u00020\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\"\u0010#R\u0014\u0010\u0010\u001a\u00020\u000f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b$\u0010%R \u0010+\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020(0'0&8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b)\u0010*R&\u00101\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020(0'0,8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b-\u0010.\u001a\u0004\b/\u00100R\u001a\u00107\u001a\u0002028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b3\u00104\u001a\u0004\b5\u00106R \u0010:\u001a\b\u0012\u0004\u0012\u00020\u00160,8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b8\u0010.\u001a\u0004\b9\u00100R\u001a\u0010=\u001a\b\u0012\u0004\u0012\u00020(0'8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b;\u0010<R\u001a\u0010?\u001a\b\u0012\u0004\u0012\u00020(0'8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b>\u0010<¨\u0006@"}, m122960d2 = {"Ltg3/b;", "Ltg3/a;", "Lrg3/b;", "defaultOrderProvider", "offlineOrderProvider", "Lxv3/k0;", "ioDispatcher", "Lcg3/a;", "trackingProvider", "Lcom/expedia/bookings/androidcommon/utils/network/EGNetworkStatusProvider;", "networkStatusProvider", "Leg3/a;", "discoverTabLoadingSpinnerDisplayController", "Leg3/b;", "discoverTabSnackbarDisplayController", "Lcom/expedia/bookings/tnl/TnLEvaluator;", "tnLEvaluator", "<init>", "(Lrg3/b;Lrg3/b;Lxv3/k0;Lcg3/a;Lcom/expedia/bookings/androidcommon/utils/network/EGNetworkStatusProvider;Leg3/a;Leg3/b;Lcom/expedia/bookings/tnl/TnLEvaluator;)V", "", "onResume", "()V", "", "s3", "()Z", "d", "Lrg3/b;", "e", PhoneLaunchActivity.TAG, "Lxv3/k0;", "g", "Lcg3/a;", "r3", "()Lcg3/a;", "h", "Lcom/expedia/bookings/androidcommon/utils/network/EGNetworkStatusProvider;", "i", "Lcom/expedia/bookings/tnl/TnLEvaluator;", "Law3/e0;", "", "Lgg3/b;", "j", "Law3/e0;", "_listState", "Law3/s0;", "k", "Law3/s0;", "o3", "()Law3/s0;", "listState", "Landroidx/compose/material/h3;", "l", "Landroidx/compose/material/h3;", "p3", "()Landroidx/compose/material/h3;", "snackbarState", "m", "q3", "spinnerVisibleState", "n", "Ljava/util/List;", "offlineArrangement", "o", "defaultArrangement", "discover_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: tg3.b */
/* loaded from: classes6.dex */
public final class C72556b extends AbstractC72555a {

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC65414b defaultOrderProvider;

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC65414b offlineOrderProvider;

    /* renamed from: f, reason: from kotlin metadata */
    @NotNull
    public final AbstractC84087k0 ioDispatcher;

    /* renamed from: g, reason: from kotlin metadata */
    @NotNull
    public final C8171a trackingProvider;

    /* renamed from: h, reason: from kotlin metadata */
    @NotNull
    public final EGNetworkStatusProvider networkStatusProvider;

    /* renamed from: i, reason: from kotlin metadata */
    @NotNull
    public final TnLEvaluator tnLEvaluator;

    /* renamed from: j, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC5597e0<List<InterfaceC29957b>> _listState;

    /* renamed from: k, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC5625s0<List<InterfaceC29957b>> listState;

    /* renamed from: l, reason: from kotlin metadata */
    @NotNull
    public final C2749h3 snackbarState;

    /* renamed from: m, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC5625s0<Boolean> spinnerVisibleState;

    /* renamed from: n, reason: from kotlin metadata */
    @NotNull
    public final List<InterfaceC29957b> offlineArrangement;

    /* renamed from: o, reason: from kotlin metadata */
    @NotNull
    public final List<InterfaceC29957b> defaultArrangement;

    /* compiled from: DiscoverTabFragmentViewModelImpl.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.experiences.discover.viewmodel.DiscoverTabFragmentViewModelImpl$onResume$1", m123675f = "DiscoverTabFragmentViewModelImpl.kt", m123676l = {47}, m123677m = "invokeSuspend")
    /* renamed from: tg3.b$a */
    public static final class a extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f293001d;

        /* compiled from: DiscoverTabFragmentViewModelImpl.kt */
        @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
        /* renamed from: tg3.b$a$a, reason: collision with other inner class name */
        public static final class C90157a<T> implements InterfaceC5606j {

            /* renamed from: d */
            public final /* synthetic */ C72556b f293003d;

            public C90157a(C72556b c72556b) {
                this.f293003d = c72556b;
            }

            /* renamed from: a */
            public final Object m228636a(boolean z14, Continuation<? super Unit> continuation) {
                if (z14) {
                    Object objEmit = this.f293003d._listState.emit(this.f293003d.defaultArrangement, continuation);
                    return objEmit == C23268a.m68194g() ? objEmit : Unit.f159932a;
                }
                if (z14) {
                    return Unit.f159932a;
                }
                Object objEmit2 = this.f293003d._listState.emit(this.f293003d.offlineArrangement, continuation);
                return objEmit2 == C23268a.m68194g() ? objEmit2 : Unit.f159932a;
            }

            @Override // aw3.InterfaceC5606j
            public /* bridge */ /* synthetic */ Object emit(Object obj, Continuation continuation) {
                return m228636a(((Boolean) obj).booleanValue(), continuation);
            }
        }

        public a(Continuation<? super a> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return C72556b.this.new a(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objM68194g = C23268a.m68194g();
            int i14 = this.f293001d;
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                InterfaceC5625s0<Boolean> interfaceC5625s0IsOnline = C72556b.this.networkStatusProvider.isOnline();
                C90157a c90157a = new C90157a(C72556b.this);
                this.f293001d = 1;
                if (interfaceC5625s0IsOnline.collect(c90157a, this) == objM68194g) {
                    return objM68194g;
                }
            } else {
                if (i14 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.m122984b(obj);
            }
            throw new KotlinNothingValueException();
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((a) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    public C72556b(@NotNull InterfaceC65414b defaultOrderProvider, @NotNull InterfaceC65414b offlineOrderProvider, @NotNull AbstractC84087k0 ioDispatcher, @NotNull C8171a trackingProvider, @NotNull EGNetworkStatusProvider networkStatusProvider, @NotNull C24734a discoverTabLoadingSpinnerDisplayController, @NotNull C24735b discoverTabSnackbarDisplayController, @NotNull TnLEvaluator tnLEvaluator) {
        Intrinsics.checkNotNullParameter(defaultOrderProvider, "defaultOrderProvider");
        Intrinsics.checkNotNullParameter(offlineOrderProvider, "offlineOrderProvider");
        Intrinsics.checkNotNullParameter(ioDispatcher, "ioDispatcher");
        Intrinsics.checkNotNullParameter(trackingProvider, "trackingProvider");
        Intrinsics.checkNotNullParameter(networkStatusProvider, "networkStatusProvider");
        Intrinsics.checkNotNullParameter(discoverTabLoadingSpinnerDisplayController, "discoverTabLoadingSpinnerDisplayController");
        Intrinsics.checkNotNullParameter(discoverTabSnackbarDisplayController, "discoverTabSnackbarDisplayController");
        Intrinsics.checkNotNullParameter(tnLEvaluator, "tnLEvaluator");
        this.defaultOrderProvider = defaultOrderProvider;
        this.offlineOrderProvider = offlineOrderProvider;
        this.ioDispatcher = ioDispatcher;
        this.trackingProvider = trackingProvider;
        this.networkStatusProvider = networkStatusProvider;
        this.tnLEvaluator = tnLEvaluator;
        InterfaceC5597e0<List<InterfaceC29957b>> interfaceC5597e0M25784a = C5629u0.m25784a(C41063f.m123527n());
        this._listState = interfaceC5597e0M25784a;
        this.listState = interfaceC5597e0M25784a;
        this.snackbarState = discoverTabSnackbarDisplayController.getHostState();
        this.spinnerVisibleState = discoverTabLoadingSpinnerDisplayController.m73410a();
        this.offlineArrangement = offlineOrderProvider.mo204665a();
        this.defaultArrangement = defaultOrderProvider.mo204665a();
    }

    @Override // tg3.AbstractC72555a
    @NotNull
    /* renamed from: o3 */
    public InterfaceC5625s0<List<InterfaceC29957b>> mo228627o3() {
        return this.listState;
    }

    @Override // tg3.AbstractC72555a
    public void onResume() {
        C84086k.m264625d(C4089e1.m18680a(this), this.ioDispatcher, null, new a(null), 2, null);
    }

    @Override // tg3.AbstractC72555a
    @NotNull
    /* renamed from: p3, reason: from getter */
    public C2749h3 getSnackbarState() {
        return this.snackbarState;
    }

    @Override // tg3.AbstractC72555a
    @NotNull
    /* renamed from: q3 */
    public InterfaceC5625s0<Boolean> mo228629q3() {
        return this.spinnerVisibleState;
    }

    @Override // tg3.AbstractC72555a
    @NotNull
    /* renamed from: r3, reason: from getter */
    public C8171a getTrackingProvider() {
        return this.trackingProvider;
    }

    @Override // tg3.AbstractC72555a
    /* renamed from: s3 */
    public boolean mo228631s3() {
        return this.tnLEvaluator.isVariant(TnLMVTValue.E2EQUALITY_DISCOVER_CHOREOGRAPHY, true);
    }
}
