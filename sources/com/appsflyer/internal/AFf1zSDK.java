package com.appsflyer.internal;

import android.adservices.measurement.MeasurementManager;
import android.annotation.SuppressLint;
import android.content.Context;
import android.net.Uri;
import android.p018os.OutcomeReceiver;
import com.appsflyer.AFLogger;
import com.appsflyer.internal.AFe1tSDK;
import com.p063eg.clickstream.serde.Key;
import com.salesforce.marketingcloud.storage.p158db.C20314k;
import java.util.Map;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.Executor;
import java.util.concurrent.TimeUnit;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.C41077t;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import p308i3.C33553k;
import p566r7.C63749f;
import p566r7.C63750g;

@Metadata(m122959d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0011\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001BM\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\n\u001a\u00020\t\u0012\u0006\u0010\f\u001a\u00020\u000b\u0012\u0006\u0010\u000e\u001a\u00020\r\u0012\u0014\b\u0002\u0010\u0011\u001a\u000e\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\u00020\u000f¢\u0006\u0004\b\u0012\u0010\u0013J\u000f\u0010\u0015\u001a\u00020\u0014H\u0014¢\u0006\u0004\b\u0015\u0010\u0016J\u000f\u0010\u0017\u001a\u00020\u0010H\u0015¢\u0006\u0004\b\u0017\u0010\u0018J\u000f\u0010\u0019\u001a\u00020\u0002H\u0014¢\u0006\u0004\b\u0019\u0010\u001aJ\u000f\u0010\u001c\u001a\u00020\u001bH\u0014¢\u0006\u0004\b\u001c\u0010\u001dR\u0014\u0010 \u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u001e\u0010\u001fR\u0014\u0010\u0019\u001a\u00020\t8\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b!\u0010\"R\u0014\u0010\u001c\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b#\u0010$R\u0014\u0010\u0015\u001a\u00020\u000b8\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b%\u0010&R\u0014\u0010\u0017\u001a\u00020\u00078\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b'\u0010(R \u0010\u001e\u001a\u000e\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\u00020\u000f8\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b)\u0010*R\u0014\u0010%\u001a\u00020\r8\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b+\u0010,"}, m122960d2 = {"Lcom/appsflyer/internal/AFf1zSDK;", "Lcom/appsflyer/internal/AFe1sSDK;", "", "Lcom/appsflyer/internal/AFe1tSDK;", "p0", "Ljava/util/concurrent/Executor;", "p1", "Lcom/appsflyer/internal/AFc1pSDK;", "p2", "Lcom/appsflyer/internal/AFc1iSDK;", "p3", "Lcom/appsflyer/internal/AFg1qSDK;", "p4", "Lcom/appsflyer/internal/AFf1gSDK;", "p5", "Lkotlin/Function1;", "Lcom/appsflyer/internal/AFe1rSDK;", "p6", "<init>", "(Lcom/appsflyer/internal/AFe1tSDK;Ljava/util/concurrent/Executor;Lcom/appsflyer/internal/AFc1pSDK;Lcom/appsflyer/internal/AFc1iSDK;Lcom/appsflyer/internal/AFg1qSDK;Lcom/appsflyer/internal/AFf1gSDK;Lkotlin/jvm/functions/Function1;)V", "", "getMonetizationNetwork", "()J", "getCurrencyIso4217Code", "()Lcom/appsflyer/internal/AFe1rSDK;", "getRevenue", "()V", "", "getMediationNetwork", "()Z", "component1", "Ljava/util/concurrent/Executor;", "AFAdRevenueData", "component2", "Lcom/appsflyer/internal/AFc1iSDK;", "areAllFieldsValid", "Lcom/appsflyer/internal/AFe1tSDK;", "component4", "Lcom/appsflyer/internal/AFg1qSDK;", "component3", "Lcom/appsflyer/internal/AFc1pSDK;", "copydefault", "Lkotlin/jvm/functions/Function1;", "equals", "Lcom/appsflyer/internal/AFf1gSDK;"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes12.dex */
public final class AFf1zSDK extends AFe1sSDK<Unit> {

    /* renamed from: areAllFieldsValid, reason: from kotlin metadata */
    @NotNull
    public AFe1tSDK getMediationNetwork;

    /* renamed from: component1, reason: from kotlin metadata */
    @NotNull
    public Executor AFAdRevenueData;

    /* renamed from: component2, reason: from kotlin metadata */
    @NotNull
    public AFc1iSDK getRevenue;

    /* renamed from: component3, reason: from kotlin metadata */
    @NotNull
    public AFc1pSDK getCurrencyIso4217Code;

    /* renamed from: component4, reason: from kotlin metadata */
    @NotNull
    public AFg1qSDK getMonetizationNetwork;

    /* renamed from: copydefault, reason: from kotlin metadata */
    @NotNull
    public Function1<AFe1rSDK, Unit> component1;

    /* renamed from: equals, reason: from kotlin metadata */
    @NotNull
    public AFf1gSDK component4;

    public static final class AFa1vSDK implements OutcomeReceiver {
        private /* synthetic */ CountDownLatch AFAdRevenueData;
        private /* synthetic */ Ref.ObjectRef<AFe1rSDK> getCurrencyIso4217Code;
        private /* synthetic */ AFf1zSDK getMonetizationNetwork;

        public AFa1vSDK(Ref.ObjectRef<AFe1rSDK> objectRef, CountDownLatch countDownLatch, AFf1zSDK aFf1zSDK) {
            this.getCurrencyIso4217Code = objectRef;
            this.AFAdRevenueData = countDownLatch;
            this.getMonetizationNetwork = aFf1zSDK;
        }

        public final /* synthetic */ void onError(Throwable th4) {
            Exception exc = (Exception) th4;
            Intrinsics.checkNotNullParameter(exc, "");
            AFf1zSDK.getMediationNetwork(exc);
            this.AFAdRevenueData.countDown();
        }

        /* JADX WARN: Type inference failed for: r0v1, types: [T, com.appsflyer.internal.AFe1rSDK] */
        public final void onResult(@NotNull Object obj) {
            Intrinsics.checkNotNullParameter(obj, "");
            this.getCurrencyIso4217Code.f160328d = AFe1rSDK.SUCCESS;
            AFLogger.INSTANCE.mo35006d(AFg1cSDK.PRIVACY_SANDBOX, "Privacy Sandbox trigger has been registered successfully. ", true);
            this.AFAdRevenueData.countDown();
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public AFf1zSDK(@NotNull AFe1tSDK aFe1tSDK, @NotNull Executor executor, @NotNull AFc1pSDK aFc1pSDK, @NotNull AFc1iSDK aFc1iSDK, @NotNull AFg1qSDK aFg1qSDK, @NotNull AFf1gSDK aFf1gSDK, @NotNull Function1<? super AFe1rSDK, Unit> function1) {
        super(AFe1mSDK.REGISTER_TRIGGER, new AFe1mSDK[]{AFe1mSDK.RC_CDN, AFe1mSDK.FETCH_ADVERTISING_ID}, null);
        Intrinsics.checkNotNullParameter(aFe1tSDK, "");
        Intrinsics.checkNotNullParameter(executor, "");
        Intrinsics.checkNotNullParameter(aFc1pSDK, "");
        Intrinsics.checkNotNullParameter(aFc1iSDK, "");
        Intrinsics.checkNotNullParameter(aFg1qSDK, "");
        Intrinsics.checkNotNullParameter(aFf1gSDK, "");
        Intrinsics.checkNotNullParameter(function1, "");
        this.getMediationNetwork = aFe1tSDK;
        this.AFAdRevenueData = executor;
        this.getCurrencyIso4217Code = aFc1pSDK;
        this.getRevenue = aFc1iSDK;
        this.getMonetizationNetwork = aFg1qSDK;
        this.component4 = aFf1gSDK;
        this.component1 = function1;
        if (aFe1tSDK instanceof AFe1tSDK.AFa1tSDK) {
            this.getCurrencyIso4217Code.add(AFe1mSDK.CONVERSION);
        }
        if (this.getMediationNetwork instanceof AFe1tSDK.AFa1uSDK) {
            this.AFAdRevenueData.add(AFe1mSDK.CONVERSION);
        }
        if (this.getMediationNetwork instanceof AFe1tSDK.AFa1vSDK) {
            this.AFAdRevenueData.add(AFe1mSDK.INAPP);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v3, types: [T, com.appsflyer.internal.AFe1rSDK] */
    /* JADX WARN: Type inference failed for: r2v0, types: [T, com.appsflyer.internal.AFe1rSDK] */
    @Override // com.appsflyer.internal.AFe1sSDK
    @SuppressLint({"NewApi"})
    @NotNull
    public final AFe1rSDK getCurrencyIso4217Code() {
        MeasurementManager measurementManagerM198378a;
        Ref.ObjectRef objectRef = new Ref.ObjectRef();
        objectRef.f160328d = AFe1rSDK.FAILURE;
        CountDownLatch countDownLatch = new CountDownLatch(1);
        try {
            Context context = this.getRevenue.getMonetizationNetwork;
            if (context != null && (measurementManagerM198378a = C63750g.m198378a(context.getSystemService(C63749f.m198377a()))) != null) {
                new AFj1fSDK(this.getCurrencyIso4217Code, null, 2, null);
                Uri.Builder builderBuildUpon = Uri.parse(AFj1fSDK.getCurrencyIso4217Code()).buildUpon();
                String strAFAdRevenueData = this.getCurrencyIso4217Code.AFAdRevenueData();
                if (strAFAdRevenueData == null) {
                    strAFAdRevenueData = "";
                }
                Pair pairM122991a = TuplesKt.m122991a(Key.EVENT_NAME, this.getMediationNetwork.AFAdRevenueData);
                Pair pairM122991a2 = TuplesKt.m122991a("app_id", this.getCurrencyIso4217Code.getRevenue.getMonetizationNetwork.getPackageName());
                Context context2 = this.getCurrencyIso4217Code.getRevenue.getMonetizationNetwork;
                Map mapM123595o = C41077t.m123595o(pairM122991a, pairM122991a2, TuplesKt.m122991a(C20314k.a.f69545q, AFj1iSDK.getMediationNetwork(context2, context2.getPackageName())), TuplesKt.m122991a(C20314k.a.f69546r, AFc1pSDK.getMonetizationNetwork()), TuplesKt.m122991a("api_version", AFc1pSDK.getMediationNetwork()), TuplesKt.m122991a("timestamp", String.valueOf(this.getMonetizationNetwork.AFAdRevenueData())), TuplesKt.m122991a("request_id", AFc1pSDK.getRevenue()), TuplesKt.m122991a("gaid", strAFAdRevenueData));
                String revenue = AFb1iSDK.getRevenue(this.getCurrencyIso4217Code.getMonetizationNetwork);
                if (revenue != null) {
                    mapM123595o.put("appsflyer_id", revenue);
                }
                Long currencyIso4217Code = this.getMonetizationNetwork.getCurrencyIso4217Code();
                if (currencyIso4217Code != null) {
                    mapM123595o.put("install_time", String.valueOf(currencyIso4217Code.longValue()));
                }
                AFe1tSDK aFe1tSDK = this.getMediationNetwork;
                if (aFe1tSDK instanceof AFe1tSDK.AFa1vSDK) {
                    Float f14 = ((AFe1tSDK.AFa1vSDK) aFe1tSDK).getRevenue;
                    if (f14 != null) {
                        mapM123595o.put("event_revenue", String.valueOf(f14.floatValue()));
                    }
                    Integer num = ((AFe1tSDK.AFa1vSDK) this.getMediationNetwork).getCurrencyIso4217Code;
                    if (num != null) {
                        mapM123595o.put("event_count", String.valueOf(num.intValue()));
                    }
                }
                for (Map.Entry entry : mapM123595o.entrySet()) {
                    builderBuildUpon.appendQueryParameter((String) entry.getKey(), (String) entry.getValue());
                }
                Uri uriBuild = builderBuildUpon.build();
                Intrinsics.checkNotNullExpressionValue(uriBuild, "");
                measurementManagerM198378a.registerTrigger(uriBuild, this.AFAdRevenueData, C33553k.m99675a(new AFa1vSDK(objectRef, countDownLatch, this)));
            }
            countDownLatch.await(4L, TimeUnit.SECONDS);
        } catch (InterruptedException unused) {
            objectRef.f160328d = AFe1rSDK.TIMEOUT;
        } catch (Throwable th4) {
            AFLogger.INSTANCE.mo35007e(AFg1cSDK.PRIVACY_SANDBOX, "Error occurred: " + th4.getMessage(), th4, false, false, false, true);
        }
        return (AFe1rSDK) objectRef.f160328d;
    }

    @Override // com.appsflyer.internal.AFe1sSDK
    public final boolean getMediationNetwork() {
        return false;
    }

    @Override // com.appsflyer.internal.AFe1sSDK
    public final long getMonetizationNetwork() {
        return 20000L;
    }

    @Override // com.appsflyer.internal.AFe1sSDK
    public final void getRevenue() {
        super.getRevenue();
        AFe1rSDK aFe1rSDK = this.getMediationNetwork;
        if (aFe1rSDK != null) {
            this.component1.invoke(aFe1rSDK);
        }
    }

    public static final /* synthetic */ void getMediationNetwork(Throwable th4) {
        AFLogger.INSTANCE.mo35007e(AFg1cSDK.PRIVACY_SANDBOX, "Error occurred: " + th4.getMessage(), th4, false, false, false, true);
    }
}
