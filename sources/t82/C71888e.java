package t82;

import android.content.Context;
import aw3.C5629u0;
import aw3.InterfaceC5597e0;
import aw3.InterfaceC5625s0;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* compiled from: GoogleAuthProvider.kt */
@Metadata(m122959d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u0000 \u000f2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001\u0011B\u0017\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u0018\u0010\f\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\tH\u0096@¢\u0006\u0004\b\f\u0010\rJ\u0018\u0010\u000f\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\tH\u0096@¢\u0006\u0004\b\u000f\u0010\rJ\u0015\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00020\u0010H\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010\u0013\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\u0017\u0010\u0016\u001a\u00020\u000b2\u0006\u0010\u0015\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0016\u0010\u0017R\u0014\u0010\u0004\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u0018R\u0014\u0010\u0006\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010\u0019R\u001a\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u00020\u001a8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u001b¨\u0006\u001d"}, m122960d2 = {"Lt82/e;", "Lt82/l;", "Lt82/f;", "", "googleClientId", "Lt82/a;", "credentialManagerHelper", "<init>", "(Ljava/lang/String;Lt82/a;)V", "Landroid/content/Context;", "applicationContext", "", "b", "(Landroid/content/Context;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "context", "d", "Law3/s0;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Law3/s0;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()V", "newState", "e", "(Lt82/f;)V", "Ljava/lang/String;", "Lt82/a;", "Law3/e0;", "Law3/e0;", "googleAuthState", "identity_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: t82.e */
/* loaded from: classes19.dex */
public final class C71888e extends AbstractC71895l<GoogleAuthState> {

    /* renamed from: e */
    public static final int f288226e = 8;

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final String googleClientId;

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final C71884a credentialManagerHelper;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC5597e0<GoogleAuthState> googleAuthState;

    /* compiled from: GoogleAuthProvider.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.identity.social.socialauths.GoogleAuthProvider", m123675f = "GoogleAuthProvider.kt", m123676l = {30}, m123677m = "signIn")
    /* renamed from: t82.e$b */
    public static final class b extends ContinuationImpl {

        /* renamed from: d */
        public Object f288230d;

        /* renamed from: e */
        public /* synthetic */ Object f288231e;

        /* renamed from: g */
        public int f288233g;

        public b(Continuation<? super b> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(@NotNull Object obj) {
            this.f288231e = obj;
            this.f288233g |= Integer.MIN_VALUE;
            return C71888e.this.m224380d(null, this);
        }
    }

    public C71888e(@NotNull String googleClientId, @NotNull C71884a credentialManagerHelper) {
        Intrinsics.checkNotNullParameter(googleClientId, "googleClientId");
        Intrinsics.checkNotNullParameter(credentialManagerHelper, "credentialManagerHelper");
        this.googleClientId = googleClientId;
        this.credentialManagerHelper = credentialManagerHelper;
        this.googleAuthState = C5629u0.m25784a(new GoogleAuthState("google_identifier", null, null, 6, null));
    }

    @NotNull
    /* renamed from: a */
    public InterfaceC5625s0<GoogleAuthState> m224377a() {
        return this.googleAuthState;
    }

    /* renamed from: b */
    public Object m224378b(@NotNull Context context, @NotNull Continuation<? super Unit> continuation) {
        m224379c();
        this.credentialManagerHelper.m224349j(context);
        return Unit.f159932a;
    }

    /* renamed from: c */
    public void m224379c() {
        this.googleAuthState.setValue(new GoogleAuthState("google_identifier", null, null, 6, null));
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0017  */
    /* renamed from: d */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object m224380d(@org.jetbrains.annotations.NotNull android.content.Context r20, @org.jetbrains.annotations.NotNull kotlin.coroutines.Continuation<? super kotlin.Unit> r21) throws com.google.android.libraries.identity.googleid.GoogleIdTokenParsingException {
        /*
            Method dump skipped, instructions count: 263
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: t82.C71888e.m224380d(android.content.Context, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* renamed from: e */
    public void m224381e(@NotNull GoogleAuthState newState) {
        Intrinsics.checkNotNullParameter(newState, "newState");
        InterfaceC5597e0<GoogleAuthState> interfaceC5597e0 = this.googleAuthState;
        interfaceC5597e0.setValue(interfaceC5597e0.getValue().m224383a(newState.getIdentifier(), newState.getGoogleAuth(), newState.getError()));
    }
}
