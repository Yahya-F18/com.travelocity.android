package pd0;

import com.expedia.analytics.appsflyer.AppsFlyerConstants;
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
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, m122960d2 = {"Lpd0/t0;", "Lma/a;", "Lod0/a$u0;", "<init>", "()V", "Lqa/f;", "reader", "Lma/c0;", "customScalarAdapters", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lqa/f;Lma/c0;)Lod0/a$u0;", "Lqa/g;", "writer", "value", "", "b", "(Lqa/g;Lma/c0;Lod0/a$u0;)V", "", "", "Ljava/util/List;", "getRESPONSE_NAMES", "()Ljava/util/List;", "RESPONSE_NAMES", "one-graph-experience_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: pd0.t0 */
/* loaded from: classes17.dex */
public final class C59923t0 implements InterfaceC46460a<VideoExperienceCarousalQuery.VideoElement> {

    /* renamed from: a */
    @NotNull
    public static final C59923t0 f238215a = new C59923t0();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<String> RESPONSE_NAMES = C41063f.m123530q(Constants.HOTEL_FILTER_ACCESSIBILITY, "fullVideoUrl", "numberOfViews", AppsFlyerConstants.PRICE, "propertyName", "propertyId", "videoId", "rating", "regionName", "shortVideoUrl", "videoTitle", "clickAnalytics", "impressionAnalytics", "immersiveViewElement", "interactionAnalyticsList", "impressionAnalyticsList", "interactionAnalyticsV2", "impressionAnalyticsV2");

    /* renamed from: c */
    public static final int f238217c = 8;

    /* JADX WARN: Failed to find 'out' block for switch in B:4:0x002d. Please report as an issue. */
    @Override // ma.InterfaceC46460a
    @NotNull
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public VideoExperienceCarousalQuery.VideoElement fromJson(@NotNull InterfaceC62144f reader, @NotNull C46466c0 customScalarAdapters) throws IOException {
        Integer num;
        String str;
        Integer num2;
        String str2;
        Intrinsics.checkNotNullParameter(reader, "reader");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        Integer numFromJson = null;
        String strFromJson = null;
        String strFromJson2 = null;
        String strFromJson3 = null;
        String strFromJson4 = null;
        String strFromJson5 = null;
        String strFromJson6 = null;
        VideoExperienceCarousalQuery.Rating rating = null;
        String strFromJson7 = null;
        String strFromJson8 = null;
        String strFromJson9 = null;
        List listFromJson = null;
        List listFromJson2 = null;
        VideoExperienceCarousalQuery.ImmersiveViewElement immersiveViewElement = null;
        List list = null;
        List list2 = null;
        VideoExperienceCarousalQuery.InteractionAnalyticsV21 interactionAnalyticsV21 = null;
        VideoExperienceCarousalQuery.ImpressionAnalyticsV21 impressionAnalyticsV21 = null;
        while (true) {
            switch (reader.selectName(RESPONSE_NAMES)) {
                case 0:
                    str = strFromJson2;
                    strFromJson = C46463b.f186415i.fromJson(reader, customScalarAdapters);
                    strFromJson2 = str;
                case 1:
                    strFromJson2 = C46463b.f186407a.fromJson(reader, customScalarAdapters);
                case 2:
                    str = strFromJson2;
                    numFromJson = C46463b.f186408b.fromJson(reader, customScalarAdapters);
                    strFromJson2 = str;
                case 3:
                    str = strFromJson2;
                    strFromJson3 = C46463b.f186415i.fromJson(reader, customScalarAdapters);
                    strFromJson2 = str;
                case 4:
                    str = strFromJson2;
                    strFromJson4 = C46463b.f186415i.fromJson(reader, customScalarAdapters);
                    strFromJson2 = str;
                case 5:
                    str = strFromJson2;
                    strFromJson5 = C46463b.f186415i.fromJson(reader, customScalarAdapters);
                    strFromJson2 = str;
                case 6:
                    str = strFromJson2;
                    strFromJson6 = C46463b.f186415i.fromJson(reader, customScalarAdapters);
                    strFromJson2 = str;
                case 7:
                    num2 = numFromJson;
                    str2 = strFromJson;
                    str = strFromJson2;
                    rating = (VideoExperienceCarousalQuery.Rating) C46463b.m146338b(C46463b.m146340d(C59917q0.f238197a, false, 1, null)).fromJson(reader, customScalarAdapters);
                    numFromJson = num2;
                    strFromJson = str2;
                    strFromJson2 = str;
                case 8:
                    strFromJson7 = C46463b.f186415i.fromJson(reader, customScalarAdapters);
                case 9:
                    strFromJson8 = C46463b.f186407a.fromJson(reader, customScalarAdapters);
                case 10:
                    strFromJson9 = C46463b.f186407a.fromJson(reader, customScalarAdapters);
                case 11:
                    num2 = numFromJson;
                    str2 = strFromJson;
                    str = strFromJson2;
                    listFromJson = C46463b.m146337a(C46463b.m146340d(C59902j.f238152a, false, 1, null)).fromJson(reader, customScalarAdapters);
                    numFromJson = num2;
                    strFromJson = str2;
                    strFromJson2 = str;
                case 12:
                    num2 = numFromJson;
                    str2 = strFromJson;
                    str = strFromJson2;
                    listFromJson2 = C46463b.m146337a(C46463b.m146340d(C59926v.f238224a, false, 1, null)).fromJson(reader, customScalarAdapters);
                    numFromJson = num2;
                    strFromJson = str2;
                    strFromJson2 = str;
                case 13:
                    num2 = numFromJson;
                    str2 = strFromJson;
                    str = strFromJson2;
                    immersiveViewElement = (VideoExperienceCarousalQuery.ImmersiveViewElement) C46463b.m146340d(C59924u.f238218a, false, 1, null).fromJson(reader, customScalarAdapters);
                    numFromJson = num2;
                    strFromJson = str2;
                    strFromJson2 = str;
                case 14:
                    num = numFromJson;
                    list = (List) C46463b.m146338b(C46463b.m146337a(C46463b.m146339c(C59891d0.f238119a, true))).fromJson(reader, customScalarAdapters);
                    numFromJson = num;
                case 15:
                    num = numFromJson;
                    list2 = (List) C46463b.m146338b(C46463b.m146337a(C46463b.m146339c(C59930x.f238234a, true))).fromJson(reader, customScalarAdapters);
                    numFromJson = num;
                case 16:
                    num = numFromJson;
                    interactionAnalyticsV21 = (VideoExperienceCarousalQuery.InteractionAnalyticsV21) C46463b.m146338b(C46463b.m146339c(C59895f0.f238131a, true)).fromJson(reader, customScalarAdapters);
                    numFromJson = num;
                case 17:
                    num = numFromJson;
                    impressionAnalyticsV21 = (VideoExperienceCarousalQuery.ImpressionAnalyticsV21) C46463b.m146338b(C46463b.m146339c(C59932z.f238240a, true)).fromJson(reader, customScalarAdapters);
                    numFromJson = num;
            }
            Integer num3 = numFromJson;
            if (strFromJson2 == null) {
                C46471f.m146418a(reader, "fullVideoUrl");
                throw new KotlinNothingValueException();
            }
            if (num3 == null) {
                C46471f.m146418a(reader, "numberOfViews");
                throw new KotlinNothingValueException();
            }
            int iIntValue = num3.intValue();
            if (strFromJson8 == null) {
                C46471f.m146418a(reader, "shortVideoUrl");
                throw new KotlinNothingValueException();
            }
            if (strFromJson9 == null) {
                C46471f.m146418a(reader, "videoTitle");
                throw new KotlinNothingValueException();
            }
            if (listFromJson == null) {
                C46471f.m146418a(reader, "clickAnalytics");
                throw new KotlinNothingValueException();
            }
            if (listFromJson2 == null) {
                C46471f.m146418a(reader, "impressionAnalytics");
                throw new KotlinNothingValueException();
            }
            if (immersiveViewElement != null) {
                return new VideoExperienceCarousalQuery.VideoElement(strFromJson, strFromJson2, iIntValue, strFromJson3, strFromJson4, strFromJson5, strFromJson6, rating, strFromJson7, strFromJson8, strFromJson9, listFromJson, listFromJson2, immersiveViewElement, list, list2, interactionAnalyticsV21, impressionAnalyticsV21);
            }
            C46471f.m146418a(reader, "immersiveViewElement");
            throw new KotlinNothingValueException();
        }
    }

    @Override // ma.InterfaceC46460a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public void toJson(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, @NotNull VideoExperienceCarousalQuery.VideoElement value) throws IOException {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        Intrinsics.checkNotNullParameter(value, "value");
        writer.mo193593r0(Constants.HOTEL_FILTER_ACCESSIBILITY);
        C46496r0<String> c46496r0 = C46463b.f186415i;
        c46496r0.toJson(writer, customScalarAdapters, value.getAccessibility());
        writer.mo193593r0("fullVideoUrl");
        InterfaceC46460a<String> interfaceC46460a = C46463b.f186407a;
        interfaceC46460a.toJson(writer, customScalarAdapters, value.getFullVideoUrl());
        writer.mo193593r0("numberOfViews");
        C46463b.f186408b.toJson(writer, customScalarAdapters, Integer.valueOf(value.getNumberOfViews()));
        writer.mo193593r0(AppsFlyerConstants.PRICE);
        c46496r0.toJson(writer, customScalarAdapters, value.getPrice());
        writer.mo193593r0("propertyName");
        c46496r0.toJson(writer, customScalarAdapters, value.getPropertyName());
        writer.mo193593r0("propertyId");
        c46496r0.toJson(writer, customScalarAdapters, value.getPropertyId());
        writer.mo193593r0("videoId");
        c46496r0.toJson(writer, customScalarAdapters, value.getVideoId());
        writer.mo193593r0("rating");
        C46463b.m146338b(C46463b.m146340d(C59917q0.f238197a, false, 1, null)).toJson(writer, customScalarAdapters, value.getRating());
        writer.mo193593r0("regionName");
        c46496r0.toJson(writer, customScalarAdapters, value.getRegionName());
        writer.mo193593r0("shortVideoUrl");
        interfaceC46460a.toJson(writer, customScalarAdapters, value.getShortVideoUrl());
        writer.mo193593r0("videoTitle");
        interfaceC46460a.toJson(writer, customScalarAdapters, value.getVideoTitle());
        writer.mo193593r0("clickAnalytics");
        C46463b.m146337a(C46463b.m146340d(C59902j.f238152a, false, 1, null)).toJson(writer, customScalarAdapters, value.m179091b());
        writer.mo193593r0("impressionAnalytics");
        C46463b.m146337a(C46463b.m146340d(C59926v.f238224a, false, 1, null)).toJson(writer, customScalarAdapters, value.m179094e());
        writer.mo193593r0("immersiveViewElement");
        C46463b.m146340d(C59924u.f238218a, false, 1, null).toJson(writer, customScalarAdapters, value.getImmersiveViewElement());
        writer.mo193593r0("interactionAnalyticsList");
        C46463b.m146338b(C46463b.m146337a(C46463b.m146339c(C59891d0.f238119a, true))).toJson(writer, customScalarAdapters, value.m179097h());
        writer.mo193593r0("impressionAnalyticsList");
        C46463b.m146338b(C46463b.m146337a(C46463b.m146339c(C59930x.f238234a, true))).toJson(writer, customScalarAdapters, value.m179095f());
        writer.mo193593r0("interactionAnalyticsV2");
        C46463b.m146338b(C46463b.m146339c(C59895f0.f238131a, true)).toJson(writer, customScalarAdapters, value.getInteractionAnalyticsV2());
        writer.mo193593r0("impressionAnalyticsV2");
        C46463b.m146338b(C46463b.m146339c(C59932z.f238240a, true)).toJson(writer, customScalarAdapters, value.getImpressionAnalyticsV2());
    }
}
