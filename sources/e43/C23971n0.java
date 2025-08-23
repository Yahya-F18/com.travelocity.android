package e43;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.C41063f;
import kotlin.collections.C41064g;
import kotlin.collections.C41068k;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;

/* compiled from: PriceTableRowFactory.kt */
@Metadata(m122959d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\bÁ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001d\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\b\u0010\t¨\u0006\n"}, m122960d2 = {"Le43/n0;", "Le43/m0;", "<init>", "()V", "Le43/f;", "viewModel", "", "Le43/l0;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Le43/f;)Ljava/util/List;", "egcomponents_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: e43.n0 */
/* loaded from: classes3.dex */
public final class C23971n0 implements InterfaceC23969m0 {

    /* renamed from: a */
    @NotNull
    public static final C23971n0 f84201a = new C23971n0();

    @Override // e43.InterfaceC23969m0
    @NotNull
    /* renamed from: a */
    public List<AbstractC23967l0> mo70417a(@NotNull InterfaceC23954f viewModel) {
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        ArrayList arrayList = new ArrayList();
        CharSequence header = viewModel.getHeader();
        if (header != null && !StringsKt.m130339n0(header)) {
            arrayList.add(new PriceTableHeaderRow(header));
        }
        int i14 = 0;
        for (Object obj : viewModel.getSections()) {
            int i15 = i14 + 1;
            if (i14 < 0) {
                C41063f.m123537x();
            }
            PriceTableSection priceTableSection = (PriceTableSection) obj;
            if (i14 > 0) {
                arrayList.add(C23978r.f84221b);
            }
            PriceTableLineItem header2 = priceTableSection.getHeader();
            if (header2 != null) {
                arrayList.add(new PriceTableSectionHeaderRow(header2.getName(), header2.getEnrichedValue()));
            }
            int i16 = 0;
            for (Object obj2 : priceTableSection.m70482b()) {
                int i17 = i16 + 1;
                if (i16 < 0) {
                    C41063f.m123537x();
                }
                PriceTableSubsection priceTableSubsection = (PriceTableSubsection) obj2;
                if (i16 > 0 && i16 < C41063f.m123529p(priceTableSection.m70482b())) {
                    arrayList.add(C23987v0.f84236b);
                }
                PriceTableLineItem header3 = priceTableSubsection.getHeader();
                if (header3 != null) {
                    arrayList.add(new PriceTableSubsectionHeaderRow(header3.getName(), header3.getEnrichedValue()));
                }
                List<PriceTableLineItem> listM70492b = priceTableSubsection.m70492b();
                ArrayList arrayList2 = new ArrayList(C41064g.m123540y(listM70492b, 10));
                for (PriceTableLineItem priceTableLineItem : listM70492b) {
                    arrayList2.add(new PriceTableDefaultLineItemRow(priceTableLineItem.getName(), priceTableLineItem.getEnrichedValue()));
                }
                C41068k.m123544E(arrayList, arrayList2);
                i16 = i17;
            }
            i14 = i15;
        }
        PriceTableLineText footer = viewModel.getFooter();
        CharSequence primary = footer != null ? footer.getPrimary() : null;
        if (primary != null && !StringsKt.m130339n0(primary)) {
            arrayList.add(new PriceTableFooterRow(primary));
        }
        return arrayList;
    }
}
