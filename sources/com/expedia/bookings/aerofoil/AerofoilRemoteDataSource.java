package com.expedia.bookings.aerofoil;

import com.expedia.bookings.androidcommon.cookiemanagement.util.ABOVCookieUtil;
import com.expedia.bookings.androidcommon.utils.ServerXDebugTraceController;
import com.expedia.bookings.graphql.ContextInputProvider;
import com.expediagroup.p150ui.platform.mojo.protocol.model.ModulesRequest;
import com.google.gson.C19430h;
import com.google.gson.C19435m;
import io.ably.lib.http.HttpConstants;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import okhttp3.MediaType;
import okhttp3.RequestBody;
import org.jetbrains.annotations.NotNull;

/* compiled from: AerofoilRemoteDataSource.kt */
@Metadata(m122959d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0007\u0018\u00002\u00020\u0001B)\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ\u001f\u0010\u0011\u001a\u00020\u00102\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u0011\u0010\u0012J0\u0010\u0016\u001a\n\u0012\u0004\u0012\u00020\u0015\u0018\u00010\u00142\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0013\u001a\u00020\fH\u0086@¢\u0006\u0004\b\u0016\u0010\u0017R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0018R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0019R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\u001aR\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u001b¨\u0006\u001c"}, m122960d2 = {"Lcom/expedia/bookings/aerofoil/AerofoilRemoteDataSource;", "", "Lcom/expedia/bookings/aerofoil/AerofoilApi;", "api", "Lcom/expedia/bookings/graphql/ContextInputProvider;", "context", "Lcom/expedia/bookings/androidcommon/cookiemanagement/util/ABOVCookieUtil;", "abovCookieUtil", "Lcom/expedia/bookings/androidcommon/utils/ServerXDebugTraceController;", "serverXDebugTraceController", "<init>", "(Lcom/expedia/bookings/aerofoil/AerofoilApi;Lcom/expedia/bookings/graphql/ContextInputProvider;Lcom/expedia/bookings/androidcommon/cookiemanagement/util/ABOVCookieUtil;Lcom/expedia/bookings/androidcommon/utils/ServerXDebugTraceController;)V", "", "path", "", ModulesRequest.JSON_PROPERTY_API_LEVEL, "Lokhttp3/RequestBody;", "createAerofoilRequestBody", "(Ljava/lang/String;I)Lokhttp3/RequestBody;", "xPageId", "Lretrofit2/Response;", "Lcom/google/gson/m;", "fetchRemoteData", "(Ljava/lang/String;ILjava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/expedia/bookings/aerofoil/AerofoilApi;", "Lcom/expedia/bookings/graphql/ContextInputProvider;", "Lcom/expedia/bookings/androidcommon/cookiemanagement/util/ABOVCookieUtil;", "Lcom/expedia/bookings/androidcommon/utils/ServerXDebugTraceController;", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes3.dex */
public final class AerofoilRemoteDataSource {
    public static final int $stable = 8;

    @NotNull
    private final ABOVCookieUtil abovCookieUtil;

    @NotNull
    private final AerofoilApi api;

    @NotNull
    private final ContextInputProvider context;

    @NotNull
    private final ServerXDebugTraceController serverXDebugTraceController;

    /* compiled from: AerofoilRemoteDataSource.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @DebugMetadata(m123674c = "com.expedia.bookings.aerofoil.AerofoilRemoteDataSource", m123675f = "AerofoilRemoteDataSource.kt", m123676l = {21}, m123677m = "fetchRemoteData")
    /* renamed from: com.expedia.bookings.aerofoil.AerofoilRemoteDataSource$fetchRemoteData$1 */
    public static final class C99691 extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        public C99691(Continuation<? super C99691> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return AerofoilRemoteDataSource.this.fetchRemoteData(null, 0, null, this);
        }
    }

    public AerofoilRemoteDataSource(@NotNull AerofoilApi api, @NotNull ContextInputProvider context, @NotNull ABOVCookieUtil abovCookieUtil, @NotNull ServerXDebugTraceController serverXDebugTraceController) {
        Intrinsics.checkNotNullParameter(api, "api");
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(abovCookieUtil, "abovCookieUtil");
        Intrinsics.checkNotNullParameter(serverXDebugTraceController, "serverXDebugTraceController");
        this.api = api;
        this.context = context;
        this.abovCookieUtil = abovCookieUtil;
        this.serverXDebugTraceController = serverXDebugTraceController;
    }

    private final RequestBody createAerofoilRequestBody(String path, int apiLevel) {
        RequestBody.Companion companion = RequestBody.INSTANCE;
        C19435m c19435m = new C19435m();
        C19430h c19430h = new C19430h();
        C19435m c19435m2 = new C19435m();
        c19435m2.m53962A("path", path);
        c19430h.m53950u(c19435m2);
        Unit unit = Unit.f159932a;
        c19435m.m53972u("modules", c19430h);
        c19435m.m53975y(ModulesRequest.JSON_PROPERTY_API_LEVEL, Integer.valueOf(apiLevel));
        String string = c19435m.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return companion.create(string, MediaType.INSTANCE.get(HttpConstants.ContentTypes.JSON));
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x0014  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object fetchRemoteData(@org.jetbrains.annotations.NotNull java.lang.String r12, int r13, @org.jetbrains.annotations.NotNull java.lang.String r14, @org.jetbrains.annotations.NotNull kotlin.coroutines.Continuation<? super retrofit2.Response<com.google.gson.C19435m>> r15) {
        /*
            r11 = this;
            boolean r0 = r15 instanceof com.expedia.bookings.aerofoil.AerofoilRemoteDataSource.C99691
            if (r0 == 0) goto L14
            r0 = r15
            com.expedia.bookings.aerofoil.AerofoilRemoteDataSource$fetchRemoteData$1 r0 = (com.expedia.bookings.aerofoil.AerofoilRemoteDataSource.C99691) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L14
            int r1 = r1 - r2
            r0.label = r1
        L12:
            r10 = r0
            goto L1a
        L14:
            com.expedia.bookings.aerofoil.AerofoilRemoteDataSource$fetchRemoteData$1 r0 = new com.expedia.bookings.aerofoil.AerofoilRemoteDataSource$fetchRemoteData$1
            r0.<init>(r15)
            goto L12
        L1a:
            java.lang.Object r15 = r10.result
            java.lang.Object r0 = du3.C23268a.m68194g()
            int r1 = r10.label
            r2 = 1
            if (r1 == 0) goto L34
            if (r1 != r2) goto L2c
            kotlin.ResultKt.m122984b(r15)
            goto L9c
        L2c:
            java.lang.IllegalStateException r11 = new java.lang.IllegalStateException
            java.lang.String r12 = "call to 'resume' before 'invoke' with coroutine"
            r11.<init>(r12)
            throw r11
        L34:
            kotlin.ResultKt.m122984b(r15)
            com.expedia.bookings.aerofoil.AerofoilApi r1 = r11.api
            okhttp3.RequestBody r12 = r11.createAerofoilRequestBody(r12, r13)
            com.expedia.bookings.graphql.ContextInputProvider r13 = r11.context
            com.expedia.bookings.apollographql.type.ContextInput r13 = r13.getContextInput()
            int r13 = r13.getSiteId()
            java.lang.String r3 = java.lang.String.valueOf(r13)
            com.expedia.bookings.graphql.ContextInputProvider r13 = r11.context
            com.expedia.bookings.apollographql.type.ContextInput r13 = r13.getContextInput()
            ma.w0 r13 = r13.getTpid()
            java.lang.Object r13 = r13.m146515a()
            java.lang.Integer r13 = (java.lang.Integer) r13
            r15 = 0
            if (r13 == 0) goto L64
            java.lang.String r13 = r13.toString()
            r4 = r13
            goto L65
        L64:
            r4 = r15
        L65:
            com.expedia.bookings.graphql.ContextInputProvider r13 = r11.context
            com.expedia.bookings.apollographql.type.ContextInput r13 = r13.getContextInput()
            ma.w0 r13 = r13.getCurrency()
            java.lang.Object r13 = r13.m146515a()
            r5 = r13
            java.lang.String r5 = (java.lang.String) r5
            com.expedia.bookings.graphql.ContextInputProvider r13 = r11.context
            com.expedia.bookings.apollographql.type.ContextInput r13 = r13.getContextInput()
            java.lang.String r6 = r13.getLocale()
            com.expedia.bookings.androidcommon.cookiemanagement.util.ABOVCookieUtil r13 = r11.abovCookieUtil
            java.lang.String r7 = r13.getValue()
            com.expedia.bookings.androidcommon.utils.ServerXDebugTraceController r11 = r11.serverXDebugTraceController
            boolean r11 = r11.isXDebugTracingAvailable()
            if (r11 == 0) goto L90
            java.lang.String r15 = "1"
        L90:
            r8 = r15
            r10.label = r2
            r2 = r12
            r9 = r14
            java.lang.Object r15 = r1.getJson(r2, r3, r4, r5, r6, r7, r8, r9, r10)
            if (r15 != r0) goto L9c
            return r0
        L9c:
            retrofit2.Response r15 = (retrofit2.Response) r15
            return r15
        */
        throw new UnsupportedOperationException("Method not decompiled: com.expedia.bookings.aerofoil.AerofoilRemoteDataSource.fetchRemoteData(java.lang.String, int, java.lang.String, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
