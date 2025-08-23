package re;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import ge.C29492j4;
import ge.C29614s7;
import ge.EgdsIconRating;
import ge.EgdsStandardBadge;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.C41062e;
import kotlin.jvm.internal.Intrinsics;
import ma.C46463b;
import ma.C46466c0;
import ma.C46487n;
import ma.InterfaceC46460a;
import org.jetbrains.annotations.NotNull;
import p497oy.C58593e9;
import p497oy.C58693k2;
import p497oy.C58819r2;
import p497oy.C58909w6;
import p497oy.LodgingCardGuestRating;
import p497oy.LodgingCardGuestRatingSection;
import p497oy.LodgingCardRating;
import p497oy.LodgingPriceSection;
import qa.InterfaceC62144f;
import qa.InterfaceC62145g;

/* compiled from: CompareCellContentFragmentImpl_ResponseAdapter.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, m122960d2 = {"Lre/vh;", "Lma/a;", "Lre/uh;", "<init>", "()V", "Lqa/f;", "reader", "Lma/c0;", "customScalarAdapters", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lqa/f;Lma/c0;)Lre/uh;", "Lqa/g;", "writer", "value", "", "b", "(Lqa/g;Lma/c0;Lre/uh;)V", "", "", "Ljava/util/List;", "getRESPONSE_NAMES", "()Ljava/util/List;", "RESPONSE_NAMES", "shopping-compare_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: re.vh */
/* loaded from: classes13.dex */
public final class C65092vh implements InterfaceC46460a<CompareCellContentFragment> {

    /* renamed from: a */
    @NotNull
    public static final C65092vh f260624a = new C65092vh();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<String> RESPONSE_NAMES = C41062e.m123518e("__typename");

    /* renamed from: c */
    public static final int f260626c = 8;

    @Override // ma.InterfaceC46460a
    @NotNull
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public CompareCellContentFragment fromJson(@NotNull InterfaceC62144f reader, @NotNull C46466c0 customScalarAdapters) {
        EgdsIconRating egdsIconRatingFromJson;
        EgdsStandardBadge egdsStandardBadgeFromJson;
        LodgingCardGuestRating lodgingCardGuestRatingFromJson;
        LodgingCardGuestRatingSection lodgingCardGuestRatingSectionFromJson;
        LodgingPriceSection lodgingPriceSectionFromJson;
        CompareTextItemsFragment compareTextItemsFragmentFromJson;
        ComparePhraseFragment comparePhraseFragmentFromJson;
        Intrinsics.checkNotNullParameter(reader, "reader");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        LodgingCardRating lodgingCardRatingFromJson = null;
        String strFromJson = null;
        while (reader.selectName(RESPONSE_NAMES) == 0) {
            strFromJson = C46463b.f186407a.fromJson(reader, customScalarAdapters);
        }
        if (strFromJson == null) {
            throw new IllegalStateException("__typename was not found");
        }
        if (C46487n.m146445c(C46487n.m146453k("EGDSIconRating"), customScalarAdapters.falseVariables, strFromJson, customScalarAdapters.deferredFragmentIdentifiers, null)) {
            reader.rewind();
            egdsIconRatingFromJson = C29492j4.f110050a.fromJson(reader, customScalarAdapters);
        } else {
            egdsIconRatingFromJson = null;
        }
        if (C46487n.m146445c(C46487n.m146453k("EGDSStandardBadge"), customScalarAdapters.falseVariables, strFromJson, customScalarAdapters.deferredFragmentIdentifiers, null)) {
            reader.rewind();
            egdsStandardBadgeFromJson = C29614s7.f110482a.fromJson(reader, customScalarAdapters);
        } else {
            egdsStandardBadgeFromJson = null;
        }
        if (C46487n.m146445c(C46487n.m146453k("LodgingCardPhrase"), customScalarAdapters.falseVariables, strFromJson, customScalarAdapters.deferredFragmentIdentifiers, null)) {
            reader.rewind();
            lodgingCardGuestRatingFromJson = C58693k2.f233387a.fromJson(reader, customScalarAdapters);
        } else {
            lodgingCardGuestRatingFromJson = null;
        }
        if (C46487n.m146445c(C46487n.m146453k("LodgingCardRating", "LodgingCardPhrase"), customScalarAdapters.falseVariables, strFromJson, customScalarAdapters.deferredFragmentIdentifiers, null)) {
            reader.rewind();
            lodgingCardGuestRatingSectionFromJson = C58819r2.f233843a.fromJson(reader, customScalarAdapters);
        } else {
            lodgingCardGuestRatingSectionFromJson = null;
        }
        if (C46487n.m146445c(C46487n.m146453k("LodgingCardPriceSection"), customScalarAdapters.falseVariables, strFromJson, customScalarAdapters.deferredFragmentIdentifiers, null)) {
            reader.rewind();
            lodgingPriceSectionFromJson = C58593e9.f233097a.fromJson(reader, customScalarAdapters);
        } else {
            lodgingPriceSectionFromJson = null;
        }
        if (C46487n.m146445c(C46487n.m146453k("LodgingCompareTextItems"), customScalarAdapters.falseVariables, strFromJson, customScalarAdapters.deferredFragmentIdentifiers, null)) {
            reader.rewind();
            compareTextItemsFragmentFromJson = C64337fj.f256830a.fromJson(reader, customScalarAdapters);
        } else {
            compareTextItemsFragmentFromJson = null;
        }
        if (C46487n.m146445c(C46487n.m146453k("LodgingCardPhrase"), customScalarAdapters.falseVariables, strFromJson, customScalarAdapters.deferredFragmentIdentifiers, null)) {
            reader.rewind();
            comparePhraseFragmentFromJson = C64830pi.f259246a.fromJson(reader, customScalarAdapters);
        } else {
            comparePhraseFragmentFromJson = null;
        }
        if (C46487n.m146445c(C46487n.m146453k("LodgingCardRating"), customScalarAdapters.falseVariables, strFromJson, customScalarAdapters.deferredFragmentIdentifiers, null)) {
            reader.rewind();
            lodgingCardRatingFromJson = C58909w6.f234155a.fromJson(reader, customScalarAdapters);
        }
        return new CompareCellContentFragment(strFromJson, egdsIconRatingFromJson, egdsStandardBadgeFromJson, lodgingCardGuestRatingFromJson, lodgingCardGuestRatingSectionFromJson, lodgingPriceSectionFromJson, compareTextItemsFragmentFromJson, comparePhraseFragmentFromJson, lodgingCardRatingFromJson);
    }

    @Override // ma.InterfaceC46460a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public void toJson(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, @NotNull CompareCellContentFragment value) {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        Intrinsics.checkNotNullParameter(value, "value");
        writer.mo193593r0("__typename");
        C46463b.f186407a.toJson(writer, customScalarAdapters, value.get__typename());
        if (value.getEgdsIconRating() != null) {
            C29492j4.f110050a.toJson(writer, customScalarAdapters, value.getEgdsIconRating());
        }
        if (value.getEgdsStandardBadge() != null) {
            C29614s7.f110482a.toJson(writer, customScalarAdapters, value.getEgdsStandardBadge());
        }
        if (value.getLodgingCardGuestRating() != null) {
            C58693k2.f233387a.toJson(writer, customScalarAdapters, value.getLodgingCardGuestRating());
        }
        if (value.getLodgingCardGuestRatingSection() != null) {
            C58819r2.f233843a.toJson(writer, customScalarAdapters, value.getLodgingCardGuestRatingSection());
        }
        if (value.getLodgingPriceSection() != null) {
            C58593e9.f233097a.toJson(writer, customScalarAdapters, value.getLodgingPriceSection());
        }
        if (value.getCompareTextItemsFragment() != null) {
            C64337fj.f256830a.toJson(writer, customScalarAdapters, value.getCompareTextItemsFragment());
        }
        if (value.getComparePhraseFragment() != null) {
            C64830pi.f259246a.toJson(writer, customScalarAdapters, value.getComparePhraseFragment());
        }
        if (value.getLodgingCardRating() != null) {
            C58909w6.f234155a.toJson(writer, customScalarAdapters, value.getLodgingCardRating());
        }
    }
}
