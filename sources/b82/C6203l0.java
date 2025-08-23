package b82;

import aw3.C5608k;
import aw3.C5629u0;
import aw3.InterfaceC5597e0;
import aw3.InterfaceC5625s0;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.ConditionArgument;
import com.salesforce.marketingcloud.storage.p158db.C20314k;
import e82.C24332a;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.C41063f;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import p251fw.IdentityAccountTakeOverWidgetAction;
import p251fw.LoginUIPrimaryButton;
import xb3.AbstractC82441k;
import xb3.EGDSButtonAttributes;
import xb3.EnumC82438h;

/* compiled from: PrimaryButtonProviderImpl.kt */
@Metadata(m122959d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010!\n\u0002\b\u0003\b\u0017\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\b\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\u000f\u001a\n\u0012\u0004\u0012\u00020\u000e\u0018\u00010\rH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u0017\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0012\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u0014\u0010\u0015J\u0015\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00110\u0016H\u0016¢\u0006\u0004\b\u0017\u0010\u0018J\u001f\u0010\u001a\u001a\u00020\u00132\u000e\u0010\u0019\u001a\n\u0012\u0004\u0012\u00020\u000e\u0018\u00010\rH\u0016¢\u0006\u0004\b\u001a\u0010\u001bJ\u0015\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u000e0\rH\u0016¢\u0006\u0004\b\u001c\u0010\u0010R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001d\u0010\u001eR\u0016\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001f\u0010 R\u001a\u0010#\u001a\b\u0012\u0004\u0012\u00020\u00110!8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u0010\"R\u001a\u0010&\u001a\b\u0012\u0004\u0012\u00020\u000e0$8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010%¨\u0006'"}, m122960d2 = {"Lb82/l0;", "Lb82/c;", "", ConditionArgument.JSON_PROPERTY_IDENTIFIER, "Lfw/k9;", "button", "<init>", "(Ljava/lang/String;Lfw/k9;)V", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()Ljava/lang/String;", "Lxb3/a;", C20314k.a.f69536h, "()Lxb3/a;", "", "Lfw/s0;", "h", "()Ljava/util/List;", "Lb82/d;", "state", "", "d", "(Lb82/d;)V", "Law3/s0;", "g", "()Law3/s0;", "atos", PhoneLaunchActivity.TAG, "(Ljava/util/List;)V", "e", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lfw/k9;", "Law3/e0;", "Law3/e0;", "buttonState", "", "Ljava/util/List;", "pendingAtoActions", "identity_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: b82.l0 */
/* loaded from: classes19.dex */
public class C6203l0 implements InterfaceC6184c {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final String identifier;

    /* renamed from: b, reason: from kotlin metadata */
    public final LoginUIPrimaryButton button;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC5597e0<ButtonState> buttonState;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final List<IdentityAccountTakeOverWidgetAction> pendingAtoActions;

    public C6203l0(@NotNull String identifier, LoginUIPrimaryButton loginUIPrimaryButton) {
        Intrinsics.checkNotNullParameter(identifier, "identifier");
        this.identifier = identifier;
        this.button = loginUIPrimaryButton;
        this.buttonState = C5629u0.m25784a(new ButtonState(null, false, false, 7, null));
        this.pendingAtoActions = new ArrayList();
    }

    @Override // b82.InterfaceC6184c
    @NotNull
    public EGDSButtonAttributes attributes() {
        AbstractC82441k.Primary primary = new AbstractC82441k.Primary(EnumC82438h.f340254h);
        LoginUIPrimaryButton loginUIPrimaryButton = this.button;
        return new EGDSButtonAttributes(primary, null, loginUIPrimaryButton != null ? loginUIPrimaryButton.getPrimary() : null, false, this.buttonState.getValue().getIsButtonEnabled(), false, null, 106, null);
    }

    @Override // b82.InterfaceC6184c
    @NotNull
    /* renamed from: c */
    public String getIdentifier() {
        String identifier = this.buttonState.getValue().getIdentifier();
        return identifier == null ? this.identifier : identifier;
    }

    @Override // b82.InterfaceC6184c
    /* renamed from: d */
    public void mo27347d(@NotNull ButtonState state) {
        Intrinsics.checkNotNullParameter(state, "state");
        InterfaceC5597e0<ButtonState> interfaceC5597e0 = this.buttonState;
        String identifier = state.getIdentifier();
        if (identifier == null) {
            identifier = this.identifier;
        }
        interfaceC5597e0.setValue(state.m27356a(identifier, state.getShouldShowLoading(), state.getIsButtonEnabled()));
    }

    @Override // b82.InterfaceC6184c
    @NotNull
    /* renamed from: e */
    public List<IdentityAccountTakeOverWidgetAction> mo27348e() {
        return this.pendingAtoActions;
    }

    @Override // b82.InterfaceC6184c
    /* renamed from: f */
    public void mo27349f(List<IdentityAccountTakeOverWidgetAction> atos) {
        List<IdentityAccountTakeOverWidgetAction> list = this.pendingAtoActions;
        if (atos == null) {
            atos = C41063f.m123527n();
        }
        C24332a.m71898b(list, atos);
    }

    @Override // b82.InterfaceC6184c
    @NotNull
    /* renamed from: g */
    public InterfaceC5625s0<ButtonState> mo27350g() {
        return C5608k.m25678b(this.buttonState);
    }

    @Override // b82.InterfaceC6184c
    /* renamed from: h */
    public List<IdentityAccountTakeOverWidgetAction> mo27351h() {
        return null;
    }
}
