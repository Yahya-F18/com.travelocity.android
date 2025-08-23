package p390ku;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.C41063f;
import kotlin.jvm.internal.Intrinsics;
import ma.C46463b;
import ma.C46466c0;
import ma.C46496r0;
import ma.InterfaceC46460a;
import org.jetbrains.annotations.NotNull;
import p390ku.InsurtechPageLevelInfoFragment;
import qa.InterfaceC62144f;
import qa.InterfaceC62145g;

/* compiled from: InsurtechPageLevelInfoFragmentImpl_ResponseAdapter.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, m122960d2 = {"Lku/u4;", "Lma/a;", "Lku/q4;", "<init>", "()V", "Lqa/f;", "reader", "Lma/c0;", "customScalarAdapters", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lqa/f;Lma/c0;)Lku/q4;", "Lqa/g;", "writer", "value", "", "b", "(Lqa/g;Lma/c0;Lku/q4;)V", "", "", "Ljava/util/List;", "getRESPONSE_NAMES", "()Ljava/util/List;", "RESPONSE_NAMES", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: ku.u4 */
/* loaded from: classes15.dex */
public final class C42101u4 implements InterfaceC46460a<InsurtechPageLevelInfoFragment> {

    /* renamed from: a */
    @NotNull
    public static final C42101u4 f167096a = new C42101u4();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<String> RESPONSE_NAMES = C41063f.m123530q("banners", "dialogs", "toolbar", "urgencySection", "insuranceContinuationToken", "heading", "priceSummaries", "redirectionUrl");

    @Override // ma.InterfaceC46460a
    @NotNull
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public InsurtechPageLevelInfoFragment fromJson(@NotNull InterfaceC62144f reader, @NotNull C46466c0 customScalarAdapters) {
        Intrinsics.checkNotNullParameter(reader, "reader");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        List list = null;
        List list2 = null;
        InsurtechPageLevelInfoFragment.Toolbar toolbar = null;
        InsurtechPageLevelInfoFragment.UrgencySection urgencySection = null;
        String strFromJson = null;
        InsurtechPageLevelInfoFragment.Heading heading = null;
        List list3 = null;
        String strFromJson2 = null;
        while (true) {
            switch (reader.selectName(RESPONSE_NAMES)) {
                case 0:
                    list = (List) C46463b.m146338b(C46463b.m146337a(C46463b.m146339c(C42062r4.f166962a, true))).fromJson(reader, customScalarAdapters);
                    break;
                case 1:
                    list2 = (List) C46463b.m146338b(C46463b.m146337a(C46463b.m146339c(C42075s4.f167015a, true))).fromJson(reader, customScalarAdapters);
                    break;
                case 2:
                    toolbar = (InsurtechPageLevelInfoFragment.Toolbar) C46463b.m146338b(C46463b.m146339c(C42127w4.f167159a, true)).fromJson(reader, customScalarAdapters);
                    break;
                case 3:
                    urgencySection = (InsurtechPageLevelInfoFragment.UrgencySection) C46463b.m146338b(C46463b.m146339c(C42140x4.f167194a, true)).fromJson(reader, customScalarAdapters);
                    break;
                case 4:
                    strFromJson = C46463b.f186415i.fromJson(reader, customScalarAdapters);
                    break;
                case 5:
                    heading = (InsurtechPageLevelInfoFragment.Heading) C46463b.m146338b(C46463b.m146339c(C42088t4.f167041a, true)).fromJson(reader, customScalarAdapters);
                    break;
                case 6:
                    list3 = (List) C46463b.m146338b(C46463b.m146337a(C46463b.m146339c(C42114v4.f167125a, true))).fromJson(reader, customScalarAdapters);
                    break;
                case 7:
                    strFromJson2 = C46463b.f186415i.fromJson(reader, customScalarAdapters);
                    break;
                default:
                    return new InsurtechPageLevelInfoFragment(list, list2, toolbar, urgencySection, strFromJson, heading, list3, strFromJson2);
            }
        }
    }

    @Override // ma.InterfaceC46460a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public void toJson(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, @NotNull InsurtechPageLevelInfoFragment value) {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        Intrinsics.checkNotNullParameter(value, "value");
        writer.mo193593r0("banners");
        C46463b.m146338b(C46463b.m146337a(C46463b.m146339c(C42062r4.f166962a, true))).toJson(writer, customScalarAdapters, value.m132488a());
        writer.mo193593r0("dialogs");
        C46463b.m146338b(C46463b.m146337a(C46463b.m146339c(C42075s4.f167015a, true))).toJson(writer, customScalarAdapters, value.m132489b());
        writer.mo193593r0("toolbar");
        C46463b.m146338b(C46463b.m146339c(C42127w4.f167159a, true)).toJson(writer, customScalarAdapters, value.getToolbar());
        writer.mo193593r0("urgencySection");
        C46463b.m146338b(C46463b.m146339c(C42140x4.f167194a, true)).toJson(writer, customScalarAdapters, value.getUrgencySection());
        writer.mo193593r0("insuranceContinuationToken");
        C46496r0<String> c46496r0 = C46463b.f186415i;
        c46496r0.toJson(writer, customScalarAdapters, value.getInsuranceContinuationToken());
        writer.mo193593r0("heading");
        C46463b.m146338b(C46463b.m146339c(C42088t4.f167041a, true)).toJson(writer, customScalarAdapters, value.getHeading());
        writer.mo193593r0("priceSummaries");
        C46463b.m146338b(C46463b.m146337a(C46463b.m146339c(C42114v4.f167125a, true))).toJson(writer, customScalarAdapters, value.m132492e());
        writer.mo193593r0("redirectionUrl");
        c46496r0.toJson(writer, customScalarAdapters, value.getRedirectionUrl());
    }
}
