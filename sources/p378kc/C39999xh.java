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
import p237fc.AffiliatesInwardLinkAction;
import p237fc.C26764e1;
import qa.InterfaceC62144f;
import qa.InterfaceC62145g;

/* compiled from: AffiliatesLinkActionImpl_ResponseAdapter.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, m122960d2 = {"Lkc/xh;", "Lma/a;", "Lkc/wh;", "<init>", "()V", "Lqa/f;", "reader", "Lma/c0;", "customScalarAdapters", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lqa/f;Lma/c0;)Lkc/wh;", "Lqa/g;", "writer", "value", "", "b", "(Lqa/g;Lma/c0;Lkc/wh;)V", "", "", "Ljava/util/List;", "getRESPONSE_NAMES", "()Ljava/util/List;", "RESPONSE_NAMES", "affiliate_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: kc.xh */
/* loaded from: classes12.dex */
public final class C39999xh implements InterfaceC46460a<AffiliatesLinkAction> {

    /* renamed from: a */
    @NotNull
    public static final C39999xh f155521a = new C39999xh();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<String> RESPONSE_NAMES = C41062e.m123518e("__typename");

    /* renamed from: c */
    public static final int f155523c = 8;

    @Override // ma.InterfaceC46460a
    @NotNull
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public AffiliatesLinkAction fromJson(@NotNull InterfaceC62144f reader, @NotNull C46466c0 customScalarAdapters) {
        AffiliatesCreateLinkAction affiliatesCreateLinkActionFromJson;
        AffiliatesOutwardLinkAction affiliatesOutwardLinkActionFromJson;
        AffiliatesViewCollectionAction affiliatesViewCollectionActionFromJson;
        AffiliatesViewCollectionItemAction affiliatesViewCollectionItemActionFromJson;
        AffiliatesViewStatsAction affiliatesViewStatsActionFromJson;
        Intrinsics.checkNotNullParameter(reader, "reader");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        AffiliatesInwardLinkAction affiliatesInwardLinkActionFromJson = null;
        String strFromJson = null;
        while (reader.selectName(RESPONSE_NAMES) == 0) {
            strFromJson = C46463b.f186407a.fromJson(reader, customScalarAdapters);
        }
        if (strFromJson == null) {
            throw new IllegalStateException("__typename was not found");
        }
        if (C46487n.m146445c(C46487n.m146453k("AffiliatesCreateLinkAction"), customScalarAdapters.falseVariables, strFromJson, customScalarAdapters.deferredFragmentIdentifiers, null)) {
            reader.rewind();
            affiliatesCreateLinkActionFromJson = C39327f9.f152526a.fromJson(reader, customScalarAdapters);
        } else {
            affiliatesCreateLinkActionFromJson = null;
        }
        if (C46487n.m146445c(C46487n.m146453k("AffiliatesOutwardLinkAction"), customScalarAdapters.falseVariables, strFromJson, customScalarAdapters.deferredFragmentIdentifiers, null)) {
            reader.rewind();
            affiliatesOutwardLinkActionFromJson = C39595mk.f153699a.fromJson(reader, customScalarAdapters);
        } else {
            affiliatesOutwardLinkActionFromJson = null;
        }
        if (C46487n.m146445c(C46487n.m146453k("AffiliatesViewCollectionAction"), customScalarAdapters.falseVariables, strFromJson, customScalarAdapters.deferredFragmentIdentifiers, null)) {
            reader.rewind();
            affiliatesViewCollectionActionFromJson = C40088zw.f155950a.fromJson(reader, customScalarAdapters);
        } else {
            affiliatesViewCollectionActionFromJson = null;
        }
        if (C46487n.m146445c(C46487n.m146453k("AffiliatesViewCollectionItemAction"), customScalarAdapters.falseVariables, strFromJson, customScalarAdapters.deferredFragmentIdentifiers, null)) {
            reader.rewind();
            affiliatesViewCollectionItemActionFromJson = C39277dx.f152347a.fromJson(reader, customScalarAdapters);
        } else {
            affiliatesViewCollectionItemActionFromJson = null;
        }
        if (C46487n.m146445c(C46487n.m146453k("AffiliatesViewStatsAction"), customScalarAdapters.falseVariables, strFromJson, customScalarAdapters.deferredFragmentIdentifiers, null)) {
            reader.rewind();
            affiliatesViewStatsActionFromJson = C39425hx.f152960a.fromJson(reader, customScalarAdapters);
        } else {
            affiliatesViewStatsActionFromJson = null;
        }
        if (C46487n.m146445c(C46487n.m146453k("AffiliatesInwardLinkAction"), customScalarAdapters.falseVariables, strFromJson, customScalarAdapters.deferredFragmentIdentifiers, null)) {
            reader.rewind();
            affiliatesInwardLinkActionFromJson = C26764e1.f97978a.fromJson(reader, customScalarAdapters);
        }
        return new AffiliatesLinkAction(strFromJson, affiliatesCreateLinkActionFromJson, affiliatesOutwardLinkActionFromJson, affiliatesViewCollectionActionFromJson, affiliatesViewCollectionItemActionFromJson, affiliatesViewStatsActionFromJson, affiliatesInwardLinkActionFromJson);
    }

    @Override // ma.InterfaceC46460a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public void toJson(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, @NotNull AffiliatesLinkAction value) {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        Intrinsics.checkNotNullParameter(value, "value");
        writer.mo193593r0("__typename");
        C46463b.f186407a.toJson(writer, customScalarAdapters, value.get__typename());
        if (value.getAffiliatesCreateLinkAction() != null) {
            C39327f9.f152526a.toJson(writer, customScalarAdapters, value.getAffiliatesCreateLinkAction());
        }
        if (value.getAffiliatesOutwardLinkAction() != null) {
            C39595mk.f153699a.toJson(writer, customScalarAdapters, value.getAffiliatesOutwardLinkAction());
        }
        if (value.getAffiliatesViewCollectionAction() != null) {
            C40088zw.f155950a.toJson(writer, customScalarAdapters, value.getAffiliatesViewCollectionAction());
        }
        if (value.getAffiliatesViewCollectionItemAction() != null) {
            C39277dx.f152347a.toJson(writer, customScalarAdapters, value.getAffiliatesViewCollectionItemAction());
        }
        if (value.getAffiliatesViewStatsAction() != null) {
            C39425hx.f152960a.toJson(writer, customScalarAdapters, value.getAffiliatesViewStatsAction());
        }
        if (value.getAffiliatesInwardLinkAction() != null) {
            C26764e1.f97978a.toJson(writer, customScalarAdapters, value.getAffiliatesInwardLinkAction());
        }
    }
}
