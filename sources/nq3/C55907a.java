package nq3;

import android.content.Context;
import android.content.Intent;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.identity.presentation.LoginContainerActivity;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: LoginRouter.kt */
@Metadata(m122959d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0007\b\u0007\u0018\u00002\u00020\u0001B\t\b\u0007¢\u0006\u0004\b\u0002\u0010\u0003J+\u0010\n\u001a\u00020\t2\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\n\u0010\u000bJ!\u0010\u000e\u001a\u00020\u00062\b\b\u0002\u0010\f\u001a\u00020\u00062\b\b\u0002\u0010\r\u001a\u00020\u0006¢\u0006\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, m122960d2 = {"Lnq3/a;", "", "<init>", "()V", "Landroid/content/Context;", "context", "", "url", "redirectUrl", "", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;)V", "defaultView", "pageLocation", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;", "identity_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: nq3.a */
/* loaded from: classes11.dex */
public final class C55907a {
    /* renamed from: b */
    public static /* synthetic */ String m174460b(C55907a c55907a, String str, String str2, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            str = "";
        }
        if ((i14 & 2) != 0) {
            str2 = "";
        }
        return c55907a.m174461a(str, str2);
    }

    @NotNull
    /* renamed from: a */
    public final String m174461a(@NotNull String defaultView, @NotNull String pageLocation) {
        Intrinsics.checkNotNullParameter(defaultView, "defaultView");
        Intrinsics.checkNotNullParameter(pageLocation, "pageLocation");
        return "/signin?default_view=" + defaultView + "&page_location=" + pageLocation;
    }

    /* renamed from: c */
    public final void m174462c(@NotNull Context context, String url, String redirectUrl) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intent intent = new Intent();
        intent.setClass(context, LoginContainerActivity.class);
        intent.putExtra(LoginContainerActivity.UL_CONTAINER_DEEPLINK_KEY, url);
        intent.putExtra(LoginContainerActivity.REDIRECT_URL, redirectUrl);
        context.startActivity(intent);
    }
}
