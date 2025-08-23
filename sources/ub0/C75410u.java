package ub0;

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
import ub0.TripsUIBulkFlexibleChangeDatesButton;

/* compiled from: TripsUIBulkFlexibleChangeDatesButtonImpl_ResponseAdapter.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, m122960d2 = {"Lub0/u;", "Lma/a;", "Lub0/p;", "<init>", "()V", "Lqa/f;", "reader", "Lma/c0;", "customScalarAdapters", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lqa/f;Lma/c0;)Lub0/p;", "Lqa/g;", "writer", "value", "", "b", "(Lqa/g;Lma/c0;Lub0/p;)V", "", "", "Ljava/util/List;", "getRESPONSE_NAMES", "()Ljava/util/List;", "RESPONSE_NAMES", "trips_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: ub0.u */
/* loaded from: classes16.dex */
public final class C75410u implements InterfaceC46460a<TripsUIBulkFlexibleChangeDatesButton> {

    /* renamed from: a */
    @NotNull
    public static final C75410u f305348a = new C75410u();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<String> RESPONSE_NAMES = C41063f.m123530q("impressionAnalytics", "impressionClickstreamAnalytics", "button", "dateSelector");

    /* renamed from: c */
    public static final int f305350c = 8;

    @Override // ma.InterfaceC46460a
    @NotNull
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public TripsUIBulkFlexibleChangeDatesButton fromJson(@NotNull InterfaceC62144f reader, @NotNull C46466c0 customScalarAdapters) {
        Intrinsics.checkNotNullParameter(reader, "reader");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        TripsUIBulkFlexibleChangeDatesButton.ImpressionAnalytics impressionAnalytics = null;
        TripsUIBulkFlexibleChangeDatesButton.ImpressionClickstreamAnalytics impressionClickstreamAnalytics = null;
        TripsUIBulkFlexibleChangeDatesButton.Button button = null;
        TripsUIBulkFlexibleChangeDatesButton.DateSelector dateSelector = null;
        while (true) {
            int iSelectName = reader.selectName(RESPONSE_NAMES);
            if (iSelectName == 0) {
                impressionAnalytics = (TripsUIBulkFlexibleChangeDatesButton.ImpressionAnalytics) C46463b.m146339c(C75408s.f305342a, true).fromJson(reader, customScalarAdapters);
            } else if (iSelectName == 1) {
                impressionClickstreamAnalytics = (TripsUIBulkFlexibleChangeDatesButton.ImpressionClickstreamAnalytics) C46463b.m146339c(C75409t.f305345a, true).fromJson(reader, customScalarAdapters);
            } else if (iSelectName == 2) {
                button = (TripsUIBulkFlexibleChangeDatesButton.Button) C46463b.m146339c(C75406q.f305336a, true).fromJson(reader, customScalarAdapters);
            } else {
                if (iSelectName != 3) {
                    break;
                }
                dateSelector = (TripsUIBulkFlexibleChangeDatesButton.DateSelector) C46463b.m146339c(C75407r.f305339a, true).fromJson(reader, customScalarAdapters);
            }
        }
        if (impressionAnalytics == null) {
            C46471f.m146418a(reader, "impressionAnalytics");
            throw new KotlinNothingValueException();
        }
        if (impressionClickstreamAnalytics == null) {
            C46471f.m146418a(reader, "impressionClickstreamAnalytics");
            throw new KotlinNothingValueException();
        }
        if (button == null) {
            C46471f.m146418a(reader, "button");
            throw new KotlinNothingValueException();
        }
        if (dateSelector != null) {
            return new TripsUIBulkFlexibleChangeDatesButton(impressionAnalytics, impressionClickstreamAnalytics, button, dateSelector);
        }
        C46471f.m146418a(reader, "dateSelector");
        throw new KotlinNothingValueException();
    }

    @Override // ma.InterfaceC46460a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public void toJson(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, @NotNull TripsUIBulkFlexibleChangeDatesButton value) {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        Intrinsics.checkNotNullParameter(value, "value");
        writer.mo193593r0("impressionAnalytics");
        C46463b.m146339c(C75408s.f305342a, true).toJson(writer, customScalarAdapters, value.getImpressionAnalytics());
        writer.mo193593r0("impressionClickstreamAnalytics");
        C46463b.m146339c(C75409t.f305345a, true).toJson(writer, customScalarAdapters, value.getImpressionClickstreamAnalytics());
        writer.mo193593r0("button");
        C46463b.m146339c(C75406q.f305336a, true).toJson(writer, customScalarAdapters, value.getButton());
        writer.mo193593r0("dateSelector");
        C46463b.m146339c(C75407r.f305339a, true).toJson(writer, customScalarAdapters, value.getDateSelector());
    }
}
