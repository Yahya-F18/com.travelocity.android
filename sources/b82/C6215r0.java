package b82;

import aw3.C5608k;
import aw3.C5629u0;
import aw3.InterfaceC5597e0;
import aw3.InterfaceC5625s0;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.C41063f;
import kotlin.collections.C41064g;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import md0.ml1;
import md0.ol1;
import org.jetbrains.annotations.NotNull;
import p191dw.IdentitySocialAuthButton;
import p191dw.IdentitySocialAuthButtonAction;
import p191dw.IdentitySubmitPreAction;
import p251fw.IdentityAccountTakeOverWidgetAction;

/* compiled from: SocialButtonProviderImpl.kt */
@Metadata(m122959d1 = {"\u0000^\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\t\u0010\nJ\u0011\u0010\f\u001a\u0004\u0018\u00010\u000bH\u0016¢\u0006\u0004\b\f\u0010\rJ\u0011\u0010\u000e\u001a\u0004\u0018\u00010\bH\u0016¢\u0006\u0004\b\u000e\u0010\nJ\u000f\u0010\u000f\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u0015\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00120\u0011H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\u0017\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0015\u001a\u00020\u0012H\u0016¢\u0006\u0004\b\u0017\u0010\u0018J\u0017\u0010\u001b\u001a\n\u0012\u0004\u0012\u00020\u001a\u0018\u00010\u0019H\u0016¢\u0006\u0004\b\u001b\u0010\u001cJ\u000f\u0010\u001e\u001a\u00020\u001dH\u0016¢\u0006\u0004\b\u001e\u0010\u001fJ\u0015\u0010!\u001a\b\u0012\u0004\u0012\u00020 0\u0019H\u0016¢\u0006\u0004\b!\u0010\u001cR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010\"R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010#R\u001a\u0010&\u001a\b\u0012\u0004\u0012\u00020\u00120$8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001e\u0010%¨\u0006'"}, m122960d2 = {"Lb82/r0;", "Lb82/q0;", "Ldw/i4;", "identitySocialAuthButton", "Lmd0/ml1;", "buttonType", "<init>", "(Ldw/i4;Lmd0/ml1;)V", "", "getIdentifier", "()Ljava/lang/String;", "Ldw/i4$b;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ldw/i4$b;", "d", "h", "()Lmd0/ml1;", "Law3/s0;", "Lb82/s0;", PhoneLaunchActivity.TAG, "()Law3/s0;", "state", "", "g", "(Lb82/s0;)V", "", "Lfw/s0;", "b", "()Ljava/util/List;", "", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()Z", "Ldw/j4$b;", "e", "Ldw/i4;", "Lmd0/ml1;", "Law3/e0;", "Law3/e0;", "socialButtonState", "identity_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: b82.r0 */
/* loaded from: classes19.dex */
public final class C6215r0 implements InterfaceC6213q0 {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final IdentitySocialAuthButton identitySocialAuthButton;

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final ml1 buttonType;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC5597e0<SocialButtonState> socialButtonState;

    public C6215r0(@NotNull IdentitySocialAuthButton identitySocialAuthButton, @NotNull ml1 buttonType) {
        Intrinsics.checkNotNullParameter(identitySocialAuthButton, "identitySocialAuthButton");
        Intrinsics.checkNotNullParameter(buttonType, "buttonType");
        this.identitySocialAuthButton = identitySocialAuthButton;
        this.buttonType = buttonType;
        this.socialButtonState = C5629u0.m25784a(new SocialButtonState(null, false, 3, null));
    }

    @Override // b82.InterfaceC6213q0
    /* renamed from: a */
    public IdentitySocialAuthButton.Mark mo27419a() {
        return this.identitySocialAuthButton.getMark();
    }

    @Override // b82.InterfaceC6213q0
    /* renamed from: b */
    public List<IdentityAccountTakeOverWidgetAction> mo27420b() {
        IdentitySocialAuthButtonAction identitySocialAuthButtonAction;
        List<IdentitySocialAuthButtonAction.AccountTakeOverWidget> listM68645a;
        IdentitySocialAuthButton.Action action = this.identitySocialAuthButton.getAction();
        if (action == null || (identitySocialAuthButtonAction = action.getIdentitySocialAuthButtonAction()) == null || (listM68645a = identitySocialAuthButtonAction.m68645a()) == null) {
            return null;
        }
        List<IdentitySocialAuthButtonAction.AccountTakeOverWidget> list = listM68645a;
        ArrayList arrayList = new ArrayList(C41064g.m123540y(list, 10));
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(((IdentitySocialAuthButtonAction.AccountTakeOverWidget) it.next()).getIdentityAccountTakeOverWidgetAction());
        }
        return arrayList;
    }

    @Override // b82.InterfaceC6213q0
    /* renamed from: c */
    public boolean mo27421c() {
        IdentitySocialAuthButtonAction identitySocialAuthButtonAction;
        IdentitySocialAuthButtonAction.PreAction preAction;
        IdentitySubmitPreAction identitySubmitPreAction;
        IdentitySocialAuthButton.Action action = this.identitySocialAuthButton.getAction();
        if (action == null || (identitySocialAuthButtonAction = action.getIdentitySocialAuthButtonAction()) == null || (preAction = identitySocialAuthButtonAction.getPreAction()) == null || (identitySubmitPreAction = preAction.getIdentitySubmitPreAction()) == null) {
            return false;
        }
        return Intrinsics.m123810e(identitySubmitPreAction.getShowLegalPopup(), Boolean.TRUE);
    }

    @Override // b82.InterfaceC6213q0
    /* renamed from: d */
    public String mo27422d() {
        return this.identitySocialAuthButton.getLabel();
    }

    @Override // b82.InterfaceC6213q0
    @NotNull
    /* renamed from: e */
    public List<IdentitySocialAuthButtonAction.InteractionAnalytic> mo27423e() {
        IdentitySocialAuthButtonAction identitySocialAuthButtonAction;
        IdentitySocialAuthButton.Action action = this.identitySocialAuthButton.getAction();
        List<IdentitySocialAuthButtonAction.InteractionAnalytic> listM68648d = (action == null || (identitySocialAuthButtonAction = action.getIdentitySocialAuthButtonAction()) == null) ? null : identitySocialAuthButtonAction.m68648d();
        return listM68648d == null ? C41063f.m123527n() : listM68648d;
    }

    @Override // b82.InterfaceC6213q0
    @NotNull
    /* renamed from: f */
    public InterfaceC5625s0<SocialButtonState> mo27424f() {
        return C5608k.m25678b(this.socialButtonState);
    }

    @Override // b82.InterfaceC6213q0
    /* renamed from: g */
    public void mo27425g(@NotNull SocialButtonState state) {
        Intrinsics.checkNotNullParameter(state, "state");
        this.socialButtonState.setValue(SocialButtonState.m27430b(state, null, state.getShouldShowLoading(), 1, null));
    }

    @Override // b82.InterfaceC6213q0
    @NotNull
    public String getIdentifier() {
        return this.identitySocialAuthButton.getSocialType() == ol1.f197119i ? "InitialAuthSocialButtonGoogle" : this.identitySocialAuthButton.getSocialType() == ol1.f197118h ? "InitialAuthSocialButtonFacebook" : this.identitySocialAuthButton.getSocialType() == ol1.f197120j ? "InitialAuthSocialButtonNaver" : "";
    }

    @Override // b82.InterfaceC6213q0
    @NotNull
    /* renamed from: h, reason: from getter */
    public ml1 getButtonType() {
        return this.buttonType;
    }

    public /* synthetic */ C6215r0(IdentitySocialAuthButton identitySocialAuthButton, ml1 ml1Var, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this(identitySocialAuthButton, (i14 & 2) != 0 ? ml1.f195796g : ml1Var);
    }
}
