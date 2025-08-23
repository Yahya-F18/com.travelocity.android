package p193dy;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import cy.EditUniversalProfileMutation;
import java.io.IOException;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.C41062e;
import kotlin.jvm.internal.Intrinsics;
import ma.C46463b;
import ma.C46466c0;
import ma.C46487n;
import ma.InterfaceC46460a;
import org.jetbrains.annotations.NotNull;
import p222ey.C26029l1;
import p222ey.C26051p3;
import p222ey.UniversalProfileAvatarUploadConfirmationComponentFragment;
import p222ey.UniversalProfileErrorResponseFragment;
import qa.InterfaceC62144f;
import qa.InterfaceC62145g;

/* compiled from: EditUniversalProfileMutation_ResponseAdapter.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, m122960d2 = {"Ldy/a;", "Lma/a;", "Lcy/a$b;", "<init>", "()V", "Lqa/f;", "reader", "Lma/c0;", "customScalarAdapters", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lqa/f;Lma/c0;)Lcy/a$b;", "Lqa/g;", "writer", "value", "", "b", "(Lqa/g;Lma/c0;Lcy/a$b;)V", "", "", "Ljava/util/List;", "getRESPONSE_NAMES", "()Ljava/util/List;", "RESPONSE_NAMES", "customer-profile_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: dy.a */
/* loaded from: classes15.dex */
public final class C23661a implements InterfaceC46460a<EditUniversalProfileMutation.ConfirmAvatarUpload> {

    /* renamed from: a */
    @NotNull
    public static final C23661a f82875a = new C23661a();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<String> RESPONSE_NAMES = C41062e.m123518e("__typename");

    /* renamed from: c */
    public static final int f82877c = 8;

    @Override // ma.InterfaceC46460a
    @NotNull
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public EditUniversalProfileMutation.ConfirmAvatarUpload fromJson(@NotNull InterfaceC62144f reader, @NotNull C46466c0 customScalarAdapters) throws IOException {
        UniversalProfileAvatarUploadConfirmationComponentFragment universalProfileAvatarUploadConfirmationComponentFragmentM77153a;
        Intrinsics.checkNotNullParameter(reader, "reader");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        UniversalProfileErrorResponseFragment universalProfileErrorResponseFragmentM77219a = null;
        String strFromJson = null;
        while (reader.selectName(RESPONSE_NAMES) == 0) {
            strFromJson = C46463b.f186407a.fromJson(reader, customScalarAdapters);
        }
        if (strFromJson == null) {
            throw new IllegalStateException("__typename was not found");
        }
        if (C46487n.m146445c(C46487n.m146453k("UniversalProfileAvatarUploadConfirmationComponent"), customScalarAdapters.falseVariables, strFromJson, customScalarAdapters.deferredFragmentIdentifiers, null)) {
            reader.rewind();
            universalProfileAvatarUploadConfirmationComponentFragmentM77153a = C26029l1.f94275a.fromJson(reader, customScalarAdapters);
        } else {
            universalProfileAvatarUploadConfirmationComponentFragmentM77153a = null;
        }
        if (C46487n.m146445c(C46487n.m146453k("UniversalProfileErrorResponse"), customScalarAdapters.falseVariables, strFromJson, customScalarAdapters.deferredFragmentIdentifiers, null)) {
            reader.rewind();
            universalProfileErrorResponseFragmentM77219a = C26051p3.f94358a.fromJson(reader, customScalarAdapters);
        }
        return new EditUniversalProfileMutation.ConfirmAvatarUpload(strFromJson, universalProfileAvatarUploadConfirmationComponentFragmentM77153a, universalProfileErrorResponseFragmentM77219a);
    }

    @Override // ma.InterfaceC46460a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public void toJson(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, @NotNull EditUniversalProfileMutation.ConfirmAvatarUpload value) throws IOException {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        Intrinsics.checkNotNullParameter(value, "value");
        writer.mo193593r0("__typename");
        C46463b.f186407a.toJson(writer, customScalarAdapters, value.get__typename());
        if (value.getUniversalProfileAvatarUploadConfirmationComponentFragment() != null) {
            C26029l1.f94275a.toJson(writer, customScalarAdapters, value.getUniversalProfileAvatarUploadConfirmationComponentFragment());
        }
        if (value.getUniversalProfileErrorResponseFragment() != null) {
            C26051p3.f94358a.toJson(writer, customScalarAdapters, value.getUniversalProfileErrorResponseFragment());
        }
    }
}
