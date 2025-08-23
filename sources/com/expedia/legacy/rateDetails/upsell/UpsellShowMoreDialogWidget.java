package com.expedia.legacy.rateDetails.upsell;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.ScrollView;
import android.widget.TextView;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.expedia.android.design.extensions.TextViewExtensionsKt;
import com.expedia.bookings.androidcommon.extensions.StringExtensionsKt;
import com.expedia.flights.C14424R;
import com.expedia.legacy.rateDetails.upsell.fullScreenModal.view.UpsellModalAdapter;
import com.expedia.util.NotNullObservableProperty;
import com.expediagroup.p150ui.platform.mojo.protocol.model.TextNodeElement;
import java.util.List;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.MutablePropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.properties.ReadWriteProperty;
import kotlin.reflect.KProperty;
import org.jetbrains.annotations.NotNull;

/* compiled from: UpsellShowMoreDialogWidget.kt */
@Metadata(m122959d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0006\u0010\u0007J:\u0010\u0011\u001a\u00020\u00122\u0018\u0010\u0013\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0016\u0012\u0004\u0012\u00020\u00170\u00150\u00142\u0006\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\u001b2\u0006\u0010\u001c\u001a\u00020\u0017H\u0002J*\u0010\u001d\u001a\u00020\u00122\u0006\u0010\u0018\u001a\u00020\u00192\u0018\u0010\u001e\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0016\u0012\u0004\u0012\u00020\u00170\u00150\u0014H\u0002R+\u0010\n\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\t8F@FX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000e¨\u0006\u001f"}, m122960d2 = {"Lcom/expedia/legacy/rateDetails/upsell/UpsellShowMoreDialogWidget;", "Landroid/widget/ScrollView;", "context", "Landroid/content/Context;", "attrs", "Landroid/util/AttributeSet;", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "<set-?>", "Lcom/expedia/legacy/rateDetails/upsell/UpsellShowMoreDialogWidgetManager;", "manager", "getManager", "()Lcom/expedia/legacy/rateDetails/upsell/UpsellShowMoreDialogWidgetManager;", "setManager", "(Lcom/expedia/legacy/rateDetails/upsell/UpsellShowMoreDialogWidgetManager;)V", "manager$delegate", "Lkotlin/properties/ReadWriteProperty;", "setHeadingAndRecyclerView", "", "list", "", "Lkotlin/Pair;", "", "", "recyclerView", "Landroidx/recyclerview/widget/RecyclerView;", "textView", "Landroid/widget/TextView;", TextNodeElement.JSON_PROPERTY_TEXT, "setRecyclerView", "data", "flights_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes5.dex */
public final class UpsellShowMoreDialogWidget extends ScrollView {
    static final /* synthetic */ KProperty<Object>[] $$delegatedProperties = {Reflection.m123844h(new MutablePropertyReference1Impl(UpsellShowMoreDialogWidget.class, "manager", "getManager()Lcom/expedia/legacy/rateDetails/upsell/UpsellShowMoreDialogWidgetManager;", 0))};
    public static final int $stable = 8;

    /* renamed from: manager$delegate, reason: from kotlin metadata */
    @NotNull
    private final ReadWriteProperty manager;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public UpsellShowMoreDialogWidget(@NotNull Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
        this.manager = new NotNullObservableProperty<UpsellShowMoreDialogWidgetManager>() { // from class: com.expedia.legacy.rateDetails.upsell.UpsellShowMoreDialogWidget$special$$inlined$notNullAndObservable$1
            @Override // com.expedia.util.NotNullObservableProperty
            public void afterChange(UpsellShowMoreDialogWidgetManager newValue) {
                Intrinsics.checkNotNullParameter(newValue, "newValue");
                UpsellShowMoreDialogWidgetManager upsellShowMoreDialogWidgetManager = newValue;
                View viewFindViewById = this.this$0.findViewById(C14424R.id.airline_name_heading);
                Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
                TextViewExtensionsKt.setTextAndVisibility((TextView) viewFindViewById, upsellShowMoreDialogWidgetManager.getShowMoreData().getAirline());
                View viewFindViewById2 = this.this$0.findViewById(C14424R.id.fare_family_heading);
                Intrinsics.checkNotNullExpressionValue(viewFindViewById2, "findViewById(...)");
                String fareFamilyName = upsellShowMoreDialogWidgetManager.getShowMoreData().getFareFamilyName();
                Locale locale = Locale.getDefault();
                Intrinsics.checkNotNullExpressionValue(locale, "getDefault(...)");
                String lowerCase = fareFamilyName.toLowerCase(locale);
                Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
                TextViewExtensionsKt.setTextAndVisibility((TextView) viewFindViewById2, StringExtensionsKt.capitalizeWords(lowerCase));
                UpsellShowMoreDialogWidget upsellShowMoreDialogWidget = this.this$0;
                List<Pair<Integer, String>> basicAmenity = upsellShowMoreDialogWidgetManager.getBasicAmenity();
                View viewFindViewById3 = this.this$0.findViewById(C14424R.id.basic_amenity);
                Intrinsics.checkNotNullExpressionValue(viewFindViewById3, "findViewById(...)");
                View viewFindViewById4 = this.this$0.findViewById(C14424R.id.cabin_class);
                Intrinsics.checkNotNullExpressionValue(viewFindViewById4, "findViewById(...)");
                upsellShowMoreDialogWidget.setHeadingAndRecyclerView(basicAmenity, (RecyclerView) viewFindViewById3, (TextView) viewFindViewById4, upsellShowMoreDialogWidgetManager.getCabinClass());
                UpsellShowMoreDialogWidget upsellShowMoreDialogWidget2 = this.this$0;
                List<Pair<Integer, String>> includedAmenityList = upsellShowMoreDialogWidgetManager.getShowMoreData().getIncludedAmenityList();
                View viewFindViewById5 = this.this$0.findViewById(C14424R.id.included_amenity);
                Intrinsics.checkNotNullExpressionValue(viewFindViewById5, "findViewById(...)");
                View viewFindViewById6 = this.this$0.findViewById(C14424R.id.included_list_heading);
                Intrinsics.checkNotNullExpressionValue(viewFindViewById6, "findViewById(...)");
                upsellShowMoreDialogWidget2.setHeadingAndRecyclerView(includedAmenityList, (RecyclerView) viewFindViewById5, (TextView) viewFindViewById6, upsellShowMoreDialogWidgetManager.getShowMoreData().getIncludedListHeading());
                UpsellShowMoreDialogWidget upsellShowMoreDialogWidget3 = this.this$0;
                List<Pair<Integer, String>> paidAmenityList = upsellShowMoreDialogWidgetManager.getShowMoreData().getPaidAmenityList();
                View viewFindViewById7 = this.this$0.findViewById(C14424R.id.paid_amenity);
                Intrinsics.checkNotNullExpressionValue(viewFindViewById7, "findViewById(...)");
                View viewFindViewById8 = this.this$0.findViewById(C14424R.id.paid_list_heading);
                Intrinsics.checkNotNullExpressionValue(viewFindViewById8, "findViewById(...)");
                upsellShowMoreDialogWidget3.setHeadingAndRecyclerView(paidAmenityList, (RecyclerView) viewFindViewById7, (TextView) viewFindViewById8, upsellShowMoreDialogWidgetManager.getShowMoreData().getPaidListHeading());
                UpsellShowMoreDialogWidget upsellShowMoreDialogWidget4 = this.this$0;
                List<Pair<Integer, String>> notIncludedAmenityList = upsellShowMoreDialogWidgetManager.getShowMoreData().getNotIncludedAmenityList();
                View viewFindViewById9 = this.this$0.findViewById(C14424R.id.not_included_amenity);
                Intrinsics.checkNotNullExpressionValue(viewFindViewById9, "findViewById(...)");
                View viewFindViewById10 = this.this$0.findViewById(C14424R.id.not_included_list_heading);
                Intrinsics.checkNotNullExpressionValue(viewFindViewById10, "findViewById(...)");
                upsellShowMoreDialogWidget4.setHeadingAndRecyclerView(notIncludedAmenityList, (RecyclerView) viewFindViewById9, (TextView) viewFindViewById10, upsellShowMoreDialogWidgetManager.getShowMoreData().getNotIncludedHeading());
            }
        };
        View.inflate(context, C14424R.layout.upsell_show_more_dialog, this);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void setHeadingAndRecyclerView(List<Pair<Integer, String>> list, RecyclerView recyclerView, TextView textView, String text) {
        if (list.isEmpty()) {
            textView.setVisibility(8);
        } else {
            TextViewExtensionsKt.setTextAndVisibility(textView, text);
            setRecyclerView(recyclerView, list);
        }
    }

    private final void setRecyclerView(RecyclerView recyclerView, List<Pair<Integer, String>> data) {
        recyclerView.setLayoutManager(new LinearLayoutManager(getContext()));
        recyclerView.setAdapter(new UpsellModalAdapter(data));
        recyclerView.setHasFixedSize(true);
    }

    @NotNull
    public final UpsellShowMoreDialogWidgetManager getManager() {
        return (UpsellShowMoreDialogWidgetManager) this.manager.getValue(this, $$delegatedProperties[0]);
    }

    public final void setManager(@NotNull UpsellShowMoreDialogWidgetManager upsellShowMoreDialogWidgetManager) {
        Intrinsics.checkNotNullParameter(upsellShowMoreDialogWidgetManager, "<set-?>");
        this.manager.setValue(this, $$delegatedProperties[0], upsellShowMoreDialogWidgetManager);
    }
}
