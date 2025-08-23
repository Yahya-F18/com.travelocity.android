package pd0;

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
import od0.VideoExperienceCarousalQuery;
import org.jetbrains.annotations.NotNull;
import qa.InterfaceC62144f;
import qa.InterfaceC62145g;

/* compiled from: VideoExperienceCarousalQuery_ResponseAdapter.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, m122960d2 = {"Lpd0/t;", "Lma/a;", "Lod0/a$u;", "<init>", "()V", "Lqa/f;", "reader", "Lma/c0;", "customScalarAdapters", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lqa/f;Lma/c0;)Lod0/a$u;", "Lqa/g;", "writer", "value", "", "b", "(Lqa/g;Lma/c0;Lod0/a$u;)V", "", "", "Ljava/util/List;", "getRESPONSE_NAMES", "()Ljava/util/List;", "RESPONSE_NAMES", "one-graph-experience_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: pd0.t */
/* loaded from: classes17.dex */
public final class C59922t implements InterfaceC46460a<VideoExperienceCarousalQuery.ImmersiveViewControls> {

    /* renamed from: a */
    @NotNull
    public static final C59922t f238212a = new C59922t();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<String> RESPONSE_NAMES = C41063f.m123530q("closeAccessibility", "helperScreenControls", "moreOptionControls", "pagingControls", "videoControls");

    /* renamed from: c */
    public static final int f238214c = 8;

    @Override // ma.InterfaceC46460a
    @NotNull
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public VideoExperienceCarousalQuery.ImmersiveViewControls fromJson(@NotNull InterfaceC62144f reader, @NotNull C46466c0 customScalarAdapters) throws IOException {
        Intrinsics.checkNotNullParameter(reader, "reader");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        String strFromJson = null;
        VideoExperienceCarousalQuery.HelperScreenControls helperScreenControls = null;
        VideoExperienceCarousalQuery.MoreOptionControls moreOptionControls = null;
        VideoExperienceCarousalQuery.PagingControls pagingControls = null;
        VideoExperienceCarousalQuery.VideoControls videoControls = null;
        while (true) {
            int iSelectName = reader.selectName(RESPONSE_NAMES);
            if (iSelectName == 0) {
                strFromJson = C46463b.f186415i.fromJson(reader, customScalarAdapters);
            } else if (iSelectName == 1) {
                helperScreenControls = (VideoExperienceCarousalQuery.HelperScreenControls) C46463b.m146340d(C59912o.f238182a, false, 1, null).fromJson(reader, customScalarAdapters);
            } else if (iSelectName == 2) {
                moreOptionControls = (VideoExperienceCarousalQuery.MoreOptionControls) C46463b.m146340d(C59901i0.f238149a, false, 1, null).fromJson(reader, customScalarAdapters);
            } else if (iSelectName == 3) {
                pagingControls = (VideoExperienceCarousalQuery.PagingControls) C46463b.m146340d(C59905k0.f238161a, false, 1, null).fromJson(reader, customScalarAdapters);
            } else {
                if (iSelectName != 4) {
                    break;
                }
                videoControls = (VideoExperienceCarousalQuery.VideoControls) C46463b.m146340d(C59921s0.f238209a, false, 1, null).fromJson(reader, customScalarAdapters);
            }
        }
        if (helperScreenControls == null) {
            C46471f.m146418a(reader, "helperScreenControls");
            throw new KotlinNothingValueException();
        }
        if (moreOptionControls == null) {
            C46471f.m146418a(reader, "moreOptionControls");
            throw new KotlinNothingValueException();
        }
        if (pagingControls == null) {
            C46471f.m146418a(reader, "pagingControls");
            throw new KotlinNothingValueException();
        }
        if (videoControls != null) {
            return new VideoExperienceCarousalQuery.ImmersiveViewControls(strFromJson, helperScreenControls, moreOptionControls, pagingControls, videoControls);
        }
        C46471f.m146418a(reader, "videoControls");
        throw new KotlinNothingValueException();
    }

    @Override // ma.InterfaceC46460a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public void toJson(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, @NotNull VideoExperienceCarousalQuery.ImmersiveViewControls value) throws IOException {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        Intrinsics.checkNotNullParameter(value, "value");
        writer.mo193593r0("closeAccessibility");
        C46463b.f186415i.toJson(writer, customScalarAdapters, value.getCloseAccessibility());
        writer.mo193593r0("helperScreenControls");
        C46463b.m146340d(C59912o.f238182a, false, 1, null).toJson(writer, customScalarAdapters, value.getHelperScreenControls());
        writer.mo193593r0("moreOptionControls");
        C46463b.m146340d(C59901i0.f238149a, false, 1, null).toJson(writer, customScalarAdapters, value.getMoreOptionControls());
        writer.mo193593r0("pagingControls");
        C46463b.m146340d(C59905k0.f238161a, false, 1, null).toJson(writer, customScalarAdapters, value.getPagingControls());
        writer.mo193593r0("videoControls");
        C46463b.m146340d(C59921s0.f238209a, false, 1, null).toJson(writer, customScalarAdapters, value.getVideoControls());
    }
}
