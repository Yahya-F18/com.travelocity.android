package p714wr;

import com.expedia.bookings.utils.Constants;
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
import ma.InterfaceC46460a;
import nd0.C54252he;
import org.jetbrains.annotations.NotNull;
import p714wr.FlightsPhraseDialogNode;
import qa.InterfaceC62144f;
import qa.InterfaceC62145g;

/* compiled from: FlightsPhraseDialogNodeImpl_ResponseAdapter.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, m122960d2 = {"Lwr/yb;", "Lma/a;", "Lwr/ub;", "<init>", "()V", "Lqa/f;", "reader", "Lma/c0;", "customScalarAdapters", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lqa/f;Lma/c0;)Lwr/ub;", "Lqa/g;", "writer", "value", "", "b", "(Lqa/g;Lma/c0;Lwr/ub;)V", "", "", "Ljava/util/List;", "getRESPONSE_NAMES", "()Ljava/util/List;", "RESPONSE_NAMES", "flights_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: wr.yb */
/* loaded from: classes14.dex */
public final class C80771yb implements InterfaceC46460a<FlightsPhraseDialogNode> {

    /* renamed from: a */
    @NotNull
    public static final C80771yb f333795a = new C80771yb();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<String> RESPONSE_NAMES = C41063f.m123530q("__typename", Constants.HOTEL_FILTER_ACCESSIBILITY, "actionableIcon", "analytics", "dialog", "styles", TextNodeElement.JSON_PROPERTY_TEXT);

    /* renamed from: c */
    public static final int f333797c = 8;

    @Override // ma.InterfaceC46460a
    @NotNull
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public FlightsPhraseDialogNode fromJson(@NotNull InterfaceC62144f reader, @NotNull C46466c0 customScalarAdapters) throws IOException {
        Intrinsics.checkNotNullParameter(reader, "reader");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        String strFromJson = null;
        String strFromJson2 = null;
        FlightsPhraseDialogNode.ActionableIcon actionableIcon = null;
        FlightsPhraseDialogNode.Analytics analytics = null;
        FlightsPhraseDialogNode.Dialog dialog = null;
        List listFromJson = null;
        String strFromJson3 = null;
        while (true) {
            switch (reader.selectName(RESPONSE_NAMES)) {
                case 0:
                    strFromJson = C46463b.f186407a.fromJson(reader, customScalarAdapters);
                    break;
                case 1:
                    strFromJson2 = C46463b.f186415i.fromJson(reader, customScalarAdapters);
                    break;
                case 2:
                    actionableIcon = (FlightsPhraseDialogNode.ActionableIcon) C46463b.m146338b(C46463b.m146339c(C80708vb.f333583a, true)).fromJson(reader, customScalarAdapters);
                    break;
                case 3:
                    analytics = (FlightsPhraseDialogNode.Analytics) C46463b.m146339c(C80729wb.f333662a, true).fromJson(reader, customScalarAdapters);
                    break;
                case 4:
                    dialog = (FlightsPhraseDialogNode.Dialog) C46463b.m146339c(C80750xb.f333741a, true).fromJson(reader, customScalarAdapters);
                    break;
                case 5:
                    listFromJson = C46463b.m146337a(C54252he.f216646a).fromJson(reader, customScalarAdapters);
                    break;
                case 6:
                    strFromJson3 = C46463b.f186407a.fromJson(reader, customScalarAdapters);
                    break;
                default:
                    if (strFromJson == null) {
                        C46471f.m146418a(reader, "__typename");
                        throw new KotlinNothingValueException();
                    }
                    if (analytics == null) {
                        C46471f.m146418a(reader, "analytics");
                        throw new KotlinNothingValueException();
                    }
                    if (dialog == null) {
                        C46471f.m146418a(reader, "dialog");
                        throw new KotlinNothingValueException();
                    }
                    if (listFromJson == null) {
                        C46471f.m146418a(reader, "styles");
                        throw new KotlinNothingValueException();
                    }
                    if (strFromJson3 != null) {
                        return new FlightsPhraseDialogNode(strFromJson, strFromJson2, actionableIcon, analytics, dialog, listFromJson, strFromJson3);
                    }
                    C46471f.m146418a(reader, TextNodeElement.JSON_PROPERTY_TEXT);
                    throw new KotlinNothingValueException();
            }
        }
    }

    @Override // ma.InterfaceC46460a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public void toJson(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, @NotNull FlightsPhraseDialogNode value) throws IOException {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        Intrinsics.checkNotNullParameter(value, "value");
        writer.mo193593r0("__typename");
        InterfaceC46460a<String> interfaceC46460a = C46463b.f186407a;
        interfaceC46460a.toJson(writer, customScalarAdapters, value.get__typename());
        writer.mo193593r0(Constants.HOTEL_FILTER_ACCESSIBILITY);
        C46463b.f186415i.toJson(writer, customScalarAdapters, value.getAccessibility());
        writer.mo193593r0("actionableIcon");
        C46463b.m146338b(C46463b.m146339c(C80708vb.f333583a, true)).toJson(writer, customScalarAdapters, value.getActionableIcon());
        writer.mo193593r0("analytics");
        C46463b.m146339c(C80729wb.f333662a, true).toJson(writer, customScalarAdapters, value.getAnalytics());
        writer.mo193593r0("dialog");
        C46463b.m146339c(C80750xb.f333741a, true).toJson(writer, customScalarAdapters, value.getDialog());
        writer.mo193593r0("styles");
        C46463b.m146337a(C54252he.f216646a).toJson(writer, customScalarAdapters, value.m255277e());
        writer.mo193593r0(TextNodeElement.JSON_PROPERTY_TEXT);
        interfaceC46460a.toJson(writer, customScalarAdapters, value.getText());
    }
}
