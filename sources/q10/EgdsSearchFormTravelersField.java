package q10;

import com.bex.graphqlmodels.egds.fragment.Icon;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.IconElement;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import l10.EGDSInputValidationFragment;
import l10.SearchToolsEgdsLocalizedText;
import ma.InterfaceC46486m0;
import org.jetbrains.annotations.NotNull;

/* compiled from: EgdsSearchFormTravelersField.kt */
@Metadata(m122959d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\"\b\u0086\b\u0018\u00002\u00020\u0001:\u0005\u0019A&$(B\u008b\u0001\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\n\u001a\u0004\u0018\u00010\t\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u000b\u0012\b\u0010\r\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\u000e\u0012\u0006\u0010\u0010\u001a\u00020\u000e\u0012\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011\u0012\u000e\u0010\u0015\u001a\n\u0012\u0004\u0012\u00020\u0014\u0018\u00010\u0013\u0012\b\u0010\u0016\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0017\u0010\u0018J®\u0001\u0010\u0019\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u000b2\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u000e2\b\b\u0002\u0010\u0010\u001a\u00020\u000e2\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u00112\u0010\b\u0002\u0010\u0015\u001a\n\u0012\u0004\u0012\u00020\u0014\u0018\u00010\u00132\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u0004HÆ\u0001¢\u0006\u0004\b\u0019\u0010\u001aJ\u0010\u0010\u001b\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u001b\u0010\u001cJ\u0010\u0010\u001e\u001a\u00020\u001dHÖ\u0001¢\u0006\u0004\b\u001e\u0010\u001fJ\u001a\u0010\"\u001a\u00020\u000e2\b\u0010!\u001a\u0004\u0018\u00010 HÖ\u0003¢\u0006\u0004\b\"\u0010#R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b$\u0010%\u001a\u0004\b&\u0010'R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b(\u0010)\u001a\u0004\b*\u0010\u001cR\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b+\u0010)\u001a\u0004\b$\u0010\u001cR\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b,\u0010)\u001a\u0004\b(\u0010\u001cR\u0019\u0010\b\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b-\u0010)\u001a\u0004\b.\u0010\u001cR\u0019\u0010\n\u001a\u0004\u0018\u00010\t8\u0006¢\u0006\f\n\u0004\b/\u00100\u001a\u0004\b+\u00101R\u0019\u0010\f\u001a\u0004\u0018\u00010\u000b8\u0006¢\u0006\f\n\u0004\b2\u00103\u001a\u0004\b,\u00104R\u0019\u0010\r\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b5\u0010)\u001a\u0004\b-\u0010\u001cR\u0019\u0010\u000f\u001a\u0004\u0018\u00010\u000e8\u0006¢\u0006\f\n\u0004\b*\u00106\u001a\u0004\b2\u00107R\u0017\u0010\u0010\u001a\u00020\u000e8\u0006¢\u0006\f\n\u0004\b.\u00108\u001a\u0004\b/\u00109R\u0019\u0010\u0012\u001a\u0004\u0018\u00010\u00118\u0006¢\u0006\f\n\u0004\b:\u0010;\u001a\u0004\b5\u0010<R\u001f\u0010\u0015\u001a\n\u0012\u0004\u0012\u00020\u0014\u0018\u00010\u00138\u0006¢\u0006\f\n\u0004\b=\u0010>\u001a\u0004\b:\u0010?R\u0019\u0010\u0016\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b@\u0010)\u001a\u0004\b=\u0010\u001c¨\u0006B"}, m122960d2 = {"Lq10/k1;", "Lma/m0;", "Lq10/k1$a;", "action", "", "travelSelectorElementId", "errorMessage", "instructions", "travelSelectorLabel", "Lq10/k1$b;", "labelTemplate", "Lq10/k1$c;", "leftIcon", "placeholder", "", "required", "readOnly", "Lq10/k1$d;", "rightIcon", "", "Lq10/k1$e;", "validations", "value", "<init>", "(Lq10/k1$a;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lq10/k1$b;Lq10/k1$c;Ljava/lang/String;Ljava/lang/Boolean;ZLq10/k1$d;Ljava/util/List;Ljava/lang/String;)V", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lq10/k1$a;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lq10/k1$b;Lq10/k1$c;Ljava/lang/String;Ljava/lang/Boolean;ZLq10/k1$d;Ljava/util/List;Ljava/lang/String;)Lq10/k1;", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "equals", "(Ljava/lang/Object;)Z", "d", "Lq10/k1$a;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()Lq10/k1$a;", "e", "Ljava/lang/String;", "l", PhoneLaunchActivity.TAG, "g", "h", "m", "i", "Lq10/k1$b;", "()Lq10/k1$b;", "j", "Lq10/k1$c;", "()Lq10/k1$c;", "k", "Ljava/lang/Boolean;", "()Ljava/lang/Boolean;", "Z", "()Z", "n", "Lq10/k1$d;", "()Lq10/k1$d;", "o", "Ljava/util/List;", "()Ljava/util/List;", "p", "b", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: q10.k1, reason: from toString */
/* loaded from: classes15.dex */
public final /* data */ class EgdsSearchFormTravelersField implements InterfaceC46486m0 {

    /* renamed from: d, reason: from kotlin metadata and from toString */
    public final Action action;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    @NotNull
    public final String travelSelectorElementId;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    public final String errorMessage;

    /* renamed from: g, reason: from kotlin metadata and from toString */
    public final String instructions;

    /* renamed from: h, reason: from kotlin metadata and from toString */
    public final String travelSelectorLabel;

    /* renamed from: i, reason: from kotlin metadata and from toString */
    public final LabelTemplate labelTemplate;

    /* renamed from: j, reason: from kotlin metadata and from toString */
    public final LeftIcon leftIcon;

    /* renamed from: k, reason: from kotlin metadata and from toString */
    public final String placeholder;

    /* renamed from: l, reason: from kotlin metadata and from toString */
    public final Boolean required;

    /* renamed from: m, reason: from kotlin metadata and from toString */
    public final boolean readOnly;

    /* renamed from: n, reason: from kotlin metadata and from toString */
    public final RightIcon rightIcon;

    /* renamed from: o, reason: from kotlin metadata and from toString */
    public final List<Validation> validations;

    /* renamed from: p, reason: from kotlin metadata and from toString */
    public final String value;

    /* compiled from: EgdsSearchFormTravelersField.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\t\b\u0086\b\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J&\u0010\b\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004HÆ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\b\u0010\u0013\u001a\u0004\b\u0014\u0010\u000bR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018¨\u0006\u0019"}, m122960d2 = {"Lq10/k1$a;", "", "", "__typename", "Lq10/o;", "eGDSOpenTravelerSelectorActionFragment", "<init>", "(Ljava/lang/String;Lq10/o;)V", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ljava/lang/String;Lq10/o;)Lq10/k1$a;", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "d", "b", "Lq10/o;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()Lq10/o;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: q10.k1$a, reason: from toString */
    public static final /* data */ class Action {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final EGDSOpenTravelerSelectorActionFragment eGDSOpenTravelerSelectorActionFragment;

        public Action(@NotNull String __typename, EGDSOpenTravelerSelectorActionFragment eGDSOpenTravelerSelectorActionFragment) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            this.__typename = __typename;
            this.eGDSOpenTravelerSelectorActionFragment = eGDSOpenTravelerSelectorActionFragment;
        }

        /* renamed from: b */
        public static /* synthetic */ Action m192744b(Action action, String str, EGDSOpenTravelerSelectorActionFragment eGDSOpenTravelerSelectorActionFragment, int i14, Object obj) {
            if ((i14 & 1) != 0) {
                str = action.__typename;
            }
            if ((i14 & 2) != 0) {
                eGDSOpenTravelerSelectorActionFragment = action.eGDSOpenTravelerSelectorActionFragment;
            }
            return action.m192745a(str, eGDSOpenTravelerSelectorActionFragment);
        }

        @NotNull
        /* renamed from: a */
        public final Action m192745a(@NotNull String __typename, EGDSOpenTravelerSelectorActionFragment eGDSOpenTravelerSelectorActionFragment) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            return new Action(__typename, eGDSOpenTravelerSelectorActionFragment);
        }

        /* renamed from: c, reason: from getter */
        public final EGDSOpenTravelerSelectorActionFragment getEGDSOpenTravelerSelectorActionFragment() {
            return this.eGDSOpenTravelerSelectorActionFragment;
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
            return Intrinsics.m123810e(this.__typename, action.__typename) && Intrinsics.m123810e(this.eGDSOpenTravelerSelectorActionFragment, action.eGDSOpenTravelerSelectorActionFragment);
        }

        public int hashCode() {
            int iHashCode = this.__typename.hashCode() * 31;
            EGDSOpenTravelerSelectorActionFragment eGDSOpenTravelerSelectorActionFragment = this.eGDSOpenTravelerSelectorActionFragment;
            return iHashCode + (eGDSOpenTravelerSelectorActionFragment == null ? 0 : eGDSOpenTravelerSelectorActionFragment.hashCode());
        }

        @NotNull
        public String toString() {
            return "Action(__typename=" + this.__typename + ", eGDSOpenTravelerSelectorActionFragment=" + this.eGDSOpenTravelerSelectorActionFragment + ")";
        }
    }

    /* compiled from: EgdsSearchFormTravelersField.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\t\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J$\u0010\b\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u0004HÆ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\b\u0010\u0013\u001a\u0004\b\u0014\u0010\u000bR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018¨\u0006\u0019"}, m122960d2 = {"Lq10/k1$b;", "", "", "__typename", "Ll10/f2;", "searchToolsEgdsLocalizedText", "<init>", "(Ljava/lang/String;Ll10/f2;)V", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ljava/lang/String;Ll10/f2;)Lq10/k1$b;", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "d", "b", "Ll10/f2;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()Ll10/f2;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: q10.k1$b, reason: from toString */
    public static final /* data */ class LabelTemplate {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final SearchToolsEgdsLocalizedText searchToolsEgdsLocalizedText;

        public LabelTemplate(@NotNull String __typename, @NotNull SearchToolsEgdsLocalizedText searchToolsEgdsLocalizedText) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(searchToolsEgdsLocalizedText, "searchToolsEgdsLocalizedText");
            this.__typename = __typename;
            this.searchToolsEgdsLocalizedText = searchToolsEgdsLocalizedText;
        }

        /* renamed from: b */
        public static /* synthetic */ LabelTemplate m192748b(LabelTemplate labelTemplate, String str, SearchToolsEgdsLocalizedText searchToolsEgdsLocalizedText, int i14, Object obj) {
            if ((i14 & 1) != 0) {
                str = labelTemplate.__typename;
            }
            if ((i14 & 2) != 0) {
                searchToolsEgdsLocalizedText = labelTemplate.searchToolsEgdsLocalizedText;
            }
            return labelTemplate.m192749a(str, searchToolsEgdsLocalizedText);
        }

        @NotNull
        /* renamed from: a */
        public final LabelTemplate m192749a(@NotNull String __typename, @NotNull SearchToolsEgdsLocalizedText searchToolsEgdsLocalizedText) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(searchToolsEgdsLocalizedText, "searchToolsEgdsLocalizedText");
            return new LabelTemplate(__typename, searchToolsEgdsLocalizedText);
        }

        @NotNull
        /* renamed from: c, reason: from getter */
        public final SearchToolsEgdsLocalizedText getSearchToolsEgdsLocalizedText() {
            return this.searchToolsEgdsLocalizedText;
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
            if (!(other instanceof LabelTemplate)) {
                return false;
            }
            LabelTemplate labelTemplate = (LabelTemplate) other;
            return Intrinsics.m123810e(this.__typename, labelTemplate.__typename) && Intrinsics.m123810e(this.searchToolsEgdsLocalizedText, labelTemplate.searchToolsEgdsLocalizedText);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.searchToolsEgdsLocalizedText.hashCode();
        }

        @NotNull
        public String toString() {
            return "LabelTemplate(__typename=" + this.__typename + ", searchToolsEgdsLocalizedText=" + this.searchToolsEgdsLocalizedText + ")";
        }
    }

    /* compiled from: EgdsSearchFormTravelersField.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lq10/k1$c;", "", "", "__typename", "Lcom/bex/graphqlmodels/egds/fragment/Icon;", IconElement.JSON_PROPERTY_ICON, "<init>", "(Ljava/lang/String;Lcom/bex/graphqlmodels/egds/fragment/Icon;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lcom/bex/graphqlmodels/egds/fragment/Icon;", "()Lcom/bex/graphqlmodels/egds/fragment/Icon;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: q10.k1$c, reason: from toString */
    public static final /* data */ class LeftIcon {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final Icon icon;

        public LeftIcon(@NotNull String __typename, @NotNull Icon icon) {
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
            if (!(other instanceof LeftIcon)) {
                return false;
            }
            LeftIcon leftIcon = (LeftIcon) other;
            return Intrinsics.m123810e(this.__typename, leftIcon.__typename) && Intrinsics.m123810e(this.icon, leftIcon.icon);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.icon.hashCode();
        }

        @NotNull
        public String toString() {
            return "LeftIcon(__typename=" + this.__typename + ", icon=" + this.icon + ")";
        }
    }

    /* compiled from: EgdsSearchFormTravelersField.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lq10/k1$d;", "", "", "__typename", "Lcom/bex/graphqlmodels/egds/fragment/Icon;", IconElement.JSON_PROPERTY_ICON, "<init>", "(Ljava/lang/String;Lcom/bex/graphqlmodels/egds/fragment/Icon;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lcom/bex/graphqlmodels/egds/fragment/Icon;", "()Lcom/bex/graphqlmodels/egds/fragment/Icon;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: q10.k1$d, reason: from toString */
    public static final /* data */ class RightIcon {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final Icon icon;

        public RightIcon(@NotNull String __typename, @NotNull Icon icon) {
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
            if (!(other instanceof RightIcon)) {
                return false;
            }
            RightIcon rightIcon = (RightIcon) other;
            return Intrinsics.m123810e(this.__typename, rightIcon.__typename) && Intrinsics.m123810e(this.icon, rightIcon.icon);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.icon.hashCode();
        }

        @NotNull
        public String toString() {
            return "RightIcon(__typename=" + this.__typename + ", icon=" + this.icon + ")";
        }
    }

    /* compiled from: EgdsSearchFormTravelersField.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lq10/k1$e;", "", "", "__typename", "Ll10/o;", "eGDSInputValidationFragment", "<init>", "(Ljava/lang/String;Ll10/o;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Ll10/o;", "()Ll10/o;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: q10.k1$e, reason: from toString */
    public static final /* data */ class Validation {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final EGDSInputValidationFragment eGDSInputValidationFragment;

        public Validation(@NotNull String __typename, @NotNull EGDSInputValidationFragment eGDSInputValidationFragment) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(eGDSInputValidationFragment, "eGDSInputValidationFragment");
            this.__typename = __typename;
            this.eGDSInputValidationFragment = eGDSInputValidationFragment;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final EGDSInputValidationFragment getEGDSInputValidationFragment() {
            return this.eGDSInputValidationFragment;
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
            if (!(other instanceof Validation)) {
                return false;
            }
            Validation validation = (Validation) other;
            return Intrinsics.m123810e(this.__typename, validation.__typename) && Intrinsics.m123810e(this.eGDSInputValidationFragment, validation.eGDSInputValidationFragment);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.eGDSInputValidationFragment.hashCode();
        }

        @NotNull
        public String toString() {
            return "Validation(__typename=" + this.__typename + ", eGDSInputValidationFragment=" + this.eGDSInputValidationFragment + ")";
        }
    }

    public EgdsSearchFormTravelersField(Action action, @NotNull String travelSelectorElementId, String str, String str2, String str3, LabelTemplate labelTemplate, LeftIcon leftIcon, String str4, Boolean bool, boolean z14, RightIcon rightIcon, List<Validation> list, String str5) {
        Intrinsics.checkNotNullParameter(travelSelectorElementId, "travelSelectorElementId");
        this.action = action;
        this.travelSelectorElementId = travelSelectorElementId;
        this.errorMessage = str;
        this.instructions = str2;
        this.travelSelectorLabel = str3;
        this.labelTemplate = labelTemplate;
        this.leftIcon = leftIcon;
        this.placeholder = str4;
        this.required = bool;
        this.readOnly = z14;
        this.rightIcon = rightIcon;
        this.validations = list;
        this.value = str5;
    }

    /* renamed from: b */
    public static /* synthetic */ EgdsSearchFormTravelersField m192729b(EgdsSearchFormTravelersField egdsSearchFormTravelersField, Action action, String str, String str2, String str3, String str4, LabelTemplate labelTemplate, LeftIcon leftIcon, String str5, Boolean bool, boolean z14, RightIcon rightIcon, List list, String str6, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            action = egdsSearchFormTravelersField.action;
        }
        return egdsSearchFormTravelersField.m192730a(action, (i14 & 2) != 0 ? egdsSearchFormTravelersField.travelSelectorElementId : str, (i14 & 4) != 0 ? egdsSearchFormTravelersField.errorMessage : str2, (i14 & 8) != 0 ? egdsSearchFormTravelersField.instructions : str3, (i14 & 16) != 0 ? egdsSearchFormTravelersField.travelSelectorLabel : str4, (i14 & 32) != 0 ? egdsSearchFormTravelersField.labelTemplate : labelTemplate, (i14 & 64) != 0 ? egdsSearchFormTravelersField.leftIcon : leftIcon, (i14 & 128) != 0 ? egdsSearchFormTravelersField.placeholder : str5, (i14 & 256) != 0 ? egdsSearchFormTravelersField.required : bool, (i14 & 512) != 0 ? egdsSearchFormTravelersField.readOnly : z14, (i14 & 1024) != 0 ? egdsSearchFormTravelersField.rightIcon : rightIcon, (i14 & 2048) != 0 ? egdsSearchFormTravelersField.validations : list, (i14 & 4096) != 0 ? egdsSearchFormTravelersField.value : str6);
    }

    @NotNull
    /* renamed from: a */
    public final EgdsSearchFormTravelersField m192730a(Action action, @NotNull String travelSelectorElementId, String errorMessage, String instructions, String travelSelectorLabel, LabelTemplate labelTemplate, LeftIcon leftIcon, String placeholder, Boolean required, boolean readOnly, RightIcon rightIcon, List<Validation> validations, String value) {
        Intrinsics.checkNotNullParameter(travelSelectorElementId, "travelSelectorElementId");
        return new EgdsSearchFormTravelersField(action, travelSelectorElementId, errorMessage, instructions, travelSelectorLabel, labelTemplate, leftIcon, placeholder, required, readOnly, rightIcon, validations, value);
    }

    /* renamed from: c, reason: from getter */
    public final Action getAction() {
        return this.action;
    }

    /* renamed from: d, reason: from getter */
    public final String getErrorMessage() {
        return this.errorMessage;
    }

    /* renamed from: e, reason: from getter */
    public final String getInstructions() {
        return this.instructions;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof EgdsSearchFormTravelersField)) {
            return false;
        }
        EgdsSearchFormTravelersField egdsSearchFormTravelersField = (EgdsSearchFormTravelersField) other;
        return Intrinsics.m123810e(this.action, egdsSearchFormTravelersField.action) && Intrinsics.m123810e(this.travelSelectorElementId, egdsSearchFormTravelersField.travelSelectorElementId) && Intrinsics.m123810e(this.errorMessage, egdsSearchFormTravelersField.errorMessage) && Intrinsics.m123810e(this.instructions, egdsSearchFormTravelersField.instructions) && Intrinsics.m123810e(this.travelSelectorLabel, egdsSearchFormTravelersField.travelSelectorLabel) && Intrinsics.m123810e(this.labelTemplate, egdsSearchFormTravelersField.labelTemplate) && Intrinsics.m123810e(this.leftIcon, egdsSearchFormTravelersField.leftIcon) && Intrinsics.m123810e(this.placeholder, egdsSearchFormTravelersField.placeholder) && Intrinsics.m123810e(this.required, egdsSearchFormTravelersField.required) && this.readOnly == egdsSearchFormTravelersField.readOnly && Intrinsics.m123810e(this.rightIcon, egdsSearchFormTravelersField.rightIcon) && Intrinsics.m123810e(this.validations, egdsSearchFormTravelersField.validations) && Intrinsics.m123810e(this.value, egdsSearchFormTravelersField.value);
    }

    /* renamed from: f, reason: from getter */
    public final LabelTemplate getLabelTemplate() {
        return this.labelTemplate;
    }

    /* renamed from: g, reason: from getter */
    public final LeftIcon getLeftIcon() {
        return this.leftIcon;
    }

    /* renamed from: h, reason: from getter */
    public final String getPlaceholder() {
        return this.placeholder;
    }

    public int hashCode() {
        Action action = this.action;
        int iHashCode = (((action == null ? 0 : action.hashCode()) * 31) + this.travelSelectorElementId.hashCode()) * 31;
        String str = this.errorMessage;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.instructions;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.travelSelectorLabel;
        int iHashCode4 = (iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
        LabelTemplate labelTemplate = this.labelTemplate;
        int iHashCode5 = (iHashCode4 + (labelTemplate == null ? 0 : labelTemplate.hashCode())) * 31;
        LeftIcon leftIcon = this.leftIcon;
        int iHashCode6 = (iHashCode5 + (leftIcon == null ? 0 : leftIcon.hashCode())) * 31;
        String str4 = this.placeholder;
        int iHashCode7 = (iHashCode6 + (str4 == null ? 0 : str4.hashCode())) * 31;
        Boolean bool = this.required;
        int iHashCode8 = (((iHashCode7 + (bool == null ? 0 : bool.hashCode())) * 31) + Boolean.hashCode(this.readOnly)) * 31;
        RightIcon rightIcon = this.rightIcon;
        int iHashCode9 = (iHashCode8 + (rightIcon == null ? 0 : rightIcon.hashCode())) * 31;
        List<Validation> list = this.validations;
        int iHashCode10 = (iHashCode9 + (list == null ? 0 : list.hashCode())) * 31;
        String str5 = this.value;
        return iHashCode10 + (str5 != null ? str5.hashCode() : 0);
    }

    /* renamed from: i, reason: from getter */
    public final boolean getReadOnly() {
        return this.readOnly;
    }

    /* renamed from: j, reason: from getter */
    public final Boolean getRequired() {
        return this.required;
    }

    /* renamed from: k, reason: from getter */
    public final RightIcon getRightIcon() {
        return this.rightIcon;
    }

    @NotNull
    /* renamed from: l, reason: from getter */
    public final String getTravelSelectorElementId() {
        return this.travelSelectorElementId;
    }

    /* renamed from: m, reason: from getter */
    public final String getTravelSelectorLabel() {
        return this.travelSelectorLabel;
    }

    /* renamed from: n */
    public final List<Validation> m192742n() {
        return this.validations;
    }

    /* renamed from: o, reason: from getter */
    public final String getValue() {
        return this.value;
    }

    @NotNull
    public String toString() {
        return "EgdsSearchFormTravelersField(action=" + this.action + ", travelSelectorElementId=" + this.travelSelectorElementId + ", errorMessage=" + this.errorMessage + ", instructions=" + this.instructions + ", travelSelectorLabel=" + this.travelSelectorLabel + ", labelTemplate=" + this.labelTemplate + ", leftIcon=" + this.leftIcon + ", placeholder=" + this.placeholder + ", required=" + this.required + ", readOnly=" + this.readOnly + ", rightIcon=" + this.rightIcon + ", validations=" + this.validations + ", value=" + this.value + ")";
    }
}
