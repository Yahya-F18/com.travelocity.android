package com.expedia.packages.udpContainer.viewmodel;

import com.expedia.packages.shared.data.ShoppingPathPrimers;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: PackageUDPPrimersState.kt */
@Metadata(m122959d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\u0003\u0004\u0005\u0006B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0003\u0007\b\t¨\u0006\n"}, m122960d2 = {"Lcom/expedia/packages/udpContainer/viewmodel/PackageUDPPrimersState;", "", "<init>", "()V", "Loading", "Success", "Error", "Lcom/expedia/packages/udpContainer/viewmodel/PackageUDPPrimersState$Error;", "Lcom/expedia/packages/udpContainer/viewmodel/PackageUDPPrimersState$Loading;", "Lcom/expedia/packages/udpContainer/viewmodel/PackageUDPPrimersState$Success;", "packages_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes6.dex */
public abstract class PackageUDPPrimersState {
    public static final int $stable = 0;

    /* compiled from: PackageUDPPrimersState.kt */
    @Metadata(m122959d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0003J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0012"}, m122960d2 = {"Lcom/expedia/packages/udpContainer/viewmodel/PackageUDPPrimersState$Error;", "Lcom/expedia/packages/udpContainer/viewmodel/PackageUDPPrimersState;", "throwable", "", "<init>", "(Ljava/lang/Throwable;)V", "getThrowable", "()Ljava/lang/Throwable;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "packages_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final /* data */ class Error extends PackageUDPPrimersState {
        public static final int $stable = 8;

        @NotNull
        private final Throwable throwable;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Error(@NotNull Throwable throwable) {
            super(null);
            Intrinsics.checkNotNullParameter(throwable, "throwable");
            this.throwable = throwable;
        }

        public static /* synthetic */ Error copy$default(Error error, Throwable th4, int i14, Object obj) {
            if ((i14 & 1) != 0) {
                th4 = error.throwable;
            }
            return error.copy(th4);
        }

        @NotNull
        /* renamed from: component1, reason: from getter */
        public final Throwable getThrowable() {
            return this.throwable;
        }

        @NotNull
        public final Error copy(@NotNull Throwable throwable) {
            Intrinsics.checkNotNullParameter(throwable, "throwable");
            return new Error(throwable);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Error) && Intrinsics.m123810e(this.throwable, ((Error) other).throwable);
        }

        @NotNull
        public final Throwable getThrowable() {
            return this.throwable;
        }

        public int hashCode() {
            return this.throwable.hashCode();
        }

        @NotNull
        public String toString() {
            return "Error(throwable=" + this.throwable + ")";
        }
    }

    /* compiled from: PackageUDPPrimersState.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, m122960d2 = {"Lcom/expedia/packages/udpContainer/viewmodel/PackageUDPPrimersState$Loading;", "Lcom/expedia/packages/udpContainer/viewmodel/PackageUDPPrimersState;", "<init>", "()V", "packages_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final class Loading extends PackageUDPPrimersState {
        public static final int $stable = 0;

        @NotNull
        public static final Loading INSTANCE = new Loading();

        private Loading() {
            super(null);
        }
    }

    /* compiled from: PackageUDPPrimersState.kt */
    @Metadata(m122959d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0003J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0012"}, m122960d2 = {"Lcom/expedia/packages/udpContainer/viewmodel/PackageUDPPrimersState$Success;", "Lcom/expedia/packages/udpContainer/viewmodel/PackageUDPPrimersState;", "primers", "Lcom/expedia/packages/shared/data/ShoppingPathPrimers;", "<init>", "(Lcom/expedia/packages/shared/data/ShoppingPathPrimers;)V", "getPrimers", "()Lcom/expedia/packages/shared/data/ShoppingPathPrimers;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "packages_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final /* data */ class Success extends PackageUDPPrimersState {
        public static final int $stable = 8;

        @NotNull
        private final ShoppingPathPrimers primers;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Success(@NotNull ShoppingPathPrimers primers) {
            super(null);
            Intrinsics.checkNotNullParameter(primers, "primers");
            this.primers = primers;
        }

        public static /* synthetic */ Success copy$default(Success success, ShoppingPathPrimers shoppingPathPrimers, int i14, Object obj) {
            if ((i14 & 1) != 0) {
                shoppingPathPrimers = success.primers;
            }
            return success.copy(shoppingPathPrimers);
        }

        @NotNull
        /* renamed from: component1, reason: from getter */
        public final ShoppingPathPrimers getPrimers() {
            return this.primers;
        }

        @NotNull
        public final Success copy(@NotNull ShoppingPathPrimers primers) {
            Intrinsics.checkNotNullParameter(primers, "primers");
            return new Success(primers);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Success) && Intrinsics.m123810e(this.primers, ((Success) other).primers);
        }

        @NotNull
        public final ShoppingPathPrimers getPrimers() {
            return this.primers;
        }

        public int hashCode() {
            return this.primers.hashCode();
        }

        @NotNull
        public String toString() {
            return "Success(primers=" + this.primers + ")";
        }
    }

    public /* synthetic */ PackageUDPPrimersState(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    private PackageUDPPrimersState() {
    }
}
