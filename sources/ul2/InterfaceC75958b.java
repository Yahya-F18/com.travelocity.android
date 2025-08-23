package ul2;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.ClickstreamPayload;
import gm2.EnumC30365s;
import gm2.ProductGalleryAnalyticsData;
import java.util.List;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import p681vt.ShoppingAdaptExEvent;
import tz2.InterfaceC74590v;

/* compiled from: ProductAnalyticsImpl.kt */
@Metadata(m122959d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0004\bf\u0018\u00002\u00020\u0001J\u001f\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H&¢\u0006\u0004\b\u0007\u0010\bJ-\u0010\u000e\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\n\u001a\u00020\t2\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\f0\u000bH&¢\u0006\u0004\b\u000e\u0010\u000fJI\u0010\u0016\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\b\u0010\u0010\u001a\u0004\u0018\u00010\t2\u0006\u0010\u0011\u001a\u00020\t2\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\t2\u0006\u0010\u0015\u001a\u00020\u0014H&¢\u0006\u0004\b\u0016\u0010\u0017¨\u0006\u0018"}, m122960d2 = {"Lul2/b;", "", "Ltz2/v;", "tracking", "Lgm2/l;", "productGalleryAnalyticsData", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ltz2/v;Lgm2/l;)V", "", "campaignId", "", "Lvt/j;", "adaptExEvents", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Ltz2/v;Ljava/lang/String;Ljava/util/List;)V", ClickstreamPayload.JSON_PROPERTY_SERVER_PAYLOAD, "componentName", "errorName", "errorDescription", "Lgm2/s;", "event", "b", "(Ltz2/v;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lgm2/s;)V", "product_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: ul2.b */
/* loaded from: classes2.dex */
public interface InterfaceC75958b {
    /* renamed from: a */
    void mo237978a(@NotNull InterfaceC74590v tracking, @NotNull ProductGalleryAnalyticsData productGalleryAnalyticsData);

    /* renamed from: b */
    void mo237979b(@NotNull InterfaceC74590v tracking, String serverPayload, @NotNull String componentName, String errorName, String errorDescription, @NotNull EnumC30365s event);

    /* renamed from: c */
    void mo237980c(@NotNull InterfaceC74590v tracking, @NotNull String campaignId, @NotNull List<ShoppingAdaptExEvent> adaptExEvents);
}
