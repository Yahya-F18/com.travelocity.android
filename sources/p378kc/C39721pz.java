package p378kc;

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
import p378kc.EgdsExpandoPeek;
import qa.InterfaceC62144f;
import qa.InterfaceC62145g;

/* compiled from: EgdsExpandoPeekImpl_ResponseAdapter.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, m122960d2 = {"Lkc/pz;", "Lma/a;", "Lkc/nz;", "<init>", "()V", "Lqa/f;", "reader", "Lma/c0;", "customScalarAdapters", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lqa/f;Lma/c0;)Lkc/nz;", "Lqa/g;", "writer", "value", "", "b", "(Lqa/g;Lma/c0;Lkc/nz;)V", "", "", "Ljava/util/List;", "getRESPONSE_NAMES", "()Ljava/util/List;", "RESPONSE_NAMES", "affiliate_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: kc.pz */
/* loaded from: classes12.dex */
public final class C39721pz implements InterfaceC46460a<EgdsExpandoPeek> {

    /* renamed from: a */
    @NotNull
    public static final C39721pz f154251a = new C39721pz();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<String> RESPONSE_NAMES = C41063f.m123530q("__typename", "collapseAnalytics", "collapsedAccessibilityText", "collapsedLabel", "expandAnalytics", "expanded", "expandedAccessibilityText", "expandedLabel", "items", "lines");

    /* renamed from: c */
    public static final int f154253c = 8;

    @Override // ma.InterfaceC46460a
    @NotNull
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public EgdsExpandoPeek fromJson(@NotNull InterfaceC62144f reader, @NotNull C46466c0 customScalarAdapters) throws IOException {
        Intrinsics.checkNotNullParameter(reader, "reader");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        Boolean boolFromJson = null;
        String strFromJson = null;
        EgdsExpandoPeek.CollapseAnalytics collapseAnalytics = null;
        String strFromJson2 = null;
        String strFromJson3 = null;
        EgdsExpandoPeek.ExpandAnalytics expandAnalytics = null;
        String strFromJson4 = null;
        String strFromJson5 = null;
        Integer numFromJson = null;
        Integer numFromJson2 = null;
        while (true) {
            switch (reader.selectName(RESPONSE_NAMES)) {
                case 0:
                    strFromJson = C46463b.f186407a.fromJson(reader, customScalarAdapters);
                    break;
                case 1:
                    collapseAnalytics = (EgdsExpandoPeek.CollapseAnalytics) C46463b.m146338b(C46463b.m146339c(C39684oz.f154137a, true)).fromJson(reader, customScalarAdapters);
                    break;
                case 2:
                    strFromJson2 = C46463b.f186415i.fromJson(reader, customScalarAdapters);
                    break;
                case 3:
                    strFromJson3 = C46463b.f186407a.fromJson(reader, customScalarAdapters);
                    break;
                case 4:
                    expandAnalytics = (EgdsExpandoPeek.ExpandAnalytics) C46463b.m146338b(C46463b.m146339c(C39758qz.f154421a, true)).fromJson(reader, customScalarAdapters);
                    break;
                case 5:
                    boolFromJson = C46463b.f186412f.fromJson(reader, customScalarAdapters);
                    break;
                case 6:
                    strFromJson4 = C46463b.f186415i.fromJson(reader, customScalarAdapters);
                    break;
                case 7:
                    strFromJson5 = C46463b.f186407a.fromJson(reader, customScalarAdapters);
                    break;
                case 8:
                    numFromJson = C46463b.f186417k.fromJson(reader, customScalarAdapters);
                    break;
                case 9:
                    numFromJson2 = C46463b.f186417k.fromJson(reader, customScalarAdapters);
                    break;
                default:
                    if (strFromJson == null) {
                        C46471f.m146418a(reader, "__typename");
                        throw new KotlinNothingValueException();
                    }
                    if (strFromJson3 == null) {
                        C46471f.m146418a(reader, "collapsedLabel");
                        throw new KotlinNothingValueException();
                    }
                    if (boolFromJson == null) {
                        C46471f.m146418a(reader, "expanded");
                        throw new KotlinNothingValueException();
                    }
                    boolean zBooleanValue = boolFromJson.booleanValue();
                    if (strFromJson5 != null) {
                        return new EgdsExpandoPeek(strFromJson, collapseAnalytics, strFromJson2, strFromJson3, expandAnalytics, zBooleanValue, strFromJson4, strFromJson5, numFromJson, numFromJson2);
                    }
                    C46471f.m146418a(reader, "expandedLabel");
                    throw new KotlinNothingValueException();
            }
        }
    }

    @Override // ma.InterfaceC46460a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public void toJson(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, @NotNull EgdsExpandoPeek value) throws IOException {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        Intrinsics.checkNotNullParameter(value, "value");
        writer.mo193593r0("__typename");
        InterfaceC46460a<String> interfaceC46460a = C46463b.f186407a;
        interfaceC46460a.toJson(writer, customScalarAdapters, value.get__typename());
        writer.mo193593r0("collapseAnalytics");
        C46463b.m146338b(C46463b.m146339c(C39684oz.f154137a, true)).toJson(writer, customScalarAdapters, value.getCollapseAnalytics());
        writer.mo193593r0("collapsedAccessibilityText");
        C46496r0<String> c46496r0 = C46463b.f186415i;
        c46496r0.toJson(writer, customScalarAdapters, value.getCollapsedAccessibilityText());
        writer.mo193593r0("collapsedLabel");
        interfaceC46460a.toJson(writer, customScalarAdapters, value.getCollapsedLabel());
        writer.mo193593r0("expandAnalytics");
        C46463b.m146338b(C46463b.m146339c(C39758qz.f154421a, true)).toJson(writer, customScalarAdapters, value.getExpandAnalytics());
        writer.mo193593r0("expanded");
        C46463b.f186412f.toJson(writer, customScalarAdapters, Boolean.valueOf(value.getExpanded()));
        writer.mo193593r0("expandedAccessibilityText");
        c46496r0.toJson(writer, customScalarAdapters, value.getExpandedAccessibilityText());
        writer.mo193593r0("expandedLabel");
        interfaceC46460a.toJson(writer, customScalarAdapters, value.getExpandedLabel());
        writer.mo193593r0("items");
        C46496r0<Integer> c46496r02 = C46463b.f186417k;
        c46496r02.toJson(writer, customScalarAdapters, value.getItems());
        writer.mo193593r0("lines");
        c46496r02.toJson(writer, customScalarAdapters, value.getLines());
    }
}
