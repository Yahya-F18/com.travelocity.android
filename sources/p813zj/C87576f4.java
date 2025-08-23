package p813zj;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expedia.productsearchresults.utils.ProductSearchResultsIdentifiers;
import java.io.IOException;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.C41063f;
import kotlin.jvm.internal.Intrinsics;
import ma.C46463b;
import ma.C46466c0;
import ma.InterfaceC46460a;
import org.jetbrains.annotations.NotNull;
import p813zj.QuickAccessFooter;
import qa.InterfaceC62144f;
import qa.InterfaceC62145g;

/* compiled from: QuickAccessFooterImpl_ResponseAdapter.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, m122960d2 = {"Lzj/f4;", "Lma/a;", "Lzj/c4$c;", "<init>", "()V", "Lqa/f;", "reader", "Lma/c0;", "customScalarAdapters", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lqa/f;Lma/c0;)Lzj/c4$c;", "Lqa/g;", "writer", "value", "", "b", "(Lqa/g;Lma/c0;Lzj/c4$c;)V", "", "", "Ljava/util/List;", "getRESPONSE_NAMES", "()Ljava/util/List;", "RESPONSE_NAMES", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: zj.f4 */
/* loaded from: classes13.dex */
public final class C87576f4 implements InterfaceC46460a<QuickAccessFooter.OnShoppingSortAndFilterQuickFilter> {

    /* renamed from: a */
    @NotNull
    public static final C87576f4 f362642a = new C87576f4();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<String> RESPONSE_NAMES = C41063f.m123530q(ProductSearchResultsIdentifiers.TEST_TAG_FILTER_PILL, "applyAction", "resultCountLabel");

    @Override // ma.InterfaceC46460a
    @NotNull
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public QuickAccessFooter.OnShoppingSortAndFilterQuickFilter fromJson(@NotNull InterfaceC62144f reader, @NotNull C46466c0 customScalarAdapters) throws IOException {
        Intrinsics.checkNotNullParameter(reader, "reader");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        QuickAccessFooter.FilterPill filterPill = null;
        QuickAccessFooter.ApplyAction applyAction = null;
        String strFromJson = null;
        while (true) {
            int iSelectName = reader.selectName(RESPONSE_NAMES);
            if (iSelectName == 0) {
                filterPill = (QuickAccessFooter.FilterPill) C46463b.m146338b(C46463b.m146340d(C87561e4.f362586a, false, 1, null)).fromJson(reader, customScalarAdapters);
            } else if (iSelectName == 1) {
                applyAction = (QuickAccessFooter.ApplyAction) C46463b.m146338b(C46463b.m146339c(C87546d4.f362495a, true)).fromJson(reader, customScalarAdapters);
            } else {
                if (iSelectName != 2) {
                    return new QuickAccessFooter.OnShoppingSortAndFilterQuickFilter(filterPill, applyAction, strFromJson);
                }
                strFromJson = C46463b.f186415i.fromJson(reader, customScalarAdapters);
            }
        }
    }

    @Override // ma.InterfaceC46460a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public void toJson(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, @NotNull QuickAccessFooter.OnShoppingSortAndFilterQuickFilter value) throws IOException {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        Intrinsics.checkNotNullParameter(value, "value");
        writer.mo193593r0(ProductSearchResultsIdentifiers.TEST_TAG_FILTER_PILL);
        C46463b.m146338b(C46463b.m146340d(C87561e4.f362586a, false, 1, null)).toJson(writer, customScalarAdapters, value.getFilterPill());
        writer.mo193593r0("applyAction");
        C46463b.m146338b(C46463b.m146339c(C87546d4.f362495a, true)).toJson(writer, customScalarAdapters, value.getApplyAction());
        writer.mo193593r0("resultCountLabel");
        C46463b.f186415i.toJson(writer, customScalarAdapters, value.getResultCountLabel());
    }
}
