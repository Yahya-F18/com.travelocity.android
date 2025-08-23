package re;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys;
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
import re.CreditCardApplicationBenefit;

/* compiled from: CreditCardApplicationBenefitImpl_ResponseAdapter.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, m122960d2 = {"Lre/qk;", "Lma/a;", "Lre/nj;", "<init>", "()V", "Lqa/f;", "reader", "Lma/c0;", "customScalarAdapters", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lqa/f;Lma/c0;)Lre/nj;", "Lqa/g;", "writer", "value", "", "b", "(Lqa/g;Lma/c0;Lre/nj;)V", "", "", "Ljava/util/List;", "getRESPONSE_NAMES", "()Ljava/util/List;", "RESPONSE_NAMES", "credit-card_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: re.qk */
/* loaded from: classes13.dex */
public final class C64869qk implements InterfaceC46460a<CreditCardApplicationBenefit> {

    /* renamed from: a */
    @NotNull
    public static final C64869qk f259468a = new C64869qk();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<String> RESPONSE_NAMES = C41063f.m123530q("__typename", "backgroundImage", "cardImage", "title", "cardFeeLink", "benefitDetails", OTUXParamsKeys.OT_UX_LINKS, "applyButton", "disclaimer", "cardType");

    /* renamed from: c */
    public static final int f259470c = 8;

    @Override // ma.InterfaceC46460a
    @NotNull
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public CreditCardApplicationBenefit fromJson(@NotNull InterfaceC62144f reader, @NotNull C46466c0 customScalarAdapters) {
        Intrinsics.checkNotNullParameter(reader, "reader");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        String strFromJson = null;
        CreditCardApplicationBenefit.BackgroundImage backgroundImage = null;
        CreditCardApplicationBenefit.CardImage cardImage = null;
        CreditCardApplicationBenefit.Title title = null;
        CreditCardApplicationBenefit.CardFeeLink cardFeeLink = null;
        List listFromJson = null;
        List list = null;
        CreditCardApplicationBenefit.ApplyButton applyButton = null;
        List list2 = null;
        md0.pa0 pa0VarFromJson = null;
        while (true) {
            switch (reader.selectName(RESPONSE_NAMES)) {
                case 0:
                    strFromJson = C46463b.f186407a.fromJson(reader, customScalarAdapters);
                    break;
                case 1:
                    backgroundImage = (CreditCardApplicationBenefit.BackgroundImage) C46463b.m146339c(C64659mk.f258464a, true).fromJson(reader, customScalarAdapters);
                    break;
                case 2:
                    cardImage = (CreditCardApplicationBenefit.CardImage) C46463b.m146339c(C64832pk.f259252a, true).fromJson(reader, customScalarAdapters);
                    break;
                case 3:
                    title = (CreditCardApplicationBenefit.Title) C46463b.m146339c(C65002tk.f260129a, true).fromJson(reader, customScalarAdapters);
                    break;
                case 4:
                    cardFeeLink = (CreditCardApplicationBenefit.CardFeeLink) C46463b.m146339c(C64781ok.f259004a, true).fromJson(reader, customScalarAdapters);
                    break;
                case 5:
                    listFromJson = C46463b.m146337a(C46463b.m146339c(C64727nk.f258754a, true)).fromJson(reader, customScalarAdapters);
                    break;
                case 6:
                    list = (List) C46463b.m146338b(C46463b.m146337a(C46463b.m146339c(C64958sk.f259902a, true))).fromJson(reader, customScalarAdapters);
                    break;
                case 7:
                    applyButton = (CreditCardApplicationBenefit.ApplyButton) C46463b.m146339c(C64622lk.f258252a, true).fromJson(reader, customScalarAdapters);
                    break;
                case 8:
                    list2 = (List) C46463b.m146338b(C46463b.m146337a(C46463b.m146339c(C64913rk.f259694a, true))).fromJson(reader, customScalarAdapters);
                    break;
                case 9:
                    pa0VarFromJson = C54317j7.f216713a.fromJson(reader, customScalarAdapters);
                    break;
                default:
                    if (strFromJson == null) {
                        C46471f.m146418a(reader, "__typename");
                        throw new KotlinNothingValueException();
                    }
                    if (backgroundImage == null) {
                        C46471f.m146418a(reader, "backgroundImage");
                        throw new KotlinNothingValueException();
                    }
                    if (cardImage == null) {
                        C46471f.m146418a(reader, "cardImage");
                        throw new KotlinNothingValueException();
                    }
                    if (title == null) {
                        C46471f.m146418a(reader, "title");
                        throw new KotlinNothingValueException();
                    }
                    if (cardFeeLink == null) {
                        C46471f.m146418a(reader, "cardFeeLink");
                        throw new KotlinNothingValueException();
                    }
                    if (listFromJson == null) {
                        C46471f.m146418a(reader, "benefitDetails");
                        throw new KotlinNothingValueException();
                    }
                    if (applyButton == null) {
                        C46471f.m146418a(reader, "applyButton");
                        throw new KotlinNothingValueException();
                    }
                    if (pa0VarFromJson != null) {
                        return new CreditCardApplicationBenefit(strFromJson, backgroundImage, cardImage, title, cardFeeLink, listFromJson, list, applyButton, list2, pa0VarFromJson);
                    }
                    C46471f.m146418a(reader, "cardType");
                    throw new KotlinNothingValueException();
            }
        }
    }

    @Override // ma.InterfaceC46460a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public void toJson(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, @NotNull CreditCardApplicationBenefit value) {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        Intrinsics.checkNotNullParameter(value, "value");
        writer.mo193593r0("__typename");
        C46463b.f186407a.toJson(writer, customScalarAdapters, value.get__typename());
        writer.mo193593r0("backgroundImage");
        C46463b.m146339c(C64659mk.f258464a, true).toJson(writer, customScalarAdapters, value.getBackgroundImage());
        writer.mo193593r0("cardImage");
        C46463b.m146339c(C64832pk.f259252a, true).toJson(writer, customScalarAdapters, value.getCardImage());
        writer.mo193593r0("title");
        C46463b.m146339c(C65002tk.f260129a, true).toJson(writer, customScalarAdapters, value.getTitle());
        writer.mo193593r0("cardFeeLink");
        C46463b.m146339c(C64781ok.f259004a, true).toJson(writer, customScalarAdapters, value.getCardFeeLink());
        writer.mo193593r0("benefitDetails");
        C46463b.m146337a(C46463b.m146339c(C64727nk.f258754a, true)).toJson(writer, customScalarAdapters, value.m201903c());
        writer.mo193593r0(OTUXParamsKeys.OT_UX_LINKS);
        C46463b.m146338b(C46463b.m146337a(C46463b.m146339c(C64958sk.f259902a, true))).toJson(writer, customScalarAdapters, value.m201908h());
        writer.mo193593r0("applyButton");
        C46463b.m146339c(C64622lk.f258252a, true).toJson(writer, customScalarAdapters, value.getApplyButton());
        writer.mo193593r0("disclaimer");
        C46463b.m146338b(C46463b.m146337a(C46463b.m146339c(C64913rk.f259694a, true))).toJson(writer, customScalarAdapters, value.m201907g());
        writer.mo193593r0("cardType");
        C54317j7.f216713a.toJson(writer, customScalarAdapters, value.getCardType());
    }
}
