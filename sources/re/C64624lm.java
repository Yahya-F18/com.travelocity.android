package re;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import ge.C29382b6;
import ge.C29481i7;
import ge.C29503k1;
import ge.C29575p7;
import ge.C29587q6;
import ge.C29670wb;
import ge.C29692y7;
import ge.EgdsBulletedList;
import ge.EgdsOrderedList;
import ge.EgdsPlainText;
import ge.EgdsSpannableList;
import ge.EgdsSpannableText;
import ge.EgdsStandardLink;
import ge.EgdsUnorderedList;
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

/* compiled from: CreditCardApplicationTextFieldImpl_ResponseAdapter.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, m122960d2 = {"Lre/lm;", "Lma/a;", "Lre/km;", "<init>", "()V", "Lqa/f;", "reader", "Lma/c0;", "customScalarAdapters", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lqa/f;Lma/c0;)Lre/km;", "Lqa/g;", "writer", "value", "", "b", "(Lqa/g;Lma/c0;Lre/km;)V", "", "", "Ljava/util/List;", "getRESPONSE_NAMES", "()Ljava/util/List;", "RESPONSE_NAMES", "credit-card_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: re.lm */
/* loaded from: classes13.dex */
public final class C64624lm implements InterfaceC46460a<CreditCardApplicationTextField> {

    /* renamed from: a */
    @NotNull
    public static final C64624lm f258258a = new C64624lm();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<String> RESPONSE_NAMES = C41062e.m123518e("__typename");

    /* renamed from: c */
    public static final int f258260c = 8;

    @Override // ma.InterfaceC46460a
    @NotNull
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public CreditCardApplicationTextField fromJson(@NotNull InterfaceC62144f reader, @NotNull C46466c0 customScalarAdapters) {
        EgdsBulletedList egdsBulletedListFromJson;
        EgdsOrderedList egdsOrderedListFromJson;
        EgdsPlainText egdsPlainTextFromJson;
        EgdsSpannableText egdsSpannableTextFromJson;
        EgdsStandardLink egdsStandardLinkFromJson;
        EgdsUnorderedList egdsUnorderedListFromJson;
        EgdsSpannableList egdsSpannableListFromJson;
        Intrinsics.checkNotNullParameter(reader, "reader");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        CreditCardSpannableText creditCardSpannableTextFromJson = null;
        String strFromJson = null;
        while (reader.selectName(RESPONSE_NAMES) == 0) {
            strFromJson = C46463b.f186407a.fromJson(reader, customScalarAdapters);
        }
        if (strFromJson == null) {
            throw new IllegalStateException("__typename was not found");
        }
        if (C46487n.m146445c(C46487n.m146453k("EGDSBulletedList"), customScalarAdapters.falseVariables, strFromJson, customScalarAdapters.deferredFragmentIdentifiers, null)) {
            reader.rewind();
            egdsBulletedListFromJson = C29503k1.f110074a.fromJson(reader, customScalarAdapters);
        } else {
            egdsBulletedListFromJson = null;
        }
        if (C46487n.m146445c(C46487n.m146453k("EGDSOrderedList"), customScalarAdapters.falseVariables, strFromJson, customScalarAdapters.deferredFragmentIdentifiers, null)) {
            reader.rewind();
            egdsOrderedListFromJson = C29382b6.f109622a.fromJson(reader, customScalarAdapters);
        } else {
            egdsOrderedListFromJson = null;
        }
        if (C46487n.m146445c(C46487n.m146453k("EGDSPlainText"), customScalarAdapters.falseVariables, strFromJson, customScalarAdapters.deferredFragmentIdentifiers, null)) {
            reader.rewind();
            egdsPlainTextFromJson = C29587q6.f110370a.fromJson(reader, customScalarAdapters);
        } else {
            egdsPlainTextFromJson = null;
        }
        if (C46487n.m146445c(C46487n.m146453k("EGDSSpannableText"), customScalarAdapters.falseVariables, strFromJson, customScalarAdapters.deferredFragmentIdentifiers, null)) {
            reader.rewind();
            egdsSpannableTextFromJson = C29575p7.f110321a.fromJson(reader, customScalarAdapters);
        } else {
            egdsSpannableTextFromJson = null;
        }
        if (C46487n.m146445c(C46487n.m146453k("EGDSStandardLink"), customScalarAdapters.falseVariables, strFromJson, customScalarAdapters.deferredFragmentIdentifiers, null)) {
            reader.rewind();
            egdsStandardLinkFromJson = C29692y7.f110770a.fromJson(reader, customScalarAdapters);
        } else {
            egdsStandardLinkFromJson = null;
        }
        if (C46487n.m146445c(C46487n.m146453k("EGDSUnorderedList"), customScalarAdapters.falseVariables, strFromJson, customScalarAdapters.deferredFragmentIdentifiers, null)) {
            reader.rewind();
            egdsUnorderedListFromJson = C29670wb.f110699a.fromJson(reader, customScalarAdapters);
        } else {
            egdsUnorderedListFromJson = null;
        }
        if (C46487n.m146445c(C46487n.m146453k("EGDSSpannableList"), customScalarAdapters.falseVariables, strFromJson, customScalarAdapters.deferredFragmentIdentifiers, null)) {
            reader.rewind();
            egdsSpannableListFromJson = C29481i7.f110015a.fromJson(reader, customScalarAdapters);
        } else {
            egdsSpannableListFromJson = null;
        }
        if (C46487n.m146445c(C46487n.m146453k("CreditCardSpannableText"), customScalarAdapters.falseVariables, strFromJson, customScalarAdapters.deferredFragmentIdentifiers, null)) {
            reader.rewind();
            creditCardSpannableTextFromJson = C64665mq.f258490a.fromJson(reader, customScalarAdapters);
        }
        return new CreditCardApplicationTextField(strFromJson, egdsBulletedListFromJson, egdsOrderedListFromJson, egdsPlainTextFromJson, egdsSpannableTextFromJson, egdsStandardLinkFromJson, egdsUnorderedListFromJson, egdsSpannableListFromJson, creditCardSpannableTextFromJson);
    }

    @Override // ma.InterfaceC46460a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public void toJson(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, @NotNull CreditCardApplicationTextField value) {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        Intrinsics.checkNotNullParameter(value, "value");
        writer.mo193593r0("__typename");
        C46463b.f186407a.toJson(writer, customScalarAdapters, value.get__typename());
        if (value.getEgdsBulletedList() != null) {
            C29503k1.f110074a.toJson(writer, customScalarAdapters, value.getEgdsBulletedList());
        }
        if (value.getEgdsOrderedList() != null) {
            C29382b6.f109622a.toJson(writer, customScalarAdapters, value.getEgdsOrderedList());
        }
        if (value.getEgdsPlainText() != null) {
            C29587q6.f110370a.toJson(writer, customScalarAdapters, value.getEgdsPlainText());
        }
        if (value.getEgdsSpannableText() != null) {
            C29575p7.f110321a.toJson(writer, customScalarAdapters, value.getEgdsSpannableText());
        }
        if (value.getEgdsStandardLink() != null) {
            C29692y7.f110770a.toJson(writer, customScalarAdapters, value.getEgdsStandardLink());
        }
        if (value.getEgdsUnorderedList() != null) {
            C29670wb.f110699a.toJson(writer, customScalarAdapters, value.getEgdsUnorderedList());
        }
        if (value.getEgdsSpannableList() != null) {
            C29481i7.f110015a.toJson(writer, customScalarAdapters, value.getEgdsSpannableList());
        }
        if (value.getCreditCardSpannableText() != null) {
            C64665mq.f258490a.toJson(writer, customScalarAdapters, value.getCreditCardSpannableText());
        }
    }
}
