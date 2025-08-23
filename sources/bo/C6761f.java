package bo;

import bo.DirectFeedbackPageFragment;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import ge.C29630ta;
import ge.C29648v2;
import ge.EgdsErrorSummary;
import ge.EgdsTextWrapper;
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
import p746xn.C83429b;
import p746xn.C83433f;
import p746xn.DirectFeedbackMultiSelectGroup;
import p746xn.DirectFeedbackRadioGroup;
import p816zn.C88050b;
import p816zn.DirectFeedbackInputField;
import qa.InterfaceC62144f;
import qa.InterfaceC62145g;

/* compiled from: DirectFeedbackPageFragmentImpl_ResponseAdapter.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, m122960d2 = {"Lbo/f;", "Lma/a;", "Lbo/a$d;", "<init>", "()V", "Lqa/f;", "reader", "Lma/c0;", "customScalarAdapters", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lqa/f;Lma/c0;)Lbo/a$d;", "Lqa/g;", "writer", "value", "", "b", "(Lqa/g;Lma/c0;Lbo/a$d;)V", "", "", "Ljava/util/List;", "getRESPONSE_NAMES", "()Ljava/util/List;", "RESPONSE_NAMES", "direct-feedback_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: bo.f */
/* loaded from: classes14.dex */
public final class C6761f implements InterfaceC46460a<DirectFeedbackPageFragment.Element> {

    /* renamed from: a */
    @NotNull
    public static final C6761f f35398a = new C6761f();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<String> RESPONSE_NAMES = C41062e.m123518e("__typename");

    /* renamed from: c */
    public static final int f35400c = 8;

    @Override // ma.InterfaceC46460a
    @NotNull
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public DirectFeedbackPageFragment.Element fromJson(@NotNull InterfaceC62144f reader, @NotNull C46466c0 customScalarAdapters) throws IOException {
        EgdsErrorSummary egdsErrorSummaryFromJson;
        DirectFeedbackTextListFragment directFeedbackTextListFragmentFromJson;
        EgdsTextWrapper egdsTextWrapperFromJson;
        DirectFeedbackRadioGroup directFeedbackRadioGroupFromJson;
        DirectFeedbackTextArea directFeedbackTextAreaFromJson;
        DirectFeedbackMultiSelectGroup directFeedbackMultiSelectGroupFromJson;
        Intrinsics.checkNotNullParameter(reader, "reader");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        DirectFeedbackInputField directFeedbackInputFieldFromJson = null;
        String strFromJson = null;
        while (reader.selectName(RESPONSE_NAMES) == 0) {
            strFromJson = C46463b.f186407a.fromJson(reader, customScalarAdapters);
        }
        if (strFromJson == null) {
            throw new IllegalStateException("__typename was not found");
        }
        if (C46487n.m146445c(C46487n.m146453k("EGDSErrorSummary"), customScalarAdapters.falseVariables, strFromJson, customScalarAdapters.deferredFragmentIdentifiers, null)) {
            reader.rewind();
            egdsErrorSummaryFromJson = C29648v2.f110625a.fromJson(reader, customScalarAdapters);
        } else {
            egdsErrorSummaryFromJson = null;
        }
        if (C46487n.m146445c(C46487n.m146453k("DirectFeedbackTextList"), customScalarAdapters.falseVariables, strFromJson, customScalarAdapters.deferredFragmentIdentifiers, null)) {
            reader.rewind();
            directFeedbackTextListFragmentFromJson = C6773r.f35458a.fromJson(reader, customScalarAdapters);
        } else {
            directFeedbackTextListFragmentFromJson = null;
        }
        if (C46487n.m146445c(C46487n.m146453k("EGDSBasicLocalizedText", "EGDSCardinalLocalizedText", "EGDSCompositeLocalizedText", "EGDSGraphicText", "EGDSHeading", "EGDSIconText", "EGDSInlineLink", "EGDSLocalizedTextTemplate", "EGDSParagraph", "EGDSPlainText", "EGDSSpannableText", "EGDSStandardLink", "EGDSStylizedText", "EGDSTextIconLinkListItem", "EGDSTextIconListItem", "EGDSTextStandardListItem", "EGDSTextWithMarkListItem"), customScalarAdapters.falseVariables, strFromJson, customScalarAdapters.deferredFragmentIdentifiers, null)) {
            reader.rewind();
            egdsTextWrapperFromJson = C29630ta.f110545a.fromJson(reader, customScalarAdapters);
        } else {
            egdsTextWrapperFromJson = null;
        }
        if (C46487n.m146445c(C46487n.m146453k("DirectFeedbackRadioGroup"), customScalarAdapters.falseVariables, strFromJson, customScalarAdapters.deferredFragmentIdentifiers, null)) {
            reader.rewind();
            directFeedbackRadioGroupFromJson = C83433f.f343984a.fromJson(reader, customScalarAdapters);
        } else {
            directFeedbackRadioGroupFromJson = null;
        }
        if (C46487n.m146445c(C46487n.m146453k("DirectFeedbackTextArea"), customScalarAdapters.falseVariables, strFromJson, customScalarAdapters.deferredFragmentIdentifiers, null)) {
            reader.rewind();
            directFeedbackTextAreaFromJson = C6768m.f35436a.fromJson(reader, customScalarAdapters);
        } else {
            directFeedbackTextAreaFromJson = null;
        }
        if (C46487n.m146445c(C46487n.m146453k("DirectFeedbackMultiSelectGroup"), customScalarAdapters.falseVariables, strFromJson, customScalarAdapters.deferredFragmentIdentifiers, null)) {
            reader.rewind();
            directFeedbackMultiSelectGroupFromJson = C83429b.f343972a.fromJson(reader, customScalarAdapters);
        } else {
            directFeedbackMultiSelectGroupFromJson = null;
        }
        if (C46487n.m146445c(C46487n.m146453k("DirectFeedbackInputField"), customScalarAdapters.falseVariables, strFromJson, customScalarAdapters.deferredFragmentIdentifiers, null)) {
            reader.rewind();
            directFeedbackInputFieldFromJson = C88050b.f364283a.fromJson(reader, customScalarAdapters);
        }
        return new DirectFeedbackPageFragment.Element(strFromJson, egdsErrorSummaryFromJson, directFeedbackTextListFragmentFromJson, egdsTextWrapperFromJson, directFeedbackRadioGroupFromJson, directFeedbackTextAreaFromJson, directFeedbackMultiSelectGroupFromJson, directFeedbackInputFieldFromJson);
    }

    @Override // ma.InterfaceC46460a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public void toJson(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, @NotNull DirectFeedbackPageFragment.Element value) throws IOException {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        Intrinsics.checkNotNullParameter(value, "value");
        writer.mo193593r0("__typename");
        C46463b.f186407a.toJson(writer, customScalarAdapters, value.get__typename());
        if (value.getEgdsErrorSummary() != null) {
            C29648v2.f110625a.toJson(writer, customScalarAdapters, value.getEgdsErrorSummary());
        }
        if (value.getDirectFeedbackTextListFragment() != null) {
            C6773r.f35458a.toJson(writer, customScalarAdapters, value.getDirectFeedbackTextListFragment());
        }
        if (value.getEgdsTextWrapper() != null) {
            C29630ta.f110545a.toJson(writer, customScalarAdapters, value.getEgdsTextWrapper());
        }
        if (value.getDirectFeedbackRadioGroup() != null) {
            C83433f.f343984a.toJson(writer, customScalarAdapters, value.getDirectFeedbackRadioGroup());
        }
        if (value.getDirectFeedbackTextArea() != null) {
            C6768m.f35436a.toJson(writer, customScalarAdapters, value.getDirectFeedbackTextArea());
        }
        if (value.getDirectFeedbackMultiSelectGroup() != null) {
            C83429b.f343972a.toJson(writer, customScalarAdapters, value.getDirectFeedbackMultiSelectGroup());
        }
        if (value.getDirectFeedbackInputField() != null) {
            C88050b.f364283a.toJson(writer, customScalarAdapters, value.getDirectFeedbackInputField());
        }
    }
}
