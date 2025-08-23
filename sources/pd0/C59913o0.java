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
import ma.InterfaceC46460a;
import md0.hz2;
import nd0.C54557pp;
import od0.VideoExperienceCarousalQuery;
import org.jetbrains.annotations.NotNull;
import qa.InterfaceC62144f;
import qa.InterfaceC62145g;

/* compiled from: VideoExperienceCarousalQuery_ResponseAdapter.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, m122960d2 = {"Lpd0/o0;", "Lma/a;", "Lod0/a$p0;", "<init>", "()V", "Lqa/f;", "reader", "Lma/c0;", "customScalarAdapters", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lqa/f;Lma/c0;)Lod0/a$p0;", "Lqa/g;", "writer", "value", "", "b", "(Lqa/g;Lma/c0;Lod0/a$p0;)V", "", "", "Ljava/util/List;", "getRESPONSE_NAMES", "()Ljava/util/List;", "RESPONSE_NAMES", "one-graph-experience_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: pd0.o0 */
/* loaded from: classes17.dex */
public final class C59913o0 implements InterfaceC46460a<VideoExperienceCarousalQuery.ProgressionBar> {

    /* renamed from: a */
    @NotNull
    public static final C59913o0 f238185a = new C59913o0();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<String> RESPONSE_NAMES = C41063f.m123530q("interactionAnalytics", Constants.HOTEL_FILTER_ACCESSIBILITY, "action", "button", "deeplink");

    /* renamed from: c */
    public static final int f238187c = 8;

    @Override // ma.InterfaceC46460a
    @NotNull
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public VideoExperienceCarousalQuery.ProgressionBar fromJson(@NotNull InterfaceC62144f reader, @NotNull C46466c0 customScalarAdapters) throws IOException {
        Intrinsics.checkNotNullParameter(reader, "reader");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        VideoExperienceCarousalQuery.InteractionAnalytics1 interactionAnalytics1 = null;
        String strFromJson = null;
        hz2 hz2VarFromJson = null;
        VideoExperienceCarousalQuery.Button button = null;
        VideoExperienceCarousalQuery.Deeplink deeplink = null;
        while (true) {
            int iSelectName = reader.selectName(RESPONSE_NAMES);
            if (iSelectName == 0) {
                interactionAnalytics1 = (VideoExperienceCarousalQuery.InteractionAnalytics1) C46463b.m146338b(C46463b.m146339c(C59887b0.f238107a, true)).fromJson(reader, customScalarAdapters);
            } else if (iSelectName == 1) {
                strFromJson = C46463b.f186407a.fromJson(reader, customScalarAdapters);
            } else if (iSelectName == 2) {
                hz2VarFromJson = C54557pp.f216957a.fromJson(reader, customScalarAdapters);
            } else if (iSelectName == 3) {
                button = (VideoExperienceCarousalQuery.Button) C46463b.m146340d(C59898h.f238140a, false, 1, null).fromJson(reader, customScalarAdapters);
            } else {
                if (iSelectName != 4) {
                    break;
                }
                deeplink = (VideoExperienceCarousalQuery.Deeplink) C46463b.m146338b(C46463b.m146340d(C59910n.f238176a, false, 1, null)).fromJson(reader, customScalarAdapters);
            }
        }
        if (strFromJson == null) {
            C46471f.m146418a(reader, Constants.HOTEL_FILTER_ACCESSIBILITY);
            throw new KotlinNothingValueException();
        }
        if (hz2VarFromJson == null) {
            C46471f.m146418a(reader, "action");
            throw new KotlinNothingValueException();
        }
        if (button != null) {
            return new VideoExperienceCarousalQuery.ProgressionBar(interactionAnalytics1, strFromJson, hz2VarFromJson, button, deeplink);
        }
        C46471f.m146418a(reader, "button");
        throw new KotlinNothingValueException();
    }

    @Override // ma.InterfaceC46460a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public void toJson(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, @NotNull VideoExperienceCarousalQuery.ProgressionBar value) throws IOException {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        Intrinsics.checkNotNullParameter(value, "value");
        writer.mo193593r0("interactionAnalytics");
        C46463b.m146338b(C46463b.m146339c(C59887b0.f238107a, true)).toJson(writer, customScalarAdapters, value.getInteractionAnalytics());
        writer.mo193593r0(Constants.HOTEL_FILTER_ACCESSIBILITY);
        C46463b.f186407a.toJson(writer, customScalarAdapters, value.getAccessibility());
        writer.mo193593r0("action");
        C54557pp.f216957a.toJson(writer, customScalarAdapters, value.getAction());
        writer.mo193593r0("button");
        C46463b.m146340d(C59898h.f238140a, false, 1, null).toJson(writer, customScalarAdapters, value.getButton());
        writer.mo193593r0("deeplink");
        C46463b.m146338b(C46463b.m146340d(C59910n.f238176a, false, 1, null)).toJson(writer, customScalarAdapters, value.getDeeplink());
    }
}
