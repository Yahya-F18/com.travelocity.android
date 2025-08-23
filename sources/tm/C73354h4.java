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

/* compiled from: UniversalProfileContactInformationFormContentImpl_ResponseAdapter.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, m122960d2 = {"Ltm/h4;", "Lma/a;", "Ltm/g4;", "<init>", "()V", "Lqa/f;", "reader", "Lma/c0;", "customScalarAdapters", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lqa/f;Lma/c0;)Ltm/g4;", "Lqa/g;", "writer", "value", "", "b", "(Lqa/g;Lma/c0;Ltm/g4;)V", "", "", "Ljava/util/List;", "getRESPONSE_NAMES", "()Ljava/util/List;", "RESPONSE_NAMES", "customer-profile_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: tm.h4 */
/* loaded from: classes14.dex */
public final class C73354h4 implements InterfaceC46460a<UniversalProfileContactInformationFormContent> {

    /* renamed from: a */
    @NotNull
    public static final C73354h4 f296333a = new C73354h4();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<String> RESPONSE_NAMES = C41062e.m123518e("__typename");

    /* renamed from: c */
    public static final int f296335c = 8;

    @Override // ma.InterfaceC46460a
    @NotNull
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public UniversalProfileContactInformationFormContent fromJson(@NotNull InterfaceC62144f reader, @NotNull C46466c0 customScalarAdapters) throws IOException {
        UniversalProfilePhoneField universalProfilePhoneFieldFromJson;
        UniversalProfilePhoneView universalProfilePhoneViewFromJson;
        UniversalProfileEmergencyContactField universalProfileEmergencyContactFieldFromJson;
        UniversalProfileEmailView universalProfileEmailViewFromJson;
        Intrinsics.checkNotNullParameter(reader, "reader");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        UniversalProfileAddressField universalProfileAddressFieldFromJson = null;
        String strFromJson = null;
        while (reader.selectName(RESPONSE_NAMES) == 0) {
            strFromJson = C46463b.f186407a.fromJson(reader, customScalarAdapters);
        }
        if (strFromJson == null) {
            throw new IllegalStateException("__typename was not found");
        }
        if (C46487n.m146445c(C46487n.m146453k("UniversalProfilePhoneField"), customScalarAdapters.falseVariables, strFromJson, customScalarAdapters.deferredFragmentIdentifiers, null)) {
            reader.rewind();
            universalProfilePhoneFieldFromJson = C73345gb.f296303a.fromJson(reader, customScalarAdapters);
        } else {
            universalProfilePhoneFieldFromJson = null;
        }
        if (C46487n.m146445c(C46487n.m146453k("UniversalProfilePhoneView"), customScalarAdapters.falseVariables, strFromJson, customScalarAdapters.deferredFragmentIdentifiers, null)) {
            reader.rewind();
            universalProfilePhoneViewFromJson = C73409kb.f296569a.fromJson(reader, customScalarAdapters);
        } else {
            universalProfilePhoneViewFromJson = null;
        }
        if (C46487n.m146445c(C46487n.m146453k("UniversalProfileEmergencyContactField"), customScalarAdapters.falseVariables, strFromJson, customScalarAdapters.deferredFragmentIdentifiers, null)) {
            reader.rewind();
            universalProfileEmergencyContactFieldFromJson = C73421l7.f296605a.fromJson(reader, customScalarAdapters);
        } else {
            universalProfileEmergencyContactFieldFromJson = null;
        }
        if (C46487n.m146445c(C46487n.m146453k("UniversalProfileEmailView"), customScalarAdapters.falseVariables, strFromJson, customScalarAdapters.deferredFragmentIdentifiers, null)) {
            reader.rewind();
            universalProfileEmailViewFromJson = C73341g7.f296288a.fromJson(reader, customScalarAdapters);
        } else {
            universalProfileEmailViewFromJson = null;
        }
        if (C46487n.m146445c(C46487n.m146453k("UniversalProfileAddressField"), customScalarAdapters.falseVariables, strFromJson, customScalarAdapters.deferredFragmentIdentifiers, null)) {
            reader.rewind();
            universalProfileAddressFieldFromJson = C73495q1.f296892a.fromJson(reader, customScalarAdapters);
        }
        return new UniversalProfileContactInformationFormContent(strFromJson, universalProfilePhoneFieldFromJson, universalProfilePhoneViewFromJson, universalProfileEmergencyContactFieldFromJson, universalProfileEmailViewFromJson, universalProfileAddressFieldFromJson);
    }

    @Override // ma.InterfaceC46460a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public void toJson(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, @NotNull UniversalProfileContactInformationFormContent value) throws IOException {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        Intrinsics.checkNotNullParameter(value, "value");
        writer.mo193593r0("__typename");
        C46463b.f186407a.toJson(writer, customScalarAdapters, value.get__typename());
        if (value.getUniversalProfilePhoneField() != null) {
            C73345gb.f296303a.toJson(writer, customScalarAdapters, value.getUniversalProfilePhoneField());
        }
        if (value.getUniversalProfilePhoneView() != null) {
            C73409kb.f296569a.toJson(writer, customScalarAdapters, value.getUniversalProfilePhoneView());
        }
        if (value.getUniversalProfileEmergencyContactField() != null) {
            C73421l7.f296605a.toJson(writer, customScalarAdapters, value.getUniversalProfileEmergencyContactField());
        }
        if (value.getUniversalProfileEmailView() != null) {
            C73341g7.f296288a.toJson(writer, customScalarAdapters, value.getUniversalProfileEmailView());
        }
        if (value.getUniversalProfileAddressField() != null) {
            C73495q1.f296892a.toJson(writer, customScalarAdapters, value.getUniversalProfileAddressField());
        }
    }
}
