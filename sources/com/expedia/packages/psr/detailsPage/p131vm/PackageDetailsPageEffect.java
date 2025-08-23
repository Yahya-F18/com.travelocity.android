package com.expedia.packages.psr.detailsPage.p131vm;

import com.expedia.bookings.growth.providers.GrowthMobileProviderImpl;
import com.expedia.packages.common.ViewEffect;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: PackageDetailsPageState.kt */
@Metadata(m122959d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\u0002\u0004\u0005B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0002\u0006\u0007¨\u0006\b"}, m122960d2 = {"Lcom/expedia/packages/psr/detailsPage/vm/PackageDetailsPageEffect;", "Lcom/expedia/packages/common/ViewEffect;", "<init>", "()V", "ErrorToast", "GoToSRP", "Lcom/expedia/packages/psr/detailsPage/vm/PackageDetailsPageEffect$ErrorToast;", "Lcom/expedia/packages/psr/detailsPage/vm/PackageDetailsPageEffect$GoToSRP;", "packages_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes6.dex */
public abstract class PackageDetailsPageEffect implements ViewEffect {
    public static final int $stable = 0;

    /* compiled from: PackageDetailsPageState.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0003J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001J\t\u0010\u0010\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0011"}, m122960d2 = {"Lcom/expedia/packages/psr/detailsPage/vm/PackageDetailsPageEffect$ErrorToast;", "Lcom/expedia/packages/psr/detailsPage/vm/PackageDetailsPageEffect;", GrowthMobileProviderImpl.MESSAGE, "", "<init>", "(Ljava/lang/String;)V", "getMessage", "()Ljava/lang/String;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "packages_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final /* data */ class ErrorToast extends PackageDetailsPageEffect {
        public static final int $stable = 0;

        @NotNull
        private final String message;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ErrorToast(@NotNull String message) {
            super(null);
            Intrinsics.checkNotNullParameter(message, "message");
            this.message = message;
        }

        public static /* synthetic */ ErrorToast copy$default(ErrorToast errorToast, String str, int i14, Object obj) {
            if ((i14 & 1) != 0) {
                str = errorToast.message;
            }
            return errorToast.copy(str);
        }

        @NotNull
        /* renamed from: component1, reason: from getter */
        public final String getMessage() {
            return this.message;
        }

        @NotNull
        public final ErrorToast copy(@NotNull String message) {
            Intrinsics.checkNotNullParameter(message, "message");
            return new ErrorToast(message);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof ErrorToast) && Intrinsics.m123810e(this.message, ((ErrorToast) other).message);
        }

        @NotNull
        public final String getMessage() {
            return this.message;
        }

        public int hashCode() {
            return this.message.hashCode();
        }

        @NotNull
        public String toString() {
            return "ErrorToast(message=" + this.message + ")";
        }
    }

    /* compiled from: PackageDetailsPageState.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, m122960d2 = {"Lcom/expedia/packages/psr/detailsPage/vm/PackageDetailsPageEffect$GoToSRP;", "Lcom/expedia/packages/psr/detailsPage/vm/PackageDetailsPageEffect;", "<init>", "()V", "packages_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final class GoToSRP extends PackageDetailsPageEffect {
        public static final int $stable = 0;

        @NotNull
        public static final GoToSRP INSTANCE = new GoToSRP();

        private GoToSRP() {
            super(null);
        }
    }

    public /* synthetic */ PackageDetailsPageEffect(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    private PackageDetailsPageEffect() {
    }
}
