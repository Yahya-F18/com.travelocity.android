package androidx.compose.foundation.draganddrop;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import p050c1.C7329b;
import p050c1.C7333f;
import p050c1.InterfaceC7331d;
import p050c1.InterfaceC7334g;
import p501p1.AbstractC59275j;

/* compiled from: DragAndDropTarget.kt */
@Metadata(m122959d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0003\u0018\u00002\u00020\u0001B2\u0012!\u0010\b\u001a\u001d\u0012\u0013\u0012\u00110\u0003¢\u0006\f\b\u0004\u0012\b\b\u0005\u0012\u0004\b\b(\u0006\u0012\u0004\u0012\u00020\u00070\u0002\u0012\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\u000e\u001a\u00020\rH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ8\u0010\u0010\u001a\u00020\r2!\u0010\b\u001a\u001d\u0012\u0013\u0012\u00110\u0003¢\u0006\f\b\u0004\u0012\b\b\u0005\u0012\u0004\b\b(\u0006\u0012\u0004\u0012\u00020\u00070\u00022\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u0010\u0010\fJ\u000f\u0010\u0011\u001a\u00020\rH\u0016¢\u0006\u0004\b\u0011\u0010\u000fJ\u000f\u0010\u0012\u001a\u00020\rH\u0002¢\u0006\u0004\b\u0012\u0010\u000fR1\u0010\b\u001a\u001d\u0012\u0013\u0012\u00110\u0003¢\u0006\f\b\u0004\u0012\b\b\u0005\u0012\u0004\b\b(\u0006\u0012\u0004\u0012\u00020\u00070\u00028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0013\u0010\u0014R\u0016\u0010\n\u001a\u00020\t8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016R\u0018\u0010\u001a\u001a\u0004\u0018\u00010\u00178\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0018\u0010\u0019¨\u0006\u001b"}, m122960d2 = {"Landroidx/compose/foundation/draganddrop/d;", "Lp1/j;", "Lkotlin/Function1;", "Lc1/b;", "Lkotlin/ParameterName;", "name", "event", "", "shouldStartDragAndDrop", "Lc1/g;", "target", "<init>", "(Lkotlin/jvm/functions/Function1;Lc1/g;)V", "", "onAttach", "()V", "J1", "onDetach", "I1", "d", "Lkotlin/jvm/functions/Function1;", "e", "Lc1/g;", "Lc1/d;", PhoneLaunchActivity.TAG, "Lc1/d;", "dragAndDropNode", "foundation_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: androidx.compose.foundation.draganddrop.d */
/* loaded from: classes.dex */
public final class C1880d extends AbstractC59275j {

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public Function1<? super C7329b, Boolean> shouldStartDragAndDrop;

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public InterfaceC7334g target;

    /* renamed from: f, reason: from kotlin metadata */
    public InterfaceC7331d dragAndDropNode;

    /* compiled from: DragAndDropTarget.kt */
    @Metadata(m122959d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m122960d2 = {"Lc1/b;", "it", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lc1/b;)Ljava/lang/Boolean;"}, m122961k = 3, m122962mv = {1, 8, 0})
    /* renamed from: androidx.compose.foundation.draganddrop.d$a */
    public static final class a extends Lambda implements Function1<C7329b, Boolean> {
        public a() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        @NotNull
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Boolean invoke(@NotNull C7329b c7329b) {
            return (Boolean) C1880d.this.shouldStartDragAndDrop.invoke(c7329b);
        }
    }

    public C1880d(@NotNull Function1<? super C7329b, Boolean> function1, @NotNull InterfaceC7334g interfaceC7334g) {
        this.shouldStartDragAndDrop = function1;
        this.target = interfaceC7334g;
    }

    /* renamed from: I1 */
    public final void m6768I1() {
        this.dragAndDropNode = (InterfaceC7331d) delegate(C7333f.m30894b(new a(), this.target));
    }

    /* renamed from: J1 */
    public final void m6769J1(@NotNull Function1<? super C7329b, Boolean> shouldStartDragAndDrop, @NotNull InterfaceC7334g target) {
        this.shouldStartDragAndDrop = shouldStartDragAndDrop;
        if (Intrinsics.m123810e(target, this.target)) {
            return;
        }
        InterfaceC7331d interfaceC7331d = this.dragAndDropNode;
        if (interfaceC7331d != null) {
            undelegate(interfaceC7331d);
        }
        this.target = target;
        m6768I1();
    }

    @Override // androidx.compose.p019ui.Modifier.AbstractC3066a
    public void onAttach() {
        m6768I1();
    }

    @Override // androidx.compose.p019ui.Modifier.AbstractC3066a
    public void onDetach() {
        InterfaceC7331d interfaceC7331d = this.dragAndDropNode;
        Intrinsics.m123812g(interfaceC7331d);
        undelegate(interfaceC7331d);
    }
}
