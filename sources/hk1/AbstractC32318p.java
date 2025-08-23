package hk1;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.cars.utils.ReqResponseLog;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.C36723b4;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import md0.AffiliatesClientContextInput;
import md0.AffiliatesCreateLinkRequestInput;
import md0.AffiliatesVideoUploadRequestInput;
import org.jetbrains.annotations.NotNull;
import p378kc.AffiliatesMenu;
import p378kc.AffiliatesNavigateAction;

/* compiled from: MenuActions.kt */
@Metadata(m122959d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\u0007\u0004\u0005\u0006\u0007\b\t\nB\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0007\u000b\f\r\u000e\u000f\u0010\u0011¨\u0006\u0012"}, m122960d2 = {"Lhk1/p;", "", "<init>", "()V", "d", "b", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "e", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, PhoneLaunchActivity.TAG, "g", "Lhk1/p$a;", "Lhk1/p$b;", "Lhk1/p$c;", "Lhk1/p$d;", "Lhk1/p$e;", "Lhk1/p$f;", "Lhk1/p$g;", "affiliate_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: hk1.p */
/* loaded from: classes18.dex */
public abstract class AbstractC32318p {

    /* compiled from: MenuActions.kt */
    @Metadata(m122959d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0005\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\b\u001a\u00020\u0007HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u001a\u0010\r\u001a\u00020\f2\b\u0010\u000b\u001a\u0004\u0018\u00010\nHÖ\u0003¢\u0006\u0004\b\r\u0010\u000e¨\u0006\u000f"}, m122960d2 = {"Lhk1/p$a;", "Lhk1/p;", "<init>", "()V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "affiliate_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: hk1.p$a */
    public static final /* data */ class a extends AbstractC32318p {

        /* renamed from: a */
        @NotNull
        public static final a f121510a = new a();

        public a() {
            super(null);
        }

        public boolean equals(Object other) {
            return this == other || (other instanceof a);
        }

        public int hashCode() {
            return -260037889;
        }

        @NotNull
        public String toString() {
            return "AddToCollectionView";
        }
    }

    /* compiled from: MenuActions.kt */
    @Metadata(m122959d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0005\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\b\u001a\u00020\u0007HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u001a\u0010\r\u001a\u00020\f2\b\u0010\u000b\u001a\u0004\u0018\u00010\nHÖ\u0003¢\u0006\u0004\b\r\u0010\u000e¨\u0006\u000f"}, m122960d2 = {"Lhk1/p$b;", "Lhk1/p;", "<init>", "()V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "affiliate_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: hk1.p$b */
    public static final /* data */ class b extends AbstractC32318p {

        /* renamed from: a */
        @NotNull
        public static final b f121511a = new b();

        public b() {
            super(null);
        }

        public boolean equals(Object other) {
            return this == other || (other instanceof b);
        }

        public int hashCode() {
            return -571741815;
        }

        @NotNull
        public String toString() {
            return "DismissMenu";
        }
    }

    /* compiled from: MenuActions.kt */
    @Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\f\b\u0087\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u000e\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u001a\u0010\u0013\u001a\u00020\u00122\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010HÖ\u0003¢\u0006\u0004\b\u0013\u0010\u0014R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u0015\u0010\u001bR\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u001c\u001a\u0004\b\u0019\u0010\u001d¨\u0006\u001e"}, m122960d2 = {"Lhk1/p$c;", "Lhk1/p;", "Lmd0/v9;", ReqResponseLog.KEY_REQUEST, "Ljj1/b4;", "affilateViewModel", "Lmd0/s7;", "affiliateContext", "<init>", "(Lmd0/v9;Ljj1/b4;Lmd0/s7;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lmd0/v9;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()Lmd0/v9;", "b", "Ljj1/b4;", "()Ljj1/b4;", "Lmd0/s7;", "()Lmd0/s7;", "affiliate_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: hk1.p$c, reason: from toString */
    public static final /* data */ class LinkView extends AbstractC32318p {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final AffiliatesCreateLinkRequestInput request;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final C36723b4 affilateViewModel;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        @NotNull
        public final AffiliatesClientContextInput affiliateContext;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public LinkView(@NotNull AffiliatesCreateLinkRequestInput request, @NotNull C36723b4 affilateViewModel, @NotNull AffiliatesClientContextInput affiliateContext) {
            super(null);
            Intrinsics.checkNotNullParameter(request, "request");
            Intrinsics.checkNotNullParameter(affilateViewModel, "affilateViewModel");
            Intrinsics.checkNotNullParameter(affiliateContext, "affiliateContext");
            this.request = request;
            this.affilateViewModel = affilateViewModel;
            this.affiliateContext = affiliateContext;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final C36723b4 getAffilateViewModel() {
            return this.affilateViewModel;
        }

        @NotNull
        /* renamed from: b, reason: from getter */
        public final AffiliatesClientContextInput getAffiliateContext() {
            return this.affiliateContext;
        }

        @NotNull
        /* renamed from: c, reason: from getter */
        public final AffiliatesCreateLinkRequestInput getRequest() {
            return this.request;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof LinkView)) {
                return false;
            }
            LinkView linkView = (LinkView) other;
            return Intrinsics.m123810e(this.request, linkView.request) && Intrinsics.m123810e(this.affilateViewModel, linkView.affilateViewModel) && Intrinsics.m123810e(this.affiliateContext, linkView.affiliateContext);
        }

        public int hashCode() {
            return (((this.request.hashCode() * 31) + this.affilateViewModel.hashCode()) * 31) + this.affiliateContext.hashCode();
        }

        @NotNull
        public String toString() {
            return "LinkView(request=" + this.request + ", affilateViewModel=" + this.affilateViewModel + ", affiliateContext=" + this.affiliateContext + ")";
        }
    }

    /* compiled from: MenuActions.kt */
    @Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0087\b\u0018\u00002\u00020\u0001B\u0011\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\fHÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0011\u0010\u0013¨\u0006\u0014"}, m122960d2 = {"Lhk1/p$d;", "Lhk1/p;", "Lkc/fj;", "affiliatesNavigateAction", "<init>", "(Lkc/fj;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lkc/fj;", "()Lkc/fj;", "affiliate_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: hk1.p$d, reason: from toString */
    public static final /* data */ class Navigate extends AbstractC32318p {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        public final AffiliatesNavigateAction affiliatesNavigateAction;

        public Navigate(AffiliatesNavigateAction affiliatesNavigateAction) {
            super(null);
            this.affiliatesNavigateAction = affiliatesNavigateAction;
        }

        /* renamed from: a, reason: from getter */
        public final AffiliatesNavigateAction getAffiliatesNavigateAction() {
            return this.affiliatesNavigateAction;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Navigate) && Intrinsics.m123810e(this.affiliatesNavigateAction, ((Navigate) other).affiliatesNavigateAction);
        }

        public int hashCode() {
            AffiliatesNavigateAction affiliatesNavigateAction = this.affiliatesNavigateAction;
            if (affiliatesNavigateAction == null) {
                return 0;
            }
            return affiliatesNavigateAction.hashCode();
        }

        @NotNull
        public String toString() {
            return "Navigate(affiliatesNavigateAction=" + this.affiliatesNavigateAction + ")";
        }
    }

    /* compiled from: MenuActions.kt */
    @Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\fHÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0011\u0010\u0013¨\u0006\u0014"}, m122960d2 = {"Lhk1/p$e;", "Lhk1/p;", "Lkc/oi;", "menuData", "<init>", "(Lkc/oi;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lkc/oi;", "()Lkc/oi;", "affiliate_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: hk1.p$e, reason: from toString */
    public static final /* data */ class OpenMenu extends AbstractC32318p {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final AffiliatesMenu menuData;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public OpenMenu(@NotNull AffiliatesMenu menuData) {
            super(null);
            Intrinsics.checkNotNullParameter(menuData, "menuData");
            this.menuData = menuData;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final AffiliatesMenu getMenuData() {
            return this.menuData;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof OpenMenu) && Intrinsics.m123810e(this.menuData, ((OpenMenu) other).menuData);
        }

        public int hashCode() {
            return this.menuData.hashCode();
        }

        @NotNull
        public String toString() {
            return "OpenMenu(menuData=" + this.menuData + ")";
        }
    }

    /* compiled from: MenuActions.kt */
    @Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\f\b\u0087\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u000e\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u001a\u0010\u0013\u001a\u00020\u00122\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010HÖ\u0003¢\u0006\u0004\b\u0013\u0010\u0014R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u0019\u0010\u001bR\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u001c\u001a\u0004\b\u0015\u0010\u001d¨\u0006\u001e"}, m122960d2 = {"Lhk1/p$f;", "Lhk1/p;", "Lmd0/v9;", ReqResponseLog.KEY_REQUEST, "Ljj1/b4;", "affiliateViewModel", "Lmd0/s7;", "affiliateContext", "<init>", "(Lmd0/v9;Ljj1/b4;Lmd0/s7;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lmd0/v9;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()Lmd0/v9;", "b", "Ljj1/b4;", "()Ljj1/b4;", "Lmd0/s7;", "()Lmd0/s7;", "affiliate_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: hk1.p$f, reason: from toString */
    public static final /* data */ class StatsView extends AbstractC32318p {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final AffiliatesCreateLinkRequestInput request;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final C36723b4 affiliateViewModel;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        @NotNull
        public final AffiliatesClientContextInput affiliateContext;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public StatsView(@NotNull AffiliatesCreateLinkRequestInput request, @NotNull C36723b4 affiliateViewModel, @NotNull AffiliatesClientContextInput affiliateContext) {
            super(null);
            Intrinsics.checkNotNullParameter(request, "request");
            Intrinsics.checkNotNullParameter(affiliateViewModel, "affiliateViewModel");
            Intrinsics.checkNotNullParameter(affiliateContext, "affiliateContext");
            this.request = request;
            this.affiliateViewModel = affiliateViewModel;
            this.affiliateContext = affiliateContext;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final AffiliatesClientContextInput getAffiliateContext() {
            return this.affiliateContext;
        }

        @NotNull
        /* renamed from: b, reason: from getter */
        public final C36723b4 getAffiliateViewModel() {
            return this.affiliateViewModel;
        }

        @NotNull
        /* renamed from: c, reason: from getter */
        public final AffiliatesCreateLinkRequestInput getRequest() {
            return this.request;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof StatsView)) {
                return false;
            }
            StatsView statsView = (StatsView) other;
            return Intrinsics.m123810e(this.request, statsView.request) && Intrinsics.m123810e(this.affiliateViewModel, statsView.affiliateViewModel) && Intrinsics.m123810e(this.affiliateContext, statsView.affiliateContext);
        }

        public int hashCode() {
            return (((this.request.hashCode() * 31) + this.affiliateViewModel.hashCode()) * 31) + this.affiliateContext.hashCode();
        }

        @NotNull
        public String toString() {
            return "StatsView(request=" + this.request + ", affiliateViewModel=" + this.affiliateViewModel + ", affiliateContext=" + this.affiliateContext + ")";
        }
    }

    /* compiled from: MenuActions.kt */
    @Metadata(m122959d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000e\b\u0087\b\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0004\u0012\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000f\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u001a\u0010\u0014\u001a\u00020\u00132\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011HÖ\u0003¢\u0006\u0004\b\u0014\u0010\u0015R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001c\u0010\u001dR\u0017\u0010\u0006\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u001b\u001a\u0004\b\u001a\u0010\u001dR\u0017\u0010\b\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b\u0016\u0010 ¨\u0006!"}, m122960d2 = {"Lhk1/p$g;", "Lhk1/p;", "Lmd0/oj;", ReqResponseLog.KEY_REQUEST, "Ljj1/b4;", "viewModel", "affiliateViewModel", "Lmd0/s7;", "affiliateContext", "<init>", "(Lmd0/oj;Ljj1/b4;Ljj1/b4;Lmd0/s7;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lmd0/oj;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()Lmd0/oj;", "b", "Ljj1/b4;", "getViewModel", "()Ljj1/b4;", "d", "Lmd0/s7;", "()Lmd0/s7;", "affiliate_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: hk1.p$g, reason: from toString */
    public static final /* data */ class UploadVideoView extends AbstractC32318p {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final AffiliatesVideoUploadRequestInput request;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final C36723b4 viewModel;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        @NotNull
        public final C36723b4 affiliateViewModel;

        /* renamed from: d, reason: from kotlin metadata and from toString */
        @NotNull
        public final AffiliatesClientContextInput affiliateContext;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public UploadVideoView(@NotNull AffiliatesVideoUploadRequestInput request, @NotNull C36723b4 viewModel, @NotNull C36723b4 affiliateViewModel, @NotNull AffiliatesClientContextInput affiliateContext) {
            super(null);
            Intrinsics.checkNotNullParameter(request, "request");
            Intrinsics.checkNotNullParameter(viewModel, "viewModel");
            Intrinsics.checkNotNullParameter(affiliateViewModel, "affiliateViewModel");
            Intrinsics.checkNotNullParameter(affiliateContext, "affiliateContext");
            this.request = request;
            this.viewModel = viewModel;
            this.affiliateViewModel = affiliateViewModel;
            this.affiliateContext = affiliateContext;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final AffiliatesClientContextInput getAffiliateContext() {
            return this.affiliateContext;
        }

        @NotNull
        /* renamed from: b, reason: from getter */
        public final C36723b4 getAffiliateViewModel() {
            return this.affiliateViewModel;
        }

        @NotNull
        /* renamed from: c, reason: from getter */
        public final AffiliatesVideoUploadRequestInput getRequest() {
            return this.request;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof UploadVideoView)) {
                return false;
            }
            UploadVideoView uploadVideoView = (UploadVideoView) other;
            return Intrinsics.m123810e(this.request, uploadVideoView.request) && Intrinsics.m123810e(this.viewModel, uploadVideoView.viewModel) && Intrinsics.m123810e(this.affiliateViewModel, uploadVideoView.affiliateViewModel) && Intrinsics.m123810e(this.affiliateContext, uploadVideoView.affiliateContext);
        }

        public int hashCode() {
            return (((((this.request.hashCode() * 31) + this.viewModel.hashCode()) * 31) + this.affiliateViewModel.hashCode()) * 31) + this.affiliateContext.hashCode();
        }

        @NotNull
        public String toString() {
            return "UploadVideoView(request=" + this.request + ", viewModel=" + this.viewModel + ", affiliateViewModel=" + this.affiliateViewModel + ", affiliateContext=" + this.affiliateContext + ")";
        }
    }

    public /* synthetic */ AbstractC32318p(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    public AbstractC32318p() {
    }
}
