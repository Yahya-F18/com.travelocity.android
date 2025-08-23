package ge;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import ge.EgdsCardCarouselItem;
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
import sy.C70958ti;
import sy.PropertyDetailPOI;

/* compiled from: EgdsCardCarouselItemImpl_ResponseAdapter.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, m122960d2 = {"Lge/r1;", "Lma/a;", "Lge/q1$a;", "<init>", "()V", "Lqa/f;", "reader", "Lma/c0;", "customScalarAdapters", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lqa/f;Lma/c0;)Lge/q1$a;", "Lqa/g;", "writer", "value", "", "b", "(Lqa/g;Lma/c0;Lge/q1$a;)V", "", "", "Ljava/util/List;", "getRESPONSE_NAMES", "()Ljava/util/List;", "RESPONSE_NAMES", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: ge.r1 */
/* loaded from: classes12.dex */
public final class C29595r1 implements InterfaceC46460a<EgdsCardCarouselItem.Card> {

    /* renamed from: a */
    @NotNull
    public static final C29595r1 f110396a = new C29595r1();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<String> RESPONSE_NAMES = C41062e.m123518e("__typename");

    @Override // ma.InterfaceC46460a
    @NotNull
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public EgdsCardCarouselItem.Card fromJson(@NotNull InterfaceC62144f reader, @NotNull C46466c0 customScalarAdapters) throws IOException {
        PropertyDetailPOI propertyDetailPOIM222050a;
        EgdsStandardMessagingCard egdsStandardMessagingCardM87733a;
        EgdsImageLinkCard egdsImageLinkCardFromJson;
        Intrinsics.checkNotNullParameter(reader, "reader");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        EgdsImageCard egdsImageCardFromJson = null;
        String strFromJson = null;
        while (reader.selectName(RESPONSE_NAMES) == 0) {
            strFromJson = C46463b.f186407a.fromJson(reader, customScalarAdapters);
        }
        if (strFromJson == null) {
            throw new IllegalStateException("__typename was not found");
        }
        if (C46487n.m146445c(C46487n.m146453k("EGDSImageCard"), customScalarAdapters.falseVariables, strFromJson, customScalarAdapters.deferredFragmentIdentifiers, null)) {
            reader.rewind();
            propertyDetailPOIM222050a = C70958ti.f284502a.fromJson(reader, customScalarAdapters);
        } else {
            propertyDetailPOIM222050a = null;
        }
        if (C46487n.m146445c(C46487n.m146453k("EGDSStandardMessagingCard"), customScalarAdapters.falseVariables, strFromJson, customScalarAdapters.deferredFragmentIdentifiers, null)) {
            reader.rewind();
            egdsStandardMessagingCardM87733a = C29482i8.f110017a.fromJson(reader, customScalarAdapters);
        } else {
            egdsStandardMessagingCardM87733a = null;
        }
        if (C46487n.m146445c(C46487n.m146453k("EGDSImageLinkCard"), customScalarAdapters.falseVariables, strFromJson, customScalarAdapters.deferredFragmentIdentifiers, null)) {
            reader.rewind();
            egdsImageLinkCardFromJson = C29624t4.f110530a.fromJson(reader, customScalarAdapters);
        } else {
            egdsImageLinkCardFromJson = null;
        }
        if (C46487n.m146445c(C46487n.m146453k("EGDSImageCard"), customScalarAdapters.falseVariables, strFromJson, customScalarAdapters.deferredFragmentIdentifiers, null)) {
            reader.rewind();
            egdsImageCardFromJson = C29572p4.f110315a.fromJson(reader, customScalarAdapters);
        }
        return new EgdsCardCarouselItem.Card(strFromJson, propertyDetailPOIM222050a, egdsStandardMessagingCardM87733a, egdsImageLinkCardFromJson, egdsImageCardFromJson);
    }

    @Override // ma.InterfaceC46460a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public void toJson(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, @NotNull EgdsCardCarouselItem.Card value) throws IOException {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        Intrinsics.checkNotNullParameter(value, "value");
        writer.mo193593r0("__typename");
        C46463b.f186407a.toJson(writer, customScalarAdapters, value.get__typename());
        if (value.getPropertyDetailPOI() != null) {
            C70958ti.f284502a.toJson(writer, customScalarAdapters, value.getPropertyDetailPOI());
        }
        if (value.getEgdsStandardMessagingCard() != null) {
            C29482i8.f110017a.toJson(writer, customScalarAdapters, value.getEgdsStandardMessagingCard());
        }
        if (value.getEgdsImageLinkCard() != null) {
            C29624t4.f110530a.toJson(writer, customScalarAdapters, value.getEgdsImageLinkCard());
        }
        if (value.getEgdsImageCard() != null) {
            C29572p4.f110315a.toJson(writer, customScalarAdapters, value.getEgdsImageCard());
        }
    }
}
