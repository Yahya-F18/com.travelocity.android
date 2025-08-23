package p383kl;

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
import p353jl.SweepstakesBannerQuery;
import qa.InterfaceC62144f;
import qa.InterfaceC62145g;

/* compiled from: SweepstakesBannerQuery_ResponseAdapter.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, m122960d2 = {"Lkl/n;", "Lma/a;", "Ljl/c$i;", "<init>", "()V", "Lqa/f;", "reader", "Lma/c0;", "customScalarAdapters", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lqa/f;Lma/c0;)Ljl/c$i;", "Lqa/g;", "writer", "value", "", "b", "(Lqa/g;Lma/c0;Ljl/c$i;)V", "", "", "Ljava/util/List;", "getRESPONSE_NAMES", "()Ljava/util/List;", "RESPONSE_NAMES", "engagement_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: kl.n */
/* loaded from: classes13.dex */
public final class C40721n implements InterfaceC46460a<SweepstakesBannerQuery.SweepstakesBanner> {

    /* renamed from: a */
    @NotNull
    public static final C40721n f158421a = new C40721n();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<String> RESPONSE_NAMES = C41063f.m123530q("clientSideAnalytics", "clientSideAnalyticsImpression", "logo", "progressBar", OTUXParamsKeys.OT_UX_SUMMARY, "primaryButton");

    /* renamed from: c */
    public static final int f158423c = 8;

    @Override // ma.InterfaceC46460a
    @NotNull
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public SweepstakesBannerQuery.SweepstakesBanner fromJson(@NotNull InterfaceC62144f reader, @NotNull C46466c0 customScalarAdapters) throws IOException {
        Intrinsics.checkNotNullParameter(reader, "reader");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        SweepstakesBannerQuery.ClientSideAnalytics clientSideAnalytics = null;
        SweepstakesBannerQuery.ClientSideAnalyticsImpression clientSideAnalyticsImpression = null;
        SweepstakesBannerQuery.Logo logo = null;
        SweepstakesBannerQuery.ProgressBar progressBar = null;
        SweepstakesBannerQuery.Summary summary = null;
        SweepstakesBannerQuery.PrimaryButton primaryButton = null;
        while (true) {
            int iSelectName = reader.selectName(RESPONSE_NAMES);
            if (iSelectName == 0) {
                clientSideAnalytics = (SweepstakesBannerQuery.ClientSideAnalytics) C46463b.m146339c(C40700g.f158358a, true).fromJson(reader, customScalarAdapters);
            } else if (iSelectName == 1) {
                clientSideAnalyticsImpression = (SweepstakesBannerQuery.ClientSideAnalyticsImpression) C46463b.m146339c(C40703h.f158367a, true).fromJson(reader, customScalarAdapters);
            } else if (iSelectName == 2) {
                logo = (SweepstakesBannerQuery.Logo) C46463b.m146338b(C46463b.m146339c(C40709j.f158385a, true)).fromJson(reader, customScalarAdapters);
            } else if (iSelectName == 3) {
                progressBar = (SweepstakesBannerQuery.ProgressBar) C46463b.m146338b(C46463b.m146339c(C40715l.f158403a, true)).fromJson(reader, customScalarAdapters);
            } else if (iSelectName == 4) {
                summary = (SweepstakesBannerQuery.Summary) C46463b.m146338b(C46463b.m146339c(C40718m.f158412a, true)).fromJson(reader, customScalarAdapters);
            } else {
                if (iSelectName != 5) {
                    break;
                }
                primaryButton = (SweepstakesBannerQuery.PrimaryButton) C46463b.m146338b(C46463b.m146339c(C40712k.f158394a, true)).fromJson(reader, customScalarAdapters);
            }
        }
        if (clientSideAnalytics == null) {
            C46471f.m146418a(reader, "clientSideAnalytics");
            throw new KotlinNothingValueException();
        }
        if (clientSideAnalyticsImpression != null) {
            return new SweepstakesBannerQuery.SweepstakesBanner(clientSideAnalytics, clientSideAnalyticsImpression, logo, progressBar, summary, primaryButton);
        }
        C46471f.m146418a(reader, "clientSideAnalyticsImpression");
        throw new KotlinNothingValueException();
    }

    @Override // ma.InterfaceC46460a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public void toJson(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, @NotNull SweepstakesBannerQuery.SweepstakesBanner value) throws IOException {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        Intrinsics.checkNotNullParameter(value, "value");
        writer.mo193593r0("clientSideAnalytics");
        C46463b.m146339c(C40700g.f158358a, true).toJson(writer, customScalarAdapters, value.getClientSideAnalytics());
        writer.mo193593r0("clientSideAnalyticsImpression");
        C46463b.m146339c(C40703h.f158367a, true).toJson(writer, customScalarAdapters, value.getClientSideAnalyticsImpression());
        writer.mo193593r0("logo");
        C46463b.m146338b(C46463b.m146339c(C40709j.f158385a, true)).toJson(writer, customScalarAdapters, value.getLogo());
        writer.mo193593r0("progressBar");
        C46463b.m146338b(C46463b.m146339c(C40715l.f158403a, true)).toJson(writer, customScalarAdapters, value.getProgressBar());
        writer.mo193593r0(OTUXParamsKeys.OT_UX_SUMMARY);
        C46463b.m146338b(C46463b.m146339c(C40718m.f158412a, true)).toJson(writer, customScalarAdapters, value.getSummary());
        writer.mo193593r0("primaryButton");
        C46463b.m146338b(C46463b.m146339c(C40712k.f158394a, true)).toJson(writer, customScalarAdapters, value.getPrimaryButton());
    }
}
