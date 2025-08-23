package p390ku;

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
import ma.C46496r0;
import ma.InterfaceC46460a;
import org.jetbrains.annotations.NotNull;
import p390ku.InsurtechStandardMessagingCard;
import qa.InterfaceC62144f;
import qa.InterfaceC62145g;

/* compiled from: InsurtechStandardMessagingCardImpl_ResponseAdapter.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, m122960d2 = {"Lku/v9;", "Lma/a;", "Lku/r9;", "<init>", "()V", "Lqa/f;", "reader", "Lma/c0;", "customScalarAdapters", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lqa/f;Lma/c0;)Lku/r9;", "Lqa/g;", "writer", "value", "", "b", "(Lqa/g;Lma/c0;Lku/r9;)V", "", "", "Ljava/util/List;", "getRESPONSE_NAMES", "()Ljava/util/List;", "RESPONSE_NAMES", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: ku.v9 */
/* loaded from: classes15.dex */
public final class C42119v9 implements InterfaceC46460a<InsurtechStandardMessagingCard> {

    /* renamed from: a */
    @NotNull
    public static final C42119v9 f167135a = new C42119v9();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<String> RESPONSE_NAMES = C41063f.m123530q(GrowthMobileProviderImpl.MESSAGE, "heading", "graphic", OTUXParamsKeys.OT_UX_LINKS, "background", "impressionTracking");

    @Override // ma.InterfaceC46460a
    @NotNull
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public InsurtechStandardMessagingCard fromJson(@NotNull InterfaceC62144f reader, @NotNull C46466c0 customScalarAdapters) throws IOException {
        Intrinsics.checkNotNullParameter(reader, "reader");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        String strFromJson = null;
        String strFromJson2 = null;
        InsurtechStandardMessagingCard.Graphic graphic = null;
        List list = null;
        String strFromJson3 = null;
        InsurtechStandardMessagingCard.ImpressionTracking impressionTracking = null;
        while (true) {
            int iSelectName = reader.selectName(RESPONSE_NAMES);
            if (iSelectName == 0) {
                strFromJson = C46463b.f186407a.fromJson(reader, customScalarAdapters);
            } else if (iSelectName == 1) {
                strFromJson2 = C46463b.f186415i.fromJson(reader, customScalarAdapters);
            } else if (iSelectName == 2) {
                graphic = (InsurtechStandardMessagingCard.Graphic) C46463b.m146338b(C46463b.m146339c(C42093t9.f167066a, true)).fromJson(reader, customScalarAdapters);
            } else if (iSelectName == 3) {
                list = (List) C46463b.m146338b(C46463b.m146337a(C46463b.m146340d(C42132w9.f167170a, false, 1, null))).fromJson(reader, customScalarAdapters);
            } else if (iSelectName == 4) {
                strFromJson3 = C46463b.f186415i.fromJson(reader, customScalarAdapters);
            } else {
                if (iSelectName != 5) {
                    break;
                }
                impressionTracking = (InsurtechStandardMessagingCard.ImpressionTracking) C46463b.m146338b(C46463b.m146339c(C42106u9.f167106a, true)).fromJson(reader, customScalarAdapters);
            }
        }
        if (strFromJson != null) {
            return new InsurtechStandardMessagingCard(strFromJson, strFromJson2, graphic, list, strFromJson3, impressionTracking);
        }
        C46471f.m146418a(reader, GrowthMobileProviderImpl.MESSAGE);
        throw new KotlinNothingValueException();
    }

    @Override // ma.InterfaceC46460a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public void toJson(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, @NotNull InsurtechStandardMessagingCard value) throws IOException {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        Intrinsics.checkNotNullParameter(value, "value");
        writer.mo193593r0(GrowthMobileProviderImpl.MESSAGE);
        C46463b.f186407a.toJson(writer, customScalarAdapters, value.getMessage());
        writer.mo193593r0("heading");
        C46496r0<String> c46496r0 = C46463b.f186415i;
        c46496r0.toJson(writer, customScalarAdapters, value.getHeading());
        writer.mo193593r0("graphic");
        C46463b.m146338b(C46463b.m146339c(C42093t9.f167066a, true)).toJson(writer, customScalarAdapters, value.getGraphic());
        writer.mo193593r0(OTUXParamsKeys.OT_UX_LINKS);
        C46463b.m146338b(C46463b.m146337a(C46463b.m146340d(C42132w9.f167170a, false, 1, null))).toJson(writer, customScalarAdapters, value.m132562e());
        writer.mo193593r0("background");
        c46496r0.toJson(writer, customScalarAdapters, value.getBackground());
        writer.mo193593r0("impressionTracking");
        C46463b.m146338b(C46463b.m146339c(C42106u9.f167106a, true)).toJson(writer, customScalarAdapters, value.getImpressionTracking());
    }
}
