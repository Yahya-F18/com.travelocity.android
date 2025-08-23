package androidx.compose.p019ui.graphics.vector;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;
import p226f1.InterfaceC26244f;

/* compiled from: Vector.kt */
@Metadata(m122959d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003J\r\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0003J\u0013\u0010\u0007\u001a\u00020\u0004*\u00020\u0006H&¢\u0006\u0004\b\u0007\u0010\bR0\u0010\u000f\u001a\u0010\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u0004\u0018\u00010\t8\u0010@\u0010X\u0090\u000e¢\u0006\u0012\n\u0004\b\u0007\u0010\n\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000e\u0082\u0001\u0003\u0010\u0011\u0012¨\u0006\u0013"}, m122960d2 = {"Landroidx/compose/ui/graphics/vector/c;", "", "<init>", "()V", "", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Lf1/f;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lf1/f;)V", "Lkotlin/Function1;", "Lkotlin/jvm/functions/Function1;", "b", "()Lkotlin/jvm/functions/Function1;", "d", "(Lkotlin/jvm/functions/Function1;)V", "invalidateListener", "Landroidx/compose/ui/graphics/vector/a;", "Landroidx/compose/ui/graphics/vector/b;", "Landroidx/compose/ui/graphics/vector/VectorComponent;", "ui_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
/* renamed from: androidx.compose.ui.graphics.vector.c */
/* loaded from: classes.dex */
public abstract class AbstractC3236c {

    /* renamed from: a, reason: from kotlin metadata */
    public Function1<? super AbstractC3236c, Unit> invalidateListener;

    public /* synthetic */ AbstractC3236c(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    /* renamed from: a */
    public abstract void mo13619a(@NotNull InterfaceC26244f interfaceC26244f);

    /* renamed from: b */
    public Function1<AbstractC3236c, Unit> mo13645b() {
        return this.invalidateListener;
    }

    /* renamed from: c */
    public final void m13689c() {
        Function1<AbstractC3236c, Unit> function1Mo13645b = mo13645b();
        if (function1Mo13645b != null) {
            function1Mo13645b.invoke(this);
        }
    }

    /* renamed from: d */
    public void mo13646d(Function1<? super AbstractC3236c, Unit> function1) {
        this.invalidateListener = function1;
    }

    public AbstractC3236c() {
    }
}
