package b82;

import aw3.C5629u0;
import aw3.InterfaceC5597e0;
import aw3.InterfaceC5625s0;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.ConditionArgument;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import md0.kl0;
import org.jetbrains.annotations.NotNull;
import p251fw.IdentityBasicCheckBoxFragment;
import p251fw.LoginAnalyticsInteractionEvent;
import p689w1.EnumC78664a;

/* compiled from: CheckBoxProviderImpl.kt */
@Metadata(m122959d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\b\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\b\u0010\tJ\u0011\u0010\n\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\n\u0010\tJ\u000f\u0010\u000b\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000b\u0010\tJ\u0011\u0010\r\u001a\u0004\u0018\u00010\fH\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0010\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0012\u0010\u0013J\u0015\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u000f0\u0014H\u0016¢\u0006\u0004\b\u0015\u0010\u0016J\u0017\u0010\u0019\u001a\u00020\u00112\u0006\u0010\u0018\u001a\u00020\u0017H\u0016¢\u0006\u0004\b\u0019\u0010\u001aJ\u000f\u0010\u001b\u001a\u00020\u0017H\u0016¢\u0006\u0004\b\u001b\u0010\u001cR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u001dR\u001a\u0010 \u001a\b\u0012\u0004\u0012\u00020\u000f0\u001e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u0010\u001f¨\u0006!"}, m122960d2 = {"Lb82/g;", "Lb82/f;", "", ConditionArgument.JSON_PROPERTY_IDENTIFIER, "Lfw/h1;", "identityBasicCheckBoxFragment", "<init>", "(Ljava/lang/String;Lfw/h1;)V", "b", "()Ljava/lang/String;", "description", PhoneLaunchActivity.TAG, "Lfw/v7;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Lfw/v7;", "Lb82/h;", "state", "", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Lb82/h;)V", "Law3/s0;", "e", "()Law3/s0;", "", "enabled", "setEnabled", "(Z)V", "required", "()Z", "Lfw/h1;", "Law3/e0;", "Law3/e0;", "checkboxState", "identity_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: b82.g */
/* loaded from: classes19.dex */
public final class C6192g implements InterfaceC6190f {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final IdentityBasicCheckBoxFragment identityBasicCheckBoxFragment;

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC5597e0<CheckboxState> checkboxState;

    public C6192g(@NotNull String identifier, @NotNull IdentityBasicCheckBoxFragment identityBasicCheckBoxFragment) {
        Intrinsics.checkNotNullParameter(identifier, "identifier");
        Intrinsics.checkNotNullParameter(identityBasicCheckBoxFragment, "identityBasicCheckBoxFragment");
        this.identityBasicCheckBoxFragment = identityBasicCheckBoxFragment;
        this.checkboxState = C5629u0.m25784a(new CheckboxState(identifier, identityBasicCheckBoxFragment.getInput().getIdentityEGDSBasicCheckBoxFragment().getState() == kl0.f194392g ? EnumC78664a.On : EnumC78664a.Off, null, identityBasicCheckBoxFragment.getInput().getIdentityEGDSBasicCheckBoxFragment().getEnabled(), 0, 20, null));
    }

    @Override // b82.InterfaceC6190f
    /* renamed from: a */
    public LoginAnalyticsInteractionEvent mo27362a() {
        IdentityBasicCheckBoxFragment.Analytic analytic;
        IdentityBasicCheckBoxFragment.Analytic analytic2;
        if (this.checkboxState.getValue().getToggleableState() == EnumC78664a.On) {
            List<IdentityBasicCheckBoxFragment.Analytic> listM83901a = this.identityBasicCheckBoxFragment.m83901a();
            if (listM83901a == null || (analytic2 = (IdentityBasicCheckBoxFragment.Analytic) CollectionsKt.firstOrNull(listM83901a)) == null) {
                return null;
            }
            return analytic2.getLoginAnalyticsInteractionEvent();
        }
        List<IdentityBasicCheckBoxFragment.Analytic> listM83901a2 = this.identityBasicCheckBoxFragment.m83901a();
        if (listM83901a2 == null || (analytic = (IdentityBasicCheckBoxFragment.Analytic) CollectionsKt.m123365x0(listM83901a2, 1)) == null) {
            return null;
        }
        return analytic.getLoginAnalyticsInteractionEvent();
    }

    @Override // b82.InterfaceC6190f
    @NotNull
    /* renamed from: b */
    public String mo27363b() {
        return this.identityBasicCheckBoxFragment.getInput().getIdentityEGDSBasicCheckBoxFragment().getLabel().getText();
    }

    @Override // b82.InterfaceC6190f
    /* renamed from: c */
    public void mo27364c(@NotNull CheckboxState state) {
        Intrinsics.checkNotNullParameter(state, "state");
        InterfaceC5597e0<CheckboxState> interfaceC5597e0 = this.checkboxState;
        interfaceC5597e0.setValue(CheckboxState.m27371b(interfaceC5597e0.getValue(), state.getIdentifier(), state.getToggleableState(), state.getToggleableState() == EnumC78664a.On ? null : state.getError(), state.getEnabled(), 0, 16, null));
    }

    @Override // b82.InterfaceC6190f
    public String description() {
        return this.identityBasicCheckBoxFragment.getInput().getIdentityEGDSBasicCheckBoxFragment().getDescription();
    }

    @Override // b82.InterfaceC6190f
    @NotNull
    /* renamed from: e */
    public InterfaceC5625s0<CheckboxState> mo27365e() {
        return this.checkboxState;
    }

    @Override // b82.InterfaceC6190f
    @NotNull
    /* renamed from: f */
    public String mo27366f() {
        String description = this.identityBasicCheckBoxFragment.getInput().getIdentityEGDSBasicCheckBoxFragment().getDescription();
        return description == null ? mo27363b() : description;
    }

    @Override // b82.InterfaceC6190f
    public boolean required() {
        return this.identityBasicCheckBoxFragment.getInput().getIdentityEGDSBasicCheckBoxFragment().getRequired();
    }

    @Override // b82.InterfaceC6190f
    public void setEnabled(boolean enabled) {
        mo27364c(CheckboxState.m27371b(this.checkboxState.getValue(), null, null, null, enabled, 0, 23, null));
    }
}
