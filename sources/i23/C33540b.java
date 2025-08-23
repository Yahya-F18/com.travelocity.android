package i23;

import c13.InterfaceC7375a;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.google.android.gms.auth.api.signin.GoogleSignInAccount;
import d13.C21112g;
import d13.C21114h;
import d13.C21116i;
import d13.C21118j;
import f23.InterfaceC26302c;
import java.util.List;
import kotlin.Metadata;
import kotlin.TuplesKt;
import kotlin.collections.C41063f;
import kotlin.collections.C41076s;
import kotlin.jvm.internal.Intrinsics;
import o03.IdentityATOWidgetAction;
import o03.IdentitySocialButton;
import o03.IdentitySocialSubmitAction;
import org.jetbrains.annotations.NotNull;
import r03.C63528a;
import r03.C63531d;
import t03.C71320v;
import v03.EventData;
import v13.AbstractC77121m;
import x03.EnumC81287e2;
import x03.IdentitySocialInput;
import z13.C86527e;

/* compiled from: GoogleSignInHandler.kt */
@Metadata(m122959d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\b\u0007\u0018\u00002\u00020\u0001B)\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0010\b\u0002\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\u000e\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u0017\u0010\u0012\u001a\u00020\r2\u0006\u0010\u0011\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u0012\u0010\u0013J\u0017\u0010\u0016\u001a\u00020\r2\u0006\u0010\u0015\u001a\u00020\u0014H\u0016¢\u0006\u0004\b\u0016\u0010\u0017J\u000f\u0010\u0018\u001a\u00020\rH\u0016¢\u0006\u0004\b\u0018\u0010\u0019R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010\u001aR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\u001bR\u001c\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0018\u0010\u001c¨\u0006\u001d"}, m122960d2 = {"Li23/b;", "Lc13/a;", "Lf23/c;", "viewModel", "Lo03/w4;", "socialButton", "", "Lo03/d1;", "overrideAtoActions", "<init>", "(Lf23/c;Lo03/w4;Ljava/util/List;)V", "", "url", "", "b", "(Ljava/lang/String;)V", "", "socialSession", "onSuccess", "(Ljava/lang/Object;)V", "Lt03/v;", "e", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lt03/v;)V", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()V", "Lf23/c;", "Lo03/w4;", "Ljava/util/List;", "ui_release"}, m122961k = 1, m122962mv = {1, 9, 0}, m122964xi = 48)
/* renamed from: i23.b */
/* loaded from: classes3.dex */
public final class C33540b implements InterfaceC7375a {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC26302c viewModel;

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final IdentitySocialButton socialButton;

    /* renamed from: c, reason: from kotlin metadata */
    public final List<IdentityATOWidgetAction> overrideAtoActions;

    public C33540b(@NotNull InterfaceC26302c viewModel, @NotNull IdentitySocialButton socialButton, List<IdentityATOWidgetAction> list) {
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        Intrinsics.checkNotNullParameter(socialButton, "socialButton");
        this.viewModel = viewModel;
        this.socialButton = socialButton;
        this.overrideAtoActions = list;
    }

    @Override // c13.InterfaceC7375a
    /* renamed from: a */
    public void mo31045a(@NotNull C71320v e14) {
        Intrinsics.checkNotNullParameter(e14, "e");
        if (e14 instanceof C21114h) {
            EventData eventDataM197818i = C63528a.m197818i(C63531d.m197852a(this.socialButton).getClientFailureAnalytics());
            Throwable error = e14.getError();
            String message = error != null ? error.getMessage() : null;
            if (message == null) {
                message = "";
            }
            eventDataM197818i.m241391d(C41076s.m123584f(TuplesKt.m122991a("ERROR", message)));
            this.viewModel.mo78087s1(new C21116i(eventDataM197818i));
        }
        this.viewModel.mo78087s1(e14);
        this.viewModel.mo78187j0(AbstractC77121m.b.f313230a);
    }

    @Override // c13.InterfaceC7375a
    /* renamed from: b */
    public void mo31046b(@NotNull String url) {
        Intrinsics.checkNotNullParameter(url, "url");
    }

    @Override // c13.InterfaceC7375a
    /* renamed from: c */
    public void mo31047c() {
        this.viewModel.mo78087s1(new C21112g(C63528a.m197817h(C63531d.m197852a(this.socialButton).getCancelAnalytics())));
        this.viewModel.mo78187j0(AbstractC77121m.a.f313229a);
    }

    @Override // c13.InterfaceC7375a
    public void onSuccess(@NotNull Object socialSession) {
        Intrinsics.checkNotNullParameter(socialSession, "socialSession");
        if ((socialSession instanceof GoogleSignInAccount ? (GoogleSignInAccount) socialSession : null) != null) {
            GoogleSignInAccount googleSignInAccount = (GoogleSignInAccount) socialSession;
            String idToken = googleSignInAccount.getIdToken();
            if (idToken == null) {
                mo31045a(new C21118j());
                return;
            }
            InterfaceC26302c interfaceC26302c = this.viewModel;
            IdentitySocialButton.InputIdsMapping inputIdsMapping = this.socialButton.getInputIdsMapping();
            String strM197853b = inputIdsMapping != null ? C63531d.m197853b(inputIdsMapping) : null;
            if (strM197853b == null) {
                strM197853b = "";
            }
            interfaceC26302c.mo78174c2(strM197853b, googleSignInAccount.getGivenName(), C41063f.m123527n());
            InterfaceC26302c interfaceC26302c2 = this.viewModel;
            IdentitySocialButton.InputIdsMapping inputIdsMapping2 = this.socialButton.getInputIdsMapping();
            String strM197854c = inputIdsMapping2 != null ? C63531d.m197854c(inputIdsMapping2) : null;
            interfaceC26302c2.mo78174c2(strM197854c != null ? strM197854c : "", googleSignInAccount.getFamilyName(), C41063f.m123527n());
            IdentitySocialSubmitAction identitySocialSubmitActionM197852a = C63531d.m197852a(this.socialButton);
            InterfaceC26302c.a.m78094b(this.viewModel, identitySocialSubmitActionM197852a, new IdentitySocialInput(identitySocialSubmitActionM197852a.getNonce(), identitySocialSubmitActionM197852a.getSocialType(), idToken, EnumC81287e2.f335701i), false, this.socialButton.getEgdsElementId(), this.overrideAtoActions, C86527e.m271547c(this.socialButton), 4, null);
        }
    }
}
