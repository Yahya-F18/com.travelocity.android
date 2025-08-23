package tm;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys;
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
import tm.UniversalProfileInformationBasicForm;

/* compiled from: UniversalProfileInformationBasicFormImpl_ResponseAdapter.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, m122960d2 = {"Ltm/y8;", "Lma/a;", "Ltm/q8;", "<init>", "()V", "Lqa/f;", "reader", "Lma/c0;", "customScalarAdapters", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lqa/f;Lma/c0;)Ltm/q8;", "Lqa/g;", "writer", "value", "", "b", "(Lqa/g;Lma/c0;Ltm/q8;)V", "", "", "Ljava/util/List;", "getRESPONSE_NAMES", "()Ljava/util/List;", "RESPONSE_NAMES", "customer-profile_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: tm.y8 */
/* loaded from: classes14.dex */
public final class C73630y8 implements InterfaceC46460a<UniversalProfileInformationBasicForm> {

    /* renamed from: a */
    @NotNull
    public static final C73630y8 f297411a = new C73630y8();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<String> RESPONSE_NAMES = C41063f.m123530q("heading", "content", "errorSummary", "saveButton", "cancelButton", OTUXParamsKeys.OT_UX_CLOSE_BUTTON, "impression", "title");

    /* renamed from: c */
    public static final int f297413c = 8;

    @Override // ma.InterfaceC46460a
    @NotNull
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public UniversalProfileInformationBasicForm fromJson(@NotNull InterfaceC62144f reader, @NotNull C46466c0 customScalarAdapters) throws IOException {
        Intrinsics.checkNotNullParameter(reader, "reader");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        UniversalProfileInformationBasicForm.Heading heading = null;
        List listFromJson = null;
        UniversalProfileInformationBasicForm.ErrorSummary errorSummary = null;
        UniversalProfileInformationBasicForm.SaveButton saveButton = null;
        UniversalProfileInformationBasicForm.CancelButton cancelButton = null;
        UniversalProfileInformationBasicForm.CloseButton closeButton = null;
        UniversalProfileInformationBasicForm.Impression impression = null;
        String strFromJson = null;
        while (true) {
            switch (reader.selectName(RESPONSE_NAMES)) {
                case 0:
                    heading = (UniversalProfileInformationBasicForm.Heading) C46463b.m146339c(C73582v8.f297250a, true).fromJson(reader, customScalarAdapters);
                    break;
                case 1:
                    listFromJson = C46463b.m146337a(C46463b.m146339c(C73550t8.f297124a, true)).fromJson(reader, customScalarAdapters);
                    break;
                case 2:
                    errorSummary = (UniversalProfileInformationBasicForm.ErrorSummary) C46463b.m146338b(C46463b.m146339c(C73566u8.f297185a, true)).fromJson(reader, customScalarAdapters);
                    break;
                case 3:
                    saveButton = (UniversalProfileInformationBasicForm.SaveButton) C46463b.m146338b(C46463b.m146339c(C73614x8.f297360a, true)).fromJson(reader, customScalarAdapters);
                    break;
                case 4:
                    cancelButton = (UniversalProfileInformationBasicForm.CancelButton) C46463b.m146338b(C46463b.m146339c(C73518r8.f296998a, true)).fromJson(reader, customScalarAdapters);
                    break;
                case 5:
                    closeButton = (UniversalProfileInformationBasicForm.CloseButton) C46463b.m146338b(C46463b.m146339c(C73534s8.f297062a, true)).fromJson(reader, customScalarAdapters);
                    break;
                case 6:
                    impression = (UniversalProfileInformationBasicForm.Impression) C46463b.m146339c(C73598w8.f297310a, true).fromJson(reader, customScalarAdapters);
                    break;
                case 7:
                    strFromJson = C46463b.f186407a.fromJson(reader, customScalarAdapters);
                    break;
                default:
                    if (heading == null) {
                        C46471f.m146418a(reader, "heading");
                        throw new KotlinNothingValueException();
                    }
                    if (listFromJson == null) {
                        C46471f.m146418a(reader, "content");
                        throw new KotlinNothingValueException();
                    }
                    if (impression == null) {
                        C46471f.m146418a(reader, "impression");
                        throw new KotlinNothingValueException();
                    }
                    if (strFromJson != null) {
                        return new UniversalProfileInformationBasicForm(heading, listFromJson, errorSummary, saveButton, cancelButton, closeButton, impression, strFromJson);
                    }
                    C46471f.m146418a(reader, "title");
                    throw new KotlinNothingValueException();
            }
        }
    }

    @Override // ma.InterfaceC46460a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public void toJson(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, @NotNull UniversalProfileInformationBasicForm value) throws IOException {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        Intrinsics.checkNotNullParameter(value, "value");
        writer.mo193593r0("heading");
        C46463b.m146339c(C73582v8.f297250a, true).toJson(writer, customScalarAdapters, value.getHeading());
        writer.mo193593r0("content");
        C46463b.m146337a(C46463b.m146339c(C73550t8.f297124a, true)).toJson(writer, customScalarAdapters, value.m231731c());
        writer.mo193593r0("errorSummary");
        C46463b.m146338b(C46463b.m146339c(C73566u8.f297185a, true)).toJson(writer, customScalarAdapters, value.getErrorSummary());
        writer.mo193593r0("saveButton");
        C46463b.m146338b(C46463b.m146339c(C73614x8.f297360a, true)).toJson(writer, customScalarAdapters, value.getSaveButton());
        writer.mo193593r0("cancelButton");
        C46463b.m146338b(C46463b.m146339c(C73518r8.f296998a, true)).toJson(writer, customScalarAdapters, value.getCancelButton());
        writer.mo193593r0(OTUXParamsKeys.OT_UX_CLOSE_BUTTON);
        C46463b.m146338b(C46463b.m146339c(C73534s8.f297062a, true)).toJson(writer, customScalarAdapters, value.getCloseButton());
        writer.mo193593r0("impression");
        C46463b.m146339c(C73598w8.f297310a, true).toJson(writer, customScalarAdapters, value.getImpression());
        writer.mo193593r0("title");
        C46463b.f186407a.toJson(writer, customScalarAdapters, value.getTitle());
    }
}
