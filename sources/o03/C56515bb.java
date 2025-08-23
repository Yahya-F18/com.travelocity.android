package o03;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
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

/* compiled from: ValidationsImpl_ResponseAdapter.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, m122960d2 = {"Lo03/bb;", "Lma/a;", "Lo03/ab;", "<init>", "()V", "Lqa/f;", "reader", "Lma/c0;", "customScalarAdapters", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lqa/f;Lma/c0;)Lo03/ab;", "Lqa/g;", "writer", "value", "", "b", "(Lqa/g;Lma/c0;Lo03/ab;)V", "", "", "Ljava/util/List;", "getRESPONSE_NAMES", "()Ljava/util/List;", "RESPONSE_NAMES", "networking_release"}, m122961k = 1, m122962mv = {1, 9, 0}, m122964xi = 48)
/* renamed from: o03.bb */
/* loaded from: classes3.dex */
public final class C56515bb implements InterfaceC46460a<Validations> {

    /* renamed from: a */
    @NotNull
    public static final C56515bb f223988a = new C56515bb();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<String> RESPONSE_NAMES = C41062e.m123518e("__typename");

    @Override // ma.InterfaceC46460a
    @NotNull
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public Validations fromJson(@NotNull InterfaceC62144f reader, @NotNull C46466c0 customScalarAdapters) {
        RequiredInputValidation requiredInputValidationFromJson;
        RegexInputValidation regexInputValidationFromJson;
        MinLengthInputValidation minLengthInputValidationFromJson;
        MaxLengthInputValidation maxLengthInputValidationFromJson;
        ForbiddenInputsValidation forbiddenInputsValidationFromJson;
        RegexCustomValidation regexCustomValidationFromJson;
        Intrinsics.checkNotNullParameter(reader, "reader");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        CommonWordsValidation commonWordsValidationFromJson = null;
        String strFromJson = null;
        while (reader.selectName(RESPONSE_NAMES) == 0) {
            strFromJson = C46463b.f186407a.fromJson(reader, customScalarAdapters);
        }
        if (strFromJson == null) {
            throw new IllegalStateException("__typename was not found");
        }
        if (C46487n.m146445c(C46487n.m146453k("EGDSRequiredInputValidation"), customScalarAdapters.falseVariables, strFromJson, customScalarAdapters.deferredFragmentIdentifiers, null)) {
            reader.rewind();
            requiredInputValidationFromJson = C56722s8.f224720a.fromJson(reader, customScalarAdapters);
        } else {
            requiredInputValidationFromJson = null;
        }
        if (C46487n.m146445c(C46487n.m146453k("EGDSRegexInputValidation"), customScalarAdapters.falseVariables, strFromJson, customScalarAdapters.deferredFragmentIdentifiers, null)) {
            reader.rewind();
            regexInputValidationFromJson = C56698q8.f224637a.fromJson(reader, customScalarAdapters);
        } else {
            regexInputValidationFromJson = null;
        }
        if (C46487n.m146445c(C46487n.m146453k("EGDSMinLengthInputValidation"), customScalarAdapters.falseVariables, strFromJson, customScalarAdapters.deferredFragmentIdentifiers, null)) {
            reader.rewind();
            minLengthInputValidationFromJson = C56721s7.f224718a.fromJson(reader, customScalarAdapters);
        } else {
            minLengthInputValidationFromJson = null;
        }
        if (C46487n.m146445c(C46487n.m146453k("EGDSMaxLengthInputValidation"), customScalarAdapters.falseVariables, strFromJson, customScalarAdapters.deferredFragmentIdentifiers, null)) {
            reader.rewind();
            maxLengthInputValidationFromJson = C56673o7.f224571a.fromJson(reader, customScalarAdapters);
        } else {
            maxLengthInputValidationFromJson = null;
        }
        if (C46487n.m146445c(C46487n.m146453k("IdentityForbiddenInputsValidation"), customScalarAdapters.falseVariables, strFromJson, customScalarAdapters.deferredFragmentIdentifiers, null)) {
            reader.rewind();
            forbiddenInputsValidationFromJson = C56786y0.f224944a.fromJson(reader, customScalarAdapters);
        } else {
            forbiddenInputsValidationFromJson = null;
        }
        if (C46487n.m146445c(C46487n.m146453k("IdentityRegexCustomValidation"), customScalarAdapters.falseVariables, strFromJson, customScalarAdapters.deferredFragmentIdentifiers, null)) {
            reader.rewind();
            regexCustomValidationFromJson = C56674o8.f224573a.fromJson(reader, customScalarAdapters);
        } else {
            regexCustomValidationFromJson = null;
        }
        if (C46487n.m146445c(C46487n.m146453k("IdentityCommonWordsValidation"), customScalarAdapters.falseVariables, strFromJson, customScalarAdapters.deferredFragmentIdentifiers, null)) {
            reader.rewind();
            commonWordsValidationFromJson = C56749v.f224812a.fromJson(reader, customScalarAdapters);
        }
        return new Validations(strFromJson, requiredInputValidationFromJson, regexInputValidationFromJson, minLengthInputValidationFromJson, maxLengthInputValidationFromJson, forbiddenInputsValidationFromJson, regexCustomValidationFromJson, commonWordsValidationFromJson);
    }

    @Override // ma.InterfaceC46460a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public void toJson(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, @NotNull Validations value) {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        Intrinsics.checkNotNullParameter(value, "value");
        writer.mo193593r0("__typename");
        C46463b.f186407a.toJson(writer, customScalarAdapters, value.get__typename());
        if (value.getRequiredInputValidation() != null) {
            C56722s8.f224720a.toJson(writer, customScalarAdapters, value.getRequiredInputValidation());
        }
        if (value.getRegexInputValidation() != null) {
            C56698q8.f224637a.toJson(writer, customScalarAdapters, value.getRegexInputValidation());
        }
        if (value.getMinLengthInputValidation() != null) {
            C56721s7.f224718a.toJson(writer, customScalarAdapters, value.getMinLengthInputValidation());
        }
        if (value.getMaxLengthInputValidation() != null) {
            C56673o7.f224571a.toJson(writer, customScalarAdapters, value.getMaxLengthInputValidation());
        }
        if (value.getForbiddenInputsValidation() != null) {
            C56786y0.f224944a.toJson(writer, customScalarAdapters, value.getForbiddenInputsValidation());
        }
        if (value.getRegexCustomValidation() != null) {
            C56674o8.f224573a.toJson(writer, customScalarAdapters, value.getRegexCustomValidation());
        }
        if (value.getCommonWordsValidation() != null) {
            C56749v.f224812a.toJson(writer, customScalarAdapters, value.getCommonWordsValidation());
        }
    }
}
