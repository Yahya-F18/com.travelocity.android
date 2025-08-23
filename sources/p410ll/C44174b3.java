package p410ll;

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
import org.jetbrains.annotations.NotNull;
import p410ll.SweepstakesDashboardResponse;
import qa.InterfaceC62144f;
import qa.InterfaceC62145g;

/* compiled from: SweepstakesDashboardResponseImpl_ResponseAdapter.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, m122960d2 = {"Lll/b3;", "Lma/a;", "Lll/m2$o;", "<init>", "()V", "Lqa/f;", "reader", "Lma/c0;", "customScalarAdapters", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lqa/f;Lma/c0;)Lll/m2$o;", "Lqa/g;", "writer", "value", "", "b", "(Lqa/g;Lma/c0;Lll/m2$o;)V", "", "", "Ljava/util/List;", "getRESPONSE_NAMES", "()Ljava/util/List;", "RESPONSE_NAMES", "engagement_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: ll.b3 */
/* loaded from: classes13.dex */
public final class C44174b3 implements InterfaceC46460a<SweepstakesDashboardResponse.HeaderSection> {

    /* renamed from: a */
    @NotNull
    public static final C44174b3 f177113a = new C44174b3();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<String> RESPONSE_NAMES = C41063f.m123530q("navigation", "iconLogo", "backgroundImageUrl", "name", "heading", "link", "date", "progressBar");

    /* renamed from: c */
    public static final int f177115c = 8;

    @Override // ma.InterfaceC46460a
    @NotNull
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public SweepstakesDashboardResponse.HeaderSection fromJson(@NotNull InterfaceC62144f reader, @NotNull C46466c0 customScalarAdapters) {
        Intrinsics.checkNotNullParameter(reader, "reader");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        SweepstakesDashboardResponse.Navigation navigation = null;
        SweepstakesDashboardResponse.IconLogo iconLogo = null;
        SweepstakesDashboardResponse.BackgroundImageUrl backgroundImageUrl = null;
        String strFromJson = null;
        String strFromJson2 = null;
        SweepstakesDashboardResponse.Link link = null;
        String strFromJson3 = null;
        SweepstakesDashboardResponse.ProgressBar progressBar = null;
        while (true) {
            switch (reader.selectName(RESPONSE_NAMES)) {
                case 0:
                    navigation = (SweepstakesDashboardResponse.Navigation) C46463b.m146338b(C46463b.m146339c(C44220i3.f177313a, true)).fromJson(reader, customScalarAdapters);
                    break;
                case 1:
                    iconLogo = (SweepstakesDashboardResponse.IconLogo) C46463b.m146338b(C46463b.m146339c(C44195e3.f177187a, true)).fromJson(reader, customScalarAdapters);
                    break;
                case 2:
                    backgroundImageUrl = (SweepstakesDashboardResponse.BackgroundImageUrl) C46463b.m146338b(C46463b.m146339c(C44273r2.f177591a, true)).fromJson(reader, customScalarAdapters);
                    break;
                case 3:
                    strFromJson = C46463b.f186415i.fromJson(reader, customScalarAdapters);
                    break;
                case 4:
                    strFromJson2 = C46463b.f186415i.fromJson(reader, customScalarAdapters);
                    break;
                case 5:
                    link = (SweepstakesDashboardResponse.Link) C46463b.m146338b(C46463b.m146340d(C44208g3.f177245a, false, 1, null)).fromJson(reader, customScalarAdapters);
                    break;
                case 6:
                    strFromJson3 = C46463b.f186415i.fromJson(reader, customScalarAdapters);
                    break;
                case 7:
                    progressBar = (SweepstakesDashboardResponse.ProgressBar) C46463b.m146338b(C46463b.m146339c(C44232k3.f177356a, true)).fromJson(reader, customScalarAdapters);
                    break;
                default:
                    return new SweepstakesDashboardResponse.HeaderSection(navigation, iconLogo, backgroundImageUrl, strFromJson, strFromJson2, link, strFromJson3, progressBar);
            }
        }
    }

    @Override // ma.InterfaceC46460a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public void toJson(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, @NotNull SweepstakesDashboardResponse.HeaderSection value) throws IOException {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        Intrinsics.checkNotNullParameter(value, "value");
        writer.mo193593r0("navigation");
        C46463b.m146338b(C46463b.m146339c(C44220i3.f177313a, true)).toJson(writer, customScalarAdapters, value.getNavigation());
        writer.mo193593r0("iconLogo");
        C46463b.m146338b(C46463b.m146339c(C44195e3.f177187a, true)).toJson(writer, customScalarAdapters, value.getIconLogo());
        writer.mo193593r0("backgroundImageUrl");
        C46463b.m146338b(C46463b.m146339c(C44273r2.f177591a, true)).toJson(writer, customScalarAdapters, value.getBackgroundImageUrl());
        writer.mo193593r0("name");
        C46496r0<String> c46496r0 = C46463b.f186415i;
        c46496r0.toJson(writer, customScalarAdapters, value.getName());
        writer.mo193593r0("heading");
        c46496r0.toJson(writer, customScalarAdapters, value.getHeading());
        writer.mo193593r0("link");
        C46463b.m146338b(C46463b.m146340d(C44208g3.f177245a, false, 1, null)).toJson(writer, customScalarAdapters, value.getLink());
        writer.mo193593r0("date");
        c46496r0.toJson(writer, customScalarAdapters, value.getDate());
        writer.mo193593r0("progressBar");
        C46463b.m146338b(C46463b.m146339c(C44232k3.f177356a, true)).toJson(writer, customScalarAdapters, value.getProgressBar());
    }
}
