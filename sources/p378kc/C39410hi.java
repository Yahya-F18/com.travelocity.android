package p378kc;

import com.expedia.hotels.constants.HotelBatchingConstantsKt;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.DialogElement;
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
import p378kc.AffiliatesLodgingStatsSuccessResponse;
import qa.InterfaceC62144f;
import qa.InterfaceC62145g;

/* compiled from: AffiliatesLodgingStatsSuccessResponseImpl_ResponseAdapter.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, m122960d2 = {"Lkc/hi;", "Lma/a;", "Lkc/gi;", "<init>", "()V", "Lqa/f;", "reader", "Lma/c0;", "customScalarAdapters", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lqa/f;Lma/c0;)Lkc/gi;", "Lqa/g;", "writer", "value", "", "b", "(Lqa/g;Lma/c0;Lkc/gi;)V", "", "", "Ljava/util/List;", "getRESPONSE_NAMES", "()Ljava/util/List;", "RESPONSE_NAMES", "affiliate_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: kc.hi */
/* loaded from: classes12.dex */
public final class C39410hi implements InterfaceC46460a<AffiliatesLodgingStatsSuccessResponse> {

    /* renamed from: a */
    @NotNull
    public static final C39410hi f152899a = new C39410hi();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<String> RESPONSE_NAMES = C41063f.m123530q("__typename", "analyticsInfo", DialogElement.JSON_PROPERTY_CLOSE_ACTION, "commissionInfo", "getLink", "impressionAnalytics", HotelBatchingConstantsKt.LODGING_INFO);

    /* renamed from: c */
    public static final int f152901c = 8;

    @Override // ma.InterfaceC46460a
    @NotNull
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public AffiliatesLodgingStatsSuccessResponse fromJson(@NotNull InterfaceC62144f reader, @NotNull C46466c0 customScalarAdapters) throws IOException {
        Intrinsics.checkNotNullParameter(reader, "reader");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        String strFromJson = null;
        AffiliatesLodgingStatsSuccessResponse.AnalyticsInfo analyticsInfo = null;
        AffiliatesLodgingStatsSuccessResponse.CloseAction closeAction = null;
        AffiliatesLodgingStatsSuccessResponse.CommissionInfo commissionInfo = null;
        AffiliatesLodgingStatsSuccessResponse.GetLink getLink = null;
        List listFromJson = null;
        AffiliatesLodgingStatsSuccessResponse.LodgingInfo lodgingInfo = null;
        while (true) {
            switch (reader.selectName(RESPONSE_NAMES)) {
                case 0:
                    strFromJson = C46463b.f186407a.fromJson(reader, customScalarAdapters);
                    break;
                case 1:
                    analyticsInfo = (AffiliatesLodgingStatsSuccessResponse.AnalyticsInfo) C46463b.m146338b(C46463b.m146339c(C39446ii.f153047a, true)).fromJson(reader, customScalarAdapters);
                    break;
                case 2:
                    closeAction = (AffiliatesLodgingStatsSuccessResponse.CloseAction) C46463b.m146339c(C39482ji.f153267a, true).fromJson(reader, customScalarAdapters);
                    break;
                case 3:
                    commissionInfo = (AffiliatesLodgingStatsSuccessResponse.CommissionInfo) C46463b.m146338b(C46463b.m146339c(C39519ki.f153390a, true)).fromJson(reader, customScalarAdapters);
                    break;
                case 4:
                    getLink = (AffiliatesLodgingStatsSuccessResponse.GetLink) C46463b.m146339c(C39556li.f153531a, true).fromJson(reader, customScalarAdapters);
                    break;
                case 5:
                    listFromJson = C46463b.m146337a(C46463b.m146339c(C39593mi.f153693a, true)).fromJson(reader, customScalarAdapters);
                    break;
                case 6:
                    lodgingInfo = (AffiliatesLodgingStatsSuccessResponse.LodgingInfo) C46463b.m146339c(C39630ni.f153876a, true).fromJson(reader, customScalarAdapters);
                    break;
                default:
                    if (strFromJson == null) {
                        C46471f.m146418a(reader, "__typename");
                        throw new KotlinNothingValueException();
                    }
                    if (closeAction == null) {
                        C46471f.m146418a(reader, DialogElement.JSON_PROPERTY_CLOSE_ACTION);
                        throw new KotlinNothingValueException();
                    }
                    if (getLink == null) {
                        C46471f.m146418a(reader, "getLink");
                        throw new KotlinNothingValueException();
                    }
                    if (listFromJson == null) {
                        C46471f.m146418a(reader, "impressionAnalytics");
                        throw new KotlinNothingValueException();
                    }
                    if (lodgingInfo != null) {
                        return new AffiliatesLodgingStatsSuccessResponse(strFromJson, analyticsInfo, closeAction, commissionInfo, getLink, listFromJson, lodgingInfo);
                    }
                    C46471f.m146418a(reader, HotelBatchingConstantsKt.LODGING_INFO);
                    throw new KotlinNothingValueException();
            }
        }
    }

    @Override // ma.InterfaceC46460a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public void toJson(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, @NotNull AffiliatesLodgingStatsSuccessResponse value) throws IOException {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        Intrinsics.checkNotNullParameter(value, "value");
        writer.mo193593r0("__typename");
        C46463b.f186407a.toJson(writer, customScalarAdapters, value.get__typename());
        writer.mo193593r0("analyticsInfo");
        C46463b.m146338b(C46463b.m146339c(C39446ii.f153047a, true)).toJson(writer, customScalarAdapters, value.getAnalyticsInfo());
        writer.mo193593r0(DialogElement.JSON_PROPERTY_CLOSE_ACTION);
        C46463b.m146339c(C39482ji.f153267a, true).toJson(writer, customScalarAdapters, value.getCloseAction());
        writer.mo193593r0("commissionInfo");
        C46463b.m146338b(C46463b.m146339c(C39519ki.f153390a, true)).toJson(writer, customScalarAdapters, value.getCommissionInfo());
        writer.mo193593r0("getLink");
        C46463b.m146339c(C39556li.f153531a, true).toJson(writer, customScalarAdapters, value.getGetLink());
        writer.mo193593r0("impressionAnalytics");
        C46463b.m146337a(C46463b.m146339c(C39593mi.f153693a, true)).toJson(writer, customScalarAdapters, value.m117716e());
        writer.mo193593r0(HotelBatchingConstantsKt.LODGING_INFO);
        C46463b.m146339c(C39630ni.f153876a, true).toJson(writer, customScalarAdapters, value.getLodgingInfo());
    }
}
