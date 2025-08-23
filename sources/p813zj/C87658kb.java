package p813zj;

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
import p813zj.ShoppingSortAndFilters;
import qa.InterfaceC62144f;
import qa.InterfaceC62145g;

/* compiled from: ShoppingSortAndFiltersImpl_ResponseAdapter.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, m122960d2 = {"Lzj/kb;", "Lma/a;", "Lzj/cb;", "<init>", "()V", "Lqa/f;", "reader", "Lma/c0;", "customScalarAdapters", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lqa/f;Lma/c0;)Lzj/cb;", "Lqa/g;", "writer", "value", "", "b", "(Lqa/g;Lma/c0;Lzj/cb;)V", "", "", "Ljava/util/List;", "getRESPONSE_NAMES", "()Ljava/util/List;", "RESPONSE_NAMES", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: zj.kb */
/* loaded from: classes13.dex */
public final class C87658kb implements InterfaceC46460a<ShoppingSortAndFilters> {

    /* renamed from: a */
    @NotNull
    public static final C87658kb f362964a = new C87658kb();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<String> RESPONSE_NAMES = C41063f.m123530q("__typename", "toolbar", "revealAction", "applyAction", "filterSections", "sortSections", "containers", "tnlFields", "footerLabel");

    @Override // ma.InterfaceC46460a
    @NotNull
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public ShoppingSortAndFilters fromJson(@NotNull InterfaceC62144f reader, @NotNull C46466c0 customScalarAdapters) {
        Intrinsics.checkNotNullParameter(reader, "reader");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        String strFromJson = null;
        ShoppingSortAndFilters.Toolbar toolbar = null;
        ShoppingSortAndFilters.RevealAction revealAction = null;
        ShoppingSortAndFilters.ApplyAction applyAction = null;
        List list = null;
        List list2 = null;
        List list3 = null;
        List list4 = null;
        String strFromJson2 = null;
        while (true) {
            switch (reader.selectName(RESPONSE_NAMES)) {
                case 0:
                    strFromJson = C46463b.f186407a.fromJson(reader, customScalarAdapters);
                    break;
                case 1:
                    toolbar = (ShoppingSortAndFilters.Toolbar) C46463b.m146338b(C46463b.m146339c(C87718ob.f363214a, true)).fromJson(reader, customScalarAdapters);
                    break;
                case 2:
                    revealAction = (ShoppingSortAndFilters.RevealAction) C46463b.m146338b(C46463b.m146339c(C87643jb.f362923a, true)).fromJson(reader, customScalarAdapters);
                    break;
                case 3:
                    applyAction = (ShoppingSortAndFilters.ApplyAction) C46463b.m146338b(C46463b.m146339c(C87568eb.f362619a, true)).fromJson(reader, customScalarAdapters);
                    break;
                case 4:
                    list = (List) C46463b.m146338b(C46463b.m146337a(C46463b.m146339c(C87598gb.f362786a, true))).fromJson(reader, customScalarAdapters);
                    break;
                case 5:
                    list2 = (List) C46463b.m146338b(C46463b.m146337a(C46463b.m146339c(C87673lb.f363007a, true))).fromJson(reader, customScalarAdapters);
                    break;
                case 6:
                    list3 = (List) C46463b.m146338b(C46463b.m146337a(C46463b.m146339c(C87583fb.f362710a, true))).fromJson(reader, customScalarAdapters);
                    break;
                case 7:
                    list4 = (List) C46463b.m146338b(C46463b.m146337a(C46463b.m146340d(C87688mb.f363106a, false, 1, null))).fromJson(reader, customScalarAdapters);
                    break;
                case 8:
                    strFromJson2 = C46463b.f186415i.fromJson(reader, customScalarAdapters);
                    break;
                default:
                    reader.rewind();
                    QuickAccessFiltersOnShoppingSortAndFilters quickAccessFiltersOnShoppingSortAndFiltersFromJson = C87501a4.f362304a.fromJson(reader, customScalarAdapters);
                    if (strFromJson != null) {
                        return new ShoppingSortAndFilters(strFromJson, toolbar, revealAction, applyAction, list, list2, list3, list4, strFromJson2, quickAccessFiltersOnShoppingSortAndFiltersFromJson);
                    }
                    C46471f.m146418a(reader, "__typename");
                    throw new KotlinNothingValueException();
            }
        }
    }

    @Override // ma.InterfaceC46460a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public void toJson(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, @NotNull ShoppingSortAndFilters value) {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        Intrinsics.checkNotNullParameter(value, "value");
        writer.mo193593r0("__typename");
        C46463b.f186407a.toJson(writer, customScalarAdapters, value.get__typename());
        writer.mo193593r0("toolbar");
        C46463b.m146338b(C46463b.m146339c(C87718ob.f363214a, true)).toJson(writer, customScalarAdapters, value.getToolbar());
        writer.mo193593r0("revealAction");
        C46463b.m146338b(C46463b.m146339c(C87643jb.f362923a, true)).toJson(writer, customScalarAdapters, value.getRevealAction());
        writer.mo193593r0("applyAction");
        C46463b.m146338b(C46463b.m146339c(C87568eb.f362619a, true)).toJson(writer, customScalarAdapters, value.getApplyAction());
        writer.mo193593r0("filterSections");
        C46463b.m146338b(C46463b.m146337a(C46463b.m146339c(C87598gb.f362786a, true))).toJson(writer, customScalarAdapters, value.m275028e());
        writer.mo193593r0("sortSections");
        C46463b.m146338b(C46463b.m146337a(C46463b.m146339c(C87673lb.f363007a, true))).toJson(writer, customScalarAdapters, value.m275032i());
        writer.mo193593r0("containers");
        C46463b.m146338b(C46463b.m146337a(C46463b.m146339c(C87583fb.f362710a, true))).toJson(writer, customScalarAdapters, value.m275027d());
        writer.mo193593r0("tnlFields");
        C46463b.m146338b(C46463b.m146337a(C46463b.m146340d(C87688mb.f363106a, false, 1, null))).toJson(writer, customScalarAdapters, value.m275033j());
        writer.mo193593r0("footerLabel");
        C46463b.f186415i.toJson(writer, customScalarAdapters, value.getFooterLabel());
        C87501a4.f362304a.toJson(writer, customScalarAdapters, value.getQuickAccessFiltersOnShoppingSortAndFilters());
    }
}
