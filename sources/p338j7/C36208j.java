package p338j7;

import android.content.Context;
import android.os.Bundle;
import androidx.compose.p019ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.runtime.InterfaceC3048a;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.Arrays;
import kotlin.AbstractC33737j0;
import kotlin.C33721b0;
import kotlin.C33744n;
import kotlin.C33747p;
import kotlin.C33752u;
import kotlin.C53493s2;
import kotlin.InterfaceC53426d3;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import org.jetbrains.annotations.NotNull;
import p723x0.C81225c;
import p723x0.C81234l;
import p723x0.InterfaceC81233k;
import p723x0.InterfaceC81235m;

/* compiled from: NavHostController.kt */
@Metadata(m122959d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u001b\u0010\u0003\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u0001*\u00020\u0000H\u0007¢\u0006\u0004\b\u0003\u0010\u0004\u001a3\u0010\n\u001a\u00020\t2\"\u0010\b\u001a\u0012\u0012\u000e\b\u0001\u0012\n\u0012\u0006\b\u0001\u0012\u00020\u00070\u00060\u0005\"\n\u0012\u0006\b\u0001\u0012\u00020\u00070\u0006H\u0007¢\u0006\u0004\b\n\u0010\u000b\u001a\u0017\u0010\u000e\u001a\u00020\t2\u0006\u0010\r\u001a\u00020\fH\u0002¢\u0006\u0004\b\u000e\u0010\u000f\u001a!\u0010\u0011\u001a\f\u0012\u0004\u0012\u00020\t\u0012\u0002\b\u00030\u00102\u0006\u0010\r\u001a\u00020\fH\u0002¢\u0006\u0004\b\u0011\u0010\u0012¨\u0006\u0013"}, m122960d2 = {"Li7/p;", "Ln0/d3;", "Li7/n;", "d", "(Li7/p;Landroidx/compose/runtime/a;I)Ln0/d3;", "", "Li7/j0;", "Li7/u;", "navigators", "Li7/b0;", "e", "([Li7/j0;Landroidx/compose/runtime/a;I)Li7/b0;", "Landroid/content/Context;", "context", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Landroid/content/Context;)Li7/b0;", "Lx0/k;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Landroid/content/Context;)Lx0/k;", "navigation-compose_release"}, m122961k = 2, m122962mv = {1, 6, 0}, m122964xi = 48)
/* renamed from: j7.j */
/* loaded from: classes12.dex */
public final class C36208j {

    /* compiled from: NavHostController.kt */
    @Metadata(m122959d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m122960d2 = {"Lx0/m;", "Li7/b0;", "it", "Landroid/os/Bundle;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lx0/m;Li7/b0;)Landroid/os/Bundle;"}, m122961k = 3, m122962mv = {1, 6, 0})
    /* renamed from: j7.j$a */
    public static final class a extends Lambda implements Function2<InterfaceC81235m, C33721b0, Bundle> {

        /* renamed from: d */
        public static final a f138901d = new a();

        public a() {
            super(2);
        }

        @Override // kotlin.jvm.functions.Function2
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Bundle invoke(@NotNull InterfaceC81235m Saver, @NotNull C33721b0 it) {
            Intrinsics.checkNotNullParameter(Saver, "$this$Saver");
            Intrinsics.checkNotNullParameter(it, "it");
            return it.m100299t0();
        }
    }

    /* compiled from: NavHostController.kt */
    @Metadata(m122959d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m122960d2 = {"Landroid/os/Bundle;", "it", "Li7/b0;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Landroid/os/Bundle;)Li7/b0;"}, m122961k = 3, m122962mv = {1, 6, 0})
    /* renamed from: j7.j$b */
    public static final class b extends Lambda implements Function1<Bundle, C33721b0> {

        /* renamed from: d */
        public final /* synthetic */ Context f138902d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(Context context) {
            super(1);
            this.f138902d = context;
        }

        @Override // kotlin.jvm.functions.Function1
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final C33721b0 invoke(@NotNull Bundle it) {
            Intrinsics.checkNotNullParameter(it, "it");
            C33721b0 c33721b0M108293c = C36208j.m108293c(this.f138902d);
            c33721b0M108293c.m100296r0(it);
            return c33721b0M108293c;
        }
    }

    /* compiled from: NavHostController.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 6, 0}, m122964xi = 48)
    /* renamed from: j7.j$c */
    public static final class c extends Lambda implements Function0<C33721b0> {

        /* renamed from: d */
        public final /* synthetic */ Context f138903d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(Context context) {
            super(0);
            this.f138903d = context;
        }

        @Override // kotlin.jvm.functions.Function0
        @NotNull
        /* renamed from: g, reason: merged with bridge method [inline-methods] */
        public final C33721b0 invoke() {
            return C36208j.m108293c(this.f138903d);
        }
    }

    /* renamed from: a */
    public static final InterfaceC81233k<C33721b0, ?> m108291a(Context context) {
        return C81234l.m256829a(a.f138901d, new b(context));
    }

    /* renamed from: c */
    public static final C33721b0 m108293c(Context context) {
        C33721b0 c33721b0 = new C33721b0(context);
        c33721b0.get_navigatorProvider().m100175b(new C36202d());
        c33721b0.get_navigatorProvider().m100175b(new C36205g());
        return c33721b0;
    }

    @NotNull
    /* renamed from: d */
    public static final InterfaceC53426d3<C33744n> m108294d(@NotNull C33747p c33747p, InterfaceC3048a interfaceC3048a, int i14) {
        Intrinsics.checkNotNullParameter(c33747p, "<this>");
        interfaceC3048a.mo12197N(-120375203);
        InterfaceC53426d3<C33744n> interfaceC53426d3M167614a = C53493s2.m167614a(c33747p.m100250B(), null, null, interfaceC3048a, 56, 2);
        interfaceC3048a.mo12221Z();
        return interfaceC53426d3M167614a;
    }

    @NotNull
    /* renamed from: e */
    public static final C33721b0 m108295e(@NotNull AbstractC33737j0<? extends C33752u>[] navigators, InterfaceC3048a interfaceC3048a, int i14) {
        Intrinsics.checkNotNullParameter(navigators, "navigators");
        interfaceC3048a.mo12197N(-312215566);
        Context context = (Context) interfaceC3048a.mo12231e(AndroidCompositionLocals_androidKt.m14820g());
        C33721b0 c33721b0 = (C33721b0) C81225c.m256795d(Arrays.copyOf(navigators, navigators.length), m108291a(context), null, new c(context), interfaceC3048a, 72, 4);
        for (AbstractC33737j0<? extends C33752u> abstractC33737j0 : navigators) {
            c33721b0.get_navigatorProvider().m100175b(abstractC33737j0);
        }
        interfaceC3048a.mo12221Z();
        return c33721b0;
    }
}
