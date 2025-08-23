package p378kc;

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
import p378kc.AffiliatesSwitchAction;
import qa.InterfaceC62144f;
import qa.InterfaceC62145g;

/* compiled from: AffiliatesSwitchActionImpl_ResponseAdapter.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, m122960d2 = {"Lkc/yr;", "Lma/a;", "Lkc/xr;", "<init>", "()V", "Lqa/f;", "reader", "Lma/c0;", "customScalarAdapters", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lqa/f;Lma/c0;)Lkc/xr;", "Lqa/g;", "writer", "value", "", "b", "(Lqa/g;Lma/c0;Lkc/xr;)V", "", "", "Ljava/util/List;", "getRESPONSE_NAMES", "()Ljava/util/List;", "RESPONSE_NAMES", "affiliate_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: kc.yr */
/* loaded from: classes12.dex */
public final class C40046yr implements InterfaceC46460a<AffiliatesSwitchAction> {

    /* renamed from: a */
    @NotNull
    public static final C40046yr f155754a = new C40046yr();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<String> RESPONSE_NAMES = C41062e.m123518e("__typename");

    /* renamed from: c */
    public static final int f155756c = 8;

    @Override // ma.InterfaceC46460a
    @NotNull
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public AffiliatesSwitchAction fromJson(@NotNull InterfaceC62144f reader, @NotNull C46466c0 customScalarAdapters) {
        AffiliatesSwitchAction.OnAffiliatesAddCollectionToListAction onAffiliatesAddCollectionToListActionFromJson;
        AffiliatesSwitchAction.OnAffiliatesRemoveCollectionFromListAction onAffiliatesRemoveCollectionFromListActionFromJson;
        AffiliatesSwitchAction.OnAffiliatesShowCreateTagFormAction onAffiliatesShowCreateTagFormActionFromJson;
        AffiliatesSwitchAction.OnAffiliatesShowDescriptiveLinkFormAction onAffiliatesShowDescriptiveLinkFormActionFromJson;
        AffiliatesSwitchAction.OnAffiliatesShowVanityLinkFormAction onAffiliatesShowVanityLinkFormActionFromJson;
        Intrinsics.checkNotNullParameter(reader, "reader");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        AffiliatesSwitchAction.OnAffiliatesAddCollectionItemToRemovalListAction onAffiliatesAddCollectionItemToRemovalListActionFromJson = null;
        String strFromJson = null;
        while (reader.selectName(RESPONSE_NAMES) == 0) {
            strFromJson = C46463b.f186407a.fromJson(reader, customScalarAdapters);
        }
        if (strFromJson == null) {
            throw new IllegalStateException("__typename was not found");
        }
        if (C46487n.m146445c(C46487n.m146453k("AffiliatesAddCollectionToListAction"), customScalarAdapters.falseVariables, strFromJson, customScalarAdapters.deferredFragmentIdentifiers, null)) {
            reader.rewind();
            onAffiliatesAddCollectionToListActionFromJson = C39383gs.f152779a.fromJson(reader, customScalarAdapters);
        } else {
            onAffiliatesAddCollectionToListActionFromJson = null;
        }
        if (C46487n.m146445c(C46487n.m146453k("AffiliatesRemoveCollectionFromListAction"), customScalarAdapters.falseVariables, strFromJson, customScalarAdapters.deferredFragmentIdentifiers, null)) {
            reader.rewind();
            onAffiliatesRemoveCollectionFromListActionFromJson = C39420hs.f152935a.fromJson(reader, customScalarAdapters);
        } else {
            onAffiliatesRemoveCollectionFromListActionFromJson = null;
        }
        if (C46487n.m146445c(C46487n.m146453k("AffiliatesShowCreateTagFormAction"), customScalarAdapters.falseVariables, strFromJson, customScalarAdapters.deferredFragmentIdentifiers, null)) {
            reader.rewind();
            onAffiliatesShowCreateTagFormActionFromJson = C39456is.f153116a.fromJson(reader, customScalarAdapters);
        } else {
            onAffiliatesShowCreateTagFormActionFromJson = null;
        }
        if (C46487n.m146445c(C46487n.m146453k("AffiliatesShowDescriptiveLinkFormAction"), customScalarAdapters.falseVariables, strFromJson, customScalarAdapters.deferredFragmentIdentifiers, null)) {
            reader.rewind();
            onAffiliatesShowDescriptiveLinkFormActionFromJson = C39492js.f153299a.fromJson(reader, customScalarAdapters);
        } else {
            onAffiliatesShowDescriptiveLinkFormActionFromJson = null;
        }
        if (C46487n.m146445c(C46487n.m146453k("AffiliatesShowVanityLinkFormAction"), customScalarAdapters.falseVariables, strFromJson, customScalarAdapters.deferredFragmentIdentifiers, null)) {
            reader.rewind();
            onAffiliatesShowVanityLinkFormActionFromJson = C39529ks.f153425a.fromJson(reader, customScalarAdapters);
        } else {
            onAffiliatesShowVanityLinkFormActionFromJson = null;
        }
        if (C46487n.m146445c(C46487n.m146453k("AffiliatesAddCollectionItemToRemovalListAction"), customScalarAdapters.falseVariables, strFromJson, customScalarAdapters.deferredFragmentIdentifiers, null)) {
            reader.rewind();
            onAffiliatesAddCollectionItemToRemovalListActionFromJson = C39346fs.f152607a.fromJson(reader, customScalarAdapters);
        }
        return new AffiliatesSwitchAction(strFromJson, onAffiliatesAddCollectionToListActionFromJson, onAffiliatesRemoveCollectionFromListActionFromJson, onAffiliatesShowCreateTagFormActionFromJson, onAffiliatesShowDescriptiveLinkFormActionFromJson, onAffiliatesShowVanityLinkFormActionFromJson, onAffiliatesAddCollectionItemToRemovalListActionFromJson);
    }

    @Override // ma.InterfaceC46460a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public void toJson(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, @NotNull AffiliatesSwitchAction value) {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        Intrinsics.checkNotNullParameter(value, "value");
        writer.mo193593r0("__typename");
        C46463b.f186407a.toJson(writer, customScalarAdapters, value.get__typename());
        if (value.getOnAffiliatesAddCollectionToListAction() != null) {
            C39383gs.f152779a.toJson(writer, customScalarAdapters, value.getOnAffiliatesAddCollectionToListAction());
        }
        if (value.getOnAffiliatesRemoveCollectionFromListAction() != null) {
            C39420hs.f152935a.toJson(writer, customScalarAdapters, value.getOnAffiliatesRemoveCollectionFromListAction());
        }
        if (value.getOnAffiliatesShowCreateTagFormAction() != null) {
            C39456is.f153116a.toJson(writer, customScalarAdapters, value.getOnAffiliatesShowCreateTagFormAction());
        }
        if (value.getOnAffiliatesShowDescriptiveLinkFormAction() != null) {
            C39492js.f153299a.toJson(writer, customScalarAdapters, value.getOnAffiliatesShowDescriptiveLinkFormAction());
        }
        if (value.getOnAffiliatesShowVanityLinkFormAction() != null) {
            C39529ks.f153425a.toJson(writer, customScalarAdapters, value.getOnAffiliatesShowVanityLinkFormAction());
        }
        if (value.getOnAffiliatesAddCollectionItemToRemovalListAction() != null) {
            C39346fs.f152607a.toJson(writer, customScalarAdapters, value.getOnAffiliatesAddCollectionItemToRemovalListAction());
        }
    }
}
