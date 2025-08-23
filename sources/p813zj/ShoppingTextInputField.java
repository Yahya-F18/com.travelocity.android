package p813zj;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.IconElement;
import com.expediagroup.p150ui.platform.mojo.protocol.model.PillElement;
import com.expediagroup.p150ui.platform.mojo.protocol.model.TextNodeElement;
import ie.AutoSuggestInfo;
import java.util.List;
import ke.ClientSideAnalytics;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import ma.InterfaceC46486m0;
import org.jetbrains.annotations.NotNull;

/* compiled from: ShoppingTextInputField.kt */
@Metadata(m122959d1 = {"\u0000b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b$\b\u0086\b\u0018\u00002\u00020\u0001:\b\u001f4+K.032B±\u0001\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0002\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\r\u001a\u0004\u0018\u00010\f\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\u000e\u0012\u0006\u0010\u0011\u001a\u00020\u0010\u0012\u000e\u0010\u0014\u001a\n\u0012\u0004\u0012\u00020\u0013\u0018\u00010\u0012\u0012\b\u0010\u0016\u001a\u0004\u0018\u00010\u0015\u0012\u000e\u0010\u0018\u001a\n\u0012\u0004\u0012\u00020\u0017\u0018\u00010\u0012\u0012\u000e\u0010\u001a\u001a\n\u0012\u0004\u0012\u00020\u0019\u0018\u00010\u0012\u0012\u0006\u0010\u001c\u001a\u00020\u001b¢\u0006\u0004\b\u001d\u0010\u001eJÚ\u0001\u0010\u001f\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00042\b\b\u0002\u0010\u0006\u001a\u00020\u00022\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\f2\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u000e2\b\b\u0002\u0010\u0011\u001a\u00020\u00102\u0010\b\u0002\u0010\u0014\u001a\n\u0012\u0004\u0012\u00020\u0013\u0018\u00010\u00122\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u00152\u0010\b\u0002\u0010\u0018\u001a\n\u0012\u0004\u0012\u00020\u0017\u0018\u00010\u00122\u0010\b\u0002\u0010\u001a\u001a\n\u0012\u0004\u0012\u00020\u0019\u0018\u00010\u00122\b\b\u0002\u0010\u001c\u001a\u00020\u001bHÆ\u0001¢\u0006\u0004\b\u001f\u0010 J\u0010\u0010!\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b!\u0010\"J\u0010\u0010$\u001a\u00020#HÖ\u0001¢\u0006\u0004\b$\u0010%J\u001a\u0010)\u001a\u00020(2\b\u0010'\u001a\u0004\u0018\u00010&HÖ\u0003¢\u0006\u0004\b)\u0010*R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b+\u0010,\u001a\u0004\b-\u0010\"R\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b.\u0010/\u001a\u0004\b0\u00101R\u0017\u0010\u0006\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b2\u0010,\u001a\u0004\b3\u0010\"R\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b3\u0010,\u001a\u0004\b4\u0010\"R\u0019\u0010\b\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b4\u0010,\u001a\u0004\b5\u0010\"R\u0019\u0010\t\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b6\u0010,\u001a\u0004\b7\u0010\"R\u0019\u0010\n\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b5\u0010,\u001a\u0004\b8\u0010\"R\u0019\u0010\u000b\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b7\u0010,\u001a\u0004\b9\u0010\"R\u0019\u0010\r\u001a\u0004\u0018\u00010\f8\u0006¢\u0006\f\n\u0004\b8\u0010:\u001a\u0004\b;\u0010<R\u0019\u0010\u000f\u001a\u0004\u0018\u00010\u000e8\u0006¢\u0006\f\n\u0004\b9\u0010=\u001a\u0004\b2\u0010>R\u0017\u0010\u0011\u001a\u00020\u00108\u0006¢\u0006\f\n\u0004\b?\u0010@\u001a\u0004\b+\u0010AR\u001f\u0010\u0014\u001a\n\u0012\u0004\u0012\u00020\u0013\u0018\u00010\u00128\u0006¢\u0006\f\n\u0004\bB\u0010C\u001a\u0004\b6\u0010DR\u0019\u0010\u0016\u001a\u0004\u0018\u00010\u00158\u0006¢\u0006\f\n\u0004\bE\u0010F\u001a\u0004\b.\u0010GR\u001f\u0010\u0018\u001a\n\u0012\u0004\u0012\u00020\u0017\u0018\u00010\u00128\u0006¢\u0006\f\n\u0004\b;\u0010C\u001a\u0004\bE\u0010DR\u001f\u0010\u001a\u001a\n\u0012\u0004\u0012\u00020\u0019\u0018\u00010\u00128\u0006¢\u0006\f\n\u0004\b-\u0010C\u001a\u0004\bB\u0010DR\u0017\u0010\u001c\u001a\u00020\u001b8\u0006¢\u0006\f\n\u0004\bH\u0010I\u001a\u0004\b?\u0010J¨\u0006L"}, m122960d2 = {"Lzj/wb;", "Lma/m0;", "", "__typename", "Lzj/wb$a;", "action", "id", PillElement.JSON_PROPERTY_LABEL, "placeholder", "primary", "secondary", "selected", "Lzj/wb$h;", "typeaheadInfo", "Lzj/wb$d;", IconElement.JSON_PROPERTY_ICON, "Lzj/wb$b;", "analytics", "", "Lzj/wb$e;", "multiSelections", "Lzj/wb$c;", "autoSuggest", "Lzj/wb$g;", "textInputReceivers", "Lzj/wb$f;", "textInputEmitters", "Lzj/d9;", "shoppingSortAndFilterCommonFields", "<init>", "(Ljava/lang/String;Lzj/wb$a;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lzj/wb$h;Lzj/wb$d;Lzj/wb$b;Ljava/util/List;Lzj/wb$c;Ljava/util/List;Ljava/util/List;Lzj/d9;)V", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ljava/lang/String;Lzj/wb$a;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lzj/wb$h;Lzj/wb$d;Lzj/wb$b;Ljava/util/List;Lzj/wb$c;Ljava/util/List;Ljava/util/List;Lzj/d9;)Lzj/wb;", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "d", "Ljava/lang/String;", "r", "e", "Lzj/wb$a;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()Lzj/wb$a;", PhoneLaunchActivity.TAG, "g", "h", "j", "i", "k", "l", "m", "Lzj/wb$h;", "q", "()Lzj/wb$h;", "Lzj/wb$d;", "()Lzj/wb$d;", "n", "Lzj/wb$b;", "()Lzj/wb$b;", "o", "Ljava/util/List;", "()Ljava/util/List;", "p", "Lzj/wb$c;", "()Lzj/wb$c;", "s", "Lzj/d9;", "()Lzj/d9;", "b", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: zj.wb, reason: from toString */
/* loaded from: classes13.dex */
public final /* data */ class ShoppingTextInputField implements InterfaceC46486m0 {

    /* renamed from: d, reason: from kotlin metadata and from toString */
    @NotNull
    public final String __typename;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    public final Action action;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    @NotNull
    public final String id;

    /* renamed from: g, reason: from kotlin metadata and from toString */
    public final String label;

    /* renamed from: h, reason: from kotlin metadata and from toString */
    public final String placeholder;

    /* renamed from: i, reason: from kotlin metadata and from toString */
    public final String primary;

    /* renamed from: j, reason: from kotlin metadata and from toString */
    public final String secondary;

    /* renamed from: k, reason: from kotlin metadata and from toString */
    public final String selected;

    /* renamed from: l, reason: from kotlin metadata and from toString */
    public final TypeaheadInfo typeaheadInfo;

    /* renamed from: m, reason: from kotlin metadata and from toString */
    public final Icon icon;

    /* renamed from: n, reason: from kotlin metadata and from toString */
    @NotNull
    public final Analytics analytics;

    /* renamed from: o, reason: from kotlin metadata and from toString */
    public final List<MultiSelection> multiSelections;

    /* renamed from: p, reason: from kotlin metadata and from toString */
    public final AutoSuggest autoSuggest;

    /* renamed from: q, reason: from kotlin metadata and from toString */
    public final List<TextInputReceiver> textInputReceivers;

    /* renamed from: r, reason: from kotlin metadata and from toString */
    public final List<TextInputEmitter> textInputEmitters;

    /* renamed from: s, reason: from kotlin metadata and from toString */
    @NotNull
    public final ShoppingSortAndFilterCommonFields shoppingSortAndFilterCommonFields;

    /* compiled from: ShoppingTextInputField.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lzj/wb$a;", "", "", "__typename", "Lzj/j8;", "shoppingSortAndFilterAction", "<init>", "(Ljava/lang/String;Lzj/j8;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lzj/j8;", "()Lzj/j8;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: zj.wb$a, reason: from toString */
    public static final /* data */ class Action {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final ShoppingSortAndFilterAction shoppingSortAndFilterAction;

        public Action(@NotNull String __typename, @NotNull ShoppingSortAndFilterAction shoppingSortAndFilterAction) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(shoppingSortAndFilterAction, "shoppingSortAndFilterAction");
            this.__typename = __typename;
            this.shoppingSortAndFilterAction = shoppingSortAndFilterAction;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final ShoppingSortAndFilterAction getShoppingSortAndFilterAction() {
            return this.shoppingSortAndFilterAction;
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
            return Intrinsics.m123810e(this.__typename, action.__typename) && Intrinsics.m123810e(this.shoppingSortAndFilterAction, action.shoppingSortAndFilterAction);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.shoppingSortAndFilterAction.hashCode();
        }

        @NotNull
        public String toString() {
            return "Action(__typename=" + this.__typename + ", shoppingSortAndFilterAction=" + this.shoppingSortAndFilterAction + ")";
        }
    }

    /* compiled from: ShoppingTextInputField.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lzj/wb$b;", "", "", "__typename", "Lke/l;", "clientSideAnalytics", "<init>", "(Ljava/lang/String;Lke/l;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lke/l;", "()Lke/l;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: zj.wb$b, reason: from toString */
    public static final /* data */ class Analytics {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final ClientSideAnalytics clientSideAnalytics;

        public Analytics(@NotNull String __typename, @NotNull ClientSideAnalytics clientSideAnalytics) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(clientSideAnalytics, "clientSideAnalytics");
            this.__typename = __typename;
            this.clientSideAnalytics = clientSideAnalytics;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final ClientSideAnalytics getClientSideAnalytics() {
            return this.clientSideAnalytics;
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
            if (!(other instanceof Analytics)) {
                return false;
            }
            Analytics analytics = (Analytics) other;
            return Intrinsics.m123810e(this.__typename, analytics.__typename) && Intrinsics.m123810e(this.clientSideAnalytics, analytics.clientSideAnalytics);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.clientSideAnalytics.hashCode();
        }

        @NotNull
        public String toString() {
            return "Analytics(__typename=" + this.__typename + ", clientSideAnalytics=" + this.clientSideAnalytics + ")";
        }
    }

    /* compiled from: ShoppingTextInputField.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lzj/wb$c;", "", "", "__typename", "Lie/a;", "autoSuggestInfo", "<init>", "(Ljava/lang/String;Lie/a;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lie/a;", "()Lie/a;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: zj.wb$c, reason: from toString */
    public static final /* data */ class AutoSuggest {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final AutoSuggestInfo autoSuggestInfo;

        public AutoSuggest(@NotNull String __typename, @NotNull AutoSuggestInfo autoSuggestInfo) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(autoSuggestInfo, "autoSuggestInfo");
            this.__typename = __typename;
            this.autoSuggestInfo = autoSuggestInfo;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final AutoSuggestInfo getAutoSuggestInfo() {
            return this.autoSuggestInfo;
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
            if (!(other instanceof AutoSuggest)) {
                return false;
            }
            AutoSuggest autoSuggest = (AutoSuggest) other;
            return Intrinsics.m123810e(this.__typename, autoSuggest.__typename) && Intrinsics.m123810e(this.autoSuggestInfo, autoSuggest.autoSuggestInfo);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.autoSuggestInfo.hashCode();
        }

        @NotNull
        public String toString() {
            return "AutoSuggest(__typename=" + this.__typename + ", autoSuggestInfo=" + this.autoSuggestInfo + ")";
        }
    }

    /* compiled from: ShoppingTextInputField.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lzj/wb$d;", "", "", "__typename", "Lcom/bex/graphqlmodels/egds/fragment/Icon;", IconElement.JSON_PROPERTY_ICON, "<init>", "(Ljava/lang/String;Lcom/bex/graphqlmodels/egds/fragment/Icon;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lcom/bex/graphqlmodels/egds/fragment/Icon;", "()Lcom/bex/graphqlmodels/egds/fragment/Icon;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: zj.wb$d, reason: from toString */
    public static final /* data */ class Icon {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final com.bex.graphqlmodels.egds.fragment.Icon icon;

        public Icon(@NotNull String __typename, @NotNull com.bex.graphqlmodels.egds.fragment.Icon icon) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(icon, "icon");
            this.__typename = __typename;
            this.icon = icon;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final com.bex.graphqlmodels.egds.fragment.Icon getIcon() {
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
            if (!(other instanceof Icon)) {
                return false;
            }
            Icon icon = (Icon) other;
            return Intrinsics.m123810e(this.__typename, icon.__typename) && Intrinsics.m123810e(this.icon, icon.icon);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.icon.hashCode();
        }

        @NotNull
        public String toString() {
            return "Icon(__typename=" + this.__typename + ", icon=" + this.icon + ")";
        }
    }

    /* compiled from: ShoppingTextInputField.kt */
    @Metadata(m122959d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0086\b\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\u0007\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0010\u0010\bR\u0019\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0011\u001a\u0004\b\u0012\u0010\b¨\u0006\u0013"}, m122960d2 = {"Lzj/wb$e;", "", "", TextNodeElement.JSON_PROPERTY_TEXT, "value", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: zj.wb$e, reason: from toString */
    public static final /* data */ class MultiSelection {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String text;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final String value;

        public MultiSelection(@NotNull String text, String str) {
            Intrinsics.checkNotNullParameter(text, "text");
            this.text = text;
            this.value = str;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final String getText() {
            return this.text;
        }

        /* renamed from: b, reason: from getter */
        public final String getValue() {
            return this.value;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof MultiSelection)) {
                return false;
            }
            MultiSelection multiSelection = (MultiSelection) other;
            return Intrinsics.m123810e(this.text, multiSelection.text) && Intrinsics.m123810e(this.value, multiSelection.value);
        }

        public int hashCode() {
            int iHashCode = this.text.hashCode() * 31;
            String str = this.value;
            return iHashCode + (str == null ? 0 : str.hashCode());
        }

        @NotNull
        public String toString() {
            return "MultiSelection(text=" + this.text + ", value=" + this.value + ")";
        }
    }

    /* compiled from: ShoppingTextInputField.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lzj/wb$f;", "", "", "__typename", "Lzj/mc;", "sortAndFilterSignalEmitter", "<init>", "(Ljava/lang/String;Lzj/mc;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lzj/mc;", "()Lzj/mc;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: zj.wb$f, reason: from toString */
    public static final /* data */ class TextInputEmitter {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final SortAndFilterSignalEmitter sortAndFilterSignalEmitter;

        public TextInputEmitter(@NotNull String __typename, @NotNull SortAndFilterSignalEmitter sortAndFilterSignalEmitter) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(sortAndFilterSignalEmitter, "sortAndFilterSignalEmitter");
            this.__typename = __typename;
            this.sortAndFilterSignalEmitter = sortAndFilterSignalEmitter;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final SortAndFilterSignalEmitter getSortAndFilterSignalEmitter() {
            return this.sortAndFilterSignalEmitter;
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
            if (!(other instanceof TextInputEmitter)) {
                return false;
            }
            TextInputEmitter textInputEmitter = (TextInputEmitter) other;
            return Intrinsics.m123810e(this.__typename, textInputEmitter.__typename) && Intrinsics.m123810e(this.sortAndFilterSignalEmitter, textInputEmitter.sortAndFilterSignalEmitter);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.sortAndFilterSignalEmitter.hashCode();
        }

        @NotNull
        public String toString() {
            return "TextInputEmitter(__typename=" + this.__typename + ", sortAndFilterSignalEmitter=" + this.sortAndFilterSignalEmitter + ")";
        }
    }

    /* compiled from: ShoppingTextInputField.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lzj/wb$g;", "", "", "__typename", "Lzj/vc;", "sortAndFilterSignalReceiver", "<init>", "(Ljava/lang/String;Lzj/vc;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lzj/vc;", "()Lzj/vc;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: zj.wb$g, reason: from toString */
    public static final /* data */ class TextInputReceiver {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final SortAndFilterSignalReceiver sortAndFilterSignalReceiver;

        public TextInputReceiver(@NotNull String __typename, @NotNull SortAndFilterSignalReceiver sortAndFilterSignalReceiver) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(sortAndFilterSignalReceiver, "sortAndFilterSignalReceiver");
            this.__typename = __typename;
            this.sortAndFilterSignalReceiver = sortAndFilterSignalReceiver;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final SortAndFilterSignalReceiver getSortAndFilterSignalReceiver() {
            return this.sortAndFilterSignalReceiver;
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
            if (!(other instanceof TextInputReceiver)) {
                return false;
            }
            TextInputReceiver textInputReceiver = (TextInputReceiver) other;
            return Intrinsics.m123810e(this.__typename, textInputReceiver.__typename) && Intrinsics.m123810e(this.sortAndFilterSignalReceiver, textInputReceiver.sortAndFilterSignalReceiver);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.sortAndFilterSignalReceiver.hashCode();
        }

        @NotNull
        public String toString() {
            return "TextInputReceiver(__typename=" + this.__typename + ", sortAndFilterSignalReceiver=" + this.sortAndFilterSignalReceiver + ")";
        }
    }

    /* compiled from: ShoppingTextInputField.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lzj/wb$h;", "", "", "__typename", "Lie/v0;", "typeaheadInfo", "<init>", "(Ljava/lang/String;Lie/v0;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lie/v0;", "()Lie/v0;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: zj.wb$h, reason: from toString */
    public static final /* data */ class TypeaheadInfo {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final ie.TypeaheadInfo typeaheadInfo;

        public TypeaheadInfo(@NotNull String __typename, @NotNull ie.TypeaheadInfo typeaheadInfo) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(typeaheadInfo, "typeaheadInfo");
            this.__typename = __typename;
            this.typeaheadInfo = typeaheadInfo;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final ie.TypeaheadInfo getTypeaheadInfo() {
            return this.typeaheadInfo;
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
            if (!(other instanceof TypeaheadInfo)) {
                return false;
            }
            TypeaheadInfo typeaheadInfo = (TypeaheadInfo) other;
            return Intrinsics.m123810e(this.__typename, typeaheadInfo.__typename) && Intrinsics.m123810e(this.typeaheadInfo, typeaheadInfo.typeaheadInfo);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.typeaheadInfo.hashCode();
        }

        @NotNull
        public String toString() {
            return "TypeaheadInfo(__typename=" + this.__typename + ", typeaheadInfo=" + this.typeaheadInfo + ")";
        }
    }

    public ShoppingTextInputField(@NotNull String __typename, Action action, @NotNull String id4, String str, String str2, String str3, String str4, String str5, TypeaheadInfo typeaheadInfo, Icon icon, @NotNull Analytics analytics, List<MultiSelection> list, AutoSuggest autoSuggest, List<TextInputReceiver> list2, List<TextInputEmitter> list3, @NotNull ShoppingSortAndFilterCommonFields shoppingSortAndFilterCommonFields) {
        Intrinsics.checkNotNullParameter(__typename, "__typename");
        Intrinsics.checkNotNullParameter(id4, "id");
        Intrinsics.checkNotNullParameter(analytics, "analytics");
        Intrinsics.checkNotNullParameter(shoppingSortAndFilterCommonFields, "shoppingSortAndFilterCommonFields");
        this.__typename = __typename;
        this.action = action;
        this.id = id4;
        this.label = str;
        this.placeholder = str2;
        this.primary = str3;
        this.secondary = str4;
        this.selected = str5;
        this.typeaheadInfo = typeaheadInfo;
        this.icon = icon;
        this.analytics = analytics;
        this.multiSelections = list;
        this.autoSuggest = autoSuggest;
        this.textInputReceivers = list2;
        this.textInputEmitters = list3;
        this.shoppingSortAndFilterCommonFields = shoppingSortAndFilterCommonFields;
    }

    @NotNull
    /* renamed from: a */
    public final ShoppingTextInputField m276277a(@NotNull String __typename, Action action, @NotNull String id4, String label, String placeholder, String primary, String secondary, String selected, TypeaheadInfo typeaheadInfo, Icon icon, @NotNull Analytics analytics, List<MultiSelection> multiSelections, AutoSuggest autoSuggest, List<TextInputReceiver> textInputReceivers, List<TextInputEmitter> textInputEmitters, @NotNull ShoppingSortAndFilterCommonFields shoppingSortAndFilterCommonFields) {
        Intrinsics.checkNotNullParameter(__typename, "__typename");
        Intrinsics.checkNotNullParameter(id4, "id");
        Intrinsics.checkNotNullParameter(analytics, "analytics");
        Intrinsics.checkNotNullParameter(shoppingSortAndFilterCommonFields, "shoppingSortAndFilterCommonFields");
        return new ShoppingTextInputField(__typename, action, id4, label, placeholder, primary, secondary, selected, typeaheadInfo, icon, analytics, multiSelections, autoSuggest, textInputReceivers, textInputEmitters, shoppingSortAndFilterCommonFields);
    }

    /* renamed from: c, reason: from getter */
    public final Action getAction() {
        return this.action;
    }

    @NotNull
    /* renamed from: d, reason: from getter */
    public final Analytics getAnalytics() {
        return this.analytics;
    }

    /* renamed from: e, reason: from getter */
    public final AutoSuggest getAutoSuggest() {
        return this.autoSuggest;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ShoppingTextInputField)) {
            return false;
        }
        ShoppingTextInputField shoppingTextInputField = (ShoppingTextInputField) other;
        return Intrinsics.m123810e(this.__typename, shoppingTextInputField.__typename) && Intrinsics.m123810e(this.action, shoppingTextInputField.action) && Intrinsics.m123810e(this.id, shoppingTextInputField.id) && Intrinsics.m123810e(this.label, shoppingTextInputField.label) && Intrinsics.m123810e(this.placeholder, shoppingTextInputField.placeholder) && Intrinsics.m123810e(this.primary, shoppingTextInputField.primary) && Intrinsics.m123810e(this.secondary, shoppingTextInputField.secondary) && Intrinsics.m123810e(this.selected, shoppingTextInputField.selected) && Intrinsics.m123810e(this.typeaheadInfo, shoppingTextInputField.typeaheadInfo) && Intrinsics.m123810e(this.icon, shoppingTextInputField.icon) && Intrinsics.m123810e(this.analytics, shoppingTextInputField.analytics) && Intrinsics.m123810e(this.multiSelections, shoppingTextInputField.multiSelections) && Intrinsics.m123810e(this.autoSuggest, shoppingTextInputField.autoSuggest) && Intrinsics.m123810e(this.textInputReceivers, shoppingTextInputField.textInputReceivers) && Intrinsics.m123810e(this.textInputEmitters, shoppingTextInputField.textInputEmitters) && Intrinsics.m123810e(this.shoppingSortAndFilterCommonFields, shoppingTextInputField.shoppingSortAndFilterCommonFields);
    }

    /* renamed from: f, reason: from getter */
    public final Icon getIcon() {
        return this.icon;
    }

    @NotNull
    /* renamed from: g, reason: from getter */
    public final String getId() {
        return this.id;
    }

    /* renamed from: h, reason: from getter */
    public final String getLabel() {
        return this.label;
    }

    public int hashCode() {
        int iHashCode = this.__typename.hashCode() * 31;
        Action action = this.action;
        int iHashCode2 = (((iHashCode + (action == null ? 0 : action.hashCode())) * 31) + this.id.hashCode()) * 31;
        String str = this.label;
        int iHashCode3 = (iHashCode2 + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.placeholder;
        int iHashCode4 = (iHashCode3 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.primary;
        int iHashCode5 = (iHashCode4 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.secondary;
        int iHashCode6 = (iHashCode5 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.selected;
        int iHashCode7 = (iHashCode6 + (str5 == null ? 0 : str5.hashCode())) * 31;
        TypeaheadInfo typeaheadInfo = this.typeaheadInfo;
        int iHashCode8 = (iHashCode7 + (typeaheadInfo == null ? 0 : typeaheadInfo.hashCode())) * 31;
        Icon icon = this.icon;
        int iHashCode9 = (((iHashCode8 + (icon == null ? 0 : icon.hashCode())) * 31) + this.analytics.hashCode()) * 31;
        List<MultiSelection> list = this.multiSelections;
        int iHashCode10 = (iHashCode9 + (list == null ? 0 : list.hashCode())) * 31;
        AutoSuggest autoSuggest = this.autoSuggest;
        int iHashCode11 = (iHashCode10 + (autoSuggest == null ? 0 : autoSuggest.hashCode())) * 31;
        List<TextInputReceiver> list2 = this.textInputReceivers;
        int iHashCode12 = (iHashCode11 + (list2 == null ? 0 : list2.hashCode())) * 31;
        List<TextInputEmitter> list3 = this.textInputEmitters;
        return ((iHashCode12 + (list3 != null ? list3.hashCode() : 0)) * 31) + this.shoppingSortAndFilterCommonFields.hashCode();
    }

    /* renamed from: i */
    public final List<MultiSelection> m276284i() {
        return this.multiSelections;
    }

    /* renamed from: j, reason: from getter */
    public final String getPlaceholder() {
        return this.placeholder;
    }

    /* renamed from: k, reason: from getter */
    public final String getPrimary() {
        return this.primary;
    }

    /* renamed from: l, reason: from getter */
    public final String getSecondary() {
        return this.secondary;
    }

    /* renamed from: m, reason: from getter */
    public final String getSelected() {
        return this.selected;
    }

    @NotNull
    /* renamed from: n, reason: from getter */
    public final ShoppingSortAndFilterCommonFields getShoppingSortAndFilterCommonFields() {
        return this.shoppingSortAndFilterCommonFields;
    }

    /* renamed from: o */
    public final List<TextInputEmitter> m276290o() {
        return this.textInputEmitters;
    }

    /* renamed from: p */
    public final List<TextInputReceiver> m276291p() {
        return this.textInputReceivers;
    }

    /* renamed from: q, reason: from getter */
    public final TypeaheadInfo getTypeaheadInfo() {
        return this.typeaheadInfo;
    }

    @NotNull
    /* renamed from: r, reason: from getter */
    public final String get__typename() {
        return this.__typename;
    }

    @NotNull
    public String toString() {
        return "ShoppingTextInputField(__typename=" + this.__typename + ", action=" + this.action + ", id=" + this.id + ", label=" + this.label + ", placeholder=" + this.placeholder + ", primary=" + this.primary + ", secondary=" + this.secondary + ", selected=" + this.selected + ", typeaheadInfo=" + this.typeaheadInfo + ", icon=" + this.icon + ", analytics=" + this.analytics + ", multiSelections=" + this.multiSelections + ", autoSuggest=" + this.autoSuggest + ", textInputReceivers=" + this.textInputReceivers + ", textInputEmitters=" + this.textInputEmitters + ", shoppingSortAndFilterCommonFields=" + this.shoppingSortAndFilterCommonFields + ")";
    }
}
