package a13;

import android.content.Intent;
import androidx.appcompat.app.AppCompatActivity;
import c13.InterfaceC7375a;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import e13.InterfaceC23842a;
import f13.C26259b;
import i13.C33508l;
import j13.InterfaceC35992a;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* compiled from: SocialModuleImp.kt */
@Metadata(m122959d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\n\u0018\u00002\u00020\u0001B=\b\u0007\u0012\n\b\u0001\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\b\u0001\u0010\u0004\u001a\u00020\u0002\u0012\b\b\u0001\u0010\u0005\u001a\u00020\u0002\u0012\b\b\u0001\u0010\u0006\u001a\u00020\u0002\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\t\u0010\nJ%\u0010\u000f\u001a\u00020\u000e2\u0014\u0010\r\u001a\u0010\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\f\u0018\u00010\u000bH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u0017\u0010\u0013\u001a\u00020\u000e2\u0006\u0010\u0012\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\u0017\u0010\u0015\u001a\u00020\u000e2\u0006\u0010\u0012\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u0015\u0010\u0014J\u0017\u0010\u0016\u001a\u00020\u000e2\u0006\u0010\u0012\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u0016\u0010\u0014J\u0017\u0010\u0017\u001a\u00020\u000e2\u0006\u0010\u0012\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u0017\u0010\u0014J\u0017\u0010\u001a\u001a\u00020\u000e2\u0006\u0010\u0019\u001a\u00020\u0018H\u0016¢\u0006\u0004\b\u001a\u0010\u001bJ\u000f\u0010\u001c\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u001c\u0010\u001dJ)\u0010#\u001a\u00020\u000e2\u0006\u0010\u001f\u001a\u00020\u001e2\u0006\u0010 \u001a\u00020\u001e2\b\u0010\"\u001a\u0004\u0018\u00010!H\u0016¢\u0006\u0004\b#\u0010$J!\u0010%\u001a\u00020\u000e2\u0006\u0010 \u001a\u00020\u001e2\b\u0010\"\u001a\u0004\u0018\u00010!H\u0016¢\u0006\u0004\b%\u0010&J\u000f\u0010'\u001a\u00020\u000eH\u0016¢\u0006\u0004\b'\u0010\u001dJ\u000f\u0010(\u001a\u00020\u000eH\u0016¢\u0006\u0004\b(\u0010\u001dR\u0016\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b#\u0010)R\u0014\u0010\u0004\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001a\u0010)R\u0014\u0010\u0005\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b%\u0010)R\u0014\u0010\u0006\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010)R\u0016\u0010\b\u001a\u0004\u0018\u00010\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b'\u0010*¨\u0006+"}, m122960d2 = {"La13/b;", "La13/a;", "Le13/a;", "oneTapProvider", "googleProvider", "facebookProvider", "naverProvider", "Lj13/a;", "saveCredentialsService", "<init>", "(Le13/a;Le13/a;Le13/a;Le13/a;Lj13/a;)V", "Lkotlin/Pair;", "", "credentials", "", "d", "(Lkotlin/Pair;)V", "Lc13/a;", "handler", PhoneLaunchActivity.TAG, "(Lc13/a;)V", "k", "j", "g", "Landroidx/appcompat/app/AppCompatActivity;", "activity", "b", "(Landroidx/appcompat/app/AppCompatActivity;)V", "i", "()V", "", "requestCode", "resultCode", "Landroid/content/Intent;", "data", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(IILandroid/content/Intent;)V", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(ILandroid/content/Intent;)V", "e", "h", "Le13/a;", "Lj13/a;", "social_release"}, m122961k = 1, m122962mv = {1, 9, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: a13.b */
/* loaded from: classes3.dex */
public final class C0114b implements InterfaceC0113a {

    /* renamed from: a, reason: from kotlin metadata */
    public final InterfaceC23842a oneTapProvider;

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC23842a googleProvider;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC23842a facebookProvider;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC23842a naverProvider;

    /* renamed from: e, reason: from kotlin metadata */
    public final InterfaceC35992a saveCredentialsService;

    public C0114b(InterfaceC23842a interfaceC23842a, @NotNull InterfaceC23842a googleProvider, @NotNull InterfaceC23842a facebookProvider, @NotNull InterfaceC23842a naverProvider, InterfaceC35992a interfaceC35992a) {
        Intrinsics.checkNotNullParameter(googleProvider, "googleProvider");
        Intrinsics.checkNotNullParameter(facebookProvider, "facebookProvider");
        Intrinsics.checkNotNullParameter(naverProvider, "naverProvider");
        this.oneTapProvider = interfaceC23842a;
        this.googleProvider = googleProvider;
        this.facebookProvider = facebookProvider;
        this.naverProvider = naverProvider;
        this.saveCredentialsService = interfaceC35992a;
    }

    @Override // a13.InterfaceC0113a
    /* renamed from: a */
    public void mo335a(int requestCode, int resultCode, Intent data) {
        InterfaceC23842a interfaceC23842a = this.facebookProvider;
        Intrinsics.m123813h(interfaceC23842a, "null cannot be cast to non-null type com.eg.universal_login.social.providers.facebook.FacebookSocialProvider");
        ((C26259b) interfaceC23842a).m77954m(requestCode, resultCode, data);
    }

    @Override // a13.InterfaceC0113a
    /* renamed from: b */
    public void mo336b(@NotNull AppCompatActivity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        InterfaceC35992a interfaceC35992a = this.saveCredentialsService;
        if (interfaceC35992a != null) {
            interfaceC35992a.mo107709b(activity);
        }
        InterfaceC23842a interfaceC23842a = this.oneTapProvider;
        if (interfaceC23842a != null) {
            interfaceC23842a.mo70111b(activity);
        }
        this.googleProvider.mo70111b(activity);
        this.facebookProvider.mo70111b(activity);
    }

    @Override // a13.InterfaceC0113a
    /* renamed from: c */
    public void mo337c(int resultCode, Intent data) {
        InterfaceC23842a interfaceC23842a = this.oneTapProvider;
        if (interfaceC23842a != null) {
            interfaceC23842a.mo70112c(resultCode, data);
        }
        this.googleProvider.mo70112c(resultCode, data);
        this.facebookProvider.mo70112c(resultCode, data);
        this.naverProvider.mo70112c(resultCode, data);
    }

    @Override // a13.InterfaceC0113a
    /* renamed from: d */
    public void mo338d(Pair<String, String> credentials) {
        InterfaceC35992a interfaceC35992a = this.saveCredentialsService;
        if (interfaceC35992a != null) {
            interfaceC35992a.mo107710d(credentials);
        }
    }

    @Override // a13.InterfaceC0113a
    /* renamed from: e */
    public void mo339e() {
        InterfaceC23842a interfaceC23842a = this.oneTapProvider;
        if (interfaceC23842a != null) {
            interfaceC23842a.signOut();
        }
        this.googleProvider.signOut();
        this.facebookProvider.signOut();
    }

    @Override // a13.InterfaceC0113a
    /* renamed from: f */
    public void mo340f(@NotNull InterfaceC7375a handler) {
        Intrinsics.checkNotNullParameter(handler, "handler");
        InterfaceC23842a interfaceC23842a = this.oneTapProvider;
        if (interfaceC23842a != null) {
            interfaceC23842a.mo70110a(handler);
        }
    }

    @Override // a13.InterfaceC0113a
    /* renamed from: g */
    public void mo341g(@NotNull InterfaceC7375a handler) {
        Intrinsics.checkNotNullParameter(handler, "handler");
        this.naverProvider.mo70110a(handler);
    }

    @Override // a13.InterfaceC0113a
    /* renamed from: h */
    public void mo342h() {
        InterfaceC23842a interfaceC23842a = this.oneTapProvider;
        if (interfaceC23842a != null) {
            ((C33508l) interfaceC23842a).m99402l();
        }
    }

    @Override // a13.InterfaceC0113a
    /* renamed from: i */
    public void mo343i() {
        this.googleProvider.mo70113d();
    }

    @Override // a13.InterfaceC0113a
    /* renamed from: j */
    public void mo344j(@NotNull InterfaceC7375a handler) {
        Intrinsics.checkNotNullParameter(handler, "handler");
        this.facebookProvider.mo70110a(handler);
    }

    @Override // a13.InterfaceC0113a
    /* renamed from: k */
    public void mo345k(@NotNull InterfaceC7375a handler) {
        Intrinsics.checkNotNullParameter(handler, "handler");
        this.googleProvider.mo70110a(handler);
    }
}
