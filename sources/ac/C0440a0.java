package ac;

import ac.AffiliatesCuratedTripCollectionItemFragment;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.salesforce.marketingcloud.storage.p158db.C20314k;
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

/* compiled from: AffiliatesCuratedTripCollectionItemFragmentImpl_ResponseAdapter.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, m122960d2 = {"Lac/a0;", "Lma/a;", "Lac/z;", "<init>", "()V", "Lqa/f;", "reader", "Lma/c0;", "customScalarAdapters", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lqa/f;Lma/c0;)Lac/z;", "Lqa/g;", "writer", "value", "", "b", "(Lqa/g;Lma/c0;Lac/z;)V", "", "", "Ljava/util/List;", "getRESPONSE_NAMES", "()Ljava/util/List;", "RESPONSE_NAMES", "affiliate_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: ac.a0 */
/* loaded from: classes12.dex */
public final class C0440a0 implements InterfaceC46460a<AffiliatesCuratedTripCollectionItemFragment> {

    /* renamed from: a */
    @NotNull
    public static final C0440a0 f2240a = new C0440a0();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<String> RESPONSE_NAMES = C41063f.m123530q("cardLinkAction", "curatedTripId", "description", "heading", "hero", "location", "shopDetails", C20314k.a.f69535g);

    /* renamed from: c */
    public static final int f2242c = 8;

    @Override // ma.InterfaceC46460a
    @NotNull
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public AffiliatesCuratedTripCollectionItemFragment fromJson(@NotNull InterfaceC62144f reader, @NotNull C46466c0 customScalarAdapters) {
        Intrinsics.checkNotNullParameter(reader, "reader");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        AffiliatesCuratedTripCollectionItemFragment.CardLinkAction cardLinkAction = null;
        String strFromJson = null;
        List listFromJson = null;
        List listFromJson2 = null;
        AffiliatesCuratedTripCollectionItemFragment.Hero hero = null;
        AffiliatesCuratedTripCollectionItemFragment.Location location = null;
        AffiliatesCuratedTripCollectionItemFragment.ShopDetails shopDetails = null;
        List listFromJson3 = null;
        while (true) {
            switch (reader.selectName(RESPONSE_NAMES)) {
                case 0:
                    cardLinkAction = (AffiliatesCuratedTripCollectionItemFragment.CardLinkAction) C46463b.m146339c(C0448b0.f2265a, true).fromJson(reader, customScalarAdapters);
                    break;
                case 1:
                    strFromJson = C46463b.f186407a.fromJson(reader, customScalarAdapters);
                    break;
                case 2:
                    listFromJson = C46463b.m146337a(C46463b.m146339c(C0456c0.f2295a, true)).fromJson(reader, customScalarAdapters);
                    break;
                case 3:
                    listFromJson2 = C46463b.m146337a(C46463b.m146339c(C0464d0.f2319a, true)).fromJson(reader, customScalarAdapters);
                    break;
                case 4:
                    hero = (AffiliatesCuratedTripCollectionItemFragment.Hero) C46463b.m146339c(C0472e0.f2345a, true).fromJson(reader, customScalarAdapters);
                    break;
                case 5:
                    location = (AffiliatesCuratedTripCollectionItemFragment.Location) C46463b.m146338b(C46463b.m146339c(C0480f0.f2369a, true)).fromJson(reader, customScalarAdapters);
                    break;
                case 6:
                    shopDetails = (AffiliatesCuratedTripCollectionItemFragment.ShopDetails) C46463b.m146338b(C46463b.m146339c(C0488g0.f2396a, true)).fromJson(reader, customScalarAdapters);
                    break;
                case 7:
                    listFromJson3 = C46463b.m146337a(C46463b.m146339c(C0496h0.f2446a, true)).fromJson(reader, customScalarAdapters);
                    break;
                default:
                    if (cardLinkAction == null) {
                        C46471f.m146418a(reader, "cardLinkAction");
                        throw new KotlinNothingValueException();
                    }
                    if (strFromJson == null) {
                        C46471f.m146418a(reader, "curatedTripId");
                        throw new KotlinNothingValueException();
                    }
                    if (listFromJson == null) {
                        C46471f.m146418a(reader, "description");
                        throw new KotlinNothingValueException();
                    }
                    if (listFromJson2 == null) {
                        C46471f.m146418a(reader, "heading");
                        throw new KotlinNothingValueException();
                    }
                    if (hero == null) {
                        C46471f.m146418a(reader, "hero");
                        throw new KotlinNothingValueException();
                    }
                    if (listFromJson3 != null) {
                        return new AffiliatesCuratedTripCollectionItemFragment(cardLinkAction, strFromJson, listFromJson, listFromJson2, hero, location, shopDetails, listFromJson3);
                    }
                    C46471f.m146418a(reader, C20314k.a.f69535g);
                    throw new KotlinNothingValueException();
            }
        }
    }

    @Override // ma.InterfaceC46460a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public void toJson(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, @NotNull AffiliatesCuratedTripCollectionItemFragment value) {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        Intrinsics.checkNotNullParameter(value, "value");
        writer.mo193593r0("cardLinkAction");
        C46463b.m146339c(C0448b0.f2265a, true).toJson(writer, customScalarAdapters, value.getCardLinkAction());
        writer.mo193593r0("curatedTripId");
        C46463b.f186407a.toJson(writer, customScalarAdapters, value.getCuratedTripId());
        writer.mo193593r0("description");
        C46463b.m146337a(C46463b.m146339c(C0456c0.f2295a, true)).toJson(writer, customScalarAdapters, value.m2008c());
        writer.mo193593r0("heading");
        C46463b.m146337a(C46463b.m146339c(C0464d0.f2319a, true)).toJson(writer, customScalarAdapters, value.m2009d());
        writer.mo193593r0("hero");
        C46463b.m146339c(C0472e0.f2345a, true).toJson(writer, customScalarAdapters, value.getHero());
        writer.mo193593r0("location");
        C46463b.m146338b(C46463b.m146339c(C0480f0.f2369a, true)).toJson(writer, customScalarAdapters, value.getLocation());
        writer.mo193593r0("shopDetails");
        C46463b.m146338b(C46463b.m146339c(C0488g0.f2396a, true)).toJson(writer, customScalarAdapters, value.getShopDetails());
        writer.mo193593r0(C20314k.a.f69535g);
        C46463b.m146337a(C46463b.m146339c(C0496h0.f2446a, true)).toJson(writer, customScalarAdapters, value.m2013h());
    }
}
