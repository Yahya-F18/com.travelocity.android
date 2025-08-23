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
import p390ku.InsurtechDialog;
import qa.InterfaceC62144f;
import qa.InterfaceC62145g;

/* compiled from: InsurtechDialogImpl_ResponseAdapter.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, m122960d2 = {"Lku/q1;", "Lma/a;", "Lku/h1$b;", "<init>", "()V", "Lqa/f;", "reader", "Lma/c0;", "customScalarAdapters", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lqa/f;Lma/c0;)Lku/h1$b;", "Lqa/g;", "writer", "value", "", "b", "(Lqa/g;Lma/c0;Lku/h1$b;)V", "", "", "Ljava/util/List;", "getRESPONSE_NAMES", "()Ljava/util/List;", "RESPONSE_NAMES", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: ku.q1 */
/* loaded from: classes15.dex */
public final class C42046q1 implements InterfaceC46460a<InsurtechDialog.DialogContent> {

    /* renamed from: a */
    @NotNull
    public static final C42046q1 f166896a = new C42046q1();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<String> RESPONSE_NAMES = C41062e.m123518e("__typename");

    @Override // ma.InterfaceC46460a
    @NotNull
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public InsurtechDialog.DialogContent fromJson(@NotNull InterfaceC62144f reader, @NotNull C46466c0 customScalarAdapters) throws IOException {
        InsurtechBenefitDialogContent insurtechBenefitDialogContentM132323a;
        InsurtechHeadingTextDialog insurtechHeadingTextDialogFromJson;
        InsurtechLearnMoreDialogContent insurtechLearnMoreDialogContentM132121a;
        InsurtechTextDialog insurtechTextDialogFromJson;
        InsurtechPricePresentationDialogContent insurtechPricePresentationDialogContentFromJson;
        InsurtechResidencyDialogContent insurtechResidencyDialogContentFromJson;
        Intrinsics.checkNotNullParameter(reader, "reader");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        InsurtechResidencySelectGroupTemplate insurtechResidencySelectGroupTemplateFromJson = null;
        String strFromJson = null;
        while (reader.selectName(RESPONSE_NAMES) == 0) {
            strFromJson = C46463b.f186407a.fromJson(reader, customScalarAdapters);
        }
        if (strFromJson == null) {
            throw new IllegalStateException("__typename was not found");
        }
        if (C46487n.m146445c(C46487n.m146453k("InsurtechBenefitDialogContent"), customScalarAdapters.falseVariables, strFromJson, customScalarAdapters.deferredFragmentIdentifiers, null)) {
            reader.rewind();
            insurtechBenefitDialogContentM132323a = C42006n0.f166737a.fromJson(reader, customScalarAdapters);
        } else {
            insurtechBenefitDialogContentM132323a = null;
        }
        if (C46487n.m146445c(C46487n.m146453k("InsurtechHeadingTextDialog"), customScalarAdapters.falseVariables, strFromJson, customScalarAdapters.deferredFragmentIdentifiers, null)) {
            reader.rewind();
            insurtechHeadingTextDialogFromJson = C42164z2.f167261a.fromJson(reader, customScalarAdapters);
        } else {
            insurtechHeadingTextDialogFromJson = null;
        }
        if (C46487n.m146445c(C46487n.m146453k("InsurtechLearnMoreDialogContent"), customScalarAdapters.falseVariables, strFromJson, customScalarAdapters.deferredFragmentIdentifiers, null)) {
            reader.rewind();
            insurtechLearnMoreDialogContentM132121a = C41942i3.f166535a.fromJson(reader, customScalarAdapters);
        } else {
            insurtechLearnMoreDialogContentM132121a = null;
        }
        if (C46487n.m146445c(C46487n.m146453k("InsurtechTextDialog"), customScalarAdapters.falseVariables, strFromJson, customScalarAdapters.deferredFragmentIdentifiers, null)) {
            reader.rewind();
            insurtechTextDialogFromJson = C42120va.f167137a.fromJson(reader, customScalarAdapters);
        } else {
            insurtechTextDialogFromJson = null;
        }
        if (C46487n.m146445c(C46487n.m146453k("InsurtechPricePresentationDialogContent"), customScalarAdapters.falseVariables, strFromJson, customScalarAdapters.deferredFragmentIdentifiers, null)) {
            reader.rewind();
            insurtechPricePresentationDialogContentFromJson = C41832a5.f166105a.fromJson(reader, customScalarAdapters);
        } else {
            insurtechPricePresentationDialogContentFromJson = null;
        }
        if (C46487n.m146445c(C46487n.m146453k("InsurtechResidencyDialogContent"), customScalarAdapters.falseVariables, strFromJson, customScalarAdapters.deferredFragmentIdentifiers, null)) {
            reader.rewind();
            insurtechResidencyDialogContentFromJson = C41999m6.f166718a.fromJson(reader, customScalarAdapters);
        } else {
            insurtechResidencyDialogContentFromJson = null;
        }
        if (C46487n.m146445c(C46487n.m146453k("InsurtechResidencySelectGroupTemplate"), customScalarAdapters.falseVariables, strFromJson, customScalarAdapters.deferredFragmentIdentifiers, null)) {
            reader.rewind();
            insurtechResidencySelectGroupTemplateFromJson = C41862c7.f166213a.fromJson(reader, customScalarAdapters);
        }
        return new InsurtechDialog.DialogContent(strFromJson, insurtechBenefitDialogContentM132323a, insurtechHeadingTextDialogFromJson, insurtechLearnMoreDialogContentM132121a, insurtechTextDialogFromJson, insurtechPricePresentationDialogContentFromJson, insurtechResidencyDialogContentFromJson, insurtechResidencySelectGroupTemplateFromJson);
    }

    @Override // ma.InterfaceC46460a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public void toJson(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, @NotNull InsurtechDialog.DialogContent value) throws IOException {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        Intrinsics.checkNotNullParameter(value, "value");
        writer.mo193593r0("__typename");
        C46463b.f186407a.toJson(writer, customScalarAdapters, value.get__typename());
        if (value.getInsurtechBenefitDialogContent() != null) {
            C42006n0.f166737a.toJson(writer, customScalarAdapters, value.getInsurtechBenefitDialogContent());
        }
        if (value.getInsurtechHeadingTextDialog() != null) {
            C42164z2.f167261a.toJson(writer, customScalarAdapters, value.getInsurtechHeadingTextDialog());
        }
        if (value.getInsurtechLearnMoreDialogContent() != null) {
            C41942i3.f166535a.toJson(writer, customScalarAdapters, value.getInsurtechLearnMoreDialogContent());
        }
        if (value.getInsurtechTextDialog() != null) {
            C42120va.f167137a.toJson(writer, customScalarAdapters, value.getInsurtechTextDialog());
        }
        if (value.getInsurtechPricePresentationDialogContent() != null) {
            C41832a5.f166105a.toJson(writer, customScalarAdapters, value.getInsurtechPricePresentationDialogContent());
        }
        if (value.getInsurtechResidencyDialogContent() != null) {
            C41999m6.f166718a.toJson(writer, customScalarAdapters, value.getInsurtechResidencyDialogContent());
        }
        if (value.getInsurtechResidencySelectGroupTemplate() != null) {
            C41862c7.f166213a.toJson(writer, customScalarAdapters, value.getInsurtechResidencySelectGroupTemplate());
        }
    }
}
