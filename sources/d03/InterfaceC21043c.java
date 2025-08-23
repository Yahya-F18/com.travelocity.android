package d03;

import android.content.Context;
import b03.C5836b;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import d23.InterfaceC21200b;
import d23.InterfaceC21201c;
import d23.InterfaceC21205g;
import d23.InterfaceC21207i;
import kotlin.Metadata;
import okhttp3.OkHttpClient;
import org.jetbrains.annotations.NotNull;
import t03.InterfaceC71307i;
import v03.InterfaceC76995a;
import v03.InterfaceC76997c;
import v03.InterfaceC77008n;
import v03.InterfaceC77010p;
import v03.InterfaceC77012r;
import v03.InterfaceC77015u;

/* compiled from: UniversalLoginComponent.kt */
@Metadata(m122959d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\bg\u0018\u00002\u00020\u0001:\u0001\u0005J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, m122960d2 = {"Ld03/c;", "", "Lb03/b;", "sdk", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lb03/b;)V", "universal-login_release"}, m122961k = 1, m122962mv = {1, 9, 0}, m122964xi = 48)
/* renamed from: d03.c */
/* loaded from: classes15.dex */
public interface InterfaceC21043c {

    /* compiled from: UniversalLoginComponent.kt */
    @Metadata(m122959d1 = {"\u0000\u0080\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\bg\u0018\u00002\u00020\u0001J\u0017\u0010\u0004\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0002H'¢\u0006\u0004\b\u0004\u0010\u0005J\u0019\u0010\b\u001a\u00020\u00002\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H'¢\u0006\u0004\b\b\u0010\tJ\u0019\u0010\f\u001a\u00020\u00002\b\u0010\u000b\u001a\u0004\u0018\u00010\nH'¢\u0006\u0004\b\f\u0010\rJ\u0019\u0010\u0010\u001a\u00020\u00002\b\u0010\u000f\u001a\u0004\u0018\u00010\u000eH'¢\u0006\u0004\b\u0010\u0010\u0011J\u001b\u0010\u0014\u001a\u00020\u00002\n\b\u0001\u0010\u0013\u001a\u0004\u0018\u00010\u0012H'¢\u0006\u0004\b\u0014\u0010\u0015J\u001b\u0010\u0017\u001a\u00020\u00002\n\b\u0001\u0010\u0016\u001a\u0004\u0018\u00010\u0012H'¢\u0006\u0004\b\u0017\u0010\u0015J\u001b\u0010\u0019\u001a\u00020\u00002\n\b\u0001\u0010\u0018\u001a\u0004\u0018\u00010\u0012H'¢\u0006\u0004\b\u0019\u0010\u0015J\u0017\u0010\u001c\u001a\u00020\u00002\u0006\u0010\u001b\u001a\u00020\u001aH'¢\u0006\u0004\b\u001c\u0010\u001dJ\u0017\u0010 \u001a\u00020\u00002\u0006\u0010\u001f\u001a\u00020\u001eH'¢\u0006\u0004\b \u0010!J\u0019\u0010$\u001a\u00020\u00002\b\b\u0001\u0010#\u001a\u00020\"H'¢\u0006\u0004\b$\u0010%J\u0019\u0010(\u001a\u00020\u00002\b\u0010'\u001a\u0004\u0018\u00010&H'¢\u0006\u0004\b(\u0010)J\u0019\u0010,\u001a\u00020\u00002\b\u0010+\u001a\u0004\u0018\u00010*H'¢\u0006\u0004\b,\u0010-J\u0019\u00100\u001a\u00020\u00002\b\u0010/\u001a\u0004\u0018\u00010.H'¢\u0006\u0004\b0\u00101J\u0019\u00104\u001a\u00020\u00002\b\u00103\u001a\u0004\u0018\u000102H'¢\u0006\u0004\b4\u00105J\u0017\u00108\u001a\u00020\u00002\u0006\u00107\u001a\u000206H'¢\u0006\u0004\b8\u00109J\u0017\u0010<\u001a\u00020\u00002\u0006\u0010;\u001a\u00020:H'¢\u0006\u0004\b<\u0010=J\u000f\u0010?\u001a\u00020>H&¢\u0006\u0004\b?\u0010@¨\u0006A"}, m122960d2 = {"Ld03/c$a;", "", "Landroid/content/Context;", "context", PhoneLaunchActivity.TAG, "(Landroid/content/Context;)Ld03/c$a;", "Lv03/a;", "analyticsProvider", "h", "(Lv03/a;)Ld03/c$a;", "Lv03/c;", "clickStreamAnalyticsProvider", "i", "(Lv03/c;)Ld03/c$a;", "Lv03/r;", "telemetryProvider", "k", "(Lv03/r;)Ld03/c$a;", "", "googleClientId", "o", "(Ljava/lang/String;)Ld03/c$a;", "naverClientId", "m", "naverIdpId", "e", "Lt03/i;", "clientInfoConfig", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lt03/i;)Ld03/c$a;", "Lv03/n;", "experienceApiConfiguration", "l", "(Lv03/n;)Ld03/c$a;", "Lokhttp3/OkHttpClient;", "okHttpClient", "p", "(Lokhttp3/OkHttpClient;)Ld03/c$a;", "Ld23/g;", "trustWidgetProvider", "d", "(Ld23/g;)Ld03/c$a;", "Lv03/p;", "pageLocationProvider", "b", "(Lv03/p;)Ld03/c$a;", "Ld23/i;", "performanceTrackerProvider", "j", "(Ld23/i;)Ld03/c$a;", "Lv03/u;", "experimentProvider", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Lv03/u;)Ld03/c$a;", "Ld23/c;", "sharedUIProvider", "g", "(Ld23/c;)Ld03/c$a;", "Ld23/b;", "migrationProvider", "n", "(Ld23/b;)Ld03/c$a;", "Ld03/c;", "create", "()Ld03/c;", "universal-login_release"}, m122961k = 1, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: d03.c$a */
    public interface a {
        @NotNull
        /* renamed from: a */
        a mo61743a(@NotNull InterfaceC71307i clientInfoConfig);

        @NotNull
        /* renamed from: b */
        a mo61744b(InterfaceC77010p pageLocationProvider);

        @NotNull
        /* renamed from: c */
        a mo61745c(InterfaceC77015u experimentProvider);

        @NotNull
        InterfaceC21043c create();

        @NotNull
        /* renamed from: d */
        a mo61746d(InterfaceC21205g trustWidgetProvider);

        @NotNull
        /* renamed from: e */
        a mo61747e(String naverIdpId);

        @NotNull
        /* renamed from: f */
        a mo61748f(@NotNull Context context);

        @NotNull
        /* renamed from: g */
        a mo61749g(@NotNull InterfaceC21201c sharedUIProvider);

        @NotNull
        /* renamed from: h */
        a mo61750h(InterfaceC76995a analyticsProvider);

        @NotNull
        /* renamed from: i */
        a mo61751i(InterfaceC76997c clickStreamAnalyticsProvider);

        @NotNull
        /* renamed from: j */
        a mo61752j(InterfaceC21207i performanceTrackerProvider);

        @NotNull
        /* renamed from: k */
        a mo61753k(InterfaceC77012r telemetryProvider);

        @NotNull
        /* renamed from: l */
        a mo61754l(@NotNull InterfaceC77008n experienceApiConfiguration);

        @NotNull
        /* renamed from: m */
        a mo61755m(String naverClientId);

        @NotNull
        /* renamed from: n */
        a mo61756n(@NotNull InterfaceC21200b migrationProvider);

        @NotNull
        /* renamed from: o */
        a mo61757o(String googleClientId);

        @NotNull
        /* renamed from: p */
        a mo61758p(@NotNull OkHttpClient okHttpClient);
    }

    /* renamed from: a */
    void mo61812a(@NotNull C5836b sdk);
}
