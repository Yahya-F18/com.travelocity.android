package b82;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import ma.InterfaceC46486m0;
import org.jetbrains.annotations.NotNull;
import p251fw.IdentityAccountTakeOverWidgetAction;

/* compiled from: PrimaryButtonProviderImpl.kt */
@Metadata(m122959d1 = {"\u0000\u0010\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\u001a\u001d\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00020\u0000*\b\u0012\u0004\u0012\u00020\u00010\u0000¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, m122960d2 = {"", "Lfw/s0;", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ljava/util/List;)Ljava/util/List;", "identity_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: b82.m0 */
/* loaded from: classes19.dex */
public final class C6205m0 {
    @NotNull
    /* renamed from: a */
    public static final List<Object> m27396a(@NotNull List<IdentityAccountTakeOverWidgetAction> list) {
        Intrinsics.checkNotNullParameter(list, "<this>");
        ArrayList arrayList = new ArrayList();
        for (IdentityAccountTakeOverWidgetAction identityAccountTakeOverWidgetAction : list) {
            InterfaceC46486m0 identityTrustWidgetAction = identityAccountTakeOverWidgetAction.getIdentityTrustWidgetAction();
            if (identityTrustWidgetAction == null && (identityTrustWidgetAction = identityAccountTakeOverWidgetAction.getIdentityCSRFAtoAction()) == null && (identityTrustWidgetAction = identityAccountTakeOverWidgetAction.getIdentityCaptchaArkoseMobileAppWidgetAction()) == null) {
                identityTrustWidgetAction = identityAccountTakeOverWidgetAction.getIdentityCaptchaSafetyNetAndroidWidgetAction();
            }
            if (identityTrustWidgetAction != null) {
                arrayList.add(identityTrustWidgetAction);
            }
        }
        return arrayList;
    }
}
