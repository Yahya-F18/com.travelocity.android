package p378kc;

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
import p378kc.AffiliatesMessagingCard;
import qa.InterfaceC62144f;
import qa.InterfaceC62145g;

/* compiled from: AffiliatesMessagingCardImpl_ResponseAdapter.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, m122960d2 = {"Lkc/yi;", "Lma/a;", "Lkc/xi$a;", "<init>", "()V", "Lqa/f;", "reader", "Lma/c0;", "customScalarAdapters", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lqa/f;Lma/c0;)Lkc/xi$a;", "Lqa/g;", "writer", "value", "", "b", "(Lqa/g;Lma/c0;Lkc/xi$a;)V", "", "", "Ljava/util/List;", "getRESPONSE_NAMES", "()Ljava/util/List;", "RESPONSE_NAMES", "affiliate_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: kc.yi */
/* loaded from: classes12.dex */
public final class C40037yi implements InterfaceC46460a<AffiliatesMessagingCard.Action> {

    /* renamed from: a */
    @NotNull
    public static final C40037yi f155714a = new C40037yi();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<String> RESPONSE_NAMES = C41062e.m123518e("__typename");

    /* renamed from: c */
    public static final int f155716c = 8;

    @Override // ma.InterfaceC46460a
    @NotNull
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public AffiliatesMessagingCard.Action fromJson(@NotNull InterfaceC62144f reader, @NotNull C46466c0 customScalarAdapters) throws IOException {
        AffiliatesNavigateAction affiliatesNavigateActionM117731a;
        AffiliatesOpenCreatorCollectionsAction affiliatesOpenCreatorCollectionsActionM119542a;
        AffiliatesOpenCreatorShopAction affiliatesOpenCreatorShopActionM120016a;
        Intrinsics.checkNotNullParameter(reader, "reader");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        AffiliatesOutwardLinkAction affiliatesOutwardLinkActionFromJson = null;
        String strFromJson = null;
        while (reader.selectName(RESPONSE_NAMES) == 0) {
            strFromJson = C46463b.f186407a.fromJson(reader, customScalarAdapters);
        }
        if (strFromJson == null) {
            throw new IllegalStateException("__typename was not found");
        }
        if (C46487n.m146445c(C46487n.m146453k("AffiliatesNavigateAction"), customScalarAdapters.falseVariables, strFromJson, customScalarAdapters.deferredFragmentIdentifiers, null)) {
            reader.rewind();
            affiliatesNavigateActionM117731a = C39374gj.f152752a.fromJson(reader, customScalarAdapters);
        } else {
            affiliatesNavigateActionM117731a = null;
        }
        if (C46487n.m146445c(C46487n.m146453k("AffiliatesOpenCreatorCollectionsAction"), customScalarAdapters.falseVariables, strFromJson, customScalarAdapters.deferredFragmentIdentifiers, null)) {
            reader.rewind();
            affiliatesOpenCreatorCollectionsActionM119542a = C39890uj.f154974a.fromJson(reader, customScalarAdapters);
        } else {
            affiliatesOpenCreatorCollectionsActionM119542a = null;
        }
        if (C46487n.m146445c(C46487n.m146453k("AffiliatesOpenCreatorShopAction"), customScalarAdapters.falseVariables, strFromJson, customScalarAdapters.deferredFragmentIdentifiers, null)) {
            reader.rewind();
            affiliatesOpenCreatorShopActionM120016a = C40001xj.f155533a.fromJson(reader, customScalarAdapters);
        } else {
            affiliatesOpenCreatorShopActionM120016a = null;
        }
        if (C46487n.m146445c(C46487n.m146453k("AffiliatesOutwardLinkAction"), customScalarAdapters.falseVariables, strFromJson, customScalarAdapters.deferredFragmentIdentifiers, null)) {
            reader.rewind();
            affiliatesOutwardLinkActionFromJson = C39595mk.f153699a.fromJson(reader, customScalarAdapters);
        }
        return new AffiliatesMessagingCard.Action(strFromJson, affiliatesNavigateActionM117731a, affiliatesOpenCreatorCollectionsActionM119542a, affiliatesOpenCreatorShopActionM120016a, affiliatesOutwardLinkActionFromJson);
    }

    @Override // ma.InterfaceC46460a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public void toJson(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, @NotNull AffiliatesMessagingCard.Action value) throws IOException {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        Intrinsics.checkNotNullParameter(value, "value");
        writer.mo193593r0("__typename");
        C46463b.f186407a.toJson(writer, customScalarAdapters, value.get__typename());
        if (value.getAffiliatesNavigateAction() != null) {
            C39374gj.f152752a.toJson(writer, customScalarAdapters, value.getAffiliatesNavigateAction());
        }
        if (value.getAffiliatesOpenCreatorCollectionsAction() != null) {
            C39890uj.f154974a.toJson(writer, customScalarAdapters, value.getAffiliatesOpenCreatorCollectionsAction());
        }
        if (value.getAffiliatesOpenCreatorShopAction() != null) {
            C40001xj.f155533a.toJson(writer, customScalarAdapters, value.getAffiliatesOpenCreatorShopAction());
        }
        if (value.getAffiliatesOutwardLinkAction() != null) {
            C39595mk.f153699a.toJson(writer, customScalarAdapters, value.getAffiliatesOutwardLinkAction());
        }
    }
}
