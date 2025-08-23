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
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, m122960d2 = {"Lsy/xh;", "Lma/a;", "Lsy/hh;", "<init>", "()V", "Lqa/f;", "reader", "Lma/c0;", "customScalarAdapters", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lqa/f;Lma/c0;)Lsy/hh;", "Lqa/g;", "writer", "value", "", "b", "(Lqa/g;Lma/c0;Lsy/hh;)V", "", "", "Ljava/util/List;", "getRESPONSE_NAMES", "()Ljava/util/List;", "RESPONSE_NAMES", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: sy.xh */
/* loaded from: classes15.dex */
public final class C71105xh implements InterfaceC46460a<PropertyContentSectionGroup> {

    /* renamed from: a */
    @NotNull
    public static final C71105xh f284970a = new C71105xh();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<String> RESPONSE_NAMES = C41063f.m123530q("sectionId", "sectionName", "sections", "expando", "expandoPeek", "impressionAnalytics", "themeProvider", "action");

    @Override // ma.InterfaceC46460a
    @NotNull
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public PropertyContentSectionGroup fromJson(@NotNull InterfaceC62144f reader, @NotNull C46466c0 customScalarAdapters) {
        Intrinsics.checkNotNullParameter(reader, "reader");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        String strFromJson = null;
        String strFromJson2 = null;
        List listFromJson = null;
        PropertyContentSectionGroup.Expando1 expando1 = null;
        PropertyContentSectionGroup.ExpandoPeek1 expandoPeek1 = null;
        PropertyContentSectionGroup.ImpressionAnalytics1 impressionAnalytics1 = null;
        PropertyContentSectionGroup.ThemeProvider themeProvider = null;
        PropertyContentSectionGroup.Action2 action2 = null;
        while (true) {
            switch (reader.selectName(RESPONSE_NAMES)) {
                case 0:
                    strFromJson = C46463b.f186415i.fromJson(reader, customScalarAdapters);
                    break;
                case 1:
                    strFromJson2 = C46463b.f186415i.fromJson(reader, customScalarAdapters);
                    break;
                case 2:
                    listFromJson = C46463b.m146337a(C46463b.m146340d(C71142yh.f285089a, false, 1, null)).fromJson(reader, customScalarAdapters);
                    break;
                case 3:
                    expando1 = (PropertyContentSectionGroup.Expando1) C46463b.m146338b(C46463b.m146339c(C70772oh.f283716a, true)).fromJson(reader, customScalarAdapters);
                    break;
                case 4:
                    expandoPeek1 = (PropertyContentSectionGroup.ExpandoPeek1) C46463b.m146338b(C46463b.m146339c(C70883rh.f284206a, true)).fromJson(reader, customScalarAdapters);
                    break;
                case 5:
                    impressionAnalytics1 = (PropertyContentSectionGroup.ImpressionAnalytics1) C46463b.m146338b(C46463b.m146339c(C71031vh.f284738a, true)).fromJson(reader, customScalarAdapters);
                    break;
                case 6:
                    themeProvider = (PropertyContentSectionGroup.ThemeProvider) C46463b.m146338b(C46463b.m146339c(C71179zh.f285222a, true)).fromJson(reader, customScalarAdapters);
                    break;
                case 7:
                    action2 = (PropertyContentSectionGroup.Action2) C46463b.m146338b(C46463b.m146339c(C70587jh.f282765a, true)).fromJson(reader, customScalarAdapters);
                    break;
                default:
                    if (listFromJson != null) {
                        return new PropertyContentSectionGroup(strFromJson, strFromJson2, listFromJson, expando1, expandoPeek1, impressionAnalytics1, themeProvider, action2);
                    }
                    C46471f.m146418a(reader, "sections");
                    throw new KotlinNothingValueException();
            }
        }
    }

    @Override // ma.InterfaceC46460a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public void toJson(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, @NotNull PropertyContentSectionGroup value) throws IOException {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        Intrinsics.checkNotNullParameter(value, "value");
        writer.mo193593r0("sectionId");
        C46496r0<String> c46496r0 = C46463b.f186415i;
        c46496r0.toJson(writer, customScalarAdapters, value.getSectionId());
        writer.mo193593r0("sectionName");
        c46496r0.toJson(writer, customScalarAdapters, value.getSectionName());
        writer.mo193593r0("sections");
        C46463b.m146337a(C46463b.m146340d(C71142yh.f285089a, false, 1, null)).toJson(writer, customScalarAdapters, value.m220119i());
        writer.mo193593r0("expando");
        C46463b.m146338b(C46463b.m146339c(C70772oh.f283716a, true)).toJson(writer, customScalarAdapters, value.getExpando());
        writer.mo193593r0("expandoPeek");
        C46463b.m146338b(C46463b.m146339c(C70883rh.f284206a, true)).toJson(writer, customScalarAdapters, value.getExpandoPeek());
        writer.mo193593r0("impressionAnalytics");
        C46463b.m146338b(C46463b.m146339c(C71031vh.f284738a, true)).toJson(writer, customScalarAdapters, value.getImpressionAnalytics());
        writer.mo193593r0("themeProvider");
        C46463b.m146338b(C46463b.m146339c(C71179zh.f285222a, true)).toJson(writer, customScalarAdapters, value.getThemeProvider());
        writer.mo193593r0("action");
        C46463b.m146338b(C46463b.m146339c(C70587jh.f282765a, true)).toJson(writer, customScalarAdapters, value.getAction());
    }
}
