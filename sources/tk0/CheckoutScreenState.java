package tk0;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kk0.CheckoutSessionIdentifier;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: CheckoutScreenState.kt */
@Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0014\b\u0081\b\u0018\u0000 \u001d2\u00020\u0001:\u0001\u0018BE\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0004\u0012\b\b\u0002\u0010\t\u001a\u00020\b\u0012\b\b\u0002\u0010\n\u001a\u00020\u0004¢\u0006\u0004\b\u000b\u0010\fJN\u0010\r\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0006\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u00042\b\b\u0002\u0010\t\u001a\u00020\b2\b\b\u0002\u0010\n\u001a\u00020\u0004HÆ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u0010\u001a\u00020\u000fHÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0013\u001a\u00020\u0012HÖ\u0001¢\u0006\u0004\b\u0013\u0010\u0014J\u001a\u0010\u0016\u001a\u00020\u00042\b\u0010\u0015\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0016\u0010\u0017R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u001bR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\r\u0010\u001c\u001a\u0004\b\u001d\u0010\u001eR\u0017\u0010\u0006\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u001f\u0010\u001c\u001a\u0004\b \u0010\u001eR\u0017\u0010\u0007\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b!\u0010\u001c\u001a\u0004\b\"\u0010\u001eR\u0017\u0010\t\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b\u001a\u0010#\u001a\u0004\b!\u0010$R\u0017\u0010\n\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b%\u0010\u001c\u001a\u0004\b%\u0010\u001e¨\u0006&"}, m122960d2 = {"Ltk0/t;", "", "Lkk0/a;", "moduleIdentifiers", "", "showBookingLoader", "showLoadingSpinner", "showCenterLoadingSpinner", "Ltk0/y;", "errorBannerType", "shouldEnableBookButton", "<init>", "(Lkk0/a;ZZZLtk0/y;Z)V", "b", "(Lkk0/a;ZZZLtk0/y;Z)Ltk0/t;", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lkk0/a;", "e", "()Lkk0/a;", "Z", "g", "()Z", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "i", "d", "h", "Ltk0/y;", "()Ltk0/y;", PhoneLaunchActivity.TAG, "checkout_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: tk0.t, reason: from toString */
/* loaded from: classes17.dex */
public final /* data */ class CheckoutScreenState {

    /* renamed from: g, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* renamed from: h */
    @NotNull
    public static final CheckoutScreenState f294191h = new CheckoutScreenState(null, false, false, false, null, false, 63, null);

    /* renamed from: a, reason: from kotlin metadata and from toString */
    public final CheckoutSessionIdentifier moduleIdentifiers;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    public final boolean showBookingLoader;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    public final boolean showLoadingSpinner;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    public final boolean showCenterLoadingSpinner;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    @NotNull
    public final AbstractC72892y errorBannerType;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    public final boolean shouldEnableBookButton;

    /* compiled from: CheckoutScreenState.kt */
    @Metadata(m122959d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\b¨\u0006\t"}, m122960d2 = {"Ltk0/t$a;", "", "<init>", "()V", "Ltk0/t;", "initialState", "Ltk0/t;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ltk0/t;", "checkout_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: tk0.t$a, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        /* renamed from: a */
        public final CheckoutScreenState m229539a() {
            return CheckoutScreenState.f294191h;
        }

        public Companion() {
        }
    }

    public CheckoutScreenState() {
        this(null, false, false, false, null, false, 63, null);
    }

    /* renamed from: c */
    public static /* synthetic */ CheckoutScreenState m229531c(CheckoutScreenState checkoutScreenState, CheckoutSessionIdentifier checkoutSessionIdentifier, boolean z14, boolean z15, boolean z16, AbstractC72892y abstractC72892y, boolean z17, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            checkoutSessionIdentifier = checkoutScreenState.moduleIdentifiers;
        }
        if ((i14 & 2) != 0) {
            z14 = checkoutScreenState.showBookingLoader;
        }
        if ((i14 & 4) != 0) {
            z15 = checkoutScreenState.showLoadingSpinner;
        }
        if ((i14 & 8) != 0) {
            z16 = checkoutScreenState.showCenterLoadingSpinner;
        }
        if ((i14 & 16) != 0) {
            abstractC72892y = checkoutScreenState.errorBannerType;
        }
        if ((i14 & 32) != 0) {
            z17 = checkoutScreenState.shouldEnableBookButton;
        }
        AbstractC72892y abstractC72892y2 = abstractC72892y;
        boolean z18 = z17;
        return checkoutScreenState.m229532b(checkoutSessionIdentifier, z14, z15, z16, abstractC72892y2, z18);
    }

    @NotNull
    /* renamed from: b */
    public final CheckoutScreenState m229532b(CheckoutSessionIdentifier moduleIdentifiers, boolean showBookingLoader, boolean showLoadingSpinner, boolean showCenterLoadingSpinner, @NotNull AbstractC72892y errorBannerType, boolean shouldEnableBookButton) {
        Intrinsics.checkNotNullParameter(errorBannerType, "errorBannerType");
        return new CheckoutScreenState(moduleIdentifiers, showBookingLoader, showLoadingSpinner, showCenterLoadingSpinner, errorBannerType, shouldEnableBookButton);
    }

    @NotNull
    /* renamed from: d, reason: from getter */
    public final AbstractC72892y getErrorBannerType() {
        return this.errorBannerType;
    }

    /* renamed from: e, reason: from getter */
    public final CheckoutSessionIdentifier getModuleIdentifiers() {
        return this.moduleIdentifiers;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CheckoutScreenState)) {
            return false;
        }
        CheckoutScreenState checkoutScreenState = (CheckoutScreenState) other;
        return Intrinsics.m123810e(this.moduleIdentifiers, checkoutScreenState.moduleIdentifiers) && this.showBookingLoader == checkoutScreenState.showBookingLoader && this.showLoadingSpinner == checkoutScreenState.showLoadingSpinner && this.showCenterLoadingSpinner == checkoutScreenState.showCenterLoadingSpinner && Intrinsics.m123810e(this.errorBannerType, checkoutScreenState.errorBannerType) && this.shouldEnableBookButton == checkoutScreenState.shouldEnableBookButton;
    }

    /* renamed from: f, reason: from getter */
    public final boolean getShouldEnableBookButton() {
        return this.shouldEnableBookButton;
    }

    /* renamed from: g, reason: from getter */
    public final boolean getShowBookingLoader() {
        return this.showBookingLoader;
    }

    /* renamed from: h, reason: from getter */
    public final boolean getShowCenterLoadingSpinner() {
        return this.showCenterLoadingSpinner;
    }

    public int hashCode() {
        CheckoutSessionIdentifier checkoutSessionIdentifier = this.moduleIdentifiers;
        return ((((((((((checkoutSessionIdentifier == null ? 0 : checkoutSessionIdentifier.hashCode()) * 31) + Boolean.hashCode(this.showBookingLoader)) * 31) + Boolean.hashCode(this.showLoadingSpinner)) * 31) + Boolean.hashCode(this.showCenterLoadingSpinner)) * 31) + this.errorBannerType.hashCode()) * 31) + Boolean.hashCode(this.shouldEnableBookButton);
    }

    /* renamed from: i, reason: from getter */
    public final boolean getShowLoadingSpinner() {
        return this.showLoadingSpinner;
    }

    @NotNull
    public String toString() {
        return "CheckoutScreenState(moduleIdentifiers=" + this.moduleIdentifiers + ", showBookingLoader=" + this.showBookingLoader + ", showLoadingSpinner=" + this.showLoadingSpinner + ", showCenterLoadingSpinner=" + this.showCenterLoadingSpinner + ", errorBannerType=" + this.errorBannerType + ", shouldEnableBookButton=" + this.shouldEnableBookButton + ")";
    }

    public CheckoutScreenState(CheckoutSessionIdentifier checkoutSessionIdentifier, boolean z14, boolean z15, boolean z16, @NotNull AbstractC72892y errorBannerType, boolean z17) {
        Intrinsics.checkNotNullParameter(errorBannerType, "errorBannerType");
        this.moduleIdentifiers = checkoutSessionIdentifier;
        this.showBookingLoader = z14;
        this.showLoadingSpinner = z15;
        this.showCenterLoadingSpinner = z16;
        this.errorBannerType = errorBannerType;
        this.shouldEnableBookButton = z17;
    }

    /*  JADX ERROR: NullPointerException in pass: InitCodeVariables
        java.lang.NullPointerException
        */
    public /* synthetic */ CheckoutScreenState(kk0.CheckoutSessionIdentifier r2, boolean r3, boolean r4, boolean r5, tk0.AbstractC72892y r6, boolean r7, int r8, kotlin.jvm.internal.DefaultConstructorMarker r9) {
        /*
            r1 = this;
            r9 = r8 & 1
            if (r9 == 0) goto L5
            r2 = 0
        L5:
            r9 = r8 & 2
            r0 = 0
            if (r9 == 0) goto Lb
            r3 = r0
        Lb:
            r9 = r8 & 4
            if (r9 == 0) goto L10
            r4 = r0
        L10:
            r9 = r8 & 8
            if (r9 == 0) goto L15
            r5 = r0
        L15:
            r9 = r8 & 16
            if (r9 == 0) goto L1b
            tk0.y$c r6 = tk0.AbstractC72892y.c.f294214a
        L1b:
            r8 = r8 & 32
            if (r8 == 0) goto L27
            r9 = r0
            r7 = r5
            r8 = r6
            r5 = r3
            r6 = r4
            r3 = r1
            r4 = r2
            goto L2e
        L27:
            r9 = r7
            r8 = r6
            r6 = r4
            r7 = r5
            r4 = r2
            r5 = r3
            r3 = r1
        L2e:
            r3.<init>(r4, r5, r6, r7, r8, r9)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: tk0.CheckoutScreenState.<init>(kk0.a, boolean, boolean, boolean, tk0.y, boolean, int, kotlin.jvm.internal.DefaultConstructorMarker):void");
    }
}
