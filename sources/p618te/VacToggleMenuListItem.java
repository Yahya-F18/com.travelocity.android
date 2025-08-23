package p618te;

import com.bex.graphqlmodels.egds.fragment.Icon;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.IconElement;
import ge.EgdsToast;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import ma.InterfaceC46486m0;
import org.jetbrains.annotations.NotNull;
import re.VacAnalyticsFragment;

/* compiled from: VacToggleMenuListItem.kt */
@Metadata(m122959d1 = {"\u0000d\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b(\b\u0087\b\u0018\u00002\u00020\u0001:\b*1(,34./B§\u0001\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0004\u0012\u0006\u0010\n\u001a\u00020\t\u0012\u0006\u0010\u000b\u001a\u00020\u0004\u0012\b\u0010\r\u001a\u0004\u0018\u00010\f\u0012\u0006\u0010\u000e\u001a\u00020\u0004\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010\u0012\b\u0010\u0012\u001a\u0004\u0018\u00010\u0004\u0012\u0006\u0010\u0014\u001a\u00020\u0013\u0012\u0006\u0010\u0015\u001a\u00020\u0004\u0012\b\u0010\u0017\u001a\u0004\u0018\u00010\u0016\u0012\u000e\u0010\u001a\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00190\u0018\u0012\u000e\u0010\u001c\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u001b0\u0018¢\u0006\u0004\b\u001d\u0010\u001eJ\u0010\u0010\u001f\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u001f\u0010 J\u0010\u0010\"\u001a\u00020!HÖ\u0001¢\u0006\u0004\b\"\u0010#J\u001a\u0010&\u001a\u00020\u00022\b\u0010%\u001a\u0004\u0018\u00010$HÖ\u0003¢\u0006\u0004\b&\u0010'R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b(\u0010)\u001a\u0004\b*\u0010+R\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b,\u0010-\u001a\u0004\b.\u0010 R\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b/\u00100\u001a\u0004\b1\u00102R\u0019\u0010\b\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b3\u0010-\u001a\u0004\b,\u0010 R\u0017\u0010\n\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b4\u00105\u001a\u0004\b/\u00106R\u0017\u0010\u000b\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b7\u0010-\u001a\u0004\b3\u0010 R\u0019\u0010\r\u001a\u0004\u0018\u00010\f8\u0006¢\u0006\f\n\u0004\b8\u00109\u001a\u0004\b4\u0010:R\u0017\u0010\u000e\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b;\u0010-\u001a\u0004\b7\u0010 R\u0019\u0010\u000f\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b<\u0010-\u001a\u0004\b8\u0010 R\u0019\u0010\u0011\u001a\u0004\u0018\u00010\u00108\u0006¢\u0006\f\n\u0004\b=\u0010>\u001a\u0004\b;\u0010?R\u0019\u0010\u0012\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b@\u0010-\u001a\u0004\b=\u0010 R\u0017\u0010\u0014\u001a\u00020\u00138\u0006¢\u0006\f\n\u0004\bA\u0010B\u001a\u0004\b@\u0010CR\u0017\u0010\u0015\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\bD\u0010-\u001a\u0004\bA\u0010 R\u0019\u0010\u0017\u001a\u0004\u0018\u00010\u00168\u0006¢\u0006\f\n\u0004\bE\u0010F\u001a\u0004\bD\u0010GR\u001f\u0010\u001a\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00190\u00188\u0006¢\u0006\f\n\u0004\bH\u0010I\u001a\u0004\b(\u0010JR\u001f\u0010\u001c\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u001b0\u00188\u0006¢\u0006\f\n\u0004\bK\u0010I\u001a\u0004\b<\u0010J¨\u0006L"}, m122960d2 = {"Lte/n4;", "Lma/m0;", "", "checked", "", "checkedAccessibilityLabel", "Lte/n4$a;", "checkedAction", "checkedDescription", "Lte/n4$c;", "checkedIcon", "checkedLabel", "Lte/n4$d;", "checkedToast", "id", "uncheckedAccessibilityLabel", "Lte/n4$e;", "uncheckedAction", "uncheckedDescription", "Lte/n4$g;", "uncheckedIcon", "uncheckedLabel", "Lte/n4$h;", "uncheckedToast", "", "Lte/n4$b;", "checkedAnalytics", "Lte/n4$f;", "uncheckedAnalytics", "<init>", "(ZLjava/lang/String;Lte/n4$a;Ljava/lang/String;Lte/n4$c;Ljava/lang/String;Lte/n4$d;Ljava/lang/String;Ljava/lang/String;Lte/n4$e;Ljava/lang/String;Lte/n4$g;Ljava/lang/String;Lte/n4$h;Ljava/util/List;Ljava/util/List;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "equals", "(Ljava/lang/Object;)Z", "d", "Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Z", "e", "Ljava/lang/String;", "b", PhoneLaunchActivity.TAG, "Lte/n4$a;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()Lte/n4$a;", "g", "h", "Lte/n4$c;", "()Lte/n4$c;", "i", "j", "Lte/n4$d;", "()Lte/n4$d;", "k", "l", "m", "Lte/n4$e;", "()Lte/n4$e;", "n", "o", "Lte/n4$g;", "()Lte/n4$g;", "p", "q", "Lte/n4$h;", "()Lte/n4$h;", "r", "Ljava/util/List;", "()Ljava/util/List;", "s", "virtual-agent_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: te.n4, reason: from toString */
/* loaded from: classes13.dex */
public final /* data */ class VacToggleMenuListItem implements InterfaceC46486m0 {

    /* renamed from: d, reason: from kotlin metadata and from toString */
    public final boolean checked;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    public final String checkedAccessibilityLabel;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    public final CheckedAction checkedAction;

    /* renamed from: g, reason: from kotlin metadata and from toString */
    public final String checkedDescription;

    /* renamed from: h, reason: from kotlin metadata and from toString */
    @NotNull
    public final CheckedIcon checkedIcon;

    /* renamed from: i, reason: from kotlin metadata and from toString */
    @NotNull
    public final String checkedLabel;

    /* renamed from: j, reason: from kotlin metadata and from toString */
    public final CheckedToast checkedToast;

    /* renamed from: k, reason: from kotlin metadata and from toString */
    @NotNull
    public final String id;

    /* renamed from: l, reason: from kotlin metadata and from toString */
    public final String uncheckedAccessibilityLabel;

    /* renamed from: m, reason: from kotlin metadata and from toString */
    public final UncheckedAction uncheckedAction;

    /* renamed from: n, reason: from kotlin metadata and from toString */
    public final String uncheckedDescription;

    /* renamed from: o, reason: from kotlin metadata and from toString */
    @NotNull
    public final UncheckedIcon uncheckedIcon;

    /* renamed from: p, reason: from kotlin metadata and from toString */
    @NotNull
    public final String uncheckedLabel;

    /* renamed from: q, reason: from kotlin metadata and from toString */
    public final UncheckedToast uncheckedToast;

    /* renamed from: r, reason: from kotlin metadata and from toString */
    @NotNull
    public final List<CheckedAnalytic> checkedAnalytics;

    /* renamed from: s, reason: from kotlin metadata and from toString */
    @NotNull
    public final List<UncheckedAnalytic> uncheckedAnalytics;

    /* compiled from: VacToggleMenuListItem.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lte/n4$a;", "", "", "__typename", "Lte/x3;", "vacMenuItemAction", "<init>", "(Ljava/lang/String;Lte/x3;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lte/x3;", "()Lte/x3;", "virtual-agent_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: te.n4$a, reason: from toString */
    public static final /* data */ class CheckedAction {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final VacMenuItemAction vacMenuItemAction;

        public CheckedAction(@NotNull String __typename, @NotNull VacMenuItemAction vacMenuItemAction) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(vacMenuItemAction, "vacMenuItemAction");
            this.__typename = __typename;
            this.vacMenuItemAction = vacMenuItemAction;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final VacMenuItemAction getVacMenuItemAction() {
            return this.vacMenuItemAction;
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
            if (!(other instanceof CheckedAction)) {
                return false;
            }
            CheckedAction checkedAction = (CheckedAction) other;
            return Intrinsics.m123810e(this.__typename, checkedAction.__typename) && Intrinsics.m123810e(this.vacMenuItemAction, checkedAction.vacMenuItemAction);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.vacMenuItemAction.hashCode();
        }

        @NotNull
        public String toString() {
            return "CheckedAction(__typename=" + this.__typename + ", vacMenuItemAction=" + this.vacMenuItemAction + ")";
        }
    }

    /* compiled from: VacToggleMenuListItem.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lte/n4$b;", "", "", "__typename", "Lre/pf0;", "vacAnalyticsFragment", "<init>", "(Ljava/lang/String;Lre/pf0;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lre/pf0;", "()Lre/pf0;", "virtual-agent_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: te.n4$b, reason: from toString */
    public static final /* data */ class CheckedAnalytic {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final VacAnalyticsFragment vacAnalyticsFragment;

        public CheckedAnalytic(@NotNull String __typename, @NotNull VacAnalyticsFragment vacAnalyticsFragment) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(vacAnalyticsFragment, "vacAnalyticsFragment");
            this.__typename = __typename;
            this.vacAnalyticsFragment = vacAnalyticsFragment;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final VacAnalyticsFragment getVacAnalyticsFragment() {
            return this.vacAnalyticsFragment;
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
            if (!(other instanceof CheckedAnalytic)) {
                return false;
            }
            CheckedAnalytic checkedAnalytic = (CheckedAnalytic) other;
            return Intrinsics.m123810e(this.__typename, checkedAnalytic.__typename) && Intrinsics.m123810e(this.vacAnalyticsFragment, checkedAnalytic.vacAnalyticsFragment);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.vacAnalyticsFragment.hashCode();
        }

        @NotNull
        public String toString() {
            return "CheckedAnalytic(__typename=" + this.__typename + ", vacAnalyticsFragment=" + this.vacAnalyticsFragment + ")";
        }
    }

    /* compiled from: VacToggleMenuListItem.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lte/n4$c;", "", "", "__typename", "Lcom/bex/graphqlmodels/egds/fragment/Icon;", IconElement.JSON_PROPERTY_ICON, "<init>", "(Ljava/lang/String;Lcom/bex/graphqlmodels/egds/fragment/Icon;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lcom/bex/graphqlmodels/egds/fragment/Icon;", "()Lcom/bex/graphqlmodels/egds/fragment/Icon;", "virtual-agent_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: te.n4$c, reason: from toString */
    public static final /* data */ class CheckedIcon {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final Icon icon;

        public CheckedIcon(@NotNull String __typename, @NotNull Icon icon) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(icon, "icon");
            this.__typename = __typename;
            this.icon = icon;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final Icon getIcon() {
            return this.icon;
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
            if (!(other instanceof CheckedIcon)) {
                return false;
            }
            CheckedIcon checkedIcon = (CheckedIcon) other;
            return Intrinsics.m123810e(this.__typename, checkedIcon.__typename) && Intrinsics.m123810e(this.icon, checkedIcon.icon);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.icon.hashCode();
        }

        @NotNull
        public String toString() {
            return "CheckedIcon(__typename=" + this.__typename + ", icon=" + this.icon + ")";
        }
    }

    /* compiled from: VacToggleMenuListItem.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lte/n4$d;", "", "", "__typename", "Lge/ua;", "egdsToast", "<init>", "(Ljava/lang/String;Lge/ua;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lge/ua;", "()Lge/ua;", "virtual-agent_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: te.n4$d, reason: from toString */
    public static final /* data */ class CheckedToast {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final EgdsToast egdsToast;

        public CheckedToast(@NotNull String __typename, @NotNull EgdsToast egdsToast) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(egdsToast, "egdsToast");
            this.__typename = __typename;
            this.egdsToast = egdsToast;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final EgdsToast getEgdsToast() {
            return this.egdsToast;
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
            if (!(other instanceof CheckedToast)) {
                return false;
            }
            CheckedToast checkedToast = (CheckedToast) other;
            return Intrinsics.m123810e(this.__typename, checkedToast.__typename) && Intrinsics.m123810e(this.egdsToast, checkedToast.egdsToast);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.egdsToast.hashCode();
        }

        @NotNull
        public String toString() {
            return "CheckedToast(__typename=" + this.__typename + ", egdsToast=" + this.egdsToast + ")";
        }
    }

    /* compiled from: VacToggleMenuListItem.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lte/n4$e;", "", "", "__typename", "Lte/x3;", "vacMenuItemAction", "<init>", "(Ljava/lang/String;Lte/x3;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lte/x3;", "()Lte/x3;", "virtual-agent_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: te.n4$e, reason: from toString */
    public static final /* data */ class UncheckedAction {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final VacMenuItemAction vacMenuItemAction;

        public UncheckedAction(@NotNull String __typename, @NotNull VacMenuItemAction vacMenuItemAction) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(vacMenuItemAction, "vacMenuItemAction");
            this.__typename = __typename;
            this.vacMenuItemAction = vacMenuItemAction;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final VacMenuItemAction getVacMenuItemAction() {
            return this.vacMenuItemAction;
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
            if (!(other instanceof UncheckedAction)) {
                return false;
            }
            UncheckedAction uncheckedAction = (UncheckedAction) other;
            return Intrinsics.m123810e(this.__typename, uncheckedAction.__typename) && Intrinsics.m123810e(this.vacMenuItemAction, uncheckedAction.vacMenuItemAction);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.vacMenuItemAction.hashCode();
        }

        @NotNull
        public String toString() {
            return "UncheckedAction(__typename=" + this.__typename + ", vacMenuItemAction=" + this.vacMenuItemAction + ")";
        }
    }

    /* compiled from: VacToggleMenuListItem.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lte/n4$f;", "", "", "__typename", "Lre/pf0;", "vacAnalyticsFragment", "<init>", "(Ljava/lang/String;Lre/pf0;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lre/pf0;", "()Lre/pf0;", "virtual-agent_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: te.n4$f, reason: from toString */
    public static final /* data */ class UncheckedAnalytic {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final VacAnalyticsFragment vacAnalyticsFragment;

        public UncheckedAnalytic(@NotNull String __typename, @NotNull VacAnalyticsFragment vacAnalyticsFragment) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(vacAnalyticsFragment, "vacAnalyticsFragment");
            this.__typename = __typename;
            this.vacAnalyticsFragment = vacAnalyticsFragment;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final VacAnalyticsFragment getVacAnalyticsFragment() {
            return this.vacAnalyticsFragment;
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
            if (!(other instanceof UncheckedAnalytic)) {
                return false;
            }
            UncheckedAnalytic uncheckedAnalytic = (UncheckedAnalytic) other;
            return Intrinsics.m123810e(this.__typename, uncheckedAnalytic.__typename) && Intrinsics.m123810e(this.vacAnalyticsFragment, uncheckedAnalytic.vacAnalyticsFragment);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.vacAnalyticsFragment.hashCode();
        }

        @NotNull
        public String toString() {
            return "UncheckedAnalytic(__typename=" + this.__typename + ", vacAnalyticsFragment=" + this.vacAnalyticsFragment + ")";
        }
    }

    /* compiled from: VacToggleMenuListItem.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lte/n4$g;", "", "", "__typename", "Lcom/bex/graphqlmodels/egds/fragment/Icon;", IconElement.JSON_PROPERTY_ICON, "<init>", "(Ljava/lang/String;Lcom/bex/graphqlmodels/egds/fragment/Icon;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lcom/bex/graphqlmodels/egds/fragment/Icon;", "()Lcom/bex/graphqlmodels/egds/fragment/Icon;", "virtual-agent_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: te.n4$g, reason: from toString */
    public static final /* data */ class UncheckedIcon {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final Icon icon;

        public UncheckedIcon(@NotNull String __typename, @NotNull Icon icon) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(icon, "icon");
            this.__typename = __typename;
            this.icon = icon;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final Icon getIcon() {
            return this.icon;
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
            if (!(other instanceof UncheckedIcon)) {
                return false;
            }
            UncheckedIcon uncheckedIcon = (UncheckedIcon) other;
            return Intrinsics.m123810e(this.__typename, uncheckedIcon.__typename) && Intrinsics.m123810e(this.icon, uncheckedIcon.icon);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.icon.hashCode();
        }

        @NotNull
        public String toString() {
            return "UncheckedIcon(__typename=" + this.__typename + ", icon=" + this.icon + ")";
        }
    }

    /* compiled from: VacToggleMenuListItem.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lte/n4$h;", "", "", "__typename", "Lge/ua;", "egdsToast", "<init>", "(Ljava/lang/String;Lge/ua;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lge/ua;", "()Lge/ua;", "virtual-agent_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: te.n4$h, reason: from toString */
    public static final /* data */ class UncheckedToast {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final EgdsToast egdsToast;

        public UncheckedToast(@NotNull String __typename, @NotNull EgdsToast egdsToast) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(egdsToast, "egdsToast");
            this.__typename = __typename;
            this.egdsToast = egdsToast;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final EgdsToast getEgdsToast() {
            return this.egdsToast;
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
            if (!(other instanceof UncheckedToast)) {
                return false;
            }
            UncheckedToast uncheckedToast = (UncheckedToast) other;
            return Intrinsics.m123810e(this.__typename, uncheckedToast.__typename) && Intrinsics.m123810e(this.egdsToast, uncheckedToast.egdsToast);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.egdsToast.hashCode();
        }

        @NotNull
        public String toString() {
            return "UncheckedToast(__typename=" + this.__typename + ", egdsToast=" + this.egdsToast + ")";
        }
    }

    public VacToggleMenuListItem(boolean z14, String str, CheckedAction checkedAction, String str2, @NotNull CheckedIcon checkedIcon, @NotNull String checkedLabel, CheckedToast checkedToast, @NotNull String id4, String str3, UncheckedAction uncheckedAction, String str4, @NotNull UncheckedIcon uncheckedIcon, @NotNull String uncheckedLabel, UncheckedToast uncheckedToast, @NotNull List<CheckedAnalytic> checkedAnalytics, @NotNull List<UncheckedAnalytic> uncheckedAnalytics) {
        Intrinsics.checkNotNullParameter(checkedIcon, "checkedIcon");
        Intrinsics.checkNotNullParameter(checkedLabel, "checkedLabel");
        Intrinsics.checkNotNullParameter(id4, "id");
        Intrinsics.checkNotNullParameter(uncheckedIcon, "uncheckedIcon");
        Intrinsics.checkNotNullParameter(uncheckedLabel, "uncheckedLabel");
        Intrinsics.checkNotNullParameter(checkedAnalytics, "checkedAnalytics");
        Intrinsics.checkNotNullParameter(uncheckedAnalytics, "uncheckedAnalytics");
        this.checked = z14;
        this.checkedAccessibilityLabel = str;
        this.checkedAction = checkedAction;
        this.checkedDescription = str2;
        this.checkedIcon = checkedIcon;
        this.checkedLabel = checkedLabel;
        this.checkedToast = checkedToast;
        this.id = id4;
        this.uncheckedAccessibilityLabel = str3;
        this.uncheckedAction = uncheckedAction;
        this.uncheckedDescription = str4;
        this.uncheckedIcon = uncheckedIcon;
        this.uncheckedLabel = uncheckedLabel;
        this.uncheckedToast = uncheckedToast;
        this.checkedAnalytics = checkedAnalytics;
        this.uncheckedAnalytics = uncheckedAnalytics;
    }

    /* renamed from: a, reason: from getter */
    public final boolean getChecked() {
        return this.checked;
    }

    /* renamed from: b, reason: from getter */
    public final String getCheckedAccessibilityLabel() {
        return this.checkedAccessibilityLabel;
    }

    /* renamed from: c, reason: from getter */
    public final CheckedAction getCheckedAction() {
        return this.checkedAction;
    }

    @NotNull
    /* renamed from: d */
    public final List<CheckedAnalytic> m225950d() {
        return this.checkedAnalytics;
    }

    /* renamed from: e, reason: from getter */
    public final String getCheckedDescription() {
        return this.checkedDescription;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof VacToggleMenuListItem)) {
            return false;
        }
        VacToggleMenuListItem vacToggleMenuListItem = (VacToggleMenuListItem) other;
        return this.checked == vacToggleMenuListItem.checked && Intrinsics.m123810e(this.checkedAccessibilityLabel, vacToggleMenuListItem.checkedAccessibilityLabel) && Intrinsics.m123810e(this.checkedAction, vacToggleMenuListItem.checkedAction) && Intrinsics.m123810e(this.checkedDescription, vacToggleMenuListItem.checkedDescription) && Intrinsics.m123810e(this.checkedIcon, vacToggleMenuListItem.checkedIcon) && Intrinsics.m123810e(this.checkedLabel, vacToggleMenuListItem.checkedLabel) && Intrinsics.m123810e(this.checkedToast, vacToggleMenuListItem.checkedToast) && Intrinsics.m123810e(this.id, vacToggleMenuListItem.id) && Intrinsics.m123810e(this.uncheckedAccessibilityLabel, vacToggleMenuListItem.uncheckedAccessibilityLabel) && Intrinsics.m123810e(this.uncheckedAction, vacToggleMenuListItem.uncheckedAction) && Intrinsics.m123810e(this.uncheckedDescription, vacToggleMenuListItem.uncheckedDescription) && Intrinsics.m123810e(this.uncheckedIcon, vacToggleMenuListItem.uncheckedIcon) && Intrinsics.m123810e(this.uncheckedLabel, vacToggleMenuListItem.uncheckedLabel) && Intrinsics.m123810e(this.uncheckedToast, vacToggleMenuListItem.uncheckedToast) && Intrinsics.m123810e(this.checkedAnalytics, vacToggleMenuListItem.checkedAnalytics) && Intrinsics.m123810e(this.uncheckedAnalytics, vacToggleMenuListItem.uncheckedAnalytics);
    }

    @NotNull
    /* renamed from: f, reason: from getter */
    public final CheckedIcon getCheckedIcon() {
        return this.checkedIcon;
    }

    @NotNull
    /* renamed from: g, reason: from getter */
    public final String getCheckedLabel() {
        return this.checkedLabel;
    }

    /* renamed from: h, reason: from getter */
    public final CheckedToast getCheckedToast() {
        return this.checkedToast;
    }

    public int hashCode() {
        int iHashCode = Boolean.hashCode(this.checked) * 31;
        String str = this.checkedAccessibilityLabel;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        CheckedAction checkedAction = this.checkedAction;
        int iHashCode3 = (iHashCode2 + (checkedAction == null ? 0 : checkedAction.hashCode())) * 31;
        String str2 = this.checkedDescription;
        int iHashCode4 = (((((iHashCode3 + (str2 == null ? 0 : str2.hashCode())) * 31) + this.checkedIcon.hashCode()) * 31) + this.checkedLabel.hashCode()) * 31;
        CheckedToast checkedToast = this.checkedToast;
        int iHashCode5 = (((iHashCode4 + (checkedToast == null ? 0 : checkedToast.hashCode())) * 31) + this.id.hashCode()) * 31;
        String str3 = this.uncheckedAccessibilityLabel;
        int iHashCode6 = (iHashCode5 + (str3 == null ? 0 : str3.hashCode())) * 31;
        UncheckedAction uncheckedAction = this.uncheckedAction;
        int iHashCode7 = (iHashCode6 + (uncheckedAction == null ? 0 : uncheckedAction.hashCode())) * 31;
        String str4 = this.uncheckedDescription;
        int iHashCode8 = (((((iHashCode7 + (str4 == null ? 0 : str4.hashCode())) * 31) + this.uncheckedIcon.hashCode()) * 31) + this.uncheckedLabel.hashCode()) * 31;
        UncheckedToast uncheckedToast = this.uncheckedToast;
        return ((((iHashCode8 + (uncheckedToast != null ? uncheckedToast.hashCode() : 0)) * 31) + this.checkedAnalytics.hashCode()) * 31) + this.uncheckedAnalytics.hashCode();
    }

    @NotNull
    /* renamed from: i, reason: from getter */
    public final String getId() {
        return this.id;
    }

    /* renamed from: j, reason: from getter */
    public final String getUncheckedAccessibilityLabel() {
        return this.uncheckedAccessibilityLabel;
    }

    /* renamed from: k, reason: from getter */
    public final UncheckedAction getUncheckedAction() {
        return this.uncheckedAction;
    }

    @NotNull
    /* renamed from: l */
    public final List<UncheckedAnalytic> m225958l() {
        return this.uncheckedAnalytics;
    }

    /* renamed from: m, reason: from getter */
    public final String getUncheckedDescription() {
        return this.uncheckedDescription;
    }

    @NotNull
    /* renamed from: n, reason: from getter */
    public final UncheckedIcon getUncheckedIcon() {
        return this.uncheckedIcon;
    }

    @NotNull
    /* renamed from: o, reason: from getter */
    public final String getUncheckedLabel() {
        return this.uncheckedLabel;
    }

    /* renamed from: p, reason: from getter */
    public final UncheckedToast getUncheckedToast() {
        return this.uncheckedToast;
    }

    @NotNull
    public String toString() {
        return "VacToggleMenuListItem(checked=" + this.checked + ", checkedAccessibilityLabel=" + this.checkedAccessibilityLabel + ", checkedAction=" + this.checkedAction + ", checkedDescription=" + this.checkedDescription + ", checkedIcon=" + this.checkedIcon + ", checkedLabel=" + this.checkedLabel + ", checkedToast=" + this.checkedToast + ", id=" + this.id + ", uncheckedAccessibilityLabel=" + this.uncheckedAccessibilityLabel + ", uncheckedAction=" + this.uncheckedAction + ", uncheckedDescription=" + this.uncheckedDescription + ", uncheckedIcon=" + this.uncheckedIcon + ", uncheckedLabel=" + this.uncheckedLabel + ", uncheckedToast=" + this.uncheckedToast + ", checkedAnalytics=" + this.checkedAnalytics + ", uncheckedAnalytics=" + this.uncheckedAnalytics + ")";
    }
}
