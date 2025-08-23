package p383kl;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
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
import ma.C46496r0;
import ma.InterfaceC46460a;
import org.jetbrains.annotations.NotNull;
import p353jl.TravelStoryCarouselQuery;
import qa.InterfaceC62144f;
import qa.InterfaceC62145g;

/* compiled from: TravelStoryCarouselQuery_ResponseAdapter.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, m122960d2 = {"Lkl/y;", "Lma/a;", "Ljl/f$e;", "<init>", "()V", "Lqa/f;", "reader", "Lma/c0;", "customScalarAdapters", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lqa/f;Lma/c0;)Ljl/f$e;", "Lqa/g;", "writer", "value", "", "b", "(Lqa/g;Lma/c0;Ljl/f$e;)V", "", "", "Ljava/util/List;", "getRESPONSE_NAMES", "()Ljava/util/List;", "RESPONSE_NAMES", "engagement_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: kl.y */
/* loaded from: classes13.dex */
public final class C40744y implements InterfaceC46460a<TravelStoryCarouselQuery.TravelStoryCarousel> {

    /* renamed from: a */
    @NotNull
    public static final C40744y f158480a = new C40744y();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<String> RESPONSE_NAMES = C41063f.m123530q("title", NotificationMessage.NOTIF_KEY_SUB_TITLE, "carousel", "watchAllItem", "watchMoreVideosLink", "clientSideAnalytics");

    /* renamed from: c */
    public static final int f158482c = 8;

    @Override // ma.InterfaceC46460a
    @NotNull
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public TravelStoryCarouselQuery.TravelStoryCarousel fromJson(@NotNull InterfaceC62144f reader, @NotNull C46466c0 customScalarAdapters) throws IOException {
        Intrinsics.checkNotNullParameter(reader, "reader");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        String strFromJson = null;
        String strFromJson2 = null;
        List listFromJson = null;
        TravelStoryCarouselQuery.WatchAllItem watchAllItem = null;
        TravelStoryCarouselQuery.WatchMoreVideosLink watchMoreVideosLink = null;
        TravelStoryCarouselQuery.ClientSideAnalytics clientSideAnalytics = null;
        while (true) {
            int iSelectName = reader.selectName(RESPONSE_NAMES);
            if (iSelectName == 0) {
                strFromJson = C46463b.f186415i.fromJson(reader, customScalarAdapters);
            } else if (iSelectName == 1) {
                strFromJson2 = C46463b.f186415i.fromJson(reader, customScalarAdapters);
            } else if (iSelectName == 2) {
                listFromJson = C46463b.m146337a(C46463b.m146339c(C40738v.f158462a, true)).fromJson(reader, customScalarAdapters);
            } else if (iSelectName == 3) {
                watchAllItem = (TravelStoryCarouselQuery.WatchAllItem) C46463b.m146340d(C40683a0.f158317a, false, 1, null).fromJson(reader, customScalarAdapters);
            } else if (iSelectName == 4) {
                watchMoreVideosLink = (TravelStoryCarouselQuery.WatchMoreVideosLink) C46463b.m146338b(C46463b.m146339c(C40686b0.f158326a, true)).fromJson(reader, customScalarAdapters);
            } else {
                if (iSelectName != 5) {
                    break;
                }
                clientSideAnalytics = (TravelStoryCarouselQuery.ClientSideAnalytics) C46463b.m146339c(C40740w.f158468a, true).fromJson(reader, customScalarAdapters);
            }
        }
        if (listFromJson == null) {
            C46471f.m146418a(reader, "carousel");
            throw new KotlinNothingValueException();
        }
        if (watchAllItem == null) {
            C46471f.m146418a(reader, "watchAllItem");
            throw new KotlinNothingValueException();
        }
        if (clientSideAnalytics != null) {
            return new TravelStoryCarouselQuery.TravelStoryCarousel(strFromJson, strFromJson2, listFromJson, watchAllItem, watchMoreVideosLink, clientSideAnalytics);
        }
        C46471f.m146418a(reader, "clientSideAnalytics");
        throw new KotlinNothingValueException();
    }

    @Override // ma.InterfaceC46460a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public void toJson(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, @NotNull TravelStoryCarouselQuery.TravelStoryCarousel value) throws IOException {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        Intrinsics.checkNotNullParameter(value, "value");
        writer.mo193593r0("title");
        C46496r0<String> c46496r0 = C46463b.f186415i;
        c46496r0.toJson(writer, customScalarAdapters, value.getTitle());
        writer.mo193593r0(NotificationMessage.NOTIF_KEY_SUB_TITLE);
        c46496r0.toJson(writer, customScalarAdapters, value.getSubtitle());
        writer.mo193593r0("carousel");
        C46463b.m146337a(C46463b.m146339c(C40738v.f158462a, true)).toJson(writer, customScalarAdapters, value.m110742a());
        writer.mo193593r0("watchAllItem");
        C46463b.m146340d(C40683a0.f158317a, false, 1, null).toJson(writer, customScalarAdapters, value.getWatchAllItem());
        writer.mo193593r0("watchMoreVideosLink");
        C46463b.m146338b(C46463b.m146339c(C40686b0.f158326a, true)).toJson(writer, customScalarAdapters, value.getWatchMoreVideosLink());
        writer.mo193593r0("clientSideAnalytics");
        C46463b.m146339c(C40740w.f158468a, true).toJson(writer, customScalarAdapters, value.getClientSideAnalytics());
    }
}
