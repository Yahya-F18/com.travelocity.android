package p191dw;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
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
import md0.ak1;
import md0.d73;
import md0.hk1;
import md0.mk1;
import nd0.C54020b2;
import nd0.C54071ch;
import nd0.C54108dh;
import nd0.C54191fr;
import nd0.C54918zg;
import org.jetbrains.annotations.NotNull;
import p191dw.IdentityVerifyPasswordAuthenticationSuccessResponse;
import qa.InterfaceC62144f;
import qa.InterfaceC62145g;

/* compiled from: IdentityVerifyPasswordAuthenticationSuccessResponseImpl_ResponseAdapter.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, m122960d2 = {"Ldw/o6;", "Lma/a;", "Ldw/m6;", "<init>", "()V", "Lqa/f;", "reader", "Lma/c0;", "customScalarAdapters", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lqa/f;Lma/c0;)Ldw/m6;", "Lqa/g;", "writer", "value", "", "b", "(Lqa/g;Lma/c0;Ldw/m6;)V", "", "", "Ljava/util/List;", "getRESPONSE_NAMES", "()Ljava/util/List;", "RESPONSE_NAMES", "identity_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: dw.o6 */
/* loaded from: classes15.dex */
public final class C23455o6 implements InterfaceC46460a<IdentityVerifyPasswordAuthenticationSuccessResponse> {

    /* renamed from: a */
    @NotNull
    public static final C23455o6 f81989a = new C23455o6();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<String> RESPONSE_NAMES = C41063f.m123530q("analytics", "loyaltyMembershipInfo", Scopes.PROFILE, "success", "redirectionContext", "flowType", "loginType", "pageName", "loginStepIdentifier", "authStepVariant", "cmsToken", "flowScenario");

    /* renamed from: c */
    public static final int f81991c = 8;

    @Override // ma.InterfaceC46460a
    @NotNull
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public IdentityVerifyPasswordAuthenticationSuccessResponse fromJson(@NotNull InterfaceC62144f reader, @NotNull C46466c0 customScalarAdapters) {
        Intrinsics.checkNotNullParameter(reader, "reader");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        List list = null;
        IdentityVerifyPasswordAuthenticationSuccessResponse.LoyaltyMembershipInfo loyaltyMembershipInfo = null;
        IdentityVerifyPasswordAuthenticationSuccessResponse.Profile profile = null;
        Boolean boolFromJson = null;
        String strFromJson = null;
        ak1 ak1Var = null;
        hk1 hk1Var = null;
        mk1 mk1Var = null;
        EnumC47821fm enumC47821fm = null;
        String strFromJson2 = null;
        String strFromJson3 = null;
        d73 d73Var = null;
        while (true) {
            switch (reader.selectName(RESPONSE_NAMES)) {
                case 0:
                    list = (List) C46463b.m146338b(C46463b.m146337a(C46463b.m146339c(C23444n6.f81950a, true))).fromJson(reader, customScalarAdapters);
                    break;
                case 1:
                    loyaltyMembershipInfo = (IdentityVerifyPasswordAuthenticationSuccessResponse.LoyaltyMembershipInfo) C46463b.m146338b(C46463b.m146339c(C23466p6.f82036a, true)).fromJson(reader, customScalarAdapters);
                    break;
                case 2:
                    profile = (IdentityVerifyPasswordAuthenticationSuccessResponse.Profile) C46463b.m146338b(C46463b.m146339c(C23477q6.f82082a, true)).fromJson(reader, customScalarAdapters);
                    break;
                case 3:
                    boolFromJson = C46463b.f186418l.fromJson(reader, customScalarAdapters);
                    break;
                case 4:
                    strFromJson = C46463b.f186415i.fromJson(reader, customScalarAdapters);
                    break;
                case 5:
                    ak1Var = (ak1) C46463b.m146338b(C54918zg.f217318a).fromJson(reader, customScalarAdapters);
                    break;
                case 6:
                    hk1Var = (hk1) C46463b.m146338b(C54071ch.f216460a).fromJson(reader, customScalarAdapters);
                    break;
                case 7:
                    mk1Var = (mk1) C46463b.m146338b(C54108dh.f216498a).fromJson(reader, customScalarAdapters);
                    break;
                case 8:
                    enumC47821fm = (EnumC47821fm) C46463b.m146338b(C54020b2.f216408a).fromJson(reader, customScalarAdapters);
                    break;
                case 9:
                    strFromJson2 = C46463b.f186415i.fromJson(reader, customScalarAdapters);
                    break;
                case 10:
                    strFromJson3 = C46463b.f186415i.fromJson(reader, customScalarAdapters);
                    break;
                case 11:
                    d73Var = (d73) C46463b.m146338b(C54191fr.f216583a).fromJson(reader, customScalarAdapters);
                    break;
                default:
                    return new IdentityVerifyPasswordAuthenticationSuccessResponse(list, loyaltyMembershipInfo, profile, boolFromJson, strFromJson, ak1Var, hk1Var, mk1Var, enumC47821fm, strFromJson2, strFromJson3, d73Var);
            }
        }
    }

    @Override // ma.InterfaceC46460a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public void toJson(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, @NotNull IdentityVerifyPasswordAuthenticationSuccessResponse value) throws IOException {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        Intrinsics.checkNotNullParameter(value, "value");
        writer.mo193593r0("analytics");
        C46463b.m146338b(C46463b.m146337a(C46463b.m146339c(C23444n6.f81950a, true))).toJson(writer, customScalarAdapters, value.m68802a());
        writer.mo193593r0("loyaltyMembershipInfo");
        C46463b.m146338b(C46463b.m146339c(C23466p6.f82036a, true)).toJson(writer, customScalarAdapters, value.getLoyaltyMembershipInfo());
        writer.mo193593r0(Scopes.PROFILE);
        C46463b.m146338b(C46463b.m146339c(C23477q6.f82082a, true)).toJson(writer, customScalarAdapters, value.getProfile());
        writer.mo193593r0("success");
        C46463b.f186418l.toJson(writer, customScalarAdapters, value.getSuccess());
        writer.mo193593r0("redirectionContext");
        C46496r0<String> c46496r0 = C46463b.f186415i;
        c46496r0.toJson(writer, customScalarAdapters, value.getRedirectionContext());
        writer.mo193593r0("flowType");
        C46463b.m146338b(C54918zg.f217318a).toJson(writer, customScalarAdapters, value.getFlowType());
        writer.mo193593r0("loginType");
        C46463b.m146338b(C54071ch.f216460a).toJson(writer, customScalarAdapters, value.getLoginType());
        writer.mo193593r0("pageName");
        C46463b.m146338b(C54108dh.f216498a).toJson(writer, customScalarAdapters, value.getPageName());
        writer.mo193593r0("loginStepIdentifier");
        C46463b.m146338b(C54020b2.f216408a).toJson(writer, customScalarAdapters, value.getLoginStepIdentifier());
        writer.mo193593r0("authStepVariant");
        c46496r0.toJson(writer, customScalarAdapters, value.getAuthStepVariant());
        writer.mo193593r0("cmsToken");
        c46496r0.toJson(writer, customScalarAdapters, value.getCmsToken());
        writer.mo193593r0("flowScenario");
        C46463b.m146338b(C54191fr.f216583a).toJson(writer, customScalarAdapters, value.getFlowScenario());
    }
}
