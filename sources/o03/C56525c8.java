package o03;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.List;
import kotlin.KotlinNothingValueException;
import kotlin.Metadata;
import kotlin.collections.C41063f;
import kotlin.jvm.internal.Intrinsics;
import ma.C46463b;
import ma.C46466c0;
import ma.C46471f;
import ma.C46496r0;
import ma.InterfaceC46460a;
import o03.PasswordStrengthInput;
import org.jetbrains.annotations.NotNull;
import qa.InterfaceC62144f;
import qa.InterfaceC62145g;

/* compiled from: PasswordStrengthInputImpl_ResponseAdapter.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, m122960d2 = {"Lo03/c8;", "Lma/a;", "Lo03/y7;", "<init>", "()V", "Lqa/f;", "reader", "Lma/c0;", "customScalarAdapters", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lqa/f;Lma/c0;)Lo03/y7;", "Lqa/g;", "writer", "value", "", "b", "(Lqa/g;Lma/c0;Lo03/y7;)V", "", "", "Ljava/util/List;", "getRESPONSE_NAMES", "()Ljava/util/List;", "RESPONSE_NAMES", "networking_release"}, m122961k = 1, m122962mv = {1, 9, 0}, m122964xi = 48)
/* renamed from: o03.c8 */
/* loaded from: classes3.dex */
public final class C56525c8 implements InterfaceC46460a<PasswordStrengthInput> {

    /* renamed from: a */
    @NotNull
    public static final C56525c8 f224033a = new C56525c8();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<String> RESPONSE_NAMES = C41063f.m123530q("passwordInput", "progressBar", "includeValidationsList", "excludeValidationsList", "defaultAccessibilityMessage", "errorAccessibilityMessage");

    @Override // ma.InterfaceC46460a
    @NotNull
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public PasswordStrengthInput fromJson(@NotNull InterfaceC62144f reader, @NotNull C46466c0 customScalarAdapters) {
        Intrinsics.checkNotNullParameter(reader, "reader");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        PasswordStrengthInput.PasswordInput passwordInput = null;
        PasswordStrengthInput.ProgressBar progressBar = null;
        PasswordStrengthInput.IncludeValidationsList includeValidationsList = null;
        PasswordStrengthInput.ExcludeValidationsList excludeValidationsList = null;
        String strFromJson = null;
        String strFromJson2 = null;
        while (true) {
            int iSelectName = reader.selectName(RESPONSE_NAMES);
            if (iSelectName == 0) {
                passwordInput = (PasswordStrengthInput.PasswordInput) C46463b.m146339c(C56512b8.f223981a, true).fromJson(reader, customScalarAdapters);
            } else if (iSelectName == 1) {
                progressBar = (PasswordStrengthInput.ProgressBar) C46463b.m146339c(C56538d8.f224105a, true).fromJson(reader, customScalarAdapters);
            } else if (iSelectName == 2) {
                includeValidationsList = (PasswordStrengthInput.IncludeValidationsList) C46463b.m146339c(C56499a8.f223917a, true).fromJson(reader, customScalarAdapters);
            } else if (iSelectName == 3) {
                excludeValidationsList = (PasswordStrengthInput.ExcludeValidationsList) C46463b.m146339c(C56805z7.f225003a, true).fromJson(reader, customScalarAdapters);
            } else if (iSelectName == 4) {
                strFromJson = C46463b.f186415i.fromJson(reader, customScalarAdapters);
            } else {
                if (iSelectName != 5) {
                    break;
                }
                strFromJson2 = C46463b.f186415i.fromJson(reader, customScalarAdapters);
            }
        }
        if (passwordInput == null) {
            C46471f.m146418a(reader, "passwordInput");
            throw new KotlinNothingValueException();
        }
        if (progressBar == null) {
            C46471f.m146418a(reader, "progressBar");
            throw new KotlinNothingValueException();
        }
        if (includeValidationsList == null) {
            C46471f.m146418a(reader, "includeValidationsList");
            throw new KotlinNothingValueException();
        }
        if (excludeValidationsList != null) {
            return new PasswordStrengthInput(passwordInput, progressBar, includeValidationsList, excludeValidationsList, strFromJson, strFromJson2);
        }
        C46471f.m146418a(reader, "excludeValidationsList");
        throw new KotlinNothingValueException();
    }

    @Override // ma.InterfaceC46460a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public void toJson(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, @NotNull PasswordStrengthInput value) {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        Intrinsics.checkNotNullParameter(value, "value");
        writer.mo193593r0("passwordInput");
        C46463b.m146339c(C56512b8.f223981a, true).toJson(writer, customScalarAdapters, value.getPasswordInput());
        writer.mo193593r0("progressBar");
        C46463b.m146339c(C56538d8.f224105a, true).toJson(writer, customScalarAdapters, value.getProgressBar());
        writer.mo193593r0("includeValidationsList");
        C46463b.m146339c(C56499a8.f223917a, true).toJson(writer, customScalarAdapters, value.getIncludeValidationsList());
        writer.mo193593r0("excludeValidationsList");
        C46463b.m146339c(C56805z7.f225003a, true).toJson(writer, customScalarAdapters, value.getExcludeValidationsList());
        writer.mo193593r0("defaultAccessibilityMessage");
        C46496r0<String> c46496r0 = C46463b.f186415i;
        c46496r0.toJson(writer, customScalarAdapters, value.getDefaultAccessibilityMessage());
        writer.mo193593r0("errorAccessibilityMessage");
        c46496r0.toJson(writer, customScalarAdapters, value.getErrorAccessibilityMessage());
    }
}
