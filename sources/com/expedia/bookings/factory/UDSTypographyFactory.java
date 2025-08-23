package com.expedia.bookings.factory;

import android.content.Context;
import android.view.View;
import com.expedia.bookings.data.UDSTypographyAttrs;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* compiled from: UDSTypographyFactory.kt */
@Metadata(m122959d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tH&R\u0012\u0010\u0002\u001a\u00020\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005¨\u0006\n"}, m122960d2 = {"Lcom/expedia/bookings/factory/UDSTypographyFactory;", "", "context", "Landroid/content/Context;", "getContext", "()Landroid/content/Context;", "getStylizedView", "Landroid/view/View;", "data", "Lcom/expedia/bookings/data/UDSTypographyAttrs;", "design_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public interface UDSTypographyFactory {
    @NotNull
    Context getContext();

    @NotNull
    View getStylizedView(@NotNull UDSTypographyAttrs data);
}
