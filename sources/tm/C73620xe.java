package tm;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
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
import tm.UniversalProfileValidationRule;

/* compiled from: UniversalProfileValidationRuleImpl_ResponseAdapter.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, m122960d2 = {"Ltm/xe;", "Lma/a;", "Ltm/se;", "<init>", "()V", "Lqa/f;", "reader", "Lma/c0;", "customScalarAdapters", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lqa/f;Lma/c0;)Ltm/se;", "Lqa/g;", "writer", "value", "", "b", "(Lqa/g;Lma/c0;Ltm/se;)V", "", "", "Ljava/util/List;", "getRESPONSE_NAMES", "()Ljava/util/List;", "RESPONSE_NAMES", "customer-profile_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: tm.xe */
/* loaded from: classes14.dex */
public final class C73620xe implements InterfaceC46460a<UniversalProfileValidationRule> {

    /* renamed from: a */
    @NotNull
    public static final C73620xe f297381a = new C73620xe();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<String> RESPONSE_NAMES = C41063f.m123530q("__typename", "errorMessage");

    /* renamed from: c */
    public static final int f297383c = 8;

    @Override // ma.InterfaceC46460a
    @NotNull
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public UniversalProfileValidationRule fromJson(@NotNull InterfaceC62144f reader, @NotNull C46466c0 customScalarAdapters) {
        UniversalProfileValidationRule.OnUniversalProfileRegexValidationRule onUniversalProfileRegexValidationRuleFromJson;
        UniversalProfileValidationRule.OnUniversalProfileIntegerRangeValidationRule onUniversalProfileIntegerRangeValidationRuleFromJson;
        UniversalProfileValidationRule.OnUniversalProfileAgeRangeValidationRule onUniversalProfileAgeRangeValidationRuleFromJson;
        Intrinsics.checkNotNullParameter(reader, "reader");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        UniversalProfileValidationRule.OnUniversalProfileDependsOnValidationRule onUniversalProfileDependsOnValidationRuleFromJson = null;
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
        if (C46487n.m146445c(C46487n.m146453k("UniversalProfileRegexValidationRule"), customScalarAdapters.falseVariables, strFromJson, customScalarAdapters.deferredFragmentIdentifiers, null)) {
            reader.rewind();
            onUniversalProfileRegexValidationRuleFromJson = C73604we.f297329a.fromJson(reader, customScalarAdapters);
        } else {
            onUniversalProfileRegexValidationRuleFromJson = null;
        }
        if (C46487n.m146445c(C46487n.m146453k("UniversalProfileIntegerRangeValidationRule"), customScalarAdapters.falseVariables, strFromJson, customScalarAdapters.deferredFragmentIdentifiers, null)) {
            reader.rewind();
            onUniversalProfileIntegerRangeValidationRuleFromJson = C73588ve.f297268a.fromJson(reader, customScalarAdapters);
        } else {
            onUniversalProfileIntegerRangeValidationRuleFromJson = null;
        }
        if (C46487n.m146445c(C46487n.m146453k("UniversalProfileAgeRangeValidationRule"), customScalarAdapters.falseVariables, strFromJson, customScalarAdapters.deferredFragmentIdentifiers, null)) {
            reader.rewind();
            onUniversalProfileAgeRangeValidationRuleFromJson = C73556te.f297143a.fromJson(reader, customScalarAdapters);
        } else {
            onUniversalProfileAgeRangeValidationRuleFromJson = null;
        }
        if (C46487n.m146445c(C46487n.m146453k("UniversalProfileDependsOnValidationRule"), customScalarAdapters.falseVariables, strFromJson, customScalarAdapters.deferredFragmentIdentifiers, null)) {
            reader.rewind();
            onUniversalProfileDependsOnValidationRuleFromJson = C73572ue.f297217a.fromJson(reader, customScalarAdapters);
        }
        UniversalProfileValidationRule.OnUniversalProfileDependsOnValidationRule onUniversalProfileDependsOnValidationRule = onUniversalProfileDependsOnValidationRuleFromJson;
        if (strFromJson2 != null) {
            return new UniversalProfileValidationRule(strFromJson, strFromJson2, onUniversalProfileRegexValidationRuleFromJson, onUniversalProfileIntegerRangeValidationRuleFromJson, onUniversalProfileAgeRangeValidationRuleFromJson, onUniversalProfileDependsOnValidationRule);
        }
        C46471f.m146418a(reader, "errorMessage");
        throw new KotlinNothingValueException();
    }

    @Override // ma.InterfaceC46460a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public void toJson(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, @NotNull UniversalProfileValidationRule value) {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        Intrinsics.checkNotNullParameter(value, "value");
        writer.mo193593r0("__typename");
        InterfaceC46460a<String> interfaceC46460a = C46463b.f186407a;
        interfaceC46460a.toJson(writer, customScalarAdapters, value.get__typename());
        writer.mo193593r0("errorMessage");
        interfaceC46460a.toJson(writer, customScalarAdapters, value.getErrorMessage());
        if (value.getOnUniversalProfileRegexValidationRule() != null) {
            C73604we.f297329a.toJson(writer, customScalarAdapters, value.getOnUniversalProfileRegexValidationRule());
        }
        if (value.getOnUniversalProfileIntegerRangeValidationRule() != null) {
            C73588ve.f297268a.toJson(writer, customScalarAdapters, value.getOnUniversalProfileIntegerRangeValidationRule());
        }
        if (value.getOnUniversalProfileAgeRangeValidationRule() != null) {
            C73556te.f297143a.toJson(writer, customScalarAdapters, value.getOnUniversalProfileAgeRangeValidationRule());
        }
        if (value.getOnUniversalProfileDependsOnValidationRule() != null) {
            C73572ue.f297217a.toJson(writer, customScalarAdapters, value.getOnUniversalProfileDependsOnValidationRule());
        }
    }
}
