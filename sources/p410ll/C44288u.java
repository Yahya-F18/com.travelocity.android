package p410ll;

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
import ma.C46496r0;
import ma.InterfaceC46460a;
import md0.EnumC50719tl;
import nd0.C54792w1;
import org.jetbrains.annotations.NotNull;
import p410ll.AppGrowthUIAction;
import qa.InterfaceC62144f;
import qa.InterfaceC62145g;

/* compiled from: AppGrowthUIActionImpl_ResponseAdapter.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, m122960d2 = {"Lll/u;", "Lma/a;", "Lll/t;", "<init>", "()V", "Lqa/f;", "reader", "Lma/c0;", "customScalarAdapters", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lqa/f;Lma/c0;)Lll/t;", "Lqa/g;", "writer", "value", "", "b", "(Lqa/g;Lma/c0;Lll/t;)V", "", "", "Ljava/util/List;", "getRESPONSE_NAMES", "()Ljava/util/List;", "RESPONSE_NAMES", "engagement_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: ll.u */
/* loaded from: classes13.dex */
public final class C44288u implements InterfaceC46460a<AppGrowthUIAction> {

    /* renamed from: a */
    @NotNull
    public static final C44288u f177688a = new C44288u();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<String> RESPONSE_NAMES = C41063f.m123530q("uiActionType", "campaignId", "actionId", "triviaId", "deeplink", "shareText", "clientSideAnalytics");

    /* renamed from: c */
    public static final int f177690c = 8;

    @Override // ma.InterfaceC46460a
    @NotNull
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public AppGrowthUIAction fromJson(@NotNull InterfaceC62144f reader, @NotNull C46466c0 customScalarAdapters) throws IOException {
        Intrinsics.checkNotNullParameter(reader, "reader");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        EnumC50719tl enumC50719tlFromJson = null;
        String strFromJson = null;
        String strFromJson2 = null;
        String strFromJson3 = null;
        AppGrowthUIAction.Deeplink deeplink = null;
        String strFromJson4 = null;
        AppGrowthUIAction.ClientSideAnalytics clientSideAnalytics = null;
        while (true) {
            switch (reader.selectName(RESPONSE_NAMES)) {
                case 0:
                    enumC50719tlFromJson = C54792w1.f217192a.fromJson(reader, customScalarAdapters);
                    break;
                case 1:
                    strFromJson = C46463b.f186415i.fromJson(reader, customScalarAdapters);
                    break;
                case 2:
                    strFromJson2 = C46463b.f186415i.fromJson(reader, customScalarAdapters);
                    break;
                case 3:
                    strFromJson3 = C46463b.f186415i.fromJson(reader, customScalarAdapters);
                    break;
                case 4:
                    deeplink = (AppGrowthUIAction.Deeplink) C46463b.m146338b(C46463b.m146339c(C44300w.f177733a, true)).fromJson(reader, customScalarAdapters);
                    break;
                case 5:
                    strFromJson4 = C46463b.f186415i.fromJson(reader, customScalarAdapters);
                    break;
                case 6:
                    clientSideAnalytics = (AppGrowthUIAction.ClientSideAnalytics) C46463b.m146338b(C46463b.m146339c(C44294v.f177715a, true)).fromJson(reader, customScalarAdapters);
                    break;
                default:
                    if (enumC50719tlFromJson != null) {
                        return new AppGrowthUIAction(enumC50719tlFromJson, strFromJson, strFromJson2, strFromJson3, deeplink, strFromJson4, clientSideAnalytics);
                    }
                    C46471f.m146418a(reader, "uiActionType");
                    throw new KotlinNothingValueException();
            }
        }
    }

    @Override // ma.InterfaceC46460a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public void toJson(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, @NotNull AppGrowthUIAction value) throws IOException {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        Intrinsics.checkNotNullParameter(value, "value");
        writer.mo193593r0("uiActionType");
        C54792w1.f217192a.toJson(writer, customScalarAdapters, value.getUiActionType());
        writer.mo193593r0("campaignId");
        C46496r0<String> c46496r0 = C46463b.f186415i;
        c46496r0.toJson(writer, customScalarAdapters, value.getCampaignId());
        writer.mo193593r0("actionId");
        c46496r0.toJson(writer, customScalarAdapters, value.getActionId());
        writer.mo193593r0("triviaId");
        c46496r0.toJson(writer, customScalarAdapters, value.getTriviaId());
        writer.mo193593r0("deeplink");
        C46463b.m146338b(C46463b.m146339c(C44300w.f177733a, true)).toJson(writer, customScalarAdapters, value.getDeeplink());
        writer.mo193593r0("shareText");
        c46496r0.toJson(writer, customScalarAdapters, value.getShareText());
        writer.mo193593r0("clientSideAnalytics");
        C46463b.m146338b(C46463b.m146339c(C44294v.f177715a, true)).toJson(writer, customScalarAdapters, value.getClientSideAnalytics());
    }
}
