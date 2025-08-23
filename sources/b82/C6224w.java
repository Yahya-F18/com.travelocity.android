package b82;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.ConditionArgument;
import com.expediagroup.p150ui.platform.mojo.protocol.model.LocalStatePropertyMutation;
import com.p063eg.shareduicomponents.identity.common.C9302q0;
import kotlin.Metadata;
import kotlin.collections.C41063f;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import p191dw.IdentityBasicCheckBox;
import p251fw.EGDSSpannableText;
import p251fw.IdentitySpannableTextField;

/* compiled from: InitialAuthCustomSpannableCheckBoxImpl.kt */
@Metadata(m122959d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0007\u0018\u00002\u00020\u0001B!\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\u000e\u001a\u00020\rH\u0016¢\u0006\u0004\b\u000e\u0010\u000fR\u0016\u0010\u0011\u001a\u00020\n8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000e\u0010\u0010R\u0016\u0010\u0013\u001a\u00020\r8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000b\u0010\u0012¨\u0006\u0014"}, m122960d2 = {"Lb82/w;", "Lb82/x;", "", ConditionArgument.JSON_PROPERTY_IDENTIFIER, "Ldw/o2;", "identityBasicCheckBoxFragment", "", LocalStatePropertyMutation.JSON_PROPERTY_INDEX, "<init>", "(Ljava/lang/String;Ldw/o2;I)V", "Lb82/e0;", "b", "()Lb82/e0;", "Lb82/t0;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Lb82/t0;", "Lb82/e0;", "initialAuthCheckBoxProviderImpl", "Lb82/t0;", "spannableTextProviderImpl", "identity_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: b82.w */
/* loaded from: classes19.dex */
public final class C6224w implements InterfaceC6226x {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public InterfaceC6189e0 initialAuthCheckBoxProviderImpl;

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public InterfaceC6219t0 spannableTextProviderImpl;

    public C6224w(@NotNull String identifier, @NotNull IdentityBasicCheckBox identityBasicCheckBoxFragment, int i14) {
        IdentitySpannableTextField identitySpannableTextFieldM36555h;
        Intrinsics.checkNotNullParameter(identifier, "identifier");
        Intrinsics.checkNotNullParameter(identityBasicCheckBoxFragment, "identityBasicCheckBoxFragment");
        this.initialAuthCheckBoxProviderImpl = new C6222v(identifier, identityBasicCheckBoxFragment, i14);
        EGDSSpannableText eGDSSpannableText = identityBasicCheckBoxFragment.getInput().getInitialAuthEGDSBasicCheckBox().getEgdsTextLabel().getEGDSSpannableText();
        this.spannableTextProviderImpl = new C6221u0((eGDSSpannableText == null || (identitySpannableTextFieldM36555h = C9302q0.m36555h(eGDSSpannableText)) == null) ? new IdentitySpannableTextField(C41063f.m123527n(), null, C41063f.m123527n()) : identitySpannableTextFieldM36555h, C9302q0.m36556i(identityBasicCheckBoxFragment));
    }

    @Override // b82.InterfaceC6226x
    @NotNull
    /* renamed from: a, reason: from getter */
    public InterfaceC6219t0 getSpannableTextProviderImpl() {
        return this.spannableTextProviderImpl;
    }

    @Override // b82.InterfaceC6226x
    @NotNull
    /* renamed from: b, reason: from getter */
    public InterfaceC6189e0 getInitialAuthCheckBoxProviderImpl() {
        return this.initialAuthCheckBoxProviderImpl;
    }

    public /* synthetic */ C6224w(String str, IdentityBasicCheckBox identityBasicCheckBox, int i14, int i15, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, identityBasicCheckBox, (i15 & 4) != 0 ? 0 : i14);
    }
}
