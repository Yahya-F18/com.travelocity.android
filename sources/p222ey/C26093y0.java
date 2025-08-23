package p222ey;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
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
import p222ey.UniversalProfileAvatarCropComponentFragment;
import qa.InterfaceC62144f;
import qa.InterfaceC62145g;

/* compiled from: UniversalProfileAvatarCropComponentFragmentImpl_ResponseAdapter.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, m122960d2 = {"Ley/y0;", "Lma/a;", "Ley/k0;", "<init>", "()V", "Lqa/f;", "reader", "Lma/c0;", "customScalarAdapters", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lqa/f;Lma/c0;)Ley/k0;", "Lqa/g;", "writer", "value", "", "b", "(Lqa/g;Lma/c0;Ley/k0;)V", "", "", "Ljava/util/List;", "getRESPONSE_NAMES", "()Ljava/util/List;", "RESPONSE_NAMES", "customer-profile_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: ey.y0 */
/* loaded from: classes15.dex */
public final class C26093y0 implements InterfaceC46460a<UniversalProfileAvatarCropComponentFragment> {

    /* renamed from: a */
    @NotNull
    public static final C26093y0 f94551a = new C26093y0();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<String> RESPONSE_NAMES = C41063f.m123530q("__typename", "analytics", "choosePhotoButton", "discardUpdatesDialog", "imageCropper", "imageUploadConfiguration", "saveButton", "maxFileSizeValidation", "maxImageDimensionsValidation", "uploadFailureError", "uploadingText");

    /* renamed from: c */
    public static final int f94553c = 8;

    @Override // ma.InterfaceC46460a
    @NotNull
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public UniversalProfileAvatarCropComponentFragment fromJson(@NotNull InterfaceC62144f reader, @NotNull C46466c0 customScalarAdapters) {
        Intrinsics.checkNotNullParameter(reader, "reader");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        String strFromJson = null;
        List listFromJson = null;
        UniversalProfileAvatarCropComponentFragment.ChoosePhotoButton choosePhotoButton = null;
        UniversalProfileAvatarCropComponentFragment.DiscardUpdatesDialog discardUpdatesDialog = null;
        UniversalProfileAvatarCropComponentFragment.ImageCropper imageCropper = null;
        UniversalProfileAvatarCropComponentFragment.ImageUploadConfiguration imageUploadConfiguration = null;
        UniversalProfileAvatarCropComponentFragment.SaveButton saveButton = null;
        UniversalProfileAvatarCropComponentFragment.MaxFileSizeValidation maxFileSizeValidation = null;
        UniversalProfileAvatarCropComponentFragment.MaxImageDimensionsValidation maxImageDimensionsValidation = null;
        UniversalProfileAvatarCropComponentFragment.UploadFailureError uploadFailureError = null;
        String strFromJson2 = null;
        while (true) {
            switch (reader.selectName(RESPONSE_NAMES)) {
                case 0:
                    strFromJson = C46463b.f186407a.fromJson(reader, customScalarAdapters);
                    break;
                case 1:
                    listFromJson = C46463b.m146337a(C46463b.m146339c(C26033m0.f94288a, true)).fromJson(reader, customScalarAdapters);
                    break;
                case 2:
                    choosePhotoButton = (UniversalProfileAvatarCropComponentFragment.ChoosePhotoButton) C46463b.m146339c(C26038n0.f94315a, true).fromJson(reader, customScalarAdapters);
                    break;
                case 3:
                    discardUpdatesDialog = (UniversalProfileAvatarCropComponentFragment.DiscardUpdatesDialog) C46463b.m146339c(C26043o0.f94330a, true).fromJson(reader, customScalarAdapters);
                    break;
                case 4:
                    imageCropper = (UniversalProfileAvatarCropComponentFragment.ImageCropper) C46463b.m146339c(C26063s0.f94438a, true).fromJson(reader, customScalarAdapters);
                    break;
                case 5:
                    imageUploadConfiguration = (UniversalProfileAvatarCropComponentFragment.ImageUploadConfiguration) C46463b.m146339c(C26073u0.f94468a, true).fromJson(reader, customScalarAdapters);
                    break;
                case 6:
                    saveButton = (UniversalProfileAvatarCropComponentFragment.SaveButton) C46463b.m146339c(C26088x0.f94536a, true).fromJson(reader, customScalarAdapters);
                    break;
                case 7:
                    maxFileSizeValidation = (UniversalProfileAvatarCropComponentFragment.MaxFileSizeValidation) C46463b.m146340d(C26078v0.f94495a, false, 1, null).fromJson(reader, customScalarAdapters);
                    break;
                case 8:
                    maxImageDimensionsValidation = (UniversalProfileAvatarCropComponentFragment.MaxImageDimensionsValidation) C46463b.m146340d(C26083w0.f94513a, false, 1, null).fromJson(reader, customScalarAdapters);
                    break;
                case 9:
                    uploadFailureError = (UniversalProfileAvatarCropComponentFragment.UploadFailureError) C46463b.m146340d(C26098z0.f94566a, false, 1, null).fromJson(reader, customScalarAdapters);
                    break;
                case 10:
                    strFromJson2 = C46463b.f186407a.fromJson(reader, customScalarAdapters);
                    break;
                default:
                    if (strFromJson == null) {
                        C46471f.m146418a(reader, "__typename");
                        throw new KotlinNothingValueException();
                    }
                    if (listFromJson == null) {
                        C46471f.m146418a(reader, "analytics");
                        throw new KotlinNothingValueException();
                    }
                    if (choosePhotoButton == null) {
                        C46471f.m146418a(reader, "choosePhotoButton");
                        throw new KotlinNothingValueException();
                    }
                    if (discardUpdatesDialog == null) {
                        C46471f.m146418a(reader, "discardUpdatesDialog");
                        throw new KotlinNothingValueException();
                    }
                    if (imageCropper == null) {
                        C46471f.m146418a(reader, "imageCropper");
                        throw new KotlinNothingValueException();
                    }
                    if (imageUploadConfiguration == null) {
                        C46471f.m146418a(reader, "imageUploadConfiguration");
                        throw new KotlinNothingValueException();
                    }
                    if (saveButton == null) {
                        C46471f.m146418a(reader, "saveButton");
                        throw new KotlinNothingValueException();
                    }
                    if (maxFileSizeValidation == null) {
                        C46471f.m146418a(reader, "maxFileSizeValidation");
                        throw new KotlinNothingValueException();
                    }
                    if (maxImageDimensionsValidation == null) {
                        C46471f.m146418a(reader, "maxImageDimensionsValidation");
                        throw new KotlinNothingValueException();
                    }
                    if (uploadFailureError == null) {
                        C46471f.m146418a(reader, "uploadFailureError");
                        throw new KotlinNothingValueException();
                    }
                    if (strFromJson2 != null) {
                        return new UniversalProfileAvatarCropComponentFragment(strFromJson, listFromJson, choosePhotoButton, discardUpdatesDialog, imageCropper, imageUploadConfiguration, saveButton, maxFileSizeValidation, maxImageDimensionsValidation, uploadFailureError, strFromJson2);
                    }
                    C46471f.m146418a(reader, "uploadingText");
                    throw new KotlinNothingValueException();
            }
        }
    }

    @Override // ma.InterfaceC46460a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public void toJson(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, @NotNull UniversalProfileAvatarCropComponentFragment value) {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        Intrinsics.checkNotNullParameter(value, "value");
        writer.mo193593r0("__typename");
        InterfaceC46460a<String> interfaceC46460a = C46463b.f186407a;
        interfaceC46460a.toJson(writer, customScalarAdapters, value.get__typename());
        writer.mo193593r0("analytics");
        C46463b.m146337a(C46463b.m146339c(C26033m0.f94288a, true)).toJson(writer, customScalarAdapters, value.m77104a());
        writer.mo193593r0("choosePhotoButton");
        C46463b.m146339c(C26038n0.f94315a, true).toJson(writer, customScalarAdapters, value.getChoosePhotoButton());
        writer.mo193593r0("discardUpdatesDialog");
        C46463b.m146339c(C26043o0.f94330a, true).toJson(writer, customScalarAdapters, value.getDiscardUpdatesDialog());
        writer.mo193593r0("imageCropper");
        C46463b.m146339c(C26063s0.f94438a, true).toJson(writer, customScalarAdapters, value.getImageCropper());
        writer.mo193593r0("imageUploadConfiguration");
        C46463b.m146339c(C26073u0.f94468a, true).toJson(writer, customScalarAdapters, value.getImageUploadConfiguration());
        writer.mo193593r0("saveButton");
        C46463b.m146339c(C26088x0.f94536a, true).toJson(writer, customScalarAdapters, value.getSaveButton());
        writer.mo193593r0("maxFileSizeValidation");
        C46463b.m146340d(C26078v0.f94495a, false, 1, null).toJson(writer, customScalarAdapters, value.getMaxFileSizeValidation());
        writer.mo193593r0("maxImageDimensionsValidation");
        C46463b.m146340d(C26083w0.f94513a, false, 1, null).toJson(writer, customScalarAdapters, value.getMaxImageDimensionsValidation());
        writer.mo193593r0("uploadFailureError");
        C46463b.m146340d(C26098z0.f94566a, false, 1, null).toJson(writer, customScalarAdapters, value.getUploadFailureError());
        writer.mo193593r0("uploadingText");
        interfaceC46460a.toJson(writer, customScalarAdapters, value.getUploadingText());
    }
}
