package p734xb;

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
import p699wb.FlightDelayBenefitPageQuery;
import qa.InterfaceC62144f;
import qa.InterfaceC62145g;

/* compiled from: FlightDelayBenefitPageQuery_ResponseAdapter.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, m122960d2 = {"Lxb/p8;", "Lma/a;", "Lwb/h0$x;", "<init>", "()V", "Lqa/f;", "reader", "Lma/c0;", "customScalarAdapters", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lqa/f;Lma/c0;)Lwb/h0$x;", "Lqa/g;", "writer", "value", "", "b", "(Lqa/g;Lma/c0;Lwb/h0$x;)V", "", "", "Ljava/util/List;", "getRESPONSE_NAMES", "()Ljava/util/List;", "RESPONSE_NAMES", "loyalty_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: xb.p8 */
/* loaded from: classes12.dex */
public final class C82222p8 implements InterfaceC46460a<FlightDelayBenefitPageQuery.Sheet> {

    /* renamed from: a */
    @NotNull
    public static final C82222p8 f339627a = new C82222p8();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<String> RESPONSE_NAMES = C41063f.m123530q("claimButton", "dismissButton", "errorAnalytics", "errorBanner", "successSheet", "textContents");

    /* renamed from: c */
    public static final int f339629c = 8;

    @Override // ma.InterfaceC46460a
    @NotNull
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public FlightDelayBenefitPageQuery.Sheet fromJson(@NotNull InterfaceC62144f reader, @NotNull C46466c0 customScalarAdapters) throws IOException {
        Intrinsics.checkNotNullParameter(reader, "reader");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        FlightDelayBenefitPageQuery.ClaimButton claimButton = null;
        FlightDelayBenefitPageQuery.DismissButton dismissButton = null;
        FlightDelayBenefitPageQuery.ErrorAnalytics errorAnalytics = null;
        FlightDelayBenefitPageQuery.ErrorBanner errorBanner = null;
        FlightDelayBenefitPageQuery.SuccessSheet successSheet = null;
        List listFromJson = null;
        while (true) {
            int iSelectName = reader.selectName(RESPONSE_NAMES);
            if (iSelectName == 0) {
                claimButton = (FlightDelayBenefitPageQuery.ClaimButton) C46463b.m146339c(C82395y7.f340102a, true).fromJson(reader, customScalarAdapters);
            } else if (iSelectName == 1) {
                dismissButton = (FlightDelayBenefitPageQuery.DismissButton) C46463b.m146339c(C81923a8.f338808a, true).fromJson(reader, customScalarAdapters);
            } else if (iSelectName == 2) {
                errorAnalytics = (FlightDelayBenefitPageQuery.ErrorAnalytics) C46463b.m146338b(C46463b.m146339c(C81943b8.f338866a, true)).fromJson(reader, customScalarAdapters);
            } else if (iSelectName == 3) {
                errorBanner = (FlightDelayBenefitPageQuery.ErrorBanner) C46463b.m146339c(C81963c8.f338924a, true).fromJson(reader, customScalarAdapters);
            } else if (iSelectName == 4) {
                successSheet = (FlightDelayBenefitPageQuery.SuccessSheet) C46463b.m146340d(C82262r8.f339739a, false, 1, null).fromJson(reader, customScalarAdapters);
            } else {
                if (iSelectName != 5) {
                    break;
                }
                listFromJson = C46463b.m146337a(C46463b.f186407a).fromJson(reader, customScalarAdapters);
            }
        }
        if (claimButton == null) {
            C46471f.m146418a(reader, "claimButton");
            throw new KotlinNothingValueException();
        }
        if (dismissButton == null) {
            C46471f.m146418a(reader, "dismissButton");
            throw new KotlinNothingValueException();
        }
        if (errorBanner == null) {
            C46471f.m146418a(reader, "errorBanner");
            throw new KotlinNothingValueException();
        }
        if (successSheet == null) {
            C46471f.m146418a(reader, "successSheet");
            throw new KotlinNothingValueException();
        }
        if (listFromJson != null) {
            return new FlightDelayBenefitPageQuery.Sheet(claimButton, dismissButton, errorAnalytics, errorBanner, successSheet, listFromJson);
        }
        C46471f.m146418a(reader, "textContents");
        throw new KotlinNothingValueException();
    }

    @Override // ma.InterfaceC46460a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public void toJson(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, @NotNull FlightDelayBenefitPageQuery.Sheet value) throws IOException {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        Intrinsics.checkNotNullParameter(value, "value");
        writer.mo193593r0("claimButton");
        C46463b.m146339c(C82395y7.f340102a, true).toJson(writer, customScalarAdapters, value.getClaimButton());
        writer.mo193593r0("dismissButton");
        C46463b.m146339c(C81923a8.f338808a, true).toJson(writer, customScalarAdapters, value.getDismissButton());
        writer.mo193593r0("errorAnalytics");
        C46463b.m146338b(C46463b.m146339c(C81943b8.f338866a, true)).toJson(writer, customScalarAdapters, value.getErrorAnalytics());
        writer.mo193593r0("errorBanner");
        C46463b.m146339c(C81963c8.f338924a, true).toJson(writer, customScalarAdapters, value.getErrorBanner());
        writer.mo193593r0("successSheet");
        C46463b.m146340d(C82262r8.f339739a, false, 1, null).toJson(writer, customScalarAdapters, value.getSuccessSheet());
        writer.mo193593r0("textContents");
        C46463b.m146337a(C46463b.f186407a).toJson(writer, customScalarAdapters, value.m248552f());
    }
}
