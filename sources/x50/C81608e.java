package x50;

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
import qa.InterfaceC62144f;
import qa.InterfaceC62145g;
import x50.TripsUIGraphicTrigger;

/* compiled from: TripsUIGraphicTriggerImpl_ResponseAdapter.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, m122960d2 = {"Lx50/e;", "Lma/a;", "Lx50/a;", "<init>", "()V", "Lqa/f;", "reader", "Lma/c0;", "customScalarAdapters", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lqa/f;Lma/c0;)Lx50/a;", "Lqa/g;", "writer", "value", "", "b", "(Lqa/g;Lma/c0;Lx50/a;)V", "", "", "Ljava/util/List;", "getRESPONSE_NAMES", "()Ljava/util/List;", "RESPONSE_NAMES", "trips_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: x50.e */
/* loaded from: classes16.dex */
public final class C81608e implements InterfaceC46460a<TripsUIGraphicTrigger> {

    /* renamed from: a */
    @NotNull
    public static final C81608e f337381a = new C81608e();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<String> RESPONSE_NAMES = C41063f.m123530q("analytics", "graphic", "graphTriggerClickstreamAnalytics");

    /* renamed from: c */
    public static final int f337383c = 8;

    @Override // ma.InterfaceC46460a
    @NotNull
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public TripsUIGraphicTrigger fromJson(@NotNull InterfaceC62144f reader, @NotNull C46466c0 customScalarAdapters) throws IOException {
        Intrinsics.checkNotNullParameter(reader, "reader");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        TripsUIGraphicTrigger.Analytics analytics = null;
        TripsUIGraphicTrigger.Graphic graphic = null;
        TripsUIGraphicTrigger.GraphTriggerClickstreamAnalytics graphTriggerClickstreamAnalytics = null;
        while (true) {
            int iSelectName = reader.selectName(RESPONSE_NAMES);
            if (iSelectName == 0) {
                analytics = (TripsUIGraphicTrigger.Analytics) C46463b.m146339c(C81605b.f337372a, true).fromJson(reader, customScalarAdapters);
            } else if (iSelectName == 1) {
                graphic = (TripsUIGraphicTrigger.Graphic) C46463b.m146339c(C81607d.f337378a, true).fromJson(reader, customScalarAdapters);
            } else {
                if (iSelectName != 2) {
                    break;
                }
                graphTriggerClickstreamAnalytics = (TripsUIGraphicTrigger.GraphTriggerClickstreamAnalytics) C46463b.m146339c(C81606c.f337375a, true).fromJson(reader, customScalarAdapters);
            }
        }
        if (analytics == null) {
            C46471f.m146418a(reader, "analytics");
            throw new KotlinNothingValueException();
        }
        if (graphic == null) {
            C46471f.m146418a(reader, "graphic");
            throw new KotlinNothingValueException();
        }
        if (graphTriggerClickstreamAnalytics != null) {
            return new TripsUIGraphicTrigger(analytics, graphic, graphTriggerClickstreamAnalytics);
        }
        C46471f.m146418a(reader, "graphTriggerClickstreamAnalytics");
        throw new KotlinNothingValueException();
    }

    @Override // ma.InterfaceC46460a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public void toJson(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, @NotNull TripsUIGraphicTrigger value) throws IOException {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        Intrinsics.checkNotNullParameter(value, "value");
        writer.mo193593r0("analytics");
        C46463b.m146339c(C81605b.f337372a, true).toJson(writer, customScalarAdapters, value.getAnalytics());
        writer.mo193593r0("graphic");
        C46463b.m146339c(C81607d.f337378a, true).toJson(writer, customScalarAdapters, value.getGraphic());
        writer.mo193593r0("graphTriggerClickstreamAnalytics");
        C46463b.m146339c(C81606c.f337375a, true).toJson(writer, customScalarAdapters, value.getGraphTriggerClickstreamAnalytics());
    }
}
