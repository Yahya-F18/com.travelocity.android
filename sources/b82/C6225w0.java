package b82;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import nd3.EnumC54971t;
import p251fw.IdentityToolbar;
import p251fw.LoginAnalyticsInteractionEvent;
import re.UiToolbarFragment;

/* compiled from: ToolBarProviderImpl.kt */
@Metadata(m122959d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u00002\u00020\u0001B\u0013\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0011\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u0011\u0010\n\u001a\u0004\u0018\u00010\tH\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u0011\u0010\r\u001a\u0004\u0018\u00010\fH\u0016¢\u0006\u0004\b\r\u0010\u000eR\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\n\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011¨\u0006\u0012"}, m122960d2 = {"Lb82/w0;", "Lb82/v0;", "Lfw/x6;", "identityToolbar", "<init>", "(Lfw/x6;)V", "", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()Ljava/lang/String;", "Lnd3/t;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Lnd3/t;", "Lfw/v7;", "b", "()Lfw/v7;", "Lfw/x6;", "getIdentityToolbar", "()Lfw/x6;", "identity_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: b82.w0 */
/* loaded from: classes19.dex */
public final class C6225w0 implements InterfaceC6223v0 {

    /* renamed from: a, reason: from kotlin metadata */
    public final IdentityToolbar identityToolbar;

    public C6225w0(IdentityToolbar identityToolbar) {
        this.identityToolbar = identityToolbar;
    }

    @Override // b82.InterfaceC6223v0
    /* renamed from: a */
    public EnumC54971t mo27438a() {
        return null;
    }

    @Override // b82.InterfaceC6223v0
    /* renamed from: b */
    public LoginAnalyticsInteractionEvent mo27439b() {
        List<IdentityToolbar.Analytic> listM84535a;
        IdentityToolbar.Analytic analytic;
        IdentityToolbar identityToolbar = this.identityToolbar;
        if (identityToolbar == null || (listM84535a = identityToolbar.m84535a()) == null || (analytic = (IdentityToolbar.Analytic) CollectionsKt.firstOrNull(listM84535a)) == null) {
            return null;
        }
        return analytic.getLoginAnalyticsInteractionEvent();
    }

    @Override // b82.InterfaceC6223v0
    /* renamed from: c */
    public String mo27440c() {
        IdentityToolbar.Toolbar toolbar;
        UiToolbarFragment uiToolbarFragment;
        IdentityToolbar identityToolbar = this.identityToolbar;
        if (identityToolbar == null || (toolbar = identityToolbar.getToolbar()) == null || (uiToolbarFragment = toolbar.getUiToolbarFragment()) == null) {
            return null;
        }
        return uiToolbarFragment.getPrimary();
    }
}
