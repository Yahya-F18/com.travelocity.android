package lg1;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.IconElement;
import com.expediagroup.p150ui.platform.mojo.protocol.model.TextNodeElement;
import java.io.IOException;
import java.util.List;
import kotlin.KotlinNothingValueException;
import kotlin.Metadata;
import kotlin.collections.C41063f;
import kotlin.jvm.internal.Intrinsics;
import lg1.CommunicationCenterNotificationUserAction;
import ma.C46463b;
import ma.C46466c0;
import ma.C46471f;
import ma.InterfaceC46460a;
import md0.i30;
import nd0.C54574q5;
import org.jetbrains.annotations.NotNull;
import qa.InterfaceC62144f;
import qa.InterfaceC62145g;

/* compiled from: CommunicationCenterNotificationUserActionImpl_ResponseAdapter.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, m122960d2 = {"Llg1/s2;", "Lma/a;", "Llg1/r2;", "<init>", "()V", "Lqa/f;", "reader", "Lma/c0;", "customScalarAdapters", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lqa/f;Lma/c0;)Llg1/r2;", "Lqa/g;", "writer", "value", "", "b", "(Lqa/g;Lma/c0;Llg1/r2;)V", "", "", "Ljava/util/List;", "getRESPONSE_NAMES", "()Ljava/util/List;", "RESPONSE_NAMES", "communication-center_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: lg1.s2 */
/* loaded from: classes17.dex */
public final class C43938s2 implements InterfaceC46460a<CommunicationCenterNotificationUserAction> {

    /* renamed from: a */
    @NotNull
    public static final C43938s2 f176259a = new C43938s2();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<String> RESPONSE_NAMES = C41063f.m123530q(IconElement.JSON_PROPERTY_ICON, "revealActions", "secondaryText", TextNodeElement.JSON_PROPERTY_TEXT, "type");

    /* renamed from: c */
    public static final int f176261c = 8;

    @Override // ma.InterfaceC46460a
    @NotNull
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public CommunicationCenterNotificationUserAction fromJson(@NotNull InterfaceC62144f reader, @NotNull C46466c0 customScalarAdapters) throws IOException {
        Intrinsics.checkNotNullParameter(reader, "reader");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        CommunicationCenterNotificationUserAction.Icon icon = null;
        List list = null;
        CommunicationCenterNotificationUserAction.SecondaryText secondaryText = null;
        CommunicationCenterNotificationUserAction.Text text = null;
        i30 i30VarFromJson = null;
        while (true) {
            int iSelectName = reader.selectName(RESPONSE_NAMES);
            if (iSelectName == 0) {
                icon = (CommunicationCenterNotificationUserAction.Icon) C46463b.m146338b(C46463b.m146339c(C43943t2.f176287a, true)).fromJson(reader, customScalarAdapters);
            } else if (iSelectName == 1) {
                list = (List) C46463b.m146338b(C46463b.m146337a(C46463b.m146339c(C43948u2.f176302a, true))).fromJson(reader, customScalarAdapters);
            } else if (iSelectName == 2) {
                secondaryText = (CommunicationCenterNotificationUserAction.SecondaryText) C46463b.m146338b(C46463b.m146339c(C43953v2.f176320a, true)).fromJson(reader, customScalarAdapters);
            } else if (iSelectName == 3) {
                text = (CommunicationCenterNotificationUserAction.Text) C46463b.m146339c(C43958w2.f176335a, true).fromJson(reader, customScalarAdapters);
            } else {
                if (iSelectName != 4) {
                    break;
                }
                i30VarFromJson = C54574q5.f216974a.fromJson(reader, customScalarAdapters);
            }
        }
        if (text == null) {
            C46471f.m146418a(reader, TextNodeElement.JSON_PROPERTY_TEXT);
            throw new KotlinNothingValueException();
        }
        if (i30VarFromJson != null) {
            return new CommunicationCenterNotificationUserAction(icon, list, secondaryText, text, i30VarFromJson);
        }
        C46471f.m146418a(reader, "type");
        throw new KotlinNothingValueException();
    }

    @Override // ma.InterfaceC46460a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public void toJson(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, @NotNull CommunicationCenterNotificationUserAction value) throws IOException {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        Intrinsics.checkNotNullParameter(value, "value");
        writer.mo193593r0(IconElement.JSON_PROPERTY_ICON);
        C46463b.m146338b(C46463b.m146339c(C43943t2.f176287a, true)).toJson(writer, customScalarAdapters, value.getIcon());
        writer.mo193593r0("revealActions");
        C46463b.m146338b(C46463b.m146337a(C46463b.m146339c(C43948u2.f176302a, true))).toJson(writer, customScalarAdapters, value.m138114b());
        writer.mo193593r0("secondaryText");
        C46463b.m146338b(C46463b.m146339c(C43953v2.f176320a, true)).toJson(writer, customScalarAdapters, value.getSecondaryText());
        writer.mo193593r0(TextNodeElement.JSON_PROPERTY_TEXT);
        C46463b.m146339c(C43958w2.f176335a, true).toJson(writer, customScalarAdapters, value.getText());
        writer.mo193593r0("type");
        C54574q5.f216974a.toJson(writer, customScalarAdapters, value.getType());
    }
}
