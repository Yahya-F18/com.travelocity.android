package com.expedia.android.egdirections;

import com.expedia.android.maps.BuildConfig;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: NavigationResponse.kt */
@Metadata(m122959d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b1\u0018\u00002\u00020\u0001:\u0002\u0004\u0005B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0002\u0006\u0007¨\u0006\b"}, m122960d2 = {"Lcom/expedia/android/egdirections/NavigationResponse;", "", "<init>", "()V", "Success", "Error", "Lcom/expedia/android/egdirections/NavigationResponse$Error;", "Lcom/expedia/android/egdirections/NavigationResponse$Success;", BuildConfig.LIBRARY_PACKAGE_NAME}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes3.dex */
public abstract class NavigationResponse {
    public static final int $stable = 0;

    /* compiled from: NavigationResponse.kt */
    @Metadata(m122959d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\b"}, m122960d2 = {"Lcom/expedia/android/egdirections/NavigationResponse$Error;", "Lcom/expedia/android/egdirections/NavigationResponse;", "throwable", "", "<init>", "(Ljava/lang/Throwable;)V", "getThrowable", "()Ljava/lang/Throwable;", BuildConfig.LIBRARY_PACKAGE_NAME}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final class Error extends NavigationResponse {
        public static final int $stable = 8;

        @NotNull
        private final Throwable throwable;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Error(@NotNull Throwable throwable) {
            super(null);
            Intrinsics.checkNotNullParameter(throwable, "throwable");
            this.throwable = throwable;
        }

        @NotNull
        public final Throwable getThrowable() {
            return this.throwable;
        }
    }

    /* compiled from: NavigationResponse.kt */
    @Metadata(m122959d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\b"}, m122960d2 = {"Lcom/expedia/android/egdirections/NavigationResponse$Success;", "Lcom/expedia/android/egdirections/NavigationResponse;", "navigationRoute", "Lcom/expedia/android/egdirections/NavigationRoute;", "<init>", "(Lcom/expedia/android/egdirections/NavigationRoute;)V", "getNavigationRoute", "()Lcom/expedia/android/egdirections/NavigationRoute;", BuildConfig.LIBRARY_PACKAGE_NAME}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final class Success extends NavigationResponse {
        public static final int $stable = 8;

        @NotNull
        private final NavigationRoute navigationRoute;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Success(@NotNull NavigationRoute navigationRoute) {
            super(null);
            Intrinsics.checkNotNullParameter(navigationRoute, "navigationRoute");
            this.navigationRoute = navigationRoute;
        }

        @NotNull
        public final NavigationRoute getNavigationRoute() {
            return this.navigationRoute;
        }
    }

    public /* synthetic */ NavigationResponse(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    private NavigationResponse() {
    }
}
