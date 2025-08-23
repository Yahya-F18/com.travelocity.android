package com.expedia.bookings.androidcommon.recycler.viewHolder;

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.expedia.android.design.component.UDSMessagingCard;
import com.expedia.bookings.androidcommon.C10001R;
import com.expedia.bookings.utils.KotterKnifeKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.properties.ReadOnlyProperty;
import kotlin.reflect.KProperty;
import org.jetbrains.annotations.NotNull;

/* compiled from: UDSMessagingCardViewHolder.kt */
@Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0017\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u001b\u0010\u000b\u001a\u00020\u00068FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\u0007\u0010\b\u001a\u0004\b\t\u0010\n¨\u0006\f"}, m122960d2 = {"Lcom/expedia/bookings/androidcommon/recycler/viewHolder/UDSMessagingCardViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$e0;", "Landroid/view/View;", "root", "<init>", "(Landroid/view/View;)V", "Lcom/expedia/android/design/component/UDSMessagingCard;", "messagingCard$delegate", "Lkotlin/properties/ReadOnlyProperty;", "getMessagingCard", "()Lcom/expedia/android/design/component/UDSMessagingCard;", "messagingCard", "AndroidCommon_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes3.dex */
public class UDSMessagingCardViewHolder extends RecyclerView.AbstractC4667e0 {
    static final /* synthetic */ KProperty<Object>[] $$delegatedProperties = {Reflection.m123848l(new PropertyReference1Impl(UDSMessagingCardViewHolder.class, "messagingCard", "getMessagingCard()Lcom/expedia/android/design/component/UDSMessagingCard;", 0))};
    public static final int $stable = 8;

    /* renamed from: messagingCard$delegate, reason: from kotlin metadata */
    @NotNull
    private final ReadOnlyProperty messagingCard;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public UDSMessagingCardViewHolder(@NotNull View root) {
        super(root);
        Intrinsics.checkNotNullParameter(root, "root");
        this.messagingCard = KotterKnifeKt.bindView(this, C10001R.id.messaging_card);
    }

    @NotNull
    public final UDSMessagingCard getMessagingCard() {
        return (UDSMessagingCard) this.messagingCard.getValue(this, $$delegatedProperties[0]);
    }
}
