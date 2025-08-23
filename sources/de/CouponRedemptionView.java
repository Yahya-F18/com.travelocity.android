package de;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.PillElement;
import com.expediagroup.p150ui.platform.mojo.protocol.model.TextNodeElement;
import ge.EgdsDialogToolbar;
import ge.EgdsStandardLink;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import ma.InterfaceC46486m0;
import org.jetbrains.annotations.NotNull;
import re.EgdsTextInputField;

/* compiled from: CouponRedemptionView.kt */
@Metadata(m122959d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0015\b\u0087\b\u0018\u00002\u00020\u0001:\n&\" \u0017'\u001c\u001a$\u001e(B)\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u0010\u001a\u00020\u000fHÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u001a\u0010\u0015\u001a\u00020\u00142\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012HÖ\u0003¢\u0006\u0004\b\u0015\u0010\u0016R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0017\u0010\u0019R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001c\u0010\u001dR\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b \u0010!R\u0017\u0010\t\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b\"\u0010#\u001a\u0004\b$\u0010%¨\u0006)"}, m122960d2 = {"Lde/n;", "Lma/m0;", "Lde/n$j;", "toolbar", "Lde/n$g;", "couponEntryTypeSelection", "Lde/n$a;", "accountCoupons", "Lde/n$d;", "codeEntry", "<init>", "(Lde/n$j;Lde/n$g;Lde/n$a;Lde/n$d;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "d", "Lde/n$j;", "()Lde/n$j;", "e", "Lde/n$g;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()Lde/n$g;", PhoneLaunchActivity.TAG, "Lde/n$a;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Lde/n$a;", "g", "Lde/n$d;", "b", "()Lde/n$d;", "j", "i", "h", "checkout_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: de.n, reason: from toString */
/* loaded from: classes12.dex */
public final /* data */ class CouponRedemptionView implements InterfaceC46486m0 {

    /* renamed from: d, reason: from kotlin metadata and from toString */
    @NotNull
    public final Toolbar toolbar;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    @NotNull
    public final CouponEntryTypeSelection couponEntryTypeSelection;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    public final AccountCoupons accountCoupons;

    /* renamed from: g, reason: from kotlin metadata and from toString */
    @NotNull
    public final CodeEntry codeEntry;

    /* compiled from: CouponRedemptionView.kt */
    @Metadata(m122959d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\r\b\u0087\b\u0018\u00002\u00020\u0001B5\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006\u0012\u0006\u0010\t\u001a\u00020\u0002\u0012\u0006\u0010\n\u001a\u00020\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\r\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u0010\u001a\u00020\u000fHÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u001a\u0010\u0014\u001a\u00020\u00132\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0014\u0010\u0015R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\u000eR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u0016\u0010\u001bR\u001d\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00068\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u0019\u0010\u001eR\u0017\u0010\t\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0017\u001a\u0004\b\u001f\u0010\u000eR\u0017\u0010\n\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001f\u0010\u0017\u001a\u0004\b\u001c\u0010\u000e¨\u0006 "}, m122960d2 = {"Lde/n$a;", "", "", "tabId", "Lde/n$c;", "applyV2", "", "Lde/n$e;", "coupons", TextNodeElement.JSON_PROPERTY_TEXT, "noCouponSelectedMessage", "<init>", "(Ljava/lang/String;Lde/n$c;Ljava/util/List;Ljava/lang/String;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "d", "b", "Lde/n$c;", "()Lde/n$c;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Ljava/util/List;", "()Ljava/util/List;", "e", "checkout_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: de.n$a, reason: from toString */
    public static final /* data */ class AccountCoupons {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String tabId;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final ApplyV2 applyV2;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        @NotNull
        public final List<Coupon> coupons;

        /* renamed from: d, reason: from kotlin metadata and from toString */
        @NotNull
        public final String text;

        /* renamed from: e, reason: from kotlin metadata and from toString */
        @NotNull
        public final String noCouponSelectedMessage;

        public AccountCoupons(@NotNull String tabId, @NotNull ApplyV2 applyV2, @NotNull List<Coupon> coupons, @NotNull String text, @NotNull String noCouponSelectedMessage) {
            Intrinsics.checkNotNullParameter(tabId, "tabId");
            Intrinsics.checkNotNullParameter(applyV2, "applyV2");
            Intrinsics.checkNotNullParameter(coupons, "coupons");
            Intrinsics.checkNotNullParameter(text, "text");
            Intrinsics.checkNotNullParameter(noCouponSelectedMessage, "noCouponSelectedMessage");
            this.tabId = tabId;
            this.applyV2 = applyV2;
            this.coupons = coupons;
            this.text = text;
            this.noCouponSelectedMessage = noCouponSelectedMessage;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final ApplyV2 getApplyV2() {
            return this.applyV2;
        }

        @NotNull
        /* renamed from: b */
        public final List<Coupon> m63650b() {
            return this.coupons;
        }

        @NotNull
        /* renamed from: c, reason: from getter */
        public final String getNoCouponSelectedMessage() {
            return this.noCouponSelectedMessage;
        }

        @NotNull
        /* renamed from: d, reason: from getter */
        public final String getTabId() {
            return this.tabId;
        }

        @NotNull
        /* renamed from: e, reason: from getter */
        public final String getText() {
            return this.text;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof AccountCoupons)) {
                return false;
            }
            AccountCoupons accountCoupons = (AccountCoupons) other;
            return Intrinsics.m123810e(this.tabId, accountCoupons.tabId) && Intrinsics.m123810e(this.applyV2, accountCoupons.applyV2) && Intrinsics.m123810e(this.coupons, accountCoupons.coupons) && Intrinsics.m123810e(this.text, accountCoupons.text) && Intrinsics.m123810e(this.noCouponSelectedMessage, accountCoupons.noCouponSelectedMessage);
        }

        public int hashCode() {
            return (((((((this.tabId.hashCode() * 31) + this.applyV2.hashCode()) * 31) + this.coupons.hashCode()) * 31) + this.text.hashCode()) * 31) + this.noCouponSelectedMessage.hashCode();
        }

        @NotNull
        public String toString() {
            return "AccountCoupons(tabId=" + this.tabId + ", applyV2=" + this.applyV2 + ", coupons=" + this.coupons + ", text=" + this.text + ", noCouponSelectedMessage=" + this.noCouponSelectedMessage + ")";
        }
    }

    /* compiled from: CouponRedemptionView.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lde/n$b;", "", "", "__typename", "Lde/d;", "applyV2Button", "<init>", "(Ljava/lang/String;Lde/d;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lde/d;", "()Lde/d;", "checkout_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: de.n$b, reason: from toString */
    public static final /* data */ class ApplyV21 {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final ApplyV2Button applyV2Button;

        public ApplyV21(@NotNull String __typename, @NotNull ApplyV2Button applyV2Button) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(applyV2Button, "applyV2Button");
            this.__typename = __typename;
            this.applyV2Button = applyV2Button;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final ApplyV2Button getApplyV2Button() {
            return this.applyV2Button;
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
            if (!(other instanceof ApplyV21)) {
                return false;
            }
            ApplyV21 applyV21 = (ApplyV21) other;
            return Intrinsics.m123810e(this.__typename, applyV21.__typename) && Intrinsics.m123810e(this.applyV2Button, applyV21.applyV2Button);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.applyV2Button.hashCode();
        }

        @NotNull
        public String toString() {
            return "ApplyV21(__typename=" + this.__typename + ", applyV2Button=" + this.applyV2Button + ")";
        }
    }

    /* compiled from: CouponRedemptionView.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lde/n$c;", "", "", "__typename", "Lde/d;", "applyV2Button", "<init>", "(Ljava/lang/String;Lde/d;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lde/d;", "()Lde/d;", "checkout_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: de.n$c, reason: from toString */
    public static final /* data */ class ApplyV2 {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final ApplyV2Button applyV2Button;

        public ApplyV2(@NotNull String __typename, @NotNull ApplyV2Button applyV2Button) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(applyV2Button, "applyV2Button");
            this.__typename = __typename;
            this.applyV2Button = applyV2Button;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final ApplyV2Button getApplyV2Button() {
            return this.applyV2Button;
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
            if (!(other instanceof ApplyV2)) {
                return false;
            }
            ApplyV2 applyV2 = (ApplyV2) other;
            return Intrinsics.m123810e(this.__typename, applyV2.__typename) && Intrinsics.m123810e(this.applyV2Button, applyV2.applyV2Button);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.applyV2Button.hashCode();
        }

        @NotNull
        public String toString() {
            return "ApplyV2(__typename=" + this.__typename + ", applyV2Button=" + this.applyV2Button + ")";
        }
    }

    /* compiled from: CouponRedemptionView.kt */
    @Metadata(m122959d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u000f\b\u0087\b\u0018\u00002\u00020\u0001B1\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b\u0012\u0006\u0010\n\u001a\u00020\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\r\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u0010\u001a\u00020\u000fHÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u001a\u0010\u0014\u001a\u00020\u00132\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0014\u0010\u0015R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\u000eR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u0016\u0010\u001bR\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u0019\u0010\u001eR\u0019\u0010\t\u001a\u0004\u0018\u00010\b8\u0006¢\u0006\f\n\u0004\b\u001f\u0010 \u001a\u0004\b\u001f\u0010!R\u0017\u0010\n\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0017\u001a\u0004\b\u001c\u0010\u000e¨\u0006\""}, m122960d2 = {"Lde/n$d;", "", "", "tabId", "Lde/n$b;", "applyV2", "Lde/n$f;", "couponCodeInput", "Lde/n$h;", "signIn", "noCouponCodeEnteredMessage", "<init>", "(Ljava/lang/String;Lde/n$b;Lde/n$f;Lde/n$h;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "e", "b", "Lde/n$b;", "()Lde/n$b;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Lde/n$f;", "()Lde/n$f;", "d", "Lde/n$h;", "()Lde/n$h;", "checkout_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: de.n$d, reason: from toString */
    public static final /* data */ class CodeEntry {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String tabId;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final ApplyV21 applyV2;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        @NotNull
        public final CouponCodeInput couponCodeInput;

        /* renamed from: d, reason: from kotlin metadata and from toString */
        public final SignIn signIn;

        /* renamed from: e, reason: from kotlin metadata and from toString */
        @NotNull
        public final String noCouponCodeEnteredMessage;

        public CodeEntry(@NotNull String tabId, @NotNull ApplyV21 applyV2, @NotNull CouponCodeInput couponCodeInput, SignIn signIn, @NotNull String noCouponCodeEnteredMessage) {
            Intrinsics.checkNotNullParameter(tabId, "tabId");
            Intrinsics.checkNotNullParameter(applyV2, "applyV2");
            Intrinsics.checkNotNullParameter(couponCodeInput, "couponCodeInput");
            Intrinsics.checkNotNullParameter(noCouponCodeEnteredMessage, "noCouponCodeEnteredMessage");
            this.tabId = tabId;
            this.applyV2 = applyV2;
            this.couponCodeInput = couponCodeInput;
            this.signIn = signIn;
            this.noCouponCodeEnteredMessage = noCouponCodeEnteredMessage;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final ApplyV21 getApplyV2() {
            return this.applyV2;
        }

        @NotNull
        /* renamed from: b, reason: from getter */
        public final CouponCodeInput getCouponCodeInput() {
            return this.couponCodeInput;
        }

        @NotNull
        /* renamed from: c, reason: from getter */
        public final String getNoCouponCodeEnteredMessage() {
            return this.noCouponCodeEnteredMessage;
        }

        /* renamed from: d, reason: from getter */
        public final SignIn getSignIn() {
            return this.signIn;
        }

        @NotNull
        /* renamed from: e, reason: from getter */
        public final String getTabId() {
            return this.tabId;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof CodeEntry)) {
                return false;
            }
            CodeEntry codeEntry = (CodeEntry) other;
            return Intrinsics.m123810e(this.tabId, codeEntry.tabId) && Intrinsics.m123810e(this.applyV2, codeEntry.applyV2) && Intrinsics.m123810e(this.couponCodeInput, codeEntry.couponCodeInput) && Intrinsics.m123810e(this.signIn, codeEntry.signIn) && Intrinsics.m123810e(this.noCouponCodeEnteredMessage, codeEntry.noCouponCodeEnteredMessage);
        }

        public int hashCode() {
            int iHashCode = ((((this.tabId.hashCode() * 31) + this.applyV2.hashCode()) * 31) + this.couponCodeInput.hashCode()) * 31;
            SignIn signIn = this.signIn;
            return ((iHashCode + (signIn == null ? 0 : signIn.hashCode())) * 31) + this.noCouponCodeEnteredMessage.hashCode();
        }

        @NotNull
        public String toString() {
            return "CodeEntry(tabId=" + this.tabId + ", applyV2=" + this.applyV2 + ", couponCodeInput=" + this.couponCodeInput + ", signIn=" + this.signIn + ", noCouponCodeEnteredMessage=" + this.noCouponCodeEnteredMessage + ")";
        }
    }

    /* compiled from: CouponRedemptionView.kt */
    @Metadata(m122959d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0087\b\u0018\u00002\u00020\u0001B#\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0019\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0012\u001a\u0004\b\u0011\u0010\tR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0012\u001a\u0004\b\u0014\u0010\t¨\u0006\u0015"}, m122960d2 = {"Lde/n$e;", "", "", "name", "instanceId", "value", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "checkout_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: de.n$e, reason: from toString */
    public static final /* data */ class Coupon {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String name;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final String instanceId;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        public final String value;

        public Coupon(@NotNull String name, String str, String str2) {
            Intrinsics.checkNotNullParameter(name, "name");
            this.name = name;
            this.instanceId = str;
            this.value = str2;
        }

        /* renamed from: a, reason: from getter */
        public final String getInstanceId() {
            return this.instanceId;
        }

        @NotNull
        /* renamed from: b, reason: from getter */
        public final String getName() {
            return this.name;
        }

        /* renamed from: c, reason: from getter */
        public final String getValue() {
            return this.value;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Coupon)) {
                return false;
            }
            Coupon coupon = (Coupon) other;
            return Intrinsics.m123810e(this.name, coupon.name) && Intrinsics.m123810e(this.instanceId, coupon.instanceId) && Intrinsics.m123810e(this.value, coupon.value);
        }

        public int hashCode() {
            int iHashCode = this.name.hashCode() * 31;
            String str = this.instanceId;
            int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
            String str2 = this.value;
            return iHashCode2 + (str2 != null ? str2.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "Coupon(name=" + this.name + ", instanceId=" + this.instanceId + ", value=" + this.value + ")";
        }
    }

    /* compiled from: CouponRedemptionView.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lde/n$f;", "", "", "__typename", "Lre/tu;", "egdsTextInputField", "<init>", "(Ljava/lang/String;Lre/tu;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lre/tu;", "()Lre/tu;", "checkout_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: de.n$f, reason: from toString */
    public static final /* data */ class CouponCodeInput {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final EgdsTextInputField egdsTextInputField;

        public CouponCodeInput(@NotNull String __typename, @NotNull EgdsTextInputField egdsTextInputField) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(egdsTextInputField, "egdsTextInputField");
            this.__typename = __typename;
            this.egdsTextInputField = egdsTextInputField;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final EgdsTextInputField getEgdsTextInputField() {
            return this.egdsTextInputField;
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
            if (!(other instanceof CouponCodeInput)) {
                return false;
            }
            CouponCodeInput couponCodeInput = (CouponCodeInput) other;
            return Intrinsics.m123810e(this.__typename, couponCodeInput.__typename) && Intrinsics.m123810e(this.egdsTextInputField, couponCodeInput.egdsTextInputField);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.egdsTextInputField.hashCode();
        }

        @NotNull
        public String toString() {
            return "CouponCodeInput(__typename=" + this.__typename + ", egdsTextInputField=" + this.egdsTextInputField + ")";
        }
    }

    /* compiled from: CouponRedemptionView.kt */
    @Metadata(m122959d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u001f\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\t\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0012\u0010\nR\u001d\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0014\u0010\u0016¨\u0006\u0017"}, m122960d2 = {"Lde/n$g;", "", "", "selectedTabId", "", "Lde/n$i;", "tabs", "<init>", "(Ljava/lang/String;Ljava/util/List;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Ljava/util/List;", "()Ljava/util/List;", "checkout_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: de.n$g, reason: from toString */
    public static final /* data */ class CouponEntryTypeSelection {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        public final String selectedTabId;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final List<Tab> tabs;

        public CouponEntryTypeSelection(String str, @NotNull List<Tab> tabs) {
            Intrinsics.checkNotNullParameter(tabs, "tabs");
            this.selectedTabId = str;
            this.tabs = tabs;
        }

        /* renamed from: a, reason: from getter */
        public final String getSelectedTabId() {
            return this.selectedTabId;
        }

        @NotNull
        /* renamed from: b */
        public final List<Tab> m63669b() {
            return this.tabs;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof CouponEntryTypeSelection)) {
                return false;
            }
            CouponEntryTypeSelection couponEntryTypeSelection = (CouponEntryTypeSelection) other;
            return Intrinsics.m123810e(this.selectedTabId, couponEntryTypeSelection.selectedTabId) && Intrinsics.m123810e(this.tabs, couponEntryTypeSelection.tabs);
        }

        public int hashCode() {
            String str = this.selectedTabId;
            return ((str == null ? 0 : str.hashCode()) * 31) + this.tabs.hashCode();
        }

        @NotNull
        public String toString() {
            return "CouponEntryTypeSelection(selectedTabId=" + this.selectedTabId + ", tabs=" + this.tabs + ")";
        }
    }

    /* compiled from: CouponRedemptionView.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lde/n$h;", "", "", "__typename", "Lge/x7;", "egdsStandardLink", "<init>", "(Ljava/lang/String;Lge/x7;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lge/x7;", "()Lge/x7;", "checkout_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: de.n$h, reason: from toString */
    public static final /* data */ class SignIn {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final EgdsStandardLink egdsStandardLink;

        public SignIn(@NotNull String __typename, @NotNull EgdsStandardLink egdsStandardLink) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(egdsStandardLink, "egdsStandardLink");
            this.__typename = __typename;
            this.egdsStandardLink = egdsStandardLink;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final EgdsStandardLink getEgdsStandardLink() {
            return this.egdsStandardLink;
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
            if (!(other instanceof SignIn)) {
                return false;
            }
            SignIn signIn = (SignIn) other;
            return Intrinsics.m123810e(this.__typename, signIn.__typename) && Intrinsics.m123810e(this.egdsStandardLink, signIn.egdsStandardLink);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.egdsStandardLink.hashCode();
        }

        @NotNull
        public String toString() {
            return "SignIn(__typename=" + this.__typename + ", egdsStandardLink=" + this.egdsStandardLink + ")";
        }
    }

    /* compiled from: CouponRedemptionView.kt */
    @Metadata(m122959d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\u0007\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\bR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0011\u001a\u0004\b\u0010\u0010\b¨\u0006\u0013"}, m122960d2 = {"Lde/n$i;", "", "", "tabId", PillElement.JSON_PROPERTY_LABEL, "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "checkout_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: de.n$i, reason: from toString */
    public static final /* data */ class Tab {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String tabId;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final String label;

        public Tab(@NotNull String tabId, @NotNull String label) {
            Intrinsics.checkNotNullParameter(tabId, "tabId");
            Intrinsics.checkNotNullParameter(label, "label");
            this.tabId = tabId;
            this.label = label;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final String getLabel() {
            return this.label;
        }

        @NotNull
        /* renamed from: b, reason: from getter */
        public final String getTabId() {
            return this.tabId;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Tab)) {
                return false;
            }
            Tab tab = (Tab) other;
            return Intrinsics.m123810e(this.tabId, tab.tabId) && Intrinsics.m123810e(this.label, tab.label);
        }

        public int hashCode() {
            return (this.tabId.hashCode() * 31) + this.label.hashCode();
        }

        @NotNull
        public String toString() {
            return "Tab(tabId=" + this.tabId + ", label=" + this.label + ")";
        }
    }

    /* compiled from: CouponRedemptionView.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lde/n$j;", "", "", "__typename", "Lge/m2;", "egdsDialogToolbar", "<init>", "(Ljava/lang/String;Lge/m2;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lge/m2;", "()Lge/m2;", "checkout_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: de.n$j, reason: from toString */
    public static final /* data */ class Toolbar {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final EgdsDialogToolbar egdsDialogToolbar;

        public Toolbar(@NotNull String __typename, @NotNull EgdsDialogToolbar egdsDialogToolbar) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(egdsDialogToolbar, "egdsDialogToolbar");
            this.__typename = __typename;
            this.egdsDialogToolbar = egdsDialogToolbar;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final EgdsDialogToolbar getEgdsDialogToolbar() {
            return this.egdsDialogToolbar;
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
            if (!(other instanceof Toolbar)) {
                return false;
            }
            Toolbar toolbar = (Toolbar) other;
            return Intrinsics.m123810e(this.__typename, toolbar.__typename) && Intrinsics.m123810e(this.egdsDialogToolbar, toolbar.egdsDialogToolbar);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.egdsDialogToolbar.hashCode();
        }

        @NotNull
        public String toString() {
            return "Toolbar(__typename=" + this.__typename + ", egdsDialogToolbar=" + this.egdsDialogToolbar + ")";
        }
    }

    public CouponRedemptionView(@NotNull Toolbar toolbar, @NotNull CouponEntryTypeSelection couponEntryTypeSelection, AccountCoupons accountCoupons, @NotNull CodeEntry codeEntry) {
        Intrinsics.checkNotNullParameter(toolbar, "toolbar");
        Intrinsics.checkNotNullParameter(couponEntryTypeSelection, "couponEntryTypeSelection");
        Intrinsics.checkNotNullParameter(codeEntry, "codeEntry");
        this.toolbar = toolbar;
        this.couponEntryTypeSelection = couponEntryTypeSelection;
        this.accountCoupons = accountCoupons;
        this.codeEntry = codeEntry;
    }

    /* renamed from: a, reason: from getter */
    public final AccountCoupons getAccountCoupons() {
        return this.accountCoupons;
    }

    @NotNull
    /* renamed from: b, reason: from getter */
    public final CodeEntry getCodeEntry() {
        return this.codeEntry;
    }

    @NotNull
    /* renamed from: c, reason: from getter */
    public final CouponEntryTypeSelection getCouponEntryTypeSelection() {
        return this.couponEntryTypeSelection;
    }

    @NotNull
    /* renamed from: d, reason: from getter */
    public final Toolbar getToolbar() {
        return this.toolbar;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CouponRedemptionView)) {
            return false;
        }
        CouponRedemptionView couponRedemptionView = (CouponRedemptionView) other;
        return Intrinsics.m123810e(this.toolbar, couponRedemptionView.toolbar) && Intrinsics.m123810e(this.couponEntryTypeSelection, couponRedemptionView.couponEntryTypeSelection) && Intrinsics.m123810e(this.accountCoupons, couponRedemptionView.accountCoupons) && Intrinsics.m123810e(this.codeEntry, couponRedemptionView.codeEntry);
    }

    public int hashCode() {
        int iHashCode = ((this.toolbar.hashCode() * 31) + this.couponEntryTypeSelection.hashCode()) * 31;
        AccountCoupons accountCoupons = this.accountCoupons;
        return ((iHashCode + (accountCoupons == null ? 0 : accountCoupons.hashCode())) * 31) + this.codeEntry.hashCode();
    }

    @NotNull
    public String toString() {
        return "CouponRedemptionView(toolbar=" + this.toolbar + ", couponEntryTypeSelection=" + this.couponEntryTypeSelection + ", accountCoupons=" + this.accountCoupons + ", codeEntry=" + this.codeEntry + ")";
    }
}
