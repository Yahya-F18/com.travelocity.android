package u90;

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
import qa.InterfaceC62144f;
import qa.InterfaceC62145g;
import u90.TripsUIBookableItineraryItemCard;

/* compiled from: TripsUIBookableItineraryItemCardImpl_ResponseAdapter.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, m122960d2 = {"Lu90/c0;", "Lma/a;", "Lu90/w;", "<init>", "()V", "Lqa/f;", "reader", "Lma/c0;", "customScalarAdapters", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lqa/f;Lma/c0;)Lu90/w;", "Lqa/g;", "writer", "value", "", "b", "(Lqa/g;Lma/c0;Lu90/w;)V", "", "", "Ljava/util/List;", "getRESPONSE_NAMES", "()Ljava/util/List;", "RESPONSE_NAMES", "trips_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: u90.c0 */
/* loaded from: classes16.dex */
public final class C75106c0 implements InterfaceC46460a<TripsUIBookableItineraryItemCard> {

    /* renamed from: a */
    @NotNull
    public static final C75106c0 f303258a = new C75106c0();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<String> RESPONSE_NAMES = C41063f.m123530q("primary", Constants.HOTEL_FILTER_ACCESSIBILITY, "action", "enrichedSecondaries", "media", "saveToggle", "itemPricePrimer");

    /* renamed from: c */
    public static final int f303260c = 8;

    @Override // ma.InterfaceC46460a
    @NotNull
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public TripsUIBookableItineraryItemCard fromJson(@NotNull InterfaceC62144f reader, @NotNull C46466c0 customScalarAdapters) throws IOException {
        Intrinsics.checkNotNullParameter(reader, "reader");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        String strFromJson = null;
        String strFromJson2 = null;
        TripsUIBookableItineraryItemCard.Action action = null;
        List list = null;
        TripsUIBookableItineraryItemCard.Media media = null;
        TripsUIBookableItineraryItemCard.SaveToggle saveToggle = null;
        TripsUIBookableItineraryItemCard.ItemPricePrimer itemPricePrimer = null;
        while (true) {
            switch (reader.selectName(RESPONSE_NAMES)) {
                case 0:
                    strFromJson = C46463b.f186407a.fromJson(reader, customScalarAdapters);
                    break;
                case 1:
                    strFromJson2 = C46463b.f186415i.fromJson(reader, customScalarAdapters);
                    break;
                case 2:
                    action = (TripsUIBookableItineraryItemCard.Action) C46463b.m146339c(C75273x.f303938a, true).fromJson(reader, customScalarAdapters);
                    break;
                case 3:
                    list = (List) C46463b.m146338b(C46463b.m146337a(C46463b.m146339c(C75281y.f303986a, true))).fromJson(reader, customScalarAdapters);
                    break;
                case 4:
                    media = (TripsUIBookableItineraryItemCard.Media) C46463b.m146338b(C46463b.m146339c(C75089a0.f303193a, true)).fromJson(reader, customScalarAdapters);
                    break;
                case 5:
                    saveToggle = (TripsUIBookableItineraryItemCard.SaveToggle) C46463b.m146339c(C75098b0.f303234a, true).fromJson(reader, customScalarAdapters);
                    break;
                case 6:
                    itemPricePrimer = (TripsUIBookableItineraryItemCard.ItemPricePrimer) C46463b.m146339c(C75289z.f304017a, true).fromJson(reader, customScalarAdapters);
                    break;
                default:
                    if (strFromJson == null) {
                        C46471f.m146418a(reader, "primary");
                        throw new KotlinNothingValueException();
                    }
                    if (action == null) {
                        C46471f.m146418a(reader, "action");
                        throw new KotlinNothingValueException();
                    }
                    if (saveToggle == null) {
                        C46471f.m146418a(reader, "saveToggle");
                        throw new KotlinNothingValueException();
                    }
                    if (itemPricePrimer != null) {
                        return new TripsUIBookableItineraryItemCard(strFromJson, strFromJson2, action, list, media, saveToggle, itemPricePrimer);
                    }
                    C46471f.m146418a(reader, "itemPricePrimer");
                    throw new KotlinNothingValueException();
            }
        }
    }

    @Override // ma.InterfaceC46460a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public void toJson(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, @NotNull TripsUIBookableItineraryItemCard value) throws IOException {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        Intrinsics.checkNotNullParameter(value, "value");
        writer.mo193593r0("primary");
        C46463b.f186407a.toJson(writer, customScalarAdapters, value.getPrimary());
        writer.mo193593r0(Constants.HOTEL_FILTER_ACCESSIBILITY);
        C46463b.f186415i.toJson(writer, customScalarAdapters, value.getAccessibility());
        writer.mo193593r0("action");
        C46463b.m146339c(C75273x.f303938a, true).toJson(writer, customScalarAdapters, value.getAction());
        writer.mo193593r0("enrichedSecondaries");
        C46463b.m146338b(C46463b.m146337a(C46463b.m146339c(C75281y.f303986a, true))).toJson(writer, customScalarAdapters, value.m235953c());
        writer.mo193593r0("media");
        C46463b.m146338b(C46463b.m146339c(C75089a0.f303193a, true)).toJson(writer, customScalarAdapters, value.getMedia());
        writer.mo193593r0("saveToggle");
        C46463b.m146339c(C75098b0.f303234a, true).toJson(writer, customScalarAdapters, value.getSaveToggle());
        writer.mo193593r0("itemPricePrimer");
        C46463b.m146339c(C75289z.f304017a, true).toJson(writer, customScalarAdapters, value.getItemPricePrimer());
    }
}
