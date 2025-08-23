package pd0;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys;
import java.io.IOException;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.C41063f;
import kotlin.jvm.internal.Intrinsics;
import ma.C46463b;
import ma.C46466c0;
import ma.C46496r0;
import ma.InterfaceC46460a;
import md0.fn1;
import nd0.C54512oh;
import od0.VideoExperienceCarousalQuery;
import org.jetbrains.annotations.NotNull;
import qa.InterfaceC62144f;
import qa.InterfaceC62145g;

/* compiled from: VideoExperienceCarousalQuery_ResponseAdapter.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, m122960d2 = {"Lpd0/s;", "Lma/a;", "Lod0/a$t;", "<init>", "()V", "Lqa/f;", "reader", "Lma/c0;", "customScalarAdapters", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lqa/f;Lma/c0;)Lod0/a$t;", "Lqa/g;", "writer", "value", "", "b", "(Lqa/g;Lma/c0;Lod0/a$t;)V", "", "", "Ljava/util/List;", "getRESPONSE_NAMES", "()Ljava/util/List;", "RESPONSE_NAMES", "one-graph-experience_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: pd0.s */
/* loaded from: classes17.dex */
public final class C59920s implements InterfaceC46460a<VideoExperienceCarousalQuery.ImmersiveView> {

    /* renamed from: a */
    @NotNull
    public static final C59920s f238206a = new C59920s();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<String> RESPONSE_NAMES = C41063f.m123530q("autoPlayEnabled", "brandLogo", OTUXParamsKeys.OT_UX_HEIGHT, "helperScreenText", "helperScreenUrl", "navigationType", OTUXParamsKeys.OT_UX_WIDTH);

    /* renamed from: c */
    public static final int f238208c = 8;

    @Override // ma.InterfaceC46460a
    @NotNull
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public VideoExperienceCarousalQuery.ImmersiveView fromJson(@NotNull InterfaceC62144f reader, @NotNull C46466c0 customScalarAdapters) {
        Intrinsics.checkNotNullParameter(reader, "reader");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        Boolean boolFromJson = null;
        VideoExperienceCarousalQuery.BrandLogo brandLogo = null;
        Integer numFromJson = null;
        String strFromJson = null;
        String str = null;
        fn1 fn1Var = null;
        Integer numFromJson2 = null;
        while (true) {
            switch (reader.selectName(RESPONSE_NAMES)) {
                case 0:
                    boolFromJson = C46463b.f186418l.fromJson(reader, customScalarAdapters);
                    break;
                case 1:
                    brandLogo = (VideoExperienceCarousalQuery.BrandLogo) C46463b.m146338b(C46463b.m146340d(C59896g.f238134a, false, 1, null)).fromJson(reader, customScalarAdapters);
                    break;
                case 2:
                    numFromJson = C46463b.f186417k.fromJson(reader, customScalarAdapters);
                    break;
                case 3:
                    strFromJson = C46463b.f186415i.fromJson(reader, customScalarAdapters);
                    break;
                case 4:
                    str = (String) C46463b.m146338b(C46463b.f186407a).fromJson(reader, customScalarAdapters);
                    break;
                case 5:
                    fn1Var = (fn1) C46463b.m146338b(C54512oh.f216912a).fromJson(reader, customScalarAdapters);
                    break;
                case 6:
                    numFromJson2 = C46463b.f186417k.fromJson(reader, customScalarAdapters);
                    break;
                default:
                    return new VideoExperienceCarousalQuery.ImmersiveView(boolFromJson, brandLogo, numFromJson, strFromJson, str, fn1Var, numFromJson2);
            }
        }
    }

    @Override // ma.InterfaceC46460a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public void toJson(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, @NotNull VideoExperienceCarousalQuery.ImmersiveView value) throws IOException {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        Intrinsics.checkNotNullParameter(value, "value");
        writer.mo193593r0("autoPlayEnabled");
        C46463b.f186418l.toJson(writer, customScalarAdapters, value.getAutoPlayEnabled());
        writer.mo193593r0("brandLogo");
        C46463b.m146338b(C46463b.m146340d(C59896g.f238134a, false, 1, null)).toJson(writer, customScalarAdapters, value.getBrandLogo());
        writer.mo193593r0(OTUXParamsKeys.OT_UX_HEIGHT);
        C46496r0<Integer> c46496r0 = C46463b.f186417k;
        c46496r0.toJson(writer, customScalarAdapters, value.getHeight());
        writer.mo193593r0("helperScreenText");
        C46463b.f186415i.toJson(writer, customScalarAdapters, value.getHelperScreenText());
        writer.mo193593r0("helperScreenUrl");
        C46463b.m146338b(C46463b.f186407a).toJson(writer, customScalarAdapters, value.getHelperScreenUrl());
        writer.mo193593r0("navigationType");
        C46463b.m146338b(C54512oh.f216912a).toJson(writer, customScalarAdapters, value.getNavigationType());
        writer.mo193593r0(OTUXParamsKeys.OT_UX_WIDTH);
        c46496r0.toJson(writer, customScalarAdapters, value.getWidth());
    }
}
