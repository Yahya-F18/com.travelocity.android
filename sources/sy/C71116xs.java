package sy;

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
import qa.InterfaceC62144f;
import qa.InterfaceC62145g;
import sy.PropertyUnit;

/* compiled from: PropertyUnitImpl_ResponseAdapter.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, m122960d2 = {"Lsy/xs;", "Lma/a;", "Lsy/mp;", "<init>", "()V", "Lqa/f;", "reader", "Lma/c0;", "customScalarAdapters", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lqa/f;Lma/c0;)Lsy/mp;", "Lqa/g;", "writer", "value", "", "b", "(Lqa/g;Lma/c0;Lsy/mp;)V", "", "", "Ljava/util/List;", "getRESPONSE_NAMES", "()Ljava/util/List;", "RESPONSE_NAMES", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: sy.xs */
/* loaded from: classes15.dex */
public final class C71116xs implements InterfaceC46460a<PropertyUnit> {

    /* renamed from: a */
    @NotNull
    public static final C71116xs f285007a = new C71116xs();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<String> RESPONSE_NAMES = C41063f.m123530q("description", "id", "header", "unitGallery", "ratePlans", "matchingFilterIds", "roomAmenities", "roomHighlights", "roomHighlightsV2", "features", "detailsDialog", "availabilityCallToAction", "spaceDetails", "lodgingReview", "shoppingJoinListContainer");

    /* JADX WARN: Failed to find 'out' block for switch in B:4:0x0027. Please report as an issue. */
    @Override // ma.InterfaceC46460a
    @NotNull
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public PropertyUnit fromJson(@NotNull InterfaceC62144f reader, @NotNull C46466c0 customScalarAdapters) throws IOException {
        String str;
        String str2;
        Intrinsics.checkNotNullParameter(reader, "reader");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        String strFromJson = null;
        String strFromJson2 = null;
        PropertyUnit.Header header = null;
        PropertyUnit.UnitGallery unitGallery = null;
        List listFromJson = null;
        List list = null;
        PropertyUnit.RoomAmenities roomAmenities = null;
        PropertyUnit.RoomHighlights roomHighlights = null;
        PropertyUnit.RoomHighlightsV2 roomHighlightsV2 = null;
        List listFromJson2 = null;
        PropertyUnit.DetailsDialog detailsDialog = null;
        PropertyUnit.AvailabilityCallToAction availabilityCallToAction = null;
        PropertyUnit.SpaceDetails spaceDetails = null;
        PropertyUnit.LodgingReview lodgingReview = null;
        PropertyUnit.ShoppingJoinListContainer shoppingJoinListContainer = null;
        while (true) {
            switch (reader.selectName(RESPONSE_NAMES)) {
                case 0:
                    str = strFromJson2;
                    strFromJson = C46463b.f186415i.fromJson(reader, customScalarAdapters);
                    strFromJson2 = str;
                case 1:
                    strFromJson2 = C46463b.f186407a.fromJson(reader, customScalarAdapters);
                case 2:
                    str2 = strFromJson;
                    str = strFromJson2;
                    header = (PropertyUnit.Header) C46463b.m146338b(C46463b.m146340d(C70931ss.f284399a, false, 1, null)).fromJson(reader, customScalarAdapters);
                    strFromJson = str2;
                    strFromJson2 = str;
                case 3:
                    unitGallery = (PropertyUnit.UnitGallery) C46463b.m146338b(C46463b.m146339c(C70448ft.f282174a, true)).fromJson(reader, customScalarAdapters);
                case 4:
                    listFromJson = C46463b.m146337a(C46463b.m146339c(C71153ys.f285134a, true)).fromJson(reader, customScalarAdapters);
                case 5:
                    list = (List) C46463b.m146338b(C46463b.m146337a(C46463b.f186407a)).fromJson(reader, customScalarAdapters);
                case 6:
                    str2 = strFromJson;
                    str = strFromJson2;
                    roomAmenities = (PropertyUnit.RoomAmenities) C46463b.m146338b(C46463b.m146340d(C71190zs.f285281a, false, 1, null)).fromJson(reader, customScalarAdapters);
                    strFromJson = str2;
                    strFromJson2 = str;
                case 7:
                    roomHighlights = (PropertyUnit.RoomHighlights) C46463b.m146338b(C46463b.m146339c(C70263at.f281469a, true)).fromJson(reader, customScalarAdapters);
                case 8:
                    roomHighlightsV2 = (PropertyUnit.RoomHighlightsV2) C46463b.m146338b(C46463b.m146339c(C70301bt.f281614a, true)).fromJson(reader, customScalarAdapters);
                case 9:
                    str2 = strFromJson;
                    str = strFromJson2;
                    listFromJson2 = C46463b.m146337a(C46463b.m146340d(C70746ns.f283615a, false, 1, null)).fromJson(reader, customScalarAdapters);
                    strFromJson = str2;
                    strFromJson2 = str;
                case 10:
                    detailsDialog = (PropertyUnit.DetailsDialog) C46463b.m146338b(C46463b.m146339c(C70672ls.f283149a, true)).fromJson(reader, customScalarAdapters);
                case 11:
                    availabilityCallToAction = (PropertyUnit.AvailabilityCallToAction) C46463b.m146338b(C46463b.m146339c(C70562is.f282693a, true)).fromJson(reader, customScalarAdapters);
                case 12:
                    str2 = strFromJson;
                    str = strFromJson2;
                    spaceDetails = (PropertyUnit.SpaceDetails) C46463b.m146338b(C46463b.m146340d(C70411et.f282041a, false, 1, null)).fromJson(reader, customScalarAdapters);
                    strFromJson = str2;
                    strFromJson2 = str;
                case 13:
                    lodgingReview = (PropertyUnit.LodgingReview) C46463b.m146338b(C46463b.m146339c(C71079ws.f284896a, true)).fromJson(reader, customScalarAdapters);
                case 14:
                    shoppingJoinListContainer = (PropertyUnit.ShoppingJoinListContainer) C46463b.m146338b(C46463b.m146339c(C70337ct.f281790a, true)).fromJson(reader, customScalarAdapters);
            }
            if (strFromJson2 == null) {
                C46471f.m146418a(reader, "id");
                throw new KotlinNothingValueException();
            }
            if (listFromJson == null) {
                C46471f.m146418a(reader, "ratePlans");
                throw new KotlinNothingValueException();
            }
            if (listFromJson2 != null) {
                return new PropertyUnit(strFromJson, strFromJson2, header, unitGallery, listFromJson, list, roomAmenities, roomHighlights, roomHighlightsV2, listFromJson2, detailsDialog, availabilityCallToAction, spaceDetails, lodgingReview, shoppingJoinListContainer);
            }
            C46471f.m146418a(reader, "features");
            throw new KotlinNothingValueException();
        }
    }

    @Override // ma.InterfaceC46460a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public void toJson(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, @NotNull PropertyUnit value) throws IOException {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        Intrinsics.checkNotNullParameter(value, "value");
        writer.mo193593r0("description");
        C46463b.f186415i.toJson(writer, customScalarAdapters, value.getDescription());
        writer.mo193593r0("id");
        InterfaceC46460a<String> interfaceC46460a = C46463b.f186407a;
        interfaceC46460a.toJson(writer, customScalarAdapters, value.getId());
        writer.mo193593r0("header");
        C46463b.m146338b(C46463b.m146340d(C70931ss.f284399a, false, 1, null)).toJson(writer, customScalarAdapters, value.getHeader());
        writer.mo193593r0("unitGallery");
        C46463b.m146338b(C46463b.m146339c(C70448ft.f282174a, true)).toJson(writer, customScalarAdapters, value.getUnitGallery());
        writer.mo193593r0("ratePlans");
        C46463b.m146337a(C46463b.m146339c(C71153ys.f285134a, true)).toJson(writer, customScalarAdapters, value.m220913i());
        writer.mo193593r0("matchingFilterIds");
        C46463b.m146338b(C46463b.m146337a(interfaceC46460a)).toJson(writer, customScalarAdapters, value.m220912h());
        writer.mo193593r0("roomAmenities");
        C46463b.m146338b(C46463b.m146340d(C71190zs.f285281a, false, 1, null)).toJson(writer, customScalarAdapters, value.getRoomAmenities());
        writer.mo193593r0("roomHighlights");
        C46463b.m146338b(C46463b.m146339c(C70263at.f281469a, true)).toJson(writer, customScalarAdapters, value.getRoomHighlights());
        writer.mo193593r0("roomHighlightsV2");
        C46463b.m146338b(C46463b.m146339c(C70301bt.f281614a, true)).toJson(writer, customScalarAdapters, value.getRoomHighlightsV2());
        writer.mo193593r0("features");
        C46463b.m146337a(C46463b.m146340d(C70746ns.f283615a, false, 1, null)).toJson(writer, customScalarAdapters, value.m220908d());
        writer.mo193593r0("detailsDialog");
        C46463b.m146338b(C46463b.m146339c(C70672ls.f283149a, true)).toJson(writer, customScalarAdapters, value.getDetailsDialog());
        writer.mo193593r0("availabilityCallToAction");
        C46463b.m146338b(C46463b.m146339c(C70562is.f282693a, true)).toJson(writer, customScalarAdapters, value.getAvailabilityCallToAction());
        writer.mo193593r0("spaceDetails");
        C46463b.m146338b(C46463b.m146340d(C70411et.f282041a, false, 1, null)).toJson(writer, customScalarAdapters, value.getSpaceDetails());
        writer.mo193593r0("lodgingReview");
        C46463b.m146338b(C46463b.m146339c(C71079ws.f284896a, true)).toJson(writer, customScalarAdapters, value.getLodgingReview());
        writer.mo193593r0("shoppingJoinListContainer");
        C46463b.m146338b(C46463b.m146339c(C70337ct.f281790a, true)).toJson(writer, customScalarAdapters, value.getShoppingJoinListContainer());
    }
}
