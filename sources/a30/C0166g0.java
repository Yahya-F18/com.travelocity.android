package a30;

import a30.SponsoredContentVideo;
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
import org.jetbrains.annotations.NotNull;
import qa.InterfaceC62144f;
import qa.InterfaceC62145g;

/* compiled from: SponsoredContentVideoImpl_ResponseAdapter.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, m122960d2 = {"La30/g0;", "Lma/a;", "La30/h;", "<init>", "()V", "Lqa/f;", "reader", "Lma/c0;", "customScalarAdapters", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lqa/f;Lma/c0;)La30/h;", "Lqa/g;", "writer", "value", "", "b", "(Lqa/g;Lma/c0;La30/h;)V", "", "", "Ljava/util/List;", "getRESPONSE_NAMES", "()Ljava/util/List;", "RESPONSE_NAMES", "sponsored-content_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: a30.g0 */
/* loaded from: classes15.dex */
public final class C0166g0 implements InterfaceC46460a<SponsoredContentVideo> {

    /* renamed from: a */
    @NotNull
    public static final C0166g0 f715a = new C0166g0();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<String> RESPONSE_NAMES = C41063f.m123530q("description", "previewDuration", "videoAccessibility", "volumeButtonAccessibility", "url", "link", "thumbnail", "firstQuartileAnalytics", "midpointAnalytics", "muteAnalytics", "thirdQuartileAnalytics", "unmuteAnalytics", "videoBufferingAnalytics", "videoCompleteAnalytics", "viewAnalytics", "verticalVideo", "horizontalVideo", "analytics", "videoAnalyticsPayload", "audioDescriptions", "closedCaptions");

    /* renamed from: c */
    public static final int f717c = 8;

    @Override // ma.InterfaceC46460a
    @NotNull
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public SponsoredContentVideo fromJson(@NotNull InterfaceC62144f reader, @NotNull C46466c0 customScalarAdapters) throws IOException {
        String str;
        Intrinsics.checkNotNullParameter(reader, "reader");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        String strFromJson = null;
        Integer numFromJson = null;
        String strFromJson2 = null;
        String strFromJson3 = null;
        SponsoredContentVideo.Url url = null;
        SponsoredContentVideo.Link link = null;
        SponsoredContentVideo.Thumbnail thumbnail = null;
        SponsoredContentVideo.FirstQuartileAnalytics firstQuartileAnalytics = null;
        SponsoredContentVideo.MidpointAnalytics midpointAnalytics = null;
        SponsoredContentVideo.MuteAnalytics muteAnalytics = null;
        SponsoredContentVideo.ThirdQuartileAnalytics thirdQuartileAnalytics = null;
        SponsoredContentVideo.UnmuteAnalytics unmuteAnalytics = null;
        SponsoredContentVideo.VideoBufferingAnalytics videoBufferingAnalytics = null;
        SponsoredContentVideo.VideoCompleteAnalytics videoCompleteAnalytics = null;
        SponsoredContentVideo.ViewAnalytics viewAnalytics = null;
        SponsoredContentVideo.VerticalVideo verticalVideo = null;
        SponsoredContentVideo.HorizontalVideo horizontalVideo = null;
        SponsoredContentVideo.Analytics1 analytics1 = null;
        SponsoredContentVideo.VideoAnalyticsPayload videoAnalyticsPayload = null;
        List list = null;
        List list2 = null;
        while (true) {
            switch (reader.selectName(RESPONSE_NAMES)) {
                case 0:
                    strFromJson = C46463b.f186407a.fromJson(reader, customScalarAdapters);
                    continue;
                case 1:
                    str = strFromJson;
                    numFromJson = C46463b.f186417k.fromJson(reader, customScalarAdapters);
                    break;
                case 2:
                    str = strFromJson;
                    strFromJson2 = C46463b.f186415i.fromJson(reader, customScalarAdapters);
                    break;
                case 3:
                    str = strFromJson;
                    strFromJson3 = C46463b.f186415i.fromJson(reader, customScalarAdapters);
                    break;
                case 4:
                    str = strFromJson;
                    url = (SponsoredContentVideo.Url) C46463b.m146339c(C0174k0.f828a, true).fromJson(reader, customScalarAdapters);
                    break;
                case 5:
                    str = strFromJson;
                    link = (SponsoredContentVideo.Link) C46463b.m146338b(C46463b.m146340d(C0160d0.f697a, false, 1, null)).fromJson(reader, customScalarAdapters);
                    break;
                case 6:
                    thumbnail = (SponsoredContentVideo.Thumbnail) C46463b.m146339c(C0170i0.f816a, true).fromJson(reader, customScalarAdapters);
                    continue;
                case 7:
                    firstQuartileAnalytics = (SponsoredContentVideo.FirstQuartileAnalytics) C46463b.m146338b(C46463b.m146339c(C0156b0.f681a, true)).fromJson(reader, customScalarAdapters);
                    continue;
                case 8:
                    midpointAnalytics = (SponsoredContentVideo.MidpointAnalytics) C46463b.m146338b(C46463b.m146339c(C0162e0.f703a, true)).fromJson(reader, customScalarAdapters);
                    continue;
                case 9:
                    muteAnalytics = (SponsoredContentVideo.MuteAnalytics) C46463b.m146338b(C46463b.m146339c(C0164f0.f709a, true)).fromJson(reader, customScalarAdapters);
                    continue;
                case 10:
                    thirdQuartileAnalytics = (SponsoredContentVideo.ThirdQuartileAnalytics) C46463b.m146338b(C46463b.m146339c(C0168h0.f774a, true)).fromJson(reader, customScalarAdapters);
                    continue;
                case 11:
                    unmuteAnalytics = (SponsoredContentVideo.UnmuteAnalytics) C46463b.m146338b(C46463b.m146339c(C0172j0.f822a, true)).fromJson(reader, customScalarAdapters);
                    continue;
                case 12:
                    videoBufferingAnalytics = (SponsoredContentVideo.VideoBufferingAnalytics) C46463b.m146338b(C46463b.m146339c(C0180n0.f846a, true)).fromJson(reader, customScalarAdapters);
                    continue;
                case 13:
                    videoCompleteAnalytics = (SponsoredContentVideo.VideoCompleteAnalytics) C46463b.m146338b(C46463b.m146339c(C0182o0.f852a, true)).fromJson(reader, customScalarAdapters);
                    continue;
                case 14:
                    viewAnalytics = (SponsoredContentVideo.ViewAnalytics) C46463b.m146338b(C46463b.m146339c(C0184p0.f858a, true)).fromJson(reader, customScalarAdapters);
                    continue;
                case 15:
                    verticalVideo = (SponsoredContentVideo.VerticalVideo) C46463b.m146338b(C46463b.m146339c(C0176l0.f834a, true)).fromJson(reader, customScalarAdapters);
                    continue;
                case 16:
                    horizontalVideo = (SponsoredContentVideo.HorizontalVideo) C46463b.m146338b(C46463b.m146339c(C0158c0.f687a, true)).fromJson(reader, customScalarAdapters);
                    continue;
                case 17:
                    analytics1 = (SponsoredContentVideo.Analytics1) C46463b.m146338b(C46463b.m146339c(C0199x.f910a, true)).fromJson(reader, customScalarAdapters);
                    continue;
                case 18:
                    videoAnalyticsPayload = (SponsoredContentVideo.VideoAnalyticsPayload) C46463b.m146338b(C46463b.m146339c(C0178m0.f840a, true)).fromJson(reader, customScalarAdapters);
                    continue;
                case 19:
                    list = (List) C46463b.m146338b(C46463b.m146337a(C46463b.m146339c(C0202z.f919a, true))).fromJson(reader, customScalarAdapters);
                    continue;
                case 20:
                    list2 = (List) C46463b.m146338b(C46463b.m146337a(C46463b.m146339c(C0154a0.f675a, true))).fromJson(reader, customScalarAdapters);
                    continue;
                default:
                    if (strFromJson == null) {
                        C46471f.m146418a(reader, "description");
                        throw new KotlinNothingValueException();
                    }
                    if (url == null) {
                        C46471f.m146418a(reader, "url");
                        throw new KotlinNothingValueException();
                    }
                    if (thumbnail != null) {
                        return new SponsoredContentVideo(strFromJson, numFromJson, strFromJson2, strFromJson3, url, link, thumbnail, firstQuartileAnalytics, midpointAnalytics, muteAnalytics, thirdQuartileAnalytics, unmuteAnalytics, videoBufferingAnalytics, videoCompleteAnalytics, viewAnalytics, verticalVideo, horizontalVideo, analytics1, videoAnalyticsPayload, list, list2);
                    }
                    C46471f.m146418a(reader, "thumbnail");
                    throw new KotlinNothingValueException();
            }
            strFromJson = str;
        }
    }

    @Override // ma.InterfaceC46460a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public void toJson(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, @NotNull SponsoredContentVideo value) throws IOException {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        Intrinsics.checkNotNullParameter(value, "value");
        writer.mo193593r0("description");
        C46463b.f186407a.toJson(writer, customScalarAdapters, value.getDescription());
        writer.mo193593r0("previewDuration");
        C46463b.f186417k.toJson(writer, customScalarAdapters, value.getPreviewDuration());
        writer.mo193593r0("videoAccessibility");
        C46496r0<String> c46496r0 = C46463b.f186415i;
        c46496r0.toJson(writer, customScalarAdapters, value.getVideoAccessibility());
        writer.mo193593r0("volumeButtonAccessibility");
        c46496r0.toJson(writer, customScalarAdapters, value.getVolumeButtonAccessibility());
        writer.mo193593r0("url");
        C46463b.m146339c(C0174k0.f828a, true).toJson(writer, customScalarAdapters, value.getUrl());
        writer.mo193593r0("link");
        C46463b.m146338b(C46463b.m146340d(C0160d0.f697a, false, 1, null)).toJson(writer, customScalarAdapters, value.getLink());
        writer.mo193593r0("thumbnail");
        C46463b.m146339c(C0170i0.f816a, true).toJson(writer, customScalarAdapters, value.getThumbnail());
        writer.mo193593r0("firstQuartileAnalytics");
        C46463b.m146338b(C46463b.m146339c(C0156b0.f681a, true)).toJson(writer, customScalarAdapters, value.getFirstQuartileAnalytics());
        writer.mo193593r0("midpointAnalytics");
        C46463b.m146338b(C46463b.m146339c(C0162e0.f703a, true)).toJson(writer, customScalarAdapters, value.getMidpointAnalytics());
        writer.mo193593r0("muteAnalytics");
        C46463b.m146338b(C46463b.m146339c(C0164f0.f709a, true)).toJson(writer, customScalarAdapters, value.getMuteAnalytics());
        writer.mo193593r0("thirdQuartileAnalytics");
        C46463b.m146338b(C46463b.m146339c(C0168h0.f774a, true)).toJson(writer, customScalarAdapters, value.getThirdQuartileAnalytics());
        writer.mo193593r0("unmuteAnalytics");
        C46463b.m146338b(C46463b.m146339c(C0172j0.f822a, true)).toJson(writer, customScalarAdapters, value.getUnmuteAnalytics());
        writer.mo193593r0("videoBufferingAnalytics");
        C46463b.m146338b(C46463b.m146339c(C0180n0.f846a, true)).toJson(writer, customScalarAdapters, value.getVideoBufferingAnalytics());
        writer.mo193593r0("videoCompleteAnalytics");
        C46463b.m146338b(C46463b.m146339c(C0182o0.f852a, true)).toJson(writer, customScalarAdapters, value.getVideoCompleteAnalytics());
        writer.mo193593r0("viewAnalytics");
        C46463b.m146338b(C46463b.m146339c(C0184p0.f858a, true)).toJson(writer, customScalarAdapters, value.getViewAnalytics());
        writer.mo193593r0("verticalVideo");
        C46463b.m146338b(C46463b.m146339c(C0176l0.f834a, true)).toJson(writer, customScalarAdapters, value.getVerticalVideo());
        writer.mo193593r0("horizontalVideo");
        C46463b.m146338b(C46463b.m146339c(C0158c0.f687a, true)).toJson(writer, customScalarAdapters, value.getHorizontalVideo());
        writer.mo193593r0("analytics");
        C46463b.m146338b(C46463b.m146339c(C0199x.f910a, true)).toJson(writer, customScalarAdapters, value.getAnalytics());
        writer.mo193593r0("videoAnalyticsPayload");
        C46463b.m146338b(C46463b.m146339c(C0178m0.f840a, true)).toJson(writer, customScalarAdapters, value.getVideoAnalyticsPayload());
        writer.mo193593r0("audioDescriptions");
        C46463b.m146338b(C46463b.m146337a(C46463b.m146339c(C0202z.f919a, true))).toJson(writer, customScalarAdapters, value.m433b());
        writer.mo193593r0("closedCaptions");
        C46463b.m146338b(C46463b.m146337a(C46463b.m146339c(C0154a0.f675a, true))).toJson(writer, customScalarAdapters, value.m434c());
    }
}
