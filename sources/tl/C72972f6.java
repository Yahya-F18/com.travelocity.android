package tl;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expedia.productdetails.navigation.ProductDetailsNavigationKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.TextNodeElement;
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
import tl.CarRecommendationCard;

/* compiled from: CarRecommendationCardImpl_ResponseAdapter.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, m122960d2 = {"Ltl/f6;", "Lma/a;", "Ltl/w4$h0;", "<init>", "()V", "Lqa/f;", "reader", "Lma/c0;", "customScalarAdapters", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lqa/f;Lma/c0;)Ltl/w4$h0;", "Lqa/g;", "writer", "value", "", "b", "(Lqa/g;Lma/c0;Ltl/w4$h0;)V", "", "", "Ljava/util/List;", "getRESPONSE_NAMES", "()Ljava/util/List;", "RESPONSE_NAMES", "cars_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: tl.f6 */
/* loaded from: classes14.dex */
public final class C72972f6 implements InterfaceC46460a<CarRecommendationCard.OnPartnerRecommendationDialog> {

    /* renamed from: a */
    @NotNull
    public static final C72972f6 f294557a = new C72972f6();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<String> RESPONSE_NAMES = C41063f.m123530q("title", "subTitle", TextNodeElement.JSON_PROPERTY_TEXT, "button", "closeDialog", "content", ProductDetailsNavigationKt.PRODUCT_DETAILS_IMAGE_ARG);

    /* renamed from: c */
    public static final int f294559c = 8;

    @Override // ma.InterfaceC46460a
    @NotNull
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public CarRecommendationCard.OnPartnerRecommendationDialog fromJson(@NotNull InterfaceC62144f reader, @NotNull C46466c0 customScalarAdapters) {
        Intrinsics.checkNotNullParameter(reader, "reader");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        CarRecommendationCard.Title1 title1 = null;
        CarRecommendationCard.SubTitle subTitle = null;
        List listFromJson = null;
        CarRecommendationCard.Button1 button1 = null;
        CarRecommendationCard.CloseDialog closeDialog = null;
        CarRecommendationCard.Content content = null;
        CarRecommendationCard.Image1 image1 = null;
        while (true) {
            switch (reader.selectName(RESPONSE_NAMES)) {
                case 0:
                    title1 = (CarRecommendationCard.Title1) C46463b.m146339c(C73092p6.f295081a, true).fromJson(reader, customScalarAdapters);
                    break;
                case 1:
                    subTitle = (CarRecommendationCard.SubTitle) C46463b.m146339c(C73056m6.f294892a, true).fromJson(reader, customScalarAdapters);
                    break;
                case 2:
                    listFromJson = C46463b.m146337a(C46463b.m146337a(C46463b.m146339c(C73068n6.f294961a, true))).fromJson(reader, customScalarAdapters);
                    break;
                case 3:
                    button1 = (CarRecommendationCard.Button1) C46463b.m146339c(C72983g5.f294619a, true).fromJson(reader, customScalarAdapters);
                    break;
                case 4:
                    closeDialog = (CarRecommendationCard.CloseDialog) C46463b.m146339c(C73043l5.f294822a, true).fromJson(reader, customScalarAdapters);
                    break;
                case 5:
                    content = (CarRecommendationCard.Content) C46463b.m146339c(C73067n5.f294958a, true).fromJson(reader, customScalarAdapters);
                    break;
                case 6:
                    image1 = (CarRecommendationCard.Image1) C46463b.m146339c(C73171w5.f295548a, true).fromJson(reader, customScalarAdapters);
                    break;
                default:
                    if (title1 == null) {
                        C46471f.m146418a(reader, "title");
                        throw new KotlinNothingValueException();
                    }
                    if (subTitle == null) {
                        C46471f.m146418a(reader, "subTitle");
                        throw new KotlinNothingValueException();
                    }
                    if (listFromJson == null) {
                        C46471f.m146418a(reader, TextNodeElement.JSON_PROPERTY_TEXT);
                        throw new KotlinNothingValueException();
                    }
                    if (button1 == null) {
                        C46471f.m146418a(reader, "button");
                        throw new KotlinNothingValueException();
                    }
                    if (closeDialog == null) {
                        C46471f.m146418a(reader, "closeDialog");
                        throw new KotlinNothingValueException();
                    }
                    if (content == null) {
                        C46471f.m146418a(reader, "content");
                        throw new KotlinNothingValueException();
                    }
                    if (image1 != null) {
                        return new CarRecommendationCard.OnPartnerRecommendationDialog(title1, subTitle, listFromJson, button1, closeDialog, content, image1);
                    }
                    C46471f.m146418a(reader, ProductDetailsNavigationKt.PRODUCT_DETAILS_IMAGE_ARG);
                    throw new KotlinNothingValueException();
            }
        }
    }

    @Override // ma.InterfaceC46460a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public void toJson(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, @NotNull CarRecommendationCard.OnPartnerRecommendationDialog value) throws IOException {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        Intrinsics.checkNotNullParameter(value, "value");
        writer.mo193593r0("title");
        C46463b.m146339c(C73092p6.f295081a, true).toJson(writer, customScalarAdapters, value.getTitle());
        writer.mo193593r0("subTitle");
        C46463b.m146339c(C73056m6.f294892a, true).toJson(writer, customScalarAdapters, value.getSubTitle());
        writer.mo193593r0(TextNodeElement.JSON_PROPERTY_TEXT);
        C46463b.m146337a(C46463b.m146337a(C46463b.m146339c(C73068n6.f294961a, true))).toJson(writer, customScalarAdapters, value.m230566f());
        writer.mo193593r0("button");
        C46463b.m146339c(C72983g5.f294619a, true).toJson(writer, customScalarAdapters, value.getButton());
        writer.mo193593r0("closeDialog");
        C46463b.m146339c(C73043l5.f294822a, true).toJson(writer, customScalarAdapters, value.getCloseDialog());
        writer.mo193593r0("content");
        C46463b.m146339c(C73067n5.f294958a, true).toJson(writer, customScalarAdapters, value.getContent());
        writer.mo193593r0(ProductDetailsNavigationKt.PRODUCT_DETAILS_IMAGE_ARG);
        C46463b.m146339c(C73171w5.f295548a, true).toJson(writer, customScalarAdapters, value.getImage());
    }
}
