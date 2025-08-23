package p662v4;

import androidx.compose.runtime.InterfaceC3048a;
import androidx.view.AbstractC4126q;
import androidx.view.InterfaceC4139u;
import androidx.view.InterfaceC4149x;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.C53423d0;
import kotlin.C53512x1;
import kotlin.InterfaceC53418c0;
import kotlin.InterfaceC53426d3;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import p662v4.C77248c;

/* compiled from: LifecycleEffect.kt */
@Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\u001a/\u0010\u0007\u001a\u00020\u00052\u0006\u0010\u0001\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\b¨\u0006\n²\u0006\u0012\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\nX\u008a\u0084\u0002"}, m122960d2 = {"Landroidx/lifecycle/q$a;", "event", "Landroidx/lifecycle/x;", "lifecycleOwner", "Lkotlin/Function0;", "", "onEvent", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Landroidx/lifecycle/q$a;Landroidx/lifecycle/x;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/a;II)V", "currentOnEvent", "lifecycle-runtime-compose_release"}, m122961k = 2, m122962mv = {1, 8, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: v4.c */
/* loaded from: classes.dex */
public final class C77248c {

    /* compiled from: LifecycleEffect.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Ln0/d0;", "Ln0/c0;", "g", "(Ln0/d0;)Ln0/c0;"}, m122961k = 3, m122962mv = {1, 8, 0})
    @SourceDebugExtension
    /* renamed from: v4.c$a */
    public static final class a extends Lambda implements Function1<C53423d0, InterfaceC53418c0> {

        /* renamed from: d */
        public final /* synthetic */ InterfaceC4149x f313922d;

        /* renamed from: e */
        public final /* synthetic */ AbstractC4126q.a f313923e;

        /* renamed from: f */
        public final /* synthetic */ InterfaceC53426d3<Function0<Unit>> f313924f;

        /* compiled from: Effects.kt */
        @Metadata(m122959d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, m122960d2 = {"v4/c$a$a", "Ln0/c0;", "", "dispose", "()V", "runtime_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
        @SourceDebugExtension
        /* renamed from: v4.c$a$a, reason: collision with other inner class name */
        public static final class C90217a implements InterfaceC53418c0 {

            /* renamed from: a */
            public final /* synthetic */ InterfaceC4149x f313925a;

            /* renamed from: b */
            public final /* synthetic */ InterfaceC4139u f313926b;

            public C90217a(InterfaceC4149x interfaceC4149x, InterfaceC4139u interfaceC4139u) {
                this.f313925a = interfaceC4149x;
                this.f313926b = interfaceC4139u;
            }

            @Override // kotlin.InterfaceC53418c0
            public void dispose() {
                this.f313925a.getLifecycle().mo18746d(this.f313926b);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public a(InterfaceC4149x interfaceC4149x, AbstractC4126q.a aVar, InterfaceC53426d3<? extends Function0<Unit>> interfaceC53426d3) {
            super(1);
            this.f313922d = interfaceC4149x;
            this.f313923e = aVar;
            this.f313924f = interfaceC53426d3;
        }

        /* renamed from: h */
        public static final void m242500h(AbstractC4126q.a aVar, InterfaceC53426d3 interfaceC53426d3, InterfaceC4149x interfaceC4149x, AbstractC4126q.a aVar2) {
            if (aVar2 == aVar) {
                C77248c.m242497b(interfaceC53426d3).invoke();
            }
        }

        @Override // kotlin.jvm.functions.Function1
        @NotNull
        /* renamed from: g, reason: merged with bridge method [inline-methods] */
        public final InterfaceC53418c0 invoke(@NotNull C53423d0 c53423d0) {
            final AbstractC4126q.a aVar = this.f313923e;
            final InterfaceC53426d3<Function0<Unit>> interfaceC53426d3 = this.f313924f;
            InterfaceC4139u interfaceC4139u = new InterfaceC4139u() { // from class: v4.b
                @Override // androidx.view.InterfaceC4139u
                public final void onStateChanged(InterfaceC4149x interfaceC4149x, AbstractC4126q.a aVar2) {
                    C77248c.a.m242500h(aVar, interfaceC53426d3, interfaceC4149x, aVar2);
                }
            };
            this.f313922d.getLifecycle().mo18743a(interfaceC4139u);
            return new C90217a(this.f313922d, interfaceC4139u);
        }
    }

    /* compiled from: LifecycleEffect.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 8, 0}, m122964xi = 48)
    /* renamed from: v4.c$b */
    public static final class b extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ AbstractC4126q.a f313927d;

        /* renamed from: e */
        public final /* synthetic */ InterfaceC4149x f313928e;

        /* renamed from: f */
        public final /* synthetic */ Function0<Unit> f313929f;

        /* renamed from: g */
        public final /* synthetic */ int f313930g;

        /* renamed from: h */
        public final /* synthetic */ int f313931h;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(AbstractC4126q.a aVar, InterfaceC4149x interfaceC4149x, Function0<Unit> function0, int i14, int i15) {
            super(2);
            this.f313927d = aVar;
            this.f313928e = interfaceC4149x;
            this.f313929f = function0;
            this.f313930g = i14;
            this.f313931h = i15;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
            C77248c.m242496a(this.f313927d, this.f313928e, this.f313929f, interfaceC3048a, C53512x1.m167679a(this.f313930g | 1), this.f313931h);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:52:0x008d  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x0097  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x00f6  */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m242496a(@org.jetbrains.annotations.NotNull androidx.view.AbstractC4126q.a r7, androidx.view.InterfaceC4149x r8, @org.jetbrains.annotations.NotNull kotlin.jvm.functions.Function0<kotlin.Unit> r9, androidx.compose.runtime.InterfaceC3048a r10, int r11, int r12) {
        /*
            Method dump skipped, instructions count: 254
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: p662v4.C77248c.m242496a(androidx.lifecycle.q$a, androidx.lifecycle.x, kotlin.jvm.functions.Function0, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: b */
    public static final Function0<Unit> m242497b(InterfaceC53426d3<? extends Function0<Unit>> interfaceC53426d3) {
        return interfaceC53426d3.getValue();
    }
}
