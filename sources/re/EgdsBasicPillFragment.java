package re;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.bookings.utils.Constants;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expedia.productdetails.template.domain.ProductTemplateFailureEventKeys;
import com.expediagroup.p150ui.platform.mojo.protocol.model.IconElement;
import com.expediagroup.p150ui.platform.mojo.protocol.model.UisPrimeTrackingAction;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import ma.InterfaceC46486m0;
import md0.vr0;
import org.jetbrains.annotations.NotNull;

/* compiled from: EgdsBasicPillFragment.kt */
@Metadata(m122959d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u001b\b\u0086\b\u0018\u00002\u00020\u0001:\u00056#\u0015 $By\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\r\u001a\u0004\u0018\u00010\f\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\u000e\u0012\u0006\u0010\u0010\u001a\u00020\u0005\u0012\b\u0010\u0011\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0012\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0013\u0010\u0014J\u009a\u0001\u0010\u0015\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00022\b\b\u0002\u0010\u0006\u001a\u00020\u00052\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\f2\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u000e2\b\b\u0002\u0010\u0010\u001a\u00020\u00052\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u0002HÆ\u0001¢\u0006\u0004\b\u0015\u0010\u0016J\u0010\u0010\u0017\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0017\u0010\u0018J\u0010\u0010\u001a\u001a\u00020\u0019HÖ\u0001¢\u0006\u0004\b\u001a\u0010\u001bJ\u001a\u0010\u001e\u001a\u00020\u00052\b\u0010\u001d\u001a\u0004\u0018\u00010\u001cHÖ\u0003¢\u0006\u0004\b\u001e\u0010\u001fR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b \u0010!\u001a\u0004\b\"\u0010\u0018R\u0019\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b#\u0010!\u001a\u0004\b$\u0010\u0018R\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b%\u0010&\u001a\u0004\b#\u0010'R\u0019\u0010\b\u001a\u0004\u0018\u00010\u00078\u0006¢\u0006\f\n\u0004\b(\u0010)\u001a\u0004\b%\u0010*R\u0019\u0010\t\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b+\u0010!\u001a\u0004\b(\u0010\u0018R\u0019\u0010\n\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b,\u0010!\u001a\u0004\b+\u0010\u0018R\u0019\u0010\u000b\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b-\u0010!\u001a\u0004\b,\u0010\u0018R\u0019\u0010\r\u001a\u0004\u0018\u00010\f8\u0006¢\u0006\f\n\u0004\b.\u0010/\u001a\u0004\b-\u00100R\u0019\u0010\u000f\u001a\u0004\u0018\u00010\u000e8\u0006¢\u0006\f\n\u0004\b1\u00102\u001a\u0004\b \u00103R\u0017\u0010\u0010\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b4\u0010&\u001a\u0004\b.\u0010'R\u0019\u0010\u0011\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\"\u0010!\u001a\u0004\b1\u0010\u0018R\u0019\u0010\u0012\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b5\u0010!\u001a\u0004\b4\u0010\u0018¨\u00067"}, m122960d2 = {"Lre/hs;", "Lma/m0;", "", "__typename", Constants.HOTEL_FILTER_ACCESSIBILITY, "", "disabled", "Lre/hs$b;", IconElement.JSON_PROPERTY_ICON, "id", "name", "primary", "Lre/hs$e;", "selectAnalytics", "Lre/hs$a;", "deselectAnalytics", "selected", "selectedText", "value", "<init>", "(Ljava/lang/String;Ljava/lang/String;ZLre/hs$b;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lre/hs$e;Lre/hs$a;ZLjava/lang/String;Ljava/lang/String;)V", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ljava/lang/String;Ljava/lang/String;ZLre/hs$b;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lre/hs$e;Lre/hs$a;ZLjava/lang/String;Ljava/lang/String;)Lre/hs;", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "equals", "(Ljava/lang/Object;)Z", "d", "Ljava/lang/String;", "n", "e", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, PhoneLaunchActivity.TAG, "Z", "()Z", "g", "Lre/hs$b;", "()Lre/hs$b;", "h", "i", "j", "k", "Lre/hs$e;", "()Lre/hs$e;", "l", "Lre/hs$a;", "()Lre/hs$a;", "m", "o", "b", "bex-api-schema_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: re.hs, reason: from toString */
/* loaded from: classes13.dex */
public final /* data */ class EgdsBasicPillFragment implements InterfaceC46486m0 {

    /* renamed from: d, reason: from kotlin metadata and from toString */
    @NotNull
    public final String __typename;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    public final String accessibility;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    public final boolean disabled;

    /* renamed from: g, reason: from kotlin metadata and from toString */
    public final Icon icon;

    /* renamed from: h, reason: from kotlin metadata and from toString */
    public final String id;

    /* renamed from: i, reason: from kotlin metadata and from toString */
    public final String name;

    /* renamed from: j, reason: from kotlin metadata and from toString */
    public final String primary;

    /* renamed from: k, reason: from kotlin metadata and from toString */
    public final SelectAnalytics selectAnalytics;

    /* renamed from: l, reason: from kotlin metadata and from toString */
    public final DeselectAnalytics deselectAnalytics;

    /* renamed from: m, reason: from kotlin metadata and from toString */
    public final boolean selected;

    /* renamed from: n, reason: from kotlin metadata and from toString */
    public final String selectedText;

    /* renamed from: o, reason: from kotlin metadata and from toString */
    public final String value;

    /* compiled from: EgdsBasicPillFragment.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lre/hs$a;", "", "", "__typename", "Lre/hs$c;", "onClientSideAnalytics", "<init>", "(Ljava/lang/String;Lre/hs$c;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lre/hs$c;", "()Lre/hs$c;", "bex-api-schema_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: re.hs$a, reason: from toString */
    public static final /* data */ class DeselectAnalytics {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final OnClientSideAnalytics1 onClientSideAnalytics;

        public DeselectAnalytics(@NotNull String __typename, @NotNull OnClientSideAnalytics1 onClientSideAnalytics) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(onClientSideAnalytics, "onClientSideAnalytics");
            this.__typename = __typename;
            this.onClientSideAnalytics = onClientSideAnalytics;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final OnClientSideAnalytics1 getOnClientSideAnalytics() {
            return this.onClientSideAnalytics;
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
            if (!(other instanceof DeselectAnalytics)) {
                return false;
            }
            DeselectAnalytics deselectAnalytics = (DeselectAnalytics) other;
            return Intrinsics.m123810e(this.__typename, deselectAnalytics.__typename) && Intrinsics.m123810e(this.onClientSideAnalytics, deselectAnalytics.onClientSideAnalytics);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.onClientSideAnalytics.hashCode();
        }

        @NotNull
        public String toString() {
            return "DeselectAnalytics(__typename=" + this.__typename + ", onClientSideAnalytics=" + this.onClientSideAnalytics + ")";
        }
    }

    /* compiled from: EgdsBasicPillFragment.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lre/hs$b;", "", "", "__typename", "Lre/kx;", "iconFragment", "<init>", "(Ljava/lang/String;Lre/kx;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lre/kx;", "()Lre/kx;", "bex-api-schema_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: re.hs$b, reason: from toString */
    public static final /* data */ class Icon {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final IconFragment iconFragment;

        public Icon(@NotNull String __typename, IconFragment iconFragment) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            this.__typename = __typename;
            this.iconFragment = iconFragment;
        }

        /* renamed from: a, reason: from getter */
        public final IconFragment getIconFragment() {
            return this.iconFragment;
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
            return Intrinsics.m123810e(this.__typename, icon.__typename) && Intrinsics.m123810e(this.iconFragment, icon.iconFragment);
        }

        public int hashCode() {
            int iHashCode = this.__typename.hashCode() * 31;
            IconFragment iconFragment = this.iconFragment;
            return iHashCode + (iconFragment == null ? 0 : iconFragment.hashCode());
        }

        @NotNull
        public String toString() {
            return "Icon(__typename=" + this.__typename + ", iconFragment=" + this.iconFragment + ")";
        }
    }

    /* compiled from: EgdsBasicPillFragment.kt */
    @Metadata(m122959d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\t\b\u0086\b\u0018\u00002\u00020\u0001B!\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\t\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\nR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0013\u001a\u0004\b\u0015\u0010\nR\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0012\u0010\u0017¨\u0006\u0018"}, m122960d2 = {"Lre/hs$c;", "", "", UisPrimeTrackingAction.JSON_PROPERTY_LINK_NAME, UisPrimeTrackingAction.JSON_PROPERTY_REFERRER_ID, "Lmd0/vr0;", ProductTemplateFailureEventKeys.EVENT_TYPE, "<init>", "(Ljava/lang/String;Ljava/lang/String;Lmd0/vr0;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Lmd0/vr0;", "()Lmd0/vr0;", "bex-api-schema_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: re.hs$c, reason: from toString */
    public static final /* data */ class OnClientSideAnalytics1 {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String linkName;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final String referrerId;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        public final vr0 eventType;

        public OnClientSideAnalytics1(@NotNull String linkName, @NotNull String referrerId, vr0 vr0Var) {
            Intrinsics.checkNotNullParameter(linkName, "linkName");
            Intrinsics.checkNotNullParameter(referrerId, "referrerId");
            this.linkName = linkName;
            this.referrerId = referrerId;
            this.eventType = vr0Var;
        }

        /* renamed from: a, reason: from getter */
        public final vr0 getEventType() {
            return this.eventType;
        }

        @NotNull
        /* renamed from: b, reason: from getter */
        public final String getLinkName() {
            return this.linkName;
        }

        @NotNull
        /* renamed from: c, reason: from getter */
        public final String getReferrerId() {
            return this.referrerId;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof OnClientSideAnalytics1)) {
                return false;
            }
            OnClientSideAnalytics1 onClientSideAnalytics1 = (OnClientSideAnalytics1) other;
            return Intrinsics.m123810e(this.linkName, onClientSideAnalytics1.linkName) && Intrinsics.m123810e(this.referrerId, onClientSideAnalytics1.referrerId) && this.eventType == onClientSideAnalytics1.eventType;
        }

        public int hashCode() {
            int iHashCode = ((this.linkName.hashCode() * 31) + this.referrerId.hashCode()) * 31;
            vr0 vr0Var = this.eventType;
            return iHashCode + (vr0Var == null ? 0 : vr0Var.hashCode());
        }

        @NotNull
        public String toString() {
            return "OnClientSideAnalytics1(linkName=" + this.linkName + ", referrerId=" + this.referrerId + ", eventType=" + this.eventType + ")";
        }
    }

    /* compiled from: EgdsBasicPillFragment.kt */
    @Metadata(m122959d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\t\b\u0086\b\u0018\u00002\u00020\u0001B!\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\t\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\nR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0013\u001a\u0004\b\u0015\u0010\nR\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0012\u0010\u0017¨\u0006\u0018"}, m122960d2 = {"Lre/hs$d;", "", "", UisPrimeTrackingAction.JSON_PROPERTY_LINK_NAME, UisPrimeTrackingAction.JSON_PROPERTY_REFERRER_ID, "Lmd0/vr0;", ProductTemplateFailureEventKeys.EVENT_TYPE, "<init>", "(Ljava/lang/String;Ljava/lang/String;Lmd0/vr0;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Lmd0/vr0;", "()Lmd0/vr0;", "bex-api-schema_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: re.hs$d, reason: from toString */
    public static final /* data */ class OnClientSideAnalytics {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String linkName;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final String referrerId;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        public final vr0 eventType;

        public OnClientSideAnalytics(@NotNull String linkName, @NotNull String referrerId, vr0 vr0Var) {
            Intrinsics.checkNotNullParameter(linkName, "linkName");
            Intrinsics.checkNotNullParameter(referrerId, "referrerId");
            this.linkName = linkName;
            this.referrerId = referrerId;
            this.eventType = vr0Var;
        }

        /* renamed from: a, reason: from getter */
        public final vr0 getEventType() {
            return this.eventType;
        }

        @NotNull
        /* renamed from: b, reason: from getter */
        public final String getLinkName() {
            return this.linkName;
        }

        @NotNull
        /* renamed from: c, reason: from getter */
        public final String getReferrerId() {
            return this.referrerId;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof OnClientSideAnalytics)) {
                return false;
            }
            OnClientSideAnalytics onClientSideAnalytics = (OnClientSideAnalytics) other;
            return Intrinsics.m123810e(this.linkName, onClientSideAnalytics.linkName) && Intrinsics.m123810e(this.referrerId, onClientSideAnalytics.referrerId) && this.eventType == onClientSideAnalytics.eventType;
        }

        public int hashCode() {
            int iHashCode = ((this.linkName.hashCode() * 31) + this.referrerId.hashCode()) * 31;
            vr0 vr0Var = this.eventType;
            return iHashCode + (vr0Var == null ? 0 : vr0Var.hashCode());
        }

        @NotNull
        public String toString() {
            return "OnClientSideAnalytics(linkName=" + this.linkName + ", referrerId=" + this.referrerId + ", eventType=" + this.eventType + ")";
        }
    }

    /* compiled from: EgdsBasicPillFragment.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lre/hs$e;", "", "", "__typename", "Lre/hs$d;", "onClientSideAnalytics", "<init>", "(Ljava/lang/String;Lre/hs$d;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lre/hs$d;", "()Lre/hs$d;", "bex-api-schema_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: re.hs$e, reason: from toString */
    public static final /* data */ class SelectAnalytics {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final OnClientSideAnalytics onClientSideAnalytics;

        public SelectAnalytics(@NotNull String __typename, @NotNull OnClientSideAnalytics onClientSideAnalytics) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(onClientSideAnalytics, "onClientSideAnalytics");
            this.__typename = __typename;
            this.onClientSideAnalytics = onClientSideAnalytics;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final OnClientSideAnalytics getOnClientSideAnalytics() {
            return this.onClientSideAnalytics;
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
            if (!(other instanceof SelectAnalytics)) {
                return false;
            }
            SelectAnalytics selectAnalytics = (SelectAnalytics) other;
            return Intrinsics.m123810e(this.__typename, selectAnalytics.__typename) && Intrinsics.m123810e(this.onClientSideAnalytics, selectAnalytics.onClientSideAnalytics);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.onClientSideAnalytics.hashCode();
        }

        @NotNull
        public String toString() {
            return "SelectAnalytics(__typename=" + this.__typename + ", onClientSideAnalytics=" + this.onClientSideAnalytics + ")";
        }
    }

    public EgdsBasicPillFragment(@NotNull String __typename, String str, boolean z14, Icon icon, String str2, String str3, String str4, SelectAnalytics selectAnalytics, DeselectAnalytics deselectAnalytics, boolean z15, String str5, String str6) {
        Intrinsics.checkNotNullParameter(__typename, "__typename");
        this.__typename = __typename;
        this.accessibility = str;
        this.disabled = z14;
        this.icon = icon;
        this.id = str2;
        this.name = str3;
        this.primary = str4;
        this.selectAnalytics = selectAnalytics;
        this.deselectAnalytics = deselectAnalytics;
        this.selected = z15;
        this.selectedText = str5;
        this.value = str6;
    }

    /* renamed from: b */
    public static /* synthetic */ EgdsBasicPillFragment m200767b(EgdsBasicPillFragment egdsBasicPillFragment, String str, String str2, boolean z14, Icon icon, String str3, String str4, String str5, SelectAnalytics selectAnalytics, DeselectAnalytics deselectAnalytics, boolean z15, String str6, String str7, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            str = egdsBasicPillFragment.__typename;
        }
        if ((i14 & 2) != 0) {
            str2 = egdsBasicPillFragment.accessibility;
        }
        if ((i14 & 4) != 0) {
            z14 = egdsBasicPillFragment.disabled;
        }
        if ((i14 & 8) != 0) {
            icon = egdsBasicPillFragment.icon;
        }
        if ((i14 & 16) != 0) {
            str3 = egdsBasicPillFragment.id;
        }
        if ((i14 & 32) != 0) {
            str4 = egdsBasicPillFragment.name;
        }
        if ((i14 & 64) != 0) {
            str5 = egdsBasicPillFragment.primary;
        }
        if ((i14 & 128) != 0) {
            selectAnalytics = egdsBasicPillFragment.selectAnalytics;
        }
        if ((i14 & 256) != 0) {
            deselectAnalytics = egdsBasicPillFragment.deselectAnalytics;
        }
        if ((i14 & 512) != 0) {
            z15 = egdsBasicPillFragment.selected;
        }
        if ((i14 & 1024) != 0) {
            str6 = egdsBasicPillFragment.selectedText;
        }
        if ((i14 & 2048) != 0) {
            str7 = egdsBasicPillFragment.value;
        }
        String str8 = str6;
        String str9 = str7;
        DeselectAnalytics deselectAnalytics2 = deselectAnalytics;
        boolean z16 = z15;
        String str10 = str5;
        SelectAnalytics selectAnalytics2 = selectAnalytics;
        String str11 = str3;
        String str12 = str4;
        return egdsBasicPillFragment.m200768a(str, str2, z14, icon, str11, str12, str10, selectAnalytics2, deselectAnalytics2, z16, str8, str9);
    }

    @NotNull
    /* renamed from: a */
    public final EgdsBasicPillFragment m200768a(@NotNull String __typename, String accessibility, boolean disabled, Icon icon, String id4, String name, String primary, SelectAnalytics selectAnalytics, DeselectAnalytics deselectAnalytics, boolean selected, String selectedText, String value) {
        Intrinsics.checkNotNullParameter(__typename, "__typename");
        return new EgdsBasicPillFragment(__typename, accessibility, disabled, icon, id4, name, primary, selectAnalytics, deselectAnalytics, selected, selectedText, value);
    }

    /* renamed from: c, reason: from getter */
    public final String getAccessibility() {
        return this.accessibility;
    }

    /* renamed from: d, reason: from getter */
    public final DeselectAnalytics getDeselectAnalytics() {
        return this.deselectAnalytics;
    }

    /* renamed from: e, reason: from getter */
    public final boolean getDisabled() {
        return this.disabled;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof EgdsBasicPillFragment)) {
            return false;
        }
        EgdsBasicPillFragment egdsBasicPillFragment = (EgdsBasicPillFragment) other;
        return Intrinsics.m123810e(this.__typename, egdsBasicPillFragment.__typename) && Intrinsics.m123810e(this.accessibility, egdsBasicPillFragment.accessibility) && this.disabled == egdsBasicPillFragment.disabled && Intrinsics.m123810e(this.icon, egdsBasicPillFragment.icon) && Intrinsics.m123810e(this.id, egdsBasicPillFragment.id) && Intrinsics.m123810e(this.name, egdsBasicPillFragment.name) && Intrinsics.m123810e(this.primary, egdsBasicPillFragment.primary) && Intrinsics.m123810e(this.selectAnalytics, egdsBasicPillFragment.selectAnalytics) && Intrinsics.m123810e(this.deselectAnalytics, egdsBasicPillFragment.deselectAnalytics) && this.selected == egdsBasicPillFragment.selected && Intrinsics.m123810e(this.selectedText, egdsBasicPillFragment.selectedText) && Intrinsics.m123810e(this.value, egdsBasicPillFragment.value);
    }

    /* renamed from: f, reason: from getter */
    public final Icon getIcon() {
        return this.icon;
    }

    /* renamed from: g, reason: from getter */
    public final String getId() {
        return this.id;
    }

    /* renamed from: h, reason: from getter */
    public final String getName() {
        return this.name;
    }

    public int hashCode() {
        int iHashCode = this.__typename.hashCode() * 31;
        String str = this.accessibility;
        int iHashCode2 = (((iHashCode + (str == null ? 0 : str.hashCode())) * 31) + Boolean.hashCode(this.disabled)) * 31;
        Icon icon = this.icon;
        int iHashCode3 = (iHashCode2 + (icon == null ? 0 : icon.hashCode())) * 31;
        String str2 = this.id;
        int iHashCode4 = (iHashCode3 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.name;
        int iHashCode5 = (iHashCode4 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.primary;
        int iHashCode6 = (iHashCode5 + (str4 == null ? 0 : str4.hashCode())) * 31;
        SelectAnalytics selectAnalytics = this.selectAnalytics;
        int iHashCode7 = (iHashCode6 + (selectAnalytics == null ? 0 : selectAnalytics.hashCode())) * 31;
        DeselectAnalytics deselectAnalytics = this.deselectAnalytics;
        int iHashCode8 = (((iHashCode7 + (deselectAnalytics == null ? 0 : deselectAnalytics.hashCode())) * 31) + Boolean.hashCode(this.selected)) * 31;
        String str5 = this.selectedText;
        int iHashCode9 = (iHashCode8 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.value;
        return iHashCode9 + (str6 != null ? str6.hashCode() : 0);
    }

    /* renamed from: i, reason: from getter */
    public final String getPrimary() {
        return this.primary;
    }

    /* renamed from: j, reason: from getter */
    public final SelectAnalytics getSelectAnalytics() {
        return this.selectAnalytics;
    }

    /* renamed from: k, reason: from getter */
    public final boolean getSelected() {
        return this.selected;
    }

    /* renamed from: l, reason: from getter */
    public final String getSelectedText() {
        return this.selectedText;
    }

    /* renamed from: m, reason: from getter */
    public final String getValue() {
        return this.value;
    }

    @NotNull
    /* renamed from: n, reason: from getter */
    public final String get__typename() {
        return this.__typename;
    }

    @NotNull
    public String toString() {
        return "EgdsBasicPillFragment(__typename=" + this.__typename + ", accessibility=" + this.accessibility + ", disabled=" + this.disabled + ", icon=" + this.icon + ", id=" + this.id + ", name=" + this.name + ", primary=" + this.primary + ", selectAnalytics=" + this.selectAnalytics + ", deselectAnalytics=" + this.deselectAnalytics + ", selected=" + this.selected + ", selectedText=" + this.selectedText + ", value=" + this.value + ")";
    }
}
