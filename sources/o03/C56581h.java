package o03;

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
import x03.EnumC81264a;
import x03.EnumC81297g2;
import y03.C84489a;
import y03.C84504h0;

/* compiled from: BlockPropertiesImpl_ResponseAdapter.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, m122960d2 = {"Lo03/h;", "Lma/a;", "Lo03/g;", "<init>", "()V", "Lqa/f;", "reader", "Lma/c0;", "customScalarAdapters", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lqa/f;Lma/c0;)Lo03/g;", "Lqa/g;", "writer", "value", "", "b", "(Lqa/g;Lma/c0;Lo03/g;)V", "", "", "Ljava/util/List;", "getRESPONSE_NAMES", "()Ljava/util/List;", "RESPONSE_NAMES", "networking_release"}, m122961k = 1, m122962mv = {1, 9, 0}, m122964xi = 48)
/* renamed from: o03.h */
/* loaded from: classes3.dex */
public final class C56581h implements InterfaceC46460a<BlockProperties> {

    /* renamed from: a */
    @NotNull
    public static final C56581h f224260a = new C56581h();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<String> RESPONSE_NAMES = C41063f.m123530q("alignment", "topSpace", "bottomSpace", "internalSpace", "hidden", "enabled");

    @Override // ma.InterfaceC46460a
    @NotNull
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public BlockProperties fromJson(@NotNull InterfaceC62144f reader, @NotNull C46466c0 customScalarAdapters) throws IOException {
        Boolean bool;
        Intrinsics.checkNotNullParameter(reader, "reader");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        Boolean boolFromJson = null;
        Boolean boolFromJson2 = null;
        EnumC81264a enumC81264a = null;
        EnumC81297g2 enumC81297g2 = null;
        EnumC81297g2 enumC81297g22 = null;
        EnumC81297g2 enumC81297g23 = null;
        while (true) {
            int iSelectName = reader.selectName(RESPONSE_NAMES);
            if (iSelectName == 0) {
                bool = boolFromJson2;
                enumC81264a = (EnumC81264a) C46463b.m146338b(C84489a.f348212a).fromJson(reader, customScalarAdapters);
            } else if (iSelectName == 1) {
                bool = boolFromJson2;
                enumC81297g2 = (EnumC81297g2) C46463b.m146338b(C84504h0.f348227a).fromJson(reader, customScalarAdapters);
            } else if (iSelectName == 2) {
                bool = boolFromJson2;
                enumC81297g22 = (EnumC81297g2) C46463b.m146338b(C84504h0.f348227a).fromJson(reader, customScalarAdapters);
            } else if (iSelectName == 3) {
                bool = boolFromJson2;
                enumC81297g23 = (EnumC81297g2) C46463b.m146338b(C84504h0.f348227a).fromJson(reader, customScalarAdapters);
            } else if (iSelectName == 4) {
                boolFromJson = C46463b.f186412f.fromJson(reader, customScalarAdapters);
            } else {
                if (iSelectName != 5) {
                    break;
                }
                boolFromJson2 = C46463b.f186412f.fromJson(reader, customScalarAdapters);
            }
            boolFromJson2 = bool;
        }
        Boolean bool2 = boolFromJson2;
        if (boolFromJson == null) {
            C46471f.m146418a(reader, "hidden");
            throw new KotlinNothingValueException();
        }
        boolean zBooleanValue = boolFromJson.booleanValue();
        if (bool2 != null) {
            return new BlockProperties(enumC81264a, enumC81297g2, enumC81297g22, enumC81297g23, zBooleanValue, bool2.booleanValue());
        }
        C46471f.m146418a(reader, "enabled");
        throw new KotlinNothingValueException();
    }

    @Override // ma.InterfaceC46460a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public void toJson(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, @NotNull BlockProperties value) throws IOException {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        Intrinsics.checkNotNullParameter(value, "value");
        writer.mo193593r0("alignment");
        C46463b.m146338b(C84489a.f348212a).toJson(writer, customScalarAdapters, value.getAlignment());
        writer.mo193593r0("topSpace");
        C84504h0 c84504h0 = C84504h0.f348227a;
        C46463b.m146338b(c84504h0).toJson(writer, customScalarAdapters, value.getTopSpace());
        writer.mo193593r0("bottomSpace");
        C46463b.m146338b(c84504h0).toJson(writer, customScalarAdapters, value.getBottomSpace());
        writer.mo193593r0("internalSpace");
        C46463b.m146338b(c84504h0).toJson(writer, customScalarAdapters, value.getInternalSpace());
        writer.mo193593r0("hidden");
        InterfaceC46460a<Boolean> interfaceC46460a = C46463b.f186412f;
        interfaceC46460a.toJson(writer, customScalarAdapters, Boolean.valueOf(value.getHidden()));
        writer.mo193593r0("enabled");
        interfaceC46460a.toJson(writer, customScalarAdapters, Boolean.valueOf(value.getEnabled()));
    }
}
