package jb3;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.drawable.Drawable;
import com.expedia.cars.utils.CarConstants;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import p005a3.C0149a;

/* compiled from: ContextExtensions.kt */
@Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001d\u0010\b\u001a\u0004\u0018\u00010\u0007*\u00020\u00042\b\b\u0001\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\b\u0010\tJ\u001d\u0010\u000b\u001a\u0004\u0018\u00010\n*\u00020\u00042\b\b\u0001\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u000b\u0010\fJ\u001b\u0010\u000e\u001a\u00020\u0005*\u00020\u00042\b\b\u0001\u0010\r\u001a\u00020\u0005¢\u0006\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, m122960d2 = {"Ljb3/b;", "", "<init>", "()V", "Landroid/content/Context;", "", CarConstants.KEY_DRAWABLE, "Landroid/graphics/drawable/Drawable;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Landroid/content/Context;I)Landroid/graphics/drawable/Drawable;", "Landroid/content/res/ColorStateList;", "b", "(Landroid/content/Context;I)Landroid/content/res/ColorStateList;", "color", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Landroid/content/Context;I)I", "core_travelocityRelease"}, m122961k = 1, m122962mv = {1, 9, 0}, m122964xi = 48)
/* renamed from: jb3.b */
/* loaded from: classes7.dex */
public final class C36373b {

    /* renamed from: a */
    @NotNull
    public static final C36373b f139656a = new C36373b();

    /* renamed from: a */
    public final int m108747a(@NotNull Context context, int i14) {
        Intrinsics.checkNotNullParameter(context, "<this>");
        return C0149a.getColor(context, i14);
    }

    /* renamed from: b */
    public final ColorStateList m108748b(@NotNull Context context, int i14) {
        Intrinsics.checkNotNullParameter(context, "<this>");
        return C0149a.getColorStateList(context, i14);
    }

    /* renamed from: c */
    public final Drawable m108749c(@NotNull Context context, int i14) {
        Intrinsics.checkNotNullParameter(context, "<this>");
        return C0149a.getDrawable(context, i14);
    }
}
