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
import sy.PropertyContentExpando;

/* compiled from: PropertyContentExpandoImpl_ResponseAdapter.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, m122960d2 = {"Lsy/af;", "Lma/a;", "Lsy/ue;", "<init>", "()V", "Lqa/f;", "reader", "Lma/c0;", "customScalarAdapters", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lqa/f;Lma/c0;)Lsy/ue;", "Lqa/g;", "writer", "value", "", "b", "(Lqa/g;Lma/c0;Lsy/ue;)V", "", "", "Ljava/util/List;", "getRESPONSE_NAMES", "()Ljava/util/List;", "RESPONSE_NAMES", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: sy.af */
/* loaded from: classes15.dex */
public final class C70249af implements InterfaceC46460a<PropertyContentExpando> {

    /* renamed from: a */
    @NotNull
    public static final C70249af f281429a = new C70249af();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<String> RESPONSE_NAMES = C41063f.m123530q("expandButton", "collapseButton", "items", "lines");

    @Override // ma.InterfaceC46460a
    @NotNull
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public PropertyContentExpando fromJson(@NotNull InterfaceC62144f reader, @NotNull C46466c0 customScalarAdapters) throws IOException {
        Intrinsics.checkNotNullParameter(reader, "reader");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        PropertyContentExpando.ExpandButton expandButton = null;
        PropertyContentExpando.CollapseButton collapseButton = null;
        Integer numFromJson = null;
        Integer numFromJson2 = null;
        while (true) {
            int iSelectName = reader.selectName(RESPONSE_NAMES);
            if (iSelectName == 0) {
                expandButton = (PropertyContentExpando.ExpandButton) C46463b.m146339c(C71176ze.f285205a, true).fromJson(reader, customScalarAdapters);
            } else if (iSelectName == 1) {
                collapseButton = (PropertyContentExpando.CollapseButton) C46463b.m146339c(C71139ye.f285082a, true).fromJson(reader, customScalarAdapters);
            } else if (iSelectName == 2) {
                numFromJson = C46463b.f186417k.fromJson(reader, customScalarAdapters);
            } else {
                if (iSelectName != 3) {
                    break;
                }
                numFromJson2 = C46463b.f186417k.fromJson(reader, customScalarAdapters);
            }
        }
        if (expandButton == null) {
            C46471f.m146418a(reader, "expandButton");
            throw new KotlinNothingValueException();
        }
        if (collapseButton != null) {
            return new PropertyContentExpando(expandButton, collapseButton, numFromJson, numFromJson2);
        }
        C46471f.m146418a(reader, "collapseButton");
        throw new KotlinNothingValueException();
    }

    @Override // ma.InterfaceC46460a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public void toJson(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, @NotNull PropertyContentExpando value) throws IOException {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        Intrinsics.checkNotNullParameter(value, "value");
        writer.mo193593r0("expandButton");
        C46463b.m146339c(C71176ze.f285205a, true).toJson(writer, customScalarAdapters, value.getExpandButton());
        writer.mo193593r0("collapseButton");
        C46463b.m146339c(C71139ye.f285082a, true).toJson(writer, customScalarAdapters, value.getCollapseButton());
        writer.mo193593r0("items");
        C46496r0<Integer> c46496r0 = C46463b.f186417k;
        c46496r0.toJson(writer, customScalarAdapters, value.getItems());
        writer.mo193593r0("lines");
        c46496r0.toJson(writer, customScalarAdapters, value.getLines());
    }
}
