package com.expedia.android.design.component;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.LinearLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.expedia.android.design.C9671R;
import com.expedia.bookings.utils.KotterKnifeKt;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.properties.ReadOnlyProperty;
import kotlin.reflect.KProperty;
import org.jetbrains.annotations.NotNull;

/* compiled from: UDSPillList.kt */
@Metadata(m122959d1 = {"\u0000K\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002*\u0001\u001b\u0018\u0000 \"2\u00020\u0001:\u0001\"B\u0019\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u000e\u0010\u0016\u001a\u00020\u00172\u0006\u0010\u0018\u001a\u00020\u0019J\b\u0010\u001d\u001a\u00020\u001eH\u0002J\b\u0010\u001f\u001a\u00020\u001eH\u0002J\b\u0010 \u001a\u00020!H\u0002R\u001b\u0010\b\u001a\u00020\t8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\n\u0010\u000bR\u001b\u0010\u000e\u001a\u00020\u000f8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0012\u0010\r\u001a\u0004\b\u0010\u0010\u0011R\u001b\u0010\u0013\u001a\u00020\u000f8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0015\u0010\r\u001a\u0004\b\u0014\u0010\u0011R\u0010\u0010\u001a\u001a\u00020\u001bX\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u001c¨\u0006#"}, m122960d2 = {"Lcom/expedia/android/design/component/UDSPillList;", "Landroid/widget/LinearLayout;", "context", "Landroid/content/Context;", "attrs", "Landroid/util/AttributeSet;", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "pillList", "Lcom/expedia/android/design/component/UDSPillRecycler;", "getPillList", "()Lcom/expedia/android/design/component/UDSPillRecycler;", "pillList$delegate", "Lkotlin/properties/ReadOnlyProperty;", "leftScrim", "Lcom/expedia/android/design/component/UDSScrim;", "getLeftScrim", "()Lcom/expedia/android/design/component/UDSScrim;", "leftScrim$delegate", "rightScrim", "getRightScrim", "rightScrim$delegate", "setListAdapter", "", "adapter", "Lcom/expedia/android/design/component/UDSPillAdapter;", "scrollListener", "com/expedia/android/design/component/UDSPillList$scrollListener$1", "Lcom/expedia/android/design/component/UDSPillList$scrollListener$1;", "getLeftScrimAlpha", "", "getRightScrimAlpha", "getPillCount", "", "Companion", "design_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes3.dex */
public final class UDSPillList extends LinearLayout {
    static final /* synthetic */ KProperty<Object>[] $$delegatedProperties = {Reflection.m123848l(new PropertyReference1Impl(UDSPillList.class, "pillList", "getPillList()Lcom/expedia/android/design/component/UDSPillRecycler;", 0)), Reflection.m123848l(new PropertyReference1Impl(UDSPillList.class, "leftScrim", "getLeftScrim()Lcom/expedia/android/design/component/UDSScrim;", 0)), Reflection.m123848l(new PropertyReference1Impl(UDSPillList.class, "rightScrim", "getRightScrim()Lcom/expedia/android/design/component/UDSScrim;", 0))};

    @NotNull
    private static final Companion Companion = new Companion(null);

    @Deprecated
    public static final float GONE_ALPHA = 0.0f;

    @Deprecated
    public static final float VISIBLE_ALPHA = 1.0f;

    /* renamed from: leftScrim$delegate, reason: from kotlin metadata */
    @NotNull
    private final ReadOnlyProperty leftScrim;

    /* renamed from: pillList$delegate, reason: from kotlin metadata */
    @NotNull
    private final ReadOnlyProperty pillList;

    /* renamed from: rightScrim$delegate, reason: from kotlin metadata */
    @NotNull
    private final ReadOnlyProperty rightScrim;

    @NotNull
    private final UDSPillList$scrollListener$1 scrollListener;

    /* compiled from: UDSPillList.kt */
    @Metadata(m122959d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\u0002\b\u0082\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0007"}, m122960d2 = {"Lcom/expedia/android/design/component/UDSPillList$Companion;", "", "<init>", "()V", "VISIBLE_ALPHA", "", "GONE_ALPHA", "design_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v7, types: [androidx.recyclerview.widget.RecyclerView$u, com.expedia.android.design.component.UDSPillList$scrollListener$1] */
    public UDSPillList(@NotNull Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
        this.pillList = KotterKnifeKt.bindView(this, C9671R.id.uds_pill_list);
        this.leftScrim = KotterKnifeKt.bindView(this, C9671R.id.uds_pill_list_left_scrim);
        this.rightScrim = KotterKnifeKt.bindView(this, C9671R.id.uds_pill_list_right_scrim);
        ?? r34 = new RecyclerView.AbstractC4683u() { // from class: com.expedia.android.design.component.UDSPillList$scrollListener$1
            @Override // androidx.recyclerview.widget.RecyclerView.AbstractC4683u
            public void onScrolled(RecyclerView recyclerView, int dx4, int dy3) {
                Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
                super.onScrolled(recyclerView, dx4, dy3);
                this.this$0.getLeftScrim().setAlpha(this.this$0.getLeftScrimAlpha());
                this.this$0.getRightScrim().setAlpha(this.this$0.getRightScrimAlpha());
            }
        };
        this.scrollListener = r34;
        View.inflate(context, C9671R.layout.uds_pill_list, this);
        getPillList().addOnScrollListener(r34);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final UDSScrim getLeftScrim() {
        return (UDSScrim) this.leftScrim.getValue(this, $$delegatedProperties[1]);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final float getLeftScrimAlpha() {
        if (getPillList().getLinearLayoutManager().findFirstVisibleItemPosition() != 0) {
            return 1.0f;
        }
        return Math.max((getPillList().getChildAt(0).getX() * (-1)) / r2.getWidth(), 0.0f);
    }

    private final int getPillCount() {
        RecyclerView.AbstractC4670h adapter = getPillList().getAdapter();
        if (adapter != null) {
            return adapter.getItemCount();
        }
        return 0;
    }

    private final UDSPillRecycler getPillList() {
        return (UDSPillRecycler) this.pillList.getValue(this, $$delegatedProperties[0]);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final UDSScrim getRightScrim() {
        return (UDSScrim) this.rightScrim.getValue(this, $$delegatedProperties[2]);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final float getRightScrimAlpha() {
        int pillCount = getPillCount() - 1;
        if (getPillList().getLinearLayoutManager().findLastVisibleItemPosition() != pillCount) {
            return 1.0f;
        }
        RecyclerView.AbstractC4667e0 abstractC4667e0FindViewHolderForAdapterPosition = getPillList().findViewHolderForAdapterPosition(pillCount);
        Intrinsics.m123812g(abstractC4667e0FindViewHolderForAdapterPosition);
        View itemView = abstractC4667e0FindViewHolderForAdapterPosition.itemView;
        Intrinsics.checkNotNullExpressionValue(itemView, "itemView");
        return Math.max(0.0f, (itemView.getRight() - getPillList().getWidth()) / itemView.getWidth());
    }

    public final void setListAdapter(@NotNull UDSPillAdapter adapter) {
        Intrinsics.checkNotNullParameter(adapter, "adapter");
        getPillList().setAdapter(adapter);
    }
}
