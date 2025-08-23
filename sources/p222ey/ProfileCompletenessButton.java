package p222ey;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import ge.EgdsButton;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import ma.InterfaceC46486m0;
import org.jetbrains.annotations.NotNull;
import tm.UniversalProfileAnalyticEvent;
import tm.UniversalProfileUpdatePhoneAction;

/* compiled from: ProfileCompletenessButton.kt */
@Metadata(m122959d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\f\b\u0087\b\u0018\u00002\u00020\u0001:\u0003\u0015\u001b\u0019B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u000eHÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u001a¨\u0006\u001c"}, m122960d2 = {"Ley/i;", "Lma/m0;", "Ley/i$a;", "action", "Ley/i$c;", "button", "<init>", "(Ley/i$a;Ley/i$c;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "d", "Ley/i$a;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ley/i$a;", "e", "Ley/i$c;", "b", "()Ley/i$c;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "customer-profile_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: ey.i, reason: from toString */
/* loaded from: classes15.dex */
public final /* data */ class ProfileCompletenessButton implements InterfaceC46486m0 {

    /* renamed from: d, reason: from kotlin metadata and from toString */
    @NotNull
    public final Action action;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    @NotNull
    public final Button button;

    /* compiled from: ProfileCompletenessButton.kt */
    @Metadata(m122959d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u001d\b\u0087\b\u0018\u00002\u00020\u0001Bc\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\n\u001a\u0004\u0018\u00010\t\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u000b\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\r\u0012\b\u0010\u0010\u001a\u0004\u0018\u00010\u000f\u0012\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011\u0012\b\u0010\u0014\u001a\u0004\u0018\u00010\u0013¢\u0006\u0004\b\u0015\u0010\u0016J\u0010\u0010\u0017\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0017\u0010\u0018J\u0010\u0010\u001a\u001a\u00020\u0019HÖ\u0001¢\u0006\u0004\b\u001a\u0010\u001bJ\u001a\u0010\u001e\u001a\u00020\u001d2\b\u0010\u001c\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u001e\u0010\u001fR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b \u0010!\u001a\u0004\b\"\u0010\u0018R\u001d\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b#\u0010$\u001a\u0004\b \u0010%R\u0019\u0010\b\u001a\u0004\u0018\u00010\u00078\u0006¢\u0006\f\n\u0004\b&\u0010'\u001a\u0004\b(\u0010)R\u0019\u0010\n\u001a\u0004\u0018\u00010\t8\u0006¢\u0006\f\n\u0004\b*\u0010+\u001a\u0004\b*\u0010,R\u0019\u0010\f\u001a\u0004\u0018\u00010\u000b8\u0006¢\u0006\f\n\u0004\b(\u0010-\u001a\u0004\b.\u0010/R\u0019\u0010\u000e\u001a\u0004\u0018\u00010\r8\u0006¢\u0006\f\n\u0004\b.\u00100\u001a\u0004\b1\u00102R\u0019\u0010\u0010\u001a\u0004\u0018\u00010\u000f8\u0006¢\u0006\f\n\u0004\b1\u00103\u001a\u0004\b#\u00104R\u0019\u0010\u0012\u001a\u0004\u0018\u00010\u00118\u0006¢\u0006\f\n\u0004\b5\u00106\u001a\u0004\b&\u00107R\u0019\u0010\u0014\u001a\u0004\u0018\u00010\u00138\u0006¢\u0006\f\n\u0004\b\"\u00108\u001a\u0004\b5\u00109¨\u0006:"}, m122960d2 = {"Ley/i$a;", "", "", "__typename", "", "Ley/i$b;", "analytics", "Ley/o2;", "universalProfileCompletenessModuleEmailEnableAction", "Ley/l2;", "universalProfileCompletenessModuleEmailDismissAction", "Ley/a3;", "universalProfileCompletenessModulePushDismissAction", "Ley/d3;", "universalProfileCompletenessModulePushEnableAction", "Ley/f2;", "universalProfileCompletenessModuleAddMobileDismissAction", "Ley/i2;", "universalProfileCompletenessModuleConfirmMobileDismissAction", "Ltm/pe;", "universalProfileUpdatePhoneAction", "<init>", "(Ljava/lang/String;Ljava/util/List;Ley/o2;Ley/l2;Ley/a3;Ley/d3;Ley/f2;Ley/i2;Ltm/pe;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "i", "b", "Ljava/util/List;", "()Ljava/util/List;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Ley/o2;", "e", "()Ley/o2;", "d", "Ley/l2;", "()Ley/l2;", "Ley/a3;", PhoneLaunchActivity.TAG, "()Ley/a3;", "Ley/d3;", "g", "()Ley/d3;", "Ley/f2;", "()Ley/f2;", "h", "Ley/i2;", "()Ley/i2;", "Ltm/pe;", "()Ltm/pe;", "customer-profile_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: ey.i$a, reason: from toString */
    public static final /* data */ class Action {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final List<Analytic> analytics;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        public final UniversalProfileCompletenessModuleEmailEnableAction universalProfileCompletenessModuleEmailEnableAction;

        /* renamed from: d, reason: from kotlin metadata and from toString */
        public final UniversalProfileCompletenessModuleEmailDismissAction universalProfileCompletenessModuleEmailDismissAction;

        /* renamed from: e, reason: from kotlin metadata and from toString */
        public final UniversalProfileCompletenessModulePushDismissAction universalProfileCompletenessModulePushDismissAction;

        /* renamed from: f, reason: from kotlin metadata and from toString */
        public final UniversalProfileCompletenessModulePushEnableAction universalProfileCompletenessModulePushEnableAction;

        /* renamed from: g, reason: from kotlin metadata and from toString */
        public final UniversalProfileCompletenessModuleAddMobileDismissAction universalProfileCompletenessModuleAddMobileDismissAction;

        /* renamed from: h, reason: from kotlin metadata and from toString */
        public final UniversalProfileCompletenessModuleConfirmMobileDismissAction universalProfileCompletenessModuleConfirmMobileDismissAction;

        /* renamed from: i, reason: from kotlin metadata and from toString */
        public final UniversalProfileUpdatePhoneAction universalProfileUpdatePhoneAction;

        public Action(@NotNull String __typename, @NotNull List<Analytic> analytics, UniversalProfileCompletenessModuleEmailEnableAction c26045o2, UniversalProfileCompletenessModuleEmailDismissAction universalProfileCompletenessModuleEmailDismissAction, UniversalProfileCompletenessModulePushDismissAction universalProfileCompletenessModulePushDismissAction, UniversalProfileCompletenessModulePushEnableAction universalProfileCompletenessModulePushEnableAction, UniversalProfileCompletenessModuleAddMobileDismissAction universalProfileCompletenessModuleAddMobileDismissAction, UniversalProfileCompletenessModuleConfirmMobileDismissAction universalProfileCompletenessModuleConfirmMobileDismissAction, UniversalProfileUpdatePhoneAction universalProfileUpdatePhoneAction) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(analytics, "analytics");
            this.__typename = __typename;
            this.analytics = analytics;
            this.universalProfileCompletenessModuleEmailEnableAction = c26045o2;
            this.universalProfileCompletenessModuleEmailDismissAction = universalProfileCompletenessModuleEmailDismissAction;
            this.universalProfileCompletenessModulePushDismissAction = universalProfileCompletenessModulePushDismissAction;
            this.universalProfileCompletenessModulePushEnableAction = universalProfileCompletenessModulePushEnableAction;
            this.universalProfileCompletenessModuleAddMobileDismissAction = universalProfileCompletenessModuleAddMobileDismissAction;
            this.universalProfileCompletenessModuleConfirmMobileDismissAction = universalProfileCompletenessModuleConfirmMobileDismissAction;
            this.universalProfileUpdatePhoneAction = universalProfileUpdatePhoneAction;
        }

        @NotNull
        /* renamed from: a */
        public final List<Analytic> m77069a() {
            return this.analytics;
        }

        /* renamed from: b, reason: from getter */
        public final UniversalProfileCompletenessModuleAddMobileDismissAction getUniversalProfileCompletenessModuleAddMobileDismissAction() {
            return this.universalProfileCompletenessModuleAddMobileDismissAction;
        }

        /* renamed from: c, reason: from getter */
        public final UniversalProfileCompletenessModuleConfirmMobileDismissAction getUniversalProfileCompletenessModuleConfirmMobileDismissAction() {
            return this.universalProfileCompletenessModuleConfirmMobileDismissAction;
        }

        /* renamed from: d, reason: from getter */
        public final UniversalProfileCompletenessModuleEmailDismissAction getUniversalProfileCompletenessModuleEmailDismissAction() {
            return this.universalProfileCompletenessModuleEmailDismissAction;
        }

        /* renamed from: e, reason: from getter */
        public final UniversalProfileCompletenessModuleEmailEnableAction getUniversalProfileCompletenessModuleEmailEnableAction() {
            return this.universalProfileCompletenessModuleEmailEnableAction;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Action)) {
                return false;
            }
            Action action = (Action) other;
            return Intrinsics.m123810e(this.__typename, action.__typename) && Intrinsics.m123810e(this.analytics, action.analytics) && Intrinsics.m123810e(this.universalProfileCompletenessModuleEmailEnableAction, action.universalProfileCompletenessModuleEmailEnableAction) && Intrinsics.m123810e(this.universalProfileCompletenessModuleEmailDismissAction, action.universalProfileCompletenessModuleEmailDismissAction) && Intrinsics.m123810e(this.universalProfileCompletenessModulePushDismissAction, action.universalProfileCompletenessModulePushDismissAction) && Intrinsics.m123810e(this.universalProfileCompletenessModulePushEnableAction, action.universalProfileCompletenessModulePushEnableAction) && Intrinsics.m123810e(this.universalProfileCompletenessModuleAddMobileDismissAction, action.universalProfileCompletenessModuleAddMobileDismissAction) && Intrinsics.m123810e(this.universalProfileCompletenessModuleConfirmMobileDismissAction, action.universalProfileCompletenessModuleConfirmMobileDismissAction) && Intrinsics.m123810e(this.universalProfileUpdatePhoneAction, action.universalProfileUpdatePhoneAction);
        }

        /* renamed from: f, reason: from getter */
        public final UniversalProfileCompletenessModulePushDismissAction getUniversalProfileCompletenessModulePushDismissAction() {
            return this.universalProfileCompletenessModulePushDismissAction;
        }

        /* renamed from: g, reason: from getter */
        public final UniversalProfileCompletenessModulePushEnableAction getUniversalProfileCompletenessModulePushEnableAction() {
            return this.universalProfileCompletenessModulePushEnableAction;
        }

        /* renamed from: h, reason: from getter */
        public final UniversalProfileUpdatePhoneAction getUniversalProfileUpdatePhoneAction() {
            return this.universalProfileUpdatePhoneAction;
        }

        public int hashCode() {
            int iHashCode = ((this.__typename.hashCode() * 31) + this.analytics.hashCode()) * 31;
            UniversalProfileCompletenessModuleEmailEnableAction c26045o2 = this.universalProfileCompletenessModuleEmailEnableAction;
            int iHashCode2 = (iHashCode + (c26045o2 == null ? 0 : c26045o2.hashCode())) * 31;
            UniversalProfileCompletenessModuleEmailDismissAction universalProfileCompletenessModuleEmailDismissAction = this.universalProfileCompletenessModuleEmailDismissAction;
            int iHashCode3 = (iHashCode2 + (universalProfileCompletenessModuleEmailDismissAction == null ? 0 : universalProfileCompletenessModuleEmailDismissAction.hashCode())) * 31;
            UniversalProfileCompletenessModulePushDismissAction universalProfileCompletenessModulePushDismissAction = this.universalProfileCompletenessModulePushDismissAction;
            int iHashCode4 = (iHashCode3 + (universalProfileCompletenessModulePushDismissAction == null ? 0 : universalProfileCompletenessModulePushDismissAction.hashCode())) * 31;
            UniversalProfileCompletenessModulePushEnableAction universalProfileCompletenessModulePushEnableAction = this.universalProfileCompletenessModulePushEnableAction;
            int iHashCode5 = (iHashCode4 + (universalProfileCompletenessModulePushEnableAction == null ? 0 : universalProfileCompletenessModulePushEnableAction.hashCode())) * 31;
            UniversalProfileCompletenessModuleAddMobileDismissAction universalProfileCompletenessModuleAddMobileDismissAction = this.universalProfileCompletenessModuleAddMobileDismissAction;
            int iHashCode6 = (iHashCode5 + (universalProfileCompletenessModuleAddMobileDismissAction == null ? 0 : universalProfileCompletenessModuleAddMobileDismissAction.hashCode())) * 31;
            UniversalProfileCompletenessModuleConfirmMobileDismissAction universalProfileCompletenessModuleConfirmMobileDismissAction = this.universalProfileCompletenessModuleConfirmMobileDismissAction;
            int iHashCode7 = (iHashCode6 + (universalProfileCompletenessModuleConfirmMobileDismissAction == null ? 0 : universalProfileCompletenessModuleConfirmMobileDismissAction.hashCode())) * 31;
            UniversalProfileUpdatePhoneAction universalProfileUpdatePhoneAction = this.universalProfileUpdatePhoneAction;
            return iHashCode7 + (universalProfileUpdatePhoneAction != null ? universalProfileUpdatePhoneAction.hashCode() : 0);
        }

        @NotNull
        /* renamed from: i, reason: from getter */
        public final String get__typename() {
            return this.__typename;
        }

        @NotNull
        public String toString() {
            return "Action(__typename=" + this.__typename + ", analytics=" + this.analytics + ", universalProfileCompletenessModuleEmailEnableAction=" + this.universalProfileCompletenessModuleEmailEnableAction + ", universalProfileCompletenessModuleEmailDismissAction=" + this.universalProfileCompletenessModuleEmailDismissAction + ", universalProfileCompletenessModulePushDismissAction=" + this.universalProfileCompletenessModulePushDismissAction + ", universalProfileCompletenessModulePushEnableAction=" + this.universalProfileCompletenessModulePushEnableAction + ", universalProfileCompletenessModuleAddMobileDismissAction=" + this.universalProfileCompletenessModuleAddMobileDismissAction + ", universalProfileCompletenessModuleConfirmMobileDismissAction=" + this.universalProfileCompletenessModuleConfirmMobileDismissAction + ", universalProfileUpdatePhoneAction=" + this.universalProfileUpdatePhoneAction + ")";
        }
    }

    /* compiled from: ProfileCompletenessButton.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Ley/i$b;", "", "", "__typename", "Ltm/u1;", "universalProfileAnalyticEvent", "<init>", "(Ljava/lang/String;Ltm/u1;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Ltm/u1;", "()Ltm/u1;", "customer-profile_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: ey.i$b, reason: from toString */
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

    /* compiled from: ProfileCompletenessButton.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Ley/i$c;", "", "", "__typename", "Lge/m1;", "egdsButton", "<init>", "(Ljava/lang/String;Lge/m1;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lge/m1;", "()Lge/m1;", "customer-profile_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: ey.i$c, reason: from toString */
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

    public ProfileCompletenessButton(@NotNull Action action, @NotNull Button button) {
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
        if (!(other instanceof ProfileCompletenessButton)) {
            return false;
        }
        ProfileCompletenessButton profileCompletenessButton = (ProfileCompletenessButton) other;
        return Intrinsics.m123810e(this.action, profileCompletenessButton.action) && Intrinsics.m123810e(this.button, profileCompletenessButton.button);
    }

    public int hashCode() {
        return (this.action.hashCode() * 31) + this.button.hashCode();
    }

    @NotNull
    public String toString() {
        return "ProfileCompletenessButton(action=" + this.action + ", button=" + this.button + ")";
    }
}
