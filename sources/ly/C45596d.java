package ly;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.List;
import kotlin.KotlinNothingValueException;
import kotlin.Metadata;
import kotlin.collections.C41063f;
import kotlin.jvm.internal.Intrinsics;
import ly.LodgingPriceInsightTrackingAction;
import ma.C46463b;
import ma.C46466c0;
import ma.C46471f;
import ma.InterfaceC46460a;
import md0.m22;
import nd0.C54773vj;
import org.jetbrains.annotations.NotNull;
import qa.InterfaceC62144f;
import qa.InterfaceC62145g;

/* compiled from: LodgingPriceInsightTrackingActionImpl_ResponseAdapter.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, m122960d2 = {"Lly/d;", "Lma/a;", "Lly/a;", "<init>", "()V", "Lqa/f;", "reader", "Lma/c0;", "customScalarAdapters", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lqa/f;Lma/c0;)Lly/a;", "Lqa/g;", "writer", "value", "", "b", "(Lqa/g;Lma/c0;Lly/a;)V", "", "", "Ljava/util/List;", "getRESPONSE_NAMES", "()Ljava/util/List;", "RESPONSE_NAMES", "lodging_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: ly.d */
/* loaded from: classes15.dex */
public final class C45596d implements InterfaceC46460a<LodgingPriceInsightTrackingAction> {

    /* renamed from: a */
    @NotNull
    public static final C45596d f183122a = new C45596d();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<String> RESPONSE_NAMES = C41063f.m123530q("description", "actionType", "impressionAnalytics", "priceInsightsTrackingToasts", "priceTrackingButton");

    /* renamed from: c */
    public static final int f183124c = 8;

    @Override // ma.InterfaceC46460a
    @NotNull
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public LodgingPriceInsightTrackingAction fromJson(@NotNull InterfaceC62144f reader, @NotNull C46466c0 customScalarAdapters) {
        Intrinsics.checkNotNullParameter(reader, "reader");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        LodgingPriceInsightTrackingAction.Description description = null;
        m22 m22VarFromJson = null;
        LodgingPriceInsightTrackingAction.ImpressionAnalytics impressionAnalytics = null;
        List list = null;
        LodgingPriceInsightTrackingAction.PriceTrackingButton priceTrackingButton = null;
        while (true) {
            int iSelectName = reader.selectName(RESPONSE_NAMES);
            if (iSelectName == 0) {
                description = (LodgingPriceInsightTrackingAction.Description) C46463b.m146338b(C46463b.m146339c(C45594b.f183116a, true)).fromJson(reader, customScalarAdapters);
            } else if (iSelectName == 1) {
                m22VarFromJson = C54773vj.f217173a.fromJson(reader, customScalarAdapters);
            } else if (iSelectName == 2) {
                impressionAnalytics = (LodgingPriceInsightTrackingAction.ImpressionAnalytics) C46463b.m146338b(C46463b.m146339c(C45595c.f183119a, true)).fromJson(reader, customScalarAdapters);
            } else if (iSelectName == 3) {
                list = (List) C46463b.m146338b(C46463b.m146337a(C46463b.m146339c(C45597e.f183125a, true))).fromJson(reader, customScalarAdapters);
            } else {
                if (iSelectName != 4) {
                    break;
                }
                priceTrackingButton = (LodgingPriceInsightTrackingAction.PriceTrackingButton) C46463b.m146339c(C45598f.f183128a, true).fromJson(reader, customScalarAdapters);
            }
        }
        if (m22VarFromJson == null) {
            C46471f.m146418a(reader, "actionType");
            throw new KotlinNothingValueException();
        }
        if (priceTrackingButton != null) {
            return new LodgingPriceInsightTrackingAction(description, m22VarFromJson, impressionAnalytics, list, priceTrackingButton);
        }
        C46471f.m146418a(reader, "priceTrackingButton");
        throw new KotlinNothingValueException();
    }

    @Override // ma.InterfaceC46460a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public void toJson(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, @NotNull LodgingPriceInsightTrackingAction value) {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        Intrinsics.checkNotNullParameter(value, "value");
        writer.mo193593r0("description");
        C46463b.m146338b(C46463b.m146339c(C45594b.f183116a, true)).toJson(writer, customScalarAdapters, value.getDescription());
        writer.mo193593r0("actionType");
        C54773vj.f217173a.toJson(writer, customScalarAdapters, value.getActionType());
        writer.mo193593r0("impressionAnalytics");
        C46463b.m146338b(C46463b.m146339c(C45595c.f183119a, true)).toJson(writer, customScalarAdapters, value.getImpressionAnalytics());
        writer.mo193593r0("priceInsightsTrackingToasts");
        C46463b.m146338b(C46463b.m146337a(C46463b.m146339c(C45597e.f183125a, true))).toJson(writer, customScalarAdapters, value.m143560d());
        writer.mo193593r0("priceTrackingButton");
        C46463b.m146339c(C45598f.f183128a, true).toJson(writer, customScalarAdapters, value.getPriceTrackingButton());
    }
}
