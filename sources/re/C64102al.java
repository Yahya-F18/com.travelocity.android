package re;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expedia.productdetails.navigation.ProductDetailsNavigationKt;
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
import org.jetbrains.annotations.NotNull;
import qa.InterfaceC62144f;
import qa.InterfaceC62145g;
import re.CreditCardApplicationFormBenefitHeader;

/* compiled from: CreditCardApplicationFormBenefitHeaderImpl_ResponseAdapter.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, m122960d2 = {"Lre/al;", "Lma/a;", "Lre/yk;", "<init>", "()V", "Lqa/f;", "reader", "Lma/c0;", "customScalarAdapters", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lqa/f;Lma/c0;)Lre/yk;", "Lqa/g;", "writer", "value", "", "b", "(Lqa/g;Lma/c0;Lre/yk;)V", "", "", "Ljava/util/List;", "getRESPONSE_NAMES", "()Ljava/util/List;", "RESPONSE_NAMES", "credit-card_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: re.al */
/* loaded from: classes13.dex */
public final class C64102al implements InterfaceC46460a<CreditCardApplicationFormBenefitHeader> {

    /* renamed from: a */
    @NotNull
    public static final C64102al f255662a = new C64102al();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<String> RESPONSE_NAMES = C41063f.m123530q("cardLink", "disclaimer", "earningDetails", "footer", "headingDetails", ProductDetailsNavigationKt.PRODUCT_DETAILS_IMAGE_ARG, OTUXParamsKeys.OT_UX_LINKS);

    /* renamed from: c */
    public static final int f255664c = 8;

    @Override // ma.InterfaceC46460a
    @NotNull
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public CreditCardApplicationFormBenefitHeader fromJson(@NotNull InterfaceC62144f reader, @NotNull C46466c0 customScalarAdapters) {
        Intrinsics.checkNotNullParameter(reader, "reader");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        CreditCardApplicationFormBenefitHeader.CardLink cardLink = null;
        List list = null;
        List listFromJson = null;
        String strFromJson = null;
        CreditCardApplicationFormBenefitHeader.HeadingDetails headingDetails = null;
        CreditCardApplicationFormBenefitHeader.Image image = null;
        List list2 = null;
        while (true) {
            switch (reader.selectName(RESPONSE_NAMES)) {
                case 0:
                    cardLink = (CreditCardApplicationFormBenefitHeader.CardLink) C46463b.m146339c(C65288zk.f261572a, true).fromJson(reader, customScalarAdapters);
                    break;
                case 1:
                    list = (List) C46463b.m146338b(C46463b.m146337a(C46463b.m146339c(C64150bl.f255889a, true))).fromJson(reader, customScalarAdapters);
                    break;
                case 2:
                    listFromJson = C46463b.m146337a(C46463b.m146339c(C64201cl.f256177a, true)).fromJson(reader, customScalarAdapters);
                    break;
                case 3:
                    strFromJson = C46463b.f186415i.fromJson(reader, customScalarAdapters);
                    break;
                case 4:
                    headingDetails = (CreditCardApplicationFormBenefitHeader.HeadingDetails) C46463b.m146339c(C64240dl.f256414a, true).fromJson(reader, customScalarAdapters);
                    break;
                case 5:
                    image = (CreditCardApplicationFormBenefitHeader.Image) C46463b.m146339c(C64292el.f256642a, true).fromJson(reader, customScalarAdapters);
                    break;
                case 6:
                    list2 = (List) C46463b.m146338b(C46463b.m146337a(C46463b.m146339c(C64339fl.f256836a, true))).fromJson(reader, customScalarAdapters);
                    break;
                default:
                    if (cardLink == null) {
                        C46471f.m146418a(reader, "cardLink");
                        throw new KotlinNothingValueException();
                    }
                    if (listFromJson == null) {
                        C46471f.m146418a(reader, "earningDetails");
                        throw new KotlinNothingValueException();
                    }
                    if (headingDetails == null) {
                        C46471f.m146418a(reader, "headingDetails");
                        throw new KotlinNothingValueException();
                    }
                    if (image != null) {
                        return new CreditCardApplicationFormBenefitHeader(cardLink, list, listFromJson, strFromJson, headingDetails, image, list2);
                    }
                    C46471f.m146418a(reader, ProductDetailsNavigationKt.PRODUCT_DETAILS_IMAGE_ARG);
                    throw new KotlinNothingValueException();
            }
        }
    }

    @Override // ma.InterfaceC46460a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public void toJson(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, @NotNull CreditCardApplicationFormBenefitHeader value) throws IOException {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        Intrinsics.checkNotNullParameter(value, "value");
        writer.mo193593r0("cardLink");
        C46463b.m146339c(C65288zk.f261572a, true).toJson(writer, customScalarAdapters, value.getCardLink());
        writer.mo193593r0("disclaimer");
        C46463b.m146338b(C46463b.m146337a(C46463b.m146339c(C64150bl.f255889a, true))).toJson(writer, customScalarAdapters, value.m203993b());
        writer.mo193593r0("earningDetails");
        C46463b.m146337a(C46463b.m146339c(C64201cl.f256177a, true)).toJson(writer, customScalarAdapters, value.m203994c());
        writer.mo193593r0("footer");
        C46463b.f186415i.toJson(writer, customScalarAdapters, value.getFooter());
        writer.mo193593r0("headingDetails");
        C46463b.m146339c(C64240dl.f256414a, true).toJson(writer, customScalarAdapters, value.getHeadingDetails());
        writer.mo193593r0(ProductDetailsNavigationKt.PRODUCT_DETAILS_IMAGE_ARG);
        C46463b.m146339c(C64292el.f256642a, true).toJson(writer, customScalarAdapters, value.getImage());
        writer.mo193593r0(OTUXParamsKeys.OT_UX_LINKS);
        C46463b.m146338b(C46463b.m146337a(C46463b.m146339c(C64339fl.f256836a, true))).toJson(writer, customScalarAdapters, value.m203998g());
    }
}
