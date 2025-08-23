package a30;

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

/* compiled from: VideoAnalyticsPayloadImpl_ResponseAdapter.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, m122960d2 = {"La30/r0;", "Lma/a;", "La30/q0;", "<init>", "()V", "Lqa/f;", "reader", "Lma/c0;", "customScalarAdapters", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lqa/f;Lma/c0;)La30/q0;", "Lqa/g;", "writer", "value", "", "b", "(Lqa/g;Lma/c0;La30/q0;)V", "", "", "Ljava/util/List;", "getRESPONSE_NAMES", "()Ljava/util/List;", "RESPONSE_NAMES", "sponsored-content_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: a30.r0 */
/* loaded from: classes15.dex */
public final class C0188r0 implements InterfaceC46460a<VideoAnalyticsPayload> {

    /* renamed from: a */
    @NotNull
    public static final C0188r0 f874a = new C0188r0();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<String> RESPONSE_NAMES = C41063f.m123530q("videoBufferingAnalytics", "videoMuteAnalytics", "videoPauseAnalytics", "videoPlayAnalytics", "videoPresentedAnalytics", "videoProgressAnalytics", "videoUnmuteAnalytics");

    /* renamed from: c */
    public static final int f876c = 8;

    @Override // ma.InterfaceC46460a
    @NotNull
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public VideoAnalyticsPayload fromJson(@NotNull InterfaceC62144f reader, @NotNull C46466c0 customScalarAdapters) {
        Intrinsics.checkNotNullParameter(reader, "reader");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        String str = null;
        String str2 = null;
        String str3 = null;
        String str4 = null;
        String str5 = null;
        String str6 = null;
        String str7 = null;
        while (true) {
            switch (reader.selectName(RESPONSE_NAMES)) {
                case 0:
                    str = (String) C46463b.m146338b(C46463b.f186407a).fromJson(reader, customScalarAdapters);
                    break;
                case 1:
                    str2 = (String) C46463b.m146338b(C46463b.f186407a).fromJson(reader, customScalarAdapters);
                    break;
                case 2:
                    str3 = (String) C46463b.m146338b(C46463b.f186407a).fromJson(reader, customScalarAdapters);
                    break;
                case 3:
                    str4 = (String) C46463b.m146338b(C46463b.f186407a).fromJson(reader, customScalarAdapters);
                    break;
                case 4:
                    str5 = (String) C46463b.m146338b(C46463b.f186407a).fromJson(reader, customScalarAdapters);
                    break;
                case 5:
                    str6 = (String) C46463b.m146338b(C46463b.f186407a).fromJson(reader, customScalarAdapters);
                    break;
                case 6:
                    str7 = (String) C46463b.m146338b(C46463b.f186407a).fromJson(reader, customScalarAdapters);
                    break;
                default:
                    return new VideoAnalyticsPayload(str, str2, str3, str4, str5, str6, str7);
            }
        }
    }

    @Override // ma.InterfaceC46460a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public void toJson(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, @NotNull VideoAnalyticsPayload value) throws IOException {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        Intrinsics.checkNotNullParameter(value, "value");
        writer.mo193593r0("videoBufferingAnalytics");
        InterfaceC46460a<String> interfaceC46460a = C46463b.f186407a;
        C46463b.m146338b(interfaceC46460a).toJson(writer, customScalarAdapters, value.getVideoBufferingAnalytics());
        writer.mo193593r0("videoMuteAnalytics");
        C46463b.m146338b(interfaceC46460a).toJson(writer, customScalarAdapters, value.getVideoMuteAnalytics());
        writer.mo193593r0("videoPauseAnalytics");
        C46463b.m146338b(interfaceC46460a).toJson(writer, customScalarAdapters, value.getVideoPauseAnalytics());
        writer.mo193593r0("videoPlayAnalytics");
        C46463b.m146338b(interfaceC46460a).toJson(writer, customScalarAdapters, value.getVideoPlayAnalytics());
        writer.mo193593r0("videoPresentedAnalytics");
        C46463b.m146338b(interfaceC46460a).toJson(writer, customScalarAdapters, value.getVideoPresentedAnalytics());
        writer.mo193593r0("videoProgressAnalytics");
        C46463b.m146338b(interfaceC46460a).toJson(writer, customScalarAdapters, value.getVideoProgressAnalytics());
        writer.mo193593r0("videoUnmuteAnalytics");
        C46463b.m146338b(interfaceC46460a).toJson(writer, customScalarAdapters, value.getVideoUnmuteAnalytics());
    }
}
