package com.expedia.bookings.androidcommon.snackbar;

import android.view.View;
import com.expedia.bookings.growth.providers.GrowthMobileProviderImpl;
import com.expedia.hotels.utils.HotelDetailConstants;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: SnackbarViewModel.kt */
@Metadata(m122959d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0017\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0087\b\u0018\u00002\u00020\u0001BS\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0003\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0003\u0012\u0010\b\u0002\u0010\n\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u000b¢\u0006\u0004\b\r\u0010\u000eJ\u000b\u0010\u001b\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0010\u0010\u001c\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0002\u0010\u0012J\t\u0010\u001d\u001a\u00020\u0005HÆ\u0003J\u000b\u0010\u001e\u001a\u0004\u0018\u00010\bHÆ\u0003J\u000b\u0010\u001f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0011\u0010 \u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u000bHÆ\u0003JZ\u0010!\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0003\u0010\u0004\u001a\u0004\u0018\u00010\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00052\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00032\u0010\b\u0002\u0010\n\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u000bHÆ\u0001¢\u0006\u0002\u0010\"J\u0013\u0010#\u001a\u00020$2\b\u0010%\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010&\u001a\u00020\u0005HÖ\u0001J\t\u0010'\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0015\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\n\n\u0002\u0010\u0013\u001a\u0004\b\u0011\u0010\u0012R\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0013\u0010\u0007\u001a\u0004\u0018\u00010\b¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u0013\u0010\t\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0010R\u0019\u0010\n\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u001a¨\u0006("}, m122960d2 = {"Lcom/expedia/bookings/androidcommon/snackbar/SnackbarViewModel;", "", GrowthMobileProviderImpl.MESSAGE, "", "messageResId", "", HotelDetailConstants.LODGING_PDP_LOAD_VIEW_DURATION_KEY, "anchorView", "Landroid/view/View;", "actionName", "actionClickListener", "Lkotlin/Function0;", "", "<init>", "(Ljava/lang/String;Ljava/lang/Integer;ILandroid/view/View;Ljava/lang/String;Lkotlin/jvm/functions/Function0;)V", "getMessage", "()Ljava/lang/String;", "getMessageResId", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getDuration", "()I", "getAnchorView", "()Landroid/view/View;", "getActionName", "getActionClickListener", "()Lkotlin/jvm/functions/Function0;", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "(Ljava/lang/String;Ljava/lang/Integer;ILandroid/view/View;Ljava/lang/String;Lkotlin/jvm/functions/Function0;)Lcom/expedia/bookings/androidcommon/snackbar/SnackbarViewModel;", "equals", "", "other", "hashCode", "toString", "AndroidCommon_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes3.dex */
public final /* data */ class SnackbarViewModel {
    public static final int $stable = 8;
    private final Function0<Unit> actionClickListener;
    private final String actionName;
    private final View anchorView;
    private final int duration;
    private final String message;
    private final Integer messageResId;

    public SnackbarViewModel() {
        this(null, null, 0, null, null, null, 63, null);
    }

    public static /* synthetic */ SnackbarViewModel copy$default(SnackbarViewModel snackbarViewModel, String str, Integer num, int i14, View view, String str2, Function0 function0, int i15, Object obj) {
        if ((i15 & 1) != 0) {
            str = snackbarViewModel.message;
        }
        if ((i15 & 2) != 0) {
            num = snackbarViewModel.messageResId;
        }
        if ((i15 & 4) != 0) {
            i14 = snackbarViewModel.duration;
        }
        if ((i15 & 8) != 0) {
            view = snackbarViewModel.anchorView;
        }
        if ((i15 & 16) != 0) {
            str2 = snackbarViewModel.actionName;
        }
        if ((i15 & 32) != 0) {
            function0 = snackbarViewModel.actionClickListener;
        }
        String str3 = str2;
        Function0 function02 = function0;
        return snackbarViewModel.copy(str, num, i14, view, str3, function02);
    }

    /* renamed from: component1, reason: from getter */
    public final String getMessage() {
        return this.message;
    }

    /* renamed from: component2, reason: from getter */
    public final Integer getMessageResId() {
        return this.messageResId;
    }

    /* renamed from: component3, reason: from getter */
    public final int getDuration() {
        return this.duration;
    }

    /* renamed from: component4, reason: from getter */
    public final View getAnchorView() {
        return this.anchorView;
    }

    /* renamed from: component5, reason: from getter */
    public final String getActionName() {
        return this.actionName;
    }

    public final Function0<Unit> component6() {
        return this.actionClickListener;
    }

    @NotNull
    public final SnackbarViewModel copy(String message, Integer messageResId, int duration, View anchorView, String actionName, Function0<Unit> actionClickListener) {
        return new SnackbarViewModel(message, messageResId, duration, anchorView, actionName, actionClickListener);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SnackbarViewModel)) {
            return false;
        }
        SnackbarViewModel snackbarViewModel = (SnackbarViewModel) other;
        return Intrinsics.m123810e(this.message, snackbarViewModel.message) && Intrinsics.m123810e(this.messageResId, snackbarViewModel.messageResId) && this.duration == snackbarViewModel.duration && Intrinsics.m123810e(this.anchorView, snackbarViewModel.anchorView) && Intrinsics.m123810e(this.actionName, snackbarViewModel.actionName) && Intrinsics.m123810e(this.actionClickListener, snackbarViewModel.actionClickListener);
    }

    public final Function0<Unit> getActionClickListener() {
        return this.actionClickListener;
    }

    public final String getActionName() {
        return this.actionName;
    }

    public final View getAnchorView() {
        return this.anchorView;
    }

    public final int getDuration() {
        return this.duration;
    }

    public final String getMessage() {
        return this.message;
    }

    public final Integer getMessageResId() {
        return this.messageResId;
    }

    public int hashCode() {
        String str = this.message;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        Integer num = this.messageResId;
        int iHashCode2 = (((iHashCode + (num == null ? 0 : num.hashCode())) * 31) + Integer.hashCode(this.duration)) * 31;
        View view = this.anchorView;
        int iHashCode3 = (iHashCode2 + (view == null ? 0 : view.hashCode())) * 31;
        String str2 = this.actionName;
        int iHashCode4 = (iHashCode3 + (str2 == null ? 0 : str2.hashCode())) * 31;
        Function0<Unit> function0 = this.actionClickListener;
        return iHashCode4 + (function0 != null ? function0.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "SnackbarViewModel(message=" + this.message + ", messageResId=" + this.messageResId + ", duration=" + this.duration + ", anchorView=" + this.anchorView + ", actionName=" + this.actionName + ", actionClickListener=" + this.actionClickListener + ")";
    }

    public SnackbarViewModel(String str, Integer num, int i14, View view, String str2, Function0<Unit> function0) {
        this.message = str;
        this.messageResId = num;
        this.duration = i14;
        this.anchorView = view;
        this.actionName = str2;
        this.actionClickListener = function0;
    }

    public /* synthetic */ SnackbarViewModel(String str, Integer num, int i14, View view, String str2, Function0 function0, int i15, DefaultConstructorMarker defaultConstructorMarker) {
        this((i15 & 1) != 0 ? null : str, (i15 & 2) != 0 ? null : num, (i15 & 4) != 0 ? SnackbarViewModelKt.EGDS_TOAST_DURATION_LONG : i14, (i15 & 8) != 0 ? null : view, (i15 & 16) != 0 ? null : str2, (i15 & 32) != 0 ? null : function0);
    }
}
