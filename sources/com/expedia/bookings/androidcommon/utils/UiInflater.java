package com.expedia.bookings.androidcommon.utils;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import com.expediagroup.p150ui.platform.mojo.protocol.model.LocalState;
import java.lang.reflect.InvocationTargetException;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: UiInflater.kt */
@Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\t\b\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0016\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tJ&\u0010\u0004\u001a\u00020\u0005\"\b\b\u0000\u0010\n*\u00020\u00052\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u0002H\n0\f2\u0006\u0010\u0006\u001a\u00020\u0007¨\u0006\r"}, m122960d2 = {"Lcom/expedia/bookings/androidcommon/utils/UiInflater;", "", "<init>", "()V", "createAndGetView", "Landroid/view/View;", LocalState.JSON_PROPERTY_PARENT, "Landroid/view/ViewGroup;", "layoutResource", "", "T", "className", "Ljava/lang/Class;", "AndroidCommon_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes3.dex */
public final class UiInflater {
    public static final int $stable = 0;

    @NotNull
    public final View createAndGetView(@NotNull ViewGroup parent, int layoutResource) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        View viewInflate = C10637Ui.inflate(layoutResource, parent, false);
        Intrinsics.checkNotNullExpressionValue(viewInflate, "inflate(...)");
        return viewInflate;
    }

    @NotNull
    public final <T extends View> View createAndGetView(@NotNull Class<T> className, @NotNull ViewGroup parent) throws IllegalAccessException, InstantiationException, IllegalArgumentException, InvocationTargetException {
        Intrinsics.checkNotNullParameter(className, "className");
        Intrinsics.checkNotNullParameter(parent, "parent");
        T tNewInstance = className.getConstructor(Context.class, AttributeSet.class).newInstance(parent.getContext(), null);
        Intrinsics.checkNotNullExpressionValue(tNewInstance, "newInstance(...)");
        return tNewInstance;
    }
}
