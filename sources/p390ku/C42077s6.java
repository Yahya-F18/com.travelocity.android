package p390ku;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.io.IOException;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.C41063f;
import kotlin.jvm.internal.Intrinsics;
import ma.C46463b;
import ma.C46466c0;
import ma.C46496r0;
import ma.InterfaceC46460a;
import org.jetbrains.annotations.NotNull;
import p390ku.InsurtechResidencyModuleFragment;
import qa.InterfaceC62144f;
import qa.InterfaceC62145g;

/* compiled from: InsurtechResidencyModuleFragmentImpl_ResponseAdapter.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, m122960d2 = {"Lku/s6;", "Lma/a;", "Lku/o6;", "<init>", "()V", "Lqa/f;", "reader", "Lma/c0;", "customScalarAdapters", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lqa/f;Lma/c0;)Lku/o6;", "Lqa/g;", "writer", "value", "", "b", "(Lqa/g;Lma/c0;Lku/o6;)V", "", "", "Ljava/util/List;", "getRESPONSE_NAMES", "()Ljava/util/List;", "RESPONSE_NAMES", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: ku.s6 */
/* loaded from: classes15.dex */
public final class C42077s6 implements InterfaceC46460a<InsurtechResidencyModuleFragment> {

    /* renamed from: a */
    @NotNull
    public static final C42077s6 f167019a = new C42077s6();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<String> RESPONSE_NAMES = C41063f.m123530q("heading", "errorMessage", "residencyDetails", "graphic", "residencyNotAvailable", "content", "egClickstreamAnalytics", "toolTip");

    @Override // ma.InterfaceC46460a
    @NotNull
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public InsurtechResidencyModuleFragment fromJson(@NotNull InterfaceC62144f reader, @NotNull C46466c0 customScalarAdapters) {
        Intrinsics.checkNotNullParameter(reader, "reader");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        String strFromJson = null;
        String strFromJson2 = null;
        InsurtechResidencyModuleFragment.ResidencyDetails residencyDetails = null;
        InsurtechResidencyModuleFragment.Graphic graphic = null;
        InsurtechResidencyModuleFragment.ResidencyNotAvailable residencyNotAvailable = null;
        List list = null;
        List list2 = null;
        InsurtechResidencyModuleFragment.ToolTip toolTip = null;
        while (true) {
            switch (reader.selectName(RESPONSE_NAMES)) {
                case 0:
                    strFromJson = C46463b.f186415i.fromJson(reader, customScalarAdapters);
                    break;
                case 1:
                    strFromJson2 = C46463b.f186415i.fromJson(reader, customScalarAdapters);
                    break;
                case 2:
                    residencyDetails = (InsurtechResidencyModuleFragment.ResidencyDetails) C46463b.m146338b(C46463b.m146339c(C42090t6.f167055a, true)).fromJson(reader, customScalarAdapters);
                    break;
                case 3:
                    graphic = (InsurtechResidencyModuleFragment.Graphic) C46463b.m146338b(C46463b.m146339c(C42064r6.f166966a, true)).fromJson(reader, customScalarAdapters);
                    break;
                case 4:
                    residencyNotAvailable = (InsurtechResidencyModuleFragment.ResidencyNotAvailable) C46463b.m146338b(C46463b.m146339c(C42103u6.f167100a, true)).fromJson(reader, customScalarAdapters);
                    break;
                case 5:
                    list = (List) C46463b.m146338b(C46463b.m146337a(C46463b.m146339c(C42038p6.f166856a, true))).fromJson(reader, customScalarAdapters);
                    break;
                case 6:
                    list2 = (List) C46463b.m146338b(C46463b.m146337a(C46463b.m146339c(C42051q6.f166924a, true))).fromJson(reader, customScalarAdapters);
                    break;
                case 7:
                    toolTip = (InsurtechResidencyModuleFragment.ToolTip) C46463b.m146338b(C46463b.m146339c(C42116v6.f167129a, true)).fromJson(reader, customScalarAdapters);
                    break;
                default:
                    return new InsurtechResidencyModuleFragment(strFromJson, strFromJson2, residencyDetails, graphic, residencyNotAvailable, list, list2, toolTip);
            }
        }
    }

    @Override // ma.InterfaceC46460a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public void toJson(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, @NotNull InsurtechResidencyModuleFragment value) throws IOException {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        Intrinsics.checkNotNullParameter(value, "value");
        writer.mo193593r0("heading");
        C46496r0<String> c46496r0 = C46463b.f186415i;
        c46496r0.toJson(writer, customScalarAdapters, value.getHeading());
        writer.mo193593r0("errorMessage");
        c46496r0.toJson(writer, customScalarAdapters, value.getErrorMessage());
        writer.mo193593r0("residencyDetails");
        C46463b.m146338b(C46463b.m146339c(C42090t6.f167055a, true)).toJson(writer, customScalarAdapters, value.getResidencyDetails());
        writer.mo193593r0("graphic");
        C46463b.m146338b(C46463b.m146339c(C42064r6.f166966a, true)).toJson(writer, customScalarAdapters, value.getGraphic());
        writer.mo193593r0("residencyNotAvailable");
        C46463b.m146338b(C46463b.m146339c(C42103u6.f167100a, true)).toJson(writer, customScalarAdapters, value.getResidencyNotAvailable());
        writer.mo193593r0("content");
        C46463b.m146338b(C46463b.m146337a(C46463b.m146339c(C42038p6.f166856a, true))).toJson(writer, customScalarAdapters, value.m132382a());
        writer.mo193593r0("egClickstreamAnalytics");
        C46463b.m146338b(C46463b.m146337a(C46463b.m146339c(C42051q6.f166924a, true))).toJson(writer, customScalarAdapters, value.m132383b());
        writer.mo193593r0("toolTip");
        C46463b.m146338b(C46463b.m146339c(C42116v6.f167129a, true)).toJson(writer, customScalarAdapters, value.getToolTip());
    }
}
