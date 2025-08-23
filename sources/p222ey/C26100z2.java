package p222ey;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys;
import com.salesforce.marketingcloud.notifications.NotificationMessage;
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
import md0.ku4;
import nd0.C54566py;
import org.jetbrains.annotations.NotNull;
import p222ey.UniversalProfileCompletenessModulePrompt;
import qa.InterfaceC62144f;
import qa.InterfaceC62145g;

/* compiled from: UniversalProfileCompletenessModulePromptImpl_ResponseAdapter.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, m122960d2 = {"Ley/z2;", "Lma/a;", "Ley/u2;", "<init>", "()V", "Lqa/f;", "reader", "Lma/c0;", "customScalarAdapters", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lqa/f;Lma/c0;)Ley/u2;", "Lqa/g;", "writer", "value", "", "b", "(Lqa/g;Lma/c0;Ley/u2;)V", "", "", "Ljava/util/List;", "getRESPONSE_NAMES", "()Ljava/util/List;", "RESPONSE_NAMES", "customer-profile_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: ey.z2 */
/* loaded from: classes15.dex */
public final class C26100z2 implements InterfaceC46460a<UniversalProfileCompletenessModulePrompt> {

    /* renamed from: a */
    @NotNull
    public static final C26100z2 f94572a = new C26100z2();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<String> RESPONSE_NAMES = C41063f.m123530q("__typename", "type", "title", NotificationMessage.NOTIF_KEY_SUB_TITLE, "graphic", OTUXParamsKeys.OT_UX_BUTTONS, "action");

    /* renamed from: c */
    public static final int f94574c = 8;

    @Override // ma.InterfaceC46460a
    @NotNull
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public UniversalProfileCompletenessModulePrompt fromJson(@NotNull InterfaceC62144f reader, @NotNull C46466c0 customScalarAdapters) throws IOException {
        Intrinsics.checkNotNullParameter(reader, "reader");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        String strFromJson = null;
        ku4 ku4VarFromJson = null;
        String strFromJson2 = null;
        String strFromJson3 = null;
        UniversalProfileCompletenessModulePrompt.Graphic graphic = null;
        List listFromJson = null;
        UniversalProfileCompletenessModulePrompt.Action action = null;
        while (true) {
            switch (reader.selectName(RESPONSE_NAMES)) {
                case 0:
                    strFromJson = C46463b.f186407a.fromJson(reader, customScalarAdapters);
                    break;
                case 1:
                    ku4VarFromJson = C54566py.f216966a.fromJson(reader, customScalarAdapters);
                    break;
                case 2:
                    strFromJson2 = C46463b.f186407a.fromJson(reader, customScalarAdapters);
                    break;
                case 3:
                    strFromJson3 = C46463b.f186407a.fromJson(reader, customScalarAdapters);
                    break;
                case 4:
                    graphic = (UniversalProfileCompletenessModulePrompt.Graphic) C46463b.m146339c(C26095y2.f94557a, true).fromJson(reader, customScalarAdapters);
                    break;
                case 5:
                    listFromJson = C46463b.m146337a(C46463b.m146339c(C26090x2.f94542a, true)).fromJson(reader, customScalarAdapters);
                    break;
                case 6:
                    action = (UniversalProfileCompletenessModulePrompt.Action) C46463b.m146338b(C46463b.m146340d(C26080v2.f94501a, false, 1, null)).fromJson(reader, customScalarAdapters);
                    break;
                default:
                    if (strFromJson == null) {
                        C46471f.m146418a(reader, "__typename");
                        throw new KotlinNothingValueException();
                    }
                    if (ku4VarFromJson == null) {
                        C46471f.m146418a(reader, "type");
                        throw new KotlinNothingValueException();
                    }
                    if (strFromJson2 == null) {
                        C46471f.m146418a(reader, "title");
                        throw new KotlinNothingValueException();
                    }
                    if (strFromJson3 == null) {
                        C46471f.m146418a(reader, NotificationMessage.NOTIF_KEY_SUB_TITLE);
                        throw new KotlinNothingValueException();
                    }
                    if (graphic == null) {
                        C46471f.m146418a(reader, "graphic");
                        throw new KotlinNothingValueException();
                    }
                    if (listFromJson != null) {
                        return new UniversalProfileCompletenessModulePrompt(strFromJson, ku4VarFromJson, strFromJson2, strFromJson3, graphic, listFromJson, action);
                    }
                    C46471f.m146418a(reader, OTUXParamsKeys.OT_UX_BUTTONS);
                    throw new KotlinNothingValueException();
            }
        }
    }

    @Override // ma.InterfaceC46460a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public void toJson(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, @NotNull UniversalProfileCompletenessModulePrompt value) throws IOException {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        Intrinsics.checkNotNullParameter(value, "value");
        writer.mo193593r0("__typename");
        InterfaceC46460a<String> interfaceC46460a = C46463b.f186407a;
        interfaceC46460a.toJson(writer, customScalarAdapters, value.get__typename());
        writer.mo193593r0("type");
        C54566py.f216966a.toJson(writer, customScalarAdapters, value.getType());
        writer.mo193593r0("title");
        interfaceC46460a.toJson(writer, customScalarAdapters, value.getTitle());
        writer.mo193593r0(NotificationMessage.NOTIF_KEY_SUB_TITLE);
        interfaceC46460a.toJson(writer, customScalarAdapters, value.getSubtitle());
        writer.mo193593r0("graphic");
        C46463b.m146339c(C26095y2.f94557a, true).toJson(writer, customScalarAdapters, value.getGraphic());
        writer.mo193593r0(OTUXParamsKeys.OT_UX_BUTTONS);
        C46463b.m146337a(C46463b.m146339c(C26090x2.f94542a, true)).toJson(writer, customScalarAdapters, value.m77317b());
        writer.mo193593r0("action");
        C46463b.m146338b(C46463b.m146340d(C26080v2.f94501a, false, 1, null)).toJson(writer, customScalarAdapters, value.getAction());
    }
}
