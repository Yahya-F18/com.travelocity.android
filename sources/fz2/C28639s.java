package fz2;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.util.Patterns;
import android.widget.Toast;
import com.expedia.bookings.utils.Constants;
import com.expedia.cars.utils.CarSearchUrlQueryParams;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.p063eg.shareduicomponents.common.C9064R;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.C41405k;
import org.jetbrains.annotations.NotNull;
import p005a3.C0149a;

/* compiled from: UrlHandler.kt */
@Metadata(m122959d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0006\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J+\u0010\u000e\u001a\u00020\r2\b\u0010\b\u001a\u0004\u0018\u00010\u00042\u0006\u0010\n\u001a\u00020\t2\b\b\u0002\u0010\f\u001a\u00020\u000bH\u0007¢\u0006\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, m122960d2 = {"Lfz2/s;", "", "<init>", "()V", "", "data", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Ljava/lang/String;)Ljava/lang/String;", "link", "Landroid/content/Context;", "context", "", "isDeeplink", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ljava/lang/String;Landroid/content/Context;Z)V", "virtual-agent_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: fz2.s */
/* loaded from: classes2.dex */
public final class C28639s {
    /* renamed from: b */
    public static /* synthetic */ void m85305b(C28639s c28639s, String str, Context context, boolean z14, int i14, Object obj) {
        if ((i14 & 4) != 0) {
            z14 = true;
        }
        c28639s.m85306a(str, context, z14);
    }

    @SuppressLint({"QueryPermissionsNeeded"})
    /* renamed from: a */
    public final void m85306a(String link, @NotNull Context context, boolean isDeeplink) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intent intent = new Intent("android.intent.action.VIEW", Uri.parse(link));
        if (isDeeplink) {
            intent.putExtra("isInternalDeepLink", true);
            intent.putExtra("buildNewTask", false);
        }
        if (intent.resolveActivity(context.getPackageManager()) != null) {
            C0149a.startActivity(context, intent, null);
        } else {
            Toast.makeText(context, context.getString(C9064R.string.error_screen_generic_title), 1).show();
        }
    }

    /* renamed from: c */
    public final String m85307c(@NotNull String data) {
        Intrinsics.checkNotNullParameter(data, "data");
        if (!Patterns.WEB_URL.matcher(data.subSequence(0, data.length())).matches()) {
            return null;
        }
        if (C41405k.m130413P(data, CarSearchUrlQueryParams.SCHEME_HTTPS, false, 2, null)) {
            return data;
        }
        if (C41405k.m130413P(data, "http", false, 2, null)) {
            return C41405k.m130407J(data, "http://", Constants.HTTPS_PREFIX, false, 4, null);
        }
        return Constants.HTTPS_PREFIX + data;
    }
}
