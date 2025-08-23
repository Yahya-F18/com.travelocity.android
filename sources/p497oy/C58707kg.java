package p497oy;

import com.expedia.analytics.appsflyer.AppsFlyerConstants;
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
import p497oy.UpgradeNudgeRoomFragment;
import qa.InterfaceC62144f;
import qa.InterfaceC62145g;

/* compiled from: UpgradeNudgeRoomFragmentImpl_ResponseAdapter.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, m122960d2 = {"Loy/kg;", "Lma/a;", "Loy/bg;", "<init>", "()V", "Lqa/f;", "reader", "Lma/c0;", "customScalarAdapters", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lqa/f;Lma/c0;)Loy/bg;", "Lqa/g;", "writer", "value", "", "b", "(Lqa/g;Lma/c0;Loy/bg;)V", "", "", "Ljava/util/List;", "getRESPONSE_NAMES", "()Ljava/util/List;", "RESPONSE_NAMES", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: oy.kg */
/* loaded from: classes15.dex */
public final class C58707kg implements InterfaceC46460a<UpgradeNudgeRoomFragment> {

    /* renamed from: a */
    @NotNull
    public static final C58707kg f233435a = new C58707kg();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<String> RESPONSE_NAMES = C41063f.m123530q("features", "footerText", "header", "impressionAnalytics", "nudgeRoomDelta", "nudgeRoomId", "parentRoomId", AppsFlyerConstants.PRICE, "lodgingButton", "title", "unitGallery");

    @Override // ma.InterfaceC46460a
    @NotNull
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public UpgradeNudgeRoomFragment fromJson(@NotNull InterfaceC62144f reader, @NotNull C46466c0 customScalarAdapters) {
        Intrinsics.checkNotNullParameter(reader, "reader");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        List list = null;
        UpgradeNudgeRoomFragment.FooterText footerText = null;
        UpgradeNudgeRoomFragment.Header header = null;
        String str = null;
        UpgradeNudgeRoomFragment.NudgeRoomDelta nudgeRoomDelta = null;
        String strFromJson = null;
        String strFromJson2 = null;
        UpgradeNudgeRoomFragment.Price price = null;
        UpgradeNudgeRoomFragment.LodgingButton lodgingButton = null;
        String strFromJson3 = null;
        UpgradeNudgeRoomFragment.UnitGallery unitGallery = null;
        while (true) {
            switch (reader.selectName(RESPONSE_NAMES)) {
                case 0:
                    list = (List) C46463b.m146338b(C46463b.m146337a(C46463b.m146339c(C58564cg.f233007a, true))).fromJson(reader, customScalarAdapters);
                    break;
                case 1:
                    footerText = (UpgradeNudgeRoomFragment.FooterText) C46463b.m146338b(C46463b.m146340d(C58582dg.f233075a, false, 1, null)).fromJson(reader, customScalarAdapters);
                    break;
                case 2:
                    header = (UpgradeNudgeRoomFragment.Header) C46463b.m146339c(C58600eg.f233111a, true).fromJson(reader, customScalarAdapters);
                    break;
                case 3:
                    str = (String) C46463b.m146338b(C46463b.f186407a).fromJson(reader, customScalarAdapters);
                    break;
                case 4:
                    nudgeRoomDelta = (UpgradeNudgeRoomFragment.NudgeRoomDelta) C46463b.m146338b(C46463b.m146339c(C58654hg.f233259a, true)).fromJson(reader, customScalarAdapters);
                    break;
                case 5:
                    strFromJson = C46463b.f186407a.fromJson(reader, customScalarAdapters);
                    break;
                case 6:
                    strFromJson2 = C46463b.f186407a.fromJson(reader, customScalarAdapters);
                    break;
                case 7:
                    price = (UpgradeNudgeRoomFragment.Price) C46463b.m146339c(C58671ig.f233320a, true).fromJson(reader, customScalarAdapters);
                    break;
                case 8:
                    lodgingButton = (UpgradeNudgeRoomFragment.LodgingButton) C46463b.m146338b(C46463b.m146339c(C58636gg.f233213a, true)).fromJson(reader, customScalarAdapters);
                    break;
                case 9:
                    strFromJson3 = C46463b.f186407a.fromJson(reader, customScalarAdapters);
                    break;
                case 10:
                    unitGallery = (UpgradeNudgeRoomFragment.UnitGallery) C46463b.m146338b(C46463b.m146339c(C58689jg.f233367a, true)).fromJson(reader, customScalarAdapters);
                    break;
                default:
                    if (header == null) {
                        C46471f.m146418a(reader, "header");
                        throw new KotlinNothingValueException();
                    }
                    if (strFromJson == null) {
                        C46471f.m146418a(reader, "nudgeRoomId");
                        throw new KotlinNothingValueException();
                    }
                    if (strFromJson2 == null) {
                        C46471f.m146418a(reader, "parentRoomId");
                        throw new KotlinNothingValueException();
                    }
                    if (price == null) {
                        C46471f.m146418a(reader, AppsFlyerConstants.PRICE);
                        throw new KotlinNothingValueException();
                    }
                    if (strFromJson3 != null) {
                        return new UpgradeNudgeRoomFragment(list, footerText, header, str, nudgeRoomDelta, strFromJson, strFromJson2, price, lodgingButton, strFromJson3, unitGallery);
                    }
                    C46471f.m146418a(reader, "title");
                    throw new KotlinNothingValueException();
            }
        }
    }

    @Override // ma.InterfaceC46460a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public void toJson(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, @NotNull UpgradeNudgeRoomFragment value) {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        Intrinsics.checkNotNullParameter(value, "value");
        writer.mo193593r0("features");
        C46463b.m146338b(C46463b.m146337a(C46463b.m146339c(C58564cg.f233007a, true))).toJson(writer, customScalarAdapters, value.m182969a());
        writer.mo193593r0("footerText");
        C46463b.m146338b(C46463b.m146340d(C58582dg.f233075a, false, 1, null)).toJson(writer, customScalarAdapters, value.getFooterText());
        writer.mo193593r0("header");
        C46463b.m146339c(C58600eg.f233111a, true).toJson(writer, customScalarAdapters, value.getHeader());
        writer.mo193593r0("impressionAnalytics");
        InterfaceC46460a<String> interfaceC46460a = C46463b.f186407a;
        C46463b.m146338b(interfaceC46460a).toJson(writer, customScalarAdapters, value.getImpressionAnalytics());
        writer.mo193593r0("nudgeRoomDelta");
        C46463b.m146338b(C46463b.m146339c(C58654hg.f233259a, true)).toJson(writer, customScalarAdapters, value.getNudgeRoomDelta());
        writer.mo193593r0("nudgeRoomId");
        interfaceC46460a.toJson(writer, customScalarAdapters, value.getNudgeRoomId());
        writer.mo193593r0("parentRoomId");
        interfaceC46460a.toJson(writer, customScalarAdapters, value.getParentRoomId());
        writer.mo193593r0(AppsFlyerConstants.PRICE);
        C46463b.m146339c(C58671ig.f233320a, true).toJson(writer, customScalarAdapters, value.getPrice());
        writer.mo193593r0("lodgingButton");
        C46463b.m146338b(C46463b.m146339c(C58636gg.f233213a, true)).toJson(writer, customScalarAdapters, value.getLodgingButton());
        writer.mo193593r0("title");
        interfaceC46460a.toJson(writer, customScalarAdapters, value.getTitle());
        writer.mo193593r0("unitGallery");
        C46463b.m146338b(C46463b.m146339c(C58689jg.f233367a, true)).toJson(writer, customScalarAdapters, value.getUnitGallery());
    }
}
