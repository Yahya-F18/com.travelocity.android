package a30;

import a30.SponsoredContentVideoAnalytics;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.io.IOException;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.C41063f;
import kotlin.jvm.internal.Intrinsics;
import ma.C46463b;
import ma.C46466c0;
import ma.InterfaceC46460a;
import org.jetbrains.annotations.NotNull;
import qa.InterfaceC62144f;
import qa.InterfaceC62145g;

/* compiled from: SponsoredContentVideoAnalyticsImpl_ResponseAdapter.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, m122960d2 = {"La30/r;", "Lma/a;", "La30/i;", "<init>", "()V", "Lqa/f;", "reader", "Lma/c0;", "customScalarAdapters", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lqa/f;Lma/c0;)La30/i;", "Lqa/g;", "writer", "value", "", "b", "(Lqa/g;Lma/c0;La30/i;)V", "", "", "Ljava/util/List;", "getRESPONSE_NAMES", "()Ljava/util/List;", "RESPONSE_NAMES", "sponsored-content_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: a30.r */
/* loaded from: classes15.dex */
public final class C0187r implements InterfaceC46460a<SponsoredContentVideoAnalytics> {

    /* renamed from: a */
    @NotNull
    public static final C0187r f871a = new C0187r();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<String> RESPONSE_NAMES = C41063f.m123530q("closeAnalytics", "firstQuartileAnalytics", "midpointAnalytics", "thirdQuartileAnalytics", "videoCompleteAnalytics", "videoBufferingAnalytics", "pauseAnalytics", "resumeAnalytics", "muteAnalytics", "unmuteAnalytics", "viewAnalytics", "previewClickAnalytics", "orientationChangeAnalytics");

    /* renamed from: c */
    public static final int f873c = 8;

    @Override // ma.InterfaceC46460a
    @NotNull
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public SponsoredContentVideoAnalytics fromJson(@NotNull InterfaceC62144f reader, @NotNull C46466c0 customScalarAdapters) {
        Intrinsics.checkNotNullParameter(reader, "reader");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        SponsoredContentVideoAnalytics.CloseAnalytics closeAnalytics = null;
        SponsoredContentVideoAnalytics.FirstQuartileAnalytics firstQuartileAnalytics = null;
        SponsoredContentVideoAnalytics.MidpointAnalytics midpointAnalytics = null;
        SponsoredContentVideoAnalytics.ThirdQuartileAnalytics thirdQuartileAnalytics = null;
        SponsoredContentVideoAnalytics.VideoCompleteAnalytics videoCompleteAnalytics = null;
        SponsoredContentVideoAnalytics.VideoBufferingAnalytics videoBufferingAnalytics = null;
        SponsoredContentVideoAnalytics.PauseAnalytics pauseAnalytics = null;
        SponsoredContentVideoAnalytics.ResumeAnalytics resumeAnalytics = null;
        SponsoredContentVideoAnalytics.MuteAnalytics muteAnalytics = null;
        SponsoredContentVideoAnalytics.UnmuteAnalytics unmuteAnalytics = null;
        SponsoredContentVideoAnalytics.ViewAnalytics viewAnalytics = null;
        SponsoredContentVideoAnalytics.PreviewClickAnalytics previewClickAnalytics = null;
        SponsoredContentVideoAnalytics.OrientationChangeAnalytics orientationChangeAnalytics = null;
        while (true) {
            switch (reader.selectName(RESPONSE_NAMES)) {
                case 0:
                    closeAnalytics = (SponsoredContentVideoAnalytics.CloseAnalytics) C46463b.m146338b(C46463b.m146339c(C0171j.f819a, true)).fromJson(reader, customScalarAdapters);
                    break;
                case 1:
                    firstQuartileAnalytics = (SponsoredContentVideoAnalytics.FirstQuartileAnalytics) C46463b.m146338b(C46463b.m146339c(C0173k.f825a, true)).fromJson(reader, customScalarAdapters);
                    break;
                case 2:
                    midpointAnalytics = (SponsoredContentVideoAnalytics.MidpointAnalytics) C46463b.m146338b(C46463b.m146339c(C0175l.f831a, true)).fromJson(reader, customScalarAdapters);
                    break;
                case 3:
                    thirdQuartileAnalytics = (SponsoredContentVideoAnalytics.ThirdQuartileAnalytics) C46463b.m146338b(C46463b.m146339c(C0189s.f877a, true)).fromJson(reader, customScalarAdapters);
                    break;
                case 4:
                    videoCompleteAnalytics = (SponsoredContentVideoAnalytics.VideoCompleteAnalytics) C46463b.m146338b(C46463b.m146339c(C0195v.f898a, true)).fromJson(reader, customScalarAdapters);
                    break;
                case 5:
                    videoBufferingAnalytics = (SponsoredContentVideoAnalytics.VideoBufferingAnalytics) C46463b.m146338b(C46463b.m146339c(C0193u.f892a, true)).fromJson(reader, customScalarAdapters);
                    break;
                case 6:
                    pauseAnalytics = (SponsoredContentVideoAnalytics.PauseAnalytics) C46463b.m146338b(C46463b.m146339c(C0181o.f849a, true)).fromJson(reader, customScalarAdapters);
                    break;
                case 7:
                    resumeAnalytics = (SponsoredContentVideoAnalytics.ResumeAnalytics) C46463b.m146338b(C46463b.m146339c(C0185q.f861a, true)).fromJson(reader, customScalarAdapters);
                    break;
                case 8:
                    muteAnalytics = (SponsoredContentVideoAnalytics.MuteAnalytics) C46463b.m146338b(C46463b.m146339c(C0177m.f837a, true)).fromJson(reader, customScalarAdapters);
                    break;
                case 9:
                    unmuteAnalytics = (SponsoredContentVideoAnalytics.UnmuteAnalytics) C46463b.m146338b(C46463b.m146339c(C0191t.f886a, true)).fromJson(reader, customScalarAdapters);
                    break;
                case 10:
                    viewAnalytics = (SponsoredContentVideoAnalytics.ViewAnalytics) C46463b.m146338b(C46463b.m146339c(C0197w.f904a, true)).fromJson(reader, customScalarAdapters);
                    break;
                case 11:
                    previewClickAnalytics = (SponsoredContentVideoAnalytics.PreviewClickAnalytics) C46463b.m146338b(C46463b.m146339c(C0183p.f855a, true)).fromJson(reader, customScalarAdapters);
                    break;
                case 12:
                    orientationChangeAnalytics = (SponsoredContentVideoAnalytics.OrientationChangeAnalytics) C46463b.m146338b(C46463b.m146339c(C0179n.f843a, true)).fromJson(reader, customScalarAdapters);
                    break;
                default:
                    return new SponsoredContentVideoAnalytics(closeAnalytics, firstQuartileAnalytics, midpointAnalytics, thirdQuartileAnalytics, videoCompleteAnalytics, videoBufferingAnalytics, pauseAnalytics, resumeAnalytics, muteAnalytics, unmuteAnalytics, viewAnalytics, previewClickAnalytics, orientationChangeAnalytics);
            }
        }
    }

    @Override // ma.InterfaceC46460a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public void toJson(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, @NotNull SponsoredContentVideoAnalytics value) throws IOException {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        Intrinsics.checkNotNullParameter(value, "value");
        writer.mo193593r0("closeAnalytics");
        C46463b.m146338b(C46463b.m146339c(C0171j.f819a, true)).toJson(writer, customScalarAdapters, value.getCloseAnalytics());
        writer.mo193593r0("firstQuartileAnalytics");
        C46463b.m146338b(C46463b.m146339c(C0173k.f825a, true)).toJson(writer, customScalarAdapters, value.getFirstQuartileAnalytics());
        writer.mo193593r0("midpointAnalytics");
        C46463b.m146338b(C46463b.m146339c(C0175l.f831a, true)).toJson(writer, customScalarAdapters, value.getMidpointAnalytics());
        writer.mo193593r0("thirdQuartileAnalytics");
        C46463b.m146338b(C46463b.m146339c(C0189s.f877a, true)).toJson(writer, customScalarAdapters, value.getThirdQuartileAnalytics());
        writer.mo193593r0("videoCompleteAnalytics");
        C46463b.m146338b(C46463b.m146339c(C0195v.f898a, true)).toJson(writer, customScalarAdapters, value.getVideoCompleteAnalytics());
        writer.mo193593r0("videoBufferingAnalytics");
        C46463b.m146338b(C46463b.m146339c(C0193u.f892a, true)).toJson(writer, customScalarAdapters, value.getVideoBufferingAnalytics());
        writer.mo193593r0("pauseAnalytics");
        C46463b.m146338b(C46463b.m146339c(C0181o.f849a, true)).toJson(writer, customScalarAdapters, value.getPauseAnalytics());
        writer.mo193593r0("resumeAnalytics");
        C46463b.m146338b(C46463b.m146339c(C0185q.f861a, true)).toJson(writer, customScalarAdapters, value.getResumeAnalytics());
        writer.mo193593r0("muteAnalytics");
        C46463b.m146338b(C46463b.m146339c(C0177m.f837a, true)).toJson(writer, customScalarAdapters, value.getMuteAnalytics());
        writer.mo193593r0("unmuteAnalytics");
        C46463b.m146338b(C46463b.m146339c(C0191t.f886a, true)).toJson(writer, customScalarAdapters, value.getUnmuteAnalytics());
        writer.mo193593r0("viewAnalytics");
        C46463b.m146338b(C46463b.m146339c(C0197w.f904a, true)).toJson(writer, customScalarAdapters, value.getViewAnalytics());
        writer.mo193593r0("previewClickAnalytics");
        C46463b.m146338b(C46463b.m146339c(C0183p.f855a, true)).toJson(writer, customScalarAdapters, value.getPreviewClickAnalytics());
        writer.mo193593r0("orientationChangeAnalytics");
        C46463b.m146338b(C46463b.m146339c(C0179n.f843a, true)).toJson(writer, customScalarAdapters, value.getOrientationChangeAnalytics());
    }
}
