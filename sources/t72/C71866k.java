package t72;

import androidx.appcompat.app.AppCompatActivity;
import com.expedia.bookings.utils.BranchConstants;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.p063eg.shareduicomponents.identity.atos.ERROR;
import du3.C23268a;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.collections.C41077t;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.json.JSONException;
import p316ib.C33975a;
import p316ib.C33976b;
import p316ib.C33977c;
import p316ib.C33979e;
import tz2.InterfaceC74589u;
import xv3.C84106p;
import xv3.InterfaceC84098n;
import yz2.EnumC86408b;
import yz2.SystemEvent;

/* compiled from: ArkoseService.kt */
@Metadata(m122959d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010%\n\u0000\n\u0002\u0010\u0003\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0006\b\u0007\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J \u0010\u000b\u001a\u00020\u00042\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\u0004H\u0086@¢\u0006\u0004\b\u000b\u0010\fJA\u0010\u0015\u001a\u00020\u00142\u0006\u0010\r\u001a\u00020\u00042\u0006\u0010\u000f\u001a\u00020\u000e2\u0014\b\u0002\u0010\u0011\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00040\u00102\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u0012H\u0002¢\u0006\u0004\b\u0015\u0010\u0016R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u0019¨\u0006\u001a"}, m122960d2 = {"Lt72/k;", "", "Ltz2/u;", "telemetryProvider", "", "language", "<init>", "(Ltz2/u;Ljava/lang/String;)V", "Landroidx/appcompat/app/AppCompatActivity;", "activity", "siteKey", "d", "(Landroidx/appcompat/app/AppCompatActivity;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "eventName", "Lyz2/b;", BranchConstants.BRANCH_EVENT_LEVEL, "", "data", "", "throwable", "", "b", "(Ljava/lang/String;Lyz2/b;Ljava/util/Map;Ljava/lang/Throwable;)V", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ltz2/u;", "Ljava/lang/String;", "identity_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: t72.k */
/* loaded from: classes19.dex */
public final class C71866k {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC74589u telemetryProvider;

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final String language;

    /* compiled from: ArkoseService.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: t72.k$a */
    public static final class a implements C33975a.e {
        public a() {
        }

        @Override // p316ib.C33975a.e
        public final void onReady() {
            C71866k.m224271c(C71866k.this, EnumC71865j.f288066e.getEventName(), EnumC86408b.f356600e, null, null, 12, null);
        }
    }

    /* compiled from: ArkoseService.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: t72.k$b */
    public static final class b implements C33975a.h {
        public b() {
        }

        @Override // p316ib.C33975a.h
        public final void onShow() {
            C71866k.m224271c(C71866k.this, EnumC71865j.f288067f.getEventName(), EnumC86408b.f356600e, null, null, 12, null);
        }
    }

    /* compiled from: ArkoseService.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: t72.k$c */
    public static final class c implements C33975a.a {

        /* renamed from: b */
        public final /* synthetic */ InterfaceC84098n<String> f288080b;

        /* JADX WARN: Multi-variable type inference failed */
        public c(InterfaceC84098n<? super String> interfaceC84098n) {
            this.f288080b = interfaceC84098n;
        }

        @Override // p316ib.C33975a.a
        /* renamed from: a */
        public final void mo27231a(C33976b c33976b) {
            try {
                String strOptString = c33976b.m101110a().optString("token");
                Intrinsics.checkNotNullExpressionValue(strOptString, "optString(...)");
                C71866k.m224271c(C71866k.this, EnumC71865j.f288068g.getEventName(), EnumC86408b.f356600e, C41077t.m123595o(TuplesKt.m122991a("ARKOSE_RESPONSE", c33976b.m101110a().toString())), null, 8, null);
                this.f288080b.resumeWith(Result.m122974b(strOptString));
            } catch (JSONException e14) {
                C71866k.m224271c(C71866k.this, EnumC71865j.f288069h.getEventName(), EnumC86408b.f356602g, C41077t.m123595o(TuplesKt.m122991a("ERROR_MESSAGE", String.valueOf(e14.getMessage()))), null, 8, null);
                InterfaceC84098n<String> interfaceC84098n = this.f288080b;
                Result.Companion companion = Result.INSTANCE;
                interfaceC84098n.resumeWith(Result.m122974b(ResultKt.m122983a(new ERROR(e14.getMessage(), null, 2, null))));
            }
        }
    }

    /* compiled from: ArkoseService.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: t72.k$d */
    public static final class d implements C33975a.c {

        /* renamed from: b */
        public final /* synthetic */ InterfaceC84098n<String> f288082b;

        /* JADX WARN: Multi-variable type inference failed */
        public d(InterfaceC84098n<? super String> interfaceC84098n) {
            this.f288082b = interfaceC84098n;
        }

        @Override // p316ib.C33975a.c
        /* renamed from: a */
        public final void mo27232a(C33976b c33976b) {
            C71866k.m224271c(C71866k.this, EnumC71865j.f288070i.getEventName(), EnumC86408b.f356602g, C41077t.m123595o(TuplesKt.m122991a("ERROR_RESPONSE", c33976b.m101110a().toString())), null, 8, null);
            InterfaceC84098n<String> interfaceC84098n = this.f288082b;
            Result.Companion companion = Result.INSTANCE;
            interfaceC84098n.resumeWith(Result.m122974b(ResultKt.m122983a(new ERROR(c33976b.m101110a().toString(), null, 2, null))));
        }
    }

    /* compiled from: ArkoseService.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: t72.k$e */
    public static final class e implements C33975a.b {

        /* renamed from: b */
        public final /* synthetic */ InterfaceC84098n<String> f288084b;

        /* JADX WARN: Multi-variable type inference failed */
        public e(InterfaceC84098n<? super String> interfaceC84098n) {
            this.f288084b = interfaceC84098n;
        }

        @Override // p316ib.C33975a.b
        /* renamed from: a */
        public final void mo27233a(C33976b c33976b) {
            C71866k.m224271c(C71866k.this, EnumC71865j.f288071j.getEventName(), EnumC86408b.f356602g, C41077t.m123595o(TuplesKt.m122991a("ERROR_RESPONSE", c33976b.m101110a().toString())), null, 8, null);
            InterfaceC84098n<String> interfaceC84098n = this.f288084b;
            Result.Companion companion = Result.INSTANCE;
            interfaceC84098n.resumeWith(Result.m122974b(ResultKt.m122983a(new ERROR(c33976b.m101110a().toString(), null, 2, null))));
        }
    }

    public C71866k(@NotNull InterfaceC74589u telemetryProvider, @NotNull String language) {
        Intrinsics.checkNotNullParameter(telemetryProvider, "telemetryProvider");
        Intrinsics.checkNotNullParameter(language, "language");
        this.telemetryProvider = telemetryProvider;
        this.language = language;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: c */
    public static /* synthetic */ void m224271c(C71866k c71866k, String str, EnumC86408b enumC86408b, Map map, Throwable th4, int i14, Object obj) {
        if ((i14 & 4) != 0) {
            map = new LinkedHashMap();
        }
        if ((i14 & 8) != 0) {
            th4 = null;
        }
        c71866k.m224272b(str, enumC86408b, map, th4);
    }

    /* renamed from: b */
    public final void m224272b(String eventName, EnumC86408b level, Map<String, String> data, Throwable throwable) {
        data.put("ID", eventName);
        data.put("CLASS_NAME", "ULTelemetryEvent");
        data.put("TYPE", "UniversalLoginSDKTelemetryEvent");
        InterfaceC74589u.a.m234666c(this.telemetryProvider, new SystemEvent(eventName, level), data, null, throwable, 4, null);
    }

    /* renamed from: d */
    public final Object m224273d(@NotNull AppCompatActivity appCompatActivity, @NotNull String str, @NotNull Continuation<? super String> continuation) {
        C84106p c84106p = new C84106p(IntrinsicsKt__IntrinsicsJvmKt.m123666d(continuation), 1);
        c84106p.m264689B();
        C33977c c33977cM101126c = new C33977c.a().m101125b(str).m101124a("https://expedia-api.arkoselabs.com/v2").m101129f(Boxing.m123669a(true)).m101128e(this.language).m101127d(Boxing.m123669a(true)).m101126c();
        Intrinsics.checkNotNullExpressionValue(c33977cM101126c, "build(...)");
        C33979e.m101132b(c33977cM101126c, appCompatActivity.getApplication());
        C33979e.m101133c(appCompatActivity).m101099f(new a()).m101102i(new b()).m101095b(new c(c84106p)).m101097d(new d(c84106p)).m101096c(new e(c84106p));
        Object objM264711u = c84106p.m264711u();
        if (objM264711u == C23268a.m68194g()) {
            DebugProbesKt.c(continuation);
        }
        return objM264711u;
    }
}
