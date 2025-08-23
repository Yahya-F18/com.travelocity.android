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
import ma.InterfaceC46460a;
import org.jetbrains.annotations.NotNull;
import p410ll.VideoFragment;
import qa.InterfaceC62144f;
import qa.InterfaceC62145g;

/* compiled from: VideoFragmentImpl_ResponseAdapter.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, m122960d2 = {"Lll/a5;", "Lma/a;", "Lll/r4$i;", "<init>", "()V", "Lqa/f;", "reader", "Lma/c0;", "customScalarAdapters", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lqa/f;Lma/c0;)Lll/r4$i;", "Lqa/g;", "writer", "value", "", "b", "(Lqa/g;Lma/c0;Lll/r4$i;)V", "", "", "Ljava/util/List;", "getRESPONSE_NAMES", "()Ljava/util/List;", "RESPONSE_NAMES", "engagement_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: ll.a5 */
/* loaded from: classes13.dex */
public final class C44169a5 implements InterfaceC46460a<VideoFragment.Video> {

    /* renamed from: a */
    @NotNull
    public static final C44169a5 f177090a = new C44169a5();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<String> RESPONSE_NAMES = C41063f.m123530q("description", "playPauseAnalytics", "thumbnail", "thumbnailClickAnalytics", "url");

    /* renamed from: c */
    public static final int f177092c = 8;

    @Override // ma.InterfaceC46460a
    @NotNull
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public VideoFragment.Video fromJson(@NotNull InterfaceC62144f reader, @NotNull C46466c0 customScalarAdapters) throws IOException {
        Intrinsics.checkNotNullParameter(reader, "reader");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        String strFromJson = null;
        VideoFragment.PlayPauseAnalytics playPauseAnalytics = null;
        VideoFragment.Thumbnail thumbnail = null;
        VideoFragment.ThumbnailClickAnalytics thumbnailClickAnalytics = null;
        VideoFragment.Url url = null;
        while (true) {
            int iSelectName = reader.selectName(RESPONSE_NAMES);
            if (iSelectName == 0) {
                strFromJson = C46463b.f186407a.fromJson(reader, customScalarAdapters);
            } else if (iSelectName == 1) {
                playPauseAnalytics = (VideoFragment.PlayPauseAnalytics) C46463b.m146338b(C46463b.m146339c(C44305w4.f177760a, true)).fromJson(reader, customScalarAdapters);
            } else if (iSelectName == 2) {
                thumbnail = (VideoFragment.Thumbnail) C46463b.m146338b(C46463b.m146340d(C44311x4.f177786a, false, 1, null)).fromJson(reader, customScalarAdapters);
            } else if (iSelectName == 3) {
                thumbnailClickAnalytics = (VideoFragment.ThumbnailClickAnalytics) C46463b.m146338b(C46463b.m146339c(C44317y4.f177804a, true)).fromJson(reader, customScalarAdapters);
            } else {
                if (iSelectName != 4) {
                    break;
                }
                url = (VideoFragment.Url) C46463b.m146340d(C44323z4.f177822a, false, 1, null).fromJson(reader, customScalarAdapters);
            }
        }
        if (strFromJson == null) {
            C46471f.m146418a(reader, "description");
            throw new KotlinNothingValueException();
        }
        if (url != null) {
            return new VideoFragment.Video(strFromJson, playPauseAnalytics, thumbnail, thumbnailClickAnalytics, url);
        }
        C46471f.m146418a(reader, "url");
        throw new KotlinNothingValueException();
    }

    @Override // ma.InterfaceC46460a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public void toJson(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, @NotNull VideoFragment.Video value) throws IOException {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        Intrinsics.checkNotNullParameter(value, "value");
        writer.mo193593r0("description");
        C46463b.f186407a.toJson(writer, customScalarAdapters, value.getDescription());
        writer.mo193593r0("playPauseAnalytics");
        C46463b.m146338b(C46463b.m146339c(C44305w4.f177760a, true)).toJson(writer, customScalarAdapters, value.getPlayPauseAnalytics());
        writer.mo193593r0("thumbnail");
        C46463b.m146338b(C46463b.m146340d(C44311x4.f177786a, false, 1, null)).toJson(writer, customScalarAdapters, value.getThumbnail());
        writer.mo193593r0("thumbnailClickAnalytics");
        C46463b.m146338b(C46463b.m146339c(C44317y4.f177804a, true)).toJson(writer, customScalarAdapters, value.getThumbnailClickAnalytics());
        writer.mo193593r0("url");
        C46463b.m146340d(C44323z4.f177822a, false, 1, null).toJson(writer, customScalarAdapters, value.getUrl());
    }
}
