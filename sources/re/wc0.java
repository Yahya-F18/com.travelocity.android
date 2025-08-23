package re;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.IconElement;
import com.expediagroup.p150ui.platform.mojo.protocol.model.ImageElement;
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
import re.SduiInlineNotification;

/* compiled from: SduiInlineNotificationImpl_ResponseAdapter.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, m122960d2 = {"Lre/wc0;", "Lma/a;", "Lre/kc0$l;", "<init>", "()V", "Lqa/f;", "reader", "Lma/c0;", "customScalarAdapters", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lqa/f;Lma/c0;)Lre/kc0$l;", "Lqa/g;", "writer", "value", "", "b", "(Lqa/g;Lma/c0;Lre/kc0$l;)V", "", "", "Ljava/util/List;", "getRESPONSE_NAMES", "()Ljava/util/List;", "RESPONSE_NAMES", "customer_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes13.dex */
public final class wc0 implements InterfaceC46460a<SduiInlineNotification.Link> {

    /* renamed from: a */
    @NotNull
    public static final wc0 f260815a = new wc0();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<String> RESPONSE_NAMES = C41063f.m123530q(TextNodeElement.JSON_PROPERTY_TEXT, "uri", "id", "actions", IconElement.JSON_PROPERTY_ICON, ImageElement.JSON_PROPERTY_ACCESSIBILITY_LABEL);

    /* renamed from: c */
    public static final int f260817c = 8;

    @Override // ma.InterfaceC46460a
    @NotNull
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public SduiInlineNotification.Link fromJson(@NotNull InterfaceC62144f reader, @NotNull C46466c0 customScalarAdapters) throws IOException {
        Intrinsics.checkNotNullParameter(reader, "reader");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        String strFromJson = null;
        SduiInlineNotification.Uri1 uri1 = null;
        String strFromJson2 = null;
        List list = null;
        SduiInlineNotification.Icon icon = null;
        String strFromJson3 = null;
        while (true) {
            int iSelectName = reader.selectName(RESPONSE_NAMES);
            if (iSelectName == 0) {
                strFromJson = C46463b.f186407a.fromJson(reader, customScalarAdapters);
            } else if (iSelectName == 1) {
                uri1 = (SduiInlineNotification.Uri1) C46463b.m146338b(C46463b.m146340d(ed0.f256582a, false, 1, null)).fromJson(reader, customScalarAdapters);
            } else if (iSelectName == 2) {
                strFromJson2 = C46463b.f186415i.fromJson(reader, customScalarAdapters);
            } else if (iSelectName == 3) {
                list = (List) C46463b.m146338b(C46463b.m146337a(C46463b.m146339c(lc0.f258208a, true))).fromJson(reader, customScalarAdapters);
            } else if (iSelectName == 4) {
                icon = (SduiInlineNotification.Icon) C46463b.m146338b(C46463b.m146340d(uc0.f260339a, false, 1, null)).fromJson(reader, customScalarAdapters);
            } else {
                if (iSelectName != 5) {
                    break;
                }
                strFromJson3 = C46463b.f186415i.fromJson(reader, customScalarAdapters);
            }
        }
        if (strFromJson != null) {
            return new SduiInlineNotification.Link(strFromJson, uri1, strFromJson2, list, icon, strFromJson3);
        }
        C46471f.m146418a(reader, TextNodeElement.JSON_PROPERTY_TEXT);
        throw new KotlinNothingValueException();
    }

    @Override // ma.InterfaceC46460a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public void toJson(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, @NotNull SduiInlineNotification.Link value) throws IOException {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        Intrinsics.checkNotNullParameter(value, "value");
        writer.mo193593r0(TextNodeElement.JSON_PROPERTY_TEXT);
        C46463b.f186407a.toJson(writer, customScalarAdapters, value.getText());
        writer.mo193593r0("uri");
        C46463b.m146338b(C46463b.m146340d(ed0.f256582a, false, 1, null)).toJson(writer, customScalarAdapters, value.getUri());
        writer.mo193593r0("id");
        C46496r0<String> c46496r0 = C46463b.f186415i;
        c46496r0.toJson(writer, customScalarAdapters, value.getId());
        writer.mo193593r0("actions");
        C46463b.m146338b(C46463b.m146337a(C46463b.m146339c(lc0.f258208a, true))).toJson(writer, customScalarAdapters, value.m201249b());
        writer.mo193593r0(IconElement.JSON_PROPERTY_ICON);
        C46463b.m146338b(C46463b.m146340d(uc0.f260339a, false, 1, null)).toJson(writer, customScalarAdapters, value.getIcon());
        writer.mo193593r0(ImageElement.JSON_PROPERTY_ACCESSIBILITY_LABEL);
        c46496r0.toJson(writer, customScalarAdapters, value.getAccessibilityLabel());
    }
}
