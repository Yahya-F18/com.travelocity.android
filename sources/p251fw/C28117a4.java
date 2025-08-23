package p251fw;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.io.IOException;
import java.util.List;
import kotlin.KotlinNothingValueException;
import kotlin.Metadata;
import kotlin.collections.C41063f;
import kotlin.jvm.internal.Intrinsics;
import ma.C46463b;
import ma.C46466c0;
import ma.C46471f;
import ma.C46496r0;
import ma.InterfaceC46460a;
import org.jetbrains.annotations.NotNull;
import p251fw.IdentityLoyaltyMembershipInfo;
import qa.InterfaceC62144f;
import qa.InterfaceC62145g;

/* compiled from: IdentityLoyaltyMembershipInfoImpl_ResponseAdapter.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, m122960d2 = {"Lfw/a4;", "Lma/a;", "Lfw/x3;", "<init>", "()V", "Lqa/f;", "reader", "Lma/c0;", "customScalarAdapters", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lqa/f;Lma/c0;)Lfw/x3;", "Lqa/g;", "writer", "value", "", "b", "(Lqa/g;Lma/c0;Lfw/x3;)V", "", "", "Ljava/util/List;", "getRESPONSE_NAMES", "()Ljava/util/List;", "RESPONSE_NAMES", "identity_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: fw.a4 */
/* loaded from: classes15.dex */
public final class C28117a4 implements InterfaceC46460a<IdentityLoyaltyMembershipInfo> {

    /* renamed from: a */
    @NotNull
    public static final C28117a4 f104221a = new C28117a4();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<String> RESPONSE_NAMES = C41063f.m123530q("bookingCurrency", "currentLoyaltyTierCredits", "currentTierCredits", "currentTierCreditsEndDate", "enrolledInRewardsDate", "isAllowedToShopWithPoints", "isUserOneKey", "loyaltyAccountNumber", "loyaltyAmountAvailable", "loyaltyMembershipActive", "loyaltyMembershipName", "loyaltyMembershipNumber", "loyaltyMonetaryValue", "loyaltyPointsAvailable", "loyaltyPointsPending", "membershipTierName", "reqUpgradeCredits", "tierProgressionCredit");

    /* renamed from: c */
    public static final int f104223c = 8;

    @Override // ma.InterfaceC46460a
    @NotNull
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public IdentityLoyaltyMembershipInfo fromJson(@NotNull InterfaceC62144f reader, @NotNull C46466c0 customScalarAdapters) throws IOException {
        Intrinsics.checkNotNullParameter(reader, "reader");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        Boolean boolFromJson = null;
        String strFromJson = null;
        IdentityLoyaltyMembershipInfo.CurrentLoyaltyTierCredits currentLoyaltyTierCredits = null;
        IdentityLoyaltyMembershipInfo.CurrentTierCredits currentTierCredits = null;
        String strFromJson2 = null;
        String strFromJson3 = null;
        Boolean boolFromJson2 = null;
        Boolean boolFromJson3 = null;
        String strFromJson4 = null;
        Double dFromJson = null;
        String strFromJson5 = null;
        String strFromJson6 = null;
        IdentityLoyaltyMembershipInfo.LoyaltyMonetaryValue loyaltyMonetaryValue = null;
        Double dFromJson2 = null;
        Double dFromJson3 = null;
        String strFromJson7 = null;
        IdentityLoyaltyMembershipInfo.ReqUpgradeCredits reqUpgradeCredits = null;
        IdentityLoyaltyMembershipInfo.TierProgressionCredit tierProgressionCredit = null;
        while (true) {
            switch (reader.selectName(RESPONSE_NAMES)) {
                case 0:
                    strFromJson = C46463b.f186415i.fromJson(reader, customScalarAdapters);
                    break;
                case 1:
                    currentLoyaltyTierCredits = (IdentityLoyaltyMembershipInfo.CurrentLoyaltyTierCredits) C46463b.m146338b(C46463b.m146339c(C28382y3.f105312a, true)).fromJson(reader, customScalarAdapters);
                    break;
                case 2:
                    currentTierCredits = (IdentityLoyaltyMembershipInfo.CurrentTierCredits) C46463b.m146338b(C46463b.m146339c(C28393z3.f105372a, true)).fromJson(reader, customScalarAdapters);
                    break;
                case 3:
                    strFromJson2 = C46463b.f186415i.fromJson(reader, customScalarAdapters);
                    break;
                case 4:
                    strFromJson3 = C46463b.f186415i.fromJson(reader, customScalarAdapters);
                    break;
                case 5:
                    boolFromJson2 = C46463b.f186418l.fromJson(reader, customScalarAdapters);
                    break;
                case 6:
                    boolFromJson3 = C46463b.f186418l.fromJson(reader, customScalarAdapters);
                    break;
                case 7:
                    strFromJson4 = C46463b.f186415i.fromJson(reader, customScalarAdapters);
                    break;
                case 8:
                    dFromJson = C46463b.f186416j.fromJson(reader, customScalarAdapters);
                    break;
                case 9:
                    boolFromJson = C46463b.f186412f.fromJson(reader, customScalarAdapters);
                    break;
                case 10:
                    strFromJson5 = C46463b.f186415i.fromJson(reader, customScalarAdapters);
                    break;
                case 11:
                    strFromJson6 = C46463b.f186415i.fromJson(reader, customScalarAdapters);
                    break;
                case 12:
                    loyaltyMonetaryValue = (IdentityLoyaltyMembershipInfo.LoyaltyMonetaryValue) C46463b.m146338b(C46463b.m146339c(C28129b4.f104267a, true)).fromJson(reader, customScalarAdapters);
                    break;
                case 13:
                    dFromJson2 = C46463b.f186416j.fromJson(reader, customScalarAdapters);
                    break;
                case 14:
                    dFromJson3 = C46463b.f186416j.fromJson(reader, customScalarAdapters);
                    break;
                case 15:
                    strFromJson7 = C46463b.f186415i.fromJson(reader, customScalarAdapters);
                    break;
                case 16:
                    reqUpgradeCredits = (IdentityLoyaltyMembershipInfo.ReqUpgradeCredits) C46463b.m146338b(C46463b.m146339c(C28141c4.f104303a, true)).fromJson(reader, customScalarAdapters);
                    break;
                case 17:
                    tierProgressionCredit = (IdentityLoyaltyMembershipInfo.TierProgressionCredit) C46463b.m146338b(C46463b.m146339c(C28152d4.f104347a, true)).fromJson(reader, customScalarAdapters);
                    break;
                default:
                    if (boolFromJson != null) {
                        return new IdentityLoyaltyMembershipInfo(strFromJson, currentLoyaltyTierCredits, currentTierCredits, strFromJson2, strFromJson3, boolFromJson2, boolFromJson3, strFromJson4, dFromJson, boolFromJson.booleanValue(), strFromJson5, strFromJson6, loyaltyMonetaryValue, dFromJson2, dFromJson3, strFromJson7, reqUpgradeCredits, tierProgressionCredit);
                    }
                    C46471f.m146418a(reader, "loyaltyMembershipActive");
                    throw new KotlinNothingValueException();
            }
        }
    }

    @Override // ma.InterfaceC46460a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public void toJson(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, @NotNull IdentityLoyaltyMembershipInfo value) throws IOException {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        Intrinsics.checkNotNullParameter(value, "value");
        writer.mo193593r0("bookingCurrency");
        C46496r0<String> c46496r0 = C46463b.f186415i;
        c46496r0.toJson(writer, customScalarAdapters, value.getBookingCurrency());
        writer.mo193593r0("currentLoyaltyTierCredits");
        C46463b.m146338b(C46463b.m146339c(C28382y3.f105312a, true)).toJson(writer, customScalarAdapters, value.getCurrentLoyaltyTierCredits());
        writer.mo193593r0("currentTierCredits");
        C46463b.m146338b(C46463b.m146339c(C28393z3.f105372a, true)).toJson(writer, customScalarAdapters, value.getCurrentTierCredits());
        writer.mo193593r0("currentTierCreditsEndDate");
        c46496r0.toJson(writer, customScalarAdapters, value.getCurrentTierCreditsEndDate());
        writer.mo193593r0("enrolledInRewardsDate");
        c46496r0.toJson(writer, customScalarAdapters, value.getEnrolledInRewardsDate());
        writer.mo193593r0("isAllowedToShopWithPoints");
        C46496r0<Boolean> c46496r02 = C46463b.f186418l;
        c46496r02.toJson(writer, customScalarAdapters, value.getIsAllowedToShopWithPoints());
        writer.mo193593r0("isUserOneKey");
        c46496r02.toJson(writer, customScalarAdapters, value.getIsUserOneKey());
        writer.mo193593r0("loyaltyAccountNumber");
        c46496r0.toJson(writer, customScalarAdapters, value.getLoyaltyAccountNumber());
        writer.mo193593r0("loyaltyAmountAvailable");
        C46496r0<Double> c46496r03 = C46463b.f186416j;
        c46496r03.toJson(writer, customScalarAdapters, value.getLoyaltyAmountAvailable());
        writer.mo193593r0("loyaltyMembershipActive");
        C46463b.f186412f.toJson(writer, customScalarAdapters, Boolean.valueOf(value.getLoyaltyMembershipActive()));
        writer.mo193593r0("loyaltyMembershipName");
        c46496r0.toJson(writer, customScalarAdapters, value.getLoyaltyMembershipName());
        writer.mo193593r0("loyaltyMembershipNumber");
        c46496r0.toJson(writer, customScalarAdapters, value.getLoyaltyMembershipNumber());
        writer.mo193593r0("loyaltyMonetaryValue");
        C46463b.m146338b(C46463b.m146339c(C28129b4.f104267a, true)).toJson(writer, customScalarAdapters, value.getLoyaltyMonetaryValue());
        writer.mo193593r0("loyaltyPointsAvailable");
        c46496r03.toJson(writer, customScalarAdapters, value.getLoyaltyPointsAvailable());
        writer.mo193593r0("loyaltyPointsPending");
        c46496r03.toJson(writer, customScalarAdapters, value.getLoyaltyPointsPending());
        writer.mo193593r0("membershipTierName");
        c46496r0.toJson(writer, customScalarAdapters, value.getMembershipTierName());
        writer.mo193593r0("reqUpgradeCredits");
        C46463b.m146338b(C46463b.m146339c(C28141c4.f104303a, true)).toJson(writer, customScalarAdapters, value.getReqUpgradeCredits());
        writer.mo193593r0("tierProgressionCredit");
        C46463b.m146338b(C46463b.m146339c(C28152d4.f104347a, true)).toJson(writer, customScalarAdapters, value.getTierProgressionCredit());
    }
}
