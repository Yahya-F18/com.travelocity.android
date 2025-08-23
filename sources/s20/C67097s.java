package s20;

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
import s20.ShareContent;

/* compiled from: ShareContentImpl_ResponseAdapter.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, m122960d2 = {"Ls20/s;", "Lma/a;", "Ls20/r$a;", "<init>", "()V", "Lqa/f;", "reader", "Lma/c0;", "customScalarAdapters", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lqa/f;Lma/c0;)Ls20/r$a;", "Lqa/g;", "writer", "value", "", "b", "(Lqa/g;Lma/c0;Ls20/r$a;)V", "", "", "Ljava/util/List;", "getRESPONSE_NAMES", "()Ljava/util/List;", "RESPONSE_NAMES", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: s20.s */
/* loaded from: classes15.dex */
public final class C67097s implements InterfaceC46460a<ShareContent.InlineContent> {

    /* renamed from: a */
    @NotNull
    public static final C67097s f268635a = new C67097s();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<String> RESPONSE_NAMES = C41062e.m123518e("__typename");

    @Override // ma.InterfaceC46460a
    @NotNull
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public ShareContent.InlineContent fromJson(@NotNull InterfaceC62144f reader, @NotNull C46466c0 customScalarAdapters) throws IOException {
        ShareContent.OnEGDSPlainText onEGDSPlainTextFromJson;
        ShareContent.OnEGDSHeading onEGDSHeadingFromJson;
        ShareContent.OnEGDSStylizedText onEGDSStylizedTextFromJson;
        ShareContent.OnEGDSStandardLink onEGDSStandardLinkFromJson;
        ShareContent.OnEGDSGraphicText onEGDSGraphicTextFromJson;
        Intrinsics.checkNotNullParameter(reader, "reader");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        ShareContent.OnEGDSInlineLink onEGDSInlineLinkFromJson = null;
        String strFromJson = null;
        while (reader.selectName(RESPONSE_NAMES) == 0) {
            strFromJson = C46463b.f186407a.fromJson(reader, customScalarAdapters);
        }
        if (strFromJson == null) {
            throw new IllegalStateException("__typename was not found");
        }
        if (C46487n.m146445c(C46487n.m146453k("EGDSPlainText"), customScalarAdapters.falseVariables, strFromJson, customScalarAdapters.deferredFragmentIdentifiers, null)) {
            reader.rewind();
            onEGDSPlainTextFromJson = C67105w.f268658a.fromJson(reader, customScalarAdapters);
        } else {
            onEGDSPlainTextFromJson = null;
        }
        if (C46487n.m146445c(C46487n.m146453k("EGDSHeading"), customScalarAdapters.falseVariables, strFromJson, customScalarAdapters.deferredFragmentIdentifiers, null)) {
            reader.rewind();
            onEGDSHeadingFromJson = C67101u.f268643a.fromJson(reader, customScalarAdapters);
        } else {
            onEGDSHeadingFromJson = null;
        }
        if (C46487n.m146445c(C46487n.m146453k("EGDSStylizedText"), customScalarAdapters.falseVariables, strFromJson, customScalarAdapters.deferredFragmentIdentifiers, null)) {
            reader.rewind();
            onEGDSStylizedTextFromJson = C67109y.f268666a.fromJson(reader, customScalarAdapters);
        } else {
            onEGDSStylizedTextFromJson = null;
        }
        if (C46487n.m146445c(C46487n.m146453k("EGDSStandardLink"), customScalarAdapters.falseVariables, strFromJson, customScalarAdapters.deferredFragmentIdentifiers, null)) {
            reader.rewind();
            onEGDSStandardLinkFromJson = C67107x.f268662a.fromJson(reader, customScalarAdapters);
        } else {
            onEGDSStandardLinkFromJson = null;
        }
        if (C46487n.m146445c(C46487n.m146453k("EGDSGraphicText"), customScalarAdapters.falseVariables, strFromJson, customScalarAdapters.deferredFragmentIdentifiers, null)) {
            reader.rewind();
            onEGDSGraphicTextFromJson = C67099t.f268639a.fromJson(reader, customScalarAdapters);
        } else {
            onEGDSGraphicTextFromJson = null;
        }
        if (C46487n.m146445c(C46487n.m146453k("EGDSInlineLink"), customScalarAdapters.falseVariables, strFromJson, customScalarAdapters.deferredFragmentIdentifiers, null)) {
            reader.rewind();
            onEGDSInlineLinkFromJson = C67103v.f268654a.fromJson(reader, customScalarAdapters);
        }
        return new ShareContent.InlineContent(strFromJson, onEGDSPlainTextFromJson, onEGDSHeadingFromJson, onEGDSStylizedTextFromJson, onEGDSStandardLinkFromJson, onEGDSGraphicTextFromJson, onEGDSInlineLinkFromJson);
    }

    @Override // ma.InterfaceC46460a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public void toJson(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, @NotNull ShareContent.InlineContent value) throws IOException {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        Intrinsics.checkNotNullParameter(value, "value");
        writer.mo193593r0("__typename");
        C46463b.f186407a.toJson(writer, customScalarAdapters, value.get__typename());
        if (value.getOnEGDSPlainText() != null) {
            C67105w.f268658a.toJson(writer, customScalarAdapters, value.getOnEGDSPlainText());
        }
        if (value.getOnEGDSHeading() != null) {
            C67101u.f268643a.toJson(writer, customScalarAdapters, value.getOnEGDSHeading());
        }
        if (value.getOnEGDSStylizedText() != null) {
            C67109y.f268666a.toJson(writer, customScalarAdapters, value.getOnEGDSStylizedText());
        }
        if (value.getOnEGDSStandardLink() != null) {
            C67107x.f268662a.toJson(writer, customScalarAdapters, value.getOnEGDSStandardLink());
        }
        if (value.getOnEGDSGraphicText() != null) {
            C67099t.f268639a.toJson(writer, customScalarAdapters, value.getOnEGDSGraphicText());
        }
        if (value.getOnEGDSInlineLink() != null) {
            C67103v.f268654a.toJson(writer, customScalarAdapters, value.getOnEGDSInlineLink());
        }
    }
}
