package p378kc;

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
import p378kc.AffiliatesStripeSuccessResponse;
import qa.InterfaceC62144f;
import qa.InterfaceC62145g;

/* compiled from: AffiliatesStripeSuccessResponseImpl_ResponseAdapter.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, m122960d2 = {"Lkc/oq;", "Lma/a;", "Lkc/iq;", "<init>", "()V", "Lqa/f;", "reader", "Lma/c0;", "customScalarAdapters", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lqa/f;Lma/c0;)Lkc/iq;", "Lqa/g;", "writer", "value", "", "b", "(Lqa/g;Lma/c0;Lkc/iq;)V", "", "", "Ljava/util/List;", "getRESPONSE_NAMES", "()Ljava/util/List;", "RESPONSE_NAMES", "affiliate_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: kc.oq */
/* loaded from: classes12.dex */
public final class C39675oq implements InterfaceC46460a<AffiliatesStripeSuccessResponse> {

    /* renamed from: a */
    @NotNull
    public static final C39675oq f154078a = new C39675oq();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<String> RESPONSE_NAMES = C41063f.m123530q("getLinkButton", "getLinkCoachMark", "impressionAnalytics", "toolboxButton", "toolboxCoachMark", "statsButton", "statsCoachMark", "addToCollectionButton", "addToCollectionCoachMark", "addTravelVideoButton", "addTravelVideoCoachMark");

    /* renamed from: c */
    public static final int f154080c = 8;

    @Override // ma.InterfaceC46460a
    @NotNull
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public AffiliatesStripeSuccessResponse fromJson(@NotNull InterfaceC62144f reader, @NotNull C46466c0 customScalarAdapters) {
        Intrinsics.checkNotNullParameter(reader, "reader");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        AffiliatesStripeSuccessResponse.GetLinkButton getLinkButton = null;
        AffiliatesStripeSuccessResponse.GetLinkCoachMark getLinkCoachMark = null;
        List listFromJson = null;
        AffiliatesStripeSuccessResponse.ToolboxButton toolboxButton = null;
        AffiliatesStripeSuccessResponse.ToolboxCoachMark toolboxCoachMark = null;
        AffiliatesStripeSuccessResponse.StatsButton statsButton = null;
        AffiliatesStripeSuccessResponse.StatsCoachMark statsCoachMark = null;
        AffiliatesStripeSuccessResponse.AddToCollectionButton addToCollectionButton = null;
        AffiliatesStripeSuccessResponse.AddToCollectionCoachMark addToCollectionCoachMark = null;
        AffiliatesStripeSuccessResponse.AddTravelVideoButton addTravelVideoButton = null;
        AffiliatesStripeSuccessResponse.AddTravelVideoCoachMark addTravelVideoCoachMark = null;
        while (true) {
            switch (reader.selectName(RESPONSE_NAMES)) {
                case 0:
                    getLinkButton = (AffiliatesStripeSuccessResponse.GetLinkButton) C46463b.m146339c(C39749qq.f154386a, true).fromJson(reader, customScalarAdapters);
                    break;
                case 1:
                    getLinkCoachMark = (AffiliatesStripeSuccessResponse.GetLinkCoachMark) C46463b.m146339c(C39786rq.f154549a, true).fromJson(reader, customScalarAdapters);
                    break;
                case 2:
                    listFromJson = C46463b.m146337a(C46463b.m146339c(C39823sq.f154710a, true)).fromJson(reader, customScalarAdapters);
                    break;
                case 3:
                    toolboxButton = (AffiliatesStripeSuccessResponse.ToolboxButton) C46463b.m146339c(C39934vq.f155172a, true).fromJson(reader, customScalarAdapters);
                    break;
                case 4:
                    toolboxCoachMark = (AffiliatesStripeSuccessResponse.ToolboxCoachMark) C46463b.m146339c(C39971wq.f155365a, true).fromJson(reader, customScalarAdapters);
                    break;
                case 5:
                    statsButton = (AffiliatesStripeSuccessResponse.StatsButton) C46463b.m146339c(C39860tq.f154857a, true).fromJson(reader, customScalarAdapters);
                    break;
                case 6:
                    statsCoachMark = (AffiliatesStripeSuccessResponse.StatsCoachMark) C46463b.m146339c(C39897uq.f154995a, true).fromJson(reader, customScalarAdapters);
                    break;
                case 7:
                    addToCollectionButton = (AffiliatesStripeSuccessResponse.AddToCollectionButton) C46463b.m146338b(C46463b.m146339c(C39527kq.f153419a, true)).fromJson(reader, customScalarAdapters);
                    break;
                case 8:
                    addToCollectionCoachMark = (AffiliatesStripeSuccessResponse.AddToCollectionCoachMark) C46463b.m146338b(C46463b.m146339c(C39564lq.f153567a, true)).fromJson(reader, customScalarAdapters);
                    break;
                case 9:
                    addTravelVideoButton = (AffiliatesStripeSuccessResponse.AddTravelVideoButton) C46463b.m146338b(C46463b.m146340d(C39601mq.f153723a, false, 1, null)).fromJson(reader, customScalarAdapters);
                    break;
                case 10:
                    addTravelVideoCoachMark = (AffiliatesStripeSuccessResponse.AddTravelVideoCoachMark) C46463b.m146338b(C46463b.m146339c(C39638nq.f153910a, true)).fromJson(reader, customScalarAdapters);
                    break;
                default:
                    if (getLinkButton == null) {
                        C46471f.m146418a(reader, "getLinkButton");
                        throw new KotlinNothingValueException();
                    }
                    if (getLinkCoachMark == null) {
                        C46471f.m146418a(reader, "getLinkCoachMark");
                        throw new KotlinNothingValueException();
                    }
                    if (listFromJson == null) {
                        C46471f.m146418a(reader, "impressionAnalytics");
                        throw new KotlinNothingValueException();
                    }
                    if (toolboxButton == null) {
                        C46471f.m146418a(reader, "toolboxButton");
                        throw new KotlinNothingValueException();
                    }
                    if (toolboxCoachMark == null) {
                        C46471f.m146418a(reader, "toolboxCoachMark");
                        throw new KotlinNothingValueException();
                    }
                    if (statsButton == null) {
                        C46471f.m146418a(reader, "statsButton");
                        throw new KotlinNothingValueException();
                    }
                    if (statsCoachMark != null) {
                        return new AffiliatesStripeSuccessResponse(getLinkButton, getLinkCoachMark, listFromJson, toolboxButton, toolboxCoachMark, statsButton, statsCoachMark, addToCollectionButton, addToCollectionCoachMark, addTravelVideoButton, addTravelVideoCoachMark);
                    }
                    C46471f.m146418a(reader, "statsCoachMark");
                    throw new KotlinNothingValueException();
            }
        }
    }

    @Override // ma.InterfaceC46460a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public void toJson(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, @NotNull AffiliatesStripeSuccessResponse value) throws IOException {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        Intrinsics.checkNotNullParameter(value, "value");
        writer.mo193593r0("getLinkButton");
        C46463b.m146339c(C39749qq.f154386a, true).toJson(writer, customScalarAdapters, value.getGetLinkButton());
        writer.mo193593r0("getLinkCoachMark");
        C46463b.m146339c(C39786rq.f154549a, true).toJson(writer, customScalarAdapters, value.getGetLinkCoachMark());
        writer.mo193593r0("impressionAnalytics");
        C46463b.m146337a(C46463b.m146339c(C39823sq.f154710a, true)).toJson(writer, customScalarAdapters, value.m117992g());
        writer.mo193593r0("toolboxButton");
        C46463b.m146339c(C39934vq.f155172a, true).toJson(writer, customScalarAdapters, value.getToolboxButton());
        writer.mo193593r0("toolboxCoachMark");
        C46463b.m146339c(C39971wq.f155365a, true).toJson(writer, customScalarAdapters, value.getToolboxCoachMark());
        writer.mo193593r0("statsButton");
        C46463b.m146339c(C39860tq.f154857a, true).toJson(writer, customScalarAdapters, value.getStatsButton());
        writer.mo193593r0("statsCoachMark");
        C46463b.m146339c(C39897uq.f154995a, true).toJson(writer, customScalarAdapters, value.getStatsCoachMark());
        writer.mo193593r0("addToCollectionButton");
        C46463b.m146338b(C46463b.m146339c(C39527kq.f153419a, true)).toJson(writer, customScalarAdapters, value.getAddToCollectionButton());
        writer.mo193593r0("addToCollectionCoachMark");
        C46463b.m146338b(C46463b.m146339c(C39564lq.f153567a, true)).toJson(writer, customScalarAdapters, value.getAddToCollectionCoachMark());
        writer.mo193593r0("addTravelVideoButton");
        C46463b.m146338b(C46463b.m146340d(C39601mq.f153723a, false, 1, null)).toJson(writer, customScalarAdapters, value.getAddTravelVideoButton());
        writer.mo193593r0("addTravelVideoCoachMark");
        C46463b.m146338b(C46463b.m146339c(C39638nq.f153910a, true)).toJson(writer, customScalarAdapters, value.getAddTravelVideoCoachMark());
    }
}
