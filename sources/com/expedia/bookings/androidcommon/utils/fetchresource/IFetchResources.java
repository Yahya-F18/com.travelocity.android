package com.expedia.bookings.androidcommon.utils.fetchresource;

import android.content.SharedPreferences;
import android.content.res.ColorStateList;
import android.graphics.drawable.Drawable;
import com.expedia.cars.utils.CarConstants;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* compiled from: IFetchResources.kt */
@Metadata(m122959d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\bf\u0018\u00002\u00020\u0001J\u0012\u0010\u0002\u001a\u00020\u00032\b\b\u0001\u0010\u0004\u001a\u00020\u0003H&J\u0012\u0010\u0005\u001a\u00020\u00032\b\b\u0001\u0010\u0006\u001a\u00020\u0003H&J\u0012\u0010\u0007\u001a\u00020\u00032\b\b\u0001\u0010\b\u001a\u00020\u0003H&J\u0012\u0010\t\u001a\u00020\u00032\b\b\u0001\u0010\b\u001a\u00020\u0003H&J\u0018\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u0003H&J\u0012\u0010\u000f\u001a\u00020\u00032\b\b\u0001\u0010\b\u001a\u00020\u0003H&J\u0014\u0010\u0010\u001a\u0004\u0018\u00010\u00112\b\b\u0001\u0010\u0012\u001a\u00020\u0003H&J\u0012\u0010\u0013\u001a\u0004\u0018\u00010\u00142\u0006\u0010\u0006\u001a\u00020\u0003H&J\b\u0010\u0015\u001a\u00020\u0016H&¨\u0006\u0017"}, m122960d2 = {"Lcom/expedia/bookings/androidcommon/utils/fetchresource/IFetchResources;", "", "dimenPixelSize", "", "dimenResource", "int", "intResource", "color", "colorResource", "colorCompat", "sharedPreferences", "Landroid/content/SharedPreferences;", "name", "", "mode", "themeColor", CarConstants.KEY_DRAWABLE, "Landroid/graphics/drawable/Drawable;", "drawableResource", "colorStateList", "Landroid/content/res/ColorStateList;", "isLargeTablet", "", "AndroidCommon_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes3.dex */
public interface IFetchResources {
    int color(int colorResource);

    int colorCompat(int colorResource);

    ColorStateList colorStateList(int intResource);

    int dimenPixelSize(int dimenResource);

    Drawable drawable(int drawableResource);

    /* renamed from: int */
    int mo279873int(int intResource);

    boolean isLargeTablet();

    @NotNull
    SharedPreferences sharedPreferences(@NotNull String name, int mode);

    int themeColor(int colorResource);
}
