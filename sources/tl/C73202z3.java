package tl;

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
import tl.CarPhrase;

/* compiled from: CarPhraseImpl_ResponseAdapter.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, m122960d2 = {"Ltl/z3;", "Lma/a;", "Ltl/y3;", "<init>", "()V", "Lqa/f;", "reader", "Lma/c0;", "customScalarAdapters", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lqa/f;Lma/c0;)Ltl/y3;", "Lqa/g;", "writer", "value", "", "b", "(Lqa/g;Lma/c0;Ltl/y3;)V", "", "", "Ljava/util/List;", "getRESPONSE_NAMES", "()Ljava/util/List;", "RESPONSE_NAMES", "cars_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: tl.z3 */
/* loaded from: classes14.dex */
public final class C73202z3 implements InterfaceC46460a<CarPhrase> {

    /* renamed from: a */
    @NotNull
    public static final C73202z3 f295722a = new C73202z3();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<String> RESPONSE_NAMES = C41062e.m123518e("__typename");

    /* renamed from: c */
    public static final int f295724c = 8;

    @Override // ma.InterfaceC46460a
    @NotNull
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public CarPhrase fromJson(@NotNull InterfaceC62144f reader, @NotNull C46466c0 customScalarAdapters) throws IOException {
        CarPhrase.OnCarPhraseText onCarPhraseTextFromJson;
        CarPhrase.OnCarPhrasePairText onCarPhrasePairTextM229817a;
        CarPhrase.OnCarPhraseIconText onCarPhraseIconTextM229757a;
        CarPhrase.OnCarActionableItem onCarActionableItemM229621a;
        CarPhrase.OnCarDialogConfidenceMessage onCarDialogConfidenceMessageM229696a;
        CarPhrase.OnCarsRichText onCarsRichTextFromJson;
        Intrinsics.checkNotNullParameter(reader, "reader");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        CarPhrase.OnCarPhraseMark onCarPhraseMarkFromJson = null;
        String strFromJson = null;
        while (reader.selectName(RESPONSE_NAMES) == 0) {
            strFromJson = C46463b.f186407a.fromJson(reader, customScalarAdapters);
        }
        if (strFromJson == null) {
            throw new IllegalStateException("__typename was not found");
        }
        if (C46487n.m146445c(C46487n.m146453k("CarPhraseText"), customScalarAdapters.falseVariables, strFromJson, customScalarAdapters.deferredFragmentIdentifiers, null)) {
            reader.rewind();
            onCarPhraseTextFromJson = C72982g4.f294616a.fromJson(reader, customScalarAdapters);
        } else {
            onCarPhraseTextFromJson = null;
        }
        if (C46487n.m146445c(C46487n.m146453k("CarPhrasePairText"), customScalarAdapters.falseVariables, strFromJson, customScalarAdapters.deferredFragmentIdentifiers, null)) {
            reader.rewind();
            onCarPhrasePairTextM229817a = C72970f4.f294551a.fromJson(reader, customScalarAdapters);
        } else {
            onCarPhrasePairTextM229817a = null;
        }
        if (C46487n.m146445c(C46487n.m146453k("CarPhraseIconText"), customScalarAdapters.falseVariables, strFromJson, customScalarAdapters.deferredFragmentIdentifiers, null)) {
            reader.rewind();
            onCarPhraseIconTextM229757a = C72946d4.f294470a.fromJson(reader, customScalarAdapters);
        } else {
            onCarPhraseIconTextM229757a = null;
        }
        if (C46487n.m146445c(C46487n.m146453k("CarActionableItem"), customScalarAdapters.falseVariables, strFromJson, customScalarAdapters.deferredFragmentIdentifiers, null)) {
            reader.rewind();
            onCarActionableItemM229621a = C72922b4.f294310a.fromJson(reader, customScalarAdapters);
        } else {
            onCarActionableItemM229621a = null;
        }
        if (C46487n.m146445c(C46487n.m146453k("CarDialogConfidenceMessage"), customScalarAdapters.falseVariables, strFromJson, customScalarAdapters.deferredFragmentIdentifiers, null)) {
            reader.rewind();
            onCarDialogConfidenceMessageM229696a = C72934c4.f294398a.fromJson(reader, customScalarAdapters);
        } else {
            onCarDialogConfidenceMessageM229696a = null;
        }
        if (C46487n.m146445c(C46487n.m146453k("CarsRichText"), customScalarAdapters.falseVariables, strFromJson, customScalarAdapters.deferredFragmentIdentifiers, null)) {
            reader.rewind();
            onCarsRichTextFromJson = C72994h4.f294652a.fromJson(reader, customScalarAdapters);
        } else {
            onCarsRichTextFromJson = null;
        }
        if (C46487n.m146445c(C46487n.m146453k("CarPhraseMark"), customScalarAdapters.falseVariables, strFromJson, customScalarAdapters.deferredFragmentIdentifiers, null)) {
            reader.rewind();
            onCarPhraseMarkFromJson = C72958e4.f294515a.fromJson(reader, customScalarAdapters);
        }
        return new CarPhrase(strFromJson, onCarPhraseTextFromJson, onCarPhrasePairTextM229817a, onCarPhraseIconTextM229757a, onCarActionableItemM229621a, onCarDialogConfidenceMessageM229696a, onCarsRichTextFromJson, onCarPhraseMarkFromJson);
    }

    @Override // ma.InterfaceC46460a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public void toJson(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, @NotNull CarPhrase value) throws IOException {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        Intrinsics.checkNotNullParameter(value, "value");
        writer.mo193593r0("__typename");
        C46463b.f186407a.toJson(writer, customScalarAdapters, value.get__typename());
        if (value.getOnCarPhraseText() != null) {
            C72982g4.f294616a.toJson(writer, customScalarAdapters, value.getOnCarPhraseText());
        }
        if (value.getOnCarPhrasePairText() != null) {
            C72970f4.f294551a.toJson(writer, customScalarAdapters, value.getOnCarPhrasePairText());
        }
        if (value.getOnCarPhraseIconText() != null) {
            C72946d4.f294470a.toJson(writer, customScalarAdapters, value.getOnCarPhraseIconText());
        }
        if (value.getOnCarActionableItem() != null) {
            C72922b4.f294310a.toJson(writer, customScalarAdapters, value.getOnCarActionableItem());
        }
        if (value.getOnCarDialogConfidenceMessage() != null) {
            C72934c4.f294398a.toJson(writer, customScalarAdapters, value.getOnCarDialogConfidenceMessage());
        }
        if (value.getOnCarsRichText() != null) {
            C72994h4.f294652a.toJson(writer, customScalarAdapters, value.getOnCarsRichText());
        }
        if (value.getOnCarPhraseMark() != null) {
            C72958e4.f294515a.toJson(writer, customScalarAdapters, value.getOnCarPhraseMark());
        }
    }
}
