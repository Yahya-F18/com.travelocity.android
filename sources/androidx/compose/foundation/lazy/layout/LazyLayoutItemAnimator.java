package androidx.compose.foundation.lazy.layout;

import androidx.collection.C1768n0;
import androidx.collection.C1770o0;
import androidx.collection.C1788x0;
import androidx.collection.C1792z0;
import androidx.compose.foundation.lazy.layout.InterfaceC2199z;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.graphics.InterfaceC3241x0;
import androidx.compose.p019ui.node.ModifierNodeElement;
import androidx.compose.p019ui.platform.C3523r1;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.Element;
import cu3.C20691b;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.ArraysKt___ArraysJvmKt;
import kotlin.collections.C41067j;
import kotlin.collections.C41070m;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import p226f1.InterfaceC26241c;
import p257g1.C28691c;
import p257g1.C28693e;
import p396l2.C42753b;
import p396l2.C42765n;
import p396l2.C42766o;
import p396l2.C42769r;
import p396l2.C42770s;
import p501p1.C59292p;
import p501p1.InterfaceC59290o;
import xv3.InterfaceC84103o0;

/* compiled from: LazyLayoutItemAnimator.kt */
@Metadata(m122959d1 = {"\u0000\u0088\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010!\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0015\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\b\u0000\u0018\u0000*\b\b\u0000\u0010\u0002*\u00020\u00012\u00020\u0003:\u0003X36B\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u0089\u0001\u0010\u001c\u001a\u00020\u001b2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\u00062\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00028\u00000\n2\u0006\u0010\r\u001a\u00020\f2\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00028\u00000\u000e2\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0012\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u00062\u0006\u0010\u0014\u001a\u00020\u00102\u0006\u0010\u0015\u001a\u00020\u00062\u0006\u0010\u0016\u001a\u00020\u00062\u0006\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u001a\u001a\u00020\u0019¢\u0006\u0004\b\u001c\u0010\u001dJ\r\u0010\u001e\u001a\u00020\u001b¢\u0006\u0004\b\u001e\u0010\u0005J\u001f\u0010\"\u001a\u0004\u0018\u00010!2\u0006\u0010\u001f\u001a\u00020\u00032\u0006\u0010 \u001a\u00020\u0006¢\u0006\u0004\b\"\u0010#J\u0017\u0010$\u001a\u00020\u001b2\u0006\u0010\u001f\u001a\u00020\u0003H\u0002¢\u0006\u0004\b$\u0010%J3\u0010*\u001a\u00020\u001b2\u0006\u0010&\u001a\u00028\u00002\u0006\u0010'\u001a\u00020\u00062\u0012\b\u0002\u0010)\u001a\f0(R\b\u0012\u0004\u0012\u00028\u00000\u0000H\u0002¢\u0006\u0004\b*\u0010+J!\u0010-\u001a\u00020\u001b2\u0006\u0010&\u001a\u00028\u00002\b\b\u0002\u0010,\u001a\u00020\u0010H\u0002¢\u0006\u0004\b-\u0010.J\u001b\u00100\u001a\u00020\u0006*\u00020/2\u0006\u0010&\u001a\u00028\u0000H\u0002¢\u0006\u0004\b0\u00101R*\u00105\u001a\u0018\u0012\u0004\u0012\u00020\u0003\u0012\u000e\u0012\f0(R\b\u0012\u0004\u0012\u00028\u00000\u0000028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b3\u00104R\u0018\u0010\r\u001a\u0004\u0018\u00010\f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b6\u00107R\u0016\u0010:\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b8\u00109R\u001a\u0010>\u001a\b\u0012\u0004\u0012\u00020\u00030;8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b<\u0010=R\u001a\u0010@\u001a\b\u0012\u0004\u0012\u00028\u00000\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\"\u0010?R\u001a\u0010B\u001a\b\u0012\u0004\u0012\u00028\u00000\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bA\u0010?R\u001a\u0010D\u001a\b\u0012\u0004\u0012\u00028\u00000\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bC\u0010?R\u001a\u0010F\u001a\b\u0012\u0004\u0012\u00028\u00000\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bE\u0010?R\u001a\u0010H\u001a\b\u0012\u0004\u0012\u00020!0\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bG\u0010?R\u0018\u0010L\u001a\u0004\u0018\u00010I8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bJ\u0010KR\u0017\u0010P\u001a\u00020M8\u0006¢\u0006\f\n\u0004\b*\u0010N\u001a\u0004\bJ\u0010OR\u0017\u0010S\u001a\u00020Q8Fø\u0001\u0000ø\u0001\u0001¢\u0006\u0006\u001a\u0004\bG\u0010RR\u0018\u0010U\u001a\u00020\u0010*\u00028\u00008BX\u0082\u0004¢\u0006\u0006\u001a\u0004\bC\u0010TR\u0018\u0010'\u001a\u00020\u0006*\u00020\u00018BX\u0082\u0004¢\u0006\u0006\u001a\u0004\bE\u0010VR\u0018\u0010W\u001a\u00020\u0006*\u00020\u00018BX\u0082\u0004¢\u0006\u0006\u001a\u0004\bA\u0010V\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u0006Y"}, m122960d2 = {"Landroidx/compose/foundation/lazy/layout/LazyLayoutItemAnimator;", "Landroidx/compose/foundation/lazy/layout/z;", "T", "", "<init>", "()V", "", "consumedScroll", "layoutWidth", "layoutHeight", "", "positionedItems", "Landroidx/compose/foundation/lazy/layout/v;", "keyIndexMap", "Landroidx/compose/foundation/lazy/layout/a0;", "itemProvider", "", "isVertical", "isLookingAhead", "laneCount", "hasLookaheadOccurred", "layoutMinOffset", "layoutMaxOffset", "Lxv3/o0;", "coroutineScope", "Landroidx/compose/ui/graphics/x0;", "graphicsContext", "", "m", "(IIILjava/util/List;Landroidx/compose/foundation/lazy/layout/v;Landroidx/compose/foundation/lazy/layout/a0;ZZIZIILxv3/o0;Landroidx/compose/ui/graphics/x0;)V", "o", Element.JSON_PROPERTY_KEY, "placeableIndex", "Landroidx/compose/foundation/lazy/layout/n;", "e", "(Ljava/lang/Object;I)Landroidx/compose/foundation/lazy/layout/n;", "n", "(Ljava/lang/Object;)V", "item", "mainAxisOffset", "Landroidx/compose/foundation/lazy/layout/LazyLayoutItemAnimator$b;", "itemInfo", "k", "(Landroidx/compose/foundation/lazy/layout/z;ILandroidx/compose/foundation/lazy/layout/LazyLayoutItemAnimator$b;)V", "isMovingAway", "p", "(Landroidx/compose/foundation/lazy/layout/z;Z)V", "", "r", "([ILandroidx/compose/foundation/lazy/layout/z;)I", "Landroidx/collection/n0;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Landroidx/collection/n0;", "keyToItemInfoMap", "b", "Landroidx/compose/foundation/lazy/layout/v;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "I", "firstVisibleIndex", "Landroidx/collection/o0;", "d", "Landroidx/collection/o0;", "movingAwayKeys", "Ljava/util/List;", "movingInFromStartBound", PhoneLaunchActivity.TAG, "movingInFromEndBound", "g", "movingAwayToStartBound", "h", "movingAwayToEndBound", "i", "disappearingItems", "Lp1/o;", "j", "Lp1/o;", "displayingNode", "Landroidx/compose/ui/Modifier;", "Landroidx/compose/ui/Modifier;", "()Landroidx/compose/ui/Modifier;", "modifier", "Ll2/r;", "()J", "minSizeToFitDisappearingItems", "(Landroidx/compose/foundation/lazy/layout/z;)Z", "hasAnimations", "(Landroidx/compose/foundation/lazy/layout/z;)I", "crossAxisOffset", "DisplayingDisappearingItemsElement", "foundation_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes.dex */
public final class LazyLayoutItemAnimator<T extends InterfaceC2199z> {

    /* renamed from: b, reason: from kotlin metadata */
    public InterfaceC2191v keyIndexMap;

    /* renamed from: c, reason: from kotlin metadata */
    public int firstVisibleIndex;

    /* renamed from: j, reason: from kotlin metadata */
    public InterfaceC59290o displayingNode;

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final C1768n0<Object, LazyLayoutItemAnimator<T>.C2144b> keyToItemInfoMap = C1788x0.m6277d();

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final C1770o0<Object> movingAwayKeys = C1792z0.m6303a();

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public final List<T> movingInFromStartBound = new ArrayList();

    /* renamed from: f, reason: from kotlin metadata */
    @NotNull
    public final List<T> movingInFromEndBound = new ArrayList();

    /* renamed from: g, reason: from kotlin metadata */
    @NotNull
    public final List<T> movingAwayToStartBound = new ArrayList();

    /* renamed from: h, reason: from kotlin metadata */
    @NotNull
    public final List<T> movingAwayToEndBound = new ArrayList();

    /* renamed from: i, reason: from kotlin metadata */
    @NotNull
    public final List<C2175n> disappearingItems = new ArrayList();

    /* renamed from: k, reason: from kotlin metadata */
    @NotNull
    public final Modifier modifier = new DisplayingDisappearingItemsElement(this);

    /* compiled from: LazyLayoutItemAnimator.kt */
    @Metadata(m122959d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0082\b\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0013\u0012\n\u0010\u0004\u001a\u0006\u0012\u0002\b\u00030\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u0014\u0010\u0007\u001a\u0006\u0012\u0002\b\u00030\u0003HÂ\u0003¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\t\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\r\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u0013\u0010\u0010\u001a\u00020\f*\u00020\u000fH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u001e\u0010\u0012\u001a\u00020\u00002\f\b\u0002\u0010\u0004\u001a\u0006\u0012\u0002\b\u00030\u0003HÆ\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u0010\u0010\u0015\u001a\u00020\u0014HÖ\u0001¢\u0006\u0004\b\u0015\u0010\u0016J\u0010\u0010\u0018\u001a\u00020\u0017HÖ\u0001¢\u0006\u0004\b\u0018\u0010\u0019J\u001a\u0010\u001d\u001a\u00020\u001c2\b\u0010\u001b\u001a\u0004\u0018\u00010\u001aHÖ\u0003¢\u0006\u0004\b\u001d\u0010\u001eR\u0018\u0010\u0004\u001a\u0006\u0012\u0002\b\u00030\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0004\u0010\u001f¨\u0006 "}, m122960d2 = {"Landroidx/compose/foundation/lazy/layout/LazyLayoutItemAnimator$DisplayingDisappearingItemsElement;", "Landroidx/compose/ui/node/ModifierNodeElement;", "Landroidx/compose/foundation/lazy/layout/LazyLayoutItemAnimator$a;", "Landroidx/compose/foundation/lazy/layout/LazyLayoutItemAnimator;", "animator", "<init>", "(Landroidx/compose/foundation/lazy/layout/LazyLayoutItemAnimator;)V", "component1", "()Landroidx/compose/foundation/lazy/layout/LazyLayoutItemAnimator;", "create", "()Landroidx/compose/foundation/lazy/layout/LazyLayoutItemAnimator$a;", "node", "", "update", "(Landroidx/compose/foundation/lazy/layout/LazyLayoutItemAnimator$a;)V", "Landroidx/compose/ui/platform/r1;", "inspectableProperties", "(Landroidx/compose/ui/platform/r1;)V", "copy", "(Landroidx/compose/foundation/lazy/layout/LazyLayoutItemAnimator;)Landroidx/compose/foundation/lazy/layout/LazyLayoutItemAnimator$DisplayingDisappearingItemsElement;", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Landroidx/compose/foundation/lazy/layout/LazyLayoutItemAnimator;", "foundation_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
    public static final /* data */ class DisplayingDisappearingItemsElement extends ModifierNodeElement<DisplayingDisappearingItemsNode> {

        @NotNull
        private final LazyLayoutItemAnimator<?> animator;

        public DisplayingDisappearingItemsElement(@NotNull LazyLayoutItemAnimator<?> lazyLayoutItemAnimator) {
            this.animator = lazyLayoutItemAnimator;
        }

        private final LazyLayoutItemAnimator<?> component1() {
            return this.animator;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ DisplayingDisappearingItemsElement copy$default(DisplayingDisappearingItemsElement displayingDisappearingItemsElement, LazyLayoutItemAnimator lazyLayoutItemAnimator, int i14, Object obj) {
            if ((i14 & 1) != 0) {
                lazyLayoutItemAnimator = displayingDisappearingItemsElement.animator;
            }
            return displayingDisappearingItemsElement.copy(lazyLayoutItemAnimator);
        }

        @NotNull
        public final DisplayingDisappearingItemsElement copy(@NotNull LazyLayoutItemAnimator<?> animator) {
            return new DisplayingDisappearingItemsElement(animator);
        }

        @Override // androidx.compose.p019ui.node.ModifierNodeElement
        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof DisplayingDisappearingItemsElement) && Intrinsics.m123810e(this.animator, ((DisplayingDisappearingItemsElement) other).animator);
        }

        @Override // androidx.compose.p019ui.node.ModifierNodeElement
        public int hashCode() {
            return this.animator.hashCode();
        }

        @Override // androidx.compose.p019ui.node.ModifierNodeElement
        public void inspectableProperties(@NotNull C3523r1 c3523r1) {
            c3523r1.m15214d("DisplayingDisappearingItemsElement");
        }

        @Override // androidx.compose.p019ui.node.ModifierNodeElement, androidx.compose.ui.Modifier.Element, androidx.compose.p019ui.Modifier
        @NotNull
        public /* bridge */ /* synthetic */ Modifier then(@NotNull Modifier modifier) {
            return super.then(modifier);
        }

        @NotNull
        public String toString() {
            return "DisplayingDisappearingItemsElement(animator=" + this.animator + ')';
        }

        @Override // androidx.compose.p019ui.node.ModifierNodeElement
        @NotNull
        /* renamed from: create */
        public DisplayingDisappearingItemsNode getNode() {
            return new DisplayingDisappearingItemsNode(this.animator);
        }

        @Override // androidx.compose.p019ui.node.ModifierNodeElement
        public void update(@NotNull DisplayingDisappearingItemsNode node) {
            node.m7992H1(this.animator);
        }
    }

    /* compiled from: LazyLayoutItemAnimator.kt */
    @Metadata(m122959d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\b\u0082\b\u0018\u00002\u00020\u00012\u00020\u0002B\u0013\u0012\n\u0010\u0004\u001a\u0006\u0012\u0002\b\u00030\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u0013\u0010\t\u001a\u00020\b*\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\u000b\u001a\u00020\bH\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\r\u001a\u00020\bH\u0016¢\u0006\u0004\b\r\u0010\fJ\u0019\u0010\u000e\u001a\u00020\b2\n\u0010\u0004\u001a\u0006\u0012\u0002\b\u00030\u0003¢\u0006\u0004\b\u000e\u0010\u0006J\u0010\u0010\u0010\u001a\u00020\u000fHÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0013\u001a\u00020\u0012HÖ\u0001¢\u0006\u0004\b\u0013\u0010\u0014J\u001a\u0010\u0018\u001a\u00020\u00172\b\u0010\u0016\u001a\u0004\u0018\u00010\u0015HÖ\u0003¢\u0006\u0004\b\u0018\u0010\u0019R\u001a\u0010\u0004\u001a\u0006\u0012\u0002\b\u00030\u00038\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001a\u0010\u001b¨\u0006\u001c"}, m122960d2 = {"Landroidx/compose/foundation/lazy/layout/LazyLayoutItemAnimator$a;", "Landroidx/compose/ui/Modifier$a;", "Lp1/o;", "Landroidx/compose/foundation/lazy/layout/LazyLayoutItemAnimator;", "animator", "<init>", "(Landroidx/compose/foundation/lazy/layout/LazyLayoutItemAnimator;)V", "Lf1/c;", "", "draw", "(Lf1/c;)V", "onAttach", "()V", "onDetach", "H1", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "d", "Landroidx/compose/foundation/lazy/layout/LazyLayoutItemAnimator;", "foundation_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: androidx.compose.foundation.lazy.layout.LazyLayoutItemAnimator$a, reason: from toString */
    public static final /* data */ class DisplayingDisappearingItemsNode extends Modifier.AbstractC3066a implements InterfaceC59290o {

        /* renamed from: d, reason: from kotlin metadata and from toString */
        @NotNull
        public LazyLayoutItemAnimator<?> animator;

        public DisplayingDisappearingItemsNode(@NotNull LazyLayoutItemAnimator<?> lazyLayoutItemAnimator) {
            this.animator = lazyLayoutItemAnimator;
        }

        /* renamed from: H1 */
        public final void m7992H1(@NotNull LazyLayoutItemAnimator<?> animator) {
            if (Intrinsics.m123810e(this.animator, animator) || !getNode().getIsAttached()) {
                return;
            }
            this.animator.m7989o();
            animator.displayingNode = this;
            this.animator = animator;
        }

        @Override // p501p1.InterfaceC59290o
        public void draw(@NotNull InterfaceC26241c interfaceC26241c) {
            List list = this.animator.disappearingItems;
            int size = list.size();
            for (int i14 = 0; i14 < size; i14++) {
                C2175n c2175n = (C2175n) list.get(i14);
                C28691c c28691cM8139p = c2175n.getLayer();
                if (c28691cM8139p != null) {
                    float fM134810j = C42765n.m134810j(c2175n.getFinalOffset());
                    float fM134810j2 = fM134810j - C42765n.m134810j(c28691cM8139p.getTopLeft());
                    float fM134811k = C42765n.m134811k(c2175n.getFinalOffset()) - C42765n.m134811k(c28691cM8139p.getTopLeft());
                    interfaceC26241c.getDrawContext().getTransform().mo77868b(fM134810j2, fM134811k);
                    try {
                        C28693e.m85562a(interfaceC26241c, c28691cM8139p);
                    } finally {
                        interfaceC26241c.getDrawContext().getTransform().mo77868b(-fM134810j2, -fM134811k);
                    }
                }
            }
            interfaceC26241c.mo77875z0();
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof DisplayingDisappearingItemsNode) && Intrinsics.m123810e(this.animator, ((DisplayingDisappearingItemsNode) other).animator);
        }

        public int hashCode() {
            return this.animator.hashCode();
        }

        @Override // androidx.compose.p019ui.Modifier.AbstractC3066a
        public void onAttach() {
            this.animator.displayingNode = this;
        }

        @Override // androidx.compose.p019ui.Modifier.AbstractC3066a
        public void onDetach() {
            this.animator.m7989o();
        }

        @NotNull
        public String toString() {
            return "DisplayingDisappearingItemsNode(animator=" + this.animator + ')';
        }
    }

    /* compiled from: LazyLayoutItemAnimator.kt */
    @Metadata(m122959d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0013\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0082\u0004\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J?\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0004\u001a\u00028\u00002\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\t2\b\b\u0002\u0010\f\u001a\u00020\t¢\u0006\u0004\b\u000e\u0010\u000fR4\u0010\u0016\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00110\u00102\u000e\u0010\u0012\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00110\u00108\u0006@BX\u0086\u000e¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0013\u0010\u0015R*\u0010\u001d\u001a\u0004\u0018\u00010\u00178\u0006@\u0006X\u0086\u000eø\u0001\u0000ø\u0001\u0001¢\u0006\u0012\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u0018\u0010\u001a\"\u0004\b\u001b\u0010\u001cR\"\u0010\f\u001a\u00020\t8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b\u001e\u0010 \"\u0004\b!\u0010\"R\"\u0010%\u001a\u00020\t8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b#\u0010\u001f\u001a\u0004\b#\u0010 \"\u0004\b$\u0010\"R\"\u0010)\u001a\u00020\t8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b&\u0010\u001f\u001a\u0004\b'\u0010 \"\u0004\b(\u0010\"R$\u0010\n\u001a\u00020\t2\u0006\u0010\u0012\u001a\u00020\t8\u0006@BX\u0086\u000e¢\u0006\f\n\u0004\b*\u0010\u001f\u001a\u0004\b*\u0010 R$\u0010\u000b\u001a\u00020\t2\u0006\u0010\u0012\u001a\u00020\t8\u0006@BX\u0086\u000e¢\u0006\f\n\u0004\b'\u0010\u001f\u001a\u0004\b&\u0010 R\u0014\u0010.\u001a\u00020+8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b,\u0010-\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u0006/"}, m122960d2 = {"Landroidx/compose/foundation/lazy/layout/LazyLayoutItemAnimator$b;", "", "<init>", "(Landroidx/compose/foundation/lazy/layout/LazyLayoutItemAnimator;)V", "positionedItem", "Lxv3/o0;", "coroutineScope", "Landroidx/compose/ui/graphics/x0;", "graphicsContext", "", "layoutMinOffset", "layoutMaxOffset", "crossAxisOffset", "", "k", "(Landroidx/compose/foundation/lazy/layout/z;Lxv3/o0;Landroidx/compose/ui/graphics/x0;III)V", "", "Landroidx/compose/foundation/lazy/layout/n;", "<set-?>", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "[Landroidx/compose/foundation/lazy/layout/n;", "()[Landroidx/compose/foundation/lazy/layout/n;", "animations", "Ll2/b;", "b", "Ll2/b;", "()Ll2/b;", "setConstraints-_Sx5XlM", "(Ll2/b;)V", "constraints", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "I", "()I", "setCrossAxisOffset", "(I)V", "d", "i", "lane", "e", "g", "j", "span", PhoneLaunchActivity.TAG, "", "h", "()Z", "isRunningPlacement", "foundation_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: androidx.compose.foundation.lazy.layout.LazyLayoutItemAnimator$b */
    public final class C2144b {

        /* renamed from: b, reason: from kotlin metadata */
        public C42753b constraints;

        /* renamed from: c, reason: from kotlin metadata */
        public int crossAxisOffset;

        /* renamed from: d, reason: from kotlin metadata */
        public int lane;

        /* renamed from: f, reason: from kotlin metadata */
        public int layoutMinOffset;

        /* renamed from: g, reason: from kotlin metadata */
        public int layoutMaxOffset;

        /* renamed from: a, reason: from kotlin metadata */
        @NotNull
        public C2175n[] animations = C2179p.f10930a;

        /* renamed from: e, reason: from kotlin metadata */
        public int span = 1;

        /* compiled from: LazyLayoutItemAnimator.kt */
        @Metadata(m122959d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0005\u001a\u00020\u0002\"\b\b\u0000\u0010\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m122960d2 = {"Landroidx/compose/foundation/lazy/layout/z;", "T", "", "invoke", "()V", "<anonymous>"}, m122961k = 3, m122962mv = {1, 8, 0})
        /* renamed from: androidx.compose.foundation.lazy.layout.LazyLayoutItemAnimator$b$a */
        public static final class a extends Lambda implements Function0<Unit> {

            /* renamed from: d */
            public final /* synthetic */ LazyLayoutItemAnimator<T> f10745d;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(LazyLayoutItemAnimator<T> lazyLayoutItemAnimator) {
                super(0);
                this.f10745d = lazyLayoutItemAnimator;
            }

            /* renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2() {
                InterfaceC59290o interfaceC59290o = this.f10745d.displayingNode;
                if (interfaceC59290o != null) {
                    C59292p.m185386a(interfaceC59290o);
                }
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() {
                invoke2();
                return Unit.f159932a;
            }
        }

        public C2144b() {
        }

        /* renamed from: l */
        public static /* synthetic */ void m7993l(C2144b c2144b, InterfaceC2199z interfaceC2199z, InterfaceC84103o0 interfaceC84103o0, InterfaceC3241x0 interfaceC3241x0, int i14, int i15, int i16, int i17, Object obj) {
            if ((i17 & 32) != 0) {
                i16 = LazyLayoutItemAnimator.this.m7981f(interfaceC2199z);
            }
            c2144b.m8004k(interfaceC2199z, interfaceC84103o0, interfaceC3241x0, i14, i15, i16);
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final C2175n[] getAnimations() {
            return this.animations;
        }

        /* renamed from: b, reason: from getter */
        public final C42753b getConstraints() {
            return this.constraints;
        }

        /* renamed from: c, reason: from getter */
        public final int getCrossAxisOffset() {
            return this.crossAxisOffset;
        }

        /* renamed from: d, reason: from getter */
        public final int getLane() {
            return this.lane;
        }

        /* renamed from: e, reason: from getter */
        public final int getLayoutMaxOffset() {
            return this.layoutMaxOffset;
        }

        /* renamed from: f, reason: from getter */
        public final int getLayoutMinOffset() {
            return this.layoutMinOffset;
        }

        /* renamed from: g, reason: from getter */
        public final int getSpan() {
            return this.span;
        }

        /* renamed from: h */
        public final boolean m8001h() {
            for (C2175n c2175n : this.animations) {
                if (c2175n != null && c2175n.getIsRunningMovingAwayAnimation()) {
                    return true;
                }
            }
            return false;
        }

        /* renamed from: i */
        public final void m8002i(int i14) {
            this.lane = i14;
        }

        /* renamed from: j */
        public final void m8003j(int i14) {
            this.span = i14;
        }

        /* renamed from: k */
        public final void m8004k(@NotNull T positionedItem, @NotNull InterfaceC84103o0 coroutineScope, @NotNull InterfaceC3241x0 graphicsContext, int layoutMinOffset, int layoutMaxOffset, int crossAxisOffset) {
            if (!m8001h()) {
                this.layoutMinOffset = layoutMinOffset;
                this.layoutMaxOffset = layoutMaxOffset;
            }
            int length = this.animations.length;
            for (int iMo7935a = positionedItem.mo7935a(); iMo7935a < length; iMo7935a++) {
                C2175n c2175n = this.animations[iMo7935a];
                if (c2175n != null) {
                    c2175n.m8148y();
                }
            }
            if (this.animations.length != positionedItem.mo7935a()) {
                Object[] objArrCopyOf = Arrays.copyOf(this.animations, positionedItem.mo7935a());
                Intrinsics.checkNotNullExpressionValue(objArrCopyOf, "copyOf(this, newSize)");
                this.animations = (C2175n[]) objArrCopyOf;
            }
            this.constraints = C42753b.m134716a(positionedItem.getConstraints());
            this.crossAxisOffset = crossAxisOffset;
            this.lane = positionedItem.getLane();
            this.span = positionedItem.getSpan();
            int iMo7935a2 = positionedItem.mo7935a();
            LazyLayoutItemAnimator<T> lazyLayoutItemAnimator = LazyLayoutItemAnimator.this;
            for (int i14 = 0; i14 < iMo7935a2; i14++) {
                C2163h c2163hM8166c = C2179p.m8166c(positionedItem.mo7942l(i14));
                if (c2163hM8166c == null) {
                    C2175n c2175n2 = this.animations[i14];
                    if (c2175n2 != null) {
                        c2175n2.m8148y();
                    }
                    this.animations[i14] = null;
                } else {
                    C2175n c2175n3 = this.animations[i14];
                    if (c2175n3 == null) {
                        c2175n3 = new C2175n(coroutineScope, graphicsContext, new a(lazyLayoutItemAnimator));
                        this.animations[i14] = c2175n3;
                    }
                    c2175n3.m8126C(c2163hM8166c.m8066H1());
                    c2175n3.m8132I(c2163hM8166c.m8068J1());
                    c2175n3.m8127D(c2163hM8166c.m8067I1());
                }
            }
        }
    }

    /* compiled from: Comparisons.kt */
    @Metadata(m122959d1 = {"\u0000\n\n\u0000\n\u0002\u0010\b\n\u0002\b\u0007\u0010\u0000\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u00022\u000e\u0010\u0003\u001a\n \u0004*\u0004\u0018\u0001H\u0002H\u00022\u000e\u0010\u0005\u001a\n \u0004*\u0004\u0018\u0001H\u0002H\u0002H\n¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, m122960d2 = {"<anonymous>", "", "T", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "kotlin.jvm.PlatformType", "b", "compare", "(Ljava/lang/Object;Ljava/lang/Object;)I", "kotlin/comparisons/ComparisonsKt__ComparisonsKt$compareBy$2"}, m122961k = 3, m122962mv = {1, 8, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: androidx.compose.foundation.lazy.layout.LazyLayoutItemAnimator$c */
    public static final class C2145c<T> implements Comparator {

        /* renamed from: d */
        public final /* synthetic */ InterfaceC2191v f10746d;

        public C2145c(InterfaceC2191v interfaceC2191v) {
            this.f10746d = interfaceC2191v;
        }

        @Override // java.util.Comparator
        public final int compare(T t14, T t15) {
            return C20691b.m60631d(Integer.valueOf(this.f10746d.mo8161b(((InterfaceC2199z) t14).getCom.expediagroup.ui.platform.mojo.protocol.model.Element.JSON_PROPERTY_KEY java.lang.String())), Integer.valueOf(this.f10746d.mo8161b(((InterfaceC2199z) t15).getCom.expediagroup.ui.platform.mojo.protocol.model.Element.JSON_PROPERTY_KEY java.lang.String())));
        }
    }

    /* compiled from: Comparisons.kt */
    @Metadata(m122959d1 = {"\u0000\n\n\u0000\n\u0002\u0010\b\n\u0002\b\u0007\u0010\u0000\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u00022\u000e\u0010\u0003\u001a\n \u0004*\u0004\u0018\u0001H\u0002H\u00022\u000e\u0010\u0005\u001a\n \u0004*\u0004\u0018\u0001H\u0002H\u0002H\n¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, m122960d2 = {"<anonymous>", "", "T", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "kotlin.jvm.PlatformType", "b", "compare", "(Ljava/lang/Object;Ljava/lang/Object;)I", "kotlin/comparisons/ComparisonsKt__ComparisonsKt$compareBy$2"}, m122961k = 3, m122962mv = {1, 8, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: androidx.compose.foundation.lazy.layout.LazyLayoutItemAnimator$d */
    public static final class C2146d<T> implements Comparator {

        /* renamed from: d */
        public final /* synthetic */ InterfaceC2191v f10747d;

        public C2146d(InterfaceC2191v interfaceC2191v) {
            this.f10747d = interfaceC2191v;
        }

        @Override // java.util.Comparator
        public final int compare(T t14, T t15) {
            return C20691b.m60631d(Integer.valueOf(this.f10747d.mo8161b(((InterfaceC2199z) t14).getCom.expediagroup.ui.platform.mojo.protocol.model.Element.JSON_PROPERTY_KEY java.lang.String())), Integer.valueOf(this.f10747d.mo8161b(((InterfaceC2199z) t15).getCom.expediagroup.ui.platform.mojo.protocol.model.Element.JSON_PROPERTY_KEY java.lang.String())));
        }
    }

    /* compiled from: Comparisons.kt */
    @Metadata(m122959d1 = {"\u0000\n\n\u0000\n\u0002\u0010\b\n\u0002\b\u0007\u0010\u0000\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u00022\u000e\u0010\u0003\u001a\n \u0004*\u0004\u0018\u0001H\u0002H\u00022\u000e\u0010\u0005\u001a\n \u0004*\u0004\u0018\u0001H\u0002H\u0002H\n¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, m122960d2 = {"<anonymous>", "", "T", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "kotlin.jvm.PlatformType", "b", "compare", "(Ljava/lang/Object;Ljava/lang/Object;)I", "kotlin/comparisons/ComparisonsKt__ComparisonsKt$compareByDescending$1"}, m122961k = 3, m122962mv = {1, 8, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: androidx.compose.foundation.lazy.layout.LazyLayoutItemAnimator$e */
    public static final class C2147e<T> implements Comparator {

        /* renamed from: d */
        public final /* synthetic */ InterfaceC2191v f10748d;

        public C2147e(InterfaceC2191v interfaceC2191v) {
            this.f10748d = interfaceC2191v;
        }

        @Override // java.util.Comparator
        public final int compare(T t14, T t15) {
            return C20691b.m60631d(Integer.valueOf(this.f10748d.mo8161b(((InterfaceC2199z) t15).getCom.expediagroup.ui.platform.mojo.protocol.model.Element.JSON_PROPERTY_KEY java.lang.String())), Integer.valueOf(this.f10748d.mo8161b(((InterfaceC2199z) t14).getCom.expediagroup.ui.platform.mojo.protocol.model.Element.JSON_PROPERTY_KEY java.lang.String())));
        }
    }

    /* compiled from: Comparisons.kt */
    @Metadata(m122959d1 = {"\u0000\n\n\u0000\n\u0002\u0010\b\n\u0002\b\u0007\u0010\u0000\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u00022\u000e\u0010\u0003\u001a\n \u0004*\u0004\u0018\u0001H\u0002H\u00022\u000e\u0010\u0005\u001a\n \u0004*\u0004\u0018\u0001H\u0002H\u0002H\n¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, m122960d2 = {"<anonymous>", "", "T", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "kotlin.jvm.PlatformType", "b", "compare", "(Ljava/lang/Object;Ljava/lang/Object;)I", "kotlin/comparisons/ComparisonsKt__ComparisonsKt$compareByDescending$1"}, m122961k = 3, m122962mv = {1, 8, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: androidx.compose.foundation.lazy.layout.LazyLayoutItemAnimator$f */
    public static final class C2148f<T> implements Comparator {

        /* renamed from: d */
        public final /* synthetic */ InterfaceC2191v f10749d;

        public C2148f(InterfaceC2191v interfaceC2191v) {
            this.f10749d = interfaceC2191v;
        }

        @Override // java.util.Comparator
        public final int compare(T t14, T t15) {
            return C20691b.m60631d(Integer.valueOf(this.f10749d.mo8161b(((InterfaceC2199z) t15).getCom.expediagroup.ui.platform.mojo.protocol.model.Element.JSON_PROPERTY_KEY java.lang.String())), Integer.valueOf(this.f10749d.mo8161b(((InterfaceC2199z) t14).getCom.expediagroup.ui.platform.mojo.protocol.model.Element.JSON_PROPERTY_KEY java.lang.String())));
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: l */
    public static /* synthetic */ void m7978l(LazyLayoutItemAnimator lazyLayoutItemAnimator, InterfaceC2199z interfaceC2199z, int i14, C2144b c2144b, int i15, Object obj) {
        if ((i15 & 4) != 0) {
            LazyLayoutItemAnimator<T>.C2144b c2144bM6268c = lazyLayoutItemAnimator.keyToItemInfoMap.m6268c(interfaceC2199z.getCom.expediagroup.ui.platform.mojo.protocol.model.Element.JSON_PROPERTY_KEY java.lang.String());
            Intrinsics.m123812g(c2144bM6268c);
            c2144b = c2144bM6268c;
        }
        lazyLayoutItemAnimator.m7986k(interfaceC2199z, i14, c2144b);
    }

    /* renamed from: q */
    public static /* synthetic */ void m7979q(LazyLayoutItemAnimator lazyLayoutItemAnimator, InterfaceC2199z interfaceC2199z, boolean z14, int i14, Object obj) {
        if ((i14 & 2) != 0) {
            z14 = false;
        }
        lazyLayoutItemAnimator.m7990p(interfaceC2199z, z14);
    }

    /* renamed from: e */
    public final C2175n m7980e(@NotNull Object key, int placeableIndex) {
        C2175n[] animations;
        LazyLayoutItemAnimator<T>.C2144b c2144bM6268c = this.keyToItemInfoMap.m6268c(key);
        if (c2144bM6268c == null || (animations = c2144bM6268c.getAnimations()) == null) {
            return null;
        }
        return animations[placeableIndex];
    }

    /* renamed from: f */
    public final int m7981f(InterfaceC2199z interfaceC2199z) {
        long jMo7943m = interfaceC2199z.mo7943m(0);
        return !interfaceC2199z.getIsVertical() ? C42765n.m134811k(jMo7943m) : C42765n.m134810j(jMo7943m);
    }

    /* renamed from: g */
    public final boolean m7982g(T t14) {
        int iMo7935a = t14.mo7935a();
        for (int i14 = 0; i14 < iMo7935a; i14++) {
            if (C2179p.m8166c(t14.mo7942l(i14)) != null) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: h */
    public final int m7983h(InterfaceC2199z interfaceC2199z) {
        long jMo7943m = interfaceC2199z.mo7943m(0);
        return interfaceC2199z.getIsVertical() ? C42765n.m134811k(jMo7943m) : C42765n.m134810j(jMo7943m);
    }

    /* renamed from: i */
    public final long m7984i() {
        long jM134850a = C42769r.INSTANCE.m134850a();
        List<C2175n> list = this.disappearingItems;
        int size = list.size();
        for (int i14 = 0; i14 < size; i14++) {
            C2175n c2175n = list.get(i14);
            C28691c c28691cM8139p = c2175n.getLayer();
            if (c28691cM8139p != null) {
                jM134850a = C42770s.m134851a(Math.max(C42769r.m134846g(jM134850a), C42765n.m134810j(c2175n.getRawOffset()) + C42769r.m134846g(c28691cM8139p.getSize())), Math.max(C42769r.m134845f(jM134850a), C42765n.m134811k(c2175n.getRawOffset()) + C42769r.m134845f(c28691cM8139p.getSize())));
            }
        }
        return jM134850a;
    }

    @NotNull
    /* renamed from: j, reason: from getter */
    public final Modifier getModifier() {
        return this.modifier;
    }

    /* renamed from: k */
    public final void m7986k(T item, int mainAxisOffset, LazyLayoutItemAnimator<T>.C2144b itemInfo) {
        int i14 = 0;
        long jMo7943m = item.mo7943m(0);
        long jM134807g = item.getIsVertical() ? C42765n.m134807g(jMo7943m, 0, mainAxisOffset, 1, null) : C42765n.m134807g(jMo7943m, mainAxisOffset, 0, 2, null);
        C2175n[] animations = itemInfo.getAnimations();
        int length = animations.length;
        int i15 = 0;
        while (i14 < length) {
            C2175n c2175n = animations[i14];
            int i16 = i15 + 1;
            if (c2175n != null) {
                c2175n.m8133J(C42765n.m134814n(jM134807g, C42765n.m134813m(item.mo7943m(i15), jMo7943m)));
            }
            i14++;
            i15 = i16;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: m */
    public final void m7987m(int consumedScroll, int layoutWidth, int layoutHeight, @NotNull List<T> positionedItems, @NotNull InterfaceC2191v keyIndexMap, @NotNull InterfaceC2150a0<T> itemProvider, boolean isVertical, boolean isLookingAhead, int laneCount, boolean hasLookaheadOccurred, int layoutMinOffset, int layoutMaxOffset, @NotNull InterfaceC84103o0 coroutineScope, @NotNull InterfaceC3241x0 graphicsContext) {
        int i14;
        int i15;
        int i16;
        Object[] objArr;
        long[] jArr;
        int i17;
        Object[] objArr2;
        long[] jArr2;
        int i18;
        C2175n[] c2175nArr;
        int i19;
        int i24;
        int i25;
        int i26;
        int i27;
        long[] jArr3;
        long[] jArr4;
        int i28;
        int i29 = laneCount;
        InterfaceC2191v interfaceC2191v = this.keyIndexMap;
        this.keyIndexMap = keyIndexMap;
        int size = positionedItems.size();
        int i34 = 0;
        while (true) {
            if (i34 >= size) {
                if (this.keyToItemInfoMap.m6271f()) {
                    m7989o();
                    return;
                }
            } else if (m7982g(positionedItems.get(i34))) {
                break;
            } else {
                i34++;
            }
        }
        int i35 = this.firstVisibleIndex;
        InterfaceC2199z interfaceC2199z = (InterfaceC2199z) CollectionsKt.firstOrNull(positionedItems);
        this.firstVisibleIndex = interfaceC2199z != null ? interfaceC2199z.getIndex() : 0;
        long jM134819a = isVertical ? C42766o.m134819a(0, consumedScroll) : C42766o.m134819a(consumedScroll, 0);
        boolean z14 = isLookingAhead || !hasLookaheadOccurred;
        C1768n0<Object, LazyLayoutItemAnimator<T>.C2144b> c1768n0 = this.keyToItemInfoMap;
        Object[] objArr3 = c1768n0.com.salesforce.marketingcloud.storage.db.i.a.n java.lang.String;
        long[] jArr5 = c1768n0.metadata;
        int length = jArr5.length - 2;
        if (length >= 0) {
            int i36 = 0;
            while (true) {
                long j14 = jArr5[i36];
                if ((((~j14) << 7) & j14 & (-9187201950435737472L)) != -9187201950435737472L) {
                    int i37 = 8 - ((~(i36 - length)) >>> 31);
                    int i38 = 0;
                    while (i38 < i37) {
                        if ((j14 & 255) < 128) {
                            jArr4 = jArr5;
                            i28 = i38;
                            this.movingAwayKeys.m6185h(objArr3[(i36 << 3) + i38]);
                        } else {
                            jArr4 = jArr5;
                            i28 = i38;
                        }
                        j14 >>= 8;
                        i38 = i28 + 1;
                        jArr5 = jArr4;
                    }
                    jArr3 = jArr5;
                    if (i37 != 8) {
                        break;
                    }
                } else {
                    jArr3 = jArr5;
                }
                if (i36 == length) {
                    break;
                }
                i36++;
                jArr5 = jArr3;
            }
        }
        int size2 = positionedItems.size();
        int i39 = 0;
        while (i39 < size2) {
            T t14 = positionedItems.get(i39);
            this.movingAwayKeys.m6201x(t14.getCom.expediagroup.ui.platform.mojo.protocol.model.Element.JSON_PROPERTY_KEY java.lang.String());
            if (m7982g(t14)) {
                LazyLayoutItemAnimator<T>.C2144b c2144bM6268c = this.keyToItemInfoMap.m6268c(t14.getCom.expediagroup.ui.platform.mojo.protocol.model.Element.JSON_PROPERTY_KEY java.lang.String());
                int iMo8161b = interfaceC2191v != null ? interfaceC2191v.mo8161b(t14.getCom.expediagroup.ui.platform.mojo.protocol.model.Element.JSON_PROPERTY_KEY java.lang.String()) : -1;
                boolean z15 = iMo8161b == -1 && interfaceC2191v != null;
                if (c2144bM6268c == null) {
                    LazyLayoutItemAnimator<T>.C2144b c2144b = new C2144b();
                    C2144b.m7993l(c2144b, t14, coroutineScope, graphicsContext, layoutMinOffset, layoutMaxOffset, 0, 32, null);
                    i19 = size2;
                    this.keyToItemInfoMap.m6177s(t14.getCom.expediagroup.ui.platform.mojo.protocol.model.Element.JSON_PROPERTY_KEY java.lang.String(), c2144b);
                    if (t14.getIndex() == iMo8161b || iMo8161b == -1) {
                        long jMo7943m = t14.mo7943m(0);
                        m7986k(t14, t14.getIsVertical() ? C42765n.m134811k(jMo7943m) : C42765n.m134810j(jMo7943m), c2144b);
                        if (z15) {
                            C2175n[] animations = c2144b.getAnimations();
                            for (C2175n c2175n : animations) {
                                if (c2175n != null) {
                                    c2175n.m8134k();
                                    Unit unit = Unit.f159932a;
                                }
                            }
                        }
                    } else if (iMo8161b < i35) {
                        this.movingInFromStartBound.add(t14);
                    } else {
                        this.movingInFromEndBound.add(t14);
                    }
                } else {
                    i19 = size2;
                    if (z14) {
                        C2144b.m7993l(c2144bM6268c, t14, coroutineScope, graphicsContext, layoutMinOffset, layoutMaxOffset, 0, 32, null);
                        C2175n[] animations2 = c2144bM6268c.getAnimations();
                        int length2 = animations2.length;
                        int i44 = 0;
                        while (i44 < length2) {
                            C2175n c2175n2 = animations2[i44];
                            C2175n[] c2175nArr2 = animations2;
                            int i45 = i35;
                            if (c2175n2 != null) {
                                i26 = i39;
                                i27 = length2;
                                if (!C42765n.m134809i(c2175n2.getRawOffset(), C2175n.INSTANCE.m8150a())) {
                                    c2175n2.m8133J(C42765n.m134814n(c2175n2.getRawOffset(), jM134819a));
                                }
                            } else {
                                i26 = i39;
                                i27 = length2;
                            }
                            i44++;
                            animations2 = c2175nArr2;
                            i35 = i45;
                            i39 = i26;
                            length2 = i27;
                        }
                        i24 = i35;
                        i25 = i39;
                        if (z15) {
                            for (C2175n c2175n3 : c2144bM6268c.getAnimations()) {
                                if (c2175n3 != null) {
                                    if (c2175n3.m8145v()) {
                                        this.disappearingItems.remove(c2175n3);
                                        InterfaceC59290o interfaceC59290o = this.displayingNode;
                                        if (interfaceC59290o != null) {
                                            C59292p.m185386a(interfaceC59290o);
                                            Unit unit2 = Unit.f159932a;
                                        }
                                    }
                                    c2175n3.m8134k();
                                }
                            }
                        }
                        m7979q(this, t14, false, 2, null);
                    }
                }
                i24 = i35;
                i25 = i39;
            } else {
                i19 = size2;
                i24 = i35;
                i25 = i39;
                m7988n(t14.getCom.expediagroup.ui.platform.mojo.protocol.model.Element.JSON_PROPERTY_KEY java.lang.String());
            }
            i39 = i25 + 1;
            i35 = i24;
            size2 = i19;
        }
        int i46 = 2;
        int[] iArr = new int[i29];
        for (int i47 = 0; i47 < i29; i47++) {
            iArr[i47] = 0;
        }
        if (!z14 || interfaceC2191v == null) {
            i14 = 2;
        } else {
            if (this.movingInFromStartBound.isEmpty()) {
                i14 = 2;
            } else {
                List<T> list = this.movingInFromStartBound;
                if (list.size() > 1) {
                    C41067j.m123543D(list, new C2147e(interfaceC2191v));
                }
                List<T> list2 = this.movingInFromStartBound;
                int size3 = list2.size();
                int i48 = 0;
                while (i48 < size3) {
                    T t15 = list2.get(i48);
                    int i49 = i46;
                    m7978l(this, t15, layoutMinOffset - m7991r(iArr, t15), null, 4, null);
                    m7979q(this, t15, false, i49, null);
                    i48++;
                    i46 = i49;
                }
                i14 = i46;
                ArraysKt___ArraysJvmKt.m123166x(iArr, 0, 0, 0, 6, null);
            }
            if (!this.movingInFromEndBound.isEmpty()) {
                List<T> list3 = this.movingInFromEndBound;
                if (list3.size() > 1) {
                    C41067j.m123543D(list3, new C2145c(interfaceC2191v));
                }
                List<T> list4 = this.movingInFromEndBound;
                int size4 = list4.size();
                for (int i54 = 0; i54 < size4; i54++) {
                    T t16 = list4.get(i54);
                    m7978l(this, t16, (layoutMaxOffset + m7991r(iArr, t16)) - t16.getMainAxisSizeWithSpacings(), null, 4, null);
                    m7979q(this, t16, false, i14, null);
                }
                ArraysKt___ArraysJvmKt.m123166x(iArr, 0, 0, 0, 6, null);
            }
        }
        C1770o0<Object> c1770o0 = this.movingAwayKeys;
        Object[] objArr4 = c1770o0.elements;
        long[] jArr6 = c1770o0.metadata;
        int length3 = jArr6.length - i14;
        if (length3 >= 0) {
            int i55 = 0;
            while (true) {
                long j15 = jArr6[i55];
                long[] jArr7 = jArr6;
                Object[] objArr5 = objArr4;
                if ((((~j15) << 7) & j15 & (-9187201950435737472L)) != -9187201950435737472L) {
                    int i56 = 8 - ((~(i55 - length3)) >>> 31);
                    int i57 = 0;
                    while (i57 < i56) {
                        if ((j15 & 255) < 128) {
                            Object obj = objArr5[(i55 << 3) + i57];
                            i17 = i57;
                            LazyLayoutItemAnimator<T>.C2144b c2144bM6268c2 = this.keyToItemInfoMap.m6268c(obj);
                            Intrinsics.m123812g(c2144bM6268c2);
                            LazyLayoutItemAnimator<T>.C2144b c2144b2 = c2144bM6268c2;
                            objArr2 = objArr5;
                            int iMo8161b2 = keyIndexMap.mo8161b(obj);
                            jArr2 = jArr7;
                            c2144b2.m8003j(Math.min(i29, c2144b2.getSpan()));
                            c2144b2.m8002i(Math.min(i29 - c2144b2.getSpan(), c2144b2.getLane()));
                            if (iMo8161b2 == -1) {
                                C2175n[] animations3 = c2144b2.getAnimations();
                                int length4 = animations3.length;
                                int i58 = 0;
                                boolean z16 = false;
                                int i59 = 0;
                                C2144b c2144b3 = c2144b2;
                                while (i58 < length4) {
                                    C2144b c2144b4 = c2144b3;
                                    C2175n c2175n4 = animations3[i58];
                                    int i64 = i59 + 1;
                                    if (c2175n4 != null) {
                                        if (c2175n4.m8145v()) {
                                            c2175nArr = animations3;
                                        } else if (c2175n4.m8144u()) {
                                            c2175n4.m8148y();
                                            c2144b4.getAnimations()[i59] = null;
                                            c2175nArr = animations3;
                                            this.disappearingItems.remove(c2175n4);
                                            InterfaceC59290o interfaceC59290o2 = this.displayingNode;
                                            if (interfaceC59290o2 != null) {
                                                C59292p.m185386a(interfaceC59290o2);
                                                Unit unit3 = Unit.f159932a;
                                            }
                                        } else {
                                            c2175nArr = animations3;
                                            if (c2175n4.getLayer() != null) {
                                                c2175n4.m8135l();
                                            }
                                            if (c2175n4.m8145v()) {
                                                this.disappearingItems.add(c2175n4);
                                                InterfaceC59290o interfaceC59290o3 = this.displayingNode;
                                                if (interfaceC59290o3 != null) {
                                                    C59292p.m185386a(interfaceC59290o3);
                                                    Unit unit4 = Unit.f159932a;
                                                }
                                            } else {
                                                c2175n4.m8148y();
                                                c2144b4.getAnimations()[i59] = null;
                                                i58++;
                                                i59 = i64;
                                                animations3 = c2175nArr;
                                                c2144b3 = c2144b4;
                                            }
                                        }
                                        z16 = true;
                                        i58++;
                                        i59 = i64;
                                        animations3 = c2175nArr;
                                        c2144b3 = c2144b4;
                                    } else {
                                        c2175nArr = animations3;
                                    }
                                    i58++;
                                    i59 = i64;
                                    animations3 = c2175nArr;
                                    c2144b3 = c2144b4;
                                }
                                if (!z16) {
                                    m7988n(obj);
                                }
                            } else {
                                C42753b constraints = c2144b2.getConstraints();
                                Intrinsics.m123812g(constraints);
                                InterfaceC2199z interfaceC2199zMo7951a = itemProvider.mo7951a(iMo8161b2, c2144b2.getLane(), c2144b2.getSpan(), constraints.getValue());
                                interfaceC2199zMo7951a.mo7938f(true);
                                C2175n[] animations4 = c2144b2.getAnimations();
                                int length5 = animations4.length;
                                int i65 = 0;
                                while (true) {
                                    if (i65 < length5) {
                                        C2175n c2175n5 = animations4[i65];
                                        int i66 = i65;
                                        if (c2175n5 != null) {
                                            boolean zM8146w = c2175n5.m8146w();
                                            i18 = length5;
                                            if (zM8146w) {
                                                break;
                                            }
                                        } else {
                                            i18 = length5;
                                        }
                                        i65 = i66 + 1;
                                        length5 = i18;
                                    } else if (interfaceC2191v == null || iMo8161b2 != interfaceC2191v.mo8161b(obj)) {
                                        break;
                                    } else {
                                        m7988n(obj);
                                    }
                                }
                                c2144b2.m8004k(interfaceC2199zMo7951a, coroutineScope, graphicsContext, layoutMinOffset, layoutMaxOffset, c2144b2.getCrossAxisOffset());
                                if (iMo8161b2 < this.firstVisibleIndex) {
                                    this.movingAwayToStartBound.add(interfaceC2199zMo7951a);
                                } else {
                                    this.movingAwayToEndBound.add(interfaceC2199zMo7951a);
                                }
                            }
                        } else {
                            i17 = i57;
                            objArr2 = objArr5;
                            jArr2 = jArr7;
                        }
                        j15 >>= 8;
                        i29 = laneCount;
                        i57 = i17 + 1;
                        jArr7 = jArr2;
                        objArr5 = objArr2;
                    }
                    objArr = objArr5;
                    jArr = jArr7;
                    if (i56 != 8) {
                        break;
                    }
                } else {
                    objArr = objArr5;
                    jArr = jArr7;
                }
                if (i55 == length3) {
                    break;
                }
                i55++;
                i29 = laneCount;
                objArr4 = objArr;
                jArr6 = jArr;
            }
        }
        if (this.movingAwayToStartBound.isEmpty()) {
            i15 = layoutWidth;
            i16 = layoutHeight;
        } else {
            List<T> list5 = this.movingAwayToStartBound;
            if (list5.size() > 1) {
                C41067j.m123543D(list5, new C2148f(keyIndexMap));
            }
            List<T> list6 = this.movingAwayToStartBound;
            int size5 = list6.size();
            for (int i67 = 0; i67 < size5; i67++) {
                T t17 = list6.get(i67);
                LazyLayoutItemAnimator<T>.C2144b c2144bM6268c3 = this.keyToItemInfoMap.m6268c(t17.getCom.expediagroup.ui.platform.mojo.protocol.model.Element.JSON_PROPERTY_KEY java.lang.String());
                Intrinsics.m123812g(c2144bM6268c3);
                LazyLayoutItemAnimator<T>.C2144b c2144b5 = c2144bM6268c3;
                t17.mo7940i((isLookingAhead ? m7983h((InterfaceC2199z) CollectionsKt.m123361v0(positionedItems)) : c2144b5.getLayoutMinOffset()) - m7991r(iArr, t17), c2144b5.getCrossAxisOffset(), layoutWidth, layoutHeight);
                if (z14) {
                    m7990p(t17, true);
                }
            }
            i15 = layoutWidth;
            i16 = layoutHeight;
            ArraysKt___ArraysJvmKt.m123166x(iArr, 0, 0, 0, 6, null);
        }
        if (!this.movingAwayToEndBound.isEmpty()) {
            List<T> list7 = this.movingAwayToEndBound;
            if (list7.size() > 1) {
                C41067j.m123543D(list7, new C2146d(keyIndexMap));
            }
            List<T> list8 = this.movingAwayToEndBound;
            int size6 = list8.size();
            for (int i68 = 0; i68 < size6; i68++) {
                T t18 = list8.get(i68);
                LazyLayoutItemAnimator<T>.C2144b c2144bM6268c4 = this.keyToItemInfoMap.m6268c(t18.getCom.expediagroup.ui.platform.mojo.protocol.model.Element.JSON_PROPERTY_KEY java.lang.String());
                Intrinsics.m123812g(c2144bM6268c4);
                LazyLayoutItemAnimator<T>.C2144b c2144b6 = c2144bM6268c4;
                t18.mo7940i((isLookingAhead ? m7983h((InterfaceC2199z) CollectionsKt.m123304G0(positionedItems)) : c2144b6.getLayoutMaxOffset() - t18.getMainAxisSizeWithSpacings()) + m7991r(iArr, t18), c2144b6.getCrossAxisOffset(), i15, i16);
                if (z14) {
                    m7990p(t18, true);
                }
            }
        }
        List<T> list9 = this.movingAwayToStartBound;
        C41070m.m123569d0(list9);
        Unit unit5 = Unit.f159932a;
        positionedItems.addAll(0, list9);
        positionedItems.addAll(this.movingAwayToEndBound);
        this.movingInFromStartBound.clear();
        this.movingInFromEndBound.clear();
        this.movingAwayToStartBound.clear();
        this.movingAwayToEndBound.clear();
        this.movingAwayKeys.m6190m();
    }

    /* renamed from: n */
    public final void m7988n(Object key) {
        C2175n[] animations;
        LazyLayoutItemAnimator<T>.C2144b c2144bM6174p = this.keyToItemInfoMap.m6174p(key);
        if (c2144bM6174p == null || (animations = c2144bM6174p.getAnimations()) == null) {
            return;
        }
        for (C2175n c2175n : animations) {
            if (c2175n != null) {
                c2175n.m8148y();
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x0059  */
    /* renamed from: o */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void m7989o() {
        /*
            r14 = this;
            androidx.collection.n0<java.lang.Object, androidx.compose.foundation.lazy.layout.LazyLayoutItemAnimator<T>$b> r0 = r14.keyToItemInfoMap
            boolean r0 = r0.m6272g()
            if (r0 == 0) goto L63
            androidx.collection.n0<java.lang.Object, androidx.compose.foundation.lazy.layout.LazyLayoutItemAnimator<T>$b> r0 = r14.keyToItemInfoMap
            java.lang.Object[] r1 = r0.values
            long[] r0 = r0.metadata
            int r2 = r0.length
            int r2 = r2 + (-2)
            if (r2 < 0) goto L5e
            r3 = 0
            r4 = r3
        L15:
            r5 = r0[r4]
            long r7 = ~r5
            r9 = 7
            long r7 = r7 << r9
            long r7 = r7 & r5
            r9 = -9187201950435737472(0x8080808080808080, double:-2.937446524422997E-306)
            long r7 = r7 & r9
            int r7 = (r7 > r9 ? 1 : (r7 == r9 ? 0 : -1))
            if (r7 == 0) goto L59
            int r7 = r4 - r2
            int r7 = ~r7
            int r7 = r7 >>> 31
            r8 = 8
            int r7 = 8 - r7
            r9 = r3
        L2f:
            if (r9 >= r7) goto L57
            r10 = 255(0xff, double:1.26E-321)
            long r10 = r10 & r5
            r12 = 128(0x80, double:6.32E-322)
            int r10 = (r10 > r12 ? 1 : (r10 == r12 ? 0 : -1))
            if (r10 >= 0) goto L53
            int r10 = r4 << 3
            int r10 = r10 + r9
            r10 = r1[r10]
            androidx.compose.foundation.lazy.layout.LazyLayoutItemAnimator$b r10 = (androidx.compose.foundation.lazy.layout.LazyLayoutItemAnimator.C2144b) r10
            androidx.compose.foundation.lazy.layout.n[] r10 = r10.getAnimations()
            int r11 = r10.length
            r12 = r3
        L47:
            if (r12 >= r11) goto L53
            r13 = r10[r12]
            if (r13 == 0) goto L50
            r13.m8148y()
        L50:
            int r12 = r12 + 1
            goto L47
        L53:
            long r5 = r5 >> r8
            int r9 = r9 + 1
            goto L2f
        L57:
            if (r7 != r8) goto L5e
        L59:
            if (r4 == r2) goto L5e
            int r4 = r4 + 1
            goto L15
        L5e:
            androidx.collection.n0<java.lang.Object, androidx.compose.foundation.lazy.layout.LazyLayoutItemAnimator<T>$b> r0 = r14.keyToItemInfoMap
            r0.m6167i()
        L63:
            androidx.compose.foundation.lazy.layout.v$a r0 = androidx.compose.foundation.lazy.layout.InterfaceC2191v.INSTANCE
            r14.keyIndexMap = r0
            r0 = -1
            r14.firstVisibleIndex = r0
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.foundation.lazy.layout.LazyLayoutItemAnimator.m7989o():void");
    }

    /* renamed from: p */
    public final void m7990p(T item, boolean isMovingAway) {
        LazyLayoutItemAnimator<T>.C2144b c2144bM6268c = this.keyToItemInfoMap.m6268c(item.getCom.expediagroup.ui.platform.mojo.protocol.model.Element.JSON_PROPERTY_KEY java.lang.String());
        Intrinsics.m123812g(c2144bM6268c);
        C2175n[] animations = c2144bM6268c.getAnimations();
        int length = animations.length;
        int i14 = 0;
        int i15 = 0;
        while (i14 < length) {
            C2175n c2175n = animations[i14];
            int i16 = i15 + 1;
            if (c2175n != null) {
                long jMo7943m = item.mo7943m(i15);
                long jM8142s = c2175n.getRawOffset();
                if (!C42765n.m134809i(jM8142s, C2175n.INSTANCE.m8150a()) && !C42765n.m134809i(jM8142s, jMo7943m)) {
                    c2175n.m8136m(C42765n.m134813m(jMo7943m, jM8142s), isMovingAway);
                }
                c2175n.m8133J(jMo7943m);
            }
            i14++;
            i15 = i16;
        }
    }

    /* renamed from: r */
    public final int m7991r(int[] iArr, T t14) {
        int iMo7944n = t14.getLane();
        int iMo7936d = t14.getSpan() + iMo7944n;
        int iMax = 0;
        while (iMo7944n < iMo7936d) {
            int iMo7941k = iArr[iMo7944n] + t14.getMainAxisSizeWithSpacings();
            iArr[iMo7944n] = iMo7941k;
            iMax = Math.max(iMax, iMo7941k);
            iMo7944n++;
        }
        return iMax;
    }
}
