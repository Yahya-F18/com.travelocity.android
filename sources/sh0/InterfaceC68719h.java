package sh0;

import android.view.Window;
import androidx.metrics.performance.C4595c;
import bf0.InterfaceC6448a;
import com.expedia.flights.results.oneKeyLoyalty.presentation.view.OneKeyLoyaltyFragment;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import org.jetbrains.annotations.NotNull;

/* compiled from: JankStatsProvider.kt */
@Metadata(m122959d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b`\u0018\u0000 \t2\u00020\u0001:\u0001\tJ)\u0010\t\u001a\u0004\u0018\u00010\b2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H'¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, m122960d2 = {"Lsh0/h;", "", "Landroid/view/Window;", "window", "Landroidx/metrics/performance/c$b;", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, "Lbf0/a;", "internalLogger", "Landroidx/metrics/performance/c;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Landroid/view/Window;Landroidx/metrics/performance/c$b;Lbf0/a;)Landroidx/metrics/performance/c;", "dd-sdk-android-rum_release"}, m122961k = 1, m122962mv = {1, 7, 0}, m122964xi = 48)
/* renamed from: sh0.h */
/* loaded from: classes17.dex */
public interface InterfaceC68719h {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = Companion.f275430a;

    /* compiled from: JankStatsProvider.kt */
    @Metadata(m122959d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0017\u0010\t\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\b¨\u0006\n"}, m122960d2 = {"Lsh0/h$a;", "", "<init>", "()V", "Lsh0/h;", "b", "Lsh0/h;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Lsh0/h;", OneKeyLoyaltyFragment.DEFAULT, "dd-sdk-android-rum_release"}, m122961k = 1, m122962mv = {1, 7, 0}, m122964xi = 48)
    /* renamed from: sh0.h$a, reason: from kotlin metadata */
    public static final class Companion {

        /* renamed from: a */
        public static final /* synthetic */ Companion f275430a = new Companion();

        /* renamed from: b, reason: from kotlin metadata */
        @NotNull
        public static final InterfaceC68719h DEFAULT = new C90128a();

        /* compiled from: JankStatsProvider.kt */
        @Metadata(m122959d1 = {"\u0000#\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J)\u0010\t\u001a\u0004\u0018\u00010\b2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0017¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, m122960d2 = {"sh0/h$a$a", "Lsh0/h;", "Landroid/view/Window;", "window", "Landroidx/metrics/performance/c$b;", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, "Lbf0/a;", "internalLogger", "Landroidx/metrics/performance/c;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Landroid/view/Window;Landroidx/metrics/performance/c$b;Lbf0/a;)Landroidx/metrics/performance/c;", "dd-sdk-android-rum_release"}, m122961k = 1, m122962mv = {1, 7, 0}, m122964xi = 48)
        /* renamed from: sh0.h$a$a, reason: collision with other inner class name */
        public static final class C90128a implements InterfaceC68719h {

            /* compiled from: JankStatsProvider.kt */
            @Metadata(m122959d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u000e\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, m122960d2 = {"<anonymous>", "", "invoke"}, m122961k = 3, m122962mv = {1, 7, 0}, m122964xi = 48)
            /* renamed from: sh0.h$a$a$a, reason: collision with other inner class name */
            public static final class C90129a extends Lambda implements Function0<String> {

                /* renamed from: d */
                public static final C90129a f275432d = new C90129a();

                public C90129a() {
                    super(0);
                }

                @Override // kotlin.jvm.functions.Function0
                @NotNull
                public final String invoke() {
                    return "Unable to attach JankStats to the current window";
                }
            }

            @Override // sh0.InterfaceC68719h
            /* renamed from: a */
            public C4595c mo214809a(@NotNull Window window, @NotNull C4595c.b listener, @NotNull InterfaceC6448a internalLogger) {
                Intrinsics.checkNotNullParameter(window, "window");
                Intrinsics.checkNotNullParameter(listener, "listener");
                Intrinsics.checkNotNullParameter(internalLogger, "internalLogger");
                try {
                    return C4595c.INSTANCE.m21987a(window, listener);
                } catch (IllegalStateException e14) {
                    InterfaceC6448a.b.m28025a(internalLogger, InterfaceC6448a.c.ERROR, InterfaceC6448a.d.MAINTAINER, C90129a.f275432d, e14, false, null, 48, null);
                    return null;
                }
            }
        }

        @NotNull
        /* renamed from: a */
        public final InterfaceC68719h m214810a() {
            return DEFAULT;
        }
    }

    /* renamed from: a */
    C4595c mo214809a(@NotNull Window window, @NotNull C4595c.b listener, @NotNull InterfaceC6448a internalLogger);
}
