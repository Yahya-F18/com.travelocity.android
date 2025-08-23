package p745xm;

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
import p183dn.C22684s1;
import p183dn.DestinationGuidanceCarouselFragment;
import p709wm.DestinationRecommendationGuidanceQuery;
import qa.InterfaceC62144f;
import qa.InterfaceC62145g;

/* compiled from: DestinationRecommendationGuidanceQuery_ResponseAdapter.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, m122960d2 = {"Lxm/b0;", "Lma/a;", "Lwm/e$e;", "<init>", "()V", "Lqa/f;", "reader", "Lma/c0;", "customScalarAdapters", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lqa/f;Lma/c0;)Lwm/e$e;", "Lqa/g;", "writer", "value", "", "b", "(Lqa/g;Lma/c0;Lwm/e$e;)V", "", "", "Ljava/util/List;", "getRESPONSE_NAMES", "()Ljava/util/List;", "RESPONSE_NAMES", "destination_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: xm.b0 */
/* loaded from: classes14.dex */
public final class C83232b0 implements InterfaceC46460a<DestinationRecommendationGuidanceQuery.RecommendationCarousel> {

    /* renamed from: a */
    @NotNull
    public static final C83232b0 f343470a = new C83232b0();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<String> RESPONSE_NAMES = C41063f.m123530q("__typename", "heading", "subHeading", "analytics", Constants.HOTEL_FILTER_ACCESSIBILITY);

    /* renamed from: c */
    public static final int f343472c = 8;

    @Override // ma.InterfaceC46460a
    @NotNull
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public DestinationRecommendationGuidanceQuery.RecommendationCarousel fromJson(@NotNull InterfaceC62144f reader, @NotNull C46466c0 customScalarAdapters) throws IOException {
        Intrinsics.checkNotNullParameter(reader, "reader");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        String strFromJson = null;
        DestinationRecommendationGuidanceQuery.Heading heading = null;
        DestinationRecommendationGuidanceQuery.SubHeading subHeading = null;
        DestinationRecommendationGuidanceQuery.Analytics analytics = null;
        String strFromJson2 = null;
        while (true) {
            int iSelectName = reader.selectName(RESPONSE_NAMES);
            if (iSelectName == 0) {
                strFromJson = C46463b.f186407a.fromJson(reader, customScalarAdapters);
            } else if (iSelectName == 1) {
                heading = (DestinationRecommendationGuidanceQuery.Heading) C46463b.m146340d(C83225a0.f343451a, false, 1, null).fromJson(reader, customScalarAdapters);
            } else if (iSelectName == 2) {
                subHeading = (DestinationRecommendationGuidanceQuery.SubHeading) C46463b.m146340d(C83239c0.f343487a, false, 1, null).fromJson(reader, customScalarAdapters);
            } else if (iSelectName == 3) {
                analytics = (DestinationRecommendationGuidanceQuery.Analytics) C46463b.m146339c(C83379y.f343840a, true).fromJson(reader, customScalarAdapters);
            } else {
                if (iSelectName != 4) {
                    break;
                }
                strFromJson2 = C46463b.f186407a.fromJson(reader, customScalarAdapters);
            }
        }
        reader.rewind();
        DestinationGuidanceCarouselFragment destinationGuidanceCarouselFragmentFromJson = C22684s1.f78455a.fromJson(reader, customScalarAdapters);
        if (strFromJson == null) {
            C46471f.m146418a(reader, "__typename");
            throw new KotlinNothingValueException();
        }
        if (heading == null) {
            C46471f.m146418a(reader, "heading");
            throw new KotlinNothingValueException();
        }
        if (subHeading == null) {
            C46471f.m146418a(reader, "subHeading");
            throw new KotlinNothingValueException();
        }
        if (analytics == null) {
            C46471f.m146418a(reader, "analytics");
            throw new KotlinNothingValueException();
        }
        if (strFromJson2 != null) {
            return new DestinationRecommendationGuidanceQuery.RecommendationCarousel(strFromJson, heading, subHeading, analytics, strFromJson2, destinationGuidanceCarouselFragmentFromJson);
        }
        C46471f.m146418a(reader, Constants.HOTEL_FILTER_ACCESSIBILITY);
        throw new KotlinNothingValueException();
    }

    @Override // ma.InterfaceC46460a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public void toJson(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, @NotNull DestinationRecommendationGuidanceQuery.RecommendationCarousel value) throws IOException {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        Intrinsics.checkNotNullParameter(value, "value");
        writer.mo193593r0("__typename");
        InterfaceC46460a<String> interfaceC46460a = C46463b.f186407a;
        interfaceC46460a.toJson(writer, customScalarAdapters, value.get__typename());
        writer.mo193593r0("heading");
        C46463b.m146340d(C83225a0.f343451a, false, 1, null).toJson(writer, customScalarAdapters, value.getHeading());
        writer.mo193593r0("subHeading");
        C46463b.m146340d(C83239c0.f343487a, false, 1, null).toJson(writer, customScalarAdapters, value.getSubHeading());
        writer.mo193593r0("analytics");
        C46463b.m146339c(C83379y.f343840a, true).toJson(writer, customScalarAdapters, value.getAnalytics());
        writer.mo193593r0(Constants.HOTEL_FILTER_ACCESSIBILITY);
        interfaceC46460a.toJson(writer, customScalarAdapters, value.getAccessibility());
        C22684s1.f78455a.toJson(writer, customScalarAdapters, value.getDestinationGuidanceCarouselFragment());
    }
}
