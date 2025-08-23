package sy;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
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
import sy.PropertyContentSectionGroup;

/* compiled from: PropertyContentSectionGroupImpl_ResponseAdapter.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, m122960d2 = {"Lsy/yh;", "Lma/a;", "Lsy/hh$p;", "<init>", "()V", "Lqa/f;", "reader", "Lma/c0;", "customScalarAdapters", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lqa/f;Lma/c0;)Lsy/hh$p;", "Lqa/g;", "writer", "value", "", "b", "(Lqa/g;Lma/c0;Lsy/hh$p;)V", "", "", "Ljava/util/List;", "getRESPONSE_NAMES", "()Ljava/util/List;", "RESPONSE_NAMES", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: sy.yh */
/* loaded from: classes15.dex */
public final class C71142yh implements InterfaceC46460a<PropertyContentSectionGroup.Section> {

    /* renamed from: a */
    @NotNull
    public static final C71142yh f285089a = new C71142yh();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<String> RESPONSE_NAMES = C41063f.m123530q("sectionId", "sectionName", "header", "bodySubSections", "expandoBodySubSections", "expandoPeek", "impressionAnalytics", "action");

    @Override // ma.InterfaceC46460a
    @NotNull
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public PropertyContentSectionGroup.Section fromJson(@NotNull InterfaceC62144f reader, @NotNull C46466c0 customScalarAdapters) {
        Intrinsics.checkNotNullParameter(reader, "reader");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        String strFromJson = null;
        String strFromJson2 = null;
        PropertyContentSectionGroup.Header header = null;
        List listFromJson = null;
        PropertyContentSectionGroup.ExpandoBodySubSections expandoBodySubSections = null;
        PropertyContentSectionGroup.ExpandoPeek expandoPeek = null;
        PropertyContentSectionGroup.ImpressionAnalytics impressionAnalytics = null;
        PropertyContentSectionGroup.Action1 action1 = null;
        while (true) {
            switch (reader.selectName(RESPONSE_NAMES)) {
                case 0:
                    strFromJson = C46463b.f186415i.fromJson(reader, customScalarAdapters);
                    break;
                case 1:
                    strFromJson2 = C46463b.f186415i.fromJson(reader, customScalarAdapters);
                    break;
                case 2:
                    header = (PropertyContentSectionGroup.Header) C46463b.m146338b(C46463b.m146339c(C70994uh.f284600a, true)).fromJson(reader, customScalarAdapters);
                    break;
                case 3:
                    listFromJson = C46463b.m146337a(C46463b.m146340d(C70661lh.f283124a, false, 1, null)).fromJson(reader, customScalarAdapters);
                    break;
                case 4:
                    expandoBodySubSections = (PropertyContentSectionGroup.ExpandoBodySubSections) C46463b.m146338b(C46463b.m146339c(C70846qh.f284021a, true)).fromJson(reader, customScalarAdapters);
                    break;
                case 5:
                    expandoPeek = (PropertyContentSectionGroup.ExpandoPeek) C46463b.m146338b(C46463b.m146339c(C70920sh.f284374a, true)).fromJson(reader, customScalarAdapters);
                    break;
                case 6:
                    impressionAnalytics = (PropertyContentSectionGroup.ImpressionAnalytics) C46463b.m146338b(C46463b.m146339c(C71068wh.f284838a, true)).fromJson(reader, customScalarAdapters);
                    break;
                case 7:
                    action1 = (PropertyContentSectionGroup.Action1) C46463b.m146338b(C46463b.m146339c(C70551ih.f282660a, true)).fromJson(reader, customScalarAdapters);
                    break;
                default:
                    if (listFromJson != null) {
                        return new PropertyContentSectionGroup.Section(strFromJson, strFromJson2, header, listFromJson, expandoBodySubSections, expandoPeek, impressionAnalytics, action1);
                    }
                    C46471f.m146418a(reader, "bodySubSections");
                    throw new KotlinNothingValueException();
            }
        }
    }

    @Override // ma.InterfaceC46460a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public void toJson(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, @NotNull PropertyContentSectionGroup.Section value) throws IOException {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        Intrinsics.checkNotNullParameter(value, "value");
        writer.mo193593r0("sectionId");
        C46496r0<String> c46496r0 = C46463b.f186415i;
        c46496r0.toJson(writer, customScalarAdapters, value.getSectionId());
        writer.mo193593r0("sectionName");
        c46496r0.toJson(writer, customScalarAdapters, value.getSectionName());
        writer.mo193593r0("header");
        C46463b.m146338b(C46463b.m146339c(C70994uh.f284600a, true)).toJson(writer, customScalarAdapters, value.getHeader());
        writer.mo193593r0("bodySubSections");
        C46463b.m146337a(C46463b.m146340d(C70661lh.f283124a, false, 1, null)).toJson(writer, customScalarAdapters, value.m220156b());
        writer.mo193593r0("expandoBodySubSections");
        C46463b.m146338b(C46463b.m146339c(C70846qh.f284021a, true)).toJson(writer, customScalarAdapters, value.getExpandoBodySubSections());
        writer.mo193593r0("expandoPeek");
        C46463b.m146338b(C46463b.m146339c(C70920sh.f284374a, true)).toJson(writer, customScalarAdapters, value.getExpandoPeek());
        writer.mo193593r0("impressionAnalytics");
        C46463b.m146338b(C46463b.m146339c(C71068wh.f284838a, true)).toJson(writer, customScalarAdapters, value.getImpressionAnalytics());
        writer.mo193593r0("action");
        C46463b.m146338b(C46463b.m146339c(C70551ih.f282660a, true)).toJson(writer, customScalarAdapters, value.getAction());
    }
}
