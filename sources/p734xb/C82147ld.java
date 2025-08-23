package p734xb;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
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
import p699wb.PackagePriceSummaryQuery;
import qa.InterfaceC62144f;
import qa.InterfaceC62145g;

/* compiled from: PackagePriceSummaryQuery_ResponseAdapter.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, m122960d2 = {"Lxb/ld;", "Lma/a;", "Lwb/s0$n;", "<init>", "()V", "Lqa/f;", "reader", "Lma/c0;", "customScalarAdapters", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lqa/f;Lma/c0;)Lwb/s0$n;", "Lqa/g;", "writer", "value", "", "b", "(Lqa/g;Lma/c0;Lwb/s0$n;)V", "", "", "Ljava/util/List;", "getRESPONSE_NAMES", "()Ljava/util/List;", "RESPONSE_NAMES", "packages_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: xb.ld */
/* loaded from: classes12.dex */
public final class C82147ld implements InterfaceC46460a<PackagePriceSummaryQuery.OnMishopUIPriceDetailViewSuccess> {

    /* renamed from: a */
    @NotNull
    public static final C82147ld f339426a = new C82147ld();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<String> RESPONSE_NAMES = C41063f.m123530q("checkoutButtonPrimer", "pricePresentationAndSummary", "installmentPlan");

    /* renamed from: c */
    public static final int f339428c = 8;

    @Override // ma.InterfaceC46460a
    @NotNull
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public PackagePriceSummaryQuery.OnMishopUIPriceDetailViewSuccess fromJson(@NotNull InterfaceC62144f reader, @NotNull C46466c0 customScalarAdapters) {
        Intrinsics.checkNotNullParameter(reader, "reader");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        PackagePriceSummaryQuery.CheckoutButtonPrimer checkoutButtonPrimer = null;
        PackagePriceSummaryQuery.PricePresentationAndSummary pricePresentationAndSummary = null;
        PackagePriceSummaryQuery.InstallmentPlan installmentPlan = null;
        while (true) {
            int iSelectName = reader.selectName(RESPONSE_NAMES);
            if (iSelectName == 0) {
                checkoutButtonPrimer = (PackagePriceSummaryQuery.CheckoutButtonPrimer) C46463b.m146340d(C81928ad.f338821a, false, 1, null).fromJson(reader, customScalarAdapters);
            } else if (iSelectName == 1) {
                pricePresentationAndSummary = (PackagePriceSummaryQuery.PricePresentationAndSummary) C46463b.m146340d(C82227pd.f339642a, false, 1, null).fromJson(reader, customScalarAdapters);
            } else {
                if (iSelectName != 2) {
                    break;
                }
                installmentPlan = (PackagePriceSummaryQuery.InstallmentPlan) C46463b.m146338b(C46463b.m146339c(C82107jd.f339316a, true)).fromJson(reader, customScalarAdapters);
            }
        }
        if (checkoutButtonPrimer == null) {
            C46471f.m146418a(reader, "checkoutButtonPrimer");
            throw new KotlinNothingValueException();
        }
        if (pricePresentationAndSummary != null) {
            return new PackagePriceSummaryQuery.OnMishopUIPriceDetailViewSuccess(checkoutButtonPrimer, pricePresentationAndSummary, installmentPlan);
        }
        C46471f.m146418a(reader, "pricePresentationAndSummary");
        throw new KotlinNothingValueException();
    }

    @Override // ma.InterfaceC46460a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public void toJson(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, @NotNull PackagePriceSummaryQuery.OnMishopUIPriceDetailViewSuccess value) {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        Intrinsics.checkNotNullParameter(value, "value");
        writer.mo193593r0("checkoutButtonPrimer");
        C46463b.m146340d(C81928ad.f338821a, false, 1, null).toJson(writer, customScalarAdapters, value.getCheckoutButtonPrimer());
        writer.mo193593r0("pricePresentationAndSummary");
        C46463b.m146340d(C82227pd.f339642a, false, 1, null).toJson(writer, customScalarAdapters, value.getPricePresentationAndSummary());
        writer.mo193593r0("installmentPlan");
        C46463b.m146338b(C46463b.m146339c(C82107jd.f339316a, true)).toJson(writer, customScalarAdapters, value.getInstallmentPlan());
    }
}
