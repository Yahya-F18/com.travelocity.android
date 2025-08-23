package l10;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.bookings.utils.Constants;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.IconElement;
import com.expediagroup.p150ui.platform.mojo.protocol.model.TextNodeElement;
import com.expediagroup.p150ui.platform.mojo.protocol.model.UisPrimeTrackingAction;
import ge.EgdsButton;
import ge.EgdsLocalizedText;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import ma.InterfaceC46486m0;
import org.jetbrains.annotations.NotNull;
import p714wr.EGDSSpannableTextFragment;
import re.EgdsTextGraphicFragment;

/* compiled from: EGDSSearchPlaybackFragment.kt */
@Metadata(m122959d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0017\b\u0086\b\u0018\u00002\u00020\u0001:\t\"%(./\u001f\u001c\u000f*B7\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006\u0012\u0006\u0010\n\u001a\u00020\t\u0012\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u000eJJ\u0010\u000f\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00042\u000e\b\u0002\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\b\b\u0002\u0010\n\u001a\u00020\t2\b\b\u0002\u0010\f\u001a\u00020\u000bHÆ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0012\u001a\u00020\u0011HÖ\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u0010\u0010\u0015\u001a\u00020\u0014HÖ\u0001¢\u0006\u0004\b\u0015\u0010\u0016J\u001a\u0010\u001a\u001a\u00020\u00192\b\u0010\u0018\u001a\u0004\u0018\u00010\u0017HÖ\u0003¢\u0006\u0004\b\u001a\u0010\u001bR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001c\u0010\u001eR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u001f\u0010 \u001a\u0004\b\u001f\u0010!R\u001d\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00068\u0006¢\u0006\f\n\u0004\b\"\u0010#\u001a\u0004\b\"\u0010$R\u0017\u0010\n\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b%\u0010&\u001a\u0004\b%\u0010'R \u0010\f\u001a\u00020\u000b8\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b(\u0010)\u0012\u0004\b,\u0010-\u001a\u0004\b*\u0010+¨\u00060"}, m122960d2 = {"Ll10/v0;", "Lma/m0;", "Ll10/v0$f;", "primary", "Ll10/v0$g;", "primaryTemplate", "", "Ll10/v0$h;", "secondaries", "Ll10/v0$i;", "showAction", "Ll10/v0$b;", "hideButton", "<init>", "(Ll10/v0$f;Ll10/v0$g;Ljava/util/List;Ll10/v0$i;Ll10/v0$b;)V", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ll10/v0$f;Ll10/v0$g;Ljava/util/List;Ll10/v0$i;Ll10/v0$b;)Ll10/v0;", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "d", "Ll10/v0$f;", "()Ll10/v0$f;", "e", "Ll10/v0$g;", "()Ll10/v0$g;", PhoneLaunchActivity.TAG, "Ljava/util/List;", "()Ljava/util/List;", "g", "Ll10/v0$i;", "()Ll10/v0$i;", "h", "Ll10/v0$b;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()Ll10/v0$b;", "getHideButton$annotations", "()V", "i", "b", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: l10.v0, reason: from toString */
/* loaded from: classes15.dex */
public final /* data */ class EGDSSearchPlaybackFragment implements InterfaceC46486m0 {

    /* renamed from: d, reason: from kotlin metadata and from toString */
    @NotNull
    public final Primary primary;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    public final PrimaryTemplate primaryTemplate;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    @NotNull
    public final List<Secondary> secondaries;

    /* renamed from: g, reason: from kotlin metadata and from toString */
    @NotNull
    public final ShowAction showAction;

    /* renamed from: h, reason: from kotlin metadata and from toString */
    @NotNull
    public final HideButton hideButton;

    /* compiled from: EGDSSearchPlaybackFragment.kt */
    @Metadata(m122959d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\u0007\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0010\u0010\bR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0011\u001a\u0004\b\u0012\u0010\b¨\u0006\u0013"}, m122960d2 = {"Ll10/v0$a;", "", "", UisPrimeTrackingAction.JSON_PROPERTY_LINK_NAME, UisPrimeTrackingAction.JSON_PROPERTY_REFERRER_ID, "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: l10.v0$a, reason: from toString */
    public static final /* data */ class Analytics {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String linkName;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final String referrerId;

        public Analytics(@NotNull String linkName, @NotNull String referrerId) {
            Intrinsics.checkNotNullParameter(linkName, "linkName");
            Intrinsics.checkNotNullParameter(referrerId, "referrerId");
            this.linkName = linkName;
            this.referrerId = referrerId;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final String getLinkName() {
            return this.linkName;
        }

        @NotNull
        /* renamed from: b, reason: from getter */
        public final String getReferrerId() {
            return this.referrerId;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Analytics)) {
                return false;
            }
            Analytics analytics = (Analytics) other;
            return Intrinsics.m123810e(this.linkName, analytics.linkName) && Intrinsics.m123810e(this.referrerId, analytics.referrerId);
        }

        public int hashCode() {
            return (this.linkName.hashCode() * 31) + this.referrerId.hashCode();
        }

        @NotNull
        public String toString() {
            return "Analytics(linkName=" + this.linkName + ", referrerId=" + this.referrerId + ")";
        }
    }

    /* compiled from: EGDSSearchPlaybackFragment.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Ll10/v0$b;", "", "", "__typename", "Lge/m1;", "egdsButton", "<init>", "(Ljava/lang/String;Lge/m1;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lge/m1;", "()Lge/m1;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: l10.v0$b, reason: from toString */
    public static final /* data */ class HideButton {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final EgdsButton egdsButton;

        public HideButton(@NotNull String __typename, @NotNull EgdsButton egdsButton) {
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
            if (!(other instanceof HideButton)) {
                return false;
            }
            HideButton hideButton = (HideButton) other;
            return Intrinsics.m123810e(this.__typename, hideButton.__typename) && Intrinsics.m123810e(this.egdsButton, hideButton.egdsButton);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.egdsButton.hashCode();
        }

        @NotNull
        public String toString() {
            return "HideButton(__typename=" + this.__typename + ", egdsButton=" + this.egdsButton + ")";
        }
    }

    /* compiled from: EGDSSearchPlaybackFragment.kt */
    @Metadata(m122959d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\u0007\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\bR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0011\u001a\u0004\b\u0010\u0010\b¨\u0006\u0013"}, m122960d2 = {"Ll10/v0$c;", "", "", "token", "id", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: l10.v0$c, reason: from toString */
    public static final /* data */ class Icon {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String token;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final String id;

        public Icon(@NotNull String token, @NotNull String id4) {
            Intrinsics.checkNotNullParameter(token, "token");
            Intrinsics.checkNotNullParameter(id4, "id");
            this.token = token;
            this.id = id4;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final String getId() {
            return this.id;
        }

        @NotNull
        /* renamed from: b, reason: from getter */
        public final String getToken() {
            return this.token;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Icon)) {
                return false;
            }
            Icon icon = (Icon) other;
            return Intrinsics.m123810e(this.token, icon.token) && Intrinsics.m123810e(this.id, icon.id);
        }

        public int hashCode() {
            return (this.token.hashCode() * 31) + this.id.hashCode();
        }

        @NotNull
        public String toString() {
            return "Icon(token=" + this.token + ", id=" + this.id + ")";
        }
    }

    /* compiled from: EGDSSearchPlaybackFragment.kt */
    @Metadata(m122959d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u000b\b\u0086\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0013\u0010\u000bR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0015\u0010\u0017R\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u0018\u0010\u001a¨\u0006\u001b"}, m122960d2 = {"Ll10/v0$d;", "", "", Constants.HOTEL_FILTER_ACCESSIBILITY, "Ll10/v0$a;", "analytics", "Ll10/v0$c;", IconElement.JSON_PROPERTY_ICON, "<init>", "(Ljava/lang/String;Ll10/v0$a;Ll10/v0$c;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Ll10/v0$a;", "()Ll10/v0$a;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Ll10/v0$c;", "()Ll10/v0$c;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: l10.v0$d, reason: from toString */
    public static final /* data */ class OnEGDSShowSearchFormAction {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String accessibility;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final Analytics analytics;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        @NotNull
        public final Icon icon;

        public OnEGDSShowSearchFormAction(@NotNull String accessibility, @NotNull Analytics analytics, @NotNull Icon icon) {
            Intrinsics.checkNotNullParameter(accessibility, "accessibility");
            Intrinsics.checkNotNullParameter(analytics, "analytics");
            Intrinsics.checkNotNullParameter(icon, "icon");
            this.accessibility = accessibility;
            this.analytics = analytics;
            this.icon = icon;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final String getAccessibility() {
            return this.accessibility;
        }

        @NotNull
        /* renamed from: b, reason: from getter */
        public final Analytics getAnalytics() {
            return this.analytics;
        }

        @NotNull
        /* renamed from: c, reason: from getter */
        public final Icon getIcon() {
            return this.icon;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof OnEGDSShowSearchFormAction)) {
                return false;
            }
            OnEGDSShowSearchFormAction onEGDSShowSearchFormAction = (OnEGDSShowSearchFormAction) other;
            return Intrinsics.m123810e(this.accessibility, onEGDSShowSearchFormAction.accessibility) && Intrinsics.m123810e(this.analytics, onEGDSShowSearchFormAction.analytics) && Intrinsics.m123810e(this.icon, onEGDSShowSearchFormAction.icon);
        }

        public int hashCode() {
            return (((this.accessibility.hashCode() * 31) + this.analytics.hashCode()) * 31) + this.icon.hashCode();
        }

        @NotNull
        public String toString() {
            return "OnEGDSShowSearchFormAction(accessibility=" + this.accessibility + ", analytics=" + this.analytics + ", icon=" + this.icon + ")";
        }
    }

    /* compiled from: EGDSSearchPlaybackFragment.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Ll10/v0$e;", "", "", "__typename", "Lwr/k0;", "eGDSSpannableTextFragment", "<init>", "(Ljava/lang/String;Lwr/k0;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lwr/k0;", "()Lwr/k0;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: l10.v0$e, reason: from toString */
    public static final /* data */ class OnEGDSSpannableText {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final EGDSSpannableTextFragment eGDSSpannableTextFragment;

        public OnEGDSSpannableText(@NotNull String __typename, @NotNull EGDSSpannableTextFragment eGDSSpannableTextFragment) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(eGDSSpannableTextFragment, "eGDSSpannableTextFragment");
            this.__typename = __typename;
            this.eGDSSpannableTextFragment = eGDSSpannableTextFragment;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final EGDSSpannableTextFragment getEGDSSpannableTextFragment() {
            return this.eGDSSpannableTextFragment;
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
            if (!(other instanceof OnEGDSSpannableText)) {
                return false;
            }
            OnEGDSSpannableText onEGDSSpannableText = (OnEGDSSpannableText) other;
            return Intrinsics.m123810e(this.__typename, onEGDSSpannableText.__typename) && Intrinsics.m123810e(this.eGDSSpannableTextFragment, onEGDSSpannableText.eGDSSpannableTextFragment);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.eGDSSpannableTextFragment.hashCode();
        }

        @NotNull
        public String toString() {
            return "OnEGDSSpannableText(__typename=" + this.__typename + ", eGDSSpannableTextFragment=" + this.eGDSSpannableTextFragment + ")";
        }
    }

    /* compiled from: EGDSSearchPlaybackFragment.kt */
    @Metadata(m122959d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\t\b\u0086\b\u0018\u00002\u00020\u0001B!\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\t\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\nR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0013\u001a\u0004\b\u0015\u0010\nR\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0016\u001a\u0004\b\u0012\u0010\u0017¨\u0006\u0018"}, m122960d2 = {"Ll10/v0$f;", "", "", "__typename", TextNodeElement.JSON_PROPERTY_TEXT, "Ll10/v0$e;", "onEGDSSpannableText", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ll10/v0$e;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "b", "Ll10/v0$e;", "()Ll10/v0$e;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: l10.v0$f, reason: from toString */
    public static final /* data */ class Primary {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final String text;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        public final OnEGDSSpannableText onEGDSSpannableText;

        public Primary(@NotNull String __typename, @NotNull String text, OnEGDSSpannableText onEGDSSpannableText) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(text, "text");
            this.__typename = __typename;
            this.text = text;
            this.onEGDSSpannableText = onEGDSSpannableText;
        }

        /* renamed from: a, reason: from getter */
        public final OnEGDSSpannableText getOnEGDSSpannableText() {
            return this.onEGDSSpannableText;
        }

        @NotNull
        /* renamed from: b, reason: from getter */
        public final String getText() {
            return this.text;
        }

        @NotNull
        /* renamed from: c, reason: from getter */
        public final String get__typename() {
            return this.__typename;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Primary)) {
                return false;
            }
            Primary primary = (Primary) other;
            return Intrinsics.m123810e(this.__typename, primary.__typename) && Intrinsics.m123810e(this.text, primary.text) && Intrinsics.m123810e(this.onEGDSSpannableText, primary.onEGDSSpannableText);
        }

        public int hashCode() {
            int iHashCode = ((this.__typename.hashCode() * 31) + this.text.hashCode()) * 31;
            OnEGDSSpannableText onEGDSSpannableText = this.onEGDSSpannableText;
            return iHashCode + (onEGDSSpannableText == null ? 0 : onEGDSSpannableText.hashCode());
        }

        @NotNull
        public String toString() {
            return "Primary(__typename=" + this.__typename + ", text=" + this.text + ", onEGDSSpannableText=" + this.onEGDSSpannableText + ")";
        }
    }

    /* compiled from: EGDSSearchPlaybackFragment.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Ll10/v0$g;", "", "", "__typename", "Lge/b5;", "egdsLocalizedText", "<init>", "(Ljava/lang/String;Lge/b5;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lge/b5;", "()Lge/b5;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: l10.v0$g, reason: from toString */
    public static final /* data */ class PrimaryTemplate {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final EgdsLocalizedText egdsLocalizedText;

        public PrimaryTemplate(@NotNull String __typename, @NotNull EgdsLocalizedText egdsLocalizedText) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(egdsLocalizedText, "egdsLocalizedText");
            this.__typename = __typename;
            this.egdsLocalizedText = egdsLocalizedText;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final EgdsLocalizedText getEgdsLocalizedText() {
            return this.egdsLocalizedText;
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
            if (!(other instanceof PrimaryTemplate)) {
                return false;
            }
            PrimaryTemplate primaryTemplate = (PrimaryTemplate) other;
            return Intrinsics.m123810e(this.__typename, primaryTemplate.__typename) && Intrinsics.m123810e(this.egdsLocalizedText, primaryTemplate.egdsLocalizedText);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.egdsLocalizedText.hashCode();
        }

        @NotNull
        public String toString() {
            return "PrimaryTemplate(__typename=" + this.__typename + ", egdsLocalizedText=" + this.egdsLocalizedText + ")";
        }
    }

    /* compiled from: EGDSSearchPlaybackFragment.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Ll10/v0$h;", "", "", "__typename", "Lre/ju;", "egdsTextGraphicFragment", "<init>", "(Ljava/lang/String;Lre/ju;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lre/ju;", "()Lre/ju;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: l10.v0$h, reason: from toString */
    public static final /* data */ class Secondary {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final EgdsTextGraphicFragment egdsTextGraphicFragment;

        public Secondary(@NotNull String __typename, @NotNull EgdsTextGraphicFragment egdsTextGraphicFragment) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(egdsTextGraphicFragment, "egdsTextGraphicFragment");
            this.__typename = __typename;
            this.egdsTextGraphicFragment = egdsTextGraphicFragment;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final EgdsTextGraphicFragment getEgdsTextGraphicFragment() {
            return this.egdsTextGraphicFragment;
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
            if (!(other instanceof Secondary)) {
                return false;
            }
            Secondary secondary = (Secondary) other;
            return Intrinsics.m123810e(this.__typename, secondary.__typename) && Intrinsics.m123810e(this.egdsTextGraphicFragment, secondary.egdsTextGraphicFragment);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.egdsTextGraphicFragment.hashCode();
        }

        @NotNull
        public String toString() {
            return "Secondary(__typename=" + this.__typename + ", egdsTextGraphicFragment=" + this.egdsTextGraphicFragment + ")";
        }
    }

    /* compiled from: EGDSSearchPlaybackFragment.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Ll10/v0$i;", "", "", "__typename", "Ll10/v0$d;", "onEGDSShowSearchFormAction", "<init>", "(Ljava/lang/String;Ll10/v0$d;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Ll10/v0$d;", "()Ll10/v0$d;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: l10.v0$i, reason: from toString */
    public static final /* data */ class ShowAction {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final OnEGDSShowSearchFormAction onEGDSShowSearchFormAction;

        public ShowAction(@NotNull String __typename, OnEGDSShowSearchFormAction onEGDSShowSearchFormAction) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            this.__typename = __typename;
            this.onEGDSShowSearchFormAction = onEGDSShowSearchFormAction;
        }

        /* renamed from: a, reason: from getter */
        public final OnEGDSShowSearchFormAction getOnEGDSShowSearchFormAction() {
            return this.onEGDSShowSearchFormAction;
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
            if (!(other instanceof ShowAction)) {
                return false;
            }
            ShowAction showAction = (ShowAction) other;
            return Intrinsics.m123810e(this.__typename, showAction.__typename) && Intrinsics.m123810e(this.onEGDSShowSearchFormAction, showAction.onEGDSShowSearchFormAction);
        }

        public int hashCode() {
            int iHashCode = this.__typename.hashCode() * 31;
            OnEGDSShowSearchFormAction onEGDSShowSearchFormAction = this.onEGDSShowSearchFormAction;
            return iHashCode + (onEGDSShowSearchFormAction == null ? 0 : onEGDSShowSearchFormAction.hashCode());
        }

        @NotNull
        public String toString() {
            return "ShowAction(__typename=" + this.__typename + ", onEGDSShowSearchFormAction=" + this.onEGDSShowSearchFormAction + ")";
        }
    }

    public EGDSSearchPlaybackFragment(@NotNull Primary primary, PrimaryTemplate primaryTemplate, @NotNull List<Secondary> secondaries, @NotNull ShowAction showAction, @NotNull HideButton hideButton) {
        Intrinsics.checkNotNullParameter(primary, "primary");
        Intrinsics.checkNotNullParameter(secondaries, "secondaries");
        Intrinsics.checkNotNullParameter(showAction, "showAction");
        Intrinsics.checkNotNullParameter(hideButton, "hideButton");
        this.primary = primary;
        this.primaryTemplate = primaryTemplate;
        this.secondaries = secondaries;
        this.showAction = showAction;
        this.hideButton = hideButton;
    }

    /* renamed from: b */
    public static /* synthetic */ EGDSSearchPlaybackFragment m134580b(EGDSSearchPlaybackFragment eGDSSearchPlaybackFragment, Primary primary, PrimaryTemplate primaryTemplate, List list, ShowAction showAction, HideButton hideButton, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            primary = eGDSSearchPlaybackFragment.primary;
        }
        if ((i14 & 2) != 0) {
            primaryTemplate = eGDSSearchPlaybackFragment.primaryTemplate;
        }
        if ((i14 & 4) != 0) {
            list = eGDSSearchPlaybackFragment.secondaries;
        }
        if ((i14 & 8) != 0) {
            showAction = eGDSSearchPlaybackFragment.showAction;
        }
        if ((i14 & 16) != 0) {
            hideButton = eGDSSearchPlaybackFragment.hideButton;
        }
        HideButton hideButton2 = hideButton;
        List list2 = list;
        return eGDSSearchPlaybackFragment.m134581a(primary, primaryTemplate, list2, showAction, hideButton2);
    }

    @NotNull
    /* renamed from: a */
    public final EGDSSearchPlaybackFragment m134581a(@NotNull Primary primary, PrimaryTemplate primaryTemplate, @NotNull List<Secondary> secondaries, @NotNull ShowAction showAction, @NotNull HideButton hideButton) {
        Intrinsics.checkNotNullParameter(primary, "primary");
        Intrinsics.checkNotNullParameter(secondaries, "secondaries");
        Intrinsics.checkNotNullParameter(showAction, "showAction");
        Intrinsics.checkNotNullParameter(hideButton, "hideButton");
        return new EGDSSearchPlaybackFragment(primary, primaryTemplate, secondaries, showAction, hideButton);
    }

    @NotNull
    /* renamed from: c, reason: from getter */
    public final HideButton getHideButton() {
        return this.hideButton;
    }

    @NotNull
    /* renamed from: d, reason: from getter */
    public final Primary getPrimary() {
        return this.primary;
    }

    /* renamed from: e, reason: from getter */
    public final PrimaryTemplate getPrimaryTemplate() {
        return this.primaryTemplate;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof EGDSSearchPlaybackFragment)) {
            return false;
        }
        EGDSSearchPlaybackFragment eGDSSearchPlaybackFragment = (EGDSSearchPlaybackFragment) other;
        return Intrinsics.m123810e(this.primary, eGDSSearchPlaybackFragment.primary) && Intrinsics.m123810e(this.primaryTemplate, eGDSSearchPlaybackFragment.primaryTemplate) && Intrinsics.m123810e(this.secondaries, eGDSSearchPlaybackFragment.secondaries) && Intrinsics.m123810e(this.showAction, eGDSSearchPlaybackFragment.showAction) && Intrinsics.m123810e(this.hideButton, eGDSSearchPlaybackFragment.hideButton);
    }

    @NotNull
    /* renamed from: f */
    public final List<Secondary> m134585f() {
        return this.secondaries;
    }

    @NotNull
    /* renamed from: g, reason: from getter */
    public final ShowAction getShowAction() {
        return this.showAction;
    }

    public int hashCode() {
        int iHashCode = this.primary.hashCode() * 31;
        PrimaryTemplate primaryTemplate = this.primaryTemplate;
        return ((((((iHashCode + (primaryTemplate == null ? 0 : primaryTemplate.hashCode())) * 31) + this.secondaries.hashCode()) * 31) + this.showAction.hashCode()) * 31) + this.hideButton.hashCode();
    }

    @NotNull
    public String toString() {
        return "EGDSSearchPlaybackFragment(primary=" + this.primary + ", primaryTemplate=" + this.primaryTemplate + ", secondaries=" + this.secondaries + ", showAction=" + this.showAction + ", hideButton=" + this.hideButton + ")";
    }
}
