package re;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import ma.InterfaceC46486m0;
import org.jetbrains.annotations.NotNull;
import p479oj.EGDSLoyaltyBadgeFragment;

/* compiled from: OneKeyUniversalOnboardingContextualScreenFragment.kt */
@Metadata(m122959d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b \b\u0087\b\u0018\u00002\u00020\u0001:\b#'+!%)-0Ba\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\u000e\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0004\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\n\u001a\u0004\u0018\u00010\t\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u000b\u0012\u0006\u0010\u000e\u001a\u00020\r\u0012\b\u0010\u0010\u001a\u0004\u0018\u00010\u000f\u0012\u0006\u0010\u0012\u001a\u00020\u0011\u0012\u0006\u0010\u0014\u001a\u00020\u0013¢\u0006\u0004\b\u0015\u0010\u0016J\u0010\u0010\u0017\u001a\u00020\u0013HÖ\u0001¢\u0006\u0004\b\u0017\u0010\u0018J\u0010\u0010\u001a\u001a\u00020\u0019HÖ\u0001¢\u0006\u0004\b\u001a\u0010\u001bJ\u001a\u0010\u001f\u001a\u00020\u001e2\b\u0010\u001d\u001a\u0004\u0018\u00010\u001cHÖ\u0003¢\u0006\u0004\b\u001f\u0010 R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b!\u0010\"\u001a\u0004\b#\u0010$R\u001f\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b%\u0010&\u001a\u0004\b'\u0010(R\u0019\u0010\b\u001a\u0004\u0018\u00010\u00078\u0006¢\u0006\f\n\u0004\b)\u0010*\u001a\u0004\b+\u0010,R\u0019\u0010\n\u001a\u0004\u0018\u00010\t8\u0006¢\u0006\f\n\u0004\b-\u0010.\u001a\u0004\b!\u0010/R\u0019\u0010\f\u001a\u0004\u0018\u00010\u000b8\u0006¢\u0006\f\n\u0004\b0\u00101\u001a\u0004\b%\u00102R\u0017\u0010\u000e\u001a\u00020\r8\u0006¢\u0006\f\n\u0004\b3\u00104\u001a\u0004\b)\u00105R\u0019\u0010\u0010\u001a\u0004\u0018\u00010\u000f8\u0006¢\u0006\f\n\u0004\b6\u00107\u001a\u0004\b-\u00108R\u0017\u0010\u0012\u001a\u00020\u00118\u0006¢\u0006\f\n\u0004\b9\u0010:\u001a\u0004\b0\u0010;R\u0017\u0010\u0014\u001a\u00020\u00138\u0006¢\u0006\f\n\u0004\b<\u0010=\u001a\u0004\b3\u0010\u0018¨\u0006>"}, m122960d2 = {"Lre/p60;", "Lma/m0;", "Lre/p60$a;", "balanceSection", "", "Lre/p60$b;", "benefits", "Lre/p60$c;", "brandAssets", "Lre/p60$d;", "dismissButton", "Lre/p60$e;", "oneKeyCashInfoSection", "Lre/p60$f;", "primaryButton", "Lre/p60$g;", "primaryLink", "Lre/p60$h;", "tierBadge", "", "title", "<init>", "(Lre/p60$a;Ljava/util/List;Lre/p60$c;Lre/p60$d;Lre/p60$e;Lre/p60$f;Lre/p60$g;Lre/p60$h;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "d", "Lre/p60$a;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Lre/p60$a;", "e", "Ljava/util/List;", "b", "()Ljava/util/List;", PhoneLaunchActivity.TAG, "Lre/p60$c;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()Lre/p60$c;", "g", "Lre/p60$d;", "()Lre/p60$d;", "h", "Lre/p60$e;", "()Lre/p60$e;", "i", "Lre/p60$f;", "()Lre/p60$f;", "j", "Lre/p60$g;", "()Lre/p60$g;", "k", "Lre/p60$h;", "()Lre/p60$h;", "l", "Ljava/lang/String;", "loyalty_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: re.p60, reason: from toString */
/* loaded from: classes13.dex */
public final /* data */ class OneKeyUniversalOnboardingContextualScreenFragment implements InterfaceC46486m0 {

    /* renamed from: m */
    public static final int f259126m = 8;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    public final BalanceSection balanceSection;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    public final List<Benefit> benefits;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    public final BrandAssets brandAssets;

    /* renamed from: g, reason: from kotlin metadata and from toString */
    public final DismissButton dismissButton;

    /* renamed from: h, reason: from kotlin metadata and from toString */
    public final OneKeyCashInfoSection oneKeyCashInfoSection;

    /* renamed from: i, reason: from kotlin metadata and from toString */
    @NotNull
    public final PrimaryButton primaryButton;

    /* renamed from: j, reason: from kotlin metadata and from toString */
    public final PrimaryLink primaryLink;

    /* renamed from: k, reason: from kotlin metadata and from toString */
    @NotNull
    public final TierBadge tierBadge;

    /* renamed from: l, reason: from kotlin metadata and from toString */
    @NotNull
    public final String title;

    /* compiled from: OneKeyUniversalOnboardingContextualScreenFragment.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lre/p60$a;", "", "", "__typename", "Lre/r50;", "oneKeyUniversalContextualOnboardingBalanceFragment", "<init>", "(Ljava/lang/String;Lre/r50;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lre/r50;", "()Lre/r50;", "loyalty_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: re.p60$a, reason: from toString */
    public static final /* data */ class BalanceSection {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final OneKeyUniversalContextualOnboardingBalanceFragment oneKeyUniversalContextualOnboardingBalanceFragment;

        public BalanceSection(@NotNull String __typename, @NotNull OneKeyUniversalContextualOnboardingBalanceFragment oneKeyUniversalContextualOnboardingBalanceFragment) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(oneKeyUniversalContextualOnboardingBalanceFragment, "oneKeyUniversalContextualOnboardingBalanceFragment");
            this.__typename = __typename;
            this.oneKeyUniversalContextualOnboardingBalanceFragment = oneKeyUniversalContextualOnboardingBalanceFragment;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final OneKeyUniversalContextualOnboardingBalanceFragment getOneKeyUniversalContextualOnboardingBalanceFragment() {
            return this.oneKeyUniversalContextualOnboardingBalanceFragment;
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
            if (!(other instanceof BalanceSection)) {
                return false;
            }
            BalanceSection balanceSection = (BalanceSection) other;
            return Intrinsics.m123810e(this.__typename, balanceSection.__typename) && Intrinsics.m123810e(this.oneKeyUniversalContextualOnboardingBalanceFragment, balanceSection.oneKeyUniversalContextualOnboardingBalanceFragment);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.oneKeyUniversalContextualOnboardingBalanceFragment.hashCode();
        }

        @NotNull
        public String toString() {
            return "BalanceSection(__typename=" + this.__typename + ", oneKeyUniversalContextualOnboardingBalanceFragment=" + this.oneKeyUniversalContextualOnboardingBalanceFragment + ")";
        }
    }

    /* compiled from: OneKeyUniversalOnboardingContextualScreenFragment.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lre/p60$b;", "", "", "__typename", "Lre/t50;", "oneKeyUniversalContextualOnboardingBenefitFragment", "<init>", "(Ljava/lang/String;Lre/t50;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lre/t50;", "()Lre/t50;", "loyalty_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: re.p60$b, reason: from toString */
    public static final /* data */ class Benefit {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final OneKeyUniversalContextualOnboardingBenefitFragment oneKeyUniversalContextualOnboardingBenefitFragment;

        public Benefit(@NotNull String __typename, @NotNull OneKeyUniversalContextualOnboardingBenefitFragment oneKeyUniversalContextualOnboardingBenefitFragment) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(oneKeyUniversalContextualOnboardingBenefitFragment, "oneKeyUniversalContextualOnboardingBenefitFragment");
            this.__typename = __typename;
            this.oneKeyUniversalContextualOnboardingBenefitFragment = oneKeyUniversalContextualOnboardingBenefitFragment;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final OneKeyUniversalContextualOnboardingBenefitFragment getOneKeyUniversalContextualOnboardingBenefitFragment() {
            return this.oneKeyUniversalContextualOnboardingBenefitFragment;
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
            if (!(other instanceof Benefit)) {
                return false;
            }
            Benefit benefit = (Benefit) other;
            return Intrinsics.m123810e(this.__typename, benefit.__typename) && Intrinsics.m123810e(this.oneKeyUniversalContextualOnboardingBenefitFragment, benefit.oneKeyUniversalContextualOnboardingBenefitFragment);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.oneKeyUniversalContextualOnboardingBenefitFragment.hashCode();
        }

        @NotNull
        public String toString() {
            return "Benefit(__typename=" + this.__typename + ", oneKeyUniversalContextualOnboardingBenefitFragment=" + this.oneKeyUniversalContextualOnboardingBenefitFragment + ")";
        }
    }

    /* compiled from: OneKeyUniversalOnboardingContextualScreenFragment.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lre/p60$c;", "", "", "__typename", "Lre/x50;", "oneKeyUniversalOnboardingBrandAssetCollectionFragment", "<init>", "(Ljava/lang/String;Lre/x50;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lre/x50;", "()Lre/x50;", "loyalty_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: re.p60$c, reason: from toString */
    public static final /* data */ class BrandAssets {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final OneKeyUniversalOnboardingBrandAssetCollectionFragment oneKeyUniversalOnboardingBrandAssetCollectionFragment;

        public BrandAssets(@NotNull String __typename, @NotNull OneKeyUniversalOnboardingBrandAssetCollectionFragment oneKeyUniversalOnboardingBrandAssetCollectionFragment) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(oneKeyUniversalOnboardingBrandAssetCollectionFragment, "oneKeyUniversalOnboardingBrandAssetCollectionFragment");
            this.__typename = __typename;
            this.oneKeyUniversalOnboardingBrandAssetCollectionFragment = oneKeyUniversalOnboardingBrandAssetCollectionFragment;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final OneKeyUniversalOnboardingBrandAssetCollectionFragment getOneKeyUniversalOnboardingBrandAssetCollectionFragment() {
            return this.oneKeyUniversalOnboardingBrandAssetCollectionFragment;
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
            if (!(other instanceof BrandAssets)) {
                return false;
            }
            BrandAssets brandAssets = (BrandAssets) other;
            return Intrinsics.m123810e(this.__typename, brandAssets.__typename) && Intrinsics.m123810e(this.oneKeyUniversalOnboardingBrandAssetCollectionFragment, brandAssets.oneKeyUniversalOnboardingBrandAssetCollectionFragment);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.oneKeyUniversalOnboardingBrandAssetCollectionFragment.hashCode();
        }

        @NotNull
        public String toString() {
            return "BrandAssets(__typename=" + this.__typename + ", oneKeyUniversalOnboardingBrandAssetCollectionFragment=" + this.oneKeyUniversalOnboardingBrandAssetCollectionFragment + ")";
        }
    }

    /* compiled from: OneKeyUniversalOnboardingContextualScreenFragment.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lre/p60$d;", "", "", "__typename", "Lre/f60;", "oneKeyUniversalOnboardingButton", "<init>", "(Ljava/lang/String;Lre/f60;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lre/f60;", "()Lre/f60;", "loyalty_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: re.p60$d, reason: from toString */
    public static final /* data */ class DismissButton {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final OneKeyUniversalOnboardingButton oneKeyUniversalOnboardingButton;

        public DismissButton(@NotNull String __typename, @NotNull OneKeyUniversalOnboardingButton oneKeyUniversalOnboardingButton) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(oneKeyUniversalOnboardingButton, "oneKeyUniversalOnboardingButton");
            this.__typename = __typename;
            this.oneKeyUniversalOnboardingButton = oneKeyUniversalOnboardingButton;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final OneKeyUniversalOnboardingButton getOneKeyUniversalOnboardingButton() {
            return this.oneKeyUniversalOnboardingButton;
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
            if (!(other instanceof DismissButton)) {
                return false;
            }
            DismissButton dismissButton = (DismissButton) other;
            return Intrinsics.m123810e(this.__typename, dismissButton.__typename) && Intrinsics.m123810e(this.oneKeyUniversalOnboardingButton, dismissButton.oneKeyUniversalOnboardingButton);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.oneKeyUniversalOnboardingButton.hashCode();
        }

        @NotNull
        public String toString() {
            return "DismissButton(__typename=" + this.__typename + ", oneKeyUniversalOnboardingButton=" + this.oneKeyUniversalOnboardingButton + ")";
        }
    }

    /* compiled from: OneKeyUniversalOnboardingContextualScreenFragment.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lre/p60$e;", "", "", "__typename", "Lre/z60;", "oneKeyUniversalOnboardingInfoSectionFragment", "<init>", "(Ljava/lang/String;Lre/z60;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lre/z60;", "()Lre/z60;", "loyalty_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: re.p60$e, reason: from toString */
    public static final /* data */ class OneKeyCashInfoSection {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final OneKeyUniversalOnboardingInfoSectionFragment oneKeyUniversalOnboardingInfoSectionFragment;

        public OneKeyCashInfoSection(@NotNull String __typename, @NotNull OneKeyUniversalOnboardingInfoSectionFragment oneKeyUniversalOnboardingInfoSectionFragment) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(oneKeyUniversalOnboardingInfoSectionFragment, "oneKeyUniversalOnboardingInfoSectionFragment");
            this.__typename = __typename;
            this.oneKeyUniversalOnboardingInfoSectionFragment = oneKeyUniversalOnboardingInfoSectionFragment;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final OneKeyUniversalOnboardingInfoSectionFragment getOneKeyUniversalOnboardingInfoSectionFragment() {
            return this.oneKeyUniversalOnboardingInfoSectionFragment;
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
            if (!(other instanceof OneKeyCashInfoSection)) {
                return false;
            }
            OneKeyCashInfoSection oneKeyCashInfoSection = (OneKeyCashInfoSection) other;
            return Intrinsics.m123810e(this.__typename, oneKeyCashInfoSection.__typename) && Intrinsics.m123810e(this.oneKeyUniversalOnboardingInfoSectionFragment, oneKeyCashInfoSection.oneKeyUniversalOnboardingInfoSectionFragment);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.oneKeyUniversalOnboardingInfoSectionFragment.hashCode();
        }

        @NotNull
        public String toString() {
            return "OneKeyCashInfoSection(__typename=" + this.__typename + ", oneKeyUniversalOnboardingInfoSectionFragment=" + this.oneKeyUniversalOnboardingInfoSectionFragment + ")";
        }
    }

    /* compiled from: OneKeyUniversalOnboardingContextualScreenFragment.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lre/p60$f;", "", "", "__typename", "Lre/f60;", "oneKeyUniversalOnboardingButton", "<init>", "(Ljava/lang/String;Lre/f60;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lre/f60;", "()Lre/f60;", "loyalty_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: re.p60$f, reason: from toString */
    public static final /* data */ class PrimaryButton {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final OneKeyUniversalOnboardingButton oneKeyUniversalOnboardingButton;

        public PrimaryButton(@NotNull String __typename, @NotNull OneKeyUniversalOnboardingButton oneKeyUniversalOnboardingButton) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(oneKeyUniversalOnboardingButton, "oneKeyUniversalOnboardingButton");
            this.__typename = __typename;
            this.oneKeyUniversalOnboardingButton = oneKeyUniversalOnboardingButton;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final OneKeyUniversalOnboardingButton getOneKeyUniversalOnboardingButton() {
            return this.oneKeyUniversalOnboardingButton;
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
            if (!(other instanceof PrimaryButton)) {
                return false;
            }
            PrimaryButton primaryButton = (PrimaryButton) other;
            return Intrinsics.m123810e(this.__typename, primaryButton.__typename) && Intrinsics.m123810e(this.oneKeyUniversalOnboardingButton, primaryButton.oneKeyUniversalOnboardingButton);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.oneKeyUniversalOnboardingButton.hashCode();
        }

        @NotNull
        public String toString() {
            return "PrimaryButton(__typename=" + this.__typename + ", oneKeyUniversalOnboardingButton=" + this.oneKeyUniversalOnboardingButton + ")";
        }
    }

    /* compiled from: OneKeyUniversalOnboardingContextualScreenFragment.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lre/p60$g;", "", "", "__typename", "Lre/f70;", "oneKeyUniversalOnboardingLinkFragment", "<init>", "(Ljava/lang/String;Lre/f70;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lre/f70;", "()Lre/f70;", "loyalty_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: re.p60$g, reason: from toString */
    public static final /* data */ class PrimaryLink {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final OneKeyUniversalOnboardingLinkFragment oneKeyUniversalOnboardingLinkFragment;

        public PrimaryLink(@NotNull String __typename, @NotNull OneKeyUniversalOnboardingLinkFragment oneKeyUniversalOnboardingLinkFragment) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(oneKeyUniversalOnboardingLinkFragment, "oneKeyUniversalOnboardingLinkFragment");
            this.__typename = __typename;
            this.oneKeyUniversalOnboardingLinkFragment = oneKeyUniversalOnboardingLinkFragment;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final OneKeyUniversalOnboardingLinkFragment getOneKeyUniversalOnboardingLinkFragment() {
            return this.oneKeyUniversalOnboardingLinkFragment;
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
            if (!(other instanceof PrimaryLink)) {
                return false;
            }
            PrimaryLink primaryLink = (PrimaryLink) other;
            return Intrinsics.m123810e(this.__typename, primaryLink.__typename) && Intrinsics.m123810e(this.oneKeyUniversalOnboardingLinkFragment, primaryLink.oneKeyUniversalOnboardingLinkFragment);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.oneKeyUniversalOnboardingLinkFragment.hashCode();
        }

        @NotNull
        public String toString() {
            return "PrimaryLink(__typename=" + this.__typename + ", oneKeyUniversalOnboardingLinkFragment=" + this.oneKeyUniversalOnboardingLinkFragment + ")";
        }
    }

    /* compiled from: OneKeyUniversalOnboardingContextualScreenFragment.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lre/p60$h;", "", "", "__typename", "Loj/e;", "eGDSLoyaltyBadgeFragment", "<init>", "(Ljava/lang/String;Loj/e;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Loj/e;", "()Loj/e;", "loyalty_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: re.p60$h, reason: from toString */
    public static final /* data */ class TierBadge {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final EGDSLoyaltyBadgeFragment eGDSLoyaltyBadgeFragment;

        public TierBadge(@NotNull String __typename, @NotNull EGDSLoyaltyBadgeFragment eGDSLoyaltyBadgeFragment) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(eGDSLoyaltyBadgeFragment, "eGDSLoyaltyBadgeFragment");
            this.__typename = __typename;
            this.eGDSLoyaltyBadgeFragment = eGDSLoyaltyBadgeFragment;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final EGDSLoyaltyBadgeFragment getEGDSLoyaltyBadgeFragment() {
            return this.eGDSLoyaltyBadgeFragment;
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
            if (!(other instanceof TierBadge)) {
                return false;
            }
            TierBadge tierBadge = (TierBadge) other;
            return Intrinsics.m123810e(this.__typename, tierBadge.__typename) && Intrinsics.m123810e(this.eGDSLoyaltyBadgeFragment, tierBadge.eGDSLoyaltyBadgeFragment);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.eGDSLoyaltyBadgeFragment.hashCode();
        }

        @NotNull
        public String toString() {
            return "TierBadge(__typename=" + this.__typename + ", eGDSLoyaltyBadgeFragment=" + this.eGDSLoyaltyBadgeFragment + ")";
        }
    }

    public OneKeyUniversalOnboardingContextualScreenFragment(BalanceSection balanceSection, List<Benefit> list, BrandAssets brandAssets, DismissButton dismissButton, OneKeyCashInfoSection oneKeyCashInfoSection, @NotNull PrimaryButton primaryButton, PrimaryLink primaryLink, @NotNull TierBadge tierBadge, @NotNull String title) {
        Intrinsics.checkNotNullParameter(primaryButton, "primaryButton");
        Intrinsics.checkNotNullParameter(tierBadge, "tierBadge");
        Intrinsics.checkNotNullParameter(title, "title");
        this.balanceSection = balanceSection;
        this.benefits = list;
        this.brandAssets = brandAssets;
        this.dismissButton = dismissButton;
        this.oneKeyCashInfoSection = oneKeyCashInfoSection;
        this.primaryButton = primaryButton;
        this.primaryLink = primaryLink;
        this.tierBadge = tierBadge;
        this.title = title;
    }

    /* renamed from: a, reason: from getter */
    public final BalanceSection getBalanceSection() {
        return this.balanceSection;
    }

    /* renamed from: b */
    public final List<Benefit> m202241b() {
        return this.benefits;
    }

    /* renamed from: c, reason: from getter */
    public final BrandAssets getBrandAssets() {
        return this.brandAssets;
    }

    /* renamed from: d, reason: from getter */
    public final DismissButton getDismissButton() {
        return this.dismissButton;
    }

    /* renamed from: e, reason: from getter */
    public final OneKeyCashInfoSection getOneKeyCashInfoSection() {
        return this.oneKeyCashInfoSection;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof OneKeyUniversalOnboardingContextualScreenFragment)) {
            return false;
        }
        OneKeyUniversalOnboardingContextualScreenFragment oneKeyUniversalOnboardingContextualScreenFragment = (OneKeyUniversalOnboardingContextualScreenFragment) other;
        return Intrinsics.m123810e(this.balanceSection, oneKeyUniversalOnboardingContextualScreenFragment.balanceSection) && Intrinsics.m123810e(this.benefits, oneKeyUniversalOnboardingContextualScreenFragment.benefits) && Intrinsics.m123810e(this.brandAssets, oneKeyUniversalOnboardingContextualScreenFragment.brandAssets) && Intrinsics.m123810e(this.dismissButton, oneKeyUniversalOnboardingContextualScreenFragment.dismissButton) && Intrinsics.m123810e(this.oneKeyCashInfoSection, oneKeyUniversalOnboardingContextualScreenFragment.oneKeyCashInfoSection) && Intrinsics.m123810e(this.primaryButton, oneKeyUniversalOnboardingContextualScreenFragment.primaryButton) && Intrinsics.m123810e(this.primaryLink, oneKeyUniversalOnboardingContextualScreenFragment.primaryLink) && Intrinsics.m123810e(this.tierBadge, oneKeyUniversalOnboardingContextualScreenFragment.tierBadge) && Intrinsics.m123810e(this.title, oneKeyUniversalOnboardingContextualScreenFragment.title);
    }

    @NotNull
    /* renamed from: f, reason: from getter */
    public final PrimaryButton getPrimaryButton() {
        return this.primaryButton;
    }

    /* renamed from: g, reason: from getter */
    public final PrimaryLink getPrimaryLink() {
        return this.primaryLink;
    }

    @NotNull
    /* renamed from: h, reason: from getter */
    public final TierBadge getTierBadge() {
        return this.tierBadge;
    }

    public int hashCode() {
        BalanceSection balanceSection = this.balanceSection;
        int iHashCode = (balanceSection == null ? 0 : balanceSection.hashCode()) * 31;
        List<Benefit> list = this.benefits;
        int iHashCode2 = (iHashCode + (list == null ? 0 : list.hashCode())) * 31;
        BrandAssets brandAssets = this.brandAssets;
        int iHashCode3 = (iHashCode2 + (brandAssets == null ? 0 : brandAssets.hashCode())) * 31;
        DismissButton dismissButton = this.dismissButton;
        int iHashCode4 = (iHashCode3 + (dismissButton == null ? 0 : dismissButton.hashCode())) * 31;
        OneKeyCashInfoSection oneKeyCashInfoSection = this.oneKeyCashInfoSection;
        int iHashCode5 = (((iHashCode4 + (oneKeyCashInfoSection == null ? 0 : oneKeyCashInfoSection.hashCode())) * 31) + this.primaryButton.hashCode()) * 31;
        PrimaryLink primaryLink = this.primaryLink;
        return ((((iHashCode5 + (primaryLink != null ? primaryLink.hashCode() : 0)) * 31) + this.tierBadge.hashCode()) * 31) + this.title.hashCode();
    }

    @NotNull
    /* renamed from: i, reason: from getter */
    public final String getTitle() {
        return this.title;
    }

    @NotNull
    public String toString() {
        return "OneKeyUniversalOnboardingContextualScreenFragment(balanceSection=" + this.balanceSection + ", benefits=" + this.benefits + ", brandAssets=" + this.brandAssets + ", dismissButton=" + this.dismissButton + ", oneKeyCashInfoSection=" + this.oneKeyCashInfoSection + ", primaryButton=" + this.primaryButton + ", primaryLink=" + this.primaryLink + ", tierBadge=" + this.tierBadge + ", title=" + this.title + ")";
    }
}
