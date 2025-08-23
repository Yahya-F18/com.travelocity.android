package p237fc;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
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
import p237fc.AffiliatesTravelerCollectionItemLodgingInfoFragment;
import qa.InterfaceC62144f;
import qa.InterfaceC62145g;

/* compiled from: AffiliatesTravelerCollectionItemLodgingInfoFragmentImpl_ResponseAdapter.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, m122960d2 = {"Lfc/m3;", "Lma/a;", "Lfc/l3;", "<init>", "()V", "Lqa/f;", "reader", "Lma/c0;", "customScalarAdapters", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lqa/f;Lma/c0;)Lfc/l3;", "Lqa/g;", "writer", "value", "", "b", "(Lqa/g;Lma/c0;Lfc/l3;)V", "", "", "Ljava/util/List;", "getRESPONSE_NAMES", "()Ljava/util/List;", "RESPONSE_NAMES", "affiliate_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: fc.m3 */
/* loaded from: classes12.dex */
public final class C26838m3 implements InterfaceC46460a<AffiliatesTravelerCollectionItemLodgingInfoFragment> {

    /* renamed from: a */
    @NotNull
    public static final C26838m3 f98269a = new C26838m3();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<String> RESPONSE_NAMES = C41063f.m123530q("city", "priceSummary", "rating", "priceSection", "ratingDescription", "visuallyHiddenPropertyDetailsHeadingAccessibilityLabel");

    /* renamed from: c */
    public static final int f98271c = 8;

    @Override // ma.InterfaceC46460a
    @NotNull
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public AffiliatesTravelerCollectionItemLodgingInfoFragment fromJson(@NotNull InterfaceC62144f reader, @NotNull C46466c0 customScalarAdapters) throws IOException {
        Intrinsics.checkNotNullParameter(reader, "reader");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        String strFromJson = null;
        AffiliatesTravelerCollectionItemLodgingInfoFragment.PriceSummary priceSummary = null;
        AffiliatesTravelerCollectionItemLodgingInfoFragment.Rating rating = null;
        AffiliatesTravelerCollectionItemLodgingInfoFragment.PriceSection priceSection = null;
        String strFromJson2 = null;
        String strFromJson3 = null;
        while (true) {
            int iSelectName = reader.selectName(RESPONSE_NAMES);
            if (iSelectName == 0) {
                strFromJson = C46463b.f186415i.fromJson(reader, customScalarAdapters);
            } else if (iSelectName == 1) {
                priceSummary = (AffiliatesTravelerCollectionItemLodgingInfoFragment.PriceSummary) C46463b.m146338b(C46463b.m146339c(C26856o3.f98323a, true)).fromJson(reader, customScalarAdapters);
            } else if (iSelectName == 2) {
                rating = (AffiliatesTravelerCollectionItemLodgingInfoFragment.Rating) C46463b.m146338b(C46463b.m146339c(C26865p3.f98356a, true)).fromJson(reader, customScalarAdapters);
            } else if (iSelectName == 3) {
                priceSection = (AffiliatesTravelerCollectionItemLodgingInfoFragment.PriceSection) C46463b.m146338b(C46463b.m146339c(C26847n3.f98296a, true)).fromJson(reader, customScalarAdapters);
            } else if (iSelectName == 4) {
                strFromJson2 = C46463b.f186415i.fromJson(reader, customScalarAdapters);
            } else {
                if (iSelectName != 5) {
                    return new AffiliatesTravelerCollectionItemLodgingInfoFragment(strFromJson, priceSummary, rating, priceSection, strFromJson2, strFromJson3);
                }
                strFromJson3 = C46463b.f186415i.fromJson(reader, customScalarAdapters);
            }
        }
    }

    @Override // ma.InterfaceC46460a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public void toJson(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, @NotNull AffiliatesTravelerCollectionItemLodgingInfoFragment value) throws IOException {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        Intrinsics.checkNotNullParameter(value, "value");
        writer.mo193593r0("city");
        C46496r0<String> c46496r0 = C46463b.f186415i;
        c46496r0.toJson(writer, customScalarAdapters, value.getCity());
        writer.mo193593r0("priceSummary");
        C46463b.m146338b(C46463b.m146339c(C26856o3.f98323a, true)).toJson(writer, customScalarAdapters, value.getPriceSummary());
        writer.mo193593r0("rating");
        C46463b.m146338b(C46463b.m146339c(C26865p3.f98356a, true)).toJson(writer, customScalarAdapters, value.getRating());
        writer.mo193593r0("priceSection");
        C46463b.m146338b(C46463b.m146339c(C26847n3.f98296a, true)).toJson(writer, customScalarAdapters, value.getPriceSection());
        writer.mo193593r0("ratingDescription");
        c46496r0.toJson(writer, customScalarAdapters, value.getRatingDescription());
        writer.mo193593r0("visuallyHiddenPropertyDetailsHeadingAccessibilityLabel");
        c46496r0.toJson(writer, customScalarAdapters, value.getVisuallyHiddenPropertyDetailsHeadingAccessibilityLabel());
    }
}
