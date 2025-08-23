package re;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.TextNodeElement;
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
import re.EgdsTextGraphicFragment;

/* compiled from: EgdsTextGraphicFragmentImpl_ResponseAdapter.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, m122960d2 = {"Lre/pu;", "Lma/a;", "Lre/ju$e;", "<init>", "()V", "Lqa/f;", "reader", "Lma/c0;", "customScalarAdapters", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lqa/f;Lma/c0;)Lre/ju$e;", "Lqa/g;", "writer", "value", "", "b", "(Lqa/g;Lma/c0;Lre/ju$e;)V", "", "", "Ljava/util/List;", "getRESPONSE_NAMES", "()Ljava/util/List;", "RESPONSE_NAMES", "bex-api-schema_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: re.pu */
/* loaded from: classes13.dex */
public final class C64842pu implements InterfaceC46460a<EgdsTextGraphicFragment.OnEGDSCardinalLocalizedText> {

    /* renamed from: a */
    @NotNull
    public static final C64842pu f259301a = new C64842pu();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<String> RESPONSE_NAMES = C41063f.m123530q(TextNodeElement.JSON_PROPERTY_TEXT, "accessibilityText", "egdsElementId", "models", "templates");

    @Override // ma.InterfaceC46460a
    @NotNull
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public EgdsTextGraphicFragment.OnEGDSCardinalLocalizedText fromJson(@NotNull InterfaceC62144f reader, @NotNull C46466c0 customScalarAdapters) throws IOException {
        Intrinsics.checkNotNullParameter(reader, "reader");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        String strFromJson = null;
        String strFromJson2 = null;
        String strFromJson3 = null;
        List listFromJson = null;
        List listFromJson2 = null;
        while (true) {
            int iSelectName = reader.selectName(RESPONSE_NAMES);
            if (iSelectName == 0) {
                strFromJson = C46463b.f186407a.fromJson(reader, customScalarAdapters);
            } else if (iSelectName == 1) {
                strFromJson2 = C46463b.f186415i.fromJson(reader, customScalarAdapters);
            } else if (iSelectName == 2) {
                strFromJson3 = C46463b.f186415i.fromJson(reader, customScalarAdapters);
            } else if (iSelectName == 3) {
                listFromJson = C46463b.m146337a(C46463b.m146340d(C64669mu.f258500a, false, 1, null)).fromJson(reader, customScalarAdapters);
            } else {
                if (iSelectName != 4) {
                    break;
                }
                listFromJson2 = C46463b.m146337a(C46463b.m146340d(C64968su.f259929a, false, 1, null)).fromJson(reader, customScalarAdapters);
            }
        }
        if (strFromJson == null) {
            C46471f.m146418a(reader, TextNodeElement.JSON_PROPERTY_TEXT);
            throw new KotlinNothingValueException();
        }
        if (listFromJson == null) {
            C46471f.m146418a(reader, "models");
            throw new KotlinNothingValueException();
        }
        if (listFromJson2 != null) {
            return new EgdsTextGraphicFragment.OnEGDSCardinalLocalizedText(strFromJson, strFromJson2, strFromJson3, listFromJson, listFromJson2);
        }
        C46471f.m146418a(reader, "templates");
        throw new KotlinNothingValueException();
    }

    @Override // ma.InterfaceC46460a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public void toJson(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, @NotNull EgdsTextGraphicFragment.OnEGDSCardinalLocalizedText value) throws IOException {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        Intrinsics.checkNotNullParameter(value, "value");
        writer.mo193593r0(TextNodeElement.JSON_PROPERTY_TEXT);
        C46463b.f186407a.toJson(writer, customScalarAdapters, value.getText());
        writer.mo193593r0("accessibilityText");
        C46496r0<String> c46496r0 = C46463b.f186415i;
        c46496r0.toJson(writer, customScalarAdapters, value.getAccessibilityText());
        writer.mo193593r0("egdsElementId");
        c46496r0.toJson(writer, customScalarAdapters, value.getEgdsElementId());
        writer.mo193593r0("models");
        C46463b.m146337a(C46463b.m146340d(C64669mu.f258500a, false, 1, null)).toJson(writer, customScalarAdapters, value.m201132c());
        writer.mo193593r0("templates");
        C46463b.m146337a(C46463b.m146340d(C64968su.f259929a, false, 1, null)).toJson(writer, customScalarAdapters, value.m201133d());
    }
}
