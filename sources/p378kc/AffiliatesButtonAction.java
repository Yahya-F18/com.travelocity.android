package p378kc;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import io.ably.lib.transport.Defaults;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import ma.InterfaceC46486m0;
import org.jetbrains.annotations.NotNull;

/* compiled from: AffiliatesButtonAction.kt */
@Metadata(m122959d1 = {"\u0000æ\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\bh\b\u0087\b\u0018\u00002\u00020\u0001BÏ\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\n\u0012\b\u0010\r\u001a\u0004\u0018\u00010\f\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\u000e\u0012\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010\u0012\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012\u0012\b\u0010\u0015\u001a\u0004\u0018\u00010\u0014\u0012\b\u0010\u0017\u001a\u0004\u0018\u00010\u0016\u0012\b\u0010\u0019\u001a\u0004\u0018\u00010\u0018\u0012\b\u0010\u001b\u001a\u0004\u0018\u00010\u001a\u0012\b\u0010\u001d\u001a\u0004\u0018\u00010\u001c\u0012\b\u0010\u001f\u001a\u0004\u0018\u00010\u001e\u0012\b\u0010!\u001a\u0004\u0018\u00010 \u0012\b\u0010#\u001a\u0004\u0018\u00010\"\u0012\b\u0010%\u001a\u0004\u0018\u00010$\u0012\b\u0010'\u001a\u0004\u0018\u00010&\u0012\b\u0010)\u001a\u0004\u0018\u00010(\u0012\b\u0010+\u001a\u0004\u0018\u00010*\u0012\b\u0010-\u001a\u0004\u0018\u00010,\u0012\b\u0010/\u001a\u0004\u0018\u00010.\u0012\b\u00101\u001a\u0004\u0018\u000100\u0012\b\u00103\u001a\u0004\u0018\u000102\u0012\b\u00105\u001a\u0004\u0018\u000104\u0012\b\u00107\u001a\u0004\u0018\u000106\u0012\b\u00109\u001a\u0004\u0018\u000108\u0012\b\u0010;\u001a\u0004\u0018\u00010:\u0012\b\u0010=\u001a\u0004\u0018\u00010<\u0012\b\u0010?\u001a\u0004\u0018\u00010>\u0012\b\u0010A\u001a\u0004\u0018\u00010@\u0012\b\u0010C\u001a\u0004\u0018\u00010B¢\u0006\u0004\bD\u0010EJ\u0010\u0010F\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\bF\u0010GJ\u0010\u0010I\u001a\u00020HHÖ\u0001¢\u0006\u0004\bI\u0010JJ\u001a\u0010N\u001a\u00020M2\b\u0010L\u001a\u0004\u0018\u00010KHÖ\u0003¢\u0006\u0004\bN\u0010OR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\bP\u0010Q\u001a\u0004\bR\u0010GR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\bS\u0010T\u001a\u0004\bU\u0010VR\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\bW\u0010X\u001a\u0004\bP\u0010YR\u0019\u0010\t\u001a\u0004\u0018\u00010\b8\u0006¢\u0006\f\n\u0004\bZ\u0010[\u001a\u0004\bS\u0010\\R\u0019\u0010\u000b\u001a\u0004\u0018\u00010\n8\u0006¢\u0006\f\n\u0004\b]\u0010^\u001a\u0004\bW\u0010_R\u0019\u0010\r\u001a\u0004\u0018\u00010\f8\u0006¢\u0006\f\n\u0004\b`\u0010a\u001a\u0004\bb\u0010cR\u0019\u0010\u000f\u001a\u0004\u0018\u00010\u000e8\u0006¢\u0006\f\n\u0004\bd\u0010e\u001a\u0004\bf\u0010gR\u0019\u0010\u0011\u001a\u0004\u0018\u00010\u00108\u0006¢\u0006\f\n\u0004\bh\u0010i\u001a\u0004\bj\u0010kR\u0019\u0010\u0013\u001a\u0004\u0018\u00010\u00128\u0006¢\u0006\f\n\u0004\bb\u0010l\u001a\u0004\bm\u0010nR\u0019\u0010\u0015\u001a\u0004\u0018\u00010\u00148\u0006¢\u0006\f\n\u0004\bo\u0010p\u001a\u0004\bq\u0010rR\u0019\u0010\u0017\u001a\u0004\u0018\u00010\u00168\u0006¢\u0006\f\n\u0004\bf\u0010s\u001a\u0004\bt\u0010uR\u0019\u0010\u0019\u001a\u0004\u0018\u00010\u00188\u0006¢\u0006\f\n\u0004\bj\u0010v\u001a\u0004\bw\u0010xR\u0019\u0010\u001b\u001a\u0004\u0018\u00010\u001a8\u0006¢\u0006\f\n\u0004\bm\u0010y\u001a\u0004\bz\u0010{R\u0019\u0010\u001d\u001a\u0004\u0018\u00010\u001c8\u0006¢\u0006\f\n\u0004\bq\u0010|\u001a\u0004\b}\u0010~R\u001b\u0010\u001f\u001a\u0004\u0018\u00010\u001e8\u0006¢\u0006\u000e\n\u0004\bt\u0010\u007f\u001a\u0006\b\u0080\u0001\u0010\u0081\u0001R\u001c\u0010!\u001a\u0004\u0018\u00010 8\u0006¢\u0006\u000f\n\u0005\bw\u0010\u0082\u0001\u001a\u0006\b\u0083\u0001\u0010\u0084\u0001R\u001d\u0010#\u001a\u0004\u0018\u00010\"8\u0006¢\u0006\u0010\n\u0006\b\u0085\u0001\u0010\u0086\u0001\u001a\u0006\b\u0087\u0001\u0010\u0088\u0001R\u001c\u0010%\u001a\u0004\u0018\u00010$8\u0006¢\u0006\u000f\n\u0005\bz\u0010\u0089\u0001\u001a\u0006\b\u008a\u0001\u0010\u008b\u0001R\u001c\u0010'\u001a\u0004\u0018\u00010&8\u0006¢\u0006\u000f\n\u0005\b}\u0010\u008c\u0001\u001a\u0006\b\u008d\u0001\u0010\u008e\u0001R\u001d\u0010)\u001a\u0004\u0018\u00010(8\u0006¢\u0006\u0010\n\u0006\b\u008f\u0001\u0010\u0090\u0001\u001a\u0006\b\u0091\u0001\u0010\u0092\u0001R\u001d\u0010+\u001a\u0004\u0018\u00010*8\u0006¢\u0006\u0010\n\u0006\b\u0091\u0001\u0010\u0093\u0001\u001a\u0006\b\u0094\u0001\u0010\u0095\u0001R\u001c\u0010-\u001a\u0004\u0018\u00010,8\u0006¢\u0006\u000f\n\u0006\b\u0096\u0001\u0010\u0097\u0001\u001a\u0005\b`\u0010\u0098\u0001R\u001c\u0010/\u001a\u0004\u0018\u00010.8\u0006¢\u0006\u000f\n\u0006\b\u0099\u0001\u0010\u009a\u0001\u001a\u0005\b]\u0010\u009b\u0001R\u001c\u00101\u001a\u0004\u0018\u0001008\u0006¢\u0006\u000f\n\u0006\b\u0080\u0001\u0010\u009c\u0001\u001a\u0005\bd\u0010\u009d\u0001R\u001d\u00103\u001a\u0004\u0018\u0001028\u0006¢\u0006\u0010\n\u0006\b\u0083\u0001\u0010\u009e\u0001\u001a\u0006\b\u0099\u0001\u0010\u009f\u0001R\u001d\u00105\u001a\u0004\u0018\u0001048\u0006¢\u0006\u0010\n\u0006\b \u0001\u0010¡\u0001\u001a\u0006\b¢\u0001\u0010£\u0001R\u001c\u00107\u001a\u0004\u0018\u0001068\u0006¢\u0006\u000f\n\u0006\b\u0087\u0001\u0010¤\u0001\u001a\u0005\bo\u0010¥\u0001R\u001c\u00109\u001a\u0004\u0018\u0001088\u0006¢\u0006\u000f\n\u0006\b\u008a\u0001\u0010¦\u0001\u001a\u0005\bh\u0010§\u0001R\u001d\u0010;\u001a\u0004\u0018\u00010:8\u0006¢\u0006\u0010\n\u0006\b\u008d\u0001\u0010¨\u0001\u001a\u0006\b \u0001\u0010©\u0001R\u001b\u0010=\u001a\u0004\u0018\u00010<8\u0006¢\u0006\u000e\n\u0005\bR\u0010ª\u0001\u001a\u0005\bZ\u0010«\u0001R\u001d\u0010?\u001a\u0004\u0018\u00010>8\u0006¢\u0006\u0010\n\u0006\b¬\u0001\u0010\u00ad\u0001\u001a\u0006\b\u0096\u0001\u0010®\u0001R\u001d\u0010A\u001a\u0004\u0018\u00010@8\u0006¢\u0006\u0010\n\u0006\b¯\u0001\u0010°\u0001\u001a\u0006\b\u008f\u0001\u0010±\u0001R\u001d\u0010C\u001a\u0004\u0018\u00010B8\u0006¢\u0006\u0010\n\u0006\b²\u0001\u0010³\u0001\u001a\u0006\b\u0085\u0001\u0010´\u0001¨\u0006µ\u0001"}, m122960d2 = {"Lkc/d3;", "Lma/m0;", "", "__typename", "Lkc/w2;", "affiliatesBackAction", "Lkc/i3;", "affiliatesCancelAction", "Lkc/c4;", "affiliatesCloseAction", "Lkc/f4;", "affiliatesCloseToolbarAction", "Lkc/s7;", "affiliatesCopyLinkAction", "Lkc/e9;", "affiliatesCreateLinkAction", "Lkc/s9;", "affiliatesCreateTagSaveAction", "Lkc/ya;", "affiliatesDownloadImageAction", "Lkc/sh;", "affiliatesLinkAccountAction", "Lkc/fj;", "affiliatesNavigateAction", "Lkc/qj;", "affiliatesOpenCloseToolbarDialogAction", "Lkc/fk;", "affiliatesOpenPartnerDetailsAction", "Lkc/ik;", "affiliatesOpenToolboxAction", "Lkc/wn;", "affiliatesShowDownloadImagesGalleryFormAction", "Lkc/zn;", "affiliatesShowHighlightedReviewsInfoAction", "Lkc/ko;", "affiliatesSignInFirstAction", "Lkc/tu;", "affiliatesVanityLinkSaveAction", "Lkc/gx;", "affiliatesViewStatsAction", "Lkc/mm;", "affiliatesShareLinkAction", "Lkc/g0;", "affiliateSaveAction", "Lkc/u5;", "affiliatesCollectionItemDeleteAction", "Lkc/q5;", "affiliatesCollectionEditAction", "Lkc/x5;", "affiliatesCollectionItemEditAction", "Lkc/an;", "affiliatesShowCollectionItemFormAction", "Lkc/c2;", "affiliatesAddOrRemoveCollectionItemAction", "Lkc/i8;", "affiliatesCreateCollectionWithItemAction", "Lkc/t6;", "affiliatesCollectionVisibilityEditAction", "Lkc/co;", "affiliatesShowInitiateAddOrRemoveCollectionItemAction", "Lkc/q4;", "affiliatesCollectionDeleteAction", "Lkc/xm;", "affiliatesShowCollectionFormAction", "Lkc/dm;", "affiliatesSaveAction", "Lkc/zj;", "affiliatesOpenMenuAction", "<init>", "(Ljava/lang/String;Lkc/w2;Lkc/i3;Lkc/c4;Lkc/f4;Lkc/s7;Lkc/e9;Lkc/s9;Lkc/ya;Lkc/sh;Lkc/fj;Lkc/qj;Lkc/fk;Lkc/ik;Lkc/wn;Lkc/zn;Lkc/ko;Lkc/tu;Lkc/gx;Lkc/mm;Lkc/g0;Lkc/u5;Lkc/q5;Lkc/x5;Lkc/an;Lkc/c2;Lkc/i8;Lkc/t6;Lkc/co;Lkc/q4;Lkc/xm;Lkc/dm;Lkc/zj;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "d", "Ljava/lang/String;", "G", "e", "Lkc/w2;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()Lkc/w2;", PhoneLaunchActivity.TAG, "Lkc/i3;", "()Lkc/i3;", "g", "Lkc/c4;", "()Lkc/c4;", "h", "Lkc/f4;", "()Lkc/f4;", "i", "Lkc/s7;", "l", "()Lkc/s7;", "j", "Lkc/e9;", "n", "()Lkc/e9;", "k", "Lkc/s9;", "o", "()Lkc/s9;", "Lkc/ya;", "p", "()Lkc/ya;", "m", "Lkc/sh;", "q", "()Lkc/sh;", "Lkc/fj;", "r", "()Lkc/fj;", "Lkc/qj;", "s", "()Lkc/qj;", "Lkc/fk;", "u", "()Lkc/fk;", "Lkc/ik;", Defaults.ABLY_VERSION_PARAM, "()Lkc/ik;", "Lkc/wn;", "A", "()Lkc/wn;", "Lkc/zn;", "B", "()Lkc/zn;", "t", "Lkc/ko;", "D", "()Lkc/ko;", "Lkc/tu;", "E", "()Lkc/tu;", "Lkc/gx;", "F", "()Lkc/gx;", "w", "Lkc/mm;", "x", "()Lkc/mm;", "Lkc/g0;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Lkc/g0;", "y", "Lkc/u5;", "()Lkc/u5;", "z", "Lkc/q5;", "()Lkc/q5;", "Lkc/x5;", "()Lkc/x5;", "Lkc/an;", "()Lkc/an;", "C", "Lkc/c2;", "b", "()Lkc/c2;", "Lkc/i8;", "()Lkc/i8;", "Lkc/t6;", "()Lkc/t6;", "Lkc/co;", "()Lkc/co;", "Lkc/q4;", "()Lkc/q4;", "H", "Lkc/xm;", "()Lkc/xm;", "I", "Lkc/dm;", "()Lkc/dm;", "J", "Lkc/zj;", "()Lkc/zj;", "affiliate_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: kc.d3, reason: from toString */
/* loaded from: classes12.dex */
public final /* data */ class AffiliatesButtonAction implements InterfaceC46486m0 {

    /* renamed from: A, reason: from kotlin metadata and from toString */
    public final AffiliatesCollectionItemEditAction affiliatesCollectionItemEditAction;

    /* renamed from: B, reason: from kotlin metadata and from toString */
    public final AffiliatesShowCollectionItemFormAction affiliatesShowCollectionItemFormAction;

    /* renamed from: C, reason: from kotlin metadata and from toString */
    public final AffiliatesAddOrRemoveCollectionItemAction affiliatesAddOrRemoveCollectionItemAction;

    /* renamed from: D, reason: from kotlin metadata and from toString */
    public final AffiliatesCreateCollectionWithItemAction affiliatesCreateCollectionWithItemAction;

    /* renamed from: E, reason: from kotlin metadata and from toString */
    public final AffiliatesCollectionVisibilityEditAction affiliatesCollectionVisibilityEditAction;

    /* renamed from: F, reason: from kotlin metadata and from toString */
    public final AffiliatesShowInitiateAddOrRemoveCollectionItemAction affiliatesShowInitiateAddOrRemoveCollectionItemAction;

    /* renamed from: G, reason: from kotlin metadata and from toString */
    public final AffiliatesCollectionDeleteAction affiliatesCollectionDeleteAction;

    /* renamed from: H, reason: from kotlin metadata and from toString */
    public final AffiliatesShowCollectionFormAction affiliatesShowCollectionFormAction;

    /* renamed from: I, reason: from kotlin metadata and from toString */
    public final AffiliatesSaveAction affiliatesSaveAction;

    /* renamed from: J, reason: from kotlin metadata and from toString */
    public final AffiliatesOpenMenuAction affiliatesOpenMenuAction;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    @NotNull
    public final String __typename;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    public final AffiliatesBackAction affiliatesBackAction;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    public final AffiliatesCancelAction affiliatesCancelAction;

    /* renamed from: g, reason: from kotlin metadata and from toString */
    public final AffiliatesCloseAction affiliatesCloseAction;

    /* renamed from: h, reason: from kotlin metadata and from toString */
    public final AffiliatesCloseToolbarAction affiliatesCloseToolbarAction;

    /* renamed from: i, reason: from kotlin metadata and from toString */
    public final AffiliatesCopyLinkAction affiliatesCopyLinkAction;

    /* renamed from: j, reason: from kotlin metadata and from toString */
    public final AffiliatesCreateLinkAction affiliatesCreateLinkAction;

    /* renamed from: k, reason: from kotlin metadata and from toString */
    public final AffiliatesCreateTagSaveAction affiliatesCreateTagSaveAction;

    /* renamed from: l, reason: from kotlin metadata and from toString */
    public final AffiliatesDownloadImageAction affiliatesDownloadImageAction;

    /* renamed from: m, reason: from kotlin metadata and from toString */
    public final AffiliatesLinkAccountAction affiliatesLinkAccountAction;

    /* renamed from: n, reason: from kotlin metadata and from toString */
    public final AffiliatesNavigateAction affiliatesNavigateAction;

    /* renamed from: o, reason: from kotlin metadata and from toString */
    public final AffiliatesOpenCloseToolbarDialogAction affiliatesOpenCloseToolbarDialogAction;

    /* renamed from: p, reason: from kotlin metadata and from toString */
    public final AffiliatesOpenPartnerDetailsAction affiliatesOpenPartnerDetailsAction;

    /* renamed from: q, reason: from kotlin metadata and from toString */
    public final AffiliatesOpenToolboxAction affiliatesOpenToolboxAction;

    /* renamed from: r, reason: from kotlin metadata and from toString */
    public final AffiliatesShowDownloadImagesGalleryFormAction affiliatesShowDownloadImagesGalleryFormAction;

    /* renamed from: s, reason: from kotlin metadata and from toString */
    public final AffiliatesShowHighlightedReviewsInfoAction affiliatesShowHighlightedReviewsInfoAction;

    /* renamed from: t, reason: from kotlin metadata and from toString */
    public final AffiliatesSignInFirstAction affiliatesSignInFirstAction;

    /* renamed from: u, reason: from kotlin metadata and from toString */
    public final AffiliatesVanityLinkSaveAction affiliatesVanityLinkSaveAction;

    /* renamed from: v, reason: from kotlin metadata and from toString */
    public final AffiliatesViewStatsAction affiliatesViewStatsAction;

    /* renamed from: w, reason: from kotlin metadata and from toString */
    public final AffiliatesShareLinkAction affiliatesShareLinkAction;

    /* renamed from: x, reason: from kotlin metadata and from toString */
    public final AffiliateSaveAction affiliateSaveAction;

    /* renamed from: y, reason: from kotlin metadata and from toString */
    public final AffiliatesCollectionItemDeleteAction affiliatesCollectionItemDeleteAction;

    /* renamed from: z, reason: from kotlin metadata and from toString */
    public final AffiliatesCollectionEditAction affiliatesCollectionEditAction;

    public AffiliatesButtonAction(@NotNull String __typename, AffiliatesBackAction c39947w2, AffiliatesCancelAction c39432i3, AffiliatesCloseAction c39212c4, AffiliatesCloseToolbarAction c39322f4, AffiliatesCopyLinkAction c39804s7, AffiliatesCreateLinkAction c39290e9, AffiliatesCreateTagSaveAction c39806s9, AffiliatesDownloadImageAction c40029ya, AffiliatesLinkAccountAction c39814sh, AffiliatesNavigateAction c39337fj, AffiliatesOpenCloseToolbarDialogAction c39742qj, AffiliatesOpenPartnerDetailsAction c39338fk, AffiliatesOpenToolboxAction affiliatesOpenToolboxAction, AffiliatesShowDownloadImagesGalleryFormAction c39968wn, AffiliatesShowHighlightedReviewsInfoAction c40079zn, AffiliatesSignInFirstAction c39525ko, AffiliatesVanityLinkSaveAction c39864tu, AffiliatesViewStatsAction c39388gx, AffiliatesShareLinkAction c39597mm, AffiliateSaveAction affiliateSaveAction, AffiliatesCollectionItemDeleteAction affiliatesCollectionItemDeleteAction, AffiliatesCollectionEditAction affiliatesCollectionEditAction, AffiliatesCollectionItemEditAction affiliatesCollectionItemEditAction, AffiliatesShowCollectionItemFormAction c39158an, AffiliatesAddOrRemoveCollectionItemAction c39210c2, AffiliatesCreateCollectionWithItemAction c39437i8, AffiliatesCollectionVisibilityEditAction affiliatesCollectionVisibilityEditAction, AffiliatesShowInitiateAddOrRemoveCollectionItemAction c39232co, AffiliatesCollectionDeleteAction affiliatesCollectionDeleteAction, AffiliatesShowCollectionFormAction affiliatesShowCollectionFormAction, AffiliatesSaveAction affiliatesSaveAction, AffiliatesOpenMenuAction affiliatesOpenMenuAction) {
        Intrinsics.checkNotNullParameter(__typename, "__typename");
        this.__typename = __typename;
        this.affiliatesBackAction = c39947w2;
        this.affiliatesCancelAction = c39432i3;
        this.affiliatesCloseAction = c39212c4;
        this.affiliatesCloseToolbarAction = c39322f4;
        this.affiliatesCopyLinkAction = c39804s7;
        this.affiliatesCreateLinkAction = c39290e9;
        this.affiliatesCreateTagSaveAction = c39806s9;
        this.affiliatesDownloadImageAction = c40029ya;
        this.affiliatesLinkAccountAction = c39814sh;
        this.affiliatesNavigateAction = c39337fj;
        this.affiliatesOpenCloseToolbarDialogAction = c39742qj;
        this.affiliatesOpenPartnerDetailsAction = c39338fk;
        this.affiliatesOpenToolboxAction = affiliatesOpenToolboxAction;
        this.affiliatesShowDownloadImagesGalleryFormAction = c39968wn;
        this.affiliatesShowHighlightedReviewsInfoAction = c40079zn;
        this.affiliatesSignInFirstAction = c39525ko;
        this.affiliatesVanityLinkSaveAction = c39864tu;
        this.affiliatesViewStatsAction = c39388gx;
        this.affiliatesShareLinkAction = c39597mm;
        this.affiliateSaveAction = affiliateSaveAction;
        this.affiliatesCollectionItemDeleteAction = affiliatesCollectionItemDeleteAction;
        this.affiliatesCollectionEditAction = affiliatesCollectionEditAction;
        this.affiliatesCollectionItemEditAction = affiliatesCollectionItemEditAction;
        this.affiliatesShowCollectionItemFormAction = c39158an;
        this.affiliatesAddOrRemoveCollectionItemAction = c39210c2;
        this.affiliatesCreateCollectionWithItemAction = c39437i8;
        this.affiliatesCollectionVisibilityEditAction = affiliatesCollectionVisibilityEditAction;
        this.affiliatesShowInitiateAddOrRemoveCollectionItemAction = c39232co;
        this.affiliatesCollectionDeleteAction = affiliatesCollectionDeleteAction;
        this.affiliatesShowCollectionFormAction = affiliatesShowCollectionFormAction;
        this.affiliatesSaveAction = affiliatesSaveAction;
        this.affiliatesOpenMenuAction = affiliatesOpenMenuAction;
    }

    /* renamed from: A, reason: from getter */
    public final AffiliatesShowDownloadImagesGalleryFormAction getAffiliatesShowDownloadImagesGalleryFormAction() {
        return this.affiliatesShowDownloadImagesGalleryFormAction;
    }

    /* renamed from: B, reason: from getter */
    public final AffiliatesShowHighlightedReviewsInfoAction getAffiliatesShowHighlightedReviewsInfoAction() {
        return this.affiliatesShowHighlightedReviewsInfoAction;
    }

    /* renamed from: C, reason: from getter */
    public final AffiliatesShowInitiateAddOrRemoveCollectionItemAction getAffiliatesShowInitiateAddOrRemoveCollectionItemAction() {
        return this.affiliatesShowInitiateAddOrRemoveCollectionItemAction;
    }

    /* renamed from: D, reason: from getter */
    public final AffiliatesSignInFirstAction getAffiliatesSignInFirstAction() {
        return this.affiliatesSignInFirstAction;
    }

    /* renamed from: E, reason: from getter */
    public final AffiliatesVanityLinkSaveAction getAffiliatesVanityLinkSaveAction() {
        return this.affiliatesVanityLinkSaveAction;
    }

    /* renamed from: F, reason: from getter */
    public final AffiliatesViewStatsAction getAffiliatesViewStatsAction() {
        return this.affiliatesViewStatsAction;
    }

    @NotNull
    /* renamed from: G, reason: from getter */
    public final String get__typename() {
        return this.__typename;
    }

    /* renamed from: a, reason: from getter */
    public final AffiliateSaveAction getAffiliateSaveAction() {
        return this.affiliateSaveAction;
    }

    /* renamed from: b, reason: from getter */
    public final AffiliatesAddOrRemoveCollectionItemAction getAffiliatesAddOrRemoveCollectionItemAction() {
        return this.affiliatesAddOrRemoveCollectionItemAction;
    }

    /* renamed from: c, reason: from getter */
    public final AffiliatesBackAction getAffiliatesBackAction() {
        return this.affiliatesBackAction;
    }

    /* renamed from: d, reason: from getter */
    public final AffiliatesCancelAction getAffiliatesCancelAction() {
        return this.affiliatesCancelAction;
    }

    /* renamed from: e, reason: from getter */
    public final AffiliatesCloseAction getAffiliatesCloseAction() {
        return this.affiliatesCloseAction;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof AffiliatesButtonAction)) {
            return false;
        }
        AffiliatesButtonAction affiliatesButtonAction = (AffiliatesButtonAction) other;
        return Intrinsics.m123810e(this.__typename, affiliatesButtonAction.__typename) && Intrinsics.m123810e(this.affiliatesBackAction, affiliatesButtonAction.affiliatesBackAction) && Intrinsics.m123810e(this.affiliatesCancelAction, affiliatesButtonAction.affiliatesCancelAction) && Intrinsics.m123810e(this.affiliatesCloseAction, affiliatesButtonAction.affiliatesCloseAction) && Intrinsics.m123810e(this.affiliatesCloseToolbarAction, affiliatesButtonAction.affiliatesCloseToolbarAction) && Intrinsics.m123810e(this.affiliatesCopyLinkAction, affiliatesButtonAction.affiliatesCopyLinkAction) && Intrinsics.m123810e(this.affiliatesCreateLinkAction, affiliatesButtonAction.affiliatesCreateLinkAction) && Intrinsics.m123810e(this.affiliatesCreateTagSaveAction, affiliatesButtonAction.affiliatesCreateTagSaveAction) && Intrinsics.m123810e(this.affiliatesDownloadImageAction, affiliatesButtonAction.affiliatesDownloadImageAction) && Intrinsics.m123810e(this.affiliatesLinkAccountAction, affiliatesButtonAction.affiliatesLinkAccountAction) && Intrinsics.m123810e(this.affiliatesNavigateAction, affiliatesButtonAction.affiliatesNavigateAction) && Intrinsics.m123810e(this.affiliatesOpenCloseToolbarDialogAction, affiliatesButtonAction.affiliatesOpenCloseToolbarDialogAction) && Intrinsics.m123810e(this.affiliatesOpenPartnerDetailsAction, affiliatesButtonAction.affiliatesOpenPartnerDetailsAction) && Intrinsics.m123810e(this.affiliatesOpenToolboxAction, affiliatesButtonAction.affiliatesOpenToolboxAction) && Intrinsics.m123810e(this.affiliatesShowDownloadImagesGalleryFormAction, affiliatesButtonAction.affiliatesShowDownloadImagesGalleryFormAction) && Intrinsics.m123810e(this.affiliatesShowHighlightedReviewsInfoAction, affiliatesButtonAction.affiliatesShowHighlightedReviewsInfoAction) && Intrinsics.m123810e(this.affiliatesSignInFirstAction, affiliatesButtonAction.affiliatesSignInFirstAction) && Intrinsics.m123810e(this.affiliatesVanityLinkSaveAction, affiliatesButtonAction.affiliatesVanityLinkSaveAction) && Intrinsics.m123810e(this.affiliatesViewStatsAction, affiliatesButtonAction.affiliatesViewStatsAction) && Intrinsics.m123810e(this.affiliatesShareLinkAction, affiliatesButtonAction.affiliatesShareLinkAction) && Intrinsics.m123810e(this.affiliateSaveAction, affiliatesButtonAction.affiliateSaveAction) && Intrinsics.m123810e(this.affiliatesCollectionItemDeleteAction, affiliatesButtonAction.affiliatesCollectionItemDeleteAction) && Intrinsics.m123810e(this.affiliatesCollectionEditAction, affiliatesButtonAction.affiliatesCollectionEditAction) && Intrinsics.m123810e(this.affiliatesCollectionItemEditAction, affiliatesButtonAction.affiliatesCollectionItemEditAction) && Intrinsics.m123810e(this.affiliatesShowCollectionItemFormAction, affiliatesButtonAction.affiliatesShowCollectionItemFormAction) && Intrinsics.m123810e(this.affiliatesAddOrRemoveCollectionItemAction, affiliatesButtonAction.affiliatesAddOrRemoveCollectionItemAction) && Intrinsics.m123810e(this.affiliatesCreateCollectionWithItemAction, affiliatesButtonAction.affiliatesCreateCollectionWithItemAction) && Intrinsics.m123810e(this.affiliatesCollectionVisibilityEditAction, affiliatesButtonAction.affiliatesCollectionVisibilityEditAction) && Intrinsics.m123810e(this.affiliatesShowInitiateAddOrRemoveCollectionItemAction, affiliatesButtonAction.affiliatesShowInitiateAddOrRemoveCollectionItemAction) && Intrinsics.m123810e(this.affiliatesCollectionDeleteAction, affiliatesButtonAction.affiliatesCollectionDeleteAction) && Intrinsics.m123810e(this.affiliatesShowCollectionFormAction, affiliatesButtonAction.affiliatesShowCollectionFormAction) && Intrinsics.m123810e(this.affiliatesSaveAction, affiliatesButtonAction.affiliatesSaveAction) && Intrinsics.m123810e(this.affiliatesOpenMenuAction, affiliatesButtonAction.affiliatesOpenMenuAction);
    }

    /* renamed from: f, reason: from getter */
    public final AffiliatesCloseToolbarAction getAffiliatesCloseToolbarAction() {
        return this.affiliatesCloseToolbarAction;
    }

    /* renamed from: g, reason: from getter */
    public final AffiliatesCollectionDeleteAction getAffiliatesCollectionDeleteAction() {
        return this.affiliatesCollectionDeleteAction;
    }

    /* renamed from: h, reason: from getter */
    public final AffiliatesCollectionEditAction getAffiliatesCollectionEditAction() {
        return this.affiliatesCollectionEditAction;
    }

    public int hashCode() {
        int iHashCode = this.__typename.hashCode() * 31;
        AffiliatesBackAction c39947w2 = this.affiliatesBackAction;
        int iHashCode2 = (iHashCode + (c39947w2 == null ? 0 : c39947w2.hashCode())) * 31;
        AffiliatesCancelAction c39432i3 = this.affiliatesCancelAction;
        int iHashCode3 = (iHashCode2 + (c39432i3 == null ? 0 : c39432i3.hashCode())) * 31;
        AffiliatesCloseAction c39212c4 = this.affiliatesCloseAction;
        int iHashCode4 = (iHashCode3 + (c39212c4 == null ? 0 : c39212c4.hashCode())) * 31;
        AffiliatesCloseToolbarAction c39322f4 = this.affiliatesCloseToolbarAction;
        int iHashCode5 = (iHashCode4 + (c39322f4 == null ? 0 : c39322f4.hashCode())) * 31;
        AffiliatesCopyLinkAction c39804s7 = this.affiliatesCopyLinkAction;
        int iHashCode6 = (iHashCode5 + (c39804s7 == null ? 0 : c39804s7.hashCode())) * 31;
        AffiliatesCreateLinkAction c39290e9 = this.affiliatesCreateLinkAction;
        int iHashCode7 = (iHashCode6 + (c39290e9 == null ? 0 : c39290e9.hashCode())) * 31;
        AffiliatesCreateTagSaveAction c39806s9 = this.affiliatesCreateTagSaveAction;
        int iHashCode8 = (iHashCode7 + (c39806s9 == null ? 0 : c39806s9.hashCode())) * 31;
        AffiliatesDownloadImageAction c40029ya = this.affiliatesDownloadImageAction;
        int iHashCode9 = (iHashCode8 + (c40029ya == null ? 0 : c40029ya.hashCode())) * 31;
        AffiliatesLinkAccountAction c39814sh = this.affiliatesLinkAccountAction;
        int iHashCode10 = (iHashCode9 + (c39814sh == null ? 0 : c39814sh.hashCode())) * 31;
        AffiliatesNavigateAction c39337fj = this.affiliatesNavigateAction;
        int iHashCode11 = (iHashCode10 + (c39337fj == null ? 0 : c39337fj.hashCode())) * 31;
        AffiliatesOpenCloseToolbarDialogAction c39742qj = this.affiliatesOpenCloseToolbarDialogAction;
        int iHashCode12 = (iHashCode11 + (c39742qj == null ? 0 : c39742qj.hashCode())) * 31;
        AffiliatesOpenPartnerDetailsAction c39338fk = this.affiliatesOpenPartnerDetailsAction;
        int iHashCode13 = (iHashCode12 + (c39338fk == null ? 0 : c39338fk.hashCode())) * 31;
        AffiliatesOpenToolboxAction affiliatesOpenToolboxAction = this.affiliatesOpenToolboxAction;
        int iHashCode14 = (iHashCode13 + (affiliatesOpenToolboxAction == null ? 0 : affiliatesOpenToolboxAction.hashCode())) * 31;
        AffiliatesShowDownloadImagesGalleryFormAction c39968wn = this.affiliatesShowDownloadImagesGalleryFormAction;
        int iHashCode15 = (iHashCode14 + (c39968wn == null ? 0 : c39968wn.hashCode())) * 31;
        AffiliatesShowHighlightedReviewsInfoAction c40079zn = this.affiliatesShowHighlightedReviewsInfoAction;
        int iHashCode16 = (iHashCode15 + (c40079zn == null ? 0 : c40079zn.hashCode())) * 31;
        AffiliatesSignInFirstAction c39525ko = this.affiliatesSignInFirstAction;
        int iHashCode17 = (iHashCode16 + (c39525ko == null ? 0 : c39525ko.hashCode())) * 31;
        AffiliatesVanityLinkSaveAction c39864tu = this.affiliatesVanityLinkSaveAction;
        int iHashCode18 = (iHashCode17 + (c39864tu == null ? 0 : c39864tu.hashCode())) * 31;
        AffiliatesViewStatsAction c39388gx = this.affiliatesViewStatsAction;
        int iHashCode19 = (iHashCode18 + (c39388gx == null ? 0 : c39388gx.hashCode())) * 31;
        AffiliatesShareLinkAction c39597mm = this.affiliatesShareLinkAction;
        int iHashCode20 = (iHashCode19 + (c39597mm == null ? 0 : c39597mm.hashCode())) * 31;
        AffiliateSaveAction affiliateSaveAction = this.affiliateSaveAction;
        int iHashCode21 = (iHashCode20 + (affiliateSaveAction == null ? 0 : affiliateSaveAction.hashCode())) * 31;
        AffiliatesCollectionItemDeleteAction affiliatesCollectionItemDeleteAction = this.affiliatesCollectionItemDeleteAction;
        int iHashCode22 = (iHashCode21 + (affiliatesCollectionItemDeleteAction == null ? 0 : affiliatesCollectionItemDeleteAction.hashCode())) * 31;
        AffiliatesCollectionEditAction affiliatesCollectionEditAction = this.affiliatesCollectionEditAction;
        int iHashCode23 = (iHashCode22 + (affiliatesCollectionEditAction == null ? 0 : affiliatesCollectionEditAction.hashCode())) * 31;
        AffiliatesCollectionItemEditAction affiliatesCollectionItemEditAction = this.affiliatesCollectionItemEditAction;
        int iHashCode24 = (iHashCode23 + (affiliatesCollectionItemEditAction == null ? 0 : affiliatesCollectionItemEditAction.hashCode())) * 31;
        AffiliatesShowCollectionItemFormAction c39158an = this.affiliatesShowCollectionItemFormAction;
        int iHashCode25 = (iHashCode24 + (c39158an == null ? 0 : c39158an.hashCode())) * 31;
        AffiliatesAddOrRemoveCollectionItemAction c39210c2 = this.affiliatesAddOrRemoveCollectionItemAction;
        int iHashCode26 = (iHashCode25 + (c39210c2 == null ? 0 : c39210c2.hashCode())) * 31;
        AffiliatesCreateCollectionWithItemAction c39437i8 = this.affiliatesCreateCollectionWithItemAction;
        int iHashCode27 = (iHashCode26 + (c39437i8 == null ? 0 : c39437i8.hashCode())) * 31;
        AffiliatesCollectionVisibilityEditAction affiliatesCollectionVisibilityEditAction = this.affiliatesCollectionVisibilityEditAction;
        int iHashCode28 = (iHashCode27 + (affiliatesCollectionVisibilityEditAction == null ? 0 : affiliatesCollectionVisibilityEditAction.hashCode())) * 31;
        AffiliatesShowInitiateAddOrRemoveCollectionItemAction c39232co = this.affiliatesShowInitiateAddOrRemoveCollectionItemAction;
        int iHashCode29 = (iHashCode28 + (c39232co == null ? 0 : c39232co.hashCode())) * 31;
        AffiliatesCollectionDeleteAction affiliatesCollectionDeleteAction = this.affiliatesCollectionDeleteAction;
        int iHashCode30 = (iHashCode29 + (affiliatesCollectionDeleteAction == null ? 0 : affiliatesCollectionDeleteAction.hashCode())) * 31;
        AffiliatesShowCollectionFormAction affiliatesShowCollectionFormAction = this.affiliatesShowCollectionFormAction;
        int iHashCode31 = (iHashCode30 + (affiliatesShowCollectionFormAction == null ? 0 : affiliatesShowCollectionFormAction.hashCode())) * 31;
        AffiliatesSaveAction affiliatesSaveAction = this.affiliatesSaveAction;
        int iHashCode32 = (iHashCode31 + (affiliatesSaveAction == null ? 0 : affiliatesSaveAction.hashCode())) * 31;
        AffiliatesOpenMenuAction affiliatesOpenMenuAction = this.affiliatesOpenMenuAction;
        return iHashCode32 + (affiliatesOpenMenuAction != null ? affiliatesOpenMenuAction.hashCode() : 0);
    }

    /* renamed from: i, reason: from getter */
    public final AffiliatesCollectionItemDeleteAction getAffiliatesCollectionItemDeleteAction() {
        return this.affiliatesCollectionItemDeleteAction;
    }

    /* renamed from: j, reason: from getter */
    public final AffiliatesCollectionItemEditAction getAffiliatesCollectionItemEditAction() {
        return this.affiliatesCollectionItemEditAction;
    }

    /* renamed from: k, reason: from getter */
    public final AffiliatesCollectionVisibilityEditAction getAffiliatesCollectionVisibilityEditAction() {
        return this.affiliatesCollectionVisibilityEditAction;
    }

    /* renamed from: l, reason: from getter */
    public final AffiliatesCopyLinkAction getAffiliatesCopyLinkAction() {
        return this.affiliatesCopyLinkAction;
    }

    /* renamed from: m, reason: from getter */
    public final AffiliatesCreateCollectionWithItemAction getAffiliatesCreateCollectionWithItemAction() {
        return this.affiliatesCreateCollectionWithItemAction;
    }

    /* renamed from: n, reason: from getter */
    public final AffiliatesCreateLinkAction getAffiliatesCreateLinkAction() {
        return this.affiliatesCreateLinkAction;
    }

    /* renamed from: o, reason: from getter */
    public final AffiliatesCreateTagSaveAction getAffiliatesCreateTagSaveAction() {
        return this.affiliatesCreateTagSaveAction;
    }

    /* renamed from: p, reason: from getter */
    public final AffiliatesDownloadImageAction getAffiliatesDownloadImageAction() {
        return this.affiliatesDownloadImageAction;
    }

    /* renamed from: q, reason: from getter */
    public final AffiliatesLinkAccountAction getAffiliatesLinkAccountAction() {
        return this.affiliatesLinkAccountAction;
    }

    /* renamed from: r, reason: from getter */
    public final AffiliatesNavigateAction getAffiliatesNavigateAction() {
        return this.affiliatesNavigateAction;
    }

    /* renamed from: s, reason: from getter */
    public final AffiliatesOpenCloseToolbarDialogAction getAffiliatesOpenCloseToolbarDialogAction() {
        return this.affiliatesOpenCloseToolbarDialogAction;
    }

    /* renamed from: t, reason: from getter */
    public final AffiliatesOpenMenuAction getAffiliatesOpenMenuAction() {
        return this.affiliatesOpenMenuAction;
    }

    @NotNull
    public String toString() {
        return "AffiliatesButtonAction(__typename=" + this.__typename + ", affiliatesBackAction=" + this.affiliatesBackAction + ", affiliatesCancelAction=" + this.affiliatesCancelAction + ", affiliatesCloseAction=" + this.affiliatesCloseAction + ", affiliatesCloseToolbarAction=" + this.affiliatesCloseToolbarAction + ", affiliatesCopyLinkAction=" + this.affiliatesCopyLinkAction + ", affiliatesCreateLinkAction=" + this.affiliatesCreateLinkAction + ", affiliatesCreateTagSaveAction=" + this.affiliatesCreateTagSaveAction + ", affiliatesDownloadImageAction=" + this.affiliatesDownloadImageAction + ", affiliatesLinkAccountAction=" + this.affiliatesLinkAccountAction + ", affiliatesNavigateAction=" + this.affiliatesNavigateAction + ", affiliatesOpenCloseToolbarDialogAction=" + this.affiliatesOpenCloseToolbarDialogAction + ", affiliatesOpenPartnerDetailsAction=" + this.affiliatesOpenPartnerDetailsAction + ", affiliatesOpenToolboxAction=" + this.affiliatesOpenToolboxAction + ", affiliatesShowDownloadImagesGalleryFormAction=" + this.affiliatesShowDownloadImagesGalleryFormAction + ", affiliatesShowHighlightedReviewsInfoAction=" + this.affiliatesShowHighlightedReviewsInfoAction + ", affiliatesSignInFirstAction=" + this.affiliatesSignInFirstAction + ", affiliatesVanityLinkSaveAction=" + this.affiliatesVanityLinkSaveAction + ", affiliatesViewStatsAction=" + this.affiliatesViewStatsAction + ", affiliatesShareLinkAction=" + this.affiliatesShareLinkAction + ", affiliateSaveAction=" + this.affiliateSaveAction + ", affiliatesCollectionItemDeleteAction=" + this.affiliatesCollectionItemDeleteAction + ", affiliatesCollectionEditAction=" + this.affiliatesCollectionEditAction + ", affiliatesCollectionItemEditAction=" + this.affiliatesCollectionItemEditAction + ", affiliatesShowCollectionItemFormAction=" + this.affiliatesShowCollectionItemFormAction + ", affiliatesAddOrRemoveCollectionItemAction=" + this.affiliatesAddOrRemoveCollectionItemAction + ", affiliatesCreateCollectionWithItemAction=" + this.affiliatesCreateCollectionWithItemAction + ", affiliatesCollectionVisibilityEditAction=" + this.affiliatesCollectionVisibilityEditAction + ", affiliatesShowInitiateAddOrRemoveCollectionItemAction=" + this.affiliatesShowInitiateAddOrRemoveCollectionItemAction + ", affiliatesCollectionDeleteAction=" + this.affiliatesCollectionDeleteAction + ", affiliatesShowCollectionFormAction=" + this.affiliatesShowCollectionFormAction + ", affiliatesSaveAction=" + this.affiliatesSaveAction + ", affiliatesOpenMenuAction=" + this.affiliatesOpenMenuAction + ")";
    }

    /* renamed from: u, reason: from getter */
    public final AffiliatesOpenPartnerDetailsAction getAffiliatesOpenPartnerDetailsAction() {
        return this.affiliatesOpenPartnerDetailsAction;
    }

    /* renamed from: v, reason: from getter */
    public final AffiliatesOpenToolboxAction getAffiliatesOpenToolboxAction() {
        return this.affiliatesOpenToolboxAction;
    }

    /* renamed from: w, reason: from getter */
    public final AffiliatesSaveAction getAffiliatesSaveAction() {
        return this.affiliatesSaveAction;
    }

    /* renamed from: x, reason: from getter */
    public final AffiliatesShareLinkAction getAffiliatesShareLinkAction() {
        return this.affiliatesShareLinkAction;
    }

    /* renamed from: y, reason: from getter */
    public final AffiliatesShowCollectionFormAction getAffiliatesShowCollectionFormAction() {
        return this.affiliatesShowCollectionFormAction;
    }

    /* renamed from: z, reason: from getter */
    public final AffiliatesShowCollectionItemFormAction getAffiliatesShowCollectionItemFormAction() {
        return this.affiliatesShowCollectionItemFormAction;
    }
}
