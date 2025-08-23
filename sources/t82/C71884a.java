package t82;

import android.content.Context;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.cars.utils.ReqResponseLog;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import du3.C23268a;
import gl3.C30335a;
import gl3.C30336b;
import java.security.MessageDigest;
import java.util.Arrays;
import java.util.UUID;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.Charsets;
import org.jetbrains.annotations.NotNull;
import p594s3.C67124a;
import p594s3.C67153o0;
import p594s3.C67155p0;
import p594s3.C67157q0;
import p594s3.C67159r0;
import p594s3.InterfaceC67142j;
import tz2.InterfaceC74589u;

/* compiled from: CredentialManagerHelper.kt */
@Metadata(m122959d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\n\b\u0007\u0018\u0000 .2\u00020\u0001:\u0001&B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u0018\u0010\t\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0086@¢\u0006\u0004\b\t\u0010\nJ\"\u0010\u000e\u001a\u0004\u0018\u00010\r2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0005\u001a\u00020\u0004H\u0086@¢\u0006\u0004\b\u000e\u0010\u000fJ\"\u0010\u0010\u001a\u0004\u0018\u00010\r2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\f\u001a\u00020\u000bH\u0086@¢\u0006\u0004\b\u0010\u0010\u0011J\"\u0010\u0014\u001a\u0004\u0018\u00010\r2\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0005\u001a\u00020\u0004H\u0082@¢\u0006\u0004\b\u0014\u0010\u0015J\u0017\u0010\u0017\u001a\u00020\u00162\u0006\u0010\f\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u0017\u0010\u0018J\u0017\u0010\u001a\u001a\u00020\u00122\u0006\u0010\u0019\u001a\u00020\u0016H\u0002¢\u0006\u0004\b\u001a\u0010\u001bJ\u0017\u0010\u001d\u001a\u00020\u001c2\u0006\u0010\f\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u001d\u0010\u001eJ\u0017\u0010!\u001a\u00020\u00122\u0006\u0010 \u001a\u00020\u001fH\u0002¢\u0006\u0004\b!\u0010\"J\u000f\u0010#\u001a\u00020\u000bH\u0002¢\u0006\u0004\b#\u0010$R*\u0010-\u001a\u0004\u0018\u00010%8\u0006@\u0006X\u0087\u000e¢\u0006\u0018\n\u0004\b&\u0010'\u0012\u0004\b,\u0010\u0003\u001a\u0004\b(\u0010)\"\u0004\b*\u0010+¨\u0006/"}, m122960d2 = {"Lt82/a;", "", "<init>", "()V", "Landroid/content/Context;", "context", "", "j", "(Landroid/content/Context;)V", "m", "(Landroid/content/Context;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "googleClientId", "Ls3/p0;", "l", "(Ljava/lang/String;Landroid/content/Context;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "k", "(Landroid/content/Context;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Ls3/o0;", ReqResponseLog.KEY_REQUEST, "e", "(Ls3/o0;Landroid/content/Context;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lgl3/b;", "i", "(Ljava/lang/String;)Lgl3/b;", "signInWithGoogleOption", PhoneLaunchActivity.TAG, "(Lgl3/b;)Ls3/o0;", "Lgl3/a;", "g", "(Ljava/lang/String;)Lgl3/a;", "Ls3/q0;", "credentialOption", "h", "(Ls3/q0;)Ls3/o0;", "d", "()Ljava/lang/String;", "Ls3/j;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ls3/j;", "getCredentialManager", "()Ls3/j;", "setCredentialManager", "(Ls3/j;)V", "getCredentialManager$annotations", "credentialManager", "b", "identity_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: t82.a */
/* loaded from: classes19.dex */
public final class C71884a {

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* renamed from: c */
    public static final int f288207c = 8;

    /* renamed from: d */
    public static volatile C71884a f288208d;

    /* renamed from: e */
    public static InterfaceC74589u f288209e;

    /* renamed from: a, reason: from kotlin metadata */
    public InterfaceC67142j credentialManager;

    /* compiled from: CredentialManagerHelper.kt */
    @Metadata(m122959d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0007\u0010\bR\u0018\u0010\t\u001a\u0004\u0018\u00010\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\t\u0010\nR\u0018\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0005\u0010\u000b¨\u0006\f"}, m122960d2 = {"Lt82/a$a;", "", "<init>", "()V", "Ltz2/u;", "telemetryProvider", "Lt82/a;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ltz2/u;)Lt82/a;", "instance", "Lt82/a;", "Ltz2/u;", "identity_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: t82.a$a, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        /* renamed from: a */
        public final C71884a m224353a(InterfaceC74589u telemetryProvider) {
            C71884a c71884a;
            C71884a c71884a2 = C71884a.f288208d;
            if (c71884a2 != null) {
                return c71884a2;
            }
            synchronized (this) {
                C71884a.f288209e = telemetryProvider;
                c71884a = C71884a.f288208d;
                if (c71884a == null) {
                    c71884a = new C71884a();
                    C71884a.f288208d = c71884a;
                }
            }
            return c71884a;
        }

        public Companion() {
        }
    }

    /* renamed from: d */
    public final String m224343d() {
        String string = UUID.randomUUID().toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        byte[] bytes = string.getBytes(Charsets.UTF_8);
        Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
        byte[] bArrDigest = MessageDigest.getInstance("SHA-256").digest(bytes);
        Intrinsics.m123812g(bArrDigest);
        String str = "";
        for (byte b14 : bArrDigest) {
            String str2 = String.format("%02x", Arrays.copyOf(new Object[]{Byte.valueOf(b14)}, 1));
            Intrinsics.checkNotNullExpressionValue(str2, "format(...)");
            str = str + str2;
        }
        return str;
    }

    /* renamed from: e */
    public final Object m224344e(C67153o0 c67153o0, Context context, Continuation<? super C67155p0> continuation) {
        InterfaceC67142j interfaceC67142j = this.credentialManager;
        if (interfaceC67142j == null) {
            return null;
        }
        Object objM210485d = interfaceC67142j.m210485d(context, c67153o0, continuation);
        return objM210485d == C23268a.m68194g() ? objM210485d : (C67155p0) objM210485d;
    }

    /* renamed from: f */
    public final C67153o0 m224345f(C30336b signInWithGoogleOption) {
        return new C67153o0.a().m210524a(signInWithGoogleOption).m210525b();
    }

    /* renamed from: g */
    public final C30335a m224346g(String googleClientId) {
        return new C30335a.a().m90640c(true).m90642e(googleClientId).m90639b(true).m90641d(m224343d()).m90638a();
    }

    /* renamed from: h */
    public final C67153o0 m224347h(C67157q0 credentialOption) {
        return new C67153o0.a().m210524a(credentialOption).m210524a(new C67159r0(null, false, null, 7, null)).m210525b();
    }

    /* renamed from: i */
    public final C30336b m224348i(String googleClientId) {
        return new C30336b.a(googleClientId).m90648b(C71896m.m224407a()).m90647a();
    }

    /* renamed from: j */
    public final void m224349j(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        if (this.credentialManager == null) {
            this.credentialManager = InterfaceC67142j.INSTANCE.m210488a(context);
            Unit unit = Unit.f159932a;
        }
    }

    /* renamed from: k */
    public final Object m224350k(@NotNull Context context, @NotNull String str, @NotNull Continuation<? super C67155p0> continuation) {
        return m224344e(m224345f(m224348i(str)), context, continuation);
    }

    /* renamed from: l */
    public final Object m224351l(@NotNull String str, @NotNull Context context, @NotNull Continuation<? super C67155p0> continuation) {
        Context applicationContext = context.getApplicationContext();
        Intrinsics.checkNotNullExpressionValue(applicationContext, "getApplicationContext(...)");
        m224349j(applicationContext);
        return m224344e(m224347h(m224346g(str)), context, continuation);
    }

    /* renamed from: m */
    public final Object m224352m(@NotNull Context context, @NotNull Continuation<? super Unit> continuation) {
        Context applicationContext = context.getApplicationContext();
        Intrinsics.checkNotNullExpressionValue(applicationContext, "getApplicationContext(...)");
        m224349j(applicationContext);
        InterfaceC67142j interfaceC67142j = this.credentialManager;
        if (interfaceC67142j == null) {
            return Unit.f159932a;
        }
        Object objM210484c = interfaceC67142j.m210484c(new C67124a(), continuation);
        return objM210484c == C23268a.m68194g() ? objM210484c : Unit.f159932a;
    }
}
