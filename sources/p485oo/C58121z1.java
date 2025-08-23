package p485oo;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys;
import java.io.IOException;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.C41063f;
import kotlin.jvm.internal.Intrinsics;
import ma.C46463b;
import ma.C46466c0;
import ma.InterfaceC46460a;
import org.jetbrains.annotations.NotNull;
import p485oo.ExperimentalInfoSection;
import qa.InterfaceC62144f;
import qa.InterfaceC62145g;

/* compiled from: ExperimentalInfoSectionImpl_ResponseAdapter.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, m122960d2 = {"Loo/z1;", "Lma/a;", "Loo/q1;", "<init>", "()V", "Lqa/f;", "reader", "Lma/c0;", "customScalarAdapters", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lqa/f;Lma/c0;)Loo/q1;", "Lqa/g;", "writer", "value", "", "b", "(Lqa/g;Lma/c0;Loo/q1;)V", "", "", "Ljava/util/List;", "getRESPONSE_NAMES", "()Ljava/util/List;", "RESPONSE_NAMES", "fast-track_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: oo.z1 */
/* loaded from: classes14.dex */
public final class C58121z1 implements InterfaceC46460a<ExperimentalInfoSection> {

    /* renamed from: a */
    @NotNull
    public static final C58121z1 f231173a = new C58121z1();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<String> RESPONSE_NAMES = C41063f.m123530q("badge", "descriptions", OTUXParamsKeys.OT_UX_LINKS, "subTitle", "title", OTUXParamsKeys.OT_UX_BUTTONS);

    /* renamed from: c */
    public static final int f231175c = 8;

    @Override // ma.InterfaceC46460a
    @NotNull
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public ExperimentalInfoSection fromJson(@NotNull InterfaceC62144f reader, @NotNull C46466c0 customScalarAdapters) throws IOException {
        Intrinsics.checkNotNullParameter(reader, "reader");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        ExperimentalInfoSection.Badge badge = null;
        ExperimentalInfoSection.Descriptions descriptions = null;
        List list = null;
        List list2 = null;
        ExperimentalInfoSection.Title title = null;
        List list3 = null;
        while (true) {
            int iSelectName = reader.selectName(RESPONSE_NAMES);
            if (iSelectName == 0) {
                badge = (ExperimentalInfoSection.Badge) C46463b.m146338b(C46463b.m146339c(C58106w1.f231116a, true)).fromJson(reader, customScalarAdapters);
            } else if (iSelectName == 1) {
                descriptions = (ExperimentalInfoSection.Descriptions) C46463b.m146338b(C46463b.m146339c(C58116y1.f231147a, true)).fromJson(reader, customScalarAdapters);
            } else if (iSelectName == 2) {
                list = (List) C46463b.m146338b(C46463b.m146337a(C46463b.m146339c(C57981a2.f230579a, true))).fromJson(reader, customScalarAdapters);
            } else if (iSelectName == 3) {
                list2 = (List) C46463b.m146338b(C46463b.m146337a(C46463b.m146339c(C57987b2.f230597a, true))).fromJson(reader, customScalarAdapters);
            } else if (iSelectName == 4) {
                title = (ExperimentalInfoSection.Title) C46463b.m146338b(C46463b.m146339c(C57993c2.f230619a, true)).fromJson(reader, customScalarAdapters);
            } else {
                if (iSelectName != 5) {
                    return new ExperimentalInfoSection(badge, descriptions, list, list2, title, list3);
                }
                list3 = (List) C46463b.m146338b(C46463b.m146337a(C46463b.m146339c(C58111x1.f231132a, true))).fromJson(reader, customScalarAdapters);
            }
        }
    }

    @Override // ma.InterfaceC46460a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public void toJson(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, @NotNull ExperimentalInfoSection value) throws IOException {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        Intrinsics.checkNotNullParameter(value, "value");
        writer.mo193593r0("badge");
        C46463b.m146338b(C46463b.m146339c(C58106w1.f231116a, true)).toJson(writer, customScalarAdapters, value.getBadge());
        writer.mo193593r0("descriptions");
        C46463b.m146338b(C46463b.m146339c(C58116y1.f231147a, true)).toJson(writer, customScalarAdapters, value.getDescriptions());
        writer.mo193593r0(OTUXParamsKeys.OT_UX_LINKS);
        C46463b.m146338b(C46463b.m146337a(C46463b.m146339c(C57981a2.f230579a, true))).toJson(writer, customScalarAdapters, value.m181704d());
        writer.mo193593r0("subTitle");
        C46463b.m146338b(C46463b.m146337a(C46463b.m146339c(C57987b2.f230597a, true))).toJson(writer, customScalarAdapters, value.m181705e());
        writer.mo193593r0("title");
        C46463b.m146338b(C46463b.m146339c(C57993c2.f230619a, true)).toJson(writer, customScalarAdapters, value.getTitle());
        writer.mo193593r0(OTUXParamsKeys.OT_UX_BUTTONS);
        C46463b.m146338b(C46463b.m146337a(C46463b.m146339c(C58111x1.f231132a, true))).toJson(writer, customScalarAdapters, value.m181702b());
    }
}
