package p338j7;

import androidx.compose.p019ui.window.AndroidDialog_androidKt;
import androidx.compose.runtime.InterfaceC3048a;
import androidx.view.AbstractC4126q;
import androidx.view.InterfaceC4139u;
import androidx.view.InterfaceC4149x;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.Collection;
import java.util.List;
import kotlin.C33744n;
import kotlin.C53423d0;
import kotlin.C53493s2;
import kotlin.C90423g0;
import kotlin.InterfaceC53418c0;
import kotlin.InterfaceC53426d3;
import kotlin.InterfaceC53450i2;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import org.jetbrains.annotations.NotNull;
import p338j7.C36203e;
import p338j7.C36205g;
import p658v0.C76975c;
import p723x0.C81229g;
import p723x0.InterfaceC81227e;
import p760y0.SnapshotStateList;

/* compiled from: DialogHost.kt */
@Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\u0010\u001e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u0017\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\u0007¢\u0006\u0004\b\u0003\u0010\u0004\u001a'\u0010\t\u001a\u00020\u0002*\b\u0012\u0004\u0012\u00020\u00060\u00052\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00060\u0007H\u0001¢\u0006\u0004\b\t\u0010\n\u001a#\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00060\u000b2\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00060\u0007H\u0001¢\u0006\u0004\b\f\u0010\r¨\u0006\u000e"}, m122960d2 = {"Lj7/g;", "dialogNavigator", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lj7/g;Landroidx/compose/runtime/a;I)V", "", "Li7/n;", "", "transitionsInProgress", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Ljava/util/List;Ljava/util/Collection;Landroidx/compose/runtime/a;I)V", "Ly0/v;", "d", "(Ljava/util/Collection;Landroidx/compose/runtime/a;I)Ly0/v;", "navigation-compose_release"}, m122961k = 2, m122962mv = {1, 6, 0}, m122964xi = 48)
/* renamed from: j7.e */
/* loaded from: classes12.dex */
public final class C36203e {

    /* compiled from: DialogHost.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 6, 0}, m122964xi = 48)
    /* renamed from: j7.e$a */
    public static final class a extends Lambda implements Function0<Unit> {

        /* renamed from: d */
        public final /* synthetic */ C36205g f138865d;

        /* renamed from: e */
        public final /* synthetic */ C33744n f138866e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(C36205g c36205g, C33744n c33744n) {
            super(0);
            this.f138865d = c36205g;
            this.f138866e = c33744n;
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f159932a;
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            this.f138865d.m108281m(this.f138866e);
        }
    }

    /* compiled from: DialogHost.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 6, 0}, m122964xi = 48)
    /* renamed from: j7.e$b */
    public static final class b extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ C33744n f138867d;

        /* renamed from: e */
        public final /* synthetic */ InterfaceC81227e f138868e;

        /* renamed from: f */
        public final /* synthetic */ C36205g f138869f;

        /* renamed from: g */
        public final /* synthetic */ C36205g.b f138870g;

        /* compiled from: DialogHost.kt */
        @Metadata(m122961k = 3, m122962mv = {1, 6, 0}, m122964xi = 48)
        /* renamed from: j7.e$b$a */
        public static final class a extends Lambda implements Function1<C53423d0, InterfaceC53418c0> {

            /* renamed from: d */
            public final /* synthetic */ C36205g f138871d;

            /* renamed from: e */
            public final /* synthetic */ C33744n f138872e;

            /* compiled from: Effects.kt */
            @Metadata(m122959d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, m122960d2 = {"j7/e$b$a$a", "Ln0/c0;", "", "dispose", "()V", "runtime_release"}, m122961k = 1, m122962mv = {1, 6, 0}, m122964xi = 48)
            /* renamed from: j7.e$b$a$a, reason: collision with other inner class name */
            public static final class C89831a implements InterfaceC53418c0 {

                /* renamed from: a */
                public final /* synthetic */ C36205g f138873a;

                /* renamed from: b */
                public final /* synthetic */ C33744n f138874b;

                public C89831a(C36205g c36205g, C33744n c33744n) {
                    this.f138873a = c36205g;
                    this.f138874b = c33744n;
                }

                @Override // kotlin.InterfaceC53418c0
                public void dispose() {
                    this.f138873a.m108283o(this.f138874b);
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(C36205g c36205g, C33744n c33744n) {
                super(1);
                this.f138871d = c36205g;
                this.f138872e = c33744n;
            }

            @Override // kotlin.jvm.functions.Function1
            @NotNull
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public final InterfaceC53418c0 invoke(@NotNull C53423d0 DisposableEffect) {
                Intrinsics.checkNotNullParameter(DisposableEffect, "$this$DisposableEffect");
                return new C89831a(this.f138871d, this.f138872e);
            }
        }

        /* compiled from: DialogHost.kt */
        @Metadata(m122961k = 3, m122962mv = {1, 6, 0}, m122964xi = 48)
        /* renamed from: j7.e$b$b, reason: collision with other inner class name */
        public static final class C89832b extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

            /* renamed from: d */
            public final /* synthetic */ C36205g.b f138875d;

            /* renamed from: e */
            public final /* synthetic */ C33744n f138876e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C89832b(C36205g.b bVar, C33744n c33744n) {
                super(2);
                this.f138875d = bVar;
                this.f138876e = c33744n;
            }

            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
                invoke(interfaceC3048a, num.intValue());
                return Unit.f159932a;
            }

            public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
                if ((i14 & 11) == 2 && interfaceC3048a.mo12229d()) {
                    interfaceC3048a.mo12256p();
                } else {
                    this.f138875d.m108284K().invoke(this.f138876e, interfaceC3048a, 8);
                }
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(C33744n c33744n, InterfaceC81227e interfaceC81227e, C36205g c36205g, C36205g.b bVar) {
            super(2);
            this.f138867d = c33744n;
            this.f138868e = interfaceC81227e;
            this.f138869f = c36205g;
            this.f138870g = bVar;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
            if ((i14 & 11) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            C33744n c33744n = this.f138867d;
            C90423g0.m167423c(c33744n, new a(this.f138869f, c33744n), interfaceC3048a, 8);
            C33744n c33744n2 = this.f138867d;
            C36206h.m108286a(c33744n2, this.f138868e, C76975c.m241305b(interfaceC3048a, -497631156, true, new C89832b(this.f138870g, c33744n2)), interfaceC3048a, 456);
        }
    }

    /* compiled from: DialogHost.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 6, 0}, m122964xi = 48)
    /* renamed from: j7.e$c */
    public static final class c extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ C36205g f138877d;

        /* renamed from: e */
        public final /* synthetic */ int f138878e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(C36205g c36205g, int i14) {
            super(2);
            this.f138877d = c36205g;
            this.f138878e = i14;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
            C36203e.m108272a(this.f138877d, interfaceC3048a, this.f138878e | 1);
        }
    }

    /* compiled from: DialogHost.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 6, 0}, m122964xi = 48)
    /* renamed from: j7.e$d */
    public static final class d extends Lambda implements Function1<C53423d0, InterfaceC53418c0> {

        /* renamed from: d */
        public final /* synthetic */ C33744n f138879d;

        /* renamed from: e */
        public final /* synthetic */ List<C33744n> f138880e;

        /* compiled from: Effects.kt */
        @Metadata(m122959d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, m122960d2 = {"j7/e$d$a", "Ln0/c0;", "", "dispose", "()V", "runtime_release"}, m122961k = 1, m122962mv = {1, 6, 0}, m122964xi = 48)
        /* renamed from: j7.e$d$a */
        public static final class a implements InterfaceC53418c0 {

            /* renamed from: a */
            public final /* synthetic */ C33744n f138881a;

            /* renamed from: b */
            public final /* synthetic */ InterfaceC4139u f138882b;

            public a(C33744n c33744n, InterfaceC4139u interfaceC4139u) {
                this.f138881a = c33744n;
                this.f138882b = interfaceC4139u;
            }

            @Override // kotlin.InterfaceC53418c0
            public void dispose() {
                this.f138881a.getLifecycle().mo18746d(this.f138882b);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(C33744n c33744n, List<C33744n> list) {
            super(1);
            this.f138879d = c33744n;
            this.f138880e = list;
        }

        /* renamed from: h */
        public static final void m108278h(List this_PopulateVisibleList, C33744n entry, InterfaceC4149x interfaceC4149x, AbstractC4126q.a event) {
            Intrinsics.checkNotNullParameter(this_PopulateVisibleList, "$this_PopulateVisibleList");
            Intrinsics.checkNotNullParameter(entry, "$entry");
            Intrinsics.checkNotNullParameter(interfaceC4149x, "<anonymous parameter 0>");
            Intrinsics.checkNotNullParameter(event, "event");
            if (event == AbstractC4126q.a.ON_START && !this_PopulateVisibleList.contains(entry)) {
                this_PopulateVisibleList.add(entry);
            }
            if (event == AbstractC4126q.a.ON_STOP) {
                this_PopulateVisibleList.remove(entry);
            }
        }

        @Override // kotlin.jvm.functions.Function1
        @NotNull
        /* renamed from: g, reason: merged with bridge method [inline-methods] */
        public final InterfaceC53418c0 invoke(@NotNull C53423d0 DisposableEffect) {
            Intrinsics.checkNotNullParameter(DisposableEffect, "$this$DisposableEffect");
            final List<C33744n> list = this.f138880e;
            final C33744n c33744n = this.f138879d;
            InterfaceC4139u interfaceC4139u = new InterfaceC4139u() { // from class: j7.f
                @Override // androidx.view.InterfaceC4139u
                public final void onStateChanged(InterfaceC4149x interfaceC4149x, AbstractC4126q.a aVar) {
                    C36203e.d.m108278h(list, c33744n, interfaceC4149x, aVar);
                }
            };
            this.f138879d.getLifecycle().mo18743a(interfaceC4139u);
            return new a(this.f138879d, interfaceC4139u);
        }
    }

    /* compiled from: DialogHost.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 6, 0}, m122964xi = 48)
    /* renamed from: j7.e$e */
    public static final class e extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ List<C33744n> f138883d;

        /* renamed from: e */
        public final /* synthetic */ Collection<C33744n> f138884e;

        /* renamed from: f */
        public final /* synthetic */ int f138885f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public e(List<C33744n> list, Collection<C33744n> collection, int i14) {
            super(2);
            this.f138883d = list;
            this.f138884e = collection;
            this.f138885f = i14;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
            C36203e.m108274c(this.f138883d, this.f138884e, interfaceC3048a, this.f138885f | 1);
        }
    }

    /* renamed from: a */
    public static final void m108272a(@NotNull C36205g dialogNavigator, InterfaceC3048a interfaceC3048a, int i14) {
        Intrinsics.checkNotNullParameter(dialogNavigator, "dialogNavigator");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(294589392);
        if ((((i14 & 14) == 0 ? (interfaceC3048aMo12172C.mo12268t(dialogNavigator) ? 4 : 2) | i14 : i14) & 11) == 2 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            InterfaceC81227e interfaceC81227eM256820a = C81229g.m256820a(interfaceC3048aMo12172C, 0);
            InterfaceC53426d3 interfaceC53426d3M167615b = C53493s2.m167615b(dialogNavigator.m108282n(), null, interfaceC3048aMo12172C, 8, 1);
            SnapshotStateList<C33744n> snapshotStateListM108275d = m108275d(m108273b(interfaceC53426d3M167615b), interfaceC3048aMo12172C, 8);
            m108274c(snapshotStateListM108275d, m108273b(interfaceC53426d3M167615b), interfaceC3048aMo12172C, 64);
            for (C33744n c33744n : snapshotStateListM108275d) {
                C36205g.b bVar = (C36205g.b) c33744n.getDestination();
                AndroidDialog_androidKt.m15483a(new a(dialogNavigator, c33744n), bVar.getDialogProperties(), C76975c.m241305b(interfaceC3048aMo12172C, 1129586364, true, new b(c33744n, interfaceC81227eM256820a, dialogNavigator, bVar)), interfaceC3048aMo12172C, 384, 0);
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F == null) {
            return;
        }
        interfaceC53450i2Mo12181F.mo12535a(new c(dialogNavigator, i14));
    }

    /* renamed from: b */
    public static final List<C33744n> m108273b(InterfaceC53426d3<? extends List<C33744n>> interfaceC53426d3) {
        return interfaceC53426d3.getValue();
    }

    /* renamed from: c */
    public static final void m108274c(@NotNull List<C33744n> list, @NotNull Collection<C33744n> transitionsInProgress, InterfaceC3048a interfaceC3048a, int i14) {
        Intrinsics.checkNotNullParameter(list, "<this>");
        Intrinsics.checkNotNullParameter(transitionsInProgress, "transitionsInProgress");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(1537894851);
        for (C33744n c33744n : transitionsInProgress) {
            C90423g0.m167423c(c33744n.getLifecycle(), new d(c33744n, list), interfaceC3048aMo12172C, 8);
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F == null) {
            return;
        }
        interfaceC53450i2Mo12181F.mo12535a(new e(list, transitionsInProgress, i14));
    }

    /* JADX WARN: Removed duplicated region for block: B:6:0x0023  */
    @org.jetbrains.annotations.NotNull
    /* renamed from: d */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final p760y0.SnapshotStateList<kotlin.C33744n> m108275d(@org.jetbrains.annotations.NotNull java.util.Collection<kotlin.C33744n> r4, androidx.compose.runtime.InterfaceC3048a r5, int r6) {
        /*
            java.lang.String r6 = "transitionsInProgress"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r4, r6)
            r6 = 467378629(0x1bdba1c5, float:3.6335052E-22)
            r5.mo12197N(r6)
            r6 = -3686930(0xffffffffffc7bdee, float:NaN)
            r5.mo12197N(r6)
            boolean r6 = r5.mo12268t(r4)
            java.lang.Object r0 = r5.mo12199O()
            if (r6 != 0) goto L23
            androidx.compose.runtime.a$a r6 = androidx.compose.runtime.InterfaceC3048a.INSTANCE
            java.lang.Object r6 = r6.m12453a()
            if (r0 != r6) goto L59
        L23:
            y0.v r0 = kotlin.C53493s2.m167619f()
            java.lang.Iterable r4 = (java.lang.Iterable) r4
            java.util.ArrayList r6 = new java.util.ArrayList
            r6.<init>()
            java.util.Iterator r4 = r4.iterator()
        L32:
            boolean r1 = r4.hasNext()
            if (r1 == 0) goto L53
            java.lang.Object r1 = r4.next()
            r2 = r1
            i7.n r2 = (kotlin.C33744n) r2
            androidx.lifecycle.q r2 = r2.getLifecycle()
            androidx.lifecycle.q$b r2 = r2.getState()
            androidx.lifecycle.q$b r3 = androidx.view.AbstractC4126q.b.STARTED
            boolean r2 = r2.m18755b(r3)
            if (r2 == 0) goto L32
            r6.add(r1)
            goto L32
        L53:
            r0.addAll(r6)
            r5.mo12187I(r0)
        L59:
            r5.mo12221Z()
            y0.v r0 = (p760y0.SnapshotStateList) r0
            r5.mo12221Z()
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: p338j7.C36203e.m108275d(java.util.Collection, androidx.compose.runtime.a, int):y0.v");
    }
}
