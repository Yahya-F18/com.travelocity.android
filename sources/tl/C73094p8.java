package tl;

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
import qa.InterfaceC62144f;
import qa.InterfaceC62145g;
import tl.DialogContentCarPhrase;

/* compiled from: DialogContentCarPhraseImpl_ResponseAdapter.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, m122960d2 = {"Ltl/p8;", "Lma/a;", "Ltl/o8;", "<init>", "()V", "Lqa/f;", "reader", "Lma/c0;", "customScalarAdapters", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lqa/f;Lma/c0;)Ltl/o8;", "Lqa/g;", "writer", "value", "", "b", "(Lqa/g;Lma/c0;Ltl/o8;)V", "", "", "Ljava/util/List;", "getRESPONSE_NAMES", "()Ljava/util/List;", "RESPONSE_NAMES", "cars_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: tl.p8 */
/* loaded from: classes14.dex */
public final class C73094p8 implements InterfaceC46460a<DialogContentCarPhrase> {

    /* renamed from: a */
    @NotNull
    public static final C73094p8 f295091a = new C73094p8();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<String> RESPONSE_NAMES = C41062e.m123518e("__typename");

    /* renamed from: c */
    public static final int f295093c = 8;

    @Override // ma.InterfaceC46460a
    @NotNull
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public DialogContentCarPhrase fromJson(@NotNull InterfaceC62144f reader, @NotNull C46466c0 customScalarAdapters) {
        DialogContentCarPhrase.OnCarPhraseText onCarPhraseTextFromJson;
        DialogContentCarPhrase.OnCarsRichText onCarsRichTextFromJson;
        DialogContentCarPhrase.OnCarActionableItem onCarActionableItemFromJson;
        Intrinsics.checkNotNullParameter(reader, "reader");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        DialogContentCarPhrase.OnCarOfferBadge onCarOfferBadgeFromJson = null;
        String strFromJson = null;
        while (reader.selectName(RESPONSE_NAMES) == 0) {
            strFromJson = C46463b.f186407a.fromJson(reader, customScalarAdapters);
        }
        if (strFromJson == null) {
            throw new IllegalStateException("__typename was not found");
        }
        if (C46487n.m146445c(C46487n.m146453k("CarPhraseText"), customScalarAdapters.falseVariables, strFromJson, customScalarAdapters.deferredFragmentIdentifiers, null)) {
            reader.rewind();
            onCarPhraseTextFromJson = C73130s8.f295205a.fromJson(reader, customScalarAdapters);
        } else {
            onCarPhraseTextFromJson = null;
        }
        if (C46487n.m146445c(C46487n.m146453k("CarsRichText"), customScalarAdapters.falseVariables, strFromJson, customScalarAdapters.deferredFragmentIdentifiers, null)) {
            reader.rewind();
            onCarsRichTextFromJson = C73141t8.f295255a.fromJson(reader, customScalarAdapters);
        } else {
            onCarsRichTextFromJson = null;
        }
        if (C46487n.m146445c(C46487n.m146453k("CarActionableItem"), customScalarAdapters.falseVariables, strFromJson, customScalarAdapters.deferredFragmentIdentifiers, null)) {
            reader.rewind();
            onCarActionableItemFromJson = C73106q8.f295134a.fromJson(reader, customScalarAdapters);
        } else {
            onCarActionableItemFromJson = null;
        }
        if (C46487n.m146445c(C46487n.m146453k("CarOfferBadge"), customScalarAdapters.falseVariables, strFromJson, customScalarAdapters.deferredFragmentIdentifiers, null)) {
            reader.rewind();
            onCarOfferBadgeFromJson = C73118r8.f295169a.fromJson(reader, customScalarAdapters);
        }
        return new DialogContentCarPhrase(strFromJson, onCarPhraseTextFromJson, onCarsRichTextFromJson, onCarActionableItemFromJson, onCarOfferBadgeFromJson);
    }

    @Override // ma.InterfaceC46460a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public void toJson(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, @NotNull DialogContentCarPhrase value) {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        Intrinsics.checkNotNullParameter(value, "value");
        writer.mo193593r0("__typename");
        C46463b.f186407a.toJson(writer, customScalarAdapters, value.get__typename());
        if (value.getOnCarPhraseText() != null) {
            C73130s8.f295205a.toJson(writer, customScalarAdapters, value.getOnCarPhraseText());
        }
        if (value.getOnCarsRichText() != null) {
            C73141t8.f295255a.toJson(writer, customScalarAdapters, value.getOnCarsRichText());
        }
        if (value.getOnCarActionableItem() != null) {
            C73106q8.f295134a.toJson(writer, customScalarAdapters, value.getOnCarActionableItem());
        }
        if (value.getOnCarOfferBadge() != null) {
            C73118r8.f295169a.toJson(writer, customScalarAdapters, value.getOnCarOfferBadge());
        }
    }
}
