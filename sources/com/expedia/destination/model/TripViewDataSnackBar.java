package com.expedia.destination.model;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: TripViewDataSnackBar.kt */
@Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B/\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\u000e\b\u0002\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006¢\u0006\u0004\b\b\u0010\tJ\u000b\u0010\u000f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0010\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006HÆ\u0003J1\u0010\u0012\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\u000e\b\u0002\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006HÆ\u0001J\u0013\u0010\u0013\u001a\u00020\u00142\b\u0010\u0015\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0016\u001a\u00020\u0017HÖ\u0001J\t\u0010\u0018\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\u000bR\u0017\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000e¨\u0006\u0019"}, m122960d2 = {"Lcom/expedia/destination/model/TripViewDataSnackBar;", "", "textToastLabel", "", "textToastActionLabel", "textToastOnAction", "Lkotlin/Function0;", "", "<init>", "(Ljava/lang/String;Ljava/lang/String;Lkotlin/jvm/functions/Function0;)V", "getTextToastLabel", "()Ljava/lang/String;", "getTextToastActionLabel", "getTextToastOnAction", "()Lkotlin/jvm/functions/Function0;", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "destination_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public final /* data */ class TripViewDataSnackBar {
    public static final int $stable = 0;
    private final String textToastActionLabel;
    private final String textToastLabel;

    @NotNull
    private final Function0<Unit> textToastOnAction;

    public TripViewDataSnackBar() {
        this(null, null, null, 7, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ TripViewDataSnackBar copy$default(TripViewDataSnackBar tripViewDataSnackBar, String str, String str2, Function0 function0, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            str = tripViewDataSnackBar.textToastLabel;
        }
        if ((i14 & 2) != 0) {
            str2 = tripViewDataSnackBar.textToastActionLabel;
        }
        if ((i14 & 4) != 0) {
            function0 = tripViewDataSnackBar.textToastOnAction;
        }
        return tripViewDataSnackBar.copy(str, str2, function0);
    }

    /* renamed from: component1, reason: from getter */
    public final String getTextToastLabel() {
        return this.textToastLabel;
    }

    /* renamed from: component2, reason: from getter */
    public final String getTextToastActionLabel() {
        return this.textToastActionLabel;
    }

    @NotNull
    public final Function0<Unit> component3() {
        return this.textToastOnAction;
    }

    @NotNull
    public final TripViewDataSnackBar copy(String textToastLabel, String textToastActionLabel, @NotNull Function0<Unit> textToastOnAction) {
        Intrinsics.checkNotNullParameter(textToastOnAction, "textToastOnAction");
        return new TripViewDataSnackBar(textToastLabel, textToastActionLabel, textToastOnAction);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof TripViewDataSnackBar)) {
            return false;
        }
        TripViewDataSnackBar tripViewDataSnackBar = (TripViewDataSnackBar) other;
        return Intrinsics.m123810e(this.textToastLabel, tripViewDataSnackBar.textToastLabel) && Intrinsics.m123810e(this.textToastActionLabel, tripViewDataSnackBar.textToastActionLabel) && Intrinsics.m123810e(this.textToastOnAction, tripViewDataSnackBar.textToastOnAction);
    }

    public final String getTextToastActionLabel() {
        return this.textToastActionLabel;
    }

    public final String getTextToastLabel() {
        return this.textToastLabel;
    }

    @NotNull
    public final Function0<Unit> getTextToastOnAction() {
        return this.textToastOnAction;
    }

    public int hashCode() {
        String str = this.textToastLabel;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.textToastActionLabel;
        return ((iHashCode + (str2 != null ? str2.hashCode() : 0)) * 31) + this.textToastOnAction.hashCode();
    }

    @NotNull
    public String toString() {
        return "TripViewDataSnackBar(textToastLabel=" + this.textToastLabel + ", textToastActionLabel=" + this.textToastActionLabel + ", textToastOnAction=" + this.textToastOnAction + ")";
    }

    public TripViewDataSnackBar(String str, String str2, @NotNull Function0<Unit> textToastOnAction) {
        Intrinsics.checkNotNullParameter(textToastOnAction, "textToastOnAction");
        this.textToastLabel = str;
        this.textToastActionLabel = str2;
        this.textToastOnAction = textToastOnAction;
    }

    public /* synthetic */ TripViewDataSnackBar(String str, String str2, Function0 function0, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this((i14 & 1) != 0 ? null : str, (i14 & 2) != 0 ? null : str2, (i14 & 4) != 0 ? new Function0() { // from class: i73.a
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Unit.f159932a;
            }
        } : function0);
    }
}
