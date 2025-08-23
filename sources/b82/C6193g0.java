package b82;

import aw3.C5629u0;
import aw3.InterfaceC5597e0;
import aw3.InterfaceC5625s0;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import p191dw.IdentitySingleTapComponent;
import p191dw.InitialAuthFormSuccessResponse;
import p251fw.IdentityAuthenticateAction;
import p251fw.LoginAnalyticsInteractionEvent;

/* compiled from: ODPSProviderImpl.kt */
@Metadata(m122959d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006H\u0016¢\u0006\u0004\b\b\u0010\tJ\u0011\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u0015\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u000e0\rH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u0017\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0011\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u0013\u0010\u0014R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u0010\u0015R\u001a\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u000e0\u00168\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018¨\u0006\u001a"}, m122960d2 = {"Lb82/g0;", "Lb82/f0;", "Ldw/k7$c;", "identitySingleTapComponent", "<init>", "(Ldw/k7$c;)V", "", "Lfw/z0$a;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ljava/util/List;", "Lfw/v7;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()Lfw/v7;", "Law3/s0;", "Lb82/a;", "getState", "()Law3/s0;", "actionState", "", "d", "(Lb82/a;)V", "Ldw/k7$c;", "Law3/e0;", "b", "Law3/e0;", "atoState", "identity_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: b82.g0 */
/* loaded from: classes19.dex */
public final class C6193g0 implements InterfaceC6191f0 {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final InitialAuthFormSuccessResponse.IdentitySingleTapComponent identitySingleTapComponent;

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC5597e0<ActionState> atoState;

    public C6193g0(@NotNull InitialAuthFormSuccessResponse.IdentitySingleTapComponent identitySingleTapComponent) {
        Intrinsics.checkNotNullParameter(identitySingleTapComponent, "identitySingleTapComponent");
        this.identitySingleTapComponent = identitySingleTapComponent;
        this.atoState = C5629u0.m25784a(new ActionState(null, null, 3, null));
    }

    @Override // b82.InterfaceC6191f0
    /* renamed from: a */
    public List<IdentityAuthenticateAction.AccountTakeOverWidget> mo27367a() {
        IdentityAuthenticateAction identityAuthenticateAction;
        IdentitySingleTapComponent.AuthenticateAction authenticateAction = this.identitySingleTapComponent.getIdentitySingleTapComponent().getAuthenticateAction();
        if (authenticateAction == null || (identityAuthenticateAction = authenticateAction.getIdentityAuthenticateAction()) == null) {
            return null;
        }
        return identityAuthenticateAction.m84600a();
    }

    @Override // b82.InterfaceC6191f0
    /* renamed from: c */
    public LoginAnalyticsInteractionEvent mo27368c() {
        IdentityAuthenticateAction identityAuthenticateAction;
        List<IdentityAuthenticateAction.InteractionAnalytic> listM84601b;
        IdentityAuthenticateAction.InteractionAnalytic interactionAnalytic;
        IdentitySingleTapComponent.AuthenticateAction authenticateAction = this.identitySingleTapComponent.getIdentitySingleTapComponent().getAuthenticateAction();
        if (authenticateAction == null || (identityAuthenticateAction = authenticateAction.getIdentityAuthenticateAction()) == null || (listM84601b = identityAuthenticateAction.m84601b()) == null || (interactionAnalytic = (IdentityAuthenticateAction.InteractionAnalytic) CollectionsKt.m123365x0(listM84601b, 0)) == null) {
            return null;
        }
        return interactionAnalytic.getLoginAnalyticsInteractionEvent();
    }

    @Override // com.p063eg.shareduicomponents.identity.common.InterfaceC9263b
    /* renamed from: d, reason: merged with bridge method [inline-methods] */
    public void mo27369b(@NotNull ActionState actionState) {
        Intrinsics.checkNotNullParameter(actionState, "actionState");
        this.atoState.setValue(actionState);
    }

    @Override // com.p063eg.shareduicomponents.identity.common.InterfaceC9263b
    @NotNull
    public InterfaceC5625s0<ActionState> getState() {
        return this.atoState;
    }
}
