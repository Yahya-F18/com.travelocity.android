package com.expedia.bookings.sdui;

import android.view.View;
import b53.InterfaceC6048e;
import com.expedia.bookings.data.DrawableResource;
import com.expediagroup.p150ui.platform.mojo.protocol.model.IconElement;
import com.expediagroup.p150ui.platform.mojo.protocol.model.TextNodeElement;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: TripsTypographyInlineTextItem.kt */
@Metadata(m122959d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\r\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\n\b\u0087\b\u0018\u00002\u00020\u0001B+\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u000b\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\r\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\r\u0010\fJ\u0012\u0010\u000e\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0004\b\u000e\u0010\u000fJ\u0012\u0010\u0010\u001a\u0004\u0018\u00010\u0007HÆ\u0003¢\u0006\u0004\b\u0010\u0010\u0011J<\u0010\u0012\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u00022\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0007HÆ\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u0010\u0010\u0015\u001a\u00020\u0014HÖ\u0001¢\u0006\u0004\b\u0015\u0010\u0016J\u0010\u0010\u0018\u001a\u00020\u0017HÖ\u0001¢\u0006\u0004\b\u0018\u0010\u0019J\u001a\u0010\u001d\u001a\u00020\u001c2\b\u0010\u001b\u001a\u0004\u0018\u00010\u001aHÖ\u0003¢\u0006\u0004\b\u001d\u0010\u001eR\u001a\u0010\u0003\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u001f\u001a\u0004\b \u0010\fR\u001a\u0010\u0004\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u001f\u001a\u0004\b!\u0010\fR\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0006\u0010\"\u001a\u0004\b#\u0010\u000fR\u001c\u0010\b\u001a\u0004\u0018\u00010\u00078\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\b\u0010$\u001a\u0004\b%\u0010\u0011¨\u0006&"}, m122960d2 = {"Lcom/expedia/bookings/sdui/TripsTypographyInlineTextItem;", "Lb53/e;", "", TextNodeElement.JSON_PROPERTY_TEXT, "contentDescription", "Lcom/expedia/bookings/data/DrawableResource$ResIdHolder;", IconElement.JSON_PROPERTY_ICON, "Landroid/view/View$OnClickListener;", "clickListener", "<init>", "(Ljava/lang/CharSequence;Ljava/lang/CharSequence;Lcom/expedia/bookings/data/DrawableResource$ResIdHolder;Landroid/view/View$OnClickListener;)V", "component1", "()Ljava/lang/CharSequence;", "component2", "component3", "()Lcom/expedia/bookings/data/DrawableResource$ResIdHolder;", "component4", "()Landroid/view/View$OnClickListener;", "copy", "(Ljava/lang/CharSequence;Ljava/lang/CharSequence;Lcom/expedia/bookings/data/DrawableResource$ResIdHolder;Landroid/view/View$OnClickListener;)Lcom/expedia/bookings/sdui/TripsTypographyInlineTextItem;", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/CharSequence;", "getText", "getContentDescription", "Lcom/expedia/bookings/data/DrawableResource$ResIdHolder;", "getIcon", "Landroid/view/View$OnClickListener;", "getClickListener", "trips_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes3.dex */
public final /* data */ class TripsTypographyInlineTextItem implements InterfaceC6048e {
    public static final int $stable = 8;
    private final View.OnClickListener clickListener;

    @NotNull
    private final CharSequence contentDescription;
    private final DrawableResource.ResIdHolder icon;

    @NotNull
    private final CharSequence text;

    public TripsTypographyInlineTextItem(@NotNull CharSequence text, @NotNull CharSequence contentDescription, DrawableResource.ResIdHolder resIdHolder, View.OnClickListener onClickListener) {
        Intrinsics.checkNotNullParameter(text, "text");
        Intrinsics.checkNotNullParameter(contentDescription, "contentDescription");
        this.text = text;
        this.contentDescription = contentDescription;
        this.icon = resIdHolder;
        this.clickListener = onClickListener;
    }

    public static /* synthetic */ TripsTypographyInlineTextItem copy$default(TripsTypographyInlineTextItem tripsTypographyInlineTextItem, CharSequence charSequence, CharSequence charSequence2, DrawableResource.ResIdHolder resIdHolder, View.OnClickListener onClickListener, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            charSequence = tripsTypographyInlineTextItem.text;
        }
        if ((i14 & 2) != 0) {
            charSequence2 = tripsTypographyInlineTextItem.contentDescription;
        }
        if ((i14 & 4) != 0) {
            resIdHolder = tripsTypographyInlineTextItem.icon;
        }
        if ((i14 & 8) != 0) {
            onClickListener = tripsTypographyInlineTextItem.clickListener;
        }
        return tripsTypographyInlineTextItem.copy(charSequence, charSequence2, resIdHolder, onClickListener);
    }

    @NotNull
    /* renamed from: component1, reason: from getter */
    public final CharSequence getText() {
        return this.text;
    }

    @NotNull
    /* renamed from: component2, reason: from getter */
    public final CharSequence getContentDescription() {
        return this.contentDescription;
    }

    /* renamed from: component3, reason: from getter */
    public final DrawableResource.ResIdHolder getIcon() {
        return this.icon;
    }

    /* renamed from: component4, reason: from getter */
    public final View.OnClickListener getClickListener() {
        return this.clickListener;
    }

    @NotNull
    public final TripsTypographyInlineTextItem copy(@NotNull CharSequence text, @NotNull CharSequence contentDescription, DrawableResource.ResIdHolder icon, View.OnClickListener clickListener) {
        Intrinsics.checkNotNullParameter(text, "text");
        Intrinsics.checkNotNullParameter(contentDescription, "contentDescription");
        return new TripsTypographyInlineTextItem(text, contentDescription, icon, clickListener);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof TripsTypographyInlineTextItem)) {
            return false;
        }
        TripsTypographyInlineTextItem tripsTypographyInlineTextItem = (TripsTypographyInlineTextItem) other;
        return Intrinsics.m123810e(this.text, tripsTypographyInlineTextItem.text) && Intrinsics.m123810e(this.contentDescription, tripsTypographyInlineTextItem.contentDescription) && Intrinsics.m123810e(this.icon, tripsTypographyInlineTextItem.icon) && Intrinsics.m123810e(this.clickListener, tripsTypographyInlineTextItem.clickListener);
    }

    @Override // b53.InterfaceC6048e
    public View.OnClickListener getClickListener() {
        return this.clickListener;
    }

    @Override // b53.InterfaceC6048e
    @NotNull
    public CharSequence getContentDescription() {
        return this.contentDescription;
    }

    @Override // b53.InterfaceC6048e
    public DrawableResource.ResIdHolder getIcon() {
        return this.icon;
    }

    @Override // b53.InterfaceC6048e
    @NotNull
    public CharSequence getText() {
        return this.text;
    }

    public int hashCode() {
        int iHashCode = ((this.text.hashCode() * 31) + this.contentDescription.hashCode()) * 31;
        DrawableResource.ResIdHolder resIdHolder = this.icon;
        int iHashCode2 = (iHashCode + (resIdHolder == null ? 0 : resIdHolder.hashCode())) * 31;
        View.OnClickListener onClickListener = this.clickListener;
        return iHashCode2 + (onClickListener != null ? onClickListener.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        CharSequence charSequence = this.text;
        CharSequence charSequence2 = this.contentDescription;
        return "TripsTypographyInlineTextItem(text=" + ((Object) charSequence) + ", contentDescription=" + ((Object) charSequence2) + ", icon=" + this.icon + ", clickListener=" + this.clickListener + ")";
    }
}
