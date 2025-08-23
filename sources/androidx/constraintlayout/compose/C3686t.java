package androidx.constraintlayout.compose;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.LocalStatePropertyMutation;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import p608t2.C71362a;

/* compiled from: ConstrainScope.kt */
@Metadata(m122959d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0002\u0018\u00002\u00020\u0001B1\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0018\u0010\n\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\t0\u00070\u0006¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\bH\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013¨\u0006\u0014"}, m122960d2 = {"Landroidx/constraintlayout/compose/t;", "Landroidx/constraintlayout/compose/c;", "", "id", "", LocalStatePropertyMutation.JSON_PROPERTY_INDEX, "", "Lkotlin/Function1;", "Landroidx/constraintlayout/compose/n0;", "", "tasks", "<init>", "(Ljava/lang/Object;ILjava/util/List;)V", "state", "Lt2/a;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Landroidx/constraintlayout/compose/n0;)Lt2/a;", "Ljava/lang/Object;", "getId", "()Ljava/lang/Object;", "compose_release"}, m122961k = 1, m122962mv = {1, 5, 1}, m122964xi = 48)
/* renamed from: androidx.constraintlayout.compose.t */
/* loaded from: classes.dex */
public final class C3686t extends AbstractC3654c {

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public final Object id;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3686t(@NotNull Object id4, int i14, @NotNull List<Function1<C3677n0, Unit>> tasks) {
        super(tasks, i14);
        Intrinsics.checkNotNullParameter(id4, "id");
        Intrinsics.checkNotNullParameter(tasks, "tasks");
        this.id = id4;
    }

    @Override // androidx.constraintlayout.compose.AbstractC3654c
    @NotNull
    /* renamed from: c */
    public C71362a mo15624c(@NotNull C3677n0 state) {
        Intrinsics.checkNotNullParameter(state, "state");
        C71362a c71362aM223233c = state.m223233c(this.id);
        Intrinsics.checkNotNullExpressionValue(c71362aM223233c, "state.constraints(id)");
        return c71362aM223233c;
    }
}
