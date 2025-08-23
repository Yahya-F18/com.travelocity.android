package com.expedia.android.maps.presenter;

import com.expedia.android.maps.BuildConfig;
import com.expedia.android.maps.routes.EGPolyline;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: EGMapContract.kt */
@Metadata(m122959d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b1\u0018\u00002\u00020\u0001:\u0004\u0004\u0005\u0006\u0007B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0004\b\t\n\u000b¨\u0006\f"}, m122960d2 = {"Lcom/expedia/android/maps/presenter/RouteEvent;", "Lcom/expedia/android/maps/presenter/EGMapEvent;", "<init>", "()V", "AddPolyline", "UpdatePolyline", "RemovePolyline", "ClearPolylines", "Lcom/expedia/android/maps/presenter/RouteEvent$AddPolyline;", "Lcom/expedia/android/maps/presenter/RouteEvent$ClearPolylines;", "Lcom/expedia/android/maps/presenter/RouteEvent$RemovePolyline;", "Lcom/expedia/android/maps/presenter/RouteEvent$UpdatePolyline;", BuildConfig.LIBRARY_PACKAGE_NAME}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes3.dex */
public abstract class RouteEvent extends EGMapEvent {
    public static final int $stable = 0;

    /* compiled from: EGMapContract.kt */
    @Metadata(m122959d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0003J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0012"}, m122960d2 = {"Lcom/expedia/android/maps/presenter/RouteEvent$AddPolyline;", "Lcom/expedia/android/maps/presenter/RouteEvent;", "polyline", "Lcom/expedia/android/maps/routes/EGPolyline;", "<init>", "(Lcom/expedia/android/maps/routes/EGPolyline;)V", "getPolyline", "()Lcom/expedia/android/maps/routes/EGPolyline;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", BuildConfig.LIBRARY_PACKAGE_NAME}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final /* data */ class AddPolyline extends RouteEvent {
        public static final int $stable = 8;

        @NotNull
        private final EGPolyline polyline;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AddPolyline(@NotNull EGPolyline polyline) {
            super(null);
            Intrinsics.checkNotNullParameter(polyline, "polyline");
            this.polyline = polyline;
        }

        public static /* synthetic */ AddPolyline copy$default(AddPolyline addPolyline, EGPolyline eGPolyline, int i14, Object obj) {
            if ((i14 & 1) != 0) {
                eGPolyline = addPolyline.polyline;
            }
            return addPolyline.copy(eGPolyline);
        }

        @NotNull
        /* renamed from: component1, reason: from getter */
        public final EGPolyline getPolyline() {
            return this.polyline;
        }

        @NotNull
        public final AddPolyline copy(@NotNull EGPolyline polyline) {
            Intrinsics.checkNotNullParameter(polyline, "polyline");
            return new AddPolyline(polyline);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof AddPolyline) && Intrinsics.m123810e(this.polyline, ((AddPolyline) other).polyline);
        }

        @NotNull
        public final EGPolyline getPolyline() {
            return this.polyline;
        }

        public int hashCode() {
            return this.polyline.hashCode();
        }

        @NotNull
        public String toString() {
            return "AddPolyline(polyline=" + this.polyline + ")";
        }
    }

    /* compiled from: EGMapContract.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, m122960d2 = {"Lcom/expedia/android/maps/presenter/RouteEvent$ClearPolylines;", "Lcom/expedia/android/maps/presenter/RouteEvent;", "<init>", "()V", BuildConfig.LIBRARY_PACKAGE_NAME}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final class ClearPolylines extends RouteEvent {
        public static final int $stable = 0;

        @NotNull
        public static final ClearPolylines INSTANCE = new ClearPolylines();

        private ClearPolylines() {
            super(null);
        }
    }

    /* compiled from: EGMapContract.kt */
    @Metadata(m122959d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0003J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0012"}, m122960d2 = {"Lcom/expedia/android/maps/presenter/RouteEvent$RemovePolyline;", "Lcom/expedia/android/maps/presenter/RouteEvent;", "polyline", "Lcom/expedia/android/maps/routes/EGPolyline;", "<init>", "(Lcom/expedia/android/maps/routes/EGPolyline;)V", "getPolyline", "()Lcom/expedia/android/maps/routes/EGPolyline;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", BuildConfig.LIBRARY_PACKAGE_NAME}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final /* data */ class RemovePolyline extends RouteEvent {
        public static final int $stable = 8;

        @NotNull
        private final EGPolyline polyline;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public RemovePolyline(@NotNull EGPolyline polyline) {
            super(null);
            Intrinsics.checkNotNullParameter(polyline, "polyline");
            this.polyline = polyline;
        }

        public static /* synthetic */ RemovePolyline copy$default(RemovePolyline removePolyline, EGPolyline eGPolyline, int i14, Object obj) {
            if ((i14 & 1) != 0) {
                eGPolyline = removePolyline.polyline;
            }
            return removePolyline.copy(eGPolyline);
        }

        @NotNull
        /* renamed from: component1, reason: from getter */
        public final EGPolyline getPolyline() {
            return this.polyline;
        }

        @NotNull
        public final RemovePolyline copy(@NotNull EGPolyline polyline) {
            Intrinsics.checkNotNullParameter(polyline, "polyline");
            return new RemovePolyline(polyline);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof RemovePolyline) && Intrinsics.m123810e(this.polyline, ((RemovePolyline) other).polyline);
        }

        @NotNull
        public final EGPolyline getPolyline() {
            return this.polyline;
        }

        public int hashCode() {
            return this.polyline.hashCode();
        }

        @NotNull
        public String toString() {
            return "RemovePolyline(polyline=" + this.polyline + ")";
        }
    }

    /* compiled from: EGMapContract.kt */
    @Metadata(m122959d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0003J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0012"}, m122960d2 = {"Lcom/expedia/android/maps/presenter/RouteEvent$UpdatePolyline;", "Lcom/expedia/android/maps/presenter/RouteEvent;", "polyline", "Lcom/expedia/android/maps/routes/EGPolyline;", "<init>", "(Lcom/expedia/android/maps/routes/EGPolyline;)V", "getPolyline", "()Lcom/expedia/android/maps/routes/EGPolyline;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", BuildConfig.LIBRARY_PACKAGE_NAME}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final /* data */ class UpdatePolyline extends RouteEvent {
        public static final int $stable = 8;

        @NotNull
        private final EGPolyline polyline;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public UpdatePolyline(@NotNull EGPolyline polyline) {
            super(null);
            Intrinsics.checkNotNullParameter(polyline, "polyline");
            this.polyline = polyline;
        }

        public static /* synthetic */ UpdatePolyline copy$default(UpdatePolyline updatePolyline, EGPolyline eGPolyline, int i14, Object obj) {
            if ((i14 & 1) != 0) {
                eGPolyline = updatePolyline.polyline;
            }
            return updatePolyline.copy(eGPolyline);
        }

        @NotNull
        /* renamed from: component1, reason: from getter */
        public final EGPolyline getPolyline() {
            return this.polyline;
        }

        @NotNull
        public final UpdatePolyline copy(@NotNull EGPolyline polyline) {
            Intrinsics.checkNotNullParameter(polyline, "polyline");
            return new UpdatePolyline(polyline);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof UpdatePolyline) && Intrinsics.m123810e(this.polyline, ((UpdatePolyline) other).polyline);
        }

        @NotNull
        public final EGPolyline getPolyline() {
            return this.polyline;
        }

        public int hashCode() {
            return this.polyline.hashCode();
        }

        @NotNull
        public String toString() {
            return "UpdatePolyline(polyline=" + this.polyline + ")";
        }
    }

    public /* synthetic */ RouteEvent(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    private RouteEvent() {
        super(null);
    }
}
