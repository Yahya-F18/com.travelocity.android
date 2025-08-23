package com.expedia.bookings.androidcommon.cleanlinessPractices.recyclerview;

import android.widget.TextView;
import com.expedia.android.design.extensions.TextViewExtensionsKt;
import com.expedia.bookings.androidcommon.recycler.viewHolder.EGViewHolder;
import com.expedia.bookings.data.hotels.CleanlinessSection;
import com.expedia.bookings.data.hotels.ViewHolderData;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: CleanlinessAndSafetyFooterViewHolder.kt */
@Metadata(m122959d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0012\u0010\u0006\u001a\u00020\u00072\b\u0010\b\u001a\u0004\u0018\u00010\tH\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\n"}, m122960d2 = {"Lcom/expedia/bookings/androidcommon/cleanlinessPractices/recyclerview/CleanlinessAndSafetyFooterViewHolder;", "Lcom/expedia/bookings/androidcommon/recycler/viewHolder/EGViewHolder;", "textView", "Landroid/widget/TextView;", "<init>", "(Landroid/widget/TextView;)V", "bindData", "", "viewHolderData", "Lcom/expedia/bookings/data/hotels/ViewHolderData;", "AndroidCommon_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes3.dex */
public final class CleanlinessAndSafetyFooterViewHolder extends EGViewHolder {
    public static final int $stable = 8;

    @NotNull
    private final TextView textView;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CleanlinessAndSafetyFooterViewHolder(@NotNull TextView textView) {
        super(textView);
        Intrinsics.checkNotNullParameter(textView, "textView");
        this.textView = textView;
    }

    @Override // com.expedia.bookings.androidcommon.recycler.viewHolder.EGViewHolder
    public void bindData(ViewHolderData viewHolderData) {
        if (viewHolderData instanceof CleanlinessSection.FooterSection) {
            TextViewExtensionsKt.setTextAndVisibility(this.textView, ((CleanlinessSection.FooterSection) viewHolderData).getFooterLabel());
        }
    }
}
