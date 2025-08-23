package p378kc;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.List;
import kotlin.KotlinNothingValueException;
import kotlin.Metadata;
import kotlin.collections.C41063f;
import kotlin.jvm.internal.Intrinsics;
import ma.C46463b;
import ma.C46466c0;
import ma.C46471f;
import ma.InterfaceC46460a;
import org.jetbrains.annotations.NotNull;
import p378kc.AffiliatesInitiateAddOrRemoveItemByCollectionsResponse;
import qa.InterfaceC62144f;
import qa.InterfaceC62145g;

/* compiled from: AffiliatesInitiateAddOrRemoveItemByCollectionsResponseImpl_ResponseAdapter.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, m122960d2 = {"Lkc/xg;", "Lma/a;", "Lkc/vg;", "<init>", "()V", "Lqa/f;", "reader", "Lma/c0;", "customScalarAdapters", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lqa/f;Lma/c0;)Lkc/vg;", "Lqa/g;", "writer", "value", "", "b", "(Lqa/g;Lma/c0;Lkc/vg;)V", "", "", "Ljava/util/List;", "getRESPONSE_NAMES", "()Ljava/util/List;", "RESPONSE_NAMES", "affiliate_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: kc.xg */
/* loaded from: classes12.dex */
public final class C39998xg implements InterfaceC46460a<AffiliatesInitiateAddOrRemoveItemByCollectionsResponse> {

    /* renamed from: a */
    @NotNull
    public static final C39998xg f155518a = new C39998xg();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<String> RESPONSE_NAMES = C41063f.m123530q("additionalOptions", "collectionCards", "createCollectionButton", "createCollectionForm", "currentPicksCard", "dismissButton", "impressionAnalytics", "saveButton", "title");

    /* renamed from: c */
    public static final int f155520c = 8;

    @Override // ma.InterfaceC46460a
    @NotNull
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public AffiliatesInitiateAddOrRemoveItemByCollectionsResponse fromJson(@NotNull InterfaceC62144f reader, @NotNull C46466c0 customScalarAdapters) {
        Intrinsics.checkNotNullParameter(reader, "reader");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        List listFromJson = null;
        List listFromJson2 = null;
        AffiliatesInitiateAddOrRemoveItemByCollectionsResponse.CreateCollectionButton createCollectionButton = null;
        AffiliatesInitiateAddOrRemoveItemByCollectionsResponse.CreateCollectionForm createCollectionForm = null;
        AffiliatesInitiateAddOrRemoveItemByCollectionsResponse.CurrentPicksCard currentPicksCard = null;
        AffiliatesInitiateAddOrRemoveItemByCollectionsResponse.DismissButton dismissButton = null;
        List listFromJson3 = null;
        AffiliatesInitiateAddOrRemoveItemByCollectionsResponse.SaveButton saveButton = null;
        String strFromJson = null;
        while (true) {
            switch (reader.selectName(RESPONSE_NAMES)) {
                case 0:
                    listFromJson = C46463b.m146337a(C46463b.m146339c(C39961wg.f155330a, true)).fromJson(reader, customScalarAdapters);
                    break;
                case 1:
                    listFromJson2 = C46463b.m146337a(C46463b.m146339c(C40035yg.f155695a, true)).fromJson(reader, customScalarAdapters);
                    break;
                case 2:
                    createCollectionButton = (AffiliatesInitiateAddOrRemoveItemByCollectionsResponse.CreateCollectionButton) C46463b.m146339c(C40072zg.f155882a, true).fromJson(reader, customScalarAdapters);
                    break;
                case 3:
                    createCollectionForm = (AffiliatesInitiateAddOrRemoveItemByCollectionsResponse.CreateCollectionForm) C46463b.m146339c(C39152ah.f151827a, true).fromJson(reader, customScalarAdapters);
                    break;
                case 4:
                    currentPicksCard = (AffiliatesInitiateAddOrRemoveItemByCollectionsResponse.CurrentPicksCard) C46463b.m146339c(C39189bh.f151964a, true).fromJson(reader, customScalarAdapters);
                    break;
                case 5:
                    dismissButton = (AffiliatesInitiateAddOrRemoveItemByCollectionsResponse.DismissButton) C46463b.m146339c(C39225ch.f152127a, true).fromJson(reader, customScalarAdapters);
                    break;
                case 6:
                    listFromJson3 = C46463b.m146337a(C46463b.m146339c(C39262dh.f152286a, true)).fromJson(reader, customScalarAdapters);
                    break;
                case 7:
                    saveButton = (AffiliatesInitiateAddOrRemoveItemByCollectionsResponse.SaveButton) C46463b.m146339c(C39298eh.f152419a, true).fromJson(reader, customScalarAdapters);
                    break;
                case 8:
                    strFromJson = C46463b.f186407a.fromJson(reader, customScalarAdapters);
                    break;
                default:
                    if (listFromJson == null) {
                        C46471f.m146418a(reader, "additionalOptions");
                        throw new KotlinNothingValueException();
                    }
                    if (listFromJson2 == null) {
                        C46471f.m146418a(reader, "collectionCards");
                        throw new KotlinNothingValueException();
                    }
                    if (createCollectionButton == null) {
                        C46471f.m146418a(reader, "createCollectionButton");
                        throw new KotlinNothingValueException();
                    }
                    if (createCollectionForm == null) {
                        C46471f.m146418a(reader, "createCollectionForm");
                        throw new KotlinNothingValueException();
                    }
                    if (currentPicksCard == null) {
                        C46471f.m146418a(reader, "currentPicksCard");
                        throw new KotlinNothingValueException();
                    }
                    if (dismissButton == null) {
                        C46471f.m146418a(reader, "dismissButton");
                        throw new KotlinNothingValueException();
                    }
                    if (listFromJson3 == null) {
                        C46471f.m146418a(reader, "impressionAnalytics");
                        throw new KotlinNothingValueException();
                    }
                    if (saveButton == null) {
                        C46471f.m146418a(reader, "saveButton");
                        throw new KotlinNothingValueException();
                    }
                    if (strFromJson != null) {
                        return new AffiliatesInitiateAddOrRemoveItemByCollectionsResponse(listFromJson, listFromJson2, createCollectionButton, createCollectionForm, currentPicksCard, dismissButton, listFromJson3, saveButton, strFromJson);
                    }
                    C46471f.m146418a(reader, "title");
                    throw new KotlinNothingValueException();
            }
        }
    }

    @Override // ma.InterfaceC46460a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public void toJson(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, @NotNull AffiliatesInitiateAddOrRemoveItemByCollectionsResponse value) {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        Intrinsics.checkNotNullParameter(value, "value");
        writer.mo193593r0("additionalOptions");
        C46463b.m146337a(C46463b.m146339c(C39961wg.f155330a, true)).toJson(writer, customScalarAdapters, value.m119637a());
        writer.mo193593r0("collectionCards");
        C46463b.m146337a(C46463b.m146339c(C40035yg.f155695a, true)).toJson(writer, customScalarAdapters, value.m119638b());
        writer.mo193593r0("createCollectionButton");
        C46463b.m146339c(C40072zg.f155882a, true).toJson(writer, customScalarAdapters, value.getCreateCollectionButton());
        writer.mo193593r0("createCollectionForm");
        C46463b.m146339c(C39152ah.f151827a, true).toJson(writer, customScalarAdapters, value.getCreateCollectionForm());
        writer.mo193593r0("currentPicksCard");
        C46463b.m146339c(C39189bh.f151964a, true).toJson(writer, customScalarAdapters, value.getCurrentPicksCard());
        writer.mo193593r0("dismissButton");
        C46463b.m146339c(C39225ch.f152127a, true).toJson(writer, customScalarAdapters, value.getDismissButton());
        writer.mo193593r0("impressionAnalytics");
        C46463b.m146337a(C46463b.m146339c(C39262dh.f152286a, true)).toJson(writer, customScalarAdapters, value.m119643g());
        writer.mo193593r0("saveButton");
        C46463b.m146339c(C39298eh.f152419a, true).toJson(writer, customScalarAdapters, value.getSaveButton());
        writer.mo193593r0("title");
        C46463b.f186407a.toJson(writer, customScalarAdapters, value.getTitle());
    }
}
