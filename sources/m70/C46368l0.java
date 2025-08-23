package m70;

import com.expedia.bookings.utils.Constants;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.TabsElement;
import java.io.IOException;
import java.util.List;
import kotlin.KotlinNothingValueException;
import kotlin.Metadata;
import kotlin.collections.C41063f;
import kotlin.jvm.internal.Intrinsics;
import m70.TripsUIBookingSummarySuccessResponse;
import ma.C46463b;
import ma.C46466c0;
import ma.C46471f;
import ma.InterfaceC46460a;
import org.jetbrains.annotations.NotNull;
import qa.InterfaceC62144f;
import qa.InterfaceC62145g;

/* compiled from: TripsUIBookingSummarySuccessResponseImpl_ResponseAdapter.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, m122960d2 = {"Lm70/l0;", "Lma/a;", "Lm70/f0;", "<init>", "()V", "Lqa/f;", "reader", "Lma/c0;", "customScalarAdapters", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lqa/f;Lma/c0;)Lm70/f0;", "Lqa/g;", "writer", "value", "", "b", "(Lqa/g;Lma/c0;Lm70/f0;)V", "", "", "Ljava/util/List;", "getRESPONSE_NAMES", "()Ljava/util/List;", "RESPONSE_NAMES", "trips_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: m70.l0 */
/* loaded from: classes16.dex */
public final class C46368l0 implements InterfaceC46460a<TripsUIBookingSummarySuccessResponse> {

    /* renamed from: a */
    @NotNull
    public static final C46368l0 f185946a = new C46368l0();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<String> RESPONSE_NAMES = C41063f.m123530q("heading", "badge", "content", "impressionAnalytics", "clickstreamImpressionAnalytics", TabsElement.JSON_PROPERTY_DIVIDER, Constants.HOTEL_FILTER_ACCESSIBILITY);

    /* renamed from: c */
    public static final int f185948c = 8;

    @Override // ma.InterfaceC46460a
    @NotNull
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public TripsUIBookingSummarySuccessResponse fromJson(@NotNull InterfaceC62144f reader, @NotNull C46466c0 customScalarAdapters) throws IOException {
        Intrinsics.checkNotNullParameter(reader, "reader");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        String strFromJson = null;
        TripsUIBookingSummarySuccessResponse.Badge badge = null;
        TripsUIBookingSummarySuccessResponse.Content content = null;
        TripsUIBookingSummarySuccessResponse.ImpressionAnalytics impressionAnalytics = null;
        TripsUIBookingSummarySuccessResponse.ClickstreamImpressionAnalytics clickstreamImpressionAnalytics = null;
        TripsUIBookingSummarySuccessResponse.Divider divider = null;
        String strFromJson2 = null;
        while (true) {
            switch (reader.selectName(RESPONSE_NAMES)) {
                case 0:
                    strFromJson = C46463b.f186407a.fromJson(reader, customScalarAdapters);
                    break;
                case 1:
                    badge = (TripsUIBookingSummarySuccessResponse.Badge) C46463b.m146338b(C46463b.m146339c(C46358g0.f185907a, true)).fromJson(reader, customScalarAdapters);
                    break;
                case 2:
                    content = (TripsUIBookingSummarySuccessResponse.Content) C46463b.m146339c(C46362i0.f185919a, true).fromJson(reader, customScalarAdapters);
                    break;
                case 3:
                    impressionAnalytics = (TripsUIBookingSummarySuccessResponse.ImpressionAnalytics) C46463b.m146338b(C46463b.m146339c(C46366k0.f185940a, true)).fromJson(reader, customScalarAdapters);
                    break;
                case 4:
                    clickstreamImpressionAnalytics = (TripsUIBookingSummarySuccessResponse.ClickstreamImpressionAnalytics) C46463b.m146339c(C46360h0.f185913a, true).fromJson(reader, customScalarAdapters);
                    break;
                case 5:
                    divider = (TripsUIBookingSummarySuccessResponse.Divider) C46463b.m146338b(C46463b.m146339c(C46364j0.f185934a, true)).fromJson(reader, customScalarAdapters);
                    break;
                case 6:
                    strFromJson2 = C46463b.f186415i.fromJson(reader, customScalarAdapters);
                    break;
                default:
                    if (strFromJson == null) {
                        C46471f.m146418a(reader, "heading");
                        throw new KotlinNothingValueException();
                    }
                    if (content == null) {
                        C46471f.m146418a(reader, "content");
                        throw new KotlinNothingValueException();
                    }
                    if (clickstreamImpressionAnalytics != null) {
                        return new TripsUIBookingSummarySuccessResponse(strFromJson, badge, content, impressionAnalytics, clickstreamImpressionAnalytics, divider, strFromJson2);
                    }
                    C46471f.m146418a(reader, "clickstreamImpressionAnalytics");
                    throw new KotlinNothingValueException();
            }
        }
    }

    @Override // ma.InterfaceC46460a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public void toJson(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, @NotNull TripsUIBookingSummarySuccessResponse value) throws IOException {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        Intrinsics.checkNotNullParameter(value, "value");
        writer.mo193593r0("heading");
        C46463b.f186407a.toJson(writer, customScalarAdapters, value.getHeading());
        writer.mo193593r0("badge");
        C46463b.m146338b(C46463b.m146339c(C46358g0.f185907a, true)).toJson(writer, customScalarAdapters, value.getBadge());
        writer.mo193593r0("content");
        C46463b.m146339c(C46362i0.f185919a, true).toJson(writer, customScalarAdapters, value.getContent());
        writer.mo193593r0("impressionAnalytics");
        C46463b.m146338b(C46463b.m146339c(C46366k0.f185940a, true)).toJson(writer, customScalarAdapters, value.getImpressionAnalytics());
        writer.mo193593r0("clickstreamImpressionAnalytics");
        C46463b.m146339c(C46360h0.f185913a, true).toJson(writer, customScalarAdapters, value.getClickstreamImpressionAnalytics());
        writer.mo193593r0(TabsElement.JSON_PROPERTY_DIVIDER);
        C46463b.m146338b(C46463b.m146339c(C46364j0.f185934a, true)).toJson(writer, customScalarAdapters, value.getDivider());
        writer.mo193593r0(Constants.HOTEL_FILTER_ACCESSIBILITY);
        C46463b.f186415i.toJson(writer, customScalarAdapters, value.getAccessibility());
    }
}
