package o03;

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
import o03.TravelerLoyaltyMembershipInfo;
import org.jetbrains.annotations.NotNull;
import qa.InterfaceC62144f;
import qa.InterfaceC62145g;

/* compiled from: TravelerLoyaltyMembershipInfoImpl_ResponseAdapter.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, m122960d2 = {"Lo03/ma;", "Lma/a;", "Lo03/ia;", "<init>", "()V", "Lqa/f;", "reader", "Lma/c0;", "customScalarAdapters", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lqa/f;Lma/c0;)Lo03/ia;", "Lqa/g;", "writer", "value", "", "b", "(Lqa/g;Lma/c0;Lo03/ia;)V", "", "", "Ljava/util/List;", "getRESPONSE_NAMES", "()Ljava/util/List;", "RESPONSE_NAMES", "networking_release"}, m122961k = 1, m122962mv = {1, 9, 0}, m122964xi = 48)
/* renamed from: o03.ma */
/* loaded from: classes3.dex */
public final class C56652ma implements InterfaceC46460a<TravelerLoyaltyMembershipInfo> {

    /* renamed from: a */
    @NotNull
    public static final C56652ma f224488a = new C56652ma();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<String> RESPONSE_NAMES = C41063f.m123530q("bookingCurrency", "currentLoyaltyTierCredits", "enrolledInRewardsDate", "isAllowedToShopWithPoints", "loyaltyMembershipActive", "loyaltyMonetaryValue", "loyaltyPointsAvailable", "loyaltyPointsPending", "membershipTierName", "tierProgressionCredit", "isUserOneKey");

    @Override // ma.InterfaceC46460a
    @NotNull
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public TravelerLoyaltyMembershipInfo fromJson(@NotNull InterfaceC62144f reader, @NotNull C46466c0 customScalarAdapters) throws IOException {
        Intrinsics.checkNotNullParameter(reader, "reader");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        Boolean boolFromJson = null;
        String strFromJson = null;
        TravelerLoyaltyMembershipInfo.CurrentLoyaltyTierCredits currentLoyaltyTierCredits = null;
        String strFromJson2 = null;
        Boolean boolFromJson2 = null;
        TravelerLoyaltyMembershipInfo.LoyaltyMonetaryValue loyaltyMonetaryValue = null;
        Double dFromJson = null;
        Double dFromJson2 = null;
        String strFromJson3 = null;
        TravelerLoyaltyMembershipInfo.TierProgressionCredit tierProgressionCredit = null;
        Boolean boolFromJson3 = null;
        while (true) {
            switch (reader.selectName(RESPONSE_NAMES)) {
                case 0:
                    strFromJson = C46463b.f186415i.fromJson(reader, customScalarAdapters);
                    break;
                case 1:
                    currentLoyaltyTierCredits = (TravelerLoyaltyMembershipInfo.CurrentLoyaltyTierCredits) C46463b.m146338b(C46463b.m146339c(C56616ja.f224379a, true)).fromJson(reader, customScalarAdapters);
                    break;
                case 2:
                    strFromJson2 = C46463b.f186415i.fromJson(reader, customScalarAdapters);
                    break;
                case 3:
                    boolFromJson2 = C46463b.f186418l.fromJson(reader, customScalarAdapters);
                    break;
                case 4:
                    boolFromJson = C46463b.f186412f.fromJson(reader, customScalarAdapters);
                    break;
                case 5:
                    loyaltyMonetaryValue = (TravelerLoyaltyMembershipInfo.LoyaltyMonetaryValue) C46463b.m146338b(C46463b.m146339c(C56628ka.f224405a, true)).fromJson(reader, customScalarAdapters);
                    break;
                case 6:
                    dFromJson = C46463b.f186416j.fromJson(reader, customScalarAdapters);
                    break;
                case 7:
                    dFromJson2 = C46463b.f186416j.fromJson(reader, customScalarAdapters);
                    break;
                case 8:
                    strFromJson3 = C46463b.f186415i.fromJson(reader, customScalarAdapters);
                    break;
                case 9:
                    tierProgressionCredit = (TravelerLoyaltyMembershipInfo.TierProgressionCredit) C46463b.m146338b(C46463b.m146339c(C56640la.f224448a, true)).fromJson(reader, customScalarAdapters);
                    break;
                case 10:
                    boolFromJson3 = C46463b.f186418l.fromJson(reader, customScalarAdapters);
                    break;
                default:
                    if (boolFromJson != null) {
                        return new TravelerLoyaltyMembershipInfo(strFromJson, currentLoyaltyTierCredits, strFromJson2, boolFromJson2, boolFromJson.booleanValue(), loyaltyMonetaryValue, dFromJson, dFromJson2, strFromJson3, tierProgressionCredit, boolFromJson3);
                    }
                    C46471f.m146418a(reader, "loyaltyMembershipActive");
                    throw new KotlinNothingValueException();
            }
        }
    }

    @Override // ma.InterfaceC46460a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public void toJson(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, @NotNull TravelerLoyaltyMembershipInfo value) throws IOException {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        Intrinsics.checkNotNullParameter(value, "value");
        writer.mo193593r0("bookingCurrency");
        C46496r0<String> c46496r0 = C46463b.f186415i;
        c46496r0.toJson(writer, customScalarAdapters, value.getBookingCurrency());
        writer.mo193593r0("currentLoyaltyTierCredits");
        C46463b.m146338b(C46463b.m146339c(C56616ja.f224379a, true)).toJson(writer, customScalarAdapters, value.getCurrentLoyaltyTierCredits());
        writer.mo193593r0("enrolledInRewardsDate");
        c46496r0.toJson(writer, customScalarAdapters, value.getEnrolledInRewardsDate());
        writer.mo193593r0("isAllowedToShopWithPoints");
        C46496r0<Boolean> c46496r02 = C46463b.f186418l;
        c46496r02.toJson(writer, customScalarAdapters, value.getIsAllowedToShopWithPoints());
        writer.mo193593r0("loyaltyMembershipActive");
        C46463b.f186412f.toJson(writer, customScalarAdapters, Boolean.valueOf(value.getLoyaltyMembershipActive()));
        writer.mo193593r0("loyaltyMonetaryValue");
        C46463b.m146338b(C46463b.m146339c(C56628ka.f224405a, true)).toJson(writer, customScalarAdapters, value.getLoyaltyMonetaryValue());
        writer.mo193593r0("loyaltyPointsAvailable");
        C46496r0<Double> c46496r03 = C46463b.f186416j;
        c46496r03.toJson(writer, customScalarAdapters, value.getLoyaltyPointsAvailable());
        writer.mo193593r0("loyaltyPointsPending");
        c46496r03.toJson(writer, customScalarAdapters, value.getLoyaltyPointsPending());
        writer.mo193593r0("membershipTierName");
        c46496r0.toJson(writer, customScalarAdapters, value.getMembershipTierName());
        writer.mo193593r0("tierProgressionCredit");
        C46463b.m146338b(C46463b.m146339c(C56640la.f224448a, true)).toJson(writer, customScalarAdapters, value.getTierProgressionCredit());
        writer.mo193593r0("isUserOneKey");
        c46496r02.toJson(writer, customScalarAdapters, value.getIsUserOneKey());
    }
}
