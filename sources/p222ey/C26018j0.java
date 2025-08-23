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
import p222ey.UniversalProfileAvatarChangeComponentFragment;
import qa.InterfaceC62144f;
import qa.InterfaceC62145g;

/* compiled from: UniversalProfileAvatarChangeComponentFragmentImpl_ResponseAdapter.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, m122960d2 = {"Ley/j0;", "Lma/a;", "Ley/s;", "<init>", "()V", "Lqa/f;", "reader", "Lma/c0;", "customScalarAdapters", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lqa/f;Lma/c0;)Ley/s;", "Lqa/g;", "writer", "value", "", "b", "(Lqa/g;Lma/c0;Ley/s;)V", "", "", "Ljava/util/List;", "getRESPONSE_NAMES", "()Ljava/util/List;", "RESPONSE_NAMES", "customer-profile_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: ey.j0 */
/* loaded from: classes15.dex */
public final class C26018j0 implements InterfaceC46460a<UniversalProfileAvatarChangeComponentFragment> {

    /* renamed from: a */
    @NotNull
    public static final C26018j0 f94206a = new C26018j0();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<String> RESPONSE_NAMES = C41063f.m123530q("analytics", "avatar", "appPermission", "choosePhotoButton", "choosePhotoSheet", "acceptedFileFormatsValidation", "minFileSizeValidation", "minImageDimensionsValidation");

    /* renamed from: c */
    public static final int f94208c = 8;

    @Override // ma.InterfaceC46460a
    @NotNull
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public UniversalProfileAvatarChangeComponentFragment fromJson(@NotNull InterfaceC62144f reader, @NotNull C46466c0 customScalarAdapters) {
        Intrinsics.checkNotNullParameter(reader, "reader");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        List listFromJson = null;
        UniversalProfileAvatarChangeComponentFragment.Avatar avatar = null;
        UniversalProfileAvatarChangeComponentFragment.AppPermission appPermission = null;
        UniversalProfileAvatarChangeComponentFragment.ChoosePhotoButton choosePhotoButton = null;
        UniversalProfileAvatarChangeComponentFragment.ChoosePhotoSheet choosePhotoSheet = null;
        UniversalProfileAvatarChangeComponentFragment.AcceptedFileFormatsValidation acceptedFileFormatsValidation = null;
        UniversalProfileAvatarChangeComponentFragment.MinFileSizeValidation minFileSizeValidation = null;
        UniversalProfileAvatarChangeComponentFragment.MinImageDimensionsValidation minImageDimensionsValidation = null;
        while (true) {
            switch (reader.selectName(RESPONSE_NAMES)) {
                case 0:
                    listFromJson = C46463b.m146337a(C46463b.m146339c(C26082w.f94510a, true)).fromJson(reader, customScalarAdapters);
                    break;
                case 1:
                    avatar = (UniversalProfileAvatarChangeComponentFragment.Avatar) C46463b.m146339c(C26092y.f94548a, true).fromJson(reader, customScalarAdapters);
                    break;
                case 2:
                    appPermission = (UniversalProfileAvatarChangeComponentFragment.AppPermission) C46463b.m146340d(C26087x.f94533a, false, 1, null).fromJson(reader, customScalarAdapters);
                    break;
                case 3:
                    choosePhotoButton = (UniversalProfileAvatarChangeComponentFragment.ChoosePhotoButton) C46463b.m146339c(C25968a0.f94009a, true).fromJson(reader, customScalarAdapters);
                    break;
                case 4:
                    choosePhotoSheet = (UniversalProfileAvatarChangeComponentFragment.ChoosePhotoSheet) C46463b.m146338b(C46463b.m146339c(C25974b0.f94034a, true)).fromJson(reader, customScalarAdapters);
                    break;
                case 5:
                    acceptedFileFormatsValidation = (UniversalProfileAvatarChangeComponentFragment.AcceptedFileFormatsValidation) C46463b.m146340d(C26067t.f94450a, false, 1, null).fromJson(reader, customScalarAdapters);
                    break;
                case 6:
                    minFileSizeValidation = (UniversalProfileAvatarChangeComponentFragment.MinFileSizeValidation) C46463b.m146338b(C46463b.m146340d(C26003g0.f94128a, false, 1, null)).fromJson(reader, customScalarAdapters);
                    break;
                case 7:
                    minImageDimensionsValidation = (UniversalProfileAvatarChangeComponentFragment.MinImageDimensionsValidation) C46463b.m146340d(C26008h0.f94163a, false, 1, null).fromJson(reader, customScalarAdapters);
                    break;
                default:
                    if (listFromJson == null) {
                        C46471f.m146418a(reader, "analytics");
                        throw new KotlinNothingValueException();
                    }
                    if (avatar == null) {
                        C46471f.m146418a(reader, "avatar");
                        throw new KotlinNothingValueException();
                    }
                    if (appPermission == null) {
                        C46471f.m146418a(reader, "appPermission");
                        throw new KotlinNothingValueException();
                    }
                    if (choosePhotoButton == null) {
                        C46471f.m146418a(reader, "choosePhotoButton");
                        throw new KotlinNothingValueException();
                    }
                    if (acceptedFileFormatsValidation == null) {
                        C46471f.m146418a(reader, "acceptedFileFormatsValidation");
                        throw new KotlinNothingValueException();
                    }
                    if (minImageDimensionsValidation != null) {
                        return new UniversalProfileAvatarChangeComponentFragment(listFromJson, avatar, appPermission, choosePhotoButton, choosePhotoSheet, acceptedFileFormatsValidation, minFileSizeValidation, minImageDimensionsValidation);
                    }
                    C46471f.m146418a(reader, "minImageDimensionsValidation");
                    throw new KotlinNothingValueException();
            }
        }
    }

    @Override // ma.InterfaceC46460a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public void toJson(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, @NotNull UniversalProfileAvatarChangeComponentFragment value) {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        Intrinsics.checkNotNullParameter(value, "value");
        writer.mo193593r0("analytics");
        C46463b.m146337a(C46463b.m146339c(C26082w.f94510a, true)).toJson(writer, customScalarAdapters, value.m77252b());
        writer.mo193593r0("avatar");
        C46463b.m146339c(C26092y.f94548a, true).toJson(writer, customScalarAdapters, value.getAvatar());
        writer.mo193593r0("appPermission");
        C46463b.m146340d(C26087x.f94533a, false, 1, null).toJson(writer, customScalarAdapters, value.getAppPermission());
        writer.mo193593r0("choosePhotoButton");
        C46463b.m146339c(C25968a0.f94009a, true).toJson(writer, customScalarAdapters, value.getChoosePhotoButton());
        writer.mo193593r0("choosePhotoSheet");
        C46463b.m146338b(C46463b.m146339c(C25974b0.f94034a, true)).toJson(writer, customScalarAdapters, value.getChoosePhotoSheet());
        writer.mo193593r0("acceptedFileFormatsValidation");
        C46463b.m146340d(C26067t.f94450a, false, 1, null).toJson(writer, customScalarAdapters, value.getAcceptedFileFormatsValidation());
        writer.mo193593r0("minFileSizeValidation");
        C46463b.m146338b(C46463b.m146340d(C26003g0.f94128a, false, 1, null)).toJson(writer, customScalarAdapters, value.getMinFileSizeValidation());
        writer.mo193593r0("minImageDimensionsValidation");
        C46463b.m146340d(C26008h0.f94163a, false, 1, null).toJson(writer, customScalarAdapters, value.getMinImageDimensionsValidation());
    }
}
