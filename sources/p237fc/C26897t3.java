package p237fc;

import com.expedia.bookings.utils.Constants;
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
import ma.InterfaceC46460a;
import org.jetbrains.annotations.NotNull;
import p237fc.AffiliatesTravelerShopCard;
import qa.InterfaceC62144f;
import qa.InterfaceC62145g;

/* compiled from: AffiliatesTravelerShopCardImpl_ResponseAdapter.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, m122960d2 = {"Lfc/t3;", "Lma/a;", "Lfc/s3;", "<init>", "()V", "Lqa/f;", "reader", "Lma/c0;", "customScalarAdapters", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lqa/f;Lma/c0;)Lfc/s3;", "Lqa/g;", "writer", "value", "", "b", "(Lqa/g;Lma/c0;Lfc/s3;)V", "", "", "Ljava/util/List;", "getRESPONSE_NAMES", "()Ljava/util/List;", "RESPONSE_NAMES", "affiliate_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: fc.t3 */
/* loaded from: classes12.dex */
public final class C26897t3 implements InterfaceC46460a<AffiliatesTravelerShopCard> {

    /* renamed from: a */
    @NotNull
    public static final C26897t3 f98547a = new C26897t3();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<String> RESPONSE_NAMES = C41063f.m123530q(Constants.HOTEL_FILTER_ACCESSIBILITY, "cardLinkAction", "creatorBio", "creatorImage", "shopName");

    /* renamed from: c */
    public static final int f98549c = 8;

    @Override // ma.InterfaceC46460a
    @NotNull
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public AffiliatesTravelerShopCard fromJson(@NotNull InterfaceC62144f reader, @NotNull C46466c0 customScalarAdapters) throws IOException {
        Intrinsics.checkNotNullParameter(reader, "reader");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        String strFromJson = null;
        AffiliatesTravelerShopCard.CardLinkAction cardLinkAction = null;
        List listFromJson = null;
        AffiliatesTravelerShopCard.CreatorImage creatorImage = null;
        String strFromJson2 = null;
        while (true) {
            int iSelectName = reader.selectName(RESPONSE_NAMES);
            if (iSelectName == 0) {
                strFromJson = C46463b.f186407a.fromJson(reader, customScalarAdapters);
            } else if (iSelectName == 1) {
                cardLinkAction = (AffiliatesTravelerShopCard.CardLinkAction) C46463b.m146339c(C26905u3.f98575a, true).fromJson(reader, customScalarAdapters);
            } else if (iSelectName == 2) {
                listFromJson = C46463b.m146337a(C46463b.m146339c(C26913v3.f98605a, true)).fromJson(reader, customScalarAdapters);
            } else if (iSelectName == 3) {
                creatorImage = (AffiliatesTravelerShopCard.CreatorImage) C46463b.m146339c(C26921w3.f98634a, true).fromJson(reader, customScalarAdapters);
            } else {
                if (iSelectName != 4) {
                    break;
                }
                strFromJson2 = C46463b.f186407a.fromJson(reader, customScalarAdapters);
            }
        }
        if (strFromJson == null) {
            C46471f.m146418a(reader, Constants.HOTEL_FILTER_ACCESSIBILITY);
            throw new KotlinNothingValueException();
        }
        if (cardLinkAction == null) {
            C46471f.m146418a(reader, "cardLinkAction");
            throw new KotlinNothingValueException();
        }
        if (listFromJson == null) {
            C46471f.m146418a(reader, "creatorBio");
            throw new KotlinNothingValueException();
        }
        if (creatorImage == null) {
            C46471f.m146418a(reader, "creatorImage");
            throw new KotlinNothingValueException();
        }
        if (strFromJson2 != null) {
            return new AffiliatesTravelerShopCard(strFromJson, cardLinkAction, listFromJson, creatorImage, strFromJson2);
        }
        C46471f.m146418a(reader, "shopName");
        throw new KotlinNothingValueException();
    }

    @Override // ma.InterfaceC46460a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public void toJson(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, @NotNull AffiliatesTravelerShopCard value) throws IOException {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        Intrinsics.checkNotNullParameter(value, "value");
        writer.mo193593r0(Constants.HOTEL_FILTER_ACCESSIBILITY);
        InterfaceC46460a<String> interfaceC46460a = C46463b.f186407a;
        interfaceC46460a.toJson(writer, customScalarAdapters, value.getAccessibility());
        writer.mo193593r0("cardLinkAction");
        C46463b.m146339c(C26905u3.f98575a, true).toJson(writer, customScalarAdapters, value.getCardLinkAction());
        writer.mo193593r0("creatorBio");
        C46463b.m146337a(C46463b.m146339c(C26913v3.f98605a, true)).toJson(writer, customScalarAdapters, value.m79888c());
        writer.mo193593r0("creatorImage");
        C46463b.m146339c(C26921w3.f98634a, true).toJson(writer, customScalarAdapters, value.getCreatorImage());
        writer.mo193593r0("shopName");
        interfaceC46460a.toJson(writer, customScalarAdapters, value.getShopName());
    }
}
