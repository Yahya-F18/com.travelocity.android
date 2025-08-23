package com.expedia.search.p140ui.component;

import android.view.View;
import com.expedia.bookings.data.DrawableResource;
import com.expedia.bookings.data.sdui.SDUIImpressionAnalytics;
import com.expedia.bookings.data.sdui.SDUISearchFormAction;
import com.expedia.search.event.SearchFormActionHandler;
import com.expediagroup.p150ui.platform.mojo.protocol.model.PillElement;
import com.expediagroup.p150ui.platform.mojo.protocol.model.TextNodeElement;
import i33.InterfaceViewOnClickListenerC33595l0;
import io.ably.lib.transport.Defaults;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* compiled from: SearchFormFieldViewModel.kt */
@Metadata(m122959d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\r\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0014\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0012\b\u0087\b\u0018\u00002\u00020\u0001Bm\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\f\u001a\u00020\u000b\u0012\u0006\u0010\r\u001a\u00020\u000b\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\u000e\u0012\u0006\u0010\u0011\u001a\u00020\u0010\u0012\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u0012¢\u0006\u0004\b\u0014\u0010\u0015J\u0012\u0010\u0016\u001a\u0004\u0018\u00010\u000eHÂ\u0003¢\u0006\u0004\b\u0016\u0010\u0017J\u0010\u0010\u0018\u001a\u00020\u0010HÂ\u0003¢\u0006\u0004\b\u0018\u0010\u0019J\u0017\u0010\u001c\u001a\u00020\u001b2\u0006\u0010\u001a\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u001c\u0010\u001dJ\u0017\u0010 \u001a\u00020\u001b2\u0006\u0010\u001f\u001a\u00020\u001eH\u0016¢\u0006\u0004\b \u0010!J\u0010\u0010\"\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\"\u0010#J\u0010\u0010$\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b$\u0010%J\u0012\u0010&\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b&\u0010%J\u0012\u0010'\u001a\u0004\u0018\u00010\u0007HÆ\u0003¢\u0006\u0004\b'\u0010(J\u0012\u0010)\u001a\u0004\u0018\u00010\u0007HÆ\u0003¢\u0006\u0004\b)\u0010(J\u0012\u0010*\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b*\u0010#J\u0010\u0010+\u001a\u00020\u000bHÆ\u0003¢\u0006\u0004\b+\u0010,J\u0010\u0010-\u001a\u00020\u000bHÆ\u0003¢\u0006\u0004\b-\u0010,J\u0012\u0010.\u001a\u0004\u0018\u00010\u0012HÆ\u0003¢\u0006\u0004\b.\u0010/J\u008a\u0001\u00100\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00022\b\b\u0002\u0010\f\u001a\u00020\u000b2\b\b\u0002\u0010\r\u001a\u00020\u000b2\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u000e2\b\b\u0002\u0010\u0011\u001a\u00020\u00102\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u0012HÆ\u0001¢\u0006\u0004\b0\u00101J\u0010\u00102\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b2\u0010#J\u0010\u00104\u001a\u000203HÖ\u0001¢\u0006\u0004\b4\u00105J\u001a\u00108\u001a\u00020\u000b2\b\u00107\u001a\u0004\u0018\u000106HÖ\u0003¢\u0006\u0004\b8\u00109R\u001a\u0010\u0003\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0003\u0010:\u001a\u0004\b;\u0010#R\u001a\u0010\u0005\u001a\u00020\u00048\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0005\u0010<\u001a\u0004\b=\u0010%R\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u00048\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0006\u0010<\u001a\u0004\b>\u0010%R\u001c\u0010\b\u001a\u0004\u0018\u00010\u00078\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\b\u0010?\u001a\u0004\b@\u0010(R\u001c\u0010\t\u001a\u0004\u0018\u00010\u00078\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\t\u0010?\u001a\u0004\bA\u0010(R\u001c\u0010\n\u001a\u0004\u0018\u00010\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\n\u0010:\u001a\u0004\bB\u0010#R\u001a\u0010\f\u001a\u00020\u000b8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\f\u0010C\u001a\u0004\b\f\u0010,R\u001a\u0010\r\u001a\u00020\u000b8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\r\u0010C\u001a\u0004\b\r\u0010,R\u0016\u0010\u000f\u001a\u0004\u0018\u00010\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010DR\u0014\u0010\u0011\u001a\u00020\u00108\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010ER\u001c\u0010\u0013\u001a\u0004\u0018\u00010\u00128\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0013\u0010F\u001a\u0004\bG\u0010/¨\u0006H"}, m122960d2 = {"Lcom/expedia/search/ui/component/SearchFormFieldViewModel;", "Li33/l0;", "", "id", "", PillElement.JSON_PROPERTY_LABEL, "value", "Lcom/expedia/bookings/data/DrawableResource$ResIdHolder;", "leftIcon", "rightIcon", "errorMessage", "", "isError", "isEditable", "Lcom/expedia/bookings/data/sdui/SDUISearchFormAction;", "action", "Lcom/expedia/search/event/SearchFormActionHandler;", "actionHandler", "Lcom/expedia/bookings/data/sdui/SDUIImpressionAnalytics;", "tag", "<init>", "(Ljava/lang/String;Ljava/lang/CharSequence;Ljava/lang/CharSequence;Lcom/expedia/bookings/data/DrawableResource$ResIdHolder;Lcom/expedia/bookings/data/DrawableResource$ResIdHolder;Ljava/lang/String;ZZLcom/expedia/bookings/data/sdui/SDUISearchFormAction;Lcom/expedia/search/event/SearchFormActionHandler;Lcom/expedia/bookings/data/sdui/SDUIImpressionAnalytics;)V", "component9", "()Lcom/expedia/bookings/data/sdui/SDUISearchFormAction;", "component10", "()Lcom/expedia/search/event/SearchFormActionHandler;", TextNodeElement.JSON_PROPERTY_TEXT, "", "onTextChanged", "(Ljava/lang/CharSequence;)V", "Landroid/view/View;", Defaults.ABLY_VERSION_PARAM, "onClick", "(Landroid/view/View;)V", "component1", "()Ljava/lang/String;", "component2", "()Ljava/lang/CharSequence;", "component3", "component4", "()Lcom/expedia/bookings/data/DrawableResource$ResIdHolder;", "component5", "component6", "component7", "()Z", "component8", "component11", "()Lcom/expedia/bookings/data/sdui/SDUIImpressionAnalytics;", "copy", "(Ljava/lang/String;Ljava/lang/CharSequence;Ljava/lang/CharSequence;Lcom/expedia/bookings/data/DrawableResource$ResIdHolder;Lcom/expedia/bookings/data/DrawableResource$ResIdHolder;Ljava/lang/String;ZZLcom/expedia/bookings/data/sdui/SDUISearchFormAction;Lcom/expedia/search/event/SearchFormActionHandler;Lcom/expedia/bookings/data/sdui/SDUIImpressionAnalytics;)Lcom/expedia/search/ui/component/SearchFormFieldViewModel;", "toString", "", "hashCode", "()I", "", "other", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getId", "Ljava/lang/CharSequence;", "getLabel", "getValue", "Lcom/expedia/bookings/data/DrawableResource$ResIdHolder;", "getLeftIcon", "getRightIcon", "getErrorMessage", "Z", "Lcom/expedia/bookings/data/sdui/SDUISearchFormAction;", "Lcom/expedia/search/event/SearchFormActionHandler;", "Lcom/expedia/bookings/data/sdui/SDUIImpressionAnalytics;", "getTag", "search_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes6.dex */
public final /* data */ class SearchFormFieldViewModel implements InterfaceViewOnClickListenerC33595l0 {
    public static final int $stable = 8;
    private final SDUISearchFormAction action;

    @NotNull
    private final SearchFormActionHandler actionHandler;
    private final String errorMessage;

    @NotNull
    private final String id;
    private final boolean isEditable;
    private final boolean isError;

    @NotNull
    private final CharSequence label;
    private final DrawableResource.ResIdHolder leftIcon;
    private final DrawableResource.ResIdHolder rightIcon;
    private final SDUIImpressionAnalytics tag;
    private final CharSequence value;

    public SearchFormFieldViewModel(@NotNull String id4, @NotNull CharSequence label, CharSequence charSequence, DrawableResource.ResIdHolder resIdHolder, DrawableResource.ResIdHolder resIdHolder2, String str, boolean z14, boolean z15, SDUISearchFormAction sDUISearchFormAction, @NotNull SearchFormActionHandler actionHandler, SDUIImpressionAnalytics sDUIImpressionAnalytics) {
        Intrinsics.checkNotNullParameter(id4, "id");
        Intrinsics.checkNotNullParameter(label, "label");
        Intrinsics.checkNotNullParameter(actionHandler, "actionHandler");
        this.id = id4;
        this.label = label;
        this.value = charSequence;
        this.leftIcon = resIdHolder;
        this.rightIcon = resIdHolder2;
        this.errorMessage = str;
        this.isError = z14;
        this.isEditable = z15;
        this.action = sDUISearchFormAction;
        this.actionHandler = actionHandler;
        this.tag = sDUIImpressionAnalytics;
    }

    /* renamed from: component10, reason: from getter */
    private final SearchFormActionHandler getActionHandler() {
        return this.actionHandler;
    }

    /* renamed from: component9, reason: from getter */
    private final SDUISearchFormAction getAction() {
        return this.action;
    }

    public static /* synthetic */ SearchFormFieldViewModel copy$default(SearchFormFieldViewModel searchFormFieldViewModel, String str, CharSequence charSequence, CharSequence charSequence2, DrawableResource.ResIdHolder resIdHolder, DrawableResource.ResIdHolder resIdHolder2, String str2, boolean z14, boolean z15, SDUISearchFormAction sDUISearchFormAction, SearchFormActionHandler searchFormActionHandler, SDUIImpressionAnalytics sDUIImpressionAnalytics, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            str = searchFormFieldViewModel.id;
        }
        if ((i14 & 2) != 0) {
            charSequence = searchFormFieldViewModel.label;
        }
        if ((i14 & 4) != 0) {
            charSequence2 = searchFormFieldViewModel.value;
        }
        if ((i14 & 8) != 0) {
            resIdHolder = searchFormFieldViewModel.leftIcon;
        }
        if ((i14 & 16) != 0) {
            resIdHolder2 = searchFormFieldViewModel.rightIcon;
        }
        if ((i14 & 32) != 0) {
            str2 = searchFormFieldViewModel.errorMessage;
        }
        if ((i14 & 64) != 0) {
            z14 = searchFormFieldViewModel.isError;
        }
        if ((i14 & 128) != 0) {
            z15 = searchFormFieldViewModel.isEditable;
        }
        if ((i14 & 256) != 0) {
            sDUISearchFormAction = searchFormFieldViewModel.action;
        }
        if ((i14 & 512) != 0) {
            searchFormActionHandler = searchFormFieldViewModel.actionHandler;
        }
        if ((i14 & 1024) != 0) {
            sDUIImpressionAnalytics = searchFormFieldViewModel.tag;
        }
        SearchFormActionHandler searchFormActionHandler2 = searchFormActionHandler;
        SDUIImpressionAnalytics sDUIImpressionAnalytics2 = sDUIImpressionAnalytics;
        boolean z16 = z15;
        SDUISearchFormAction sDUISearchFormAction2 = sDUISearchFormAction;
        String str3 = str2;
        boolean z17 = z14;
        DrawableResource.ResIdHolder resIdHolder3 = resIdHolder2;
        CharSequence charSequence3 = charSequence2;
        return searchFormFieldViewModel.copy(str, charSequence, charSequence3, resIdHolder, resIdHolder3, str3, z17, z16, sDUISearchFormAction2, searchFormActionHandler2, sDUIImpressionAnalytics2);
    }

    @NotNull
    /* renamed from: component1, reason: from getter */
    public final String getId() {
        return this.id;
    }

    /* renamed from: component11, reason: from getter */
    public final SDUIImpressionAnalytics getTag() {
        return this.tag;
    }

    @NotNull
    /* renamed from: component2, reason: from getter */
    public final CharSequence getLabel() {
        return this.label;
    }

    /* renamed from: component3, reason: from getter */
    public final CharSequence getValue() {
        return this.value;
    }

    /* renamed from: component4, reason: from getter */
    public final DrawableResource.ResIdHolder getLeftIcon() {
        return this.leftIcon;
    }

    /* renamed from: component5, reason: from getter */
    public final DrawableResource.ResIdHolder getRightIcon() {
        return this.rightIcon;
    }

    /* renamed from: component6, reason: from getter */
    public final String getErrorMessage() {
        return this.errorMessage;
    }

    /* renamed from: component7, reason: from getter */
    public final boolean getIsError() {
        return this.isError;
    }

    /* renamed from: component8, reason: from getter */
    public final boolean getIsEditable() {
        return this.isEditable;
    }

    @NotNull
    public final SearchFormFieldViewModel copy(@NotNull String id4, @NotNull CharSequence label, CharSequence value, DrawableResource.ResIdHolder leftIcon, DrawableResource.ResIdHolder rightIcon, String errorMessage, boolean isError, boolean isEditable, SDUISearchFormAction action, @NotNull SearchFormActionHandler actionHandler, SDUIImpressionAnalytics tag) {
        Intrinsics.checkNotNullParameter(id4, "id");
        Intrinsics.checkNotNullParameter(label, "label");
        Intrinsics.checkNotNullParameter(actionHandler, "actionHandler");
        return new SearchFormFieldViewModel(id4, label, value, leftIcon, rightIcon, errorMessage, isError, isEditable, action, actionHandler, tag);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SearchFormFieldViewModel)) {
            return false;
        }
        SearchFormFieldViewModel searchFormFieldViewModel = (SearchFormFieldViewModel) other;
        return Intrinsics.m123810e(this.id, searchFormFieldViewModel.id) && Intrinsics.m123810e(this.label, searchFormFieldViewModel.label) && Intrinsics.m123810e(this.value, searchFormFieldViewModel.value) && Intrinsics.m123810e(this.leftIcon, searchFormFieldViewModel.leftIcon) && Intrinsics.m123810e(this.rightIcon, searchFormFieldViewModel.rightIcon) && Intrinsics.m123810e(this.errorMessage, searchFormFieldViewModel.errorMessage) && this.isError == searchFormFieldViewModel.isError && this.isEditable == searchFormFieldViewModel.isEditable && Intrinsics.m123810e(this.action, searchFormFieldViewModel.action) && Intrinsics.m123810e(this.actionHandler, searchFormFieldViewModel.actionHandler) && Intrinsics.m123810e(this.tag, searchFormFieldViewModel.tag);
    }

    @Override // i33.InterfaceViewOnClickListenerC33595l0
    public String getErrorMessage() {
        return this.errorMessage;
    }

    @Override // i33.InterfaceViewOnClickListenerC33595l0
    @NotNull
    public String getId() {
        return this.id;
    }

    @Override // i33.InterfaceViewOnClickListenerC33595l0
    @NotNull
    public CharSequence getLabel() {
        return this.label;
    }

    @Override // i33.InterfaceViewOnClickListenerC33595l0
    public DrawableResource.ResIdHolder getLeftIcon() {
        return this.leftIcon;
    }

    @Override // i33.InterfaceViewOnClickListenerC33595l0
    public DrawableResource.ResIdHolder getRightIcon() {
        return this.rightIcon;
    }

    @Override // i33.InterfaceViewOnClickListenerC33595l0
    public CharSequence getValue() {
        return this.value;
    }

    public int hashCode() {
        int iHashCode = ((this.id.hashCode() * 31) + this.label.hashCode()) * 31;
        CharSequence charSequence = this.value;
        int iHashCode2 = (iHashCode + (charSequence == null ? 0 : charSequence.hashCode())) * 31;
        DrawableResource.ResIdHolder resIdHolder = this.leftIcon;
        int iHashCode3 = (iHashCode2 + (resIdHolder == null ? 0 : resIdHolder.hashCode())) * 31;
        DrawableResource.ResIdHolder resIdHolder2 = this.rightIcon;
        int iHashCode4 = (iHashCode3 + (resIdHolder2 == null ? 0 : resIdHolder2.hashCode())) * 31;
        String str = this.errorMessage;
        int iHashCode5 = (((((iHashCode4 + (str == null ? 0 : str.hashCode())) * 31) + Boolean.hashCode(this.isError)) * 31) + Boolean.hashCode(this.isEditable)) * 31;
        SDUISearchFormAction sDUISearchFormAction = this.action;
        int iHashCode6 = (((iHashCode5 + (sDUISearchFormAction == null ? 0 : sDUISearchFormAction.hashCode())) * 31) + this.actionHandler.hashCode()) * 31;
        SDUIImpressionAnalytics sDUIImpressionAnalytics = this.tag;
        return iHashCode6 + (sDUIImpressionAnalytics != null ? sDUIImpressionAnalytics.hashCode() : 0);
    }

    @Override // i33.InterfaceViewOnClickListenerC33595l0
    public boolean isEditable() {
        return this.isEditable;
    }

    @Override // i33.InterfaceViewOnClickListenerC33595l0
    public boolean isError() {
        return this.isError;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(@NotNull View v14) {
        Intrinsics.checkNotNullParameter(v14, "v");
        SDUISearchFormAction sDUISearchFormAction = this.action;
        if (sDUISearchFormAction != null) {
            this.actionHandler.handleAction(sDUISearchFormAction, getId());
        }
    }

    @Override // i33.InterfaceViewOnClickListenerC33595l0
    public void onTextChanged(@NotNull CharSequence text) {
        Intrinsics.checkNotNullParameter(text, "text");
    }

    @NotNull
    public String toString() {
        String str = this.id;
        CharSequence charSequence = this.label;
        CharSequence charSequence2 = this.value;
        return "SearchFormFieldViewModel(id=" + str + ", label=" + ((Object) charSequence) + ", value=" + ((Object) charSequence2) + ", leftIcon=" + this.leftIcon + ", rightIcon=" + this.rightIcon + ", errorMessage=" + this.errorMessage + ", isError=" + this.isError + ", isEditable=" + this.isEditable + ", action=" + this.action + ", actionHandler=" + this.actionHandler + ", tag=" + this.tag + ")";
    }

    @Override // kotlin.InterfaceC7551p
    public SDUIImpressionAnalytics getTag() {
        return this.tag;
    }

    public /* synthetic */ SearchFormFieldViewModel(String str, CharSequence charSequence, CharSequence charSequence2, DrawableResource.ResIdHolder resIdHolder, DrawableResource.ResIdHolder resIdHolder2, String str2, boolean z14, boolean z15, SDUISearchFormAction sDUISearchFormAction, SearchFormActionHandler searchFormActionHandler, SDUIImpressionAnalytics sDUIImpressionAnalytics, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, charSequence, charSequence2, resIdHolder, resIdHolder2, str2, z14, z15, sDUISearchFormAction, searchFormActionHandler, (i14 & 1024) != 0 ? null : sDUIImpressionAnalytics);
    }
}
