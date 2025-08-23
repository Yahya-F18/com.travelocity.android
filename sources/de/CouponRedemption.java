package de;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import ge.EgdsStandardMessagingCard;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import ma.InterfaceC46486m0;
import org.jetbrains.annotations.NotNull;
import p737xe.UISignalSharedType;

/* compiled from: CouponRedemption.kt */
@Metadata(m122959d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u001d\b\u0087\b\u0018\u00002\u00020\u0001:\u0006!%)'\u001f#Bi\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\b\u0012\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\b\u0012\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\r0\b\u0012\u0006\u0010\u0010\u001a\u00020\u000f\u0012\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011\u0012\u0006\u0010\u0013\u001a\u00020\u000f¢\u0006\u0004\b\u0014\u0010\u0015J\u0010\u0010\u0016\u001a\u00020\u0011HÖ\u0001¢\u0006\u0004\b\u0016\u0010\u0017J\u0010\u0010\u0019\u001a\u00020\u0018HÖ\u0001¢\u0006\u0004\b\u0019\u0010\u001aJ\u001a\u0010\u001d\u001a\u00020\u000f2\b\u0010\u001c\u001a\u0004\u0018\u00010\u001bHÖ\u0003¢\u0006\u0004\b\u001d\u0010\u001eR\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u001f\u0010 \u001a\u0004\b!\u0010\"R\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b#\u0010$\u001a\u0004\b%\u0010&R\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b'\u0010(\u001a\u0004\b)\u0010*R&\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\b8\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b+\u0010,\u0012\u0004\b.\u0010/\u001a\u0004\b'\u0010-R\u001d\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\b8\u0006¢\u0006\f\n\u0004\b0\u0010,\u001a\u0004\b\u001f\u0010-R\u001d\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\r0\b8\u0006¢\u0006\f\n\u0004\b1\u0010,\u001a\u0004\b#\u0010-R\u0017\u0010\u0010\u001a\u00020\u000f8\u0006¢\u0006\f\n\u0004\b2\u00103\u001a\u0004\b1\u00104R\u0019\u0010\u0012\u001a\u0004\u0018\u00010\u00118\u0006¢\u0006\f\n\u0004\b5\u00106\u001a\u0004\b0\u0010\u0017R\u0017\u0010\u0013\u001a\u00020\u000f8\u0006¢\u0006\f\n\u0004\b7\u00103\u001a\u0004\b+\u00104¨\u00068"}, m122960d2 = {"Lde/f;", "Lma/m0;", "Lde/f$a;", "appliedCoupon", "Lde/f$b;", "callToAction", "Lde/f$c;", "dialog", "", "Lde/f$f;", "signals", "Lde/f$d;", "fallBack", "Lde/f$e;", "serverSignals", "", "isModuleApplicable", "", "toastMessage", "success", "<init>", "(Lde/f$a;Lde/f$b;Lde/f$c;Ljava/util/List;Ljava/util/List;Ljava/util/List;ZLjava/lang/String;Z)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "equals", "(Ljava/lang/Object;)Z", "d", "Lde/f$a;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Lde/f$a;", "e", "Lde/f$b;", "b", "()Lde/f$b;", PhoneLaunchActivity.TAG, "Lde/f$c;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()Lde/f$c;", "g", "Ljava/util/List;", "()Ljava/util/List;", "getSignals$annotations", "()V", "h", "i", "j", "Z", "()Z", "k", "Ljava/lang/String;", "l", "checkout_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: de.f, reason: from toString */
/* loaded from: classes12.dex */
public final /* data */ class CouponRedemption implements InterfaceC46486m0 {

    /* renamed from: d, reason: from kotlin metadata and from toString */
    public final AppliedCoupon appliedCoupon;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    public final CallToAction callToAction;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    public final Dialog dialog;

    /* renamed from: g, reason: from kotlin metadata and from toString */
    @NotNull
    public final List<Signal> signals;

    /* renamed from: h, reason: from kotlin metadata and from toString */
    @NotNull
    public final List<FallBack> fallBack;

    /* renamed from: i, reason: from kotlin metadata and from toString */
    @NotNull
    public final List<ServerSignal> serverSignals;

    /* renamed from: j, reason: from kotlin metadata and from toString */
    public final boolean isModuleApplicable;

    /* renamed from: k, reason: from kotlin metadata and from toString */
    public final String toastMessage;

    /* renamed from: l, reason: from kotlin metadata and from toString */
    public final boolean success;

    /* compiled from: CouponRedemption.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lde/f$a;", "", "", "__typename", "Lde/a;", "appliedCouponCard", "<init>", "(Ljava/lang/String;Lde/a;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lde/a;", "()Lde/a;", "checkout_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: de.f$a, reason: from toString */
    public static final /* data */ class AppliedCoupon {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final AppliedCouponCard appliedCouponCard;

        public AppliedCoupon(@NotNull String __typename, @NotNull AppliedCouponCard appliedCouponCard) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(appliedCouponCard, "appliedCouponCard");
            this.__typename = __typename;
            this.appliedCouponCard = appliedCouponCard;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final AppliedCouponCard getAppliedCouponCard() {
            return this.appliedCouponCard;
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
            if (!(other instanceof AppliedCoupon)) {
                return false;
            }
            AppliedCoupon appliedCoupon = (AppliedCoupon) other;
            return Intrinsics.m123810e(this.__typename, appliedCoupon.__typename) && Intrinsics.m123810e(this.appliedCouponCard, appliedCoupon.appliedCouponCard);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.appliedCouponCard.hashCode();
        }

        @NotNull
        public String toString() {
            return "AppliedCoupon(__typename=" + this.__typename + ", appliedCouponCard=" + this.appliedCouponCard + ")";
        }
    }

    /* compiled from: CouponRedemption.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lde/f$b;", "", "", "__typename", "Lge/b8;", "egdsStandardMessagingCard", "<init>", "(Ljava/lang/String;Lge/b8;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lge/b8;", "()Lge/b8;", "checkout_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: de.f$b, reason: from toString */
    public static final /* data */ class CallToAction {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final EgdsStandardMessagingCard egdsStandardMessagingCard;

        public CallToAction(@NotNull String __typename, @NotNull EgdsStandardMessagingCard egdsStandardMessagingCard) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(egdsStandardMessagingCard, "egdsStandardMessagingCard");
            this.__typename = __typename;
            this.egdsStandardMessagingCard = egdsStandardMessagingCard;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final EgdsStandardMessagingCard getEgdsStandardMessagingCard() {
            return this.egdsStandardMessagingCard;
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
            if (!(other instanceof CallToAction)) {
                return false;
            }
            CallToAction callToAction = (CallToAction) other;
            return Intrinsics.m123810e(this.__typename, callToAction.__typename) && Intrinsics.m123810e(this.egdsStandardMessagingCard, callToAction.egdsStandardMessagingCard);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.egdsStandardMessagingCard.hashCode();
        }

        @NotNull
        public String toString() {
            return "CallToAction(__typename=" + this.__typename + ", egdsStandardMessagingCard=" + this.egdsStandardMessagingCard + ")";
        }
    }

    /* compiled from: CouponRedemption.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lde/f$c;", "", "", "__typename", "Lde/n;", "couponRedemptionView", "<init>", "(Ljava/lang/String;Lde/n;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lde/n;", "()Lde/n;", "checkout_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: de.f$c, reason: from toString */
    public static final /* data */ class Dialog {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final CouponRedemptionView couponRedemptionView;

        public Dialog(@NotNull String __typename, @NotNull CouponRedemptionView couponRedemptionView) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(couponRedemptionView, "couponRedemptionView");
            this.__typename = __typename;
            this.couponRedemptionView = couponRedemptionView;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final CouponRedemptionView getCouponRedemptionView() {
            return this.couponRedemptionView;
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
            if (!(other instanceof Dialog)) {
                return false;
            }
            Dialog dialog = (Dialog) other;
            return Intrinsics.m123810e(this.__typename, dialog.__typename) && Intrinsics.m123810e(this.couponRedemptionView, dialog.couponRedemptionView);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.couponRedemptionView.hashCode();
        }

        @NotNull
        public String toString() {
            return "Dialog(__typename=" + this.__typename + ", couponRedemptionView=" + this.couponRedemptionView + ")";
        }
    }

    /* compiled from: CouponRedemption.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lde/f$d;", "", "", "__typename", "Lde/c0;", "fallBack", "<init>", "(Ljava/lang/String;Lde/c0;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lde/c0;", "()Lde/c0;", "checkout_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: de.f$d, reason: from toString */
    public static final /* data */ class FallBack {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final de.FallBack fallBack;

        public FallBack(@NotNull String __typename, @NotNull de.FallBack fallBack) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(fallBack, "fallBack");
            this.__typename = __typename;
            this.fallBack = fallBack;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final de.FallBack getFallBack() {
            return this.fallBack;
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
            if (!(other instanceof FallBack)) {
                return false;
            }
            FallBack fallBack = (FallBack) other;
            return Intrinsics.m123810e(this.__typename, fallBack.__typename) && Intrinsics.m123810e(this.fallBack, fallBack.fallBack);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.fallBack.hashCode();
        }

        @NotNull
        public String toString() {
            return "FallBack(__typename=" + this.__typename + ", fallBack=" + this.fallBack + ")";
        }
    }

    /* compiled from: CouponRedemption.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lde/f$e;", "", "", "__typename", "Lxe/r2;", "uISignalSharedType", "<init>", "(Ljava/lang/String;Lxe/r2;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lxe/r2;", "()Lxe/r2;", "checkout_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: de.f$e, reason: from toString */
    public static final /* data */ class ServerSignal {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final UISignalSharedType uISignalSharedType;

        public ServerSignal(@NotNull String __typename, @NotNull UISignalSharedType uISignalSharedType) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(uISignalSharedType, "uISignalSharedType");
            this.__typename = __typename;
            this.uISignalSharedType = uISignalSharedType;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final UISignalSharedType getUISignalSharedType() {
            return this.uISignalSharedType;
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
            if (!(other instanceof ServerSignal)) {
                return false;
            }
            ServerSignal serverSignal = (ServerSignal) other;
            return Intrinsics.m123810e(this.__typename, serverSignal.__typename) && Intrinsics.m123810e(this.uISignalSharedType, serverSignal.uISignalSharedType);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.uISignalSharedType.hashCode();
        }

        @NotNull
        public String toString() {
            return "ServerSignal(__typename=" + this.__typename + ", uISignalSharedType=" + this.uISignalSharedType + ")";
        }
    }

    /* compiled from: CouponRedemption.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lde/f$f;", "", "", "__typename", "Lde/z;", "couponSignal", "<init>", "(Ljava/lang/String;Lde/z;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lde/z;", "()Lde/z;", "checkout_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: de.f$f, reason: from toString */
    public static final /* data */ class Signal {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final CouponSignal couponSignal;

        public Signal(@NotNull String __typename, @NotNull CouponSignal couponSignal) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(couponSignal, "couponSignal");
            this.__typename = __typename;
            this.couponSignal = couponSignal;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final CouponSignal getCouponSignal() {
            return this.couponSignal;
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
            if (!(other instanceof Signal)) {
                return false;
            }
            Signal signal = (Signal) other;
            return Intrinsics.m123810e(this.__typename, signal.__typename) && Intrinsics.m123810e(this.couponSignal, signal.couponSignal);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.couponSignal.hashCode();
        }

        @NotNull
        public String toString() {
            return "Signal(__typename=" + this.__typename + ", couponSignal=" + this.couponSignal + ")";
        }
    }

    public CouponRedemption(AppliedCoupon appliedCoupon, CallToAction callToAction, Dialog dialog, @NotNull List<Signal> signals, @NotNull List<FallBack> fallBack, @NotNull List<ServerSignal> serverSignals, boolean z14, String str, boolean z15) {
        Intrinsics.checkNotNullParameter(signals, "signals");
        Intrinsics.checkNotNullParameter(fallBack, "fallBack");
        Intrinsics.checkNotNullParameter(serverSignals, "serverSignals");
        this.appliedCoupon = appliedCoupon;
        this.callToAction = callToAction;
        this.dialog = dialog;
        this.signals = signals;
        this.fallBack = fallBack;
        this.serverSignals = serverSignals;
        this.isModuleApplicable = z14;
        this.toastMessage = str;
        this.success = z15;
    }

    /* renamed from: a, reason: from getter */
    public final AppliedCoupon getAppliedCoupon() {
        return this.appliedCoupon;
    }

    /* renamed from: b, reason: from getter */
    public final CallToAction getCallToAction() {
        return this.callToAction;
    }

    /* renamed from: c, reason: from getter */
    public final Dialog getDialog() {
        return this.dialog;
    }

    @NotNull
    /* renamed from: d */
    public final List<FallBack> m63611d() {
        return this.fallBack;
    }

    @NotNull
    /* renamed from: e */
    public final List<ServerSignal> m63612e() {
        return this.serverSignals;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CouponRedemption)) {
            return false;
        }
        CouponRedemption couponRedemption = (CouponRedemption) other;
        return Intrinsics.m123810e(this.appliedCoupon, couponRedemption.appliedCoupon) && Intrinsics.m123810e(this.callToAction, couponRedemption.callToAction) && Intrinsics.m123810e(this.dialog, couponRedemption.dialog) && Intrinsics.m123810e(this.signals, couponRedemption.signals) && Intrinsics.m123810e(this.fallBack, couponRedemption.fallBack) && Intrinsics.m123810e(this.serverSignals, couponRedemption.serverSignals) && this.isModuleApplicable == couponRedemption.isModuleApplicable && Intrinsics.m123810e(this.toastMessage, couponRedemption.toastMessage) && this.success == couponRedemption.success;
    }

    @NotNull
    /* renamed from: f */
    public final List<Signal> m63613f() {
        return this.signals;
    }

    /* renamed from: g, reason: from getter */
    public final boolean getSuccess() {
        return this.success;
    }

    /* renamed from: h, reason: from getter */
    public final String getToastMessage() {
        return this.toastMessage;
    }

    public int hashCode() {
        AppliedCoupon appliedCoupon = this.appliedCoupon;
        int iHashCode = (appliedCoupon == null ? 0 : appliedCoupon.hashCode()) * 31;
        CallToAction callToAction = this.callToAction;
        int iHashCode2 = (iHashCode + (callToAction == null ? 0 : callToAction.hashCode())) * 31;
        Dialog dialog = this.dialog;
        int iHashCode3 = (((((((((iHashCode2 + (dialog == null ? 0 : dialog.hashCode())) * 31) + this.signals.hashCode()) * 31) + this.fallBack.hashCode()) * 31) + this.serverSignals.hashCode()) * 31) + Boolean.hashCode(this.isModuleApplicable)) * 31;
        String str = this.toastMessage;
        return ((iHashCode3 + (str != null ? str.hashCode() : 0)) * 31) + Boolean.hashCode(this.success);
    }

    /* renamed from: i, reason: from getter */
    public final boolean getIsModuleApplicable() {
        return this.isModuleApplicable;
    }

    @NotNull
    public String toString() {
        return "CouponRedemption(appliedCoupon=" + this.appliedCoupon + ", callToAction=" + this.callToAction + ", dialog=" + this.dialog + ", signals=" + this.signals + ", fallBack=" + this.fallBack + ", serverSignals=" + this.serverSignals + ", isModuleApplicable=" + this.isModuleApplicable + ", toastMessage=" + this.toastMessage + ", success=" + this.success + ")";
    }
}
