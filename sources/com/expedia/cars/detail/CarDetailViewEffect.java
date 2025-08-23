package com.expedia.cars.detail;

import com.expedia.bookings.growth.providers.GrowthMobileProviderImpl;
import com.expedia.cars.common.ViewEffect;
import com.expedia.cars.data.details.Action;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: DetailViewState.kt */
@Metadata(m122959d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\u0003\u0004\u0005\u0006B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0003\u0007\b\t¨\u0006\n"}, m122960d2 = {"Lcom/expedia/cars/detail/CarDetailViewEffect;", "Lcom/expedia/cars/common/ViewEffect;", "<init>", "()V", "Navigate", "OpenWeb", "ExtrasErrorToast", "Lcom/expedia/cars/detail/CarDetailViewEffect$ExtrasErrorToast;", "Lcom/expedia/cars/detail/CarDetailViewEffect$Navigate;", "Lcom/expedia/cars/detail/CarDetailViewEffect$OpenWeb;", "cars_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public abstract class CarDetailViewEffect implements ViewEffect {
    public static final int $stable = 0;

    /* compiled from: DetailViewState.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0003J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001J\t\u0010\u0010\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0011"}, m122960d2 = {"Lcom/expedia/cars/detail/CarDetailViewEffect$ExtrasErrorToast;", "Lcom/expedia/cars/detail/CarDetailViewEffect;", GrowthMobileProviderImpl.MESSAGE, "", "<init>", "(Ljava/lang/String;)V", "getMessage", "()Ljava/lang/String;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "cars_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final /* data */ class ExtrasErrorToast extends CarDetailViewEffect {
        public static final int $stable = 0;

        @NotNull
        private final String message;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ExtrasErrorToast(@NotNull String message) {
            super(null);
            Intrinsics.checkNotNullParameter(message, "message");
            this.message = message;
        }

        public static /* synthetic */ ExtrasErrorToast copy$default(ExtrasErrorToast extrasErrorToast, String str, int i14, Object obj) {
            if ((i14 & 1) != 0) {
                str = extrasErrorToast.message;
            }
            return extrasErrorToast.copy(str);
        }

        @NotNull
        /* renamed from: component1, reason: from getter */
        public final String getMessage() {
            return this.message;
        }

        @NotNull
        public final ExtrasErrorToast copy(@NotNull String message) {
            Intrinsics.checkNotNullParameter(message, "message");
            return new ExtrasErrorToast(message);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof ExtrasErrorToast) && Intrinsics.m123810e(this.message, ((ExtrasErrorToast) other).message);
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
            return "ExtrasErrorToast(message=" + this.message + ")";
        }
    }

    /* compiled from: DetailViewState.kt */
    @Metadata(m122959d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u001b\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\r\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u001f\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0005HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0015HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0016"}, m122960d2 = {"Lcom/expedia/cars/detail/CarDetailViewEffect$Navigate;", "Lcom/expedia/cars/detail/CarDetailViewEffect;", "action", "Lcom/expedia/cars/data/details/Action;", "args", "", "<init>", "(Lcom/expedia/cars/data/details/Action;Ljava/lang/Object;)V", "getAction", "()Lcom/expedia/cars/data/details/Action;", "getArgs", "()Ljava/lang/Object;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "", "cars_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final /* data */ class Navigate extends CarDetailViewEffect {
        public static final int $stable = 0;

        @NotNull
        private final Action action;
        private final Object args;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Navigate(@NotNull Action action, Object obj) {
            super(null);
            Intrinsics.checkNotNullParameter(action, "action");
            this.action = action;
            this.args = obj;
        }

        public static /* synthetic */ Navigate copy$default(Navigate navigate, Action action, Object obj, int i14, Object obj2) {
            if ((i14 & 1) != 0) {
                action = navigate.action;
            }
            if ((i14 & 2) != 0) {
                obj = navigate.args;
            }
            return navigate.copy(action, obj);
        }

        @NotNull
        /* renamed from: component1, reason: from getter */
        public final Action getAction() {
            return this.action;
        }

        /* renamed from: component2, reason: from getter */
        public final Object getArgs() {
            return this.args;
        }

        @NotNull
        public final Navigate copy(@NotNull Action action, Object args) {
            Intrinsics.checkNotNullParameter(action, "action");
            return new Navigate(action, args);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Navigate)) {
                return false;
            }
            Navigate navigate = (Navigate) other;
            return Intrinsics.m123810e(this.action, navigate.action) && Intrinsics.m123810e(this.args, navigate.args);
        }

        @NotNull
        public final Action getAction() {
            return this.action;
        }

        public final Object getArgs() {
            return this.args;
        }

        public int hashCode() {
            int iHashCode = this.action.hashCode() * 31;
            Object obj = this.args;
            return iHashCode + (obj == null ? 0 : obj.hashCode());
        }

        @NotNull
        public String toString() {
            return "Navigate(action=" + this.action + ", args=" + this.args + ")";
        }

        public /* synthetic */ Navigate(Action action, Object obj, int i14, DefaultConstructorMarker defaultConstructorMarker) {
            this(action, (i14 & 2) != 0 ? null : obj);
        }
    }

    /* compiled from: DetailViewState.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000e\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B#\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000f\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0005HÆ\u0003J'\u0010\u0011\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u0012\u001a\u00020\u00052\b\u0010\u0013\u001a\u0004\u0018\u00010\u0014HÖ\u0003J\t\u0010\u0015\u001a\u00020\u0016HÖ\u0001J\t\u0010\u0017\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\f¨\u0006\u0018"}, m122960d2 = {"Lcom/expedia/cars/detail/CarDetailViewEffect$OpenWeb;", "Lcom/expedia/cars/detail/CarDetailViewEffect;", "url", "", "clearStack", "", "hasError", "<init>", "(Ljava/lang/String;ZZ)V", "getUrl", "()Ljava/lang/String;", "getClearStack", "()Z", "getHasError", "component1", "component2", "component3", "copy", "equals", "other", "", "hashCode", "", "toString", "cars_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final /* data */ class OpenWeb extends CarDetailViewEffect {
        public static final int $stable = 0;
        private final boolean clearStack;
        private final boolean hasError;

        @NotNull
        private final String url;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public OpenWeb(@NotNull String url, boolean z14, boolean z15) {
            super(null);
            Intrinsics.checkNotNullParameter(url, "url");
            this.url = url;
            this.clearStack = z14;
            this.hasError = z15;
        }

        public static /* synthetic */ OpenWeb copy$default(OpenWeb openWeb, String str, boolean z14, boolean z15, int i14, Object obj) {
            if ((i14 & 1) != 0) {
                str = openWeb.url;
            }
            if ((i14 & 2) != 0) {
                z14 = openWeb.clearStack;
            }
            if ((i14 & 4) != 0) {
                z15 = openWeb.hasError;
            }
            return openWeb.copy(str, z14, z15);
        }

        @NotNull
        /* renamed from: component1, reason: from getter */
        public final String getUrl() {
            return this.url;
        }

        /* renamed from: component2, reason: from getter */
        public final boolean getClearStack() {
            return this.clearStack;
        }

        /* renamed from: component3, reason: from getter */
        public final boolean getHasError() {
            return this.hasError;
        }

        @NotNull
        public final OpenWeb copy(@NotNull String url, boolean clearStack, boolean hasError) {
            Intrinsics.checkNotNullParameter(url, "url");
            return new OpenWeb(url, clearStack, hasError);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof OpenWeb)) {
                return false;
            }
            OpenWeb openWeb = (OpenWeb) other;
            return Intrinsics.m123810e(this.url, openWeb.url) && this.clearStack == openWeb.clearStack && this.hasError == openWeb.hasError;
        }

        public final boolean getClearStack() {
            return this.clearStack;
        }

        public final boolean getHasError() {
            return this.hasError;
        }

        @NotNull
        public final String getUrl() {
            return this.url;
        }

        public int hashCode() {
            return (((this.url.hashCode() * 31) + Boolean.hashCode(this.clearStack)) * 31) + Boolean.hashCode(this.hasError);
        }

        @NotNull
        public String toString() {
            return "OpenWeb(url=" + this.url + ", clearStack=" + this.clearStack + ", hasError=" + this.hasError + ")";
        }

        public /* synthetic */ OpenWeb(String str, boolean z14, boolean z15, int i14, DefaultConstructorMarker defaultConstructorMarker) {
            this(str, (i14 & 2) != 0 ? false : z14, (i14 & 4) != 0 ? false : z15);
        }
    }

    public /* synthetic */ CarDetailViewEffect(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    private CarDetailViewEffect() {
    }
}
