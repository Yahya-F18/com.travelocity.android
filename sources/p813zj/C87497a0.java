package p813zj;

import com.expedia.bookings.launch.profilecompleteness.ProfileCompletenessDataTransformerKt;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import ge.C29575p7;
import ge.C29692y7;
import ge.C29702z4;
import ge.EgdsInlineLink;
import ge.EgdsSpannableText;
import ge.EgdsStandardLink;
import java.io.IOException;
import java.util.List;
import ke.C40136b4;
import ke.C40165g3;
import ke.C40172h4;
import ke.UITertiaryButton;
import ke.UiPrimaryButton;
import ke.UiSecondaryButton;
import kotlin.Metadata;
import kotlin.collections.C41062e;
import kotlin.jvm.internal.Intrinsics;
import ma.C46463b;
import ma.C46466c0;
import ma.C46487n;
import ma.InterfaceC46460a;
import org.jetbrains.annotations.NotNull;
import p813zj.DirectFeedbackCallToAction;
import qa.InterfaceC62144f;
import qa.InterfaceC62145g;

/* compiled from: DirectFeedbackCallToActionImpl_ResponseAdapter.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, m122960d2 = {"Lzj/a0;", "Lma/a;", "Lzj/w$c;", "<init>", "()V", "Lqa/f;", "reader", "Lma/c0;", "customScalarAdapters", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lqa/f;Lma/c0;)Lzj/w$c;", "Lqa/g;", "writer", "value", "", "b", "(Lqa/g;Lma/c0;Lzj/w$c;)V", "", "", "Ljava/util/List;", "getRESPONSE_NAMES", "()Ljava/util/List;", "RESPONSE_NAMES", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: zj.a0 */
/* loaded from: classes13.dex */
public final class C87497a0 implements InterfaceC46460a<DirectFeedbackCallToAction.PostSubmitDisplay> {

    /* renamed from: a */
    @NotNull
    public static final C87497a0 f362296a = new C87497a0();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<String> RESPONSE_NAMES = C41062e.m123518e("__typename");

    @Override // ma.InterfaceC46460a
    @NotNull
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public DirectFeedbackCallToAction.PostSubmitDisplay fromJson(@NotNull InterfaceC62144f reader, @NotNull C46466c0 customScalarAdapters) throws IOException {
        UiPrimaryButton uiPrimaryButtonFromJson;
        UiSecondaryButton uiSecondaryButtonFromJson;
        UITertiaryButton uITertiaryButtonFromJson;
        EgdsStandardLink egdsStandardLinkFromJson;
        EgdsInlineLink egdsInlineLinkFromJson;
        Intrinsics.checkNotNullParameter(reader, "reader");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        EgdsSpannableText egdsSpannableTextFromJson = null;
        String strFromJson = null;
        while (reader.selectName(RESPONSE_NAMES) == 0) {
            strFromJson = C46463b.f186407a.fromJson(reader, customScalarAdapters);
        }
        if (strFromJson == null) {
            throw new IllegalStateException("__typename was not found");
        }
        if (C46487n.m146445c(C46487n.m146453k(ProfileCompletenessDataTransformerKt.PRIMARY_BUTTON_TYPE), customScalarAdapters.falseVariables, strFromJson, customScalarAdapters.deferredFragmentIdentifiers, null)) {
            reader.rewind();
            uiPrimaryButtonFromJson = C40136b4.f156192a.fromJson(reader, customScalarAdapters);
        } else {
            uiPrimaryButtonFromJson = null;
        }
        if (C46487n.m146445c(C46487n.m146453k("UISecondaryButton"), customScalarAdapters.falseVariables, strFromJson, customScalarAdapters.deferredFragmentIdentifiers, null)) {
            reader.rewind();
            uiSecondaryButtonFromJson = C40172h4.f156341a.fromJson(reader, customScalarAdapters);
        } else {
            uiSecondaryButtonFromJson = null;
        }
        if (C46487n.m146445c(C46487n.m146453k(ProfileCompletenessDataTransformerKt.SECONDARY_BUTTON_TYPE), customScalarAdapters.falseVariables, strFromJson, customScalarAdapters.deferredFragmentIdentifiers, null)) {
            reader.rewind();
            uITertiaryButtonFromJson = C40165g3.f156306a.fromJson(reader, customScalarAdapters);
        } else {
            uITertiaryButtonFromJson = null;
        }
        if (C46487n.m146445c(C46487n.m146453k("EGDSStandardLink"), customScalarAdapters.falseVariables, strFromJson, customScalarAdapters.deferredFragmentIdentifiers, null)) {
            reader.rewind();
            egdsStandardLinkFromJson = C29692y7.f110770a.fromJson(reader, customScalarAdapters);
        } else {
            egdsStandardLinkFromJson = null;
        }
        if (C46487n.m146445c(C46487n.m146453k("EGDSInlineLink"), customScalarAdapters.falseVariables, strFromJson, customScalarAdapters.deferredFragmentIdentifiers, null)) {
            reader.rewind();
            egdsInlineLinkFromJson = C29702z4.f110826a.fromJson(reader, customScalarAdapters);
        } else {
            egdsInlineLinkFromJson = null;
        }
        if (C46487n.m146445c(C46487n.m146453k("EGDSSpannableText"), customScalarAdapters.falseVariables, strFromJson, customScalarAdapters.deferredFragmentIdentifiers, null)) {
            reader.rewind();
            egdsSpannableTextFromJson = C29575p7.f110321a.fromJson(reader, customScalarAdapters);
        }
        return new DirectFeedbackCallToAction.PostSubmitDisplay(strFromJson, uiPrimaryButtonFromJson, uiSecondaryButtonFromJson, uITertiaryButtonFromJson, egdsStandardLinkFromJson, egdsInlineLinkFromJson, egdsSpannableTextFromJson);
    }

    @Override // ma.InterfaceC46460a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public void toJson(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, @NotNull DirectFeedbackCallToAction.PostSubmitDisplay value) throws IOException {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        Intrinsics.checkNotNullParameter(value, "value");
        writer.mo193593r0("__typename");
        C46463b.f186407a.toJson(writer, customScalarAdapters, value.get__typename());
        if (value.getUiPrimaryButton() != null) {
            C40136b4.f156192a.toJson(writer, customScalarAdapters, value.getUiPrimaryButton());
        }
        if (value.getUiSecondaryButton() != null) {
            C40172h4.f156341a.toJson(writer, customScalarAdapters, value.getUiSecondaryButton());
        }
        if (value.getUITertiaryButton() != null) {
            C40165g3.f156306a.toJson(writer, customScalarAdapters, value.getUITertiaryButton());
        }
        if (value.getEgdsStandardLink() != null) {
            C29692y7.f110770a.toJson(writer, customScalarAdapters, value.getEgdsStandardLink());
        }
        if (value.getEgdsInlineLink() != null) {
            C29702z4.f110826a.toJson(writer, customScalarAdapters, value.getEgdsInlineLink());
        }
        if (value.getEgdsSpannableText() != null) {
            C29575p7.f110321a.toJson(writer, customScalarAdapters, value.getEgdsSpannableText());
        }
    }
}
