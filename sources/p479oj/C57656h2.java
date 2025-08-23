package p479oj;

import com.expedia.bookings.utils.Constants;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.IconElement;
import com.salesforce.marketingcloud.notifications.NotificationMessage;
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
import p479oj.LoyaltyRewardsFlightDelayBannerFragment;
import qa.InterfaceC62144f;
import qa.InterfaceC62145g;

/* compiled from: LoyaltyRewardsFlightDelayBannerFragmentImpl_ResponseAdapter.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, m122960d2 = {"Loj/h2;", "Lma/a;", "Loj/d2;", "<init>", "()V", "Lqa/f;", "reader", "Lma/c0;", "customScalarAdapters", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lqa/f;Lma/c0;)Loj/d2;", "Lqa/g;", "writer", "value", "", "b", "(Lqa/g;Lma/c0;Loj/d2;)V", "", "", "Ljava/util/List;", "getRESPONSE_NAMES", "()Ljava/util/List;", "RESPONSE_NAMES", "loyalty_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: oj.h2 */
/* loaded from: classes13.dex */
public final class C57656h2 implements InterfaceC46460a<LoyaltyRewardsFlightDelayBannerFragment> {

    /* renamed from: a */
    @NotNull
    public static final C57656h2 f229215a = new C57656h2();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<String> RESPONSE_NAMES = C41063f.m123530q(Constants.HOTEL_FILTER_ACCESSIBILITY, "action", IconElement.JSON_PROPERTY_ICON, "interactionAnalytics", NotificationMessage.NOTIF_KEY_SUB_TITLE, "title", "triggerIcon", "__typename");

    /* renamed from: c */
    public static final int f229217c = 8;

    @Override // ma.InterfaceC46460a
    @NotNull
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public LoyaltyRewardsFlightDelayBannerFragment fromJson(@NotNull InterfaceC62144f reader, @NotNull C46466c0 customScalarAdapters) throws IOException {
        Intrinsics.checkNotNullParameter(reader, "reader");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        String strFromJson = null;
        LoyaltyRewardsFlightDelayBannerFragment.Action action = null;
        LoyaltyRewardsFlightDelayBannerFragment.Icon icon = null;
        LoyaltyRewardsFlightDelayBannerFragment.InteractionAnalytics interactionAnalytics = null;
        LoyaltyRewardsFlightDelayBannerFragment.Subtitle subtitle = null;
        LoyaltyRewardsFlightDelayBannerFragment.Title title = null;
        LoyaltyRewardsFlightDelayBannerFragment.TriggerIcon triggerIcon = null;
        String strFromJson2 = null;
        while (true) {
            switch (reader.selectName(RESPONSE_NAMES)) {
                case 0:
                    strFromJson = C46463b.f186415i.fromJson(reader, customScalarAdapters);
                    break;
                case 1:
                    action = (LoyaltyRewardsFlightDelayBannerFragment.Action) C46463b.m146338b(C46463b.m146339c(C57629e2.f229107a, true)).fromJson(reader, customScalarAdapters);
                    break;
                case 2:
                    icon = (LoyaltyRewardsFlightDelayBannerFragment.Icon) C46463b.m146338b(C46463b.m146339c(C57638f2.f229142a, true)).fromJson(reader, customScalarAdapters);
                    break;
                case 3:
                    interactionAnalytics = (LoyaltyRewardsFlightDelayBannerFragment.InteractionAnalytics) C46463b.m146338b(C46463b.m146339c(C57647g2.f229176a, true)).fromJson(reader, customScalarAdapters);
                    break;
                case 4:
                    subtitle = (LoyaltyRewardsFlightDelayBannerFragment.Subtitle) C46463b.m146338b(C46463b.m146339c(C57664i2.f229239a, true)).fromJson(reader, customScalarAdapters);
                    break;
                case 5:
                    title = (LoyaltyRewardsFlightDelayBannerFragment.Title) C46463b.m146338b(C46463b.m146339c(C57672j2.f229285a, true)).fromJson(reader, customScalarAdapters);
                    break;
                case 6:
                    triggerIcon = (LoyaltyRewardsFlightDelayBannerFragment.TriggerIcon) C46463b.m146338b(C46463b.m146339c(C57680k2.f229313a, true)).fromJson(reader, customScalarAdapters);
                    break;
                case 7:
                    strFromJson2 = C46463b.f186407a.fromJson(reader, customScalarAdapters);
                    break;
                default:
                    if (strFromJson2 != null) {
                        return new LoyaltyRewardsFlightDelayBannerFragment(strFromJson, action, icon, interactionAnalytics, subtitle, title, triggerIcon, strFromJson2);
                    }
                    C46471f.m146418a(reader, "__typename");
                    throw new KotlinNothingValueException();
            }
        }
    }

    @Override // ma.InterfaceC46460a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public void toJson(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, @NotNull LoyaltyRewardsFlightDelayBannerFragment value) throws IOException {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        Intrinsics.checkNotNullParameter(value, "value");
        writer.mo193593r0(Constants.HOTEL_FILTER_ACCESSIBILITY);
        C46463b.f186415i.toJson(writer, customScalarAdapters, value.getAccessibility());
        writer.mo193593r0("action");
        C46463b.m146338b(C46463b.m146339c(C57629e2.f229107a, true)).toJson(writer, customScalarAdapters, value.getAction());
        writer.mo193593r0(IconElement.JSON_PROPERTY_ICON);
        C46463b.m146338b(C46463b.m146339c(C57638f2.f229142a, true)).toJson(writer, customScalarAdapters, value.getIcon());
        writer.mo193593r0("interactionAnalytics");
        C46463b.m146338b(C46463b.m146339c(C57647g2.f229176a, true)).toJson(writer, customScalarAdapters, value.getInteractionAnalytics());
        writer.mo193593r0(NotificationMessage.NOTIF_KEY_SUB_TITLE);
        C46463b.m146338b(C46463b.m146339c(C57664i2.f229239a, true)).toJson(writer, customScalarAdapters, value.getSubtitle());
        writer.mo193593r0("title");
        C46463b.m146338b(C46463b.m146339c(C57672j2.f229285a, true)).toJson(writer, customScalarAdapters, value.getTitle());
        writer.mo193593r0("triggerIcon");
        C46463b.m146338b(C46463b.m146339c(C57680k2.f229313a, true)).toJson(writer, customScalarAdapters, value.getTriggerIcon());
        writer.mo193593r0("__typename");
        C46463b.f186407a.toJson(writer, customScalarAdapters, value.get__typename());
    }
}
