package p163d;

import androidx.compose.runtime.InterfaceC3048a;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.UUID;
import kotlin.C53423d0;
import kotlin.C53493s2;
import kotlin.C90423g0;
import kotlin.InterfaceC53418c0;
import kotlin.InterfaceC53426d3;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import p163d.C21019c;
import p224f.AbstractC26145c;
import p224f.InterfaceC26143a;
import p224f.InterfaceC26146d;
import p255g.AbstractC28646a;
import p723x0.C81225c;

/* compiled from: ActivityResultRegistry.kt */
@Metadata(m122959d1 = {"\u0000\u001c\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u001aO\u0010\b\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u0007\"\u0004\b\u0000\u0010\u0000\"\u0004\b\u0001\u0010\u00012\u0012\u0010\u0003\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u00022\u0012\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00028\u0001\u0012\u0004\u0012\u00020\u00050\u0004H\u0007¢\u0006\u0004\b\b\u0010\t¨\u0006\n"}, m122960d2 = {"I", "O", "Lg/a;", "contract", "Lkotlin/Function1;", "", "onResult", "Ld/h;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lg/a;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;I)Ld/h;", "activity-compose_release"}, m122961k = 2, m122962mv = {1, 8, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: d.c */
/* loaded from: classes.dex */
public final class C21019c {

    /* compiled from: ActivityResultRegistry.kt */
    @Metadata(m122959d1 = {"\u0000\u0010\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u0003\"\u0004\b\u0000\u0010\u0000\"\u0004\b\u0001\u0010\u0001*\u00020\u0002H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m122960d2 = {"I", "O", "Ln0/d0;", "Ln0/c0;", "g", "(Ln0/d0;)Ln0/c0;"}, m122961k = 3, m122962mv = {1, 8, 0})
    @SourceDebugExtension
    /* renamed from: d.c$a */
    public static final class a extends Lambda implements Function1<C53423d0, InterfaceC53418c0> {

        /* renamed from: d */
        public final /* synthetic */ C21017a<I> f72502d;

        /* renamed from: e */
        public final /* synthetic */ AbstractC26145c f72503e;

        /* renamed from: f */
        public final /* synthetic */ String f72504f;

        /* renamed from: g */
        public final /* synthetic */ AbstractC28646a<I, O> f72505g;

        /* renamed from: h */
        public final /* synthetic */ InterfaceC53426d3<Function1<O, Unit>> f72506h;

        /* compiled from: Effects.kt */
        @Metadata(m122959d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, m122960d2 = {"d/c$a$a", "Ln0/c0;", "", "dispose", "()V", "runtime_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
        @SourceDebugExtension
        /* renamed from: d.c$a$a, reason: collision with other inner class name */
        public static final class C89621a implements InterfaceC53418c0 {

            /* renamed from: a */
            public final /* synthetic */ C21017a f72507a;

            public C89621a(C21017a c21017a) {
                this.f72507a = c21017a;
            }

            @Override // kotlin.InterfaceC53418c0
            public void dispose() {
                this.f72507a.m61602c();
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public a(C21017a<I> c21017a, AbstractC26145c abstractC26145c, String str, AbstractC28646a<I, O> abstractC28646a, InterfaceC53426d3<? extends Function1<? super O, Unit>> interfaceC53426d3) {
            super(1);
            this.f72502d = c21017a;
            this.f72503e = abstractC26145c;
            this.f72504f = str;
            this.f72505g = abstractC28646a;
            this.f72506h = interfaceC53426d3;
        }

        /* renamed from: h */
        public static final void m61605h(InterfaceC53426d3 interfaceC53426d3, Object obj) {
            ((Function1) interfaceC53426d3.getValue()).invoke(obj);
        }

        @Override // kotlin.jvm.functions.Function1
        @NotNull
        /* renamed from: g, reason: merged with bridge method [inline-methods] */
        public final InterfaceC53418c0 invoke(@NotNull C53423d0 c53423d0) {
            C21017a<I> c21017a = this.f72502d;
            AbstractC26145c abstractC26145c = this.f72503e;
            String str = this.f72504f;
            Object obj = this.f72505g;
            final InterfaceC53426d3<Function1<O, Unit>> interfaceC53426d3 = this.f72506h;
            c21017a.m61601b(abstractC26145c.m77492j(str, obj, new InterfaceC26143a() { // from class: d.b
                @Override // p224f.InterfaceC26143a
                /* renamed from: a */
                public final void mo18211a(Object obj2) {
                    C21019c.a.m61605h(interfaceC53426d3, obj2);
                }
            }));
            return new C89621a(this.f72502d);
        }
    }

    /* compiled from: ActivityResultRegistry.kt */
    @Metadata(m122959d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\u0010\u0000\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u0002\"\u0004\b\u0001\u0010\u0003H\n¢\u0006\u0002\b\u0004"}, m122960d2 = {"<anonymous>", "", "I", "O", "invoke"}, m122961k = 3, m122962mv = {1, 8, 0}, m122964xi = 48)
    /* renamed from: d.c$b */
    public static final class b extends Lambda implements Function0<String> {

        /* renamed from: d */
        public static final b f72508d = new b();

        public b() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        @NotNull
        public final String invoke() {
            return UUID.randomUUID().toString();
        }
    }

    @NotNull
    /* renamed from: a */
    public static final <I, O> C21024h<I, O> m61603a(@NotNull AbstractC28646a<I, O> abstractC28646a, @NotNull Function1<? super O, Unit> function1, InterfaceC3048a interfaceC3048a, int i14) {
        interfaceC3048a.mo12197N(-1408504823);
        InterfaceC53426d3 interfaceC53426d3M167631r = C53493s2.m167631r(abstractC28646a, interfaceC3048a, 8);
        InterfaceC53426d3 interfaceC53426d3M167631r2 = C53493s2.m167631r(function1, interfaceC3048a, (i14 >> 3) & 14);
        String str = (String) C81225c.m256795d(new Object[0], null, null, b.f72508d, interfaceC3048a, 3080, 6);
        InterfaceC26146d interfaceC26146dM61614a = C21022f.f72521a.m61614a(interfaceC3048a, 6);
        if (interfaceC26146dM61614a == null) {
            throw new IllegalStateException("No ActivityResultRegistryOwner was provided via LocalActivityResultRegistryOwner");
        }
        AbstractC26145c activityResultRegistry = interfaceC26146dM61614a.getActivityResultRegistry();
        interfaceC3048a.mo12197N(-3687241);
        Object objMo12199O = interfaceC3048a.mo12199O();
        InterfaceC3048a.Companion companion = InterfaceC3048a.INSTANCE;
        if (objMo12199O == companion.m12453a()) {
            objMo12199O = new C21017a();
            interfaceC3048a.mo12187I(objMo12199O);
        }
        interfaceC3048a.mo12221Z();
        C21017a c21017a = (C21017a) objMo12199O;
        interfaceC3048a.mo12197N(-3687241);
        Object objMo12199O2 = interfaceC3048a.mo12199O();
        if (objMo12199O2 == companion.m12453a()) {
            objMo12199O2 = new C21024h(c21017a, interfaceC53426d3M167631r);
            interfaceC3048a.mo12187I(objMo12199O2);
        }
        interfaceC3048a.mo12221Z();
        C21024h<I, O> c21024h = (C21024h) objMo12199O2;
        C90423g0.m167421a(activityResultRegistry, str, abstractC28646a, new a(c21017a, activityResultRegistry, str, abstractC28646a, interfaceC53426d3M167631r2), interfaceC3048a, 520);
        interfaceC3048a.mo12221Z();
        return c21024h;
    }
}
