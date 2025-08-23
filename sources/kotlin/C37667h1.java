package kotlin;

import a03.C0083j;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.Map;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.C41077t;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import md0.ContextInput;
import md0.ti2;
import org.jetbrains.annotations.NotNull;
import p699wb.OneKeyUniversalOnboardingOperationMutation;
import tz2.AbstractC74587s;
import tz2.C74588t;
import tz2.InterfaceC74589u;
import uz2.AbstractC76863d;

/* compiled from: OneKeyUniversalOnboardingOperationService.kt */
@Metadata(m122959d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010$\n\u0002\b\n\b\u0007\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ5\u0010\u0010\u001a\u00020\r2\u0006\u0010\u000b\u001a\u00020\n2\u000e\b\u0002\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\r0\f2\u000e\b\u0002\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\r0\f¢\u0006\u0004\b\u0010\u0010\u0011J\u001f\u0010\u0014\u001a\u00020\r2\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\u0014\u0010\u0015J#\u0010\u0018\u001a\u00020\r2\u0012\u0010\u0017\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\n0\u0016H\u0002¢\u0006\u0004\b\u0018\u0010\u0019R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001a\u0010\u001bR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001c\u0010\u001dR\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001e\u0010\u001f¨\u0006 "}, m122960d2 = {"Ljo2/h1;", "", "Lmd0/u40;", "context", "La03/j;", "viewModel", "Ltz2/u;", "telemetry", "<init>", "(Lmd0/u40;La03/j;Ltz2/u;)V", "", "onboardingOperation", "Lkotlin/Function0;", "", "onError", "onSuccess", PhoneLaunchActivity.TAG, "(Ljava/lang/String;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;)V", "Lmd0/ti2;", "operationStatus", "e", "(Lmd0/ti2;Ljava/lang/String;)V", "", "data", "d", "(Ljava/util/Map;)V", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lmd0/u40;", "b", "La03/j;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Ltz2/u;", "loyalty_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: jo2.h1 */
/* loaded from: classes2.dex */
public final class C37667h1 {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final ContextInput context;

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final C0083j viewModel;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC74589u telemetry;

    public C37667h1(@NotNull ContextInput context, @NotNull C0083j viewModel, @NotNull InterfaceC74589u telemetry) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        Intrinsics.checkNotNullParameter(telemetry, "telemetry");
        this.context = context;
        this.viewModel = viewModel;
        this.telemetry = telemetry;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: g */
    public static /* synthetic */ void m112696g(C37667h1 c37667h1, String str, Function0 function0, Function0 function02, int i14, Object obj) {
        if ((i14 & 2) != 0) {
            function0 = new Function0() { // from class: jo2.e1
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return C37667h1.m112697h();
                }
            };
        }
        if ((i14 & 4) != 0) {
            function02 = new Function0() { // from class: jo2.f1
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return C37667h1.m112698i();
                }
            };
        }
        c37667h1.m112702f(str, function0, function02);
    }

    /* renamed from: h */
    public static final Unit m112697h() {
        return Unit.f159932a;
    }

    /* renamed from: i */
    public static final Unit m112698i() {
        return Unit.f159932a;
    }

    /* renamed from: j */
    public static final Unit m112699j(Function0 function0, C37667h1 c37667h1, String str, Function0 function02, AbstractC76863d response) {
        OneKeyUniversalOnboardingOperationMutation.OneKeyUniversalOnboardingOperation cVarM248907a;
        ti2 ti2VarM248908a;
        Intrinsics.checkNotNullParameter(response, "response");
        if (response instanceof AbstractC76863d.Error) {
            OneKeyUniversalOnboardingOperationMutation.Data bVar = (OneKeyUniversalOnboardingOperationMutation.Data) ((AbstractC76863d.Error) response).mo240752a();
            if (bVar != null && (cVarM248907a = bVar.getOneKeyUniversalOnboardingOperation()) != null && (ti2VarM248908a = cVarM248907a.getOperationStatus()) != null) {
                c37667h1.m112700d(C41077t.m123594n(TuplesKt.m122991a("onboardingOperation", str), TuplesKt.m122991a("egresult", "error"), TuplesKt.m122991a("operationStatus", ti2VarM248908a.name())));
            }
            function0.invoke();
        } else if (!(response instanceof AbstractC76863d.Loading)) {
            if (!(response instanceof AbstractC76863d.Success)) {
                throw new NoWhenBranchMatchedException();
            }
            ti2 ti2VarM248908a2 = ((OneKeyUniversalOnboardingOperationMutation.Data) ((AbstractC76863d.Success) response).mo240752a()).getOneKeyUniversalOnboardingOperation().getOperationStatus();
            c37667h1.m112701e(ti2VarM248908a2, str);
            if (ti2VarM248908a2 != ti2.f201555h) {
                function02.invoke();
            } else {
                function0.invoke();
            }
        }
        return Unit.f159932a;
    }

    /* renamed from: d */
    public final void m112700d(Map<String, String> data) {
        C74588t.m234663a(this.telemetry, new AbstractC74587s.Error("OneKeyUniversalOnboarding", data.toString(), null, 4, null));
    }

    /* renamed from: e */
    public final void m112701e(ti2 operationStatus, String onboardingOperation) {
        if (operationStatus == ti2.f201555h) {
            m112700d(C41077t.m123594n(TuplesKt.m122991a("onboardingOperation", onboardingOperation), TuplesKt.m122991a("egresult", "success"), TuplesKt.m122991a("operationStatus", operationStatus.name())));
        } else if (operationStatus == ti2.f201554g) {
            m112700d(C41077t.m123594n(TuplesKt.m122991a("onboardingOperation", onboardingOperation), TuplesKt.m122991a("egresult", "success"), TuplesKt.m122991a("operationStatus", operationStatus.name())));
        }
    }

    /* renamed from: f */
    public final void m112702f(@NotNull final String onboardingOperation, @NotNull final Function0<Unit> onError, @NotNull final Function0<Unit> onSuccess) {
        Intrinsics.checkNotNullParameter(onboardingOperation, "onboardingOperation");
        Intrinsics.checkNotNullParameter(onError, "onError");
        Intrinsics.checkNotNullParameter(onSuccess, "onSuccess");
        C0083j.m233s3(this.viewModel, new OneKeyUniversalOnboardingOperationMutation(this.context, onboardingOperation), null, new Function1() { // from class: jo2.g1
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return C37667h1.m112699j(onError, this, onboardingOperation, onSuccess, (AbstractC76863d) obj);
            }
        }, 2, null);
    }
}
