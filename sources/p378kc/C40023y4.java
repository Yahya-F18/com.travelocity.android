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
import p378kc.AffiliatesCollectionDetailsSuccessResponse;
import qa.InterfaceC62144f;
import qa.InterfaceC62145g;

/* compiled from: AffiliatesCollectionDetailsSuccessResponseImpl_ResponseAdapter.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, m122960d2 = {"Lkc/y4;", "Lma/a;", "Lkc/x4;", "<init>", "()V", "Lqa/f;", "reader", "Lma/c0;", "customScalarAdapters", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lqa/f;Lma/c0;)Lkc/x4;", "Lqa/g;", "writer", "value", "", "b", "(Lqa/g;Lma/c0;Lkc/x4;)V", "", "", "Ljava/util/List;", "getRESPONSE_NAMES", "()Ljava/util/List;", "RESPONSE_NAMES", "affiliate_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: kc.y4 */
/* loaded from: classes12.dex */
public final class C40023y4 implements InterfaceC46460a<AffiliatesCollectionDetailsSuccessResponse> {

    /* renamed from: a */
    @NotNull
    public static final C40023y4 f155658a = new C40023y4();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<String> RESPONSE_NAMES = C41063f.m123530q("badges", "collectionId", "confirmDeleteDialog", "description", "dismissButton", "editCollectionForm", "footer", "heroImage", "impressionAnalytics", "items", "menu", "menuIconButton", "shareIconButton", "title", "visibilityInterstitial");

    /* renamed from: c */
    public static final int f155660c = 8;

    /* JADX WARN: Failed to find 'out' block for switch in B:4:0x0027. Please report as an issue. */
    @Override // ma.InterfaceC46460a
    @NotNull
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public AffiliatesCollectionDetailsSuccessResponse fromJson(@NotNull InterfaceC62144f reader, @NotNull C46466c0 customScalarAdapters) {
        AffiliatesCollectionDetailsSuccessResponse.VisibilityInterstitial visibilityInterstitial;
        String str;
        List list;
        List list2;
        Intrinsics.checkNotNullParameter(reader, "reader");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        List listFromJson = null;
        String strFromJson = null;
        AffiliatesCollectionDetailsSuccessResponse.ConfirmDeleteDialog confirmDeleteDialog = null;
        List listFromJson2 = null;
        AffiliatesCollectionDetailsSuccessResponse.DismissButton dismissButton = null;
        AffiliatesCollectionDetailsSuccessResponse.EditCollectionForm editCollectionForm = null;
        AffiliatesCollectionDetailsSuccessResponse.Footer footer = null;
        AffiliatesCollectionDetailsSuccessResponse.HeroImage heroImage = null;
        List listFromJson3 = null;
        List listFromJson4 = null;
        AffiliatesCollectionDetailsSuccessResponse.Menu menu = null;
        AffiliatesCollectionDetailsSuccessResponse.MenuIconButton menuIconButton = null;
        AffiliatesCollectionDetailsSuccessResponse.ShareIconButton shareIconButton = null;
        String strFromJson2 = null;
        AffiliatesCollectionDetailsSuccessResponse.VisibilityInterstitial visibilityInterstitial2 = null;
        while (true) {
            switch (reader.selectName(RESPONSE_NAMES)) {
                case 0:
                    listFromJson = C46463b.m146337a(C46463b.m146339c(C40060z4.f155837a, true)).fromJson(reader, customScalarAdapters);
                    strFromJson = strFromJson;
                case 1:
                    visibilityInterstitial = visibilityInterstitial2;
                    strFromJson = C46463b.f186407a.fromJson(reader, customScalarAdapters);
                    visibilityInterstitial2 = visibilityInterstitial;
                case 2:
                    str = strFromJson;
                    visibilityInterstitial = visibilityInterstitial2;
                    list = listFromJson;
                    confirmDeleteDialog = (AffiliatesCollectionDetailsSuccessResponse.ConfirmDeleteDialog) C46463b.m146338b(C46463b.m146339c(C39140a5.f151779a, true)).fromJson(reader, customScalarAdapters);
                    listFromJson = list;
                    strFromJson = str;
                    visibilityInterstitial2 = visibilityInterstitial;
                case 3:
                    str = strFromJson;
                    visibilityInterstitial = visibilityInterstitial2;
                    list = listFromJson;
                    listFromJson2 = C46463b.m146337a(C46463b.m146339c(C39177b5.f151913a, true)).fromJson(reader, customScalarAdapters);
                    listFromJson = list;
                    strFromJson = str;
                    visibilityInterstitial2 = visibilityInterstitial;
                case 4:
                    str = strFromJson;
                    visibilityInterstitial = visibilityInterstitial2;
                    list = listFromJson;
                    dismissButton = (AffiliatesCollectionDetailsSuccessResponse.DismissButton) C46463b.m146339c(C39213c5.f152073a, true).fromJson(reader, customScalarAdapters);
                    listFromJson = list;
                    strFromJson = str;
                    visibilityInterstitial2 = visibilityInterstitial;
                case 5:
                    str = strFromJson;
                    visibilityInterstitial = visibilityInterstitial2;
                    list = listFromJson;
                    editCollectionForm = (AffiliatesCollectionDetailsSuccessResponse.EditCollectionForm) C46463b.m146338b(C46463b.m146339c(C39250d5.f152240a, true)).fromJson(reader, customScalarAdapters);
                    listFromJson = list;
                    strFromJson = str;
                    visibilityInterstitial2 = visibilityInterstitial;
                case 6:
                    str = strFromJson;
                    visibilityInterstitial = visibilityInterstitial2;
                    list = listFromJson;
                    footer = (AffiliatesCollectionDetailsSuccessResponse.Footer) C46463b.m146338b(C46463b.m146340d(C39286e5.f152379a, false, 1, null)).fromJson(reader, customScalarAdapters);
                    listFromJson = list;
                    strFromJson = str;
                    visibilityInterstitial2 = visibilityInterstitial;
                case 7:
                    visibilityInterstitial = visibilityInterstitial2;
                    list2 = listFromJson;
                    heroImage = (AffiliatesCollectionDetailsSuccessResponse.HeroImage) C46463b.m146338b(C46463b.m146339c(C39323f5.f152511a, true)).fromJson(reader, customScalarAdapters);
                    listFromJson = list2;
                    visibilityInterstitial2 = visibilityInterstitial;
                case 8:
                    visibilityInterstitial = visibilityInterstitial2;
                    list2 = listFromJson;
                    listFromJson3 = C46463b.m146337a(C46463b.m146339c(C39360g5.f152656a, true)).fromJson(reader, customScalarAdapters);
                    listFromJson = list2;
                    visibilityInterstitial2 = visibilityInterstitial;
                case 9:
                    visibilityInterstitial = visibilityInterstitial2;
                    list2 = listFromJson;
                    listFromJson4 = C46463b.m146337a(C46463b.m146339c(C39397h5.f152856a, true)).fromJson(reader, customScalarAdapters);
                    listFromJson = list2;
                    visibilityInterstitial2 = visibilityInterstitial;
                case 10:
                    visibilityInterstitial = visibilityInterstitial2;
                    list2 = listFromJson;
                    menu = (AffiliatesCollectionDetailsSuccessResponse.Menu) C46463b.m146339c(C39434i5.f152998a, true).fromJson(reader, customScalarAdapters);
                    listFromJson = list2;
                    visibilityInterstitial2 = visibilityInterstitial;
                case 11:
                    visibilityInterstitial = visibilityInterstitial2;
                    list2 = listFromJson;
                    menuIconButton = (AffiliatesCollectionDetailsSuccessResponse.MenuIconButton) C46463b.m146338b(C46463b.m146339c(C39469j5.f153210a, true)).fromJson(reader, customScalarAdapters);
                    listFromJson = list2;
                    visibilityInterstitial2 = visibilityInterstitial;
                case 12:
                    visibilityInterstitial = visibilityInterstitial2;
                    list2 = listFromJson;
                    shareIconButton = (AffiliatesCollectionDetailsSuccessResponse.ShareIconButton) C46463b.m146338b(C46463b.m146339c(C39543l5.f153477a, true)).fromJson(reader, customScalarAdapters);
                    listFromJson = list2;
                    visibilityInterstitial2 = visibilityInterstitial;
                case 13:
                    visibilityInterstitial = visibilityInterstitial2;
                    strFromJson2 = C46463b.f186407a.fromJson(reader, customScalarAdapters);
                    visibilityInterstitial2 = visibilityInterstitial;
                case 14:
                    listFromJson = listFromJson;
                    strFromJson = strFromJson;
                    visibilityInterstitial2 = (AffiliatesCollectionDetailsSuccessResponse.VisibilityInterstitial) C46463b.m146338b(C46463b.m146340d(C39617n5.f153824a, false, 1, null)).fromJson(reader, customScalarAdapters);
            }
            if (listFromJson == null) {
                C46471f.m146418a(reader, "badges");
                throw new KotlinNothingValueException();
            }
            if (strFromJson == null) {
                C46471f.m146418a(reader, "collectionId");
                throw new KotlinNothingValueException();
            }
            if (listFromJson2 == null) {
                C46471f.m146418a(reader, "description");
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
            if (listFromJson4 == null) {
                C46471f.m146418a(reader, "items");
                throw new KotlinNothingValueException();
            }
            if (menu == null) {
                C46471f.m146418a(reader, "menu");
                throw new KotlinNothingValueException();
            }
            if (strFromJson2 != null) {
                return new AffiliatesCollectionDetailsSuccessResponse(listFromJson, strFromJson, confirmDeleteDialog, listFromJson2, dismissButton, editCollectionForm, footer, heroImage, listFromJson3, listFromJson4, menu, menuIconButton, shareIconButton, strFromJson2, visibilityInterstitial2);
            }
            C46471f.m146418a(reader, "title");
            throw new KotlinNothingValueException();
        }
    }

    @Override // ma.InterfaceC46460a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public void toJson(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, @NotNull AffiliatesCollectionDetailsSuccessResponse value) {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        Intrinsics.checkNotNullParameter(value, "value");
        writer.mo193593r0("badges");
        C46463b.m146337a(C46463b.m146339c(C40060z4.f155837a, true)).toJson(writer, customScalarAdapters, value.m119929a());
        writer.mo193593r0("collectionId");
        InterfaceC46460a<String> interfaceC46460a = C46463b.f186407a;
        interfaceC46460a.toJson(writer, customScalarAdapters, value.getCollectionId());
        writer.mo193593r0("confirmDeleteDialog");
        C46463b.m146338b(C46463b.m146339c(C39140a5.f151779a, true)).toJson(writer, customScalarAdapters, value.getConfirmDeleteDialog());
        writer.mo193593r0("description");
        C46463b.m146337a(C46463b.m146339c(C39177b5.f151913a, true)).toJson(writer, customScalarAdapters, value.m119932d());
        writer.mo193593r0("dismissButton");
        C46463b.m146339c(C39213c5.f152073a, true).toJson(writer, customScalarAdapters, value.getDismissButton());
        writer.mo193593r0("editCollectionForm");
        C46463b.m146338b(C46463b.m146339c(C39250d5.f152240a, true)).toJson(writer, customScalarAdapters, value.getEditCollectionForm());
        writer.mo193593r0("footer");
        C46463b.m146338b(C46463b.m146340d(C39286e5.f152379a, false, 1, null)).toJson(writer, customScalarAdapters, value.getFooter());
        writer.mo193593r0("heroImage");
        C46463b.m146338b(C46463b.m146339c(C39323f5.f152511a, true)).toJson(writer, customScalarAdapters, value.getHeroImage());
        writer.mo193593r0("impressionAnalytics");
        C46463b.m146337a(C46463b.m146339c(C39360g5.f152656a, true)).toJson(writer, customScalarAdapters, value.m119937i());
        writer.mo193593r0("items");
        C46463b.m146337a(C46463b.m146339c(C39397h5.f152856a, true)).toJson(writer, customScalarAdapters, value.m119938j());
        writer.mo193593r0("menu");
        C46463b.m146339c(C39434i5.f152998a, true).toJson(writer, customScalarAdapters, value.getMenu());
        writer.mo193593r0("menuIconButton");
        C46463b.m146338b(C46463b.m146339c(C39469j5.f153210a, true)).toJson(writer, customScalarAdapters, value.getMenuIconButton());
        writer.mo193593r0("shareIconButton");
        C46463b.m146338b(C46463b.m146339c(C39543l5.f153477a, true)).toJson(writer, customScalarAdapters, value.getShareIconButton());
        writer.mo193593r0("title");
        interfaceC46460a.toJson(writer, customScalarAdapters, value.getTitle());
        writer.mo193593r0("visibilityInterstitial");
        C46463b.m146338b(C46463b.m146340d(C39617n5.f153824a, false, 1, null)).toJson(writer, customScalarAdapters, value.getVisibilityInterstitial());
    }
}
