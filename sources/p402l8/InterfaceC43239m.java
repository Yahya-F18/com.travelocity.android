package p402l8;

import android.app.Activity;
import android.content.Context;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.NotImplementedError;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import org.jetbrains.annotations.NotNull;

/* compiled from: WindowMetricsCalculator.kt */
@Metadata(m122959d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\bf\u0018\u0000 \t2\u00020\u0001:\u0001\tJ\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\t\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u000bÀ\u0006\u0001"}, m122960d2 = {"Ll8/m;", "", "Landroid/app/Activity;", "activity", "Ll8/l;", "b", "(Landroid/app/Activity;)Ll8/l;", "Landroid/content/Context;", "context", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Landroid/content/Context;)Ll8/l;", "window_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
/* renamed from: l8.m */
/* loaded from: classes12.dex */
public interface InterfaceC43239m {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = Companion.f172867a;

    /* compiled from: WindowMetricsCalculator.kt */
    @Metadata(m122959d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0005\u0010\u0006R\"\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00040\u00078\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\b\u0010\t¨\u0006\u000b"}, m122960d2 = {"Ll8/m$a;", "", "<init>", "()V", "Ll8/m;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ll8/m;", "Lkotlin/Function1;", "b", "Lkotlin/jvm/functions/Function1;", "decorator", "window_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
    /* renamed from: l8.m$a, reason: from kotlin metadata */
    public static final class Companion {

        /* renamed from: a */
        public static final /* synthetic */ Companion f172867a = new Companion();

        /* renamed from: b, reason: from kotlin metadata */
        @NotNull
        public static Function1<? super InterfaceC43239m, ? extends InterfaceC43239m> decorator = C89932a.f172869d;

        /* compiled from: WindowMetricsCalculator.kt */
        @Metadata(m122959d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0002\u001a\u00020\u00002\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Ll8/m;", "it", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ll8/m;)Ll8/m;"}, m122961k = 3, m122962mv = {1, 8, 0})
        /* renamed from: l8.m$a$a, reason: collision with other inner class name */
        public static final class C89932a extends Lambda implements Function1<InterfaceC43239m, InterfaceC43239m> {

            /* renamed from: d */
            public static final C89932a f172869d = new C89932a();

            public C89932a() {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            @NotNull
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public final InterfaceC43239m invoke(@NotNull InterfaceC43239m it) {
                Intrinsics.checkNotNullParameter(it, "it");
                return it;
            }
        }

        @JvmStatic
        @NotNull
        /* renamed from: a */
        public final InterfaceC43239m m136454a() {
            return decorator.invoke(C43240n.f172870b);
        }
    }

    @NotNull
    /* renamed from: a */
    default WindowMetrics mo136452a(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        throw new NotImplementedError("Must override computeCurrentWindowMetrics(context) and provide an implementation.");
    }

    @NotNull
    /* renamed from: b */
    WindowMetrics mo136453b(@NotNull Activity activity);
}
