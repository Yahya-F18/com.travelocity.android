package hr1;

import android.content.Context;
import android.content.res.Resources;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.p063eg.shareduicomponents.common.C9064R;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: ProximityCardDefaults.kt */
@Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0006\bÁ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0018\u0010\b\u001a\u00020\u0005*\u00020\u00048@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b\u0006\u0010\u0007R\u0018\u0010\n\u001a\u00020\u0005*\u00020\u00048@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b\t\u0010\u0007¨\u0006\u000b"}, m122960d2 = {"Lhr1/c;", "", "<init>", "()V", "Landroid/content/Context;", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Landroid/content/Context;)Ljava/lang/String;", "errorMessage", "b", "tryAgain", "common_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: hr1.c */
/* loaded from: classes18.dex */
public final class C32762c {

    /* renamed from: a */
    @NotNull
    public static final C32762c f123330a = new C32762c();

    @NotNull
    /* renamed from: a */
    public final String m97238a(@NotNull Context context) throws Resources.NotFoundException {
        Intrinsics.checkNotNullParameter(context, "<this>");
        String string = context.getResources().getString(C9064R.string.proximity_card_something_went_wrong);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        return string;
    }

    @NotNull
    /* renamed from: b */
    public final String m97239b(@NotNull Context context) throws Resources.NotFoundException {
        Intrinsics.checkNotNullParameter(context, "<this>");
        String string = context.getResources().getString(C9064R.string.proximity_card_try_again);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        return string;
    }
}
