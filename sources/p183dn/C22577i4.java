package p183dn;

import com.expedia.bookings.growth.providers.GrowthMobileProviderImpl;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys;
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
import p183dn.DestinationRecommendationMessaging;
import qa.InterfaceC62144f;
import qa.InterfaceC62145g;

/* compiled from: DestinationRecommendationMessagingImpl_ResponseAdapter.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, m122960d2 = {"Ldn/i4;", "Lma/a;", "Ldn/f4;", "<init>", "()V", "Lqa/f;", "reader", "Lma/c0;", "customScalarAdapters", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lqa/f;Lma/c0;)Ldn/f4;", "Lqa/g;", "writer", "value", "", "b", "(Lqa/g;Lma/c0;Ldn/f4;)V", "", "", "Ljava/util/List;", "getRESPONSE_NAMES", "()Ljava/util/List;", "RESPONSE_NAMES", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: dn.i4 */
/* loaded from: classes14.dex */
public final class C22577i4 implements InterfaceC46460a<DestinationRecommendationMessaging> {

    /* renamed from: a */
    @NotNull
    public static final C22577i4 f78056a = new C22577i4();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<String> RESPONSE_NAMES = C41063f.m123530q("graphic", "impressionTracking", OTUXParamsKeys.OT_UX_LINKS, GrowthMobileProviderImpl.MESSAGE, "rightIcon");

    @Override // ma.InterfaceC46460a
    @NotNull
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public DestinationRecommendationMessaging fromJson(@NotNull InterfaceC62144f reader, @NotNull C46466c0 customScalarAdapters) throws IOException {
        Intrinsics.checkNotNullParameter(reader, "reader");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        DestinationRecommendationMessaging.Graphic graphic = null;
        DestinationRecommendationMessaging.ImpressionTracking impressionTracking = null;
        List list = null;
        String strFromJson = null;
        DestinationRecommendationMessaging.RightIcon rightIcon = null;
        while (true) {
            int iSelectName = reader.selectName(RESPONSE_NAMES);
            if (iSelectName == 0) {
                graphic = (DestinationRecommendationMessaging.Graphic) C46463b.m146338b(C46463b.m146339c(C22588j4.f78095a, true)).fromJson(reader, customScalarAdapters);
            } else if (iSelectName == 1) {
                impressionTracking = (DestinationRecommendationMessaging.ImpressionTracking) C46463b.m146338b(C46463b.m146339c(C22599k4.f78124a, true)).fromJson(reader, customScalarAdapters);
            } else if (iSelectName == 2) {
                list = (List) C46463b.m146338b(C46463b.m146337a(C46463b.m146340d(C22610l4.f78165a, false, 1, null))).fromJson(reader, customScalarAdapters);
            } else if (iSelectName == 3) {
                strFromJson = C46463b.f186407a.fromJson(reader, customScalarAdapters);
            } else {
                if (iSelectName != 4) {
                    break;
                }
                rightIcon = (DestinationRecommendationMessaging.RightIcon) C46463b.m146338b(C46463b.m146339c(C22632n4.f78241a, true)).fromJson(reader, customScalarAdapters);
            }
        }
        if (strFromJson != null) {
            return new DestinationRecommendationMessaging(graphic, impressionTracking, list, strFromJson, rightIcon);
        }
        C46471f.m146418a(reader, GrowthMobileProviderImpl.MESSAGE);
        throw new KotlinNothingValueException();
    }

    @Override // ma.InterfaceC46460a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public void toJson(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, @NotNull DestinationRecommendationMessaging value) throws IOException {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        Intrinsics.checkNotNullParameter(value, "value");
        writer.mo193593r0("graphic");
        C46463b.m146338b(C46463b.m146339c(C22588j4.f78095a, true)).toJson(writer, customScalarAdapters, value.getGraphic());
        writer.mo193593r0("impressionTracking");
        C46463b.m146338b(C46463b.m146339c(C22599k4.f78124a, true)).toJson(writer, customScalarAdapters, value.getImpressionTracking());
        writer.mo193593r0(OTUXParamsKeys.OT_UX_LINKS);
        C46463b.m146338b(C46463b.m146337a(C46463b.m146340d(C22610l4.f78165a, false, 1, null))).toJson(writer, customScalarAdapters, value.m65885c());
        writer.mo193593r0(GrowthMobileProviderImpl.MESSAGE);
        C46463b.f186407a.toJson(writer, customScalarAdapters, value.getMessage());
        writer.mo193593r0("rightIcon");
        C46463b.m146338b(C46463b.m146339c(C22632n4.f78241a, true)).toJson(writer, customScalarAdapters, value.getRightIcon());
    }
}
