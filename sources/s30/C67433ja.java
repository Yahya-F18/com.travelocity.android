package s30;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.LayoutFlexItemElement;
import java.io.IOException;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.C41063f;
import kotlin.jvm.internal.Intrinsics;
import ma.C46463b;
import ma.C46466c0;
import ma.C46487n;
import ma.InterfaceC46460a;
import org.jetbrains.annotations.NotNull;
import qa.InterfaceC62144f;
import qa.InterfaceC62145g;

/* compiled from: TripsFlexContainerItemImpl_ResponseAdapter.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, m122960d2 = {"Ls30/ja;", "Lma/a;", "Ls30/ia;", "<init>", "()V", "Lqa/f;", "reader", "Lma/c0;", "customScalarAdapters", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lqa/f;Lma/c0;)Ls30/ia;", "Lqa/g;", "writer", "value", "", "b", "(Lqa/g;Lma/c0;Ls30/ia;)V", "", "", "Ljava/util/List;", "getRESPONSE_NAMES", "()Ljava/util/List;", "RESPONSE_NAMES", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: s30.ja */
/* loaded from: classes16.dex */
public final class C67433ja implements InterfaceC46460a<TripsFlexContainerItem> {

    /* renamed from: a */
    @NotNull
    public static final C67433ja f269882a = new C67433ja();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<String> RESPONSE_NAMES = C41063f.m123530q("__typename", LayoutFlexItemElement.JSON_PROPERTY_GROW);

    @Override // ma.InterfaceC46460a
    @NotNull
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public TripsFlexContainerItem fromJson(@NotNull InterfaceC62144f reader, @NotNull C46466c0 customScalarAdapters) throws IOException {
        TripsButton tripsButtonFromJson;
        TripsAvatarGroup tripsAvatarGroupFromJson;
        Intrinsics.checkNotNullParameter(reader, "reader");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        TripsEmbeddedContentCard tripsEmbeddedContentCardFromJson = null;
        String strFromJson = null;
        Double dFromJson = null;
        while (true) {
            int iSelectName = reader.selectName(RESPONSE_NAMES);
            if (iSelectName == 0) {
                strFromJson = C46463b.f186407a.fromJson(reader, customScalarAdapters);
            } else {
                if (iSelectName != 1) {
                    break;
                }
                dFromJson = C46463b.f186416j.fromJson(reader, customScalarAdapters);
            }
        }
        if (strFromJson == null) {
            throw new IllegalStateException("__typename was not found");
        }
        if (C46487n.m146445c(C46487n.m146453k("TripsOverlayButton", "TripsPrimaryButton", "TripsSecondaryButton", "TripsTertiaryButton"), customScalarAdapters.falseVariables, strFromJson, customScalarAdapters.deferredFragmentIdentifiers, null)) {
            reader.rewind();
            tripsButtonFromJson = C67426j3.f269862a.fromJson(reader, customScalarAdapters);
        } else {
            tripsButtonFromJson = null;
        }
        if (C46487n.m146445c(C46487n.m146453k("TripsAvatarGroup"), customScalarAdapters.falseVariables, strFromJson, customScalarAdapters.deferredFragmentIdentifiers, null)) {
            reader.rewind();
            tripsAvatarGroupFromJson = C67832y2.f271239a.fromJson(reader, customScalarAdapters);
        } else {
            tripsAvatarGroupFromJson = null;
        }
        if (C46487n.m146445c(C46487n.m146453k("TripsEmbeddedContentCard"), customScalarAdapters.falseVariables, strFromJson, customScalarAdapters.deferredFragmentIdentifiers, null)) {
            reader.rewind();
            tripsEmbeddedContentCardFromJson = C67432j9.f269880a.fromJson(reader, customScalarAdapters);
        }
        return new TripsFlexContainerItem(strFromJson, dFromJson, tripsButtonFromJson, tripsAvatarGroupFromJson, tripsEmbeddedContentCardFromJson);
    }

    @Override // ma.InterfaceC46460a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public void toJson(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, @NotNull TripsFlexContainerItem value) throws IOException {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        Intrinsics.checkNotNullParameter(value, "value");
        writer.mo193593r0("__typename");
        C46463b.f186407a.toJson(writer, customScalarAdapters, value.get__typename());
        writer.mo193593r0(LayoutFlexItemElement.JSON_PROPERTY_GROW);
        C46463b.f186416j.toJson(writer, customScalarAdapters, value.getGrow());
        if (value.getTripsButton() != null) {
            C67426j3.f269862a.toJson(writer, customScalarAdapters, value.getTripsButton());
        }
        if (value.getTripsAvatarGroup() != null) {
            C67832y2.f271239a.toJson(writer, customScalarAdapters, value.getTripsAvatarGroup());
        }
        if (value.getTripsEmbeddedContentCard() != null) {
            C67432j9.f269880a.toJson(writer, customScalarAdapters, value.getTripsEmbeddedContentCard());
        }
    }
}
