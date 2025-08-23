package com.expedia.bookings.shared.data;

import android.view.View;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.expedia.bookings.androidcommon.utils.LaunchDataItem;
import com.expediagroup.p150ui.platform.mojo.protocol.model.TextNodeElement;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: LaunchTextDataItem.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\r\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\b\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0087\b\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\r\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u000f\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\u000f\u0010\u0010J$\u0010\u0011\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u0004HÆ\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0014\u001a\u00020\u0013HÖ\u0001¢\u0006\u0004\b\u0014\u0010\u0015J\u0010\u0010\u0016\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u0016\u0010\u0010J\u001a\u0010\u001a\u001a\u00020\u00192\b\u0010\u0018\u001a\u0004\u0018\u00010\u0017HÖ\u0003¢\u0006\u0004\b\u001a\u0010\u001bR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u001c\u001a\u0004\b\u001d\u0010\u000eR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u001e\u001a\u0004\b\u001f\u0010\u0010¨\u0006 "}, m122960d2 = {"Lcom/expedia/bookings/shared/data/LaunchTextDataItem;", "Lcom/expedia/bookings/androidcommon/utils/LaunchDataItem;", "", TextNodeElement.JSON_PROPERTY_TEXT, "", "id", "<init>", "(Ljava/lang/CharSequence;I)V", "Landroidx/recyclerview/widget/RecyclerView$e0;", "viewHolder", "", "bindData", "(Landroidx/recyclerview/widget/RecyclerView$e0;)V", "component1", "()Ljava/lang/CharSequence;", "component2", "()I", "copy", "(Ljava/lang/CharSequence;I)Lcom/expedia/bookings/shared/data/LaunchTextDataItem;", "", "toString", "()Ljava/lang/String;", "hashCode", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/CharSequence;", "getText", "I", "getId", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public final /* data */ class LaunchTextDataItem extends LaunchDataItem {
    public static final int $stable = 8;
    private final int id;

    @NotNull
    private final CharSequence text;

    public /* synthetic */ LaunchTextDataItem(CharSequence charSequence, int i14, int i15, DefaultConstructorMarker defaultConstructorMarker) {
        this(charSequence, (i15 & 2) != 0 ? LaunchDataItem.SECTION_HEADER_VIEW : i14);
    }

    public static /* synthetic */ LaunchTextDataItem copy$default(LaunchTextDataItem launchTextDataItem, CharSequence charSequence, int i14, int i15, Object obj) {
        if ((i15 & 1) != 0) {
            charSequence = launchTextDataItem.text;
        }
        if ((i15 & 2) != 0) {
            i14 = launchTextDataItem.id;
        }
        return launchTextDataItem.copy(charSequence, i14);
    }

    @Override // com.expedia.bookings.androidcommon.utils.LaunchDataItem
    public void bindData(@NotNull RecyclerView.AbstractC4667e0 viewHolder) {
        Intrinsics.checkNotNullParameter(viewHolder, "viewHolder");
        View itemView = viewHolder.itemView;
        Intrinsics.checkNotNullExpressionValue(itemView, "itemView");
        if (itemView instanceof TextView) {
            ((TextView) itemView).setText(this.text);
        }
    }

    @NotNull
    /* renamed from: component1, reason: from getter */
    public final CharSequence getText() {
        return this.text;
    }

    /* renamed from: component2, reason: from getter */
    public final int getId() {
        return this.id;
    }

    @NotNull
    public final LaunchTextDataItem copy(@NotNull CharSequence text, int id4) {
        Intrinsics.checkNotNullParameter(text, "text");
        return new LaunchTextDataItem(text, id4);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof LaunchTextDataItem)) {
            return false;
        }
        LaunchTextDataItem launchTextDataItem = (LaunchTextDataItem) other;
        return Intrinsics.m123810e(this.text, launchTextDataItem.text) && this.id == launchTextDataItem.id;
    }

    public final int getId() {
        return this.id;
    }

    @NotNull
    public final CharSequence getText() {
        return this.text;
    }

    public int hashCode() {
        return (this.text.hashCode() * 31) + Integer.hashCode(this.id);
    }

    @NotNull
    public String toString() {
        CharSequence charSequence = this.text;
        return "LaunchTextDataItem(text=" + ((Object) charSequence) + ", id=" + this.id + ")";
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LaunchTextDataItem(@NotNull CharSequence text, int i14) {
        super(i14);
        Intrinsics.checkNotNullParameter(text, "text");
        this.text = text;
        this.id = i14;
    }
}
