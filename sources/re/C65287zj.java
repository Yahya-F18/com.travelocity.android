package re;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys;
import java.io.IOException;
import java.util.List;
import kotlin.KotlinNothingValueException;
import kotlin.Metadata;
import kotlin.collections.C41063f;
import kotlin.jvm.internal.Intrinsics;
import ma.C46463b;
import ma.C46466c0;
import ma.C46471f;
import ma.InterfaceC46460a;
import nd0.C54317j7;
import org.jetbrains.annotations.NotNull;
import qa.InterfaceC62144f;
import qa.InterfaceC62145g;
import re.CreditCardApplicationBenefitCardInfo;

/* compiled from: CreditCardApplicationBenefitCardInfoImpl_ResponseAdapter.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, m122960d2 = {"Lre/zj;", "Lma/a;", "Lre/sj;", "<init>", "()V", "Lqa/f;", "reader", "Lma/c0;", "customScalarAdapters", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lqa/f;Lma/c0;)Lre/sj;", "Lqa/g;", "writer", "value", "", "b", "(Lqa/g;Lma/c0;Lre/sj;)V", "", "", "Ljava/util/List;", "getRESPONSE_NAMES", "()Ljava/util/List;", "RESPONSE_NAMES", "credit-card_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: re.zj */
/* loaded from: classes13.dex */
public final class C65287zj implements InterfaceC46460a<CreditCardApplicationBenefitCardInfo> {

    /* renamed from: a */
    @NotNull
    public static final C65287zj f261569a = new C65287zj();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<String> RESPONSE_NAMES = C41063f.m123530q("cardImage", "heading", "cardFeeLink", "benefitDetails", OTUXParamsKeys.OT_UX_LINKS, "applyButton", "anniversaryBonus", "cardType", "badge");

    /* renamed from: c */
    public static final int f261571c = 8;

    @Override // ma.InterfaceC46460a
    @NotNull
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public CreditCardApplicationBenefitCardInfo fromJson(@NotNull InterfaceC62144f reader, @NotNull C46466c0 customScalarAdapters) throws IOException {
        Intrinsics.checkNotNullParameter(reader, "reader");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        CreditCardApplicationBenefitCardInfo.CardImage cardImage = null;
        CreditCardApplicationBenefitCardInfo.Heading heading = null;
        CreditCardApplicationBenefitCardInfo.CardFeeLink cardFeeLink = null;
        CreditCardApplicationBenefitCardInfo.BenefitDetails benefitDetails = null;
        List list = null;
        CreditCardApplicationBenefitCardInfo.ApplyButton applyButton = null;
        CreditCardApplicationBenefitCardInfo.AnniversaryBonus anniversaryBonus = null;
        md0.pa0 pa0VarFromJson = null;
        CreditCardApplicationBenefitCardInfo.Badge badge = null;
        while (true) {
            switch (reader.selectName(RESPONSE_NAMES)) {
                case 0:
                    cardImage = (CreditCardApplicationBenefitCardInfo.CardImage) C46463b.m146339c(C65226yj.f261259a, true).fromJson(reader, customScalarAdapters);
                    break;
                case 1:
                    heading = (CreditCardApplicationBenefitCardInfo.Heading) C46463b.m146339c(C64101ak.f255659a, true).fromJson(reader, customScalarAdapters);
                    break;
                case 2:
                    cardFeeLink = (CreditCardApplicationBenefitCardInfo.CardFeeLink) C46463b.m146339c(C65181xj.f261061a, true).fromJson(reader, customScalarAdapters);
                    break;
                case 3:
                    benefitDetails = (CreditCardApplicationBenefitCardInfo.BenefitDetails) C46463b.m146338b(C46463b.m146339c(C65140wj.f260882a, true)).fromJson(reader, customScalarAdapters);
                    break;
                case 4:
                    list = (List) C46463b.m146338b(C46463b.m146337a(C46463b.m146339c(C64149bk.f255886a, true))).fromJson(reader, customScalarAdapters);
                    break;
                case 5:
                    applyButton = (CreditCardApplicationBenefitCardInfo.ApplyButton) C46463b.m146339c(C65046uj.f260394a, true).fromJson(reader, customScalarAdapters);
                    break;
                case 6:
                    anniversaryBonus = (CreditCardApplicationBenefitCardInfo.AnniversaryBonus) C46463b.m146338b(C46463b.m146339c(C65001tj.f260126a, true)).fromJson(reader, customScalarAdapters);
                    break;
                case 7:
                    pa0VarFromJson = C54317j7.f216713a.fromJson(reader, customScalarAdapters);
                    break;
                case 8:
                    badge = (CreditCardApplicationBenefitCardInfo.Badge) C46463b.m146338b(C46463b.m146339c(C65094vj.f260630a, true)).fromJson(reader, customScalarAdapters);
                    break;
                default:
                    if (cardImage == null) {
                        C46471f.m146418a(reader, "cardImage");
                        throw new KotlinNothingValueException();
                    }
                    if (heading == null) {
                        C46471f.m146418a(reader, "heading");
                        throw new KotlinNothingValueException();
                    }
                    if (cardFeeLink == null) {
                        C46471f.m146418a(reader, "cardFeeLink");
                        throw new KotlinNothingValueException();
                    }
                    if (applyButton == null) {
                        C46471f.m146418a(reader, "applyButton");
                        throw new KotlinNothingValueException();
                    }
                    if (pa0VarFromJson != null) {
                        return new CreditCardApplicationBenefitCardInfo(cardImage, heading, cardFeeLink, benefitDetails, list, applyButton, anniversaryBonus, pa0VarFromJson, badge);
                    }
                    C46471f.m146418a(reader, "cardType");
                    throw new KotlinNothingValueException();
            }
        }
    }

    @Override // ma.InterfaceC46460a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public void toJson(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, @NotNull CreditCardApplicationBenefitCardInfo value) throws IOException {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        Intrinsics.checkNotNullParameter(value, "value");
        writer.mo193593r0("cardImage");
        C46463b.m146339c(C65226yj.f261259a, true).toJson(writer, customScalarAdapters, value.getCardImage());
        writer.mo193593r0("heading");
        C46463b.m146339c(C64101ak.f255659a, true).toJson(writer, customScalarAdapters, value.getHeading());
        writer.mo193593r0("cardFeeLink");
        C46463b.m146339c(C65181xj.f261061a, true).toJson(writer, customScalarAdapters, value.getCardFeeLink());
        writer.mo193593r0("benefitDetails");
        C46463b.m146338b(C46463b.m146339c(C65140wj.f260882a, true)).toJson(writer, customScalarAdapters, value.getBenefitDetails());
        writer.mo193593r0(OTUXParamsKeys.OT_UX_LINKS);
        C46463b.m146338b(C46463b.m146337a(C46463b.m146339c(C64149bk.f255886a, true))).toJson(writer, customScalarAdapters, value.m202862i());
        writer.mo193593r0("applyButton");
        C46463b.m146339c(C65046uj.f260394a, true).toJson(writer, customScalarAdapters, value.getApplyButton());
        writer.mo193593r0("anniversaryBonus");
        C46463b.m146338b(C46463b.m146339c(C65001tj.f260126a, true)).toJson(writer, customScalarAdapters, value.getAnniversaryBonus());
        writer.mo193593r0("cardType");
        C54317j7.f216713a.toJson(writer, customScalarAdapters, value.getCardType());
        writer.mo193593r0("badge");
        C46463b.m146338b(C46463b.m146339c(C65094vj.f260630a, true)).toJson(writer, customScalarAdapters, value.getBadge());
    }
}
