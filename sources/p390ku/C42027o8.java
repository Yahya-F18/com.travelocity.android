package p390ku;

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

/* compiled from: InsurtechShoppingModuleSectionImpl_ResponseAdapter.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, m122960d2 = {"Lku/o8;", "Lma/a;", "Lku/n8;", "<init>", "()V", "Lqa/f;", "reader", "Lma/c0;", "customScalarAdapters", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lqa/f;Lma/c0;)Lku/n8;", "Lqa/g;", "writer", "value", "", "b", "(Lqa/g;Lma/c0;Lku/n8;)V", "", "", "Ljava/util/List;", "getRESPONSE_NAMES", "()Ljava/util/List;", "RESPONSE_NAMES", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: ku.o8 */
/* loaded from: classes15.dex */
public final class C42027o8 implements InterfaceC46460a<InsurtechShoppingModuleSection> {

    /* renamed from: a */
    @NotNull
    public static final C42027o8 f166818a = new C42027o8();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<String> RESPONSE_NAMES = C41062e.m123518e("__typename");

    @Override // ma.InterfaceC46460a
    @NotNull
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public InsurtechShoppingModuleSection fromJson(@NotNull InterfaceC62144f reader, @NotNull C46466c0 customScalarAdapters) throws IOException {
        InsurtechBenefitSection insurtechBenefitSectionFromJson;
        InsurtechSelectionButtonSection insurtechSelectionButtonSectionFromJson;
        InsurtechTextWrapper insurtechTextWrapperFromJson;
        InsurtechSelectionSection insurtechSelectionSectionFromJson;
        Intrinsics.checkNotNullParameter(reader, "reader");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        InsurtechRadioGroupWrapper insurtechRadioGroupWrapperFromJson = null;
        String strFromJson = null;
        while (reader.selectName(RESPONSE_NAMES) == 0) {
            strFromJson = C46463b.f186407a.fromJson(reader, customScalarAdapters);
        }
        if (strFromJson == null) {
            throw new IllegalStateException("__typename was not found");
        }
        if (C46487n.m146445c(C46487n.m146453k("InsurtechBenefitSection"), customScalarAdapters.falseVariables, strFromJson, customScalarAdapters.deferredFragmentIdentifiers, null)) {
            reader.rewind();
            insurtechBenefitSectionFromJson = C42123w0.f167143a.fromJson(reader, customScalarAdapters);
        } else {
            insurtechBenefitSectionFromJson = null;
        }
        if (C46487n.m146445c(C46487n.m146453k("InsurtechSelectionButtonSection"), customScalarAdapters.falseVariables, strFromJson, customScalarAdapters.deferredFragmentIdentifiers, null)) {
            reader.rewind();
            insurtechSelectionButtonSectionFromJson = C42117v7.f167131a.fromJson(reader, customScalarAdapters);
        } else {
            insurtechSelectionButtonSectionFromJson = null;
        }
        if (C46487n.m146445c(C46487n.m146453k("InsurtechTextWrapper"), customScalarAdapters.falseVariables, strFromJson, customScalarAdapters.deferredFragmentIdentifiers, null)) {
            reader.rewind();
            insurtechTextWrapperFromJson = C42172za.f167278a.fromJson(reader, customScalarAdapters);
        } else {
            insurtechTextWrapperFromJson = null;
        }
        if (C46487n.m146445c(C46487n.m146453k("InsurtechSelectionSection"), customScalarAdapters.falseVariables, strFromJson, customScalarAdapters.deferredFragmentIdentifiers, null)) {
            reader.rewind();
            insurtechSelectionSectionFromJson = C41863c8.f166215a.fromJson(reader, customScalarAdapters);
        } else {
            insurtechSelectionSectionFromJson = null;
        }
        if (C46487n.m146445c(C46487n.m146453k("InsurtechRadioGroupWrapper"), customScalarAdapters.falseVariables, strFromJson, customScalarAdapters.deferredFragmentIdentifiers, null)) {
            reader.rewind();
            insurtechRadioGroupWrapperFromJson = C41945i6.f166552a.fromJson(reader, customScalarAdapters);
        }
        return new InsurtechShoppingModuleSection(strFromJson, insurtechBenefitSectionFromJson, insurtechSelectionButtonSectionFromJson, insurtechTextWrapperFromJson, insurtechSelectionSectionFromJson, insurtechRadioGroupWrapperFromJson);
    }

    @Override // ma.InterfaceC46460a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public void toJson(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, @NotNull InsurtechShoppingModuleSection value) throws IOException {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        Intrinsics.checkNotNullParameter(value, "value");
        writer.mo193593r0("__typename");
        C46463b.f186407a.toJson(writer, customScalarAdapters, value.get__typename());
        if (value.getInsurtechBenefitSection() != null) {
            C42123w0.f167143a.toJson(writer, customScalarAdapters, value.getInsurtechBenefitSection());
        }
        if (value.getInsurtechSelectionButtonSection() != null) {
            C42117v7.f167131a.toJson(writer, customScalarAdapters, value.getInsurtechSelectionButtonSection());
        }
        if (value.getInsurtechTextWrapper() != null) {
            C42172za.f167278a.toJson(writer, customScalarAdapters, value.getInsurtechTextWrapper());
        }
        if (value.getInsurtechSelectionSection() != null) {
            C41863c8.f166215a.toJson(writer, customScalarAdapters, value.getInsurtechSelectionSection());
        }
        if (value.getInsurtechRadioGroupWrapper() != null) {
            C41945i6.f166552a.toJson(writer, customScalarAdapters, value.getInsurtechRadioGroupWrapper());
        }
    }
}
