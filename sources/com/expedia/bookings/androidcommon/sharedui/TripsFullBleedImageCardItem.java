package com.expedia.bookings.androidcommon.sharedui;

import com.expedia.bookings.androidcommon.action.NavigateToTripsScreenAction;
import java.util.List;
import jb2.InterfaceC36371a;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import rr1.IconVO;

/* compiled from: TripsFullBleedImageCardItem.kt */
@Metadata(m122959d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\f\b\u0087\b\u0018\u00002\u00020\u0001BC\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0002\u0012\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u0007\u0012\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000e\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u000e\u0010\u000fJ\u0012\u0010\u0010\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0010\u0010\u000fJ\u0012\u0010\u0011\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0011\u0010\u000fJ\u0010\u0010\u0012\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0012\u0010\u000fJ\u0016\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\b0\u0007HÆ\u0003¢\u0006\u0004\b\u0013\u0010\u0014J\u0010\u0010\u0015\u001a\u00020\nHÆ\u0003¢\u0006\u0004\b\u0015\u0010\u0016JV\u0010\u0017\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00022\b\b\u0002\u0010\u0006\u001a\u00020\u00022\u000e\b\u0002\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u00072\b\b\u0002\u0010\u000b\u001a\u00020\nHÆ\u0001¢\u0006\u0004\b\u0017\u0010\u0018J\u0010\u0010\u0019\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0019\u0010\u000fJ\u0010\u0010\u001b\u001a\u00020\u001aHÖ\u0001¢\u0006\u0004\b\u001b\u0010\u001cJ\u001a\u0010 \u001a\u00020\u001f2\b\u0010\u001e\u001a\u0004\u0018\u00010\u001dHÖ\u0003¢\u0006\u0004\b \u0010!R\u001a\u0010\u0003\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0003\u0010\"\u001a\u0004\b#\u0010\u000fR\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0004\u0010\"\u001a\u0004\b$\u0010\u000fR\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0005\u0010\"\u001a\u0004\b%\u0010\u000fR\u001a\u0010\u0006\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0006\u0010\"\u001a\u0004\b&\u0010\u000fR \u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u00078\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\t\u0010'\u001a\u0004\b(\u0010\u0014R\u0017\u0010\u000b\u001a\u00020\n8\u0006¢\u0006\f\n\u0004\b\u000b\u0010)\u001a\u0004\b*\u0010\u0016¨\u0006+"}, m122960d2 = {"Lcom/expedia/bookings/androidcommon/sharedui/TripsFullBleedImageCardItem;", "Ljb2/a;", "", "title", "subtitle1", "subtitle2", "imageUrl", "", "Lrr1/c;", "icons", "Lcom/expedia/bookings/androidcommon/action/NavigateToTripsScreenAction;", "action", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Lcom/expedia/bookings/androidcommon/action/NavigateToTripsScreenAction;)V", "component1", "()Ljava/lang/String;", "component2", "component3", "component4", "component5", "()Ljava/util/List;", "component6", "()Lcom/expedia/bookings/androidcommon/action/NavigateToTripsScreenAction;", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Lcom/expedia/bookings/androidcommon/action/NavigateToTripsScreenAction;)Lcom/expedia/bookings/androidcommon/sharedui/TripsFullBleedImageCardItem;", "toString", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getTitle", "getSubtitle1", "getSubtitle2", "getImageUrl", "Ljava/util/List;", "getIcons", "Lcom/expedia/bookings/androidcommon/action/NavigateToTripsScreenAction;", "getAction", "AndroidCommon_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes3.dex */
public final /* data */ class TripsFullBleedImageCardItem implements InterfaceC36371a {
    public static final int $stable = 0;

    @NotNull
    private final NavigateToTripsScreenAction action;

    @NotNull
    private final List<IconVO> icons;

    @NotNull
    private final String imageUrl;
    private final String subtitle1;
    private final String subtitle2;

    @NotNull
    private final String title;

    public TripsFullBleedImageCardItem(@NotNull String title, String str, String str2, @NotNull String imageUrl, @NotNull List<IconVO> icons, @NotNull NavigateToTripsScreenAction action) {
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(imageUrl, "imageUrl");
        Intrinsics.checkNotNullParameter(icons, "icons");
        Intrinsics.checkNotNullParameter(action, "action");
        this.title = title;
        this.subtitle1 = str;
        this.subtitle2 = str2;
        this.imageUrl = imageUrl;
        this.icons = icons;
        this.action = action;
    }

    public static /* synthetic */ TripsFullBleedImageCardItem copy$default(TripsFullBleedImageCardItem tripsFullBleedImageCardItem, String str, String str2, String str3, String str4, List list, NavigateToTripsScreenAction navigateToTripsScreenAction, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            str = tripsFullBleedImageCardItem.title;
        }
        if ((i14 & 2) != 0) {
            str2 = tripsFullBleedImageCardItem.subtitle1;
        }
        if ((i14 & 4) != 0) {
            str3 = tripsFullBleedImageCardItem.subtitle2;
        }
        if ((i14 & 8) != 0) {
            str4 = tripsFullBleedImageCardItem.imageUrl;
        }
        if ((i14 & 16) != 0) {
            list = tripsFullBleedImageCardItem.icons;
        }
        if ((i14 & 32) != 0) {
            navigateToTripsScreenAction = tripsFullBleedImageCardItem.action;
        }
        List list2 = list;
        NavigateToTripsScreenAction navigateToTripsScreenAction2 = navigateToTripsScreenAction;
        return tripsFullBleedImageCardItem.copy(str, str2, str3, str4, list2, navigateToTripsScreenAction2);
    }

    @NotNull
    /* renamed from: component1, reason: from getter */
    public final String getTitle() {
        return this.title;
    }

    /* renamed from: component2, reason: from getter */
    public final String getSubtitle1() {
        return this.subtitle1;
    }

    /* renamed from: component3, reason: from getter */
    public final String getSubtitle2() {
        return this.subtitle2;
    }

    @NotNull
    /* renamed from: component4, reason: from getter */
    public final String getImageUrl() {
        return this.imageUrl;
    }

    @NotNull
    public final List<IconVO> component5() {
        return this.icons;
    }

    @NotNull
    /* renamed from: component6, reason: from getter */
    public final NavigateToTripsScreenAction getAction() {
        return this.action;
    }

    @NotNull
    public final TripsFullBleedImageCardItem copy(@NotNull String title, String subtitle1, String subtitle2, @NotNull String imageUrl, @NotNull List<IconVO> icons, @NotNull NavigateToTripsScreenAction action) {
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(imageUrl, "imageUrl");
        Intrinsics.checkNotNullParameter(icons, "icons");
        Intrinsics.checkNotNullParameter(action, "action");
        return new TripsFullBleedImageCardItem(title, subtitle1, subtitle2, imageUrl, icons, action);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof TripsFullBleedImageCardItem)) {
            return false;
        }
        TripsFullBleedImageCardItem tripsFullBleedImageCardItem = (TripsFullBleedImageCardItem) other;
        return Intrinsics.m123810e(this.title, tripsFullBleedImageCardItem.title) && Intrinsics.m123810e(this.subtitle1, tripsFullBleedImageCardItem.subtitle1) && Intrinsics.m123810e(this.subtitle2, tripsFullBleedImageCardItem.subtitle2) && Intrinsics.m123810e(this.imageUrl, tripsFullBleedImageCardItem.imageUrl) && Intrinsics.m123810e(this.icons, tripsFullBleedImageCardItem.icons) && Intrinsics.m123810e(this.action, tripsFullBleedImageCardItem.action);
    }

    @NotNull
    public final NavigateToTripsScreenAction getAction() {
        return this.action;
    }

    @Override // jb2.InterfaceC36371a
    @NotNull
    public List<IconVO> getIcons() {
        return this.icons;
    }

    @Override // jb2.InterfaceC36371a
    @NotNull
    public String getImageUrl() {
        return this.imageUrl;
    }

    @Override // jb2.InterfaceC36371a
    public String getSubtitle1() {
        return this.subtitle1;
    }

    @Override // jb2.InterfaceC36371a
    public String getSubtitle2() {
        return this.subtitle2;
    }

    @Override // jb2.InterfaceC36371a
    @NotNull
    public String getTitle() {
        return this.title;
    }

    public int hashCode() {
        int iHashCode = this.title.hashCode() * 31;
        String str = this.subtitle1;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.subtitle2;
        return ((((((iHashCode2 + (str2 != null ? str2.hashCode() : 0)) * 31) + this.imageUrl.hashCode()) * 31) + this.icons.hashCode()) * 31) + this.action.hashCode();
    }

    @NotNull
    public String toString() {
        return "TripsFullBleedImageCardItem(title=" + this.title + ", subtitle1=" + this.subtitle1 + ", subtitle2=" + this.subtitle2 + ", imageUrl=" + this.imageUrl + ", icons=" + this.icons + ", action=" + this.action + ")";
    }

    public /* synthetic */ TripsFullBleedImageCardItem(String str, String str2, String str3, String str4, List list, NavigateToTripsScreenAction navigateToTripsScreenAction, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, (i14 & 4) != 0 ? null : str3, str4, list, navigateToTripsScreenAction);
    }
}
