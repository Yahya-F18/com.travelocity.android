package p378kc;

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
import ma.InterfaceC46460a;
import org.jetbrains.annotations.NotNull;
import p378kc.CreateCollectionForm;
import qa.InterfaceC62144f;
import qa.InterfaceC62145g;

/* compiled from: CreateCollectionFormImpl_ResponseAdapter.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, m122960d2 = {"Lkc/sx;", "Lma/a;", "Lkc/ox;", "<init>", "()V", "Lqa/f;", "reader", "Lma/c0;", "customScalarAdapters", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lqa/f;Lma/c0;)Lkc/ox;", "Lqa/g;", "writer", "value", "", "b", "(Lqa/g;Lma/c0;Lkc/ox;)V", "", "", "Ljava/util/List;", "getRESPONSE_NAMES", "()Ljava/util/List;", "RESPONSE_NAMES", "affiliate_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: kc.sx */
/* loaded from: classes12.dex */
public final class C39830sx implements InterfaceC46460a<CreateCollectionForm> {

    /* renamed from: a */
    @NotNull
    public static final C39830sx f154740a = new C39830sx();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<String> RESPONSE_NAMES = C41063f.m123530q("formTitle", "nameField", "descriptionField", "dismissButton", "formDescription", "saveButton", "visibilityField");

    /* renamed from: c */
    public static final int f154742c = 8;

    @Override // ma.InterfaceC46460a
    @NotNull
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public CreateCollectionForm fromJson(@NotNull InterfaceC62144f reader, @NotNull C46466c0 customScalarAdapters) throws IOException {
        Intrinsics.checkNotNullParameter(reader, "reader");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        String strFromJson = null;
        CreateCollectionForm.NameField nameField = null;
        CreateCollectionForm.DescriptionField descriptionField = null;
        CreateCollectionForm.DismissButton dismissButton = null;
        CreateCollectionForm.FormDescription formDescription = null;
        CreateCollectionForm.SaveButton saveButton = null;
        CreateCollectionForm.VisibilityField visibilityField = null;
        while (true) {
            switch (reader.selectName(RESPONSE_NAMES)) {
                case 0:
                    strFromJson = C46463b.f186407a.fromJson(reader, customScalarAdapters);
                    break;
                case 1:
                    nameField = (CreateCollectionForm.NameField) C46463b.m146339c(C39169ay.f151886a, true).fromJson(reader, customScalarAdapters);
                    break;
                case 2:
                    descriptionField = (CreateCollectionForm.DescriptionField) C46463b.m146339c(C39867tx.f154893a, true).fromJson(reader, customScalarAdapters);
                    break;
                case 3:
                    dismissButton = (CreateCollectionForm.DismissButton) C46463b.m146339c(C39904ux.f155016a, true).fromJson(reader, customScalarAdapters);
                    break;
                case 4:
                    formDescription = (CreateCollectionForm.FormDescription) C46463b.m146340d(C39941vx.f155197a, false, 1, null).fromJson(reader, customScalarAdapters);
                    break;
                case 5:
                    saveButton = (CreateCollectionForm.SaveButton) C46463b.m146339c(C39242cy.f152183a, true).fromJson(reader, customScalarAdapters);
                    break;
                case 6:
                    visibilityField = (CreateCollectionForm.VisibilityField) C46463b.m146338b(C46463b.m146340d(C39352fy.f152625a, false, 1, null)).fromJson(reader, customScalarAdapters);
                    break;
                default:
                    if (strFromJson == null) {
                        C46471f.m146418a(reader, "formTitle");
                        throw new KotlinNothingValueException();
                    }
                    if (nameField == null) {
                        C46471f.m146418a(reader, "nameField");
                        throw new KotlinNothingValueException();
                    }
                    if (descriptionField == null) {
                        C46471f.m146418a(reader, "descriptionField");
                        throw new KotlinNothingValueException();
                    }
                    if (dismissButton == null) {
                        C46471f.m146418a(reader, "dismissButton");
                        throw new KotlinNothingValueException();
                    }
                    if (formDescription == null) {
                        C46471f.m146418a(reader, "formDescription");
                        throw new KotlinNothingValueException();
                    }
                    if (saveButton != null) {
                        return new CreateCollectionForm(strFromJson, nameField, descriptionField, dismissButton, formDescription, saveButton, visibilityField);
                    }
                    C46471f.m146418a(reader, "saveButton");
                    throw new KotlinNothingValueException();
            }
        }
    }

    @Override // ma.InterfaceC46460a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public void toJson(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, @NotNull CreateCollectionForm value) throws IOException {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        Intrinsics.checkNotNullParameter(value, "value");
        writer.mo193593r0("formTitle");
        C46463b.f186407a.toJson(writer, customScalarAdapters, value.getFormTitle());
        writer.mo193593r0("nameField");
        C46463b.m146339c(C39169ay.f151886a, true).toJson(writer, customScalarAdapters, value.getNameField());
        writer.mo193593r0("descriptionField");
        C46463b.m146339c(C39867tx.f154893a, true).toJson(writer, customScalarAdapters, value.getDescriptionField());
        writer.mo193593r0("dismissButton");
        C46463b.m146339c(C39904ux.f155016a, true).toJson(writer, customScalarAdapters, value.getDismissButton());
        writer.mo193593r0("formDescription");
        C46463b.m146340d(C39941vx.f155197a, false, 1, null).toJson(writer, customScalarAdapters, value.getFormDescription());
        writer.mo193593r0("saveButton");
        C46463b.m146339c(C39242cy.f152183a, true).toJson(writer, customScalarAdapters, value.getSaveButton());
        writer.mo193593r0("visibilityField");
        C46463b.m146338b(C46463b.m146340d(C39352fy.f152625a, false, 1, null)).toJson(writer, customScalarAdapters, value.getVisibilityField());
    }
}
