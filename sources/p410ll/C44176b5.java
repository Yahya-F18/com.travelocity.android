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
import org.jetbrains.annotations.NotNull;
import p410ll.VideoFragment;
import qa.InterfaceC62144f;
import qa.InterfaceC62145g;

/* compiled from: VideoFragmentImpl_ResponseAdapter.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, m122960d2 = {"Lll/b5;", "Lma/a;", "Lll/r4;", "<init>", "()V", "Lqa/f;", "reader", "Lma/c0;", "customScalarAdapters", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lqa/f;Lma/c0;)Lll/r4;", "Lqa/g;", "writer", "value", "", "b", "(Lqa/g;Lma/c0;Lll/r4;)V", "", "", "Ljava/util/List;", "getRESPONSE_NAMES", "()Ljava/util/List;", "RESPONSE_NAMES", "engagement_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: ll.b5 */
/* loaded from: classes13.dex */
public final class C44176b5 implements InterfaceC46460a<VideoFragment> {

    /* renamed from: a */
    @NotNull
    public static final C44176b5 f177119a = new C44176b5();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<String> RESPONSE_NAMES = C41063f.m123530q("caption", "place", "regionId", "videoTypeBadge", "videoTypeIcon", "creator", "disclaimer", "video", "viewCount", "viewCountIcon", "carouselToFullPageLink");

    /* renamed from: c */
    public static final int f177121c = 8;

    @Override // ma.InterfaceC46460a
    @NotNull
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public VideoFragment fromJson(@NotNull InterfaceC62144f reader, @NotNull C46466c0 customScalarAdapters) throws IOException {
        Intrinsics.checkNotNullParameter(reader, "reader");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        String strFromJson = null;
        String strFromJson2 = null;
        String strFromJson3 = null;
        VideoFragment.VideoTypeBadge videoTypeBadge = null;
        VideoFragment.VideoTypeIcon videoTypeIcon = null;
        VideoFragment.Creator creator = null;
        String strFromJson4 = null;
        VideoFragment.Video video = null;
        String strFromJson5 = null;
        VideoFragment.ViewCountIcon viewCountIcon = null;
        VideoFragment.CarouselToFullPageLink carouselToFullPageLink = null;
        while (true) {
            switch (reader.selectName(RESPONSE_NAMES)) {
                case 0:
                    strFromJson = C46463b.f186415i.fromJson(reader, customScalarAdapters);
                    break;
                case 1:
                    strFromJson2 = C46463b.f186415i.fromJson(reader, customScalarAdapters);
                    break;
                case 2:
                    strFromJson3 = C46463b.f186407a.fromJson(reader, customScalarAdapters);
                    break;
                case 3:
                    videoTypeBadge = (VideoFragment.VideoTypeBadge) C46463b.m146338b(C46463b.m146340d(C44183c5.f177150a, false, 1, null)).fromJson(reader, customScalarAdapters);
                    break;
                case 4:
                    videoTypeIcon = (VideoFragment.VideoTypeIcon) C46463b.m146338b(C46463b.m146340d(C44190d5.f177172a, false, 1, null)).fromJson(reader, customScalarAdapters);
                    break;
                case 5:
                    creator = (VideoFragment.Creator) C46463b.m146338b(C46463b.m146340d(C44293u4.f177712a, false, 1, null)).fromJson(reader, customScalarAdapters);
                    break;
                case 6:
                    strFromJson4 = C46463b.f186415i.fromJson(reader, customScalarAdapters);
                    break;
                case 7:
                    video = (VideoFragment.Video) C46463b.m146340d(C44169a5.f177090a, false, 1, null).fromJson(reader, customScalarAdapters);
                    break;
                case 8:
                    strFromJson5 = C46463b.f186415i.fromJson(reader, customScalarAdapters);
                    break;
                case 9:
                    viewCountIcon = (VideoFragment.ViewCountIcon) C46463b.m146338b(C46463b.m146340d(C44197e5.f177193a, false, 1, null)).fromJson(reader, customScalarAdapters);
                    break;
                case 10:
                    carouselToFullPageLink = (VideoFragment.CarouselToFullPageLink) C46463b.m146338b(C46463b.m146339c(C44287t4.f177685a, true)).fromJson(reader, customScalarAdapters);
                    break;
                default:
                    if (strFromJson3 == null) {
                        C46471f.m146418a(reader, "regionId");
                        throw new KotlinNothingValueException();
                    }
                    if (video != null) {
                        return new VideoFragment(strFromJson, strFromJson2, strFromJson3, videoTypeBadge, videoTypeIcon, creator, strFromJson4, video, strFromJson5, viewCountIcon, carouselToFullPageLink);
                    }
                    C46471f.m146418a(reader, "video");
                    throw new KotlinNothingValueException();
            }
        }
    }

    @Override // ma.InterfaceC46460a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public void toJson(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, @NotNull VideoFragment value) throws IOException {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        Intrinsics.checkNotNullParameter(value, "value");
        writer.mo193593r0("caption");
        C46496r0<String> c46496r0 = C46463b.f186415i;
        c46496r0.toJson(writer, customScalarAdapters, value.getCaption());
        writer.mo193593r0("place");
        c46496r0.toJson(writer, customScalarAdapters, value.getPlace());
        writer.mo193593r0("regionId");
        C46463b.f186407a.toJson(writer, customScalarAdapters, value.getRegionId());
        writer.mo193593r0("videoTypeBadge");
        C46463b.m146338b(C46463b.m146340d(C44183c5.f177150a, false, 1, null)).toJson(writer, customScalarAdapters, value.getVideoTypeBadge());
        writer.mo193593r0("videoTypeIcon");
        C46463b.m146338b(C46463b.m146340d(C44190d5.f177172a, false, 1, null)).toJson(writer, customScalarAdapters, value.getVideoTypeIcon());
        writer.mo193593r0("creator");
        C46463b.m146338b(C46463b.m146340d(C44293u4.f177712a, false, 1, null)).toJson(writer, customScalarAdapters, value.getCreator());
        writer.mo193593r0("disclaimer");
        c46496r0.toJson(writer, customScalarAdapters, value.getDisclaimer());
        writer.mo193593r0("video");
        C46463b.m146340d(C44169a5.f177090a, false, 1, null).toJson(writer, customScalarAdapters, value.getVideo());
        writer.mo193593r0("viewCount");
        c46496r0.toJson(writer, customScalarAdapters, value.getViewCount());
        writer.mo193593r0("viewCountIcon");
        C46463b.m146338b(C46463b.m146340d(C44197e5.f177193a, false, 1, null)).toJson(writer, customScalarAdapters, value.getViewCountIcon());
        writer.mo193593r0("carouselToFullPageLink");
        C46463b.m146338b(C46463b.m146339c(C44287t4.f177685a, true)).toJson(writer, customScalarAdapters, value.getCarouselToFullPageLink());
    }
}
