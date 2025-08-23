package com.expedia.bookings.androidcommon.commerce.uimodels.cells.stepindicator;

import android.view.View;
import com.expedia.bookings.androidcommon.commerce.action.ResultsTemplateActions;
import com.expedia.bookings.data.DrawableResource;
import io.ably.lib.transport.Defaults;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import p43.InterfaceViewOnClickListenerC59475d;

/* compiled from: ResultTemplateStepIndicatorItemData.kt */
@Metadata(m122959d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0012\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0010\b\u0087\b\u0018\u00002\u00020\u0001BW\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0002\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\t\u001a\u00020\u0002\u0012\u0006\u0010\n\u001a\u00020\u0002\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u000b\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\r¢\u0006\u0004\b\u000f\u0010\u0010J\u0017\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0012\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u0014\u0010\u0015J\u0010\u0010\u0016\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0016\u0010\u0017J\u0010\u0010\u0018\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0018\u0010\u0017J\u0010\u0010\u0019\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0019\u0010\u0017J\u0010\u0010\u001a\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u001a\u0010\u0017J\u0010\u0010\u001b\u001a\u00020\u0007HÆ\u0003¢\u0006\u0004\b\u001b\u0010\u001cJ\u0010\u0010\u001d\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u001d\u0010\u0017J\u0010\u0010\u001e\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u001e\u0010\u0017J\u0012\u0010\u001f\u001a\u0004\u0018\u00010\u000bHÆ\u0003¢\u0006\u0004\b\u001f\u0010 J\u0012\u0010!\u001a\u0004\u0018\u00010\rHÆ\u0003¢\u0006\u0004\b!\u0010\"Jn\u0010#\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00022\b\b\u0002\u0010\u0006\u001a\u00020\u00022\b\b\u0002\u0010\b\u001a\u00020\u00072\b\b\u0002\u0010\t\u001a\u00020\u00022\b\b\u0002\u0010\n\u001a\u00020\u00022\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u000b2\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\rHÆ\u0001¢\u0006\u0004\b#\u0010$J\u0010\u0010%\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b%\u0010\u0017J\u0010\u0010'\u001a\u00020&HÖ\u0001¢\u0006\u0004\b'\u0010(J\u001a\u0010+\u001a\u00020\u00072\b\u0010*\u001a\u0004\u0018\u00010)HÖ\u0003¢\u0006\u0004\b+\u0010,R\u001a\u0010\u0003\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0003\u0010-\u001a\u0004\b.\u0010\u0017R\u001a\u0010\u0004\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0004\u0010-\u001a\u0004\b/\u0010\u0017R\u001a\u0010\u0005\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0005\u0010-\u001a\u0004\b0\u0010\u0017R\u001a\u0010\u0006\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0006\u0010-\u001a\u0004\b1\u0010\u0017R\u001a\u0010\b\u001a\u00020\u00078\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\b\u00102\u001a\u0004\b\b\u0010\u001cR\u001a\u0010\t\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\t\u0010-\u001a\u0004\b3\u0010\u0017R\u001a\u0010\n\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\n\u0010-\u001a\u0004\b4\u0010\u0017R\u001c\u0010\f\u001a\u0004\u0018\u00010\u000b8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\f\u00105\u001a\u0004\b6\u0010 R\u0019\u0010\u000e\u001a\u0004\u0018\u00010\r8\u0006¢\u0006\f\n\u0004\b\u000e\u00107\u001a\u0004\b8\u0010\"¨\u00069"}, m122960d2 = {"Lcom/expedia/bookings/androidcommon/commerce/uimodels/cells/stepindicator/ResultTemplateStepIndicatorItemData;", "Lp43/d;", "", "title", "origin", "destination", "a11yTitle", "", "isSelected", "subTitle", "a11ySubTitle", "Lcom/expedia/bookings/data/DrawableResource$ResIdHolder;", "dividerIcon", "Lcom/expedia/bookings/androidcommon/commerce/action/ResultsTemplateActions;", "action", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZLjava/lang/String;Ljava/lang/String;Lcom/expedia/bookings/data/DrawableResource$ResIdHolder;Lcom/expedia/bookings/androidcommon/commerce/action/ResultsTemplateActions;)V", "Landroid/view/View;", Defaults.ABLY_VERSION_PARAM, "", "onClick", "(Landroid/view/View;)V", "component1", "()Ljava/lang/String;", "component2", "component3", "component4", "component5", "()Z", "component6", "component7", "component8", "()Lcom/expedia/bookings/data/DrawableResource$ResIdHolder;", "component9", "()Lcom/expedia/bookings/androidcommon/commerce/action/ResultsTemplateActions;", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZLjava/lang/String;Ljava/lang/String;Lcom/expedia/bookings/data/DrawableResource$ResIdHolder;Lcom/expedia/bookings/androidcommon/commerce/action/ResultsTemplateActions;)Lcom/expedia/bookings/androidcommon/commerce/uimodels/cells/stepindicator/ResultTemplateStepIndicatorItemData;", "toString", "", "hashCode", "()I", "", "other", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getTitle", "getOrigin", "getDestination", "getA11yTitle", "Z", "getSubTitle", "getA11ySubTitle", "Lcom/expedia/bookings/data/DrawableResource$ResIdHolder;", "getDividerIcon", "Lcom/expedia/bookings/androidcommon/commerce/action/ResultsTemplateActions;", "getAction", "AndroidCommon_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes3.dex */
public final /* data */ class ResultTemplateStepIndicatorItemData implements InterfaceViewOnClickListenerC59475d {
    public static final int $stable = 8;

    @NotNull
    private final String a11ySubTitle;

    @NotNull
    private final String a11yTitle;
    private final ResultsTemplateActions action;

    @NotNull
    private final String destination;
    private final DrawableResource.ResIdHolder dividerIcon;
    private final boolean isSelected;

    @NotNull
    private final String origin;

    @NotNull
    private final String subTitle;

    @NotNull
    private final String title;

    public ResultTemplateStepIndicatorItemData(@NotNull String title, @NotNull String origin, @NotNull String destination, @NotNull String a11yTitle, boolean z14, @NotNull String subTitle, @NotNull String a11ySubTitle, DrawableResource.ResIdHolder resIdHolder, ResultsTemplateActions resultsTemplateActions) {
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(origin, "origin");
        Intrinsics.checkNotNullParameter(destination, "destination");
        Intrinsics.checkNotNullParameter(a11yTitle, "a11yTitle");
        Intrinsics.checkNotNullParameter(subTitle, "subTitle");
        Intrinsics.checkNotNullParameter(a11ySubTitle, "a11ySubTitle");
        this.title = title;
        this.origin = origin;
        this.destination = destination;
        this.a11yTitle = a11yTitle;
        this.isSelected = z14;
        this.subTitle = subTitle;
        this.a11ySubTitle = a11ySubTitle;
        this.dividerIcon = resIdHolder;
        this.action = resultsTemplateActions;
    }

    public static /* synthetic */ ResultTemplateStepIndicatorItemData copy$default(ResultTemplateStepIndicatorItemData resultTemplateStepIndicatorItemData, String str, String str2, String str3, String str4, boolean z14, String str5, String str6, DrawableResource.ResIdHolder resIdHolder, ResultsTemplateActions resultsTemplateActions, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            str = resultTemplateStepIndicatorItemData.title;
        }
        if ((i14 & 2) != 0) {
            str2 = resultTemplateStepIndicatorItemData.origin;
        }
        if ((i14 & 4) != 0) {
            str3 = resultTemplateStepIndicatorItemData.destination;
        }
        if ((i14 & 8) != 0) {
            str4 = resultTemplateStepIndicatorItemData.a11yTitle;
        }
        if ((i14 & 16) != 0) {
            z14 = resultTemplateStepIndicatorItemData.isSelected;
        }
        if ((i14 & 32) != 0) {
            str5 = resultTemplateStepIndicatorItemData.subTitle;
        }
        if ((i14 & 64) != 0) {
            str6 = resultTemplateStepIndicatorItemData.a11ySubTitle;
        }
        if ((i14 & 128) != 0) {
            resIdHolder = resultTemplateStepIndicatorItemData.dividerIcon;
        }
        if ((i14 & 256) != 0) {
            resultsTemplateActions = resultTemplateStepIndicatorItemData.action;
        }
        DrawableResource.ResIdHolder resIdHolder2 = resIdHolder;
        ResultsTemplateActions resultsTemplateActions2 = resultsTemplateActions;
        String str7 = str5;
        String str8 = str6;
        boolean z15 = z14;
        String str9 = str3;
        return resultTemplateStepIndicatorItemData.copy(str, str2, str9, str4, z15, str7, str8, resIdHolder2, resultsTemplateActions2);
    }

    @NotNull
    /* renamed from: component1, reason: from getter */
    public final String getTitle() {
        return this.title;
    }

    @NotNull
    /* renamed from: component2, reason: from getter */
    public final String getOrigin() {
        return this.origin;
    }

    @NotNull
    /* renamed from: component3, reason: from getter */
    public final String getDestination() {
        return this.destination;
    }

    @NotNull
    /* renamed from: component4, reason: from getter */
    public final String getA11yTitle() {
        return this.a11yTitle;
    }

    /* renamed from: component5, reason: from getter */
    public final boolean getIsSelected() {
        return this.isSelected;
    }

    @NotNull
    /* renamed from: component6, reason: from getter */
    public final String getSubTitle() {
        return this.subTitle;
    }

    @NotNull
    /* renamed from: component7, reason: from getter */
    public final String getA11ySubTitle() {
        return this.a11ySubTitle;
    }

    /* renamed from: component8, reason: from getter */
    public final DrawableResource.ResIdHolder getDividerIcon() {
        return this.dividerIcon;
    }

    /* renamed from: component9, reason: from getter */
    public final ResultsTemplateActions getAction() {
        return this.action;
    }

    @NotNull
    public final ResultTemplateStepIndicatorItemData copy(@NotNull String title, @NotNull String origin, @NotNull String destination, @NotNull String a11yTitle, boolean isSelected, @NotNull String subTitle, @NotNull String a11ySubTitle, DrawableResource.ResIdHolder dividerIcon, ResultsTemplateActions action) {
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(origin, "origin");
        Intrinsics.checkNotNullParameter(destination, "destination");
        Intrinsics.checkNotNullParameter(a11yTitle, "a11yTitle");
        Intrinsics.checkNotNullParameter(subTitle, "subTitle");
        Intrinsics.checkNotNullParameter(a11ySubTitle, "a11ySubTitle");
        return new ResultTemplateStepIndicatorItemData(title, origin, destination, a11yTitle, isSelected, subTitle, a11ySubTitle, dividerIcon, action);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ResultTemplateStepIndicatorItemData)) {
            return false;
        }
        ResultTemplateStepIndicatorItemData resultTemplateStepIndicatorItemData = (ResultTemplateStepIndicatorItemData) other;
        return Intrinsics.m123810e(this.title, resultTemplateStepIndicatorItemData.title) && Intrinsics.m123810e(this.origin, resultTemplateStepIndicatorItemData.origin) && Intrinsics.m123810e(this.destination, resultTemplateStepIndicatorItemData.destination) && Intrinsics.m123810e(this.a11yTitle, resultTemplateStepIndicatorItemData.a11yTitle) && this.isSelected == resultTemplateStepIndicatorItemData.isSelected && Intrinsics.m123810e(this.subTitle, resultTemplateStepIndicatorItemData.subTitle) && Intrinsics.m123810e(this.a11ySubTitle, resultTemplateStepIndicatorItemData.a11ySubTitle) && Intrinsics.m123810e(this.dividerIcon, resultTemplateStepIndicatorItemData.dividerIcon) && Intrinsics.m123810e(this.action, resultTemplateStepIndicatorItemData.action);
    }

    @Override // p43.InterfaceViewOnClickListenerC59475d
    @NotNull
    public String getA11ySubTitle() {
        return this.a11ySubTitle;
    }

    @Override // p43.InterfaceViewOnClickListenerC59475d
    @NotNull
    public String getA11yTitle() {
        return this.a11yTitle;
    }

    public final ResultsTemplateActions getAction() {
        return this.action;
    }

    @Override // p43.InterfaceViewOnClickListenerC59475d
    @NotNull
    public String getDestination() {
        return this.destination;
    }

    @Override // p43.InterfaceViewOnClickListenerC59475d
    public DrawableResource.ResIdHolder getDividerIcon() {
        return this.dividerIcon;
    }

    @Override // p43.InterfaceViewOnClickListenerC59475d
    @NotNull
    public String getOrigin() {
        return this.origin;
    }

    @Override // p43.InterfaceViewOnClickListenerC59475d
    @NotNull
    public String getSubTitle() {
        return this.subTitle;
    }

    @Override // p43.InterfaceViewOnClickListenerC59475d
    @NotNull
    public String getTitle() {
        return this.title;
    }

    public int hashCode() {
        int iHashCode = ((((((((((((this.title.hashCode() * 31) + this.origin.hashCode()) * 31) + this.destination.hashCode()) * 31) + this.a11yTitle.hashCode()) * 31) + Boolean.hashCode(this.isSelected)) * 31) + this.subTitle.hashCode()) * 31) + this.a11ySubTitle.hashCode()) * 31;
        DrawableResource.ResIdHolder resIdHolder = this.dividerIcon;
        int iHashCode2 = (iHashCode + (resIdHolder == null ? 0 : resIdHolder.hashCode())) * 31;
        ResultsTemplateActions resultsTemplateActions = this.action;
        return iHashCode2 + (resultsTemplateActions != null ? resultsTemplateActions.hashCode() : 0);
    }

    @Override // p43.InterfaceViewOnClickListenerC59475d
    public boolean isSelected() {
        return this.isSelected;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(@NotNull View v14) {
        Intrinsics.checkNotNullParameter(v14, "v");
    }

    @NotNull
    public String toString() {
        return "ResultTemplateStepIndicatorItemData(title=" + this.title + ", origin=" + this.origin + ", destination=" + this.destination + ", a11yTitle=" + this.a11yTitle + ", isSelected=" + this.isSelected + ", subTitle=" + this.subTitle + ", a11ySubTitle=" + this.a11ySubTitle + ", dividerIcon=" + this.dividerIcon + ", action=" + this.action + ")";
    }

    public /* synthetic */ ResultTemplateStepIndicatorItemData(String str, String str2, String str3, String str4, boolean z14, String str5, String str6, DrawableResource.ResIdHolder resIdHolder, ResultsTemplateActions resultsTemplateActions, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, str3, str4, z14, str5, str6, (i14 & 128) != 0 ? null : resIdHolder, (i14 & 256) != 0 ? null : resultsTemplateActions);
    }
}
