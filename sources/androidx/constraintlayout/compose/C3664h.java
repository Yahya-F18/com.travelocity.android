package androidx.constraintlayout.compose;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: ConstrainScope.kt */
@Metadata(m122959d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\f\b\u0002\u0018\u00002\u00020\u0001B)\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0018\u0010\b\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u00050\u0004¢\u0006\u0004\b\t\u0010\nR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u000b\u0010\f\u001a\u0004\b\r\u0010\u000eR)\u0010\b\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u00050\u00048\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012¨\u0006\u0013"}, m122960d2 = {"Landroidx/constraintlayout/compose/h;", "Landroidx/constraintlayout/compose/d;", "", "id", "", "Lkotlin/Function1;", "Landroidx/constraintlayout/compose/n0;", "", "tasks", "<init>", "(Ljava/lang/Object;Ljava/util/List;)V", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/Object;", "getId", "()Ljava/lang/Object;", "b", "Ljava/util/List;", "getTasks", "()Ljava/util/List;", "compose_release"}, m122961k = 1, m122962mv = {1, 5, 1}, m122964xi = 48)
/* renamed from: androidx.constraintlayout.compose.h */
/* loaded from: classes.dex */
public final class C3664h implements InterfaceC3656d {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final Object id;

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final List<Function1<C3677n0, Unit>> tasks;

    public C3664h(@NotNull Object id4, @NotNull List<Function1<C3677n0, Unit>> tasks) {
        Intrinsics.checkNotNullParameter(id4, "id");
        Intrinsics.checkNotNullParameter(tasks, "tasks");
        this.id = id4;
        this.tasks = tasks;
    }
}
