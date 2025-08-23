package p378kc;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expedia.productdetails.navigation.ProductDetailsNavigationKt;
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
import p378kc.AffiliatesCollectionItemForm;
import qa.InterfaceC62144f;
import qa.InterfaceC62145g;

/* compiled from: AffiliatesCollectionItemFormImpl_ResponseAdapter.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, m122960d2 = {"Lkc/b6;", "Lma/a;", "Lkc/a6;", "<init>", "()V", "Lqa/f;", "reader", "Lma/c0;", "customScalarAdapters", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lqa/f;Lma/c0;)Lkc/a6;", "Lqa/g;", "writer", "value", "", "b", "(Lqa/g;Lma/c0;Lkc/a6;)V", "", "", "Ljava/util/List;", "getRESPONSE_NAMES", "()Ljava/util/List;", "RESPONSE_NAMES", "affiliate_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: kc.b6 */
/* loaded from: classes12.dex */
public final class C39178b6 implements InterfaceC46460a<AffiliatesCollectionItemForm> {

    /* renamed from: a */
    @NotNull
    public static final C39178b6 f151916a = new C39178b6();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<String> RESPONSE_NAMES = C41063f.m123530q("dismissButton", "saveButton", "formTitle", "name", "descriptionField", ProductDetailsNavigationKt.PRODUCT_DETAILS_IMAGE_ARG);

    /* renamed from: c */
    public static final int f151918c = 8;

    @Override // ma.InterfaceC46460a
    @NotNull
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public AffiliatesCollectionItemForm fromJson(@NotNull InterfaceC62144f reader, @NotNull C46466c0 customScalarAdapters) throws IOException {
        Intrinsics.checkNotNullParameter(reader, "reader");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        AffiliatesCollectionItemForm.DismissButton dismissButton = null;
        AffiliatesCollectionItemForm.SaveButton saveButton = null;
        String strFromJson = null;
        String strFromJson2 = null;
        AffiliatesCollectionItemForm.DescriptionField descriptionField = null;
        AffiliatesCollectionItemForm.Image image = null;
        while (true) {
            int iSelectName = reader.selectName(RESPONSE_NAMES);
            if (iSelectName == 0) {
                dismissButton = (AffiliatesCollectionItemForm.DismissButton) C46463b.m146339c(C39251d6.f152243a, true).fromJson(reader, customScalarAdapters);
            } else if (iSelectName == 1) {
                saveButton = (AffiliatesCollectionItemForm.SaveButton) C46463b.m146339c(C39361g6.f152659a, true).fromJson(reader, customScalarAdapters);
            } else if (iSelectName == 2) {
                strFromJson = C46463b.f186407a.fromJson(reader, customScalarAdapters);
            } else if (iSelectName == 3) {
                strFromJson2 = C46463b.f186407a.fromJson(reader, customScalarAdapters);
            } else if (iSelectName == 4) {
                descriptionField = (AffiliatesCollectionItemForm.DescriptionField) C46463b.m146340d(C39214c6.f152076a, false, 1, null).fromJson(reader, customScalarAdapters);
            } else {
                if (iSelectName != 5) {
                    break;
                }
                image = (AffiliatesCollectionItemForm.Image) C46463b.m146339c(C39287e6.f152382a, true).fromJson(reader, customScalarAdapters);
            }
        }
        if (dismissButton == null) {
            C46471f.m146418a(reader, "dismissButton");
            throw new KotlinNothingValueException();
        }
        if (saveButton == null) {
            C46471f.m146418a(reader, "saveButton");
            throw new KotlinNothingValueException();
        }
        if (strFromJson == null) {
            C46471f.m146418a(reader, "formTitle");
            throw new KotlinNothingValueException();
        }
        if (strFromJson2 == null) {
            C46471f.m146418a(reader, "name");
            throw new KotlinNothingValueException();
        }
        if (descriptionField == null) {
            C46471f.m146418a(reader, "descriptionField");
            throw new KotlinNothingValueException();
        }
        if (image != null) {
            return new AffiliatesCollectionItemForm(dismissButton, saveButton, strFromJson, strFromJson2, descriptionField, image);
        }
        C46471f.m146418a(reader, ProductDetailsNavigationKt.PRODUCT_DETAILS_IMAGE_ARG);
        throw new KotlinNothingValueException();
    }

    @Override // ma.InterfaceC46460a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public void toJson(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, @NotNull AffiliatesCollectionItemForm value) throws IOException {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        Intrinsics.checkNotNullParameter(value, "value");
        writer.mo193593r0("dismissButton");
        C46463b.m146339c(C39251d6.f152243a, true).toJson(writer, customScalarAdapters, value.getDismissButton());
        writer.mo193593r0("saveButton");
        C46463b.m146339c(C39361g6.f152659a, true).toJson(writer, customScalarAdapters, value.getSaveButton());
        writer.mo193593r0("formTitle");
        InterfaceC46460a<String> interfaceC46460a = C46463b.f186407a;
        interfaceC46460a.toJson(writer, customScalarAdapters, value.getFormTitle());
        writer.mo193593r0("name");
        interfaceC46460a.toJson(writer, customScalarAdapters, value.getName());
        writer.mo193593r0("descriptionField");
        C46463b.m146340d(C39214c6.f152076a, false, 1, null).toJson(writer, customScalarAdapters, value.getDescriptionField());
        writer.mo193593r0(ProductDetailsNavigationKt.PRODUCT_DETAILS_IMAGE_ARG);
        C46463b.m146339c(C39287e6.f152382a, true).toJson(writer, customScalarAdapters, value.getImage());
    }
}
