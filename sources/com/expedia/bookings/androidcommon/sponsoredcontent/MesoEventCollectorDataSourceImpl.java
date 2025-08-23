package com.expedia.bookings.androidcommon.sponsoredcontent;

import android.content.Context;
import com.expedia.android.foundation.remotelogger.RemoteLogger;
import com.expedia.android.foundation.remotelogger.model.Log;
import com.expedia.bookings.androidcommon.C10001R;
import com.expedia.bookings.androidcommon.utils.SettingUtils;
import com.expedia.bookings.platformfeatures.buildconfig.BuildConfigProvider;
import du3.C23268a;
import java.io.IOException;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.json.JSONException;
import org.json.JSONObject;
import retrofit2.Response;
import vx3.C78546a;
import xv3.AbstractC84087k0;
import xv3.C84060e1;
import xv3.C84086k;
import xv3.C84107p0;
import xv3.C84137w2;
import xv3.InterfaceC84103o0;

/* compiled from: MesoEventCollectorDataSource.kt */
@Metadata(m122959d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B5\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\b\b\u0002\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\f\u0010\rJ\u0019\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u000eH\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010\u0016\u001a\u00020\u0013H\u0001¢\u0006\u0004\b\u0014\u0010\u0015J/\u0010\u001c\u001a\u00020\u00102\u0006\u0010\u0017\u001a\u00020\u000e2\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u000e2\n\b\u0002\u0010\u0019\u001a\u0004\u0018\u00010\u0018H\u0001¢\u0006\u0004\b\u001a\u0010\u001bR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u001dR\u0016\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u001eR\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\u001fR\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010 R\u0014\u0010\"\u001a\u00020!8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\"\u0010#¨\u0006$"}, m122960d2 = {"Lcom/expedia/bookings/androidcommon/sponsoredcontent/MesoEventCollectorDataSourceImpl;", "Lcom/expedia/bookings/androidcommon/sponsoredcontent/MesoEventCollectorDataSource;", "Landroid/content/Context;", "context", "Lcom/expedia/android/foundation/remotelogger/RemoteLogger;", "remoteLogger", "Lcom/expedia/bookings/platformfeatures/buildconfig/BuildConfigProvider;", "buildConfigProvider", "Lcom/expedia/bookings/androidcommon/sponsoredcontent/MesoEventApi;", "mesoEventApi", "Lxv3/k0;", "dispatcher", "<init>", "(Landroid/content/Context;Lcom/expedia/android/foundation/remotelogger/RemoteLogger;Lcom/expedia/bookings/platformfeatures/buildconfig/BuildConfigProvider;Lcom/expedia/bookings/androidcommon/sponsoredcontent/MesoEventApi;Lxv3/k0;)V", "", "url", "", "fireBeacon", "(Ljava/lang/String;)V", "", "isMeSoAnalyticsOnDebugEnabled$AndroidCommon_release", "()Z", "isMeSoAnalyticsOnDebugEnabled", "errorMessage", "", "httpCode", "logError$AndroidCommon_release", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;)V", "logError", "Landroid/content/Context;", "Lcom/expedia/android/foundation/remotelogger/RemoteLogger;", "Lcom/expedia/bookings/platformfeatures/buildconfig/BuildConfigProvider;", "Lcom/expedia/bookings/androidcommon/sponsoredcontent/MesoEventApi;", "Lxv3/o0;", "beaconScope", "Lxv3/o0;", "AndroidCommon_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes3.dex */
public final class MesoEventCollectorDataSourceImpl implements MesoEventCollectorDataSource {
    public static final int $stable = 8;

    @NotNull
    private final InterfaceC84103o0 beaconScope;

    @NotNull
    private final BuildConfigProvider buildConfigProvider;

    @NotNull
    private final Context context;

    @NotNull
    private final MesoEventApi mesoEventApi;
    private final RemoteLogger remoteLogger;

    /* compiled from: MesoEventCollectorDataSource.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.expedia.bookings.androidcommon.sponsoredcontent.MesoEventCollectorDataSourceImpl$fireBeacon$1", m123675f = "MesoEventCollectorDataSource.kt", m123676l = {47}, m123677m = "invokeSuspend")
    /* renamed from: com.expedia.bookings.androidcommon.sponsoredcontent.MesoEventCollectorDataSourceImpl$fireBeacon$1 */
    public static final class C105881 extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {
        final /* synthetic */ String $url;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C105881(String str, Continuation<? super C105881> continuation) {
            super(2, continuation);
            this.$url = str;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return MesoEventCollectorDataSourceImpl.this.new C105881(this.$url, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) throws JSONException {
            Object objM68194g = C23268a.m68194g();
            int i14 = this.label;
            try {
                if (i14 == 0) {
                    ResultKt.m122984b(obj);
                    MesoEventApi mesoEventApi = MesoEventCollectorDataSourceImpl.this.mesoEventApi;
                    String str = this.$url;
                    this.label = 1;
                    obj = mesoEventApi.fireBeacon(str, this);
                    if (obj == objM68194g) {
                        return objM68194g;
                    }
                } else {
                    if (i14 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.m122984b(obj);
                }
                Response response = (Response) obj;
                if (!response.isSuccessful()) {
                    MesoEventCollectorDataSourceImpl.this.logError$AndroidCommon_release("Beacon call unsuccessful: " + response.message(), this.$url, Boxing.m123672d(response.code()));
                }
            } catch (IOException e14) {
                MesoEventCollectorDataSourceImpl mesoEventCollectorDataSourceImpl = MesoEventCollectorDataSourceImpl.this;
                String localizedMessage = e14.getLocalizedMessage();
                MesoEventCollectorDataSourceImpl.logError$AndroidCommon_release$default(mesoEventCollectorDataSourceImpl, "Beacon call failed: " + (localizedMessage != null ? localizedMessage : "Unknown error"), this.$url, null, 4, null);
            } catch (Exception e15) {
                MesoEventCollectorDataSourceImpl mesoEventCollectorDataSourceImpl2 = MesoEventCollectorDataSourceImpl.this;
                String localizedMessage2 = e15.getLocalizedMessage();
                MesoEventCollectorDataSourceImpl.logError$AndroidCommon_release$default(mesoEventCollectorDataSourceImpl2, "Exception while firing beacon: " + (localizedMessage2 != null ? localizedMessage2 : "Unknown error"), this.$url, null, 4, null);
            }
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((C105881) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    public MesoEventCollectorDataSourceImpl(@NotNull Context context, RemoteLogger remoteLogger, @NotNull BuildConfigProvider buildConfigProvider, @NotNull MesoEventApi mesoEventApi, @NotNull AbstractC84087k0 dispatcher) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(buildConfigProvider, "buildConfigProvider");
        Intrinsics.checkNotNullParameter(mesoEventApi, "mesoEventApi");
        Intrinsics.checkNotNullParameter(dispatcher, "dispatcher");
        this.context = context;
        this.remoteLogger = remoteLogger;
        this.buildConfigProvider = buildConfigProvider;
        this.mesoEventApi = mesoEventApi;
        this.beaconScope = C84107p0.m264714a(C84137w2.m264752b(null, 1, null).plus(dispatcher));
    }

    public static /* synthetic */ void logError$AndroidCommon_release$default(MesoEventCollectorDataSourceImpl mesoEventCollectorDataSourceImpl, String str, String str2, Integer num, int i14, Object obj) throws JSONException {
        if ((i14 & 2) != 0) {
            str2 = null;
        }
        if ((i14 & 4) != 0) {
            num = null;
        }
        mesoEventCollectorDataSourceImpl.logError$AndroidCommon_release(str, str2, num);
    }

    @Override // com.expedia.bookings.androidcommon.sponsoredcontent.MesoEventCollectorDataSource
    public void fireBeacon(String url) throws JSONException {
        if (url == null || StringsKt.m130339n0(url)) {
            logError$AndroidCommon_release$default(this, "Beacon URL is null or blank", null, null, 6, null);
        } else if (!this.buildConfigProvider.getIsDebug() || isMeSoAnalyticsOnDebugEnabled$AndroidCommon_release()) {
            C84086k.m264625d(this.beaconScope, null, null, new C105881(url, null), 3, null);
        }
    }

    public final boolean isMeSoAnalyticsOnDebugEnabled$AndroidCommon_release() {
        Context context = this.context;
        return SettingUtils.get(context, context.getString(C10001R.string.preference_enable_meso_analytics_on_debug), false);
    }

    public final void logError$AndroidCommon_release(@NotNull String errorMessage, String url, Integer httpCode) throws JSONException {
        Intrinsics.checkNotNullParameter(errorMessage, "errorMessage");
        if (this.buildConfigProvider.getIsDebug()) {
            C78546a.INSTANCE.m246645k("MeSoDebugLogs").mo246636a("MesoEventCollectorDataSource logError " + errorMessage + " " + httpCode + " " + url, new Object[0]);
        }
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("exception", errorMessage);
        jSONObject.put("Failed beacon url", url);
        if (httpCode != null) {
            jSONObject.put("httpCode", httpCode.intValue());
        }
        RemoteLogger remoteLogger = this.remoteLogger;
        if (remoteLogger != null) {
            remoteLogger.log(Log.Level.ERROR, "Failed to fire and log beacon url", jSONObject);
        }
    }

    public /* synthetic */ MesoEventCollectorDataSourceImpl(Context context, RemoteLogger remoteLogger, BuildConfigProvider buildConfigProvider, MesoEventApi mesoEventApi, AbstractC84087k0 abstractC84087k0, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, remoteLogger, buildConfigProvider, mesoEventApi, (i14 & 16) != 0 ? C84060e1.m264495b() : abstractC84087k0);
    }
}
