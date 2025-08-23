package o03;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.LayoutFlexItemElement;
import java.io.IOException;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.C41063f;
import kotlin.jvm.internal.Intrinsics;
import ma.C46463b;
import ma.C46466c0;
import ma.InterfaceC46460a;
import o03.Section;
import org.jetbrains.annotations.NotNull;
import qa.InterfaceC62144f;
import qa.InterfaceC62145g;
import x03.EnumC81297g2;
import y03.C84504h0;

/* compiled from: SectionImpl_ResponseAdapter.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, m122960d2 = {"Lo03/v8;", "Lma/a;", "Lo03/t8$b;", "<init>", "()V", "Lqa/f;", "reader", "Lma/c0;", "customScalarAdapters", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lqa/f;Lma/c0;)Lo03/t8$b;", "Lqa/g;", "writer", "value", "", "b", "(Lqa/g;Lma/c0;Lo03/t8$b;)V", "", "", "Ljava/util/List;", "getRESPONSE_NAMES", "()Ljava/util/List;", "RESPONSE_NAMES", "networking_release"}, m122961k = 1, m122962mv = {1, 9, 0}, m122964xi = 48)
/* renamed from: o03.v8 */
/* loaded from: classes3.dex */
public final class C56758v8 implements InterfaceC46460a<Section.LayoutSpace> {

    /* renamed from: a */
    @NotNull
    public static final C56758v8 f224838a = new C56758v8();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<String> RESPONSE_NAMES = C41063f.m123530q("leftSpace", "rightSpace", "bottomSpace", LayoutFlexItemElement.JSON_PROPERTY_MAX_WIDTH);

    @Override // ma.InterfaceC46460a
    @NotNull
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public Section.LayoutSpace fromJson(@NotNull InterfaceC62144f reader, @NotNull C46466c0 customScalarAdapters) throws IOException {
        Intrinsics.checkNotNullParameter(reader, "reader");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        EnumC81297g2 enumC81297g2 = null;
        EnumC81297g2 enumC81297g22 = null;
        EnumC81297g2 enumC81297g23 = null;
        EnumC81297g2 enumC81297g24 = null;
        while (true) {
            int iSelectName = reader.selectName(RESPONSE_NAMES);
            if (iSelectName == 0) {
                enumC81297g2 = (EnumC81297g2) C46463b.m146338b(C84504h0.f348227a).fromJson(reader, customScalarAdapters);
            } else if (iSelectName == 1) {
                enumC81297g22 = (EnumC81297g2) C46463b.m146338b(C84504h0.f348227a).fromJson(reader, customScalarAdapters);
            } else if (iSelectName == 2) {
                enumC81297g23 = (EnumC81297g2) C46463b.m146338b(C84504h0.f348227a).fromJson(reader, customScalarAdapters);
            } else {
                if (iSelectName != 3) {
                    return new Section.LayoutSpace(enumC81297g2, enumC81297g22, enumC81297g23, enumC81297g24);
                }
                enumC81297g24 = (EnumC81297g2) C46463b.m146338b(C84504h0.f348227a).fromJson(reader, customScalarAdapters);
            }
        }
    }

    @Override // ma.InterfaceC46460a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public void toJson(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, @NotNull Section.LayoutSpace value) throws IOException {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        Intrinsics.checkNotNullParameter(value, "value");
        writer.mo193593r0("leftSpace");
        C84504h0 c84504h0 = C84504h0.f348227a;
        C46463b.m146338b(c84504h0).toJson(writer, customScalarAdapters, value.getLeftSpace());
        writer.mo193593r0("rightSpace");
        C46463b.m146338b(c84504h0).toJson(writer, customScalarAdapters, value.getRightSpace());
        writer.mo193593r0("bottomSpace");
        C46463b.m146338b(c84504h0).toJson(writer, customScalarAdapters, value.getBottomSpace());
        writer.mo193593r0(LayoutFlexItemElement.JSON_PROPERTY_MAX_WIDTH);
        C46463b.m146338b(c84504h0).toJson(writer, customScalarAdapters, value.getMaxWidth());
    }
}
