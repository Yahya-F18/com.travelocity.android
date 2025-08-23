package p497oy;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import ge.C29492j4;
import ge.C29587q6;
import ge.EgdsIconRating;
import ge.EgdsPlainText;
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
import p497oy.LodgingCardGuestRating;
import qa.InterfaceC62144f;
import qa.InterfaceC62145g;
import re.C64394gu;
import re.EgdsStylizedTextFragment;

/* compiled from: LodgingCardGuestRatingImpl_ResponseAdapter.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, m122960d2 = {"Loy/o2;", "Lma/a;", "Loy/g2$g;", "<init>", "()V", "Lqa/f;", "reader", "Lma/c0;", "customScalarAdapters", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lqa/f;Lma/c0;)Loy/g2$g;", "Lqa/g;", "writer", "value", "", "b", "(Lqa/g;Lma/c0;Loy/g2$g;)V", "", "", "Ljava/util/List;", "getRESPONSE_NAMES", "()Ljava/util/List;", "RESPONSE_NAMES", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: oy.o2 */
/* loaded from: classes15.dex */
public final class C58765o2 implements InterfaceC46460a<LodgingCardGuestRating.PhrasePart> {

    /* renamed from: a */
    @NotNull
    public static final C58765o2 f233673a = new C58765o2();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<String> RESPONSE_NAMES = C41062e.m123518e("__typename");

    @Override // ma.InterfaceC46460a
    @NotNull
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public LodgingCardGuestRating.PhrasePart fromJson(@NotNull InterfaceC62144f reader, @NotNull C46466c0 customScalarAdapters) throws IOException {
        LodgingCardGuestRating.OnShoppingActionableIcon onShoppingActionableIconM183797a;
        EgdsIconRating egdsIconRatingFromJson;
        EgdsStylizedTextFragment egdsStylizedTextFragmentFromJson;
        EgdsPlainText egdsPlainTextFromJson;
        Intrinsics.checkNotNullParameter(reader, "reader");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        ShoppingLink shoppingLinkFromJson = null;
        String strFromJson = null;
        while (reader.selectName(RESPONSE_NAMES) == 0) {
            strFromJson = C46463b.f186407a.fromJson(reader, customScalarAdapters);
        }
        if (strFromJson == null) {
            throw new IllegalStateException("__typename was not found");
        }
        if (C46487n.m146445c(C46487n.m146453k("ShoppingActionableIcon"), customScalarAdapters.falseVariables, strFromJson, customScalarAdapters.deferredFragmentIdentifiers, null)) {
            reader.rewind();
            onShoppingActionableIconM183797a = C58747n2.f233603a.fromJson(reader, customScalarAdapters);
        } else {
            onShoppingActionableIconM183797a = null;
        }
        if (C46487n.m146445c(C46487n.m146453k("EGDSIconRating"), customScalarAdapters.falseVariables, strFromJson, customScalarAdapters.deferredFragmentIdentifiers, null)) {
            reader.rewind();
            egdsIconRatingFromJson = C29492j4.f110050a.fromJson(reader, customScalarAdapters);
        } else {
            egdsIconRatingFromJson = null;
        }
        if (C46487n.m146445c(C46487n.m146453k("EGDSStylizedText"), customScalarAdapters.falseVariables, strFromJson, customScalarAdapters.deferredFragmentIdentifiers, null)) {
            reader.rewind();
            egdsStylizedTextFragmentFromJson = C64394gu.f257134a.fromJson(reader, customScalarAdapters);
        } else {
            egdsStylizedTextFragmentFromJson = null;
        }
        if (C46487n.m146445c(C46487n.m146453k("EGDSPlainText"), customScalarAdapters.falseVariables, strFromJson, customScalarAdapters.deferredFragmentIdentifiers, null)) {
            reader.rewind();
            egdsPlainTextFromJson = C29587q6.f110370a.fromJson(reader, customScalarAdapters);
        } else {
            egdsPlainTextFromJson = null;
        }
        if (C46487n.m146445c(C46487n.m146453k("ShoppingLink"), customScalarAdapters.falseVariables, strFromJson, customScalarAdapters.deferredFragmentIdentifiers, null)) {
            reader.rewind();
            shoppingLinkFromJson = C58580de.f233071a.fromJson(reader, customScalarAdapters);
        }
        return new LodgingCardGuestRating.PhrasePart(strFromJson, onShoppingActionableIconM183797a, egdsIconRatingFromJson, egdsStylizedTextFragmentFromJson, egdsPlainTextFromJson, shoppingLinkFromJson);
    }

    @Override // ma.InterfaceC46460a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public void toJson(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, @NotNull LodgingCardGuestRating.PhrasePart value) throws IOException {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        Intrinsics.checkNotNullParameter(value, "value");
        writer.mo193593r0("__typename");
        C46463b.f186407a.toJson(writer, customScalarAdapters, value.get__typename());
        if (value.getOnShoppingActionableIcon() != null) {
            C58747n2.f233603a.toJson(writer, customScalarAdapters, value.getOnShoppingActionableIcon());
        }
        if (value.getEgdsIconRating() != null) {
            C29492j4.f110050a.toJson(writer, customScalarAdapters, value.getEgdsIconRating());
        }
        if (value.getEgdsStylizedTextFragment() != null) {
            C64394gu.f257134a.toJson(writer, customScalarAdapters, value.getEgdsStylizedTextFragment());
        }
        if (value.getEgdsPlainText() != null) {
            C29587q6.f110370a.toJson(writer, customScalarAdapters, value.getEgdsPlainText());
        }
        if (value.getShoppingLink() != null) {
            C58580de.f233071a.toJson(writer, customScalarAdapters, value.getShoppingLink());
        }
    }
}
