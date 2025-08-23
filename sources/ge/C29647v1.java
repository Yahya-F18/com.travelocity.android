package ge;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.TextNodeElement;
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

/* compiled from: EgdsCardinalLocalizedTextImpl_ResponseAdapter.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, m122960d2 = {"Lge/v1;", "Lma/a;", "Lge/t1;", "<init>", "()V", "Lqa/f;", "reader", "Lma/c0;", "customScalarAdapters", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lqa/f;Lma/c0;)Lge/t1;", "Lqa/g;", "writer", "value", "", "b", "(Lqa/g;Lma/c0;Lge/t1;)V", "", "", "Ljava/util/List;", "getRESPONSE_NAMES", "()Ljava/util/List;", "RESPONSE_NAMES", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: ge.v1 */
/* loaded from: classes12.dex */
public final class C29647v1 implements InterfaceC46460a<EgdsCardinalLocalizedText> {

    /* renamed from: a */
    @NotNull
    public static final C29647v1 f110623a = new C29647v1();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<String> RESPONSE_NAMES = C41063f.m123530q("egdsElementId", "models", "templates", "secondaryTemplates", "accessibilityTemplates", TextNodeElement.JSON_PROPERTY_TEXT);

    @Override // ma.InterfaceC46460a
    @NotNull
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public EgdsCardinalLocalizedText fromJson(@NotNull InterfaceC62144f reader, @NotNull C46466c0 customScalarAdapters) {
        Intrinsics.checkNotNullParameter(reader, "reader");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        String strFromJson = null;
        List listFromJson = null;
        List listFromJson2 = null;
        List list = null;
        List list2 = null;
        String strFromJson2 = null;
        while (true) {
            int iSelectName = reader.selectName(RESPONSE_NAMES);
            if (iSelectName == 0) {
                strFromJson = C46463b.f186415i.fromJson(reader, customScalarAdapters);
            } else if (iSelectName == 1) {
                listFromJson = C46463b.m146337a(C46463b.m146339c(C29660w1.f110663a, true)).fromJson(reader, customScalarAdapters);
            } else if (iSelectName == 2) {
                listFromJson2 = C46463b.m146337a(C46463b.m146339c(C29686y1.f110740a, true)).fromJson(reader, customScalarAdapters);
            } else if (iSelectName == 3) {
                list = (List) C46463b.m146338b(C46463b.m146337a(C46463b.m146339c(C29673x1.f110705a, true))).fromJson(reader, customScalarAdapters);
            } else if (iSelectName == 4) {
                list2 = (List) C46463b.m146338b(C46463b.m146337a(C46463b.m146339c(C29634u1.f110567a, true))).fromJson(reader, customScalarAdapters);
            } else {
                if (iSelectName != 5) {
                    break;
                }
                strFromJson2 = C46463b.f186407a.fromJson(reader, customScalarAdapters);
            }
        }
        if (listFromJson == null) {
            C46471f.m146418a(reader, "models");
            throw new KotlinNothingValueException();
        }
        if (listFromJson2 == null) {
            C46471f.m146418a(reader, "templates");
            throw new KotlinNothingValueException();
        }
        if (strFromJson2 != null) {
            return new EgdsCardinalLocalizedText(strFromJson, listFromJson, listFromJson2, list, list2, strFromJson2);
        }
        C46471f.m146418a(reader, TextNodeElement.JSON_PROPERTY_TEXT);
        throw new KotlinNothingValueException();
    }

    @Override // ma.InterfaceC46460a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public void toJson(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, @NotNull EgdsCardinalLocalizedText value) {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        Intrinsics.checkNotNullParameter(value, "value");
        writer.mo193593r0("egdsElementId");
        C46463b.f186415i.toJson(writer, customScalarAdapters, value.getEgdsElementId());
        writer.mo193593r0("models");
        C46463b.m146337a(C46463b.m146339c(C29660w1.f110663a, true)).toJson(writer, customScalarAdapters, value.m88234c());
        writer.mo193593r0("templates");
        C46463b.m146337a(C46463b.m146339c(C29686y1.f110740a, true)).toJson(writer, customScalarAdapters, value.m88236e());
        writer.mo193593r0("secondaryTemplates");
        C46463b.m146338b(C46463b.m146337a(C46463b.m146339c(C29673x1.f110705a, true))).toJson(writer, customScalarAdapters, value.m88235d());
        writer.mo193593r0("accessibilityTemplates");
        C46463b.m146338b(C46463b.m146337a(C46463b.m146339c(C29634u1.f110567a, true))).toJson(writer, customScalarAdapters, value.m88232a());
        writer.mo193593r0(TextNodeElement.JSON_PROPERTY_TEXT);
        C46463b.f186407a.toJson(writer, customScalarAdapters, value.getText());
    }
}
