package b82;

import aw3.C5629u0;
import aw3.InterfaceC5597e0;
import aw3.InterfaceC5625s0;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.ConditionArgument;
import com.expediagroup.p150ui.platform.mojo.protocol.model.LocalStatePropertyMutation;
import ge.EgdsPlainText;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import p191dw.IdentityBasicCheckBox;
import p251fw.LoginAnalyticsInteractionEvent;
import p689w1.EnumC78664a;

/* compiled from: InitialAuthCheckBoxProviderImpl.kt */
@Metadata(m122959d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\n\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\f\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000e\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000e\u0010\rJ\u000f\u0010\u000f\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\rJ\u0011\u0010\u0011\u001a\u0004\u0018\u00010\u0010H\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u0017\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0014\u001a\u00020\u0013H\u0016¢\u0006\u0004\b\u0016\u0010\u0017J\u0015\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00130\u0018H\u0016¢\u0006\u0004\b\u0019\u0010\u001aJ\u000f\u0010\u001c\u001a\u00020\u001bH\u0016¢\u0006\u0004\b\u001c\u0010\u001dJ\u0017\u0010\u001f\u001a\u00020\u00152\u0006\u0010\u001e\u001a\u00020\u001bH\u0016¢\u0006\u0004\b\u001f\u0010 J\u000f\u0010!\u001a\u00020\u001bH\u0016¢\u0006\u0004\b!\u0010\u001dJ\u000f\u0010\"\u001a\u00020\u001bH\u0016¢\u0006\u0004\b\"\u0010\u001dR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010#R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010$R\u001a\u0010'\u001a\b\u0012\u0004\u0012\u00020\u00130%8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010&¨\u0006("}, m122960d2 = {"Lb82/v;", "Lb82/e0;", "", ConditionArgument.JSON_PROPERTY_IDENTIFIER, "Ldw/o2;", "identityBasicCheckBoxFragment", "", LocalStatePropertyMutation.JSON_PROPERTY_INDEX, "<init>", "(Ljava/lang/String;Ldw/o2;I)V", "g", "()I", "b", "()Ljava/lang/String;", "description", PhoneLaunchActivity.TAG, "Lfw/v7;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Lfw/v7;", "Lb82/h;", "state", "", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Lb82/h;)V", "Law3/s0;", "e", "()Law3/s0;", "", "validate", "()Z", "enabled", "setEnabled", "(Z)V", "required", "d", "Ldw/o2;", "I", "Law3/e0;", "Law3/e0;", "checkboxState", "identity_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: b82.v */
/* loaded from: classes19.dex */
public final class C6222v implements InterfaceC6189e0 {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final IdentityBasicCheckBox identityBasicCheckBoxFragment;

    /* renamed from: b, reason: from kotlin metadata */
    public final int index;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC5597e0<CheckboxState> checkboxState;

    public C6222v(@NotNull String identifier, @NotNull IdentityBasicCheckBox identityBasicCheckBoxFragment, int i14) {
        Intrinsics.checkNotNullParameter(identifier, "identifier");
        Intrinsics.checkNotNullParameter(identityBasicCheckBoxFragment, "identityBasicCheckBoxFragment");
        this.identityBasicCheckBoxFragment = identityBasicCheckBoxFragment;
        this.index = i14;
        this.checkboxState = C5629u0.m25784a(new CheckboxState(identifier, EnumC78664a.Off, null, identityBasicCheckBoxFragment.getInput().getInitialAuthEGDSBasicCheckBox().getEnabled(), 0, 20, null));
    }

    @Override // b82.InterfaceC6190f
    /* renamed from: a */
    public LoginAnalyticsInteractionEvent mo27362a() {
        IdentityBasicCheckBox.Analytic analytic;
        IdentityBasicCheckBox.Analytic analytic2;
        if (this.checkboxState.getValue().getToggleableState() == EnumC78664a.On) {
            List<IdentityBasicCheckBox.Analytic> listM68861a = this.identityBasicCheckBoxFragment.m68861a();
            if (listM68861a == null || (analytic2 = (IdentityBasicCheckBox.Analytic) CollectionsKt.firstOrNull(listM68861a)) == null) {
                return null;
            }
            return analytic2.getLoginAnalyticsInteractionEvent();
        }
        List<IdentityBasicCheckBox.Analytic> listM68861a2 = this.identityBasicCheckBoxFragment.m68861a();
        if (listM68861a2 == null || (analytic = (IdentityBasicCheckBox.Analytic) CollectionsKt.m123365x0(listM68861a2, 1)) == null) {
            return null;
        }
        return analytic.getLoginAnalyticsInteractionEvent();
    }

    @Override // b82.InterfaceC6190f
    @NotNull
    /* renamed from: b */
    public String mo27363b() {
        EgdsPlainText egdsPlainText = this.identityBasicCheckBoxFragment.getInput().getInitialAuthEGDSBasicCheckBox().getEgdsTextLabel().getEgdsPlainText();
        String text = egdsPlainText != null ? egdsPlainText.getText() : null;
        return text == null ? "" : text;
    }

    @Override // b82.InterfaceC6190f
    /* renamed from: c */
    public void mo27364c(@NotNull CheckboxState state) {
        Intrinsics.checkNotNullParameter(state, "state");
        InterfaceC5597e0<CheckboxState> interfaceC5597e0 = this.checkboxState;
        interfaceC5597e0.setValue(CheckboxState.m27371b(interfaceC5597e0.getValue(), state.getIdentifier(), state.getToggleableState(), state.getToggleableState() == EnumC78664a.On ? null : state.getError(), state.getEnabled(), 0, 16, null));
    }

    @Override // b82.InterfaceC6189e0
    /* renamed from: d */
    public boolean mo27360d() {
        return this.identityBasicCheckBoxFragment.getInput().getInitialAuthEGDSBasicCheckBox().getEgdsTextLabel().getEGDSSpannableText() != null;
    }

    @Override // b82.InterfaceC6190f
    @NotNull
    public String description() {
        return "";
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
        return mo27363b();
    }

    @Override // b82.InterfaceC6189e0
    /* renamed from: g, reason: from getter */
    public int getIndex() {
        return this.index;
    }

    @Override // b82.InterfaceC6190f
    public boolean required() {
        return this.identityBasicCheckBoxFragment.getInput().getInitialAuthEGDSBasicCheckBox().getRequired();
    }

    @Override // b82.InterfaceC6190f
    public void setEnabled(boolean enabled) {
        mo27364c(CheckboxState.m27371b(this.checkboxState.getValue(), null, null, null, enabled, 0, 23, null));
    }

    @Override // b82.InterfaceC6190f
    public boolean validate() {
        boolean z14 = this.checkboxState.getValue().getToggleableState() == EnumC78664a.On;
        if (z14) {
            mo27364c(CheckboxState.m27371b(this.checkboxState.getValue(), null, null, null, false, 0, 27, null));
            return z14;
        }
        mo27364c(CheckboxState.m27371b(this.checkboxState.getValue(), null, null, this.identityBasicCheckBoxFragment.getInput().getInitialAuthEGDSBasicCheckBox().getErrorMessage(), false, 0, 27, null));
        return z14;
    }
}
