package p699wb;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.bookings.utils.Constants;
import com.expedia.deeplink.cars.CarResultsDeepLinkParserKt;
import com.expedia.flights.shared.FlightsConstants;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.GraphQLAction;
import com.expediagroup.p150ui.platform.mojo.protocol.model.IconElement;
import com.expediagroup.p150ui.platform.mojo.protocol.model.TextNodeElement;
import ge.EgdsTextWrapper;
import io.ably.lib.transport.Defaults;
import java.io.IOException;
import java.util.List;
import ke.ClientSideAnalytics;
import ke.Date;
import ke.UiLinkAction;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import ma.AbstractC46506w0;
import ma.C46463b;
import ma.C46466c0;
import ma.C46499t;
import ma.InterfaceC46460a;
import ma.InterfaceC46510y0;
import md0.ContextInput;
import md0.fp3;
import md0.jc3;
import md0.t11;
import md0.ud1;
import md0.v33;
import md0.xb2;
import org.jetbrains.annotations.NotNull;
import p706wj.C79549r0;
import p734xb.C81966cb;
import p734xb.C82400yc;
import p755xw.FlightNaturalKey;
import p755xw.PackageNaturalKey;
import p755xw.PropertyNaturalKey;
import qa.InterfaceC62145g;
import re.EgdsHeadingFragment;
import re.IconFragment;
import re.MishopUIPlacardNotification;
import re.MultiItemShoppingActionFragment;
import re.PackageDetailsPrimersError;

/* compiled from: PackageDetailsPrimersQuery.kt */
@Metadata(m122959d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\bE\b\u0087\b\u0018\u0000 .2\b\u0012\u0004\u0012\u00020\u00020\u0001:</0123456789:;<=>,?@&ABCDEFGHIJKLMNOPQ.RSTUVWXYZ[\\]^_)`abcdefB)\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0010\b\u0002\u0010\u0007\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00060\u0005\u0012\u0006\u0010\b\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\u000b\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\r\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\r\u0010\fJ\u000f\u0010\u000e\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u000e\u0010\fJ'\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0014\u001a\u00020\u0013H\u0016¢\u0006\u0004\b\u0016\u0010\u0017J\u0015\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00020\u0018H\u0016¢\u0006\u0004\b\u0019\u0010\u001aJ\u000f\u0010\u001c\u001a\u00020\u001bH\u0016¢\u0006\u0004\b\u001c\u0010\u001dJ\u0010\u0010\u001e\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u001e\u0010\fJ\u0010\u0010 \u001a\u00020\u001fHÖ\u0001¢\u0006\u0004\b \u0010!J\u001a\u0010$\u001a\u00020\u00132\b\u0010#\u001a\u0004\u0018\u00010\"HÖ\u0003¢\u0006\u0004\b$\u0010%R\u0017\u0010\u0004\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b&\u0010'\u001a\u0004\b&\u0010(R\u001f\u0010\u0007\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00060\u00058\u0006¢\u0006\f\n\u0004\b)\u0010*\u001a\u0004\b)\u0010+R\u0017\u0010\b\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b,\u0010-\u001a\u0004\b,\u0010\f¨\u0006g"}, m122960d2 = {"Lwb/r0;", "Lma/y0;", "Lwb/r0$m;", "Lmd0/u40;", "context", "Lma/w0;", "", "multiItemPriceToken", "multiItemSessionId", "<init>", "(Lmd0/u40;Lma/w0;Ljava/lang/String;)V", "id", "()Ljava/lang/String;", GraphQLAction.JSON_PROPERTY_DOCUMENT, "name", "Lqa/g;", "writer", "Lma/c0;", "customScalarAdapters", "", "withDefaultValues", "", "serializeVariables", "(Lqa/g;Lma/c0;Z)V", "Lma/a;", "adapter", "()Lma/a;", "Lma/t;", "rootField", "()Lma/t;", "toString", "", "hashCode", "()I", "", "other", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lmd0/u40;", "()Lmd0/u40;", "b", "Lma/w0;", "()Lma/w0;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Ljava/lang/String;", "d", "m", "o0", "p0", "m0", "x", "u0", "d0", "c0", "w0", "v0", "e0", "k", "t0", "c1", "r", "l0", "i0", "g", "u", "r0", "a1", "o", "h1", "z", "n", "q", "b0", "f0", "h", "f1", "i", "e1", "a0", "h0", "w", "t", Defaults.ABLY_VERSION_PARAM, "z0", "q0", CarResultsDeepLinkParserKt.CARS_SEARCH_PARAMS_PICK_UP_DATE_FORMAT_2, "x0", "s", "y0", "n0", "g1", "l", "k0", "p", "j0", "e", PhoneLaunchActivity.TAG, "y", "s0", "b1", "g0", "j", "packages_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: wb.r0, reason: from toString */
/* loaded from: classes12.dex */
public final /* data */ class PackageDetailsPrimersQuery implements InterfaceC46510y0<Data> {

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* renamed from: e */
    public static final int f325363e = 8;

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final ContextInput context;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    public final AbstractC46506w0<String> multiItemPriceToken;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    @NotNull
    public final String multiItemSessionId;

    /* compiled from: PackageDetailsPrimersQuery.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lwb/r0$a;", "", "", "__typename", "Lke/s3;", "uiLinkAction", "<init>", "(Ljava/lang/String;Lke/s3;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lke/s3;", "()Lke/s3;", "packages_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: wb.r0$a, reason: from toString */
    public static final /* data */ class Action1 {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final UiLinkAction uiLinkAction;

        public Action1(@NotNull String __typename, UiLinkAction uiLinkAction) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            this.__typename = __typename;
            this.uiLinkAction = uiLinkAction;
        }

        /* renamed from: a, reason: from getter */
        public final UiLinkAction getUiLinkAction() {
            return this.uiLinkAction;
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
            if (!(other instanceof Action1)) {
                return false;
            }
            Action1 action1 = (Action1) other;
            return Intrinsics.m123810e(this.__typename, action1.__typename) && Intrinsics.m123810e(this.uiLinkAction, action1.uiLinkAction);
        }

        public int hashCode() {
            int iHashCode = this.__typename.hashCode() * 31;
            UiLinkAction uiLinkAction = this.uiLinkAction;
            return iHashCode + (uiLinkAction == null ? 0 : uiLinkAction.hashCode());
        }

        @NotNull
        public String toString() {
            return "Action1(__typename=" + this.__typename + ", uiLinkAction=" + this.uiLinkAction + ")";
        }
    }

    /* compiled from: PackageDetailsPrimersQuery.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lwb/r0$a0;", "", "", "__typename", "Lxw/y2;", "propertyNaturalKey", "<init>", "(Ljava/lang/String;Lxw/y2;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lxw/y2;", "()Lxw/y2;", "packages_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: wb.r0$a0, reason: from toString */
    public static final /* data */ class NaturalKey1 {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final PropertyNaturalKey propertyNaturalKey;

        public NaturalKey1(@NotNull String __typename, @NotNull PropertyNaturalKey propertyNaturalKey) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(propertyNaturalKey, "propertyNaturalKey");
            this.__typename = __typename;
            this.propertyNaturalKey = propertyNaturalKey;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final PropertyNaturalKey getPropertyNaturalKey() {
            return this.propertyNaturalKey;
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
            if (!(other instanceof NaturalKey1)) {
                return false;
            }
            NaturalKey1 naturalKey1 = (NaturalKey1) other;
            return Intrinsics.m123810e(this.__typename, naturalKey1.__typename) && Intrinsics.m123810e(this.propertyNaturalKey, naturalKey1.propertyNaturalKey);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.propertyNaturalKey.hashCode();
        }

        @NotNull
        public String toString() {
            return "NaturalKey1(__typename=" + this.__typename + ", propertyNaturalKey=" + this.propertyNaturalKey + ")";
        }
    }

    /* compiled from: PackageDetailsPrimersQuery.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lwb/r0$a1;", "", "", "__typename", "Lge/sa;", "egdsTextWrapper", "<init>", "(Ljava/lang/String;Lge/sa;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lge/sa;", "()Lge/sa;", "packages_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: wb.r0$a1, reason: from toString */
    public static final /* data */ class Secondary1 {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final EgdsTextWrapper egdsTextWrapper;

        public Secondary1(@NotNull String __typename, @NotNull EgdsTextWrapper egdsTextWrapper) {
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
            if (!(other instanceof Secondary1)) {
                return false;
            }
            Secondary1 secondary1 = (Secondary1) other;
            return Intrinsics.m123810e(this.__typename, secondary1.__typename) && Intrinsics.m123810e(this.egdsTextWrapper, secondary1.egdsTextWrapper);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.egdsTextWrapper.hashCode();
        }

        @NotNull
        public String toString() {
            return "Secondary1(__typename=" + this.__typename + ", egdsTextWrapper=" + this.egdsTextWrapper + ")";
        }
    }

    /* compiled from: PackageDetailsPrimersQuery.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lwb/r0$b;", "", "", "__typename", "Lre/o30;", "multiItemShoppingActionFragment", "<init>", "(Ljava/lang/String;Lre/o30;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lre/o30;", "()Lre/o30;", "packages_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: wb.r0$b, reason: from toString */
    public static final /* data */ class Action2 {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final MultiItemShoppingActionFragment multiItemShoppingActionFragment;

        public Action2(@NotNull String __typename, MultiItemShoppingActionFragment multiItemShoppingActionFragment) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            this.__typename = __typename;
            this.multiItemShoppingActionFragment = multiItemShoppingActionFragment;
        }

        /* renamed from: a, reason: from getter */
        public final MultiItemShoppingActionFragment getMultiItemShoppingActionFragment() {
            return this.multiItemShoppingActionFragment;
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
            if (!(other instanceof Action2)) {
                return false;
            }
            Action2 action2 = (Action2) other;
            return Intrinsics.m123810e(this.__typename, action2.__typename) && Intrinsics.m123810e(this.multiItemShoppingActionFragment, action2.multiItemShoppingActionFragment);
        }

        public int hashCode() {
            int iHashCode = this.__typename.hashCode() * 31;
            MultiItemShoppingActionFragment multiItemShoppingActionFragment = this.multiItemShoppingActionFragment;
            return iHashCode + (multiItemShoppingActionFragment == null ? 0 : multiItemShoppingActionFragment.hashCode());
        }

        @NotNull
        public String toString() {
            return "Action2(__typename=" + this.__typename + ", multiItemShoppingActionFragment=" + this.multiItemShoppingActionFragment + ")";
        }
    }

    /* compiled from: PackageDetailsPrimersQuery.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lwb/r0$b0;", "", "", "__typename", "Lxw/l;", "flightNaturalKey", "<init>", "(Ljava/lang/String;Lxw/l;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lxw/l;", "()Lxw/l;", "packages_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: wb.r0$b0, reason: from toString */
    public static final /* data */ class NaturalKey {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final FlightNaturalKey flightNaturalKey;

        public NaturalKey(@NotNull String __typename, @NotNull FlightNaturalKey flightNaturalKey) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(flightNaturalKey, "flightNaturalKey");
            this.__typename = __typename;
            this.flightNaturalKey = flightNaturalKey;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final FlightNaturalKey getFlightNaturalKey() {
            return this.flightNaturalKey;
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
            if (!(other instanceof NaturalKey)) {
                return false;
            }
            NaturalKey naturalKey = (NaturalKey) other;
            return Intrinsics.m123810e(this.__typename, naturalKey.__typename) && Intrinsics.m123810e(this.flightNaturalKey, naturalKey.flightNaturalKey);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.flightNaturalKey.hashCode();
        }

        @NotNull
        public String toString() {
            return "NaturalKey(__typename=" + this.__typename + ", flightNaturalKey=" + this.flightNaturalKey + ")";
        }
    }

    /* compiled from: PackageDetailsPrimersQuery.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lwb/r0$b1;", "", "", "__typename", "Lge/sa;", "egdsTextWrapper", "<init>", "(Ljava/lang/String;Lge/sa;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lge/sa;", "()Lge/sa;", "packages_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: wb.r0$b1, reason: from toString */
    public static final /* data */ class Secondary2 {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final EgdsTextWrapper egdsTextWrapper;

        public Secondary2(@NotNull String __typename, @NotNull EgdsTextWrapper egdsTextWrapper) {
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
            if (!(other instanceof Secondary2)) {
                return false;
            }
            Secondary2 secondary2 = (Secondary2) other;
            return Intrinsics.m123810e(this.__typename, secondary2.__typename) && Intrinsics.m123810e(this.egdsTextWrapper, secondary2.egdsTextWrapper);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.egdsTextWrapper.hashCode();
        }

        @NotNull
        public String toString() {
            return "Secondary2(__typename=" + this.__typename + ", egdsTextWrapper=" + this.egdsTextWrapper + ")";
        }
    }

    /* compiled from: PackageDetailsPrimersQuery.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lwb/r0$c;", "", "", "__typename", "Lwb/r0$i0;", "onPackageUIButton", "<init>", "(Ljava/lang/String;Lwb/r0$i0;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lwb/r0$i0;", "()Lwb/r0$i0;", "packages_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: wb.r0$c, reason: from toString */
    public static final /* data */ class Action {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final OnPackageUIButton onPackageUIButton;

        public Action(@NotNull String __typename, @NotNull OnPackageUIButton onPackageUIButton) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(onPackageUIButton, "onPackageUIButton");
            this.__typename = __typename;
            this.onPackageUIButton = onPackageUIButton;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final OnPackageUIButton getOnPackageUIButton() {
            return this.onPackageUIButton;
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
            return Intrinsics.m123810e(this.__typename, action.__typename) && Intrinsics.m123810e(this.onPackageUIButton, action.onPackageUIButton);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.onPackageUIButton.hashCode();
        }

        @NotNull
        public String toString() {
            return "Action(__typename=" + this.__typename + ", onPackageUIButton=" + this.onPackageUIButton + ")";
        }
    }

    /* compiled from: PackageDetailsPrimersQuery.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lwb/r0$c0;", "", "", "__typename", "Lre/c30;", "mishopUIPlacardNotification", "<init>", "(Ljava/lang/String;Lre/c30;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lre/c30;", "()Lre/c30;", "packages_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: wb.r0$c0, reason: from toString */
    public static final /* data */ class Notification {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final MishopUIPlacardNotification mishopUIPlacardNotification;

        public Notification(@NotNull String __typename, MishopUIPlacardNotification mishopUIPlacardNotification) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            this.__typename = __typename;
            this.mishopUIPlacardNotification = mishopUIPlacardNotification;
        }

        /* renamed from: a, reason: from getter */
        public final MishopUIPlacardNotification getMishopUIPlacardNotification() {
            return this.mishopUIPlacardNotification;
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
            if (!(other instanceof Notification)) {
                return false;
            }
            Notification notification = (Notification) other;
            return Intrinsics.m123810e(this.__typename, notification.__typename) && Intrinsics.m123810e(this.mishopUIPlacardNotification, notification.mishopUIPlacardNotification);
        }

        public int hashCode() {
            int iHashCode = this.__typename.hashCode() * 31;
            MishopUIPlacardNotification mishopUIPlacardNotification = this.mishopUIPlacardNotification;
            return iHashCode + (mishopUIPlacardNotification == null ? 0 : mishopUIPlacardNotification.hashCode());
        }

        @NotNull
        public String toString() {
            return "Notification(__typename=" + this.__typename + ", mishopUIPlacardNotification=" + this.mishopUIPlacardNotification + ")";
        }
    }

    /* compiled from: PackageDetailsPrimersQuery.kt */
    @Metadata(m122959d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0005\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u001a\u0010\r\u001a\u00020\f2\b\u0010\u000b\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\r\u0010\u000eR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u000f\u0010\u0007¨\u0006\u0011"}, m122960d2 = {"Lwb/r0$c1;", "", "", TextNodeElement.JSON_PROPERTY_TEXT, "<init>", "(Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "packages_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: wb.r0$c1, reason: from toString */
    public static final /* data */ class Secondary {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String text;

        public Secondary(@NotNull String text) {
            Intrinsics.checkNotNullParameter(text, "text");
            this.text = text;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final String getText() {
            return this.text;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Secondary) && Intrinsics.m123810e(this.text, ((Secondary) other).text);
        }

        public int hashCode() {
            return this.text.hashCode();
        }

        @NotNull
        public String toString() {
            return "Secondary(text=" + this.text + ")";
        }
    }

    /* compiled from: PackageDetailsPrimersQuery.kt */
    @Metadata(m122959d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0010\u0010\u0012¨\u0006\u0013"}, m122960d2 = {"Lwb/r0$d;", "", "Lmd0/xb2;", "productType", "<init>", "(Lmd0/xb2;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lmd0/xb2;", "()Lmd0/xb2;", "packages_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: wb.r0$d, reason: from toString */
    public static final /* data */ class ActivityHeaderPrimer {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final xb2 productType;

        public ActivityHeaderPrimer(@NotNull xb2 productType) {
            Intrinsics.checkNotNullParameter(productType, "productType");
            this.productType = productType;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final xb2 getProductType() {
            return this.productType;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof ActivityHeaderPrimer) && this.productType == ((ActivityHeaderPrimer) other).productType;
        }

        public int hashCode() {
            return this.productType.hashCode();
        }

        @NotNull
        public String toString() {
            return "ActivityHeaderPrimer(productType=" + this.productType + ")";
        }
    }

    /* compiled from: PackageDetailsPrimersQuery.kt */
    @Metadata(m122959d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0087\b\u0018\u00002\u00020\u0001B\u0015\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\b\u001a\u00020\u0007HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0011\u0010\u0013¨\u0006\u0014"}, m122960d2 = {"Lwb/r0$d0;", "", "", "Lwb/r0$c0;", "notifications", "<init>", "(Ljava/util/List;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/util/List;", "()Ljava/util/List;", "packages_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: wb.r0$d0, reason: from toString */
    public static final /* data */ class NotificationPrimer {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final List<Notification> notifications;

        public NotificationPrimer(@NotNull List<Notification> notifications) {
            Intrinsics.checkNotNullParameter(notifications, "notifications");
            this.notifications = notifications;
        }

        @NotNull
        /* renamed from: a */
        public final List<Notification> m249011a() {
            return this.notifications;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof NotificationPrimer) && Intrinsics.m123810e(this.notifications, ((NotificationPrimer) other).notifications);
        }

        public int hashCode() {
            return this.notifications.hashCode();
        }

        @NotNull
        public String toString() {
            return "NotificationPrimer(notifications=" + this.notifications + ")";
        }
    }

    /* compiled from: PackageDetailsPrimersQuery.kt */
    @Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\t\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0012\u0010\u0014R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0015\u0010\u0017¨\u0006\u0018"}, m122960d2 = {"Lwb/r0$d1;", "", "Lwb/r0$x0;", "products", "Lmd0/jc3;", "shoppingPath", "<init>", "(Lwb/r0$x0;Lmd0/jc3;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lwb/r0$x0;", "()Lwb/r0$x0;", "b", "Lmd0/jc3;", "()Lmd0/jc3;", "packages_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: wb.r0$d1, reason: from toString */
    public static final /* data */ class ShoppedProduct {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final Products products;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final jc3 shoppingPath;

        public ShoppedProduct(@NotNull Products products, @NotNull jc3 shoppingPath) {
            Intrinsics.checkNotNullParameter(products, "products");
            Intrinsics.checkNotNullParameter(shoppingPath, "shoppingPath");
            this.products = products;
            this.shoppingPath = shoppingPath;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final Products getProducts() {
            return this.products;
        }

        @NotNull
        /* renamed from: b, reason: from getter */
        public final jc3 getShoppingPath() {
            return this.shoppingPath;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof ShoppedProduct)) {
                return false;
            }
            ShoppedProduct shoppedProduct = (ShoppedProduct) other;
            return Intrinsics.m123810e(this.products, shoppedProduct.products) && this.shoppingPath == shoppedProduct.shoppingPath;
        }

        public int hashCode() {
            return (this.products.hashCode() * 31) + this.shoppingPath.hashCode();
        }

        @NotNull
        public String toString() {
            return "ShoppedProduct(products=" + this.products + ", shoppingPath=" + this.shoppingPath + ")";
        }
    }

    /* compiled from: PackageDetailsPrimersQuery.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lwb/r0$e;", "", "", "__typename", "Lke/l;", "clientSideAnalytics", "<init>", "(Ljava/lang/String;Lke/l;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lke/l;", "()Lke/l;", "packages_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: wb.r0$e, reason: from toString */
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

    /* compiled from: PackageDetailsPrimersQuery.kt */
    @Metadata(m122959d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0016\b\u0087\b\u0018\u00002\u00020\u0001B9\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\f¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0010\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0013\u001a\u00020\u0012HÖ\u0001¢\u0006\u0004\b\u0013\u0010\u0014J\u001a\u0010\u0017\u001a\u00020\u00162\b\u0010\u0015\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0017\u0010\u0018R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u001b\u0010\u0011R\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u0019\u0010\u001eR\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u001f\u0010 \u001a\u0004\b!\u0010\"R\u0017\u0010\t\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b!\u0010#\u001a\u0004\b\u001c\u0010$R \u0010\u000b\u001a\u00020\n8\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b%\u0010&\u0012\u0004\b(\u0010)\u001a\u0004\b\u001f\u0010'R\u0017\u0010\r\u001a\u00020\f8\u0006¢\u0006\f\n\u0004\b\u001b\u0010*\u001a\u0004\b%\u0010+¨\u0006,"}, m122960d2 = {"Lwb/r0$e0;", "", "", FlightsConstants.UPSELL_OFFER_TOKEN, "Lwb/r0$k;", "contentHeader", "Lwb/r0$r;", "fallbackError", "Lwb/r0$o;", "detailsCriteria", "Lwb/r0$q;", "errorMessage", "Lwb/r0$b0;", "naturalKey", "<init>", "(Ljava/lang/String;Lwb/r0$k;Lwb/r0$r;Lwb/r0$o;Lwb/r0$q;Lwb/r0$b0;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", PhoneLaunchActivity.TAG, "b", "Lwb/r0$k;", "()Lwb/r0$k;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Lwb/r0$r;", "d", "()Lwb/r0$r;", "Lwb/r0$o;", "()Lwb/r0$o;", "e", "Lwb/r0$q;", "()Lwb/r0$q;", "getErrorMessage$annotations", "()V", "Lwb/r0$b0;", "()Lwb/r0$b0;", "packages_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: wb.r0$e0, reason: from toString */
    public static final /* data */ class OnMishopUIFlightContentPrimer {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String upsellOfferToken;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final ContentHeader contentHeader;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        @NotNull
        public final FallbackError fallbackError;

        /* renamed from: d, reason: from kotlin metadata and from toString */
        @NotNull
        public final DetailsCriteria detailsCriteria;

        /* renamed from: e, reason: from kotlin metadata and from toString */
        @NotNull
        public final ErrorMessage errorMessage;

        /* renamed from: f, reason: from kotlin metadata and from toString */
        @NotNull
        public final NaturalKey naturalKey;

        public OnMishopUIFlightContentPrimer(@NotNull String upsellOfferToken, ContentHeader contentHeader, @NotNull FallbackError fallbackError, @NotNull DetailsCriteria detailsCriteria, @NotNull ErrorMessage errorMessage, @NotNull NaturalKey naturalKey) {
            Intrinsics.checkNotNullParameter(upsellOfferToken, "upsellOfferToken");
            Intrinsics.checkNotNullParameter(fallbackError, "fallbackError");
            Intrinsics.checkNotNullParameter(detailsCriteria, "detailsCriteria");
            Intrinsics.checkNotNullParameter(errorMessage, "errorMessage");
            Intrinsics.checkNotNullParameter(naturalKey, "naturalKey");
            this.upsellOfferToken = upsellOfferToken;
            this.contentHeader = contentHeader;
            this.fallbackError = fallbackError;
            this.detailsCriteria = detailsCriteria;
            this.errorMessage = errorMessage;
            this.naturalKey = naturalKey;
        }

        /* renamed from: a, reason: from getter */
        public final ContentHeader getContentHeader() {
            return this.contentHeader;
        }

        @NotNull
        /* renamed from: b, reason: from getter */
        public final DetailsCriteria getDetailsCriteria() {
            return this.detailsCriteria;
        }

        @NotNull
        /* renamed from: c, reason: from getter */
        public final ErrorMessage getErrorMessage() {
            return this.errorMessage;
        }

        @NotNull
        /* renamed from: d, reason: from getter */
        public final FallbackError getFallbackError() {
            return this.fallbackError;
        }

        @NotNull
        /* renamed from: e, reason: from getter */
        public final NaturalKey getNaturalKey() {
            return this.naturalKey;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof OnMishopUIFlightContentPrimer)) {
                return false;
            }
            OnMishopUIFlightContentPrimer onMishopUIFlightContentPrimer = (OnMishopUIFlightContentPrimer) other;
            return Intrinsics.m123810e(this.upsellOfferToken, onMishopUIFlightContentPrimer.upsellOfferToken) && Intrinsics.m123810e(this.contentHeader, onMishopUIFlightContentPrimer.contentHeader) && Intrinsics.m123810e(this.fallbackError, onMishopUIFlightContentPrimer.fallbackError) && Intrinsics.m123810e(this.detailsCriteria, onMishopUIFlightContentPrimer.detailsCriteria) && Intrinsics.m123810e(this.errorMessage, onMishopUIFlightContentPrimer.errorMessage) && Intrinsics.m123810e(this.naturalKey, onMishopUIFlightContentPrimer.naturalKey);
        }

        @NotNull
        /* renamed from: f, reason: from getter */
        public final String getUpsellOfferToken() {
            return this.upsellOfferToken;
        }

        public int hashCode() {
            int iHashCode = this.upsellOfferToken.hashCode() * 31;
            ContentHeader contentHeader = this.contentHeader;
            return ((((((((iHashCode + (contentHeader == null ? 0 : contentHeader.hashCode())) * 31) + this.fallbackError.hashCode()) * 31) + this.detailsCriteria.hashCode()) * 31) + this.errorMessage.hashCode()) * 31) + this.naturalKey.hashCode();
        }

        @NotNull
        public String toString() {
            return "OnMishopUIFlightContentPrimer(upsellOfferToken=" + this.upsellOfferToken + ", contentHeader=" + this.contentHeader + ", fallbackError=" + this.fallbackError + ", detailsCriteria=" + this.detailsCriteria + ", errorMessage=" + this.errorMessage + ", naturalKey=" + this.naturalKey + ")";
        }
    }

    /* compiled from: PackageDetailsPrimersQuery.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lwb/r0$e1;", "", "", "__typename", "Lzj/w4;", FlightsConstants.SHOPPING_CONTEXT, "<init>", "(Ljava/lang/String;Lzj/w4;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lzj/w4;", "()Lzj/w4;", "packages_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: wb.r0$e1, reason: from toString */
    public static final /* data */ class ShoppingContext1 {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final p813zj.ShoppingContext shoppingContext;

        public ShoppingContext1(@NotNull String __typename, @NotNull p813zj.ShoppingContext shoppingContext) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(shoppingContext, "shoppingContext");
            this.__typename = __typename;
            this.shoppingContext = shoppingContext;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final p813zj.ShoppingContext getShoppingContext() {
            return this.shoppingContext;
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
            if (!(other instanceof ShoppingContext1)) {
                return false;
            }
            ShoppingContext1 shoppingContext1 = (ShoppingContext1) other;
            return Intrinsics.m123810e(this.__typename, shoppingContext1.__typename) && Intrinsics.m123810e(this.shoppingContext, shoppingContext1.shoppingContext);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.shoppingContext.hashCode();
        }

        @NotNull
        public String toString() {
            return "ShoppingContext1(__typename=" + this.__typename + ", shoppingContext=" + this.shoppingContext + ")";
        }
    }

    /* compiled from: PackageDetailsPrimersQuery.kt */
    @Metadata(m122959d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0087\b\u0018\u00002\u00020\u0001B\u001b\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\u0007\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000e\u0010\u000fR\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0010\u0010\bR\u0019\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0011\u001a\u0004\b\u0012\u0010\b¨\u0006\u0013"}, m122960d2 = {"Lwb/r0$f;", "", "", Constants.HOTEL_FILTER_ACCESSIBILITY, "primary", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "packages_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: wb.r0$f, reason: from toString */
    public static final /* data */ class Button1 {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        public final String accessibility;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final String primary;

        public Button1(String str, String str2) {
            this.accessibility = str;
            this.primary = str2;
        }

        /* renamed from: a, reason: from getter */
        public final String getAccessibility() {
            return this.accessibility;
        }

        /* renamed from: b, reason: from getter */
        public final String getPrimary() {
            return this.primary;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Button1)) {
                return false;
            }
            Button1 button1 = (Button1) other;
            return Intrinsics.m123810e(this.accessibility, button1.accessibility) && Intrinsics.m123810e(this.primary, button1.primary);
        }

        public int hashCode() {
            String str = this.accessibility;
            int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
            String str2 = this.primary;
            return iHashCode + (str2 != null ? str2.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "Button1(accessibility=" + this.accessibility + ", primary=" + this.primary + ")";
        }
    }

    /* compiled from: PackageDetailsPrimersQuery.kt */
    @Metadata(m122959d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u000f\b\u0087\b\u0018\u00002\u00020\u0001B/\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\n\u001a\u00020\b¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\r\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u0010\u001a\u00020\u000fHÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u001a\u0010\u0014\u001a\u00020\u00132\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0014\u0010\u0015R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0016\u0010\u0018R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u0019\u0010\u001bR\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001c\u0010\u001eR\u0017\u0010\t\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b\u001f\u0010 \u001a\u0004\b\u001f\u0010\u000eR\u0017\u0010\n\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b!\u0010 \u001a\u0004\b!\u0010\u000e¨\u0006\""}, m122960d2 = {"Lwb/r0$f0;", "", "Lwb/r0$h;", "changePropertyAction", "Lwb/r0$i;", "changeRoomAction", "Lwb/r0$a0;", "naturalKey", "", "relativeChangePropertyLink", "relativeChangeRoomLink", "<init>", "(Lwb/r0$h;Lwb/r0$i;Lwb/r0$a0;Ljava/lang/String;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lwb/r0$h;", "()Lwb/r0$h;", "b", "Lwb/r0$i;", "()Lwb/r0$i;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Lwb/r0$a0;", "()Lwb/r0$a0;", "d", "Ljava/lang/String;", "e", "packages_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: wb.r0$f0, reason: from toString */
    public static final /* data */ class OnMishopUIPropertyContentPrimer {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final ChangePropertyAction changePropertyAction;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final ChangeRoomAction changeRoomAction;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        @NotNull
        public final NaturalKey1 naturalKey;

        /* renamed from: d, reason: from kotlin metadata and from toString */
        @NotNull
        public final String relativeChangePropertyLink;

        /* renamed from: e, reason: from kotlin metadata and from toString */
        @NotNull
        public final String relativeChangeRoomLink;

        public OnMishopUIPropertyContentPrimer(@NotNull ChangePropertyAction changePropertyAction, @NotNull ChangeRoomAction changeRoomAction, @NotNull NaturalKey1 naturalKey, @NotNull String relativeChangePropertyLink, @NotNull String relativeChangeRoomLink) {
            Intrinsics.checkNotNullParameter(changePropertyAction, "changePropertyAction");
            Intrinsics.checkNotNullParameter(changeRoomAction, "changeRoomAction");
            Intrinsics.checkNotNullParameter(naturalKey, "naturalKey");
            Intrinsics.checkNotNullParameter(relativeChangePropertyLink, "relativeChangePropertyLink");
            Intrinsics.checkNotNullParameter(relativeChangeRoomLink, "relativeChangeRoomLink");
            this.changePropertyAction = changePropertyAction;
            this.changeRoomAction = changeRoomAction;
            this.naturalKey = naturalKey;
            this.relativeChangePropertyLink = relativeChangePropertyLink;
            this.relativeChangeRoomLink = relativeChangeRoomLink;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final ChangePropertyAction getChangePropertyAction() {
            return this.changePropertyAction;
        }

        @NotNull
        /* renamed from: b, reason: from getter */
        public final ChangeRoomAction getChangeRoomAction() {
            return this.changeRoomAction;
        }

        @NotNull
        /* renamed from: c, reason: from getter */
        public final NaturalKey1 getNaturalKey() {
            return this.naturalKey;
        }

        @NotNull
        /* renamed from: d, reason: from getter */
        public final String getRelativeChangePropertyLink() {
            return this.relativeChangePropertyLink;
        }

        @NotNull
        /* renamed from: e, reason: from getter */
        public final String getRelativeChangeRoomLink() {
            return this.relativeChangeRoomLink;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof OnMishopUIPropertyContentPrimer)) {
                return false;
            }
            OnMishopUIPropertyContentPrimer onMishopUIPropertyContentPrimer = (OnMishopUIPropertyContentPrimer) other;
            return Intrinsics.m123810e(this.changePropertyAction, onMishopUIPropertyContentPrimer.changePropertyAction) && Intrinsics.m123810e(this.changeRoomAction, onMishopUIPropertyContentPrimer.changeRoomAction) && Intrinsics.m123810e(this.naturalKey, onMishopUIPropertyContentPrimer.naturalKey) && Intrinsics.m123810e(this.relativeChangePropertyLink, onMishopUIPropertyContentPrimer.relativeChangePropertyLink) && Intrinsics.m123810e(this.relativeChangeRoomLink, onMishopUIPropertyContentPrimer.relativeChangeRoomLink);
        }

        public int hashCode() {
            return (((((((this.changePropertyAction.hashCode() * 31) + this.changeRoomAction.hashCode()) * 31) + this.naturalKey.hashCode()) * 31) + this.relativeChangePropertyLink.hashCode()) * 31) + this.relativeChangeRoomLink.hashCode();
        }

        @NotNull
        public String toString() {
            return "OnMishopUIPropertyContentPrimer(changePropertyAction=" + this.changePropertyAction + ", changeRoomAction=" + this.changeRoomAction + ", naturalKey=" + this.naturalKey + ", relativeChangePropertyLink=" + this.relativeChangePropertyLink + ", relativeChangeRoomLink=" + this.relativeChangeRoomLink + ")";
        }
    }

    /* compiled from: PackageDetailsPrimersQuery.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lwb/r0$f1;", "", "", "__typename", "Lzj/w4;", FlightsConstants.SHOPPING_CONTEXT, "<init>", "(Ljava/lang/String;Lzj/w4;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lzj/w4;", "()Lzj/w4;", "packages_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: wb.r0$f1, reason: from toString */
    public static final /* data */ class ShoppingContext {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final p813zj.ShoppingContext shoppingContext;

        public ShoppingContext(@NotNull String __typename, @NotNull p813zj.ShoppingContext shoppingContext) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(shoppingContext, "shoppingContext");
            this.__typename = __typename;
            this.shoppingContext = shoppingContext;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final p813zj.ShoppingContext getShoppingContext() {
            return this.shoppingContext;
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
            if (!(other instanceof ShoppingContext)) {
                return false;
            }
            ShoppingContext shoppingContext = (ShoppingContext) other;
            return Intrinsics.m123810e(this.__typename, shoppingContext.__typename) && Intrinsics.m123810e(this.shoppingContext, shoppingContext.shoppingContext);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.shoppingContext.hashCode();
        }

        @NotNull
        public String toString() {
            return "ShoppingContext(__typename=" + this.__typename + ", shoppingContext=" + this.shoppingContext + ")";
        }
    }

    /* compiled from: PackageDetailsPrimersQuery.kt */
    @Metadata(m122959d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0005\b\u0087\b\u0018\u00002\u00020\u0001B\u0011\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u001a\u0010\r\u001a\u00020\f2\b\u0010\u000b\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\r\u0010\u000eR\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u000f\u0010\u0007¨\u0006\u0011"}, m122960d2 = {"Lwb/r0$g;", "", "", "primary", "<init>", "(Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "packages_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: wb.r0$g, reason: from toString */
    public static final /* data */ class Button {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        public final String primary;

        public Button(String str) {
            this.primary = str;
        }

        /* renamed from: a, reason: from getter */
        public final String getPrimary() {
            return this.primary;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Button) && Intrinsics.m123810e(this.primary, ((Button) other).primary);
        }

        public int hashCode() {
            String str = this.primary;
            if (str == null) {
                return 0;
            }
            return str.hashCode();
        }

        @NotNull
        public String toString() {
            return "Button(primary=" + this.primary + ")";
        }
    }

    /* compiled from: PackageDetailsPrimersQuery.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lwb/r0$g0;", "", "", "__typename", "Lre/i90;", "packageDetailsPrimersError", "<init>", "(Ljava/lang/String;Lre/i90;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lre/i90;", "()Lre/i90;", "packages_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: wb.r0$g0, reason: from toString */
    public static final /* data */ class OnPackageDetailsPrimersError {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final PackageDetailsPrimersError packageDetailsPrimersError;

        public OnPackageDetailsPrimersError(@NotNull String __typename, @NotNull PackageDetailsPrimersError packageDetailsPrimersError) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(packageDetailsPrimersError, "packageDetailsPrimersError");
            this.__typename = __typename;
            this.packageDetailsPrimersError = packageDetailsPrimersError;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final PackageDetailsPrimersError getPackageDetailsPrimersError() {
            return this.packageDetailsPrimersError;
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
            if (!(other instanceof OnPackageDetailsPrimersError)) {
                return false;
            }
            OnPackageDetailsPrimersError onPackageDetailsPrimersError = (OnPackageDetailsPrimersError) other;
            return Intrinsics.m123810e(this.__typename, onPackageDetailsPrimersError.__typename) && Intrinsics.m123810e(this.packageDetailsPrimersError, onPackageDetailsPrimersError.packageDetailsPrimersError);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.packageDetailsPrimersError.hashCode();
        }

        @NotNull
        public String toString() {
            return "OnPackageDetailsPrimersError(__typename=" + this.__typename + ", packageDetailsPrimersError=" + this.packageDetailsPrimersError + ")";
        }
    }

    /* compiled from: PackageDetailsPrimersQuery.kt */
    @Metadata(m122959d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0005\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u001a\u0010\r\u001a\u00020\f2\b\u0010\u000b\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\r\u0010\u000eR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u000f\u0010\u0007¨\u0006\u0011"}, m122960d2 = {"Lwb/r0$g1;", "", "", "multiItemSessionId", "<init>", "(Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "packages_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: wb.r0$g1, reason: from toString */
    public static final /* data */ class State {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String multiItemSessionId;

        public State(@NotNull String multiItemSessionId) {
            Intrinsics.checkNotNullParameter(multiItemSessionId, "multiItemSessionId");
            this.multiItemSessionId = multiItemSessionId;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final String getMultiItemSessionId() {
            return this.multiItemSessionId;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof State) && Intrinsics.m123810e(this.multiItemSessionId, ((State) other).multiItemSessionId);
        }

        public int hashCode() {
            return this.multiItemSessionId.hashCode();
        }

        @NotNull
        public String toString() {
            return "State(multiItemSessionId=" + this.multiItemSessionId + ")";
        }
    }

    /* compiled from: PackageDetailsPrimersQuery.kt */
    @Metadata(m122959d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0010\u0010\u0012¨\u0006\u0013"}, m122960d2 = {"Lwb/r0$h;", "", "Lwb/r0$f1;", FlightsConstants.SHOPPING_CONTEXT, "<init>", "(Lwb/r0$f1;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lwb/r0$f1;", "()Lwb/r0$f1;", "packages_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: wb.r0$h, reason: from toString */
    public static final /* data */ class ChangePropertyAction {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final ShoppingContext shoppingContext;

        public ChangePropertyAction(@NotNull ShoppingContext shoppingContext) {
            Intrinsics.checkNotNullParameter(shoppingContext, "shoppingContext");
            this.shoppingContext = shoppingContext;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final ShoppingContext getShoppingContext() {
            return this.shoppingContext;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof ChangePropertyAction) && Intrinsics.m123810e(this.shoppingContext, ((ChangePropertyAction) other).shoppingContext);
        }

        public int hashCode() {
            return this.shoppingContext.hashCode();
        }

        @NotNull
        public String toString() {
            return "ChangePropertyAction(shoppingContext=" + this.shoppingContext + ")";
        }
    }

    /* compiled from: PackageDetailsPrimersQuery.kt */
    @Metadata(m122959d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0010\u0010\u0012¨\u0006\u0013"}, m122960d2 = {"Lwb/r0$h0;", "", "Lwb/r0$w;", "headerPrimer", "<init>", "(Lwb/r0$w;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lwb/r0$w;", "()Lwb/r0$w;", "packages_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: wb.r0$h0, reason: from toString */
    public static final /* data */ class OnPackageDetailsProductContentPrimer {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final HeaderPrimer headerPrimer;

        public OnPackageDetailsProductContentPrimer(@NotNull HeaderPrimer headerPrimer) {
            Intrinsics.checkNotNullParameter(headerPrimer, "headerPrimer");
            this.headerPrimer = headerPrimer;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final HeaderPrimer getHeaderPrimer() {
            return this.headerPrimer;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof OnPackageDetailsProductContentPrimer) && Intrinsics.m123810e(this.headerPrimer, ((OnPackageDetailsProductContentPrimer) other).headerPrimer);
        }

        public int hashCode() {
            return this.headerPrimer.hashCode();
        }

        @NotNull
        public String toString() {
            return "OnPackageDetailsProductContentPrimer(headerPrimer=" + this.headerPrimer + ")";
        }
    }

    /* compiled from: PackageDetailsPrimersQuery.kt */
    @Metadata(m122959d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010 \n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u000b\b\u0087\b\u0018\u00002\u00020\u0001B'\u0012\u000e\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\r\u001a\u00020\u0003HÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R\u001f\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0013\u0010\u0015R\u0017\u0010\u0005\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0016\u0010\u000eR\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u0018\u0010\u001a¨\u0006\u001b"}, m122960d2 = {"Lwb/r0$h1;", "", "", "", "ages", "count", "Lmd0/fp3;", Constants.HOTEL_FILTER_TRAVELER_TYPE, "<init>", "(Ljava/util/List;ILmd0/fp3;)V", "", "toString", "()Ljava/lang/String;", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/util/List;", "()Ljava/util/List;", "b", "I", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Lmd0/fp3;", "()Lmd0/fp3;", "packages_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: wb.r0$h1, reason: from toString */
    public static final /* data */ class TravelerDetail {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        public final List<Integer> ages;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final int count;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        @NotNull
        public final fp3 travelerType;

        public TravelerDetail(List<Integer> list, int i14, @NotNull fp3 travelerType) {
            Intrinsics.checkNotNullParameter(travelerType, "travelerType");
            this.ages = list;
            this.count = i14;
            this.travelerType = travelerType;
        }

        /* renamed from: a */
        public final List<Integer> m249039a() {
            return this.ages;
        }

        /* renamed from: b, reason: from getter */
        public final int getCount() {
            return this.count;
        }

        @NotNull
        /* renamed from: c, reason: from getter */
        public final fp3 getTravelerType() {
            return this.travelerType;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof TravelerDetail)) {
                return false;
            }
            TravelerDetail travelerDetail = (TravelerDetail) other;
            return Intrinsics.m123810e(this.ages, travelerDetail.ages) && this.count == travelerDetail.count && this.travelerType == travelerDetail.travelerType;
        }

        public int hashCode() {
            List<Integer> list = this.ages;
            return ((((list == null ? 0 : list.hashCode()) * 31) + Integer.hashCode(this.count)) * 31) + this.travelerType.hashCode();
        }

        @NotNull
        public String toString() {
            return "TravelerDetail(ages=" + this.ages + ", count=" + this.count + ", travelerType=" + this.travelerType + ")";
        }
    }

    /* compiled from: PackageDetailsPrimersQuery.kt */
    @Metadata(m122959d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0010\u0010\u0012¨\u0006\u0013"}, m122960d2 = {"Lwb/r0$i;", "", "Lwb/r0$e1;", FlightsConstants.SHOPPING_CONTEXT, "<init>", "(Lwb/r0$e1;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lwb/r0$e1;", "()Lwb/r0$e1;", "packages_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: wb.r0$i, reason: from toString */
    public static final /* data */ class ChangeRoomAction {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final ShoppingContext1 shoppingContext;

        public ChangeRoomAction(@NotNull ShoppingContext1 shoppingContext) {
            Intrinsics.checkNotNullParameter(shoppingContext, "shoppingContext");
            this.shoppingContext = shoppingContext;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final ShoppingContext1 getShoppingContext() {
            return this.shoppingContext;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof ChangeRoomAction) && Intrinsics.m123810e(this.shoppingContext, ((ChangeRoomAction) other).shoppingContext);
        }

        public int hashCode() {
            return this.shoppingContext.hashCode();
        }

        @NotNull
        public String toString() {
            return "ChangeRoomAction(shoppingContext=" + this.shoppingContext + ")";
        }
    }

    /* compiled from: PackageDetailsPrimersQuery.kt */
    @Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\t\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0016\u001a\u0004\b\u0012\u0010\u0017¨\u0006\u0018"}, m122960d2 = {"Lwb/r0$i0;", "", "Lwb/r0$g;", "button", "Lwb/r0$a;", "action", "<init>", "(Lwb/r0$g;Lwb/r0$a;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lwb/r0$g;", "b", "()Lwb/r0$g;", "Lwb/r0$a;", "()Lwb/r0$a;", "packages_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: wb.r0$i0, reason: from toString */
    public static final /* data */ class OnPackageUIButton {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final Button button;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final Action1 action;

        public OnPackageUIButton(@NotNull Button button, @NotNull Action1 action) {
            Intrinsics.checkNotNullParameter(button, "button");
            Intrinsics.checkNotNullParameter(action, "action");
            this.button = button;
            this.action = action;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final Action1 getAction() {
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
            if (!(other instanceof OnPackageUIButton)) {
                return false;
            }
            OnPackageUIButton onPackageUIButton = (OnPackageUIButton) other;
            return Intrinsics.m123810e(this.button, onPackageUIButton.button) && Intrinsics.m123810e(this.action, onPackageUIButton.action);
        }

        public int hashCode() {
            return (this.button.hashCode() * 31) + this.action.hashCode();
        }

        @NotNull
        public String toString() {
            return "OnPackageUIButton(button=" + this.button + ", action=" + this.action + ")";
        }
    }

    /* compiled from: PackageDetailsPrimersQuery.kt */
    @Metadata(m122959d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0007\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0011\u0010\u0007\u001a\u00020\u00048F¢\u0006\u0006\u001a\u0004\b\u0005\u0010\u0006R\u0014\u0010\b\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\b\u0010\tR\u0014\u0010\n\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\n\u0010\t¨\u0006\u000b"}, m122960d2 = {"Lwb/r0$j;", "", "<init>", "()V", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ljava/lang/String;", "OPERATION_DOCUMENT", "OPERATION_ID", "Ljava/lang/String;", "OPERATION_NAME", "packages_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: wb.r0$j, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        /* renamed from: a */
        public final String m249045a() {
            return "query PackageDetailsPrimers($context: ContextInput!, $multiItemPriceToken: String, $multiItemSessionId: String!) { packagePrimers(context: $context) { prebundlePackageDetailsPrimers(multiItemPriceToken: $multiItemPriceToken, multiItemSessionId: $multiItemSessionId) { __typename ... on PrebundlePackageDetailsPrimersSuccess { heading { __typename ...egdsHeadingFragment } primers { notificationPrimer { notifications { __typename ...mishopUIPlacardNotification } } productContentPrimers { __typename ... on PackageDetailsProductContentPrimer { headerPrimer { activityHeaderPrimer { productType } flightHeaderPrimer { productType } groundTransferHeaderPrimer { productType } propertyHeaderPrimer { productType } } } productContentPrimer { __typename ... on MishopUIFlightContentPrimer { upsellOfferToken contentHeader { primary { text } secondaries { text } } fallbackError { __typename ... on PackageUIMessagingCard { action { __typename ... on PackageUIButton { button { primary } action { __typename ...uiLinkAction } } } graphic { __typename ...iconFragment } primary { __typename ...egdsHeadingFragment } secondaries { __typename ...egdsTextWrapper } } } detailsCriteria { travelerDetails { ages count travelerType } journeyCriteria { origin destination departureDate { __typename ...date } flightsCabinClass } tripType } errorMessage { text } naturalKey { __typename ...FlightNaturalKey } } ... on MishopUIPropertyContentPrimer { changePropertyAction { shoppingContext { __typename ...shoppingContext } } changeRoomAction { shoppingContext { __typename ...shoppingContext } } naturalKey { __typename ...PropertyNaturalKey } relativeChangePropertyLink relativeChangeRoomLink } } } pricingDetailsPrimer { shoppedProducts { products { flights { __typename ...FlightNaturalKey } properties { __typename ...PropertyNaturalKey } packages { __typename ...PackageNaturalKey } } shoppingPath } } } state { multiItemSessionId } criticalModuleFailureError { __typename ... on PackageUIExternalLinkEmptyStateError { errorAction { __typename ... on PackageUIExternalLinkAction { action { __typename ...MultiItemShoppingActionFragment } analytics { __typename ...clientSideAnalytics } button { accessibility primary } } } icon { __typename ...iconFragment } primary { __typename ...egdsHeadingFragment } secondaries { __typename ...egdsTextWrapper } } } } ... on PackageDetailsPrimersError { __typename ...packageDetailsPrimersError } } } }  fragment egdsHeadingFragment on EGDSHeading { text headingType }  fragment FlightNaturalKey on FlightNaturalKey { offerToken productTokens travelers { age type } ancillaryId }  fragment date on Date { day month year }  fragment PropertyNaturalKey on PropertyNaturalKey { checkIn { __typename ...date } checkOut { __typename ...date } id inventoryType noCreditCard ratePlanId ratePlanType roomTypeId rooms { childAges numberOfAdults } petsIncluded shoppingPath }  fragment mishopUIPlacardNotification on MishopUIPlacardNotification { multiItemPriceToken placardType priceDetailsOptions { metaDeeplink native } shoppedProducts { products { __typename ... on MultiItemProducts { activities { offerToken productToken } cars { offerToken specialEquipments } flights { __typename ...FlightNaturalKey } groundTransfers { offerToken } packages { offerToken } properties { __typename ...PropertyNaturalKey } } } shoppingPath } }  fragment httpURI on HttpURI { value relativePath }  fragment geoURI on GeoURI { latitude longitude uncertainty }  fragment mailToURI on MailToURI { emailAddress }  fragment telURI on TelURI { phoneNumber }  fragment uri on URI { __typename value ...httpURI ...geoURI ...mailToURI ...telURI }  fragment clientSideAnalytics on ClientSideAnalytics { linkName referrerId eventType }  fragment uiLinkAction on UILinkAction { accessibility resource { __typename ...uri } target analytics { __typename ...clientSideAnalytics } }  fragment iconFragment on Icon { description id token size theme spotLight title withBackground }  fragment egdsHeading on EGDSHeading { text headingType }  fragment icon on Icon { id description size token theme title spotLight }  fragment mark on Mark { __typename description token url { __typename ...httpURI } markSize: size }  fragment UIGraphicFragment on UIGraphic { __typename ... on Icon { __typename ...icon } ... on Illustration { description id link: url } ... on Mark { __typename ...mark } }  fragment egdsGraphicText on EGDSGraphicText { text graphic { __typename ...UIGraphicFragment } trailingGraphics { __typename ...UIGraphicFragment } }  fragment egdsPlainText on EGDSPlainText { text accessibility }  fragment egdsStylizedText on EGDSStylizedText { text theme weight size }  fragment egdsIconText on EGDSIconText { icon { __typename ...icon } text __typename }  fragment egdsParagraph on EGDSParagraph { text style }  fragment egdsStandardLink on EGDSStandardLink { text disabled linkTextSize: size iconPosition linkIcon: icon { __typename ...icon } linkAction: action { __typename ...uiLinkAction } }  fragment egdsInlineLink on EGDSInlineLink { text disabled linkTextSize: size linkAction: action { __typename ...uiLinkAction } }  fragment egdsSpannableText on EGDSSpannableText { contents { __typename ...egdsHeading ...egdsIconText ...egdsPlainText ...egdsParagraph ...egdsStylizedText ...egdsStandardLink ...egdsInlineLink ...egdsGraphicText } inlineContent { __typename ...egdsGraphicText ...egdsPlainText ...egdsHeading ...egdsStandardLink ...egdsInlineLink ...egdsStylizedText } text }  fragment egdsTextWrapper on EGDSText { __typename ...egdsHeading ...egdsGraphicText ...egdsPlainText ...egdsStylizedText ...egdsIconText ...egdsParagraph ...egdsStandardLink ...egdsSpannableText ...egdsInlineLink }  fragment shoppingContext on ShoppingContext { multiItem { id packageType } }  fragment PackageNaturalKey on PackageNaturalKey { offerToken }  fragment MultiItemShoppingActionFragment on SelectPackageMultiItemShoppingAction { packageOfferId shoppingContext { multiItem { id packageType } } }  fragment packageDetailsPrimersError on PackageDetailsPrimersError { content { errorAction { analytics { __typename ...clientSideAnalytics } button { accessibility primary } } icon { __typename ...iconFragment } secondaries { __typename ...egdsTextWrapper } primary { __typename ...egdsHeadingFragment } } }";
        }

        public Companion() {
        }
    }

    /* compiled from: PackageDetailsPrimersQuery.kt */
    @Metadata(m122959d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\f\b\u0087\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u000e\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u001a\u0010\u0012\u001a\u00020\u00112\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0012\u0010\u0013R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0014\u0010\u0016R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0017\u0010\u0019R\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001a\u0010\u001c¨\u0006\u001d"}, m122960d2 = {"Lwb/r0$j0;", "", "Lwb/r0$b;", "action", "Lwb/r0$e;", "analytics", "Lwb/r0$f;", "button", "<init>", "(Lwb/r0$b;Lwb/r0$e;Lwb/r0$f;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lwb/r0$b;", "()Lwb/r0$b;", "b", "Lwb/r0$e;", "()Lwb/r0$e;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Lwb/r0$f;", "()Lwb/r0$f;", "packages_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: wb.r0$j0, reason: from toString */
    public static final /* data */ class OnPackageUIExternalLinkAction {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final Action2 action;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final Analytics analytics;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        @NotNull
        public final Button1 button;

        public OnPackageUIExternalLinkAction(@NotNull Action2 action, @NotNull Analytics analytics, @NotNull Button1 button) {
            Intrinsics.checkNotNullParameter(action, "action");
            Intrinsics.checkNotNullParameter(analytics, "analytics");
            Intrinsics.checkNotNullParameter(button, "button");
            this.action = action;
            this.analytics = analytics;
            this.button = button;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final Action2 getAction() {
            return this.action;
        }

        @NotNull
        /* renamed from: b, reason: from getter */
        public final Analytics getAnalytics() {
            return this.analytics;
        }

        @NotNull
        /* renamed from: c, reason: from getter */
        public final Button1 getButton() {
            return this.button;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof OnPackageUIExternalLinkAction)) {
                return false;
            }
            OnPackageUIExternalLinkAction onPackageUIExternalLinkAction = (OnPackageUIExternalLinkAction) other;
            return Intrinsics.m123810e(this.action, onPackageUIExternalLinkAction.action) && Intrinsics.m123810e(this.analytics, onPackageUIExternalLinkAction.analytics) && Intrinsics.m123810e(this.button, onPackageUIExternalLinkAction.button);
        }

        public int hashCode() {
            return (((this.action.hashCode() * 31) + this.analytics.hashCode()) * 31) + this.button.hashCode();
        }

        @NotNull
        public String toString() {
            return "OnPackageUIExternalLinkAction(action=" + this.action + ", analytics=" + this.analytics + ", button=" + this.button + ")";
        }
    }

    /* compiled from: PackageDetailsPrimersQuery.kt */
    @Metadata(m122959d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\t\b\u0087\b\u0018\u00002\u00020\u0001B\u001d\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0013\u0010\u0015R\u001d\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0016\u0010\u0018¨\u0006\u0019"}, m122960d2 = {"Lwb/r0$k;", "", "Lwb/r0$t0;", "primary", "", "Lwb/r0$c1;", "secondaries", "<init>", "(Lwb/r0$t0;Ljava/util/List;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lwb/r0$t0;", "()Lwb/r0$t0;", "b", "Ljava/util/List;", "()Ljava/util/List;", "packages_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: wb.r0$k, reason: from toString */
    public static final /* data */ class ContentHeader {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final Primary primary;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final List<Secondary> secondaries;

        public ContentHeader(@NotNull Primary primary, @NotNull List<Secondary> secondaries) {
            Intrinsics.checkNotNullParameter(primary, "primary");
            Intrinsics.checkNotNullParameter(secondaries, "secondaries");
            this.primary = primary;
            this.secondaries = secondaries;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final Primary getPrimary() {
            return this.primary;
        }

        @NotNull
        /* renamed from: b */
        public final List<Secondary> m249050b() {
            return this.secondaries;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof ContentHeader)) {
                return false;
            }
            ContentHeader contentHeader = (ContentHeader) other;
            return Intrinsics.m123810e(this.primary, contentHeader.primary) && Intrinsics.m123810e(this.secondaries, contentHeader.secondaries);
        }

        public int hashCode() {
            return (this.primary.hashCode() * 31) + this.secondaries.hashCode();
        }

        @NotNull
        public String toString() {
            return "ContentHeader(primary=" + this.primary + ", secondaries=" + this.secondaries + ")";
        }
    }

    /* compiled from: PackageDetailsPrimersQuery.kt */
    @Metadata(m122959d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u000f\b\u0087\b\u0018\u00002\u00020\u0001B/\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\b¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u000e\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0011\u001a\u00020\u0010HÖ\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u001a\u0010\u0015\u001a\u00020\u00142\b\u0010\u0013\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0015\u0010\u0016R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0017\u0010\u0019R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001a\u0010\u001cR\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001d\u0010\u001fR\u001d\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\b8\u0006¢\u0006\f\n\u0004\b \u0010!\u001a\u0004\b \u0010\"¨\u0006#"}, m122960d2 = {"Lwb/r0$k0;", "", "Lwb/r0$p;", "errorAction", "Lwb/r0$y;", IconElement.JSON_PROPERTY_ICON, "Lwb/r0$s0;", "primary", "", "Lwb/r0$b1;", "secondaries", "<init>", "(Lwb/r0$p;Lwb/r0$y;Lwb/r0$s0;Ljava/util/List;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lwb/r0$p;", "()Lwb/r0$p;", "b", "Lwb/r0$y;", "()Lwb/r0$y;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Lwb/r0$s0;", "()Lwb/r0$s0;", "d", "Ljava/util/List;", "()Ljava/util/List;", "packages_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: wb.r0$k0, reason: from toString */
    public static final /* data */ class OnPackageUIExternalLinkEmptyStateError {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        public final ErrorAction errorAction;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final Icon icon;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        @NotNull
        public final Primary2 primary;

        /* renamed from: d, reason: from kotlin metadata and from toString */
        @NotNull
        public final List<Secondary2> secondaries;

        public OnPackageUIExternalLinkEmptyStateError(ErrorAction errorAction, @NotNull Icon icon, @NotNull Primary2 primary, @NotNull List<Secondary2> secondaries) {
            Intrinsics.checkNotNullParameter(icon, "icon");
            Intrinsics.checkNotNullParameter(primary, "primary");
            Intrinsics.checkNotNullParameter(secondaries, "secondaries");
            this.errorAction = errorAction;
            this.icon = icon;
            this.primary = primary;
            this.secondaries = secondaries;
        }

        /* renamed from: a, reason: from getter */
        public final ErrorAction getErrorAction() {
            return this.errorAction;
        }

        @NotNull
        /* renamed from: b, reason: from getter */
        public final Icon getIcon() {
            return this.icon;
        }

        @NotNull
        /* renamed from: c, reason: from getter */
        public final Primary2 getPrimary() {
            return this.primary;
        }

        @NotNull
        /* renamed from: d */
        public final List<Secondary2> m249054d() {
            return this.secondaries;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof OnPackageUIExternalLinkEmptyStateError)) {
                return false;
            }
            OnPackageUIExternalLinkEmptyStateError onPackageUIExternalLinkEmptyStateError = (OnPackageUIExternalLinkEmptyStateError) other;
            return Intrinsics.m123810e(this.errorAction, onPackageUIExternalLinkEmptyStateError.errorAction) && Intrinsics.m123810e(this.icon, onPackageUIExternalLinkEmptyStateError.icon) && Intrinsics.m123810e(this.primary, onPackageUIExternalLinkEmptyStateError.primary) && Intrinsics.m123810e(this.secondaries, onPackageUIExternalLinkEmptyStateError.secondaries);
        }

        public int hashCode() {
            ErrorAction errorAction = this.errorAction;
            return ((((((errorAction == null ? 0 : errorAction.hashCode()) * 31) + this.icon.hashCode()) * 31) + this.primary.hashCode()) * 31) + this.secondaries.hashCode();
        }

        @NotNull
        public String toString() {
            return "OnPackageUIExternalLinkEmptyStateError(errorAction=" + this.errorAction + ", icon=" + this.icon + ", primary=" + this.primary + ", secondaries=" + this.secondaries + ")";
        }
    }

    /* compiled from: PackageDetailsPrimersQuery.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lwb/r0$l;", "", "", "__typename", "Lwb/r0$k0;", "onPackageUIExternalLinkEmptyStateError", "<init>", "(Ljava/lang/String;Lwb/r0$k0;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lwb/r0$k0;", "()Lwb/r0$k0;", "packages_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: wb.r0$l, reason: from toString */
    public static final /* data */ class CriticalModuleFailureError {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final OnPackageUIExternalLinkEmptyStateError onPackageUIExternalLinkEmptyStateError;

        public CriticalModuleFailureError(@NotNull String __typename, @NotNull OnPackageUIExternalLinkEmptyStateError onPackageUIExternalLinkEmptyStateError) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(onPackageUIExternalLinkEmptyStateError, "onPackageUIExternalLinkEmptyStateError");
            this.__typename = __typename;
            this.onPackageUIExternalLinkEmptyStateError = onPackageUIExternalLinkEmptyStateError;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final OnPackageUIExternalLinkEmptyStateError getOnPackageUIExternalLinkEmptyStateError() {
            return this.onPackageUIExternalLinkEmptyStateError;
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
            if (!(other instanceof CriticalModuleFailureError)) {
                return false;
            }
            CriticalModuleFailureError criticalModuleFailureError = (CriticalModuleFailureError) other;
            return Intrinsics.m123810e(this.__typename, criticalModuleFailureError.__typename) && Intrinsics.m123810e(this.onPackageUIExternalLinkEmptyStateError, criticalModuleFailureError.onPackageUIExternalLinkEmptyStateError);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.onPackageUIExternalLinkEmptyStateError.hashCode();
        }

        @NotNull
        public String toString() {
            return "CriticalModuleFailureError(__typename=" + this.__typename + ", onPackageUIExternalLinkEmptyStateError=" + this.onPackageUIExternalLinkEmptyStateError + ")";
        }
    }

    /* compiled from: PackageDetailsPrimersQuery.kt */
    @Metadata(m122959d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u000f\b\u0087\b\u0018\u00002\u00020\u0001B3\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\b¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u000e\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0011\u001a\u00020\u0010HÖ\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u001a\u0010\u0015\u001a\u00020\u00142\b\u0010\u0013\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0015\u0010\u0016R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0017\u0010\u0019R\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001a\u0010\u001cR\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001d\u0010\u001fR\u001d\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\b8\u0006¢\u0006\f\n\u0004\b \u0010!\u001a\u0004\b \u0010\"¨\u0006#"}, m122960d2 = {"Lwb/r0$l0;", "", "Lwb/r0$c;", "action", "Lwb/r0$u;", "graphic", "Lwb/r0$r0;", "primary", "", "Lwb/r0$a1;", "secondaries", "<init>", "(Lwb/r0$c;Lwb/r0$u;Lwb/r0$r0;Ljava/util/List;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lwb/r0$c;", "()Lwb/r0$c;", "b", "Lwb/r0$u;", "()Lwb/r0$u;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Lwb/r0$r0;", "()Lwb/r0$r0;", "d", "Ljava/util/List;", "()Ljava/util/List;", "packages_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: wb.r0$l0, reason: from toString */
    public static final /* data */ class OnPackageUIMessagingCard {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        public final Action action;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final Graphic graphic;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        public final Primary1 primary;

        /* renamed from: d, reason: from kotlin metadata and from toString */
        @NotNull
        public final List<Secondary1> secondaries;

        public OnPackageUIMessagingCard(Action action, Graphic graphic, Primary1 primary1, @NotNull List<Secondary1> secondaries) {
            Intrinsics.checkNotNullParameter(secondaries, "secondaries");
            this.action = action;
            this.graphic = graphic;
            this.primary = primary1;
            this.secondaries = secondaries;
        }

        /* renamed from: a, reason: from getter */
        public final Action getAction() {
            return this.action;
        }

        /* renamed from: b, reason: from getter */
        public final Graphic getGraphic() {
            return this.graphic;
        }

        /* renamed from: c, reason: from getter */
        public final Primary1 getPrimary() {
            return this.primary;
        }

        @NotNull
        /* renamed from: d */
        public final List<Secondary1> m249060d() {
            return this.secondaries;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof OnPackageUIMessagingCard)) {
                return false;
            }
            OnPackageUIMessagingCard onPackageUIMessagingCard = (OnPackageUIMessagingCard) other;
            return Intrinsics.m123810e(this.action, onPackageUIMessagingCard.action) && Intrinsics.m123810e(this.graphic, onPackageUIMessagingCard.graphic) && Intrinsics.m123810e(this.primary, onPackageUIMessagingCard.primary) && Intrinsics.m123810e(this.secondaries, onPackageUIMessagingCard.secondaries);
        }

        public int hashCode() {
            Action action = this.action;
            int iHashCode = (action == null ? 0 : action.hashCode()) * 31;
            Graphic graphic = this.graphic;
            int iHashCode2 = (iHashCode + (graphic == null ? 0 : graphic.hashCode())) * 31;
            Primary1 primary1 = this.primary;
            return ((iHashCode2 + (primary1 != null ? primary1.hashCode() : 0)) * 31) + this.secondaries.hashCode();
        }

        @NotNull
        public String toString() {
            return "OnPackageUIMessagingCard(action=" + this.action + ", graphic=" + this.graphic + ", primary=" + this.primary + ", secondaries=" + this.secondaries + ")";
        }
    }

    /* compiled from: PackageDetailsPrimersQuery.kt */
    @Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\fHÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, m122960d2 = {"Lwb/r0$m;", "Lma/y0$a;", "Lwb/r0$o0;", "packagePrimers", "<init>", "(Lwb/r0$o0;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "d", "Lwb/r0$o0;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Lwb/r0$o0;", "packages_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: wb.r0$m, reason: from toString */
    public static final /* data */ class Data implements InterfaceC46510y0.a {

        /* renamed from: d, reason: from kotlin metadata and from toString */
        @NotNull
        public final PackagePrimers packagePrimers;

        public Data(@NotNull PackagePrimers packagePrimers) {
            Intrinsics.checkNotNullParameter(packagePrimers, "packagePrimers");
            this.packagePrimers = packagePrimers;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final PackagePrimers getPackagePrimers() {
            return this.packagePrimers;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Data) && Intrinsics.m123810e(this.packagePrimers, ((Data) other).packagePrimers);
        }

        public int hashCode() {
            return this.packagePrimers.hashCode();
        }

        @NotNull
        public String toString() {
            return "Data(packagePrimers=" + this.packagePrimers + ")";
        }
    }

    /* compiled from: PackageDetailsPrimersQuery.kt */
    @Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u000f\b\u0087\b\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u0010\u001a\u00020\u000fHÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u001a\u0010\u0014\u001a\u00020\u00132\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0014\u0010\u0015R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u001a\u001a\u0004\b\u001b\u0010\u001cR\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u001d\u001a\u0004\b\u001e\u0010\u001fR\u0017\u0010\t\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b\u001e\u0010 \u001a\u0004\b\u0016\u0010!¨\u0006\""}, m122960d2 = {"Lwb/r0$m0;", "", "Lwb/r0$x;", "heading", "Lwb/r0$u0;", "primers", "Lwb/r0$g1;", "state", "Lwb/r0$l;", "criticalModuleFailureError", "<init>", "(Lwb/r0$x;Lwb/r0$u0;Lwb/r0$g1;Lwb/r0$l;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lwb/r0$x;", "b", "()Lwb/r0$x;", "Lwb/r0$u0;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()Lwb/r0$u0;", "Lwb/r0$g1;", "d", "()Lwb/r0$g1;", "Lwb/r0$l;", "()Lwb/r0$l;", "packages_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: wb.r0$m0, reason: from toString */
    public static final /* data */ class OnPrebundlePackageDetailsPrimersSuccess {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final Heading heading;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final Primers primers;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        @NotNull
        public final State state;

        /* renamed from: d, reason: from kotlin metadata and from toString */
        @NotNull
        public final CriticalModuleFailureError criticalModuleFailureError;

        public OnPrebundlePackageDetailsPrimersSuccess(@NotNull Heading heading, @NotNull Primers primers, @NotNull State state, @NotNull CriticalModuleFailureError criticalModuleFailureError) {
            Intrinsics.checkNotNullParameter(heading, "heading");
            Intrinsics.checkNotNullParameter(primers, "primers");
            Intrinsics.checkNotNullParameter(state, "state");
            Intrinsics.checkNotNullParameter(criticalModuleFailureError, "criticalModuleFailureError");
            this.heading = heading;
            this.primers = primers;
            this.state = state;
            this.criticalModuleFailureError = criticalModuleFailureError;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final CriticalModuleFailureError getCriticalModuleFailureError() {
            return this.criticalModuleFailureError;
        }

        @NotNull
        /* renamed from: b, reason: from getter */
        public final Heading getHeading() {
            return this.heading;
        }

        @NotNull
        /* renamed from: c, reason: from getter */
        public final Primers getPrimers() {
            return this.primers;
        }

        @NotNull
        /* renamed from: d, reason: from getter */
        public final State getState() {
            return this.state;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof OnPrebundlePackageDetailsPrimersSuccess)) {
                return false;
            }
            OnPrebundlePackageDetailsPrimersSuccess onPrebundlePackageDetailsPrimersSuccess = (OnPrebundlePackageDetailsPrimersSuccess) other;
            return Intrinsics.m123810e(this.heading, onPrebundlePackageDetailsPrimersSuccess.heading) && Intrinsics.m123810e(this.primers, onPrebundlePackageDetailsPrimersSuccess.primers) && Intrinsics.m123810e(this.state, onPrebundlePackageDetailsPrimersSuccess.state) && Intrinsics.m123810e(this.criticalModuleFailureError, onPrebundlePackageDetailsPrimersSuccess.criticalModuleFailureError);
        }

        public int hashCode() {
            return (((((this.heading.hashCode() * 31) + this.primers.hashCode()) * 31) + this.state.hashCode()) * 31) + this.criticalModuleFailureError.hashCode();
        }

        @NotNull
        public String toString() {
            return "OnPrebundlePackageDetailsPrimersSuccess(heading=" + this.heading + ", primers=" + this.primers + ", state=" + this.state + ", criticalModuleFailureError=" + this.criticalModuleFailureError + ")";
        }
    }

    /* compiled from: PackageDetailsPrimersQuery.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lwb/r0$n;", "", "", "__typename", "Lke/z;", "date", "<init>", "(Ljava/lang/String;Lke/z;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lke/z;", "()Lke/z;", "packages_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: wb.r0$n, reason: from toString */
    public static final /* data */ class DepartureDate {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final Date date;

        public DepartureDate(@NotNull String __typename, @NotNull Date date) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(date, "date");
            this.__typename = __typename;
            this.date = date;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final Date getDate() {
            return this.date;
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
            if (!(other instanceof DepartureDate)) {
                return false;
            }
            DepartureDate departureDate = (DepartureDate) other;
            return Intrinsics.m123810e(this.__typename, departureDate.__typename) && Intrinsics.m123810e(this.date, departureDate.date);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.date.hashCode();
        }

        @NotNull
        public String toString() {
            return "DepartureDate(__typename=" + this.__typename + ", date=" + this.date + ")";
        }
    }

    /* compiled from: PackageDetailsPrimersQuery.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lwb/r0$n0;", "", "", "__typename", "Lxw/j2;", "packageNaturalKey", "<init>", "(Ljava/lang/String;Lxw/j2;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lxw/j2;", "()Lxw/j2;", "packages_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: wb.r0$n0, reason: from toString */
    public static final /* data */ class Package {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final PackageNaturalKey packageNaturalKey;

        public Package(@NotNull String __typename, @NotNull PackageNaturalKey packageNaturalKey) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(packageNaturalKey, "packageNaturalKey");
            this.__typename = __typename;
            this.packageNaturalKey = packageNaturalKey;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final PackageNaturalKey getPackageNaturalKey() {
            return this.packageNaturalKey;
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
            if (!(other instanceof Package)) {
                return false;
            }
            Package r54 = (Package) other;
            return Intrinsics.m123810e(this.__typename, r54.__typename) && Intrinsics.m123810e(this.packageNaturalKey, r54.packageNaturalKey);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.packageNaturalKey.hashCode();
        }

        @NotNull
        public String toString() {
            return "Package(__typename=" + this.__typename + ", packageNaturalKey=" + this.packageNaturalKey + ")";
        }
    }

    /* compiled from: PackageDetailsPrimersQuery.kt */
    @Metadata(m122959d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\n\b\u0087\b\u0018\u00002\u00020\u0001B+\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0002\u0012\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000f\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u001a\u0010\u0013\u001a\u00020\u00122\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0013\u0010\u0014R\u001d\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018R\u001d\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00028\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0016\u001a\u0004\b\u0015\u0010\u0018R\u0017\u0010\b\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u0019\u0010\u001b¨\u0006\u001c"}, m122960d2 = {"Lwb/r0$o;", "", "", "Lwb/r0$h1;", "travelerDetails", "Lwb/r0$z;", "journeyCriteria", "Lmd0/ud1;", "tripType", "<init>", "(Ljava/util/List;Ljava/util/List;Lmd0/ud1;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/util/List;", "b", "()Ljava/util/List;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Lmd0/ud1;", "()Lmd0/ud1;", "packages_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: wb.r0$o, reason: from toString */
    public static final /* data */ class DetailsCriteria {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final List<TravelerDetail> travelerDetails;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final List<JourneyCriterium> journeyCriteria;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        @NotNull
        public final ud1 tripType;

        public DetailsCriteria(@NotNull List<TravelerDetail> travelerDetails, @NotNull List<JourneyCriterium> journeyCriteria, @NotNull ud1 tripType) {
            Intrinsics.checkNotNullParameter(travelerDetails, "travelerDetails");
            Intrinsics.checkNotNullParameter(journeyCriteria, "journeyCriteria");
            Intrinsics.checkNotNullParameter(tripType, "tripType");
            this.travelerDetails = travelerDetails;
            this.journeyCriteria = journeyCriteria;
            this.tripType = tripType;
        }

        @NotNull
        /* renamed from: a */
        public final List<JourneyCriterium> m249070a() {
            return this.journeyCriteria;
        }

        @NotNull
        /* renamed from: b */
        public final List<TravelerDetail> m249071b() {
            return this.travelerDetails;
        }

        @NotNull
        /* renamed from: c, reason: from getter */
        public final ud1 getTripType() {
            return this.tripType;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof DetailsCriteria)) {
                return false;
            }
            DetailsCriteria detailsCriteria = (DetailsCriteria) other;
            return Intrinsics.m123810e(this.travelerDetails, detailsCriteria.travelerDetails) && Intrinsics.m123810e(this.journeyCriteria, detailsCriteria.journeyCriteria) && this.tripType == detailsCriteria.tripType;
        }

        public int hashCode() {
            return (((this.travelerDetails.hashCode() * 31) + this.journeyCriteria.hashCode()) * 31) + this.tripType.hashCode();
        }

        @NotNull
        public String toString() {
            return "DetailsCriteria(travelerDetails=" + this.travelerDetails + ", journeyCriteria=" + this.journeyCriteria + ", tripType=" + this.tripType + ")";
        }
    }

    /* compiled from: PackageDetailsPrimersQuery.kt */
    @Metadata(m122959d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0010\u0010\u0012¨\u0006\u0013"}, m122960d2 = {"Lwb/r0$o0;", "", "Lwb/r0$p0;", "prebundlePackageDetailsPrimers", "<init>", "(Lwb/r0$p0;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lwb/r0$p0;", "()Lwb/r0$p0;", "packages_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: wb.r0$o0, reason: from toString */
    public static final /* data */ class PackagePrimers {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final PrebundlePackageDetailsPrimers prebundlePackageDetailsPrimers;

        public PackagePrimers(@NotNull PrebundlePackageDetailsPrimers prebundlePackageDetailsPrimers) {
            Intrinsics.checkNotNullParameter(prebundlePackageDetailsPrimers, "prebundlePackageDetailsPrimers");
            this.prebundlePackageDetailsPrimers = prebundlePackageDetailsPrimers;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final PrebundlePackageDetailsPrimers getPrebundlePackageDetailsPrimers() {
            return this.prebundlePackageDetailsPrimers;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof PackagePrimers) && Intrinsics.m123810e(this.prebundlePackageDetailsPrimers, ((PackagePrimers) other).prebundlePackageDetailsPrimers);
        }

        public int hashCode() {
            return this.prebundlePackageDetailsPrimers.hashCode();
        }

        @NotNull
        public String toString() {
            return "PackagePrimers(prebundlePackageDetailsPrimers=" + this.prebundlePackageDetailsPrimers + ")";
        }
    }

    /* compiled from: PackageDetailsPrimersQuery.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lwb/r0$p;", "", "", "__typename", "Lwb/r0$j0;", "onPackageUIExternalLinkAction", "<init>", "(Ljava/lang/String;Lwb/r0$j0;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lwb/r0$j0;", "()Lwb/r0$j0;", "packages_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: wb.r0$p, reason: from toString */
    public static final /* data */ class ErrorAction {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final OnPackageUIExternalLinkAction onPackageUIExternalLinkAction;

        public ErrorAction(@NotNull String __typename, @NotNull OnPackageUIExternalLinkAction onPackageUIExternalLinkAction) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(onPackageUIExternalLinkAction, "onPackageUIExternalLinkAction");
            this.__typename = __typename;
            this.onPackageUIExternalLinkAction = onPackageUIExternalLinkAction;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final OnPackageUIExternalLinkAction getOnPackageUIExternalLinkAction() {
            return this.onPackageUIExternalLinkAction;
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
            if (!(other instanceof ErrorAction)) {
                return false;
            }
            ErrorAction errorAction = (ErrorAction) other;
            return Intrinsics.m123810e(this.__typename, errorAction.__typename) && Intrinsics.m123810e(this.onPackageUIExternalLinkAction, errorAction.onPackageUIExternalLinkAction);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.onPackageUIExternalLinkAction.hashCode();
        }

        @NotNull
        public String toString() {
            return "ErrorAction(__typename=" + this.__typename + ", onPackageUIExternalLinkAction=" + this.onPackageUIExternalLinkAction + ")";
        }
    }

    /* compiled from: PackageDetailsPrimersQuery.kt */
    @Metadata(m122959d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u000b\b\u0087\b\u0018\u00002\u00020\u0001B#\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u000bR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0016\u0010\u0018R\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0019\u001a\u0004\b\u0013\u0010\u001a¨\u0006\u001b"}, m122960d2 = {"Lwb/r0$p0;", "", "", "__typename", "Lwb/r0$m0;", "onPrebundlePackageDetailsPrimersSuccess", "Lwb/r0$g0;", "onPackageDetailsPrimersError", "<init>", "(Ljava/lang/String;Lwb/r0$m0;Lwb/r0$g0;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "b", "Lwb/r0$m0;", "()Lwb/r0$m0;", "Lwb/r0$g0;", "()Lwb/r0$g0;", "packages_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: wb.r0$p0, reason: from toString */
    public static final /* data */ class PrebundlePackageDetailsPrimers {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final OnPrebundlePackageDetailsPrimersSuccess onPrebundlePackageDetailsPrimersSuccess;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        public final OnPackageDetailsPrimersError onPackageDetailsPrimersError;

        public PrebundlePackageDetailsPrimers(@NotNull String __typename, OnPrebundlePackageDetailsPrimersSuccess onPrebundlePackageDetailsPrimersSuccess, OnPackageDetailsPrimersError onPackageDetailsPrimersError) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            this.__typename = __typename;
            this.onPrebundlePackageDetailsPrimersSuccess = onPrebundlePackageDetailsPrimersSuccess;
            this.onPackageDetailsPrimersError = onPackageDetailsPrimersError;
        }

        /* renamed from: a, reason: from getter */
        public final OnPackageDetailsPrimersError getOnPackageDetailsPrimersError() {
            return this.onPackageDetailsPrimersError;
        }

        /* renamed from: b, reason: from getter */
        public final OnPrebundlePackageDetailsPrimersSuccess getOnPrebundlePackageDetailsPrimersSuccess() {
            return this.onPrebundlePackageDetailsPrimersSuccess;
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
            if (!(other instanceof PrebundlePackageDetailsPrimers)) {
                return false;
            }
            PrebundlePackageDetailsPrimers prebundlePackageDetailsPrimers = (PrebundlePackageDetailsPrimers) other;
            return Intrinsics.m123810e(this.__typename, prebundlePackageDetailsPrimers.__typename) && Intrinsics.m123810e(this.onPrebundlePackageDetailsPrimersSuccess, prebundlePackageDetailsPrimers.onPrebundlePackageDetailsPrimersSuccess) && Intrinsics.m123810e(this.onPackageDetailsPrimersError, prebundlePackageDetailsPrimers.onPackageDetailsPrimersError);
        }

        public int hashCode() {
            int iHashCode = this.__typename.hashCode() * 31;
            OnPrebundlePackageDetailsPrimersSuccess onPrebundlePackageDetailsPrimersSuccess = this.onPrebundlePackageDetailsPrimersSuccess;
            int iHashCode2 = (iHashCode + (onPrebundlePackageDetailsPrimersSuccess == null ? 0 : onPrebundlePackageDetailsPrimersSuccess.hashCode())) * 31;
            OnPackageDetailsPrimersError onPackageDetailsPrimersError = this.onPackageDetailsPrimersError;
            return iHashCode2 + (onPackageDetailsPrimersError != null ? onPackageDetailsPrimersError.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "PrebundlePackageDetailsPrimers(__typename=" + this.__typename + ", onPrebundlePackageDetailsPrimersSuccess=" + this.onPrebundlePackageDetailsPrimersSuccess + ", onPackageDetailsPrimersError=" + this.onPackageDetailsPrimersError + ")";
        }
    }

    /* compiled from: PackageDetailsPrimersQuery.kt */
    @Metadata(m122959d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0005\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u001a\u0010\r\u001a\u00020\f2\b\u0010\u000b\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\r\u0010\u000eR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u000f\u0010\u0007¨\u0006\u0011"}, m122960d2 = {"Lwb/r0$q;", "", "", TextNodeElement.JSON_PROPERTY_TEXT, "<init>", "(Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "packages_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: wb.r0$q, reason: from toString */
    public static final /* data */ class ErrorMessage {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String text;

        public ErrorMessage(@NotNull String text) {
            Intrinsics.checkNotNullParameter(text, "text");
            this.text = text;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final String getText() {
            return this.text;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof ErrorMessage) && Intrinsics.m123810e(this.text, ((ErrorMessage) other).text);
        }

        public int hashCode() {
            return this.text.hashCode();
        }

        @NotNull
        public String toString() {
            return "ErrorMessage(text=" + this.text + ")";
        }
    }

    /* compiled from: PackageDetailsPrimersQuery.kt */
    @Metadata(m122959d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0087\b\u0018\u00002\u00020\u0001B\u0015\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\b\u001a\u00020\u0007HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0011\u0010\u0013¨\u0006\u0014"}, m122960d2 = {"Lwb/r0$q0;", "", "", "Lwb/r0$d1;", "shoppedProducts", "<init>", "(Ljava/util/List;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/util/List;", "()Ljava/util/List;", "packages_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: wb.r0$q0, reason: from toString */
    public static final /* data */ class PricingDetailsPrimer {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final List<ShoppedProduct> shoppedProducts;

        public PricingDetailsPrimer(@NotNull List<ShoppedProduct> shoppedProducts) {
            Intrinsics.checkNotNullParameter(shoppedProducts, "shoppedProducts");
            this.shoppedProducts = shoppedProducts;
        }

        @NotNull
        /* renamed from: a */
        public final List<ShoppedProduct> m249080a() {
            return this.shoppedProducts;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof PricingDetailsPrimer) && Intrinsics.m123810e(this.shoppedProducts, ((PricingDetailsPrimer) other).shoppedProducts);
        }

        public int hashCode() {
            return this.shoppedProducts.hashCode();
        }

        @NotNull
        public String toString() {
            return "PricingDetailsPrimer(shoppedProducts=" + this.shoppedProducts + ")";
        }
    }

    /* compiled from: PackageDetailsPrimersQuery.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lwb/r0$r;", "", "", "__typename", "Lwb/r0$l0;", "onPackageUIMessagingCard", "<init>", "(Ljava/lang/String;Lwb/r0$l0;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lwb/r0$l0;", "()Lwb/r0$l0;", "packages_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: wb.r0$r, reason: from toString */
    public static final /* data */ class FallbackError {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final OnPackageUIMessagingCard onPackageUIMessagingCard;

        public FallbackError(@NotNull String __typename, @NotNull OnPackageUIMessagingCard onPackageUIMessagingCard) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(onPackageUIMessagingCard, "onPackageUIMessagingCard");
            this.__typename = __typename;
            this.onPackageUIMessagingCard = onPackageUIMessagingCard;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final OnPackageUIMessagingCard getOnPackageUIMessagingCard() {
            return this.onPackageUIMessagingCard;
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
            if (!(other instanceof FallbackError)) {
                return false;
            }
            FallbackError fallbackError = (FallbackError) other;
            return Intrinsics.m123810e(this.__typename, fallbackError.__typename) && Intrinsics.m123810e(this.onPackageUIMessagingCard, fallbackError.onPackageUIMessagingCard);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.onPackageUIMessagingCard.hashCode();
        }

        @NotNull
        public String toString() {
            return "FallbackError(__typename=" + this.__typename + ", onPackageUIMessagingCard=" + this.onPackageUIMessagingCard + ")";
        }
    }

    /* compiled from: PackageDetailsPrimersQuery.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lwb/r0$r0;", "", "", "__typename", "Lre/nt;", "egdsHeadingFragment", "<init>", "(Ljava/lang/String;Lre/nt;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lre/nt;", "()Lre/nt;", "packages_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: wb.r0$r0, reason: from toString */
    public static final /* data */ class Primary1 {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final EgdsHeadingFragment egdsHeadingFragment;

        public Primary1(@NotNull String __typename, @NotNull EgdsHeadingFragment egdsHeadingFragment) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(egdsHeadingFragment, "egdsHeadingFragment");
            this.__typename = __typename;
            this.egdsHeadingFragment = egdsHeadingFragment;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final EgdsHeadingFragment getEgdsHeadingFragment() {
            return this.egdsHeadingFragment;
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
            if (!(other instanceof Primary1)) {
                return false;
            }
            Primary1 primary1 = (Primary1) other;
            return Intrinsics.m123810e(this.__typename, primary1.__typename) && Intrinsics.m123810e(this.egdsHeadingFragment, primary1.egdsHeadingFragment);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.egdsHeadingFragment.hashCode();
        }

        @NotNull
        public String toString() {
            return "Primary1(__typename=" + this.__typename + ", egdsHeadingFragment=" + this.egdsHeadingFragment + ")";
        }
    }

    /* compiled from: PackageDetailsPrimersQuery.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lwb/r0$s;", "", "", "__typename", "Lxw/l;", "flightNaturalKey", "<init>", "(Ljava/lang/String;Lxw/l;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lxw/l;", "()Lxw/l;", "packages_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: wb.r0$s, reason: from toString */
    public static final /* data */ class Flight {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final FlightNaturalKey flightNaturalKey;

        public Flight(@NotNull String __typename, @NotNull FlightNaturalKey flightNaturalKey) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(flightNaturalKey, "flightNaturalKey");
            this.__typename = __typename;
            this.flightNaturalKey = flightNaturalKey;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final FlightNaturalKey getFlightNaturalKey() {
            return this.flightNaturalKey;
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
            if (!(other instanceof Flight)) {
                return false;
            }
            Flight flight = (Flight) other;
            return Intrinsics.m123810e(this.__typename, flight.__typename) && Intrinsics.m123810e(this.flightNaturalKey, flight.flightNaturalKey);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.flightNaturalKey.hashCode();
        }

        @NotNull
        public String toString() {
            return "Flight(__typename=" + this.__typename + ", flightNaturalKey=" + this.flightNaturalKey + ")";
        }
    }

    /* compiled from: PackageDetailsPrimersQuery.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lwb/r0$s0;", "", "", "__typename", "Lre/nt;", "egdsHeadingFragment", "<init>", "(Ljava/lang/String;Lre/nt;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lre/nt;", "()Lre/nt;", "packages_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: wb.r0$s0, reason: from toString */
    public static final /* data */ class Primary2 {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final EgdsHeadingFragment egdsHeadingFragment;

        public Primary2(@NotNull String __typename, @NotNull EgdsHeadingFragment egdsHeadingFragment) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(egdsHeadingFragment, "egdsHeadingFragment");
            this.__typename = __typename;
            this.egdsHeadingFragment = egdsHeadingFragment;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final EgdsHeadingFragment getEgdsHeadingFragment() {
            return this.egdsHeadingFragment;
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
            if (!(other instanceof Primary2)) {
                return false;
            }
            Primary2 primary2 = (Primary2) other;
            return Intrinsics.m123810e(this.__typename, primary2.__typename) && Intrinsics.m123810e(this.egdsHeadingFragment, primary2.egdsHeadingFragment);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.egdsHeadingFragment.hashCode();
        }

        @NotNull
        public String toString() {
            return "Primary2(__typename=" + this.__typename + ", egdsHeadingFragment=" + this.egdsHeadingFragment + ")";
        }
    }

    /* compiled from: PackageDetailsPrimersQuery.kt */
    @Metadata(m122959d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0010\u0010\u0012¨\u0006\u0013"}, m122960d2 = {"Lwb/r0$t;", "", "Lmd0/xb2;", "productType", "<init>", "(Lmd0/xb2;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lmd0/xb2;", "()Lmd0/xb2;", "packages_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: wb.r0$t, reason: from toString */
    public static final /* data */ class FlightHeaderPrimer {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final xb2 productType;

        public FlightHeaderPrimer(@NotNull xb2 productType) {
            Intrinsics.checkNotNullParameter(productType, "productType");
            this.productType = productType;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final xb2 getProductType() {
            return this.productType;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof FlightHeaderPrimer) && this.productType == ((FlightHeaderPrimer) other).productType;
        }

        public int hashCode() {
            return this.productType.hashCode();
        }

        @NotNull
        public String toString() {
            return "FlightHeaderPrimer(productType=" + this.productType + ")";
        }
    }

    /* compiled from: PackageDetailsPrimersQuery.kt */
    @Metadata(m122959d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0005\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u001a\u0010\r\u001a\u00020\f2\b\u0010\u000b\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\r\u0010\u000eR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u000f\u0010\u0007¨\u0006\u0011"}, m122960d2 = {"Lwb/r0$t0;", "", "", TextNodeElement.JSON_PROPERTY_TEXT, "<init>", "(Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "packages_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: wb.r0$t0, reason: from toString */
    public static final /* data */ class Primary {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String text;

        public Primary(@NotNull String text) {
            Intrinsics.checkNotNullParameter(text, "text");
            this.text = text;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final String getText() {
            return this.text;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Primary) && Intrinsics.m123810e(this.text, ((Primary) other).text);
        }

        public int hashCode() {
            return this.text.hashCode();
        }

        @NotNull
        public String toString() {
            return "Primary(text=" + this.text + ")";
        }
    }

    /* compiled from: PackageDetailsPrimersQuery.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lwb/r0$u;", "", "", "__typename", "Lre/kx;", "iconFragment", "<init>", "(Ljava/lang/String;Lre/kx;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lre/kx;", "()Lre/kx;", "packages_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: wb.r0$u, reason: from toString */
    public static final /* data */ class Graphic {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final IconFragment iconFragment;

        public Graphic(@NotNull String __typename, IconFragment iconFragment) {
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
            if (!(other instanceof Graphic)) {
                return false;
            }
            Graphic graphic = (Graphic) other;
            return Intrinsics.m123810e(this.__typename, graphic.__typename) && Intrinsics.m123810e(this.iconFragment, graphic.iconFragment);
        }

        public int hashCode() {
            int iHashCode = this.__typename.hashCode() * 31;
            IconFragment iconFragment = this.iconFragment;
            return iHashCode + (iconFragment == null ? 0 : iconFragment.hashCode());
        }

        @NotNull
        public String toString() {
            return "Graphic(__typename=" + this.__typename + ", iconFragment=" + this.iconFragment + ")";
        }
    }

    /* compiled from: PackageDetailsPrimersQuery.kt */
    @Metadata(m122959d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\f\b\u0087\b\u0018\u00002\u00020\u0001B%\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004\u0012\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000f\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u001a\u0010\u0013\u001a\u00020\u00122\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0013\u0010\u0014R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0015\u0010\u0017R\u001d\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u001bR\u0017\u0010\b\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u001c\u001a\u0004\b\u0018\u0010\u001d¨\u0006\u001e"}, m122960d2 = {"Lwb/r0$u0;", "", "Lwb/r0$d0;", "notificationPrimer", "", "Lwb/r0$w0;", "productContentPrimers", "Lwb/r0$q0;", "pricingDetailsPrimer", "<init>", "(Lwb/r0$d0;Ljava/util/List;Lwb/r0$q0;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lwb/r0$d0;", "()Lwb/r0$d0;", "b", "Ljava/util/List;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()Ljava/util/List;", "Lwb/r0$q0;", "()Lwb/r0$q0;", "packages_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: wb.r0$u0, reason: from toString */
    public static final /* data */ class Primers {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final NotificationPrimer notificationPrimer;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final List<ProductContentPrimer> productContentPrimers;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        @NotNull
        public final PricingDetailsPrimer pricingDetailsPrimer;

        public Primers(@NotNull NotificationPrimer notificationPrimer, @NotNull List<ProductContentPrimer> productContentPrimers, @NotNull PricingDetailsPrimer pricingDetailsPrimer) {
            Intrinsics.checkNotNullParameter(notificationPrimer, "notificationPrimer");
            Intrinsics.checkNotNullParameter(productContentPrimers, "productContentPrimers");
            Intrinsics.checkNotNullParameter(pricingDetailsPrimer, "pricingDetailsPrimer");
            this.notificationPrimer = notificationPrimer;
            this.productContentPrimers = productContentPrimers;
            this.pricingDetailsPrimer = pricingDetailsPrimer;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final NotificationPrimer getNotificationPrimer() {
            return this.notificationPrimer;
        }

        @NotNull
        /* renamed from: b, reason: from getter */
        public final PricingDetailsPrimer getPricingDetailsPrimer() {
            return this.pricingDetailsPrimer;
        }

        @NotNull
        /* renamed from: c */
        public final List<ProductContentPrimer> m249095c() {
            return this.productContentPrimers;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Primers)) {
                return false;
            }
            Primers primers = (Primers) other;
            return Intrinsics.m123810e(this.notificationPrimer, primers.notificationPrimer) && Intrinsics.m123810e(this.productContentPrimers, primers.productContentPrimers) && Intrinsics.m123810e(this.pricingDetailsPrimer, primers.pricingDetailsPrimer);
        }

        public int hashCode() {
            return (((this.notificationPrimer.hashCode() * 31) + this.productContentPrimers.hashCode()) * 31) + this.pricingDetailsPrimer.hashCode();
        }

        @NotNull
        public String toString() {
            return "Primers(notificationPrimer=" + this.notificationPrimer + ", productContentPrimers=" + this.productContentPrimers + ", pricingDetailsPrimer=" + this.pricingDetailsPrimer + ")";
        }
    }

    /* compiled from: PackageDetailsPrimersQuery.kt */
    @Metadata(m122959d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0010\u0010\u0012¨\u0006\u0013"}, m122960d2 = {"Lwb/r0$v;", "", "Lmd0/xb2;", "productType", "<init>", "(Lmd0/xb2;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lmd0/xb2;", "()Lmd0/xb2;", "packages_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: wb.r0$v, reason: from toString */
    public static final /* data */ class GroundTransferHeaderPrimer {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final xb2 productType;

        public GroundTransferHeaderPrimer(@NotNull xb2 productType) {
            Intrinsics.checkNotNullParameter(productType, "productType");
            this.productType = productType;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final xb2 getProductType() {
            return this.productType;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof GroundTransferHeaderPrimer) && this.productType == ((GroundTransferHeaderPrimer) other).productType;
        }

        public int hashCode() {
            return this.productType.hashCode();
        }

        @NotNull
        public String toString() {
            return "GroundTransferHeaderPrimer(productType=" + this.productType + ")";
        }
    }

    /* compiled from: PackageDetailsPrimersQuery.kt */
    @Metadata(m122959d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u000b\b\u0087\b\u0018\u00002\u00020\u0001B#\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u000bR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0013\u0010\u0018R\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0019\u001a\u0004\b\u0016\u0010\u001a¨\u0006\u001b"}, m122960d2 = {"Lwb/r0$v0;", "", "", "__typename", "Lwb/r0$e0;", "onMishopUIFlightContentPrimer", "Lwb/r0$f0;", "onMishopUIPropertyContentPrimer", "<init>", "(Ljava/lang/String;Lwb/r0$e0;Lwb/r0$f0;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "b", "Lwb/r0$e0;", "()Lwb/r0$e0;", "Lwb/r0$f0;", "()Lwb/r0$f0;", "packages_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: wb.r0$v0, reason: from toString */
    public static final /* data */ class ProductContentPrimer1 {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final OnMishopUIFlightContentPrimer onMishopUIFlightContentPrimer;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        public final OnMishopUIPropertyContentPrimer onMishopUIPropertyContentPrimer;

        public ProductContentPrimer1(@NotNull String __typename, OnMishopUIFlightContentPrimer onMishopUIFlightContentPrimer, OnMishopUIPropertyContentPrimer onMishopUIPropertyContentPrimer) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            this.__typename = __typename;
            this.onMishopUIFlightContentPrimer = onMishopUIFlightContentPrimer;
            this.onMishopUIPropertyContentPrimer = onMishopUIPropertyContentPrimer;
        }

        /* renamed from: a, reason: from getter */
        public final OnMishopUIFlightContentPrimer getOnMishopUIFlightContentPrimer() {
            return this.onMishopUIFlightContentPrimer;
        }

        /* renamed from: b, reason: from getter */
        public final OnMishopUIPropertyContentPrimer getOnMishopUIPropertyContentPrimer() {
            return this.onMishopUIPropertyContentPrimer;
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
            if (!(other instanceof ProductContentPrimer1)) {
                return false;
            }
            ProductContentPrimer1 productContentPrimer1 = (ProductContentPrimer1) other;
            return Intrinsics.m123810e(this.__typename, productContentPrimer1.__typename) && Intrinsics.m123810e(this.onMishopUIFlightContentPrimer, productContentPrimer1.onMishopUIFlightContentPrimer) && Intrinsics.m123810e(this.onMishopUIPropertyContentPrimer, productContentPrimer1.onMishopUIPropertyContentPrimer);
        }

        public int hashCode() {
            int iHashCode = this.__typename.hashCode() * 31;
            OnMishopUIFlightContentPrimer onMishopUIFlightContentPrimer = this.onMishopUIFlightContentPrimer;
            int iHashCode2 = (iHashCode + (onMishopUIFlightContentPrimer == null ? 0 : onMishopUIFlightContentPrimer.hashCode())) * 31;
            OnMishopUIPropertyContentPrimer onMishopUIPropertyContentPrimer = this.onMishopUIPropertyContentPrimer;
            return iHashCode2 + (onMishopUIPropertyContentPrimer != null ? onMishopUIPropertyContentPrimer.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "ProductContentPrimer1(__typename=" + this.__typename + ", onMishopUIFlightContentPrimer=" + this.onMishopUIFlightContentPrimer + ", onMishopUIPropertyContentPrimer=" + this.onMishopUIPropertyContentPrimer + ")";
        }
    }

    /* compiled from: PackageDetailsPrimersQuery.kt */
    @Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u000f\b\u0087\b\u0018\u00002\u00020\u0001B/\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u0010\u001a\u00020\u000fHÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u001a\u0010\u0014\u001a\u00020\u00132\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0014\u0010\u0015R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0016\u0010\u0018R\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u0019\u0010\u001bR\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001c\u0010\u001eR\u0019\u0010\t\u001a\u0004\u0018\u00010\b8\u0006¢\u0006\f\n\u0004\b\u001f\u0010 \u001a\u0004\b\u001f\u0010!¨\u0006\""}, m122960d2 = {"Lwb/r0$w;", "", "Lwb/r0$d;", "activityHeaderPrimer", "Lwb/r0$t;", "flightHeaderPrimer", "Lwb/r0$v;", "groundTransferHeaderPrimer", "Lwb/r0$z0;", "propertyHeaderPrimer", "<init>", "(Lwb/r0$d;Lwb/r0$t;Lwb/r0$v;Lwb/r0$z0;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lwb/r0$d;", "()Lwb/r0$d;", "b", "Lwb/r0$t;", "()Lwb/r0$t;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Lwb/r0$v;", "()Lwb/r0$v;", "d", "Lwb/r0$z0;", "()Lwb/r0$z0;", "packages_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: wb.r0$w, reason: from toString */
    public static final /* data */ class HeaderPrimer {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        public final ActivityHeaderPrimer activityHeaderPrimer;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final FlightHeaderPrimer flightHeaderPrimer;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        public final GroundTransferHeaderPrimer groundTransferHeaderPrimer;

        /* renamed from: d, reason: from kotlin metadata and from toString */
        public final PropertyHeaderPrimer propertyHeaderPrimer;

        public HeaderPrimer(ActivityHeaderPrimer activityHeaderPrimer, FlightHeaderPrimer flightHeaderPrimer, GroundTransferHeaderPrimer groundTransferHeaderPrimer, PropertyHeaderPrimer propertyHeaderPrimer) {
            this.activityHeaderPrimer = activityHeaderPrimer;
            this.flightHeaderPrimer = flightHeaderPrimer;
            this.groundTransferHeaderPrimer = groundTransferHeaderPrimer;
            this.propertyHeaderPrimer = propertyHeaderPrimer;
        }

        /* renamed from: a, reason: from getter */
        public final ActivityHeaderPrimer getActivityHeaderPrimer() {
            return this.activityHeaderPrimer;
        }

        /* renamed from: b, reason: from getter */
        public final FlightHeaderPrimer getFlightHeaderPrimer() {
            return this.flightHeaderPrimer;
        }

        /* renamed from: c, reason: from getter */
        public final GroundTransferHeaderPrimer getGroundTransferHeaderPrimer() {
            return this.groundTransferHeaderPrimer;
        }

        /* renamed from: d, reason: from getter */
        public final PropertyHeaderPrimer getPropertyHeaderPrimer() {
            return this.propertyHeaderPrimer;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof HeaderPrimer)) {
                return false;
            }
            HeaderPrimer headerPrimer = (HeaderPrimer) other;
            return Intrinsics.m123810e(this.activityHeaderPrimer, headerPrimer.activityHeaderPrimer) && Intrinsics.m123810e(this.flightHeaderPrimer, headerPrimer.flightHeaderPrimer) && Intrinsics.m123810e(this.groundTransferHeaderPrimer, headerPrimer.groundTransferHeaderPrimer) && Intrinsics.m123810e(this.propertyHeaderPrimer, headerPrimer.propertyHeaderPrimer);
        }

        public int hashCode() {
            ActivityHeaderPrimer activityHeaderPrimer = this.activityHeaderPrimer;
            int iHashCode = (activityHeaderPrimer == null ? 0 : activityHeaderPrimer.hashCode()) * 31;
            FlightHeaderPrimer flightHeaderPrimer = this.flightHeaderPrimer;
            int iHashCode2 = (iHashCode + (flightHeaderPrimer == null ? 0 : flightHeaderPrimer.hashCode())) * 31;
            GroundTransferHeaderPrimer groundTransferHeaderPrimer = this.groundTransferHeaderPrimer;
            int iHashCode3 = (iHashCode2 + (groundTransferHeaderPrimer == null ? 0 : groundTransferHeaderPrimer.hashCode())) * 31;
            PropertyHeaderPrimer propertyHeaderPrimer = this.propertyHeaderPrimer;
            return iHashCode3 + (propertyHeaderPrimer != null ? propertyHeaderPrimer.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "HeaderPrimer(activityHeaderPrimer=" + this.activityHeaderPrimer + ", flightHeaderPrimer=" + this.flightHeaderPrimer + ", groundTransferHeaderPrimer=" + this.groundTransferHeaderPrimer + ", propertyHeaderPrimer=" + this.propertyHeaderPrimer + ")";
        }
    }

    /* compiled from: PackageDetailsPrimersQuery.kt */
    @Metadata(m122959d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u000b\b\u0087\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u000bR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0016\u0010\u0018R\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0019\u001a\u0004\b\u0013\u0010\u001a¨\u0006\u001b"}, m122960d2 = {"Lwb/r0$w0;", "", "", "__typename", "Lwb/r0$v0;", "productContentPrimer", "Lwb/r0$h0;", "onPackageDetailsProductContentPrimer", "<init>", "(Ljava/lang/String;Lwb/r0$v0;Lwb/r0$h0;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "b", "Lwb/r0$v0;", "()Lwb/r0$v0;", "Lwb/r0$h0;", "()Lwb/r0$h0;", "packages_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: wb.r0$w0, reason: from toString */
    public static final /* data */ class ProductContentPrimer {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final ProductContentPrimer1 productContentPrimer;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        @NotNull
        public final OnPackageDetailsProductContentPrimer onPackageDetailsProductContentPrimer;

        public ProductContentPrimer(@NotNull String __typename, @NotNull ProductContentPrimer1 productContentPrimer, @NotNull OnPackageDetailsProductContentPrimer onPackageDetailsProductContentPrimer) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(productContentPrimer, "productContentPrimer");
            Intrinsics.checkNotNullParameter(onPackageDetailsProductContentPrimer, "onPackageDetailsProductContentPrimer");
            this.__typename = __typename;
            this.productContentPrimer = productContentPrimer;
            this.onPackageDetailsProductContentPrimer = onPackageDetailsProductContentPrimer;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final OnPackageDetailsProductContentPrimer getOnPackageDetailsProductContentPrimer() {
            return this.onPackageDetailsProductContentPrimer;
        }

        @NotNull
        /* renamed from: b, reason: from getter */
        public final ProductContentPrimer1 getProductContentPrimer() {
            return this.productContentPrimer;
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
            if (!(other instanceof ProductContentPrimer)) {
                return false;
            }
            ProductContentPrimer productContentPrimer = (ProductContentPrimer) other;
            return Intrinsics.m123810e(this.__typename, productContentPrimer.__typename) && Intrinsics.m123810e(this.productContentPrimer, productContentPrimer.productContentPrimer) && Intrinsics.m123810e(this.onPackageDetailsProductContentPrimer, productContentPrimer.onPackageDetailsProductContentPrimer);
        }

        public int hashCode() {
            return (((this.__typename.hashCode() * 31) + this.productContentPrimer.hashCode()) * 31) + this.onPackageDetailsProductContentPrimer.hashCode();
        }

        @NotNull
        public String toString() {
            return "ProductContentPrimer(__typename=" + this.__typename + ", productContentPrimer=" + this.productContentPrimer + ", onPackageDetailsProductContentPrimer=" + this.onPackageDetailsProductContentPrimer + ")";
        }
    }

    /* compiled from: PackageDetailsPrimersQuery.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lwb/r0$x;", "", "", "__typename", "Lre/nt;", "egdsHeadingFragment", "<init>", "(Ljava/lang/String;Lre/nt;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lre/nt;", "()Lre/nt;", "packages_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: wb.r0$x, reason: from toString */
    public static final /* data */ class Heading {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final EgdsHeadingFragment egdsHeadingFragment;

        public Heading(@NotNull String __typename, @NotNull EgdsHeadingFragment egdsHeadingFragment) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(egdsHeadingFragment, "egdsHeadingFragment");
            this.__typename = __typename;
            this.egdsHeadingFragment = egdsHeadingFragment;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final EgdsHeadingFragment getEgdsHeadingFragment() {
            return this.egdsHeadingFragment;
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
            if (!(other instanceof Heading)) {
                return false;
            }
            Heading heading = (Heading) other;
            return Intrinsics.m123810e(this.__typename, heading.__typename) && Intrinsics.m123810e(this.egdsHeadingFragment, heading.egdsHeadingFragment);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.egdsHeadingFragment.hashCode();
        }

        @NotNull
        public String toString() {
            return "Heading(__typename=" + this.__typename + ", egdsHeadingFragment=" + this.egdsHeadingFragment + ")";
        }
    }

    /* compiled from: PackageDetailsPrimersQuery.kt */
    @Metadata(m122959d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B7\u0012\u000e\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0002\u0012\u000e\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0002\u0012\u000e\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0002¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000f\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u001a\u0010\u0013\u001a\u00020\u00122\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0013\u0010\u0014R\u001f\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0015\u0010\u0017R\u001f\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0016\u001a\u0004\b\u0019\u0010\u0017R\u001f\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u0016\u001a\u0004\b\u0018\u0010\u0017¨\u0006\u001a"}, m122960d2 = {"Lwb/r0$x0;", "", "", "Lwb/r0$s;", "flights", "Lwb/r0$y0;", "properties", "Lwb/r0$n0;", Constants.SERVICE_PACKAGES, "<init>", "(Ljava/util/List;Ljava/util/List;Ljava/util/List;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/util/List;", "()Ljava/util/List;", "b", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "packages_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: wb.r0$x0, reason: from toString */
    public static final /* data */ class Products {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        public final List<Flight> flights;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final List<Property> properties;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        public final List<Package> packages;

        public Products(List<Flight> list, List<Property> list2, List<Package> list3) {
            this.flights = list;
            this.properties = list2;
            this.packages = list3;
        }

        /* renamed from: a */
        public final List<Flight> m249109a() {
            return this.flights;
        }

        /* renamed from: b */
        public final List<Package> m249110b() {
            return this.packages;
        }

        /* renamed from: c */
        public final List<Property> m249111c() {
            return this.properties;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Products)) {
                return false;
            }
            Products products = (Products) other;
            return Intrinsics.m123810e(this.flights, products.flights) && Intrinsics.m123810e(this.properties, products.properties) && Intrinsics.m123810e(this.packages, products.packages);
        }

        public int hashCode() {
            List<Flight> list = this.flights;
            int iHashCode = (list == null ? 0 : list.hashCode()) * 31;
            List<Property> list2 = this.properties;
            int iHashCode2 = (iHashCode + (list2 == null ? 0 : list2.hashCode())) * 31;
            List<Package> list3 = this.packages;
            return iHashCode2 + (list3 != null ? list3.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "Products(flights=" + this.flights + ", properties=" + this.properties + ", packages=" + this.packages + ")";
        }
    }

    /* compiled from: PackageDetailsPrimersQuery.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lwb/r0$y;", "", "", "__typename", "Lre/kx;", "iconFragment", "<init>", "(Ljava/lang/String;Lre/kx;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lre/kx;", "()Lre/kx;", "packages_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: wb.r0$y, reason: from toString */
    public static final /* data */ class Icon {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final IconFragment iconFragment;

        public Icon(@NotNull String __typename, @NotNull IconFragment iconFragment) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(iconFragment, "iconFragment");
            this.__typename = __typename;
            this.iconFragment = iconFragment;
        }

        @NotNull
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
            return (this.__typename.hashCode() * 31) + this.iconFragment.hashCode();
        }

        @NotNull
        public String toString() {
            return "Icon(__typename=" + this.__typename + ", iconFragment=" + this.iconFragment + ")";
        }
    }

    /* compiled from: PackageDetailsPrimersQuery.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lwb/r0$y0;", "", "", "__typename", "Lxw/y2;", "propertyNaturalKey", "<init>", "(Ljava/lang/String;Lxw/y2;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lxw/y2;", "()Lxw/y2;", "packages_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: wb.r0$y0, reason: from toString */
    public static final /* data */ class Property {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final PropertyNaturalKey propertyNaturalKey;

        public Property(@NotNull String __typename, @NotNull PropertyNaturalKey propertyNaturalKey) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(propertyNaturalKey, "propertyNaturalKey");
            this.__typename = __typename;
            this.propertyNaturalKey = propertyNaturalKey;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final PropertyNaturalKey getPropertyNaturalKey() {
            return this.propertyNaturalKey;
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
            if (!(other instanceof Property)) {
                return false;
            }
            Property property = (Property) other;
            return Intrinsics.m123810e(this.__typename, property.__typename) && Intrinsics.m123810e(this.propertyNaturalKey, property.propertyNaturalKey);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.propertyNaturalKey.hashCode();
        }

        @NotNull
        public String toString() {
            return "Property(__typename=" + this.__typename + ", propertyNaturalKey=" + this.propertyNaturalKey + ")";
        }
    }

    /* compiled from: PackageDetailsPrimersQuery.kt */
    @Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\f\b\u0087\b\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u000b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u000e\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u001a\u0010\u0012\u001a\u00020\u00112\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0012\u0010\u0013R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\fR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0015\u001a\u0004\b\u0017\u0010\fR\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u0014\u0010\u001aR\u0017\u0010\b\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u001b\u001a\u0004\b\u0018\u0010\u001c¨\u0006\u001d"}, m122960d2 = {"Lwb/r0$z;", "", "", "origin", "destination", "Lwb/r0$n;", "departureDate", "Lmd0/t11;", "flightsCabinClass", "<init>", "(Ljava/lang/String;Ljava/lang/String;Lwb/r0$n;Lmd0/t11;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "d", "b", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Lwb/r0$n;", "()Lwb/r0$n;", "Lmd0/t11;", "()Lmd0/t11;", "packages_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: wb.r0$z, reason: from toString */
    public static final /* data */ class JourneyCriterium {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String origin;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final String destination;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        @NotNull
        public final DepartureDate departureDate;

        /* renamed from: d, reason: from kotlin metadata and from toString */
        @NotNull
        public final t11 flightsCabinClass;

        public JourneyCriterium(@NotNull String origin, @NotNull String destination, @NotNull DepartureDate departureDate, @NotNull t11 flightsCabinClass) {
            Intrinsics.checkNotNullParameter(origin, "origin");
            Intrinsics.checkNotNullParameter(destination, "destination");
            Intrinsics.checkNotNullParameter(departureDate, "departureDate");
            Intrinsics.checkNotNullParameter(flightsCabinClass, "flightsCabinClass");
            this.origin = origin;
            this.destination = destination;
            this.departureDate = departureDate;
            this.flightsCabinClass = flightsCabinClass;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final DepartureDate getDepartureDate() {
            return this.departureDate;
        }

        @NotNull
        /* renamed from: b, reason: from getter */
        public final String getDestination() {
            return this.destination;
        }

        @NotNull
        /* renamed from: c, reason: from getter */
        public final t11 getFlightsCabinClass() {
            return this.flightsCabinClass;
        }

        @NotNull
        /* renamed from: d, reason: from getter */
        public final String getOrigin() {
            return this.origin;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof JourneyCriterium)) {
                return false;
            }
            JourneyCriterium journeyCriterium = (JourneyCriterium) other;
            return Intrinsics.m123810e(this.origin, journeyCriterium.origin) && Intrinsics.m123810e(this.destination, journeyCriterium.destination) && Intrinsics.m123810e(this.departureDate, journeyCriterium.departureDate) && this.flightsCabinClass == journeyCriterium.flightsCabinClass;
        }

        public int hashCode() {
            return (((((this.origin.hashCode() * 31) + this.destination.hashCode()) * 31) + this.departureDate.hashCode()) * 31) + this.flightsCabinClass.hashCode();
        }

        @NotNull
        public String toString() {
            return "JourneyCriterium(origin=" + this.origin + ", destination=" + this.destination + ", departureDate=" + this.departureDate + ", flightsCabinClass=" + this.flightsCabinClass + ")";
        }
    }

    /* compiled from: PackageDetailsPrimersQuery.kt */
    @Metadata(m122959d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0010\u0010\u0012¨\u0006\u0013"}, m122960d2 = {"Lwb/r0$z0;", "", "Lmd0/xb2;", "productType", "<init>", "(Lmd0/xb2;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lmd0/xb2;", "()Lmd0/xb2;", "packages_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: wb.r0$z0, reason: from toString */
    public static final /* data */ class PropertyHeaderPrimer {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final xb2 productType;

        public PropertyHeaderPrimer(@NotNull xb2 productType) {
            Intrinsics.checkNotNullParameter(productType, "productType");
            this.productType = productType;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final xb2 getProductType() {
            return this.productType;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof PropertyHeaderPrimer) && this.productType == ((PropertyHeaderPrimer) other).productType;
        }

        public int hashCode() {
            return this.productType.hashCode();
        }

        @NotNull
        public String toString() {
            return "PropertyHeaderPrimer(productType=" + this.productType + ")";
        }
    }

    public PackageDetailsPrimersQuery(@NotNull ContextInput context, @NotNull AbstractC46506w0<String> multiItemPriceToken, @NotNull String multiItemSessionId) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(multiItemPriceToken, "multiItemPriceToken");
        Intrinsics.checkNotNullParameter(multiItemSessionId, "multiItemSessionId");
        this.context = context;
        this.multiItemPriceToken = multiItemPriceToken;
        this.multiItemSessionId = multiItemSessionId;
    }

    @NotNull
    /* renamed from: a, reason: from getter */
    public final ContextInput getContext() {
        return this.context;
    }

    @Override // ma.InterfaceC46478i0
    @NotNull
    public InterfaceC46460a<Data> adapter() {
        return C46463b.m146340d(C81966cb.f338933a, false, 1, null);
    }

    @NotNull
    /* renamed from: b */
    public final AbstractC46506w0<String> m248991b() {
        return this.multiItemPriceToken;
    }

    @NotNull
    /* renamed from: c, reason: from getter */
    public final String getMultiItemSessionId() {
        return this.multiItemSessionId;
    }

    @Override // ma.InterfaceC46502u0
    @NotNull
    /* renamed from: document */
    public String getDocument() {
        return INSTANCE.m249045a();
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PackageDetailsPrimersQuery)) {
            return false;
        }
        PackageDetailsPrimersQuery packageDetailsPrimersQuery = (PackageDetailsPrimersQuery) other;
        return Intrinsics.m123810e(this.context, packageDetailsPrimersQuery.context) && Intrinsics.m123810e(this.multiItemPriceToken, packageDetailsPrimersQuery.multiItemPriceToken) && Intrinsics.m123810e(this.multiItemSessionId, packageDetailsPrimersQuery.multiItemSessionId);
    }

    public int hashCode() {
        return (((this.context.hashCode() * 31) + this.multiItemPriceToken.hashCode()) * 31) + this.multiItemSessionId.hashCode();
    }

    @Override // ma.InterfaceC46502u0
    @NotNull
    /* renamed from: id */
    public String mo306id() {
        return "e0038b8fa3dbf3df27a7024f5871779a7879da376fe548275a99ce43f0e2aafc";
    }

    @Override // ma.InterfaceC46502u0
    @NotNull
    public String name() {
        return "PackageDetailsPrimers";
    }

    @Override // ma.InterfaceC46478i0
    @NotNull
    public C46499t rootField() {
        return new C46499t.a("data", v33.INSTANCE.m160619a()).m146486e(C79549r0.f328203a.m250725a()).m146484c();
    }

    @Override // ma.InterfaceC46478i0
    public void serializeVariables(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, boolean withDefaultValues) throws IOException {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        C82400yc.f340117a.m260321a(writer, this, customScalarAdapters, withDefaultValues);
    }

    @NotNull
    public String toString() {
        return "PackageDetailsPrimersQuery(context=" + this.context + ", multiItemPriceToken=" + this.multiItemPriceToken + ", multiItemSessionId=" + this.multiItemSessionId + ")";
    }
}
