package mv;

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
import mv.LodgingCompareActionSheetFragment;
import org.jetbrains.annotations.NotNull;
import qa.InterfaceC62144f;
import qa.InterfaceC62145g;

/* compiled from: LodgingCompareActionSheetFragmentImpl_ResponseAdapter.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, m122960d2 = {"Lmv/j;", "Lma/a;", "Lmv/e;", "<init>", "()V", "Lqa/f;", "reader", "Lma/c0;", "customScalarAdapters", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lqa/f;Lma/c0;)Lmv/e;", "Lqa/g;", "writer", "value", "", "b", "(Lqa/g;Lma/c0;Lmv/e;)V", "", "", "Ljava/util/List;", "getRESPONSE_NAMES", "()Ljava/util/List;", "RESPONSE_NAMES", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: mv.j */
/* loaded from: classes15.dex */
public final class C53227j implements InterfaceC46460a<LodgingCompareActionSheetFragment> {

    /* renamed from: a */
    @NotNull
    public static final C53227j f213444a = new C53227j();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<String> RESPONSE_NAMES = C41063f.m123530q("compareAction", "cancelAction", "compareActionPrompt", "compareActionStatus", "maxCount", "sheet", "toolbar", "itemTemplate");

    @Override // ma.InterfaceC46460a
    @NotNull
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public LodgingCompareActionSheetFragment fromJson(@NotNull InterfaceC62144f reader, @NotNull C46466c0 customScalarAdapters) {
        Intrinsics.checkNotNullParameter(reader, "reader");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        Integer numFromJson = null;
        LodgingCompareActionSheetFragment.CompareAction compareAction = null;
        LodgingCompareActionSheetFragment.CancelAction cancelAction = null;
        String strFromJson = null;
        LodgingCompareActionSheetFragment.CompareActionStatus compareActionStatus = null;
        LodgingCompareActionSheetFragment.Sheet sheet = null;
        LodgingCompareActionSheetFragment.Toolbar toolbar = null;
        LodgingCompareActionSheetFragment.ItemTemplate itemTemplate = null;
        while (true) {
            switch (reader.selectName(RESPONSE_NAMES)) {
                case 0:
                    compareAction = (LodgingCompareActionSheetFragment.CompareAction) C46463b.m146338b(C46463b.m146339c(C53224g.f213438a, true)).fromJson(reader, customScalarAdapters);
                    break;
                case 1:
                    cancelAction = (LodgingCompareActionSheetFragment.CancelAction) C46463b.m146338b(C46463b.m146339c(C53223f.f213436a, true)).fromJson(reader, customScalarAdapters);
                    break;
                case 2:
                    strFromJson = C46463b.f186415i.fromJson(reader, customScalarAdapters);
                    break;
                case 3:
                    compareActionStatus = (LodgingCompareActionSheetFragment.CompareActionStatus) C46463b.m146338b(C46463b.m146339c(C53225h.f213440a, true)).fromJson(reader, customScalarAdapters);
                    break;
                case 4:
                    numFromJson = C46463b.f186408b.fromJson(reader, customScalarAdapters);
                    break;
                case 5:
                    sheet = (LodgingCompareActionSheetFragment.Sheet) C46463b.m146338b(C46463b.m146339c(C53228k.f213446a, true)).fromJson(reader, customScalarAdapters);
                    break;
                case 6:
                    toolbar = (LodgingCompareActionSheetFragment.Toolbar) C46463b.m146338b(C46463b.m146339c(C53229l.f213448a, true)).fromJson(reader, customScalarAdapters);
                    break;
                case 7:
                    itemTemplate = (LodgingCompareActionSheetFragment.ItemTemplate) C46463b.m146338b(C46463b.m146339c(C53226i.f213442a, true)).fromJson(reader, customScalarAdapters);
                    break;
                default:
                    if (numFromJson != null) {
                        return new LodgingCompareActionSheetFragment(compareAction, cancelAction, strFromJson, compareActionStatus, numFromJson.intValue(), sheet, toolbar, itemTemplate);
                    }
                    C46471f.m146418a(reader, "maxCount");
                    throw new KotlinNothingValueException();
            }
        }
    }

    @Override // ma.InterfaceC46460a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public void toJson(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, @NotNull LodgingCompareActionSheetFragment value) {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        Intrinsics.checkNotNullParameter(value, "value");
        writer.mo193593r0("compareAction");
        C46463b.m146338b(C46463b.m146339c(C53224g.f213438a, true)).toJson(writer, customScalarAdapters, value.getCompareAction());
        writer.mo193593r0("cancelAction");
        C46463b.m146338b(C46463b.m146339c(C53223f.f213436a, true)).toJson(writer, customScalarAdapters, value.getCancelAction());
        writer.mo193593r0("compareActionPrompt");
        C46463b.f186415i.toJson(writer, customScalarAdapters, value.getCompareActionPrompt());
        writer.mo193593r0("compareActionStatus");
        C46463b.m146338b(C46463b.m146339c(C53225h.f213440a, true)).toJson(writer, customScalarAdapters, value.getCompareActionStatus());
        writer.mo193593r0("maxCount");
        C46463b.f186408b.toJson(writer, customScalarAdapters, Integer.valueOf(value.getMaxCount()));
        writer.mo193593r0("sheet");
        C46463b.m146338b(C46463b.m146339c(C53228k.f213446a, true)).toJson(writer, customScalarAdapters, value.getSheet());
        writer.mo193593r0("toolbar");
        C46463b.m146338b(C46463b.m146339c(C53229l.f213448a, true)).toJson(writer, customScalarAdapters, value.getToolbar());
        writer.mo193593r0("itemTemplate");
        C46463b.m146338b(C46463b.m146339c(C53226i.f213442a, true)).toJson(writer, customScalarAdapters, value.getItemTemplate());
    }
}
