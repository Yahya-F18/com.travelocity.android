package h70;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import h70.TripsUIInformationSheet;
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

/* compiled from: TripsUIInformationSheetImpl_ResponseAdapter.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, m122960d2 = {"Lh70/m;", "Lma/a;", "Lh70/d;", "<init>", "()V", "Lqa/f;", "reader", "Lma/c0;", "customScalarAdapters", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lqa/f;Lma/c0;)Lh70/d;", "Lqa/g;", "writer", "value", "", "b", "(Lqa/g;Lma/c0;Lh70/d;)V", "", "", "Ljava/util/List;", "getRESPONSE_NAMES", "()Ljava/util/List;", "RESPONSE_NAMES", "trips_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: h70.m */
/* loaded from: classes16.dex */
public final class C31480m implements InterfaceC46460a<TripsUIInformationSheet> {

    /* renamed from: a */
    @NotNull
    public static final C31480m f118044a = new C31480m();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<String> RESPONSE_NAMES = C41063f.m123530q("description", "graphic", "heading", "primaryButton", "secondaryButton", "toolbar", "impressionAnalytics", "clickStreamAnalytics");

    /* renamed from: c */
    public static final int f118046c = 8;

    @Override // ma.InterfaceC46460a
    @NotNull
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public TripsUIInformationSheet fromJson(@NotNull InterfaceC62144f reader, @NotNull C46466c0 customScalarAdapters) {
        Intrinsics.checkNotNullParameter(reader, "reader");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        List list = null;
        TripsUIInformationSheet.Graphic graphic = null;
        TripsUIInformationSheet.Heading heading = null;
        TripsUIInformationSheet.PrimaryButton primaryButton = null;
        TripsUIInformationSheet.SecondaryButton secondaryButton = null;
        TripsUIInformationSheet.Toolbar toolbar = null;
        TripsUIInformationSheet.ImpressionAnalytics impressionAnalytics = null;
        TripsUIInformationSheet.ClickStreamAnalytics clickStreamAnalytics = null;
        while (true) {
            switch (reader.selectName(RESPONSE_NAMES)) {
                case 0:
                    list = (List) C46463b.m146338b(C46463b.m146337a(C46463b.m146339c(C31473f.f118023a, true))).fromJson(reader, customScalarAdapters);
                    break;
                case 1:
                    graphic = (TripsUIInformationSheet.Graphic) C46463b.m146338b(C46463b.m146339c(C31474g.f118026a, true)).fromJson(reader, customScalarAdapters);
                    break;
                case 2:
                    heading = (TripsUIInformationSheet.Heading) C46463b.m146338b(C46463b.m146339c(C31475h.f118029a, true)).fromJson(reader, customScalarAdapters);
                    break;
                case 3:
                    primaryButton = (TripsUIInformationSheet.PrimaryButton) C46463b.m146339c(C31477j.f118035a, true).fromJson(reader, customScalarAdapters);
                    break;
                case 4:
                    secondaryButton = (TripsUIInformationSheet.SecondaryButton) C46463b.m146338b(C46463b.m146339c(C31478k.f118038a, true)).fromJson(reader, customScalarAdapters);
                    break;
                case 5:
                    toolbar = (TripsUIInformationSheet.Toolbar) C46463b.m146339c(C31479l.f118041a, true).fromJson(reader, customScalarAdapters);
                    break;
                case 6:
                    impressionAnalytics = (TripsUIInformationSheet.ImpressionAnalytics) C46463b.m146339c(C31476i.f118032a, true).fromJson(reader, customScalarAdapters);
                    break;
                case 7:
                    clickStreamAnalytics = (TripsUIInformationSheet.ClickStreamAnalytics) C46463b.m146338b(C46463b.m146339c(C31472e.f118020a, true)).fromJson(reader, customScalarAdapters);
                    break;
                default:
                    if (primaryButton == null) {
                        C46471f.m146418a(reader, "primaryButton");
                        throw new KotlinNothingValueException();
                    }
                    if (toolbar == null) {
                        C46471f.m146418a(reader, "toolbar");
                        throw new KotlinNothingValueException();
                    }
                    if (impressionAnalytics != null) {
                        return new TripsUIInformationSheet(list, graphic, heading, primaryButton, secondaryButton, toolbar, impressionAnalytics, clickStreamAnalytics);
                    }
                    C46471f.m146418a(reader, "impressionAnalytics");
                    throw new KotlinNothingValueException();
            }
        }
    }

    @Override // ma.InterfaceC46460a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public void toJson(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, @NotNull TripsUIInformationSheet value) throws IOException {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        Intrinsics.checkNotNullParameter(value, "value");
        writer.mo193593r0("description");
        C46463b.m146338b(C46463b.m146337a(C46463b.m146339c(C31473f.f118023a, true))).toJson(writer, customScalarAdapters, value.m93634b());
        writer.mo193593r0("graphic");
        C46463b.m146338b(C46463b.m146339c(C31474g.f118026a, true)).toJson(writer, customScalarAdapters, value.getGraphic());
        writer.mo193593r0("heading");
        C46463b.m146338b(C46463b.m146339c(C31475h.f118029a, true)).toJson(writer, customScalarAdapters, value.getHeading());
        writer.mo193593r0("primaryButton");
        C46463b.m146339c(C31477j.f118035a, true).toJson(writer, customScalarAdapters, value.getPrimaryButton());
        writer.mo193593r0("secondaryButton");
        C46463b.m146338b(C46463b.m146339c(C31478k.f118038a, true)).toJson(writer, customScalarAdapters, value.getSecondaryButton());
        writer.mo193593r0("toolbar");
        C46463b.m146339c(C31479l.f118041a, true).toJson(writer, customScalarAdapters, value.getToolbar());
        writer.mo193593r0("impressionAnalytics");
        C46463b.m146339c(C31476i.f118032a, true).toJson(writer, customScalarAdapters, value.getImpressionAnalytics());
        writer.mo193593r0("clickStreamAnalytics");
        C46463b.m146338b(C46463b.m146339c(C31472e.f118020a, true)).toJson(writer, customScalarAdapters, value.getClickStreamAnalytics());
    }
}
