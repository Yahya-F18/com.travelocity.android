package gg;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import gg.MishopUIPriceDetailViewFragment;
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

/* compiled from: MishopUIPriceDetailViewFragmentImpl_ResponseAdapter.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, m122960d2 = {"Lgg/o;", "Lma/a;", "Lgg/a$m;", "<init>", "()V", "Lqa/f;", "reader", "Lma/c0;", "customScalarAdapters", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lqa/f;Lma/c0;)Lgg/a$m;", "Lqa/g;", "writer", "value", "", "b", "(Lqa/g;Lma/c0;Lgg/a$m;)V", "", "", "Ljava/util/List;", "getRESPONSE_NAMES", "()Ljava/util/List;", "RESPONSE_NAMES", "legacy-models_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: gg.o */
/* loaded from: classes13.dex */
public final class C29899o implements InterfaceC46460a<MishopUIPriceDetailViewFragment.OnMishopUIPriceDetailViewSuccess> {

    /* renamed from: a */
    @NotNull
    public static final C29899o f111538a = new C29899o();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<String> RESPONSE_NAMES = C41063f.m123530q("checkoutButtonPrimer", "flightsAncillaryAlertDialogList", "pricePresentationAndSummary", "installmentPlan", "reassuranceCard");

    @Override // ma.InterfaceC46460a
    @NotNull
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public MishopUIPriceDetailViewFragment.OnMishopUIPriceDetailViewSuccess fromJson(@NotNull InterfaceC62144f reader, @NotNull C46466c0 customScalarAdapters) throws IOException {
        Intrinsics.checkNotNullParameter(reader, "reader");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        MishopUIPriceDetailViewFragment.CheckoutButtonPrimer checkoutButtonPrimer = null;
        List list = null;
        MishopUIPriceDetailViewFragment.PricePresentationAndSummary pricePresentationAndSummary = null;
        MishopUIPriceDetailViewFragment.InstallmentPlan installmentPlan = null;
        MishopUIPriceDetailViewFragment.ReassuranceCard reassuranceCard = null;
        while (true) {
            int iSelectName = reader.selectName(RESPONSE_NAMES);
            if (iSelectName == 0) {
                checkoutButtonPrimer = (MishopUIPriceDetailViewFragment.CheckoutButtonPrimer) C46463b.m146340d(C29874c.f111488a, false, 1, null).fromJson(reader, customScalarAdapters);
            } else if (iSelectName == 1) {
                list = (List) C46463b.m146338b(C46463b.m146337a(C46463b.m146339c(C29889j.f111518a, true))).fromJson(reader, customScalarAdapters);
            } else if (iSelectName == 2) {
                pricePresentationAndSummary = (MishopUIPriceDetailViewFragment.PricePresentationAndSummary) C46463b.m146340d(C29901p.f111542a, false, 1, null).fromJson(reader, customScalarAdapters);
            } else if (iSelectName == 3) {
                installmentPlan = (MishopUIPriceDetailViewFragment.InstallmentPlan) C46463b.m146338b(C46463b.m146339c(C29893l.f111526a, true)).fromJson(reader, customScalarAdapters);
            } else {
                if (iSelectName != 4) {
                    break;
                }
                reassuranceCard = (MishopUIPriceDetailViewFragment.ReassuranceCard) C46463b.m146338b(C46463b.m146339c(C29911u.f111583a, true)).fromJson(reader, customScalarAdapters);
            }
        }
        if (checkoutButtonPrimer == null) {
            C46471f.m146418a(reader, "checkoutButtonPrimer");
            throw new KotlinNothingValueException();
        }
        if (pricePresentationAndSummary != null) {
            return new MishopUIPriceDetailViewFragment.OnMishopUIPriceDetailViewSuccess(checkoutButtonPrimer, list, pricePresentationAndSummary, installmentPlan, reassuranceCard);
        }
        C46471f.m146418a(reader, "pricePresentationAndSummary");
        throw new KotlinNothingValueException();
    }

    @Override // ma.InterfaceC46460a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public void toJson(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, @NotNull MishopUIPriceDetailViewFragment.OnMishopUIPriceDetailViewSuccess value) throws IOException {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        Intrinsics.checkNotNullParameter(value, "value");
        writer.mo193593r0("checkoutButtonPrimer");
        C46463b.m146340d(C29874c.f111488a, false, 1, null).toJson(writer, customScalarAdapters, value.getCheckoutButtonPrimer());
        writer.mo193593r0("flightsAncillaryAlertDialogList");
        C46463b.m146338b(C46463b.m146337a(C46463b.m146339c(C29889j.f111518a, true))).toJson(writer, customScalarAdapters, value.m89089b());
        writer.mo193593r0("pricePresentationAndSummary");
        C46463b.m146340d(C29901p.f111542a, false, 1, null).toJson(writer, customScalarAdapters, value.getPricePresentationAndSummary());
        writer.mo193593r0("installmentPlan");
        C46463b.m146338b(C46463b.m146339c(C29893l.f111526a, true)).toJson(writer, customScalarAdapters, value.getInstallmentPlan());
        writer.mo193593r0("reassuranceCard");
        C46463b.m146338b(C46463b.m146339c(C29911u.f111583a, true)).toJson(writer, customScalarAdapters, value.getReassuranceCard());
    }
}
