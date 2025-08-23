package com.expedia.cars.search;

import com.expedia.bookings.utils.Constants;
import com.expediagroup.p150ui.platform.mojo.protocol.model.TextNodeElement;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import tl.CarAnalytics;

/* compiled from: CarSearchResultsState.kt */
@Metadata(m122959d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B#\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\t\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\t\u0010\nJ\u0012\u0010\u000b\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u000b\u0010\nJ\u0012\u0010\f\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0004\b\f\u0010\rJ2\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005HÆ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0010\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0010\u0010\nJ\u0010\u0010\u0012\u001a\u00020\u0011HÖ\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u001a\u0010\u0016\u001a\u00020\u00152\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0016\u0010\u0017R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0018\u001a\u0004\b\u0019\u0010\nR\u0019\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0004\u0010\u0018\u001a\u0004\b\u001a\u0010\nR\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u001b\u001a\u0004\b\u001c\u0010\r¨\u0006\u001d"}, m122960d2 = {"Lcom/expedia/cars/search/Action;", "", "", TextNodeElement.JSON_PROPERTY_TEXT, Constants.HOTEL_FILTER_ACCESSIBILITY, "Ltl/j;", "analytics", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ltl/j;)V", "component1", "()Ljava/lang/String;", "component2", "component3", "()Ltl/j;", "copy", "(Ljava/lang/String;Ljava/lang/String;Ltl/j;)Lcom/expedia/cars/search/Action;", "toString", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getText", "getAccessibility", "Ltl/j;", "getAnalytics", "cars_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public final /* data */ class Action {
    public static final int $stable = CarAnalytics.f294720g;
    private final String accessibility;
    private final CarAnalytics analytics;

    @NotNull
    private final String text;

    public Action(@NotNull String text, String str, CarAnalytics carAnalytics) {
        Intrinsics.checkNotNullParameter(text, "text");
        this.text = text;
        this.accessibility = str;
        this.analytics = carAnalytics;
    }

    public static /* synthetic */ Action copy$default(Action action, String str, String str2, CarAnalytics carAnalytics, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            str = action.text;
        }
        if ((i14 & 2) != 0) {
            str2 = action.accessibility;
        }
        if ((i14 & 4) != 0) {
            carAnalytics = action.analytics;
        }
        return action.copy(str, str2, carAnalytics);
    }

    @NotNull
    /* renamed from: component1, reason: from getter */
    public final String getText() {
        return this.text;
    }

    /* renamed from: component2, reason: from getter */
    public final String getAccessibility() {
        return this.accessibility;
    }

    /* renamed from: component3, reason: from getter */
    public final CarAnalytics getAnalytics() {
        return this.analytics;
    }

    @NotNull
    public final Action copy(@NotNull String text, String accessibility, CarAnalytics analytics) {
        Intrinsics.checkNotNullParameter(text, "text");
        return new Action(text, accessibility, analytics);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof Action)) {
            return false;
        }
        Action action = (Action) other;
        return Intrinsics.m123810e(this.text, action.text) && Intrinsics.m123810e(this.accessibility, action.accessibility) && Intrinsics.m123810e(this.analytics, action.analytics);
    }

    public final String getAccessibility() {
        return this.accessibility;
    }

    public final CarAnalytics getAnalytics() {
        return this.analytics;
    }

    @NotNull
    public final String getText() {
        return this.text;
    }

    public int hashCode() {
        int iHashCode = this.text.hashCode() * 31;
        String str = this.accessibility;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        CarAnalytics carAnalytics = this.analytics;
        return iHashCode2 + (carAnalytics != null ? carAnalytics.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "Action(text=" + this.text + ", accessibility=" + this.accessibility + ", analytics=" + this.analytics + ")";
    }
}
