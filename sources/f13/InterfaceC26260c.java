package f13;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.facebook.AccessToken;
import com.facebook.InterfaceC18628j;
import com.facebook.login.LoginResult;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import org.jetbrains.annotations.NotNull;
import org.json.JSONObject;

/* compiled from: FacebookWrapper.kt */
@Metadata(m122959d1 = {"\u0000d\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0005\bf\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0005\u0010\u0006J\u001d\u0010\n\u001a\u00020\u00042\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u0007H&¢\u0006\u0004\b\n\u0010\u000bJ9\u0010\u0013\u001a\u00020\u00042\u0006\u0010\r\u001a\u00020\f2\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00040\u000e2\u0012\u0010\u0012\u001a\u000e\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020\u00040\u0010H&¢\u0006\u0004\b\u0013\u0010\u0014J1\u0010\u0017\u001a\u00020\u00042\u0012\u0010\u0015\u001a\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\u00040\u00102\f\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00040\u000eH&¢\u0006\u0004\b\u0017\u0010\u0018J%\u0010\u001e\u001a\u00020\u00042\u0006\u0010\u001a\u001a\u00020\u00192\f\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u001c0\u001bH&¢\u0006\u0004\b\u001e\u0010\u001fJ)\u0010%\u001a\u00020\u00042\u0006\u0010!\u001a\u00020 2\u0006\u0010\"\u001a\u00020 2\b\u0010$\u001a\u0004\u0018\u00010#H&¢\u0006\u0004\b%\u0010&J\u000f\u0010'\u001a\u00020\u0004H&¢\u0006\u0004\b'\u0010(J\u000f\u0010*\u001a\u00020)H&¢\u0006\u0004\b*\u0010+J\u0011\u0010,\u001a\u0004\u0018\u00010\fH&¢\u0006\u0004\b,\u0010-¨\u0006."}, m122960d2 = {"Lf13/c;", "", "Landroid/content/Context;", "applicationContext", "", "b", "(Landroid/content/Context;)V", "Lcom/facebook/j;", "Lcom/facebook/login/y;", "facebookCallback", "g", "(Lcom/facebook/j;)V", "Lcom/facebook/AccessToken;", "token", "Lkotlin/Function0;", "errorCallback", "Lkotlin/Function1;", "Lorg/json/JSONObject;", "successCallback", "h", "(Lcom/facebook/AccessToken;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;)V", "onSuccess", "onError", "i", "(Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;)V", "Landroid/app/Activity;", "activity", "", "", "permissions", "d", "(Landroid/app/Activity;Ljava/util/List;)V", "", "requestCode", "resultCode", "Landroid/content/Intent;", "data", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(IILandroid/content/Intent;)V", "e", "()V", "", PhoneLaunchActivity.TAG, "()Z", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()Lcom/facebook/AccessToken;", "social_release"}, m122961k = 1, m122962mv = {1, 9, 0}, m122964xi = 48)
/* renamed from: f13.c */
/* loaded from: classes3.dex */
public interface InterfaceC26260c {
    /* renamed from: a */
    void mo77962a(int requestCode, int resultCode, Intent data);

    /* renamed from: b */
    void mo77963b(@NotNull Context applicationContext);

    /* renamed from: c */
    AccessToken mo77964c();

    /* renamed from: d */
    void mo77965d(@NotNull Activity activity, @NotNull List<String> permissions);

    /* renamed from: e */
    void mo77966e();

    /* renamed from: f */
    boolean mo77967f();

    /* renamed from: g */
    void mo77968g(@NotNull InterfaceC18628j<LoginResult> facebookCallback);

    /* renamed from: h */
    void mo77969h(@NotNull AccessToken token, @NotNull Function0<Unit> errorCallback, @NotNull Function1<? super JSONObject, Unit> successCallback);

    /* renamed from: i */
    void mo77970i(@NotNull Function1<? super AccessToken, Unit> onSuccess, @NotNull Function0<Unit> onError);
}
