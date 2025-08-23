package p415lq;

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
import p714wr.C80257a0;
import p714wr.C80299c0;
import p714wr.C80362f0;
import p714wr.C80404h0;
import p714wr.C80426i1;
import p714wr.C80508m0;
import p714wr.C80697v0;
import p714wr.EGDSHeadingFragment;
import p714wr.EGDSIconTextFragment;
import p714wr.EGDSParagraphFragment;
import p714wr.EGDSPlainTextFragment;
import p714wr.EGDSSpannableTextFragment;
import p714wr.EGDSStandardLinkFragment;
import p714wr.EGDSStylizedTextFragment;
import qa.InterfaceC62144f;
import qa.InterfaceC62145g;

/* compiled from: EGDSTextFragmentImpl_ResponseAdapter.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, m122960d2 = {"Llq/y0;", "Lma/a;", "Llq/x0;", "<init>", "()V", "Lqa/f;", "reader", "Lma/c0;", "customScalarAdapters", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lqa/f;Lma/c0;)Llq/x0;", "Lqa/g;", "writer", "value", "", "b", "(Lqa/g;Lma/c0;Llq/x0;)V", "", "", "Ljava/util/List;", "getRESPONSE_NAMES", "()Ljava/util/List;", "RESPONSE_NAMES", "flights_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: lq.y0 */
/* loaded from: classes14.dex */
public final class C45018y0 implements InterfaceC46460a<EGDSTextFragment> {

    /* renamed from: a */
    @NotNull
    public static final C45018y0 f180856a = new C45018y0();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<String> RESPONSE_NAMES = C41062e.m123518e("__typename");

    /* renamed from: c */
    public static final int f180858c = 8;

    @Override // ma.InterfaceC46460a
    @NotNull
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public EGDSTextFragment fromJson(@NotNull InterfaceC62144f reader, @NotNull C46466c0 customScalarAdapters) throws IOException {
        EGDSHeadingFragment eGDSHeadingFragmentFromJson;
        EGDSGraphicTextFragment eGDSGraphicTextFragmentM141653a;
        EGDSSpannableTextFragment eGDSSpannableTextFragmentFromJson;
        EGDSPlainTextFragment eGDSPlainTextFragmentFromJson;
        EGDSStylizedTextFragment eGDSStylizedTextFragmentFromJson;
        EGDSIconTextFragment eGDSIconTextFragmentM253809a;
        EGDSParagraphFragment eGDSParagraphFragmentFromJson;
        EGDSStandardLinkFragment eGDSStandardLinkFragmentM255310a;
        Intrinsics.checkNotNullParameter(reader, "reader");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        EGDSInlineLinkFragment eGDSInlineLinkFragmentM141945a = null;
        String strFromJson = null;
        while (reader.selectName(RESPONSE_NAMES) == 0) {
            strFromJson = C46463b.f186407a.fromJson(reader, customScalarAdapters);
        }
        if (strFromJson == null) {
            throw new IllegalStateException("__typename was not found");
        }
        if (C46487n.m146445c(C46487n.m146453k("EGDSHeading"), customScalarAdapters.falseVariables, strFromJson, customScalarAdapters.deferredFragmentIdentifiers, null)) {
            reader.rewind();
            eGDSHeadingFragmentFromJson = C80257a0.f331837a.fromJson(reader, customScalarAdapters);
        } else {
            eGDSHeadingFragmentFromJson = null;
        }
        if (C46487n.m146445c(C46487n.m146453k("EGDSGraphicText"), customScalarAdapters.falseVariables, strFromJson, customScalarAdapters.deferredFragmentIdentifiers, null)) {
            reader.rewind();
            eGDSGraphicTextFragmentM141653a = C44904s0.f180439a.fromJson(reader, customScalarAdapters);
        } else {
            eGDSGraphicTextFragmentM141653a = null;
        }
        if (C46487n.m146445c(C46487n.m146453k("EGDSSpannableText"), customScalarAdapters.falseVariables, strFromJson, customScalarAdapters.deferredFragmentIdentifiers, null)) {
            reader.rewind();
            eGDSSpannableTextFragmentFromJson = C80508m0.f332891a.fromJson(reader, customScalarAdapters);
        } else {
            eGDSSpannableTextFragmentFromJson = null;
        }
        if (C46487n.m146445c(C46487n.m146453k("EGDSPlainText"), customScalarAdapters.falseVariables, strFromJson, customScalarAdapters.deferredFragmentIdentifiers, null)) {
            reader.rewind();
            eGDSPlainTextFragmentFromJson = C80404h0.f332508a.fromJson(reader, customScalarAdapters);
        } else {
            eGDSPlainTextFragmentFromJson = null;
        }
        if (C46487n.m146445c(C46487n.m146453k("EGDSStylizedText"), customScalarAdapters.falseVariables, strFromJson, customScalarAdapters.deferredFragmentIdentifiers, null)) {
            reader.rewind();
            eGDSStylizedTextFragmentFromJson = C80426i1.f332587a.fromJson(reader, customScalarAdapters);
        } else {
            eGDSStylizedTextFragmentFromJson = null;
        }
        if (C46487n.m146445c(C46487n.m146453k("EGDSIconText"), customScalarAdapters.falseVariables, strFromJson, customScalarAdapters.deferredFragmentIdentifiers, null)) {
            reader.rewind();
            eGDSIconTextFragmentM253809a = C80299c0.f332018a.fromJson(reader, customScalarAdapters);
        } else {
            eGDSIconTextFragmentM253809a = null;
        }
        if (C46487n.m146445c(C46487n.m146453k("EGDSParagraph"), customScalarAdapters.falseVariables, strFromJson, customScalarAdapters.deferredFragmentIdentifiers, null)) {
            reader.rewind();
            eGDSParagraphFragmentFromJson = C80362f0.f332349a.fromJson(reader, customScalarAdapters);
        } else {
            eGDSParagraphFragmentFromJson = null;
        }
        if (C46487n.m146445c(C46487n.m146453k("EGDSStandardLink"), customScalarAdapters.falseVariables, strFromJson, customScalarAdapters.deferredFragmentIdentifiers, null)) {
            reader.rewind();
            eGDSStandardLinkFragmentM255310a = C80697v0.f333545a.fromJson(reader, customScalarAdapters);
        } else {
            eGDSStandardLinkFragmentM255310a = null;
        }
        if (C46487n.m146445c(C46487n.m146453k("EGDSInlineLink"), customScalarAdapters.falseVariables, strFromJson, customScalarAdapters.deferredFragmentIdentifiers, null)) {
            reader.rewind();
            eGDSInlineLinkFragmentM141945a = C44980w0.f180740a.fromJson(reader, customScalarAdapters);
        }
        return new EGDSTextFragment(strFromJson, eGDSHeadingFragmentFromJson, eGDSGraphicTextFragmentM141653a, eGDSSpannableTextFragmentFromJson, eGDSPlainTextFragmentFromJson, eGDSStylizedTextFragmentFromJson, eGDSIconTextFragmentM253809a, eGDSParagraphFragmentFromJson, eGDSStandardLinkFragmentM255310a, eGDSInlineLinkFragmentM141945a);
    }

    @Override // ma.InterfaceC46460a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public void toJson(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, @NotNull EGDSTextFragment value) throws IOException {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        Intrinsics.checkNotNullParameter(value, "value");
        writer.mo193593r0("__typename");
        C46463b.f186407a.toJson(writer, customScalarAdapters, value.get__typename());
        if (value.getEGDSHeadingFragment() != null) {
            C80257a0.f331837a.toJson(writer, customScalarAdapters, value.getEGDSHeadingFragment());
        }
        if (value.getEGDSGraphicTextFragment() != null) {
            C44904s0.f180439a.toJson(writer, customScalarAdapters, value.getEGDSGraphicTextFragment());
        }
        if (value.getEGDSSpannableTextFragment() != null) {
            C80508m0.f332891a.toJson(writer, customScalarAdapters, value.getEGDSSpannableTextFragment());
        }
        if (value.getEGDSPlainTextFragment() != null) {
            C80404h0.f332508a.toJson(writer, customScalarAdapters, value.getEGDSPlainTextFragment());
        }
        if (value.getEGDSStylizedTextFragment() != null) {
            C80426i1.f332587a.toJson(writer, customScalarAdapters, value.getEGDSStylizedTextFragment());
        }
        if (value.getEGDSIconTextFragment() != null) {
            C80299c0.f332018a.toJson(writer, customScalarAdapters, value.getEGDSIconTextFragment());
        }
        if (value.getEGDSParagraphFragment() != null) {
            C80362f0.f332349a.toJson(writer, customScalarAdapters, value.getEGDSParagraphFragment());
        }
        if (value.getEGDSStandardLinkFragment() != null) {
            C80697v0.f333545a.toJson(writer, customScalarAdapters, value.getEGDSStandardLinkFragment());
        }
        if (value.getEGDSInlineLinkFragment() != null) {
            C44980w0.f180740a.toJson(writer, customScalarAdapters, value.getEGDSInlineLinkFragment());
        }
    }
}
