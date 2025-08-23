package p390ku;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import ge.C29484ia;
import ge.C29587q6;
import ge.C29692y7;
import ge.EgdsPlainText;
import ge.EgdsStandardLink;
import ge.EgdsTextList;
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
import nu.C56086k3;
import nu.InsurtechExperienceDialogTrigger;
import nu.InsurtechTextList;
import org.jetbrains.annotations.NotNull;
import qa.InterfaceC62144f;
import qa.InterfaceC62145g;

/* compiled from: InsurtechElementImpl_ResponseAdapter.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, m122960d2 = {"Lku/j2;", "Lma/a;", "Lku/i2;", "<init>", "()V", "Lqa/f;", "reader", "Lma/c0;", "customScalarAdapters", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lqa/f;Lma/c0;)Lku/i2;", "Lqa/g;", "writer", "value", "", "b", "(Lqa/g;Lma/c0;Lku/i2;)V", "", "", "Ljava/util/List;", "getRESPONSE_NAMES", "()Ljava/util/List;", "RESPONSE_NAMES", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: ku.j2 */
/* loaded from: classes15.dex */
public final class C41955j2 implements InterfaceC46460a<InsurtechElement> {

    /* renamed from: a */
    @NotNull
    public static final C41955j2 f166583a = new C41955j2();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<String> RESPONSE_NAMES = C41062e.m123518e("__typename");

    @Override // ma.InterfaceC46460a
    @NotNull
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public InsurtechElement fromJson(@NotNull InterfaceC62144f reader, @NotNull C46466c0 customScalarAdapters) throws IOException {
        InsurtechRadioGroupWrapper insurtechRadioGroupWrapperFromJson;
        InsurtechSpannableText insurtechSpannableTextFromJson;
        InsurtechNotice insurtechNoticeFromJson;
        InsurtechLink insurtechLinkFromJson;
        EgdsStandardLink egdsStandardLinkFromJson;
        EgdsTextList egdsTextListFromJson;
        EgdsPlainText egdsPlainTextFromJson;
        InsurtechLinkList insurtechLinkListFromJson;
        InsurtechTextList insurtechTextListFromJson;
        Intrinsics.checkNotNullParameter(reader, "reader");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        InsurtechExperienceDialogTrigger insurtechExperienceDialogTriggerFromJson = null;
        String strFromJson = null;
        while (reader.selectName(RESPONSE_NAMES) == 0) {
            strFromJson = C46463b.f186407a.fromJson(reader, customScalarAdapters);
        }
        if (strFromJson == null) {
            throw new IllegalStateException("__typename was not found");
        }
        if (C46487n.m146445c(C46487n.m146453k("InsurtechRadioGroupWrapper"), customScalarAdapters.falseVariables, strFromJson, customScalarAdapters.deferredFragmentIdentifiers, null)) {
            reader.rewind();
            insurtechRadioGroupWrapperFromJson = C41945i6.f166552a.fromJson(reader, customScalarAdapters);
        } else {
            insurtechRadioGroupWrapperFromJson = null;
        }
        if (C46487n.m146445c(C46487n.m146453k("InsurtechSpannableText"), customScalarAdapters.falseVariables, strFromJson, customScalarAdapters.deferredFragmentIdentifiers, null)) {
            reader.rewind();
            insurtechSpannableTextFromJson = C41976k9.f166662a.fromJson(reader, customScalarAdapters);
        } else {
            insurtechSpannableTextFromJson = null;
        }
        if (C46487n.m146445c(C46487n.m146453k("InsurtechNotice"), customScalarAdapters.falseVariables, strFromJson, customScalarAdapters.deferredFragmentIdentifiers, null)) {
            reader.rewind();
            insurtechNoticeFromJson = C41943i4.f166537a.fromJson(reader, customScalarAdapters);
        } else {
            insurtechNoticeFromJson = null;
        }
        if (C46487n.m146445c(C46487n.m146453k("InsurtechLink"), customScalarAdapters.falseVariables, strFromJson, customScalarAdapters.deferredFragmentIdentifiers, null)) {
            reader.rewind();
            insurtechLinkFromJson = C41983l3.f166682a.fromJson(reader, customScalarAdapters);
        } else {
            insurtechLinkFromJson = null;
        }
        if (C46487n.m146445c(C46487n.m146453k("EGDSStandardLink"), customScalarAdapters.falseVariables, strFromJson, customScalarAdapters.deferredFragmentIdentifiers, null)) {
            reader.rewind();
            egdsStandardLinkFromJson = C29692y7.f110770a.fromJson(reader, customScalarAdapters);
        } else {
            egdsStandardLinkFromJson = null;
        }
        if (C46487n.m146445c(C46487n.m146453k("EGDSBulletedList", "EGDSOrderedList", "EGDSTextIconList", "EGDSUnorderedList"), customScalarAdapters.falseVariables, strFromJson, customScalarAdapters.deferredFragmentIdentifiers, null)) {
            reader.rewind();
            egdsTextListFromJson = C29484ia.f110021a.fromJson(reader, customScalarAdapters);
        } else {
            egdsTextListFromJson = null;
        }
        if (C46487n.m146445c(C46487n.m146453k("EGDSPlainText"), customScalarAdapters.falseVariables, strFromJson, customScalarAdapters.deferredFragmentIdentifiers, null)) {
            reader.rewind();
            egdsPlainTextFromJson = C29587q6.f110370a.fromJson(reader, customScalarAdapters);
        } else {
            egdsPlainTextFromJson = null;
        }
        if (C46487n.m146445c(C46487n.m146453k("InsurtechLinkList"), customScalarAdapters.falseVariables, strFromJson, customScalarAdapters.deferredFragmentIdentifiers, null)) {
            reader.rewind();
            insurtechLinkListFromJson = C42022o3.f166790a.fromJson(reader, customScalarAdapters);
        } else {
            insurtechLinkListFromJson = null;
        }
        if (C46487n.m146445c(C46487n.m146453k("InsurtechTextList"), customScalarAdapters.falseVariables, strFromJson, customScalarAdapters.deferredFragmentIdentifiers, null)) {
            reader.rewind();
            insurtechTextListFromJson = C56086k3.f222697a.fromJson(reader, customScalarAdapters);
        } else {
            insurtechTextListFromJson = null;
        }
        if (C46487n.m146445c(C46487n.m146453k("InsurTechExperienceDialogTrigger"), customScalarAdapters.falseVariables, strFromJson, customScalarAdapters.deferredFragmentIdentifiers, null)) {
            reader.rewind();
            insurtechExperienceDialogTriggerFromJson = C56058f0.f222603a.fromJson(reader, customScalarAdapters);
        }
        return new InsurtechElement(strFromJson, insurtechRadioGroupWrapperFromJson, insurtechSpannableTextFromJson, insurtechNoticeFromJson, insurtechLinkFromJson, egdsStandardLinkFromJson, egdsTextListFromJson, egdsPlainTextFromJson, insurtechLinkListFromJson, insurtechTextListFromJson, insurtechExperienceDialogTriggerFromJson);
    }

    @Override // ma.InterfaceC46460a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public void toJson(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, @NotNull InsurtechElement value) throws IOException {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        Intrinsics.checkNotNullParameter(value, "value");
        writer.mo193593r0("__typename");
        C46463b.f186407a.toJson(writer, customScalarAdapters, value.get__typename());
        if (value.getInsurtechRadioGroupWrapper() != null) {
            C41945i6.f166552a.toJson(writer, customScalarAdapters, value.getInsurtechRadioGroupWrapper());
        }
        if (value.getInsurtechSpannableText() != null) {
            C41976k9.f166662a.toJson(writer, customScalarAdapters, value.getInsurtechSpannableText());
        }
        if (value.getInsurtechNotice() != null) {
            C41943i4.f166537a.toJson(writer, customScalarAdapters, value.getInsurtechNotice());
        }
        if (value.getInsurtechLink() != null) {
            C41983l3.f166682a.toJson(writer, customScalarAdapters, value.getInsurtechLink());
        }
        if (value.getEgdsStandardLink() != null) {
            C29692y7.f110770a.toJson(writer, customScalarAdapters, value.getEgdsStandardLink());
        }
        if (value.getEgdsTextList() != null) {
            C29484ia.f110021a.toJson(writer, customScalarAdapters, value.getEgdsTextList());
        }
        if (value.getEgdsPlainText() != null) {
            C29587q6.f110370a.toJson(writer, customScalarAdapters, value.getEgdsPlainText());
        }
        if (value.getInsurtechLinkList() != null) {
            C42022o3.f166790a.toJson(writer, customScalarAdapters, value.getInsurtechLinkList());
        }
        if (value.getInsurtechTextList() != null) {
            C56086k3.f222697a.toJson(writer, customScalarAdapters, value.getInsurtechTextList());
        }
        if (value.getInsurtechExperienceDialogTrigger() != null) {
            C56058f0.f222603a.toJson(writer, customScalarAdapters, value.getInsurtechExperienceDialogTrigger());
        }
    }
}
