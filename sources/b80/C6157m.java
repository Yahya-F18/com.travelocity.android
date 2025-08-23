package b80;

import b80.TripsPricingAndRewardsSuccessResponse;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.TabsElement;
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

/* compiled from: TripsPricingAndRewardsSuccessResponseImpl_ResponseAdapter.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, m122960d2 = {"Lb80/m;", "Lma/a;", "Lb80/e;", "<init>", "()V", "Lqa/f;", "reader", "Lma/c0;", "customScalarAdapters", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lqa/f;Lma/c0;)Lb80/e;", "Lqa/g;", "writer", "value", "", "b", "(Lqa/g;Lma/c0;Lb80/e;)V", "", "", "Ljava/util/List;", "getRESPONSE_NAMES", "()Ljava/util/List;", "RESPONSE_NAMES", "trips_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: b80.m */
/* loaded from: classes16.dex */
public final class C6157m implements InterfaceC46460a<TripsPricingAndRewardsSuccessResponse> {

    /* renamed from: a */
    @NotNull
    public static final C6157m f32240a = new C6157m();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<String> RESPONSE_NAMES = C41063f.m123530q(TabsElement.JSON_PROPERTY_DIVIDER, "heading", "oneKeyMessageContent", "paymentDetailMessages", "pricingSummaries", "pricingSummaryButtons", "impressionAnalytics");

    /* renamed from: c */
    public static final int f32242c = 8;

    @Override // ma.InterfaceC46460a
    @NotNull
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public TripsPricingAndRewardsSuccessResponse fromJson(@NotNull InterfaceC62144f reader, @NotNull C46466c0 customScalarAdapters) {
        Intrinsics.checkNotNullParameter(reader, "reader");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        TripsPricingAndRewardsSuccessResponse.Divider divider = null;
        TripsPricingAndRewardsSuccessResponse.Heading heading = null;
        TripsPricingAndRewardsSuccessResponse.OneKeyMessageContent oneKeyMessageContent = null;
        List list = null;
        List listFromJson = null;
        List listFromJson2 = null;
        TripsPricingAndRewardsSuccessResponse.ImpressionAnalytics impressionAnalytics = null;
        while (true) {
            switch (reader.selectName(RESPONSE_NAMES)) {
                case 0:
                    divider = (TripsPricingAndRewardsSuccessResponse.Divider) C46463b.m146338b(C46463b.m146339c(C6150f.f32219a, true)).fromJson(reader, customScalarAdapters);
                    break;
                case 1:
                    heading = (TripsPricingAndRewardsSuccessResponse.Heading) C46463b.m146339c(C6151g.f32222a, true).fromJson(reader, customScalarAdapters);
                    break;
                case 2:
                    oneKeyMessageContent = (TripsPricingAndRewardsSuccessResponse.OneKeyMessageContent) C46463b.m146338b(C46463b.m146339c(C6153i.f32228a, true)).fromJson(reader, customScalarAdapters);
                    break;
                case 3:
                    list = (List) C46463b.m146338b(C46463b.m146337a(C46463b.m146339c(C6154j.f32231a, true))).fromJson(reader, customScalarAdapters);
                    break;
                case 4:
                    listFromJson = C46463b.m146337a(C46463b.m146339c(C6155k.f32234a, true)).fromJson(reader, customScalarAdapters);
                    break;
                case 5:
                    listFromJson2 = C46463b.m146337a(C46463b.m146339c(C6156l.f32237a, true)).fromJson(reader, customScalarAdapters);
                    break;
                case 6:
                    impressionAnalytics = (TripsPricingAndRewardsSuccessResponse.ImpressionAnalytics) C46463b.m146338b(C46463b.m146339c(C6152h.f32225a, true)).fromJson(reader, customScalarAdapters);
                    break;
                default:
                    if (heading == null) {
                        C46471f.m146418a(reader, "heading");
                        throw new KotlinNothingValueException();
                    }
                    if (listFromJson == null) {
                        C46471f.m146418a(reader, "pricingSummaries");
                        throw new KotlinNothingValueException();
                    }
                    if (listFromJson2 != null) {
                        return new TripsPricingAndRewardsSuccessResponse(divider, heading, oneKeyMessageContent, list, listFromJson, listFromJson2, impressionAnalytics);
                    }
                    C46471f.m146418a(reader, "pricingSummaryButtons");
                    throw new KotlinNothingValueException();
            }
        }
    }

    @Override // ma.InterfaceC46460a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public void toJson(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, @NotNull TripsPricingAndRewardsSuccessResponse value) throws IOException {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        Intrinsics.checkNotNullParameter(value, "value");
        writer.mo193593r0(TabsElement.JSON_PROPERTY_DIVIDER);
        C46463b.m146338b(C46463b.m146339c(C6150f.f32219a, true)).toJson(writer, customScalarAdapters, value.getDivider());
        writer.mo193593r0("heading");
        C46463b.m146339c(C6151g.f32222a, true).toJson(writer, customScalarAdapters, value.getHeading());
        writer.mo193593r0("oneKeyMessageContent");
        C46463b.m146338b(C46463b.m146339c(C6153i.f32228a, true)).toJson(writer, customScalarAdapters, value.getOneKeyMessageContent());
        writer.mo193593r0("paymentDetailMessages");
        C46463b.m146338b(C46463b.m146337a(C46463b.m146339c(C6154j.f32231a, true))).toJson(writer, customScalarAdapters, value.m27255e());
        writer.mo193593r0("pricingSummaries");
        C46463b.m146337a(C46463b.m146339c(C6155k.f32234a, true)).toJson(writer, customScalarAdapters, value.m27256f());
        writer.mo193593r0("pricingSummaryButtons");
        C46463b.m146337a(C46463b.m146339c(C6156l.f32237a, true)).toJson(writer, customScalarAdapters, value.m27257g());
        writer.mo193593r0("impressionAnalytics");
        C46463b.m146338b(C46463b.m146339c(C6152h.f32225a, true)).toJson(writer, customScalarAdapters, value.getImpressionAnalytics());
    }
}
