package g13;

import android.content.Context;
import android.content.Intent;
import androidx.appcompat.app.AppCompatActivity;
import androidx.view.result.ActivityResult;
import c13.InterfaceC7375a;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.google.android.gms.auth.api.signin.GoogleSignInAccount;
import d13.C21122l;
import d13.C21123m;
import e13.InterfaceC23842a;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import org.jetbrains.annotations.NotNull;
import p224f.AbstractC26144b;
import p224f.InterfaceC26143a;
import p255g.C28658m;
import t03.C71320v;

/* compiled from: GoogleSocialProvider.kt */
@Metadata(m122959d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0019\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\u000f\u001a\u00020\n2\u0006\u0010\u000e\u001a\u00020\rH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0011\u001a\u00020\nH\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010\u0013\u001a\u00020\nH\u0016¢\u0006\u0004\b\u0013\u0010\u0012J!\u0010\u0018\u001a\u00020\n2\u0006\u0010\u0015\u001a\u00020\u00142\b\u0010\u0017\u001a\u0004\u0018\u00010\u0016H\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\u0017\u0010\u001a\u001a\u00020\n2\u0006\u0010\u0017\u001a\u00020\u0016H\u0002¢\u0006\u0004\b\u001a\u0010\u001bR\u0016\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u001cR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\u001dR\u0016\u0010 \u001a\u00020\u001e8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u0018\u0010\u001fR\u0016\u0010\u000e\u001a\u00020\r8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u0013\u0010!R\u001e\u0010%\u001a\n\u0012\u0004\u0012\u00020\u0016\u0018\u00010\"8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b#\u0010$¨\u0006&"}, m122960d2 = {"Lg13/b;", "Le13/a;", "", "googleClientId", "Lg13/c;", "googleWrapper", "<init>", "(Ljava/lang/String;Lg13/c;)V", "Landroidx/appcompat/app/AppCompatActivity;", "activity", "", "b", "(Landroidx/appcompat/app/AppCompatActivity;)V", "Lc13/a;", "handler", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lc13/a;)V", "signOut", "()V", "d", "", "resultCode", "Landroid/content/Intent;", "data", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(ILandroid/content/Intent;)V", "g", "(Landroid/content/Intent;)V", "Ljava/lang/String;", "Lg13/c;", "Landroid/content/Context;", "Landroid/content/Context;", "context", "Lc13/a;", "Lf/b;", "e", "Lf/b;", "lifecycleCallbacksHandler", "social_release"}, m122961k = 1, m122962mv = {1, 9, 0}, m122964xi = 48)
/* renamed from: g13.b */
/* loaded from: classes3.dex */
public final class C28723b implements InterfaceC23842a {

    /* renamed from: a, reason: from kotlin metadata */
    public final String googleClientId;

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC28724c googleWrapper;

    /* renamed from: c, reason: from kotlin metadata */
    public Context context;

    /* renamed from: d, reason: from kotlin metadata */
    public InterfaceC7375a handler;

    /* renamed from: e, reason: from kotlin metadata */
    public AbstractC26144b<Intent> lifecycleCallbacksHandler;

    /* compiled from: GoogleSocialProvider.kt */
    @Metadata(m122959d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m122960d2 = {"Lcom/google/android/gms/auth/api/signin/GoogleSignInAccount;", "it", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lcom/google/android/gms/auth/api/signin/GoogleSignInAccount;)V"}, m122961k = 3, m122962mv = {1, 9, 0})
    /* renamed from: g13.b$a */
    public static final class a extends Lambda implements Function1<GoogleSignInAccount, Unit> {
        public a() {
            super(1);
        }

        /* renamed from: a */
        public final void m85623a(@NotNull GoogleSignInAccount it) {
            Intrinsics.checkNotNullParameter(it, "it");
            InterfaceC7375a interfaceC7375a = C28723b.this.handler;
            if (interfaceC7375a == null) {
                Intrinsics.m123828w("handler");
                interfaceC7375a = null;
            }
            interfaceC7375a.onSuccess(it);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(GoogleSignInAccount googleSignInAccount) {
            m85623a(googleSignInAccount);
            return Unit.f159932a;
        }
    }

    /* compiled from: GoogleSocialProvider.kt */
    @Metadata(m122959d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m122960d2 = {"Lt03/v;", "it", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lt03/v;)V"}, m122961k = 3, m122962mv = {1, 9, 0})
    /* renamed from: g13.b$b */
    public static final class b extends Lambda implements Function1<C71320v, Unit> {
        public b() {
            super(1);
        }

        /* renamed from: a */
        public final void m85624a(@NotNull C71320v it) {
            Intrinsics.checkNotNullParameter(it, "it");
            InterfaceC7375a interfaceC7375a = C28723b.this.handler;
            if (interfaceC7375a == null) {
                Intrinsics.m123828w("handler");
                interfaceC7375a = null;
            }
            interfaceC7375a.mo31045a(it);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(C71320v c71320v) {
            m85624a(c71320v);
            return Unit.f159932a;
        }
    }

    /* compiled from: GoogleSocialProvider.kt */
    @Metadata(m122959d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, m122960d2 = {"<anonymous>", "", "invoke"}, m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: g13.b$c */
    public static final class c extends Lambda implements Function0<Unit> {
        public c() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f159932a;
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            InterfaceC7375a interfaceC7375a = C28723b.this.handler;
            if (interfaceC7375a == null) {
                Intrinsics.m123828w("handler");
                interfaceC7375a = null;
            }
            interfaceC7375a.mo31047c();
        }
    }

    public C28723b(String str, @NotNull InterfaceC28724c googleWrapper) {
        Intrinsics.checkNotNullParameter(googleWrapper, "googleWrapper");
        this.googleClientId = str;
        this.googleWrapper = googleWrapper;
    }

    /* renamed from: h */
    public static final void m85621h(C28723b this$0, ActivityResult activityResult) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intent intentM4784a = activityResult.m4784a();
        if (intentM4784a == null || this$0.handler == null) {
            return;
        }
        this$0.m85622g(intentM4784a);
    }

    @Override // e13.InterfaceC23842a
    /* renamed from: a */
    public void mo70110a(@NotNull InterfaceC7375a handler) {
        Intrinsics.checkNotNullParameter(handler, "handler");
        InterfaceC28724c interfaceC28724c = this.googleWrapper;
        Context context = this.context;
        Unit unit = null;
        if (context == null) {
            Intrinsics.m123828w("context");
            context = null;
        }
        GoogleSignInAccount googleSignInAccountMo85627c = interfaceC28724c.mo85627c(context);
        if (googleSignInAccountMo85627c != null) {
            handler.onSuccess(googleSignInAccountMo85627c);
            return;
        }
        this.handler = handler;
        String str = this.googleClientId;
        if (str != null) {
            try {
                InterfaceC28724c interfaceC28724c2 = this.googleWrapper;
                Context context2 = this.context;
                if (context2 == null) {
                    Intrinsics.m123828w("context");
                    context2 = null;
                }
                Intent intentMo85625a = interfaceC28724c2.mo85625a(context2, str);
                AbstractC26144b<Intent> abstractC26144b = this.lifecycleCallbacksHandler;
                if (abstractC26144b != null) {
                    abstractC26144b.m77483a(intentMo85625a);
                    unit = Unit.f159932a;
                }
            } catch (IllegalStateException e14) {
                handler.mo31045a(new C21122l(e14));
                unit = Unit.f159932a;
            }
        }
        if (unit == null) {
            handler.mo31045a(new C21123m());
        }
    }

    @Override // e13.InterfaceC23842a
    /* renamed from: b */
    public void mo70111b(@NotNull AppCompatActivity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        this.context = activity;
        this.lifecycleCallbacksHandler = activity.registerForActivityResult(new C28658m(), new InterfaceC26143a() { // from class: g13.a
            @Override // p224f.InterfaceC26143a
            /* renamed from: a */
            public final void mo18211a(Object obj) {
                C28723b.m85621h(this.f106618a, (ActivityResult) obj);
            }
        });
    }

    @Override // e13.InterfaceC23842a
    /* renamed from: d */
    public void mo70113d() {
        AbstractC26144b<Intent> abstractC26144b = this.lifecycleCallbacksHandler;
        if (abstractC26144b != null) {
            abstractC26144b.mo18043c();
        }
    }

    /* renamed from: g */
    public final void m85622g(Intent data) {
        this.googleWrapper.mo85626b(data, new a(), new b(), new c());
    }

    @Override // e13.InterfaceC23842a
    public void signOut() {
        this.googleWrapper.signOut();
    }

    @Override // e13.InterfaceC23842a
    /* renamed from: c */
    public void mo70112c(int resultCode, Intent data) {
    }
}
