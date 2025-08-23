package sy;

import com.expedia.analytics.appsflyer.AppsFlyerConstants;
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
import qa.InterfaceC62144f;
import qa.InterfaceC62145g;
import sy.TripSummaryContent;

/* compiled from: TripSummaryContentImpl_ResponseAdapter.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, m122960d2 = {"Lsy/xz;", "Lma/a;", "Lsy/sz;", "<init>", "()V", "Lqa/f;", "reader", "Lma/c0;", "customScalarAdapters", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lqa/f;Lma/c0;)Lsy/sz;", "Lqa/g;", "writer", "value", "", "b", "(Lqa/g;Lma/c0;Lsy/sz;)V", "", "", "Ljava/util/List;", "getRESPONSE_NAMES", "()Ljava/util/List;", "RESPONSE_NAMES", "lodging_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: sy.xz */
/* loaded from: classes15.dex */
public final class C71123xz implements InterfaceC46460a<TripSummaryContent> {

    /* renamed from: a */
    @NotNull
    public static final C71123xz f285029a = new C71123xz();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<String> RESPONSE_NAMES = C41063f.m123530q("header", AppsFlyerConstants.PRICE, OTUXParamsKeys.OT_UX_SUMMARY, "installmentPlanOptions");

    /* renamed from: c */
    public static final int f285031c = 8;

    @Override // ma.InterfaceC46460a
    @NotNull
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public TripSummaryContent fromJson(@NotNull InterfaceC62144f reader, @NotNull C46466c0 customScalarAdapters) throws IOException {
        Intrinsics.checkNotNullParameter(reader, "reader");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        TripSummaryContent.Header header = null;
        TripSummaryContent.Price price = null;
        List listFromJson = null;
        TripSummaryContent.InstallmentPlanOptions installmentPlanOptions = null;
        while (true) {
            int iSelectName = reader.selectName(RESPONSE_NAMES);
            if (iSelectName == 0) {
                header = (TripSummaryContent.Header) C46463b.m146339c(C70975tz.f284543a, true).fromJson(reader, customScalarAdapters);
            } else if (iSelectName == 1) {
                price = (TripSummaryContent.Price) C46463b.m146339c(C71049vz.f284785a, true).fromJson(reader, customScalarAdapters);
            } else if (iSelectName == 2) {
                listFromJson = C46463b.m146337a(C46463b.m146339c(C71086wz.f284915a, true)).fromJson(reader, customScalarAdapters);
            } else {
                if (iSelectName != 3) {
                    break;
                }
                installmentPlanOptions = (TripSummaryContent.InstallmentPlanOptions) C46463b.m146338b(C46463b.m146340d(C71012uz.f284657a, false, 1, null)).fromJson(reader, customScalarAdapters);
            }
        }
        if (header == null) {
            C46471f.m146418a(reader, "header");
            throw new KotlinNothingValueException();
        }
        if (price == null) {
            C46471f.m146418a(reader, AppsFlyerConstants.PRICE);
            throw new KotlinNothingValueException();
        }
        if (listFromJson != null) {
            return new TripSummaryContent(header, price, listFromJson, installmentPlanOptions);
        }
        C46471f.m146418a(reader, OTUXParamsKeys.OT_UX_SUMMARY);
        throw new KotlinNothingValueException();
    }

    @Override // ma.InterfaceC46460a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public void toJson(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, @NotNull TripSummaryContent value) throws IOException {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        Intrinsics.checkNotNullParameter(value, "value");
        writer.mo193593r0("header");
        C46463b.m146339c(C70975tz.f284543a, true).toJson(writer, customScalarAdapters, value.getHeader());
        writer.mo193593r0(AppsFlyerConstants.PRICE);
        C46463b.m146339c(C71049vz.f284785a, true).toJson(writer, customScalarAdapters, value.getPrice());
        writer.mo193593r0(OTUXParamsKeys.OT_UX_SUMMARY);
        C46463b.m146337a(C46463b.m146339c(C71086wz.f284915a, true)).toJson(writer, customScalarAdapters, value.m221972d());
        writer.mo193593r0("installmentPlanOptions");
        C46463b.m146338b(C46463b.m146340d(C71012uz.f284657a, false, 1, null)).toJson(writer, customScalarAdapters, value.getInstallmentPlanOptions());
    }
}
