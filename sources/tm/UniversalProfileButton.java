package tm;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import ge.EgdsButton;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import ma.InterfaceC46486m0;
import org.jetbrains.annotations.NotNull;

/* compiled from: UniversalProfileButton.kt */
@Metadata(m122959d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\f\b\u0087\b\u0018\u00002\u00020\u0001:\u0003\u0015\u001b\u0019B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u000eHÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u001a¨\u0006\u001c"}, m122960d2 = {"Ltm/g3;", "Lma/m0;", "Ltm/g3$a;", "action", "Ltm/g3$c;", "button", "<init>", "(Ltm/g3$a;Ltm/g3$c;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "d", "Ltm/g3$a;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ltm/g3$a;", "e", "Ltm/g3$c;", "b", "()Ltm/g3$c;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "customer-profile_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: tm.g3, reason: from toString */
/* loaded from: classes14.dex */
public final /* data */ class UniversalProfileButton implements InterfaceC46486m0 {

    /* renamed from: d, reason: from kotlin metadata and from toString */
    @NotNull
    public final Action action;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    @NotNull
    public final Button button;

    /* compiled from: UniversalProfileButton.kt */
    @Metadata(m122959d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b \b\u0087\b\u0018\u00002\u00020\u0001Bm\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\n\u001a\u0004\u0018\u00010\t\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u000b\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\r\u0012\b\u0010\u0010\u001a\u0004\u0018\u00010\u000f\u0012\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011\u0012\b\u0010\u0014\u001a\u0004\u0018\u00010\u0013\u0012\b\u0010\u0016\u001a\u0004\u0018\u00010\u0015¢\u0006\u0004\b\u0017\u0010\u0018J\u0010\u0010\u0019\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0019\u0010\u001aJ\u0010\u0010\u001c\u001a\u00020\u001bHÖ\u0001¢\u0006\u0004\b\u001c\u0010\u001dJ\u001a\u0010 \u001a\u00020\u001f2\b\u0010\u001e\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b \u0010!R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\"\u0010#\u001a\u0004\b$\u0010\u001aR\u001d\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b%\u0010&\u001a\u0004\b\"\u0010'R\u0019\u0010\b\u001a\u0004\u0018\u00010\u00078\u0006¢\u0006\f\n\u0004\b(\u0010)\u001a\u0004\b*\u0010+R\u0019\u0010\n\u001a\u0004\u0018\u00010\t8\u0006¢\u0006\f\n\u0004\b*\u0010,\u001a\u0004\b%\u0010-R\u0019\u0010\f\u001a\u0004\u0018\u00010\u000b8\u0006¢\u0006\f\n\u0004\b.\u0010/\u001a\u0004\b(\u00100R\u0019\u0010\u000e\u001a\u0004\u0018\u00010\r8\u0006¢\u0006\f\n\u0004\b1\u00102\u001a\u0004\b.\u00103R\u0019\u0010\u0010\u001a\u0004\u0018\u00010\u000f8\u0006¢\u0006\f\n\u0004\b4\u00105\u001a\u0004\b6\u00107R\u0019\u0010\u0012\u001a\u0004\u0018\u00010\u00118\u0006¢\u0006\f\n\u0004\b6\u00108\u001a\u0004\b4\u00109R\u0019\u0010\u0014\u001a\u0004\u0018\u00010\u00138\u0006¢\u0006\f\n\u0004\b:\u0010;\u001a\u0004\b1\u0010<R\u0019\u0010\u0016\u001a\u0004\u0018\u00010\u00158\u0006¢\u0006\f\n\u0004\b$\u0010=\u001a\u0004\b:\u0010>¨\u0006?"}, m122960d2 = {"Ltm/g3$a;", "", "", "__typename", "", "Ltm/g3$b;", "analytics", "Ltm/o2;", "universalProfileBasicInformationSaveAction", "Ltm/x0;", "universalProfileAdditionalTravelerCreateAction", "Ltm/h2;", "universalProfileBasicInformationFormAction", "Ltm/d4;", "universalProfileContactInformationFormAction", "Ltm/lc;", "universalProfileSignOutAction", "Ltm/bc;", "universalProfileSignInAction", "Ltm/tb;", "universalProfileRedirectAction", "Ltm/tc;", "universalProfileSignOutDialogLaunchAction", "<init>", "(Ljava/lang/String;Ljava/util/List;Ltm/o2;Ltm/x0;Ltm/h2;Ltm/d4;Ltm/lc;Ltm/bc;Ltm/tb;Ltm/tc;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "j", "b", "Ljava/util/List;", "()Ljava/util/List;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Ltm/o2;", "d", "()Ltm/o2;", "Ltm/x0;", "()Ltm/x0;", "e", "Ltm/h2;", "()Ltm/h2;", PhoneLaunchActivity.TAG, "Ltm/d4;", "()Ltm/d4;", "g", "Ltm/lc;", "h", "()Ltm/lc;", "Ltm/bc;", "()Ltm/bc;", "i", "Ltm/tb;", "()Ltm/tb;", "Ltm/tc;", "()Ltm/tc;", "customer-profile_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: tm.g3$a, reason: from toString */
    public static final /* data */ class Action {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final List<Analytic> analytics;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        public final UniversalProfileBasicInformationSaveAction universalProfileBasicInformationSaveAction;

        /* renamed from: d, reason: from kotlin metadata and from toString */
        public final UniversalProfileAdditionalTravelerCreateAction universalProfileAdditionalTravelerCreateAction;

        /* renamed from: e, reason: from kotlin metadata and from toString */
        public final UniversalProfileBasicInformationFormAction universalProfileBasicInformationFormAction;

        /* renamed from: f, reason: from kotlin metadata and from toString */
        public final UniversalProfileContactInformationFormAction universalProfileContactInformationFormAction;

        /* renamed from: g, reason: from kotlin metadata and from toString */
        public final UniversalProfileSignOutAction universalProfileSignOutAction;

        /* renamed from: h, reason: from kotlin metadata and from toString */
        public final UniversalProfileSignInAction universalProfileSignInAction;

        /* renamed from: i, reason: from kotlin metadata and from toString */
        public final UniversalProfileRedirectAction universalProfileRedirectAction;

        /* renamed from: j, reason: from kotlin metadata and from toString */
        public final UniversalProfileSignOutDialogLaunchAction universalProfileSignOutDialogLaunchAction;

        public Action(@NotNull String __typename, @NotNull List<Analytic> analytics, UniversalProfileBasicInformationSaveAction universalProfileBasicInformationSaveAction, UniversalProfileAdditionalTravelerCreateAction universalProfileAdditionalTravelerCreateAction, UniversalProfileBasicInformationFormAction universalProfileBasicInformationFormAction, UniversalProfileContactInformationFormAction universalProfileContactInformationFormAction, UniversalProfileSignOutAction universalProfileSignOutAction, UniversalProfileSignInAction universalProfileSignInAction, UniversalProfileRedirectAction universalProfileRedirectAction, UniversalProfileSignOutDialogLaunchAction universalProfileSignOutDialogLaunchAction) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(analytics, "analytics");
            this.__typename = __typename;
            this.analytics = analytics;
            this.universalProfileBasicInformationSaveAction = universalProfileBasicInformationSaveAction;
            this.universalProfileAdditionalTravelerCreateAction = universalProfileAdditionalTravelerCreateAction;
            this.universalProfileBasicInformationFormAction = universalProfileBasicInformationFormAction;
            this.universalProfileContactInformationFormAction = universalProfileContactInformationFormAction;
            this.universalProfileSignOutAction = universalProfileSignOutAction;
            this.universalProfileSignInAction = universalProfileSignInAction;
            this.universalProfileRedirectAction = universalProfileRedirectAction;
            this.universalProfileSignOutDialogLaunchAction = universalProfileSignOutDialogLaunchAction;
        }

        @NotNull
        /* renamed from: a */
        public final List<Analytic> m231203a() {
            return this.analytics;
        }

        /* renamed from: b, reason: from getter */
        public final UniversalProfileAdditionalTravelerCreateAction getUniversalProfileAdditionalTravelerCreateAction() {
            return this.universalProfileAdditionalTravelerCreateAction;
        }

        /* renamed from: c, reason: from getter */
        public final UniversalProfileBasicInformationFormAction getUniversalProfileBasicInformationFormAction() {
            return this.universalProfileBasicInformationFormAction;
        }

        /* renamed from: d, reason: from getter */
        public final UniversalProfileBasicInformationSaveAction getUniversalProfileBasicInformationSaveAction() {
            return this.universalProfileBasicInformationSaveAction;
        }

        /* renamed from: e, reason: from getter */
        public final UniversalProfileContactInformationFormAction getUniversalProfileContactInformationFormAction() {
            return this.universalProfileContactInformationFormAction;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Action)) {
                return false;
            }
            Action action = (Action) other;
            return Intrinsics.m123810e(this.__typename, action.__typename) && Intrinsics.m123810e(this.analytics, action.analytics) && Intrinsics.m123810e(this.universalProfileBasicInformationSaveAction, action.universalProfileBasicInformationSaveAction) && Intrinsics.m123810e(this.universalProfileAdditionalTravelerCreateAction, action.universalProfileAdditionalTravelerCreateAction) && Intrinsics.m123810e(this.universalProfileBasicInformationFormAction, action.universalProfileBasicInformationFormAction) && Intrinsics.m123810e(this.universalProfileContactInformationFormAction, action.universalProfileContactInformationFormAction) && Intrinsics.m123810e(this.universalProfileSignOutAction, action.universalProfileSignOutAction) && Intrinsics.m123810e(this.universalProfileSignInAction, action.universalProfileSignInAction) && Intrinsics.m123810e(this.universalProfileRedirectAction, action.universalProfileRedirectAction) && Intrinsics.m123810e(this.universalProfileSignOutDialogLaunchAction, action.universalProfileSignOutDialogLaunchAction);
        }

        /* renamed from: f, reason: from getter */
        public final UniversalProfileRedirectAction getUniversalProfileRedirectAction() {
            return this.universalProfileRedirectAction;
        }

        /* renamed from: g, reason: from getter */
        public final UniversalProfileSignInAction getUniversalProfileSignInAction() {
            return this.universalProfileSignInAction;
        }

        /* renamed from: h, reason: from getter */
        public final UniversalProfileSignOutAction getUniversalProfileSignOutAction() {
            return this.universalProfileSignOutAction;
        }

        public int hashCode() {
            int iHashCode = ((this.__typename.hashCode() * 31) + this.analytics.hashCode()) * 31;
            UniversalProfileBasicInformationSaveAction universalProfileBasicInformationSaveAction = this.universalProfileBasicInformationSaveAction;
            int iHashCode2 = (iHashCode + (universalProfileBasicInformationSaveAction == null ? 0 : universalProfileBasicInformationSaveAction.hashCode())) * 31;
            UniversalProfileAdditionalTravelerCreateAction universalProfileAdditionalTravelerCreateAction = this.universalProfileAdditionalTravelerCreateAction;
            int iHashCode3 = (iHashCode2 + (universalProfileAdditionalTravelerCreateAction == null ? 0 : universalProfileAdditionalTravelerCreateAction.hashCode())) * 31;
            UniversalProfileBasicInformationFormAction universalProfileBasicInformationFormAction = this.universalProfileBasicInformationFormAction;
            int iHashCode4 = (iHashCode3 + (universalProfileBasicInformationFormAction == null ? 0 : universalProfileBasicInformationFormAction.hashCode())) * 31;
            UniversalProfileContactInformationFormAction universalProfileContactInformationFormAction = this.universalProfileContactInformationFormAction;
            int iHashCode5 = (iHashCode4 + (universalProfileContactInformationFormAction == null ? 0 : universalProfileContactInformationFormAction.hashCode())) * 31;
            UniversalProfileSignOutAction universalProfileSignOutAction = this.universalProfileSignOutAction;
            int iHashCode6 = (iHashCode5 + (universalProfileSignOutAction == null ? 0 : universalProfileSignOutAction.hashCode())) * 31;
            UniversalProfileSignInAction universalProfileSignInAction = this.universalProfileSignInAction;
            int iHashCode7 = (iHashCode6 + (universalProfileSignInAction == null ? 0 : universalProfileSignInAction.hashCode())) * 31;
            UniversalProfileRedirectAction universalProfileRedirectAction = this.universalProfileRedirectAction;
            int iHashCode8 = (iHashCode7 + (universalProfileRedirectAction == null ? 0 : universalProfileRedirectAction.hashCode())) * 31;
            UniversalProfileSignOutDialogLaunchAction universalProfileSignOutDialogLaunchAction = this.universalProfileSignOutDialogLaunchAction;
            return iHashCode8 + (universalProfileSignOutDialogLaunchAction != null ? universalProfileSignOutDialogLaunchAction.hashCode() : 0);
        }

        /* renamed from: i, reason: from getter */
        public final UniversalProfileSignOutDialogLaunchAction getUniversalProfileSignOutDialogLaunchAction() {
            return this.universalProfileSignOutDialogLaunchAction;
        }

        @NotNull
        /* renamed from: j, reason: from getter */
        public final String get__typename() {
            return this.__typename;
        }

        @NotNull
        public String toString() {
            return "Action(__typename=" + this.__typename + ", analytics=" + this.analytics + ", universalProfileBasicInformationSaveAction=" + this.universalProfileBasicInformationSaveAction + ", universalProfileAdditionalTravelerCreateAction=" + this.universalProfileAdditionalTravelerCreateAction + ", universalProfileBasicInformationFormAction=" + this.universalProfileBasicInformationFormAction + ", universalProfileContactInformationFormAction=" + this.universalProfileContactInformationFormAction + ", universalProfileSignOutAction=" + this.universalProfileSignOutAction + ", universalProfileSignInAction=" + this.universalProfileSignInAction + ", universalProfileRedirectAction=" + this.universalProfileRedirectAction + ", universalProfileSignOutDialogLaunchAction=" + this.universalProfileSignOutDialogLaunchAction + ")";
        }
    }

    /* compiled from: UniversalProfileButton.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Ltm/g3$b;", "", "", "__typename", "Ltm/u1;", "universalProfileAnalyticEvent", "<init>", "(Ljava/lang/String;Ltm/u1;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Ltm/u1;", "()Ltm/u1;", "customer-profile_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: tm.g3$b, reason: from toString */
    public static final /* data */ class Analytic {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final UniversalProfileAnalyticEvent universalProfileAnalyticEvent;

        public Analytic(@NotNull String __typename, @NotNull UniversalProfileAnalyticEvent universalProfileAnalyticEvent) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(universalProfileAnalyticEvent, "universalProfileAnalyticEvent");
            this.__typename = __typename;
            this.universalProfileAnalyticEvent = universalProfileAnalyticEvent;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final UniversalProfileAnalyticEvent getUniversalProfileAnalyticEvent() {
            return this.universalProfileAnalyticEvent;
        }

        @NotNull
        /* renamed from: b, reason: from getter */
        public final String get__typename() {
            return this.__typename;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Analytic)) {
                return false;
            }
            Analytic analytic = (Analytic) other;
            return Intrinsics.m123810e(this.__typename, analytic.__typename) && Intrinsics.m123810e(this.universalProfileAnalyticEvent, analytic.universalProfileAnalyticEvent);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.universalProfileAnalyticEvent.hashCode();
        }

        @NotNull
        public String toString() {
            return "Analytic(__typename=" + this.__typename + ", universalProfileAnalyticEvent=" + this.universalProfileAnalyticEvent + ")";
        }
    }

    /* compiled from: UniversalProfileButton.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Ltm/g3$c;", "", "", "__typename", "Lge/m1;", "egdsButton", "<init>", "(Ljava/lang/String;Lge/m1;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lge/m1;", "()Lge/m1;", "customer-profile_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: tm.g3$c, reason: from toString */
    public static final /* data */ class Button {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final EgdsButton egdsButton;

        public Button(@NotNull String __typename, @NotNull EgdsButton egdsButton) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(egdsButton, "egdsButton");
            this.__typename = __typename;
            this.egdsButton = egdsButton;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final EgdsButton getEgdsButton() {
            return this.egdsButton;
        }

        @NotNull
        /* renamed from: b, reason: from getter */
        public final String get__typename() {
            return this.__typename;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Button)) {
                return false;
            }
            Button button = (Button) other;
            return Intrinsics.m123810e(this.__typename, button.__typename) && Intrinsics.m123810e(this.egdsButton, button.egdsButton);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.egdsButton.hashCode();
        }

        @NotNull
        public String toString() {
            return "Button(__typename=" + this.__typename + ", egdsButton=" + this.egdsButton + ")";
        }
    }

    public UniversalProfileButton(@NotNull Action action, @NotNull Button button) {
        Intrinsics.checkNotNullParameter(action, "action");
        Intrinsics.checkNotNullParameter(button, "button");
        this.action = action;
        this.button = button;
    }

    @NotNull
    /* renamed from: a, reason: from getter */
    public final Action getAction() {
        return this.action;
    }

    @NotNull
    /* renamed from: b, reason: from getter */
    public final Button getButton() {
        return this.button;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof UniversalProfileButton)) {
            return false;
        }
        UniversalProfileButton universalProfileButton = (UniversalProfileButton) other;
        return Intrinsics.m123810e(this.action, universalProfileButton.action) && Intrinsics.m123810e(this.button, universalProfileButton.button);
    }

    public int hashCode() {
        return (this.action.hashCode() * 31) + this.button.hashCode();
    }

    @NotNull
    public String toString() {
        return "UniversalProfileButton(action=" + this.action + ", button=" + this.button + ")";
    }
}
