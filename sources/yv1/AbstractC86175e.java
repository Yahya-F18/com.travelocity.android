package yv1;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.C41063f;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import md0.ku4;
import org.jetbrains.annotations.NotNull;
import p222ey.ProfileCompletenessButton;
import tm.UniversalProfileAnalyticEvent;

/* compiled from: AccountEvent.kt */
@Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\u0006\u0004\u0005\u0006\u0007\b\tB\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0006\n\u000b\f\r\u000e\u000f¨\u0006\u0010"}, m122960d2 = {"Lyv1/e;", "", "<init>", "()V", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "d", "e", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "b", PhoneLaunchActivity.TAG, "Lyv1/e$a;", "Lyv1/e$b;", "Lyv1/e$c;", "Lyv1/e$d;", "Lyv1/e$e;", "Lyv1/e$f;", "customer-profile_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: yv1.e */
/* loaded from: classes18.dex */
public abstract class AbstractC86175e {

    /* compiled from: AccountEvent.kt */
    @Metadata(m122959d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0087\b\u0018\u00002\u00020\u0001B\u0015\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\b\u001a\u00020\u0007HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\rHÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011R\u001d\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0012\u0010\u0014¨\u0006\u0015"}, m122960d2 = {"Lyv1/e$b;", "Lyv1/e;", "", "Ltm/u1;", "analytics", "<init>", "(Ljava/util/List;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/util/List;", "()Ljava/util/List;", "customer-profile_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: yv1.e$b, reason: from toString */
    public static final /* data */ class Analytics extends AbstractC86175e {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final List<UniversalProfileAnalyticEvent> analytics;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Analytics(@NotNull List<UniversalProfileAnalyticEvent> analytics) {
            super(null);
            Intrinsics.checkNotNullParameter(analytics, "analytics");
            this.analytics = analytics;
        }

        @NotNull
        /* renamed from: a */
        public final List<UniversalProfileAnalyticEvent> m270540a() {
            return this.analytics;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Analytics) && Intrinsics.m123810e(this.analytics, ((Analytics) other).analytics);
        }

        public int hashCode() {
            return this.analytics.hashCode();
        }

        @NotNull
        public String toString() {
            return "Analytics(analytics=" + this.analytics + ")";
        }
    }

    /* compiled from: AccountEvent.kt */
    @Metadata(m122959d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\b\u001a\u00020\u0007HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\rHÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011R\u001d\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0012\u0010\u0014¨\u0006\u0015"}, m122960d2 = {"Lyv1/e$c;", "Lyv1/e;", "", "Ltm/u1;", "analytics", "<init>", "(Ljava/util/List;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/util/List;", "()Ljava/util/List;", "customer-profile_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: yv1.e$c, reason: from toString */
    public static final /* data */ class DismissSignOutDialog extends AbstractC86175e {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final List<UniversalProfileAnalyticEvent> analytics;

        /* JADX WARN: Multi-variable type inference failed */
        public DismissSignOutDialog() {
            this(null, 1, 0 == true ? 1 : 0);
        }

        @NotNull
        /* renamed from: a */
        public final List<UniversalProfileAnalyticEvent> m270541a() {
            return this.analytics;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof DismissSignOutDialog) && Intrinsics.m123810e(this.analytics, ((DismissSignOutDialog) other).analytics);
        }

        public int hashCode() {
            return this.analytics.hashCode();
        }

        @NotNull
        public String toString() {
            return "DismissSignOutDialog(analytics=" + this.analytics + ")";
        }

        public /* synthetic */ DismissSignOutDialog(List list, int i14, DefaultConstructorMarker defaultConstructorMarker) {
            this((i14 & 1) != 0 ? C41063f.m123527n() : list);
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public DismissSignOutDialog(@NotNull List<UniversalProfileAnalyticEvent> analytics) {
            super(null);
            Intrinsics.checkNotNullParameter(analytics, "analytics");
            this.analytics = analytics;
        }
    }

    /* compiled from: AccountEvent.kt */
    @Metadata(m122959d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\t\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u000eHÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0013\u0010\u0015R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0016\u0010\u0018¨\u0006\u0019"}, m122960d2 = {"Lyv1/e$d;", "Lyv1/e;", "Ley/i$a;", "action", "Lmd0/ku4;", "promptType", "<init>", "(Ley/i$a;Lmd0/ku4;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ley/i$a;", "()Ley/i$a;", "b", "Lmd0/ku4;", "()Lmd0/ku4;", "customer-profile_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: yv1.e$d, reason: from toString */
    public static final /* data */ class ProfileCompletenessAction extends AbstractC86175e {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final ProfileCompletenessButton.Action action;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final ku4 promptType;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ProfileCompletenessAction(@NotNull ProfileCompletenessButton.Action action, @NotNull ku4 promptType) {
            super(null);
            Intrinsics.checkNotNullParameter(action, "action");
            Intrinsics.checkNotNullParameter(promptType, "promptType");
            this.action = action;
            this.promptType = promptType;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final ProfileCompletenessButton.Action getAction() {
            return this.action;
        }

        @NotNull
        /* renamed from: b, reason: from getter */
        public final ku4 getPromptType() {
            return this.promptType;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof ProfileCompletenessAction)) {
                return false;
            }
            ProfileCompletenessAction profileCompletenessAction = (ProfileCompletenessAction) other;
            return Intrinsics.m123810e(this.action, profileCompletenessAction.action) && this.promptType == profileCompletenessAction.promptType;
        }

        public int hashCode() {
            return (this.action.hashCode() * 31) + this.promptType.hashCode();
        }

        @NotNull
        public String toString() {
            return "ProfileCompletenessAction(action=" + this.action + ", promptType=" + this.promptType + ")";
        }
    }

    /* compiled from: AccountEvent.kt */
    @Metadata(m122959d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\b\u001a\u00020\u0007HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\rHÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011R\u001d\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0012\u0010\u0014¨\u0006\u0015"}, m122960d2 = {"Lyv1/e$e;", "Lyv1/e;", "", "Ltm/u1;", "analytics", "<init>", "(Ljava/util/List;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/util/List;", "()Ljava/util/List;", "customer-profile_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: yv1.e$e, reason: from toString */
    public static final /* data */ class ShowSignOutDialog extends AbstractC86175e {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final List<UniversalProfileAnalyticEvent> analytics;

        /* JADX WARN: Multi-variable type inference failed */
        public ShowSignOutDialog() {
            this(null, 1, 0 == true ? 1 : 0);
        }

        @NotNull
        /* renamed from: a */
        public final List<UniversalProfileAnalyticEvent> m270544a() {
            return this.analytics;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof ShowSignOutDialog) && Intrinsics.m123810e(this.analytics, ((ShowSignOutDialog) other).analytics);
        }

        public int hashCode() {
            return this.analytics.hashCode();
        }

        @NotNull
        public String toString() {
            return "ShowSignOutDialog(analytics=" + this.analytics + ")";
        }

        public /* synthetic */ ShowSignOutDialog(List list, int i14, DefaultConstructorMarker defaultConstructorMarker) {
            this((i14 & 1) != 0 ? C41063f.m123527n() : list);
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ShowSignOutDialog(@NotNull List<UniversalProfileAnalyticEvent> analytics) {
            super(null);
            Intrinsics.checkNotNullParameter(analytics, "analytics");
            this.analytics = analytics;
        }
    }

    /* compiled from: AccountEvent.kt */
    @Metadata(m122959d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0087\b\u0018\u00002\u00020\u0001B\u0011\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u0002HÖ\u0003¢\u0006\u0004\b\u000e\u0010\u000fR\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0010\u0010\u0012¨\u0006\u0013"}, m122960d2 = {"Lyv1/e$f;", "Lyv1/e;", "", "action", "<init>", "(Ljava/lang/Object;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/Object;", "()Ljava/lang/Object;", "customer-profile_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: yv1.e$f, reason: from toString */
    public static final /* data */ class Unknown extends AbstractC86175e {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        public final Object action;

        public Unknown(Object obj) {
            super(null);
            this.action = obj;
        }

        /* renamed from: a, reason: from getter */
        public final Object getAction() {
            return this.action;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Unknown) && Intrinsics.m123810e(this.action, ((Unknown) other).action);
        }

        public int hashCode() {
            Object obj = this.action;
            if (obj == null) {
                return 0;
            }
            return obj.hashCode();
        }

        @NotNull
        public String toString() {
            return "Unknown(action=" + this.action + ")";
        }
    }

    public /* synthetic */ AbstractC86175e(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    /* compiled from: AccountEvent.kt */
    @Metadata(m122959d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\t\b\u0087\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0012\u001a\u00020\u00112\b\u0010\u0010\u001a\u0004\u0018\u00010\u000fHÖ\u0003¢\u0006\u0004\b\u0012\u0010\u0013R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0014\u0010\u0016R\u001d\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0017\u0010\u0019¨\u0006\u001a"}, m122960d2 = {"Lyv1/e$a;", "Lyv1/e;", "Lyv1/a;", "action", "", "Ltm/u1;", "analytics", "<init>", "(Lyv1/a;Ljava/util/List;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lyv1/a;", "()Lyv1/a;", "b", "Ljava/util/List;", "()Ljava/util/List;", "customer-profile_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: yv1.e$a, reason: from toString */
    public static final /* data */ class Action extends AbstractC86175e {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final AbstractC86171a action;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final List<UniversalProfileAnalyticEvent> analytics;

        public /* synthetic */ Action(AbstractC86171a abstractC86171a, List list, int i14, DefaultConstructorMarker defaultConstructorMarker) {
            this(abstractC86171a, (i14 & 2) != 0 ? C41063f.m123527n() : list);
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final AbstractC86171a getAction() {
            return this.action;
        }

        @NotNull
        /* renamed from: b */
        public final List<UniversalProfileAnalyticEvent> m270539b() {
            return this.analytics;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Action)) {
                return false;
            }
            Action action = (Action) other;
            return Intrinsics.m123810e(this.action, action.action) && Intrinsics.m123810e(this.analytics, action.analytics);
        }

        public int hashCode() {
            return (this.action.hashCode() * 31) + this.analytics.hashCode();
        }

        @NotNull
        public String toString() {
            return "Action(action=" + this.action + ", analytics=" + this.analytics + ")";
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Action(@NotNull AbstractC86171a action, @NotNull List<UniversalProfileAnalyticEvent> analytics) {
            super(null);
            Intrinsics.checkNotNullParameter(action, "action");
            Intrinsics.checkNotNullParameter(analytics, "analytics");
            this.action = action;
            this.analytics = analytics;
        }
    }

    public AbstractC86175e() {
    }
}
