package p238fd;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expedia.productdetails.navigation.ProductDetailsNavigationKt;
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
import p207ed.ConfirmationSummaryQuery;
import qa.InterfaceC62144f;
import qa.InterfaceC62145g;

/* compiled from: ConfirmationSummaryQuery_ResponseAdapter.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, m122960d2 = {"Lfd/b;", "Lma/a;", "Led/a$c;", "<init>", "()V", "Lqa/f;", "reader", "Lma/c0;", "customScalarAdapters", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lqa/f;Lma/c0;)Led/a$c;", "Lqa/g;", "writer", "value", "", "b", "(Lqa/g;Lma/c0;Led/a$c;)V", "", "", "Ljava/util/List;", "getRESPONSE_NAMES", "()Ljava/util/List;", "RESPONSE_NAMES", "checkout_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: fd.b */
/* loaded from: classes12.dex */
public final class C26985b implements InterfaceC46460a<ConfirmationSummaryQuery.ConfirmationSummary> {

    /* renamed from: a */
    @NotNull
    public static final C26985b f98907a = new C26985b();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<String> RESPONSE_NAMES = C41063f.m123530q("assuranceHeading", "analyticsEvent", "confirmationSummarySections", ProductDetailsNavigationKt.PRODUCT_DETAILS_IMAGE_ARG, "redirectToTripButton", "url");

    /* renamed from: c */
    public static final int f98909c = 8;

    @Override // ma.InterfaceC46460a
    @NotNull
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public ConfirmationSummaryQuery.ConfirmationSummary fromJson(@NotNull InterfaceC62144f reader, @NotNull C46466c0 customScalarAdapters) throws IOException {
        Intrinsics.checkNotNullParameter(reader, "reader");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        String strFromJson = null;
        ConfirmationSummaryQuery.AnalyticsEvent analyticsEvent = null;
        List listFromJson = null;
        ConfirmationSummaryQuery.Image image = null;
        ConfirmationSummaryQuery.RedirectToTripButton redirectToTripButton = null;
        String strFromJson2 = null;
        while (true) {
            int iSelectName = reader.selectName(RESPONSE_NAMES);
            if (iSelectName == 0) {
                strFromJson = C46463b.f186407a.fromJson(reader, customScalarAdapters);
            } else if (iSelectName == 1) {
                analyticsEvent = (ConfirmationSummaryQuery.AnalyticsEvent) C46463b.m146338b(C46463b.m146339c(C26984a.f98904a, true)).fromJson(reader, customScalarAdapters);
            } else if (iSelectName == 2) {
                listFromJson = C46463b.m146337a(C46463b.m146340d(C26986c.f98910a, false, 1, null)).fromJson(reader, customScalarAdapters);
            } else if (iSelectName == 3) {
                image = (ConfirmationSummaryQuery.Image) C46463b.m146339c(C26988e.f98916a, true).fromJson(reader, customScalarAdapters);
            } else if (iSelectName == 4) {
                redirectToTripButton = (ConfirmationSummaryQuery.RedirectToTripButton) C46463b.m146339c(C26989f.f98919a, true).fromJson(reader, customScalarAdapters);
            } else {
                if (iSelectName != 5) {
                    break;
                }
                strFromJson2 = C46463b.f186407a.fromJson(reader, customScalarAdapters);
            }
        }
        if (strFromJson == null) {
            C46471f.m146418a(reader, "assuranceHeading");
            throw new KotlinNothingValueException();
        }
        if (listFromJson == null) {
            C46471f.m146418a(reader, "confirmationSummarySections");
            throw new KotlinNothingValueException();
        }
        if (image == null) {
            C46471f.m146418a(reader, ProductDetailsNavigationKt.PRODUCT_DETAILS_IMAGE_ARG);
            throw new KotlinNothingValueException();
        }
        if (redirectToTripButton == null) {
            C46471f.m146418a(reader, "redirectToTripButton");
            throw new KotlinNothingValueException();
        }
        if (strFromJson2 != null) {
            return new ConfirmationSummaryQuery.ConfirmationSummary(strFromJson, analyticsEvent, listFromJson, image, redirectToTripButton, strFromJson2);
        }
        C46471f.m146418a(reader, "url");
        throw new KotlinNothingValueException();
    }

    @Override // ma.InterfaceC46460a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public void toJson(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, @NotNull ConfirmationSummaryQuery.ConfirmationSummary value) throws IOException {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        Intrinsics.checkNotNullParameter(value, "value");
        writer.mo193593r0("assuranceHeading");
        InterfaceC46460a<String> interfaceC46460a = C46463b.f186407a;
        interfaceC46460a.toJson(writer, customScalarAdapters, value.getAssuranceHeading());
        writer.mo193593r0("analyticsEvent");
        C46463b.m146338b(C46463b.m146339c(C26984a.f98904a, true)).toJson(writer, customScalarAdapters, value.getAnalyticsEvent());
        writer.mo193593r0("confirmationSummarySections");
        C46463b.m146337a(C46463b.m146340d(C26986c.f98910a, false, 1, null)).toJson(writer, customScalarAdapters, value.m72636c());
        writer.mo193593r0(ProductDetailsNavigationKt.PRODUCT_DETAILS_IMAGE_ARG);
        C46463b.m146339c(C26988e.f98916a, true).toJson(writer, customScalarAdapters, value.getImage());
        writer.mo193593r0("redirectToTripButton");
        C46463b.m146339c(C26989f.f98919a, true).toJson(writer, customScalarAdapters, value.getRedirectToTripButton());
        writer.mo193593r0("url");
        interfaceC46460a.toJson(writer, customScalarAdapters, value.getUrl());
    }
}
