package bo;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.salesforce.marketingcloud.notifications.NotificationMessage;
import ge.EgdsErrorSummary;
import ge.EgdsTextWrapper;
import java.util.List;
import ke.UiPrimaryButton;
import ke.UiSecondaryButton;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import ma.InterfaceC46486m0;
import md0.tg0;
import md0.vg0;
import org.jetbrains.annotations.NotNull;
import p746xn.DirectFeedbackMultiSelectGroup;
import p746xn.DirectFeedbackRadioGroup;
import p816zn.DirectFeedbackInputField;
import vn.DFNextPageAction;
import vn.DFPreviousPageAction;
import vn.DFSubmitAction;

/* compiled from: DirectFeedbackPageFragment.kt */
@Metadata(m122959d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0014\b\u0087\b\u0018\u00002\u00020\u0001:\u0006% #0-\u0014Bi\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u0007\u0012\u000e\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\u0007\u0012\u000e\u0010\r\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u0007\u0012\u0006\u0010\u000f\u001a\u00020\u000e\u0012\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00100\u0007¢\u0006\u0004\b\u0012\u0010\u0013J\u0082\u0001\u0010\u0014\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00052\u000e\b\u0002\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u00072\u0010\b\u0002\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\u00072\u0010\b\u0002\u0010\r\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u00072\b\b\u0002\u0010\u000f\u001a\u00020\u000e2\u000e\b\u0002\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00100\u0007HÆ\u0001¢\u0006\u0004\b\u0014\u0010\u0015J\u0010\u0010\u0016\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0016\u0010\u0017J\u0010\u0010\u0019\u001a\u00020\u0018HÖ\u0001¢\u0006\u0004\b\u0019\u0010\u001aJ\u001a\u0010\u001e\u001a\u00020\u001d2\b\u0010\u001c\u001a\u0004\u0018\u00010\u001bHÖ\u0003¢\u0006\u0004\b\u001e\u0010\u001fR\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b \u0010!\u001a\u0004\b\"\u0010\u0017R\u0019\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b#\u0010!\u001a\u0004\b$\u0010\u0017R\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0006¢\u0006\f\n\u0004\b%\u0010&\u001a\u0004\b'\u0010(R\u001d\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u00078\u0006¢\u0006\f\n\u0004\b)\u0010*\u001a\u0004\b%\u0010+R\u001f\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\u00078\u0006¢\u0006\f\n\u0004\b\"\u0010*\u001a\u0004\b)\u0010+R\u001f\u0010\r\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u00078\u0006¢\u0006\f\n\u0004\b'\u0010*\u001a\u0004\b \u0010+R\u0017\u0010\u000f\u001a\u00020\u000e8\u0006¢\u0006\f\n\u0004\b$\u0010,\u001a\u0004\b-\u0010.R\u001d\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00100\u00078\u0006¢\u0006\f\n\u0004\b/\u0010*\u001a\u0004\b#\u0010+¨\u00061"}, m122960d2 = {"Lbo/a;", "Lma/m0;", "", "id", "title", "Lbo/a$f;", NotificationMessage.NOTIF_KEY_SUB_TITLE, "", "Lbo/a$d;", "elements", "Lbo/a$e;", "footer", "Lbo/a$b;", "commands", "Lmd0/tg0;", "commandOrientation", "Lbo/a$c;", "displayConditions", "<init>", "(Ljava/lang/String;Ljava/lang/String;Lbo/a$f;Ljava/util/List;Ljava/util/List;Ljava/util/List;Lmd0/tg0;Ljava/util/List;)V", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ljava/lang/String;Ljava/lang/String;Lbo/a$f;Ljava/util/List;Ljava/util/List;Ljava/util/List;Lmd0/tg0;Ljava/util/List;)Lbo/a;", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "d", "Ljava/lang/String;", "h", "e", "j", PhoneLaunchActivity.TAG, "Lbo/a$f;", "i", "()Lbo/a$f;", "g", "Ljava/util/List;", "()Ljava/util/List;", "Lmd0/tg0;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()Lmd0/tg0;", "k", "b", "direct-feedback_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: bo.a, reason: from toString */
/* loaded from: classes14.dex */
public final /* data */ class DirectFeedbackPageFragment implements InterfaceC46486m0 {

    /* renamed from: d, reason: from kotlin metadata and from toString */
    public final String id;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    public final String title;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    public final Subtitle subtitle;

    /* renamed from: g, reason: from kotlin metadata and from toString */
    @NotNull
    public final List<Element> elements;

    /* renamed from: h, reason: from kotlin metadata and from toString */
    public final List<Footer> footer;

    /* renamed from: i, reason: from kotlin metadata and from toString */
    public final List<Command> commands;

    /* renamed from: j, reason: from kotlin metadata and from toString */
    @NotNull
    public final tg0 commandOrientation;

    /* renamed from: k, reason: from kotlin metadata and from toString */
    @NotNull
    public final List<DisplayCondition> displayConditions;

    /* compiled from: DirectFeedbackPageFragment.kt */
    @Metadata(m122959d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u000e\b\u0087\b\u0018\u00002\u00020\u0001B-\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\f\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000f\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u001a\u0010\u0013\u001a\u00020\u00122\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0013\u0010\u0014R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\rR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u0015\u0010\u001aR\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u0018\u0010\u001dR\u0019\u0010\t\u001a\u0004\u0018\u00010\b8\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u001e\u001a\u0004\b\u001b\u0010\u001f¨\u0006 "}, m122960d2 = {"Lbo/a$a;", "", "", "__typename", "Lvn/a;", "dFNextPageAction", "Lvn/d;", "dFPreviousPageAction", "Lvn/g;", "dFSubmitAction", "<init>", "(Ljava/lang/String;Lvn/a;Lvn/d;Lvn/g;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "d", "b", "Lvn/a;", "()Lvn/a;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Lvn/d;", "()Lvn/d;", "Lvn/g;", "()Lvn/g;", "direct-feedback_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: bo.a$a, reason: from toString */
    public static final /* data */ class Action {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final DFNextPageAction dFNextPageAction;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        public final DFPreviousPageAction dFPreviousPageAction;

        /* renamed from: d, reason: from kotlin metadata and from toString */
        public final DFSubmitAction dFSubmitAction;

        public Action(@NotNull String __typename, DFNextPageAction dFNextPageAction, DFPreviousPageAction dFPreviousPageAction, DFSubmitAction dFSubmitAction) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            this.__typename = __typename;
            this.dFNextPageAction = dFNextPageAction;
            this.dFPreviousPageAction = dFPreviousPageAction;
            this.dFSubmitAction = dFSubmitAction;
        }

        /* renamed from: a, reason: from getter */
        public final DFNextPageAction getDFNextPageAction() {
            return this.dFNextPageAction;
        }

        /* renamed from: b, reason: from getter */
        public final DFPreviousPageAction getDFPreviousPageAction() {
            return this.dFPreviousPageAction;
        }

        /* renamed from: c, reason: from getter */
        public final DFSubmitAction getDFSubmitAction() {
            return this.dFSubmitAction;
        }

        @NotNull
        /* renamed from: d, reason: from getter */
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
            return Intrinsics.m123810e(this.__typename, action.__typename) && Intrinsics.m123810e(this.dFNextPageAction, action.dFNextPageAction) && Intrinsics.m123810e(this.dFPreviousPageAction, action.dFPreviousPageAction) && Intrinsics.m123810e(this.dFSubmitAction, action.dFSubmitAction);
        }

        public int hashCode() {
            int iHashCode = this.__typename.hashCode() * 31;
            DFNextPageAction dFNextPageAction = this.dFNextPageAction;
            int iHashCode2 = (iHashCode + (dFNextPageAction == null ? 0 : dFNextPageAction.hashCode())) * 31;
            DFPreviousPageAction dFPreviousPageAction = this.dFPreviousPageAction;
            int iHashCode3 = (iHashCode2 + (dFPreviousPageAction == null ? 0 : dFPreviousPageAction.hashCode())) * 31;
            DFSubmitAction dFSubmitAction = this.dFSubmitAction;
            return iHashCode3 + (dFSubmitAction != null ? dFSubmitAction.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "Action(__typename=" + this.__typename + ", dFNextPageAction=" + this.dFNextPageAction + ", dFPreviousPageAction=" + this.dFPreviousPageAction + ", dFSubmitAction=" + this.dFSubmitAction + ")";
        }
    }

    /* compiled from: DirectFeedbackPageFragment.kt */
    @Metadata(m122959d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0011\b\u0087\b\u0018\u00002\u00020\u0001B-\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\n\u0010\u000bJ>\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\bHÆ\u0001¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000e\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0011\u001a\u00020\u0010HÖ\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u001a\u0010\u0015\u001a\u00020\u00142\b\u0010\u0013\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0015\u0010\u0016R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\f\u0010\u0017\u001a\u0004\b\u0018\u0010\u000fR\"\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0019\u0010\u001a\u0012\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001b\u0010\u001cR\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u001f\u001a\u0004\b \u0010!R\u0019\u0010\t\u001a\u0004\u0018\u00010\b8\u0006¢\u0006\f\n\u0004\b \u0010\"\u001a\u0004\b#\u0010$¨\u0006%"}, m122960d2 = {"Lbo/a$b;", "", "", "__typename", "Lbo/a$a;", "action", "Lke/w3;", "uiPrimaryButton", "Lke/c4;", "uiSecondaryButton", "<init>", "(Ljava/lang/String;Lbo/a$a;Lke/w3;Lke/c4;)V", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ljava/lang/String;Lbo/a$a;Lke/w3;Lke/c4;)Lbo/a$b;", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", PhoneLaunchActivity.TAG, "b", "Lbo/a$a;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()Lbo/a$a;", "getAction$annotations", "()V", "Lke/w3;", "d", "()Lke/w3;", "Lke/c4;", "e", "()Lke/c4;", "direct-feedback_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: bo.a$b, reason: from toString */
    public static final /* data */ class Command {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final Action action;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        public final UiPrimaryButton uiPrimaryButton;

        /* renamed from: d, reason: from kotlin metadata and from toString */
        public final UiSecondaryButton uiSecondaryButton;

        public Command(@NotNull String __typename, Action action, UiPrimaryButton uiPrimaryButton, UiSecondaryButton uiSecondaryButton) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            this.__typename = __typename;
            this.action = action;
            this.uiPrimaryButton = uiPrimaryButton;
            this.uiSecondaryButton = uiSecondaryButton;
        }

        /* renamed from: b */
        public static /* synthetic */ Command m29190b(Command command, String str, Action action, UiPrimaryButton uiPrimaryButton, UiSecondaryButton uiSecondaryButton, int i14, Object obj) {
            if ((i14 & 1) != 0) {
                str = command.__typename;
            }
            if ((i14 & 2) != 0) {
                action = command.action;
            }
            if ((i14 & 4) != 0) {
                uiPrimaryButton = command.uiPrimaryButton;
            }
            if ((i14 & 8) != 0) {
                uiSecondaryButton = command.uiSecondaryButton;
            }
            return command.m29191a(str, action, uiPrimaryButton, uiSecondaryButton);
        }

        @NotNull
        /* renamed from: a */
        public final Command m29191a(@NotNull String __typename, Action action, UiPrimaryButton uiPrimaryButton, UiSecondaryButton uiSecondaryButton) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            return new Command(__typename, action, uiPrimaryButton, uiSecondaryButton);
        }

        /* renamed from: c, reason: from getter */
        public final Action getAction() {
            return this.action;
        }

        /* renamed from: d, reason: from getter */
        public final UiPrimaryButton getUiPrimaryButton() {
            return this.uiPrimaryButton;
        }

        /* renamed from: e, reason: from getter */
        public final UiSecondaryButton getUiSecondaryButton() {
            return this.uiSecondaryButton;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Command)) {
                return false;
            }
            Command command = (Command) other;
            return Intrinsics.m123810e(this.__typename, command.__typename) && Intrinsics.m123810e(this.action, command.action) && Intrinsics.m123810e(this.uiPrimaryButton, command.uiPrimaryButton) && Intrinsics.m123810e(this.uiSecondaryButton, command.uiSecondaryButton);
        }

        @NotNull
        /* renamed from: f, reason: from getter */
        public final String get__typename() {
            return this.__typename;
        }

        public int hashCode() {
            int iHashCode = this.__typename.hashCode() * 31;
            Action action = this.action;
            int iHashCode2 = (iHashCode + (action == null ? 0 : action.hashCode())) * 31;
            UiPrimaryButton uiPrimaryButton = this.uiPrimaryButton;
            int iHashCode3 = (iHashCode2 + (uiPrimaryButton == null ? 0 : uiPrimaryButton.hashCode())) * 31;
            UiSecondaryButton uiSecondaryButton = this.uiSecondaryButton;
            return iHashCode3 + (uiSecondaryButton != null ? uiSecondaryButton.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "Command(__typename=" + this.__typename + ", action=" + this.action + ", uiPrimaryButton=" + this.uiPrimaryButton + ", uiSecondaryButton=" + this.uiSecondaryButton + ")";
        }
    }

    /* compiled from: DirectFeedbackPageFragment.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\t\b\u0087\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\t\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0012\u0010\u0014R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0015\u0010\nR\u0017\u0010\u0006\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0016\u001a\u0004\b\u0017\u0010\n¨\u0006\u0018"}, m122960d2 = {"Lbo/a$c;", "", "Lmd0/vg0;", "conditionType", "", "expectedValue", "fieldId", "<init>", "(Lmd0/vg0;Ljava/lang/String;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lmd0/vg0;", "()Lmd0/vg0;", "b", "Ljava/lang/String;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "direct-feedback_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: bo.a$c, reason: from toString */
    public static final /* data */ class DisplayCondition {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final vg0 conditionType;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final String expectedValue;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        @NotNull
        public final String fieldId;

        public DisplayCondition(@NotNull vg0 conditionType, @NotNull String expectedValue, @NotNull String fieldId) {
            Intrinsics.checkNotNullParameter(conditionType, "conditionType");
            Intrinsics.checkNotNullParameter(expectedValue, "expectedValue");
            Intrinsics.checkNotNullParameter(fieldId, "fieldId");
            this.conditionType = conditionType;
            this.expectedValue = expectedValue;
            this.fieldId = fieldId;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final vg0 getConditionType() {
            return this.conditionType;
        }

        @NotNull
        /* renamed from: b, reason: from getter */
        public final String getExpectedValue() {
            return this.expectedValue;
        }

        @NotNull
        /* renamed from: c, reason: from getter */
        public final String getFieldId() {
            return this.fieldId;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof DisplayCondition)) {
                return false;
            }
            DisplayCondition displayCondition = (DisplayCondition) other;
            return this.conditionType == displayCondition.conditionType && Intrinsics.m123810e(this.expectedValue, displayCondition.expectedValue) && Intrinsics.m123810e(this.fieldId, displayCondition.fieldId);
        }

        public int hashCode() {
            return (((this.conditionType.hashCode() * 31) + this.expectedValue.hashCode()) * 31) + this.fieldId.hashCode();
        }

        @NotNull
        public String toString() {
            return "DisplayCondition(conditionType=" + this.conditionType + ", expectedValue=" + this.expectedValue + ", fieldId=" + this.fieldId + ")";
        }
    }

    /* compiled from: DirectFeedbackPageFragment.kt */
    @Metadata(m122959d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u001b\b\u0087\b\u0018\u00002\u00020\u0001BU\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\n\u0012\b\u0010\r\u001a\u0004\u0018\u00010\f\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\u000e\u0012\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010¢\u0006\u0004\b\u0012\u0010\u0013Jn\u0010\u0014\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\n2\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\f2\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u000e2\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u0010HÆ\u0001¢\u0006\u0004\b\u0014\u0010\u0015J\u0010\u0010\u0016\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0016\u0010\u0017J\u0010\u0010\u0019\u001a\u00020\u0018HÖ\u0001¢\u0006\u0004\b\u0019\u0010\u001aJ\u001a\u0010\u001d\u001a\u00020\u001c2\b\u0010\u001b\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u001d\u0010\u001eR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u001f\u001a\u0004\b \u0010\u0017R\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b!\u0010\"\u001a\u0004\b#\u0010$R\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b%\u0010&\u001a\u0004\b'\u0010(R\u0019\u0010\t\u001a\u0004\u0018\u00010\b8\u0006¢\u0006\f\n\u0004\b)\u0010*\u001a\u0004\b+\u0010,R\u0019\u0010\u000b\u001a\u0004\u0018\u00010\n8\u0006¢\u0006\f\n\u0004\b-\u0010.\u001a\u0004\b-\u0010/R\u0019\u0010\r\u001a\u0004\u0018\u00010\f8\u0006¢\u0006\f\n\u0004\b0\u00101\u001a\u0004\b0\u00102R\u0019\u0010\u000f\u001a\u0004\u0018\u00010\u000e8\u0006¢\u0006\f\n\u0004\b'\u00103\u001a\u0004\b)\u00104R\u0019\u0010\u0011\u001a\u0004\u0018\u00010\u00108\u0006¢\u0006\f\n\u0004\b#\u00105\u001a\u0004\b%\u00106¨\u00067"}, m122960d2 = {"Lbo/a$d;", "", "", "__typename", "Lge/t2;", "egdsErrorSummary", "Lbo/q;", "directFeedbackTextListFragment", "Lge/sa;", "egdsTextWrapper", "Lxn/e;", "directFeedbackRadioGroup", "Lbo/l;", "directFeedbackTextArea", "Lxn/a;", "directFeedbackMultiSelectGroup", "Lzn/a;", "directFeedbackInputField", "<init>", "(Ljava/lang/String;Lge/t2;Lbo/q;Lge/sa;Lxn/e;Lbo/l;Lxn/a;Lzn/a;)V", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ljava/lang/String;Lge/t2;Lbo/q;Lge/sa;Lxn/e;Lbo/l;Lxn/a;Lzn/a;)Lbo/a$d;", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "j", "b", "Lge/t2;", "h", "()Lge/t2;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Lbo/q;", "g", "()Lbo/q;", "d", "Lge/sa;", "i", "()Lge/sa;", "e", "Lxn/e;", "()Lxn/e;", PhoneLaunchActivity.TAG, "Lbo/l;", "()Lbo/l;", "Lxn/a;", "()Lxn/a;", "Lzn/a;", "()Lzn/a;", "direct-feedback_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: bo.a$d, reason: from toString */
    public static final /* data */ class Element {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final EgdsErrorSummary egdsErrorSummary;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        public final DirectFeedbackTextListFragment directFeedbackTextListFragment;

        /* renamed from: d, reason: from kotlin metadata and from toString */
        public final EgdsTextWrapper egdsTextWrapper;

        /* renamed from: e, reason: from kotlin metadata and from toString */
        public final DirectFeedbackRadioGroup directFeedbackRadioGroup;

        /* renamed from: f, reason: from kotlin metadata and from toString */
        public final DirectFeedbackTextArea directFeedbackTextArea;

        /* renamed from: g, reason: from kotlin metadata and from toString */
        public final DirectFeedbackMultiSelectGroup directFeedbackMultiSelectGroup;

        /* renamed from: h, reason: from kotlin metadata and from toString */
        public final DirectFeedbackInputField directFeedbackInputField;

        public Element(@NotNull String __typename, EgdsErrorSummary egdsErrorSummary, DirectFeedbackTextListFragment directFeedbackTextListFragment, EgdsTextWrapper egdsTextWrapper, DirectFeedbackRadioGroup directFeedbackRadioGroup, DirectFeedbackTextArea directFeedbackTextArea, DirectFeedbackMultiSelectGroup directFeedbackMultiSelectGroup, DirectFeedbackInputField directFeedbackInputField) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            this.__typename = __typename;
            this.egdsErrorSummary = egdsErrorSummary;
            this.directFeedbackTextListFragment = directFeedbackTextListFragment;
            this.egdsTextWrapper = egdsTextWrapper;
            this.directFeedbackRadioGroup = directFeedbackRadioGroup;
            this.directFeedbackTextArea = directFeedbackTextArea;
            this.directFeedbackMultiSelectGroup = directFeedbackMultiSelectGroup;
            this.directFeedbackInputField = directFeedbackInputField;
        }

        /* renamed from: b */
        public static /* synthetic */ Element m29199b(Element element, String str, EgdsErrorSummary egdsErrorSummary, DirectFeedbackTextListFragment directFeedbackTextListFragment, EgdsTextWrapper egdsTextWrapper, DirectFeedbackRadioGroup directFeedbackRadioGroup, DirectFeedbackTextArea directFeedbackTextArea, DirectFeedbackMultiSelectGroup directFeedbackMultiSelectGroup, DirectFeedbackInputField directFeedbackInputField, int i14, Object obj) {
            if ((i14 & 1) != 0) {
                str = element.__typename;
            }
            if ((i14 & 2) != 0) {
                egdsErrorSummary = element.egdsErrorSummary;
            }
            if ((i14 & 4) != 0) {
                directFeedbackTextListFragment = element.directFeedbackTextListFragment;
            }
            if ((i14 & 8) != 0) {
                egdsTextWrapper = element.egdsTextWrapper;
            }
            if ((i14 & 16) != 0) {
                directFeedbackRadioGroup = element.directFeedbackRadioGroup;
            }
            if ((i14 & 32) != 0) {
                directFeedbackTextArea = element.directFeedbackTextArea;
            }
            if ((i14 & 64) != 0) {
                directFeedbackMultiSelectGroup = element.directFeedbackMultiSelectGroup;
            }
            if ((i14 & 128) != 0) {
                directFeedbackInputField = element.directFeedbackInputField;
            }
            DirectFeedbackMultiSelectGroup directFeedbackMultiSelectGroup2 = directFeedbackMultiSelectGroup;
            DirectFeedbackInputField directFeedbackInputField2 = directFeedbackInputField;
            DirectFeedbackRadioGroup directFeedbackRadioGroup2 = directFeedbackRadioGroup;
            DirectFeedbackTextArea directFeedbackTextArea2 = directFeedbackTextArea;
            return element.m29200a(str, egdsErrorSummary, directFeedbackTextListFragment, egdsTextWrapper, directFeedbackRadioGroup2, directFeedbackTextArea2, directFeedbackMultiSelectGroup2, directFeedbackInputField2);
        }

        @NotNull
        /* renamed from: a */
        public final Element m29200a(@NotNull String __typename, EgdsErrorSummary egdsErrorSummary, DirectFeedbackTextListFragment directFeedbackTextListFragment, EgdsTextWrapper egdsTextWrapper, DirectFeedbackRadioGroup directFeedbackRadioGroup, DirectFeedbackTextArea directFeedbackTextArea, DirectFeedbackMultiSelectGroup directFeedbackMultiSelectGroup, DirectFeedbackInputField directFeedbackInputField) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            return new Element(__typename, egdsErrorSummary, directFeedbackTextListFragment, egdsTextWrapper, directFeedbackRadioGroup, directFeedbackTextArea, directFeedbackMultiSelectGroup, directFeedbackInputField);
        }

        /* renamed from: c, reason: from getter */
        public final DirectFeedbackInputField getDirectFeedbackInputField() {
            return this.directFeedbackInputField;
        }

        /* renamed from: d, reason: from getter */
        public final DirectFeedbackMultiSelectGroup getDirectFeedbackMultiSelectGroup() {
            return this.directFeedbackMultiSelectGroup;
        }

        /* renamed from: e, reason: from getter */
        public final DirectFeedbackRadioGroup getDirectFeedbackRadioGroup() {
            return this.directFeedbackRadioGroup;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Element)) {
                return false;
            }
            Element element = (Element) other;
            return Intrinsics.m123810e(this.__typename, element.__typename) && Intrinsics.m123810e(this.egdsErrorSummary, element.egdsErrorSummary) && Intrinsics.m123810e(this.directFeedbackTextListFragment, element.directFeedbackTextListFragment) && Intrinsics.m123810e(this.egdsTextWrapper, element.egdsTextWrapper) && Intrinsics.m123810e(this.directFeedbackRadioGroup, element.directFeedbackRadioGroup) && Intrinsics.m123810e(this.directFeedbackTextArea, element.directFeedbackTextArea) && Intrinsics.m123810e(this.directFeedbackMultiSelectGroup, element.directFeedbackMultiSelectGroup) && Intrinsics.m123810e(this.directFeedbackInputField, element.directFeedbackInputField);
        }

        /* renamed from: f, reason: from getter */
        public final DirectFeedbackTextArea getDirectFeedbackTextArea() {
            return this.directFeedbackTextArea;
        }

        /* renamed from: g, reason: from getter */
        public final DirectFeedbackTextListFragment getDirectFeedbackTextListFragment() {
            return this.directFeedbackTextListFragment;
        }

        /* renamed from: h, reason: from getter */
        public final EgdsErrorSummary getEgdsErrorSummary() {
            return this.egdsErrorSummary;
        }

        public int hashCode() {
            int iHashCode = this.__typename.hashCode() * 31;
            EgdsErrorSummary egdsErrorSummary = this.egdsErrorSummary;
            int iHashCode2 = (iHashCode + (egdsErrorSummary == null ? 0 : egdsErrorSummary.hashCode())) * 31;
            DirectFeedbackTextListFragment directFeedbackTextListFragment = this.directFeedbackTextListFragment;
            int iHashCode3 = (iHashCode2 + (directFeedbackTextListFragment == null ? 0 : directFeedbackTextListFragment.hashCode())) * 31;
            EgdsTextWrapper egdsTextWrapper = this.egdsTextWrapper;
            int iHashCode4 = (iHashCode3 + (egdsTextWrapper == null ? 0 : egdsTextWrapper.hashCode())) * 31;
            DirectFeedbackRadioGroup directFeedbackRadioGroup = this.directFeedbackRadioGroup;
            int iHashCode5 = (iHashCode4 + (directFeedbackRadioGroup == null ? 0 : directFeedbackRadioGroup.hashCode())) * 31;
            DirectFeedbackTextArea directFeedbackTextArea = this.directFeedbackTextArea;
            int iHashCode6 = (iHashCode5 + (directFeedbackTextArea == null ? 0 : directFeedbackTextArea.hashCode())) * 31;
            DirectFeedbackMultiSelectGroup directFeedbackMultiSelectGroup = this.directFeedbackMultiSelectGroup;
            int iHashCode7 = (iHashCode6 + (directFeedbackMultiSelectGroup == null ? 0 : directFeedbackMultiSelectGroup.hashCode())) * 31;
            DirectFeedbackInputField directFeedbackInputField = this.directFeedbackInputField;
            return iHashCode7 + (directFeedbackInputField != null ? directFeedbackInputField.hashCode() : 0);
        }

        /* renamed from: i, reason: from getter */
        public final EgdsTextWrapper getEgdsTextWrapper() {
            return this.egdsTextWrapper;
        }

        @NotNull
        /* renamed from: j, reason: from getter */
        public final String get__typename() {
            return this.__typename;
        }

        @NotNull
        public String toString() {
            return "Element(__typename=" + this.__typename + ", egdsErrorSummary=" + this.egdsErrorSummary + ", directFeedbackTextListFragment=" + this.directFeedbackTextListFragment + ", egdsTextWrapper=" + this.egdsTextWrapper + ", directFeedbackRadioGroup=" + this.directFeedbackRadioGroup + ", directFeedbackTextArea=" + this.directFeedbackTextArea + ", directFeedbackMultiSelectGroup=" + this.directFeedbackMultiSelectGroup + ", directFeedbackInputField=" + this.directFeedbackInputField + ")";
        }
    }

    /* compiled from: DirectFeedbackPageFragment.kt */
    @Metadata(m122959d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u000e\b\u0087\b\u0018\u00002\u00020\u0001B-\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\f\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000f\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u001a\u0010\u0013\u001a\u00020\u00122\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0013\u0010\u0014R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\rR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u0018\u0010\u001aR\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u0015\u0010\u001dR\u0019\u0010\t\u001a\u0004\u0018\u00010\b8\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u001e\u001a\u0004\b\u001b\u0010\u001f¨\u0006 "}, m122960d2 = {"Lbo/a$e;", "", "", "__typename", "Lge/t2;", "egdsErrorSummary", "Lbo/q;", "directFeedbackTextListFragment", "Lge/sa;", "egdsTextWrapper", "<init>", "(Ljava/lang/String;Lge/t2;Lbo/q;Lge/sa;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "d", "b", "Lge/t2;", "()Lge/t2;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Lbo/q;", "()Lbo/q;", "Lge/sa;", "()Lge/sa;", "direct-feedback_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: bo.a$e, reason: from toString */
    public static final /* data */ class Footer {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final EgdsErrorSummary egdsErrorSummary;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        public final DirectFeedbackTextListFragment directFeedbackTextListFragment;

        /* renamed from: d, reason: from kotlin metadata and from toString */
        public final EgdsTextWrapper egdsTextWrapper;

        public Footer(@NotNull String __typename, EgdsErrorSummary egdsErrorSummary, DirectFeedbackTextListFragment directFeedbackTextListFragment, EgdsTextWrapper egdsTextWrapper) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            this.__typename = __typename;
            this.egdsErrorSummary = egdsErrorSummary;
            this.directFeedbackTextListFragment = directFeedbackTextListFragment;
            this.egdsTextWrapper = egdsTextWrapper;
        }

        /* renamed from: a, reason: from getter */
        public final DirectFeedbackTextListFragment getDirectFeedbackTextListFragment() {
            return this.directFeedbackTextListFragment;
        }

        /* renamed from: b, reason: from getter */
        public final EgdsErrorSummary getEgdsErrorSummary() {
            return this.egdsErrorSummary;
        }

        /* renamed from: c, reason: from getter */
        public final EgdsTextWrapper getEgdsTextWrapper() {
            return this.egdsTextWrapper;
        }

        @NotNull
        /* renamed from: d, reason: from getter */
        public final String get__typename() {
            return this.__typename;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Footer)) {
                return false;
            }
            Footer footer = (Footer) other;
            return Intrinsics.m123810e(this.__typename, footer.__typename) && Intrinsics.m123810e(this.egdsErrorSummary, footer.egdsErrorSummary) && Intrinsics.m123810e(this.directFeedbackTextListFragment, footer.directFeedbackTextListFragment) && Intrinsics.m123810e(this.egdsTextWrapper, footer.egdsTextWrapper);
        }

        public int hashCode() {
            int iHashCode = this.__typename.hashCode() * 31;
            EgdsErrorSummary egdsErrorSummary = this.egdsErrorSummary;
            int iHashCode2 = (iHashCode + (egdsErrorSummary == null ? 0 : egdsErrorSummary.hashCode())) * 31;
            DirectFeedbackTextListFragment directFeedbackTextListFragment = this.directFeedbackTextListFragment;
            int iHashCode3 = (iHashCode2 + (directFeedbackTextListFragment == null ? 0 : directFeedbackTextListFragment.hashCode())) * 31;
            EgdsTextWrapper egdsTextWrapper = this.egdsTextWrapper;
            return iHashCode3 + (egdsTextWrapper != null ? egdsTextWrapper.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "Footer(__typename=" + this.__typename + ", egdsErrorSummary=" + this.egdsErrorSummary + ", directFeedbackTextListFragment=" + this.directFeedbackTextListFragment + ", egdsTextWrapper=" + this.egdsTextWrapper + ")";
        }
    }

    /* compiled from: DirectFeedbackPageFragment.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lbo/a$f;", "", "", "__typename", "Lge/sa;", "egdsTextWrapper", "<init>", "(Ljava/lang/String;Lge/sa;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lge/sa;", "()Lge/sa;", "direct-feedback_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: bo.a$f, reason: from toString */
    public static final /* data */ class Subtitle {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final EgdsTextWrapper egdsTextWrapper;

        public Subtitle(@NotNull String __typename, @NotNull EgdsTextWrapper egdsTextWrapper) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(egdsTextWrapper, "egdsTextWrapper");
            this.__typename = __typename;
            this.egdsTextWrapper = egdsTextWrapper;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final EgdsTextWrapper getEgdsTextWrapper() {
            return this.egdsTextWrapper;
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
            if (!(other instanceof Subtitle)) {
                return false;
            }
            Subtitle subtitle = (Subtitle) other;
            return Intrinsics.m123810e(this.__typename, subtitle.__typename) && Intrinsics.m123810e(this.egdsTextWrapper, subtitle.egdsTextWrapper);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.egdsTextWrapper.hashCode();
        }

        @NotNull
        public String toString() {
            return "Subtitle(__typename=" + this.__typename + ", egdsTextWrapper=" + this.egdsTextWrapper + ")";
        }
    }

    public DirectFeedbackPageFragment(String str, String str2, Subtitle subtitle, @NotNull List<Element> elements, List<Footer> list, List<Command> list2, @NotNull tg0 commandOrientation, @NotNull List<DisplayCondition> displayConditions) {
        Intrinsics.checkNotNullParameter(elements, "elements");
        Intrinsics.checkNotNullParameter(commandOrientation, "commandOrientation");
        Intrinsics.checkNotNullParameter(displayConditions, "displayConditions");
        this.id = str;
        this.title = str2;
        this.subtitle = subtitle;
        this.elements = elements;
        this.footer = list;
        this.commands = list2;
        this.commandOrientation = commandOrientation;
        this.displayConditions = displayConditions;
    }

    /* renamed from: b */
    public static /* synthetic */ DirectFeedbackPageFragment m29176b(DirectFeedbackPageFragment directFeedbackPageFragment, String str, String str2, Subtitle subtitle, List list, List list2, List list3, tg0 tg0Var, List list4, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            str = directFeedbackPageFragment.id;
        }
        if ((i14 & 2) != 0) {
            str2 = directFeedbackPageFragment.title;
        }
        if ((i14 & 4) != 0) {
            subtitle = directFeedbackPageFragment.subtitle;
        }
        if ((i14 & 8) != 0) {
            list = directFeedbackPageFragment.elements;
        }
        if ((i14 & 16) != 0) {
            list2 = directFeedbackPageFragment.footer;
        }
        if ((i14 & 32) != 0) {
            list3 = directFeedbackPageFragment.commands;
        }
        if ((i14 & 64) != 0) {
            tg0Var = directFeedbackPageFragment.commandOrientation;
        }
        if ((i14 & 128) != 0) {
            list4 = directFeedbackPageFragment.displayConditions;
        }
        tg0 tg0Var2 = tg0Var;
        List list5 = list4;
        List list6 = list2;
        List list7 = list3;
        return directFeedbackPageFragment.m29177a(str, str2, subtitle, list, list6, list7, tg0Var2, list5);
    }

    @NotNull
    /* renamed from: a */
    public final DirectFeedbackPageFragment m29177a(String id4, String title, Subtitle subtitle, @NotNull List<Element> elements, List<Footer> footer, List<Command> commands, @NotNull tg0 commandOrientation, @NotNull List<DisplayCondition> displayConditions) {
        Intrinsics.checkNotNullParameter(elements, "elements");
        Intrinsics.checkNotNullParameter(commandOrientation, "commandOrientation");
        Intrinsics.checkNotNullParameter(displayConditions, "displayConditions");
        return new DirectFeedbackPageFragment(id4, title, subtitle, elements, footer, commands, commandOrientation, displayConditions);
    }

    @NotNull
    /* renamed from: c, reason: from getter */
    public final tg0 getCommandOrientation() {
        return this.commandOrientation;
    }

    /* renamed from: d */
    public final List<Command> m29179d() {
        return this.commands;
    }

    @NotNull
    /* renamed from: e */
    public final List<DisplayCondition> m29180e() {
        return this.displayConditions;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof DirectFeedbackPageFragment)) {
            return false;
        }
        DirectFeedbackPageFragment directFeedbackPageFragment = (DirectFeedbackPageFragment) other;
        return Intrinsics.m123810e(this.id, directFeedbackPageFragment.id) && Intrinsics.m123810e(this.title, directFeedbackPageFragment.title) && Intrinsics.m123810e(this.subtitle, directFeedbackPageFragment.subtitle) && Intrinsics.m123810e(this.elements, directFeedbackPageFragment.elements) && Intrinsics.m123810e(this.footer, directFeedbackPageFragment.footer) && Intrinsics.m123810e(this.commands, directFeedbackPageFragment.commands) && this.commandOrientation == directFeedbackPageFragment.commandOrientation && Intrinsics.m123810e(this.displayConditions, directFeedbackPageFragment.displayConditions);
    }

    @NotNull
    /* renamed from: f */
    public final List<Element> m29181f() {
        return this.elements;
    }

    /* renamed from: g */
    public final List<Footer> m29182g() {
        return this.footer;
    }

    /* renamed from: h, reason: from getter */
    public final String getId() {
        return this.id;
    }

    public int hashCode() {
        String str = this.id;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.title;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        Subtitle subtitle = this.subtitle;
        int iHashCode3 = (((iHashCode2 + (subtitle == null ? 0 : subtitle.hashCode())) * 31) + this.elements.hashCode()) * 31;
        List<Footer> list = this.footer;
        int iHashCode4 = (iHashCode3 + (list == null ? 0 : list.hashCode())) * 31;
        List<Command> list2 = this.commands;
        return ((((iHashCode4 + (list2 != null ? list2.hashCode() : 0)) * 31) + this.commandOrientation.hashCode()) * 31) + this.displayConditions.hashCode();
    }

    /* renamed from: i, reason: from getter */
    public final Subtitle getSubtitle() {
        return this.subtitle;
    }

    /* renamed from: j, reason: from getter */
    public final String getTitle() {
        return this.title;
    }

    @NotNull
    public String toString() {
        return "DirectFeedbackPageFragment(id=" + this.id + ", title=" + this.title + ", subtitle=" + this.subtitle + ", elements=" + this.elements + ", footer=" + this.footer + ", commands=" + this.commands + ", commandOrientation=" + this.commandOrientation + ", displayConditions=" + this.displayConditions + ")";
    }
}
