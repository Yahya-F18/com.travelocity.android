package kotlin.reflect.jvm.internal.impl.builtins.functions;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.collections.C41063f;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.jvm.internal.impl.builtins.functions.FunctionTypeKind;
import kotlin.reflect.jvm.internal.impl.name.FqName;
import kotlin.text.C41405k;
import org.jetbrains.annotations.NotNull;

/* compiled from: FunctionTypeKindExtractor.kt */
@SourceDebugExtension
/* loaded from: classes11.dex */
public final class FunctionTypeKindExtractor {

    /* renamed from: c */
    @NotNull
    public static final Companion f160884c = new Companion(null);

    /* renamed from: d */
    @NotNull
    public static final FunctionTypeKindExtractor f160885d = new FunctionTypeKindExtractor(C41063f.m123530q(FunctionTypeKind.Function.f160880e, FunctionTypeKind.SuspendFunction.f160883e, FunctionTypeKind.KFunction.f160881e, FunctionTypeKind.KSuspendFunction.f160882e));

    /* renamed from: a */
    @NotNull
    public final List<FunctionTypeKind> f160886a;

    /* renamed from: b */
    @NotNull
    public final Map<FqName, List<FunctionTypeKind>> f160887b;

    /* compiled from: FunctionTypeKindExtractor.kt */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        /* renamed from: a */
        public final FunctionTypeKindExtractor m124696a() {
            return FunctionTypeKindExtractor.f160885d;
        }

        private Companion() {
        }
    }

    /* compiled from: FunctionTypeKindExtractor.kt */
    public static final class KindWithArity {

        /* renamed from: a */
        @NotNull
        public final FunctionTypeKind f160888a;

        /* renamed from: b */
        public final int f160889b;

        public KindWithArity(@NotNull FunctionTypeKind kind, int i14) {
            Intrinsics.checkNotNullParameter(kind, "kind");
            this.f160888a = kind;
            this.f160889b = i14;
        }

        @NotNull
        /* renamed from: a */
        public final FunctionTypeKind m124697a() {
            return this.f160888a;
        }

        /* renamed from: b */
        public final int m124698b() {
            return this.f160889b;
        }

        @NotNull
        /* renamed from: c */
        public final FunctionTypeKind m124699c() {
            return this.f160888a;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof KindWithArity)) {
                return false;
            }
            KindWithArity kindWithArity = (KindWithArity) obj;
            return Intrinsics.m123810e(this.f160888a, kindWithArity.f160888a) && this.f160889b == kindWithArity.f160889b;
        }

        public int hashCode() {
            return (this.f160888a.hashCode() * 31) + Integer.hashCode(this.f160889b);
        }

        @NotNull
        public String toString() {
            return "KindWithArity(kind=" + this.f160888a + ", arity=" + this.f160889b + ')';
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public FunctionTypeKindExtractor(@NotNull List<? extends FunctionTypeKind> kinds) {
        Intrinsics.checkNotNullParameter(kinds, "kinds");
        this.f160886a = kinds;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Object obj : kinds) {
            FqName fqNameM124690b = ((FunctionTypeKind) obj).m124690b();
            Object arrayList = linkedHashMap.get(fqNameM124690b);
            if (arrayList == null) {
                arrayList = new ArrayList();
                linkedHashMap.put(fqNameM124690b, arrayList);
            }
            ((List) arrayList).add(obj);
        }
        this.f160887b = linkedHashMap;
    }

    /* renamed from: b */
    public final FunctionTypeKind m124693b(@NotNull FqName packageFqName, @NotNull String className) {
        Intrinsics.checkNotNullParameter(packageFqName, "packageFqName");
        Intrinsics.checkNotNullParameter(className, "className");
        KindWithArity kindWithArityM124694c = m124694c(packageFqName, className);
        if (kindWithArityM124694c != null) {
            return kindWithArityM124694c.m124699c();
        }
        return null;
    }

    /* renamed from: c */
    public final KindWithArity m124694c(@NotNull FqName packageFqName, @NotNull String className) {
        Intrinsics.checkNotNullParameter(packageFqName, "packageFqName");
        Intrinsics.checkNotNullParameter(className, "className");
        List<FunctionTypeKind> list = this.f160887b.get(packageFqName);
        if (list == null) {
            return null;
        }
        for (FunctionTypeKind functionTypeKind : list) {
            if (C41405k.m130413P(className, functionTypeKind.m124689a(), false, 2, null)) {
                String strSubstring = className.substring(functionTypeKind.m124689a().length());
                Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
                Integer numM124695d = m124695d(strSubstring);
                if (numM124695d != null) {
                    return new KindWithArity(functionTypeKind, numM124695d.intValue());
                }
            }
        }
        return null;
    }

    /* renamed from: d */
    public final Integer m124695d(String str) {
        if (str.length() == 0) {
            return null;
        }
        int length = str.length();
        int i14 = 0;
        for (int i15 = 0; i15 < length; i15++) {
            int iCharAt = str.charAt(i15) - '0';
            if (iCharAt < 0 || iCharAt >= 10) {
                return null;
            }
            i14 = (i14 * 10) + iCharAt;
        }
        return Integer.valueOf(i14);
    }
}
