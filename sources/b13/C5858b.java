package b13;

import a13.C0114b;
import a13.InterfaceC0113a;
import android.content.Context;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.google.android.gms.auth.api.identity.BeginSignInRequest;
import e13.InterfaceC23842a;
import f13.C26259b;
import f13.C26262e;
import f13.InterfaceC26260c;
import g13.C28723b;
import g13.C28725d;
import g13.InterfaceC28724c;
import h13.C31235b;
import h13.C31237d;
import i13.C33497a;
import i13.C33503g;
import i13.C33508l;
import i13.InterfaceC33498b;
import i13.InterfaceC33502f;
import j13.C35994c;
import j13.InterfaceC35992a;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import t03.InterfaceC71307i;

/* compiled from: DISocialModule.kt */
@Metadata(m122959d1 = {"\u0000h\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\bJ#\u0010\u000e\u001a\u00020\r2\u0006\u0010\n\u001a\u00020\t2\n\b\u0001\u0010\f\u001a\u0004\u0018\u00010\u000bH\u0007¢\u0006\u0004\b\u000e\u0010\u000fJ\u0017\u0010\u0012\u001a\u00020\r2\u0006\u0010\u0011\u001a\u00020\u0010H\u0007¢\u0006\u0004\b\u0012\u0010\u0013J\u0017\u0010\u0015\u001a\u00020\r2\u0006\u0010\u0005\u001a\u00020\u0014H\u0007¢\u0006\u0004\b\u0015\u0010\u0016J+\u0010\u001d\u001a\u0004\u0018\u00010\r2\u0006\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u001a\u001a\u00020\u00192\b\u0010\u001c\u001a\u0004\u0018\u00010\u001bH\u0007¢\u0006\u0004\b\u001d\u0010\u001eJ\u000f\u0010 \u001a\u00020\u001fH\u0007¢\u0006\u0004\b \u0010!J\u000f\u0010\"\u001a\u00020\u0019H\u0007¢\u0006\u0004\b\"\u0010#J\u001d\u0010$\u001a\u0004\u0018\u00010\u001b2\n\b\u0001\u0010\f\u001a\u0004\u0018\u00010\u000bH\u0007¢\u0006\u0004\b$\u0010%J\u000f\u0010&\u001a\u00020\tH\u0007¢\u0006\u0004\b&\u0010'J\u000f\u0010(\u001a\u00020\u0010H\u0007¢\u0006\u0004\b(\u0010)J\u0017\u0010-\u001a\u00020,2\u0006\u0010+\u001a\u00020*H\u0007¢\u0006\u0004\b-\u0010.¨\u0006/"}, m122960d2 = {"Lb13/b;", "", "<init>", "()V", "La13/b;", "impl", "La13/a;", "k", "(La13/b;)La13/a;", "Lg13/c;", "googleWrapper", "", "googleClientId", "Le13/a;", PhoneLaunchActivity.TAG, "(Lg13/c;Ljava/lang/String;)Le13/a;", "Lf13/c;", "fbWrapper", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Lf13/c;)Le13/a;", "Lh13/d;", "h", "(Lh13/d;)Le13/a;", "Landroid/content/Context;", "context", "Li13/b;", "gmsSignInClient", "Li13/f;", "oneTapSignInRequestBuilder", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Landroid/content/Context;Li13/b;Li13/f;)Le13/a;", "Lj13/a;", "b", "()Lj13/a;", "e", "()Li13/b;", "j", "(Ljava/lang/String;)Li13/f;", "g", "()Lg13/c;", "d", "()Lf13/c;", "Lt03/i;", "clientInfoConfig", "Lh13/b;", "i", "(Lt03/i;)Lh13/b;", "social_release"}, m122961k = 1, m122962mv = {1, 9, 0}, m122964xi = 48)
/* renamed from: b13.b */
/* loaded from: classes3.dex */
public final class C5858b {
    /* renamed from: a */
    public final InterfaceC23842a m26481a(@NotNull Context context, @NotNull InterfaceC33498b gmsSignInClient, InterfaceC33502f oneTapSignInRequestBuilder) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(gmsSignInClient, "gmsSignInClient");
        if (oneTapSignInRequestBuilder != null) {
            return new C33508l(context, gmsSignInClient, oneTapSignInRequestBuilder);
        }
        return null;
    }

    @NotNull
    /* renamed from: b */
    public final InterfaceC35992a m26482b() {
        return new C35994c();
    }

    @NotNull
    /* renamed from: c */
    public final InterfaceC23842a m26483c(@NotNull InterfaceC26260c fbWrapper) {
        Intrinsics.checkNotNullParameter(fbWrapper, "fbWrapper");
        return new C26259b(fbWrapper);
    }

    @NotNull
    /* renamed from: d */
    public final InterfaceC26260c m26484d() {
        return new C26262e();
    }

    @NotNull
    /* renamed from: e */
    public final InterfaceC33498b m26485e() {
        return new C33497a();
    }

    @NotNull
    /* renamed from: f */
    public final InterfaceC23842a m26486f(@NotNull InterfaceC28724c googleWrapper, String googleClientId) {
        Intrinsics.checkNotNullParameter(googleWrapper, "googleWrapper");
        return new C28723b(googleClientId, googleWrapper);
    }

    @NotNull
    /* renamed from: g */
    public final InterfaceC28724c m26487g() {
        return new C28725d();
    }

    @NotNull
    /* renamed from: h */
    public final InterfaceC23842a m26488h(@NotNull C31237d impl) {
        Intrinsics.checkNotNullParameter(impl, "impl");
        return impl;
    }

    @NotNull
    /* renamed from: i */
    public final C31235b m26489i(@NotNull InterfaceC71307i clientInfoConfig) {
        Intrinsics.checkNotNullParameter(clientInfoConfig, "clientInfoConfig");
        return new C31235b(clientInfoConfig);
    }

    /* renamed from: j */
    public final InterfaceC33502f m26490j(String googleClientId) {
        if (googleClientId == null) {
            return null;
        }
        BeginSignInRequest.Builder builder = BeginSignInRequest.builder();
        Intrinsics.checkNotNullExpressionValue(builder, "builder(...)");
        BeginSignInRequest.PasswordRequestOptions.Builder builder2 = BeginSignInRequest.PasswordRequestOptions.builder();
        Intrinsics.checkNotNullExpressionValue(builder2, "builder(...)");
        BeginSignInRequest.GoogleIdTokenRequestOptions.Builder builder3 = BeginSignInRequest.GoogleIdTokenRequestOptions.builder();
        Intrinsics.checkNotNullExpressionValue(builder3, "builder(...)");
        return new C33503g(googleClientId, builder, builder2, builder3);
    }

    @NotNull
    /* renamed from: k */
    public final InterfaceC0113a m26491k(@NotNull C0114b impl) {
        Intrinsics.checkNotNullParameter(impl, "impl");
        return impl;
    }
}
