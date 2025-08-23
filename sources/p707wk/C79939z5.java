package p707wk;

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
import p707wk.ActivityOpenXsellOffersModalAction;
import qa.InterfaceC62144f;
import qa.InterfaceC62145g;

/* compiled from: ActivityOpenXsellOffersModalActionImpl_ResponseAdapter.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, m122960d2 = {"Lwk/z5;", "Lma/a;", "Lwk/y5;", "<init>", "()V", "Lqa/f;", "reader", "Lma/c0;", "customScalarAdapters", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lqa/f;Lma/c0;)Lwk/y5;", "Lqa/g;", "writer", "value", "", "b", "(Lqa/g;Lma/c0;Lwk/y5;)V", "", "", "Ljava/util/List;", "getRESPONSE_NAMES", "()Ljava/util/List;", "RESPONSE_NAMES", "activities_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: wk.z5 */
/* loaded from: classes13.dex */
public final class C79939z5 implements InterfaceC46460a<ActivityOpenXsellOffersModalAction> {

    /* renamed from: a */
    @NotNull
    public static final C79939z5 f329930a = new C79939z5();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<String> RESPONSE_NAMES = C41063f.m123530q("activityId", "dateRange", "offerDetailsView", "clientSideAnalytics", "travelers");

    /* renamed from: c */
    public static final int f329932c = 8;

    @Override // ma.InterfaceC46460a
    @NotNull
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public ActivityOpenXsellOffersModalAction fromJson(@NotNull InterfaceC62144f reader, @NotNull C46466c0 customScalarAdapters) throws IOException {
        Intrinsics.checkNotNullParameter(reader, "reader");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        String strFromJson = null;
        ActivityOpenXsellOffersModalAction.DateRange dateRange = null;
        ActivityOpenXsellOffersModalAction.OfferDetailsView offerDetailsView = null;
        ActivityOpenXsellOffersModalAction.ClientSideAnalytics clientSideAnalytics = null;
        List list = null;
        while (true) {
            int iSelectName = reader.selectName(RESPONSE_NAMES);
            if (iSelectName == 0) {
                strFromJson = C46463b.f186407a.fromJson(reader, customScalarAdapters);
            } else if (iSelectName == 1) {
                dateRange = (ActivityOpenXsellOffersModalAction.DateRange) C46463b.m146339c(C79613b6.f328521a, true).fromJson(reader, customScalarAdapters);
            } else if (iSelectName == 2) {
                offerDetailsView = (ActivityOpenXsellOffersModalAction.OfferDetailsView) C46463b.m146338b(C46463b.m146339c(C79627c6.f328573a, true)).fromJson(reader, customScalarAdapters);
            } else if (iSelectName == 3) {
                clientSideAnalytics = (ActivityOpenXsellOffersModalAction.ClientSideAnalytics) C46463b.m146339c(C79599a6.f328458a, true).fromJson(reader, customScalarAdapters);
            } else {
                if (iSelectName != 4) {
                    break;
                }
                list = (List) C46463b.m146338b(C46463b.m146337a(C46463b.m146340d(C79641d6.f328703a, false, 1, null))).fromJson(reader, customScalarAdapters);
            }
        }
        if (strFromJson == null) {
            C46471f.m146418a(reader, "activityId");
            throw new KotlinNothingValueException();
        }
        if (dateRange == null) {
            C46471f.m146418a(reader, "dateRange");
            throw new KotlinNothingValueException();
        }
        if (clientSideAnalytics != null) {
            return new ActivityOpenXsellOffersModalAction(strFromJson, dateRange, offerDetailsView, clientSideAnalytics, list);
        }
        C46471f.m146418a(reader, "clientSideAnalytics");
        throw new KotlinNothingValueException();
    }

    @Override // ma.InterfaceC46460a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public void toJson(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, @NotNull ActivityOpenXsellOffersModalAction value) throws IOException {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        Intrinsics.checkNotNullParameter(value, "value");
        writer.mo193593r0("activityId");
        C46463b.f186407a.toJson(writer, customScalarAdapters, value.getActivityId());
        writer.mo193593r0("dateRange");
        C46463b.m146339c(C79613b6.f328521a, true).toJson(writer, customScalarAdapters, value.getDateRange());
        writer.mo193593r0("offerDetailsView");
        C46463b.m146338b(C46463b.m146339c(C79627c6.f328573a, true)).toJson(writer, customScalarAdapters, value.getOfferDetailsView());
        writer.mo193593r0("clientSideAnalytics");
        C46463b.m146339c(C79599a6.f328458a, true).toJson(writer, customScalarAdapters, value.getClientSideAnalytics());
        writer.mo193593r0("travelers");
        C46463b.m146338b(C46463b.m146337a(C46463b.m146340d(C79641d6.f328703a, false, 1, null))).toJson(writer, customScalarAdapters, value.m252170e());
    }
}
