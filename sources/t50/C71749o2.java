package t50;

import com.expedia.bookings.utils.Constants;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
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
import t50.TripsUIDialog;

/* compiled from: TripsUIDialogImpl_ResponseAdapter.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, m122960d2 = {"Lt50/o2;", "Lma/a;", "Lt50/j2;", "<init>", "()V", "Lqa/f;", "reader", "Lma/c0;", "customScalarAdapters", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lqa/f;Lma/c0;)Lt50/j2;", "Lqa/g;", "writer", "value", "", "b", "(Lqa/g;Lma/c0;Lt50/j2;)V", "", "", "Ljava/util/List;", "getRESPONSE_NAMES", "()Ljava/util/List;", "RESPONSE_NAMES", "trips_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: t50.o2 */
/* loaded from: classes16.dex */
public final class C71749o2 implements InterfaceC46460a<TripsUIDialog> {

    /* renamed from: a */
    @NotNull
    public static final C71749o2 f287594a = new C71749o2();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<String> RESPONSE_NAMES = C41063f.m123530q("analytics", Constants.HOTEL_FILTER_ACCESSIBILITY, "closeAnalytics", "closeClickstreamAnalytics", "impressionClickstreamAnalytics");

    /* renamed from: c */
    public static final int f287596c = 8;

    @Override // ma.InterfaceC46460a
    @NotNull
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public TripsUIDialog fromJson(@NotNull InterfaceC62144f reader, @NotNull C46466c0 customScalarAdapters) {
        Intrinsics.checkNotNullParameter(reader, "reader");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        TripsUIDialog.Analytics analytics = null;
        String strFromJson = null;
        TripsUIDialog.CloseAnalytics closeAnalytics = null;
        TripsUIDialog.CloseClickstreamAnalytics closeClickstreamAnalytics = null;
        TripsUIDialog.ImpressionClickstreamAnalytics impressionClickstreamAnalytics = null;
        while (true) {
            int iSelectName = reader.selectName(RESPONSE_NAMES);
            if (iSelectName == 0) {
                analytics = (TripsUIDialog.Analytics) C46463b.m146339c(C71724k2.f287505a, true).fromJson(reader, customScalarAdapters);
            } else if (iSelectName == 1) {
                strFromJson = C46463b.f186415i.fromJson(reader, customScalarAdapters);
            } else if (iSelectName == 2) {
                closeAnalytics = (TripsUIDialog.CloseAnalytics) C46463b.m146339c(C71731l2.f287525a, true).fromJson(reader, customScalarAdapters);
            } else if (iSelectName == 3) {
                closeClickstreamAnalytics = (TripsUIDialog.CloseClickstreamAnalytics) C46463b.m146339c(C71737m2.f287543a, true).fromJson(reader, customScalarAdapters);
            } else {
                if (iSelectName != 4) {
                    break;
                }
                impressionClickstreamAnalytics = (TripsUIDialog.ImpressionClickstreamAnalytics) C46463b.m146339c(C71743n2.f287570a, true).fromJson(reader, customScalarAdapters);
            }
        }
        if (analytics == null) {
            C46471f.m146418a(reader, "analytics");
            throw new KotlinNothingValueException();
        }
        if (closeAnalytics == null) {
            C46471f.m146418a(reader, "closeAnalytics");
            throw new KotlinNothingValueException();
        }
        if (closeClickstreamAnalytics == null) {
            C46471f.m146418a(reader, "closeClickstreamAnalytics");
            throw new KotlinNothingValueException();
        }
        if (impressionClickstreamAnalytics != null) {
            return new TripsUIDialog(analytics, strFromJson, closeAnalytics, closeClickstreamAnalytics, impressionClickstreamAnalytics);
        }
        C46471f.m146418a(reader, "impressionClickstreamAnalytics");
        throw new KotlinNothingValueException();
    }

    @Override // ma.InterfaceC46460a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public void toJson(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, @NotNull TripsUIDialog value) {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        Intrinsics.checkNotNullParameter(value, "value");
        writer.mo193593r0("analytics");
        C46463b.m146339c(C71724k2.f287505a, true).toJson(writer, customScalarAdapters, value.getAnalytics());
        writer.mo193593r0(Constants.HOTEL_FILTER_ACCESSIBILITY);
        C46463b.f186415i.toJson(writer, customScalarAdapters, value.getAccessibility());
        writer.mo193593r0("closeAnalytics");
        C46463b.m146339c(C71731l2.f287525a, true).toJson(writer, customScalarAdapters, value.getCloseAnalytics());
        writer.mo193593r0("closeClickstreamAnalytics");
        C46463b.m146339c(C71737m2.f287543a, true).toJson(writer, customScalarAdapters, value.getCloseClickstreamAnalytics());
        writer.mo193593r0("impressionClickstreamAnalytics");
        C46463b.m146339c(C71743n2.f287570a, true).toJson(writer, customScalarAdapters, value.getImpressionClickstreamAnalytics());
    }
}
