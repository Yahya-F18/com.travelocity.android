package p813zj;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.io.IOException;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.C41063f;
import kotlin.jvm.internal.Intrinsics;
import ma.C46463b;
import ma.C46466c0;
import ma.InterfaceC46460a;
import org.jetbrains.annotations.NotNull;
import p813zj.ShoppingSelectedFilter;
import qa.InterfaceC62144f;
import qa.InterfaceC62145g;

/* compiled from: ShoppingSelectedFilterImpl_ResponseAdapter.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, m122960d2 = {"Lzj/s7;", "Lma/a;", "Lzj/m7$f;", "<init>", "()V", "Lqa/f;", "reader", "Lma/c0;", "customScalarAdapters", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lqa/f;Lma/c0;)Lzj/m7$f;", "Lqa/g;", "writer", "value", "", "b", "(Lqa/g;Lma/c0;Lzj/m7$f;)V", "", "", "Ljava/util/List;", "getRESPONSE_NAMES", "()Ljava/util/List;", "RESPONSE_NAMES", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: zj.s7 */
/* loaded from: classes13.dex */
public final class C87774s7 implements InterfaceC46460a<ShoppingSelectedFilter.NextSearchCriteria> {

    /* renamed from: a */
    @NotNull
    public static final C87774s7 f363395a = new C87774s7();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<String> RESPONSE_NAMES = C41063f.m123530q("booleans", "counts", "dates", "ranges", "selections");

    @Override // ma.InterfaceC46460a
    @NotNull
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public ShoppingSelectedFilter.NextSearchCriteria fromJson(@NotNull InterfaceC62144f reader, @NotNull C46466c0 customScalarAdapters) throws IOException {
        Intrinsics.checkNotNullParameter(reader, "reader");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        List list = null;
        List list2 = null;
        List list3 = null;
        List list4 = null;
        List list5 = null;
        while (true) {
            int iSelectName = reader.selectName(RESPONSE_NAMES);
            if (iSelectName == 0) {
                list = (List) C46463b.m146338b(C46463b.m146337a(C46463b.m146340d(C87699n7.f363152a, false, 1, null))).fromJson(reader, customScalarAdapters);
            } else if (iSelectName == 1) {
                list2 = (List) C46463b.m146338b(C46463b.m146337a(C46463b.m146340d(C87714o7.f363206a, false, 1, null))).fromJson(reader, customScalarAdapters);
            } else if (iSelectName == 2) {
                list3 = (List) C46463b.m146338b(C46463b.m146337a(C46463b.m146340d(C87729p7.f363250a, false, 1, null))).fromJson(reader, customScalarAdapters);
            } else if (iSelectName == 3) {
                list4 = (List) C46463b.m146338b(C46463b.m146337a(C46463b.m146339c(C87789t7.f363450a, true))).fromJson(reader, customScalarAdapters);
            } else {
                if (iSelectName != 4) {
                    return new ShoppingSelectedFilter.NextSearchCriteria(list, list2, list3, list4, list5);
                }
                list5 = (List) C46463b.m146338b(C46463b.m146337a(C46463b.m146340d(C87804u7.f363480a, false, 1, null))).fromJson(reader, customScalarAdapters);
            }
        }
    }

    @Override // ma.InterfaceC46460a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public void toJson(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, @NotNull ShoppingSelectedFilter.NextSearchCriteria value) throws IOException {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        Intrinsics.checkNotNullParameter(value, "value");
        writer.mo193593r0("booleans");
        C46463b.m146338b(C46463b.m146337a(C46463b.m146340d(C87699n7.f363152a, false, 1, null))).toJson(writer, customScalarAdapters, value.m275662a());
        writer.mo193593r0("counts");
        C46463b.m146338b(C46463b.m146337a(C46463b.m146340d(C87714o7.f363206a, false, 1, null))).toJson(writer, customScalarAdapters, value.m275663b());
        writer.mo193593r0("dates");
        C46463b.m146338b(C46463b.m146337a(C46463b.m146340d(C87729p7.f363250a, false, 1, null))).toJson(writer, customScalarAdapters, value.m275664c());
        writer.mo193593r0("ranges");
        C46463b.m146338b(C46463b.m146337a(C46463b.m146339c(C87789t7.f363450a, true))).toJson(writer, customScalarAdapters, value.m275665d());
        writer.mo193593r0("selections");
        C46463b.m146338b(C46463b.m146337a(C46463b.m146340d(C87804u7.f363480a, false, 1, null))).toJson(writer, customScalarAdapters, value.m275666e());
    }
}
