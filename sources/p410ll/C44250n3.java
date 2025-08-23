package p410ll;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys;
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
import p410ll.SweepstakesDashboardResponse;
import qa.InterfaceC62144f;
import qa.InterfaceC62145g;

/* compiled from: SweepstakesDashboardResponseImpl_ResponseAdapter.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, m122960d2 = {"Lll/n3;", "Lma/a;", "Lll/m2$a0;", "<init>", "()V", "Lqa/f;", "reader", "Lma/c0;", "customScalarAdapters", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lqa/f;Lma/c0;)Lll/m2$a0;", "Lqa/g;", "writer", "value", "", "b", "(Lqa/g;Lma/c0;Lll/m2$a0;)V", "", "", "Ljava/util/List;", "getRESPONSE_NAMES", "()Ljava/util/List;", "RESPONSE_NAMES", "engagement_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: ll.n3 */
/* loaded from: classes13.dex */
public final class C44250n3 implements InterfaceC46460a<SweepstakesDashboardResponse.SignupPrompt> {

    /* renamed from: a */
    @NotNull
    public static final C44250n3 f177507a = new C44250n3();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<String> RESPONSE_NAMES = C41063f.m123530q("backgroundImageUrl", "checkbox", "clientSideAnalytics", "clientSideAnalyticsLogin", "content", "iconLogo", "navigation", "primaryButton", OTUXParamsKeys.OT_UX_SUMMARY);

    /* renamed from: c */
    public static final int f177509c = 8;

    @Override // ma.InterfaceC46460a
    @NotNull
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public SweepstakesDashboardResponse.SignupPrompt fromJson(@NotNull InterfaceC62144f reader, @NotNull C46466c0 customScalarAdapters) {
        Intrinsics.checkNotNullParameter(reader, "reader");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        SweepstakesDashboardResponse.BackgroundImageUrl1 backgroundImageUrl1 = null;
        SweepstakesDashboardResponse.Checkbox checkbox = null;
        SweepstakesDashboardResponse.ClientSideAnalytics1 clientSideAnalytics1 = null;
        SweepstakesDashboardResponse.ClientSideAnalyticsLogin clientSideAnalyticsLogin = null;
        SweepstakesDashboardResponse.Content1 content1 = null;
        SweepstakesDashboardResponse.IconLogo1 iconLogo1 = null;
        SweepstakesDashboardResponse.Navigation1 navigation1 = null;
        SweepstakesDashboardResponse.PrimaryButton primaryButton = null;
        SweepstakesDashboardResponse.Summary summary = null;
        while (true) {
            switch (reader.selectName(RESPONSE_NAMES)) {
                case 0:
                    backgroundImageUrl1 = (SweepstakesDashboardResponse.BackgroundImageUrl1) C46463b.m146338b(C46463b.m146339c(C44267q2.f177573a, true)).fromJson(reader, customScalarAdapters);
                    break;
                case 1:
                    checkbox = (SweepstakesDashboardResponse.Checkbox) C46463b.m146339c(C44285t2.f177679a, true).fromJson(reader, customScalarAdapters);
                    break;
                case 2:
                    clientSideAnalytics1 = (SweepstakesDashboardResponse.ClientSideAnalytics1) C46463b.m146339c(C44291u2.f177706a, true).fromJson(reader, customScalarAdapters);
                    break;
                case 3:
                    clientSideAnalyticsLogin = (SweepstakesDashboardResponse.ClientSideAnalyticsLogin) C46463b.m146338b(C46463b.m146339c(C44303w2.f177754a, true)).fromJson(reader, customScalarAdapters);
                    break;
                case 4:
                    content1 = (SweepstakesDashboardResponse.Content1) C46463b.m146338b(C46463b.m146339c(C44315y2.f177798a, true)).fromJson(reader, customScalarAdapters);
                    break;
                case 5:
                    iconLogo1 = (SweepstakesDashboardResponse.IconLogo1) C46463b.m146338b(C46463b.m146339c(C44188d3.f177166a, true)).fromJson(reader, customScalarAdapters);
                    break;
                case 6:
                    navigation1 = (SweepstakesDashboardResponse.Navigation1) C46463b.m146338b(C46463b.m146339c(C44214h3.f177295a, true)).fromJson(reader, customScalarAdapters);
                    break;
                case 7:
                    primaryButton = (SweepstakesDashboardResponse.PrimaryButton) C46463b.m146338b(C46463b.m146339c(C44226j3.f177338a, true)).fromJson(reader, customScalarAdapters);
                    break;
                case 8:
                    summary = (SweepstakesDashboardResponse.Summary) C46463b.m146338b(C46463b.m146339c(C44262p3.f177550a, true)).fromJson(reader, customScalarAdapters);
                    break;
                default:
                    if (checkbox == null) {
                        C46471f.m146418a(reader, "checkbox");
                        throw new KotlinNothingValueException();
                    }
                    if (clientSideAnalytics1 != null) {
                        return new SweepstakesDashboardResponse.SignupPrompt(backgroundImageUrl1, checkbox, clientSideAnalytics1, clientSideAnalyticsLogin, content1, iconLogo1, navigation1, primaryButton, summary);
                    }
                    C46471f.m146418a(reader, "clientSideAnalytics");
                    throw new KotlinNothingValueException();
            }
        }
    }

    @Override // ma.InterfaceC46460a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public void toJson(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, @NotNull SweepstakesDashboardResponse.SignupPrompt value) throws IOException {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        Intrinsics.checkNotNullParameter(value, "value");
        writer.mo193593r0("backgroundImageUrl");
        C46463b.m146338b(C46463b.m146339c(C44267q2.f177573a, true)).toJson(writer, customScalarAdapters, value.getBackgroundImageUrl());
        writer.mo193593r0("checkbox");
        C46463b.m146339c(C44285t2.f177679a, true).toJson(writer, customScalarAdapters, value.getCheckbox());
        writer.mo193593r0("clientSideAnalytics");
        C46463b.m146339c(C44291u2.f177706a, true).toJson(writer, customScalarAdapters, value.getClientSideAnalytics());
        writer.mo193593r0("clientSideAnalyticsLogin");
        C46463b.m146338b(C46463b.m146339c(C44303w2.f177754a, true)).toJson(writer, customScalarAdapters, value.getClientSideAnalyticsLogin());
        writer.mo193593r0("content");
        C46463b.m146338b(C46463b.m146339c(C44315y2.f177798a, true)).toJson(writer, customScalarAdapters, value.getContent());
        writer.mo193593r0("iconLogo");
        C46463b.m146338b(C46463b.m146339c(C44188d3.f177166a, true)).toJson(writer, customScalarAdapters, value.getIconLogo());
        writer.mo193593r0("navigation");
        C46463b.m146338b(C46463b.m146339c(C44214h3.f177295a, true)).toJson(writer, customScalarAdapters, value.getNavigation());
        writer.mo193593r0("primaryButton");
        C46463b.m146338b(C46463b.m146339c(C44226j3.f177338a, true)).toJson(writer, customScalarAdapters, value.getPrimaryButton());
        writer.mo193593r0(OTUXParamsKeys.OT_UX_SUMMARY);
        C46463b.m146338b(C46463b.m146339c(C44262p3.f177550a, true)).toJson(writer, customScalarAdapters, value.getSummary());
    }
}
