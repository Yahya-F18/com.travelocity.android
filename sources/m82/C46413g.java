package m82;

import a03.C0083j;
import androidx.view.AbstractC4086d1;
import androidx.view.C4095g1;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import md0.ContextInput;
import md0.IdentityClientContextInput;
import org.jetbrains.annotations.NotNull;
import p191dw.IdentityAuthenticateByPasswordFormResponse;
import t72.C71867l;
import tz2.InterfaceC74589u;

/* compiled from: ConfirmPasswordViewModelFactory.kt */
@Metadata(m122959d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0011\b\u0007\u0018\u00002\u00020\u0001BA\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\f\u001a\u00020\n\u0012\u0006\u0010\u000e\u001a\u00020\r¢\u0006\u0004\b\u000f\u0010\u0010J'\u0010\u0015\u001a\u00028\u0000\"\b\b\u0000\u0010\u0012*\u00020\u00112\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00028\u00000\u0013H\u0016¢\u0006\u0004\b\u0015\u0010\u0016R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010\u001aR\u0016\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010\u001cR\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001d\u0010\u001eR\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001f\u0010 R\u0014\u0010\f\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b!\u0010 R\u0014\u0010\u000e\u001a\u00020\r8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\"\u0010#¨\u0006$"}, m122960d2 = {"Lm82/g;", "Landroidx/lifecycle/g1$c;", "Lmd0/u40;", "context", "Lmd0/rj1;", "identityClientContextInput", "Ldw/d2;", "stateResponse", "Lt72/l;", "atoProcessor", "La03/j;", "verifyPasswordMutationViewModel", "sendCodeMutationViewModel", "Ltz2/u;", "telemetry", "<init>", "(Lmd0/u40;Lmd0/rj1;Ldw/d2;Lt72/l;La03/j;La03/j;Ltz2/u;)V", "Landroidx/lifecycle/d1;", "T", "Ljava/lang/Class;", "modelClass", "create", "(Ljava/lang/Class;)Landroidx/lifecycle/d1;", "b", "Lmd0/u40;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Lmd0/rj1;", "d", "Ldw/d2;", "e", "Lt72/l;", PhoneLaunchActivity.TAG, "La03/j;", "g", "h", "Ltz2/u;", "identity_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: m82.g */
/* loaded from: classes19.dex */
public final class C46413g implements C4095g1.c {

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final ContextInput context;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public final IdentityClientContextInput identityClientContextInput;

    /* renamed from: d, reason: from kotlin metadata */
    public final IdentityAuthenticateByPasswordFormResponse stateResponse;

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public final C71867l atoProcessor;

    /* renamed from: f, reason: from kotlin metadata */
    @NotNull
    public final C0083j verifyPasswordMutationViewModel;

    /* renamed from: g, reason: from kotlin metadata */
    @NotNull
    public final C0083j sendCodeMutationViewModel;

    /* renamed from: h, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC74589u telemetry;

    public C46413g(@NotNull ContextInput context, @NotNull IdentityClientContextInput identityClientContextInput, IdentityAuthenticateByPasswordFormResponse identityAuthenticateByPasswordFormResponse, @NotNull C71867l atoProcessor, @NotNull C0083j verifyPasswordMutationViewModel, @NotNull C0083j sendCodeMutationViewModel, @NotNull InterfaceC74589u telemetry) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(identityClientContextInput, "identityClientContextInput");
        Intrinsics.checkNotNullParameter(atoProcessor, "atoProcessor");
        Intrinsics.checkNotNullParameter(verifyPasswordMutationViewModel, "verifyPasswordMutationViewModel");
        Intrinsics.checkNotNullParameter(sendCodeMutationViewModel, "sendCodeMutationViewModel");
        Intrinsics.checkNotNullParameter(telemetry, "telemetry");
        this.context = context;
        this.identityClientContextInput = identityClientContextInput;
        this.stateResponse = identityAuthenticateByPasswordFormResponse;
        this.atoProcessor = atoProcessor;
        this.verifyPasswordMutationViewModel = verifyPasswordMutationViewModel;
        this.sendCodeMutationViewModel = sendCodeMutationViewModel;
        this.telemetry = telemetry;
    }

    @Override // androidx.view.C4095g1.c
    @NotNull
    public <T extends AbstractC4086d1> T create(@NotNull Class<T> modelClass) {
        Intrinsics.checkNotNullParameter(modelClass, "modelClass");
        if (modelClass.isAssignableFrom(C46412f.class)) {
            return new C46412f(this.context, this.identityClientContextInput, this.stateResponse, this.verifyPasswordMutationViewModel, this.sendCodeMutationViewModel, this.atoProcessor, this.telemetry);
        }
        throw new IllegalArgumentException("Unknown ViewModel class");
    }
}
