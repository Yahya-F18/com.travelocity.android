package androidx.compose.p019ui.platform;

import android.view.DragEvent;
import android.view.View;
import androidx.collection.C1740b;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.node.ModifierNodeElement;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import p050c1.C7329b;
import p050c1.C7332e;
import p050c1.C7335h;
import p050c1.InterfaceC7330c;
import p050c1.InterfaceC7331d;
import p050c1.InterfaceC7334g;
import p165d1.C21067m;
import p226f1.InterfaceC26244f;

/* compiled from: AndroidComposeView.android.kt */
@Metadata(m122959d1 = {"\u0000j\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0002\u0018\u00002\u00020\u00012\u00020\u0002Be\u0012\\\u0010\u0010\u001aX\u0012\u0013\u0012\u00110\u0004¢\u0006\f\b\u0005\u0012\b\b\u0006\u0012\u0004\b\b(\u0007\u0012\u0013\u0012\u00110\b¢\u0006\f\b\u0005\u0012\b\b\u0006\u0012\u0004\b\b(\t\u0012$\u0012\"\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\f0\n¢\u0006\u0002\b\r¢\u0006\f\b\u0005\u0012\b\b\u0006\u0012\u0004\b\b(\u000e\u0012\u0004\u0012\u00020\u000f0\u0003¢\u0006\u0004\b\u0011\u0010\u0012J\u001f\u0010\u0017\u001a\u00020\u000f2\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0016\u001a\u00020\u0015H\u0016¢\u0006\u0004\b\u0017\u0010\u0018J\u0017\u0010\u001b\u001a\u00020\f2\u0006\u0010\u001a\u001a\u00020\u0019H\u0016¢\u0006\u0004\b\u001b\u0010\u001cJ\u0017\u0010\u001d\u001a\u00020\u000f2\u0006\u0010\u001a\u001a\u00020\u0019H\u0016¢\u0006\u0004\b\u001d\u0010\u001eRj\u0010\u0010\u001aX\u0012\u0013\u0012\u00110\u0004¢\u0006\f\b\u0005\u0012\b\b\u0006\u0012\u0004\b\b(\u0007\u0012\u0013\u0012\u00110\b¢\u0006\f\b\u0005\u0012\b\b\u0006\u0012\u0004\b\b(\t\u0012$\u0012\"\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\f0\n¢\u0006\u0002\b\r¢\u0006\f\b\u0005\u0012\b\b\u0006\u0012\u0004\b\b(\u000e\u0012\u0004\u0012\u00020\u000f0\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001d\u0010\u001fR\u0014\u0010\"\u001a\u00020 8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010!R\u001a\u0010&\u001a\b\u0012\u0004\u0012\u00020\u00190#8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b$\u0010%R\u001a\u0010+\u001a\u00020'8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b(\u0010)\u001a\u0004\b(\u0010*¨\u0006,"}, m122960d2 = {"Landroidx/compose/ui/platform/DragAndDropModifierOnDragListener;", "Landroid/view/View$OnDragListener;", "Lc1/c;", "Lkotlin/Function3;", "Lc1/h;", "Lkotlin/ParameterName;", "name", "transferData", "Ld1/m;", "decorationSize", "Lkotlin/Function1;", "Lf1/f;", "", "Lkotlin/ExtensionFunctionType;", "drawDragDecoration", "", "startDrag", "<init>", "(Lkotlin/jvm/functions/Function3;)V", "Landroid/view/View;", "view", "Landroid/view/DragEvent;", "event", "onDrag", "(Landroid/view/View;Landroid/view/DragEvent;)Z", "Lc1/d;", "node", "b", "(Lc1/d;)V", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lc1/d;)Z", "Lkotlin/jvm/functions/Function3;", "Lc1/e;", "Lc1/e;", "rootDragAndDropNode", "Landroidx/collection/b;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Landroidx/collection/b;", "interestedNodes", "Landroidx/compose/ui/Modifier;", "d", "Landroidx/compose/ui/Modifier;", "()Landroidx/compose/ui/Modifier;", "modifier", "ui_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes.dex */
public final class DragAndDropModifierOnDragListener implements View.OnDragListener, InterfaceC7330c {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final Function3<C7335h, C21067m, Function1<? super InterfaceC26244f, Unit>, Boolean> startDrag;

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final C7332e rootDragAndDropNode = new C7332e(C3430a.f19393d);

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public final C1740b<InterfaceC7331d> interestedNodes = new C1740b<>(0, 1, null);

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final Modifier modifier = new ModifierNodeElement<C7332e>() { // from class: androidx.compose.ui.platform.DragAndDropModifierOnDragListener$modifier$1
        @Override // androidx.compose.p019ui.node.ModifierNodeElement
        public boolean equals(Object other) {
            return other == this;
        }

        @Override // androidx.compose.p019ui.node.ModifierNodeElement
        public int hashCode() {
            return this.this$0.rootDragAndDropNode.hashCode();
        }

        @Override // androidx.compose.p019ui.node.ModifierNodeElement
        public void inspectableProperties(@NotNull C3523r1 c3523r1) {
            c3523r1.m15214d("RootDragAndDropNode");
        }

        @Override // androidx.compose.p019ui.node.ModifierNodeElement, androidx.compose.ui.Modifier.Element, androidx.compose.p019ui.Modifier
        @NotNull
        public /* bridge */ /* synthetic */ Modifier then(@NotNull Modifier modifier) {
            return super.then(modifier);
        }

        @Override // androidx.compose.p019ui.node.ModifierNodeElement
        @NotNull
        /* renamed from: create */
        public C7332e getNode() {
            return this.this$0.rootDragAndDropNode;
        }

        @Override // androidx.compose.p019ui.node.ModifierNodeElement
        public void update(@NotNull C7332e node) {
        }
    };

    /* compiled from: AndroidComposeView.android.kt */
    @Metadata(m122959d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m122960d2 = {"Lc1/b;", "it", "Lc1/g;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lc1/b;)Lc1/g;"}, m122961k = 3, m122962mv = {1, 8, 0})
    /* renamed from: androidx.compose.ui.platform.DragAndDropModifierOnDragListener$a */
    public static final class C3430a extends Lambda implements Function1<C7329b, InterfaceC7334g> {

        /* renamed from: d */
        public static final C3430a f19393d = new C3430a();

        public C3430a() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final InterfaceC7334g invoke(@NotNull C7329b c7329b) {
            return null;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public DragAndDropModifierOnDragListener(@NotNull Function3<? super C7335h, ? super C21067m, ? super Function1<? super InterfaceC26244f, Unit>, Boolean> function3) {
        this.startDrag = function3;
    }

    @Override // p050c1.InterfaceC7330c
    /* renamed from: a */
    public boolean mo14841a(@NotNull InterfaceC7331d node) {
        return this.interestedNodes.contains(node);
    }

    @Override // p050c1.InterfaceC7330c
    /* renamed from: b */
    public void mo14842b(@NotNull InterfaceC7331d node) {
        this.interestedNodes.add(node);
    }

    @NotNull
    /* renamed from: d, reason: from getter */
    public Modifier getModifier() {
        return this.modifier;
    }

    @Override // android.view.View.OnDragListener
    public boolean onDrag(@NotNull View view, @NotNull DragEvent event) {
        C7329b c7329b = new C7329b(event);
        switch (event.getAction()) {
            case 1:
                boolean zM30889H1 = this.rootDragAndDropNode.m30889H1(c7329b);
                Iterator<InterfaceC7331d> it = this.interestedNodes.iterator();
                while (it.hasNext()) {
                    it.next().mo9397s0(c7329b);
                }
                break;
            case 2:
                this.rootDragAndDropNode.mo9398v1(c7329b);
                break;
            case 4:
                this.rootDragAndDropNode.mo9394G1(c7329b);
                break;
            case 5:
                this.rootDragAndDropNode.mo9395j1(c7329b);
                break;
            case 6:
                this.rootDragAndDropNode.mo9393A0(c7329b);
                break;
        }
        return false;
    }
}
