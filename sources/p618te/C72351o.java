package p618te;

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
import p618te.ChatEGDSSpannableInlineContentFragment;
import qa.InterfaceC62144f;
import qa.InterfaceC62145g;

/* compiled from: ChatEGDSSpannableInlineContentFragmentImpl_ResponseAdapter.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, m122960d2 = {"Lte/o;", "Lma/a;", "Lte/n;", "<init>", "()V", "Lqa/f;", "reader", "Lma/c0;", "customScalarAdapters", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lqa/f;Lma/c0;)Lte/n;", "Lqa/g;", "writer", "value", "", "b", "(Lqa/g;Lma/c0;Lte/n;)V", "", "", "Ljava/util/List;", "getRESPONSE_NAMES", "()Ljava/util/List;", "RESPONSE_NAMES", "virtual-agent_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: te.o */
/* loaded from: classes13.dex */
public final class C72351o implements InterfaceC46460a<ChatEGDSSpannableInlineContentFragment> {

    /* renamed from: a */
    @NotNull
    public static final C72351o f290375a = new C72351o();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<String> RESPONSE_NAMES = C41062e.m123518e("__typename");

    /* renamed from: c */
    public static final int f290377c = 8;

    @Override // ma.InterfaceC46460a
    @NotNull
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public ChatEGDSSpannableInlineContentFragment fromJson(@NotNull InterfaceC62144f reader, @NotNull C46466c0 customScalarAdapters) {
        ChatEGDSSpannableInlineContentFragment.OnEGDSStylizedText onEGDSStylizedTextFromJson;
        ChatEGDSSpannableInlineContentFragment.OnEGDSGraphicText onEGDSGraphicTextFromJson;
        ChatEGDSSpannableInlineContentFragment.OnEGDSStandardLink onEGDSStandardLinkFromJson;
        ChatEGDSSpannableInlineContentFragment.OnEGDSHeading onEGDSHeadingFromJson;
        Intrinsics.checkNotNullParameter(reader, "reader");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        ChatEGDSSpannableInlineContentFragment.OnEGDSPlainText onEGDSPlainTextFromJson = null;
        String strFromJson = null;
        while (reader.selectName(RESPONSE_NAMES) == 0) {
            strFromJson = C46463b.f186407a.fromJson(reader, customScalarAdapters);
        }
        if (strFromJson == null) {
            throw new IllegalStateException("__typename was not found");
        }
        if (C46487n.m146445c(C46487n.m146453k("EGDSStylizedText"), customScalarAdapters.falseVariables, strFromJson, customScalarAdapters.deferredFragmentIdentifiers, null)) {
            reader.rewind();
            onEGDSStylizedTextFromJson = C72406t.f290565a.fromJson(reader, customScalarAdapters);
        } else {
            onEGDSStylizedTextFromJson = null;
        }
        if (C46487n.m146445c(C46487n.m146453k("EGDSGraphicText"), customScalarAdapters.falseVariables, strFromJson, customScalarAdapters.deferredFragmentIdentifiers, null)) {
            reader.rewind();
            onEGDSGraphicTextFromJson = C72362p.f290408a.fromJson(reader, customScalarAdapters);
        } else {
            onEGDSGraphicTextFromJson = null;
        }
        if (C46487n.m146445c(C46487n.m146453k("EGDSStandardLink"), customScalarAdapters.falseVariables, strFromJson, customScalarAdapters.deferredFragmentIdentifiers, null)) {
            reader.rewind();
            onEGDSStandardLinkFromJson = C72395s.f290517a.fromJson(reader, customScalarAdapters);
        } else {
            onEGDSStandardLinkFromJson = null;
        }
        if (C46487n.m146445c(C46487n.m146453k("EGDSHeading"), customScalarAdapters.falseVariables, strFromJson, customScalarAdapters.deferredFragmentIdentifiers, null)) {
            reader.rewind();
            onEGDSHeadingFromJson = C72373q.f290441a.fromJson(reader, customScalarAdapters);
        } else {
            onEGDSHeadingFromJson = null;
        }
        if (C46487n.m146445c(C46487n.m146453k("EGDSPlainText"), customScalarAdapters.falseVariables, strFromJson, customScalarAdapters.deferredFragmentIdentifiers, null)) {
            reader.rewind();
            onEGDSPlainTextFromJson = C72384r.f290484a.fromJson(reader, customScalarAdapters);
        }
        return new ChatEGDSSpannableInlineContentFragment(strFromJson, onEGDSStylizedTextFromJson, onEGDSGraphicTextFromJson, onEGDSStandardLinkFromJson, onEGDSHeadingFromJson, onEGDSPlainTextFromJson);
    }

    @Override // ma.InterfaceC46460a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public void toJson(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, @NotNull ChatEGDSSpannableInlineContentFragment value) {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        Intrinsics.checkNotNullParameter(value, "value");
        writer.mo193593r0("__typename");
        C46463b.f186407a.toJson(writer, customScalarAdapters, value.get__typename());
        if (value.getOnEGDSStylizedText() != null) {
            C72406t.f290565a.toJson(writer, customScalarAdapters, value.getOnEGDSStylizedText());
        }
        if (value.getOnEGDSGraphicText() != null) {
            C72362p.f290408a.toJson(writer, customScalarAdapters, value.getOnEGDSGraphicText());
        }
        if (value.getOnEGDSStandardLink() != null) {
            C72395s.f290517a.toJson(writer, customScalarAdapters, value.getOnEGDSStandardLink());
        }
        if (value.getOnEGDSHeading() != null) {
            C72373q.f290441a.toJson(writer, customScalarAdapters, value.getOnEGDSHeading());
        }
        if (value.getOnEGDSPlainText() != null) {
            C72384r.f290484a.toJson(writer, customScalarAdapters, value.getOnEGDSPlainText());
        }
    }
}
