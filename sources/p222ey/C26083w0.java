package p222ey;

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
import p222ey.UniversalProfileAvatarCropComponentFragment;
import qa.InterfaceC62144f;
import qa.InterfaceC62145g;

/* compiled from: UniversalProfileAvatarCropComponentFragmentImpl_ResponseAdapter.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, m122960d2 = {"Ley/w0;", "Lma/a;", "Ley/k0$l;", "<init>", "()V", "Lqa/f;", "reader", "Lma/c0;", "customScalarAdapters", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lqa/f;Lma/c0;)Ley/k0$l;", "Lqa/g;", "writer", "value", "", "b", "(Lqa/g;Lma/c0;Ley/k0$l;)V", "", "", "Ljava/util/List;", "getRESPONSE_NAMES", "()Ljava/util/List;", "RESPONSE_NAMES", "customer-profile_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: ey.w0 */
/* loaded from: classes15.dex */
public final class C26083w0 implements InterfaceC46460a<UniversalProfileAvatarCropComponentFragment.MaxImageDimensionsValidation> {

    /* renamed from: a */
    @NotNull
    public static final C26083w0 f94513a = new C26083w0();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<String> RESPONSE_NAMES = C41063f.m123530q("imageDimensions", "errorSummary");

    /* renamed from: c */
    public static final int f94515c = 8;

    @Override // ma.InterfaceC46460a
    @NotNull
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public UniversalProfileAvatarCropComponentFragment.MaxImageDimensionsValidation fromJson(@NotNull InterfaceC62144f reader, @NotNull C46466c0 customScalarAdapters) throws IOException {
        Intrinsics.checkNotNullParameter(reader, "reader");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        UniversalProfileAvatarCropComponentFragment.ImageDimensions imageDimensions = null;
        UniversalProfileAvatarCropComponentFragment.ErrorSummary1 errorSummary1 = null;
        while (true) {
            int iSelectName = reader.selectName(RESPONSE_NAMES);
            if (iSelectName == 0) {
                imageDimensions = (UniversalProfileAvatarCropComponentFragment.ImageDimensions) C46463b.m146339c(C26068t0.f94453a, true).fromJson(reader, customScalarAdapters);
            } else {
                if (iSelectName != 1) {
                    break;
                }
                errorSummary1 = (UniversalProfileAvatarCropComponentFragment.ErrorSummary1) C46463b.m146339c(C26048p0.f94349a, true).fromJson(reader, customScalarAdapters);
            }
        }
        if (imageDimensions == null) {
            C46471f.m146418a(reader, "imageDimensions");
            throw new KotlinNothingValueException();
        }
        if (errorSummary1 != null) {
            return new UniversalProfileAvatarCropComponentFragment.MaxImageDimensionsValidation(imageDimensions, errorSummary1);
        }
        C46471f.m146418a(reader, "errorSummary");
        throw new KotlinNothingValueException();
    }

    @Override // ma.InterfaceC46460a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public void toJson(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, @NotNull UniversalProfileAvatarCropComponentFragment.MaxImageDimensionsValidation value) throws IOException {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        Intrinsics.checkNotNullParameter(value, "value");
        writer.mo193593r0("imageDimensions");
        C46463b.m146339c(C26068t0.f94453a, true).toJson(writer, customScalarAdapters, value.getImageDimensions());
        writer.mo193593r0("errorSummary");
        C46463b.m146339c(C26048p0.f94349a, true).toJson(writer, customScalarAdapters, value.getErrorSummary());
    }
}
