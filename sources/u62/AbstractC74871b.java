package u62;

import com.expedia.cars.utils.CarConstants;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import ke.ClientSideAnalytics;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import md0.xx1;
import org.jetbrains.annotations.NotNull;
import ss.HomePrepareCheckoutMutation;
import us.HomePrepareCheckoutAction;

/* compiled from: FYBV2Action.kt */
@Metadata(m122959d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\u0005\u0004\u0005\u0006\u0007\bB\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0005\t\n\u000b\f\r¨\u0006\u000e"}, m122960d2 = {"Lu62/b;", "", "<init>", "()V", "b", "d", "e", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lu62/b$a;", "Lu62/b$b;", "Lu62/b$c;", "Lu62/b$d;", "Lu62/b$e;", "global-navigation_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: u62.b */
/* loaded from: classes19.dex */
public abstract class AbstractC74871b {

    /* compiled from: FYBV2Action.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u001a\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u000bHÖ\u0003¢\u0006\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0010\u0010\u0007¨\u0006\u0012"}, m122960d2 = {"Lu62/b$a;", "Lu62/b;", "", "itemId", "<init>", "(Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "global-navigation_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: u62.b$a, reason: from toString */
    public static final /* data */ class LoadingLivePrice extends AbstractC74871b {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String itemId;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public LoadingLivePrice(@NotNull String itemId) {
            super(null);
            Intrinsics.checkNotNullParameter(itemId, "itemId");
            this.itemId = itemId;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final String getItemId() {
            return this.itemId;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof LoadingLivePrice) && Intrinsics.m123810e(this.itemId, ((LoadingLivePrice) other).itemId);
        }

        public int hashCode() {
            return this.itemId.hashCode();
        }

        @NotNull
        public String toString() {
            return "LoadingLivePrice(itemId=" + this.itemId + ")";
        }
    }

    /* compiled from: FYBV2Action.kt */
    @Metadata(m122959d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u001b\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\rHÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\tR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0012\u0010\u0016¨\u0006\u0017"}, m122960d2 = {"Lu62/b$b;", "Lu62/b;", "", "resource", "Lke/l;", "clientSideAnalytics", "<init>", "(Ljava/lang/String;Lke/l;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lke/l;", "()Lke/l;", "global-navigation_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: u62.b$b, reason: from toString */
    public static final /* data */ class OnClickAction extends AbstractC74871b {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        public final String resource;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final ClientSideAnalytics clientSideAnalytics;

        public OnClickAction(String str, ClientSideAnalytics clientSideAnalytics) {
            super(null);
            this.resource = str;
            this.clientSideAnalytics = clientSideAnalytics;
        }

        /* renamed from: a, reason: from getter */
        public final ClientSideAnalytics getClientSideAnalytics() {
            return this.clientSideAnalytics;
        }

        /* renamed from: b, reason: from getter */
        public final String getResource() {
            return this.resource;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof OnClickAction)) {
                return false;
            }
            OnClickAction onClickAction = (OnClickAction) other;
            return Intrinsics.m123810e(this.resource, onClickAction.resource) && Intrinsics.m123810e(this.clientSideAnalytics, onClickAction.clientSideAnalytics);
        }

        public int hashCode() {
            String str = this.resource;
            int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
            ClientSideAnalytics clientSideAnalytics = this.clientSideAnalytics;
            return iHashCode + (clientSideAnalytics != null ? clientSideAnalytics.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "OnClickAction(resource=" + this.resource + ", clientSideAnalytics=" + this.clientSideAnalytics + ")";
        }
    }

    /* compiled from: FYBV2Action.kt */
    @Metadata(m122959d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0005\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\b\u001a\u00020\u0007HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u001a\u0010\r\u001a\u00020\f2\b\u0010\u000b\u001a\u0004\u0018\u00010\nHÖ\u0003¢\u0006\u0004\b\r\u0010\u000e¨\u0006\u000f"}, m122960d2 = {"Lu62/b$c;", "Lu62/b;", "<init>", "()V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "global-navigation_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: u62.b$c */
    public static final /* data */ class c extends AbstractC74871b {

        /* renamed from: a */
        @NotNull
        public static final c f302699a = new c();

        public c() {
            super(null);
        }

        public boolean equals(Object other) {
            return this == other || (other instanceof c);
        }

        public int hashCode() {
            return 2125680864;
        }

        @NotNull
        public String toString() {
            return "OnClosedIconClicked";
        }
    }

    /* compiled from: FYBV2Action.kt */
    @Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0087\b\u0018\u00002\u00020\u0001B\u0011\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\fHÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0011\u0010\u0013¨\u0006\u0014"}, m122960d2 = {"Lu62/b$d;", "Lu62/b;", "Lus/f0;", "homePrepareCheckoutAction", "<init>", "(Lus/f0;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lus/f0;", "()Lus/f0;", "global-navigation_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: u62.b$d, reason: from toString */
    public static final /* data */ class OnHybridCheckoutAction extends AbstractC74871b {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        public final HomePrepareCheckoutAction homePrepareCheckoutAction;

        public OnHybridCheckoutAction(HomePrepareCheckoutAction homePrepareCheckoutAction) {
            super(null);
            this.homePrepareCheckoutAction = homePrepareCheckoutAction;
        }

        /* renamed from: a, reason: from getter */
        public final HomePrepareCheckoutAction getHomePrepareCheckoutAction() {
            return this.homePrepareCheckoutAction;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof OnHybridCheckoutAction) && Intrinsics.m123810e(this.homePrepareCheckoutAction, ((OnHybridCheckoutAction) other).homePrepareCheckoutAction);
        }

        public int hashCode() {
            HomePrepareCheckoutAction homePrepareCheckoutAction = this.homePrepareCheckoutAction;
            if (homePrepareCheckoutAction == null) {
                return 0;
            }
            return homePrepareCheckoutAction.hashCode();
        }

        @NotNull
        public String toString() {
            return "OnHybridCheckoutAction(homePrepareCheckoutAction=" + this.homePrepareCheckoutAction + ")";
        }
    }

    /* compiled from: FYBV2Action.kt */
    @Metadata(m122959d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\t\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u000eHÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0017\u001a\u0004\b\u0013\u0010\u0018¨\u0006\u0019"}, m122960d2 = {"Lu62/b$e;", "Lu62/b;", "Lss/c$d;", "prepareCheckout", "Lmd0/xx1;", CarConstants.KEY_LINE_OF_BUSINESS, "<init>", "(Lss/c$d;Lmd0/xx1;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lss/c$d;", "b", "()Lss/c$d;", "Lmd0/xx1;", "()Lmd0/xx1;", "global-navigation_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: u62.b$e, reason: from toString */
    public static final /* data */ class OnNavigationAction extends AbstractC74871b {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final HomePrepareCheckoutMutation.PrepareCheckout prepareCheckout;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final xx1 lineOfBusiness;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public OnNavigationAction(@NotNull HomePrepareCheckoutMutation.PrepareCheckout prepareCheckout, @NotNull xx1 lineOfBusiness) {
            super(null);
            Intrinsics.checkNotNullParameter(prepareCheckout, "prepareCheckout");
            Intrinsics.checkNotNullParameter(lineOfBusiness, "lineOfBusiness");
            this.prepareCheckout = prepareCheckout;
            this.lineOfBusiness = lineOfBusiness;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final xx1 getLineOfBusiness() {
            return this.lineOfBusiness;
        }

        @NotNull
        /* renamed from: b, reason: from getter */
        public final HomePrepareCheckoutMutation.PrepareCheckout getPrepareCheckout() {
            return this.prepareCheckout;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof OnNavigationAction)) {
                return false;
            }
            OnNavigationAction onNavigationAction = (OnNavigationAction) other;
            return Intrinsics.m123810e(this.prepareCheckout, onNavigationAction.prepareCheckout) && this.lineOfBusiness == onNavigationAction.lineOfBusiness;
        }

        public int hashCode() {
            return (this.prepareCheckout.hashCode() * 31) + this.lineOfBusiness.hashCode();
        }

        @NotNull
        public String toString() {
            return "OnNavigationAction(prepareCheckout=" + this.prepareCheckout + ", lineOfBusiness=" + this.lineOfBusiness + ")";
        }
    }

    public /* synthetic */ AbstractC74871b(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    public AbstractC74871b() {
    }
}
