package ge;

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

/* compiled from: EgdsPriceLockupImpl_ResponseAdapter.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, m122960d2 = {"Lge/s6;", "Lma/a;", "Lge/r6;", "<init>", "()V", "Lqa/f;", "reader", "Lma/c0;", "customScalarAdapters", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lqa/f;Lma/c0;)Lge/r6;", "Lqa/g;", "writer", "value", "", "b", "(Lqa/g;Lma/c0;Lge/r6;)V", "", "", "Ljava/util/List;", "getRESPONSE_NAMES", "()Ljava/util/List;", "RESPONSE_NAMES", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: ge.s6 */
/* loaded from: classes12.dex */
public final class C29613s6 implements InterfaceC46460a<EgdsPriceLockup> {

    /* renamed from: a */
    @NotNull
    public static final C29613s6 f110480a = new C29613s6();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<String> RESPONSE_NAMES = C41063f.m123530q("leadingCaption", "lockupPrice", "lockupFormattedPoints", "strikeThroughPrice", "accessibilityPrice", "accessibilityStrikeThroughDialogTrigger", "priceSubtextFirst", "priceSubtextBold", "priceSubtextStandard", "isPointsFirst", "isStrikeThroughFirst");

    @Override // ma.InterfaceC46460a
    @NotNull
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public EgdsPriceLockup fromJson(@NotNull InterfaceC62144f reader, @NotNull C46466c0 customScalarAdapters) throws IOException {
        Boolean bool;
        Intrinsics.checkNotNullParameter(reader, "reader");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        Boolean boolFromJson = null;
        Boolean boolFromJson2 = null;
        String strFromJson = null;
        String strFromJson2 = null;
        String strFromJson3 = null;
        String strFromJson4 = null;
        String strFromJson5 = null;
        String strFromJson6 = null;
        List list = null;
        String strFromJson7 = null;
        List list2 = null;
        while (true) {
            switch (reader.selectName(RESPONSE_NAMES)) {
                case 0:
                    bool = boolFromJson2;
                    strFromJson = C46463b.f186415i.fromJson(reader, customScalarAdapters);
                    break;
                case 1:
                    bool = boolFromJson2;
                    strFromJson2 = C46463b.f186415i.fromJson(reader, customScalarAdapters);
                    break;
                case 2:
                    bool = boolFromJson2;
                    strFromJson3 = C46463b.f186415i.fromJson(reader, customScalarAdapters);
                    break;
                case 3:
                    bool = boolFromJson2;
                    strFromJson4 = C46463b.f186415i.fromJson(reader, customScalarAdapters);
                    break;
                case 4:
                    bool = boolFromJson2;
                    strFromJson5 = C46463b.f186407a.fromJson(reader, customScalarAdapters);
                    break;
                case 5:
                    bool = boolFromJson2;
                    strFromJson6 = C46463b.f186415i.fromJson(reader, customScalarAdapters);
                    break;
                case 6:
                    bool = boolFromJson2;
                    list = (List) C46463b.m146338b(C46463b.m146337a(C46463b.f186407a)).fromJson(reader, customScalarAdapters);
                    break;
                case 7:
                    bool = boolFromJson2;
                    strFromJson7 = C46463b.f186415i.fromJson(reader, customScalarAdapters);
                    break;
                case 8:
                    bool = boolFromJson2;
                    list2 = (List) C46463b.m146338b(C46463b.m146337a(C46463b.f186407a)).fromJson(reader, customScalarAdapters);
                    break;
                case 9:
                    boolFromJson = C46463b.f186412f.fromJson(reader, customScalarAdapters);
                    continue;
                case 10:
                    boolFromJson2 = C46463b.f186412f.fromJson(reader, customScalarAdapters);
                    continue;
                default:
                    Boolean bool2 = boolFromJson2;
                    if (strFromJson5 == null) {
                        C46471f.m146418a(reader, "accessibilityPrice");
                        throw new KotlinNothingValueException();
                    }
                    if (boolFromJson == null) {
                        C46471f.m146418a(reader, "isPointsFirst");
                        throw new KotlinNothingValueException();
                    }
                    boolean zBooleanValue = boolFromJson.booleanValue();
                    if (bool2 != null) {
                        return new EgdsPriceLockup(strFromJson, strFromJson2, strFromJson3, strFromJson4, strFromJson5, strFromJson6, list, strFromJson7, list2, zBooleanValue, bool2.booleanValue());
                    }
                    C46471f.m146418a(reader, "isStrikeThroughFirst");
                    throw new KotlinNothingValueException();
            }
            boolFromJson2 = bool;
        }
    }

    @Override // ma.InterfaceC46460a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public void toJson(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, @NotNull EgdsPriceLockup value) throws IOException {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        Intrinsics.checkNotNullParameter(value, "value");
        writer.mo193593r0("leadingCaption");
        C46496r0<String> c46496r0 = C46463b.f186415i;
        c46496r0.toJson(writer, customScalarAdapters, value.getLeadingCaption());
        writer.mo193593r0("lockupPrice");
        c46496r0.toJson(writer, customScalarAdapters, value.getLockupPrice());
        writer.mo193593r0("lockupFormattedPoints");
        c46496r0.toJson(writer, customScalarAdapters, value.getLockupFormattedPoints());
        writer.mo193593r0("strikeThroughPrice");
        c46496r0.toJson(writer, customScalarAdapters, value.getStrikeThroughPrice());
        writer.mo193593r0("accessibilityPrice");
        InterfaceC46460a<String> interfaceC46460a = C46463b.f186407a;
        interfaceC46460a.toJson(writer, customScalarAdapters, value.getAccessibilityPrice());
        writer.mo193593r0("accessibilityStrikeThroughDialogTrigger");
        c46496r0.toJson(writer, customScalarAdapters, value.getAccessibilityStrikeThroughDialogTrigger());
        writer.mo193593r0("priceSubtextFirst");
        C46463b.m146338b(C46463b.m146337a(interfaceC46460a)).toJson(writer, customScalarAdapters, value.m88148g());
        writer.mo193593r0("priceSubtextBold");
        c46496r0.toJson(writer, customScalarAdapters, value.getPriceSubtextBold());
        writer.mo193593r0("priceSubtextStandard");
        C46463b.m146338b(C46463b.m146337a(interfaceC46460a)).toJson(writer, customScalarAdapters, value.m88149h());
        writer.mo193593r0("isPointsFirst");
        InterfaceC46460a<Boolean> interfaceC46460a2 = C46463b.f186412f;
        interfaceC46460a2.toJson(writer, customScalarAdapters, Boolean.valueOf(value.getIsPointsFirst()));
        writer.mo193593r0("isStrikeThroughFirst");
        interfaceC46460a2.toJson(writer, customScalarAdapters, Boolean.valueOf(value.getIsStrikeThroughFirst()));
    }
}
