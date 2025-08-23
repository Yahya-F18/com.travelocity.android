package kotlin.reflect.jvm.internal.impl.types;

import java.util.Collection;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Unit;
import kotlin.collections.C41062e;
import kotlin.collections.C41063f;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.jvm.internal.impl.builtins.KotlinBuiltIns;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassifierDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.SupertypeLoopChecker;
import kotlin.reflect.jvm.internal.impl.descriptors.TypeParameterDescriptor;
import kotlin.reflect.jvm.internal.impl.storage.NotNullLazyValue;
import kotlin.reflect.jvm.internal.impl.storage.StorageManager;
import kotlin.reflect.jvm.internal.impl.types.checker.KotlinTypeRefiner;
import kotlin.reflect.jvm.internal.impl.types.checker.KotlinTypeRefinerKt;
import kotlin.reflect.jvm.internal.impl.types.error.ErrorUtils;
import org.jetbrains.annotations.NotNull;
import ov3.C58420c;
import ov3.C58421d;
import ov3.C58422e;
import ov3.C58423f;
import ov3.C58424g;
import ov3.C58425h;
import ov3.C58426i;
import ov3.C58427j;

/* compiled from: AbstractTypeConstructor.kt */
@SourceDebugExtension
/* loaded from: classes11.dex */
public abstract class AbstractTypeConstructor extends ClassifierBasedTypeConstructor {

    /* renamed from: b */
    @NotNull
    public final NotNullLazyValue<C41318b> f163736b;

    /* renamed from: c */
    public final boolean f163737c;

    /* compiled from: AbstractTypeConstructor.kt */
    /* renamed from: kotlin.reflect.jvm.internal.impl.types.AbstractTypeConstructor$a */
    public final class C41317a implements TypeConstructor {

        /* renamed from: a */
        @NotNull
        public final KotlinTypeRefiner f163738a;

        /* renamed from: b */
        @NotNull
        public final Lazy f163739b;

        /* renamed from: c */
        public final /* synthetic */ AbstractTypeConstructor f163740c;

        public C41317a(@NotNull AbstractTypeConstructor abstractTypeConstructor, KotlinTypeRefiner kotlinTypeRefiner) {
            Intrinsics.checkNotNullParameter(kotlinTypeRefiner, "kotlinTypeRefiner");
            this.f163740c = abstractTypeConstructor;
            this.f163738a = kotlinTypeRefiner;
            this.f163739b = LazyKt__LazyJVMKt.m122955a(LazyThreadSafetyMode.f159890e, new C58427j(this, abstractTypeConstructor));
        }

        /* renamed from: i */
        public static final List m129464i(C41317a c41317a, AbstractTypeConstructor abstractTypeConstructor) {
            return KotlinTypeRefinerKt.m129821b(c41317a.f163738a, abstractTypeConstructor.mo125053f());
        }

        @Override // kotlin.reflect.jvm.internal.impl.types.TypeConstructor
        @NotNull
        /* renamed from: a */
        public TypeConstructor mo125051a(@NotNull KotlinTypeRefiner kotlinTypeRefiner) {
            Intrinsics.checkNotNullParameter(kotlinTypeRefiner, "kotlinTypeRefiner");
            return this.f163740c.mo125051a(kotlinTypeRefiner);
        }

        @Override // kotlin.reflect.jvm.internal.impl.types.TypeConstructor
        @NotNull
        /* renamed from: c */
        public ClassifierDescriptor mo124677c() {
            return this.f163740c.mo124677c();
        }

        @Override // kotlin.reflect.jvm.internal.impl.types.TypeConstructor
        /* renamed from: d */
        public boolean mo124678d() {
            return this.f163740c.mo124678d();
        }

        public boolean equals(Object obj) {
            return this.f163740c.equals(obj);
        }

        /* renamed from: g */
        public final List<KotlinType> m129465g() {
            return (List) this.f163739b.getValue();
        }

        @Override // kotlin.reflect.jvm.internal.impl.types.TypeConstructor
        @NotNull
        public List<TypeParameterDescriptor> getParameters() {
            List<TypeParameterDescriptor> parameters = this.f163740c.getParameters();
            Intrinsics.checkNotNullExpressionValue(parameters, "getParameters(...)");
            return parameters;
        }

        @Override // kotlin.reflect.jvm.internal.impl.types.TypeConstructor
        @NotNull
        /* renamed from: h, reason: merged with bridge method [inline-methods] */
        public List<KotlinType> mo125053f() {
            return m129465g();
        }

        public int hashCode() {
            return this.f163740c.hashCode();
        }

        @Override // kotlin.reflect.jvm.internal.impl.types.TypeConstructor
        @NotNull
        /* renamed from: q */
        public KotlinBuiltIns mo125054q() {
            KotlinBuiltIns kotlinBuiltInsMo125054q = this.f163740c.mo125054q();
            Intrinsics.checkNotNullExpressionValue(kotlinBuiltInsMo125054q, "getBuiltIns(...)");
            return kotlinBuiltInsMo125054q;
        }

        @NotNull
        public String toString() {
            return this.f163740c.toString();
        }
    }

    /* compiled from: AbstractTypeConstructor.kt */
    /* renamed from: kotlin.reflect.jvm.internal.impl.types.AbstractTypeConstructor$b */
    public static final class C41318b {

        /* renamed from: a */
        @NotNull
        public final Collection<KotlinType> f163741a;

        /* renamed from: b */
        @NotNull
        public List<? extends KotlinType> f163742b;

        /* JADX WARN: Multi-variable type inference failed */
        public C41318b(@NotNull Collection<? extends KotlinType> allSupertypes) {
            Intrinsics.checkNotNullParameter(allSupertypes, "allSupertypes");
            this.f163741a = allSupertypes;
            this.f163742b = C41062e.m123518e(ErrorUtils.f164040a.m129910l());
        }

        @NotNull
        /* renamed from: a */
        public final Collection<KotlinType> m129467a() {
            return this.f163741a;
        }

        @NotNull
        /* renamed from: b */
        public final List<KotlinType> m129468b() {
            return this.f163742b;
        }

        /* renamed from: c */
        public final void m129469c(@NotNull List<? extends KotlinType> list) {
            Intrinsics.checkNotNullParameter(list, "<set-?>");
            this.f163742b = list;
        }
    }

    public AbstractTypeConstructor(@NotNull StorageManager storageManager) {
        Intrinsics.checkNotNullParameter(storageManager, "storageManager");
        this.f163736b = storageManager.mo129356b(new C58420c(this), C58421d.f232421d, new C58422e(this));
    }

    /* renamed from: A */
    public static final C41318b m129445A(AbstractTypeConstructor abstractTypeConstructor) {
        return new C41318b(abstractTypeConstructor.mo124679r());
    }

    /* renamed from: B */
    public static final C41318b m129446B(boolean z14) {
        return new C41318b(C41062e.m123518e(ErrorUtils.f164040a.m129910l()));
    }

    /* renamed from: C */
    public static final Unit m129447C(AbstractTypeConstructor abstractTypeConstructor, C41318b supertypes) {
        Intrinsics.checkNotNullParameter(supertypes, "supertypes");
        List listMo124967a = abstractTypeConstructor.mo124680v().mo124967a(abstractTypeConstructor, supertypes.m129467a(), new C58423f(abstractTypeConstructor), new C58424g(abstractTypeConstructor));
        if (listMo124967a.isEmpty()) {
            KotlinType kotlinTypeMo125064s = abstractTypeConstructor.mo125064s();
            List listM123518e = kotlinTypeMo125064s != null ? C41062e.m123518e(kotlinTypeMo125064s) : null;
            if (listM123518e == null) {
                listM123518e = C41063f.m123527n();
            }
            listMo124967a = listM123518e;
        }
        if (abstractTypeConstructor.m129460u()) {
            abstractTypeConstructor.mo124680v().mo124967a(abstractTypeConstructor, listMo124967a, new C58425h(abstractTypeConstructor), new C58426i(abstractTypeConstructor));
        }
        List<KotlinType> listQ1 = listMo124967a instanceof List ? (List) listMo124967a : null;
        if (listQ1 == null) {
            listQ1 = CollectionsKt.m123352q1(listMo124967a);
        }
        supertypes.m129469c(abstractTypeConstructor.mo125065x(listQ1));
        return Unit.f159932a;
    }

    /* renamed from: D */
    public static final Iterable m129448D(AbstractTypeConstructor abstractTypeConstructor, TypeConstructor it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return abstractTypeConstructor.m129459p(it, false);
    }

    /* renamed from: E */
    public static final Unit m129449E(AbstractTypeConstructor abstractTypeConstructor, KotlinType it) {
        Intrinsics.checkNotNullParameter(it, "it");
        abstractTypeConstructor.mo125066z(it);
        return Unit.f159932a;
    }

    /* renamed from: F */
    public static final Iterable m129450F(AbstractTypeConstructor abstractTypeConstructor, TypeConstructor it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return abstractTypeConstructor.m129459p(it, true);
    }

    /* renamed from: G */
    public static final Unit m129451G(AbstractTypeConstructor abstractTypeConstructor, KotlinType it) {
        Intrinsics.checkNotNullParameter(it, "it");
        abstractTypeConstructor.m129462y(it);
        return Unit.f159932a;
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.TypeConstructor
    @NotNull
    /* renamed from: a */
    public TypeConstructor mo125051a(@NotNull KotlinTypeRefiner kotlinTypeRefiner) {
        Intrinsics.checkNotNullParameter(kotlinTypeRefiner, "kotlinTypeRefiner");
        return new C41317a(this, kotlinTypeRefiner);
    }

    /* renamed from: p */
    public final Collection<KotlinType> m129459p(TypeConstructor typeConstructor, boolean z14) {
        List listV0;
        AbstractTypeConstructor abstractTypeConstructor = typeConstructor instanceof AbstractTypeConstructor ? (AbstractTypeConstructor) typeConstructor : null;
        if (abstractTypeConstructor != null && (listV0 = CollectionsKt.m123319V0(abstractTypeConstructor.f163736b.invoke().m129467a(), abstractTypeConstructor.mo129406t(z14))) != null) {
            return listV0;
        }
        Collection<KotlinType> collectionMo125053f = typeConstructor.mo125053f();
        Intrinsics.checkNotNullExpressionValue(collectionMo125053f, "getSupertypes(...)");
        return collectionMo125053f;
    }

    @NotNull
    /* renamed from: r */
    public abstract Collection<KotlinType> mo124679r();

    /* renamed from: s */
    public KotlinType mo125064s() {
        return null;
    }

    @NotNull
    /* renamed from: t */
    public Collection<KotlinType> mo129406t(boolean z14) {
        return C41063f.m123527n();
    }

    /* renamed from: u */
    public boolean m129460u() {
        return this.f163737c;
    }

    @NotNull
    /* renamed from: v */
    public abstract SupertypeLoopChecker mo124680v();

    @Override // kotlin.reflect.jvm.internal.impl.types.TypeConstructor
    @NotNull
    /* renamed from: w, reason: merged with bridge method [inline-methods] */
    public List<KotlinType> mo125053f() {
        return this.f163736b.invoke().m129468b();
    }

    @NotNull
    /* renamed from: x */
    public List<KotlinType> mo125065x(@NotNull List<KotlinType> supertypes) {
        Intrinsics.checkNotNullParameter(supertypes, "supertypes");
        return supertypes;
    }

    /* renamed from: y */
    public void m129462y(@NotNull KotlinType type) {
        Intrinsics.checkNotNullParameter(type, "type");
    }

    /* renamed from: z */
    public void mo125066z(@NotNull KotlinType type) {
        Intrinsics.checkNotNullParameter(type, "type");
    }
}
