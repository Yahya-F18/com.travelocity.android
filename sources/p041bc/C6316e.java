package p041bc;

import com.expedia.bookings.utils.Constants;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.IconElement;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.C41062e;
import kotlin.collections.C41063f;
import lc.C43593y;
import ma.AbstractC46511z;
import ma.C46499t;
import ma.C46501u;
import ma.C46503v;
import md0.C48157h7;
import md0.EnumC50053qc;
import md0.bl0;
import md0.ef1;
import md0.th1;
import md0.ye1;
import org.jetbrains.annotations.NotNull;
import se.C68500r7;

/* compiled from: AffiliatesButtonFragmentSelections.kt */
@Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\f\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u0007R\u001a\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u0007R\u001a\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\u0007R\u001d\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b\r\u0010\u0007\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u0011"}, m122960d2 = {"Lbc/e;", "", "<init>", "()V", "", "Lma/z;", "b", "Ljava/util/List;", "__icon", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "__button", "d", "__action", "e", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ljava/util/List;", "__root", "affiliate_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: bc.e */
/* loaded from: classes12.dex */
public final class C6316e {

    /* renamed from: a */
    @NotNull
    public static final C6316e f32911a = new C6316e();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __icon;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __button;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __action;

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __root;

    /* renamed from: f */
    public static final int f32916f;

    static {
        ef1.Companion companion = ef1.INSTANCE;
        List<AbstractC46511z> listM123530q = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("Icon", C41062e.m123518e("Icon")).m146496c(C68500r7.f274445a.m214408a()).m146494a());
        __icon = listM123530q;
        List<AbstractC46511z> listM123530q2 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46499t.a(IconElement.JSON_PROPERTY_ICON, th1.INSTANCE.m158586a()).m146486e(listM123530q).m146484c(), new C46499t.a("primary", companion.m149368a()).m146484c(), new C46499t.a(Constants.HOTEL_FILTER_ACCESSIBILITY, companion.m149368a()).m146484c(), new C46499t.a("disabled", C46503v.m146498b(ye1.INSTANCE.m162790a())).m146484c());
        __button = listM123530q2;
        List<AbstractC46511z> listM123530q3 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("AffiliatesButtonAction", C41063f.m123530q("AffiliatesAddOrRemoveCollectionItemAction", "AffiliatesAddToCollectionAction", "AffiliatesBackAction", "AffiliatesCancelAction", "AffiliatesCloseAction", "AffiliatesCloseToolbarAction", "AffiliatesCollectionDeleteAction", "AffiliatesCollectionEditAction", "AffiliatesCollectionItemDeleteAction", "AffiliatesCollectionItemEditAction", "AffiliatesCollectionVisibilityEditAction", "AffiliatesCopyLinkAction", "AffiliatesCreateCollectionWithItemAction", "AffiliatesCreateLinkAction", "AffiliatesCreateTagSaveAction", "AffiliatesCustomLinkSaveAction", "AffiliatesDeleteAction", "AffiliatesDownloadImageAction", "AffiliatesEditAction", "AffiliatesInwardLinkAction", "AffiliatesLinkAccountAction", "AffiliatesNavigateAction", "AffiliatesOpenCloseToolbarDialogAction", "AffiliatesOpenMapAction", "AffiliatesOpenMenuAction", "AffiliatesOpenNativeSettingsAction", "AffiliatesOpenPartnerDetailsAction", "AffiliatesOpenToolboxAction", "AffiliatesOutwardLinkAction", "AffiliatesSaveAction", "AffiliatesSelectVideoAction", "AffiliatesShareLinkAction", "AffiliatesShowCollectionFormAction", "AffiliatesShowCollectionItemFormAction", "AffiliatesShowConfirmationDialogAction", "AffiliatesShowDialogAction", "AffiliatesShowDownloadImagesGalleryFormAction", "AffiliatesShowHighlightedReviewsInfoAction", "AffiliatesShowInitiateAddOrRemoveCollectionItemAction", "AffiliatesSignInFirstAction", "AffiliatesSubmitAction", "AffiliatesVanityLinkSaveAction", "AffiliatesViewCollectionAction", "AffiliatesViewStatsAction")).m146496c(C43593y.f174559a.m136997a()).m146494a(), new C46501u.a("AffiliatesShowDialogAction", C41062e.m123518e("AffiliatesShowDialogAction")).m146496c(C6319f0.f32925a.m27681a()).m146494a());
        __action = listM123530q3;
        __root = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46499t.a("button", C46503v.m146498b(bl0.INSTANCE.m147853a())).m146486e(listM123530q2).m146484c(), new C46499t.a("iconPlacement", EnumC50053qc.INSTANCE.m156130a()).m146484c(), new C46499t.a("action", C46503v.m146498b(C48157h7.INSTANCE.m150932a())).m146486e(listM123530q3).m146484c());
        f32916f = 8;
    }

    @NotNull
    /* renamed from: a */
    public final List<AbstractC46511z> m27678a() {
        return __root;
    }
}
