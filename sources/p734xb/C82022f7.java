package p734xb;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expedia.productdetails.navigation.ProductDetailsNavigationKt;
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
import org.jetbrains.annotations.NotNull;
import p699wb.CreditCardRewardsActivityQuery;
import qa.InterfaceC62144f;
import qa.InterfaceC62145g;

/* compiled from: CreditCardRewardsActivityQuery_ResponseAdapter.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, m122960d2 = {"Lxb/f7;", "Lma/a;", "Lwb/e0$c;", "<init>", "()V", "Lqa/f;", "reader", "Lma/c0;", "customScalarAdapters", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lqa/f;Lma/c0;)Lwb/e0$c;", "Lqa/g;", "writer", "value", "", "b", "(Lqa/g;Lma/c0;Lwb/e0$c;)V", "", "", "Ljava/util/List;", "getRESPONSE_NAMES", "()Ljava/util/List;", "RESPONSE_NAMES", "credit-card_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: xb.f7 */
/* loaded from: classes12.dex */
public final class C82022f7 implements InterfaceC46460a<CreditCardRewardsActivityQuery.CreditCardRewardsActivity> {

    /* renamed from: a */
    @NotNull
    public static final C82022f7 f339083a = new C82022f7();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<String> RESPONSE_NAMES = C41063f.m123530q("title", ProductDetailsNavigationKt.PRODUCT_DETAILS_IMAGE_ARG, "rewardsActivityContent", "impressionAnalytics", "cardIssuerReference");

    /* renamed from: c */
    public static final int f339085c = 8;

    @Override // ma.InterfaceC46460a
    @NotNull
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public CreditCardRewardsActivityQuery.CreditCardRewardsActivity fromJson(@NotNull InterfaceC62144f reader, @NotNull C46466c0 customScalarAdapters) throws IOException {
        Intrinsics.checkNotNullParameter(reader, "reader");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        String strFromJson = null;
        CreditCardRewardsActivityQuery.Image image = null;
        CreditCardRewardsActivityQuery.RewardsActivityContent rewardsActivityContent = null;
        CreditCardRewardsActivityQuery.ImpressionAnalytics impressionAnalytics = null;
        CreditCardRewardsActivityQuery.CardIssuerReference cardIssuerReference = null;
        while (true) {
            int iSelectName = reader.selectName(RESPONSE_NAMES);
            if (iSelectName == 0) {
                strFromJson = C46463b.f186407a.fromJson(reader, customScalarAdapters);
            } else if (iSelectName == 1) {
                image = (CreditCardRewardsActivityQuery.Image) C46463b.m146339c(C82062h7.f339189a, true).fromJson(reader, customScalarAdapters);
            } else if (iSelectName == 2) {
                rewardsActivityContent = (CreditCardRewardsActivityQuery.RewardsActivityContent) C46463b.m146339c(C82101j7.f339298a, true).fromJson(reader, customScalarAdapters);
            } else if (iSelectName == 3) {
                impressionAnalytics = (CreditCardRewardsActivityQuery.ImpressionAnalytics) C46463b.m146338b(C46463b.m146339c(C82082i7.f339243a, true)).fromJson(reader, customScalarAdapters);
            } else {
                if (iSelectName != 4) {
                    break;
                }
                cardIssuerReference = (CreditCardRewardsActivityQuery.CardIssuerReference) C46463b.m146339c(C82002e7.f339025a, true).fromJson(reader, customScalarAdapters);
            }
        }
        if (strFromJson == null) {
            C46471f.m146418a(reader, "title");
            throw new KotlinNothingValueException();
        }
        if (image == null) {
            C46471f.m146418a(reader, ProductDetailsNavigationKt.PRODUCT_DETAILS_IMAGE_ARG);
            throw new KotlinNothingValueException();
        }
        if (rewardsActivityContent == null) {
            C46471f.m146418a(reader, "rewardsActivityContent");
            throw new KotlinNothingValueException();
        }
        if (cardIssuerReference != null) {
            return new CreditCardRewardsActivityQuery.CreditCardRewardsActivity(strFromJson, image, rewardsActivityContent, impressionAnalytics, cardIssuerReference);
        }
        C46471f.m146418a(reader, "cardIssuerReference");
        throw new KotlinNothingValueException();
    }

    @Override // ma.InterfaceC46460a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public void toJson(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, @NotNull CreditCardRewardsActivityQuery.CreditCardRewardsActivity value) throws IOException {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        Intrinsics.checkNotNullParameter(value, "value");
        writer.mo193593r0("title");
        C46463b.f186407a.toJson(writer, customScalarAdapters, value.getTitle());
        writer.mo193593r0(ProductDetailsNavigationKt.PRODUCT_DETAILS_IMAGE_ARG);
        C46463b.m146339c(C82062h7.f339189a, true).toJson(writer, customScalarAdapters, value.getImage());
        writer.mo193593r0("rewardsActivityContent");
        C46463b.m146339c(C82101j7.f339298a, true).toJson(writer, customScalarAdapters, value.getRewardsActivityContent());
        writer.mo193593r0("impressionAnalytics");
        C46463b.m146338b(C46463b.m146339c(C82082i7.f339243a, true)).toJson(writer, customScalarAdapters, value.getImpressionAnalytics());
        writer.mo193593r0("cardIssuerReference");
        C46463b.m146339c(C82002e7.f339025a, true).toJson(writer, customScalarAdapters, value.getCardIssuerReference());
    }
}
