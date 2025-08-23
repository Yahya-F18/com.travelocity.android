package b82;

import aw3.C5629u0;
import aw3.InterfaceC5597e0;
import aw3.InterfaceC5625s0;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.ConditionArgument;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.C41063f;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import p251fw.IdentityTextInputField;
import p251fw.LoginAnalyticsInteractionEvent;
import r82.C63877f;
import r82.InterfaceC63875d;
import re.EgdsTextInputField;
import sb3.EnumC68191p;

/* compiled from: InputTextProviderImpl.kt */
@Metadata(m122959d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B!\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\n\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\f\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000e\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000e\u0010\u000bJ\u0011\u0010\u0010\u001a\u0004\u0018\u00010\u000fH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u0015\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00130\u0012H\u0016¢\u0006\u0004\b\u0014\u0010\u0015J\u0017\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u0016\u001a\u00020\u0013H\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\u000f\u0010\u001a\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u001a\u0010\u000bJ\u0017\u0010\u001d\u001a\n\u0012\u0004\u0012\u00020\u001c\u0018\u00010\u001bH\u0016¢\u0006\u0004\b\u001d\u0010\u001eJ\u000f\u0010 \u001a\u00020\u001fH\u0016¢\u0006\u0004\b \u0010!J\u0017\u0010#\u001a\u00020\u00172\u0006\u0010\"\u001a\u00020\u001fH\u0016¢\u0006\u0004\b#\u0010$J\u0017\u0010%\u001a\u00020\u00172\u0006\u0010\"\u001a\u00020\u001fH\u0016¢\u0006\u0004\b%\u0010$J\u0011\u0010&\u001a\u0004\u0018\u00010\u001fH\u0016¢\u0006\u0004\b&\u0010'R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010(R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010)R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001a\u0010*R\u001a\u0010-\u001a\b\u0012\u0004\u0012\u00020\u00130+8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0018\u0010,R\u0016\u00100\u001a\u0004\u0018\u00010.8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010/¨\u00061"}, m122960d2 = {"Lb82/a0;", "Lb82/z;", "", ConditionArgument.JSON_PROPERTY_IDENTIFIER, "Lfw/p6;", "identityTextInputField", "Lsb3/p;", "inputType", "<init>", "(Ljava/lang/String;Lfw/p6;Lsb3/p;)V", "b", "()Ljava/lang/String;", "g", "()Lsb3/p;", "h", "Lfw/v7;", "e", "()Lfw/v7;", "Law3/s0;", "Lb82/y;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Law3/s0;", "inputState", "", "d", "(Lb82/y;)V", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "", "Lr82/d;", "i", "()Ljava/util/List;", "", "validate", "()Z", "enabled", "setEnabled", "(Z)V", PhoneLaunchActivity.TAG, "required", "()Ljava/lang/Boolean;", "Ljava/lang/String;", "Lfw/p6;", "Lsb3/p;", "Law3/e0;", "Law3/e0;", "inputStateFlow", "Lre/tu;", "Lre/tu;", "egdsTextInputField", "identity_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: b82.a0 */
/* loaded from: classes19.dex */
public final class C6181a0 implements InterfaceC6230z {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final String identifier;

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final IdentityTextInputField identityTextInputField;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public final EnumC68191p inputType;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC5597e0<InputState> inputStateFlow;

    /* renamed from: e, reason: from kotlin metadata */
    public final EgdsTextInputField egdsTextInputField;

    public C6181a0(@NotNull String identifier, @NotNull IdentityTextInputField identityTextInputField, @NotNull EnumC68191p inputType) {
        Intrinsics.checkNotNullParameter(identifier, "identifier");
        Intrinsics.checkNotNullParameter(identityTextInputField, "identityTextInputField");
        Intrinsics.checkNotNullParameter(inputType, "inputType");
        this.identifier = identifier;
        this.identityTextInputField = identityTextInputField;
        this.inputType = inputType;
        this.inputStateFlow = C5629u0.m25784a(new InputState(null, null, null, null, 15, null));
        IdentityTextInputField.Input input = identityTextInputField.getInput();
        this.egdsTextInputField = input != null ? input.getEgdsTextInputField() : null;
    }

    @Override // b82.InterfaceC6230z
    @NotNull
    /* renamed from: a */
    public InterfaceC5625s0<InputState> mo27333a() {
        return this.inputStateFlow;
    }

    @Override // b82.InterfaceC6230z
    @NotNull
    /* renamed from: b */
    public String mo27334b() {
        EgdsTextInputField egdsTextInputField = this.egdsTextInputField;
        String label = egdsTextInputField != null ? egdsTextInputField.getLabel() : null;
        return label == null ? "" : label;
    }

    @Override // b82.InterfaceC6230z
    @NotNull
    /* renamed from: c, reason: from getter */
    public String getIdentifier() {
        return this.identifier;
    }

    @Override // b82.InterfaceC6230z
    /* renamed from: d */
    public void mo27336d(@NotNull InputState inputState) {
        Intrinsics.checkNotNullParameter(inputState, "inputState");
        List<InterfaceC63875d> listM27341i = m27341i();
        if (listM27341i == null) {
            listM27341i = C41063f.m123527n();
        }
        String strMo198686a = null;
        for (InterfaceC63875d interfaceC63875d : listM27341i) {
            String textValue = inputState.getTextValue();
            if (textValue != null) {
                strMo198686a = interfaceC63875d.mo198686a(textValue);
            }
            if (strMo198686a != null && strMo198686a.length() > 0) {
                break;
            }
        }
        InterfaceC5597e0<InputState> interfaceC5597e0 = this.inputStateFlow;
        InputState value = interfaceC5597e0.getValue();
        String textValue2 = inputState.getTextValue();
        interfaceC5597e0.setValue(value.m27445a(inputState.getIdentifier(), inputState.getTextInputEnabledState(), textValue2, strMo198686a));
    }

    @Override // b82.InterfaceC6230z
    /* renamed from: e */
    public LoginAnalyticsInteractionEvent mo27337e() {
        IdentityTextInputField.InteractionAnalytic interactionAnalytic;
        List<IdentityTextInputField.InteractionAnalytic> listM84215b = this.identityTextInputField.m84215b();
        if (listM84215b == null || (interactionAnalytic = (IdentityTextInputField.InteractionAnalytic) CollectionsKt.m123361v0(listM84215b)) == null) {
            return null;
        }
        return interactionAnalytic.getLoginAnalyticsInteractionEvent();
    }

    @Override // b82.InterfaceC6230z
    /* renamed from: f */
    public void mo27338f(boolean enabled) {
        mo27336d(InputState.m27444b(this.inputStateFlow.getValue(), null, Boolean.valueOf(enabled), null, null, 13, null));
    }

    @Override // b82.InterfaceC6230z
    @NotNull
    /* renamed from: g, reason: from getter */
    public EnumC68191p getInputType() {
        return this.inputType;
    }

    @Override // b82.InterfaceC6230z
    @NotNull
    /* renamed from: h */
    public String mo27340h() {
        EgdsTextInputField egdsTextInputField = this.egdsTextInputField;
        String placeholder = egdsTextInputField != null ? egdsTextInputField.getPlaceholder() : null;
        return placeholder == null ? "" : placeholder;
    }

    /* renamed from: i */
    public List<InterfaceC63875d> m27341i() {
        return C63877f.m198693g(this.identityTextInputField);
    }

    @Override // b82.InterfaceC6230z
    public Boolean required() {
        EgdsTextInputField egdsTextInputField;
        IdentityTextInputField.Input input = this.identityTextInputField.getInput();
        if (input == null || (egdsTextInputField = input.getEgdsTextInputField()) == null) {
            return null;
        }
        return egdsTextInputField.getRequired();
    }

    @Override // b82.InterfaceC6230z
    public void setEnabled(boolean enabled) {
        InterfaceC5597e0<InputState> interfaceC5597e0 = this.inputStateFlow;
        interfaceC5597e0.setValue(InputState.m27444b(interfaceC5597e0.getValue(), this.inputStateFlow.getValue().getIdentifier(), Boolean.valueOf(enabled), this.inputStateFlow.getValue().getTextValue(), null, 8, null));
    }

    @Override // b82.InterfaceC6230z
    public boolean validate() {
        mo27336d(this.inputStateFlow.getValue());
        String errorCodeState = this.inputStateFlow.getValue().getErrorCodeState();
        return errorCodeState == null || errorCodeState.length() == 0;
    }

    public /* synthetic */ C6181a0(String str, IdentityTextInputField identityTextInputField, EnumC68191p enumC68191p, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, identityTextInputField, (i14 & 4) != 0 ? EnumC68191p.f272817e : enumC68191p);
    }
}
