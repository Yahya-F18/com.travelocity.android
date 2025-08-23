package p813zj;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import ge.C29413d9;
import ge.C29464h4;
import ge.EgdsHeading;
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
import org.jetbrains.annotations.NotNull;
import p813zj.LoyaltyDialogWithTrigger;
import qa.InterfaceC62144f;
import qa.InterfaceC62145g;

/* compiled from: LoyaltyDialogWithTriggerImpl_ResponseAdapter.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, m122960d2 = {"Lzj/k2;", "Lma/a;", "Lzj/e2$f;", "<init>", "()V", "Lqa/f;", "reader", "Lma/c0;", "customScalarAdapters", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lqa/f;Lma/c0;)Lzj/e2$f;", "Lqa/g;", "writer", "value", "", "b", "(Lqa/g;Lma/c0;Lzj/e2$f;)V", "", "", "Ljava/util/List;", "getRESPONSE_NAMES", "()Ljava/util/List;", "RESPONSE_NAMES", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: zj.k2 */
/* loaded from: classes13.dex */
public final class C87649k2 implements InterfaceC46460a<LoyaltyDialogWithTrigger.Content> {

    /* renamed from: a */
    @NotNull
    public static final C87649k2 f362940a = new C87649k2();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<String> RESPONSE_NAMES = C41062e.m123518e("__typename");

    @Override // ma.InterfaceC46460a
    @NotNull
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public LoyaltyDialogWithTrigger.Content fromJson(@NotNull InterfaceC62144f reader, @NotNull C46466c0 customScalarAdapters) throws IOException {
        LoyaltyDialogWithTrigger.OnLoyaltyDialogMarkGroup onLoyaltyDialogMarkGroupFromJson;
        EgdsHeading egdsHeadingFromJson;
        LoyaltyBadge loyaltyBadgeFromJson;
        DialogSpannableList dialogSpannableListFromJson;
        EgdsStylizedText egdsStylizedTextFromJson;
        LoyaltyDialogTextWithHeader loyaltyDialogTextWithHeaderFromJson;
        Intrinsics.checkNotNullParameter(reader, "reader");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        LoyaltyEGDSExpandoListItem loyaltyEGDSExpandoListItemFromJson = null;
        String strFromJson = null;
        while (reader.selectName(RESPONSE_NAMES) == 0) {
            strFromJson = C46463b.f186407a.fromJson(reader, customScalarAdapters);
        }
        if (strFromJson == null) {
            throw new IllegalStateException("__typename was not found");
        }
        if (C46487n.m146445c(C46487n.m146453k("LoyaltyDialogMarkGroup"), customScalarAdapters.falseVariables, strFromJson, customScalarAdapters.deferredFragmentIdentifiers, null)) {
            reader.rewind();
            onLoyaltyDialogMarkGroupFromJson = C87784t2.f363439a.fromJson(reader, customScalarAdapters);
        } else {
            onLoyaltyDialogMarkGroupFromJson = null;
        }
        if (C46487n.m146445c(C46487n.m146453k("EGDSHeading"), customScalarAdapters.falseVariables, strFromJson, customScalarAdapters.deferredFragmentIdentifiers, null)) {
            reader.rewind();
            egdsHeadingFromJson = C29464h4.f109950a.fromJson(reader, customScalarAdapters);
        } else {
            egdsHeadingFromJson = null;
        }
        if (C46487n.m146445c(C46487n.m146453k("EGDSLoyaltyBadge"), customScalarAdapters.falseVariables, strFromJson, customScalarAdapters.deferredFragmentIdentifiers, null)) {
            reader.rewind();
            loyaltyBadgeFromJson = C87856y1.f363715a.fromJson(reader, customScalarAdapters);
        } else {
            loyaltyBadgeFromJson = null;
        }
        if (C46487n.m146445c(C46487n.m146453k("EGDSSpannableList"), customScalarAdapters.falseVariables, strFromJson, customScalarAdapters.deferredFragmentIdentifiers, null)) {
            reader.rewind();
            dialogSpannableListFromJson = C87736q.f363289a.fromJson(reader, customScalarAdapters);
        } else {
            dialogSpannableListFromJson = null;
        }
        if (C46487n.m146445c(C46487n.m146453k("EGDSStylizedText"), customScalarAdapters.falseVariables, strFromJson, customScalarAdapters.deferredFragmentIdentifiers, null)) {
            reader.rewind();
            egdsStylizedTextFromJson = C29413d9.f109793a.fromJson(reader, customScalarAdapters);
        } else {
            egdsStylizedTextFromJson = null;
        }
        if (C46487n.m146445c(C46487n.m146453k("LoyaltyDialogTextWithHeader"), customScalarAdapters.falseVariables, strFromJson, customScalarAdapters.deferredFragmentIdentifiers, null)) {
            reader.rewind();
            loyaltyDialogTextWithHeaderFromJson = C87544d2.f362491a.fromJson(reader, customScalarAdapters);
        } else {
            loyaltyDialogTextWithHeaderFromJson = null;
        }
        if (C46487n.m146445c(C46487n.m146453k("LoyaltyExpandoListItem"), customScalarAdapters.falseVariables, strFromJson, customScalarAdapters.deferredFragmentIdentifiers, null)) {
            reader.rewind();
            loyaltyEGDSExpandoListItemFromJson = C87515b3.f362349a.fromJson(reader, customScalarAdapters);
        }
        return new LoyaltyDialogWithTrigger.Content(strFromJson, onLoyaltyDialogMarkGroupFromJson, egdsHeadingFromJson, loyaltyBadgeFromJson, dialogSpannableListFromJson, egdsStylizedTextFromJson, loyaltyDialogTextWithHeaderFromJson, loyaltyEGDSExpandoListItemFromJson);
    }

    @Override // ma.InterfaceC46460a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public void toJson(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, @NotNull LoyaltyDialogWithTrigger.Content value) throws IOException {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        Intrinsics.checkNotNullParameter(value, "value");
        writer.mo193593r0("__typename");
        C46463b.f186407a.toJson(writer, customScalarAdapters, value.get__typename());
        if (value.getOnLoyaltyDialogMarkGroup() != null) {
            C87784t2.f363439a.toJson(writer, customScalarAdapters, value.getOnLoyaltyDialogMarkGroup());
        }
        if (value.getEgdsHeading() != null) {
            C29464h4.f109950a.toJson(writer, customScalarAdapters, value.getEgdsHeading());
        }
        if (value.getLoyaltyBadge() != null) {
            C87856y1.f363715a.toJson(writer, customScalarAdapters, value.getLoyaltyBadge());
        }
        if (value.getDialogSpannableList() != null) {
            C87736q.f363289a.toJson(writer, customScalarAdapters, value.getDialogSpannableList());
        }
        if (value.getEgdsStylizedText() != null) {
            C29413d9.f109793a.toJson(writer, customScalarAdapters, value.getEgdsStylizedText());
        }
        if (value.getLoyaltyDialogTextWithHeader() != null) {
            C87544d2.f362491a.toJson(writer, customScalarAdapters, value.getLoyaltyDialogTextWithHeader());
        }
        if (value.getLoyaltyEGDSExpandoListItem() != null) {
            C87515b3.f362349a.toJson(writer, customScalarAdapters, value.getLoyaltyEGDSExpandoListItem());
        }
    }
}
