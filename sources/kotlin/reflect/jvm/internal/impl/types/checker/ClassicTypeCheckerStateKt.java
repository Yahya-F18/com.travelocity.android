package kotlin.reflect.jvm.internal.impl.types.checker;

import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.types.TypeCheckerState;
import kotlin.reflect.jvm.internal.impl.types.checker.KotlinTypePreparator;
import kotlin.reflect.jvm.internal.impl.types.checker.KotlinTypeRefiner;
import org.jetbrains.annotations.NotNull;

/* compiled from: ClassicTypeCheckerState.kt */
/* loaded from: classes11.dex */
public final class ClassicTypeCheckerStateKt {
    @NotNull
    /* renamed from: a */
    public static final TypeCheckerState m129732a(boolean z14, boolean z15, @NotNull ClassicTypeSystemContext typeSystemContext, @NotNull KotlinTypePreparator kotlinTypePreparator, @NotNull KotlinTypeRefiner kotlinTypeRefiner) {
        Intrinsics.checkNotNullParameter(typeSystemContext, "typeSystemContext");
        Intrinsics.checkNotNullParameter(kotlinTypePreparator, "kotlinTypePreparator");
        Intrinsics.checkNotNullParameter(kotlinTypeRefiner, "kotlinTypeRefiner");
        return new TypeCheckerState(z14, z15, true, typeSystemContext, kotlinTypePreparator, kotlinTypeRefiner);
    }

    /* renamed from: b */
    public static /* synthetic */ TypeCheckerState m129733b(boolean z14, boolean z15, ClassicTypeSystemContext classicTypeSystemContext, KotlinTypePreparator kotlinTypePreparator, KotlinTypeRefiner kotlinTypeRefiner, int i14, Object obj) {
        if ((i14 & 2) != 0) {
            z15 = true;
        }
        if ((i14 & 4) != 0) {
            classicTypeSystemContext = SimpleClassicTypeSystemContext.f163898a;
        }
        if ((i14 & 8) != 0) {
            kotlinTypePreparator = KotlinTypePreparator.Default.f163876a;
        }
        if ((i14 & 16) != 0) {
            kotlinTypeRefiner = KotlinTypeRefiner.Default.f163877a;
        }
        return m129732a(z14, z15, classicTypeSystemContext, kotlinTypePreparator, kotlinTypeRefiner);
    }
}
