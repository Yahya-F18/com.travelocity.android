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
import ma.InterfaceC46460a;
import org.jetbrains.annotations.NotNull;
import qa.InterfaceC62144f;
import qa.InterfaceC62145g;
import sy.PropertyContent;

/* compiled from: PropertyContentImpl_ResponseAdapter.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, m122960d2 = {"Lsy/jf;", "Lma/a;", "Lsy/te;", "<init>", "()V", "Lqa/f;", "reader", "Lma/c0;", "customScalarAdapters", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lqa/f;Lma/c0;)Lsy/te;", "Lqa/g;", "writer", "value", "", "b", "(Lqa/g;Lma/c0;Lsy/te;)V", "", "", "Ljava/util/List;", "getRESPONSE_NAMES", "()Ljava/util/List;", "RESPONSE_NAMES", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: sy.jf */
/* loaded from: classes15.dex */
public final class C70585jf implements InterfaceC46460a<PropertyContent> {

    /* renamed from: a */
    @NotNull
    public static final C70585jf f282761a = new C70585jf();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<String> RESPONSE_NAMES = C41063f.m123530q("maxColumns", "header", "expando", "expandoPeek", "items", "leadingGraphic");

    @Override // ma.InterfaceC46460a
    @NotNull
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public PropertyContent fromJson(@NotNull InterfaceC62144f reader, @NotNull C46466c0 customScalarAdapters) throws IOException {
        Intrinsics.checkNotNullParameter(reader, "reader");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        Integer numFromJson = null;
        PropertyContent.Header header = null;
        PropertyContent.Expando expando = null;
        PropertyContent.ExpandoPeek expandoPeek = null;
        List listFromJson = null;
        PropertyContent.LeadingGraphic leadingGraphic = null;
        while (true) {
            int iSelectName = reader.selectName(RESPONSE_NAMES);
            if (iSelectName == 0) {
                numFromJson = C46463b.f186417k.fromJson(reader, customScalarAdapters);
            } else if (iSelectName == 1) {
                header = (PropertyContent.Header) C46463b.m146338b(C46463b.m146339c(C70360df.f281902a, true)).fromJson(reader, customScalarAdapters);
            } else if (iSelectName == 2) {
                expando = (PropertyContent.Expando) C46463b.m146338b(C46463b.m146339c(C70287bf.f281565a, true)).fromJson(reader, customScalarAdapters);
            } else if (iSelectName == 3) {
                expandoPeek = (PropertyContent.ExpandoPeek) C46463b.m146338b(C46463b.m146339c(C70323cf.f281753a, true)).fromJson(reader, customScalarAdapters);
            } else if (iSelectName == 4) {
                listFromJson = C46463b.m146337a(C46463b.m146339c(C70397ef.f281997a, true)).fromJson(reader, customScalarAdapters);
            } else {
                if (iSelectName != 5) {
                    break;
                }
                leadingGraphic = (PropertyContent.LeadingGraphic) C46463b.m146338b(C46463b.m146339c(C70434ff.f282108a, true)).fromJson(reader, customScalarAdapters);
            }
        }
        if (listFromJson != null) {
            return new PropertyContent(numFromJson, header, expando, expandoPeek, listFromJson, leadingGraphic);
        }
        C46471f.m146418a(reader, "items");
        throw new KotlinNothingValueException();
    }

    @Override // ma.InterfaceC46460a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public void toJson(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, @NotNull PropertyContent value) throws IOException {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        Intrinsics.checkNotNullParameter(value, "value");
        writer.mo193593r0("maxColumns");
        C46463b.f186417k.toJson(writer, customScalarAdapters, value.getMaxColumns());
        writer.mo193593r0("header");
        C46463b.m146338b(C46463b.m146339c(C70360df.f281902a, true)).toJson(writer, customScalarAdapters, value.getHeader());
        writer.mo193593r0("expando");
        C46463b.m146338b(C46463b.m146339c(C70287bf.f281565a, true)).toJson(writer, customScalarAdapters, value.getExpando());
        writer.mo193593r0("expandoPeek");
        C46463b.m146338b(C46463b.m146339c(C70323cf.f281753a, true)).toJson(writer, customScalarAdapters, value.getExpandoPeek());
        writer.mo193593r0("items");
        C46463b.m146337a(C46463b.m146339c(C70397ef.f281997a, true)).toJson(writer, customScalarAdapters, value.m222021d());
        writer.mo193593r0("leadingGraphic");
        C46463b.m146338b(C46463b.m146339c(C70434ff.f282108a, true)).toJson(writer, customScalarAdapters, value.getLeadingGraphic());
    }
}
