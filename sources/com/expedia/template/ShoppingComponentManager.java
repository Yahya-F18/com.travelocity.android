package com.expedia.template;

import com.expedia.cars.utils.CarsTestingTags;
import com.p063eg.android.core.template.models.TemplateComponent;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* compiled from: ShoppingComponentManager.kt */
@Metadata(m122959d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u0000*\b\b\u0000\u0010\u0001*\u00020\u00022\u00020\u0002J\u0015\u0010\u0003\u001a\u00028\u00002\u0006\u0010\u0004\u001a\u00020\u0005H&¢\u0006\u0002\u0010\u0006¨\u0006\u0007"}, m122960d2 = {"Lcom/expedia/template/ShoppingComponentManager;", "T", "", "getComponent", CarsTestingTags.CHECKBOX_COMPONENT, "Lcom/eg/android/core/template/models/TemplateComponent;", "(Lcom/eg/android/core/template/models/TemplateComponent;)Ljava/lang/Object;", "shopping-store_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes6.dex */
public interface ShoppingComponentManager<T> {
    @NotNull
    T getComponent(@NotNull TemplateComponent component);
}
