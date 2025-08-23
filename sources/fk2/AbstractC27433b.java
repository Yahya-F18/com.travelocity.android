package fk2;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: OneKeyLoyaltyBannerInteraction.kt */
@Metadata(m122959d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\u0002\u0004\u0005B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0002\u0006\u0007¨\u0006\b"}, m122960d2 = {"Lfk2/b;", "", "<init>", "()V", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "b", "Lfk2/b$a;", "Lfk2/b$b;", "packages_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: fk2.b */
/* loaded from: classes2.dex */
public abstract class AbstractC27433b {

    /* compiled from: OneKeyLoyaltyBannerInteraction.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u001a\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u000bHÖ\u0003¢\u0006\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0010\u0010\u0007¨\u0006\u0012"}, m122960d2 = {"Lfk2/b$a;", "Lfk2/b;", "", "onButtonClickResourceString", "<init>", "(Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "packages_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: fk2.b$a, reason: from toString */
    public static final /* data */ class oneKeyButtonClick extends AbstractC27433b {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String onButtonClickResourceString;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public oneKeyButtonClick(@NotNull String onButtonClickResourceString) {
            super(null);
            Intrinsics.checkNotNullParameter(onButtonClickResourceString, "onButtonClickResourceString");
            this.onButtonClickResourceString = onButtonClickResourceString;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final String getOnButtonClickResourceString() {
            return this.onButtonClickResourceString;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof oneKeyButtonClick) && Intrinsics.m123810e(this.onButtonClickResourceString, ((oneKeyButtonClick) other).onButtonClickResourceString);
        }

        public int hashCode() {
            return this.onButtonClickResourceString.hashCode();
        }

        @NotNull
        public String toString() {
            return "oneKeyButtonClick(onButtonClickResourceString=" + this.onButtonClickResourceString + ")";
        }
    }

    /* compiled from: OneKeyLoyaltyBannerInteraction.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u001a\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u000bHÖ\u0003¢\u0006\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0010\u0010\u0007¨\u0006\u0012"}, m122960d2 = {"Lfk2/b$b;", "Lfk2/b;", "", "onLinkClickResource", "<init>", "(Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "packages_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: fk2.b$b, reason: from toString */
    public static final /* data */ class oneKeyLinkClick extends AbstractC27433b {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String onLinkClickResource;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public oneKeyLinkClick(@NotNull String onLinkClickResource) {
            super(null);
            Intrinsics.checkNotNullParameter(onLinkClickResource, "onLinkClickResource");
            this.onLinkClickResource = onLinkClickResource;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final String getOnLinkClickResource() {
            return this.onLinkClickResource;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof oneKeyLinkClick) && Intrinsics.m123810e(this.onLinkClickResource, ((oneKeyLinkClick) other).onLinkClickResource);
        }

        public int hashCode() {
            return this.onLinkClickResource.hashCode();
        }

        @NotNull
        public String toString() {
            return "oneKeyLinkClick(onLinkClickResource=" + this.onLinkClickResource + ")";
        }
    }

    public /* synthetic */ AbstractC27433b(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    public AbstractC27433b() {
    }
}
