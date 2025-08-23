package b82;

import aw3.C5608k;
import aw3.C5629u0;
import aw3.InterfaceC5597e0;
import aw3.InterfaceC5625s0;
import b82.InterfaceC6184c;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.ConditionArgument;
import com.salesforce.marketingcloud.storage.p158db.C20314k;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import p251fw.IdentityAccountTakeOverWidgetAction;
import p251fw.IdentityCancelButton;
import p251fw.LoginAnalyticsInteractionEvent;
import xb3.AbstractC82441k;
import xb3.EGDSButtonAttributes;
import xb3.EnumC82438h;

/* compiled from: CancelButtonProviderImpl.kt */
@Metadata(m122959d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0017\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\b\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u0011\u0010\u000e\u001a\u0004\u0018\u00010\rH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u0017\u0010\u0012\u001a\n\u0012\u0004\u0012\u00020\u0011\u0018\u00010\u0010H\u0016¢\u0006\u0004\b\u0012\u0010\u0013J\u0017\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0015\u001a\u00020\u0014H\u0016¢\u0006\u0004\b\u0017\u0010\u0018J\u0015\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00140\u0019H\u0016¢\u0006\u0004\b\u001a\u0010\u001bR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\u001cR\u0016\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001d\u0010\u001eR\u001a\u0010!\u001a\b\u0012\u0004\u0012\u00020\u00140\u001f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u0010 ¨\u0006\""}, m122960d2 = {"Lb82/e;", "Lb82/c;", "", ConditionArgument.JSON_PROPERTY_IDENTIFIER, "Lfw/q1;", "button", "<init>", "(Ljava/lang/String;Lfw/q1;)V", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()Ljava/lang/String;", "Lxb3/a;", C20314k.a.f69536h, "()Lxb3/a;", "Lfw/v7;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Lfw/v7;", "", "Lfw/s0;", "h", "()Ljava/util/List;", "Lb82/d;", "state", "", "d", "(Lb82/d;)V", "Law3/s0;", "g", "()Law3/s0;", "Ljava/lang/String;", "b", "Lfw/q1;", "Law3/e0;", "Law3/e0;", "buttonState", "identity_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: b82.e */
/* loaded from: classes19.dex */
public class C6188e implements InterfaceC6184c {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final String identifier;

    /* renamed from: b, reason: from kotlin metadata */
    public final IdentityCancelButton button;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC5597e0<ButtonState> buttonState;

    public C6188e(@NotNull String identifier, IdentityCancelButton identityCancelButton) {
        Intrinsics.checkNotNullParameter(identifier, "identifier");
        this.identifier = identifier;
        this.button = identityCancelButton;
        this.buttonState = C5629u0.m25784a(new ButtonState(null, false, false, 7, null));
    }

    @Override // b82.InterfaceC6184c
    /* renamed from: a */
    public LoginAnalyticsInteractionEvent mo27345a() {
        IdentityCancelButton.Action action;
        List<IdentityCancelButton.Analytic> listM84241a;
        IdentityCancelButton.Analytic analytic;
        IdentityCancelButton identityCancelButton = this.button;
        if (identityCancelButton == null || (action = identityCancelButton.getAction()) == null || (listM84241a = action.m84241a()) == null || (analytic = (IdentityCancelButton.Analytic) CollectionsKt.m123365x0(listM84241a, 0)) == null) {
            return null;
        }
        return analytic.getLoginAnalyticsInteractionEvent();
    }

    @Override // b82.InterfaceC6184c
    @NotNull
    public EGDSButtonAttributes attributes() {
        IdentityCancelButton.Button button;
        String primary = null;
        AbstractC82441k.Tertiary tertiary = new AbstractC82441k.Tertiary(EnumC82438h.f340254h, null, 2, null);
        IdentityCancelButton identityCancelButton = this.button;
        if (identityCancelButton != null && (button = identityCancelButton.getButton()) != null) {
            primary = button.getPrimary();
        }
        return new EGDSButtonAttributes(tertiary, null, primary, false, true, false, null, 106, null);
    }

    @Override // b82.InterfaceC6184c
    @NotNull
    /* renamed from: c, reason: from getter */
    public String getIdentifier() {
        return this.identifier;
    }

    @Override // b82.InterfaceC6184c
    /* renamed from: d */
    public void mo27347d(@NotNull ButtonState state) {
        Intrinsics.checkNotNullParameter(state, "state");
        this.buttonState.setValue(ButtonState.m27355b(state, this.identifier, state.getShouldShowLoading(), false, 4, null));
    }

    @Override // b82.InterfaceC6184c
    @NotNull
    /* renamed from: e */
    public List<IdentityAccountTakeOverWidgetAction> mo27348e() {
        return InterfaceC6184c.a.m27352a(this);
    }

    @Override // b82.InterfaceC6184c
    /* renamed from: f */
    public void mo27349f(List<IdentityAccountTakeOverWidgetAction> list) {
        InterfaceC6184c.a.m27353b(this, list);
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
