package b03;

import android.content.Context;
import android.content.Intent;
import androidx.appcompat.app.AppCompatActivity;
import androidx.compose.runtime.InterfaceC3048a;
import b23.AbstractC5920q0;
import c03.InterfaceC7327d;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import d23.InterfaceC21200b;
import d23.InterfaceC21201c;
import d23.InterfaceC21205g;
import d23.InterfaceC21207i;
import g23.MigrationParams;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function1;
import okhttp3.Cookie;
import okhttp3.OkHttpClient;
import org.jetbrains.annotations.NotNull;
import t03.InterfaceC71307i;
import t03.ULRefreshResult;
import t03.ULSocialLoginCredentials;
import v03.InterfaceC76995a;
import v03.InterfaceC76997c;
import v03.InterfaceC77008n;
import v03.InterfaceC77010p;
import v03.InterfaceC77012r;
import v03.InterfaceC77015u;

/* compiled from: UniversalLogin.kt */
@Metadata(m122959d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\bf\u0018\u00002\u00020\u0001:\u0001 J#\u0010\u0006\u001a\u00020\u00042\u0012\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u0002H'¢\u0006\u0004\b\u0006\u0010\u0007J#\u0010\b\u001a\u00020\u00042\u0012\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u0002H'¢\u0006\u0004\b\b\u0010\u0007J#\u0010\t\u001a\u00020\u00042\u0012\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u0002H'¢\u0006\u0004\b\t\u0010\u0007J-\u0010\f\u001a\u00020\u00042\u0012\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u00022\b\u0010\u000b\u001a\u0004\u0018\u00010\nH'¢\u0006\u0004\b\f\u0010\rJ\u0017\u0010\u0010\u001a\n\u0012\u0004\u0012\u00020\u000f\u0018\u00010\u000eH&¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0013\u001a\u00020\u0012H¦@¢\u0006\u0004\b\u0013\u0010\u0014J\u000f\u0010\u0015\u001a\u00020\u0004H&¢\u0006\u0004\b\u0015\u0010\u0016J\u0017\u0010\u0019\u001a\u00020\u00042\u0006\u0010\u0018\u001a\u00020\u0017H&¢\u0006\u0004\b\u0019\u0010\u001aJ)\u0010 \u001a\u00020\u00042\u0006\u0010\u001c\u001a\u00020\u001b2\u0006\u0010\u001d\u001a\u00020\u001b2\b\u0010\u001f\u001a\u0004\u0018\u00010\u001eH&¢\u0006\u0004\b \u0010!J!\u0010\"\u001a\u00020\u00042\u0006\u0010\u001d\u001a\u00020\u001b2\b\u0010\u001f\u001a\u0004\u0018\u00010\u001eH&¢\u0006\u0004\b\"\u0010#R\u0014\u0010'\u001a\u00020$8&X¦\u0004¢\u0006\u0006\u001a\u0004\b%\u0010&¨\u0006("}, m122960d2 = {"Lb03/a;", "", "Lkotlin/Function1;", "Lb23/q0;", "", "actionHandler", "g", "(Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;I)V", "d", "i", "Lg23/b;", "migrationParams", "j", "(Lkotlin/jvm/functions/Function1;Lg23/b;Landroidx/compose/runtime/a;I)V", "", "Lokhttp3/Cookie;", "h", "()Ljava/util/List;", "Lt03/r;", "refreshSession", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", PhoneLaunchActivity.TAG, "()V", "Landroidx/appcompat/app/AppCompatActivity;", "activity", "b", "(Landroidx/appcompat/app/AppCompatActivity;)V", "", "requestCode", "resultCode", "Landroid/content/Intent;", "data", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(IILandroid/content/Intent;)V", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(ILandroid/content/Intent;)V", "Lc03/d;", "e", "()Lc03/d;", "authenticationMonitor", "universal-login_release"}, m122961k = 1, m122962mv = {1, 9, 0}, m122964xi = 48)
/* renamed from: b03.a */
/* loaded from: classes13.dex */
public interface InterfaceC5835a {

    /* compiled from: UniversalLogin.kt */
    @Metadata(m122959d1 = {"\u0000\u0080\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J\u0017\u0010\u0004\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\b\u001a\u00020\u00002\u0006\u0010\u0007\u001a\u00020\u0006H&¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\f\u001a\u00020\u00002\u0006\u0010\u000b\u001a\u00020\nH&¢\u0006\u0004\b\f\u0010\rJ\u0017\u0010\u0010\u001a\u00020\u00002\u0006\u0010\u000f\u001a\u00020\u000eH&¢\u0006\u0004\b\u0010\u0010\u0011J\u0017\u0010\u0014\u001a\u00020\u00002\u0006\u0010\u0013\u001a\u00020\u0012H&¢\u0006\u0004\b\u0014\u0010\u0015J\u0017\u0010\u0018\u001a\u00020\u00002\u0006\u0010\u0017\u001a\u00020\u0016H&¢\u0006\u0004\b\u0018\u0010\u0019J\u0017\u0010\u001c\u001a\u00020\u00002\u0006\u0010\u001b\u001a\u00020\u001aH&¢\u0006\u0004\b\u001c\u0010\u001dJ\u0017\u0010 \u001a\u00020\u00002\u0006\u0010\u001f\u001a\u00020\u001eH&¢\u0006\u0004\b \u0010!J\u0017\u0010$\u001a\u00020\u00002\u0006\u0010#\u001a\u00020\"H&¢\u0006\u0004\b$\u0010%J\u0017\u0010(\u001a\u00020\u00002\u0006\u0010'\u001a\u00020&H&¢\u0006\u0004\b(\u0010)J\u0017\u0010,\u001a\u00020\u00002\u0006\u0010+\u001a\u00020*H&¢\u0006\u0004\b,\u0010-J\u0017\u00100\u001a\u00020\u00002\u0006\u0010/\u001a\u00020.H&¢\u0006\u0004\b0\u00101J\u0017\u00104\u001a\u00020\u00002\u0006\u00103\u001a\u000202H&¢\u0006\u0004\b4\u00105J\u0017\u00108\u001a\u00020\u00002\u0006\u00107\u001a\u000206H&¢\u0006\u0004\b8\u00109J\u000f\u0010;\u001a\u00020:H&¢\u0006\u0004\b;\u0010<¨\u0006="}, m122960d2 = {"Lb03/a$a;", "", "Landroid/content/Context;", "context", "l", "(Landroid/content/Context;)Lb03/a$a;", "Lt03/u;", "credentials", "m", "(Lt03/u;)Lb03/a$a;", "Lt03/i;", "config", "d", "(Lt03/i;)Lb03/a$a;", "Lokhttp3/OkHttpClient;", "okHttpClient", "h", "(Lokhttp3/OkHttpClient;)Lb03/a$a;", "Lv03/a;", "analyticsProvider", "b", "(Lv03/a;)Lb03/a$a;", "Lv03/c;", "clickStreamAnalyticsProvider", "n", "(Lv03/c;)Lb03/a$a;", "Lv03/r;", "telemetryProvider", PhoneLaunchActivity.TAG, "(Lv03/r;)Lb03/a$a;", "Lv03/n;", "experienceApiConfiguration", "g", "(Lv03/n;)Lb03/a$a;", "Ld23/g;", "trustWidgetProvider", "e", "(Ld23/g;)Lb03/a$a;", "Lv03/p;", "pageLocationProvider", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lv03/p;)Lb03/a$a;", "Ld23/i;", "performanceTrackerProvider", "j", "(Ld23/i;)Lb03/a$a;", "Lv03/u;", "experimentProvider", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Lv03/u;)Lb03/a$a;", "Ld23/c;", "sharedUIProvider", "i", "(Ld23/c;)Lb03/a$a;", "Ld23/b;", "migrationProvider", "k", "(Ld23/b;)Lb03/a$a;", "Lb03/a;", "build", "()Lb03/a;", "universal-login_release"}, m122961k = 1, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: b03.a$a */
    public interface a {
        @NotNull
        /* renamed from: a */
        a mo26378a(@NotNull InterfaceC77010p pageLocationProvider);

        @NotNull
        /* renamed from: b */
        a mo26379b(@NotNull InterfaceC76995a analyticsProvider);

        @NotNull
        InterfaceC5835a build();

        @NotNull
        /* renamed from: c */
        a mo26380c(@NotNull InterfaceC77015u experimentProvider);

        @NotNull
        /* renamed from: d */
        a mo26381d(@NotNull InterfaceC71307i config);

        @NotNull
        /* renamed from: e */
        a mo26382e(@NotNull InterfaceC21205g trustWidgetProvider);

        @NotNull
        /* renamed from: f */
        a mo26383f(@NotNull InterfaceC77012r telemetryProvider);

        @NotNull
        /* renamed from: g */
        a mo26384g(@NotNull InterfaceC77008n experienceApiConfiguration);

        @NotNull
        /* renamed from: h */
        a mo26385h(@NotNull OkHttpClient okHttpClient);

        @NotNull
        /* renamed from: i */
        a mo26386i(@NotNull InterfaceC21201c sharedUIProvider);

        @NotNull
        /* renamed from: j */
        a mo26387j(@NotNull InterfaceC21207i performanceTrackerProvider);

        @NotNull
        /* renamed from: k */
        a mo26388k(@NotNull InterfaceC21200b migrationProvider);

        @NotNull
        /* renamed from: l */
        a mo26389l(@NotNull Context context);

        @NotNull
        /* renamed from: m */
        a mo26390m(@NotNull ULSocialLoginCredentials credentials);

        @NotNull
        /* renamed from: n */
        a mo26391n(@NotNull InterfaceC76997c clickStreamAnalyticsProvider);
    }

    /* renamed from: a */
    void mo26368a(int requestCode, int resultCode, Intent data);

    /* renamed from: b */
    void mo26369b(@NotNull AppCompatActivity activity);

    /* renamed from: c */
    void mo26370c(int resultCode, Intent data);

    /* renamed from: d */
    void mo26371d(@NotNull Function1<? super AbstractC5920q0, Unit> function1, InterfaceC3048a interfaceC3048a, int i14);

    @NotNull
    /* renamed from: e */
    InterfaceC7327d getAuthenticationMonitor();

    /* renamed from: f */
    void mo26373f();

    /* renamed from: g */
    void mo26374g(@NotNull Function1<? super AbstractC5920q0, Unit> function1, InterfaceC3048a interfaceC3048a, int i14);

    /* renamed from: h */
    List<Cookie> mo26375h();

    /* renamed from: i */
    void mo26376i(@NotNull Function1<? super AbstractC5920q0, Unit> function1, InterfaceC3048a interfaceC3048a, int i14);

    /* renamed from: j */
    void mo26377j(@NotNull Function1<? super AbstractC5920q0, Unit> function1, MigrationParams migrationParams, InterfaceC3048a interfaceC3048a, int i14);

    Object refreshSession(@NotNull Continuation<? super ULRefreshResult> continuation);
}
