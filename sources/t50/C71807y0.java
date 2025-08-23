package t50;

import com.expedia.bookings.utils.Constants;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.IconElement;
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
import t50.TripsUIActionCount;

/* compiled from: TripsUIActionCountImpl_ResponseAdapter.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, m122960d2 = {"Lt50/y0;", "Lma/a;", "Lt50/u0;", "<init>", "()V", "Lqa/f;", "reader", "Lma/c0;", "customScalarAdapters", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lqa/f;Lma/c0;)Lt50/u0;", "Lqa/g;", "writer", "value", "", "b", "(Lqa/g;Lma/c0;Lt50/u0;)V", "", "", "Ljava/util/List;", "getRESPONSE_NAMES", "()Ljava/util/List;", "RESPONSE_NAMES", "trips_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: t50.y0 */
/* loaded from: classes16.dex */
public final class C71807y0 implements InterfaceC46460a<TripsUIActionCount> {

    /* renamed from: a */
    @NotNull
    public static final C71807y0 f287838a = new C71807y0();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<String> RESPONSE_NAMES = C41063f.m123530q(Constants.HOTEL_FILTER_ACCESSIBILITY, "analytics", "count", IconElement.JSON_PROPERTY_ICON, "id", "impressionAnalytics", "timestamp");

    /* renamed from: c */
    public static final int f287840c = 8;

    @Override // ma.InterfaceC46460a
    @NotNull
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public TripsUIActionCount fromJson(@NotNull InterfaceC62144f reader, @NotNull C46466c0 customScalarAdapters) throws IOException {
        Intrinsics.checkNotNullParameter(reader, "reader");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        Integer numFromJson = null;
        String strFromJson = null;
        TripsUIActionCount.Analytics analytics = null;
        TripsUIActionCount.Icon icon = null;
        String strFromJson2 = null;
        TripsUIActionCount.ImpressionAnalytics impressionAnalytics = null;
        String strFromJson3 = null;
        while (true) {
            switch (reader.selectName(RESPONSE_NAMES)) {
                case 0:
                    strFromJson = C46463b.f186407a.fromJson(reader, customScalarAdapters);
                    break;
                case 1:
                    analytics = (TripsUIActionCount.Analytics) C46463b.m146339c(C71789v0.f287765a, true).fromJson(reader, customScalarAdapters);
                    break;
                case 2:
                    numFromJson = C46463b.f186408b.fromJson(reader, customScalarAdapters);
                    break;
                case 3:
                    icon = (TripsUIActionCount.Icon) C46463b.m146339c(C71795w0.f287785a, true).fromJson(reader, customScalarAdapters);
                    break;
                case 4:
                    strFromJson2 = C46463b.f186407a.fromJson(reader, customScalarAdapters);
                    break;
                case 5:
                    impressionAnalytics = (TripsUIActionCount.ImpressionAnalytics) C46463b.m146338b(C46463b.m146339c(C71801x0.f287807a, true)).fromJson(reader, customScalarAdapters);
                    break;
                case 6:
                    strFromJson3 = C46463b.f186407a.fromJson(reader, customScalarAdapters);
                    break;
                default:
                    if (strFromJson == null) {
                        C46471f.m146418a(reader, Constants.HOTEL_FILTER_ACCESSIBILITY);
                        throw new KotlinNothingValueException();
                    }
                    if (analytics == null) {
                        C46471f.m146418a(reader, "analytics");
                        throw new KotlinNothingValueException();
                    }
                    if (numFromJson == null) {
                        C46471f.m146418a(reader, "count");
                        throw new KotlinNothingValueException();
                    }
                    int iIntValue = numFromJson.intValue();
                    if (icon == null) {
                        C46471f.m146418a(reader, IconElement.JSON_PROPERTY_ICON);
                        throw new KotlinNothingValueException();
                    }
                    if (strFromJson2 == null) {
                        C46471f.m146418a(reader, "id");
                        throw new KotlinNothingValueException();
                    }
                    if (strFromJson3 != null) {
                        return new TripsUIActionCount(strFromJson, analytics, iIntValue, icon, strFromJson2, impressionAnalytics, strFromJson3);
                    }
                    C46471f.m146418a(reader, "timestamp");
                    throw new KotlinNothingValueException();
            }
        }
    }

    @Override // ma.InterfaceC46460a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public void toJson(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, @NotNull TripsUIActionCount value) throws IOException {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        Intrinsics.checkNotNullParameter(value, "value");
        writer.mo193593r0(Constants.HOTEL_FILTER_ACCESSIBILITY);
        InterfaceC46460a<String> interfaceC46460a = C46463b.f186407a;
        interfaceC46460a.toJson(writer, customScalarAdapters, value.getAccessibility());
        writer.mo193593r0("analytics");
        C46463b.m146339c(C71789v0.f287765a, true).toJson(writer, customScalarAdapters, value.getAnalytics());
        writer.mo193593r0("count");
        C46463b.f186408b.toJson(writer, customScalarAdapters, Integer.valueOf(value.getCount()));
        writer.mo193593r0(IconElement.JSON_PROPERTY_ICON);
        C46463b.m146339c(C71795w0.f287785a, true).toJson(writer, customScalarAdapters, value.getIcon());
        writer.mo193593r0("id");
        interfaceC46460a.toJson(writer, customScalarAdapters, value.getId());
        writer.mo193593r0("impressionAnalytics");
        C46463b.m146338b(C46463b.m146339c(C71801x0.f287807a, true)).toJson(writer, customScalarAdapters, value.getImpressionAnalytics());
        writer.mo193593r0("timestamp");
        interfaceC46460a.toJson(writer, customScalarAdapters, value.getTimestamp());
    }
}
