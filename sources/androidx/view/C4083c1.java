package androidx.view;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Function;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.JvmName;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionAdapter;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Ref;
import org.jetbrains.annotations.NotNull;

/* compiled from: Transformations.kt */
@Metadata(m122959d1 = {"\u0000\u0014\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\u001aI\u0010\u0006\u001a\b\u0012\u0004\u0012\u00028\u00010\u0002\"\u0004\b\u0000\u0010\u0000\"\u0004\b\u0001\u0010\u0001*\b\u0012\u0004\u0012\u00028\u00000\u00022\u001c\u0010\u0005\u001a\u0018\u0012\t\u0012\u00078\u0000¢\u0006\u0002\b\u0004\u0012\t\u0012\u00078\u0001¢\u0006\u0002\b\u00040\u0003H\u0007¢\u0006\u0004\b\u0006\u0010\u0007\u001aQ\u0010\b\u001a\b\u0012\u0004\u0012\u00028\u00010\u0002\"\u0004\b\u0000\u0010\u0000\"\u0004\b\u0001\u0010\u0001*\b\u0012\u0004\u0012\u00028\u00000\u00022$\u0010\u0005\u001a \u0012\t\u0012\u00078\u0000¢\u0006\u0002\b\u0004\u0012\u0011\u0012\u000f\u0012\u0004\u0012\u00028\u0001\u0018\u00010\u0002¢\u0006\u0002\b\u00040\u0003H\u0007¢\u0006\u0004\b\b\u0010\u0007\u001a%\u0010\t\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u0002H\u0007¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, m122960d2 = {"X", "Y", "Landroidx/lifecycle/e0;", "Lkotlin/Function1;", "Lkotlin/jvm/JvmSuppressWildcards;", "transform", "b", "(Landroidx/lifecycle/e0;Lkotlin/jvm/functions/Function1;)Landroidx/lifecycle/e0;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Landroidx/lifecycle/e0;)Landroidx/lifecycle/e0;", "lifecycle-livedata_release"}, m122961k = 2, m122962mv = {1, 8, 0}, m122964xi = 48)
@JvmName
/* renamed from: androidx.lifecycle.c1 */
/* loaded from: classes.dex */
public final class C4083c1 {

    /* JADX INFO: Add missing generic type declarations: [X] */
    /* compiled from: Transformations.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u0003\"\u0004\b\u0000\u0010\u00002\u000e\u0010\u0002\u001a\n \u0001*\u0004\u0018\u00018\u00008\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m122960d2 = {"X", "kotlin.jvm.PlatformType", "value", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ljava/lang/Object;)V"}, m122961k = 3, m122962mv = {1, 8, 0})
    /* renamed from: androidx.lifecycle.c1$a */
    public static final class a<X> extends Lambda implements Function1<X, Unit> {

        /* renamed from: d */
        public final /* synthetic */ C4097h0<X> f22453d;

        /* renamed from: e */
        public final /* synthetic */ Ref.BooleanRef f22454e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(C4097h0<X> c4097h0, Ref.BooleanRef booleanRef) {
            super(1);
            this.f22453d = c4097h0;
            this.f22454e = booleanRef;
        }

        /* renamed from: a */
        public final void m18642a(X x14) {
            X xM18665f = this.f22453d.m18665f();
            if (this.f22454e.f160321d || ((xM18665f == null && x14 != null) || !(xM18665f == null || Intrinsics.m123810e(xM18665f, x14)))) {
                this.f22454e.f160321d = false;
                this.f22453d.mo18675p(x14);
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(Object obj) {
            m18642a(obj);
            return Unit.f159932a;
        }
    }

    /* JADX INFO: Add missing generic type declarations: [X] */
    /* compiled from: Transformations.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0005\u001a\u00020\u0004\"\u0004\b\u0000\u0010\u0000\"\u0004\b\u0001\u0010\u00012\u000e\u0010\u0003\u001a\n \u0002*\u0004\u0018\u00018\u00008\u0000H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, m122960d2 = {"X", "Y", "kotlin.jvm.PlatformType", "x", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ljava/lang/Object;)V"}, m122961k = 3, m122962mv = {1, 8, 0})
    /* renamed from: androidx.lifecycle.c1$b */
    public static final class b<X> extends Lambda implements Function1<X, Unit> {

        /* renamed from: d */
        public final /* synthetic */ C4097h0<Y> f22455d;

        /* renamed from: e */
        public final /* synthetic */ Function1<X, Y> f22456e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(C4097h0<Y> c4097h0, Function1<X, Y> function1) {
            super(1);
            this.f22455d = c4097h0;
            this.f22456e = function1;
        }

        /* renamed from: a */
        public final void m18643a(X x14) {
            this.f22455d.mo18675p(this.f22456e.invoke(x14));
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(Object obj) {
            m18643a(obj);
            return Unit.f159932a;
        }
    }

    /* compiled from: Transformations.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 8, 0}, m122964xi = 48)
    /* renamed from: androidx.lifecycle.c1$c */
    public static final class c implements InterfaceC4106k0, FunctionAdapter {

        /* renamed from: d */
        public final /* synthetic */ Function1 f22457d;

        public c(Function1 function) {
            Intrinsics.checkNotNullParameter(function, "function");
            this.f22457d = function;
        }

        public final boolean equals(Object obj) {
            if ((obj instanceof InterfaceC4106k0) && (obj instanceof FunctionAdapter)) {
                return Intrinsics.m123810e(getFunctionDelegate(), ((FunctionAdapter) obj).getFunctionDelegate());
            }
            return false;
        }

        @Override // kotlin.jvm.internal.FunctionAdapter
        @NotNull
        public final Function<?> getFunctionDelegate() {
            return this.f22457d;
        }

        public final int hashCode() {
            return getFunctionDelegate().hashCode();
        }

        @Override // androidx.view.InterfaceC4106k0
        public final /* synthetic */ void onChanged(Object obj) {
            this.f22457d.invoke(obj);
        }
    }

    /* JADX INFO: Add missing generic type declarations: [X] */
    /* compiled from: Transformations.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u0003\"\u0004\b\u0000\u0010\u0000\"\u0004\b\u0001\u0010\u00012\u0006\u0010\u0002\u001a\u00028\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m122960d2 = {"X", "Y", "value", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ljava/lang/Object;)V"}, m122961k = 3, m122962mv = {1, 8, 0})
    /* renamed from: androidx.lifecycle.c1$d */
    public static final class d<X> extends Lambda implements Function1<X, Unit> {

        /* renamed from: d */
        public final /* synthetic */ Function1<X, AbstractC4088e0<Y>> f22458d;

        /* renamed from: e */
        public final /* synthetic */ Ref.ObjectRef<AbstractC4088e0<Y>> f22459e;

        /* renamed from: f */
        public final /* synthetic */ C4097h0<Y> f22460f;

        /* JADX INFO: Add missing generic type declarations: [Y] */
        /* compiled from: Transformations.kt */
        @Metadata(m122959d1 = {"\u0000\f\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0005\u001a\u00020\u0004\"\u0004\b\u0000\u0010\u0000\"\u0004\b\u0001\u0010\u00012\u000e\u0010\u0003\u001a\n \u0002*\u0004\u0018\u00018\u00018\u0001H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, m122960d2 = {"X", "Y", "kotlin.jvm.PlatformType", "y", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ljava/lang/Object;)V"}, m122961k = 3, m122962mv = {1, 8, 0})
        /* renamed from: androidx.lifecycle.c1$d$a */
        public static final class a<Y> extends Lambda implements Function1<Y, Unit> {

            /* renamed from: d */
            public final /* synthetic */ C4097h0<Y> f22461d;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(C4097h0<Y> c4097h0) {
                super(1);
                this.f22461d = c4097h0;
            }

            /* renamed from: a */
            public final void m18645a(Y y14) {
                this.f22461d.mo18675p(y14);
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(Object obj) {
                m18645a(obj);
                return Unit.f159932a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(Function1<X, AbstractC4088e0<Y>> function1, Ref.ObjectRef<AbstractC4088e0<Y>> objectRef, C4097h0<Y> c4097h0) {
            super(1);
            this.f22458d = function1;
            this.f22459e = objectRef;
            this.f22460f = c4097h0;
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r3v2, types: [T, androidx.lifecycle.e0, java.lang.Object] */
        /* renamed from: a */
        public final void m18644a(X x14) {
            ?? r34 = (AbstractC4088e0) this.f22458d.invoke(x14);
            T t14 = this.f22459e.f160328d;
            if (t14 != r34) {
                if (t14 != 0) {
                    C4097h0<Y> c4097h0 = this.f22460f;
                    Intrinsics.m123812g(t14);
                    c4097h0.m18700r((AbstractC4088e0) t14);
                }
                this.f22459e.f160328d = r34;
                if (r34 != 0) {
                    C4097h0<Y> c4097h02 = this.f22460f;
                    Intrinsics.m123812g(r34);
                    c4097h02.m18699q(r34, new c(new a(this.f22460f)));
                }
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(Object obj) {
            m18644a(obj);
            return Unit.f159932a;
        }
    }

    @JvmName
    @NotNull
    /* renamed from: a */
    public static final <X> AbstractC4088e0<X> m18639a(@NotNull AbstractC4088e0<X> abstractC4088e0) {
        C4097h0 c4097h0;
        Intrinsics.checkNotNullParameter(abstractC4088e0, "<this>");
        Ref.BooleanRef booleanRef = new Ref.BooleanRef();
        booleanRef.f160321d = true;
        if (abstractC4088e0.m18668i()) {
            booleanRef.f160321d = false;
            c4097h0 = new C4097h0(abstractC4088e0.m18665f());
        } else {
            c4097h0 = new C4097h0();
        }
        c4097h0.m18699q(abstractC4088e0, new c(new a(c4097h0, booleanRef)));
        return c4097h0;
    }

    @JvmName
    @NotNull
    /* renamed from: b */
    public static final <X, Y> AbstractC4088e0<Y> m18640b(@NotNull AbstractC4088e0<X> abstractC4088e0, @NotNull Function1<X, Y> transform) {
        Intrinsics.checkNotNullParameter(abstractC4088e0, "<this>");
        Intrinsics.checkNotNullParameter(transform, "transform");
        C4097h0 c4097h0 = abstractC4088e0.m18668i() ? new C4097h0(transform.invoke(abstractC4088e0.m18665f())) : new C4097h0();
        c4097h0.m18699q(abstractC4088e0, new c(new b(c4097h0, transform)));
        return c4097h0;
    }

    @JvmName
    @NotNull
    /* renamed from: c */
    public static final <X, Y> AbstractC4088e0<Y> m18641c(@NotNull AbstractC4088e0<X> abstractC4088e0, @NotNull Function1<X, AbstractC4088e0<Y>> transform) {
        AbstractC4088e0<Y> abstractC4088e0Invoke;
        Intrinsics.checkNotNullParameter(abstractC4088e0, "<this>");
        Intrinsics.checkNotNullParameter(transform, "transform");
        Ref.ObjectRef objectRef = new Ref.ObjectRef();
        C4097h0 c4097h0 = (abstractC4088e0.m18668i() && (abstractC4088e0Invoke = transform.invoke(abstractC4088e0.m18665f())) != null && abstractC4088e0Invoke.m18668i()) ? new C4097h0(abstractC4088e0Invoke.m18665f()) : new C4097h0();
        c4097h0.m18699q(abstractC4088e0, new c(new d(transform, objectRef, c4097h0)));
        return c4097h0;
    }
}
