package kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors;

import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Unit;
import kotlin.collections.C41063f;
import kotlin.collections.C41064g;
import kotlin.collections.C41067j;
import kotlin.collections.C41068k;
import kotlin.collections.C41076s;
import kotlin.collections.C41077t;
import kotlin.collections.C41082y;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.C41123b;
import kotlin.reflect.KProperty;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassifierDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.PropertyDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.SimpleFunctionDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.TypeAliasDescriptor;
import kotlin.reflect.jvm.internal.impl.incremental.components.LookupLocation;
import kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf;
import kotlin.reflect.jvm.internal.impl.name.ClassId;
import kotlin.reflect.jvm.internal.impl.name.Name;
import kotlin.reflect.jvm.internal.impl.protobuf.AbstractMessageLite;
import kotlin.reflect.jvm.internal.impl.protobuf.MessageLite;
import kotlin.reflect.jvm.internal.impl.resolve.MemberComparator;
import kotlin.reflect.jvm.internal.impl.resolve.scopes.DescriptorKindFilter;
import kotlin.reflect.jvm.internal.impl.resolve.scopes.MemberScopeImpl;
import kotlin.reflect.jvm.internal.impl.serialization.deserialization.DeserializationContext;
import kotlin.reflect.jvm.internal.impl.serialization.deserialization.NameResolverUtilKt;
import kotlin.reflect.jvm.internal.impl.storage.MemoizedFunctionToNotNull;
import kotlin.reflect.jvm.internal.impl.storage.MemoizedFunctionToNullable;
import kotlin.reflect.jvm.internal.impl.storage.NotNullLazyValue;
import kotlin.reflect.jvm.internal.impl.storage.NullableLazyValue;
import kotlin.reflect.jvm.internal.impl.storage.StorageKt;
import mv3.C53255a0;
import mv3.C53257b0;
import mv3.C53259c0;
import mv3.C53261d0;
import mv3.C53272n;
import mv3.C53273o;
import mv3.C53274p;
import mv3.C53275q;
import mv3.C53276r;
import mv3.C53277s;
import mv3.C53278t;
import mv3.C53279u;
import mv3.C53280v;
import mv3.C53281w;
import mv3.C53282x;
import mv3.C53283y;
import mv3.C53284z;
import org.jetbrains.annotations.NotNull;

/* compiled from: DeserializedMemberScope.kt */
/* loaded from: classes11.dex */
public abstract class DeserializedMemberScope extends MemberScopeImpl {

    /* renamed from: f */
    public static final /* synthetic */ KProperty<Object>[] f163634f = {Reflection.m123848l(new PropertyReference1Impl(Reflection.m123839c(DeserializedMemberScope.class), "classNames", "getClassNames$deserialization()Ljava/util/Set;")), Reflection.m123848l(new PropertyReference1Impl(Reflection.m123839c(DeserializedMemberScope.class), "classifierNamesLazy", "getClassifierNamesLazy()Ljava/util/Set;"))};

    /* renamed from: b */
    @NotNull
    public final DeserializationContext f163635b;

    /* renamed from: c */
    @NotNull
    public final InterfaceC41300a f163636c;

    /* renamed from: d */
    @NotNull
    public final NotNullLazyValue f163637d;

    /* renamed from: e */
    @NotNull
    public final NullableLazyValue f163638e;

    /* compiled from: DeserializedMemberScope.kt */
    @SourceDebugExtension
    public final class OptimizedImplementation implements InterfaceC41300a {

        /* renamed from: j */
        public static final /* synthetic */ KProperty<Object>[] f163639j = {Reflection.m123848l(new PropertyReference1Impl(Reflection.m123839c(OptimizedImplementation.class), "functionNames", "getFunctionNames()Ljava/util/Set;")), Reflection.m123848l(new PropertyReference1Impl(Reflection.m123839c(OptimizedImplementation.class), "variableNames", "getVariableNames()Ljava/util/Set;"))};

        /* renamed from: a */
        @NotNull
        public final Map<Name, byte[]> f163640a;

        /* renamed from: b */
        @NotNull
        public final Map<Name, byte[]> f163641b;

        /* renamed from: c */
        @NotNull
        public final Map<Name, byte[]> f163642c;

        /* renamed from: d */
        @NotNull
        public final MemoizedFunctionToNotNull<Name, Collection<SimpleFunctionDescriptor>> f163643d;

        /* renamed from: e */
        @NotNull
        public final MemoizedFunctionToNotNull<Name, Collection<PropertyDescriptor>> f163644e;

        /* renamed from: f */
        @NotNull
        public final MemoizedFunctionToNullable<Name, TypeAliasDescriptor> f163645f;

        /* renamed from: g */
        @NotNull
        public final NotNullLazyValue f163646g;

        /* renamed from: h */
        @NotNull
        public final NotNullLazyValue f163647h;

        /* renamed from: i */
        public final /* synthetic */ DeserializedMemberScope f163648i;

        public OptimizedImplementation(@NotNull DeserializedMemberScope deserializedMemberScope, @NotNull List<ProtoBuf.Function> functionList, @NotNull List<ProtoBuf.Property> propertyList, List<ProtoBuf.TypeAlias> typeAliasList) throws IOException {
            Map<Name, byte[]> mapM123590j;
            Intrinsics.checkNotNullParameter(functionList, "functionList");
            Intrinsics.checkNotNullParameter(propertyList, "propertyList");
            Intrinsics.checkNotNullParameter(typeAliasList, "typeAliasList");
            this.f163648i = deserializedMemberScope;
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            for (Object obj : functionList) {
                Name nameM129141b = NameResolverUtilKt.m129141b(deserializedMemberScope.m129272s().m129095g(), ((ProtoBuf.Function) ((MessageLite) obj)).m126951Z());
                Object arrayList = linkedHashMap.get(nameM129141b);
                if (arrayList == null) {
                    arrayList = new ArrayList();
                    linkedHashMap.put(nameM129141b, arrayList);
                }
                ((List) arrayList).add(obj);
            }
            this.f163640a = m129297r(linkedHashMap);
            DeserializedMemberScope deserializedMemberScope2 = this.f163648i;
            LinkedHashMap linkedHashMap2 = new LinkedHashMap();
            for (Object obj2 : propertyList) {
                Name nameM129141b2 = NameResolverUtilKt.m129141b(deserializedMemberScope2.m129272s().m129095g(), ((ProtoBuf.Property) ((MessageLite) obj2)).m127115Y());
                Object arrayList2 = linkedHashMap2.get(nameM129141b2);
                if (arrayList2 == null) {
                    arrayList2 = new ArrayList();
                    linkedHashMap2.put(nameM129141b2, arrayList2);
                }
                ((List) arrayList2).add(obj2);
            }
            this.f163641b = m129297r(linkedHashMap2);
            if (this.f163648i.m129272s().m129091c().m129066g().mo129087f()) {
                DeserializedMemberScope deserializedMemberScope3 = this.f163648i;
                LinkedHashMap linkedHashMap3 = new LinkedHashMap();
                for (Object obj3 : typeAliasList) {
                    Name nameM129141b3 = NameResolverUtilKt.m129141b(deserializedMemberScope3.m129272s().m129095g(), ((ProtoBuf.TypeAlias) ((MessageLite) obj3)).m127368S());
                    Object arrayList3 = linkedHashMap3.get(nameM129141b3);
                    if (arrayList3 == null) {
                        arrayList3 = new ArrayList();
                        linkedHashMap3.put(nameM129141b3, arrayList3);
                    }
                    ((List) arrayList3).add(obj3);
                }
                mapM123590j = m129297r(linkedHashMap3);
            } else {
                mapM123590j = C41077t.m123590j();
            }
            this.f163642c = mapM123590j;
            this.f163643d = this.f163648i.m129272s().m129096h().mo129363i(new C53284z(this));
            this.f163644e = this.f163648i.m129272s().m129096h().mo129363i(new C53255a0(this));
            this.f163645f = this.f163648i.m129272s().m129096h().mo129357c(new C53257b0(this));
            this.f163646g = this.f163648i.m129272s().m129096h().mo129359e(new C53259c0(this, this.f163648i));
            this.f163647h = this.f163648i.m129272s().m129096h().mo129359e(new C53261d0(this, this.f163648i));
        }

        /* renamed from: p */
        public static final Set m129282p(OptimizedImplementation optimizedImplementation, DeserializedMemberScope deserializedMemberScope) {
            return C41082y.m123637m(optimizedImplementation.f163640a.keySet(), deserializedMemberScope.mo129247w());
        }

        /* renamed from: q */
        public static final Collection m129283q(OptimizedImplementation optimizedImplementation, Name it) {
            Intrinsics.checkNotNullParameter(it, "it");
            return optimizedImplementation.m129294m(it);
        }

        /* renamed from: s */
        public static final Collection m129284s(OptimizedImplementation optimizedImplementation, Name it) {
            Intrinsics.checkNotNullParameter(it, "it");
            return optimizedImplementation.m129295n(it);
        }

        /* renamed from: t */
        public static final TypeAliasDescriptor m129285t(OptimizedImplementation optimizedImplementation, Name it) {
            Intrinsics.checkNotNullParameter(it, "it");
            return optimizedImplementation.m129296o(it);
        }

        /* renamed from: u */
        public static final Set m129286u(OptimizedImplementation optimizedImplementation, DeserializedMemberScope deserializedMemberScope) {
            return C41082y.m123637m(optimizedImplementation.f163641b.keySet(), deserializedMemberScope.mo129248x());
        }

        @Override // kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors.DeserializedMemberScope.InterfaceC41300a
        @NotNull
        /* renamed from: a */
        public Set<Name> mo129287a() {
            return (Set) StorageKt.m129397a(this.f163646g, this, f163639j[0]);
        }

        @Override // kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors.DeserializedMemberScope.InterfaceC41300a
        @NotNull
        /* renamed from: b */
        public Collection<SimpleFunctionDescriptor> mo129288b(@NotNull Name name, @NotNull LookupLocation location) {
            Intrinsics.checkNotNullParameter(name, "name");
            Intrinsics.checkNotNullParameter(location, "location");
            return !mo129287a().contains(name) ? C41063f.m123527n() : this.f163643d.invoke(name);
        }

        @Override // kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors.DeserializedMemberScope.InterfaceC41300a
        @NotNull
        /* renamed from: c */
        public Collection<PropertyDescriptor> mo129289c(@NotNull Name name, @NotNull LookupLocation location) {
            Intrinsics.checkNotNullParameter(name, "name");
            Intrinsics.checkNotNullParameter(location, "location");
            return !mo129290d().contains(name) ? C41063f.m123527n() : this.f163644e.invoke(name);
        }

        @Override // kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors.DeserializedMemberScope.InterfaceC41300a
        @NotNull
        /* renamed from: d */
        public Set<Name> mo129290d() {
            return (Set) StorageKt.m129397a(this.f163647h, this, f163639j[1]);
        }

        @Override // kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors.DeserializedMemberScope.InterfaceC41300a
        /* renamed from: e */
        public void mo129291e(@NotNull Collection<DeclarationDescriptor> result, @NotNull DescriptorKindFilter kindFilter, @NotNull Function1<? super Name, Boolean> nameFilter, @NotNull LookupLocation location) {
            Intrinsics.checkNotNullParameter(result, "result");
            Intrinsics.checkNotNullParameter(kindFilter, "kindFilter");
            Intrinsics.checkNotNullParameter(nameFilter, "nameFilter");
            Intrinsics.checkNotNullParameter(location, "location");
            if (kindFilter.m128950a(DescriptorKindFilter.f163390c.m128962i())) {
                Set<Name> setMo129290d = mo129290d();
                ArrayList arrayList = new ArrayList();
                for (Name name : setMo129290d) {
                    if (nameFilter.invoke(name).booleanValue()) {
                        arrayList.addAll(mo129289c(name, location));
                    }
                }
                MemberComparator.NameAndTypeMemberComparator INSTANCE = MemberComparator.NameAndTypeMemberComparator.f163282d;
                Intrinsics.checkNotNullExpressionValue(INSTANCE, "INSTANCE");
                C41067j.m123543D(arrayList, INSTANCE);
                result.addAll(arrayList);
            }
            if (kindFilter.m128950a(DescriptorKindFilter.f163390c.m128957d())) {
                Set<Name> setMo129287a = mo129287a();
                ArrayList arrayList2 = new ArrayList();
                for (Name name2 : setMo129287a) {
                    if (nameFilter.invoke(name2).booleanValue()) {
                        arrayList2.addAll(mo129288b(name2, location));
                    }
                }
                MemberComparator.NameAndTypeMemberComparator INSTANCE2 = MemberComparator.NameAndTypeMemberComparator.f163282d;
                Intrinsics.checkNotNullExpressionValue(INSTANCE2, "INSTANCE");
                C41067j.m123543D(arrayList2, INSTANCE2);
                result.addAll(arrayList2);
            }
        }

        @Override // kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors.DeserializedMemberScope.InterfaceC41300a
        /* renamed from: f */
        public TypeAliasDescriptor mo129292f(@NotNull Name name) {
            Intrinsics.checkNotNullParameter(name, "name");
            return this.f163645f.invoke(name);
        }

        @Override // kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors.DeserializedMemberScope.InterfaceC41300a
        @NotNull
        /* renamed from: g */
        public Set<Name> mo129293g() {
            return this.f163642c.keySet();
        }

        /* JADX WARN: Removed duplicated region for block: B:7:0x002c  */
        /* renamed from: m */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.util.Collection<kotlin.reflect.jvm.internal.impl.descriptors.SimpleFunctionDescriptor> m129294m(kotlin.reflect.jvm.internal.impl.name.Name r5) {
            /*
                r4 = this;
                java.util.Map<kotlin.reflect.jvm.internal.impl.name.Name, byte[]> r0 = r4.f163640a
                kotlin.reflect.jvm.internal.impl.protobuf.Parser<kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf$Function> r1 = kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf.Function.f162316z
                java.lang.String r2 = "PARSER"
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r2)
                kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors.DeserializedMemberScope r2 = r4.f163648i
                java.lang.Object r0 = r0.get(r5)
                byte[] r0 = (byte[]) r0
                if (r0 == 0) goto L2c
                kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors.DeserializedMemberScope r4 = r4.f163648i
                java.io.ByteArrayInputStream r3 = new java.io.ByteArrayInputStream
                r3.<init>(r0)
                kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors.DeserializedMemberScope$OptimizedImplementation$computeDescriptors$1$1 r0 = new kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors.DeserializedMemberScope$OptimizedImplementation$computeDescriptors$1$1
                r0.<init>(r1, r3, r4)
                kotlin.sequences.Sequence r4 = kotlin.sequences.SequencesKt__SequencesKt.m130116j(r0)
                java.util.List r4 = kotlin.sequences.SequencesKt___SequencesKt.m130130J(r4)
                if (r4 == 0) goto L2c
                java.util.Collection r4 = (java.util.Collection) r4
                goto L32
            L2c:
                java.util.List r4 = kotlin.collections.C41063f.m123527n()
                java.util.Collection r4 = (java.util.Collection) r4
            L32:
                r0 = r4
                java.lang.Iterable r0 = (java.lang.Iterable) r0
                java.util.ArrayList r1 = new java.util.ArrayList
                int r4 = r4.size()
                r1.<init>(r4)
                java.util.Iterator r4 = r0.iterator()
            L42:
                boolean r0 = r4.hasNext()
                if (r0 == 0) goto L6b
                java.lang.Object r0 = r4.next()
                kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf$Function r0 = (kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf.Function) r0
                kotlin.reflect.jvm.internal.impl.serialization.deserialization.DeserializationContext r3 = r2.m129272s()
                kotlin.reflect.jvm.internal.impl.serialization.deserialization.MemberDeserializer r3 = r3.m129094f()
                kotlin.jvm.internal.Intrinsics.m123812g(r0)
                kotlin.reflect.jvm.internal.impl.descriptors.SimpleFunctionDescriptor r0 = r3.m129136s(r0)
                boolean r3 = r2.mo129238A(r0)
                if (r3 == 0) goto L64
                goto L65
            L64:
                r0 = 0
            L65:
                if (r0 == 0) goto L42
                r1.add(r0)
                goto L42
            L6b:
                r2.mo129243n(r5, r1)
                java.util.List r4 = kotlin.reflect.jvm.internal.impl.utils.CollectionsKt.m130025c(r1)
                java.util.Collection r4 = (java.util.Collection) r4
                return r4
            */
            throw new UnsupportedOperationException("Method not decompiled: kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors.DeserializedMemberScope.OptimizedImplementation.m129294m(kotlin.reflect.jvm.internal.impl.name.Name):java.util.Collection");
        }

        /* JADX WARN: Removed duplicated region for block: B:7:0x002c  */
        /* renamed from: n */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.util.Collection<kotlin.reflect.jvm.internal.impl.descriptors.PropertyDescriptor> m129295n(kotlin.reflect.jvm.internal.impl.name.Name r5) {
            /*
                r4 = this;
                java.util.Map<kotlin.reflect.jvm.internal.impl.name.Name, byte[]> r0 = r4.f163641b
                kotlin.reflect.jvm.internal.impl.protobuf.Parser<kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf$Property> r1 = kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf.Property.f162398z
                java.lang.String r2 = "PARSER"
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r2)
                kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors.DeserializedMemberScope r2 = r4.f163648i
                java.lang.Object r0 = r0.get(r5)
                byte[] r0 = (byte[]) r0
                if (r0 == 0) goto L2c
                kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors.DeserializedMemberScope r4 = r4.f163648i
                java.io.ByteArrayInputStream r3 = new java.io.ByteArrayInputStream
                r3.<init>(r0)
                kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors.DeserializedMemberScope$OptimizedImplementation$computeDescriptors$1$1 r0 = new kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors.DeserializedMemberScope$OptimizedImplementation$computeDescriptors$1$1
                r0.<init>(r1, r3, r4)
                kotlin.sequences.Sequence r4 = kotlin.sequences.SequencesKt__SequencesKt.m130116j(r0)
                java.util.List r4 = kotlin.sequences.SequencesKt___SequencesKt.m130130J(r4)
                if (r4 == 0) goto L2c
                java.util.Collection r4 = (java.util.Collection) r4
                goto L32
            L2c:
                java.util.List r4 = kotlin.collections.C41063f.m123527n()
                java.util.Collection r4 = (java.util.Collection) r4
            L32:
                r0 = r4
                java.lang.Iterable r0 = (java.lang.Iterable) r0
                java.util.ArrayList r1 = new java.util.ArrayList
                int r4 = r4.size()
                r1.<init>(r4)
                java.util.Iterator r4 = r0.iterator()
            L42:
                boolean r0 = r4.hasNext()
                if (r0 == 0) goto L63
                java.lang.Object r0 = r4.next()
                kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf$Property r0 = (kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf.Property) r0
                kotlin.reflect.jvm.internal.impl.serialization.deserialization.DeserializationContext r3 = r2.m129272s()
                kotlin.reflect.jvm.internal.impl.serialization.deserialization.MemberDeserializer r3 = r3.m129094f()
                kotlin.jvm.internal.Intrinsics.m123812g(r0)
                kotlin.reflect.jvm.internal.impl.descriptors.PropertyDescriptor r0 = r3.m129138u(r0)
                if (r0 == 0) goto L42
                r1.add(r0)
                goto L42
            L63:
                r2.mo129244o(r5, r1)
                java.util.List r4 = kotlin.reflect.jvm.internal.impl.utils.CollectionsKt.m130025c(r1)
                java.util.Collection r4 = (java.util.Collection) r4
                return r4
            */
            throw new UnsupportedOperationException("Method not decompiled: kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors.DeserializedMemberScope.OptimizedImplementation.m129295n(kotlin.reflect.jvm.internal.impl.name.Name):java.util.Collection");
        }

        /* renamed from: o */
        public final TypeAliasDescriptor m129296o(Name name) {
            ProtoBuf.TypeAlias typeAliasM127356j0;
            byte[] bArr = this.f163642c.get(name);
            if (bArr == null || (typeAliasM127356j0 = ProtoBuf.TypeAlias.m127356j0(new ByteArrayInputStream(bArr), this.f163648i.m129272s().m129091c().m129070k())) == null) {
                return null;
            }
            return this.f163648i.m129272s().m129094f().m129139z(typeAliasM127356j0);
        }

        /* renamed from: r */
        public final Map<Name, byte[]> m129297r(Map<Name, ? extends Collection<? extends AbstractMessageLite>> map) throws IOException {
            LinkedHashMap linkedHashMap = new LinkedHashMap(C41076s.m123583e(map.size()));
            Iterator<T> it = map.entrySet().iterator();
            while (it.hasNext()) {
                Map.Entry entry = (Map.Entry) it.next();
                Object key = entry.getKey();
                ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                Iterable iterable = (Iterable) entry.getValue();
                ArrayList arrayList = new ArrayList(C41064g.m123540y(iterable, 10));
                Iterator it4 = iterable.iterator();
                while (it4.hasNext()) {
                    ((AbstractMessageLite) it4.next()).m127937c(byteArrayOutputStream);
                    arrayList.add(Unit.f159932a);
                }
                linkedHashMap.put(key, byteArrayOutputStream.toByteArray());
            }
            return linkedHashMap;
        }
    }

    /* compiled from: DeserializedMemberScope.kt */
    /* renamed from: kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors.DeserializedMemberScope$a */
    public interface InterfaceC41300a {
        @NotNull
        /* renamed from: a */
        Set<Name> mo129287a();

        @NotNull
        /* renamed from: b */
        Collection<SimpleFunctionDescriptor> mo129288b(@NotNull Name name, @NotNull LookupLocation lookupLocation);

        @NotNull
        /* renamed from: c */
        Collection<PropertyDescriptor> mo129289c(@NotNull Name name, @NotNull LookupLocation lookupLocation);

        @NotNull
        /* renamed from: d */
        Set<Name> mo129290d();

        /* renamed from: e */
        void mo129291e(@NotNull Collection<DeclarationDescriptor> collection, @NotNull DescriptorKindFilter descriptorKindFilter, @NotNull Function1<? super Name, Boolean> function1, @NotNull LookupLocation lookupLocation);

        /* renamed from: f */
        TypeAliasDescriptor mo129292f(@NotNull Name name);

        @NotNull
        /* renamed from: g */
        Set<Name> mo129293g();
    }

    /* compiled from: DeserializedMemberScope.kt */
    @SourceDebugExtension
    /* renamed from: kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors.DeserializedMemberScope$b */
    public final class C41301b implements InterfaceC41300a {

        /* renamed from: o */
        public static final /* synthetic */ KProperty<Object>[] f163652o = {Reflection.m123848l(new PropertyReference1Impl(Reflection.m123839c(C41301b.class), "declaredFunctions", "getDeclaredFunctions()Ljava/util/List;")), Reflection.m123848l(new PropertyReference1Impl(Reflection.m123839c(C41301b.class), "declaredProperties", "getDeclaredProperties()Ljava/util/List;")), Reflection.m123848l(new PropertyReference1Impl(Reflection.m123839c(C41301b.class), "allTypeAliases", "getAllTypeAliases()Ljava/util/List;")), Reflection.m123848l(new PropertyReference1Impl(Reflection.m123839c(C41301b.class), "allFunctions", "getAllFunctions()Ljava/util/List;")), Reflection.m123848l(new PropertyReference1Impl(Reflection.m123839c(C41301b.class), "allProperties", "getAllProperties()Ljava/util/List;")), Reflection.m123848l(new PropertyReference1Impl(Reflection.m123839c(C41301b.class), "typeAliasesByName", "getTypeAliasesByName()Ljava/util/Map;")), Reflection.m123848l(new PropertyReference1Impl(Reflection.m123839c(C41301b.class), "functionsByName", "getFunctionsByName()Ljava/util/Map;")), Reflection.m123848l(new PropertyReference1Impl(Reflection.m123839c(C41301b.class), "propertiesByName", "getPropertiesByName()Ljava/util/Map;")), Reflection.m123848l(new PropertyReference1Impl(Reflection.m123839c(C41301b.class), "functionNames", "getFunctionNames()Ljava/util/Set;")), Reflection.m123848l(new PropertyReference1Impl(Reflection.m123839c(C41301b.class), "variableNames", "getVariableNames()Ljava/util/Set;"))};

        /* renamed from: a */
        @NotNull
        public final List<ProtoBuf.Function> f163653a;

        /* renamed from: b */
        @NotNull
        public final List<ProtoBuf.Property> f163654b;

        /* renamed from: c */
        @NotNull
        public final List<ProtoBuf.TypeAlias> f163655c;

        /* renamed from: d */
        @NotNull
        public final NotNullLazyValue f163656d;

        /* renamed from: e */
        @NotNull
        public final NotNullLazyValue f163657e;

        /* renamed from: f */
        @NotNull
        public final NotNullLazyValue f163658f;

        /* renamed from: g */
        @NotNull
        public final NotNullLazyValue f163659g;

        /* renamed from: h */
        @NotNull
        public final NotNullLazyValue f163660h;

        /* renamed from: i */
        @NotNull
        public final NotNullLazyValue f163661i;

        /* renamed from: j */
        @NotNull
        public final NotNullLazyValue f163662j;

        /* renamed from: k */
        @NotNull
        public final NotNullLazyValue f163663k;

        /* renamed from: l */
        @NotNull
        public final NotNullLazyValue f163664l;

        /* renamed from: m */
        @NotNull
        public final NotNullLazyValue f163665m;

        /* renamed from: n */
        public final /* synthetic */ DeserializedMemberScope f163666n;

        public C41301b(@NotNull DeserializedMemberScope deserializedMemberScope, @NotNull List<ProtoBuf.Function> functionList, @NotNull List<ProtoBuf.Property> propertyList, List<ProtoBuf.TypeAlias> typeAliasList) {
            Intrinsics.checkNotNullParameter(functionList, "functionList");
            Intrinsics.checkNotNullParameter(propertyList, "propertyList");
            Intrinsics.checkNotNullParameter(typeAliasList, "typeAliasList");
            this.f163666n = deserializedMemberScope;
            this.f163653a = functionList;
            this.f163654b = propertyList;
            this.f163655c = deserializedMemberScope.m129272s().m129091c().m129066g().mo129087f() ? typeAliasList : C41063f.m123527n();
            this.f163656d = deserializedMemberScope.m129272s().m129096h().mo129359e(new C53274p(this));
            this.f163657e = deserializedMemberScope.m129272s().m129096h().mo129359e(new C53275q(this));
            this.f163658f = deserializedMemberScope.m129272s().m129096h().mo129359e(new C53276r(this));
            this.f163659g = deserializedMemberScope.m129272s().m129096h().mo129359e(new C53277s(this));
            this.f163660h = deserializedMemberScope.m129272s().m129096h().mo129359e(new C53278t(this));
            this.f163661i = deserializedMemberScope.m129272s().m129096h().mo129359e(new C53279u(this));
            this.f163662j = deserializedMemberScope.m129272s().m129096h().mo129359e(new C53280v(this));
            this.f163663k = deserializedMemberScope.m129272s().m129096h().mo129359e(new C53281w(this));
            this.f163664l = deserializedMemberScope.m129272s().m129096h().mo129359e(new C53282x(this, deserializedMemberScope));
            this.f163665m = deserializedMemberScope.m129272s().m129096h().mo129359e(new C53283y(this, deserializedMemberScope));
        }

        /* renamed from: B */
        public static final List m129299B(C41301b c41301b) {
            return c41301b.m129330w();
        }

        /* renamed from: C */
        public static final List m129300C(C41301b c41301b) {
            return c41301b.m129333z();
        }

        /* renamed from: D */
        public static final Set m129301D(C41301b c41301b, DeserializedMemberScope deserializedMemberScope) {
            List<ProtoBuf.Function> list = c41301b.f163653a;
            LinkedHashSet linkedHashSet = new LinkedHashSet();
            DeserializedMemberScope deserializedMemberScope2 = c41301b.f163666n;
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                linkedHashSet.add(NameResolverUtilKt.m129141b(deserializedMemberScope2.m129272s().m129095g(), ((ProtoBuf.Function) ((MessageLite) it.next())).m126951Z()));
            }
            return C41082y.m123637m(linkedHashSet, deserializedMemberScope.mo129247w());
        }

        /* renamed from: E */
        public static final Map m129302E(C41301b c41301b) {
            List<SimpleFunctionDescriptor> listM129320F = c41301b.m129320F();
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            for (Object obj : listM129320F) {
                Name name = ((SimpleFunctionDescriptor) obj).getName();
                Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
                Object arrayList = linkedHashMap.get(name);
                if (arrayList == null) {
                    arrayList = new ArrayList();
                    linkedHashMap.put(name, arrayList);
                }
                ((List) arrayList).add(obj);
            }
            return linkedHashMap;
        }

        /* renamed from: N */
        public static final Map m129303N(C41301b c41301b) {
            List<PropertyDescriptor> listM129321G = c41301b.m129321G();
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            for (Object obj : listM129321G) {
                Name name = ((PropertyDescriptor) obj).getName();
                Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
                Object arrayList = linkedHashMap.get(name);
                if (arrayList == null) {
                    arrayList = new ArrayList();
                    linkedHashMap.put(name, arrayList);
                }
                ((List) arrayList).add(obj);
            }
            return linkedHashMap;
        }

        /* renamed from: O */
        public static final Map m129304O(C41301b c41301b) {
            List<TypeAliasDescriptor> listM129322H = c41301b.m129322H();
            LinkedHashMap linkedHashMap = new LinkedHashMap(C41123b.m123969g(C41076s.m123583e(C41064g.m123540y(listM129322H, 10)), 16));
            for (Object obj : listM129322H) {
                Name name = ((TypeAliasDescriptor) obj).getName();
                Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
                linkedHashMap.put(name, obj);
            }
            return linkedHashMap;
        }

        /* renamed from: P */
        public static final Set m129305P(C41301b c41301b, DeserializedMemberScope deserializedMemberScope) {
            List<ProtoBuf.Property> list = c41301b.f163654b;
            LinkedHashSet linkedHashSet = new LinkedHashSet();
            DeserializedMemberScope deserializedMemberScope2 = c41301b.f163666n;
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                linkedHashSet.add(NameResolverUtilKt.m129141b(deserializedMemberScope2.m129272s().m129095g(), ((ProtoBuf.Property) ((MessageLite) it.next())).m127115Y()));
            }
            return C41082y.m123637m(linkedHashSet, deserializedMemberScope.mo129248x());
        }

        /* renamed from: r */
        public static final List m129316r(C41301b c41301b) {
            return CollectionsKt.m123319V0(c41301b.m129323I(), c41301b.m129328u());
        }

        /* renamed from: s */
        public static final List m129317s(C41301b c41301b) {
            return CollectionsKt.m123319V0(c41301b.m129324J(), c41301b.m129329v());
        }

        /* renamed from: t */
        public static final List m129318t(C41301b c41301b) {
            return c41301b.m129319A();
        }

        /* renamed from: A */
        public final List<TypeAliasDescriptor> m129319A() {
            List<ProtoBuf.TypeAlias> list = this.f163655c;
            DeserializedMemberScope deserializedMemberScope = this.f163666n;
            ArrayList arrayList = new ArrayList();
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                TypeAliasDescriptor typeAliasDescriptorM129139z = deserializedMemberScope.m129272s().m129094f().m129139z((ProtoBuf.TypeAlias) ((MessageLite) it.next()));
                if (typeAliasDescriptorM129139z != null) {
                    arrayList.add(typeAliasDescriptorM129139z);
                }
            }
            return arrayList;
        }

        /* renamed from: F */
        public final List<SimpleFunctionDescriptor> m129320F() {
            return (List) StorageKt.m129397a(this.f163659g, this, f163652o[3]);
        }

        /* renamed from: G */
        public final List<PropertyDescriptor> m129321G() {
            return (List) StorageKt.m129397a(this.f163660h, this, f163652o[4]);
        }

        /* renamed from: H */
        public final List<TypeAliasDescriptor> m129322H() {
            return (List) StorageKt.m129397a(this.f163658f, this, f163652o[2]);
        }

        /* renamed from: I */
        public final List<SimpleFunctionDescriptor> m129323I() {
            return (List) StorageKt.m129397a(this.f163656d, this, f163652o[0]);
        }

        /* renamed from: J */
        public final List<PropertyDescriptor> m129324J() {
            return (List) StorageKt.m129397a(this.f163657e, this, f163652o[1]);
        }

        /* renamed from: K */
        public final Map<Name, Collection<SimpleFunctionDescriptor>> m129325K() {
            return (Map) StorageKt.m129397a(this.f163662j, this, f163652o[6]);
        }

        /* renamed from: L */
        public final Map<Name, Collection<PropertyDescriptor>> m129326L() {
            return (Map) StorageKt.m129397a(this.f163663k, this, f163652o[7]);
        }

        /* renamed from: M */
        public final Map<Name, TypeAliasDescriptor> m129327M() {
            return (Map) StorageKt.m129397a(this.f163661i, this, f163652o[5]);
        }

        @Override // kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors.DeserializedMemberScope.InterfaceC41300a
        @NotNull
        /* renamed from: a */
        public Set<Name> mo129287a() {
            return (Set) StorageKt.m129397a(this.f163664l, this, f163652o[8]);
        }

        @Override // kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors.DeserializedMemberScope.InterfaceC41300a
        @NotNull
        /* renamed from: b */
        public Collection<SimpleFunctionDescriptor> mo129288b(@NotNull Name name, @NotNull LookupLocation location) {
            Intrinsics.checkNotNullParameter(name, "name");
            Intrinsics.checkNotNullParameter(location, "location");
            if (!mo129287a().contains(name)) {
                return C41063f.m123527n();
            }
            Collection<SimpleFunctionDescriptor> collection = m129325K().get(name);
            return collection == null ? C41063f.m123527n() : collection;
        }

        @Override // kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors.DeserializedMemberScope.InterfaceC41300a
        @NotNull
        /* renamed from: c */
        public Collection<PropertyDescriptor> mo129289c(@NotNull Name name, @NotNull LookupLocation location) {
            Intrinsics.checkNotNullParameter(name, "name");
            Intrinsics.checkNotNullParameter(location, "location");
            if (!mo129290d().contains(name)) {
                return C41063f.m123527n();
            }
            Collection<PropertyDescriptor> collection = m129326L().get(name);
            return collection == null ? C41063f.m123527n() : collection;
        }

        @Override // kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors.DeserializedMemberScope.InterfaceC41300a
        @NotNull
        /* renamed from: d */
        public Set<Name> mo129290d() {
            return (Set) StorageKt.m129397a(this.f163665m, this, f163652o[9]);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors.DeserializedMemberScope.InterfaceC41300a
        /* renamed from: e */
        public void mo129291e(@NotNull Collection<DeclarationDescriptor> result, @NotNull DescriptorKindFilter kindFilter, @NotNull Function1<? super Name, Boolean> nameFilter, @NotNull LookupLocation location) {
            Intrinsics.checkNotNullParameter(result, "result");
            Intrinsics.checkNotNullParameter(kindFilter, "kindFilter");
            Intrinsics.checkNotNullParameter(nameFilter, "nameFilter");
            Intrinsics.checkNotNullParameter(location, "location");
            if (kindFilter.m128950a(DescriptorKindFilter.f163390c.m128962i())) {
                for (Object obj : m129321G()) {
                    Name name = ((PropertyDescriptor) obj).getName();
                    Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
                    if (nameFilter.invoke(name).booleanValue()) {
                        result.add(obj);
                    }
                }
            }
            if (kindFilter.m128950a(DescriptorKindFilter.f163390c.m128957d())) {
                for (Object obj2 : m129320F()) {
                    Name name2 = ((SimpleFunctionDescriptor) obj2).getName();
                    Intrinsics.checkNotNullExpressionValue(name2, "getName(...)");
                    if (nameFilter.invoke(name2).booleanValue()) {
                        result.add(obj2);
                    }
                }
            }
        }

        @Override // kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors.DeserializedMemberScope.InterfaceC41300a
        /* renamed from: f */
        public TypeAliasDescriptor mo129292f(@NotNull Name name) {
            Intrinsics.checkNotNullParameter(name, "name");
            return m129327M().get(name);
        }

        @Override // kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors.DeserializedMemberScope.InterfaceC41300a
        @NotNull
        /* renamed from: g */
        public Set<Name> mo129293g() {
            List<ProtoBuf.TypeAlias> list = this.f163655c;
            LinkedHashSet linkedHashSet = new LinkedHashSet();
            DeserializedMemberScope deserializedMemberScope = this.f163666n;
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                linkedHashSet.add(NameResolverUtilKt.m129141b(deserializedMemberScope.m129272s().m129095g(), ((ProtoBuf.TypeAlias) ((MessageLite) it.next())).m127368S()));
            }
            return linkedHashSet;
        }

        /* renamed from: u */
        public final List<SimpleFunctionDescriptor> m129328u() {
            Set<Name> setMo129247w = this.f163666n.mo129247w();
            ArrayList arrayList = new ArrayList();
            Iterator<T> it = setMo129247w.iterator();
            while (it.hasNext()) {
                C41068k.m123544E(arrayList, m129331x((Name) it.next()));
            }
            return arrayList;
        }

        /* renamed from: v */
        public final List<PropertyDescriptor> m129329v() {
            Set<Name> setMo129248x = this.f163666n.mo129248x();
            ArrayList arrayList = new ArrayList();
            Iterator<T> it = setMo129248x.iterator();
            while (it.hasNext()) {
                C41068k.m123544E(arrayList, m129332y((Name) it.next()));
            }
            return arrayList;
        }

        /* renamed from: w */
        public final List<SimpleFunctionDescriptor> m129330w() {
            List<ProtoBuf.Function> list = this.f163653a;
            DeserializedMemberScope deserializedMemberScope = this.f163666n;
            ArrayList arrayList = new ArrayList();
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                SimpleFunctionDescriptor simpleFunctionDescriptorM129136s = deserializedMemberScope.m129272s().m129094f().m129136s((ProtoBuf.Function) ((MessageLite) it.next()));
                if (!deserializedMemberScope.mo129238A(simpleFunctionDescriptorM129136s)) {
                    simpleFunctionDescriptorM129136s = null;
                }
                if (simpleFunctionDescriptorM129136s != null) {
                    arrayList.add(simpleFunctionDescriptorM129136s);
                }
            }
            return arrayList;
        }

        /* renamed from: x */
        public final List<SimpleFunctionDescriptor> m129331x(Name name) {
            List<SimpleFunctionDescriptor> listM129323I = m129323I();
            DeserializedMemberScope deserializedMemberScope = this.f163666n;
            ArrayList arrayList = new ArrayList();
            for (Object obj : listM129323I) {
                if (Intrinsics.m123810e(((DeclarationDescriptor) obj).getName(), name)) {
                    arrayList.add(obj);
                }
            }
            int size = arrayList.size();
            deserializedMemberScope.mo129243n(name, arrayList);
            return arrayList.subList(size, arrayList.size());
        }

        /* renamed from: y */
        public final List<PropertyDescriptor> m129332y(Name name) {
            List<PropertyDescriptor> listM129324J = m129324J();
            DeserializedMemberScope deserializedMemberScope = this.f163666n;
            ArrayList arrayList = new ArrayList();
            for (Object obj : listM129324J) {
                if (Intrinsics.m123810e(((DeclarationDescriptor) obj).getName(), name)) {
                    arrayList.add(obj);
                }
            }
            int size = arrayList.size();
            deserializedMemberScope.mo129244o(name, arrayList);
            return arrayList.subList(size, arrayList.size());
        }

        /* renamed from: z */
        public final List<PropertyDescriptor> m129333z() {
            List<ProtoBuf.Property> list = this.f163654b;
            DeserializedMemberScope deserializedMemberScope = this.f163666n;
            ArrayList arrayList = new ArrayList();
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                PropertyDescriptor propertyDescriptorM129138u = deserializedMemberScope.m129272s().m129094f().m129138u((ProtoBuf.Property) ((MessageLite) it.next()));
                if (propertyDescriptorM129138u != null) {
                    arrayList.add(propertyDescriptorM129138u);
                }
            }
            return arrayList;
        }
    }

    public DeserializedMemberScope(@NotNull DeserializationContext c14, @NotNull List<ProtoBuf.Function> functionList, @NotNull List<ProtoBuf.Property> propertyList, @NotNull List<ProtoBuf.TypeAlias> typeAliasList, @NotNull Function0<? extends Collection<Name>> classNames) {
        Intrinsics.checkNotNullParameter(c14, "c");
        Intrinsics.checkNotNullParameter(functionList, "functionList");
        Intrinsics.checkNotNullParameter(propertyList, "propertyList");
        Intrinsics.checkNotNullParameter(typeAliasList, "typeAliasList");
        Intrinsics.checkNotNullParameter(classNames, "classNames");
        this.f163635b = c14;
        this.f163636c = m129270q(functionList, propertyList, typeAliasList);
        this.f163637d = c14.m129096h().mo129359e(new C53272n(classNames));
        this.f163638e = c14.m129096h().mo129361g(new C53273o(this));
    }

    /* renamed from: k */
    public static final Set m129267k(Function0 function0) {
        return CollectionsKt.m123362v1((Iterable) function0.invoke());
    }

    /* renamed from: l */
    public static final Set m129268l(DeserializedMemberScope deserializedMemberScope) {
        Set<Name> setMo129246v = deserializedMemberScope.mo129246v();
        if (setMo129246v == null) {
            return null;
        }
        return C41082y.m123637m(C41082y.m123637m(deserializedMemberScope.m129273t(), deserializedMemberScope.f163636c.mo129293g()), setMo129246v);
    }

    /* renamed from: A */
    public boolean mo129238A(@NotNull SimpleFunctionDescriptor function) {
        Intrinsics.checkNotNullParameter(function, "function");
        return true;
    }

    @Override // kotlin.reflect.jvm.internal.impl.resolve.scopes.MemberScopeImpl, kotlin.reflect.jvm.internal.impl.resolve.scopes.MemberScope
    @NotNull
    /* renamed from: a */
    public Set<Name> mo125093a() {
        return this.f163636c.mo129287a();
    }

    @Override // kotlin.reflect.jvm.internal.impl.resolve.scopes.MemberScopeImpl, kotlin.reflect.jvm.internal.impl.resolve.scopes.MemberScope
    @NotNull
    /* renamed from: b */
    public Collection<SimpleFunctionDescriptor> mo125094b(@NotNull Name name, @NotNull LookupLocation location) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(location, "location");
        return this.f163636c.mo129288b(name, location);
    }

    @Override // kotlin.reflect.jvm.internal.impl.resolve.scopes.MemberScopeImpl, kotlin.reflect.jvm.internal.impl.resolve.scopes.MemberScope
    @NotNull
    /* renamed from: c */
    public Collection<PropertyDescriptor> mo125095c(@NotNull Name name, @NotNull LookupLocation location) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(location, "location");
        return this.f163636c.mo129289c(name, location);
    }

    @Override // kotlin.reflect.jvm.internal.impl.resolve.scopes.MemberScopeImpl, kotlin.reflect.jvm.internal.impl.resolve.scopes.MemberScope
    @NotNull
    /* renamed from: d */
    public Set<Name> mo125096d() {
        return this.f163636c.mo129290d();
    }

    @Override // kotlin.reflect.jvm.internal.impl.resolve.scopes.MemberScopeImpl, kotlin.reflect.jvm.internal.impl.resolve.scopes.MemberScope
    /* renamed from: e */
    public Set<Name> mo125097e() {
        return m129274u();
    }

    @Override // kotlin.reflect.jvm.internal.impl.resolve.scopes.MemberScopeImpl, kotlin.reflect.jvm.internal.impl.resolve.scopes.ResolutionScope
    /* renamed from: f */
    public ClassifierDescriptor mo125812f(@NotNull Name name, @NotNull LookupLocation location) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(location, "location");
        if (mo129276z(name)) {
            return m129271r(name);
        }
        if (this.f163636c.mo129293g().contains(name)) {
            return m129275y(name);
        }
        return null;
    }

    /* renamed from: j */
    public abstract void mo129242j(@NotNull Collection<DeclarationDescriptor> collection, @NotNull Function1<? super Name, Boolean> function1);

    @NotNull
    /* renamed from: m */
    public final Collection<DeclarationDescriptor> m129269m(@NotNull DescriptorKindFilter kindFilter, @NotNull Function1<? super Name, Boolean> nameFilter, @NotNull LookupLocation location) {
        Intrinsics.checkNotNullParameter(kindFilter, "kindFilter");
        Intrinsics.checkNotNullParameter(nameFilter, "nameFilter");
        Intrinsics.checkNotNullParameter(location, "location");
        ArrayList arrayList = new ArrayList(0);
        DescriptorKindFilter.Companion companion = DescriptorKindFilter.f163390c;
        if (kindFilter.m128950a(companion.m128960g())) {
            mo129242j(arrayList, nameFilter);
        }
        this.f163636c.mo129291e(arrayList, kindFilter, nameFilter, location);
        if (kindFilter.m128950a(companion.m128956c())) {
            for (Name name : m129273t()) {
                if (nameFilter.invoke(name).booleanValue()) {
                    kotlin.reflect.jvm.internal.impl.utils.CollectionsKt.m130023a(arrayList, m129271r(name));
                }
            }
        }
        if (kindFilter.m128950a(DescriptorKindFilter.f163390c.m128961h())) {
            for (Name name2 : this.f163636c.mo129293g()) {
                if (nameFilter.invoke(name2).booleanValue()) {
                    kotlin.reflect.jvm.internal.impl.utils.CollectionsKt.m130023a(arrayList, this.f163636c.mo129292f(name2));
                }
            }
        }
        return kotlin.reflect.jvm.internal.impl.utils.CollectionsKt.m130025c(arrayList);
    }

    /* renamed from: n */
    public void mo129243n(@NotNull Name name, @NotNull List<SimpleFunctionDescriptor> functions) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(functions, "functions");
    }

    /* renamed from: o */
    public void mo129244o(@NotNull Name name, @NotNull List<PropertyDescriptor> descriptors) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(descriptors, "descriptors");
    }

    @NotNull
    /* renamed from: p */
    public abstract ClassId mo129245p(@NotNull Name name);

    /* renamed from: q */
    public final InterfaceC41300a m129270q(List<ProtoBuf.Function> list, List<ProtoBuf.Property> list2, List<ProtoBuf.TypeAlias> list3) {
        return this.f163635b.m129091c().m129066g().mo129085d() ? new C41301b(this, list, list2, list3) : new OptimizedImplementation(this, list, list2, list3);
    }

    /* renamed from: r */
    public final ClassDescriptor m129271r(Name name) {
        return this.f163635b.m129091c().m129061b(mo129245p(name));
    }

    @NotNull
    /* renamed from: s */
    public final DeserializationContext m129272s() {
        return this.f163635b;
    }

    @NotNull
    /* renamed from: t */
    public final Set<Name> m129273t() {
        return (Set) StorageKt.m129397a(this.f163637d, this, f163634f[0]);
    }

    /* renamed from: u */
    public final Set<Name> m129274u() {
        return (Set) StorageKt.m129398b(this.f163638e, this, f163634f[1]);
    }

    /* renamed from: v */
    public abstract Set<Name> mo129246v();

    @NotNull
    /* renamed from: w */
    public abstract Set<Name> mo129247w();

    @NotNull
    /* renamed from: x */
    public abstract Set<Name> mo129248x();

    /* renamed from: y */
    public final TypeAliasDescriptor m129275y(Name name) {
        return this.f163636c.mo129292f(name);
    }

    /* renamed from: z */
    public boolean mo129276z(@NotNull Name name) {
        Intrinsics.checkNotNullParameter(name, "name");
        return m129273t().contains(name);
    }
}
