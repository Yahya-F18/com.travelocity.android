package androidx.compose.p019ui.layout;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;

/* compiled from: AlignmentLine.kt */
@Metadata(m122959d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\b7\u0018\u0000 \n2\u00020\u0001:\u0001\u0007B#\b\u0004\u0012\u0018\u0010\u0004\u001a\u0014\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\u0002¢\u0006\u0004\b\u0005\u0010\u0006R,\u0010\u0004\u001a\u0014\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\u00028\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u0007\u0010\b\u001a\u0004\b\u0007\u0010\t\u0082\u0001\u0001\u000b¨\u0006\f"}, m122960d2 = {"Landroidx/compose/ui/layout/a;", "", "Lkotlin/Function2;", "", "merger", "<init>", "(Lkotlin/jvm/functions/Function2;)V", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lkotlin/jvm/functions/Function2;", "()Lkotlin/jvm/functions/Function2;", "b", "Landroidx/compose/ui/layout/q;", "ui_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
/* renamed from: androidx.compose.ui.layout.a */
/* loaded from: classes.dex */
public abstract class AbstractC3290a {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final Function2<Integer, Integer, Integer> merger;

    public /* synthetic */ AbstractC3290a(Function2 function2, DefaultConstructorMarker defaultConstructorMarker) {
        this(function2);
    }

    @NotNull
    /* renamed from: a */
    public final Function2<Integer, Integer, Integer> m13967a() {
        return this.merger;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public AbstractC3290a(Function2<? super Integer, ? super Integer, Integer> function2) {
        this.merger = function2;
    }
}
