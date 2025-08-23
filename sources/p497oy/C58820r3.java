package p497oy;

import com.expedia.bookings.utils.Constants;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.salesforce.marketingcloud.storage.p158db.C20312i;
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
import p497oy.LodgingCard;
import qa.InterfaceC62144f;
import qa.InterfaceC62145g;

/* compiled from: LodgingCardImpl_ResponseAdapter.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, m122960d2 = {"Loy/r3;", "Lma/a;", "Loy/c1$x;", "<init>", "()V", "Lqa/f;", "reader", "Lma/c0;", "customScalarAdapters", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lqa/f;Lma/c0;)Loy/c1$x;", "Lqa/g;", "writer", "value", "", "b", "(Lqa/g;Lma/c0;Loy/c1$x;)V", "", "", "Ljava/util/List;", "getRESPONSE_NAMES", "()Ljava/util/List;", "RESPONSE_NAMES", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: oy.r3 */
/* loaded from: classes15.dex */
public final class C58820r3 implements InterfaceC46460a<LodgingCard.HeadingSection> {

    /* renamed from: a */
    @NotNull
    public static final C58820r3 f233845a = new C58820r3();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<String> RESPONSE_NAMES = C41063f.m123530q("heading", C20312i.f69494e, "productRating", "featuredMessages", "featuredElements", Constants.HOTEL_FILTER_AMENITIES_KEY, "perkBadges", "missingFilters", "locationInfo", "standardBadges", "tnlFields");

    @Override // ma.InterfaceC46460a
    @NotNull
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public LodgingCard.HeadingSection fromJson(@NotNull InterfaceC62144f reader, @NotNull C46466c0 customScalarAdapters) throws IOException {
        Intrinsics.checkNotNullParameter(reader, "reader");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        String strFromJson = null;
        List listFromJson = null;
        LodgingCard.ProductRating productRating = null;
        List listFromJson2 = null;
        List list = null;
        List listFromJson3 = null;
        List list2 = null;
        LodgingCard.MissingFilters missingFilters = null;
        List list3 = null;
        List list4 = null;
        List list5 = null;
        while (true) {
            switch (reader.selectName(RESPONSE_NAMES)) {
                case 0:
                    strFromJson = C46463b.f186407a.fromJson(reader, customScalarAdapters);
                    break;
                case 1:
                    listFromJson = C46463b.m146337a(C46463b.m146339c(C58940y3.f234251a, true)).fromJson(reader, customScalarAdapters);
                    break;
                case 2:
                    productRating = (LodgingCard.ProductRating) C46463b.m146338b(C46463b.m146339c(C58695k4.f233391a, true)).fromJson(reader, customScalarAdapters);
                    break;
                case 3:
                    listFromJson2 = C46463b.m146337a(C46463b.m146339c(C58712l3.f233446a, true)).fromJson(reader, customScalarAdapters);
                    break;
                case 4:
                    list = (List) C46463b.m146338b(C46463b.m146337a(C46463b.m146339c(C58676j3.f233336a, true))).fromJson(reader, customScalarAdapters);
                    break;
                case 5:
                    listFromJson3 = C46463b.m146337a(C46463b.m146340d(C58905w2.f234147a, false, 1, null)).fromJson(reader, customScalarAdapters);
                    break;
                case 6:
                    list2 = (List) C46463b.m146338b(C46463b.m146337a(C46463b.m146340d(C58660i4.f233275a, false, 1, null))).fromJson(reader, customScalarAdapters);
                    break;
                case 7:
                    missingFilters = (LodgingCard.MissingFilters) C46463b.m146338b(C46463b.m146339c(C58957z3.f234345a, true)).fromJson(reader, customScalarAdapters);
                    break;
                case 8:
                    list3 = (List) C46463b.m146338b(C46463b.m146337a(C46463b.m146339c(C58889v3.f234036a, true))).fromJson(reader, customScalarAdapters);
                    break;
                case 9:
                    list4 = (List) C46463b.m146338b(C46463b.m146337a(C46463b.m146339c(C58803q4.f233796a, true))).fromJson(reader, customScalarAdapters);
                    break;
                case 10:
                    list5 = (List) C46463b.m146338b(C46463b.m146337a(C46463b.m146339c(C58856t4.f233945a, true))).fromJson(reader, customScalarAdapters);
                    break;
                default:
                    if (strFromJson == null) {
                        C46471f.m146418a(reader, "heading");
                        throw new KotlinNothingValueException();
                    }
                    if (listFromJson == null) {
                        C46471f.m146418a(reader, C20312i.f69494e);
                        throw new KotlinNothingValueException();
                    }
                    if (listFromJson2 == null) {
                        C46471f.m146418a(reader, "featuredMessages");
                        throw new KotlinNothingValueException();
                    }
                    if (listFromJson3 != null) {
                        return new LodgingCard.HeadingSection(strFromJson, listFromJson, productRating, listFromJson2, list, listFromJson3, list2, missingFilters, list3, list4, list5);
                    }
                    C46471f.m146418a(reader, Constants.HOTEL_FILTER_AMENITIES_KEY);
                    throw new KotlinNothingValueException();
            }
        }
    }

    @Override // ma.InterfaceC46460a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public void toJson(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, @NotNull LodgingCard.HeadingSection value) throws IOException {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        Intrinsics.checkNotNullParameter(value, "value");
        writer.mo193593r0("heading");
        C46463b.f186407a.toJson(writer, customScalarAdapters, value.getHeading());
        writer.mo193593r0(C20312i.f69494e);
        C46463b.m146337a(C46463b.m146339c(C58940y3.f234251a, true)).toJson(writer, customScalarAdapters, value.m183139f());
        writer.mo193593r0("productRating");
        C46463b.m146338b(C46463b.m146339c(C58695k4.f233391a, true)).toJson(writer, customScalarAdapters, value.getProductRating());
        writer.mo193593r0("featuredMessages");
        C46463b.m146337a(C46463b.m146339c(C58712l3.f233446a, true)).toJson(writer, customScalarAdapters, value.m183136c());
        writer.mo193593r0("featuredElements");
        C46463b.m146338b(C46463b.m146337a(C46463b.m146339c(C58676j3.f233336a, true))).toJson(writer, customScalarAdapters, value.m183135b());
        writer.mo193593r0(Constants.HOTEL_FILTER_AMENITIES_KEY);
        C46463b.m146337a(C46463b.m146340d(C58905w2.f234147a, false, 1, null)).toJson(writer, customScalarAdapters, value.m183134a());
        writer.mo193593r0("perkBadges");
        C46463b.m146338b(C46463b.m146337a(C46463b.m146340d(C58660i4.f233275a, false, 1, null))).toJson(writer, customScalarAdapters, value.m183141h());
        writer.mo193593r0("missingFilters");
        C46463b.m146338b(C46463b.m146339c(C58957z3.f234345a, true)).toJson(writer, customScalarAdapters, value.getMissingFilters());
        writer.mo193593r0("locationInfo");
        C46463b.m146338b(C46463b.m146337a(C46463b.m146339c(C58889v3.f234036a, true))).toJson(writer, customScalarAdapters, value.m183138e());
        writer.mo193593r0("standardBadges");
        C46463b.m146338b(C46463b.m146337a(C46463b.m146339c(C58803q4.f233796a, true))).toJson(writer, customScalarAdapters, value.m183143j());
        writer.mo193593r0("tnlFields");
        C46463b.m146338b(C46463b.m146337a(C46463b.m146339c(C58856t4.f233945a, true))).toJson(writer, customScalarAdapters, value.m183144k());
    }
}
