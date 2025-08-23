package p415lq;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import ge.C29503k1;
import ge.C29692y7;
import ge.EgdsBulletedList;
import ge.EgdsStandardLink;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.C41062e;
import kotlin.jvm.internal.Intrinsics;
import ma.C46463b;
import ma.C46466c0;
import ma.C46487n;
import ma.InterfaceC46460a;
import org.jetbrains.annotations.NotNull;
import p415lq.EGDSElementFragment;
import p783yo.C85792c;
import p783yo.FlightsSpannableText;
import qa.InterfaceC62144f;
import qa.InterfaceC62145g;

/* compiled from: EGDSElementFragmentImpl_ResponseAdapter.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, m122960d2 = {"Llq/l0;", "Lma/a;", "Llq/k0;", "<init>", "()V", "Lqa/f;", "reader", "Lma/c0;", "customScalarAdapters", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lqa/f;Lma/c0;)Llq/k0;", "Lqa/g;", "writer", "value", "", "b", "(Lqa/g;Lma/c0;Llq/k0;)V", "", "", "Ljava/util/List;", "getRESPONSE_NAMES", "()Ljava/util/List;", "RESPONSE_NAMES", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: lq.l0 */
/* loaded from: classes14.dex */
public final class C44769l0 implements InterfaceC46460a<EGDSElementFragment> {

    /* renamed from: a */
    @NotNull
    public static final C44769l0 f179862a = new C44769l0();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<String> RESPONSE_NAMES = C41062e.m123518e("__typename");

    @Override // ma.InterfaceC46460a
    @NotNull
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public EGDSElementFragment fromJson(@NotNull InterfaceC62144f reader, @NotNull C46466c0 customScalarAdapters) {
        EGDSElementFragment.OnEGDSHeading onEGDSHeadingFromJson;
        EGDSElementFragment.OnEGDSParagraph onEGDSParagraphFromJson;
        EgdsStandardLink egdsStandardLinkFromJson;
        UIMessagingCardFragment uIMessagingCardFragmentFromJson;
        FlightsActionButtonFragment flightsActionButtonFragmentFromJson;
        FlightsDialogTriggerFragment flightsDialogTriggerFragmentFromJson;
        EgdsBulletedList egdsBulletedListFromJson;
        FlightsSpannableText flightsSpannableTextFromJson;
        Intrinsics.checkNotNullParameter(reader, "reader");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        FlightsActionLinkFragment flightsActionLinkFragmentFromJson = null;
        String strFromJson = null;
        while (reader.selectName(RESPONSE_NAMES) == 0) {
            strFromJson = C46463b.f186407a.fromJson(reader, customScalarAdapters);
        }
        if (strFromJson == null) {
            throw new IllegalStateException("__typename was not found");
        }
        if (C46487n.m146445c(C46487n.m146453k("EGDSHeading"), customScalarAdapters.falseVariables, strFromJson, customScalarAdapters.deferredFragmentIdentifiers, null)) {
            reader.rewind();
            onEGDSHeadingFromJson = C44789m0.f179940a.fromJson(reader, customScalarAdapters);
        } else {
            onEGDSHeadingFromJson = null;
        }
        if (C46487n.m146445c(C46487n.m146453k("EGDSParagraph"), customScalarAdapters.falseVariables, strFromJson, customScalarAdapters.deferredFragmentIdentifiers, null)) {
            reader.rewind();
            onEGDSParagraphFromJson = C44809n0.f180024a.fromJson(reader, customScalarAdapters);
        } else {
            onEGDSParagraphFromJson = null;
        }
        if (C46487n.m146445c(C46487n.m146453k("EGDSStandardLink"), customScalarAdapters.falseVariables, strFromJson, customScalarAdapters.deferredFragmentIdentifiers, null)) {
            reader.rewind();
            egdsStandardLinkFromJson = C29692y7.f110770a.fromJson(reader, customScalarAdapters);
        } else {
            egdsStandardLinkFromJson = null;
        }
        if (C46487n.m146445c(C46487n.m146453k("UIMessagingCard"), customScalarAdapters.falseVariables, strFromJson, customScalarAdapters.deferredFragmentIdentifiers, null)) {
            reader.rewind();
            uIMessagingCardFragmentFromJson = C44807mi.f180019a.fromJson(reader, customScalarAdapters);
        } else {
            uIMessagingCardFragmentFromJson = null;
        }
        if (C46487n.m146445c(C46487n.m146453k("FlightsActionButton"), customScalarAdapters.falseVariables, strFromJson, customScalarAdapters.deferredFragmentIdentifiers, null)) {
            reader.rewind();
            flightsActionButtonFragmentFromJson = C44924t1.f180513a.fromJson(reader, customScalarAdapters);
        } else {
            flightsActionButtonFragmentFromJson = null;
        }
        if (C46487n.m146445c(C46487n.m146453k("FlightsDialogTrigger"), customScalarAdapters.falseVariables, strFromJson, customScalarAdapters.deferredFragmentIdentifiers, null)) {
            reader.rewind();
            flightsDialogTriggerFragmentFromJson = C44754k5.f179814a.fromJson(reader, customScalarAdapters);
        } else {
            flightsDialogTriggerFragmentFromJson = null;
        }
        if (C46487n.m146445c(C46487n.m146453k("EGDSBulletedList"), customScalarAdapters.falseVariables, strFromJson, customScalarAdapters.deferredFragmentIdentifiers, null)) {
            reader.rewind();
            egdsBulletedListFromJson = C29503k1.f110074a.fromJson(reader, customScalarAdapters);
        } else {
            egdsBulletedListFromJson = null;
        }
        if (C46487n.m146445c(C46487n.m146453k("EGDSSpannableText"), customScalarAdapters.falseVariables, strFromJson, customScalarAdapters.deferredFragmentIdentifiers, null)) {
            reader.rewind();
            flightsSpannableTextFromJson = C85792c.f353836a.fromJson(reader, customScalarAdapters);
        } else {
            flightsSpannableTextFromJson = null;
        }
        if (C46487n.m146445c(C46487n.m146453k("FlightsActionLink"), customScalarAdapters.falseVariables, strFromJson, customScalarAdapters.deferredFragmentIdentifiers, null)) {
            reader.rewind();
            flightsActionLinkFragmentFromJson = C44672g2.f179513a.fromJson(reader, customScalarAdapters);
        }
        return new EGDSElementFragment(strFromJson, onEGDSHeadingFromJson, onEGDSParagraphFromJson, egdsStandardLinkFromJson, uIMessagingCardFragmentFromJson, flightsActionButtonFragmentFromJson, flightsDialogTriggerFragmentFromJson, egdsBulletedListFromJson, flightsSpannableTextFromJson, flightsActionLinkFragmentFromJson);
    }

    @Override // ma.InterfaceC46460a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public void toJson(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, @NotNull EGDSElementFragment value) {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        Intrinsics.checkNotNullParameter(value, "value");
        writer.mo193593r0("__typename");
        C46463b.f186407a.toJson(writer, customScalarAdapters, value.get__typename());
        if (value.getOnEGDSHeading() != null) {
            C44789m0.f179940a.toJson(writer, customScalarAdapters, value.getOnEGDSHeading());
        }
        if (value.getOnEGDSParagraph() != null) {
            C44809n0.f180024a.toJson(writer, customScalarAdapters, value.getOnEGDSParagraph());
        }
        if (value.getEgdsStandardLink() != null) {
            C29692y7.f110770a.toJson(writer, customScalarAdapters, value.getEgdsStandardLink());
        }
        if (value.getUIMessagingCardFragment() != null) {
            C44807mi.f180019a.toJson(writer, customScalarAdapters, value.getUIMessagingCardFragment());
        }
        if (value.getFlightsActionButtonFragment() != null) {
            C44924t1.f180513a.toJson(writer, customScalarAdapters, value.getFlightsActionButtonFragment());
        }
        if (value.getFlightsDialogTriggerFragment() != null) {
            C44754k5.f179814a.toJson(writer, customScalarAdapters, value.getFlightsDialogTriggerFragment());
        }
        if (value.getEgdsBulletedList() != null) {
            C29503k1.f110074a.toJson(writer, customScalarAdapters, value.getEgdsBulletedList());
        }
        if (value.getFlightsSpannableText() != null) {
            C85792c.f353836a.toJson(writer, customScalarAdapters, value.getFlightsSpannableText());
        }
        if (value.getFlightsActionLinkFragment() != null) {
            C44672g2.f179513a.toJson(writer, customScalarAdapters, value.getFlightsActionLinkFragment());
        }
    }
}
