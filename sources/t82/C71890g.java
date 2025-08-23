package t82;

import android.content.Context;
import aw3.C5629u0;
import aw3.InterfaceC5597e0;
import aw3.InterfaceC5625s0;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.google.android.libraries.identity.googleid.GoogleIdTokenParsingException;
import gl3.C30337c;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import p594s3.AbstractC67138h;
import p594s3.C67151n0;
import p594s3.C67163t0;
import t82.AbstractC71891h;

/* compiled from: ODPSAuthProvider.kt */
@Metadata(m122959d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u0000 \u000f2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001\u0012B\u0017\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u0018\u0010\f\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\tH\u0096@¢\u0006\u0004\b\f\u0010\rJ\u0018\u0010\u000f\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\tH\u0096@¢\u0006\u0004\b\u000f\u0010\rJ\u0018\u0010\u0010\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\tH\u0096@¢\u0006\u0004\b\u0010\u0010\rJ\u0015\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00020\u0011H\u0016¢\u0006\u0004\b\u0012\u0010\u0013J\u000f\u0010\u0014\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u0014\u0010\u0015J\u0017\u0010\u0017\u001a\u00020\u000b2\u0006\u0010\u0016\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0017\u0010\u0018J\u0015\u0010\u001a\u001a\u00020\u0002*\u0004\u0018\u00010\u0019H\u0002¢\u0006\u0004\b\u001a\u0010\u001bR\u0014\u0010\u0004\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\u001cR\u0014\u0010\u0006\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010\u001dR\u001a\u0010 \u001a\b\u0012\u0004\u0012\u00020\u00020\u001e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010\u001f¨\u0006!"}, m122960d2 = {"Lt82/g;", "Lt82/l;", "Lt82/h;", "", "googleClientId", "Lt82/a;", "credentialManagerHelper", "<init>", "(Ljava/lang/String;Lt82/a;)V", "Landroid/content/Context;", "applicationContext", "", "b", "(Landroid/content/Context;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "context", "d", "e", "Law3/s0;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Law3/s0;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()V", "newState", "g", "(Lt82/h;)V", "Ls3/h;", PhoneLaunchActivity.TAG, "(Ls3/h;)Lt82/h;", "Ljava/lang/String;", "Lt82/a;", "Law3/e0;", "Law3/e0;", "odpsAuthState", "identity_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: t82.g */
/* loaded from: classes19.dex */
public final class C71890g extends AbstractC71895l<AbstractC71891h> {

    /* renamed from: e */
    public static final int f288238e = 8;

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final String googleClientId;

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final C71884a credentialManagerHelper;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC5597e0<AbstractC71891h> odpsAuthState;

    /* compiled from: ODPSAuthProvider.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.identity.social.socialauths.ODPSAuthProvider", m123675f = "ODPSAuthProvider.kt", m123676l = {39}, m123677m = "signIn")
    /* renamed from: t82.g$b */
    public static final class b extends ContinuationImpl {

        /* renamed from: d */
        public Object f288242d;

        /* renamed from: e */
        public /* synthetic */ Object f288243e;

        /* renamed from: g */
        public int f288245g;

        public b(Continuation<? super b> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(@NotNull Object obj) {
            this.f288243e = obj;
            this.f288245g |= Integer.MIN_VALUE;
            return C71890g.this.m224390d(null, this);
        }
    }

    /* compiled from: ODPSAuthProvider.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.identity.social.socialauths.ODPSAuthProvider", m123675f = "ODPSAuthProvider.kt", m123676l = {71}, m123677m = "signOut")
    /* renamed from: t82.g$c */
    public static final class c extends ContinuationImpl {

        /* renamed from: d */
        public Object f288246d;

        /* renamed from: e */
        public /* synthetic */ Object f288247e;

        /* renamed from: g */
        public int f288249g;

        public c(Continuation<? super c> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(@NotNull Object obj) {
            this.f288247e = obj;
            this.f288249g |= Integer.MIN_VALUE;
            return C71890g.this.m224391e(null, this);
        }
    }

    public C71890g(@NotNull String googleClientId, @NotNull C71884a credentialManagerHelper) {
        Intrinsics.checkNotNullParameter(googleClientId, "googleClientId");
        Intrinsics.checkNotNullParameter(credentialManagerHelper, "credentialManagerHelper");
        this.googleClientId = googleClientId;
        this.credentialManagerHelper = credentialManagerHelper;
        this.odpsAuthState = C5629u0.m25784a(AbstractC71891h.a.f288250a);
    }

    @NotNull
    /* renamed from: a */
    public InterfaceC5625s0<AbstractC71891h> m224387a() {
        return this.odpsAuthState;
    }

    /* renamed from: b */
    public Object m224388b(@NotNull Context context, @NotNull Continuation<? super Unit> continuation) {
        m224389c();
        this.credentialManagerHelper.m224349j(context);
        return Unit.f159932a;
    }

    /* renamed from: c */
    public void m224389c() {
        this.odpsAuthState.setValue(AbstractC71891h.a.f288250a);
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* renamed from: d */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object m224390d(@org.jetbrains.annotations.NotNull android.content.Context r9, @org.jetbrains.annotations.NotNull kotlin.coroutines.Continuation<? super kotlin.Unit> r10) {
        /*
            r8 = this;
            boolean r0 = r10 instanceof t82.C71890g.b
            if (r0 == 0) goto L13
            r0 = r10
            t82.g$b r0 = (t82.C71890g.b) r0
            int r1 = r0.f288245g
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f288245g = r1
            goto L18
        L13:
            t82.g$b r0 = new t82.g$b
            r0.<init>(r10)
        L18:
            java.lang.Object r10 = r0.f288243e
            java.lang.Object r1 = du3.C23268a.m68194g()
            int r2 = r0.f288245g
            java.lang.String r3 = "ODPSErrorMessage"
            java.lang.String r4 = "ODPSErrorState"
            java.lang.String r5 = "ODPSSignInException"
            r6 = 1
            r7 = 0
            if (r2 == 0) goto L40
            if (r2 != r6) goto L38
            java.lang.Object r8 = r0.f288242d
            t82.g r8 = (t82.C71890g) r8
            kotlin.ResultKt.m122984b(r10)     // Catch: java.lang.Exception -> L34 androidx.credentials.exceptions.GetCredentialCancellationException -> L36
            goto L55
        L34:
            r8 = move-exception
            goto L67
        L36:
            r8 = move-exception
            goto L9a
        L38:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            java.lang.String r9 = "call to 'resume' before 'invoke' with coroutine"
            r8.<init>(r9)
            throw r8
        L40:
            kotlin.ResultKt.m122984b(r10)
            r8.m224389c()
            t82.a r10 = r8.credentialManagerHelper     // Catch: java.lang.Exception -> L34 androidx.credentials.exceptions.GetCredentialCancellationException -> L36
            java.lang.String r2 = r8.googleClientId     // Catch: java.lang.Exception -> L34 androidx.credentials.exceptions.GetCredentialCancellationException -> L36
            r0.f288242d = r8     // Catch: java.lang.Exception -> L34 androidx.credentials.exceptions.GetCredentialCancellationException -> L36
            r0.f288245g = r6     // Catch: java.lang.Exception -> L34 androidx.credentials.exceptions.GetCredentialCancellationException -> L36
            java.lang.Object r10 = r10.m224351l(r2, r9, r0)     // Catch: java.lang.Exception -> L34 androidx.credentials.exceptions.GetCredentialCancellationException -> L36
            if (r10 != r1) goto L55
            return r1
        L55:
            s3.p0 r10 = (p594s3.C67155p0) r10     // Catch: java.lang.Exception -> L34 androidx.credentials.exceptions.GetCredentialCancellationException -> L36
            if (r10 == 0) goto L5e
            s3.h r9 = r10.getCredential()     // Catch: java.lang.Exception -> L34 androidx.credentials.exceptions.GetCredentialCancellationException -> L36
            goto L5f
        L5e:
            r9 = r7
        L5f:
            t82.h r9 = r8.m224392f(r9)     // Catch: java.lang.Exception -> L34 androidx.credentials.exceptions.GetCredentialCancellationException -> L36
            r8.m224393g(r9)     // Catch: java.lang.Exception -> L34 androidx.credentials.exceptions.GetCredentialCancellationException -> L36
            goto Lcc
        L67:
            hz2.e r9 = hz2.C33416e.f126056a
            tz2.u r9 = r9.m99026i()
            yz2.a r10 = new yz2.a
            yz2.b r0 = yz2.EnumC86408b.f356599d
            r10.<init>(r5, r0)
            java.lang.String r0 = "Exception"
            kotlin.Pair r0 = kotlin.TuplesKt.m122991a(r4, r0)
            java.lang.String r1 = r8.getMessage()
            java.lang.String r1 = java.lang.String.valueOf(r1)
            kotlin.Pair r1 = kotlin.TuplesKt.m122991a(r3, r1)
            kotlin.Pair[] r0 = new kotlin.Pair[]{r0, r1}
            java.util.Map r0 = kotlin.collections.C41077t.m123594n(r0)
            java.lang.String r8 = r8.getMessage()
            java.lang.String r8 = java.lang.String.valueOf(r8)
            r9.log(r10, r0, r8, r7)
            goto Lcc
        L9a:
            hz2.e r9 = hz2.C33416e.f126056a
            tz2.u r9 = r9.m99026i()
            yz2.a r10 = new yz2.a
            yz2.b r0 = yz2.EnumC86408b.f356599d
            r10.<init>(r5, r0)
            java.lang.String r0 = "Cancelled"
            kotlin.Pair r0 = kotlin.TuplesKt.m122991a(r4, r0)
            java.lang.CharSequence r1 = r8.getErrorMessage()
            java.lang.String r1 = java.lang.String.valueOf(r1)
            kotlin.Pair r1 = kotlin.TuplesKt.m122991a(r3, r1)
            kotlin.Pair[] r0 = new kotlin.Pair[]{r0, r1}
            java.util.Map r0 = kotlin.collections.C41077t.m123594n(r0)
            java.lang.CharSequence r8 = r8.getErrorMessage()
            java.lang.String r8 = java.lang.String.valueOf(r8)
            r9.log(r10, r0, r8, r7)
        Lcc:
            kotlin.Unit r8 = kotlin.Unit.f159932a
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: t82.C71890g.m224390d(android.content.Context, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* renamed from: e */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object m224391e(@org.jetbrains.annotations.NotNull android.content.Context r5, @org.jetbrains.annotations.NotNull kotlin.coroutines.Continuation<? super kotlin.Unit> r6) {
        /*
            r4 = this;
            boolean r0 = r6 instanceof t82.C71890g.c
            if (r0 == 0) goto L13
            r0 = r6
            t82.g$c r0 = (t82.C71890g.c) r0
            int r1 = r0.f288249g
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f288249g = r1
            goto L18
        L13:
            t82.g$c r0 = new t82.g$c
            r0.<init>(r6)
        L18:
            java.lang.Object r6 = r0.f288247e
            java.lang.Object r1 = du3.C23268a.m68194g()
            int r2 = r0.f288249g
            r3 = 1
            if (r2 == 0) goto L35
            if (r2 != r3) goto L2d
            java.lang.Object r4 = r0.f288246d
            t82.g r4 = (t82.C71890g) r4
            kotlin.ResultKt.m122984b(r6)
            goto L45
        L2d:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            r4.<init>(r5)
            throw r4
        L35:
            kotlin.ResultKt.m122984b(r6)
            t82.a r6 = r4.credentialManagerHelper
            r0.f288246d = r4
            r0.f288249g = r3
            java.lang.Object r5 = r6.m224352m(r5, r0)
            if (r5 != r1) goto L45
            return r1
        L45:
            r4.m224389c()
            kotlin.Unit r4 = kotlin.Unit.f159932a
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: t82.C71890g.m224391e(android.content.Context, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* renamed from: f */
    public final AbstractC71891h m224392f(AbstractC67138h abstractC67138h) {
        if (abstractC67138h == null) {
            return new AbstractC71891h.SignInWithSocialAuthState(null, new SocialError(EnumC71894k.f288268h, new NullPointerException("GoogleIdTokenCredential's id is null"), null, false, 12, null), 1, null);
        }
        if (abstractC67138h instanceof C67163t0) {
            C67163t0 c67163t0 = (C67163t0) abstractC67138h;
            return new AbstractC71891h.SignInWithCredentialAuthState(c67163t0.getId(), c67163t0.getPassword(), null, 4, null);
        }
        if (!(abstractC67138h instanceof C67151n0)) {
            return new AbstractC71891h.SignInWithSocialAuthState(null, new SocialError(EnumC71894k.f288268h, new Exception("Unexpected type of credential"), null, false, 12, null), 1, null);
        }
        if (!Intrinsics.m123810e(((C67151n0) abstractC67138h).getType(), "com.google.android.libraries.identity.googleid.TYPE_GOOGLE_ID_TOKEN_CREDENTIAL")) {
            return new AbstractC71891h.SignInWithSocialAuthState(null, new SocialError(EnumC71894k.f288268h, new Exception("Unexpected type of credential"), null, false, 12, null), 1, null);
        }
        try {
            return new AbstractC71891h.SignInWithSocialAuthState(C30337c.INSTANCE.m90662a(((C67151n0) abstractC67138h).getData()).getF113484e(), null, 2, null);
        } catch (GoogleIdTokenParsingException e14) {
            return new AbstractC71891h.SignInWithSocialAuthState(null, new SocialError(EnumC71894k.f288268h, e14, null, false, 12, null), 1, null);
        }
    }

    /* renamed from: g */
    public void m224393g(@NotNull AbstractC71891h newState) {
        Intrinsics.checkNotNullParameter(newState, "newState");
        this.odpsAuthState.setValue(newState);
    }
}
