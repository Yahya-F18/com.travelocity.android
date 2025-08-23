package p714wr;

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
import ma.C46496r0;
import ma.InterfaceC46460a;
import md0.cx0;
import nd0.C54543pb;
import org.jetbrains.annotations.NotNull;
import p714wr.FlightsFareInformationCard;
import qa.InterfaceC62144f;
import qa.InterfaceC62145g;

/* compiled from: FlightsFareInformationCardImpl_ResponseAdapter.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, m122960d2 = {"Lwr/r7;", "Lma/a;", "Lwr/l7;", "<init>", "()V", "Lqa/f;", "reader", "Lma/c0;", "customScalarAdapters", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lqa/f;Lma/c0;)Lwr/l7;", "Lqa/g;", "writer", "value", "", "b", "(Lqa/g;Lma/c0;Lwr/l7;)V", "", "", "Ljava/util/List;", "getRESPONSE_NAMES", "()Ljava/util/List;", "RESPONSE_NAMES", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: wr.r7 */
/* loaded from: classes14.dex */
public final class C80620r7 implements InterfaceC46460a<FlightsFareInformationCard> {

    /* renamed from: a */
    @NotNull
    public static final C80620r7 f333239a = new C80620r7();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<String> RESPONSE_NAMES = C41063f.m123530q("action", Constants.HOTEL_FILTER_AMENITIES_KEY, "fareDetails", "featuredHeader", "isSponsored", "heading", "highlighted", "isPopularFare", "priceMatchPromise", "state", "__typename", "scrollAnalytics", "amenityHighlight", "accessibilityMessage", "journeyDetails", "collapsedStateScrollAnalytics", "collapseAnalytics");

    @Override // ma.InterfaceC46460a
    @NotNull
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public FlightsFareInformationCard fromJson(@NotNull InterfaceC62144f reader, @NotNull C46466c0 customScalarAdapters) throws IOException {
        Boolean bool;
        Intrinsics.checkNotNullParameter(reader, "reader");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        Boolean boolFromJson = null;
        Boolean boolFromJson2 = null;
        List listFromJson = null;
        FlightsFareInformationCard.Amenities amenities = null;
        List listFromJson2 = null;
        String strFromJson = null;
        Boolean boolFromJson3 = null;
        FlightsFareInformationCard.Heading heading = null;
        FlightsFareInformationCard.PriceMatchPromise priceMatchPromise = null;
        cx0 cx0VarFromJson = null;
        String strFromJson2 = null;
        List listFromJson3 = null;
        String strFromJson3 = null;
        String strFromJson4 = null;
        List list = null;
        List listFromJson4 = null;
        List listFromJson5 = null;
        while (true) {
            switch (reader.selectName(RESPONSE_NAMES)) {
                case 0:
                    bool = boolFromJson2;
                    listFromJson = C46463b.m146337a(C46463b.m146339c(C80515m7.f332910a, true)).fromJson(reader, customScalarAdapters);
                    break;
                case 1:
                    bool = boolFromJson2;
                    amenities = (FlightsFareInformationCard.Amenities) C46463b.m146339c(C80536n7.f332976a, true).fromJson(reader, customScalarAdapters);
                    break;
                case 2:
                    bool = boolFromJson2;
                    listFromJson2 = C46463b.m146337a(C46463b.m146339c(C80599q7.f333181a, true)).fromJson(reader, customScalarAdapters);
                    break;
                case 3:
                    bool = boolFromJson2;
                    strFromJson = C46463b.f186415i.fromJson(reader, customScalarAdapters);
                    break;
                case 4:
                    boolFromJson = C46463b.f186412f.fromJson(reader, customScalarAdapters);
                    continue;
                case 5:
                    bool = boolFromJson2;
                    heading = (FlightsFareInformationCard.Heading) C46463b.m146339c(C80641s7.f333314a, true).fromJson(reader, customScalarAdapters);
                    break;
                case 6:
                    boolFromJson2 = C46463b.f186412f.fromJson(reader, customScalarAdapters);
                    continue;
                case 7:
                    bool = boolFromJson2;
                    boolFromJson3 = C46463b.f186412f.fromJson(reader, customScalarAdapters);
                    break;
                case 8:
                    bool = boolFromJson2;
                    priceMatchPromise = (FlightsFareInformationCard.PriceMatchPromise) C46463b.m146338b(C46463b.m146339c(C80683u7.f333494a, true)).fromJson(reader, customScalarAdapters);
                    break;
                case 9:
                    bool = boolFromJson2;
                    cx0VarFromJson = C54543pb.f216943a.fromJson(reader, customScalarAdapters);
                    break;
                case 10:
                    bool = boolFromJson2;
                    strFromJson2 = C46463b.f186407a.fromJson(reader, customScalarAdapters);
                    break;
                case 11:
                    bool = boolFromJson2;
                    listFromJson3 = C46463b.m146337a(C46463b.m146339c(C80704v7.f333564a, true)).fromJson(reader, customScalarAdapters);
                    break;
                case 12:
                    bool = boolFromJson2;
                    strFromJson3 = C46463b.f186415i.fromJson(reader, customScalarAdapters);
                    break;
                case 13:
                    bool = boolFromJson2;
                    strFromJson4 = C46463b.f186415i.fromJson(reader, customScalarAdapters);
                    break;
                case 14:
                    bool = boolFromJson2;
                    list = (List) C46463b.m146338b(C46463b.m146337a(C46463b.m146339c(C80662t7.f333391a, true))).fromJson(reader, customScalarAdapters);
                    break;
                case 15:
                    bool = boolFromJson2;
                    listFromJson4 = C46463b.m146337a(C46463b.m146339c(C80578p7.f333108a, true)).fromJson(reader, customScalarAdapters);
                    break;
                case 16:
                    bool = boolFromJson2;
                    listFromJson5 = C46463b.m146337a(C46463b.m146339c(C80557o7.f333033a, true)).fromJson(reader, customScalarAdapters);
                    break;
                default:
                    Boolean bool2 = boolFromJson2;
                    if (listFromJson == null) {
                        C46471f.m146418a(reader, "action");
                        throw new KotlinNothingValueException();
                    }
                    if (amenities == null) {
                        C46471f.m146418a(reader, Constants.HOTEL_FILTER_AMENITIES_KEY);
                        throw new KotlinNothingValueException();
                    }
                    if (listFromJson2 == null) {
                        C46471f.m146418a(reader, "fareDetails");
                        throw new KotlinNothingValueException();
                    }
                    if (boolFromJson == null) {
                        C46471f.m146418a(reader, "isSponsored");
                        throw new KotlinNothingValueException();
                    }
                    Boolean bool3 = boolFromJson3;
                    boolean zBooleanValue = boolFromJson.booleanValue();
                    if (heading == null) {
                        C46471f.m146418a(reader, "heading");
                        throw new KotlinNothingValueException();
                    }
                    if (bool2 == null) {
                        C46471f.m146418a(reader, "highlighted");
                        throw new KotlinNothingValueException();
                    }
                    boolean zBooleanValue2 = bool2.booleanValue();
                    if (bool3 == null) {
                        C46471f.m146418a(reader, "isPopularFare");
                        throw new KotlinNothingValueException();
                    }
                    boolean zBooleanValue3 = bool3.booleanValue();
                    if (cx0VarFromJson == null) {
                        C46471f.m146418a(reader, "state");
                        throw new KotlinNothingValueException();
                    }
                    if (strFromJson2 == null) {
                        C46471f.m146418a(reader, "__typename");
                        throw new KotlinNothingValueException();
                    }
                    if (listFromJson3 == null) {
                        C46471f.m146418a(reader, "scrollAnalytics");
                        throw new KotlinNothingValueException();
                    }
                    if (listFromJson4 == null) {
                        C46471f.m146418a(reader, "collapsedStateScrollAnalytics");
                        throw new KotlinNothingValueException();
                    }
                    if (listFromJson5 != null) {
                        return new FlightsFareInformationCard(listFromJson, amenities, listFromJson2, strFromJson, zBooleanValue, heading, zBooleanValue2, zBooleanValue3, priceMatchPromise, cx0VarFromJson, strFromJson2, listFromJson3, strFromJson3, strFromJson4, list, listFromJson4, listFromJson5);
                    }
                    C46471f.m146418a(reader, "collapseAnalytics");
                    throw new KotlinNothingValueException();
            }
            boolFromJson2 = bool;
        }
    }

    @Override // ma.InterfaceC46460a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public void toJson(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, @NotNull FlightsFareInformationCard value) throws IOException {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        Intrinsics.checkNotNullParameter(value, "value");
        writer.mo193593r0("action");
        C46463b.m146337a(C46463b.m146339c(C80515m7.f332910a, true)).toJson(writer, customScalarAdapters, value.m254578b());
        writer.mo193593r0(Constants.HOTEL_FILTER_AMENITIES_KEY);
        C46463b.m146339c(C80536n7.f332976a, true).toJson(writer, customScalarAdapters, value.getAmenities());
        writer.mo193593r0("fareDetails");
        C46463b.m146337a(C46463b.m146339c(C80599q7.f333181a, true)).toJson(writer, customScalarAdapters, value.m254583g());
        writer.mo193593r0("featuredHeader");
        C46496r0<String> c46496r0 = C46463b.f186415i;
        c46496r0.toJson(writer, customScalarAdapters, value.getFeaturedHeader());
        writer.mo193593r0("isSponsored");
        InterfaceC46460a<Boolean> interfaceC46460a = C46463b.f186412f;
        interfaceC46460a.toJson(writer, customScalarAdapters, Boolean.valueOf(value.getIsSponsored()));
        writer.mo193593r0("heading");
        C46463b.m146339c(C80641s7.f333314a, true).toJson(writer, customScalarAdapters, value.getHeading());
        writer.mo193593r0("highlighted");
        interfaceC46460a.toJson(writer, customScalarAdapters, Boolean.valueOf(value.getHighlighted()));
        writer.mo193593r0("isPopularFare");
        interfaceC46460a.toJson(writer, customScalarAdapters, Boolean.valueOf(value.getIsPopularFare()));
        writer.mo193593r0("priceMatchPromise");
        C46463b.m146338b(C46463b.m146339c(C80683u7.f333494a, true)).toJson(writer, customScalarAdapters, value.getPriceMatchPromise());
        writer.mo193593r0("state");
        C54543pb.f216943a.toJson(writer, customScalarAdapters, value.getState());
        writer.mo193593r0("__typename");
        C46463b.f186407a.toJson(writer, customScalarAdapters, value.get__typename());
        writer.mo193593r0("scrollAnalytics");
        C46463b.m146337a(C46463b.m146339c(C80704v7.f333564a, true)).toJson(writer, customScalarAdapters, value.m254589m());
        writer.mo193593r0("amenityHighlight");
        c46496r0.toJson(writer, customScalarAdapters, value.getAmenityHighlight());
        writer.mo193593r0("accessibilityMessage");
        c46496r0.toJson(writer, customScalarAdapters, value.getAccessibilityMessage());
        writer.mo193593r0("journeyDetails");
        C46463b.m146338b(C46463b.m146337a(C46463b.m146339c(C80662t7.f333391a, true))).toJson(writer, customScalarAdapters, value.m254587k());
        writer.mo193593r0("collapsedStateScrollAnalytics");
        C46463b.m146337a(C46463b.m146339c(C80578p7.f333108a, true)).toJson(writer, customScalarAdapters, value.m254582f());
        writer.mo193593r0("collapseAnalytics");
        C46463b.m146337a(C46463b.m146339c(C80557o7.f333033a, true)).toJson(writer, customScalarAdapters, value.m254581e());
    }
}
