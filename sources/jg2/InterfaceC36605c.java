package jg2;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expedia.hotels.deeplink.HotelExtras;
import java.util.List;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import p497oy.LodgingAdaptExEvent;
import p681vt.ShoppingAdaptExEvent;
import tz2.InterfaceC74590v;
import vc2.PropertyGalleryAnalyticsData;

/* compiled from: RoomGalleryAnalyticsHandler.kt */
@Metadata(m122959d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\b`\u0018\u00002\u00020\u0001J\u001f\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H&¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\t\u001a\u00020\u0006H&¢\u0006\u0004\b\t\u0010\nJ-\u0010\u0010\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\f\u001a\u00020\u000b2\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u000e0\rH&¢\u0006\u0004\b\u0010\u0010\u0011J-\u0010\u0013\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\f\u001a\u00020\u000b2\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00120\rH&¢\u0006\u0004\b\u0013\u0010\u0011¨\u0006\u0014"}, m122960d2 = {"Ljg2/c;", "", "Ltz2/v;", "tracking", "Lvc2/b;", HotelExtras.GALLERY_ANALYTICS_DATA, "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ltz2/v;Lvc2/b;)V", "d", "()V", "", "campaignId", "", "Lvt/j;", "adaptExEvents", "b", "(Ltz2/v;Ljava/lang/String;Ljava/util/List;)V", "Loy/x0;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "lodging_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: jg2.c */
/* loaded from: classes19.dex */
public interface InterfaceC36605c {
    /* renamed from: a */
    void mo109388a(@NotNull InterfaceC74590v tracking, @NotNull PropertyGalleryAnalyticsData galleryAnalyticsData);

    /* renamed from: b */
    void mo109389b(@NotNull InterfaceC74590v tracking, @NotNull String campaignId, @NotNull List<ShoppingAdaptExEvent> adaptExEvents);

    /* renamed from: c */
    void mo109390c(@NotNull InterfaceC74590v tracking, @NotNull String campaignId, @NotNull List<LodgingAdaptExEvent> adaptExEvents);

    /* renamed from: d */
    void mo109391d();
}
