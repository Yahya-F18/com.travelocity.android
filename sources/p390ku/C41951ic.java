package p390ku;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import ge.C29413d9;
import ge.C29587q6;
import ge.C29692y7;
import ge.EgdsPlainText;
import ge.EgdsStandardLink;
import ge.EgdsStylizedText;
import java.io.IOException;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.C41062e;
import kotlin.jvm.internal.Intrinsics;
import ma.C46463b;
import ma.C46466c0;
import ma.C46487n;
import ma.InterfaceC46460a;
import nu.C56058f0;
import nu.InsurtechExperienceDialogTrigger;
import org.jetbrains.annotations.NotNull;
import p390ku.UpfunnelInsurtechSpannableText;
import qa.InterfaceC62144f;
import qa.InterfaceC62145g;

/* compiled from: UpfunnelInsurtechSpannableTextImpl_ResponseAdapter.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, m122960d2 = {"Lku/ic;", "Lma/a;", "Lku/hc$a;", "<init>", "()V", "Lqa/f;", "reader", "Lma/c0;", "customScalarAdapters", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lqa/f;Lma/c0;)Lku/hc$a;", "Lqa/g;", "writer", "value", "", "b", "(Lqa/g;Lma/c0;Lku/hc$a;)V", "", "", "Ljava/util/List;", "getRESPONSE_NAMES", "()Ljava/util/List;", "RESPONSE_NAMES", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: ku.ic */
/* loaded from: classes15.dex */
public final class C41951ic implements InterfaceC46460a<UpfunnelInsurtechSpannableText.Content> {

    /* renamed from: a */
    @NotNull
    public static final C41951ic f166575a = new C41951ic();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<String> RESPONSE_NAMES = C41062e.m123518e("__typename");

    @Override // ma.InterfaceC46460a
    @NotNull
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public UpfunnelInsurtechSpannableText.Content fromJson(@NotNull InterfaceC62144f reader, @NotNull C46466c0 customScalarAdapters) throws IOException {
        EgdsPlainText egdsPlainTextFromJson;
        EgdsStandardLink egdsStandardLinkFromJson;
        UpfunnelInsurtechLink upfunnelInsurtechLinkFromJson;
        EgdsStylizedText egdsStylizedTextFromJson;
        Intrinsics.checkNotNullParameter(reader, "reader");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        InsurtechExperienceDialogTrigger insurtechExperienceDialogTriggerM174961a = null;
        String strFromJson = null;
        while (reader.selectName(RESPONSE_NAMES) == 0) {
            strFromJson = C46463b.f186407a.fromJson(reader, customScalarAdapters);
        }
        if (strFromJson == null) {
            throw new IllegalStateException("__typename was not found");
        }
        if (C46487n.m146445c(C46487n.m146453k("EGDSPlainText"), customScalarAdapters.falseVariables, strFromJson, customScalarAdapters.deferredFragmentIdentifiers, null)) {
            reader.rewind();
            egdsPlainTextFromJson = C29587q6.f110370a.fromJson(reader, customScalarAdapters);
        } else {
            egdsPlainTextFromJson = null;
        }
        if (C46487n.m146445c(C46487n.m146453k("EGDSStandardLink"), customScalarAdapters.falseVariables, strFromJson, customScalarAdapters.deferredFragmentIdentifiers, null)) {
            reader.rewind();
            egdsStandardLinkFromJson = C29692y7.f110770a.fromJson(reader, customScalarAdapters);
        } else {
            egdsStandardLinkFromJson = null;
        }
        if (C46487n.m146445c(C46487n.m146453k("InsurtechLink"), customScalarAdapters.falseVariables, strFromJson, customScalarAdapters.deferredFragmentIdentifiers, null)) {
            reader.rewind();
            upfunnelInsurtechLinkFromJson = C41853bc.f166184a.fromJson(reader, customScalarAdapters);
        } else {
            upfunnelInsurtechLinkFromJson = null;
        }
        if (C46487n.m146445c(C46487n.m146453k("EGDSStylizedText"), customScalarAdapters.falseVariables, strFromJson, customScalarAdapters.deferredFragmentIdentifiers, null)) {
            reader.rewind();
            egdsStylizedTextFromJson = C29413d9.f109793a.fromJson(reader, customScalarAdapters);
        } else {
            egdsStylizedTextFromJson = null;
        }
        if (C46487n.m146445c(C46487n.m146453k("InsurTechExperienceDialogTrigger"), customScalarAdapters.falseVariables, strFromJson, customScalarAdapters.deferredFragmentIdentifiers, null)) {
            reader.rewind();
            insurtechExperienceDialogTriggerM174961a = C56058f0.f222603a.fromJson(reader, customScalarAdapters);
        }
        return new UpfunnelInsurtechSpannableText.Content(strFromJson, egdsPlainTextFromJson, egdsStandardLinkFromJson, upfunnelInsurtechLinkFromJson, egdsStylizedTextFromJson, insurtechExperienceDialogTriggerM174961a);
    }

    @Override // ma.InterfaceC46460a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public void toJson(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, @NotNull UpfunnelInsurtechSpannableText.Content value) throws IOException {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        Intrinsics.checkNotNullParameter(value, "value");
        writer.mo193593r0("__typename");
        C46463b.f186407a.toJson(writer, customScalarAdapters, value.get__typename());
        if (value.getEgdsPlainText() != null) {
            C29587q6.f110370a.toJson(writer, customScalarAdapters, value.getEgdsPlainText());
        }
        if (value.getEgdsStandardLink() != null) {
            C29692y7.f110770a.toJson(writer, customScalarAdapters, value.getEgdsStandardLink());
        }
        if (value.getUpfunnelInsurtechLink() != null) {
            C41853bc.f166184a.toJson(writer, customScalarAdapters, value.getUpfunnelInsurtechLink());
        }
        if (value.getEgdsStylizedText() != null) {
            C29413d9.f109793a.toJson(writer, customScalarAdapters, value.getEgdsStylizedText());
        }
        if (value.getInsurtechExperienceDialogTrigger() != null) {
            C56058f0.f222603a.toJson(writer, customScalarAdapters, value.getInsurtechExperienceDialogTrigger());
        }
    }
}
