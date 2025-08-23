package p214em;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import ge.C29408d4;
import ge.C29587q6;
import ge.C29702z4;
import ge.EgdsGraphicText;
import ge.EgdsInlineLink;
import ge.EgdsPlainText;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.C41062e;
import kotlin.jvm.internal.Intrinsics;
import ma.C46463b;
import ma.C46466c0;
import ma.C46487n;
import ma.InterfaceC46460a;
import org.jetbrains.annotations.NotNull;
import p813zj.C87754r2;
import p813zj.LoyaltyDialogWithTrigger;
import qa.InterfaceC62144f;
import qa.InterfaceC62145g;

/* compiled from: ProductSupportingMessageImpl_ResponseAdapter.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, m122960d2 = {"Lem/l;", "Lma/a;", "Lem/k;", "<init>", "()V", "Lqa/f;", "reader", "Lma/c0;", "customScalarAdapters", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lqa/f;Lma/c0;)Lem/k;", "Lqa/g;", "writer", "value", "", "b", "(Lqa/g;Lma/c0;Lem/k;)V", "", "", "Ljava/util/List;", "getRESPONSE_NAMES", "()Ljava/util/List;", "RESPONSE_NAMES", "product_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: em.l */
/* loaded from: classes14.dex */
public final class C25103l implements InterfaceC46460a<ProductSupportingMessage> {

    /* renamed from: a */
    @NotNull
    public static final C25103l f90243a = new C25103l();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<String> RESPONSE_NAMES = C41062e.m123518e("__typename");

    /* renamed from: c */
    public static final int f90245c = 8;

    @Override // ma.InterfaceC46460a
    @NotNull
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public ProductSupportingMessage fromJson(@NotNull InterfaceC62144f reader, @NotNull C46466c0 customScalarAdapters) {
        EgdsGraphicText egdsGraphicTextFromJson;
        EgdsInlineLink egdsInlineLinkFromJson;
        EgdsPlainText egdsPlainTextFromJson;
        EgdsStandardBadgeSupportingMessage egdsStandardBadgeSupportingMessageFromJson;
        Intrinsics.checkNotNullParameter(reader, "reader");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        LoyaltyDialogWithTrigger loyaltyDialogWithTriggerFromJson = null;
        String strFromJson = null;
        while (reader.selectName(RESPONSE_NAMES) == 0) {
            strFromJson = C46463b.f186407a.fromJson(reader, customScalarAdapters);
        }
        if (strFromJson == null) {
            throw new IllegalStateException("__typename was not found");
        }
        if (C46487n.m146445c(C46487n.m146453k("EGDSGraphicText"), customScalarAdapters.falseVariables, strFromJson, customScalarAdapters.deferredFragmentIdentifiers, null)) {
            reader.rewind();
            egdsGraphicTextFromJson = C29408d4.f109761a.fromJson(reader, customScalarAdapters);
        } else {
            egdsGraphicTextFromJson = null;
        }
        if (C46487n.m146445c(C46487n.m146453k("EGDSInlineLink"), customScalarAdapters.falseVariables, strFromJson, customScalarAdapters.deferredFragmentIdentifiers, null)) {
            reader.rewind();
            egdsInlineLinkFromJson = C29702z4.f110826a.fromJson(reader, customScalarAdapters);
        } else {
            egdsInlineLinkFromJson = null;
        }
        if (C46487n.m146445c(C46487n.m146453k("EGDSPlainText"), customScalarAdapters.falseVariables, strFromJson, customScalarAdapters.deferredFragmentIdentifiers, null)) {
            reader.rewind();
            egdsPlainTextFromJson = C29587q6.f110370a.fromJson(reader, customScalarAdapters);
        } else {
            egdsPlainTextFromJson = null;
        }
        if (C46487n.m146445c(C46487n.m146453k("EGDSStandardBadge"), customScalarAdapters.falseVariables, strFromJson, customScalarAdapters.deferredFragmentIdentifiers, null)) {
            reader.rewind();
            egdsStandardBadgeSupportingMessageFromJson = C25063c.f90073a.fromJson(reader, customScalarAdapters);
        } else {
            egdsStandardBadgeSupportingMessageFromJson = null;
        }
        if (C46487n.m146445c(C46487n.m146453k("LoyaltyDialogWithTrigger"), customScalarAdapters.falseVariables, strFromJson, customScalarAdapters.deferredFragmentIdentifiers, null)) {
            reader.rewind();
            loyaltyDialogWithTriggerFromJson = C87754r2.f363346a.fromJson(reader, customScalarAdapters);
        }
        return new ProductSupportingMessage(strFromJson, egdsGraphicTextFromJson, egdsInlineLinkFromJson, egdsPlainTextFromJson, egdsStandardBadgeSupportingMessageFromJson, loyaltyDialogWithTriggerFromJson);
    }

    @Override // ma.InterfaceC46460a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public void toJson(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, @NotNull ProductSupportingMessage value) {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        Intrinsics.checkNotNullParameter(value, "value");
        writer.mo193593r0("__typename");
        C46463b.f186407a.toJson(writer, customScalarAdapters, value.get__typename());
        if (value.getEgdsGraphicText() != null) {
            C29408d4.f109761a.toJson(writer, customScalarAdapters, value.getEgdsGraphicText());
        }
        if (value.getEgdsInlineLink() != null) {
            C29702z4.f110826a.toJson(writer, customScalarAdapters, value.getEgdsInlineLink());
        }
        if (value.getEgdsPlainText() != null) {
            C29587q6.f110370a.toJson(writer, customScalarAdapters, value.getEgdsPlainText());
        }
        if (value.getEgdsStandardBadgeSupportingMessage() != null) {
            C25063c.f90073a.toJson(writer, customScalarAdapters, value.getEgdsStandardBadgeSupportingMessage());
        }
        if (value.getLoyaltyDialogWithTrigger() != null) {
            C87754r2.f363346a.toJson(writer, customScalarAdapters, value.getLoyaltyDialogWithTrigger());
        }
    }
}
