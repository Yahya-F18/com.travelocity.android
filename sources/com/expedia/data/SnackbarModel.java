package com.expedia.data;

import androidx.compose.material.EnumC2739f3;
import com.expedia.bookings.growth.providers.GrowthMobileProviderImpl;
import com.expedia.hotels.utils.HotelDetailConstants;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: SnackbarModel.kt */
@Metadata(m122959d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\r\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\n\b\u0087\b\u0018\u00002\u00020\u0001B3\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0002\u0012\u000e\u0010\t\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0007¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\f\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000e\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\u000e\u0010\u000fJ\u0012\u0010\u0010\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0010\u0010\rJ\u0018\u0010\u0011\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0007HÆ\u0003¢\u0006\u0004\b\u0011\u0010\u0012JB\u0010\u0013\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00022\u0010\b\u0002\u0010\t\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0007HÆ\u0001¢\u0006\u0004\b\u0013\u0010\u0014J\u0010\u0010\u0015\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0015\u0010\rJ\u0010\u0010\u0017\u001a\u00020\u0016HÖ\u0001¢\u0006\u0004\b\u0017\u0010\u0018J\u001a\u0010\u001b\u001a\u00020\u001a2\b\u0010\u0019\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u001b\u0010\u001cR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u001d\u001a\u0004\b\u001e\u0010\rR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u001f\u001a\u0004\b \u0010\u000fR\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u001d\u001a\u0004\b!\u0010\rR\u001f\u0010\t\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u00078\u0006¢\u0006\f\n\u0004\b\t\u0010\"\u001a\u0004\b#\u0010\u0012¨\u0006$"}, m122960d2 = {"Lcom/expedia/data/SnackbarModel;", "", "", GrowthMobileProviderImpl.MESSAGE, "Landroidx/compose/material/f3;", HotelDetailConstants.LODGING_PDP_LOAD_VIEW_DURATION_KEY, "actionLabel", "Lkotlin/Function0;", "", "onAction", "<init>", "(Ljava/lang/String;Landroidx/compose/material/f3;Ljava/lang/String;Lkotlin/jvm/functions/Function0;)V", "component1", "()Ljava/lang/String;", "component2", "()Landroidx/compose/material/f3;", "component3", "component4", "()Lkotlin/jvm/functions/Function0;", "copy", "(Ljava/lang/String;Landroidx/compose/material/f3;Ljava/lang/String;Lkotlin/jvm/functions/Function0;)Lcom/expedia/data/SnackbarModel;", "toString", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getMessage", "Landroidx/compose/material/f3;", "getDuration", "getActionLabel", "Lkotlin/jvm/functions/Function0;", "getOnAction", "shopping-store_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public final /* data */ class SnackbarModel {
    public static final int $stable = 0;
    private final String actionLabel;

    @NotNull
    private final EnumC2739f3 duration;

    @NotNull
    private final String message;
    private final Function0<Unit> onAction;

    public SnackbarModel(@NotNull String message, @NotNull EnumC2739f3 duration, String str, Function0<Unit> function0) {
        Intrinsics.checkNotNullParameter(message, "message");
        Intrinsics.checkNotNullParameter(duration, "duration");
        this.message = message;
        this.duration = duration;
        this.actionLabel = str;
        this.onAction = function0;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ SnackbarModel copy$default(SnackbarModel snackbarModel, String str, EnumC2739f3 enumC2739f3, String str2, Function0 function0, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            str = snackbarModel.message;
        }
        if ((i14 & 2) != 0) {
            enumC2739f3 = snackbarModel.duration;
        }
        if ((i14 & 4) != 0) {
            str2 = snackbarModel.actionLabel;
        }
        if ((i14 & 8) != 0) {
            function0 = snackbarModel.onAction;
        }
        return snackbarModel.copy(str, enumC2739f3, str2, function0);
    }

    @NotNull
    /* renamed from: component1, reason: from getter */
    public final String getMessage() {
        return this.message;
    }

    @NotNull
    /* renamed from: component2, reason: from getter */
    public final EnumC2739f3 getDuration() {
        return this.duration;
    }

    /* renamed from: component3, reason: from getter */
    public final String getActionLabel() {
        return this.actionLabel;
    }

    public final Function0<Unit> component4() {
        return this.onAction;
    }

    @NotNull
    public final SnackbarModel copy(@NotNull String message, @NotNull EnumC2739f3 duration, String actionLabel, Function0<Unit> onAction) {
        Intrinsics.checkNotNullParameter(message, "message");
        Intrinsics.checkNotNullParameter(duration, "duration");
        return new SnackbarModel(message, duration, actionLabel, onAction);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SnackbarModel)) {
            return false;
        }
        SnackbarModel snackbarModel = (SnackbarModel) other;
        return Intrinsics.m123810e(this.message, snackbarModel.message) && this.duration == snackbarModel.duration && Intrinsics.m123810e(this.actionLabel, snackbarModel.actionLabel) && Intrinsics.m123810e(this.onAction, snackbarModel.onAction);
    }

    public final String getActionLabel() {
        return this.actionLabel;
    }

    @NotNull
    public final EnumC2739f3 getDuration() {
        return this.duration;
    }

    @NotNull
    public final String getMessage() {
        return this.message;
    }

    public final Function0<Unit> getOnAction() {
        return this.onAction;
    }

    public int hashCode() {
        int iHashCode = ((this.message.hashCode() * 31) + this.duration.hashCode()) * 31;
        String str = this.actionLabel;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        Function0<Unit> function0 = this.onAction;
        return iHashCode2 + (function0 != null ? function0.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "SnackbarModel(message=" + this.message + ", duration=" + this.duration + ", actionLabel=" + this.actionLabel + ", onAction=" + this.onAction + ")";
    }

    public /* synthetic */ SnackbarModel(String str, EnumC2739f3 enumC2739f3, String str2, Function0 function0, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, (i14 & 2) != 0 ? EnumC2739f3.Long : enumC2739f3, str2, function0);
    }
}
