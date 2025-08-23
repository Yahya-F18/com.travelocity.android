package ac;

import ac.AffiliatesCuratedTripLodgingItemFragment;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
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

/* compiled from: AffiliatesCuratedTripLodgingItemFragmentImpl_ResponseAdapter.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, m122960d2 = {"Lac/x1;", "Lma/a;", "Lac/v1;", "<init>", "()V", "Lqa/f;", "reader", "Lma/c0;", "customScalarAdapters", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lqa/f;Lma/c0;)Lac/v1;", "Lqa/g;", "writer", "value", "", "b", "(Lqa/g;Lma/c0;Lac/v1;)V", "", "", "Ljava/util/List;", "getRESPONSE_NAMES", "()Ljava/util/List;", "RESPONSE_NAMES", "affiliate_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: ac.x1 */
/* loaded from: classes12.dex */
public final class C0618x1 implements InterfaceC46460a<AffiliatesCuratedTripLodgingItemFragment> {

    /* renamed from: a */
    @NotNull
    public static final C0618x1 f3025a = new C0618x1();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<String> RESPONSE_NAMES = C41063f.m123530q("itemId", "name", "ctaButton", "descriptionContent", "avatar", "media", "productInfo", "tripsSaveItem");

    /* renamed from: c */
    public static final int f3027c = 8;

    @Override // ma.InterfaceC46460a
    @NotNull
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public AffiliatesCuratedTripLodgingItemFragment fromJson(@NotNull InterfaceC62144f reader, @NotNull C46466c0 customScalarAdapters) {
        Intrinsics.checkNotNullParameter(reader, "reader");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        String strFromJson = null;
        String strFromJson2 = null;
        AffiliatesCuratedTripLodgingItemFragment.CtaButton ctaButton = null;
        AffiliatesCuratedTripLodgingItemFragment.DescriptionContent descriptionContent = null;
        AffiliatesCuratedTripLodgingItemFragment.Avatar avatar = null;
        AffiliatesCuratedTripLodgingItemFragment.Media media = null;
        AffiliatesCuratedTripLodgingItemFragment.ProductInfo productInfo = null;
        AffiliatesCuratedTripLodgingItemFragment.TripsSaveItem tripsSaveItem = null;
        while (true) {
            switch (reader.selectName(RESPONSE_NAMES)) {
                case 0:
                    strFromJson = C46463b.f186407a.fromJson(reader, customScalarAdapters);
                    break;
                case 1:
                    strFromJson2 = C46463b.f186407a.fromJson(reader, customScalarAdapters);
                    break;
                case 2:
                    ctaButton = (AffiliatesCuratedTripLodgingItemFragment.CtaButton) C46463b.m146339c(C0442a2.f2246a, true).fromJson(reader, customScalarAdapters);
                    break;
                case 3:
                    descriptionContent = (AffiliatesCuratedTripLodgingItemFragment.DescriptionContent) C46463b.m146338b(C46463b.m146339c(C0450b2.f2271a, true)).fromJson(reader, customScalarAdapters);
                    break;
                case 4:
                    avatar = (AffiliatesCuratedTripLodgingItemFragment.Avatar) C46463b.m146338b(C46463b.m146339c(C0625y1.f3046a, true)).fromJson(reader, customScalarAdapters);
                    break;
                case 5:
                    media = (AffiliatesCuratedTripLodgingItemFragment.Media) C46463b.m146338b(C46463b.m146339c(C0458c2.f2301a, true)).fromJson(reader, customScalarAdapters);
                    break;
                case 6:
                    productInfo = (AffiliatesCuratedTripLodgingItemFragment.ProductInfo) C46463b.m146338b(C46463b.m146339c(C0474e2.f2351a, true)).fromJson(reader, customScalarAdapters);
                    break;
                case 7:
                    tripsSaveItem = (AffiliatesCuratedTripLodgingItemFragment.TripsSaveItem) C46463b.m146338b(C46463b.m146339c(C0482f2.f2375a, true)).fromJson(reader, customScalarAdapters);
                    break;
                default:
                    if (strFromJson == null) {
                        C46471f.m146418a(reader, "itemId");
                        throw new KotlinNothingValueException();
                    }
                    if (strFromJson2 == null) {
                        C46471f.m146418a(reader, "name");
                        throw new KotlinNothingValueException();
                    }
                    if (ctaButton != null) {
                        return new AffiliatesCuratedTripLodgingItemFragment(strFromJson, strFromJson2, ctaButton, descriptionContent, avatar, media, productInfo, tripsSaveItem);
                    }
                    C46471f.m146418a(reader, "ctaButton");
                    throw new KotlinNothingValueException();
            }
        }
    }

    @Override // ma.InterfaceC46460a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public void toJson(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, @NotNull AffiliatesCuratedTripLodgingItemFragment value) {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        Intrinsics.checkNotNullParameter(value, "value");
        writer.mo193593r0("itemId");
        InterfaceC46460a<String> interfaceC46460a = C46463b.f186407a;
        interfaceC46460a.toJson(writer, customScalarAdapters, value.getItemId());
        writer.mo193593r0("name");
        interfaceC46460a.toJson(writer, customScalarAdapters, value.getName());
        writer.mo193593r0("ctaButton");
        C46463b.m146339c(C0442a2.f2246a, true).toJson(writer, customScalarAdapters, value.getCtaButton());
        writer.mo193593r0("descriptionContent");
        C46463b.m146338b(C46463b.m146339c(C0450b2.f2271a, true)).toJson(writer, customScalarAdapters, value.getDescriptionContent());
        writer.mo193593r0("avatar");
        C46463b.m146338b(C46463b.m146339c(C0625y1.f3046a, true)).toJson(writer, customScalarAdapters, value.getAvatar());
        writer.mo193593r0("media");
        C46463b.m146338b(C46463b.m146339c(C0458c2.f2301a, true)).toJson(writer, customScalarAdapters, value.getMedia());
        writer.mo193593r0("productInfo");
        C46463b.m146338b(C46463b.m146339c(C0474e2.f2351a, true)).toJson(writer, customScalarAdapters, value.getProductInfo());
        writer.mo193593r0("tripsSaveItem");
        C46463b.m146338b(C46463b.m146339c(C0482f2.f2375a, true)).toJson(writer, customScalarAdapters, value.getTripsSaveItem());
    }
}
