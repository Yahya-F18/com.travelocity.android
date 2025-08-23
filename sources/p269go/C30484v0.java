package p269go;

import com.expedia.bookings.utils.Constants;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import fo.CollectionLodgingCarouselComponentLoadQuery;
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

/* compiled from: CollectionLodgingCarouselComponentLoadQuery_ResponseAdapter.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, m122960d2 = {"Lgo/v0;", "Lma/a;", "Lfo/b$r0;", "<init>", "()V", "Lqa/f;", "reader", "Lma/c0;", "customScalarAdapters", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lqa/f;Lma/c0;)Lfo/b$r0;", "Lqa/g;", "writer", "value", "", "b", "(Lqa/g;Lma/c0;Lfo/b$r0;)V", "", "", "Ljava/util/List;", "getRESPONSE_NAMES", "()Ljava/util/List;", "RESPONSE_NAMES", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: go.v0 */
/* loaded from: classes14.dex */
public final class C30484v0 implements InterfaceC46460a<CollectionLodgingCarouselComponentLoadQuery.OnIncentivesActionLink1> {

    /* renamed from: a */
    @NotNull
    public static final C30484v0 f113906a = new C30484v0();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<String> RESPONSE_NAMES = C41063f.m123530q("resource", "button", Constants.HOTEL_FILTER_ACCESSIBILITY, "impressionAnalytics", "clickAnalytics", "presentedAnalytics", "selectedAnalytics");

    @Override // ma.InterfaceC46460a
    @NotNull
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public CollectionLodgingCarouselComponentLoadQuery.OnIncentivesActionLink1 fromJson(@NotNull InterfaceC62144f reader, @NotNull C46466c0 customScalarAdapters) {
        Intrinsics.checkNotNullParameter(reader, "reader");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        CollectionLodgingCarouselComponentLoadQuery.Resource1 resource1 = null;
        CollectionLodgingCarouselComponentLoadQuery.Button1 button1 = null;
        String strFromJson = null;
        CollectionLodgingCarouselComponentLoadQuery.ImpressionAnalytics1 impressionAnalytics1 = null;
        CollectionLodgingCarouselComponentLoadQuery.ClickAnalytics1 clickAnalytics1 = null;
        CollectionLodgingCarouselComponentLoadQuery.PresentedAnalytics1 presentedAnalytics1 = null;
        CollectionLodgingCarouselComponentLoadQuery.SelectedAnalytics1 selectedAnalytics1 = null;
        while (true) {
            switch (reader.selectName(RESPONSE_NAMES)) {
                case 0:
                    resource1 = (CollectionLodgingCarouselComponentLoadQuery.Resource1) C46463b.m146340d(C30464o1.f113866a, false, 1, null).fromJson(reader, customScalarAdapters);
                    break;
                case 1:
                    button1 = (CollectionLodgingCarouselComponentLoadQuery.Button1) C46463b.m146338b(C46463b.m146339c(C30444i.f113826a, true)).fromJson(reader, customScalarAdapters);
                    break;
                case 2:
                    strFromJson = C46463b.f186415i.fromJson(reader, customScalarAdapters);
                    break;
                case 3:
                    impressionAnalytics1 = (CollectionLodgingCarouselComponentLoadQuery.ImpressionAnalytics1) C46463b.m146340d(C30416a0.f113773a, false, 1, null).fromJson(reader, customScalarAdapters);
                    break;
                case 4:
                    clickAnalytics1 = (CollectionLodgingCarouselComponentLoadQuery.ClickAnalytics1) C46463b.m146340d(C30456m.f113850a, false, 1, null).fromJson(reader, customScalarAdapters);
                    break;
                case 5:
                    presentedAnalytics1 = (CollectionLodgingCarouselComponentLoadQuery.PresentedAnalytics1) C46463b.m146338b(C46463b.m146339c(C30440g1.f113818a, true)).fromJson(reader, customScalarAdapters);
                    break;
                case 6:
                    selectedAnalytics1 = (CollectionLodgingCarouselComponentLoadQuery.SelectedAnalytics1) C46463b.m146338b(C46463b.m146339c(C30470q1.f113878a, true)).fromJson(reader, customScalarAdapters);
                    break;
                default:
                    if (resource1 == null) {
                        C46471f.m146418a(reader, "resource");
                        throw new KotlinNothingValueException();
                    }
                    if (impressionAnalytics1 == null) {
                        C46471f.m146418a(reader, "impressionAnalytics");
                        throw new KotlinNothingValueException();
                    }
                    if (clickAnalytics1 != null) {
                        return new CollectionLodgingCarouselComponentLoadQuery.OnIncentivesActionLink1(resource1, button1, strFromJson, impressionAnalytics1, clickAnalytics1, presentedAnalytics1, selectedAnalytics1);
                    }
                    C46471f.m146418a(reader, "clickAnalytics");
                    throw new KotlinNothingValueException();
            }
        }
    }

    @Override // ma.InterfaceC46460a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public void toJson(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, @NotNull CollectionLodgingCarouselComponentLoadQuery.OnIncentivesActionLink1 value) throws IOException {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        Intrinsics.checkNotNullParameter(value, "value");
        writer.mo193593r0("resource");
        C46463b.m146340d(C30464o1.f113866a, false, 1, null).toJson(writer, customScalarAdapters, value.getResource());
        writer.mo193593r0("button");
        C46463b.m146338b(C46463b.m146339c(C30444i.f113826a, true)).toJson(writer, customScalarAdapters, value.getButton());
        writer.mo193593r0(Constants.HOTEL_FILTER_ACCESSIBILITY);
        C46463b.f186415i.toJson(writer, customScalarAdapters, value.getAccessibility());
        writer.mo193593r0("impressionAnalytics");
        C46463b.m146340d(C30416a0.f113773a, false, 1, null).toJson(writer, customScalarAdapters, value.getImpressionAnalytics());
        writer.mo193593r0("clickAnalytics");
        C46463b.m146340d(C30456m.f113850a, false, 1, null).toJson(writer, customScalarAdapters, value.getClickAnalytics());
        writer.mo193593r0("presentedAnalytics");
        C46463b.m146338b(C46463b.m146339c(C30440g1.f113818a, true)).toJson(writer, customScalarAdapters, value.getPresentedAnalytics());
        writer.mo193593r0("selectedAnalytics");
        C46463b.m146338b(C46463b.m146339c(C30470q1.f113878a, true)).toJson(writer, customScalarAdapters, value.getSelectedAnalytics());
    }
}
