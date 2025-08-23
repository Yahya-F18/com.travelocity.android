package p191dw;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expedia.universalloginv2.navigation.ULScreensKt;
import com.google.android.gms.common.Scopes;
import java.io.IOException;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.C41063f;
import kotlin.jvm.internal.Intrinsics;
import ma.C46463b;
import ma.C46466c0;
import ma.C46496r0;
import ma.InterfaceC46460a;
import md0.EnumC47821fm;
import md0.d73;
import nd0.C54020b2;
import nd0.C54191fr;
import org.jetbrains.annotations.NotNull;
import p191dw.UserDetailsAndConsentSubmitSuccessResponse;
import qa.InterfaceC62144f;
import qa.InterfaceC62145g;

/* compiled from: UserDetailsAndConsentSubmitSuccessResponseImpl_ResponseAdapter.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, m122960d2 = {"Ldw/z9;", "Lma/a;", "Ldw/u9;", "<init>", "()V", "Lqa/f;", "reader", "Lma/c0;", "customScalarAdapters", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lqa/f;Lma/c0;)Ldw/u9;", "Lqa/g;", "writer", "value", "", "b", "(Lqa/g;Lma/c0;Ldw/u9;)V", "", "", "Ljava/util/List;", "getRESPONSE_NAMES", "()Ljava/util/List;", "RESPONSE_NAMES", "identity_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: dw.z9 */
/* loaded from: classes15.dex */
public final class C23579z9 implements InterfaceC46460a<UserDetailsAndConsentSubmitSuccessResponse> {

    /* renamed from: a */
    @NotNull
    public static final C23579z9 f82531a = new C23579z9();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<String> RESPONSE_NAMES = C41063f.m123530q("authStepIdentifier", "authStepVariant", "backButtonATOWidgets", "cmsToken", "emailMarketingConsent", "migrationContext", "migrationStepIdentifier", "outcomeAnalytics", "redirectURL", ULScreensKt.SCENARIO, "success", "loyaltyMembershipInfo", Scopes.PROFILE);

    /* renamed from: c */
    public static final int f82533c = 8;

    @Override // ma.InterfaceC46460a
    @NotNull
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public UserDetailsAndConsentSubmitSuccessResponse fromJson(@NotNull InterfaceC62144f reader, @NotNull C46466c0 customScalarAdapters) {
        Intrinsics.checkNotNullParameter(reader, "reader");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        EnumC47821fm enumC47821fm = null;
        String strFromJson = null;
        List list = null;
        String strFromJson2 = null;
        Boolean boolFromJson = null;
        String strFromJson3 = null;
        String strFromJson4 = null;
        List list2 = null;
        String strFromJson5 = null;
        d73 d73Var = null;
        Boolean boolFromJson2 = null;
        UserDetailsAndConsentSubmitSuccessResponse.LoyaltyMembershipInfo loyaltyMembershipInfo = null;
        UserDetailsAndConsentSubmitSuccessResponse.Profile profile = null;
        while (true) {
            switch (reader.selectName(RESPONSE_NAMES)) {
                case 0:
                    enumC47821fm = (EnumC47821fm) C46463b.m146338b(C54020b2.f216408a).fromJson(reader, customScalarAdapters);
                    break;
                case 1:
                    strFromJson = C46463b.f186415i.fromJson(reader, customScalarAdapters);
                    break;
                case 2:
                    list = (List) C46463b.m146338b(C46463b.m146337a(C46463b.m146339c(C23535v9.f82356a, true))).fromJson(reader, customScalarAdapters);
                    break;
                case 3:
                    strFromJson2 = C46463b.f186415i.fromJson(reader, customScalarAdapters);
                    break;
                case 4:
                    boolFromJson = C46463b.f186418l.fromJson(reader, customScalarAdapters);
                    break;
                case 5:
                    strFromJson3 = C46463b.f186415i.fromJson(reader, customScalarAdapters);
                    break;
                case 6:
                    strFromJson4 = C46463b.f186415i.fromJson(reader, customScalarAdapters);
                    break;
                case 7:
                    list2 = (List) C46463b.m146338b(C46463b.m146337a(C46463b.m146339c(C23557x9.f82444a, true))).fromJson(reader, customScalarAdapters);
                    break;
                case 8:
                    strFromJson5 = C46463b.f186415i.fromJson(reader, customScalarAdapters);
                    break;
                case 9:
                    d73Var = (d73) C46463b.m146338b(C54191fr.f216583a).fromJson(reader, customScalarAdapters);
                    break;
                case 10:
                    boolFromJson2 = C46463b.f186418l.fromJson(reader, customScalarAdapters);
                    break;
                case 11:
                    loyaltyMembershipInfo = (UserDetailsAndConsentSubmitSuccessResponse.LoyaltyMembershipInfo) C46463b.m146338b(C46463b.m146339c(C23546w9.f82402a, true)).fromJson(reader, customScalarAdapters);
                    break;
                case 12:
                    profile = (UserDetailsAndConsentSubmitSuccessResponse.Profile) C46463b.m146338b(C46463b.m146339c(C23568y9.f82482a, true)).fromJson(reader, customScalarAdapters);
                    break;
                default:
                    return new UserDetailsAndConsentSubmitSuccessResponse(enumC47821fm, strFromJson, list, strFromJson2, boolFromJson, strFromJson3, strFromJson4, list2, strFromJson5, d73Var, boolFromJson2, loyaltyMembershipInfo, profile);
            }
        }
    }

    @Override // ma.InterfaceC46460a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public void toJson(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, @NotNull UserDetailsAndConsentSubmitSuccessResponse value) throws IOException {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        Intrinsics.checkNotNullParameter(value, "value");
        writer.mo193593r0("authStepIdentifier");
        C46463b.m146338b(C54020b2.f216408a).toJson(writer, customScalarAdapters, value.getAuthStepIdentifier());
        writer.mo193593r0("authStepVariant");
        C46496r0<String> c46496r0 = C46463b.f186415i;
        c46496r0.toJson(writer, customScalarAdapters, value.getAuthStepVariant());
        writer.mo193593r0("backButtonATOWidgets");
        C46463b.m146338b(C46463b.m146337a(C46463b.m146339c(C23535v9.f82356a, true))).toJson(writer, customScalarAdapters, value.m69138c());
        writer.mo193593r0("cmsToken");
        c46496r0.toJson(writer, customScalarAdapters, value.getCmsToken());
        writer.mo193593r0("emailMarketingConsent");
        C46496r0<Boolean> c46496r02 = C46463b.f186418l;
        c46496r02.toJson(writer, customScalarAdapters, value.getEmailMarketingConsent());
        writer.mo193593r0("migrationContext");
        c46496r0.toJson(writer, customScalarAdapters, value.getMigrationContext());
        writer.mo193593r0("migrationStepIdentifier");
        c46496r0.toJson(writer, customScalarAdapters, value.getMigrationStepIdentifier());
        writer.mo193593r0("outcomeAnalytics");
        C46463b.m146338b(C46463b.m146337a(C46463b.m146339c(C23557x9.f82444a, true))).toJson(writer, customScalarAdapters, value.m69144i());
        writer.mo193593r0("redirectURL");
        c46496r0.toJson(writer, customScalarAdapters, value.getRedirectURL());
        writer.mo193593r0(ULScreensKt.SCENARIO);
        C46463b.m146338b(C54191fr.f216583a).toJson(writer, customScalarAdapters, value.getScenario());
        writer.mo193593r0("success");
        c46496r02.toJson(writer, customScalarAdapters, value.getSuccess());
        writer.mo193593r0("loyaltyMembershipInfo");
        C46463b.m146338b(C46463b.m146339c(C23546w9.f82402a, true)).toJson(writer, customScalarAdapters, value.getLoyaltyMembershipInfo());
        writer.mo193593r0(Scopes.PROFILE);
        C46463b.m146338b(C46463b.m146339c(C23568y9.f82482a, true)).toJson(writer, customScalarAdapters, value.getProfile());
    }
}
