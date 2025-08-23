package p289hf;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.C41063f;
import kotlin.jvm.internal.Intrinsics;
import ma.C46463b;
import ma.C46466c0;
import ma.InterfaceC46460a;
import org.jetbrains.annotations.NotNull;
import qa.InterfaceC62144f;
import qa.InterfaceC62145g;

/* compiled from: ShoppingSearchCriteriaImpl_ResponseAdapter.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, m122960d2 = {"Lhf/l0;", "Lma/a;", "Lhf/f0;", "<init>", "()V", "Lqa/f;", "reader", "Lma/c0;", "customScalarAdapters", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lqa/f;Lma/c0;)Lhf/f0;", "Lqa/g;", "writer", "value", "", "b", "(Lqa/g;Lma/c0;Lhf/f0;)V", "", "", "Ljava/util/List;", "getRESPONSE_NAMES", "()Ljava/util/List;", "RESPONSE_NAMES", "legacy-models_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: hf.l0 */
/* loaded from: classes13.dex */
public final class C32000l0 implements InterfaceC46460a<ShoppingSearchCriteria> {

    /* renamed from: a */
    @NotNull
    public static final C32000l0 f120272a = new C32000l0();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<String> RESPONSE_NAMES = C41063f.m123530q("booleans", "counts", "dates", "ranges", "selections");

    @Override // ma.InterfaceC46460a
    @NotNull
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public ShoppingSearchCriteria fromJson(@NotNull InterfaceC62144f reader, @NotNull C46466c0 customScalarAdapters) {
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
                list = (List) C46463b.m146338b(C46463b.m146337a(C46463b.m146339c(C31990g0.f120248a, true))).fromJson(reader, customScalarAdapters);
            } else if (iSelectName == 1) {
                list2 = (List) C46463b.m146338b(C46463b.m146337a(C46463b.m146339c(C31992h0.f120252a, true))).fromJson(reader, customScalarAdapters);
            } else if (iSelectName == 2) {
                list3 = (List) C46463b.m146338b(C46463b.m146337a(C46463b.m146339c(C31994i0.f120258a, true))).fromJson(reader, customScalarAdapters);
            } else if (iSelectName == 3) {
                list4 = (List) C46463b.m146338b(C46463b.m146337a(C46463b.m146339c(C31996j0.f120262a, true))).fromJson(reader, customScalarAdapters);
            } else {
                if (iSelectName != 4) {
                    return new ShoppingSearchCriteria(list, list2, list3, list4, list5);
                }
                list5 = (List) C46463b.m146338b(C46463b.m146337a(C46463b.m146339c(C31998k0.f120266a, true))).fromJson(reader, customScalarAdapters);
            }
        }
    }

    @Override // ma.InterfaceC46460a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public void toJson(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, @NotNull ShoppingSearchCriteria value) {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        Intrinsics.checkNotNullParameter(value, "value");
        writer.mo193593r0("booleans");
        C46463b.m146338b(C46463b.m146337a(C46463b.m146339c(C31990g0.f120248a, true))).toJson(writer, customScalarAdapters, value.m94712a());
        writer.mo193593r0("counts");
        C46463b.m146338b(C46463b.m146337a(C46463b.m146339c(C31992h0.f120252a, true))).toJson(writer, customScalarAdapters, value.m94713b());
        writer.mo193593r0("dates");
        C46463b.m146338b(C46463b.m146337a(C46463b.m146339c(C31994i0.f120258a, true))).toJson(writer, customScalarAdapters, value.m94714c());
        writer.mo193593r0("ranges");
        C46463b.m146338b(C46463b.m146337a(C46463b.m146339c(C31996j0.f120262a, true))).toJson(writer, customScalarAdapters, value.m94715d());
        writer.mo193593r0("selections");
        C46463b.m146338b(C46463b.m146337a(C46463b.m146339c(C31998k0.f120266a, true))).toJson(writer, customScalarAdapters, value.m94716e());
    }
}
