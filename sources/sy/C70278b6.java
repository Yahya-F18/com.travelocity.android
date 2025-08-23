package sy;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.IconElement;
import com.expediagroup.p150ui.platform.mojo.protocol.model.ImageElement;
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
import md0.o12;
import nd0.C54699tj;
import org.jetbrains.annotations.NotNull;
import qa.InterfaceC62144f;
import qa.InterfaceC62145g;
import sy.LodgingDialogTriggerMessage;

/* compiled from: LodgingDialogTriggerMessageImpl_ResponseAdapter.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, m122960d2 = {"Lsy/b6;", "Lma/a;", "Lsy/y5;", "<init>", "()V", "Lqa/f;", "reader", "Lma/c0;", "customScalarAdapters", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lqa/f;Lma/c0;)Lsy/y5;", "Lqa/g;", "writer", "value", "", "b", "(Lqa/g;Lma/c0;Lsy/y5;)V", "", "", "Ljava/util/List;", "getRESPONSE_NAMES", "()Ljava/util/List;", "RESPONSE_NAMES", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: sy.b6 */
/* loaded from: classes15.dex */
public final class C70278b6 implements InterfaceC46460a<LodgingDialogTriggerMessage> {

    /* renamed from: a */
    @NotNull
    public static final C70278b6 f281508a = new C70278b6();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<String> RESPONSE_NAMES = C41063f.m123530q("clientSideAnalytics", IconElement.JSON_PROPERTY_ICON, "theme", "value", "secondaryValue", ImageElement.JSON_PROPERTY_ACCESSIBILITY_LABEL);

    @Override // ma.InterfaceC46460a
    @NotNull
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public LodgingDialogTriggerMessage fromJson(@NotNull InterfaceC62144f reader, @NotNull C46466c0 customScalarAdapters) throws IOException {
        Intrinsics.checkNotNullParameter(reader, "reader");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        LodgingDialogTriggerMessage.ClientSideAnalytics clientSideAnalytics = null;
        LodgingDialogTriggerMessage.Icon icon = null;
        o12 o12Var = null;
        String strFromJson = null;
        String strFromJson2 = null;
        String strFromJson3 = null;
        while (true) {
            int iSelectName = reader.selectName(RESPONSE_NAMES);
            if (iSelectName == 0) {
                clientSideAnalytics = (LodgingDialogTriggerMessage.ClientSideAnalytics) C46463b.m146338b(C46463b.m146339c(C71167z5.f285184a, true)).fromJson(reader, customScalarAdapters);
            } else if (iSelectName == 1) {
                icon = (LodgingDialogTriggerMessage.Icon) C46463b.m146338b(C46463b.m146339c(C70240a6.f281393a, true)).fromJson(reader, customScalarAdapters);
            } else if (iSelectName == 2) {
                o12Var = (o12) C46463b.m146338b(C54699tj.f217099a).fromJson(reader, customScalarAdapters);
            } else if (iSelectName == 3) {
                strFromJson = C46463b.f186407a.fromJson(reader, customScalarAdapters);
            } else if (iSelectName == 4) {
                strFromJson2 = C46463b.f186415i.fromJson(reader, customScalarAdapters);
            } else {
                if (iSelectName != 5) {
                    break;
                }
                strFromJson3 = C46463b.f186415i.fromJson(reader, customScalarAdapters);
            }
        }
        if (strFromJson != null) {
            return new LodgingDialogTriggerMessage(clientSideAnalytics, icon, o12Var, strFromJson, strFromJson2, strFromJson3);
        }
        C46471f.m146418a(reader, "value");
        throw new KotlinNothingValueException();
    }

    @Override // ma.InterfaceC46460a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public void toJson(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, @NotNull LodgingDialogTriggerMessage value) throws IOException {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        Intrinsics.checkNotNullParameter(value, "value");
        writer.mo193593r0("clientSideAnalytics");
        C46463b.m146338b(C46463b.m146339c(C71167z5.f285184a, true)).toJson(writer, customScalarAdapters, value.getClientSideAnalytics());
        writer.mo193593r0(IconElement.JSON_PROPERTY_ICON);
        C46463b.m146338b(C46463b.m146339c(C70240a6.f281393a, true)).toJson(writer, customScalarAdapters, value.getIcon());
        writer.mo193593r0("theme");
        C46463b.m146338b(C54699tj.f217099a).toJson(writer, customScalarAdapters, value.getTheme());
        writer.mo193593r0("value");
        C46463b.f186407a.toJson(writer, customScalarAdapters, value.getValue());
        writer.mo193593r0("secondaryValue");
        C46496r0<String> c46496r0 = C46463b.f186415i;
        c46496r0.toJson(writer, customScalarAdapters, value.getSecondaryValue());
        writer.mo193593r0(ImageElement.JSON_PROPERTY_ACCESSIBILITY_LABEL);
        c46496r0.toJson(writer, customScalarAdapters, value.getAccessibilityLabel());
    }
}
