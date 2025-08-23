package p688w0;

import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import androidx.view.AbstractC4088e0;
import androidx.view.InterfaceC4106k0;
import androidx.view.InterfaceC4149x;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.C53423d0;
import kotlin.C53513x2;
import kotlin.C90423g0;
import kotlin.InterfaceC53418c0;
import kotlin.InterfaceC53426d3;
import kotlin.InterfaceC53449i1;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import p662v4.C77249d;
import p688w0.C78648b;

/* compiled from: LiveDataAdapter.kt */
@Metadata(m122959d1 = {"\u0000\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\u001a'\u0010\u0003\u001a\n\u0012\u0006\u0012\u0004\u0018\u00018\u00000\u0002\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u0001H\u0007¢\u0006\u0004\b\u0003\u0010\u0004\u001a7\u0010\u0007\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002\"\u0004\b\u0000\u0010\u0005\"\b\b\u0001\u0010\u0000*\u00028\u0000*\b\u0012\u0004\u0012\u00028\u00010\u00012\u0006\u0010\u0006\u001a\u00028\u0000H\u0007¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, m122960d2 = {"T", "Landroidx/lifecycle/e0;", "Ln0/d3;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Landroidx/lifecycle/e0;Landroidx/compose/runtime/a;I)Ln0/d3;", "R", "initial", "b", "(Landroidx/lifecycle/e0;Ljava/lang/Object;Landroidx/compose/runtime/a;I)Ln0/d3;", "runtime-livedata_release"}, m122961k = 2, m122962mv = {1, 8, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: w0.b */
/* loaded from: classes.dex */
public final class C78648b {

    /* compiled from: LiveDataAdapter.kt */
    @Metadata(m122959d1 = {"\u0000\u0010\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u0003\"\u0004\b\u0000\u0010\u0000\"\b\b\u0001\u0010\u0001*\u00028\u0000*\u00020\u0002H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m122960d2 = {"R", "T", "Ln0/d0;", "Ln0/c0;", "g", "(Ln0/d0;)Ln0/c0;"}, m122961k = 3, m122962mv = {1, 8, 0})
    @SourceDebugExtension
    /* renamed from: w0.b$a */
    public static final class a extends Lambda implements Function1<C53423d0, InterfaceC53418c0> {

        /* renamed from: d */
        public final /* synthetic */ AbstractC4088e0<T> f322276d;

        /* renamed from: e */
        public final /* synthetic */ InterfaceC4149x f322277e;

        /* renamed from: f */
        public final /* synthetic */ InterfaceC53449i1<R> f322278f;

        /* compiled from: Effects.kt */
        @Metadata(m122959d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, m122960d2 = {"w0/b$a$a", "Ln0/c0;", "", "dispose", "()V", "runtime_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
        @SourceDebugExtension
        /* renamed from: w0.b$a$a, reason: collision with other inner class name */
        public static final class C90266a implements InterfaceC53418c0 {

            /* renamed from: a */
            public final /* synthetic */ AbstractC4088e0 f322279a;

            /* renamed from: b */
            public final /* synthetic */ InterfaceC4106k0 f322280b;

            public C90266a(AbstractC4088e0 abstractC4088e0, InterfaceC4106k0 interfaceC4106k0) {
                this.f322279a = abstractC4088e0;
                this.f322280b = interfaceC4106k0;
            }

            @Override // kotlin.InterfaceC53418c0
            public void dispose() {
                this.f322279a.mo18674o(this.f322280b);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(AbstractC4088e0<T> abstractC4088e0, InterfaceC4149x interfaceC4149x, InterfaceC53449i1<R> interfaceC53449i1) {
            super(1);
            this.f322276d = abstractC4088e0;
            this.f322277e = interfaceC4149x;
            this.f322278f = interfaceC53449i1;
        }

        /* renamed from: h */
        public static final void m246995h(InterfaceC53449i1 interfaceC53449i1, Object obj) {
            interfaceC53449i1.setValue(obj);
        }

        @Override // kotlin.jvm.functions.Function1
        @NotNull
        /* renamed from: g, reason: merged with bridge method [inline-methods] */
        public final InterfaceC53418c0 invoke(@NotNull C53423d0 c53423d0) {
            final InterfaceC53449i1<R> interfaceC53449i1 = this.f322278f;
            InterfaceC4106k0 interfaceC4106k0 = new InterfaceC4106k0() { // from class: w0.a
                @Override // androidx.view.InterfaceC4106k0
                public final void onChanged(Object obj) {
                    C78648b.a.m246995h(interfaceC53449i1, obj);
                }
            };
            this.f322276d.m18669j(this.f322277e, interfaceC4106k0);
            return new C90266a(this.f322276d, interfaceC4106k0);
        }
    }

    @NotNull
    /* renamed from: a */
    public static final <T> InterfaceC53426d3<T> m246992a(@NotNull AbstractC4088e0<T> abstractC4088e0, InterfaceC3048a interfaceC3048a, int i14) {
        if (C3049b.m12463J()) {
            C3049b.m12472S(-2027206144, i14, -1, "androidx.compose.runtime.livedata.observeAsState (LiveDataAdapter.kt:40)");
        }
        InterfaceC53426d3<T> interfaceC53426d3M246993b = m246993b(abstractC4088e0, abstractC4088e0.m18665f(), interfaceC3048a, i14 & 14);
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        return interfaceC53426d3M246993b;
    }

    @NotNull
    /* renamed from: b */
    public static final <R, T extends R> InterfaceC53426d3<R> m246993b(@NotNull AbstractC4088e0<T> abstractC4088e0, R r14, InterfaceC3048a interfaceC3048a, int i14) {
        if (C3049b.m12463J()) {
            C3049b.m12472S(411178300, i14, -1, "androidx.compose.runtime.livedata.observeAsState (LiveDataAdapter.kt:57)");
        }
        InterfaceC4149x interfaceC4149x = (InterfaceC4149x) interfaceC3048a.mo12231e(C77249d.m242502a());
        Object objMo12199O = interfaceC3048a.mo12199O();
        InterfaceC3048a.Companion companion = InterfaceC3048a.INSTANCE;
        if (objMo12199O == companion.m12453a()) {
            if (abstractC4088e0.m18668i()) {
                r14 = abstractC4088e0.m18665f();
            }
            objMo12199O = C53513x2.m167685f(r14, null, 2, null);
            interfaceC3048a.mo12187I(objMo12199O);
        }
        InterfaceC53449i1 interfaceC53449i1 = (InterfaceC53449i1) objMo12199O;
        boolean zMo12203Q = interfaceC3048a.mo12203Q(abstractC4088e0) | interfaceC3048a.mo12203Q(interfaceC4149x);
        Object objMo12199O2 = interfaceC3048a.mo12199O();
        if (zMo12203Q || objMo12199O2 == companion.m12453a()) {
            objMo12199O2 = new a(abstractC4088e0, interfaceC4149x, interfaceC53449i1);
            interfaceC3048a.mo12187I(objMo12199O2);
        }
        C90423g0.m167422b(abstractC4088e0, interfaceC4149x, (Function1) objMo12199O2, interfaceC3048a, i14 & 14);
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        return interfaceC53449i1;
    }
}
