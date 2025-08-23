package gg0;

import android.content.Context;
import androidx.work.AbstractC4905h0;
import androidx.work.C4898e;
import androidx.work.C4902g;
import androidx.work.C4960y;
import androidx.work.EnumC4943k;
import androidx.work.EnumC4958w;
import bf0.InterfaceC6448a;
import com.datadog.android.core.UploadWorker;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.concurrent.TimeUnit;
import kotlin.Metadata;
import kotlin.collections.C41063f;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import org.jetbrains.annotations.NotNull;

/* compiled from: WorkManagerUtils.kt */
@Metadata(m122959d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\u001a'\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0000¢\u0006\u0004\b\u0007\u0010\b\u001a'\u0010\t\u001a\u00020\u00062\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0000¢\u0006\u0004\b\t\u0010\b¨\u0006\n"}, m122960d2 = {"Landroid/content/Context;", "context", "", "instanceName", "Lbf0/a;", "internalLogger", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Landroid/content/Context;Ljava/lang/String;Lbf0/a;)V", "b", "dd-sdk-android-core_release"}, m122961k = 2, m122962mv = {1, 7, 0}, m122964xi = 48)
/* renamed from: gg0.j */
/* loaded from: classes17.dex */
public final class C29932j {

    /* compiled from: WorkManagerUtils.kt */
    @Metadata(m122959d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u000e\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, m122960d2 = {"<anonymous>", "", "invoke"}, m122961k = 3, m122962mv = {1, 7, 0}, m122964xi = 48)
    /* renamed from: gg0.j$a */
    public static final class a extends Lambda implements Function0<String> {

        /* renamed from: d */
        public static final a f111656d = new a();

        public a() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        @NotNull
        public final String invoke() {
            return "Error cancelling the UploadWorker";
        }
    }

    /* compiled from: WorkManagerUtils.kt */
    @Metadata(m122959d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u000e\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, m122960d2 = {"<anonymous>", "", "invoke"}, m122961k = 3, m122962mv = {1, 7, 0}, m122964xi = 48)
    /* renamed from: gg0.j$b */
    public static final class b extends Lambda implements Function0<String> {

        /* renamed from: d */
        public static final b f111657d = new b();

        public b() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        @NotNull
        public final String invoke() {
            return "UploadWorker was scheduled.";
        }
    }

    /* compiled from: WorkManagerUtils.kt */
    @Metadata(m122959d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u000e\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, m122960d2 = {"<anonymous>", "", "invoke"}, m122961k = 3, m122962mv = {1, 7, 0}, m122964xi = 48)
    /* renamed from: gg0.j$c */
    public static final class c extends Lambda implements Function0<String> {

        /* renamed from: d */
        public static final c f111658d = new c();

        public c() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        @NotNull
        public final String invoke() {
            return "Error while trying to setup the UploadWorker";
        }
    }

    /* renamed from: a */
    public static final void m89307a(@NotNull Context context, @NotNull String instanceName, @NotNull InterfaceC6448a internalLogger) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(instanceName, "instanceName");
        Intrinsics.checkNotNullParameter(internalLogger, "internalLogger");
        try {
            AbstractC4905h0 abstractC4905h0M23405j = AbstractC4905h0.m23405j(context);
            Intrinsics.checkNotNullExpressionValue(abstractC4905h0M23405j, "getInstance(context)");
            abstractC4905h0M23405j.mo23410c("DatadogBackgroundUpload/" + instanceName);
        } catch (IllegalStateException e14) {
            InterfaceC6448a.b.m28026b(internalLogger, InterfaceC6448a.c.ERROR, C41063f.m123530q(InterfaceC6448a.d.MAINTAINER, InterfaceC6448a.d.TELEMETRY), a.f111656d, e14, false, null, 48, null);
        }
    }

    /* renamed from: b */
    public static final void m89308b(@NotNull Context context, @NotNull String instanceName, @NotNull InterfaceC6448a internalLogger) throws Throwable {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(instanceName, "instanceName");
        Intrinsics.checkNotNullParameter(internalLogger, "internalLogger");
        try {
            AbstractC4905h0 abstractC4905h0M23405j = AbstractC4905h0.m23405j(context);
            Intrinsics.checkNotNullExpressionValue(abstractC4905h0M23405j, "getInstance(context)");
            C4960y.a aVarM23434l = new C4960y.a(UploadWorker.class).m23432j(new C4898e.a().m23378b(EnumC4958w.NOT_ROAMING).m23377a()).m23425a("DatadogBackgroundUpload/" + instanceName).m23434l(5000L, TimeUnit.MILLISECONDS);
            C4902g c4902gM23396a = new C4902g.a().m23400e("_dd.sdk.instanceName", instanceName).m23396a();
            Intrinsics.checkNotNullExpressionValue(c4902gM23396a, "Builder().putString(Uplo…ME, instanceName).build()");
            abstractC4905h0M23405j.m23415h("DatadogUploadWorker", EnumC4943k.REPLACE, aVarM23434l.m23435m(c4902gM23396a).m23426b());
            InterfaceC6448a.b.m28025a(internalLogger, InterfaceC6448a.c.INFO, InterfaceC6448a.d.MAINTAINER, b.f111657d, null, false, null, 56, null);
        } catch (Exception e14) {
            InterfaceC6448a.b.m28026b(internalLogger, InterfaceC6448a.c.ERROR, C41063f.m123530q(InterfaceC6448a.d.MAINTAINER, InterfaceC6448a.d.TELEMETRY), c.f111658d, e14, false, null, 48, null);
        }
    }
}
