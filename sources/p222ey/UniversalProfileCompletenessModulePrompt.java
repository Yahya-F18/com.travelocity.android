package p222ey;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys;
import com.salesforce.marketingcloud.notifications.NotificationMessage;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import ma.InterfaceC46486m0;
import md0.ku4;
import org.jetbrains.annotations.NotNull;
import tm.UniversalProfileImpressionAnalyticEvent;

/* compiled from: UniversalProfileCompletenessModulePrompt.kt */
@Metadata(m122959d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0016\b\u0087\b\u0018\u00002\u00020\u0001:\u0004\u001b$,(BG\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0002\u0012\u0006\u0010\u0007\u001a\u00020\u0002\u0012\u0006\u0010\t\u001a\u00020\b\u0012\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\n\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\r¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0011\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0014\u001a\u00020\u0013HÖ\u0001¢\u0006\u0004\b\u0014\u0010\u0015J\u001a\u0010\u0019\u001a\u00020\u00182\b\u0010\u0017\u001a\u0004\u0018\u00010\u0016HÖ\u0003¢\u0006\u0004\b\u0019\u0010\u001aR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001d\u0010\u0012R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b \u0010!R\u0017\u0010\u0006\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b \u0010\u001c\u001a\u0004\b\u001e\u0010\u0012R\u0017\u0010\u0007\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001d\u0010\u001c\u001a\u0004\b\u001b\u0010\u0012R\u0017\u0010\t\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b\"\u0010#\u001a\u0004\b$\u0010%R\u001d\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\n8\u0006¢\u0006\f\n\u0004\b&\u0010'\u001a\u0004\b(\u0010)R\u0019\u0010\u000e\u001a\u0004\u0018\u00010\r8\u0006¢\u0006\f\n\u0004\b*\u0010+\u001a\u0004\b,\u0010-¨\u0006."}, m122960d2 = {"Ley/u2;", "Lma/m0;", "", "__typename", "Lmd0/ku4;", "type", "title", NotificationMessage.NOTIF_KEY_SUB_TITLE, "Ley/u2$d;", "graphic", "", "Ley/u2$c;", OTUXParamsKeys.OT_UX_BUTTONS, "Ley/u2$a;", "action", "<init>", "(Ljava/lang/String;Lmd0/ku4;Ljava/lang/String;Ljava/lang/String;Ley/u2$d;Ljava/util/List;Ley/u2$a;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "d", "Ljava/lang/String;", "g", "e", "Lmd0/ku4;", PhoneLaunchActivity.TAG, "()Lmd0/ku4;", "h", "Ley/u2$d;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()Ley/u2$d;", "i", "Ljava/util/List;", "b", "()Ljava/util/List;", "j", "Ley/u2$a;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ley/u2$a;", "customer-profile_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: ey.u2, reason: from toString */
/* loaded from: classes15.dex */
public final /* data */ class UniversalProfileCompletenessModulePrompt implements InterfaceC46486m0 {

    /* renamed from: d, reason: from kotlin metadata and from toString */
    @NotNull
    public final String __typename;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    @NotNull
    public final ku4 type;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    @NotNull
    public final String title;

    /* renamed from: g, reason: from kotlin metadata and from toString */
    @NotNull
    public final String subtitle;

    /* renamed from: h, reason: from kotlin metadata and from toString */
    @NotNull
    public final Graphic graphic;

    /* renamed from: i, reason: from kotlin metadata and from toString */
    @NotNull
    public final List<Button> buttons;

    /* renamed from: j, reason: from kotlin metadata and from toString */
    public final Action action;

    /* compiled from: UniversalProfileCompletenessModulePrompt.kt */
    @Metadata(m122959d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u001d\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\t\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\nR\u001d\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0012\u0010\u0016¨\u0006\u0017"}, m122960d2 = {"Ley/u2$a;", "", "", "__typename", "", "Ley/u2$b;", "analytics", "<init>", "(Ljava/lang/String;Ljava/util/List;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Ljava/util/List;", "()Ljava/util/List;", "customer-profile_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: ey.u2$a, reason: from toString */
    public static final /* data */ class Action {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final List<Analytic> analytics;

        public Action(@NotNull String __typename, @NotNull List<Analytic> analytics) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(analytics, "analytics");
            this.__typename = __typename;
            this.analytics = analytics;
        }

        @NotNull
        /* renamed from: a */
        public final List<Analytic> m77323a() {
            return this.analytics;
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
            if (!(other instanceof Action)) {
                return false;
            }
            Action action = (Action) other;
            return Intrinsics.m123810e(this.__typename, action.__typename) && Intrinsics.m123810e(this.analytics, action.analytics);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.analytics.hashCode();
        }

        @NotNull
        public String toString() {
            return "Action(__typename=" + this.__typename + ", analytics=" + this.analytics + ")";
        }
    }

    /* compiled from: UniversalProfileCompletenessModulePrompt.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Ley/u2$b;", "", "", "__typename", "Ltm/n8;", "universalProfileImpressionAnalyticEvent", "<init>", "(Ljava/lang/String;Ltm/n8;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Ltm/n8;", "()Ltm/n8;", "customer-profile_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: ey.u2$b, reason: from toString */
    public static final /* data */ class Analytic {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final UniversalProfileImpressionAnalyticEvent universalProfileImpressionAnalyticEvent;

        public Analytic(@NotNull String __typename, UniversalProfileImpressionAnalyticEvent universalProfileImpressionAnalyticEvent) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            this.__typename = __typename;
            this.universalProfileImpressionAnalyticEvent = universalProfileImpressionAnalyticEvent;
        }

        /* renamed from: a, reason: from getter */
        public final UniversalProfileImpressionAnalyticEvent getUniversalProfileImpressionAnalyticEvent() {
            return this.universalProfileImpressionAnalyticEvent;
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
            return Intrinsics.m123810e(this.__typename, analytic.__typename) && Intrinsics.m123810e(this.universalProfileImpressionAnalyticEvent, analytic.universalProfileImpressionAnalyticEvent);
        }

        public int hashCode() {
            int iHashCode = this.__typename.hashCode() * 31;
            UniversalProfileImpressionAnalyticEvent universalProfileImpressionAnalyticEvent = this.universalProfileImpressionAnalyticEvent;
            return iHashCode + (universalProfileImpressionAnalyticEvent == null ? 0 : universalProfileImpressionAnalyticEvent.hashCode());
        }

        @NotNull
        public String toString() {
            return "Analytic(__typename=" + this.__typename + ", universalProfileImpressionAnalyticEvent=" + this.universalProfileImpressionAnalyticEvent + ")";
        }
    }

    /* compiled from: UniversalProfileCompletenessModulePrompt.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Ley/u2$c;", "", "", "__typename", "Ley/i;", "profileCompletenessButton", "<init>", "(Ljava/lang/String;Ley/i;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Ley/i;", "()Ley/i;", "customer-profile_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: ey.u2$c, reason: from toString */
    public static final /* data */ class Button {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final ProfileCompletenessButton profileCompletenessButton;

        public Button(@NotNull String __typename, @NotNull ProfileCompletenessButton profileCompletenessButton) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(profileCompletenessButton, "profileCompletenessButton");
            this.__typename = __typename;
            this.profileCompletenessButton = profileCompletenessButton;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final ProfileCompletenessButton getProfileCompletenessButton() {
            return this.profileCompletenessButton;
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
            return Intrinsics.m123810e(this.__typename, button.__typename) && Intrinsics.m123810e(this.profileCompletenessButton, button.profileCompletenessButton);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.profileCompletenessButton.hashCode();
        }

        @NotNull
        public String toString() {
            return "Button(__typename=" + this.__typename + ", profileCompletenessButton=" + this.profileCompletenessButton + ")";
        }
    }

    /* compiled from: UniversalProfileCompletenessModulePrompt.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Ley/u2$d;", "", "", "__typename", "Ley/g;", "graphic", "<init>", "(Ljava/lang/String;Ley/g;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Ley/g;", "()Ley/g;", "customer-profile_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: ey.u2$d, reason: from toString */
    public static final /* data */ class Graphic {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final p222ey.Graphic graphic;

        public Graphic(@NotNull String __typename, @NotNull p222ey.Graphic graphic) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(graphic, "graphic");
            this.__typename = __typename;
            this.graphic = graphic;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final p222ey.Graphic getGraphic() {
            return this.graphic;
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
            if (!(other instanceof Graphic)) {
                return false;
            }
            Graphic graphic = (Graphic) other;
            return Intrinsics.m123810e(this.__typename, graphic.__typename) && Intrinsics.m123810e(this.graphic, graphic.graphic);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.graphic.hashCode();
        }

        @NotNull
        public String toString() {
            return "Graphic(__typename=" + this.__typename + ", graphic=" + this.graphic + ")";
        }
    }

    public UniversalProfileCompletenessModulePrompt(@NotNull String __typename, @NotNull ku4 type, @NotNull String title, @NotNull String subtitle, @NotNull Graphic graphic, @NotNull List<Button> buttons, Action action) {
        Intrinsics.checkNotNullParameter(__typename, "__typename");
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(subtitle, "subtitle");
        Intrinsics.checkNotNullParameter(graphic, "graphic");
        Intrinsics.checkNotNullParameter(buttons, "buttons");
        this.__typename = __typename;
        this.type = type;
        this.title = title;
        this.subtitle = subtitle;
        this.graphic = graphic;
        this.buttons = buttons;
        this.action = action;
    }

    /* renamed from: a, reason: from getter */
    public final Action getAction() {
        return this.action;
    }

    @NotNull
    /* renamed from: b */
    public final List<Button> m77317b() {
        return this.buttons;
    }

    @NotNull
    /* renamed from: c, reason: from getter */
    public final Graphic getGraphic() {
        return this.graphic;
    }

    @NotNull
    /* renamed from: d, reason: from getter */
    public final String getSubtitle() {
        return this.subtitle;
    }

    @NotNull
    /* renamed from: e, reason: from getter */
    public final String getTitle() {
        return this.title;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof UniversalProfileCompletenessModulePrompt)) {
            return false;
        }
        UniversalProfileCompletenessModulePrompt universalProfileCompletenessModulePrompt = (UniversalProfileCompletenessModulePrompt) other;
        return Intrinsics.m123810e(this.__typename, universalProfileCompletenessModulePrompt.__typename) && this.type == universalProfileCompletenessModulePrompt.type && Intrinsics.m123810e(this.title, universalProfileCompletenessModulePrompt.title) && Intrinsics.m123810e(this.subtitle, universalProfileCompletenessModulePrompt.subtitle) && Intrinsics.m123810e(this.graphic, universalProfileCompletenessModulePrompt.graphic) && Intrinsics.m123810e(this.buttons, universalProfileCompletenessModulePrompt.buttons) && Intrinsics.m123810e(this.action, universalProfileCompletenessModulePrompt.action);
    }

    @NotNull
    /* renamed from: f, reason: from getter */
    public final ku4 getType() {
        return this.type;
    }

    @NotNull
    /* renamed from: g, reason: from getter */
    public final String get__typename() {
        return this.__typename;
    }

    public int hashCode() {
        int iHashCode = ((((((((((this.__typename.hashCode() * 31) + this.type.hashCode()) * 31) + this.title.hashCode()) * 31) + this.subtitle.hashCode()) * 31) + this.graphic.hashCode()) * 31) + this.buttons.hashCode()) * 31;
        Action action = this.action;
        return iHashCode + (action == null ? 0 : action.hashCode());
    }

    @NotNull
    public String toString() {
        return "UniversalProfileCompletenessModulePrompt(__typename=" + this.__typename + ", type=" + this.type + ", title=" + this.title + ", subtitle=" + this.subtitle + ", graphic=" + this.graphic + ", buttons=" + this.buttons + ", action=" + this.action + ")";
    }
}
