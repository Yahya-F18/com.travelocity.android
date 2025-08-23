package u90;

import com.expedia.bookings.utils.Constants;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expedia.productdetails.navigation.ProductDetailsNavigationKt;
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
import u90.TripsUIItinerarySavedItem;

/* compiled from: TripsUIItinerarySavedItemImpl_ResponseAdapter.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, m122960d2 = {"Lu90/r5;", "Lma/a;", "Lu90/l5;", "<init>", "()V", "Lqa/f;", "reader", "Lma/c0;", "customScalarAdapters", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lqa/f;Lma/c0;)Lu90/l5;", "Lqa/g;", "writer", "value", "", "b", "(Lqa/g;Lma/c0;Lu90/l5;)V", "", "", "Ljava/util/List;", "getRESPONSE_NAMES", "()Ljava/util/List;", "RESPONSE_NAMES", "trips_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: u90.r5 */
/* loaded from: classes16.dex */
public final class C75231r5 implements InterfaceC46460a<TripsUIItinerarySavedItem> {

    /* renamed from: a */
    @NotNull
    public static final C75231r5 f303778a = new C75231r5();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<String> RESPONSE_NAMES = C41063f.m123530q(Constants.HOTEL_FILTER_ACCESSIBILITY, "cardAction", ProductDetailsNavigationKt.PRODUCT_DETAILS_IMAGE_ARG, "pricePrimer", "primary", "secondaries", "trigger", "unsaveTrigger");

    /* renamed from: c */
    public static final int f303780c = 8;

    @Override // ma.InterfaceC46460a
    @NotNull
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public TripsUIItinerarySavedItem fromJson(@NotNull InterfaceC62144f reader, @NotNull C46466c0 customScalarAdapters) throws IOException {
        Intrinsics.checkNotNullParameter(reader, "reader");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        String strFromJson = null;
        TripsUIItinerarySavedItem.CardAction cardAction = null;
        TripsUIItinerarySavedItem.Image image = null;
        TripsUIItinerarySavedItem.PricePrimer pricePrimer = null;
        String strFromJson2 = null;
        List listFromJson = null;
        TripsUIItinerarySavedItem.Trigger trigger = null;
        TripsUIItinerarySavedItem.UnsaveTrigger unsaveTrigger = null;
        while (true) {
            switch (reader.selectName(RESPONSE_NAMES)) {
                case 0:
                    strFromJson = C46463b.f186415i.fromJson(reader, customScalarAdapters);
                    break;
                case 1:
                    cardAction = (TripsUIItinerarySavedItem.CardAction) C46463b.m146339c(C75191m5.f303625a, true).fromJson(reader, customScalarAdapters);
                    break;
                case 2:
                    image = (TripsUIItinerarySavedItem.Image) C46463b.m146338b(C46463b.m146339c(C75199n5.f303649a, true)).fromJson(reader, customScalarAdapters);
                    break;
                case 3:
                    pricePrimer = (TripsUIItinerarySavedItem.PricePrimer) C46463b.m146338b(C46463b.m146339c(C75207o5.f303681a, true)).fromJson(reader, customScalarAdapters);
                    break;
                case 4:
                    strFromJson2 = C46463b.f186407a.fromJson(reader, customScalarAdapters);
                    break;
                case 5:
                    listFromJson = C46463b.m146337a(C46463b.m146339c(C75215p5.f303711a, true)).fromJson(reader, customScalarAdapters);
                    break;
                case 6:
                    trigger = (TripsUIItinerarySavedItem.Trigger) C46463b.m146339c(C75223q5.f303751a, true).fromJson(reader, customScalarAdapters);
                    break;
                case 7:
                    unsaveTrigger = (TripsUIItinerarySavedItem.UnsaveTrigger) C46463b.m146339c(C75239s5.f303806a, true).fromJson(reader, customScalarAdapters);
                    break;
                default:
                    if (cardAction == null) {
                        C46471f.m146418a(reader, "cardAction");
                        throw new KotlinNothingValueException();
                    }
                    if (strFromJson2 == null) {
                        C46471f.m146418a(reader, "primary");
                        throw new KotlinNothingValueException();
                    }
                    if (listFromJson == null) {
                        C46471f.m146418a(reader, "secondaries");
                        throw new KotlinNothingValueException();
                    }
                    if (trigger == null) {
                        C46471f.m146418a(reader, "trigger");
                        throw new KotlinNothingValueException();
                    }
                    if (unsaveTrigger != null) {
                        return new TripsUIItinerarySavedItem(strFromJson, cardAction, image, pricePrimer, strFromJson2, listFromJson, trigger, unsaveTrigger);
                    }
                    C46471f.m146418a(reader, "unsaveTrigger");
                    throw new KotlinNothingValueException();
            }
        }
    }

    @Override // ma.InterfaceC46460a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public void toJson(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, @NotNull TripsUIItinerarySavedItem value) throws IOException {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        Intrinsics.checkNotNullParameter(value, "value");
        writer.mo193593r0(Constants.HOTEL_FILTER_ACCESSIBILITY);
        C46463b.f186415i.toJson(writer, customScalarAdapters, value.getAccessibility());
        writer.mo193593r0("cardAction");
        C46463b.m146339c(C75191m5.f303625a, true).toJson(writer, customScalarAdapters, value.getCardAction());
        writer.mo193593r0(ProductDetailsNavigationKt.PRODUCT_DETAILS_IMAGE_ARG);
        C46463b.m146338b(C46463b.m146339c(C75199n5.f303649a, true)).toJson(writer, customScalarAdapters, value.getImage());
        writer.mo193593r0("pricePrimer");
        C46463b.m146338b(C46463b.m146339c(C75207o5.f303681a, true)).toJson(writer, customScalarAdapters, value.getPricePrimer());
        writer.mo193593r0("primary");
        C46463b.f186407a.toJson(writer, customScalarAdapters, value.getPrimary());
        writer.mo193593r0("secondaries");
        C46463b.m146337a(C46463b.m146339c(C75215p5.f303711a, true)).toJson(writer, customScalarAdapters, value.m235700f());
        writer.mo193593r0("trigger");
        C46463b.m146339c(C75223q5.f303751a, true).toJson(writer, customScalarAdapters, value.getTrigger());
        writer.mo193593r0("unsaveTrigger");
        C46463b.m146339c(C75239s5.f303806a, true).toJson(writer, customScalarAdapters, value.getUnsaveTrigger());
    }
}
