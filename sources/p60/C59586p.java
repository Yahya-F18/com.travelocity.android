package p60;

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
import p60.TripUIExternalRestaurantRecommendationCard;
import qa.InterfaceC62144f;
import qa.InterfaceC62145g;

/* compiled from: TripUIExternalRestaurantRecommendationCardImpl_ResponseAdapter.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, m122960d2 = {"Lp60/p;", "Lma/a;", "Lp60/h;", "<init>", "()V", "Lqa/f;", "reader", "Lma/c0;", "customScalarAdapters", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lqa/f;Lma/c0;)Lp60/h;", "Lqa/g;", "writer", "value", "", "b", "(Lqa/g;Lma/c0;Lp60/h;)V", "", "", "Ljava/util/List;", "getRESPONSE_NAMES", "()Ljava/util/List;", "RESPONSE_NAMES", "trips_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: p60.p */
/* loaded from: classes16.dex */
public final class C59586p implements InterfaceC46460a<TripUIExternalRestaurantRecommendationCard> {

    /* renamed from: a */
    @NotNull
    public static final C59586p f236721a = new C59586p();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<String> RESPONSE_NAMES = C41063f.m123530q("addToItineraryButton", "spotlightCard", "media", "primary", "rating", "secondaries", "logo", "action", Constants.HOTEL_FILTER_ACCESSIBILITY);

    /* renamed from: c */
    public static final int f236723c = 8;

    @Override // ma.InterfaceC46460a
    @NotNull
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public TripUIExternalRestaurantRecommendationCard fromJson(@NotNull InterfaceC62144f reader, @NotNull C46466c0 customScalarAdapters) throws IOException {
        Intrinsics.checkNotNullParameter(reader, "reader");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        TripUIExternalRestaurantRecommendationCard.AddToItineraryButton addToItineraryButton = null;
        TripUIExternalRestaurantRecommendationCard.SpotlightCard spotlightCard = null;
        TripUIExternalRestaurantRecommendationCard.Media media = null;
        String strFromJson = null;
        TripUIExternalRestaurantRecommendationCard.Rating rating = null;
        List listFromJson = null;
        TripUIExternalRestaurantRecommendationCard.Logo logo = null;
        TripUIExternalRestaurantRecommendationCard.Action action = null;
        String strFromJson2 = null;
        while (true) {
            switch (reader.selectName(RESPONSE_NAMES)) {
                case 0:
                    addToItineraryButton = (TripUIExternalRestaurantRecommendationCard.AddToItineraryButton) C46463b.m146338b(C46463b.m146339c(C59553j.f236606a, true)).fromJson(reader, customScalarAdapters);
                    break;
                case 1:
                    spotlightCard = (TripUIExternalRestaurantRecommendationCard.SpotlightCard) C46463b.m146338b(C46463b.m146339c(C59581o.f236699a, true)).fromJson(reader, customScalarAdapters);
                    break;
                case 2:
                    media = (TripUIExternalRestaurantRecommendationCard.Media) C46463b.m146338b(C46463b.m146339c(C59565l.f236647a, true)).fromJson(reader, customScalarAdapters);
                    break;
                case 3:
                    strFromJson = C46463b.f186407a.fromJson(reader, customScalarAdapters);
                    break;
                case 4:
                    rating = (TripUIExternalRestaurantRecommendationCard.Rating) C46463b.m146338b(C46463b.m146339c(C59571m.f236669a, true)).fromJson(reader, customScalarAdapters);
                    break;
                case 5:
                    listFromJson = C46463b.m146337a(C46463b.m146339c(C59576n.f236684a, true)).fromJson(reader, customScalarAdapters);
                    break;
                case 6:
                    logo = (TripUIExternalRestaurantRecommendationCard.Logo) C46463b.m146338b(C46463b.m146339c(C59559k.f236624a, true)).fromJson(reader, customScalarAdapters);
                    break;
                case 7:
                    action = (TripUIExternalRestaurantRecommendationCard.Action) C46463b.m146338b(C46463b.m146339c(C59547i.f236585a, true)).fromJson(reader, customScalarAdapters);
                    break;
                case 8:
                    strFromJson2 = C46463b.f186415i.fromJson(reader, customScalarAdapters);
                    break;
                default:
                    if (strFromJson == null) {
                        C46471f.m146418a(reader, "primary");
                        throw new KotlinNothingValueException();
                    }
                    if (listFromJson != null) {
                        return new TripUIExternalRestaurantRecommendationCard(addToItineraryButton, spotlightCard, media, strFromJson, rating, listFromJson, logo, action, strFromJson2);
                    }
                    C46471f.m146418a(reader, "secondaries");
                    throw new KotlinNothingValueException();
            }
        }
    }

    @Override // ma.InterfaceC46460a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public void toJson(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, @NotNull TripUIExternalRestaurantRecommendationCard value) throws IOException {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        Intrinsics.checkNotNullParameter(value, "value");
        writer.mo193593r0("addToItineraryButton");
        C46463b.m146338b(C46463b.m146339c(C59553j.f236606a, true)).toJson(writer, customScalarAdapters, value.getAddToItineraryButton());
        writer.mo193593r0("spotlightCard");
        C46463b.m146338b(C46463b.m146339c(C59581o.f236699a, true)).toJson(writer, customScalarAdapters, value.getSpotlightCard());
        writer.mo193593r0("media");
        C46463b.m146338b(C46463b.m146339c(C59565l.f236647a, true)).toJson(writer, customScalarAdapters, value.getMedia());
        writer.mo193593r0("primary");
        C46463b.f186407a.toJson(writer, customScalarAdapters, value.getPrimary());
        writer.mo193593r0("rating");
        C46463b.m146338b(C46463b.m146339c(C59571m.f236669a, true)).toJson(writer, customScalarAdapters, value.getRating());
        writer.mo193593r0("secondaries");
        C46463b.m146337a(C46463b.m146339c(C59576n.f236684a, true)).toJson(writer, customScalarAdapters, value.m186228h());
        writer.mo193593r0("logo");
        C46463b.m146338b(C46463b.m146339c(C59559k.f236624a, true)).toJson(writer, customScalarAdapters, value.getLogo());
        writer.mo193593r0("action");
        C46463b.m146338b(C46463b.m146339c(C59547i.f236585a, true)).toJson(writer, customScalarAdapters, value.getAction());
        writer.mo193593r0(Constants.HOTEL_FILTER_ACCESSIBILITY);
        C46463b.f186415i.toJson(writer, customScalarAdapters, value.getAccessibility());
    }
}
