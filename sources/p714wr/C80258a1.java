package p714wr;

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
import p714wr.EGDSStandardMessagingCardFragment;
import qa.InterfaceC62144f;
import qa.InterfaceC62145g;

/* compiled from: EGDSStandardMessagingCardFragmentImpl_ResponseAdapter.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, m122960d2 = {"Lwr/a1;", "Lma/a;", "Lwr/x0;", "<init>", "()V", "Lqa/f;", "reader", "Lma/c0;", "customScalarAdapters", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lqa/f;Lma/c0;)Lwr/x0;", "Lqa/g;", "writer", "value", "", "b", "(Lqa/g;Lma/c0;Lwr/x0;)V", "", "", "Ljava/util/List;", "getRESPONSE_NAMES", "()Ljava/util/List;", "RESPONSE_NAMES", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: wr.a1 */
/* loaded from: classes14.dex */
public final class C80258a1 implements InterfaceC46460a<EGDSStandardMessagingCardFragment> {

    /* renamed from: a */
    @NotNull
    public static final C80258a1 f331839a = new C80258a1();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<String> RESPONSE_NAMES = C41063f.m123530q("egdsElementId", "graphic", "heading", "impressionTracking", OTUXParamsKeys.OT_UX_LINKS, GrowthMobileProviderImpl.MESSAGE, "rightIcon");

    @Override // ma.InterfaceC46460a
    @NotNull
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public EGDSStandardMessagingCardFragment fromJson(@NotNull InterfaceC62144f reader, @NotNull C46466c0 customScalarAdapters) throws IOException {
        Intrinsics.checkNotNullParameter(reader, "reader");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        String strFromJson = null;
        EGDSStandardMessagingCardFragment.Graphic graphic = null;
        String strFromJson2 = null;
        EGDSStandardMessagingCardFragment.ImpressionTracking impressionTracking = null;
        List list = null;
        String strFromJson3 = null;
        EGDSStandardMessagingCardFragment.RightIcon rightIcon = null;
        while (true) {
            switch (reader.selectName(RESPONSE_NAMES)) {
                case 0:
                    strFromJson = C46463b.f186415i.fromJson(reader, customScalarAdapters);
                    break;
                case 1:
                    graphic = (EGDSStandardMessagingCardFragment.Graphic) C46463b.m146338b(C46463b.m146339c(C80279b1.f331934a, true)).fromJson(reader, customScalarAdapters);
                    break;
                case 2:
                    strFromJson2 = C46463b.f186415i.fromJson(reader, customScalarAdapters);
                    break;
                case 3:
                    impressionTracking = (EGDSStandardMessagingCardFragment.ImpressionTracking) C46463b.m146338b(C46463b.m146339c(C80300c1.f332020a, true)).fromJson(reader, customScalarAdapters);
                    break;
                case 4:
                    list = (List) C46463b.m146338b(C46463b.m146337a(C46463b.m146340d(C80321d1.f332168a, false, 1, null))).fromJson(reader, customScalarAdapters);
                    break;
                case 5:
                    strFromJson3 = C46463b.f186407a.fromJson(reader, customScalarAdapters);
                    break;
                case 6:
                    rightIcon = (EGDSStandardMessagingCardFragment.RightIcon) C46463b.m146338b(C46463b.m146339c(C80363f1.f332351a, true)).fromJson(reader, customScalarAdapters);
                    break;
                default:
                    if (strFromJson3 != null) {
                        return new EGDSStandardMessagingCardFragment(strFromJson, graphic, strFromJson2, impressionTracking, list, strFromJson3, rightIcon);
                    }
                    C46471f.m146418a(reader, GrowthMobileProviderImpl.MESSAGE);
                    throw new KotlinNothingValueException();
            }
        }
    }

    @Override // ma.InterfaceC46460a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public void toJson(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, @NotNull EGDSStandardMessagingCardFragment value) throws IOException {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        Intrinsics.checkNotNullParameter(value, "value");
        writer.mo193593r0("egdsElementId");
        C46496r0<String> c46496r0 = C46463b.f186415i;
        c46496r0.toJson(writer, customScalarAdapters, value.getEgdsElementId());
        writer.mo193593r0("graphic");
        C46463b.m146338b(C46463b.m146339c(C80279b1.f331934a, true)).toJson(writer, customScalarAdapters, value.getGraphic());
        writer.mo193593r0("heading");
        c46496r0.toJson(writer, customScalarAdapters, value.getHeading());
        writer.mo193593r0("impressionTracking");
        C46463b.m146338b(C46463b.m146339c(C80300c1.f332020a, true)).toJson(writer, customScalarAdapters, value.getImpressionTracking());
        writer.mo193593r0(OTUXParamsKeys.OT_UX_LINKS);
        C46463b.m146338b(C46463b.m146337a(C46463b.m146340d(C80321d1.f332168a, false, 1, null))).toJson(writer, customScalarAdapters, value.m255450e());
        writer.mo193593r0(GrowthMobileProviderImpl.MESSAGE);
        C46463b.f186407a.toJson(writer, customScalarAdapters, value.getMessage());
        writer.mo193593r0("rightIcon");
        C46463b.m146338b(C46463b.m146339c(C80363f1.f332351a, true)).toJson(writer, customScalarAdapters, value.getRightIcon());
    }
}
