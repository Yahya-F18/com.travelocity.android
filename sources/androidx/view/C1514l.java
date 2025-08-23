package androidx.view;

import android.content.res.Resources;
import android.graphics.Color;
import android.view.View;
import android.view.Window;
import androidx.view.C1529x;
import com.expedia.bookings.data.SuggestionResultType;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.JvmName;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* compiled from: EdgeToEdge.kt */
@Metadata(m122959d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a'\u0010\u0005\u001a\u00020\u0004*\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00012\b\b\u0002\u0010\u0003\u001a\u00020\u0001H\u0007¢\u0006\u0004\b\u0005\u0010\u0006\" \u0010\r\u001a\u00020\u00078\u0000X\u0081\u0004¢\u0006\u0012\n\u0004\b\u0005\u0010\b\u0012\u0004\b\u000b\u0010\f\u001a\u0004\b\t\u0010\n\" \u0010\u0011\u001a\u00020\u00078\u0000X\u0081\u0004¢\u0006\u0012\n\u0004\b\u000e\u0010\b\u0012\u0004\b\u0010\u0010\f\u001a\u0004\b\u000f\u0010\n\"\u0018\u0010\u0015\u001a\u0004\u0018\u00010\u00128\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0013\u0010\u0014¨\u0006\u0016"}, m122960d2 = {"Landroidx/activity/ComponentActivity;", "Landroidx/activity/x;", "statusBarStyle", "navigationBarStyle", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Landroidx/activity/ComponentActivity;Landroidx/activity/x;Landroidx/activity/x;)V", "", "I", "getDefaultLightScrim", "()I", "getDefaultLightScrim$annotations", "()V", "DefaultLightScrim", "b", "getDefaultDarkScrim", "getDefaultDarkScrim$annotations", "DefaultDarkScrim", "Landroidx/activity/n;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Landroidx/activity/n;", "Impl", "activity_release"}, m122961k = 2, m122962mv = {1, 8, 0}, m122964xi = 48)
@JvmName
@SourceDebugExtension
/* renamed from: androidx.activity.l */
/* loaded from: classes.dex */
public final class C1514l {

    /* renamed from: a */
    public static final int f7275a = Color.argb(230, SuggestionResultType.REGION, SuggestionResultType.REGION, SuggestionResultType.REGION);

    /* renamed from: b */
    public static final int f7276b = Color.argb(128, 27, 27, 27);

    /* renamed from: c */
    public static InterfaceC1516n f7277c;

    @JvmOverloads
    @JvmName
    /* renamed from: a */
    public static final void m4776a(@NotNull ComponentActivity componentActivity, @NotNull C1529x statusBarStyle, @NotNull C1529x navigationBarStyle) {
        Intrinsics.checkNotNullParameter(componentActivity, "<this>");
        Intrinsics.checkNotNullParameter(statusBarStyle, "statusBarStyle");
        Intrinsics.checkNotNullParameter(navigationBarStyle, "navigationBarStyle");
        View decorView = componentActivity.getWindow().getDecorView();
        Intrinsics.checkNotNullExpressionValue(decorView, "window.decorView");
        Function1<Resources, Boolean> function1M4824a = statusBarStyle.m4824a();
        Resources resources = decorView.getResources();
        Intrinsics.checkNotNullExpressionValue(resources, "view.resources");
        boolean zBooleanValue = function1M4824a.invoke(resources).booleanValue();
        Function1<Resources, Boolean> function1M4824a2 = navigationBarStyle.m4824a();
        Resources resources2 = decorView.getResources();
        Intrinsics.checkNotNullExpressionValue(resources2, "view.resources");
        boolean zBooleanValue2 = function1M4824a2.invoke(resources2).booleanValue();
        InterfaceC1516n c1515m = f7277c;
        if (c1515m == null) {
            c1515m = new C1515m();
        }
        Window window = componentActivity.getWindow();
        Intrinsics.checkNotNullExpressionValue(window, "window");
        c1515m.mo4778a(statusBarStyle, navigationBarStyle, window, decorView, zBooleanValue, zBooleanValue2);
    }

    /* renamed from: b */
    public static /* synthetic */ void m4777b(ComponentActivity componentActivity, C1529x c1529x, C1529x c1529x2, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            c1529x = C1529x.Companion.m4827b(C1529x.INSTANCE, 0, 0, null, 4, null);
        }
        if ((i14 & 2) != 0) {
            c1529x2 = C1529x.Companion.m4827b(C1529x.INSTANCE, f7275a, f7276b, null, 4, null);
        }
        m4776a(componentActivity, c1529x, c1529x2);
    }
}
