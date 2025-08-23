package f30;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import e30.AndroidMultiItemStepIndicatorQuery;
import java.io.IOException;
import java.util.List;
import kotlin.KotlinNothingValueException;
import kotlin.Metadata;
import kotlin.collections.C41063f;
import kotlin.jvm.internal.Intrinsics;
import ma.C46463b;
import ma.C46466c0;
import ma.C46471f;
import ma.C46496r0;
import ma.InterfaceC46460a;
import org.jetbrains.annotations.NotNull;
import qa.InterfaceC62144f;
import qa.InterfaceC62145g;

/* compiled from: AndroidMultiItemStepIndicatorQuery_ResponseAdapter.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, m122960d2 = {"Lf30/i;", "Lma/a;", "Le30/a$j;", "<init>", "()V", "Lqa/f;", "reader", "Lma/c0;", "customScalarAdapters", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lqa/f;Lma/c0;)Le30/a$j;", "Lqa/g;", "writer", "value", "", "b", "(Lqa/g;Lma/c0;Le30/a$j;)V", "", "", "Ljava/util/List;", "getRESPONSE_NAMES", "()Ljava/util/List;", "RESPONSE_NAMES", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: f30.i */
/* loaded from: classes15.dex */
public final class C26316i implements InterfaceC46460a<AndroidMultiItemStepIndicatorQuery.PriceLockup> {

    /* renamed from: a */
    @NotNull
    public static final C26316i f95667a = new C26316i();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<String> RESPONSE_NAMES = C41063f.m123530q("priceSummary", "a11yPrice", "lockupPrice", "priceSubtextStandard", "strikeThroughDialogText", "strikeThroughPrice", "badge", "installmentPlan");

    @Override // ma.InterfaceC46460a
    @NotNull
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public AndroidMultiItemStepIndicatorQuery.PriceLockup fromJson(@NotNull InterfaceC62144f reader, @NotNull C46466c0 customScalarAdapters) throws IOException {
        Intrinsics.checkNotNullParameter(reader, "reader");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        AndroidMultiItemStepIndicatorQuery.PriceSummary priceSummary = null;
        String strFromJson = null;
        String strFromJson2 = null;
        List list = null;
        String strFromJson3 = null;
        String strFromJson4 = null;
        AndroidMultiItemStepIndicatorQuery.Badge1 badge1 = null;
        AndroidMultiItemStepIndicatorQuery.InstallmentPlan installmentPlan = null;
        while (true) {
            switch (reader.selectName(RESPONSE_NAMES)) {
                case 0:
                    priceSummary = (AndroidMultiItemStepIndicatorQuery.PriceSummary) C46463b.m146339c(C26317j.f95669a, true).fromJson(reader, customScalarAdapters);
                    break;
                case 1:
                    strFromJson = C46463b.f186407a.fromJson(reader, customScalarAdapters);
                    break;
                case 2:
                    strFromJson2 = C46463b.f186407a.fromJson(reader, customScalarAdapters);
                    break;
                case 3:
                    list = (List) C46463b.m146338b(C46463b.m146337a(C46463b.f186407a)).fromJson(reader, customScalarAdapters);
                    break;
                case 4:
                    strFromJson3 = C46463b.f186415i.fromJson(reader, customScalarAdapters);
                    break;
                case 5:
                    strFromJson4 = C46463b.f186415i.fromJson(reader, customScalarAdapters);
                    break;
                case 6:
                    badge1 = (AndroidMultiItemStepIndicatorQuery.Badge1) C46463b.m146338b(C46463b.m146340d(C26308a.f95651a, false, 1, null)).fromJson(reader, customScalarAdapters);
                    break;
                case 7:
                    installmentPlan = (AndroidMultiItemStepIndicatorQuery.InstallmentPlan) C46463b.m146338b(C46463b.m146340d(C26313f.f95661a, false, 1, null)).fromJson(reader, customScalarAdapters);
                    break;
                default:
                    if (priceSummary == null) {
                        C46471f.m146418a(reader, "priceSummary");
                        throw new KotlinNothingValueException();
                    }
                    if (strFromJson == null) {
                        C46471f.m146418a(reader, "a11yPrice");
                        throw new KotlinNothingValueException();
                    }
                    if (strFromJson2 != null) {
                        return new AndroidMultiItemStepIndicatorQuery.PriceLockup(priceSummary, strFromJson, strFromJson2, list, strFromJson3, strFromJson4, badge1, installmentPlan);
                    }
                    C46471f.m146418a(reader, "lockupPrice");
                    throw new KotlinNothingValueException();
            }
        }
    }

    @Override // ma.InterfaceC46460a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public void toJson(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, @NotNull AndroidMultiItemStepIndicatorQuery.PriceLockup value) throws IOException {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        Intrinsics.checkNotNullParameter(value, "value");
        writer.mo193593r0("priceSummary");
        C46463b.m146339c(C26317j.f95669a, true).toJson(writer, customScalarAdapters, value.getPriceSummary());
        writer.mo193593r0("a11yPrice");
        InterfaceC46460a<String> interfaceC46460a = C46463b.f186407a;
        interfaceC46460a.toJson(writer, customScalarAdapters, value.getA11yPrice());
        writer.mo193593r0("lockupPrice");
        interfaceC46460a.toJson(writer, customScalarAdapters, value.getLockupPrice());
        writer.mo193593r0("priceSubtextStandard");
        C46463b.m146338b(C46463b.m146337a(interfaceC46460a)).toJson(writer, customScalarAdapters, value.m70294e());
        writer.mo193593r0("strikeThroughDialogText");
        C46496r0<String> c46496r0 = C46463b.f186415i;
        c46496r0.toJson(writer, customScalarAdapters, value.getStrikeThroughDialogText());
        writer.mo193593r0("strikeThroughPrice");
        c46496r0.toJson(writer, customScalarAdapters, value.getStrikeThroughPrice());
        writer.mo193593r0("badge");
        C46463b.m146338b(C46463b.m146340d(C26308a.f95651a, false, 1, null)).toJson(writer, customScalarAdapters, value.getBadge());
        writer.mo193593r0("installmentPlan");
        C46463b.m146338b(C46463b.m146340d(C26313f.f95661a, false, 1, null)).toJson(writer, customScalarAdapters, value.getInstallmentPlan());
    }
}
