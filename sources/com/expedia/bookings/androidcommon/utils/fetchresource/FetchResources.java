package com.expedia.bookings.androidcommon.utils.fetchresource;

import android.content.Context;
import android.content.SharedPreferences;
import android.content.res.ColorStateList;
import android.graphics.drawable.Drawable;
import android.util.DisplayMetrics;
import com.expedia.bookings.androidcommon.utils.C10637Ui;
import com.expedia.bookings.androidcommon.utils.DeviceUtils;
import com.expedia.cars.utils.CarConstants;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import p005a3.C0149a;

/* compiled from: FetchResources.kt */
@Metadata(m122959d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u0013\b\u0007\u0012\b\b\u0001\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\tH\u0016J\u0010\u0010\u000b\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\tH\u0016J\u0010\u0010\r\u001a\u00020\t2\u0006\u0010\u000e\u001a\u00020\tH\u0016J\u0010\u0010\u000f\u001a\u00020\t2\u0006\u0010\u000e\u001a\u00020\tH\u0016J\u0018\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\tH\u0016J\u0010\u0010\u0015\u001a\u00020\t2\u0006\u0010\u000e\u001a\u00020\tH\u0016J\u0012\u0010\u0016\u001a\u0004\u0018\u00010\u00172\u0006\u0010\u0018\u001a\u00020\tH\u0016J\u0012\u0010\u0019\u001a\u0004\u0018\u00010\u001a2\u0006\u0010\f\u001a\u00020\tH\u0016J\u0006\u0010\u001b\u001a\u00020\u001cJ\b\u0010\u001d\u001a\u00020\u001eH\u0016R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u001f"}, m122960d2 = {"Lcom/expedia/bookings/androidcommon/utils/fetchresource/FetchResources;", "Lcom/expedia/bookings/androidcommon/utils/fetchresource/IFetchResources;", "context", "Landroid/content/Context;", "<init>", "(Landroid/content/Context;)V", "getContext", "()Landroid/content/Context;", "dimenPixelSize", "", "dimenResource", "int", "intResource", "color", "colorResource", "colorCompat", "sharedPreferences", "Landroid/content/SharedPreferences;", "name", "", "mode", "themeColor", CarConstants.KEY_DRAWABLE, "Landroid/graphics/drawable/Drawable;", "drawableResource", "colorStateList", "Landroid/content/res/ColorStateList;", "getDisplayMetrics", "Landroid/util/DisplayMetrics;", "isLargeTablet", "", "AndroidCommon_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes3.dex */
public final class FetchResources implements IFetchResources {
    public static final int $stable = 8;

    @NotNull
    private final Context context;

    public FetchResources(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.context = context;
    }

    @Override // com.expedia.bookings.androidcommon.utils.fetchresource.IFetchResources
    public int color(int colorResource) {
        return this.context.getColor(colorResource);
    }

    @Override // com.expedia.bookings.androidcommon.utils.fetchresource.IFetchResources
    public int colorCompat(int colorResource) {
        return C0149a.getColor(this.context, colorResource);
    }

    @Override // com.expedia.bookings.androidcommon.utils.fetchresource.IFetchResources
    public ColorStateList colorStateList(int intResource) {
        return C0149a.getColorStateList(this.context, intResource);
    }

    @Override // com.expedia.bookings.androidcommon.utils.fetchresource.IFetchResources
    public int dimenPixelSize(int dimenResource) {
        return this.context.getResources().getDimensionPixelSize(dimenResource);
    }

    @Override // com.expedia.bookings.androidcommon.utils.fetchresource.IFetchResources
    public Drawable drawable(int drawableResource) {
        return C0149a.getDrawable(this.context, drawableResource);
    }

    @NotNull
    public final Context getContext() {
        return this.context;
    }

    @NotNull
    public final DisplayMetrics getDisplayMetrics() {
        DisplayMetrics displayMetrics = this.context.getResources().getDisplayMetrics();
        Intrinsics.checkNotNullExpressionValue(displayMetrics, "getDisplayMetrics(...)");
        return displayMetrics;
    }

    @Override // com.expedia.bookings.androidcommon.utils.fetchresource.IFetchResources
    /* renamed from: int, reason: not valid java name */
    public int mo279873int(int intResource) {
        return this.context.getResources().getInteger(intResource);
    }

    @Override // com.expedia.bookings.androidcommon.utils.fetchresource.IFetchResources
    public boolean isLargeTablet() {
        return DeviceUtils.isTablet(this.context) && getDisplayMetrics().widthPixels >= 1200;
    }

    @Override // com.expedia.bookings.androidcommon.utils.fetchresource.IFetchResources
    @NotNull
    public SharedPreferences sharedPreferences(@NotNull String name, int mode) {
        Intrinsics.checkNotNullParameter(name, "name");
        SharedPreferences sharedPreferences = this.context.getSharedPreferences(name, mode);
        Intrinsics.checkNotNullExpressionValue(sharedPreferences, "getSharedPreferences(...)");
        return sharedPreferences;
    }

    @Override // com.expedia.bookings.androidcommon.utils.fetchresource.IFetchResources
    public int themeColor(int colorResource) {
        return C10637Ui.obtainThemeColor(this.context, colorResource);
    }
}
