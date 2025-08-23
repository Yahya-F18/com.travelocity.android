package kotlin.reflect.jvm.internal.impl.types.checker;

import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.resolve.OverridingUtil;
import kotlin.reflect.jvm.internal.impl.types.AbstractTypeChecker;
import kotlin.reflect.jvm.internal.impl.types.KotlinType;
import kotlin.reflect.jvm.internal.impl.types.TypeCheckerState;
import kotlin.reflect.jvm.internal.impl.types.UnwrappedType;
import kotlin.reflect.jvm.internal.impl.types.checker.KotlinTypePreparator;
import org.jetbrains.annotations.NotNull;

/* compiled from: NewKotlinTypeChecker.kt */
/* loaded from: classes11.dex */
public final class NewKotlinTypeCheckerImpl implements NewKotlinTypeChecker {

    /* renamed from: c */
    @NotNull
    public final KotlinTypeRefiner f163893c;

    /* renamed from: d */
    @NotNull
    public final KotlinTypePreparator f163894d;

    /* renamed from: e */
    @NotNull
    public final OverridingUtil f163895e;

    public NewKotlinTypeCheckerImpl(@NotNull KotlinTypeRefiner kotlinTypeRefiner, @NotNull KotlinTypePreparator kotlinTypePreparator) {
        Intrinsics.checkNotNullParameter(kotlinTypeRefiner, "kotlinTypeRefiner");
        Intrinsics.checkNotNullParameter(kotlinTypePreparator, "kotlinTypePreparator");
        this.f163893c = kotlinTypeRefiner;
        this.f163894d = kotlinTypePreparator;
        OverridingUtil overridingUtilM128662m = OverridingUtil.m128662m(mo129844c());
        Intrinsics.checkNotNullExpressionValue(overridingUtilM128662m, "createWithTypeRefiner(...)");
        this.f163895e = overridingUtilM128662m;
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.checker.KotlinTypeChecker
    /* renamed from: a */
    public boolean mo129807a(@NotNull KotlinType a14, @NotNull KotlinType b14) {
        Intrinsics.checkNotNullParameter(a14, "a");
        Intrinsics.checkNotNullParameter(b14, "b");
        return m129846e(ClassicTypeCheckerStateKt.m129733b(false, false, null, m129847f(), mo129844c(), 6, null), a14.mo129532P0(), b14.mo129532P0());
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.checker.NewKotlinTypeChecker
    @NotNull
    /* renamed from: b */
    public OverridingUtil mo129843b() {
        return this.f163895e;
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.checker.NewKotlinTypeChecker
    @NotNull
    /* renamed from: c */
    public KotlinTypeRefiner mo129844c() {
        return this.f163893c;
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.checker.KotlinTypeChecker
    /* renamed from: d */
    public boolean mo129808d(@NotNull KotlinType subtype, @NotNull KotlinType supertype) {
        Intrinsics.checkNotNullParameter(subtype, "subtype");
        Intrinsics.checkNotNullParameter(supertype, "supertype");
        return m129848g(ClassicTypeCheckerStateKt.m129733b(true, false, null, m129847f(), mo129844c(), 6, null), subtype.mo129532P0(), supertype.mo129532P0());
    }

    /* renamed from: e */
    public final boolean m129846e(@NotNull TypeCheckerState typeCheckerState, @NotNull UnwrappedType a14, @NotNull UnwrappedType b14) {
        Intrinsics.checkNotNullParameter(typeCheckerState, "<this>");
        Intrinsics.checkNotNullParameter(a14, "a");
        Intrinsics.checkNotNullParameter(b14, "b");
        return AbstractTypeChecker.f163732a.m129434m(typeCheckerState, a14, b14);
    }

    @NotNull
    /* renamed from: f */
    public KotlinTypePreparator m129847f() {
        return this.f163894d;
    }

    /* renamed from: g */
    public final boolean m129848g(@NotNull TypeCheckerState typeCheckerState, @NotNull UnwrappedType subType, @NotNull UnwrappedType superType) {
        Intrinsics.checkNotNullParameter(typeCheckerState, "<this>");
        Intrinsics.checkNotNullParameter(subType, "subType");
        Intrinsics.checkNotNullParameter(superType, "superType");
        return AbstractTypeChecker.m129424v(AbstractTypeChecker.f163732a, typeCheckerState, subType, superType, false, 8, null);
    }

    public /* synthetic */ NewKotlinTypeCheckerImpl(KotlinTypeRefiner kotlinTypeRefiner, KotlinTypePreparator kotlinTypePreparator, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this(kotlinTypeRefiner, (i14 & 2) != 0 ? KotlinTypePreparator.Default.f163876a : kotlinTypePreparator);
    }
}
