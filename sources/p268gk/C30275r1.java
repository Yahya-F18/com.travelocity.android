package p268gk;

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
import p268gk.SmartFormSection;
import qa.InterfaceC62144f;
import qa.InterfaceC62145g;

/* compiled from: SmartFormSectionImpl_ResponseAdapter.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, m122960d2 = {"Lgk/r1;", "Lma/a;", "Lgk/q1$a;", "<init>", "()V", "Lqa/f;", "reader", "Lma/c0;", "customScalarAdapters", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lqa/f;Lma/c0;)Lgk/q1$a;", "Lqa/g;", "writer", "value", "", "b", "(Lqa/g;Lma/c0;Lgk/q1$a;)V", "", "", "Ljava/util/List;", "getRESPONSE_NAMES", "()Ljava/util/List;", "RESPONSE_NAMES", "checkout_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: gk.r1 */
/* loaded from: classes13.dex */
public final class C30275r1 implements InterfaceC46460a<SmartFormSection.Element> {

    /* renamed from: a */
    @NotNull
    public static final C30275r1 f113226a = new C30275r1();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<String> RESPONSE_NAMES = C41062e.m123518e("__typename");

    /* renamed from: c */
    public static final int f113228c = 8;

    @Override // ma.InterfaceC46460a
    @NotNull
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public SmartFormSection.Element fromJson(@NotNull InterfaceC62144f reader, @NotNull C46466c0 customScalarAdapters) throws IOException {
        SmartFormInput smartFormInputFromJson;
        SmartFormText smartFormTextFromJson;
        SmartFormFieldSet smartFormFieldSetFromJson;
        SmartFormCard smartFormCardFromJson;
        SmartFormPrefillSelection smartFormPrefillSelectionM90263a;
        SmartFormMergeToggle smartFormMergeToggleFromJson;
        Intrinsics.checkNotNullParameter(reader, "reader");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        SmartFormSubSection smartFormSubSectionM90333a = null;
        String strFromJson = null;
        while (reader.selectName(RESPONSE_NAMES) == 0) {
            strFromJson = C46463b.f186407a.fromJson(reader, customScalarAdapters);
        }
        if (strFromJson == null) {
            throw new IllegalStateException("__typename was not found");
        }
        if (C46487n.m146445c(C46487n.m146453k("SmartFormInput"), customScalarAdapters.falseVariables, strFromJson, customScalarAdapters.deferredFragmentIdentifiers, null)) {
            reader.rewind();
            smartFormInputFromJson = C30222e0.f113005a.fromJson(reader, customScalarAdapters);
        } else {
            smartFormInputFromJson = null;
        }
        if (C46487n.m146445c(C46487n.m146453k("SmartFormText"), customScalarAdapters.falseVariables, strFromJson, customScalarAdapters.deferredFragmentIdentifiers, null)) {
            reader.rewind();
            smartFormTextFromJson = C30248k2.f113110a.fromJson(reader, customScalarAdapters);
        } else {
            smartFormTextFromJson = null;
        }
        if (C46487n.m146445c(C46487n.m146453k("SmartFormFieldSet"), customScalarAdapters.falseVariables, strFromJson, customScalarAdapters.deferredFragmentIdentifiers, null)) {
            reader.rewind();
            smartFormFieldSetFromJson = C30299y.f113335a.fromJson(reader, customScalarAdapters);
        } else {
            smartFormFieldSetFromJson = null;
        }
        if (C46487n.m146445c(C46487n.m146453k("SmartFormCard"), customScalarAdapters.falseVariables, strFromJson, customScalarAdapters.deferredFragmentIdentifiers, null)) {
            reader.rewind();
            smartFormCardFromJson = C30225f.f113020a.fromJson(reader, customScalarAdapters);
        } else {
            smartFormCardFromJson = null;
        }
        if (C46487n.m146445c(C46487n.m146453k("SmartFormPrefillSelection"), customScalarAdapters.falseVariables, strFromJson, customScalarAdapters.deferredFragmentIdentifiers, null)) {
            reader.rewind();
            smartFormPrefillSelectionM90263a = C30219d1.f112996a.fromJson(reader, customScalarAdapters);
        } else {
            smartFormPrefillSelectionM90263a = null;
        }
        if (C46487n.m146445c(C46487n.m146453k("SmartFormMergeToggle"), customScalarAdapters.falseVariables, strFromJson, customScalarAdapters.deferredFragmentIdentifiers, null)) {
            reader.rewind();
            smartFormMergeToggleFromJson = C30238i0.f113069a.fromJson(reader, customScalarAdapters);
        } else {
            smartFormMergeToggleFromJson = null;
        }
        if (C46487n.m146445c(C46487n.m146453k("SmartFormSubSection"), customScalarAdapters.falseVariables, strFromJson, customScalarAdapters.deferredFragmentIdentifiers, null)) {
            reader.rewind();
            smartFormSubSectionM90333a = C30240i2.f113081a.fromJson(reader, customScalarAdapters);
        }
        return new SmartFormSection.Element(strFromJson, smartFormInputFromJson, smartFormTextFromJson, smartFormFieldSetFromJson, smartFormCardFromJson, smartFormPrefillSelectionM90263a, smartFormMergeToggleFromJson, smartFormSubSectionM90333a);
    }

    @Override // ma.InterfaceC46460a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public void toJson(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, @NotNull SmartFormSection.Element value) throws IOException {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        Intrinsics.checkNotNullParameter(value, "value");
        writer.mo193593r0("__typename");
        C46463b.f186407a.toJson(writer, customScalarAdapters, value.get__typename());
        if (value.getSmartFormInput() != null) {
            C30222e0.f113005a.toJson(writer, customScalarAdapters, value.getSmartFormInput());
        }
        if (value.getSmartFormText() != null) {
            C30248k2.f113110a.toJson(writer, customScalarAdapters, value.getSmartFormText());
        }
        if (value.getSmartFormFieldSet() != null) {
            C30299y.f113335a.toJson(writer, customScalarAdapters, value.getSmartFormFieldSet());
        }
        if (value.getSmartFormCard() != null) {
            C30225f.f113020a.toJson(writer, customScalarAdapters, value.getSmartFormCard());
        }
        if (value.getSmartFormPrefillSelection() != null) {
            C30219d1.f112996a.toJson(writer, customScalarAdapters, value.getSmartFormPrefillSelection());
        }
        if (value.getSmartFormMergeToggle() != null) {
            C30238i0.f113069a.toJson(writer, customScalarAdapters, value.getSmartFormMergeToggle());
        }
        if (value.getSmartFormSubSection() != null) {
            C30240i2.f113081a.toJson(writer, customScalarAdapters, value.getSmartFormSubSection());
        }
    }
}
