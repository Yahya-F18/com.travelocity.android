package u90;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.ConditionArgument;
import da0.C21426j;
import da0.TripsUIItineraryActionButtonItem;
import java.util.List;
import kotlin.KotlinNothingValueException;
import kotlin.Metadata;
import kotlin.collections.C41063f;
import kotlin.jvm.internal.Intrinsics;
import ma.C46463b;
import ma.C46466c0;
import ma.C46471f;
import ma.C46487n;
import ma.InterfaceC46460a;
import org.jetbrains.annotations.NotNull;
import qa.InterfaceC62144f;
import qa.InterfaceC62145g;

/* compiled from: TripsUIItinerarySectionItemImpl_ResponseAdapter.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, m122960d2 = {"Lu90/b6;", "Lma/a;", "Lu90/a6;", "<init>", "()V", "Lqa/f;", "reader", "Lma/c0;", "customScalarAdapters", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lqa/f;Lma/c0;)Lu90/a6;", "Lqa/g;", "writer", "value", "", "b", "(Lqa/g;Lma/c0;Lu90/a6;)V", "", "", "Ljava/util/List;", "getRESPONSE_NAMES", "()Ljava/util/List;", "RESPONSE_NAMES", "trips_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: u90.b6 */
/* loaded from: classes16.dex */
public final class C75104b6 implements InterfaceC46460a<TripsUIItinerarySectionItem> {

    /* renamed from: a */
    @NotNull
    public static final C75104b6 f303252a = new C75104b6();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<String> RESPONSE_NAMES = C41063f.m123530q("__typename", ConditionArgument.JSON_PROPERTY_IDENTIFIER);

    /* renamed from: c */
    public static final int f303254c = 8;

    @Override // ma.InterfaceC46460a
    @NotNull
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public TripsUIItinerarySectionItem fromJson(@NotNull InterfaceC62144f reader, @NotNull C46466c0 customScalarAdapters) {
        TripsUIItineraryItem tripsUIItineraryItemFromJson;
        TripsUIItineraryExpandoSectionItem tripsUIItineraryExpandoSectionItemFromJson;
        TripsUIItineraryExternalRestaurantRecommendationItem tripsUIItineraryExternalRestaurantRecommendationItemFromJson;
        TripsUIItineraryActionButtonItem tripsUIItineraryActionButtonItemFromJson;
        Intrinsics.checkNotNullParameter(reader, "reader");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        TripsUIItineraryExternalRecommendationExpandoItem tripsUIItineraryExternalRecommendationExpandoItemFromJson = null;
        String strFromJson = null;
        String strFromJson2 = null;
        while (true) {
            int iSelectName = reader.selectName(RESPONSE_NAMES);
            if (iSelectName == 0) {
                strFromJson = C46463b.f186407a.fromJson(reader, customScalarAdapters);
            } else {
                if (iSelectName != 1) {
                    break;
                }
                strFromJson2 = C46463b.f186407a.fromJson(reader, customScalarAdapters);
            }
        }
        if (strFromJson == null) {
            throw new IllegalStateException("__typename was not found");
        }
        if (C46487n.m146445c(C46487n.m146453k("TripsUIItineraryItem"), customScalarAdapters.falseVariables, strFromJson, customScalarAdapters.deferredFragmentIdentifiers, null)) {
            reader.rewind();
            tripsUIItineraryItemFromJson = C75119d5.f303322a.fromJson(reader, customScalarAdapters);
        } else {
            tripsUIItineraryItemFromJson = null;
        }
        if (C46487n.m146445c(C46487n.m146453k("TripsUIItineraryExpandoSectionItem"), customScalarAdapters.falseVariables, strFromJson, customScalarAdapters.deferredFragmentIdentifiers, null)) {
            reader.rewind();
            tripsUIItineraryExpandoSectionItemFromJson = C75293z3.f304032a.fromJson(reader, customScalarAdapters);
        } else {
            tripsUIItineraryExpandoSectionItemFromJson = null;
        }
        if (C46487n.m146445c(C46487n.m146453k("TripsUIItineraryExternalRestaurantRecommendationItem"), customScalarAdapters.falseVariables, strFromJson, customScalarAdapters.deferredFragmentIdentifiers, null)) {
            reader.rewind();
            tripsUIItineraryExternalRestaurantRecommendationItemFromJson = C75214p4.f303708a.fromJson(reader, customScalarAdapters);
        } else {
            tripsUIItineraryExternalRestaurantRecommendationItemFromJson = null;
        }
        if (C46487n.m146445c(C46487n.m146453k("TripsUIItineraryActionButtonItem"), customScalarAdapters.falseVariables, strFromJson, customScalarAdapters.deferredFragmentIdentifiers, null)) {
            reader.rewind();
            tripsUIItineraryActionButtonItemFromJson = C21426j.f73933a.fromJson(reader, customScalarAdapters);
        } else {
            tripsUIItineraryActionButtonItemFromJson = null;
        }
        if (C46487n.m146445c(C46487n.m146453k("TripsUIItineraryExternalRecommendationExpandoItem"), customScalarAdapters.falseVariables, strFromJson, customScalarAdapters.deferredFragmentIdentifiers, null)) {
            reader.rewind();
            tripsUIItineraryExternalRecommendationExpandoItemFromJson = C75182l4.f303570a.fromJson(reader, customScalarAdapters);
        }
        TripsUIItineraryExternalRecommendationExpandoItem tripsUIItineraryExternalRecommendationExpandoItem = tripsUIItineraryExternalRecommendationExpandoItemFromJson;
        if (strFromJson2 != null) {
            return new TripsUIItinerarySectionItem(strFromJson, strFromJson2, tripsUIItineraryItemFromJson, tripsUIItineraryExpandoSectionItemFromJson, tripsUIItineraryExternalRestaurantRecommendationItemFromJson, tripsUIItineraryActionButtonItemFromJson, tripsUIItineraryExternalRecommendationExpandoItem);
        }
        C46471f.m146418a(reader, ConditionArgument.JSON_PROPERTY_IDENTIFIER);
        throw new KotlinNothingValueException();
    }

    @Override // ma.InterfaceC46460a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public void toJson(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, @NotNull TripsUIItinerarySectionItem value) {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        Intrinsics.checkNotNullParameter(value, "value");
        writer.mo193593r0("__typename");
        InterfaceC46460a<String> interfaceC46460a = C46463b.f186407a;
        interfaceC46460a.toJson(writer, customScalarAdapters, value.get__typename());
        writer.mo193593r0(ConditionArgument.JSON_PROPERTY_IDENTIFIER);
        interfaceC46460a.toJson(writer, customScalarAdapters, value.getIdentifier());
        if (value.getTripsUIItineraryItem() != null) {
            C75119d5.f303322a.toJson(writer, customScalarAdapters, value.getTripsUIItineraryItem());
        }
        if (value.getTripsUIItineraryExpandoSectionItem() != null) {
            C75293z3.f304032a.toJson(writer, customScalarAdapters, value.getTripsUIItineraryExpandoSectionItem());
        }
        if (value.getTripsUIItineraryExternalRestaurantRecommendationItem() != null) {
            C75214p4.f303708a.toJson(writer, customScalarAdapters, value.getTripsUIItineraryExternalRestaurantRecommendationItem());
        }
        if (value.getTripsUIItineraryActionButtonItem() != null) {
            C21426j.f73933a.toJson(writer, customScalarAdapters, value.getTripsUIItineraryActionButtonItem());
        }
        if (value.getTripsUIItineraryExternalRecommendationExpandoItem() != null) {
            C75182l4.f303570a.toJson(writer, customScalarAdapters, value.getTripsUIItineraryExternalRecommendationExpandoItem());
        }
    }
}
