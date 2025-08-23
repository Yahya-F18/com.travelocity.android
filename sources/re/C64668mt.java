package re;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import ie.C34115j;
import ie.C34119l;
import ie.C34129q;
import ie.EgdsMaxLengthInputValidation;
import ie.EgdsMinLengthInputValidation;
import ie.EgdsRegexInputValidationFragment;
import java.util.List;
import kotlin.KotlinNothingValueException;
import kotlin.Metadata;
import kotlin.collections.C41063f;
import kotlin.jvm.internal.Intrinsics;
import ma.C46463b;
import ma.C46466c0;
import ma.C46471f;
import ma.C46487n;
import ma.InterfaceC46460a;
import org.jetbrains.annotations.NotNull;
import qa.InterfaceC62144f;
import qa.InterfaceC62145g;

/* compiled from: EgdsCreditCardInputValidationImpl_ResponseAdapter.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, m122960d2 = {"Lre/mt;", "Lma/a;", "Lre/lt;", "<init>", "()V", "Lqa/f;", "reader", "Lma/c0;", "customScalarAdapters", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lqa/f;Lma/c0;)Lre/lt;", "Lqa/g;", "writer", "value", "", "b", "(Lqa/g;Lma/c0;Lre/lt;)V", "", "", "Ljava/util/List;", "getRESPONSE_NAMES", "()Ljava/util/List;", "RESPONSE_NAMES", "credit-card_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: re.mt */
/* loaded from: classes13.dex */
public final class C64668mt implements InterfaceC46460a<EgdsCreditCardInputValidation> {

    /* renamed from: a */
    @NotNull
    public static final C64668mt f258497a = new C64668mt();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<String> RESPONSE_NAMES = C41063f.m123530q("__typename", "errorMessage");

    /* renamed from: c */
    public static final int f258499c = 8;

    @Override // ma.InterfaceC46460a
    @NotNull
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public EgdsCreditCardInputValidation fromJson(@NotNull InterfaceC62144f reader, @NotNull C46466c0 customScalarAdapters) {
        EgdsMinLengthInputValidation egdsMinLengthInputValidationFromJson;
        EgdsMaxLengthInputValidation egdsMaxLengthInputValidationFromJson;
        EgdsRegexInputValidationFragment egdsRegexInputValidationFragmentFromJson;
        EgdsRangeInputValidationFragment egdsRangeInputValidationFragmentFromJson;
        Intrinsics.checkNotNullParameter(reader, "reader");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        EgdsRequiredInputValidationFragment egdsRequiredInputValidationFragmentFromJson = null;
        String strFromJson = null;
        String strFromJson2 = null;
        while (true) {
            int iSelectName = reader.selectName(RESPONSE_NAMES);
            if (iSelectName == 0) {
                strFromJson = C46463b.f186407a.fromJson(reader, customScalarAdapters);
            } else {
                if (iSelectName != 1) {
                    break;
                }
                strFromJson2 = C46463b.f186407a.fromJson(reader, customScalarAdapters);
            }
        }
        if (strFromJson == null) {
            throw new IllegalStateException("__typename was not found");
        }
        if (C46487n.m146445c(C46487n.m146453k("EGDSMinLengthInputValidation"), customScalarAdapters.falseVariables, strFromJson, customScalarAdapters.deferredFragmentIdentifiers, null)) {
            reader.rewind();
            egdsMinLengthInputValidationFromJson = C34119l.f129557a.fromJson(reader, customScalarAdapters);
        } else {
            egdsMinLengthInputValidationFromJson = null;
        }
        if (C46487n.m146445c(C46487n.m146453k("EGDSMaxLengthInputValidation"), customScalarAdapters.falseVariables, strFromJson, customScalarAdapters.deferredFragmentIdentifiers, null)) {
            reader.rewind();
            egdsMaxLengthInputValidationFromJson = C34115j.f129550a.fromJson(reader, customScalarAdapters);
        } else {
            egdsMaxLengthInputValidationFromJson = null;
        }
        if (C46487n.m146445c(C46487n.m146453k("EGDSRegexInputValidation"), customScalarAdapters.falseVariables, strFromJson, customScalarAdapters.deferredFragmentIdentifiers, null)) {
            reader.rewind();
            egdsRegexInputValidationFragmentFromJson = C34129q.f129595a.fromJson(reader, customScalarAdapters);
        } else {
            egdsRegexInputValidationFragmentFromJson = null;
        }
        if (C46487n.m146445c(C46487n.m146453k("EGDSRangeInputValidation"), customScalarAdapters.falseVariables, strFromJson, customScalarAdapters.deferredFragmentIdentifiers, null)) {
            reader.rewind();
            egdsRangeInputValidationFragmentFromJson = C65011tt.f260161a.fromJson(reader, customScalarAdapters);
        } else {
            egdsRangeInputValidationFragmentFromJson = null;
        }
        if (C46487n.m146445c(C46487n.m146453k("EGDSRequiredInputValidation"), customScalarAdapters.falseVariables, strFromJson, customScalarAdapters.deferredFragmentIdentifiers, null)) {
            reader.rewind();
            egdsRequiredInputValidationFragmentFromJson = C65236yt.f261328a.fromJson(reader, customScalarAdapters);
        }
        EgdsRequiredInputValidationFragment egdsRequiredInputValidationFragment = egdsRequiredInputValidationFragmentFromJson;
        if (strFromJson2 != null) {
            return new EgdsCreditCardInputValidation(strFromJson, strFromJson2, egdsMinLengthInputValidationFromJson, egdsMaxLengthInputValidationFromJson, egdsRegexInputValidationFragmentFromJson, egdsRangeInputValidationFragmentFromJson, egdsRequiredInputValidationFragment);
        }
        C46471f.m146418a(reader, "errorMessage");
        throw new KotlinNothingValueException();
    }

    @Override // ma.InterfaceC46460a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public void toJson(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, @NotNull EgdsCreditCardInputValidation value) {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        Intrinsics.checkNotNullParameter(value, "value");
        writer.mo193593r0("__typename");
        InterfaceC46460a<String> interfaceC46460a = C46463b.f186407a;
        interfaceC46460a.toJson(writer, customScalarAdapters, value.get__typename());
        writer.mo193593r0("errorMessage");
        interfaceC46460a.toJson(writer, customScalarAdapters, value.getErrorMessage());
        if (value.getEgdsMinLengthInputValidation() != null) {
            C34119l.f129557a.toJson(writer, customScalarAdapters, value.getEgdsMinLengthInputValidation());
        }
        if (value.getEgdsMaxLengthInputValidation() != null) {
            C34115j.f129550a.toJson(writer, customScalarAdapters, value.getEgdsMaxLengthInputValidation());
        }
        if (value.getEgdsRegexInputValidationFragment() != null) {
            C34129q.f129595a.toJson(writer, customScalarAdapters, value.getEgdsRegexInputValidationFragment());
        }
        if (value.getEgdsRangeInputValidationFragment() != null) {
            C65011tt.f260161a.toJson(writer, customScalarAdapters, value.getEgdsRangeInputValidationFragment());
        }
        if (value.getEgdsRequiredInputValidationFragment() != null) {
            C65236yt.f261328a.toJson(writer, customScalarAdapters, value.getEgdsRequiredInputValidationFragment());
        }
    }
}
