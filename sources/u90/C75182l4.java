package u90;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.ConditionArgument;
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
import u90.TripsUIItineraryExternalRecommendationExpandoItem;

/* compiled from: TripsUIItineraryExternalRecommendationExpandoItemImpl_ResponseAdapter.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, m122960d2 = {"Lu90/l4;", "Lma/a;", "Lu90/g4;", "<init>", "()V", "Lqa/f;", "reader", "Lma/c0;", "customScalarAdapters", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lqa/f;Lma/c0;)Lu90/g4;", "Lqa/g;", "writer", "value", "", "b", "(Lqa/g;Lma/c0;Lu90/g4;)V", "", "", "Ljava/util/List;", "getRESPONSE_NAMES", "()Ljava/util/List;", "RESPONSE_NAMES", "trips_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: u90.l4 */
/* loaded from: classes16.dex */
public final class C75182l4 implements InterfaceC46460a<TripsUIItineraryExternalRecommendationExpandoItem> {

    /* renamed from: a */
    @NotNull
    public static final C75182l4 f303570a = new C75182l4();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<String> RESPONSE_NAMES = C41063f.m123530q("expando", "externalAISearchPrimer", "externalRecommendationsPrimer", ConditionArgument.JSON_PROPERTY_IDENTIFIER, "loadingClickstreamAnalytics", "loadingText");

    /* renamed from: c */
    public static final int f303572c = 8;

    @Override // ma.InterfaceC46460a
    @NotNull
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public TripsUIItineraryExternalRecommendationExpandoItem fromJson(@NotNull InterfaceC62144f reader, @NotNull C46466c0 customScalarAdapters) throws IOException {
        Intrinsics.checkNotNullParameter(reader, "reader");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        TripsUIItineraryExternalRecommendationExpandoItem.Expando expando = null;
        TripsUIItineraryExternalRecommendationExpandoItem.ExternalAISearchPrimer externalAISearchPrimer = null;
        TripsUIItineraryExternalRecommendationExpandoItem.ExternalRecommendationsPrimer externalRecommendationsPrimer = null;
        String strFromJson = null;
        TripsUIItineraryExternalRecommendationExpandoItem.LoadingClickstreamAnalytics loadingClickstreamAnalytics = null;
        String strFromJson2 = null;
        while (true) {
            int iSelectName = reader.selectName(RESPONSE_NAMES);
            if (iSelectName == 0) {
                expando = (TripsUIItineraryExternalRecommendationExpandoItem.Expando) C46463b.m146339c(C75150h4.f303439a, true).fromJson(reader, customScalarAdapters);
            } else if (iSelectName == 1) {
                externalAISearchPrimer = (TripsUIItineraryExternalRecommendationExpandoItem.ExternalAISearchPrimer) C46463b.m146339c(C75158i4.f303467a, true).fromJson(reader, customScalarAdapters);
            } else if (iSelectName == 2) {
                externalRecommendationsPrimer = (TripsUIItineraryExternalRecommendationExpandoItem.ExternalRecommendationsPrimer) C46463b.m146339c(C75166j4.f303502a, true).fromJson(reader, customScalarAdapters);
            } else if (iSelectName == 3) {
                strFromJson = C46463b.f186407a.fromJson(reader, customScalarAdapters);
            } else if (iSelectName == 4) {
                loadingClickstreamAnalytics = (TripsUIItineraryExternalRecommendationExpandoItem.LoadingClickstreamAnalytics) C46463b.m146338b(C46463b.m146339c(C75174k4.f303533a, true)).fromJson(reader, customScalarAdapters);
            } else {
                if (iSelectName != 5) {
                    break;
                }
                strFromJson2 = C46463b.f186415i.fromJson(reader, customScalarAdapters);
            }
        }
        if (expando == null) {
            C46471f.m146418a(reader, "expando");
            throw new KotlinNothingValueException();
        }
        if (externalAISearchPrimer == null) {
            C46471f.m146418a(reader, "externalAISearchPrimer");
            throw new KotlinNothingValueException();
        }
        if (externalRecommendationsPrimer == null) {
            C46471f.m146418a(reader, "externalRecommendationsPrimer");
            throw new KotlinNothingValueException();
        }
        if (strFromJson != null) {
            return new TripsUIItineraryExternalRecommendationExpandoItem(expando, externalAISearchPrimer, externalRecommendationsPrimer, strFromJson, loadingClickstreamAnalytics, strFromJson2);
        }
        C46471f.m146418a(reader, ConditionArgument.JSON_PROPERTY_IDENTIFIER);
        throw new KotlinNothingValueException();
    }

    @Override // ma.InterfaceC46460a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public void toJson(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, @NotNull TripsUIItineraryExternalRecommendationExpandoItem value) throws IOException {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        Intrinsics.checkNotNullParameter(value, "value");
        writer.mo193593r0("expando");
        C46463b.m146339c(C75150h4.f303439a, true).toJson(writer, customScalarAdapters, value.getExpando());
        writer.mo193593r0("externalAISearchPrimer");
        C46463b.m146339c(C75158i4.f303467a, true).toJson(writer, customScalarAdapters, value.getExternalAISearchPrimer());
        writer.mo193593r0("externalRecommendationsPrimer");
        C46463b.m146339c(C75166j4.f303502a, true).toJson(writer, customScalarAdapters, value.getExternalRecommendationsPrimer());
        writer.mo193593r0(ConditionArgument.JSON_PROPERTY_IDENTIFIER);
        C46463b.f186407a.toJson(writer, customScalarAdapters, value.getIdentifier());
        writer.mo193593r0("loadingClickstreamAnalytics");
        C46463b.m146338b(C46463b.m146339c(C75174k4.f303533a, true)).toJson(writer, customScalarAdapters, value.getLoadingClickstreamAnalytics());
        writer.mo193593r0("loadingText");
        C46463b.f186415i.toJson(writer, customScalarAdapters, value.getLoadingText());
    }
}
