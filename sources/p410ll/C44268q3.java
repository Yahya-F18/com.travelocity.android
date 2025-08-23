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
import p410ll.SweepstakesDashboardResponse;
import qa.InterfaceC62144f;
import qa.InterfaceC62145g;

/* compiled from: SweepstakesDashboardResponseImpl_ResponseAdapter.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, m122960d2 = {"Lll/q3;", "Lma/a;", "Lll/m2;", "<init>", "()V", "Lqa/f;", "reader", "Lma/c0;", "customScalarAdapters", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lqa/f;Lma/c0;)Lll/m2;", "Lqa/g;", "writer", "value", "", "b", "(Lqa/g;Lma/c0;Lll/m2;)V", "", "", "Ljava/util/List;", "getRESPONSE_NAMES", "()Ljava/util/List;", "RESPONSE_NAMES", "engagement_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: ll.q3 */
/* loaded from: classes13.dex */
public final class C44268q3 implements InterfaceC46460a<SweepstakesDashboardResponse> {

    /* renamed from: a */
    @NotNull
    public static final C44268q3 f177576a = new C44268q3();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<String> RESPONSE_NAMES = C41063f.m123530q("clientSideAnalytics", "headerSection", "clientSideErrorDialog", "serverSideErrorDialog", "footerSection", "bodySection", "signupPrompt");

    /* renamed from: c */
    public static final int f177578c = 8;

    @Override // ma.InterfaceC46460a
    @NotNull
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public SweepstakesDashboardResponse fromJson(@NotNull InterfaceC62144f reader, @NotNull C46466c0 customScalarAdapters) {
        Intrinsics.checkNotNullParameter(reader, "reader");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        SweepstakesDashboardResponse.ClientSideAnalytics clientSideAnalytics = null;
        SweepstakesDashboardResponse.HeaderSection headerSection = null;
        SweepstakesDashboardResponse.ClientSideErrorDialog clientSideErrorDialog = null;
        SweepstakesDashboardResponse.ServerSideErrorDialog serverSideErrorDialog = null;
        SweepstakesDashboardResponse.FooterSection footerSection = null;
        SweepstakesDashboardResponse.BodySection bodySection = null;
        SweepstakesDashboardResponse.SignupPrompt signupPrompt = null;
        while (true) {
            switch (reader.selectName(RESPONSE_NAMES)) {
                case 0:
                    clientSideAnalytics = (SweepstakesDashboardResponse.ClientSideAnalytics) C46463b.m146339c(C44297v2.f177724a, true).fromJson(reader, customScalarAdapters);
                    break;
                case 1:
                    headerSection = (SweepstakesDashboardResponse.HeaderSection) C46463b.m146338b(C46463b.m146340d(C44174b3.f177113a, false, 1, null)).fromJson(reader, customScalarAdapters);
                    break;
                case 2:
                    clientSideErrorDialog = (SweepstakesDashboardResponse.ClientSideErrorDialog) C46463b.m146339c(C44309x2.f177780a, true).fromJson(reader, customScalarAdapters);
                    break;
                case 3:
                    serverSideErrorDialog = (SweepstakesDashboardResponse.ServerSideErrorDialog) C46463b.m146338b(C46463b.m146339c(C44244m3.f177483a, true)).fromJson(reader, customScalarAdapters);
                    break;
                case 4:
                    footerSection = (SweepstakesDashboardResponse.FooterSection) C46463b.m146338b(C46463b.m146340d(C44167a3.f177084a, false, 1, null)).fromJson(reader, customScalarAdapters);
                    break;
                case 5:
                    bodySection = (SweepstakesDashboardResponse.BodySection) C46463b.m146338b(C46463b.m146340d(C44279s2.f177643a, false, 1, null)).fromJson(reader, customScalarAdapters);
                    break;
                case 6:
                    signupPrompt = (SweepstakesDashboardResponse.SignupPrompt) C46463b.m146338b(C46463b.m146340d(C44250n3.f177507a, false, 1, null)).fromJson(reader, customScalarAdapters);
                    break;
                default:
                    if (clientSideAnalytics == null) {
                        C46471f.m146418a(reader, "clientSideAnalytics");
                        throw new KotlinNothingValueException();
                    }
                    if (clientSideErrorDialog != null) {
                        return new SweepstakesDashboardResponse(clientSideAnalytics, headerSection, clientSideErrorDialog, serverSideErrorDialog, footerSection, bodySection, signupPrompt);
                    }
                    C46471f.m146418a(reader, "clientSideErrorDialog");
                    throw new KotlinNothingValueException();
            }
        }
    }

    @Override // ma.InterfaceC46460a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public void toJson(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, @NotNull SweepstakesDashboardResponse value) throws IOException {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        Intrinsics.checkNotNullParameter(value, "value");
        writer.mo193593r0("clientSideAnalytics");
        C46463b.m146339c(C44297v2.f177724a, true).toJson(writer, customScalarAdapters, value.getClientSideAnalytics());
        writer.mo193593r0("headerSection");
        C46463b.m146338b(C46463b.m146340d(C44174b3.f177113a, false, 1, null)).toJson(writer, customScalarAdapters, value.getHeaderSection());
        writer.mo193593r0("clientSideErrorDialog");
        C46463b.m146339c(C44309x2.f177780a, true).toJson(writer, customScalarAdapters, value.getClientSideErrorDialog());
        writer.mo193593r0("serverSideErrorDialog");
        C46463b.m146338b(C46463b.m146339c(C44244m3.f177483a, true)).toJson(writer, customScalarAdapters, value.getServerSideErrorDialog());
        writer.mo193593r0("footerSection");
        C46463b.m146338b(C46463b.m146340d(C44167a3.f177084a, false, 1, null)).toJson(writer, customScalarAdapters, value.getFooterSection());
        writer.mo193593r0("bodySection");
        C46463b.m146338b(C46463b.m146340d(C44279s2.f177643a, false, 1, null)).toJson(writer, customScalarAdapters, value.getBodySection());
        writer.mo193593r0("signupPrompt");
        C46463b.m146338b(C46463b.m146340d(C44250n3.f177507a, false, 1, null)).toJson(writer, customScalarAdapters, value.getSignupPrompt());
    }
}
