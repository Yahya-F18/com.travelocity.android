package i82;

import a03.C0083j;
import androidx.view.AbstractC4086d1;
import androidx.view.C4095g1;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.cars.utils.ReqResponseLog;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import md0.ContextInput;
import md0.IdentityClientContextInput;
import org.jetbrains.annotations.NotNull;
import p191dw.IdentityAuthenticateByOTPFormResponse;
import t72.C71867l;
import tz2.InterfaceC74589u;
import xv3.AbstractC84087k0;
import xv3.C84060e1;

/* compiled from: ConfirmEmailViewModelFactory.kt */
@Metadata(m122959d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0014\b\u0007\u0018\u00002\u00020\u0001BQ\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0004\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\b\b\u0002\u0010\r\u001a\u00020\f\u0012\u0006\u0010\u000f\u001a\u00020\u000e\u0012\u0006\u0010\u0011\u001a\u00020\u0010¢\u0006\u0004\b\u0012\u0010\u0013J'\u0010\u0018\u001a\u00028\u0000\"\b\b\u0000\u0010\u0015*\u00020\u00142\f\u0010\u0017\u001a\b\u0012\u0004\u0012\u00028\u00000\u0016H\u0016¢\u0006\u0004\b\u0018\u0010\u0019R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001a\u0010\u001bR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001c\u0010\u001dR\u0014\u0010\u0006\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001e\u0010\u001dR\u0014\u0010\u0007\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001f\u0010\u001dR\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b \u0010!R\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\"\u0010#R\u0014\u0010\r\u001a\u00020\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b$\u0010%R\u0014\u0010\u000f\u001a\u00020\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b&\u0010'R\u0014\u0010\u0011\u001a\u00020\u00108\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b(\u0010)¨\u0006*"}, m122960d2 = {"Li82/m1;", "Landroidx/lifecycle/g1$c;", "Ldw/t1;", ReqResponseLog.KEY_RESPONSE, "La03/j;", "sendCodeMutationViewModel", "verifyOTPMutationViewModel", "resendOTPMutationViewModel", "Lmd0/u40;", "contextInput", "Lmd0/rj1;", "identityClientContextInput", "Lxv3/k0;", "dispatcher", "Lt72/l;", "atoProcessor", "Ltz2/u;", "telemetry", "<init>", "(Ldw/t1;La03/j;La03/j;La03/j;Lmd0/u40;Lmd0/rj1;Lxv3/k0;Lt72/l;Ltz2/u;)V", "Landroidx/lifecycle/d1;", "T", "Ljava/lang/Class;", "modelClass", "create", "(Ljava/lang/Class;)Landroidx/lifecycle/d1;", "b", "Ldw/t1;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "La03/j;", "d", "e", PhoneLaunchActivity.TAG, "Lmd0/u40;", "g", "Lmd0/rj1;", "h", "Lxv3/k0;", "i", "Lt72/l;", "j", "Ltz2/u;", "identity_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: i82.m1 */
/* loaded from: classes19.dex */
public final class C33885m1 implements C4095g1.c {

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final IdentityAuthenticateByOTPFormResponse response;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public final C0083j sendCodeMutationViewModel;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final C0083j verifyOTPMutationViewModel;

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public final C0083j resendOTPMutationViewModel;

    /* renamed from: f, reason: from kotlin metadata */
    @NotNull
    public final ContextInput contextInput;

    /* renamed from: g, reason: from kotlin metadata */
    @NotNull
    public final IdentityClientContextInput identityClientContextInput;

    /* renamed from: h, reason: from kotlin metadata */
    @NotNull
    public final AbstractC84087k0 dispatcher;

    /* renamed from: i, reason: from kotlin metadata */
    @NotNull
    public final C71867l atoProcessor;

    /* renamed from: j, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC74589u telemetry;

    public C33885m1(@NotNull IdentityAuthenticateByOTPFormResponse response, @NotNull C0083j sendCodeMutationViewModel, @NotNull C0083j verifyOTPMutationViewModel, @NotNull C0083j resendOTPMutationViewModel, @NotNull ContextInput contextInput, @NotNull IdentityClientContextInput identityClientContextInput, @NotNull AbstractC84087k0 dispatcher, @NotNull C71867l atoProcessor, @NotNull InterfaceC74589u telemetry) {
        Intrinsics.checkNotNullParameter(response, "response");
        Intrinsics.checkNotNullParameter(sendCodeMutationViewModel, "sendCodeMutationViewModel");
        Intrinsics.checkNotNullParameter(verifyOTPMutationViewModel, "verifyOTPMutationViewModel");
        Intrinsics.checkNotNullParameter(resendOTPMutationViewModel, "resendOTPMutationViewModel");
        Intrinsics.checkNotNullParameter(contextInput, "contextInput");
        Intrinsics.checkNotNullParameter(identityClientContextInput, "identityClientContextInput");
        Intrinsics.checkNotNullParameter(dispatcher, "dispatcher");
        Intrinsics.checkNotNullParameter(atoProcessor, "atoProcessor");
        Intrinsics.checkNotNullParameter(telemetry, "telemetry");
        this.response = response;
        this.sendCodeMutationViewModel = sendCodeMutationViewModel;
        this.verifyOTPMutationViewModel = verifyOTPMutationViewModel;
        this.resendOTPMutationViewModel = resendOTPMutationViewModel;
        this.contextInput = contextInput;
        this.identityClientContextInput = identityClientContextInput;
        this.dispatcher = dispatcher;
        this.atoProcessor = atoProcessor;
        this.telemetry = telemetry;
    }

    @Override // androidx.view.C4095g1.c
    @NotNull
    public <T extends AbstractC4086d1> T create(@NotNull Class<T> modelClass) {
        Intrinsics.checkNotNullParameter(modelClass, "modelClass");
        if (modelClass.isAssignableFrom(C33882l1.class)) {
            return new C33882l1(this.response, this.sendCodeMutationViewModel, this.verifyOTPMutationViewModel, this.resendOTPMutationViewModel, this.contextInput, this.identityClientContextInput, this.dispatcher, this.atoProcessor, this.telemetry);
        }
        throw new IllegalArgumentException("Unknown ViewModel class");
    }

    public /* synthetic */ C33885m1(IdentityAuthenticateByOTPFormResponse identityAuthenticateByOTPFormResponse, C0083j c0083j, C0083j c0083j2, C0083j c0083j3, ContextInput contextInput, IdentityClientContextInput identityClientContextInput, AbstractC84087k0 abstractC84087k0, C71867l c71867l, InterfaceC74589u interfaceC74589u, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this(identityAuthenticateByOTPFormResponse, c0083j, c0083j2, c0083j3, contextInput, identityClientContextInput, (i14 & 64) != 0 ? C84060e1.m264495b() : abstractC84087k0, c71867l, interfaceC74589u);
    }
}
