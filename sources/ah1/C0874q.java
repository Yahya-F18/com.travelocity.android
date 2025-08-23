package ah1;

import ah1.AbstractC0871n;
import androidx.compose.animation.AbstractC1840u;
import androidx.compose.animation.AbstractC1844w;
import androidx.compose.animation.C1836s;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.C76914j;
import kotlin.CubicBezierEasing;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: ContentAnimation.kt */
@Metadata(m122959d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\n\u001a\u0011\u0010\u0002\u001a\u00020\u0001*\u00020\u0000¢\u0006\u0004\b\u0002\u0010\u0003\"\u0017\u0010\t\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\b\"\u0017\u0010\f\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\n\u0010\u0006\u001a\u0004\b\u000b\u0010\b\"\u0017\u0010\u0012\u001a\u00020\r8\u0006¢\u0006\f\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011\"\u0017\u0010\u0018\u001a\u00020\u00138\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017\"\u0017\u0010\u001a\u001a\u00020\r8\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u000f\u001a\u0004\b\u0019\u0010\u0011\"\u0017\u0010\u001c\u001a\u00020\u00138\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0015\u001a\u0004\b\u001b\u0010\u0017¨\u0006\u001d"}, m122960d2 = {"Lah1/r;", "Lah1/n;", "g", "(Lah1/r;)Lah1/n;", "Lv/x;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lv/x;", "getAppShellFadeEasing", "()Lv/x;", "appShellFadeEasing", "b", "getAppShellMovementEasing", "appShellMovementEasing", "Landroidx/compose/animation/u;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Landroidx/compose/animation/u;", "e", "()Landroidx/compose/animation/u;", "appShellFadeIn", "Landroidx/compose/animation/w;", "d", "Landroidx/compose/animation/w;", PhoneLaunchActivity.TAG, "()Landroidx/compose/animation/w;", "appShellFadeOut", "getAppShellSlideInVertically", "appShellSlideInVertically", "getAppShellSlideOutVertically", "appShellSlideOutVertically", "choreography_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: ah1.q */
/* loaded from: classes14.dex */
public final class C0874q {

    /* renamed from: a */
    @NotNull
    public static final CubicBezierEasing f4268a;

    /* renamed from: b */
    @NotNull
    public static final CubicBezierEasing f4269b;

    /* renamed from: c */
    @NotNull
    public static final AbstractC1840u f4270c;

    /* renamed from: d */
    @NotNull
    public static final AbstractC1844w f4271d;

    /* renamed from: e */
    @NotNull
    public static final AbstractC1840u f4272e;

    /* renamed from: f */
    @NotNull
    public static final AbstractC1844w f4273f;

    /* compiled from: ContentAnimation.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: ah1.q$a */
    public /* synthetic */ class a {

        /* renamed from: a */
        public static final /* synthetic */ int[] f4274a;

        static {
            int[] iArr = new int[EnumC0875r.values().length];
            try {
                iArr[EnumC0875r.f4275d.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[EnumC0875r.f4276e.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[EnumC0875r.f4277f.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[EnumC0875r.f4278g.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[EnumC0875r.f4279h.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            f4274a = iArr;
        }
    }

    static {
        CubicBezierEasing cubicBezierEasing = new CubicBezierEasing(0.5f, 0.0f, 0.5f, 1.0f);
        f4268a = cubicBezierEasing;
        CubicBezierEasing cubicBezierEasing2 = new CubicBezierEasing(0.5f, 0.0f, 0.0f, 1.0f);
        f4269b = cubicBezierEasing2;
        f4270c = C1836s.m6522o(C76914j.m240974n(400, 0, cubicBezierEasing, 2, null), 0.0f, 2, null);
        f4271d = C1836s.m6524q(C76914j.m240974n(400, 0, cubicBezierEasing, 2, null), 0.0f, 2, null);
        f4272e = C1836s.m6492F(C76914j.m240974n(400, 0, cubicBezierEasing2, 2, null), new Function1() { // from class: ah1.o
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Integer.valueOf(C0874q.m2760c(((Integer) obj).intValue()));
            }
        });
        f4273f = C1836s.m6498L(C76914j.m240974n(400, 0, cubicBezierEasing2, 2, null), new Function1() { // from class: ah1.p
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Integer.valueOf(C0874q.m2761d(((Integer) obj).intValue()));
            }
        });
    }

    @NotNull
    /* renamed from: e */
    public static final AbstractC1840u m2762e() {
        return f4270c;
    }

    @NotNull
    /* renamed from: f */
    public static final AbstractC1844w m2763f() {
        return f4271d;
    }

    @NotNull
    /* renamed from: g */
    public static final AbstractC0871n m2764g(@NotNull EnumC0875r enumC0875r) {
        Intrinsics.checkNotNullParameter(enumC0875r, "<this>");
        int i14 = a.f4274a[enumC0875r.ordinal()];
        if (i14 == 1) {
            return AbstractC0871n.c.f4267b;
        }
        if (i14 == 2) {
            return new AbstractC0871n.Animate(f4270c, f4271d);
        }
        if (i14 == 3) {
            return new AbstractC0871n.Animate(f4272e, f4273f);
        }
        if (i14 == 4) {
            return new AbstractC0871n.Animate(f4270c, f4271d);
        }
        if (i14 == 5) {
            return new AbstractC0871n.Animate(f4270c.m6605c(f4272e), f4271d.m6615c(f4273f));
        }
        throw new NoWhenBranchMatchedException();
    }

    /* renamed from: c */
    public static final int m2760c(int i14) {
        return i14;
    }

    /* renamed from: d */
    public static final int m2761d(int i14) {
        return i14;
    }
}
