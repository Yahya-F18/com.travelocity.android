package jk3;

import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.List;
import java.util.Map;
import kotlin.C53423d0;
import kotlin.C90423g0;
import kotlin.InterfaceC53418c0;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import p163d.C21019c;
import p163d.C21024h;
import p255g.C28656k;

/* compiled from: MutableMultiplePermissionsState.kt */
@Metadata(m122959d1 = {"\u0000,\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010$\n\u0002\u0010\u000b\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a?\u0010\t\u001a\u00020\b2\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u00002 \b\u0002\u0010\u0007\u001a\u001a\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00050\u0004\u0012\u0004\u0012\u00020\u00060\u0003H\u0001¢\u0006\u0004\b\t\u0010\n\u001a#\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\u00002\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u0000H\u0003¢\u0006\u0004\b\f\u0010\r¨\u0006\u000e"}, m122960d2 = {"", "", "permissions", "Lkotlin/Function1;", "", "", "", "onPermissionsResult", "Ljk3/a;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ljava/util/List;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;II)Ljk3/a;", "Ljk3/e;", "b", "(Ljava/util/List;Landroidx/compose/runtime/a;I)Ljava/util/List;", "permissions_release"}, m122961k = 2, m122962mv = {1, 9, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: jk3.d */
/* loaded from: classes10.dex */
public final class C37041d {

    /* compiled from: MutableMultiplePermissionsState.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: jk3.d$a */
    public static final class a extends Lambda implements Function1<Map<String, ? extends Boolean>, Unit> {

        /* renamed from: d */
        public static final a f142109d = new a();

        public a() {
            super(1);
        }

        /* renamed from: a */
        public final void m110662a(@NotNull Map<String, Boolean> it) {
            Intrinsics.checkNotNullParameter(it, "it");
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(Map<String, ? extends Boolean> map) {
            m110662a(map);
            return Unit.f159932a;
        }
    }

    /* compiled from: MutableMultiplePermissionsState.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Ln0/d0;", "Ln0/c0;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ln0/d0;)Ln0/c0;"}, m122961k = 3, m122962mv = {1, 9, 0})
    @SourceDebugExtension
    /* renamed from: jk3.d$b */
    public static final class b extends Lambda implements Function1<C53423d0, InterfaceC53418c0> {

        /* renamed from: d */
        public final /* synthetic */ C37040c f142110d;

        /* renamed from: e */
        public final /* synthetic */ C21024h<String[], Map<String, Boolean>> f142111e;

        /* compiled from: Effects.kt */
        @Metadata(m122959d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, m122960d2 = {"jk3/d$b$a", "Ln0/c0;", "", "dispose", "()V", "runtime_release"}, m122961k = 1, m122962mv = {1, 9, 0}, m122964xi = 48)
        @SourceDebugExtension
        /* renamed from: jk3.d$b$a */
        public static final class a implements InterfaceC53418c0 {

            /* renamed from: a */
            public final /* synthetic */ C37040c f142112a;

            public a(C37040c c37040c) {
                this.f142112a = c37040c;
            }

            @Override // kotlin.InterfaceC53418c0
            public void dispose() {
                this.f142112a.m110658d(null);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(C37040c c37040c, C21024h<String[], Map<String, Boolean>> c21024h) {
            super(1);
            this.f142110d = c37040c;
            this.f142111e = c21024h;
        }

        @Override // kotlin.jvm.functions.Function1
        @NotNull
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final InterfaceC53418c0 invoke(@NotNull C53423d0 DisposableEffect) {
            Intrinsics.checkNotNullParameter(DisposableEffect, "$this$DisposableEffect");
            this.f142110d.m110658d(this.f142111e);
            return new a(this.f142110d);
        }
    }

    /* compiled from: MutableMultiplePermissionsState.kt */
    @Metadata(m122959d1 = {"\u0000\u001a\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0010\u000b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0006\u001a\u00020\u00052\u0017\u0010\u0004\u001a\u0013\u0012\u0004\u0012\u00020\u0001\u0012\t\u0012\u00070\u0002¢\u0006\u0002\b\u00030\u0000H\n¢\u0006\u0004\b\u0006\u0010\u0007"}, m122960d2 = {"", "", "", "Lkotlin/jvm/JvmSuppressWildcards;", "permissionsResult", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ljava/util/Map;)V"}, m122961k = 3, m122962mv = {1, 9, 0})
    /* renamed from: jk3.d$c */
    public static final class c extends Lambda implements Function1<Map<String, Boolean>, Unit> {

        /* renamed from: d */
        public final /* synthetic */ C37040c f142113d;

        /* renamed from: e */
        public final /* synthetic */ Function1<Map<String, Boolean>, Unit> f142114e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public c(C37040c c37040c, Function1<? super Map<String, Boolean>, Unit> function1) {
            super(1);
            this.f142113d = c37040c;
            this.f142114e = function1;
        }

        /* renamed from: a */
        public final void m110664a(@NotNull Map<String, Boolean> permissionsResult) {
            Intrinsics.checkNotNullParameter(permissionsResult, "permissionsResult");
            this.f142113d.m110659e(permissionsResult);
            this.f142114e.invoke(permissionsResult);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(Map<String, Boolean> map) {
            m110664a(map);
            return Unit.f159932a;
        }
    }

    /* compiled from: MutableMultiplePermissionsState.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Ln0/d0;", "Ln0/c0;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ln0/d0;)Ln0/c0;"}, m122961k = 3, m122962mv = {1, 9, 0})
    @SourceDebugExtension
    /* renamed from: jk3.d$d */
    public static final class d extends Lambda implements Function1<C53423d0, InterfaceC53418c0> {

        /* renamed from: d */
        public final /* synthetic */ C37042e f142115d;

        /* renamed from: e */
        public final /* synthetic */ C21024h<String, Boolean> f142116e;

        /* compiled from: Effects.kt */
        @Metadata(m122959d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, m122960d2 = {"jk3/d$d$a", "Ln0/c0;", "", "dispose", "()V", "runtime_release"}, m122961k = 1, m122962mv = {1, 9, 0}, m122964xi = 48)
        @SourceDebugExtension
        /* renamed from: jk3.d$d$a */
        public static final class a implements InterfaceC53418c0 {

            /* renamed from: a */
            public final /* synthetic */ C37042e f142117a;

            public a(C37042e c37042e) {
                this.f142117a = c37042e;
            }

            @Override // kotlin.InterfaceC53418c0
            public void dispose() {
                this.f142117a.m110671e(null);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(C37042e c37042e, C21024h<String, Boolean> c21024h) {
            super(1);
            this.f142115d = c37042e;
            this.f142116e = c21024h;
        }

        @Override // kotlin.jvm.functions.Function1
        @NotNull
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final InterfaceC53418c0 invoke(@NotNull C53423d0 DisposableEffect) {
            Intrinsics.checkNotNullParameter(DisposableEffect, "$this$DisposableEffect");
            this.f142115d.m110671e(this.f142116e);
            return new a(this.f142115d);
        }
    }

    /* compiled from: MutableMultiplePermissionsState.kt */
    @Metadata(m122959d1 = {"\u0000\u000e\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m122960d2 = {"", "it", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Z)V"}, m122961k = 3, m122962mv = {1, 9, 0})
    /* renamed from: jk3.d$e */
    public static final class e extends Lambda implements Function1<Boolean, Unit> {

        /* renamed from: d */
        public final /* synthetic */ C37042e f142118d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public e(C37042e c37042e) {
            super(1);
            this.f142118d = c37042e;
        }

        /* renamed from: a */
        public final void m110666a(boolean z14) {
            this.f142118d.m110670d();
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(Boolean bool) {
            m110666a(bool.booleanValue());
            return Unit.f159932a;
        }
    }

    @NotNull
    /* renamed from: a */
    public static final InterfaceC37038a m110660a(@NotNull List<String> permissions, Function1<? super Map<String, Boolean>, Unit> function1, InterfaceC3048a interfaceC3048a, int i14, int i15) {
        Intrinsics.checkNotNullParameter(permissions, "permissions");
        interfaceC3048a.mo12197N(-2044770427);
        if ((i15 & 2) != 0) {
            function1 = a.f142109d;
        }
        if (C3049b.m12463J()) {
            C3049b.m12472S(-2044770427, i14, -1, "com.google.accompanist.permissions.rememberMutableMultiplePermissionsState (MutableMultiplePermissionsState.kt:45)");
        }
        List<C37042e> listM110661b = m110661b(permissions, interfaceC3048a, 8);
        C37047j.m110681b(listM110661b, null, interfaceC3048a, 8, 2);
        interfaceC3048a.mo12197N(1157296644);
        boolean zMo12268t = interfaceC3048a.mo12268t(permissions);
        Object objMo12199O = interfaceC3048a.mo12199O();
        if (zMo12268t || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
            objMo12199O = new C37040c(listM110661b);
            interfaceC3048a.mo12187I(objMo12199O);
        }
        interfaceC3048a.mo12221Z();
        C37040c c37040c = (C37040c) objMo12199O;
        C28656k c28656k = new C28656k();
        interfaceC3048a.mo12197N(511388516);
        boolean zMo12268t2 = interfaceC3048a.mo12268t(c37040c) | interfaceC3048a.mo12268t(function1);
        Object objMo12199O2 = interfaceC3048a.mo12199O();
        if (zMo12268t2 || objMo12199O2 == InterfaceC3048a.INSTANCE.m12453a()) {
            objMo12199O2 = new c(c37040c, function1);
            interfaceC3048a.mo12187I(objMo12199O2);
        }
        interfaceC3048a.mo12221Z();
        C21024h c21024hM61603a = C21019c.m61603a(c28656k, (Function1) objMo12199O2, interfaceC3048a, 8);
        C90423g0.m167422b(c37040c, c21024hM61603a, new b(c37040c, c21024hM61603a), interfaceC3048a, C21024h.f72527c << 3);
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12221Z();
        return c37040c;
    }

    /* JADX WARN: Removed duplicated region for block: B:9:0x0038  */
    /* renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.util.List<jk3.C37042e> m110661b(java.util.List<java.lang.String> r5, androidx.compose.runtime.InterfaceC3048a r6, int r7) {
        /*
            r0 = 992349447(0x3b260d07, float:0.0025337355)
            r6.mo12197N(r0)
            boolean r1 = androidx.compose.runtime.C3049b.m12463J()
            if (r1 == 0) goto L12
            r1 = -1
            java.lang.String r2 = "com.google.accompanist.permissions.rememberMutablePermissionsState (MutableMultiplePermissionsState.kt:76)"
            androidx.compose.runtime.C3049b.m12472S(r0, r7, r1, r2)
        L12:
            n0.u1 r7 = androidx.compose.p019ui.platform.AndroidCompositionLocals_androidKt.m14820g()
            java.lang.Object r7 = r6.mo12231e(r7)
            android.content.Context r7 = (android.content.Context) r7
            android.app.Activity r0 = jk3.C37047j.m110683d(r7)
            r1 = 1157296644(0x44faf204, float:2007.563)
            r6.mo12197N(r1)
            boolean r2 = r6.mo12268t(r5)
            java.lang.Object r3 = r6.mo12199O()
            if (r2 != 0) goto L38
            androidx.compose.runtime.a$a r2 = androidx.compose.runtime.InterfaceC3048a.INSTANCE
            java.lang.Object r2 = r2.m12453a()
            if (r3 != r2) goto L61
        L38:
            java.lang.Iterable r5 = (java.lang.Iterable) r5
            java.util.ArrayList r3 = new java.util.ArrayList
            r2 = 10
            int r2 = kotlin.collections.C41064g.m123540y(r5, r2)
            r3.<init>(r2)
            java.util.Iterator r5 = r5.iterator()
        L49:
            boolean r2 = r5.hasNext()
            if (r2 == 0) goto L5e
            java.lang.Object r2 = r5.next()
            java.lang.String r2 = (java.lang.String) r2
            jk3.e r4 = new jk3.e
            r4.<init>(r2, r7, r0)
            r3.add(r4)
            goto L49
        L5e:
            r6.mo12187I(r3)
        L61:
            r6.mo12221Z()
            java.util.List r3 = (java.util.List) r3
            java.util.Iterator r5 = r3.iterator()
        L6a:
            boolean r7 = r5.hasNext()
            if (r7 == 0) goto Lbb
            java.lang.Object r7 = r5.next()
            jk3.e r7 = (jk3.C37042e) r7
            r0 = -1458104076(0xffffffffa91718f4, float:-3.355038E-14)
            java.lang.String r2 = r7.getPermission()
            r6.mo12209T(r0, r2)
            g.l r0 = new g.l
            r0.<init>()
            r6.mo12197N(r1)
            boolean r2 = r6.mo12268t(r7)
            java.lang.Object r4 = r6.mo12199O()
            if (r2 != 0) goto L9a
            androidx.compose.runtime.a$a r2 = androidx.compose.runtime.InterfaceC3048a.INSTANCE
            java.lang.Object r2 = r2.m12453a()
            if (r4 != r2) goto La2
        L9a:
            jk3.d$e r4 = new jk3.d$e
            r4.<init>(r7)
            r6.mo12187I(r4)
        La2:
            r6.mo12221Z()
            kotlin.jvm.functions.Function1 r4 = (kotlin.jvm.functions.Function1) r4
            r2 = 8
            d.h r0 = p163d.C21019c.m61603a(r0, r4, r6, r2)
            jk3.d$d r2 = new jk3.d$d
            r2.<init>(r7, r0)
            int r7 = p163d.C21024h.f72527c
            kotlin.C90423g0.m167423c(r0, r2, r6, r7)
            r6.mo12219Y()
            goto L6a
        Lbb:
            boolean r5 = androidx.compose.runtime.C3049b.m12463J()
            if (r5 == 0) goto Lc4
            androidx.compose.runtime.C3049b.m12471R()
        Lc4:
            r6.mo12221Z()
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: jk3.C37041d.m110661b(java.util.List, androidx.compose.runtime.a, int):java.util.List");
    }
}
