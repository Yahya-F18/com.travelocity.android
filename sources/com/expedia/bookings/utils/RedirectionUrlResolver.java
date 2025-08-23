package com.expedia.bookings.utils;

import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import com.google.android.gms.stats.CodePackage;
import com.google.firebase.perf.network.FirebasePerfUrlConnection;
import du3.C23268a;
import java.io.IOException;
import java.net.HttpURLConnection;
import java.net.URL;
import java.net.URLConnection;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import okhttp3.HttpUrl;
import org.jetbrains.annotations.NotNull;
import xv3.C84060e1;
import xv3.C84086k;
import xv3.InterfaceC84103o0;

/* compiled from: RedirectionUrlResolver.kt */
@Metadata(m122959d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000f\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003JL\u0010\u0010\u001a\u00020\u000e2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2#\u0010\u000f\u001a\u001f\u0012\u0015\u0012\u0013\u0018\u00010\u0004¢\u0006\f\b\u000b\u0012\b\b\f\u0012\u0004\b\b(\r\u0012\u0004\u0012\u00020\u000e0\nH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J,\u0010\u0016\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0013\u001a\u00020\u00122\b\u0010\u0015\u001a\u0004\u0018\u00010\u0014H\u0096@¢\u0006\u0004\b\u0016\u0010\u0017J\"\u0010\u0018\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0013\u001a\u00020\u0012H\u0096@¢\u0006\u0004\b\u0018\u0010\u0019J\u0017\u0010\u001b\u001a\u00020\b2\u0006\u0010\u001a\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u001b\u0010\u001cR\u0014\u0010\u001d\u001a\u00020\u00048\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u001d\u0010\u001eR\u0014\u0010\u001f\u001a\u00020\u00048\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u001f\u0010\u001eR\u0014\u0010 \u001a\u00020\u00048\u0002X\u0082T¢\u0006\u0006\n\u0004\b \u0010\u001eR\u0014\u0010!\u001a\u00020\u00128\u0002X\u0082T¢\u0006\u0006\n\u0004\b!\u0010\"¨\u0006#"}, m122960d2 = {"Lcom/expedia/bookings/utils/RedirectionUrlResolver;", "Lcom/expedia/bookings/utils/IRedirectionUrlResolver;", "<init>", "()V", "", "url", "Lxv3/o0;", "scope", "", "shouldInterceptRedirectedURL", "Lkotlin/Function1;", "Lkotlin/ParameterName;", "name", "finalUrl", "", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, "resolveAsync", "(Ljava/lang/String;Lxv3/o0;ZLkotlin/jvm/functions/Function1;)V", "", "connectionTimeOutSeconds", "Ljava/net/HttpURLConnection;", "connection", "resolveRedirects", "(Ljava/lang/String;ILjava/net/HttpURLConnection;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "resolveRedirectsUpto200Responsecode", "(Ljava/lang/String;ILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "redirectUrl", "isValidRedirectUrl", "(Ljava/lang/String;)Z", CodePackage.LOCATION, "Ljava/lang/String;", "AFFCID", "BTTN_WITH_START_AND_END_DOT", "MILLI_TO_SECOND_CONVERSION_FACTOR", "I", "AndroidCommon_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public final class RedirectionUrlResolver implements IRedirectionUrlResolver {
    public static final int $stable = 0;

    @NotNull
    private static final String AFFCID = "affcid";

    @NotNull
    private static final String BTTN_WITH_START_AND_END_DOT = ".bttn.";

    @NotNull
    public static final RedirectionUrlResolver INSTANCE = new RedirectionUrlResolver();

    @NotNull
    private static final String LOCATION = "Location";
    private static final int MILLI_TO_SECOND_CONVERSION_FACTOR = 1000;

    /* compiled from: RedirectionUrlResolver.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.expedia.bookings.utils.RedirectionUrlResolver$resolveAsync$1", m123675f = "RedirectionUrlResolver.kt", m123676l = {44, 46, 48}, m123677m = "invokeSuspend")
    /* renamed from: com.expedia.bookings.utils.RedirectionUrlResolver$resolveAsync$1 */
    public static final class C128811 extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {
        final /* synthetic */ Function1<String, Unit> $listener;
        final /* synthetic */ boolean $shouldInterceptRedirectedURL;
        final /* synthetic */ String $url;
        int label;

        /* compiled from: RedirectionUrlResolver.kt */
        @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
        @DebugMetadata(m123674c = "com.expedia.bookings.utils.RedirectionUrlResolver$resolveAsync$1$1", m123675f = "RedirectionUrlResolver.kt", m123676l = {}, m123677m = "invokeSuspend")
        /* renamed from: com.expedia.bookings.utils.RedirectionUrlResolver$resolveAsync$1$1, reason: invalid class name */
        public static final class AnonymousClass1 extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {
            final /* synthetic */ String $finalURL;
            final /* synthetic */ Function1<String, Unit> $listener;
            int label;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            public AnonymousClass1(Function1<? super String, Unit> function1, String str, Continuation<? super AnonymousClass1> continuation) {
                super(2, continuation);
                this.$listener = function1;
                this.$finalURL = str;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new AnonymousClass1(this.$listener, this.$finalURL, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                C23268a.m68194g();
                if (this.label != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.m122984b(obj);
                this.$listener.invoke(this.$finalURL);
                return Unit.f159932a;
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
                return ((AnonymousClass1) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public C128811(boolean z14, String str, Function1<? super String, Unit> function1, Continuation<? super C128811> continuation) {
            super(2, continuation);
            this.$shouldInterceptRedirectedURL = z14;
            this.$url = str;
            this.$listener = function1;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C128811(this.$shouldInterceptRedirectedURL, this.$url, this.$listener, continuation);
        }

        /* JADX WARN: Code restructure failed: missing block: B:15:0x003e, code lost:
        
            if (r13 == r0) goto L24;
         */
        /* JADX WARN: Code restructure failed: missing block: B:19:0x0053, code lost:
        
            if (r13 == r0) goto L24;
         */
        /* JADX WARN: Code restructure failed: missing block: B:23:0x006a, code lost:
        
            if (xv3.C84078i.m264606g(r12, r1, r6) == r0) goto L24;
         */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r13) {
            /*
                r12 = this;
                java.lang.Object r0 = du3.C23268a.m68194g()
                int r1 = r12.label
                r2 = 3
                r3 = 2
                r4 = 1
                if (r1 == 0) goto L27
                if (r1 == r4) goto L22
                if (r1 == r3) goto L1d
                if (r1 != r2) goto L15
                kotlin.ResultKt.m122984b(r13)
                goto L6d
            L15:
                java.lang.IllegalStateException r12 = new java.lang.IllegalStateException
                java.lang.String r13 = "call to 'resume' before 'invoke' with coroutine"
                r12.<init>(r13)
                throw r12
            L1d:
                kotlin.ResultKt.m122984b(r13)
                r6 = r12
                goto L56
            L22:
                kotlin.ResultKt.m122984b(r13)
                r6 = r12
                goto L41
            L27:
                kotlin.ResultKt.m122984b(r13)
                boolean r13 = r12.$shouldInterceptRedirectedURL
                if (r13 == 0) goto L44
                com.expedia.bookings.utils.RedirectionUrlResolver r5 = com.expedia.bookings.utils.RedirectionUrlResolver.INSTANCE
                java.lang.String r6 = r12.$url
                r12.label = r4
                r7 = 0
                r8 = 0
                r10 = 6
                r11 = 0
                r9 = r12
                java.lang.Object r13 = com.expedia.bookings.utils.IRedirectionUrlResolver.DefaultImpls.resolveRedirects$default(r5, r6, r7, r8, r9, r10, r11)
                r6 = r9
                if (r13 != r0) goto L41
                goto L6c
            L41:
                java.lang.String r13 = (java.lang.String) r13
                goto L58
            L44:
                r6 = r12
                r12 = r3
                com.expedia.bookings.utils.RedirectionUrlResolver r3 = com.expedia.bookings.utils.RedirectionUrlResolver.INSTANCE
                java.lang.String r4 = r6.$url
                r6.label = r12
                r5 = 0
                r7 = 2
                r8 = 0
                java.lang.Object r13 = com.expedia.bookings.utils.IRedirectionUrlResolver.DefaultImpls.resolveRedirectsUpto200Responsecode$default(r3, r4, r5, r6, r7, r8)
                if (r13 != r0) goto L56
                goto L6c
            L56:
                java.lang.String r13 = (java.lang.String) r13
            L58:
                xv3.k2 r12 = xv3.C84060e1.m264496c()
                com.expedia.bookings.utils.RedirectionUrlResolver$resolveAsync$1$1 r1 = new com.expedia.bookings.utils.RedirectionUrlResolver$resolveAsync$1$1
                kotlin.jvm.functions.Function1<java.lang.String, kotlin.Unit> r3 = r6.$listener
                r4 = 0
                r1.<init>(r3, r13, r4)
                r6.label = r2
                java.lang.Object r12 = xv3.C84078i.m264606g(r12, r1, r6)
                if (r12 != r0) goto L6d
            L6c:
                return r0
            L6d:
                kotlin.Unit r12 = kotlin.Unit.f159932a
                return r12
            */
            throw new UnsupportedOperationException("Method not decompiled: com.expedia.bookings.utils.RedirectionUrlResolver.C128811.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((C128811) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    private RedirectionUrlResolver() {
    }

    public final boolean isValidRedirectUrl(@NotNull String redirectUrl) {
        Intrinsics.checkNotNullParameter(redirectUrl, "redirectUrl");
        return StringsKt.m130301U(redirectUrl, AFFCID, false, 2, null) && !StringsKt.m130301U(HttpUrl.INSTANCE.get(redirectUrl).host(), BTTN_WITH_START_AND_END_DOT, false, 2, null);
    }

    @Override // com.expedia.bookings.utils.IRedirectionUrlResolver
    public void resolveAsync(@NotNull String url, @NotNull InterfaceC84103o0 scope, boolean shouldInterceptRedirectedURL, @NotNull Function1<? super String, Unit> listener) {
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(scope, "scope");
        Intrinsics.checkNotNullParameter(listener, "listener");
        C84086k.m264625d(scope, C84060e1.m264495b(), null, new C128811(shouldInterceptRedirectedURL, url, listener, null), 2, null);
    }

    @Override // com.expedia.bookings.utils.IRedirectionUrlResolver
    public Object resolveRedirects(@NotNull String str, int i14, HttpURLConnection httpURLConnection, @NotNull Continuation<? super String> continuation) throws IOException {
        HttpURLConnection httpURLConnection2;
        while (true) {
            if (httpURLConnection == null) {
                try {
                    URLConnection uRLConnection = (URLConnection) FirebasePerfUrlConnection.instrument(new URL(str).openConnection());
                    Intrinsics.m123813h(uRLConnection, "null cannot be cast to non-null type java.net.HttpURLConnection");
                    httpURLConnection2 = (HttpURLConnection) uRLConnection;
                } catch (Exception unused) {
                    return null;
                }
            } else {
                httpURLConnection2 = httpURLConnection;
            }
            httpURLConnection2.setInstanceFollowRedirects(false);
            httpURLConnection2.setConnectTimeout(i14 * 1000);
            int responseCode = httpURLConnection2.getResponseCode();
            if (responseCode != 301 && responseCode != 302) {
                String string = httpURLConnection2.getURL().toString();
                Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
                httpURLConnection2.disconnect();
                return string;
            }
            String headerField = httpURLConnection2.getHeaderField(LOCATION);
            httpURLConnection2.disconnect();
            Intrinsics.m123812g(headerField);
            if (isValidRedirectUrl(headerField)) {
                return headerField;
            }
            str = headerField;
        }
    }

    @Override // com.expedia.bookings.utils.IRedirectionUrlResolver
    public Object resolveRedirectsUpto200Responsecode(@NotNull String str, int i14, @NotNull Continuation<? super String> continuation) throws IOException {
        try {
            URLConnection uRLConnection = (URLConnection) FirebasePerfUrlConnection.instrument(new URL(str).openConnection());
            Intrinsics.m123813h(uRLConnection, "null cannot be cast to non-null type java.net.HttpURLConnection");
            HttpURLConnection httpURLConnection = (HttpURLConnection) uRLConnection;
            httpURLConnection.setConnectTimeout(i14 * 1000);
            httpURLConnection.getResponseCode();
            String string = httpURLConnection.getURL().toString();
            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
            httpURLConnection.disconnect();
            return string;
        } catch (Exception unused) {
            return null;
        }
    }
}
