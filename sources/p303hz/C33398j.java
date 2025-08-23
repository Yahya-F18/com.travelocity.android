package p303hz;

import com.expedia.bookings.growth.providers.GrowthMobileProviderImpl;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expedia.productdetails.navigation.ProductDetailsNavigationKt;
import java.io.IOException;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.C41063f;
import kotlin.jvm.internal.Intrinsics;
import ma.C46463b;
import ma.C46466c0;
import ma.C46496r0;
import ma.InterfaceC46460a;
import org.jetbrains.annotations.NotNull;
import p303hz.ExploreCard;
import qa.InterfaceC62144f;
import qa.InterfaceC62145g;

/* compiled from: ExploreCardImpl_ResponseAdapter.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, m122960d2 = {"Lhz/j;", "Lma/a;", "Lhz/h;", "<init>", "()V", "Lqa/f;", "reader", "Lma/c0;", "customScalarAdapters", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lqa/f;Lma/c0;)Lhz/h;", "Lqa/g;", "writer", "value", "", "b", "(Lqa/g;Lma/c0;Lhz/h;)V", "", "", "Ljava/util/List;", "getRESPONSE_NAMES", "()Ljava/util/List;", "RESPONSE_NAMES", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: hz.j */
/* loaded from: classes15.dex */
public final class C33398j implements InterfaceC46460a<ExploreCard> {

    /* renamed from: a */
    @NotNull
    public static final C33398j f125959a = new C33398j();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<String> RESPONSE_NAMES = C41063f.m123530q("button", "heading", ProductDetailsNavigationKt.PRODUCT_DETAILS_IMAGE_ARG, "impressionAnalytics", "interactionAnalytics", GrowthMobileProviderImpl.MESSAGE);

    @Override // ma.InterfaceC46460a
    @NotNull
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public ExploreCard fromJson(@NotNull InterfaceC62144f reader, @NotNull C46466c0 customScalarAdapters) throws IOException {
        Intrinsics.checkNotNullParameter(reader, "reader");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        ExploreCard.Button button = null;
        String strFromJson = null;
        ExploreCard.Image image = null;
        ExploreCard.ImpressionAnalytics impressionAnalytics = null;
        ExploreCard.InteractionAnalytics interactionAnalytics = null;
        String strFromJson2 = null;
        while (true) {
            int iSelectName = reader.selectName(RESPONSE_NAMES);
            if (iSelectName == 0) {
                button = (ExploreCard.Button) C46463b.m146338b(C46463b.m146339c(C33397i.f125957a, true)).fromJson(reader, customScalarAdapters);
            } else if (iSelectName == 1) {
                strFromJson = C46463b.f186415i.fromJson(reader, customScalarAdapters);
            } else if (iSelectName == 2) {
                image = (ExploreCard.Image) C46463b.m146338b(C46463b.m146339c(C33399k.f125961a, true)).fromJson(reader, customScalarAdapters);
            } else if (iSelectName == 3) {
                impressionAnalytics = (ExploreCard.ImpressionAnalytics) C46463b.m146338b(C46463b.m146339c(C33400l.f125963a, true)).fromJson(reader, customScalarAdapters);
            } else if (iSelectName == 4) {
                interactionAnalytics = (ExploreCard.InteractionAnalytics) C46463b.m146338b(C46463b.m146339c(C33401m.f125965a, true)).fromJson(reader, customScalarAdapters);
            } else {
                if (iSelectName != 5) {
                    return new ExploreCard(button, strFromJson, image, impressionAnalytics, interactionAnalytics, strFromJson2);
                }
                strFromJson2 = C46463b.f186415i.fromJson(reader, customScalarAdapters);
            }
        }
    }

    @Override // ma.InterfaceC46460a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public void toJson(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, @NotNull ExploreCard value) throws IOException {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        Intrinsics.checkNotNullParameter(value, "value");
        writer.mo193593r0("button");
        C46463b.m146338b(C46463b.m146339c(C33397i.f125957a, true)).toJson(writer, customScalarAdapters, value.getButton());
        writer.mo193593r0("heading");
        C46496r0<String> c46496r0 = C46463b.f186415i;
        c46496r0.toJson(writer, customScalarAdapters, value.getHeading());
        writer.mo193593r0(ProductDetailsNavigationKt.PRODUCT_DETAILS_IMAGE_ARG);
        C46463b.m146338b(C46463b.m146339c(C33399k.f125961a, true)).toJson(writer, customScalarAdapters, value.getImage());
        writer.mo193593r0("impressionAnalytics");
        C46463b.m146338b(C46463b.m146339c(C33400l.f125963a, true)).toJson(writer, customScalarAdapters, value.getImpressionAnalytics());
        writer.mo193593r0("interactionAnalytics");
        C46463b.m146338b(C46463b.m146339c(C33401m.f125965a, true)).toJson(writer, customScalarAdapters, value.getInteractionAnalytics());
        writer.mo193593r0(GrowthMobileProviderImpl.MESSAGE);
        c46496r0.toJson(writer, customScalarAdapters, value.getMessage());
    }
}
