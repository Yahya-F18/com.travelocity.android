package d03;

import a13.InterfaceC0113a;
import android.content.Context;
import android.content.SharedPreferences;
import b13.InterfaceC5857a;
import c03.C7324a;
import c03.InterfaceC7325b;
import c03.InterfaceC7326c;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import e03.C23805a;
import e03.InterfaceC23807c;
import h03.C31155b;
import h03.InterfaceC31154a;
import j03.InterfaceC35906e;
import k13.InterfaceC38615a;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import m03.InterfaceC45832a;
import n03.InterfaceC53527a;
import org.jetbrains.annotations.NotNull;
import v03.InterfaceC77012r;
import x13.InterfaceC81456a;
import z03.C86437b;
import z03.InterfaceC86436a;

/* compiled from: UniversalLoginModule.kt */
@Metadata(m122959d1 = {"\u0000x\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\tH\u0007¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0005\u001a\u00020\rH\u0007¢\u0006\u0004\b\u000f\u0010\u0010J)\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u0012\u001a\u00020\u00112\b\u0010\u0014\u001a\u0004\u0018\u00010\u00132\u0006\u0010\u0016\u001a\u00020\u0015H\u0007¢\u0006\u0004\b\u0018\u0010\u0019J\u0019\u0010\u001b\u001a\u00020\u001a2\b\u0010\u0014\u001a\u0004\u0018\u00010\u0013H\u0007¢\u0006\u0004\b\u001b\u0010\u001cJ\u001f\u0010!\u001a\u00020 2\u0006\u0010\u001e\u001a\u00020\u001d2\u0006\u0010\u001f\u001a\u00020\u001aH\u0007¢\u0006\u0004\b!\u0010\"J\u0017\u0010$\u001a\u00020\u00152\u0006\u0010#\u001a\u00020 H\u0007¢\u0006\u0004\b$\u0010%J\u001b\u0010)\u001a\u00060'j\u0002`(2\u0006\u0010&\u001a\u00020\u0017H\u0007¢\u0006\u0004\b)\u0010*J\u000f\u0010,\u001a\u00020+H\u0007¢\u0006\u0004\b,\u0010-J\u000f\u0010.\u001a\u00020\u0011H\u0007¢\u0006\u0004\b.\u0010/¨\u00060"}, m122960d2 = {"Ld03/d;", "", "<init>", "()V", "Lx13/a$a;", "subcomponentBuilder", "Lk13/a;", "j", "(Lx13/a$a;)Lk13/a;", "Lb13/a$a;", "La13/a;", "h", "(Lb13/a$a;)La13/a;", "Lm03/a$a;", "Lj03/e;", "d", "(Lm03/a$a;)Lj03/e;", "Lc03/b;", "authenticationMonitor", "Lv03/r;", "telemetryProvider", "Lz03/a;", "secureStorageRepository", "Le03/c;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Lc03/b;Lv03/r;Lz03/a;)Le03/c;", "Lh03/a;", "g", "(Lv03/r;)Lh03/a;", "Landroid/content/Context;", "context", "sharedPreferencesProvider", "Landroid/content/SharedPreferences;", PhoneLaunchActivity.TAG, "(Landroid/content/Context;Lh03/a;)Landroid/content/SharedPreferences;", "sharedPreferences", "i", "(Landroid/content/SharedPreferences;)Lz03/a;", "eventsMediator", "Ln03/a;", "Lcom/eg/universal_login/models/auth_monitor/NetworkMonitor;", "e", "(Le03/c;)Ln03/a;", "Lc03/c;", "b", "()Lc03/c;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Lc03/b;", "universal-login_release"}, m122961k = 1, m122962mv = {1, 9, 0}, m122964xi = 48)
/* renamed from: d03.d */
/* loaded from: classes15.dex */
public final class C21044d {
    @NotNull
    /* renamed from: a */
    public final InterfaceC7325b m61821a() {
        return C7324a.f38014a;
    }

    @NotNull
    /* renamed from: b */
    public final InterfaceC7326c m61822b() {
        return C7324a.f38014a;
    }

    @NotNull
    /* renamed from: c */
    public final InterfaceC23807c m61823c(@NotNull InterfaceC7325b authenticationMonitor, InterfaceC77012r telemetryProvider, @NotNull InterfaceC86436a secureStorageRepository) {
        Intrinsics.checkNotNullParameter(authenticationMonitor, "authenticationMonitor");
        Intrinsics.checkNotNullParameter(secureStorageRepository, "secureStorageRepository");
        return new C23805a(telemetryProvider, secureStorageRepository, authenticationMonitor);
    }

    @NotNull
    /* renamed from: d */
    public final InterfaceC35906e m61824d(@NotNull InterfaceC45832a.a subcomponentBuilder) {
        Intrinsics.checkNotNullParameter(subcomponentBuilder, "subcomponentBuilder");
        return subcomponentBuilder.create().mo61769a();
    }

    @NotNull
    /* renamed from: e */
    public final InterfaceC53527a m61825e(@NotNull InterfaceC23807c eventsMediator) {
        Intrinsics.checkNotNullParameter(eventsMediator, "eventsMediator");
        return eventsMediator;
    }

    @NotNull
    /* renamed from: f */
    public final SharedPreferences m61826f(@NotNull Context context, @NotNull InterfaceC31154a sharedPreferencesProvider) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(sharedPreferencesProvider, "sharedPreferencesProvider");
        return sharedPreferencesProvider.mo92903a(context);
    }

    @NotNull
    /* renamed from: g */
    public final InterfaceC31154a m61827g(InterfaceC77012r telemetryProvider) {
        return new C31155b(telemetryProvider);
    }

    @NotNull
    /* renamed from: h */
    public final InterfaceC0113a m61828h(@NotNull InterfaceC5857a.a subcomponentBuilder) {
        Intrinsics.checkNotNullParameter(subcomponentBuilder, "subcomponentBuilder");
        return subcomponentBuilder.create().mo26480a();
    }

    @NotNull
    /* renamed from: i */
    public final InterfaceC86436a m61829i(@NotNull SharedPreferences sharedPreferences) {
        Intrinsics.checkNotNullParameter(sharedPreferences, "sharedPreferences");
        return new C86437b(sharedPreferences);
    }

    @NotNull
    /* renamed from: j */
    public final InterfaceC38615a m61830j(@NotNull InterfaceC81456a.a subcomponentBuilder) {
        Intrinsics.checkNotNullParameter(subcomponentBuilder, "subcomponentBuilder");
        return subcomponentBuilder.create().mo61789a();
    }
}
