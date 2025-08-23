package t50;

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
import t50.TripsUIItemsEmptyState;

/* compiled from: TripsUIItemsEmptyStateImpl_ResponseAdapter.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, m122960d2 = {"Lt50/e3;", "Lma/a;", "Lt50/z2;", "<init>", "()V", "Lqa/f;", "reader", "Lma/c0;", "customScalarAdapters", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lqa/f;Lma/c0;)Lt50/z2;", "Lqa/g;", "writer", "value", "", "b", "(Lqa/g;Lma/c0;Lt50/z2;)V", "", "", "Ljava/util/List;", "getRESPONSE_NAMES", "()Ljava/util/List;", "RESPONSE_NAMES", "trips_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: t50.e3 */
/* loaded from: classes16.dex */
public final class C71683e3 implements InterfaceC46460a<TripsUIItemsEmptyState> {

    /* renamed from: a */
    @NotNull
    public static final C71683e3 f287334a = new C71683e3();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<String> RESPONSE_NAMES = C41063f.m123530q("impressionAnalytics", "button", "buttonAction", "graphic", "primary", "secondaries");

    /* renamed from: c */
    public static final int f287336c = 8;

    @Override // ma.InterfaceC46460a
    @NotNull
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public TripsUIItemsEmptyState fromJson(@NotNull InterfaceC62144f reader, @NotNull C46466c0 customScalarAdapters) {
        Intrinsics.checkNotNullParameter(reader, "reader");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        TripsUIItemsEmptyState.ImpressionAnalytics impressionAnalytics = null;
        TripsUIItemsEmptyState.Button button = null;
        TripsUIItemsEmptyState.ButtonAction buttonAction = null;
        TripsUIItemsEmptyState.Graphic graphic = null;
        String strFromJson = null;
        List list = null;
        while (true) {
            int iSelectName = reader.selectName(RESPONSE_NAMES);
            if (iSelectName == 0) {
                impressionAnalytics = (TripsUIItemsEmptyState.ImpressionAnalytics) C46463b.m146339c(C71676d3.f287313a, true).fromJson(reader, customScalarAdapters);
            } else if (iSelectName == 1) {
                button = (TripsUIItemsEmptyState.Button) C46463b.m146338b(C46463b.m146339c(C71655a3.f287222a, true)).fromJson(reader, customScalarAdapters);
            } else if (iSelectName == 2) {
                buttonAction = (TripsUIItemsEmptyState.ButtonAction) C46463b.m146338b(C46463b.m146339c(C71662b3.f287263a, true)).fromJson(reader, customScalarAdapters);
            } else if (iSelectName == 3) {
                graphic = (TripsUIItemsEmptyState.Graphic) C46463b.m146338b(C46463b.m146339c(C71669c3.f287293a, true)).fromJson(reader, customScalarAdapters);
            } else if (iSelectName == 4) {
                strFromJson = C46463b.f186415i.fromJson(reader, customScalarAdapters);
            } else {
                if (iSelectName != 5) {
                    break;
                }
                list = (List) C46463b.m146338b(C46463b.m146337a(C46463b.f186407a)).fromJson(reader, customScalarAdapters);
            }
        }
        if (impressionAnalytics != null) {
            return new TripsUIItemsEmptyState(impressionAnalytics, button, buttonAction, graphic, strFromJson, list);
        }
        C46471f.m146418a(reader, "impressionAnalytics");
        throw new KotlinNothingValueException();
    }

    @Override // ma.InterfaceC46460a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public void toJson(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, @NotNull TripsUIItemsEmptyState value) {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        Intrinsics.checkNotNullParameter(value, "value");
        writer.mo193593r0("impressionAnalytics");
        C46463b.m146339c(C71676d3.f287313a, true).toJson(writer, customScalarAdapters, value.getImpressionAnalytics());
        writer.mo193593r0("button");
        C46463b.m146338b(C46463b.m146339c(C71655a3.f287222a, true)).toJson(writer, customScalarAdapters, value.getButton());
        writer.mo193593r0("buttonAction");
        C46463b.m146338b(C46463b.m146339c(C71662b3.f287263a, true)).toJson(writer, customScalarAdapters, value.getButtonAction());
        writer.mo193593r0("graphic");
        C46463b.m146338b(C46463b.m146339c(C71669c3.f287293a, true)).toJson(writer, customScalarAdapters, value.getGraphic());
        writer.mo193593r0("primary");
        C46463b.f186415i.toJson(writer, customScalarAdapters, value.getPrimary());
        writer.mo193593r0("secondaries");
        C46463b.m146338b(C46463b.m146337a(C46463b.f186407a)).toJson(writer, customScalarAdapters, value.m224161f());
    }
}
