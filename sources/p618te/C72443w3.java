package p618te;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.IconElement;
import com.expediagroup.p150ui.platform.mojo.protocol.model.ImageElement;
import com.expediagroup.p150ui.platform.mojo.protocol.model.PillElement;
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
import p618te.VacMenuButtonListItem;
import qa.InterfaceC62144f;
import qa.InterfaceC62145g;

/* compiled from: VacMenuButtonListItemImpl_ResponseAdapter.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, m122960d2 = {"Lte/w3;", "Lma/a;", "Lte/s3;", "<init>", "()V", "Lqa/f;", "reader", "Lma/c0;", "customScalarAdapters", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lqa/f;Lma/c0;)Lte/s3;", "Lqa/g;", "writer", "value", "", "b", "(Lqa/g;Lma/c0;Lte/s3;)V", "", "", "Ljava/util/List;", "getRESPONSE_NAMES", "()Ljava/util/List;", "RESPONSE_NAMES", "virtual-agent_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: te.w3 */
/* loaded from: classes13.dex */
public final class C72443w3 implements InterfaceC46460a<VacMenuButtonListItem> {

    /* renamed from: a */
    @NotNull
    public static final C72443w3 f290724a = new C72443w3();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<String> RESPONSE_NAMES = C41063f.m123530q(ImageElement.JSON_PROPERTY_ACCESSIBILITY_LABEL, "action", IconElement.JSON_PROPERTY_ICON, "id", PillElement.JSON_PROPERTY_LABEL, "analytics");

    /* renamed from: c */
    public static final int f290726c = 8;

    @Override // ma.InterfaceC46460a
    @NotNull
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public VacMenuButtonListItem fromJson(@NotNull InterfaceC62144f reader, @NotNull C46466c0 customScalarAdapters) throws IOException {
        Intrinsics.checkNotNullParameter(reader, "reader");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        String strFromJson = null;
        VacMenuButtonListItem.Action action = null;
        VacMenuButtonListItem.Icon icon = null;
        String strFromJson2 = null;
        String strFromJson3 = null;
        List listFromJson = null;
        while (true) {
            int iSelectName = reader.selectName(RESPONSE_NAMES);
            if (iSelectName == 0) {
                strFromJson = C46463b.f186415i.fromJson(reader, customScalarAdapters);
            } else if (iSelectName == 1) {
                action = (VacMenuButtonListItem.Action) C46463b.m146338b(C46463b.m146339c(C72410t3.f290577a, true)).fromJson(reader, customScalarAdapters);
            } else if (iSelectName == 2) {
                icon = (VacMenuButtonListItem.Icon) C46463b.m146339c(C72432v3.f290687a, true).fromJson(reader, customScalarAdapters);
            } else if (iSelectName == 3) {
                strFromJson2 = C46463b.f186407a.fromJson(reader, customScalarAdapters);
            } else if (iSelectName == 4) {
                strFromJson3 = C46463b.f186407a.fromJson(reader, customScalarAdapters);
            } else {
                if (iSelectName != 5) {
                    break;
                }
                listFromJson = C46463b.m146337a(C46463b.m146338b(C46463b.m146339c(C72421u3.f290647a, true))).fromJson(reader, customScalarAdapters);
            }
        }
        if (icon == null) {
            C46471f.m146418a(reader, IconElement.JSON_PROPERTY_ICON);
            throw new KotlinNothingValueException();
        }
        if (strFromJson2 == null) {
            C46471f.m146418a(reader, "id");
            throw new KotlinNothingValueException();
        }
        if (strFromJson3 == null) {
            C46471f.m146418a(reader, PillElement.JSON_PROPERTY_LABEL);
            throw new KotlinNothingValueException();
        }
        if (listFromJson != null) {
            return new VacMenuButtonListItem(strFromJson, action, icon, strFromJson2, strFromJson3, listFromJson);
        }
        C46471f.m146418a(reader, "analytics");
        throw new KotlinNothingValueException();
    }

    @Override // ma.InterfaceC46460a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public void toJson(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, @NotNull VacMenuButtonListItem value) throws IOException {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        Intrinsics.checkNotNullParameter(value, "value");
        writer.mo193593r0(ImageElement.JSON_PROPERTY_ACCESSIBILITY_LABEL);
        C46463b.f186415i.toJson(writer, customScalarAdapters, value.getAccessibilityLabel());
        writer.mo193593r0("action");
        C46463b.m146338b(C46463b.m146339c(C72410t3.f290577a, true)).toJson(writer, customScalarAdapters, value.getAction());
        writer.mo193593r0(IconElement.JSON_PROPERTY_ICON);
        C46463b.m146339c(C72432v3.f290687a, true).toJson(writer, customScalarAdapters, value.getIcon());
        writer.mo193593r0("id");
        InterfaceC46460a<String> interfaceC46460a = C46463b.f186407a;
        interfaceC46460a.toJson(writer, customScalarAdapters, value.getId());
        writer.mo193593r0(PillElement.JSON_PROPERTY_LABEL);
        interfaceC46460a.toJson(writer, customScalarAdapters, value.getLabel());
        writer.mo193593r0("analytics");
        C46463b.m146337a(C46463b.m146338b(C46463b.m146339c(C72421u3.f290647a, true))).toJson(writer, customScalarAdapters, value.m226154c());
    }
}
