package p050c1;

import androidx.compose.p019ui.Modifier;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import p461o1.C56809a;
import p501p1.C59269h;
import p501p1.C59286m1;
import p501p1.EnumC59280k1;
import p501p1.InterfaceC59283l1;

/* compiled from: DragAndDropNode.kt */
@Metadata(m122959d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u000b\n\u0002\u0010\u0000\n\u0002\b\u000e\b\u0000\u0018\u0000 )2\u00020\u00012\u00020\u00022\u00020\u0003:\u0001*B,\u0012#\u0010\n\u001a\u001f\u0012\u0013\u0012\u00110\u0005¢\u0006\f\b\u0006\u0012\b\b\u0007\u0012\u0004\b\b(\b\u0012\u0006\u0012\u0004\u0018\u00010\t0\u0004¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\u000e\u001a\u00020\rH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u0017\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0010\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0012\u0010\u0013J\u0017\u0010\u0014\u001a\u00020\r2\u0006\u0010\b\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0014\u0010\u0015J\u0017\u0010\u0016\u001a\u00020\r2\u0006\u0010\b\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0016\u0010\u0015J\u0017\u0010\u0017\u001a\u00020\r2\u0006\u0010\b\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0017\u0010\u0015J\u0017\u0010\u0018\u001a\u00020\r2\u0006\u0010\b\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0018\u0010\u0015J\u0017\u0010\u0019\u001a\u00020\u00112\u0006\u0010\b\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0019\u0010\u0013J\u0017\u0010\u001a\u001a\u00020\r2\u0006\u0010\b\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u001a\u0010\u0015R1\u0010\n\u001a\u001f\u0012\u0013\u0012\u00110\u0005¢\u0006\f\b\u0006\u0012\b\b\u0007\u0012\u0004\b\b(\b\u0012\u0006\u0012\u0004\u0018\u00010\t0\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010\u001cR\u001a\u0010\"\u001a\u00020\u001d8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b \u0010!R\u0018\u0010%\u001a\u0004\u0018\u00010\u00038\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b#\u0010$R\u0018\u0010(\u001a\u0004\u0018\u00010\t8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b&\u0010'¨\u0006+"}, m122960d2 = {"Lc1/e;", "Landroidx/compose/ui/Modifier$a;", "Lp1/l1;", "Lc1/d;", "Lkotlin/Function1;", "Lc1/b;", "Lkotlin/ParameterName;", "name", "event", "Lc1/g;", "onDragAndDropStart", "<init>", "(Lkotlin/jvm/functions/Function1;)V", "", "onDetach", "()V", "startEvent", "", "H1", "(Lc1/b;)Z", "s0", "(Lc1/b;)V", "j1", "v1", "A0", "p1", "G1", "d", "Lkotlin/jvm/functions/Function1;", "", "e", "Ljava/lang/Object;", "B0", "()Ljava/lang/Object;", "traverseKey", PhoneLaunchActivity.TAG, "Lc1/d;", "lastChildDragAndDropModifierNode", "g", "Lc1/g;", "thisDragAndDropTarget", "h", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "ui_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: c1.e */
/* loaded from: classes.dex */
public final class C7332e extends Modifier.AbstractC3066a implements InterfaceC59283l1, InterfaceC7331d {

    /* renamed from: i */
    public static final int f38023i = 8;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final Function1<C7329b, InterfaceC7334g> onDragAndDropStart;

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public final Object traverseKey = Companion.C89339a.f38028a;

    /* renamed from: f, reason: from kotlin metadata */
    public InterfaceC7331d lastChildDragAndDropModifierNode;

    /* renamed from: g, reason: from kotlin metadata */
    public InterfaceC7334g thisDragAndDropTarget;

    /* compiled from: DragAndDropNode.kt */
    @Metadata(m122959d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m122960d2 = {"Lc1/e;", "currentNode", "Lp1/k1;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lc1/e;)Lp1/k1;"}, m122961k = 3, m122962mv = {1, 8, 0})
    @SourceDebugExtension
    /* renamed from: c1.e$b */
    public static final class b extends Lambda implements Function1<C7332e, EnumC59280k1> {

        /* renamed from: d */
        public final /* synthetic */ C7329b f38029d;

        /* renamed from: e */
        public final /* synthetic */ C7332e f38030e;

        /* renamed from: f */
        public final /* synthetic */ Ref.BooleanRef f38031f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(C7329b c7329b, C7332e c7332e, Ref.BooleanRef booleanRef) {
            super(1);
            this.f38029d = c7329b;
            this.f38030e = c7332e;
            this.f38031f = booleanRef;
        }

        @Override // kotlin.jvm.functions.Function1
        @NotNull
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final EnumC59280k1 invoke(@NotNull C7332e c7332e) {
            if (!c7332e.getIsAttached()) {
                return EnumC59280k1.SkipSubtreeAndContinueTraversal;
            }
            if (!(c7332e.thisDragAndDropTarget == null)) {
                C56809a.m177183b("DragAndDropTarget self reference must be null at the start of a drag and drop session");
            }
            c7332e.thisDragAndDropTarget = (InterfaceC7334g) c7332e.onDragAndDropStart.invoke(this.f38029d);
            boolean z14 = c7332e.thisDragAndDropTarget != null;
            if (z14) {
                C59269h.m185272n(this.f38030e).getDragAndDropManager().mo14842b(c7332e);
            }
            Ref.BooleanRef booleanRef = this.f38031f;
            booleanRef.f160321d = booleanRef.f160321d || z14;
            return EnumC59280k1.ContinueTraversal;
        }
    }

    /* compiled from: DragAndDropNode.kt */
    @Metadata(m122959d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m122960d2 = {"Lc1/e;", "currentNode", "Lp1/k1;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lc1/e;)Lp1/k1;"}, m122961k = 3, m122962mv = {1, 8, 0})
    /* renamed from: c1.e$c */
    public static final class c extends Lambda implements Function1<C7332e, EnumC59280k1> {

        /* renamed from: d */
        public final /* synthetic */ C7329b f38032d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(C7329b c7329b) {
            super(1);
            this.f38032d = c7329b;
        }

        @Override // kotlin.jvm.functions.Function1
        @NotNull
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final EnumC59280k1 invoke(@NotNull C7332e c7332e) {
            if (!c7332e.getNode().getIsAttached()) {
                return EnumC59280k1.SkipSubtreeAndContinueTraversal;
            }
            InterfaceC7334g interfaceC7334g = c7332e.thisDragAndDropTarget;
            if (interfaceC7334g != null) {
                interfaceC7334g.mo9394G1(this.f38032d);
            }
            c7332e.thisDragAndDropTarget = null;
            c7332e.lastChildDragAndDropModifierNode = null;
            return EnumC59280k1.ContinueTraversal;
        }
    }

    /* compiled from: DragAndDropNode.kt */
    @Metadata(m122959d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u0003\"\b\b\u0000\u0010\u0001*\u00020\u00002\u0006\u0010\u0002\u001a\u00028\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m122960d2 = {"Lp1/l1;", "T", "child", "Lp1/k1;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lp1/l1;)Lp1/k1;"}, m122961k = 3, m122962mv = {1, 8, 0})
    @SourceDebugExtension
    /* renamed from: c1.e$d */
    public static final class d extends Lambda implements Function1<C7332e, EnumC59280k1> {

        /* renamed from: d */
        public final /* synthetic */ Ref.ObjectRef f38033d;

        /* renamed from: e */
        public final /* synthetic */ C7332e f38034e;

        /* renamed from: f */
        public final /* synthetic */ C7329b f38035f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(Ref.ObjectRef objectRef, C7332e c7332e, C7329b c7329b) {
            super(1);
            this.f38033d = objectRef;
            this.f38034e = c7332e;
            this.f38035f = c7329b;
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // kotlin.jvm.functions.Function1
        @NotNull
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final EnumC59280k1 invoke(@NotNull C7332e c7332e) {
            C7332e c7332e2 = c7332e;
            if (!C59269h.m185272n(this.f38034e).getDragAndDropManager().mo14841a(c7332e2) || !C7333f.m30898f(c7332e2, C7336i.m30906a(this.f38035f))) {
                return EnumC59280k1.ContinueTraversal;
            }
            this.f38033d.f160328d = c7332e;
            return EnumC59280k1.CancelTraversal;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C7332e(@NotNull Function1<? super C7329b, ? extends InterfaceC7334g> function1) {
        this.onDragAndDropStart = function1;
    }

    @Override // p050c1.InterfaceC7334g
    /* renamed from: A0 */
    public void mo9393A0(@NotNull C7329b event) {
        InterfaceC7334g interfaceC7334g = this.thisDragAndDropTarget;
        if (interfaceC7334g != null) {
            interfaceC7334g.mo9393A0(event);
        }
        InterfaceC7331d interfaceC7331d = this.lastChildDragAndDropModifierNode;
        if (interfaceC7331d != null) {
            interfaceC7331d.mo9393A0(event);
        }
        this.lastChildDragAndDropModifierNode = null;
    }

    @Override // p501p1.InterfaceC59283l1
    @NotNull
    /* renamed from: B0, reason: from getter */
    public Object getTraverseKey() {
        return this.traverseKey;
    }

    @Override // p050c1.InterfaceC7334g
    /* renamed from: G1 */
    public void mo9394G1(@NotNull C7329b event) {
        C7333f.m30900h(this, new c(event));
    }

    /* renamed from: H1 */
    public boolean m30889H1(@NotNull C7329b startEvent) {
        Ref.BooleanRef booleanRef = new Ref.BooleanRef();
        C7333f.m30900h(this, new b(startEvent, this, booleanRef));
        return booleanRef.f160321d;
    }

    @Override // p050c1.InterfaceC7334g
    /* renamed from: j1 */
    public void mo9395j1(@NotNull C7329b event) {
        InterfaceC7334g interfaceC7334g = this.thisDragAndDropTarget;
        if (interfaceC7334g != null) {
            interfaceC7334g.mo9395j1(event);
            return;
        }
        InterfaceC7331d interfaceC7331d = this.lastChildDragAndDropModifierNode;
        if (interfaceC7331d != null) {
            interfaceC7331d.mo9395j1(event);
        }
    }

    @Override // androidx.compose.p019ui.Modifier.AbstractC3066a
    public void onDetach() {
        this.thisDragAndDropTarget = null;
        this.lastChildDragAndDropModifierNode = null;
    }

    @Override // p050c1.InterfaceC7334g
    /* renamed from: p1 */
    public boolean mo9396p1(@NotNull C7329b event) {
        InterfaceC7331d interfaceC7331d = this.lastChildDragAndDropModifierNode;
        if (interfaceC7331d != null) {
            return interfaceC7331d.mo9396p1(event);
        }
        InterfaceC7334g interfaceC7334g = this.thisDragAndDropTarget;
        if (interfaceC7334g != null) {
            return interfaceC7334g.mo9396p1(event);
        }
        return false;
    }

    @Override // p050c1.InterfaceC7334g
    /* renamed from: s0 */
    public void mo9397s0(@NotNull C7329b event) {
        InterfaceC7334g interfaceC7334g = this.thisDragAndDropTarget;
        if (interfaceC7334g != null) {
            interfaceC7334g.mo9397s0(event);
            return;
        }
        InterfaceC7331d interfaceC7331d = this.lastChildDragAndDropModifierNode;
        if (interfaceC7331d != null) {
            interfaceC7331d.mo9397s0(event);
        }
    }

    @Override // p050c1.InterfaceC7334g
    /* renamed from: v1 */
    public void mo9398v1(@NotNull C7329b event) {
        InterfaceC59283l1 interfaceC59283l1;
        InterfaceC7331d interfaceC7331d;
        InterfaceC7331d interfaceC7331d2 = this.lastChildDragAndDropModifierNode;
        if (interfaceC7331d2 == null || !C7333f.m30898f(interfaceC7331d2, C7336i.m30906a(event))) {
            if (getNode().getIsAttached()) {
                Ref.ObjectRef objectRef = new Ref.ObjectRef();
                C59286m1.m185371f(this, new d(objectRef, this, event));
                interfaceC59283l1 = (InterfaceC59283l1) objectRef.f160328d;
            } else {
                interfaceC59283l1 = null;
            }
            interfaceC7331d = (InterfaceC7331d) interfaceC59283l1;
        } else {
            interfaceC7331d = interfaceC7331d2;
        }
        if (interfaceC7331d != null && interfaceC7331d2 == null) {
            C7333f.m30899g(interfaceC7331d, event);
            InterfaceC7334g interfaceC7334g = this.thisDragAndDropTarget;
            if (interfaceC7334g != null) {
                interfaceC7334g.mo9393A0(event);
            }
        } else if (interfaceC7331d == null && interfaceC7331d2 != null) {
            InterfaceC7334g interfaceC7334g2 = this.thisDragAndDropTarget;
            if (interfaceC7334g2 != null) {
                C7333f.m30899g(interfaceC7334g2, event);
            }
            interfaceC7331d2.mo9393A0(event);
        } else if (!Intrinsics.m123810e(interfaceC7331d, interfaceC7331d2)) {
            if (interfaceC7331d != null) {
                C7333f.m30899g(interfaceC7331d, event);
            }
            if (interfaceC7331d2 != null) {
                interfaceC7331d2.mo9393A0(event);
            }
        } else if (interfaceC7331d != null) {
            interfaceC7331d.mo9398v1(event);
        } else {
            InterfaceC7334g interfaceC7334g3 = this.thisDragAndDropTarget;
            if (interfaceC7334g3 != null) {
                interfaceC7334g3.mo9398v1(event);
            }
        }
        this.lastChildDragAndDropModifierNode = interfaceC7331d;
    }
}
