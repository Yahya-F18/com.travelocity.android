package pd0;

import com.expedia.bookings.utils.Constants;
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
import od0.VideoExperienceCarousalQuery;
import org.jetbrains.annotations.NotNull;
import qa.InterfaceC62144f;
import qa.InterfaceC62145g;

/* compiled from: VideoExperienceCarousalQuery_ResponseAdapter.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, m122960d2 = {"Lpd0/u0;", "Lma/a;", "Lod0/a$v0;", "<init>", "()V", "Lqa/f;", "reader", "Lma/c0;", "customScalarAdapters", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lqa/f;Lma/c0;)Lod0/a$v0;", "Lqa/g;", "writer", "value", "", "b", "(Lqa/g;Lma/c0;Lod0/a$v0;)V", "", "", "Ljava/util/List;", "getRESPONSE_NAMES", "()Ljava/util/List;", "RESPONSE_NAMES", "one-graph-experience_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: pd0.u0 */
/* loaded from: classes17.dex */
public final class C59925u0 implements InterfaceC46460a<VideoExperienceCarousalQuery.VideoExperienceCarousal> {

    /* renamed from: a */
    @NotNull
    public static final C59925u0 f238221a = new C59925u0();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<String> RESPONSE_NAMES = C41063f.m123530q("videoIndex", "watchAllText", "cta", "description", "heading", Constants.HOTEL_FILTER_ACCESSIBILITY, "immersiveView", "interactionAnalyticsList", "impressionAnalyticsList", "interactionAnalyticsV2", "impressionAnalyticsV2", "impressionAnalytics", "leftSwipeAnalytics", "rightSwipeAnalytics", "watchAllAnalytics", "videoElements");

    /* renamed from: c */
    public static final int f238223c = 8;

    /* JADX WARN: Failed to find 'out' block for switch in B:4:0x0029. Please report as an issue. */
    @Override // ma.InterfaceC46460a
    @NotNull
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public VideoExperienceCarousalQuery.VideoExperienceCarousal fromJson(@NotNull InterfaceC62144f reader, @NotNull C46466c0 customScalarAdapters) throws IOException {
        List list;
        String str;
        Integer num;
        Intrinsics.checkNotNullParameter(reader, "reader");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        Integer numFromJson = null;
        String strFromJson = null;
        VideoExperienceCarousalQuery.Cta cta = null;
        String strFromJson2 = null;
        String strFromJson3 = null;
        String strFromJson4 = null;
        VideoExperienceCarousalQuery.ImmersiveView immersiveView = null;
        List list2 = null;
        List list3 = null;
        VideoExperienceCarousalQuery.InteractionAnalyticsV2 interactionAnalyticsV2 = null;
        VideoExperienceCarousalQuery.ImpressionAnalyticsV2 impressionAnalyticsV2 = null;
        VideoExperienceCarousalQuery.ImpressionAnalytics impressionAnalytics = null;
        VideoExperienceCarousalQuery.LeftSwipeAnalytics leftSwipeAnalytics = null;
        VideoExperienceCarousalQuery.RightSwipeAnalytics rightSwipeAnalytics = null;
        VideoExperienceCarousalQuery.WatchAllAnalytics watchAllAnalytics = null;
        List listFromJson = null;
        while (true) {
            switch (reader.selectName(RESPONSE_NAMES)) {
                case 0:
                    numFromJson = C46463b.f186417k.fromJson(reader, customScalarAdapters);
                    strFromJson = strFromJson;
                case 1:
                    list = listFromJson;
                    strFromJson = C46463b.f186415i.fromJson(reader, customScalarAdapters);
                    listFromJson = list;
                case 2:
                    str = strFromJson;
                    list = listFromJson;
                    num = numFromJson;
                    cta = (VideoExperienceCarousalQuery.Cta) C46463b.m146338b(C46463b.m146340d(C59906l.f238164a, false, 1, null)).fromJson(reader, customScalarAdapters);
                    numFromJson = num;
                    strFromJson = str;
                    listFromJson = list;
                case 3:
                    list = listFromJson;
                    strFromJson2 = C46463b.f186415i.fromJson(reader, customScalarAdapters);
                    listFromJson = list;
                case 4:
                    list = listFromJson;
                    strFromJson3 = C46463b.f186407a.fromJson(reader, customScalarAdapters);
                    listFromJson = list;
                case 5:
                    list = listFromJson;
                    strFromJson4 = C46463b.f186415i.fromJson(reader, customScalarAdapters);
                    listFromJson = list;
                case 6:
                    str = strFromJson;
                    list = listFromJson;
                    num = numFromJson;
                    immersiveView = (VideoExperienceCarousalQuery.ImmersiveView) C46463b.m146340d(C59920s.f238206a, false, 1, null).fromJson(reader, customScalarAdapters);
                    numFromJson = num;
                    strFromJson = str;
                    listFromJson = list;
                case 7:
                    list = listFromJson;
                    list2 = (List) C46463b.m146338b(C46463b.m146337a(C46463b.m146339c(C59893e0.f238125a, true))).fromJson(reader, customScalarAdapters);
                    listFromJson = list;
                case 8:
                    list = listFromJson;
                    list3 = (List) C46463b.m146338b(C46463b.m146337a(C46463b.m146339c(C59931y.f238237a, true))).fromJson(reader, customScalarAdapters);
                    listFromJson = list;
                case 9:
                    list = listFromJson;
                    interactionAnalyticsV2 = (VideoExperienceCarousalQuery.InteractionAnalyticsV2) C46463b.m146338b(C46463b.m146339c(C59897g0.f238137a, true)).fromJson(reader, customScalarAdapters);
                    listFromJson = list;
                case 10:
                    str = strFromJson;
                    list = listFromJson;
                    num = numFromJson;
                    impressionAnalyticsV2 = (VideoExperienceCarousalQuery.ImpressionAnalyticsV2) C46463b.m146338b(C46463b.m146340d(C59885a0.f238101a, false, 1, null)).fromJson(reader, customScalarAdapters);
                    numFromJson = num;
                    strFromJson = str;
                    listFromJson = list;
                case 11:
                    str = strFromJson;
                    list = listFromJson;
                    num = numFromJson;
                    impressionAnalytics = (VideoExperienceCarousalQuery.ImpressionAnalytics) C46463b.m146340d(C59928w.f238230a, false, 1, null).fromJson(reader, customScalarAdapters);
                    numFromJson = num;
                    strFromJson = str;
                    listFromJson = list;
                case 12:
                    str = strFromJson;
                    list = listFromJson;
                    num = numFromJson;
                    leftSwipeAnalytics = (VideoExperienceCarousalQuery.LeftSwipeAnalytics) C46463b.m146340d(C59899h0.f238143a, false, 1, null).fromJson(reader, customScalarAdapters);
                    numFromJson = num;
                    strFromJson = str;
                    listFromJson = list;
                case 13:
                    str = strFromJson;
                    list = listFromJson;
                    num = numFromJson;
                    rightSwipeAnalytics = (VideoExperienceCarousalQuery.RightSwipeAnalytics) C46463b.m146340d(C59919r0.f238203a, false, 1, null).fromJson(reader, customScalarAdapters);
                    numFromJson = num;
                    strFromJson = str;
                    listFromJson = list;
                case 14:
                    str = strFromJson;
                    list = listFromJson;
                    num = numFromJson;
                    watchAllAnalytics = (VideoExperienceCarousalQuery.WatchAllAnalytics) C46463b.m146340d(C59927v0.f238227a, false, 1, null).fromJson(reader, customScalarAdapters);
                    numFromJson = num;
                    strFromJson = str;
                    listFromJson = list;
                case 15:
                    numFromJson = numFromJson;
                    strFromJson = strFromJson;
                    listFromJson = C46463b.m146337a(C46463b.m146340d(C59923t0.f238215a, false, 1, null)).fromJson(reader, customScalarAdapters);
            }
            if (strFromJson3 == null) {
                C46471f.m146418a(reader, "heading");
                throw new KotlinNothingValueException();
            }
            if (immersiveView == null) {
                C46471f.m146418a(reader, "immersiveView");
                throw new KotlinNothingValueException();
            }
            if (impressionAnalytics == null) {
                C46471f.m146418a(reader, "impressionAnalytics");
                throw new KotlinNothingValueException();
            }
            if (leftSwipeAnalytics == null) {
                C46471f.m146418a(reader, "leftSwipeAnalytics");
                throw new KotlinNothingValueException();
            }
            if (rightSwipeAnalytics == null) {
                C46471f.m146418a(reader, "rightSwipeAnalytics");
                throw new KotlinNothingValueException();
            }
            if (watchAllAnalytics == null) {
                C46471f.m146418a(reader, "watchAllAnalytics");
                throw new KotlinNothingValueException();
            }
            if (listFromJson != null) {
                return new VideoExperienceCarousalQuery.VideoExperienceCarousal(numFromJson, strFromJson, cta, strFromJson2, strFromJson3, strFromJson4, immersiveView, list2, list3, interactionAnalyticsV2, impressionAnalyticsV2, impressionAnalytics, leftSwipeAnalytics, rightSwipeAnalytics, watchAllAnalytics, listFromJson);
            }
            C46471f.m146418a(reader, "videoElements");
            throw new KotlinNothingValueException();
        }
    }

    @Override // ma.InterfaceC46460a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public void toJson(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, @NotNull VideoExperienceCarousalQuery.VideoExperienceCarousal value) throws IOException {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        Intrinsics.checkNotNullParameter(value, "value");
        writer.mo193593r0("videoIndex");
        C46463b.f186417k.toJson(writer, customScalarAdapters, value.getVideoIndex());
        writer.mo193593r0("watchAllText");
        C46496r0<String> c46496r0 = C46463b.f186415i;
        c46496r0.toJson(writer, customScalarAdapters, value.getWatchAllText());
        writer.mo193593r0("cta");
        C46463b.m146338b(C46463b.m146340d(C59906l.f238164a, false, 1, null)).toJson(writer, customScalarAdapters, value.getCta());
        writer.mo193593r0("description");
        c46496r0.toJson(writer, customScalarAdapters, value.getDescription());
        writer.mo193593r0("heading");
        C46463b.f186407a.toJson(writer, customScalarAdapters, value.getHeading());
        writer.mo193593r0(Constants.HOTEL_FILTER_ACCESSIBILITY);
        c46496r0.toJson(writer, customScalarAdapters, value.getAccessibility());
        writer.mo193593r0("immersiveView");
        C46463b.m146340d(C59920s.f238206a, false, 1, null).toJson(writer, customScalarAdapters, value.getImmersiveView());
        writer.mo193593r0("interactionAnalyticsList");
        C46463b.m146338b(C46463b.m146337a(C46463b.m146339c(C59893e0.f238125a, true))).toJson(writer, customScalarAdapters, value.m179123i());
        writer.mo193593r0("impressionAnalyticsList");
        C46463b.m146338b(C46463b.m146337a(C46463b.m146339c(C59931y.f238237a, true))).toJson(writer, customScalarAdapters, value.m179121g());
        writer.mo193593r0("interactionAnalyticsV2");
        C46463b.m146338b(C46463b.m146339c(C59897g0.f238137a, true)).toJson(writer, customScalarAdapters, value.getInteractionAnalyticsV2());
        writer.mo193593r0("impressionAnalyticsV2");
        C46463b.m146338b(C46463b.m146340d(C59885a0.f238101a, false, 1, null)).toJson(writer, customScalarAdapters, value.getImpressionAnalyticsV2());
        writer.mo193593r0("impressionAnalytics");
        C46463b.m146340d(C59928w.f238230a, false, 1, null).toJson(writer, customScalarAdapters, value.getImpressionAnalytics());
        writer.mo193593r0("leftSwipeAnalytics");
        C46463b.m146340d(C59899h0.f238143a, false, 1, null).toJson(writer, customScalarAdapters, value.getLeftSwipeAnalytics());
        writer.mo193593r0("rightSwipeAnalytics");
        C46463b.m146340d(C59919r0.f238203a, false, 1, null).toJson(writer, customScalarAdapters, value.getRightSwipeAnalytics());
        writer.mo193593r0("watchAllAnalytics");
        C46463b.m146340d(C59927v0.f238227a, false, 1, null).toJson(writer, customScalarAdapters, value.getWatchAllAnalytics());
        writer.mo193593r0("videoElements");
        C46463b.m146337a(C46463b.m146340d(C59923t0.f238215a, false, 1, null)).toJson(writer, customScalarAdapters, value.m179127m());
    }
}
