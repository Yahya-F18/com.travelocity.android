package kotlin.reflect.jvm.internal.impl.builtins.jvm;

import java.util.List;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.CollectionsKt;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.KProperty;
import kotlin.reflect.jvm.internal.impl.builtins.KotlinBuiltIns;
import kotlin.reflect.jvm.internal.impl.descriptors.ModuleDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.deserialization.AdditionalClassPartsProvider;
import kotlin.reflect.jvm.internal.impl.descriptors.deserialization.ClassDescriptorFactory;
import kotlin.reflect.jvm.internal.impl.descriptors.deserialization.PlatformDependentDeclarationFilter;
import kotlin.reflect.jvm.internal.impl.descriptors.impl.ModuleDescriptorImpl;
import kotlin.reflect.jvm.internal.impl.storage.NotNullLazyValue;
import kotlin.reflect.jvm.internal.impl.storage.StorageKt;
import kotlin.reflect.jvm.internal.impl.storage.StorageManager;
import org.jetbrains.annotations.NotNull;
import qu3.C63208c;
import qu3.C63209d;
import qu3.C63210e;

/* compiled from: JvmBuiltIns.kt */
@SourceDebugExtension
/* loaded from: classes11.dex */
public final class JvmBuiltIns extends KotlinBuiltIns {

    /* renamed from: k */
    public static final /* synthetic */ KProperty<Object>[] f160923k = {Reflection.m123848l(new PropertyReference1Impl(Reflection.m123839c(JvmBuiltIns.class), "customizer", "getCustomizer()Lorg/jetbrains/kotlin/builtins/jvm/JvmBuiltInsCustomizer;"))};

    /* renamed from: h */
    @NotNull
    public final Kind f160924h;

    /* renamed from: i */
    public Function0<Settings> f160925i;

    /* renamed from: j */
    @NotNull
    public final NotNullLazyValue f160926j;

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* compiled from: JvmBuiltIns.kt */
    public static final class Kind {

        /* renamed from: d */
        public static final Kind f160927d = new Kind("FROM_DEPENDENCIES", 0);

        /* renamed from: e */
        public static final Kind f160928e = new Kind("FROM_CLASS_LOADER", 1);

        /* renamed from: f */
        public static final Kind f160929f = new Kind("FALLBACK", 2);

        /* renamed from: g */
        public static final /* synthetic */ Kind[] f160930g;

        /* renamed from: h */
        public static final /* synthetic */ EnumEntries f160931h;

        static {
            Kind[] kindArrM124749a = m124749a();
            f160930g = kindArrM124749a;
            f160931h = EnumEntriesKt.m123683a(kindArrM124749a);
        }

        public Kind(String str, int i14) {
        }

        /* renamed from: a */
        public static final /* synthetic */ Kind[] m124749a() {
            return new Kind[]{f160927d, f160928e, f160929f};
        }

        public static Kind valueOf(String str) {
            return (Kind) Enum.valueOf(Kind.class, str);
        }

        public static Kind[] values() {
            return (Kind[]) f160930g.clone();
        }
    }

    /* compiled from: JvmBuiltIns.kt */
    public static final class Settings {

        /* renamed from: a */
        @NotNull
        public final ModuleDescriptor f160932a;

        /* renamed from: b */
        public final boolean f160933b;

        public Settings(@NotNull ModuleDescriptor ownerModuleDescriptor, boolean z14) {
            Intrinsics.checkNotNullParameter(ownerModuleDescriptor, "ownerModuleDescriptor");
            this.f160932a = ownerModuleDescriptor;
            this.f160933b = z14;
        }

        @NotNull
        /* renamed from: a */
        public final ModuleDescriptor m124750a() {
            return this.f160932a;
        }

        /* renamed from: b */
        public final boolean m124751b() {
            return this.f160933b;
        }
    }

    /* compiled from: JvmBuiltIns.kt */
    public /* synthetic */ class WhenMappings {

        /* renamed from: a */
        public static final /* synthetic */ int[] f160934a;

        static {
            int[] iArr = new int[Kind.values().length];
            try {
                iArr[Kind.f160927d.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[Kind.f160928e.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[Kind.f160929f.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            f160934a = iArr;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public JvmBuiltIns(@NotNull StorageManager storageManager, @NotNull Kind kind) {
        super(storageManager);
        Intrinsics.checkNotNullParameter(storageManager, "storageManager");
        Intrinsics.checkNotNullParameter(kind, "kind");
        this.f160924h = kind;
        this.f160926j = storageManager.mo129359e(new C63208c(this, storageManager));
        int i14 = WhenMappings.f160934a[kind.ordinal()];
        if (i14 != 1) {
            if (i14 == 2) {
                m124571f(false);
            } else {
                if (i14 != 3) {
                    throw new NoWhenBranchMatchedException();
                }
                m124571f(true);
            }
        }
    }

    /* renamed from: I0 */
    public static final JvmBuiltInsCustomizer m124742I0(JvmBuiltIns jvmBuiltIns, StorageManager storageManager) {
        ModuleDescriptorImpl moduleDescriptorImplM124583r = jvmBuiltIns.m124583r();
        Intrinsics.checkNotNullExpressionValue(moduleDescriptorImplM124583r, "getBuiltInsModule(...)");
        return new JvmBuiltInsCustomizer(moduleDescriptorImplM124583r, storageManager, new C63210e(jvmBuiltIns));
    }

    /* renamed from: J0 */
    public static final Settings m124743J0(JvmBuiltIns jvmBuiltIns) {
        Function0<Settings> function0 = jvmBuiltIns.f160925i;
        if (function0 == null) {
            throw new AssertionError("JvmBuiltins instance has not been initialized properly");
        }
        Settings settingsInvoke = function0.invoke();
        jvmBuiltIns.f160925i = null;
        return settingsInvoke;
    }

    /* renamed from: N0 */
    public static final Settings m124744N0(ModuleDescriptor moduleDescriptor, boolean z14) {
        return new Settings(moduleDescriptor, z14);
    }

    @Override // kotlin.reflect.jvm.internal.impl.builtins.KotlinBuiltIns
    @NotNull
    /* renamed from: K0, reason: merged with bridge method [inline-methods] */
    public List<ClassDescriptorFactory> mo124587v() {
        Iterable<ClassDescriptorFactory> iterableMo124587v = super.mo124587v();
        Intrinsics.checkNotNullExpressionValue(iterableMo124587v, "getClassDescriptorFactories(...)");
        StorageManager storageManagerM124565U = m124565U();
        Intrinsics.checkNotNullExpressionValue(storageManagerM124565U, "getStorageManager(...)");
        ModuleDescriptorImpl moduleDescriptorImplM124583r = m124583r();
        Intrinsics.checkNotNullExpressionValue(moduleDescriptorImplM124583r, "getBuiltInsModule(...)");
        return CollectionsKt.m123318U0(iterableMo124587v, new JvmBuiltInClassDescriptorFactory(storageManagerM124565U, moduleDescriptorImplM124583r, null, 4, null));
    }

    @NotNull
    /* renamed from: L0 */
    public final JvmBuiltInsCustomizer m124746L0() {
        return (JvmBuiltInsCustomizer) StorageKt.m129397a(this.f160926j, this, f160923k[0]);
    }

    @Override // kotlin.reflect.jvm.internal.impl.builtins.KotlinBuiltIns
    @NotNull
    /* renamed from: M */
    public PlatformDependentDeclarationFilter mo124560M() {
        return m124746L0();
    }

    /* renamed from: M0 */
    public final void m124747M0(@NotNull ModuleDescriptor moduleDescriptor, boolean z14) {
        Intrinsics.checkNotNullParameter(moduleDescriptor, "moduleDescriptor");
        m124748O0(new C63209d(moduleDescriptor, z14));
    }

    /* renamed from: O0 */
    public final void m124748O0(@NotNull Function0<Settings> computation) {
        Intrinsics.checkNotNullParameter(computation, "computation");
        this.f160925i = computation;
    }

    @Override // kotlin.reflect.jvm.internal.impl.builtins.KotlinBuiltIns
    @NotNull
    /* renamed from: g */
    public AdditionalClassPartsProvider mo124572g() {
        return m124746L0();
    }
}
