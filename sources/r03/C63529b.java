package r03;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.C41062e;
import kotlin.collections.C41063f;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import o03.IdentityATOWidgetAction;
import o03.IdentityCSRFAtoAction;
import o03.IdentityCaptchaArkoseMobileAppWidgetAction;
import o03.IdentityCaptchaSafetyNetAndroidWidgetAction;
import o03.IdentitySocialSubmitAction;
import o03.IdentitySubmitAction;
import o03.IdentityTrustWidgetAction;
import org.jetbrains.annotations.NotNull;
import x03.GraphQLPairInput;
import x03.IdentityAccountTakeOverInput;

/* compiled from: AtoActions.kt */
@Metadata(m122959d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a\u0015\u0010\u0002\u001a\u0004\u0018\u00010\u0001*\u0004\u0018\u00010\u0000¢\u0006\u0004\b\u0002\u0010\u0003\u001a\u001d\u0010\u0007\u001a\u0004\u0018\u00010\u0001*\u0004\u0018\u00010\u00042\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\b\u001a\u001d\u0010\u000b\u001a\u0004\u0018\u00010\u0001*\u0004\u0018\u00010\t2\u0006\u0010\n\u001a\u00020\u0005¢\u0006\u0004\b\u000b\u0010\f\u001a\u001d\u0010\u000f\u001a\u0004\u0018\u00010\u0001*\u0004\u0018\u00010\r2\u0006\u0010\u000e\u001a\u00020\u0005¢\u0006\u0004\b\u000f\u0010\u0010\u001a\u001d\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00130\u0011*\b\u0012\u0004\u0012\u00020\u00120\u0011¢\u0006\u0004\b\u0014\u0010\u0015\u001a\u001d\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00130\u0011*\b\u0012\u0004\u0012\u00020\u00160\u0011¢\u0006\u0004\b\u0017\u0010\u0015¨\u0006\u0018"}, m122960d2 = {"Lo03/q1;", "Lx03/p0;", "b", "(Lo03/q1;)Lx03/p0;", "Lo03/s1;", "", "arkoseToken", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Lo03/s1;Ljava/lang/String;)Lx03/p0;", "Lo03/u1;", "reCaptchaToken", "d", "(Lo03/u1;Ljava/lang/String;)Lx03/p0;", "Lo03/a7;", "trustWidgetPayload", "e", "(Lo03/a7;Ljava/lang/String;)Lx03/p0;", "", "Lo03/s5$b;", "Lo03/d1;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ljava/util/List;)Ljava/util/List;", "Lo03/d5$b;", PhoneLaunchActivity.TAG, "networking_release"}, m122961k = 2, m122962mv = {1, 9, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: r03.b */
/* loaded from: classes3.dex */
public final class C63529b {
    @NotNull
    /* renamed from: a */
    public static final List<IdentityATOWidgetAction> m197823a(@NotNull List<IdentitySubmitAction.AtoAction> list) {
        Intrinsics.checkNotNullParameter(list, "<this>");
        ArrayList arrayList = new ArrayList();
        for (IdentitySubmitAction.AtoAction atoAction : list) {
            arrayList.add(new IdentityATOWidgetAction(atoAction.get__typename(), atoAction.getIdentityATOWidgetAction().getIdentityCSRFAtoAction(), atoAction.getIdentityATOWidgetAction().getIdentityCaptchaSafetyNetAndroidWidgetAction(), atoAction.getIdentityATOWidgetAction().getIdentityCaptchaArkoseMobileAppWidgetAction(), atoAction.getIdentityATOWidgetAction().getIdentityTrustWidgetAction(), atoAction.getIdentityATOWidgetAction().getIdentityDeviceCheckWidgetAction()));
        }
        return arrayList;
    }

    /* renamed from: b */
    public static final IdentityAccountTakeOverInput m197824b(IdentityCSRFAtoAction identityCSRFAtoAction) {
        if (identityCSRFAtoAction == null || identityCSRFAtoAction.m176790a().isEmpty()) {
            return null;
        }
        GraphQLPairInput graphQLPairInput = new GraphQLPairInput(identityCSRFAtoAction.m176790a().get(0), identityCSRFAtoAction.getToken());
        return new IdentityAccountTakeOverInput(C41063f.m123533t(graphQLPairInput), identityCSRFAtoAction.getType().toString());
    }

    /* renamed from: c */
    public static final IdentityAccountTakeOverInput m197825c(IdentityCaptchaArkoseMobileAppWidgetAction identityCaptchaArkoseMobileAppWidgetAction, @NotNull String arkoseToken) {
        Intrinsics.checkNotNullParameter(arkoseToken, "arkoseToken");
        if (identityCaptchaArkoseMobileAppWidgetAction == null || identityCaptchaArkoseMobileAppWidgetAction.m176853a().isEmpty()) {
            return null;
        }
        GraphQLPairInput graphQLPairInput = new GraphQLPairInput(identityCaptchaArkoseMobileAppWidgetAction.m176853a().get(0), arkoseToken);
        return new IdentityAccountTakeOverInput(C41062e.m123518e(graphQLPairInput), identityCaptchaArkoseMobileAppWidgetAction.getType().toString());
    }

    /* renamed from: d */
    public static final IdentityAccountTakeOverInput m197826d(IdentityCaptchaSafetyNetAndroidWidgetAction identityCaptchaSafetyNetAndroidWidgetAction, @NotNull String reCaptchaToken) {
        Intrinsics.checkNotNullParameter(reCaptchaToken, "reCaptchaToken");
        if (identityCaptchaSafetyNetAndroidWidgetAction == null || identityCaptchaSafetyNetAndroidWidgetAction.m176953a().isEmpty()) {
            return null;
        }
        GraphQLPairInput graphQLPairInput = new GraphQLPairInput(identityCaptchaSafetyNetAndroidWidgetAction.m176953a().get(0), reCaptchaToken);
        return new IdentityAccountTakeOverInput(C41063f.m123533t(graphQLPairInput), identityCaptchaSafetyNetAndroidWidgetAction.getType().toString());
    }

    /* renamed from: e */
    public static final IdentityAccountTakeOverInput m197827e(IdentityTrustWidgetAction identityTrustWidgetAction, @NotNull String trustWidgetPayload) {
        Intrinsics.checkNotNullParameter(trustWidgetPayload, "trustWidgetPayload");
        if (identityTrustWidgetAction == null || identityTrustWidgetAction.m176084a().isEmpty()) {
            return null;
        }
        GraphQLPairInput graphQLPairInput = new GraphQLPairInput(identityTrustWidgetAction.m176084a().get(0), trustWidgetPayload);
        return new IdentityAccountTakeOverInput(C41063f.m123533t(graphQLPairInput), identityTrustWidgetAction.getType().toString());
    }

    @NotNull
    /* renamed from: f */
    public static final List<IdentityATOWidgetAction> m197828f(@NotNull List<IdentitySocialSubmitAction.AtoAction> list) {
        Intrinsics.checkNotNullParameter(list, "<this>");
        ArrayList arrayList = new ArrayList();
        for (IdentitySocialSubmitAction.AtoAction atoAction : list) {
            arrayList.add(new IdentityATOWidgetAction(atoAction.get__typename(), atoAction.getIdentityATOWidgetAction().getIdentityCSRFAtoAction(), atoAction.getIdentityATOWidgetAction().getIdentityCaptchaSafetyNetAndroidWidgetAction(), atoAction.getIdentityATOWidgetAction().getIdentityCaptchaArkoseMobileAppWidgetAction(), atoAction.getIdentityATOWidgetAction().getIdentityTrustWidgetAction(), atoAction.getIdentityATOWidgetAction().getIdentityDeviceCheckWidgetAction()));
        }
        return arrayList;
    }
}
