package p566r7;

import android.adservices.measurement.DeletionRequest;
import android.adservices.measurement.MeasurementManager;
import android.adservices.measurement.WebSourceRegistrationRequest;
import android.adservices.measurement.WebTriggerRegistrationRequest;
import android.annotation.SuppressLint;
import android.content.Context;
import android.net.Uri;
import android.util.Log;
import android.view.InputEvent;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.cars.utils.ReqResponseLog;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import du3.C23268a;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import p308i3.C33554l;
import p467o7.C57033a;
import p594s3.ExecutorC67140i;
import xv3.C84106p;

/* compiled from: MeasurementManager.kt */
@Metadata(m122959d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\b&\u0018\u0000 \u00072\u00020\u0001:\u0002\u0007\u001aB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u001b\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H¦@ø\u0001\u0000¢\u0006\u0004\b\u0007\u0010\bJ%\u0010\r\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\t2\b\u0010\f\u001a\u0004\u0018\u00010\u000bH§@ø\u0001\u0000¢\u0006\u0004\b\r\u0010\u000eJ\u001b\u0010\u0010\u001a\u00020\u00062\u0006\u0010\u000f\u001a\u00020\tH§@ø\u0001\u0000¢\u0006\u0004\b\u0010\u0010\u0011J\u001b\u0010\u0014\u001a\u00020\u00062\u0006\u0010\u0013\u001a\u00020\u0012H§@ø\u0001\u0000¢\u0006\u0004\b\u0014\u0010\u0015J\u001b\u0010\u0017\u001a\u00020\u00062\u0006\u0010\u0013\u001a\u00020\u0016H§@ø\u0001\u0000¢\u0006\u0004\b\u0017\u0010\u0018J\u0013\u0010\u001a\u001a\u00020\u0019H§@ø\u0001\u0000¢\u0006\u0004\b\u001a\u0010\u001b\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\u001c"}, m122960d2 = {"Lr7/m;", "", "<init>", "()V", "Lr7/a;", "deletionRequest", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lr7/a;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Landroid/net/Uri;", "attributionSource", "Landroid/view/InputEvent;", "inputEvent", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Landroid/net/Uri;Landroid/view/InputEvent;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "trigger", "d", "(Landroid/net/Uri;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lr7/n;", ReqResponseLog.KEY_REQUEST, "e", "(Lr7/n;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lr7/o;", PhoneLaunchActivity.TAG, "(Lr7/o;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "b", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "ads-adservices_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
/* renamed from: r7.m */
/* loaded from: classes12.dex */
public abstract class AbstractC63756m {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* compiled from: MeasurementManager.kt */
    @Metadata(m122959d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\bR\u0014\u0010\n\u001a\u00020\t8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\n\u0010\u000bR\u0014\u0010\f\u001a\u00020\t8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\f\u0010\u000b¨\u0006\r"}, m122960d2 = {"Lr7/m$b;", "", "<init>", "()V", "Landroid/content/Context;", "context", "Lr7/m;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Landroid/content/Context;)Lr7/m;", "", "MEASUREMENT_API_STATE_DISABLED", "I", "MEASUREMENT_API_STATE_ENABLED", "ads-adservices_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
    /* renamed from: r7.m$b, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @JvmStatic
        @SuppressLint({"NewApi", "ClassVerificationFailure"})
        /* renamed from: a */
        public final AbstractC63756m m198397a(@NotNull Context context) {
            Intrinsics.checkNotNullParameter(context, "context");
            StringBuilder sb4 = new StringBuilder();
            sb4.append("AdServicesInfo.version=");
            C57033a c57033a = C57033a.f226039a;
            sb4.append(c57033a.m177848a());
            Log.d("MeasurementManager", sb4.toString());
            if (c57033a.m177848a() >= 5) {
                return new a(context);
            }
            return null;
        }

        public Companion() {
        }
    }

    /* renamed from: a */
    public abstract Object mo198384a(@NotNull C63744a c63744a, @NotNull Continuation<? super Unit> continuation);

    /* renamed from: b */
    public abstract Object mo198385b(@NotNull Continuation<? super Integer> continuation);

    /* renamed from: c */
    public abstract Object mo198386c(@NotNull Uri uri, InputEvent inputEvent, @NotNull Continuation<? super Unit> continuation);

    /* renamed from: d */
    public abstract Object mo198387d(@NotNull Uri uri, @NotNull Continuation<? super Unit> continuation);

    /* renamed from: e */
    public abstract Object mo198388e(@NotNull C63757n c63757n, @NotNull Continuation<? super Unit> continuation);

    /* renamed from: f */
    public abstract Object mo198389f(@NotNull C63758o c63758o, @NotNull Continuation<? super Unit> continuation);

    /* compiled from: MeasurementManager.kt */
    @Metadata(m122959d1 = {"\u0000d\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0003\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005B\u0011\b\u0016\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\u0004\u0010\bJ\u001b\u0010\f\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\tH\u0097@ø\u0001\u0000¢\u0006\u0004\b\f\u0010\rJ%\u0010\u0012\u001a\u00020\u000b2\u0006\u0010\u000f\u001a\u00020\u000e2\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010H\u0097@ø\u0001\u0000¢\u0006\u0004\b\u0012\u0010\u0013J\u001b\u0010\u0015\u001a\u00020\u000b2\u0006\u0010\u0014\u001a\u00020\u000eH\u0097@ø\u0001\u0000¢\u0006\u0004\b\u0015\u0010\u0016J\u001b\u0010\u0019\u001a\u00020\u000b2\u0006\u0010\u0018\u001a\u00020\u0017H\u0097@ø\u0001\u0000¢\u0006\u0004\b\u0019\u0010\u001aJ\u001b\u0010\u001c\u001a\u00020\u000b2\u0006\u0010\u0018\u001a\u00020\u001bH\u0097@ø\u0001\u0000¢\u0006\u0004\b\u001c\u0010\u001dJ\u0013\u0010\u001f\u001a\u00020\u001eH\u0097@ø\u0001\u0000¢\u0006\u0004\b\u001f\u0010 J\u0017\u0010\"\u001a\u00020!2\u0006\u0010\u0018\u001a\u00020\tH\u0002¢\u0006\u0004\b\"\u0010#J\u0017\u0010%\u001a\u00020$2\u0006\u0010\u0018\u001a\u00020\u0017H\u0002¢\u0006\u0004\b%\u0010&J\u0017\u0010(\u001a\u00020'2\u0006\u0010\u0018\u001a\u00020\u001bH\u0002¢\u0006\u0004\b(\u0010)R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001f\u0010*\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006+"}, m122960d2 = {"Lr7/m$a;", "Lr7/m;", "Landroid/adservices/measurement/MeasurementManager;", "mMeasurementManager", "<init>", "(Landroid/adservices/measurement/MeasurementManager;)V", "Landroid/content/Context;", "context", "(Landroid/content/Context;)V", "Lr7/a;", "deletionRequest", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lr7/a;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Landroid/net/Uri;", "attributionSource", "Landroid/view/InputEvent;", "inputEvent", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Landroid/net/Uri;Landroid/view/InputEvent;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "trigger", "d", "(Landroid/net/Uri;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lr7/n;", ReqResponseLog.KEY_REQUEST, "e", "(Lr7/n;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lr7/o;", PhoneLaunchActivity.TAG, "(Lr7/o;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "b", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Landroid/adservices/measurement/DeletionRequest;", "k", "(Lr7/a;)Landroid/adservices/measurement/DeletionRequest;", "Landroid/adservices/measurement/WebSourceRegistrationRequest;", "l", "(Lr7/n;)Landroid/adservices/measurement/WebSourceRegistrationRequest;", "Landroid/adservices/measurement/WebTriggerRegistrationRequest;", "m", "(Lr7/o;)Landroid/adservices/measurement/WebTriggerRegistrationRequest;", "Landroid/adservices/measurement/MeasurementManager;", "ads-adservices_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
    @SuppressLint({"NewApi", "ClassVerificationFailure"})
    @SourceDebugExtension
    /* renamed from: r7.m$a */
    public static final class a extends AbstractC63756m {

        /* renamed from: b, reason: from kotlin metadata */
        @NotNull
        public final MeasurementManager mMeasurementManager;

        public a(@NotNull MeasurementManager mMeasurementManager) {
            Intrinsics.checkNotNullParameter(mMeasurementManager, "mMeasurementManager");
            this.mMeasurementManager = mMeasurementManager;
        }

        @Override // p566r7.AbstractC63756m
        /* renamed from: a */
        public Object mo198384a(@NotNull C63744a c63744a, @NotNull Continuation<? super Unit> continuation) {
            C84106p c84106p = new C84106p(IntrinsicsKt__IntrinsicsJvmKt.m123666d(continuation), 1);
            c84106p.m264689B();
            this.mMeasurementManager.deleteRegistrations(m198394k(c63744a), new ExecutorC67140i(), C33554l.m99676a(c84106p));
            Object objM264711u = c84106p.m264711u();
            if (objM264711u == C23268a.m68194g()) {
                DebugProbesKt.c(continuation);
            }
            return objM264711u == C23268a.m68194g() ? objM264711u : Unit.f159932a;
        }

        @Override // p566r7.AbstractC63756m
        /* renamed from: b */
        public Object mo198385b(@NotNull Continuation<? super Integer> continuation) {
            C84106p c84106p = new C84106p(IntrinsicsKt__IntrinsicsJvmKt.m123666d(continuation), 1);
            c84106p.m264689B();
            this.mMeasurementManager.getMeasurementApiStatus(new ExecutorC67140i(), C33554l.m99676a(c84106p));
            Object objM264711u = c84106p.m264711u();
            if (objM264711u == C23268a.m68194g()) {
                DebugProbesKt.c(continuation);
            }
            return objM264711u;
        }

        @Override // p566r7.AbstractC63756m
        /* renamed from: c */
        public Object mo198386c(@NotNull Uri uri, InputEvent inputEvent, @NotNull Continuation<? super Unit> continuation) {
            C84106p c84106p = new C84106p(IntrinsicsKt__IntrinsicsJvmKt.m123666d(continuation), 1);
            c84106p.m264689B();
            this.mMeasurementManager.registerSource(uri, inputEvent, new ExecutorC67140i(), C33554l.m99676a(c84106p));
            Object objM264711u = c84106p.m264711u();
            if (objM264711u == C23268a.m68194g()) {
                DebugProbesKt.c(continuation);
            }
            return objM264711u == C23268a.m68194g() ? objM264711u : Unit.f159932a;
        }

        @Override // p566r7.AbstractC63756m
        /* renamed from: d */
        public Object mo198387d(@NotNull Uri uri, @NotNull Continuation<? super Unit> continuation) {
            C84106p c84106p = new C84106p(IntrinsicsKt__IntrinsicsJvmKt.m123666d(continuation), 1);
            c84106p.m264689B();
            this.mMeasurementManager.registerTrigger(uri, new ExecutorC67140i(), C33554l.m99676a(c84106p));
            Object objM264711u = c84106p.m264711u();
            if (objM264711u == C23268a.m68194g()) {
                DebugProbesKt.c(continuation);
            }
            return objM264711u == C23268a.m68194g() ? objM264711u : Unit.f159932a;
        }

        @Override // p566r7.AbstractC63756m
        /* renamed from: e */
        public Object mo198388e(@NotNull C63757n c63757n, @NotNull Continuation<? super Unit> continuation) {
            C84106p c84106p = new C84106p(IntrinsicsKt__IntrinsicsJvmKt.m123666d(continuation), 1);
            c84106p.m264689B();
            this.mMeasurementManager.registerWebSource(m198395l(c63757n), new ExecutorC67140i(), C33554l.m99676a(c84106p));
            Object objM264711u = c84106p.m264711u();
            if (objM264711u == C23268a.m68194g()) {
                DebugProbesKt.c(continuation);
            }
            return objM264711u == C23268a.m68194g() ? objM264711u : Unit.f159932a;
        }

        @Override // p566r7.AbstractC63756m
        /* renamed from: f */
        public Object mo198389f(@NotNull C63758o c63758o, @NotNull Continuation<? super Unit> continuation) {
            C84106p c84106p = new C84106p(IntrinsicsKt__IntrinsicsJvmKt.m123666d(continuation), 1);
            c84106p.m264689B();
            this.mMeasurementManager.registerWebTrigger(m198396m(c63758o), new ExecutorC67140i(), C33554l.m99676a(c84106p));
            Object objM264711u = c84106p.m264711u();
            if (objM264711u == C23268a.m68194g()) {
                DebugProbesKt.c(continuation);
            }
            return objM264711u == C23268a.m68194g() ? objM264711u : Unit.f159932a;
        }

        /* renamed from: k */
        public final DeletionRequest m198394k(C63744a request) {
            C63754k.m198382a();
            throw null;
        }

        /* renamed from: l */
        public final WebSourceRegistrationRequest m198395l(C63757n request) {
            C63755l.m198383a();
            throw null;
        }

        /* renamed from: m */
        public final WebTriggerRegistrationRequest m198396m(C63758o request) {
            C63746c.m198374a();
            throw null;
        }

        /* JADX WARN: Illegal instructions before constructor call */
        public a(@NotNull Context context) {
            Intrinsics.checkNotNullParameter(context, "context");
            Object systemService = context.getSystemService((Class<Object>) C63749f.m198377a());
            Intrinsics.checkNotNullExpressionValue(systemService, "context.getSystemService…:class.java\n            )");
            this(C63750g.m198378a(systemService));
        }
    }
}
