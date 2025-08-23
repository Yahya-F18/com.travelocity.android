package p191dw;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.google.android.gms.common.Scopes;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.C41063f;
import kotlin.jvm.internal.Intrinsics;
import ma.C46463b;
import ma.C46466c0;
import ma.InterfaceC46460a;
import md0.qh2;
import nd0.C54186fm;
import org.jetbrains.annotations.NotNull;
import p191dw.SocialSessionSuccessResponse;
import qa.InterfaceC62144f;
import qa.InterfaceC62145g;

/* compiled from: SocialSessionSuccessResponseImpl_ResponseAdapter.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, m122960d2 = {"Ldw/o9;", "Lma/a;", "Ldw/k9;", "<init>", "()V", "Lqa/f;", "reader", "Lma/c0;", "customScalarAdapters", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lqa/f;Lma/c0;)Ldw/k9;", "Lqa/g;", "writer", "value", "", "b", "(Lqa/g;Lma/c0;Ldw/k9;)V", "", "", "Ljava/util/List;", "getRESPONSE_NAMES", "()Ljava/util/List;", "RESPONSE_NAMES", "identity_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: dw.o9 */
/* loaded from: classes15.dex */
public final class C23458o9 implements InterfaceC46460a<SocialSessionSuccessResponse> {

    /* renamed from: a */
    @NotNull
    public static final C23458o9 f81998a = new C23458o9();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<String> RESPONSE_NAMES = C41063f.m123530q("loyaltyMembershipInfo", "nonce", "onboardingAction", Scopes.PROFILE, "analytics");

    /* renamed from: c */
    public static final int f82000c = 8;

    @Override // ma.InterfaceC46460a
    @NotNull
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public SocialSessionSuccessResponse fromJson(@NotNull InterfaceC62144f reader, @NotNull C46466c0 customScalarAdapters) {
        Intrinsics.checkNotNullParameter(reader, "reader");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        SocialSessionSuccessResponse.LoyaltyMembershipInfo loyaltyMembershipInfo = null;
        String strFromJson = null;
        qh2 qh2Var = null;
        SocialSessionSuccessResponse.Profile profile = null;
        List list = null;
        while (true) {
            int iSelectName = reader.selectName(RESPONSE_NAMES);
            if (iSelectName == 0) {
                loyaltyMembershipInfo = (SocialSessionSuccessResponse.LoyaltyMembershipInfo) C46463b.m146338b(C46463b.m146339c(C23436m9.f81923a, true)).fromJson(reader, customScalarAdapters);
            } else if (iSelectName == 1) {
                strFromJson = C46463b.f186415i.fromJson(reader, customScalarAdapters);
            } else if (iSelectName == 2) {
                qh2Var = (qh2) C46463b.m146338b(C54186fm.f216578a).fromJson(reader, customScalarAdapters);
            } else if (iSelectName == 3) {
                profile = (SocialSessionSuccessResponse.Profile) C46463b.m146338b(C46463b.m146339c(C23447n9.f81959a, true)).fromJson(reader, customScalarAdapters);
            } else {
                if (iSelectName != 4) {
                    return new SocialSessionSuccessResponse(loyaltyMembershipInfo, strFromJson, qh2Var, profile, list);
                }
                list = (List) C46463b.m146338b(C46463b.m146337a(C46463b.m146339c(C23425l9.f81873a, true))).fromJson(reader, customScalarAdapters);
            }
        }
    }

    @Override // ma.InterfaceC46460a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public void toJson(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, @NotNull SocialSessionSuccessResponse value) {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        Intrinsics.checkNotNullParameter(value, "value");
        writer.mo193593r0("loyaltyMembershipInfo");
        C46463b.m146338b(C46463b.m146339c(C23436m9.f81923a, true)).toJson(writer, customScalarAdapters, value.getLoyaltyMembershipInfo());
        writer.mo193593r0("nonce");
        C46463b.f186415i.toJson(writer, customScalarAdapters, value.getNonce());
        writer.mo193593r0("onboardingAction");
        C46463b.m146338b(C54186fm.f216578a).toJson(writer, customScalarAdapters, value.getOnboardingAction());
        writer.mo193593r0(Scopes.PROFILE);
        C46463b.m146338b(C46463b.m146339c(C23447n9.f81959a, true)).toJson(writer, customScalarAdapters, value.getProfile());
        writer.mo193593r0("analytics");
        C46463b.m146338b(C46463b.m146337a(C46463b.m146339c(C23425l9.f81873a, true))).toJson(writer, customScalarAdapters, value.m68744a());
    }
}
