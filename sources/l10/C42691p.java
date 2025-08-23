package l10;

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

/* compiled from: EGDSInputValidationFragmentImpl_ResponseAdapter.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, m122960d2 = {"Ll10/p;", "Lma/a;", "Ll10/o;", "<init>", "()V", "Lqa/f;", "reader", "Lma/c0;", "customScalarAdapters", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lqa/f;Lma/c0;)Ll10/o;", "Lqa/g;", "writer", "value", "", "b", "(Lqa/g;Lma/c0;Ll10/o;)V", "", "", "Ljava/util/List;", "getRESPONSE_NAMES", "()Ljava/util/List;", "RESPONSE_NAMES", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: l10.p */
/* loaded from: classes15.dex */
public final class C42691p implements InterfaceC46460a<EGDSInputValidationFragment> {

    /* renamed from: a */
    @NotNull
    public static final C42691p f170172a = new C42691p();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<String> RESPONSE_NAMES = C41062e.m123518e("__typename");

    @Override // ma.InterfaceC46460a
    @NotNull
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public EGDSInputValidationFragment fromJson(@NotNull InterfaceC62144f reader, @NotNull C46466c0 customScalarAdapters) {
        EGDSMinLengthInputValidationFragment eGDSMinLengthInputValidationFragmentFromJson;
        EGDSMaxLengthInputValidationFragment eGDSMaxLengthInputValidationFragmentFromJson;
        EGDSTravelersInputValidationFragment eGDSTravelersInputValidationFragmentFromJson;
        EGDSRequiredInputValidationFragment eGDSRequiredInputValidationFragmentFromJson;
        EGDSSameValueInputValidationFragment eGDSSameValueInputValidationFragmentFromJson;
        Intrinsics.checkNotNullParameter(reader, "reader");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        EGDSRangeInputValidationFragment eGDSRangeInputValidationFragmentFromJson = null;
        String strFromJson = null;
        while (reader.selectName(RESPONSE_NAMES) == 0) {
            strFromJson = C46463b.f186407a.fromJson(reader, customScalarAdapters);
        }
        if (strFromJson == null) {
            throw new IllegalStateException("__typename was not found");
        }
        if (C46487n.m146445c(C46487n.m146453k("EGDSMinLengthInputValidation"), customScalarAdapters.falseVariables, strFromJson, customScalarAdapters.deferredFragmentIdentifiers, null)) {
            reader.rewind();
            eGDSMinLengthInputValidationFragmentFromJson = C42704t.f170214a.fromJson(reader, customScalarAdapters);
        } else {
            eGDSMinLengthInputValidationFragmentFromJson = null;
        }
        if (C46487n.m146445c(C46487n.m146453k("EGDSMaxLengthInputValidation"), customScalarAdapters.falseVariables, strFromJson, customScalarAdapters.deferredFragmentIdentifiers, null)) {
            reader.rewind();
            eGDSMaxLengthInputValidationFragmentFromJson = C42698r.f170202a.fromJson(reader, customScalarAdapters);
        } else {
            eGDSMaxLengthInputValidationFragmentFromJson = null;
        }
        if (C46487n.m146445c(C46487n.m146453k("EGDSTravelersInputValidation"), customScalarAdapters.falseVariables, strFromJson, customScalarAdapters.deferredFragmentIdentifiers, null)) {
            reader.rewind();
            eGDSTravelersInputValidationFragmentFromJson = C42689o1.f170168a.fromJson(reader, customScalarAdapters);
        } else {
            eGDSTravelersInputValidationFragmentFromJson = null;
        }
        if (C46487n.m146445c(C46487n.m146453k("EGDSRequiredInputValidation"), customScalarAdapters.falseVariables, strFromJson, customScalarAdapters.deferredFragmentIdentifiers, null)) {
            reader.rewind();
            eGDSRequiredInputValidationFragmentFromJson = C42722z.f170282a.fromJson(reader, customScalarAdapters);
        } else {
            eGDSRequiredInputValidationFragmentFromJson = null;
        }
        if (C46487n.m146445c(C46487n.m146453k("EGDSSameValueInputValidation"), customScalarAdapters.falseVariables, strFromJson, customScalarAdapters.deferredFragmentIdentifiers, null)) {
            reader.rewind();
            eGDSSameValueInputValidationFragmentFromJson = C42636b0.f169982a.fromJson(reader, customScalarAdapters);
        } else {
            eGDSSameValueInputValidationFragmentFromJson = null;
        }
        if (C46487n.m146445c(C46487n.m146453k("EGDSRangeInputValidation"), customScalarAdapters.falseVariables, strFromJson, customScalarAdapters.deferredFragmentIdentifiers, null)) {
            reader.rewind();
            eGDSRangeInputValidationFragmentFromJson = C42716x.f170264a.fromJson(reader, customScalarAdapters);
        }
        return new EGDSInputValidationFragment(strFromJson, eGDSMinLengthInputValidationFragmentFromJson, eGDSMaxLengthInputValidationFragmentFromJson, eGDSTravelersInputValidationFragmentFromJson, eGDSRequiredInputValidationFragmentFromJson, eGDSSameValueInputValidationFragmentFromJson, eGDSRangeInputValidationFragmentFromJson);
    }

    @Override // ma.InterfaceC46460a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public void toJson(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, @NotNull EGDSInputValidationFragment value) {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        Intrinsics.checkNotNullParameter(value, "value");
        writer.mo193593r0("__typename");
        C46463b.f186407a.toJson(writer, customScalarAdapters, value.get__typename());
        if (value.getEGDSMinLengthInputValidationFragment() != null) {
            C42704t.f170214a.toJson(writer, customScalarAdapters, value.getEGDSMinLengthInputValidationFragment());
        }
        if (value.getEGDSMaxLengthInputValidationFragment() != null) {
            C42698r.f170202a.toJson(writer, customScalarAdapters, value.getEGDSMaxLengthInputValidationFragment());
        }
        if (value.getEGDSTravelersInputValidationFragment() != null) {
            C42689o1.f170168a.toJson(writer, customScalarAdapters, value.getEGDSTravelersInputValidationFragment());
        }
        if (value.getEGDSRequiredInputValidationFragment() != null) {
            C42722z.f170282a.toJson(writer, customScalarAdapters, value.getEGDSRequiredInputValidationFragment());
        }
        if (value.getEGDSSameValueInputValidationFragment() != null) {
            C42636b0.f169982a.toJson(writer, customScalarAdapters, value.getEGDSSameValueInputValidationFragment());
        }
        if (value.getEGDSRangeInputValidationFragment() != null) {
            C42716x.f170264a.toJson(writer, customScalarAdapters, value.getEGDSRangeInputValidationFragment());
        }
    }
}
