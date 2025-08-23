package jk3;

import android.content.Context;
import androidx.compose.p019ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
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
import p255g.C28657l;

/* compiled from: MutablePermissionState.kt */
@Metadata(m122959d1 = {"\u0000\u001c\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a-\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0001\u001a\u00020\u00002\u0014\b\u0002\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u0002H\u0001¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, m122960d2 = {"", "permission", "Lkotlin/Function1;", "", "", "onPermissionResult", "Ljk3/e;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ljava/lang/String;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;II)Ljk3/e;", "permissions_release"}, m122961k = 2, m122962mv = {1, 9, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: jk3.f */
/* loaded from: classes10.dex */
public final class C37043f {

    /* compiled from: MutablePermissionState.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Ln0/d0;", "Ln0/c0;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ln0/d0;)Ln0/c0;"}, m122961k = 3, m122962mv = {1, 9, 0})
    @SourceDebugExtension
    /* renamed from: jk3.f$b */
    public static final class b extends Lambda implements Function1<C53423d0, InterfaceC53418c0> {

        /* renamed from: d */
        public final /* synthetic */ C37042e f142125d;

        /* renamed from: e */
        public final /* synthetic */ C21024h<String, Boolean> f142126e;

        /* compiled from: Effects.kt */
        @Metadata(m122959d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, m122960d2 = {"jk3/f$b$a", "Ln0/c0;", "", "dispose", "()V", "runtime_release"}, m122961k = 1, m122962mv = {1, 9, 0}, m122964xi = 48)
        @SourceDebugExtension
        /* renamed from: jk3.f$b$a */
        public static final class a implements InterfaceC53418c0 {

            /* renamed from: a */
            public final /* synthetic */ C37042e f142127a;

            public a(C37042e c37042e) {
                this.f142127a = c37042e;
            }

            @Override // kotlin.InterfaceC53418c0
            public void dispose() {
                this.f142127a.m110671e(null);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(C37042e c37042e, C21024h<String, Boolean> c21024h) {
            super(1);
            this.f142125d = c37042e;
            this.f142126e = c21024h;
        }

        @Override // kotlin.jvm.functions.Function1
        @NotNull
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final InterfaceC53418c0 invoke(@NotNull C53423d0 DisposableEffect) {
            Intrinsics.checkNotNullParameter(DisposableEffect, "$this$DisposableEffect");
            this.f142125d.m110671e(this.f142126e);
            return new a(this.f142125d);
        }
    }

    /* compiled from: MutablePermissionState.kt */
    @Metadata(m122959d1 = {"\u0000\u000e\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m122960d2 = {"", "it", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Z)V"}, m122961k = 3, m122962mv = {1, 9, 0})
    /* renamed from: jk3.f$c */
    public static final class c extends Lambda implements Function1<Boolean, Unit> {

        /* renamed from: d */
        public final /* synthetic */ C37042e f142128d;

        /* renamed from: e */
        public final /* synthetic */ Function1<Boolean, Unit> f142129e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public c(C37042e c37042e, Function1<? super Boolean, Unit> function1) {
            super(1);
            this.f142128d = c37042e;
            this.f142129e = function1;
        }

        /* renamed from: a */
        public final void m110676a(boolean z14) {
            this.f142128d.m110670d();
            this.f142129e.invoke(Boolean.valueOf(z14));
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(Boolean bool) {
            m110676a(bool.booleanValue());
            return Unit.f159932a;
        }
    }

    @NotNull
    /* renamed from: a */
    public static final C37042e m110673a(@NotNull String permission, Function1<? super Boolean, Unit> function1, InterfaceC3048a interfaceC3048a, int i14, int i15) {
        Intrinsics.checkNotNullParameter(permission, "permission");
        interfaceC3048a.mo12197N(1424240517);
        if ((i15 & 2) != 0) {
            function1 = a.f142124d;
        }
        if (C3049b.m12463J()) {
            C3049b.m12472S(1424240517, i14, -1, "com.google.accompanist.permissions.rememberMutablePermissionState (MutablePermissionState.kt:47)");
        }
        Context context = (Context) interfaceC3048a.mo12231e(AndroidCompositionLocals_androidKt.m14820g());
        interfaceC3048a.mo12197N(1157296644);
        boolean zMo12268t = interfaceC3048a.mo12268t(permission);
        Object objMo12199O = interfaceC3048a.mo12199O();
        if (zMo12268t || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
            objMo12199O = new C37042e(permission, context, C37047j.m110683d(context));
            interfaceC3048a.mo12187I(objMo12199O);
        }
        interfaceC3048a.mo12221Z();
        C37042e c37042e = (C37042e) objMo12199O;
        C37047j.m110680a(c37042e, null, interfaceC3048a, 0, 2);
        C28657l c28657l = new C28657l();
        interfaceC3048a.mo12197N(511388516);
        boolean zMo12268t2 = interfaceC3048a.mo12268t(c37042e) | interfaceC3048a.mo12268t(function1);
        Object objMo12199O2 = interfaceC3048a.mo12199O();
        if (zMo12268t2 || objMo12199O2 == InterfaceC3048a.INSTANCE.m12453a()) {
            objMo12199O2 = new c(c37042e, function1);
            interfaceC3048a.mo12187I(objMo12199O2);
        }
        interfaceC3048a.mo12221Z();
        C21024h c21024hM61603a = C21019c.m61603a(c28657l, (Function1) objMo12199O2, interfaceC3048a, 8);
        C90423g0.m167422b(c37042e, c21024hM61603a, new b(c37042e, c21024hM61603a), interfaceC3048a, C21024h.f72527c << 3);
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12221Z();
        return c37042e;
    }

    /* compiled from: MutablePermissionState.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: jk3.f$a */
    public static final class a extends Lambda implements Function1<Boolean, Unit> {

        /* renamed from: d */
        public static final a f142124d = new a();

        public a() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(Boolean bool) {
            m110674a(bool.booleanValue());
            return Unit.f159932a;
        }

        /* renamed from: a */
        public final void m110674a(boolean z14) {
        }
    }
}
