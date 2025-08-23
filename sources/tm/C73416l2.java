package tm;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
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
import qa.InterfaceC62144f;
import qa.InterfaceC62145g;

/* compiled from: UniversalProfileBasicInformationFormContentImpl_ResponseAdapter.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, m122960d2 = {"Ltm/l2;", "Lma/a;", "Ltm/k2;", "<init>", "()V", "Lqa/f;", "reader", "Lma/c0;", "customScalarAdapters", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lqa/f;Lma/c0;)Ltm/k2;", "Lqa/g;", "writer", "value", "", "b", "(Lqa/g;Lma/c0;Ltm/k2;)V", "", "", "Ljava/util/List;", "getRESPONSE_NAMES", "()Ljava/util/List;", "RESPONSE_NAMES", "customer-profile_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: tm.l2 */
/* loaded from: classes14.dex */
public final class C73416l2 implements InterfaceC46460a<UniversalProfileBasicInformationFormContent> {

    /* renamed from: a */
    @NotNull
    public static final C73416l2 f296590a = new C73416l2();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<String> RESPONSE_NAMES = C41062e.m123518e("__typename");

    /* renamed from: c */
    public static final int f296592c = 8;

    @Override // ma.InterfaceC46460a
    @NotNull
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public UniversalProfileBasicInformationFormContent fromJson(@NotNull InterfaceC62144f reader, @NotNull C46466c0 customScalarAdapters) throws IOException {
        UniversalProfileDateOfBirthField universalProfileDateOfBirthFieldFromJson;
        UniversalProfileAboutYouField universalProfileAboutYouFieldFromJson;
        UniversalProfileGenderField universalProfileGenderFieldFromJson;
        UniversalProfileAccessibilityNeedsField universalProfileAccessibilityNeedsFieldFromJson;
        Intrinsics.checkNotNullParameter(reader, "reader");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        UniversalProfileNameField universalProfileNameFieldFromJson = null;
        String strFromJson = null;
        while (reader.selectName(RESPONSE_NAMES) == 0) {
            strFromJson = C46463b.f186407a.fromJson(reader, customScalarAdapters);
        }
        if (strFromJson == null) {
            throw new IllegalStateException("__typename was not found");
        }
        if (C46487n.m146445c(C46487n.m146453k("UniversalProfileDateOfBirthField"), customScalarAdapters.falseVariables, strFromJson, customScalarAdapters.deferredFragmentIdentifiers, null)) {
            reader.rewind();
            universalProfileDateOfBirthFieldFromJson = C73595w5.f297298a.fromJson(reader, customScalarAdapters);
        } else {
            universalProfileDateOfBirthFieldFromJson = null;
        }
        if (C46487n.m146445c(C46487n.m146453k("UniversalProfileAboutYouField"), customScalarAdapters.falseVariables, strFromJson, customScalarAdapters.deferredFragmentIdentifiers, null)) {
            reader.rewind();
            universalProfileAboutYouFieldFromJson = C73557u.f297146a.fromJson(reader, customScalarAdapters);
        } else {
            universalProfileAboutYouFieldFromJson = null;
        }
        if (C46487n.m146445c(C46487n.m146453k("UniversalProfileGenderField"), customScalarAdapters.falseVariables, strFromJson, customScalarAdapters.deferredFragmentIdentifiers, null)) {
            reader.rewind();
            universalProfileGenderFieldFromJson = C73310e8.f296155a.fromJson(reader, customScalarAdapters);
        } else {
            universalProfileGenderFieldFromJson = null;
        }
        if (C46487n.m146445c(C46487n.m146453k("UniversalProfileAccessibilityNeedsField"), customScalarAdapters.falseVariables, strFromJson, customScalarAdapters.deferredFragmentIdentifiers, null)) {
            reader.rewind();
            universalProfileAccessibilityNeedsFieldFromJson = C73621y.f297384a.fromJson(reader, customScalarAdapters);
        } else {
            universalProfileAccessibilityNeedsFieldFromJson = null;
        }
        if (C46487n.m146445c(C46487n.m146453k("UniversalProfileNameField"), customScalarAdapters.falseVariables, strFromJson, customScalarAdapters.deferredFragmentIdentifiers, null)) {
            reader.rewind();
            universalProfileNameFieldFromJson = C73552ta.f297130a.fromJson(reader, customScalarAdapters);
        }
        return new UniversalProfileBasicInformationFormContent(strFromJson, universalProfileDateOfBirthFieldFromJson, universalProfileAboutYouFieldFromJson, universalProfileGenderFieldFromJson, universalProfileAccessibilityNeedsFieldFromJson, universalProfileNameFieldFromJson);
    }

    @Override // ma.InterfaceC46460a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public void toJson(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, @NotNull UniversalProfileBasicInformationFormContent value) throws IOException {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        Intrinsics.checkNotNullParameter(value, "value");
        writer.mo193593r0("__typename");
        C46463b.f186407a.toJson(writer, customScalarAdapters, value.get__typename());
        if (value.getUniversalProfileDateOfBirthField() != null) {
            C73595w5.f297298a.toJson(writer, customScalarAdapters, value.getUniversalProfileDateOfBirthField());
        }
        if (value.getUniversalProfileAboutYouField() != null) {
            C73557u.f297146a.toJson(writer, customScalarAdapters, value.getUniversalProfileAboutYouField());
        }
        if (value.getUniversalProfileGenderField() != null) {
            C73310e8.f296155a.toJson(writer, customScalarAdapters, value.getUniversalProfileGenderField());
        }
        if (value.getUniversalProfileAccessibilityNeedsField() != null) {
            C73621y.f297384a.toJson(writer, customScalarAdapters, value.getUniversalProfileAccessibilityNeedsField());
        }
        if (value.getUniversalProfileNameField() != null) {
            C73552ta.f297130a.toJson(writer, customScalarAdapters, value.getUniversalProfileNameField());
        }
    }
}
