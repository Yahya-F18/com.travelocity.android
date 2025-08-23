package pd0;

import com.expedia.bookings.utils.Constants;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.io.IOException;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.C41063f;
import kotlin.jvm.internal.Intrinsics;
import ma.C46463b;
import ma.C46466c0;
import ma.C46496r0;
import ma.InterfaceC46460a;
import od0.VideoExperienceCarousalQuery;
import org.jetbrains.annotations.NotNull;
import qa.InterfaceC62144f;
import qa.InterfaceC62145g;

/* compiled from: VideoExperienceCarousalQuery_ResponseAdapter.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, m122960d2 = {"Lpd0/u;", "Lma/a;", "Lod0/a$v;", "<init>", "()V", "Lqa/f;", "reader", "Lma/c0;", "customScalarAdapters", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lqa/f;Lma/c0;)Lod0/a$v;", "Lqa/g;", "writer", "value", "", "b", "(Lqa/g;Lma/c0;Lod0/a$v;)V", "", "", "Ljava/util/List;", "getRESPONSE_NAMES", "()Ljava/util/List;", "RESPONSE_NAMES", "one-graph-experience_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: pd0.u */
/* loaded from: classes17.dex */
public final class C59924u implements InterfaceC46460a<VideoExperienceCarousalQuery.ImmersiveViewElement> {

    /* renamed from: a */
    @NotNull
    public static final C59924u f238218a = new C59924u();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<String> RESPONSE_NAMES = C41063f.m123530q("contentOverlayAccessibility", Constants.HOTEL_FILTER_ACCESSIBILITY, "actionAccessibility", "affiliateProfile", "immersiveViewControls", "postSummary", "progressionBar");

    /* renamed from: c */
    public static final int f238220c = 8;

    @Override // ma.InterfaceC46460a
    @NotNull
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public VideoExperienceCarousalQuery.ImmersiveViewElement fromJson(@NotNull InterfaceC62144f reader, @NotNull C46466c0 customScalarAdapters) {
        Intrinsics.checkNotNullParameter(reader, "reader");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        String strFromJson = null;
        String strFromJson2 = null;
        String strFromJson3 = null;
        VideoExperienceCarousalQuery.AffiliateProfile affiliateProfile = null;
        VideoExperienceCarousalQuery.ImmersiveViewControls immersiveViewControls = null;
        VideoExperienceCarousalQuery.PostSummary postSummary = null;
        VideoExperienceCarousalQuery.ProgressionBar progressionBar = null;
        while (true) {
            switch (reader.selectName(RESPONSE_NAMES)) {
                case 0:
                    strFromJson = C46463b.f186415i.fromJson(reader, customScalarAdapters);
                    break;
                case 1:
                    strFromJson2 = C46463b.f186415i.fromJson(reader, customScalarAdapters);
                    break;
                case 2:
                    strFromJson3 = C46463b.f186415i.fromJson(reader, customScalarAdapters);
                    break;
                case 3:
                    affiliateProfile = (VideoExperienceCarousalQuery.AffiliateProfile) C46463b.m146338b(C46463b.m146340d(C59884a.f238098a, false, 1, null)).fromJson(reader, customScalarAdapters);
                    break;
                case 4:
                    immersiveViewControls = (VideoExperienceCarousalQuery.ImmersiveViewControls) C46463b.m146338b(C46463b.m146340d(C59922t.f238212a, false, 1, null)).fromJson(reader, customScalarAdapters);
                    break;
                case 5:
                    postSummary = (VideoExperienceCarousalQuery.PostSummary) C46463b.m146338b(C46463b.m146340d(C59907l0.f238167a, false, 1, null)).fromJson(reader, customScalarAdapters);
                    break;
                case 6:
                    progressionBar = (VideoExperienceCarousalQuery.ProgressionBar) C46463b.m146338b(C46463b.m146340d(C59913o0.f238185a, false, 1, null)).fromJson(reader, customScalarAdapters);
                    break;
                default:
                    return new VideoExperienceCarousalQuery.ImmersiveViewElement(strFromJson, strFromJson2, strFromJson3, affiliateProfile, immersiveViewControls, postSummary, progressionBar);
            }
        }
    }

    @Override // ma.InterfaceC46460a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public void toJson(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, @NotNull VideoExperienceCarousalQuery.ImmersiveViewElement value) throws IOException {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        Intrinsics.checkNotNullParameter(value, "value");
        writer.mo193593r0("contentOverlayAccessibility");
        C46496r0<String> c46496r0 = C46463b.f186415i;
        c46496r0.toJson(writer, customScalarAdapters, value.getContentOverlayAccessibility());
        writer.mo193593r0(Constants.HOTEL_FILTER_ACCESSIBILITY);
        c46496r0.toJson(writer, customScalarAdapters, value.getAccessibility());
        writer.mo193593r0("actionAccessibility");
        c46496r0.toJson(writer, customScalarAdapters, value.getActionAccessibility());
        writer.mo193593r0("affiliateProfile");
        C46463b.m146338b(C46463b.m146340d(C59884a.f238098a, false, 1, null)).toJson(writer, customScalarAdapters, value.getAffiliateProfile());
        writer.mo193593r0("immersiveViewControls");
        C46463b.m146338b(C46463b.m146340d(C59922t.f238212a, false, 1, null)).toJson(writer, customScalarAdapters, value.getImmersiveViewControls());
        writer.mo193593r0("postSummary");
        C46463b.m146338b(C46463b.m146340d(C59907l0.f238167a, false, 1, null)).toJson(writer, customScalarAdapters, value.getPostSummary());
        writer.mo193593r0("progressionBar");
        C46463b.m146338b(C46463b.m146340d(C59913o0.f238185a, false, 1, null)).toJson(writer, customScalarAdapters, value.getProgressionBar());
    }
}
