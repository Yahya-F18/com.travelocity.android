package nn1;

import a03.C0083j;
import androidx.view.C4095g1;
import aw3.C5608k;
import aw3.C5629u0;
import aw3.InterfaceC5597e0;
import aw3.InterfaceC5625s0;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.cars.utils.NetworkExceptions;
import com.expedia.cars.utils.ReqResponseLog;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.p063eg.shareduicomponents.checkout.common.ModuleUpdateFailureEvent;
import com.p063eg.shareduicomponents.checkout.common.ModuleUpdateInitiatedEvent;
import com.p063eg.shareduicomponents.checkout.common.ModuleUpdateSuccessEvent;
import hz2.C33416e;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import jm1.C37252m;
import jm1.C37256n;
import jm1.C37276t1;
import jm1.C37281v0;
import jm1.C37288x1;
import jm1.EnumC37216d;
import jm1.EnumC37258n1;
import jm1.ServerSideSignalPayload;
import jm1.UpdateSignalPayload;
import kotlin.C53513x2;
import kotlin.InterfaceC53449i1;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.C41063f;
import kotlin.collections.C41064g;
import kotlin.collections.C41076s;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import md0.ContextInput;
import md0.xx1;
import org.jetbrains.annotations.NotNull;
import p320ii.OneKeyCashBurnToggleMutation;
import p320ii.OneKeyCheckoutBurnQuery;
import p692w4.AbstractC78835a;
import p692w4.C78837c;
import rn1.LoyaltyBurnUiState;
import rz2.C66892f0;
import tz2.InterfaceC74589u;
import uz2.AbstractC76863d;
import uz2.EGError;
import vj0.InterfaceC77835d;

/* compiled from: LoyaltyBurnViewModel.kt */
@Metadata(m122959d1 = {"\u0000\u0092\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010 \n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\t\n\u0002\b\u0006\b\u0007\u0018\u0000 X2\u00020\u0001:\u0001YB\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0015\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\u000b\u0010\fJ\u0015\u0010\u000f\u001a\u00020\n2\u0006\u0010\u000e\u001a\u00020\r¢\u0006\u0004\b\u000f\u0010\u0010JY\u0010\u001e\u001a\u00020\n2\u0006\u0010\u0011\u001a\u00020\r2\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0019\u001a\u00020\u00182\f\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\n0\u001a2\u0012\u0010\u001d\u001a\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\n0\u001cH\u0000¢\u0006\u0004\b\u001e\u0010\u001fJ!\u0010#\u001a\u00020\n2\u0006\u0010!\u001a\u00020 2\b\u0010\"\u001a\u0004\u0018\u00010\u0014H\u0016¢\u0006\u0004\b#\u0010$JY\u0010%\u001a\u00020\n2\u0006\u0010\u0011\u001a\u00020\r2\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0019\u001a\u00020\u00182\f\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\n0\u001a2\u0012\u0010\u001d\u001a\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\n0\u001cH\u0002¢\u0006\u0004\b%\u0010\u001fJ\u0017\u0010&\u001a\u00020\n2\u0006\u0010\u0003\u001a\u00020\u0002H\u0002¢\u0006\u0004\b&\u0010'J=\u0010+\u001a\u00020\n2\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u0017\u001a\u00020\u00162\f\u0010)\u001a\b\u0012\u0004\u0012\u00020\u00140(2\u0006\u0010*\u001a\u00020\u0014H\u0002¢\u0006\u0004\b+\u0010,J'\u0010-\u001a\u00020\n2\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0019\u001a\u00020\u0018H\u0002¢\u0006\u0004\b-\u0010.J'\u0010/\u001a\u00020\n2\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0019\u001a\u00020\u0018H\u0002¢\u0006\u0004\b/\u0010.J\u001f\u00103\u001a\u0002022\u0006\u00100\u001a\u00020\u00122\u0006\u00101\u001a\u00020\u0014H\u0002¢\u0006\u0004\b3\u00104J\u0017\u00105\u001a\u00020\u00142\u0006\u0010\u0011\u001a\u00020\rH\u0002¢\u0006\u0004\b5\u00106R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b7\u00108R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b9\u0010:R\u001c\u0010>\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\b0;8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b<\u0010=R\u001f\u0010D\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\b0?8\u0006¢\u0006\f\n\u0004\b@\u0010A\u001a\u0004\bB\u0010CR\u001a\u0010G\u001a\b\u0012\u0004\u0012\u00020E0;8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bF\u0010=R \u0010J\u001a\b\u0012\u0004\u0012\u00020E0?8\u0000X\u0080\u0004¢\u0006\f\n\u0004\bH\u0010A\u001a\u0004\bI\u0010CR\u0016\u0010M\u001a\u00020\r8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bK\u0010LR\u001d\u0010S\u001a\b\u0012\u0004\u0012\u00020\r0N8\u0006¢\u0006\f\n\u0004\bO\u0010P\u001a\u0004\bQ\u0010RR\u0016\u0010W\u001a\u00020T8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bU\u0010V¨\u0006Z"}, m122960d2 = {"Lnn1/s0;", "Lnn1/a;", "Lvj0/d;", "signalProvider", "La03/j;", "sharedUIMutationViewModel", "<init>", "(Lvj0/d;La03/j;)V", "Lii/b$h;", ReqResponseLog.KEY_RESPONSE, "", "v3", "(Lii/b$h;)V", "", "isApplied", "G3", "(Z)V", "isLoyaltyBurnApplied", "Lmd0/u40;", "contextInput", "", "checkoutSessionId", "Lmd0/xx1;", "lineOfBusinessDomain", "Ltz2/u;", "telemetryProvider", "Lkotlin/Function0;", "networkException", "Lkotlin/Function1;", "toggleCentreLoadingSpinner", "H3", "(ZLmd0/u40;Ljava/lang/String;Lmd0/xx1;Ltz2/u;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;)V", "Ljm1/d;", "signal", "moduleMessage", "o3", "(Ljm1/d;Ljava/lang/String;)V", "z3", "F3", "(Lvj0/d;)V", "", "errors", "reason", "C3", "(Ljava/lang/String;Ltz2/u;Lmd0/xx1;Ljava/util/List;Ljava/lang/String;)V", "D3", "(Ljava/lang/String;Lmd0/xx1;Ltz2/u;)V", "E3", "context", "sessionId", "Lii/a;", "u3", "(Lmd0/u40;Ljava/lang/String;)Lii/a;", "w3", "(Z)Ljava/lang/String;", "d", "Lvj0/d;", "e", "La03/j;", "Law3/e0;", PhoneLaunchActivity.TAG, "Law3/e0;", "_oneKeyCheckoutBurnState", "Law3/s0;", "g", "Law3/s0;", "y3", "()Law3/s0;", "oneKeyCheckoutBurn", "Lrn1/a;", "h", "_loyaltyBurnUiState", "i", "x3", "loyaltyBurnUiState", "j", "Z", "areLoyaltyPointsApplied", "Ln0/i1;", "k", "Ln0/i1;", "B3", "()Ln0/i1;", "isLoyaltyBurnToggledOn", "", "l", "J", "moduleUpdateStartTime", "m", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "checkout_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: nn1.s0 */
/* loaded from: classes18.dex */
public final class C55612s0 extends AbstractC55554a {

    /* renamed from: m, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* renamed from: n */
    public static final int f220318n = 8;

    /* renamed from: o */
    @NotNull
    public static final C4095g1.c f220319o;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC77835d signalProvider;

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public final C0083j sharedUIMutationViewModel;

    /* renamed from: f, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC5597e0<OneKeyCheckoutBurnQuery.OneKeyCheckoutBurn> _oneKeyCheckoutBurnState;

    /* renamed from: g, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC5625s0<OneKeyCheckoutBurnQuery.OneKeyCheckoutBurn> oneKeyCheckoutBurn;

    /* renamed from: h, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC5597e0<LoyaltyBurnUiState> _loyaltyBurnUiState;

    /* renamed from: i, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC5625s0<LoyaltyBurnUiState> loyaltyBurnUiState;

    /* renamed from: j, reason: from kotlin metadata */
    public boolean areLoyaltyPointsApplied;

    /* renamed from: k, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC53449i1<Boolean> isLoyaltyBurnToggledOn;

    /* renamed from: l, reason: from kotlin metadata */
    public long moduleUpdateStartTime;

    /* compiled from: LoyaltyBurnViewModel.kt */
    @Metadata(m122959d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\b¨\u0006\t"}, m122960d2 = {"Lnn1/s0$a;", "", "<init>", "()V", "Landroidx/lifecycle/g1$c;", "Factory", "Landroidx/lifecycle/g1$c;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Landroidx/lifecycle/g1$c;", "checkout_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: nn1.s0$a, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        /* renamed from: a */
        public final C4095g1.c m173508a() {
            return C55612s0.f220319o;
        }

        public Companion() {
        }
    }

    static {
        C78837c c78837c = new C78837c();
        c78837c.m247559a(Reflection.m123839c(C55612s0.class), new Function1() { // from class: nn1.r0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return C55612s0.m173493s3((AbstractC78835a) obj);
            }
        });
        f220319o = c78837c.m247560b();
    }

    public C55612s0(@NotNull InterfaceC77835d signalProvider, @NotNull C0083j sharedUIMutationViewModel) {
        Intrinsics.checkNotNullParameter(signalProvider, "signalProvider");
        Intrinsics.checkNotNullParameter(sharedUIMutationViewModel, "sharedUIMutationViewModel");
        this.signalProvider = signalProvider;
        this.sharedUIMutationViewModel = sharedUIMutationViewModel;
        InterfaceC5597e0<OneKeyCheckoutBurnQuery.OneKeyCheckoutBurn> interfaceC5597e0M25784a = C5629u0.m25784a(null);
        this._oneKeyCheckoutBurnState = interfaceC5597e0M25784a;
        this.oneKeyCheckoutBurn = C5608k.m25678b(interfaceC5597e0M25784a);
        InterfaceC5597e0<LoyaltyBurnUiState> interfaceC5597e0M25784a2 = C5629u0.m25784a(new LoyaltyBurnUiState(false, 1, null));
        this._loyaltyBurnUiState = interfaceC5597e0M25784a2;
        this.loyaltyBurnUiState = C5608k.m25678b(interfaceC5597e0M25784a2);
        this.isLoyaltyBurnToggledOn = C53513x2.m167685f(Boolean.FALSE, null, 2, null);
    }

    /* renamed from: A3 */
    public static final Unit m173490A3(Function1 function1, C55612s0 c55612s0, boolean z14, String str, InterfaceC74589u interfaceC74589u, xx1 xx1Var, Function0 function0, AbstractC76863d it) {
        List<String> listM123527n;
        EGError eGError;
        Intrinsics.checkNotNullParameter(it, "it");
        String message = null;
        if (it instanceof AbstractC76863d.Error) {
            function1.invoke(Boolean.FALSE);
            InterfaceC5597e0<LoyaltyBurnUiState> interfaceC5597e0 = c55612s0._loyaltyBurnUiState;
            interfaceC5597e0.mo25601h(interfaceC5597e0.getValue().m206034a(false));
            c55612s0.mo173311o3(EnumC37216d.f143033s, c55612s0.m173504w3(z14));
            AbstractC76863d.Error error = (AbstractC76863d.Error) it;
            List<EGError> listM240754c = error.m240754c();
            if (listM240754c != null) {
                List<EGError> list = listM240754c;
                listM123527n = new ArrayList<>(C41064g.m123540y(list, 10));
                Iterator<T> it4 = list.iterator();
                while (it4.hasNext()) {
                    listM123527n.add(((EGError) it4.next()).getMessage());
                }
            } else {
                listM123527n = C41063f.m123527n();
            }
            List<String> list2 = listM123527n;
            String message2 = error.getThrowable().getMessage();
            if (message2 == null) {
                message2 = "unknown_error";
            }
            c55612s0.m173496C3(str, interfaceC74589u, xx1Var, list2, message2);
            InterfaceC77835d interfaceC77835d = c55612s0.signalProvider;
            EnumC37258n1 enumC37258n1 = EnumC37258n1.f143139d;
            Throwable throwable = error.getThrowable();
            List<EGError> listM240754c2 = error.m240754c();
            if (listM240754c2 != null && (eGError = (EGError) CollectionsKt.firstOrNull(listM240754c2)) != null) {
                message = eGError.getMessage();
            }
            interfaceC77835d.publish(new C37281v0("loyalty_burn", new UpdateSignalPayload(null, enumC37258n1, message, throwable, null, "Uninitialized", 17, null)));
            if (Intrinsics.m123810e(error.getThrowable().getClass().getSimpleName(), NetworkExceptions.APOLLO_NO_NETWORK_HTTP_EXCEPTION) || Intrinsics.m123810e(error.getThrowable().getClass().getSimpleName(), NetworkExceptions.UNKNOWN_HOST_EXCEPTION)) {
                function0.invoke();
            }
        } else if (it instanceof AbstractC76863d.Loading) {
            function1.invoke(Boolean.TRUE);
        } else {
            if (!(it instanceof AbstractC76863d.Success)) {
                throw new NoWhenBranchMatchedException();
            }
            InterfaceC5597e0<LoyaltyBurnUiState> interfaceC5597e02 = c55612s0._loyaltyBurnUiState;
            interfaceC5597e02.mo25601h(interfaceC5597e02.getValue().m206034a(false));
            function1.invoke(Boolean.FALSE);
            AbstractC76863d.Success success = (AbstractC76863d.Success) it;
            if (((OneKeyCashBurnToggleMutation.Data) success.mo240752a()).getOneKeyCashBurnToggle().getSuccess()) {
                c55612s0.areLoyaltyPointsApplied = z14;
                c55612s0.mo173311o3(EnumC37216d.f143029o, null);
                c55612s0.m173498E3(str, xx1Var, interfaceC74589u);
            } else {
                c55612s0.mo173311o3(EnumC37216d.f143033s, c55612s0.m173504w3(z14));
                c55612s0.m173496C3(str, interfaceC74589u, xx1Var, C41063f.m123527n(), "Mutation Response is" + ((OneKeyCashBurnToggleMutation.Data) success.mo240752a()).getOneKeyCashBurnToggle().getSuccess());
            }
        }
        return Unit.f159932a;
    }

    /* renamed from: s3 */
    public static final C55612s0 m173493s3(AbstractC78835a initializer) {
        Intrinsics.checkNotNullParameter(initializer, "$this$initializer");
        return new C55612s0(C33416e.f126056a.m99023f(), C66892f0.m209686k());
    }

    @NotNull
    /* renamed from: B3 */
    public final InterfaceC53449i1<Boolean> m173495B3() {
        return this.isLoyaltyBurnToggledOn;
    }

    /* renamed from: C3 */
    public final void m173496C3(String checkoutSessionId, InterfaceC74589u telemetryProvider, xx1 lineOfBusinessDomain, List<String> errors, String reason) {
        C37256n.m111425c(C37256n.f143137a, telemetryProvider, new ModuleUpdateFailureEvent("loyalty_burn", null, null, checkoutSessionId, lineOfBusinessDomain, errors, reason, null, 134, null), null, 4, null);
    }

    /* renamed from: D3 */
    public final void m173497D3(String checkoutSessionId, xx1 lineOfBusinessDomain, InterfaceC74589u telemetryProvider) {
        this.moduleUpdateStartTime = System.currentTimeMillis();
        C37256n.f143137a.m111428d(telemetryProvider, new ModuleUpdateInitiatedEvent("loyalty_burn", null, null, checkoutSessionId, lineOfBusinessDomain, null, null, 102, null));
    }

    /* renamed from: E3 */
    public final void m173498E3(String checkoutSessionId, xx1 lineOfBusinessDomain, InterfaceC74589u telemetryProvider) {
        C37256n.f143137a.m111428d(telemetryProvider, new ModuleUpdateSuccessEvent("loyalty_burn", null, null, checkoutSessionId, lineOfBusinessDomain, System.currentTimeMillis() - this.moduleUpdateStartTime, null, 70, null));
        C37288x1.m111477a(this.signalProvider, "loyalty_burn", new UpdateSignalPayload(null, EnumC37258n1.f143139d, null, null, null, "Uninitialized", 29, null));
    }

    /* renamed from: F3 */
    public final void m173499F3(InterfaceC77835d signalProvider) {
        signalProvider.publish(new C37252m("loyalty_burn", null, 2, null));
    }

    /* renamed from: G3 */
    public final void m173500G3(boolean isApplied) {
        this.areLoyaltyPointsApplied = isApplied;
    }

    /* renamed from: H3 */
    public final void m173501H3(boolean isLoyaltyBurnApplied, @NotNull ContextInput contextInput, @NotNull String checkoutSessionId, @NotNull xx1 lineOfBusinessDomain, @NotNull InterfaceC74589u telemetryProvider, @NotNull Function0<Unit> networkException, @NotNull Function1<? super Boolean, Unit> toggleCentreLoadingSpinner) {
        Intrinsics.checkNotNullParameter(contextInput, "contextInput");
        Intrinsics.checkNotNullParameter(checkoutSessionId, "checkoutSessionId");
        Intrinsics.checkNotNullParameter(lineOfBusinessDomain, "lineOfBusinessDomain");
        Intrinsics.checkNotNullParameter(telemetryProvider, "telemetryProvider");
        Intrinsics.checkNotNullParameter(networkException, "networkException");
        Intrinsics.checkNotNullParameter(toggleCentreLoadingSpinner, "toggleCentreLoadingSpinner");
        if (isLoyaltyBurnApplied == this.areLoyaltyPointsApplied) {
            return;
        }
        m173497D3(checkoutSessionId, lineOfBusinessDomain, telemetryProvider);
        m173499F3(this.signalProvider);
        m173507z3(isLoyaltyBurnApplied, contextInput, checkoutSessionId, lineOfBusinessDomain, telemetryProvider, networkException, toggleCentreLoadingSpinner);
    }

    @Override // nn1.AbstractC55554a
    /* renamed from: o3 */
    public void mo173311o3(@NotNull EnumC37216d signal, String moduleMessage) {
        Intrinsics.checkNotNullParameter(signal, "signal");
        this.signalProvider.publish(new C37276t1("LOYALTY_BURN_MODULE", new ServerSideSignalPayload(signal, C41076s.m123584f(TuplesKt.m122991a("optionalModuleMessage", moduleMessage)))));
    }

    /* renamed from: u3 */
    public final OneKeyCashBurnToggleMutation m173502u3(ContextInput context, String sessionId) {
        return new OneKeyCashBurnToggleMutation(context, sessionId, null, 4, null);
    }

    /* renamed from: v3 */
    public final void m173503v3(@NotNull OneKeyCheckoutBurnQuery.OneKeyCheckoutBurn response) {
        Intrinsics.checkNotNullParameter(response, "response");
        this._oneKeyCheckoutBurnState.setValue(response);
    }

    /* renamed from: w3 */
    public final String m173504w3(boolean isLoyaltyBurnApplied) {
        return isLoyaltyBurnApplied ? "OKC_ADD_FAILED_MESSAGE" : "OKC_REMOVAL_FAILED_MESSAGE";
    }

    @NotNull
    /* renamed from: x3 */
    public final InterfaceC5625s0<LoyaltyBurnUiState> m173505x3() {
        return this.loyaltyBurnUiState;
    }

    @NotNull
    /* renamed from: y3 */
    public final InterfaceC5625s0<OneKeyCheckoutBurnQuery.OneKeyCheckoutBurn> m173506y3() {
        return this.oneKeyCheckoutBurn;
    }

    /* renamed from: z3 */
    public final void m173507z3(final boolean isLoyaltyBurnApplied, ContextInput contextInput, final String checkoutSessionId, final xx1 lineOfBusinessDomain, final InterfaceC74589u telemetryProvider, final Function0<Unit> networkException, final Function1<? super Boolean, Unit> toggleCentreLoadingSpinner) {
        InterfaceC5597e0<LoyaltyBurnUiState> interfaceC5597e0 = this._loyaltyBurnUiState;
        interfaceC5597e0.mo25601h(interfaceC5597e0.getValue().m206034a(true));
        C0083j.m233s3(this.sharedUIMutationViewModel, m173502u3(contextInput, checkoutSessionId), null, new Function1() { // from class: nn1.q0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return C55612s0.m173490A3(toggleCentreLoadingSpinner, this, isLoyaltyBurnApplied, checkoutSessionId, telemetryProvider, lineOfBusinessDomain, networkException, (AbstractC76863d) obj);
            }
        }, 2, null);
    }
}
