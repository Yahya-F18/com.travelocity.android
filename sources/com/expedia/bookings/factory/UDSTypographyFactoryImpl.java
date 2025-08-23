package com.expedia.bookings.factory;

import android.content.Context;
import android.view.View;
import com.expedia.android.design.component.typography.UDSTypographyListItemView;
import com.expedia.android.design.component.typography.UDSTypographyListItemViewModel;
import com.expedia.android.design.component.typography.UDSTypographyView;
import com.expedia.android.design.component.typography.UDSTypographyViewModel;
import com.expedia.bookings.data.UDSTypographyAttrs;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: UDSTypographyFactory.kt */
@Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000bH\u0016J\u0010\u0010\f\u001a\u00020\r2\u0006\u0010\n\u001a\u00020\u000bH\u0002J\u0010\u0010\u000e\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000bH\u0002R\u0014\u0010\u0002\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u000f"}, m122960d2 = {"Lcom/expedia/bookings/factory/UDSTypographyFactoryImpl;", "Lcom/expedia/bookings/factory/UDSTypographyFactory;", "context", "Landroid/content/Context;", "<init>", "(Landroid/content/Context;)V", "getContext", "()Landroid/content/Context;", "getStylizedView", "Landroid/view/View;", "data", "Lcom/expedia/bookings/data/UDSTypographyAttrs;", "getStylizedLabelView", "Lcom/expedia/android/design/component/typography/UDSTypographyView;", "getStylizedListItemView", "design_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final class UDSTypographyFactoryImpl implements UDSTypographyFactory {

    @NotNull
    private final Context context;

    public UDSTypographyFactoryImpl(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.context = context;
    }

    private final UDSTypographyView getStylizedLabelView(UDSTypographyAttrs data) {
        UDSTypographyView uDSTypographyView = new UDSTypographyView(getContext(), null);
        uDSTypographyView.setViewModel(new UDSTypographyViewModel(data, null, 2, null));
        return uDSTypographyView;
    }

    private final View getStylizedListItemView(UDSTypographyAttrs data) {
        UDSTypographyListItemView uDSTypographyListItemView = new UDSTypographyListItemView(getContext(), null);
        uDSTypographyListItemView.setViewModel(new UDSTypographyListItemViewModel(data, null, 2, null));
        return uDSTypographyListItemView;
    }

    @Override // com.expedia.bookings.factory.UDSTypographyFactory
    @NotNull
    public Context getContext() {
        return this.context;
    }

    @Override // com.expedia.bookings.factory.UDSTypographyFactory
    @NotNull
    public View getStylizedView(@NotNull UDSTypographyAttrs data) {
        Intrinsics.checkNotNullParameter(data, "data");
        return data.getListContentType() == null ? getStylizedLabelView(data) : getStylizedListItemView(data);
    }
}
