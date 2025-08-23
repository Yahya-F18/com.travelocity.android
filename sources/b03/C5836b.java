package b03;

import a13.InterfaceC0113a;
import android.content.Context;
import android.content.Intent;
import androidx.appcompat.app.AppCompatActivity;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import b03.InterfaceC5835a;
import b23.AbstractC5920q0;
import c03.C7324a;
import c23.AbstractC7438e;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import d03.C21041a;
import d03.InterfaceC21043c;
import d23.InterfaceC21200b;
import d23.InterfaceC21201c;
import d23.InterfaceC21205g;
import d23.InterfaceC21207i;
import e03.C23805a;
import f03.C26233a;
import f03.C26234b;
import f03.C26235c;
import f03.C26236d;
import f03.C26237e;
import g23.MigrationParams;
import io.ably.lib.transport.Defaults;
import j03.InterfaceC35906e;
import java.util.List;
import k13.InterfaceC38615a;
import kotlin.C53512x1;
import kotlin.InterfaceC53450i2;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import o03.SessionAction;
import okhttp3.Cookie;
import okhttp3.OkHttpClient;
import okio.Segment;
import org.jetbrains.annotations.NotNull;
import r03.C63535h;
import t03.InterfaceC71307i;
import t03.ULRefreshResult;
import t03.ULSocialLoginCredentials;
import t03.ULUserSession;
import v03.InterfaceC76995a;
import v03.InterfaceC76997c;
import v03.InterfaceC77008n;
import v03.InterfaceC77010p;
import v03.InterfaceC77012r;
import v03.InterfaceC77015u;
import z03.InterfaceC86436a;

/* compiled from: UniversalLoginSDK.kt */
@Metadata(m122959d1 = {"\u0000Ò\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u001a\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\b\b\u0007\u0018\u0000 \u0080\u00012\u00020\u0001:\u0002>7B\u0091\u0001\b\u0001\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\n\u0012\b\u0010\r\u001a\u0004\u0018\u00010\f\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\u000e\u0012\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010\u0012\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012\u0012\b\u0010\u0015\u001a\u0004\u0018\u00010\u0014\u0012\b\u0010\u0017\u001a\u0004\u0018\u00010\u0016\u0012\b\u0010\u0019\u001a\u0004\u0018\u00010\u0018\u0012\b\u0010\u001b\u001a\u0004\u0018\u00010\u001a\u0012\b\u0010\u001d\u001a\u0004\u0018\u00010\u001c¢\u0006\u0004\b\u001e\u0010\u001fJ#\u0010$\u001a\u00020\"2\u0012\u0010#\u001a\u000e\u0012\u0004\u0012\u00020!\u0012\u0004\u0012\u00020\"0 H\u0017¢\u0006\u0004\b$\u0010%J#\u0010&\u001a\u00020\"2\u0012\u0010#\u001a\u000e\u0012\u0004\u0012\u00020!\u0012\u0004\u0012\u00020\"0 H\u0017¢\u0006\u0004\b&\u0010%J#\u0010'\u001a\u00020\"2\u0012\u0010#\u001a\u000e\u0012\u0004\u0012\u00020!\u0012\u0004\u0012\u00020\"0 H\u0017¢\u0006\u0004\b'\u0010%J-\u0010*\u001a\u00020\"2\u0012\u0010#\u001a\u000e\u0012\u0004\u0012\u00020!\u0012\u0004\u0012\u00020\"0 2\b\u0010)\u001a\u0004\u0018\u00010(H\u0017¢\u0006\u0004\b*\u0010+J\u0017\u0010.\u001a\n\u0012\u0004\u0012\u00020-\u0018\u00010,H\u0016¢\u0006\u0004\b.\u0010/J\u0010\u00101\u001a\u000200H\u0096@¢\u0006\u0004\b1\u00102J\u000f\u00103\u001a\u00020\"H\u0016¢\u0006\u0004\b3\u00104J\u0017\u00107\u001a\u00020\"2\u0006\u00106\u001a\u000205H\u0016¢\u0006\u0004\b7\u00108J)\u0010>\u001a\u00020\"2\u0006\u0010:\u001a\u0002092\u0006\u0010;\u001a\u0002092\b\u0010=\u001a\u0004\u0018\u00010<H\u0016¢\u0006\u0004\b>\u0010?J!\u0010@\u001a\u00020\"2\u0006\u0010;\u001a\u0002092\b\u0010=\u001a\u0004\u0018\u00010<H\u0016¢\u0006\u0004\b@\u0010AR\u001a\u0010\u0003\u001a\u00020\u00028\u0000X\u0080\u0004¢\u0006\f\n\u0004\b>\u0010B\u001a\u0004\bC\u0010DR\u0016\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b7\u0010ER\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b@\u0010FR\u0016\u0010\t\u001a\u0004\u0018\u00010\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b&\u0010GR\u0016\u0010\u000b\u001a\u0004\u0018\u00010\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bH\u0010IR\u0016\u0010\r\u001a\u0004\u0018\u00010\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b3\u0010JR\u0016\u0010\u000f\u001a\u0004\u0018\u00010\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b$\u0010KR\u0016\u0010\u0011\u001a\u0004\u0018\u00010\u00108\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b.\u0010LR\u0016\u0010\u0013\u001a\u0004\u0018\u00010\u00128\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b'\u0010MR\u0016\u0010\u0015\u001a\u0004\u0018\u00010\u00148\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b*\u0010NR\u0016\u0010\u0017\u001a\u0004\u0018\u00010\u00168\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bO\u0010PR\u0016\u0010\u0019\u001a\u0004\u0018\u00010\u00188\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bQ\u0010RR\u0016\u0010\u001b\u001a\u0004\u0018\u00010\u001a8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bS\u0010TR\u0016\u0010\u001d\u001a\u0004\u0018\u00010\u001c8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bU\u0010VR\u001a\u0010[\u001a\u00020W8\u0016X\u0096\u0004¢\u0006\f\n\u0004\bX\u0010Y\u001a\u0004\bO\u0010ZR\"\u0010b\u001a\u00020\\8\u0000@\u0000X\u0081.¢\u0006\u0012\n\u0004\b]\u0010^\u001a\u0004\bS\u0010_\"\u0004\b`\u0010aR\"\u0010j\u001a\u00020c8\u0000@\u0000X\u0081.¢\u0006\u0012\n\u0004\bd\u0010e\u001a\u0004\bf\u0010g\"\u0004\bh\u0010iR\"\u0010q\u001a\u00020k8\u0000@\u0000X\u0081.¢\u0006\u0012\n\u0004\bl\u0010m\u001a\u0004\bX\u0010n\"\u0004\bo\u0010pR\"\u0010x\u001a\u00020r8\u0000@\u0000X\u0081.¢\u0006\u0012\n\u0004\bs\u0010t\u001a\u0004\bQ\u0010u\"\u0004\bv\u0010wR\"\u0010\u007f\u001a\u00020y8\u0000@\u0000X\u0081.¢\u0006\u0012\n\u0004\bz\u0010{\u001a\u0004\bU\u0010|\"\u0004\b}\u0010~¨\u0006\u0081\u0001"}, m122960d2 = {"Lb03/b;", "Lb03/a;", "Landroid/content/Context;", "context", "Lt03/u;", "socialLoginCredentials", "Lokhttp3/OkHttpClient;", "okHttpClient", "Lv03/a;", "analyticsProvider", "Lv03/c;", "clickStreamAnalyticsProvider", "Lv03/r;", "telemetryProvider", "Lt03/i;", "clientInfoConfig", "Lv03/n;", "experienceApiConfiguration", "Ld23/g;", "trustWidgetProvider", "Lv03/p;", "pageLocationProvider", "Ld23/i;", "performanceTrackerProvider", "Lv03/u;", "experimentProvider", "Ld23/c;", "sharedUIProvider", "Ld23/b;", "migrationProvider", "<init>", "(Landroid/content/Context;Lt03/u;Lokhttp3/OkHttpClient;Lv03/a;Lv03/c;Lv03/r;Lt03/i;Lv03/n;Ld23/g;Lv03/p;Ld23/i;Lv03/u;Ld23/c;Ld23/b;)V", "Lkotlin/Function1;", "Lb23/q0;", "", "actionHandler", "g", "(Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;I)V", "d", "i", "Lg23/b;", "migrationParams", "j", "(Lkotlin/jvm/functions/Function1;Lg23/b;Landroidx/compose/runtime/a;I)V", "", "Lokhttp3/Cookie;", "h", "()Ljava/util/List;", "Lt03/r;", "refreshSession", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", PhoneLaunchActivity.TAG, "()V", "Landroidx/appcompat/app/AppCompatActivity;", "activity", "b", "(Landroidx/appcompat/app/AppCompatActivity;)V", "", "requestCode", "resultCode", "Landroid/content/Intent;", "data", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(IILandroid/content/Intent;)V", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(ILandroid/content/Intent;)V", "Landroid/content/Context;", "getContext$universal_login_release", "()Landroid/content/Context;", "Lt03/u;", "Lokhttp3/OkHttpClient;", "Lv03/a;", "e", "Lv03/c;", "Lv03/r;", "Lt03/i;", "Lv03/n;", "Ld23/g;", "Lv03/p;", "k", "Ld23/i;", "l", "Lv03/u;", "m", "Ld23/c;", "n", "Ld23/b;", "Lc03/a;", "o", "Lc03/a;", "()Lc03/a;", "authenticationMonitor", "Lz03/a;", "p", "Lz03/a;", "()Lz03/a;", "setSecureStorage$universal_login_release", "(Lz03/a;)V", "secureStorage", "Le03/a;", "q", "Le03/a;", "getEventsMediator$universal_login_release", "()Le03/a;", "setEventsMediator$universal_login_release", "(Le03/a;)V", "eventsMediator", "Lk13/a;", "r", "Lk13/a;", "()Lk13/a;", "setUiModule$universal_login_release", "(Lk13/a;)V", "uiModule", "Lj03/e;", "s", "Lj03/e;", "()Lj03/e;", "setNetworkingModule$universal_login_release", "(Lj03/e;)V", "networkingModule", "La13/a;", "t", "La13/a;", "()La13/a;", "setSocialModule$universal_login_release", "(La13/a;)V", "socialModule", "u", "universal-login_release"}, m122961k = 1, m122962mv = {1, 9, 0}, m122964xi = 48)
/* renamed from: b03.b */
/* loaded from: classes13.dex */
public final class C5836b implements InterfaceC5835a {

    /* renamed from: u, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* renamed from: v */
    public static final int f30864v = 8;

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final Context context;

    /* renamed from: b, reason: from kotlin metadata */
    public final ULSocialLoginCredentials socialLoginCredentials;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public final OkHttpClient okHttpClient;

    /* renamed from: d, reason: from kotlin metadata */
    public final InterfaceC76995a analyticsProvider;

    /* renamed from: e, reason: from kotlin metadata */
    public final InterfaceC76997c clickStreamAnalyticsProvider;

    /* renamed from: f, reason: from kotlin metadata */
    public final InterfaceC77012r telemetryProvider;

    /* renamed from: g, reason: from kotlin metadata */
    public final InterfaceC71307i clientInfoConfig;

    /* renamed from: h, reason: from kotlin metadata */
    public final InterfaceC77008n experienceApiConfiguration;

    /* renamed from: i, reason: from kotlin metadata */
    public final InterfaceC21205g trustWidgetProvider;

    /* renamed from: j, reason: from kotlin metadata */
    public final InterfaceC77010p pageLocationProvider;

    /* renamed from: k, reason: from kotlin metadata */
    public final InterfaceC21207i performanceTrackerProvider;

    /* renamed from: l, reason: from kotlin metadata */
    public final InterfaceC77015u experimentProvider;

    /* renamed from: m, reason: from kotlin metadata */
    public final InterfaceC21201c sharedUIProvider;

    /* renamed from: n, reason: from kotlin metadata */
    public final InterfaceC21200b migrationProvider;

    /* renamed from: o, reason: from kotlin metadata */
    @NotNull
    public final C7324a authenticationMonitor;

    /* renamed from: p, reason: from kotlin metadata */
    public InterfaceC86436a secureStorage;

    /* renamed from: q, reason: from kotlin metadata */
    public C23805a eventsMediator;

    /* renamed from: r, reason: from kotlin metadata */
    public InterfaceC38615a uiModule;

    /* renamed from: s, reason: from kotlin metadata */
    public InterfaceC35906e networkingModule;

    /* renamed from: t, reason: from kotlin metadata */
    public InterfaceC0113a socialModule;

    /* compiled from: UniversalLoginSDK.kt */
    @Metadata(m122959d1 = {"\u0000\u0084\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b!\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u001f\b\u0082\b\u0018\u00002\u00020\u0001B¯\u0001\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\n\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\f\u0012\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u000e\u0012\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u0010\u0012\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u0012\u0012\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u0014\u0012\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\u0016\u0012\n\b\u0002\u0010\u0019\u001a\u0004\u0018\u00010\u0018\u0012\n\b\u0002\u0010\u001b\u001a\u0004\u0018\u00010\u001a\u0012\n\b\u0002\u0010\u001d\u001a\u0004\u0018\u00010\u001c¢\u0006\u0004\b\u001e\u0010\u001fJ\u0017\u0010 \u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b \u0010!J\u0017\u0010#\u001a\u00020\u00002\u0006\u0010\"\u001a\u00020\u000eH\u0016¢\u0006\u0004\b#\u0010$J\u0017\u0010&\u001a\u00020\u00002\u0006\u0010%\u001a\u00020\u0004H\u0016¢\u0006\u0004\b&\u0010'J\u0017\u0010(\u001a\u00020\u00002\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b(\u0010)J\u0017\u0010*\u001a\u00020\u00002\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b*\u0010+J\u0017\u0010,\u001a\u00020\u00002\u0006\u0010\r\u001a\u00020\fH\u0016¢\u0006\u0004\b,\u0010-J\u0017\u0010.\u001a\u00020\u00002\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b.\u0010/J\u0017\u00100\u001a\u00020\u00002\u0006\u0010\u0011\u001a\u00020\u0010H\u0016¢\u0006\u0004\b0\u00101J\u0017\u00102\u001a\u00020\u00002\u0006\u0010\u0013\u001a\u00020\u0012H\u0016¢\u0006\u0004\b2\u00103J\u0017\u00104\u001a\u00020\u00002\u0006\u0010\u0015\u001a\u00020\u0014H\u0016¢\u0006\u0004\b4\u00105J\u0017\u00106\u001a\u00020\u00002\u0006\u0010\u0017\u001a\u00020\u0016H\u0016¢\u0006\u0004\b6\u00107J\u0017\u00108\u001a\u00020\u00002\u0006\u0010\u0019\u001a\u00020\u0018H\u0016¢\u0006\u0004\b8\u00109J\u0017\u0010:\u001a\u00020\u00002\u0006\u0010\u001b\u001a\u00020\u001aH\u0016¢\u0006\u0004\b:\u0010;J\u0017\u0010<\u001a\u00020\u00002\u0006\u0010\u001d\u001a\u00020\u001cH\u0016¢\u0006\u0004\b<\u0010=J\u000f\u0010?\u001a\u00020>H\u0016¢\u0006\u0004\b?\u0010@J\u0010\u0010B\u001a\u00020AHÖ\u0001¢\u0006\u0004\bB\u0010CJ\u0010\u0010E\u001a\u00020DHÖ\u0001¢\u0006\u0004\bE\u0010FJ\u001a\u0010J\u001a\u00020I2\b\u0010H\u001a\u0004\u0018\u00010GHÖ\u0003¢\u0006\u0004\bJ\u0010KR\u0018\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bL\u0010MR\u0018\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bN\u0010OR\u0018\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bP\u0010QR\u0018\u0010\t\u001a\u0004\u0018\u00010\b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bR\u0010SR\u0018\u0010\u000b\u001a\u0004\u0018\u00010\n8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bT\u0010UR\u0018\u0010\r\u001a\u0004\u0018\u00010\f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bV\u0010WR\u0018\u0010\u000f\u001a\u0004\u0018\u00010\u000e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bX\u0010YR\u0018\u0010\u0011\u001a\u0004\u0018\u00010\u00108\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bZ\u0010[R\u0018\u0010\u0013\u001a\u0004\u0018\u00010\u00128\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\\\u0010]R\u0018\u0010\u0015\u001a\u0004\u0018\u00010\u00148\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b^\u0010_R\u0018\u0010\u0017\u001a\u0004\u0018\u00010\u00168\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b`\u0010aR\u0018\u0010\u0019\u001a\u0004\u0018\u00010\u00188\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bb\u0010cR\u0018\u0010\u001b\u001a\u0004\u0018\u00010\u001a8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bd\u0010eR\u0018\u0010\u001d\u001a\u0004\u0018\u00010\u001c8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bf\u0010g¨\u0006h"}, m122960d2 = {"Lb03/b$a;", "Lb03/a$a;", "Landroid/content/Context;", "context", "Lt03/u;", "socialLoginCredentials", "Lokhttp3/OkHttpClient;", "okHttpClient", "Lv03/a;", "analyticsProvider", "Lv03/c;", "clickStreamAnalyticsProvider", "Lv03/r;", "telemetryProvider", "Lt03/i;", "clientInfoConfig", "Lv03/n;", "experienceApiConfiguration", "Ld23/g;", "trustWidgetProvider", "Lv03/p;", "pageLocationProvider", "Ld23/i;", "performanceTrackerProvider", "Lv03/u;", "experimentProvider", "Ld23/c;", "sharedUIProvider", "Ld23/b;", "migrationProvider", "<init>", "(Landroid/content/Context;Lt03/u;Lokhttp3/OkHttpClient;Lv03/a;Lv03/c;Lv03/r;Lt03/i;Lv03/n;Ld23/g;Lv03/p;Ld23/i;Lv03/u;Ld23/c;Ld23/b;)V", "r", "(Landroid/content/Context;)Lb03/b$a;", "config", "q", "(Lt03/i;)Lb03/b$a;", "credentials", "z", "(Lt03/u;)Lb03/b$a;", "o", "(Lv03/a;)Lb03/b$a;", "p", "(Lv03/c;)Lb03/b$a;", "A", "(Lv03/r;)Lb03/b$a;", Defaults.ABLY_VERSION_PARAM, "(Lokhttp3/OkHttpClient;)Lb03/b$a;", "s", "(Lv03/n;)Lb03/b$a;", "B", "(Ld23/g;)Lb03/b$a;", "w", "(Lv03/p;)Lb03/b$a;", "x", "(Ld23/i;)Lb03/b$a;", "t", "(Lv03/u;)Lb03/b$a;", "y", "(Ld23/c;)Lb03/b$a;", "u", "(Ld23/b;)Lb03/b$a;", "Lb03/a;", "build", "()Lb03/a;", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Landroid/content/Context;", "b", "Lt03/u;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Lokhttp3/OkHttpClient;", "d", "Lv03/a;", "e", "Lv03/c;", PhoneLaunchActivity.TAG, "Lv03/r;", "g", "Lt03/i;", "h", "Lv03/n;", "i", "Ld23/g;", "j", "Lv03/p;", "k", "Ld23/i;", "l", "Lv03/u;", "m", "Ld23/c;", "n", "Ld23/b;", "universal-login_release"}, m122961k = 1, m122962mv = {1, 9, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: b03.b$a, reason: from toString */
    public static final /* data */ class Builder implements InterfaceC5835a.a {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        public Context context;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public ULSocialLoginCredentials socialLoginCredentials;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        public OkHttpClient okHttpClient;

        /* renamed from: d, reason: from kotlin metadata and from toString */
        public InterfaceC76995a analyticsProvider;

        /* renamed from: e, reason: from kotlin metadata and from toString */
        public InterfaceC76997c clickStreamAnalyticsProvider;

        /* renamed from: f, reason: from kotlin metadata and from toString */
        public InterfaceC77012r telemetryProvider;

        /* renamed from: g, reason: from kotlin metadata and from toString */
        public InterfaceC71307i clientInfoConfig;

        /* renamed from: h, reason: from kotlin metadata and from toString */
        public InterfaceC77008n experienceApiConfiguration;

        /* renamed from: i, reason: from kotlin metadata and from toString */
        public InterfaceC21205g trustWidgetProvider;

        /* renamed from: j, reason: from kotlin metadata and from toString */
        public InterfaceC77010p pageLocationProvider;

        /* renamed from: k, reason: from kotlin metadata and from toString */
        public InterfaceC21207i performanceTrackerProvider;

        /* renamed from: l, reason: from kotlin metadata and from toString */
        public InterfaceC77015u experimentProvider;

        /* renamed from: m, reason: from kotlin metadata and from toString */
        public InterfaceC21201c sharedUIProvider;

        /* renamed from: n, reason: from kotlin metadata and from toString */
        public InterfaceC21200b migrationProvider;

        public Builder() {
            this(null, null, null, null, null, null, null, null, null, null, null, null, null, null, 16383, null);
        }

        @Override // b03.InterfaceC5835a.a
        @NotNull
        /* renamed from: A, reason: merged with bridge method [inline-methods] */
        public Builder mo26383f(@NotNull InterfaceC77012r telemetryProvider) {
            Intrinsics.checkNotNullParameter(telemetryProvider, "telemetryProvider");
            this.telemetryProvider = telemetryProvider;
            return this;
        }

        @Override // b03.InterfaceC5835a.a
        @NotNull
        /* renamed from: B, reason: merged with bridge method [inline-methods] */
        public Builder mo26382e(@NotNull InterfaceC21205g trustWidgetProvider) {
            Intrinsics.checkNotNullParameter(trustWidgetProvider, "trustWidgetProvider");
            this.trustWidgetProvider = trustWidgetProvider;
            return this;
        }

        @Override // b03.InterfaceC5835a.a
        @NotNull
        public InterfaceC5835a build() throws C26237e, C26236d, C26235c, C26234b, C26233a {
            if (this.context == null) {
                throw new C26234b("You need to provide a valid context to initialize the SDK");
            }
            if (this.clientInfoConfig == null) {
                throw new C26233a("You need to provide a full ContextInputConfiguration. You can do it using the .setConfiguration(config: ContextInputConfiguration) method");
            }
            if (this.experienceApiConfiguration == null) {
                throw new C26233a("You need to provide a full ExperienceApiConfiguration. You can do it using the .setExperienceApiConfiguration(experienceApiConfiguration: ExperienceApiConfiguration) method");
            }
            if (this.okHttpClient == null) {
                throw new C26236d("You need to provide a valid OkHttpClient to initialize the SDK");
            }
            if (this.sharedUIProvider == null) {
                throw new C26237e("You need to provide a valid SharedUIProvider to initialize the SDK");
            }
            if (this.migrationProvider == null) {
                throw new C26235c("You need to provide a valid MigrationProvider to initialize the SDK");
            }
            Context context = this.context;
            Intrinsics.m123812g(context);
            ULSocialLoginCredentials uLSocialLoginCredentials = this.socialLoginCredentials;
            OkHttpClient okHttpClient = this.okHttpClient;
            Intrinsics.m123812g(okHttpClient);
            return new C5836b(context, uLSocialLoginCredentials, okHttpClient, this.analyticsProvider, this.clickStreamAnalyticsProvider, this.telemetryProvider, this.clientInfoConfig, this.experienceApiConfiguration, this.trustWidgetProvider, this.pageLocationProvider, this.performanceTrackerProvider, this.experimentProvider, this.sharedUIProvider, this.migrationProvider);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Builder)) {
                return false;
            }
            Builder builder = (Builder) other;
            return Intrinsics.m123810e(this.context, builder.context) && Intrinsics.m123810e(this.socialLoginCredentials, builder.socialLoginCredentials) && Intrinsics.m123810e(this.okHttpClient, builder.okHttpClient) && Intrinsics.m123810e(this.analyticsProvider, builder.analyticsProvider) && Intrinsics.m123810e(this.clickStreamAnalyticsProvider, builder.clickStreamAnalyticsProvider) && Intrinsics.m123810e(this.telemetryProvider, builder.telemetryProvider) && Intrinsics.m123810e(this.clientInfoConfig, builder.clientInfoConfig) && Intrinsics.m123810e(this.experienceApiConfiguration, builder.experienceApiConfiguration) && Intrinsics.m123810e(this.trustWidgetProvider, builder.trustWidgetProvider) && Intrinsics.m123810e(this.pageLocationProvider, builder.pageLocationProvider) && Intrinsics.m123810e(this.performanceTrackerProvider, builder.performanceTrackerProvider) && Intrinsics.m123810e(this.experimentProvider, builder.experimentProvider) && Intrinsics.m123810e(this.sharedUIProvider, builder.sharedUIProvider) && Intrinsics.m123810e(this.migrationProvider, builder.migrationProvider);
        }

        public int hashCode() {
            Context context = this.context;
            int iHashCode = (context == null ? 0 : context.hashCode()) * 31;
            ULSocialLoginCredentials uLSocialLoginCredentials = this.socialLoginCredentials;
            int iHashCode2 = (iHashCode + (uLSocialLoginCredentials == null ? 0 : uLSocialLoginCredentials.hashCode())) * 31;
            OkHttpClient okHttpClient = this.okHttpClient;
            int iHashCode3 = (iHashCode2 + (okHttpClient == null ? 0 : okHttpClient.hashCode())) * 31;
            InterfaceC76995a interfaceC76995a = this.analyticsProvider;
            int iHashCode4 = (iHashCode3 + (interfaceC76995a == null ? 0 : interfaceC76995a.hashCode())) * 31;
            InterfaceC76997c interfaceC76997c = this.clickStreamAnalyticsProvider;
            int iHashCode5 = (iHashCode4 + (interfaceC76997c == null ? 0 : interfaceC76997c.hashCode())) * 31;
            InterfaceC77012r interfaceC77012r = this.telemetryProvider;
            int iHashCode6 = (iHashCode5 + (interfaceC77012r == null ? 0 : interfaceC77012r.hashCode())) * 31;
            InterfaceC71307i interfaceC71307i = this.clientInfoConfig;
            int iHashCode7 = (iHashCode6 + (interfaceC71307i == null ? 0 : interfaceC71307i.hashCode())) * 31;
            InterfaceC77008n interfaceC77008n = this.experienceApiConfiguration;
            int iHashCode8 = (iHashCode7 + (interfaceC77008n == null ? 0 : interfaceC77008n.hashCode())) * 31;
            InterfaceC21205g interfaceC21205g = this.trustWidgetProvider;
            int iHashCode9 = (iHashCode8 + (interfaceC21205g == null ? 0 : interfaceC21205g.hashCode())) * 31;
            InterfaceC77010p interfaceC77010p = this.pageLocationProvider;
            int iHashCode10 = (iHashCode9 + (interfaceC77010p == null ? 0 : interfaceC77010p.hashCode())) * 31;
            InterfaceC21207i interfaceC21207i = this.performanceTrackerProvider;
            int iHashCode11 = (iHashCode10 + (interfaceC21207i == null ? 0 : interfaceC21207i.hashCode())) * 31;
            InterfaceC77015u interfaceC77015u = this.experimentProvider;
            int iHashCode12 = (iHashCode11 + (interfaceC77015u == null ? 0 : interfaceC77015u.hashCode())) * 31;
            InterfaceC21201c interfaceC21201c = this.sharedUIProvider;
            int iHashCode13 = (iHashCode12 + (interfaceC21201c == null ? 0 : interfaceC21201c.hashCode())) * 31;
            InterfaceC21200b interfaceC21200b = this.migrationProvider;
            return iHashCode13 + (interfaceC21200b != null ? interfaceC21200b.hashCode() : 0);
        }

        @Override // b03.InterfaceC5835a.a
        @NotNull
        /* renamed from: o, reason: merged with bridge method [inline-methods] */
        public Builder mo26379b(@NotNull InterfaceC76995a analyticsProvider) {
            Intrinsics.checkNotNullParameter(analyticsProvider, "analyticsProvider");
            this.analyticsProvider = analyticsProvider;
            return this;
        }

        @Override // b03.InterfaceC5835a.a
        @NotNull
        /* renamed from: p, reason: merged with bridge method [inline-methods] */
        public Builder mo26391n(@NotNull InterfaceC76997c clickStreamAnalyticsProvider) {
            Intrinsics.checkNotNullParameter(clickStreamAnalyticsProvider, "clickStreamAnalyticsProvider");
            this.clickStreamAnalyticsProvider = clickStreamAnalyticsProvider;
            return this;
        }

        @Override // b03.InterfaceC5835a.a
        @NotNull
        /* renamed from: q, reason: merged with bridge method [inline-methods] */
        public Builder mo26381d(@NotNull InterfaceC71307i config) {
            Intrinsics.checkNotNullParameter(config, "config");
            this.clientInfoConfig = config;
            return this;
        }

        @Override // b03.InterfaceC5835a.a
        @NotNull
        /* renamed from: r, reason: merged with bridge method [inline-methods] */
        public Builder mo26389l(@NotNull Context context) {
            Intrinsics.checkNotNullParameter(context, "context");
            this.context = context;
            return this;
        }

        @Override // b03.InterfaceC5835a.a
        @NotNull
        /* renamed from: s, reason: merged with bridge method [inline-methods] */
        public Builder mo26384g(@NotNull InterfaceC77008n experienceApiConfiguration) {
            Intrinsics.checkNotNullParameter(experienceApiConfiguration, "experienceApiConfiguration");
            this.experienceApiConfiguration = experienceApiConfiguration;
            return this;
        }

        @Override // b03.InterfaceC5835a.a
        @NotNull
        /* renamed from: t, reason: merged with bridge method [inline-methods] */
        public Builder mo26380c(@NotNull InterfaceC77015u experimentProvider) {
            Intrinsics.checkNotNullParameter(experimentProvider, "experimentProvider");
            this.experimentProvider = experimentProvider;
            return this;
        }

        @NotNull
        public String toString() {
            return "Builder(context=" + this.context + ", socialLoginCredentials=" + this.socialLoginCredentials + ", okHttpClient=" + this.okHttpClient + ", analyticsProvider=" + this.analyticsProvider + ", clickStreamAnalyticsProvider=" + this.clickStreamAnalyticsProvider + ", telemetryProvider=" + this.telemetryProvider + ", clientInfoConfig=" + this.clientInfoConfig + ", experienceApiConfiguration=" + this.experienceApiConfiguration + ", trustWidgetProvider=" + this.trustWidgetProvider + ", pageLocationProvider=" + this.pageLocationProvider + ", performanceTrackerProvider=" + this.performanceTrackerProvider + ", experimentProvider=" + this.experimentProvider + ", sharedUIProvider=" + this.sharedUIProvider + ", migrationProvider=" + this.migrationProvider + ")";
        }

        @Override // b03.InterfaceC5835a.a
        @NotNull
        /* renamed from: u, reason: merged with bridge method [inline-methods] */
        public Builder mo26388k(@NotNull InterfaceC21200b migrationProvider) {
            Intrinsics.checkNotNullParameter(migrationProvider, "migrationProvider");
            this.migrationProvider = migrationProvider;
            return this;
        }

        @Override // b03.InterfaceC5835a.a
        @NotNull
        /* renamed from: v, reason: merged with bridge method [inline-methods] */
        public Builder mo26385h(@NotNull OkHttpClient okHttpClient) {
            Intrinsics.checkNotNullParameter(okHttpClient, "okHttpClient");
            this.okHttpClient = okHttpClient;
            return this;
        }

        @Override // b03.InterfaceC5835a.a
        @NotNull
        /* renamed from: w, reason: merged with bridge method [inline-methods] */
        public Builder mo26378a(@NotNull InterfaceC77010p pageLocationProvider) {
            Intrinsics.checkNotNullParameter(pageLocationProvider, "pageLocationProvider");
            this.pageLocationProvider = pageLocationProvider;
            return this;
        }

        @Override // b03.InterfaceC5835a.a
        @NotNull
        /* renamed from: x, reason: merged with bridge method [inline-methods] */
        public Builder mo26387j(@NotNull InterfaceC21207i performanceTrackerProvider) {
            Intrinsics.checkNotNullParameter(performanceTrackerProvider, "performanceTrackerProvider");
            this.performanceTrackerProvider = performanceTrackerProvider;
            return this;
        }

        @Override // b03.InterfaceC5835a.a
        @NotNull
        /* renamed from: y, reason: merged with bridge method [inline-methods] */
        public Builder mo26386i(@NotNull InterfaceC21201c sharedUIProvider) {
            Intrinsics.checkNotNullParameter(sharedUIProvider, "sharedUIProvider");
            this.sharedUIProvider = sharedUIProvider;
            return this;
        }

        @Override // b03.InterfaceC5835a.a
        @NotNull
        /* renamed from: z, reason: merged with bridge method [inline-methods] */
        public Builder mo26390m(@NotNull ULSocialLoginCredentials credentials) {
            Intrinsics.checkNotNullParameter(credentials, "credentials");
            this.socialLoginCredentials = credentials;
            return this;
        }

        public Builder(Context context, ULSocialLoginCredentials uLSocialLoginCredentials, OkHttpClient okHttpClient, InterfaceC76995a interfaceC76995a, InterfaceC76997c interfaceC76997c, InterfaceC77012r interfaceC77012r, InterfaceC71307i interfaceC71307i, InterfaceC77008n interfaceC77008n, InterfaceC21205g interfaceC21205g, InterfaceC77010p interfaceC77010p, InterfaceC21207i interfaceC21207i, InterfaceC77015u interfaceC77015u, InterfaceC21201c interfaceC21201c, InterfaceC21200b interfaceC21200b) {
            this.context = context;
            this.socialLoginCredentials = uLSocialLoginCredentials;
            this.okHttpClient = okHttpClient;
            this.analyticsProvider = interfaceC76995a;
            this.clickStreamAnalyticsProvider = interfaceC76997c;
            this.telemetryProvider = interfaceC77012r;
            this.clientInfoConfig = interfaceC71307i;
            this.experienceApiConfiguration = interfaceC77008n;
            this.trustWidgetProvider = interfaceC21205g;
            this.pageLocationProvider = interfaceC77010p;
            this.performanceTrackerProvider = interfaceC21207i;
            this.experimentProvider = interfaceC77015u;
            this.sharedUIProvider = interfaceC21201c;
            this.migrationProvider = interfaceC21200b;
        }

        public /* synthetic */ Builder(Context context, ULSocialLoginCredentials uLSocialLoginCredentials, OkHttpClient okHttpClient, InterfaceC76995a interfaceC76995a, InterfaceC76997c interfaceC76997c, InterfaceC77012r interfaceC77012r, InterfaceC71307i interfaceC71307i, InterfaceC77008n interfaceC77008n, InterfaceC21205g interfaceC21205g, InterfaceC77010p interfaceC77010p, InterfaceC21207i interfaceC21207i, InterfaceC77015u interfaceC77015u, InterfaceC21201c interfaceC21201c, InterfaceC21200b interfaceC21200b, int i14, DefaultConstructorMarker defaultConstructorMarker) {
            this((i14 & 1) != 0 ? null : context, (i14 & 2) != 0 ? null : uLSocialLoginCredentials, (i14 & 4) != 0 ? null : okHttpClient, (i14 & 8) != 0 ? null : interfaceC76995a, (i14 & 16) != 0 ? null : interfaceC76997c, (i14 & 32) != 0 ? null : interfaceC77012r, (i14 & 64) != 0 ? null : interfaceC71307i, (i14 & 128) != 0 ? null : interfaceC77008n, (i14 & 256) != 0 ? null : interfaceC21205g, (i14 & 512) != 0 ? null : interfaceC77010p, (i14 & 1024) != 0 ? null : interfaceC21207i, (i14 & 2048) != 0 ? null : interfaceC77015u, (i14 & 4096) != 0 ? null : interfaceC21201c, (i14 & Segment.SIZE) != 0 ? null : interfaceC21200b);
        }
    }

    /* compiled from: UniversalLoginSDK.kt */
    @Metadata(m122959d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\r\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, m122960d2 = {"Lb03/b$b;", "", "<init>", "()V", "Lb03/a$a;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Lb03/a$a;", "universal-login_release"}, m122961k = 1, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: b03.b$b, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        /* renamed from: a */
        public final InterfaceC5835a.a m26411a() {
            return new Builder(null, null, null, null, null, null, null, null, null, null, null, null, null, null, 16383, null);
        }

        public Companion() {
        }
    }

    /* compiled from: UniversalLoginSDK.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: b03.b$c */
    public static final class c extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: e */
        public final /* synthetic */ Function1<AbstractC5920q0, Unit> f30900e;

        /* renamed from: f */
        public final /* synthetic */ int f30901f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public c(Function1<? super AbstractC5920q0, Unit> function1, int i14) {
            super(2);
            this.f30900e = function1;
            this.f30901f = i14;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
            C5836b.this.mo26376i(this.f30900e, interfaceC3048a, C53512x1.m167679a(this.f30901f | 1));
        }
    }

    /* compiled from: UniversalLoginSDK.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: b03.b$d */
    public static final class d extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: e */
        public final /* synthetic */ Function1<AbstractC5920q0, Unit> f30903e;

        /* renamed from: f */
        public final /* synthetic */ MigrationParams f30904f;

        /* renamed from: g */
        public final /* synthetic */ int f30905g;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public d(Function1<? super AbstractC5920q0, Unit> function1, MigrationParams migrationParams, int i14) {
            super(2);
            this.f30903e = function1;
            this.f30904f = migrationParams;
            this.f30905g = i14;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
            C5836b.this.mo26377j(this.f30903e, this.f30904f, interfaceC3048a, C53512x1.m167679a(this.f30905g | 1));
        }
    }

    /* compiled from: UniversalLoginSDK.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: b03.b$e */
    public static final class e extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: e */
        public final /* synthetic */ Function1<AbstractC5920q0, Unit> f30907e;

        /* renamed from: f */
        public final /* synthetic */ int f30908f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public e(Function1<? super AbstractC5920q0, Unit> function1, int i14) {
            super(2);
            this.f30907e = function1;
            this.f30908f = i14;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
            C5836b.this.mo26374g(this.f30907e, interfaceC3048a, C53512x1.m167679a(this.f30908f | 1));
        }
    }

    /* compiled from: UniversalLoginSDK.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: b03.b$f */
    public static final class f extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: e */
        public final /* synthetic */ Function1<AbstractC5920q0, Unit> f30910e;

        /* renamed from: f */
        public final /* synthetic */ int f30911f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public f(Function1<? super AbstractC5920q0, Unit> function1, int i14) {
            super(2);
            this.f30910e = function1;
            this.f30911f = i14;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
            C5836b.this.mo26371d(this.f30910e, interfaceC3048a, C53512x1.m167679a(this.f30911f | 1));
        }
    }

    public C5836b(@NotNull Context context, ULSocialLoginCredentials uLSocialLoginCredentials, @NotNull OkHttpClient okHttpClient, InterfaceC76995a interfaceC76995a, InterfaceC76997c interfaceC76997c, InterfaceC77012r interfaceC77012r, InterfaceC71307i interfaceC71307i, InterfaceC77008n interfaceC77008n, InterfaceC21205g interfaceC21205g, InterfaceC77010p interfaceC77010p, InterfaceC21207i interfaceC21207i, InterfaceC77015u interfaceC77015u, InterfaceC21201c interfaceC21201c, InterfaceC21200b interfaceC21200b) {
        String naverIdpId;
        String naverClientId;
        String googleClientId;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(okHttpClient, "okHttpClient");
        this.context = context;
        this.socialLoginCredentials = uLSocialLoginCredentials;
        this.okHttpClient = okHttpClient;
        this.analyticsProvider = interfaceC76995a;
        this.clickStreamAnalyticsProvider = interfaceC76997c;
        this.telemetryProvider = interfaceC77012r;
        this.clientInfoConfig = interfaceC71307i;
        this.experienceApiConfiguration = interfaceC77008n;
        this.trustWidgetProvider = interfaceC21205g;
        this.pageLocationProvider = interfaceC77010p;
        this.performanceTrackerProvider = interfaceC21207i;
        this.experimentProvider = interfaceC77015u;
        this.sharedUIProvider = interfaceC21201c;
        this.migrationProvider = interfaceC21200b;
        this.authenticationMonitor = C7324a.f38014a;
        InterfaceC21043c.a aVarM61736a = C21041a.m61736a();
        aVarM61736a.mo61748f(context);
        if (interfaceC76995a != null) {
            aVarM61736a.mo61750h(interfaceC76995a);
        }
        if (interfaceC76997c != null) {
            aVarM61736a.mo61751i(interfaceC76997c);
        }
        if (interfaceC77012r != null) {
            aVarM61736a.mo61753k(interfaceC77012r);
        }
        if (uLSocialLoginCredentials != null && (googleClientId = uLSocialLoginCredentials.getGoogleClientId()) != null) {
            aVarM61736a.mo61757o(googleClientId);
        }
        if (uLSocialLoginCredentials != null && (naverClientId = uLSocialLoginCredentials.getNaverClientId()) != null) {
            aVarM61736a.mo61755m(naverClientId);
        }
        if (uLSocialLoginCredentials != null && (naverIdpId = uLSocialLoginCredentials.getNaverIdpId()) != null) {
            aVarM61736a.mo61747e(naverIdpId);
        }
        if (interfaceC71307i != null) {
            aVarM61736a.mo61743a(interfaceC71307i);
        }
        if (interfaceC77008n != null) {
            aVarM61736a.mo61754l(interfaceC77008n);
        }
        aVarM61736a.mo61758p(okHttpClient);
        if (interfaceC21205g != null) {
            aVarM61736a.mo61746d(interfaceC21205g);
        }
        if (interfaceC77010p != null) {
            aVarM61736a.mo61744b(interfaceC77010p);
        }
        if (interfaceC21207i != null) {
            aVarM61736a.mo61752j(interfaceC21207i);
        }
        if (interfaceC77015u != null) {
            aVarM61736a.mo61745c(interfaceC77015u);
        }
        if (interfaceC21201c != null) {
            aVarM61736a.mo61749g(interfaceC21201c);
        }
        if (interfaceC21200b != null) {
            aVarM61736a.mo61756n(interfaceC21200b);
        }
        aVarM61736a.create().mo61812a(this);
    }

    @Override // b03.InterfaceC5835a
    /* renamed from: a */
    public void mo26368a(int requestCode, int resultCode, Intent data) {
        m26395n().mo335a(requestCode, resultCode, data);
    }

    @Override // b03.InterfaceC5835a
    /* renamed from: b */
    public void mo26369b(@NotNull AppCompatActivity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        m26395n().mo336b(activity);
    }

    @Override // b03.InterfaceC5835a
    /* renamed from: c */
    public void mo26370c(int resultCode, Intent data) {
        m26395n().mo337c(resultCode, data);
    }

    @Override // b03.InterfaceC5835a
    /* renamed from: d */
    public void mo26371d(@NotNull Function1<? super AbstractC5920q0, Unit> actionHandler, InterfaceC3048a interfaceC3048a, int i14) {
        Intrinsics.checkNotNullParameter(actionHandler, "actionHandler");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(1903646548);
        if (C3049b.m12463J()) {
            C3049b.m12472S(1903646548, i14, -1, "com.eg.universal_login.UniversalLoginSDK.GetSignUpView (UniversalLoginSDK.kt:141)");
        }
        InterfaceC21207i interfaceC21207i = this.performanceTrackerProvider;
        if (interfaceC21207i != null) {
            interfaceC21207i.screenStart("app_account_signin_ul");
        }
        m26396o().mo115483b(actionHandler, AbstractC7438e.f.f38444b, interfaceC3048aMo12172C, (i14 & 14) | 512 | (AbstractC7438e.f.f38445c << 3));
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new f(actionHandler, i14));
        }
    }

    @Override // b03.InterfaceC5835a
    /* renamed from: f */
    public void mo26373f() {
        m26395n().mo339e();
        m26393l().mo107332b();
    }

    @Override // b03.InterfaceC5835a
    /* renamed from: g */
    public void mo26374g(@NotNull Function1<? super AbstractC5920q0, Unit> actionHandler, InterfaceC3048a interfaceC3048a, int i14) {
        Intrinsics.checkNotNullParameter(actionHandler, "actionHandler");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-1143906850);
        if (C3049b.m12463J()) {
            C3049b.m12472S(-1143906850, i14, -1, "com.eg.universal_login.UniversalLoginSDK.GetSignInView (UniversalLoginSDK.kt:132)");
        }
        InterfaceC21207i interfaceC21207i = this.performanceTrackerProvider;
        if (interfaceC21207i != null) {
            interfaceC21207i.screenStart("app_account_signin_ul");
        }
        m26396o().mo115483b(actionHandler, AbstractC7438e.e.f38442b, interfaceC3048aMo12172C, (i14 & 14) | 512 | (AbstractC7438e.e.f38443c << 3));
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new e(actionHandler, i14));
        }
    }

    @Override // b03.InterfaceC5835a
    /* renamed from: h */
    public List<Cookie> mo26375h() {
        List<SessionAction.Session> listM223036a;
        String url;
        InterfaceC77008n interfaceC77008n = this.experienceApiConfiguration;
        String strM197862c = (interfaceC77008n == null || (url = interfaceC77008n.getUrl()) == null) ? null : C63535h.m197862c(url);
        ULUserSession uLUserSessionMo271221c = m26394m().mo271221c();
        if (uLUserSessionMo271221c == null || (listM223036a = uLUserSessionMo271221c.m223036a()) == null) {
            return null;
        }
        return C63535h.m197864e(listM223036a, strM197862c);
    }

    @Override // b03.InterfaceC5835a
    /* renamed from: i */
    public void mo26376i(@NotNull Function1<? super AbstractC5920q0, Unit> actionHandler, InterfaceC3048a interfaceC3048a, int i14) {
        Intrinsics.checkNotNullParameter(actionHandler, "actionHandler");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-11011180);
        if (C3049b.m12463J()) {
            C3049b.m12472S(-11011180, i14, -1, "com.eg.universal_login.UniversalLoginSDK.GetHybridLoginFullScreenView (UniversalLoginSDK.kt:166)");
        }
        InterfaceC21207i interfaceC21207i = this.performanceTrackerProvider;
        if (interfaceC21207i != null) {
            interfaceC21207i.screenStart("app_account_contextual_login_ul_sdui");
        }
        m26396o().mo115483b(actionHandler, AbstractC7438e.b.f38437b, interfaceC3048aMo12172C, (i14 & 14) | 512 | (AbstractC7438e.b.f38438c << 3));
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new c(actionHandler, i14));
        }
    }

    @Override // b03.InterfaceC5835a
    /* renamed from: j */
    public void mo26377j(@NotNull Function1<? super AbstractC5920q0, Unit> actionHandler, MigrationParams migrationParams, InterfaceC3048a interfaceC3048a, int i14) {
        Intrinsics.checkNotNullParameter(actionHandler, "actionHandler");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-2030117347);
        if (C3049b.m12463J()) {
            C3049b.m12472S(-2030117347, i14, -1, "com.eg.universal_login.UniversalLoginSDK.GetSetPasswordScreenView (UniversalLoginSDK.kt:178)");
        }
        m26396o().mo115482a(actionHandler, AbstractC7438e.d.f38440b, migrationParams, interfaceC3048aMo12172C, (i14 & 14) | 4096 | (AbstractC7438e.d.f38441c << 3) | (MigrationParams.f106963c << 6) | ((i14 << 3) & 896));
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new d(actionHandler, migrationParams, i14));
        }
    }

    @Override // b03.InterfaceC5835a
    @NotNull
    /* renamed from: k, reason: from getter and merged with bridge method [inline-methods] */
    public C7324a mo26372e() {
        return this.authenticationMonitor;
    }

    @NotNull
    /* renamed from: l */
    public final InterfaceC35906e m26393l() {
        InterfaceC35906e interfaceC35906e = this.networkingModule;
        if (interfaceC35906e != null) {
            return interfaceC35906e;
        }
        Intrinsics.m123828w("networkingModule");
        return null;
    }

    @NotNull
    /* renamed from: m */
    public final InterfaceC86436a m26394m() {
        InterfaceC86436a interfaceC86436a = this.secureStorage;
        if (interfaceC86436a != null) {
            return interfaceC86436a;
        }
        Intrinsics.m123828w("secureStorage");
        return null;
    }

    @NotNull
    /* renamed from: n */
    public final InterfaceC0113a m26395n() {
        InterfaceC0113a interfaceC0113a = this.socialModule;
        if (interfaceC0113a != null) {
            return interfaceC0113a;
        }
        Intrinsics.m123828w("socialModule");
        return null;
    }

    @NotNull
    /* renamed from: o */
    public final InterfaceC38615a m26396o() {
        InterfaceC38615a interfaceC38615a = this.uiModule;
        if (interfaceC38615a != null) {
            return interfaceC38615a;
        }
        Intrinsics.m123828w("uiModule");
        return null;
    }

    @Override // b03.InterfaceC5835a
    public Object refreshSession(@NotNull Continuation<? super ULRefreshResult> continuation) {
        return m26393l().refreshSession(continuation);
    }
}
