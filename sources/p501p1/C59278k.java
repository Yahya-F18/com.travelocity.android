package p501p1;

import androidx.compose.p019ui.node.LayoutNode;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.Comparator;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import p461o1.C56809a;

/* compiled from: DepthSortedSet.kt */
@Metadata(m122959d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010%\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0000\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0015\u0010\b\u001a\u00020\u00022\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0015\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\u000b\u0010\fJ\u0015\u0010\r\u001a\u00020\u00022\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\r\u0010\tJ\r\u0010\u000e\u001a\u00020\u0006¢\u0006\u0004\b\u000e\u0010\u000fJ\r\u0010\u0010\u001a\u00020\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\u000f\u0010\u0013\u001a\u00020\u0012H\u0016¢\u0006\u0004\b\u0013\u0010\u0014R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\u0015R'\u0010\u001b\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00170\u00168BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\b\u0010\u0018\u001a\u0004\b\u0019\u0010\u001aR$\u0010\u001f\u001a\u0012\u0012\u0004\u0012\u00020\u00060\u001cj\b\u0012\u0004\u0012\u00020\u0006`\u001d8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010\u001eR\u001a\u0010\"\u001a\b\u0012\u0004\u0012\u00020\u00060 8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010!¨\u0006#"}, m122960d2 = {"Lp1/k;", "", "", "extraAssertions", "<init>", "(Z)V", "Landroidx/compose/ui/node/LayoutNode;", "node", "b", "(Landroidx/compose/ui/node/LayoutNode;)Z", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Landroidx/compose/ui/node/LayoutNode;)V", PhoneLaunchActivity.TAG, "e", "()Landroidx/compose/ui/node/LayoutNode;", "d", "()Z", "", "toString", "()Ljava/lang/String;", "Z", "", "", "Lkotlin/Lazy;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()Ljava/util/Map;", "mapOfOriginalDepth", "Ljava/util/Comparator;", "Lkotlin/Comparator;", "Ljava/util/Comparator;", "DepthComparator", "Lp1/n1;", "Lp1/n1;", "set", "ui_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: p1.k */
/* loaded from: classes.dex */
public final class C59278k {

    /* renamed from: a, reason: from kotlin metadata */
    public final boolean extraAssertions;

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final Lazy mapOfOriginalDepth = LazyKt__LazyJVMKt.m122955a(LazyThreadSafetyMode.f159891f, b.f235558d);

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public final Comparator<LayoutNode> DepthComparator;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final C59289n1<LayoutNode> set;

    /* compiled from: DepthSortedSet.kt */
    @Metadata(m122959d1 = {"\u0000\u001d\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\u0012\u0012\u0004\u0012\u00020\u00020\u0001j\b\u0012\u0004\u0012\u00020\u0002`\u0003J\u001f\u0010\u0004\u001a\u00020\u00062\u0006\u0010\u0004\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0004\u0010\u0007¨\u0006\b"}, m122960d2 = {"p1/k$a", "Ljava/util/Comparator;", "Landroidx/compose/ui/node/LayoutNode;", "Lkotlin/Comparator;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "b", "", "(Landroidx/compose/ui/node/LayoutNode;Landroidx/compose/ui/node/LayoutNode;)I", "ui_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
    /* renamed from: p1.k$a */
    public static final class a implements Comparator<LayoutNode> {
        @Override // java.util.Comparator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public int compare(@NotNull LayoutNode a14, @NotNull LayoutNode b14) {
            int iM123814i = Intrinsics.m123814i(a14.getDepth(), b14.getDepth());
            return iM123814i != 0 ? iM123814i : Intrinsics.m123814i(a14.hashCode(), b14.hashCode());
        }
    }

    /* compiled from: DepthSortedSet.kt */
    @Metadata(m122959d1 = {"\u0000\u0010\n\u0002\u0010%\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0002\u0010\u0003\u001a\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m122960d2 = {"", "Landroidx/compose/ui/node/LayoutNode;", "", "g", "()Ljava/util/Map;"}, m122961k = 3, m122962mv = {1, 8, 0})
    /* renamed from: p1.k$b */
    public static final class b extends Lambda implements Function0<Map<LayoutNode, Integer>> {

        /* renamed from: d */
        public static final b f235558d = new b();

        public b() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        @NotNull
        /* renamed from: g, reason: merged with bridge method [inline-methods] */
        public final Map<LayoutNode, Integer> invoke() {
            return new LinkedHashMap();
        }
    }

    public C59278k(boolean z14) {
        this.extraAssertions = z14;
        a aVar = new a();
        this.DepthComparator = aVar;
        this.set = new C59289n1<>(aVar);
    }

    /* renamed from: a */
    public final void m185295a(@NotNull LayoutNode node) {
        if (!node.m14235M0()) {
            C56809a.m177183b("DepthSortedSet.add called on an unattached node");
        }
        if (this.extraAssertions) {
            Integer num = m185297c().get(node);
            if (num == null) {
                m185297c().put(node, Integer.valueOf(node.getDepth()));
            } else {
                if (!(num.intValue() == node.getDepth())) {
                    C56809a.m177183b("invalid node depth");
                }
            }
        }
        this.set.add(node);
    }

    /* renamed from: b */
    public final boolean m185296b(@NotNull LayoutNode node) {
        boolean zContains = this.set.contains(node);
        if (this.extraAssertions) {
            if (!(zContains == m185297c().containsKey(node))) {
                C56809a.m177183b("inconsistency in TreeSet");
            }
        }
        return zContains;
    }

    /* renamed from: c */
    public final Map<LayoutNode, Integer> m185297c() {
        return (Map) this.mapOfOriginalDepth.getValue();
    }

    /* renamed from: d */
    public final boolean m185298d() {
        return this.set.isEmpty();
    }

    @NotNull
    /* renamed from: e */
    public final LayoutNode m185299e() {
        LayoutNode layoutNodeFirst = this.set.first();
        m185300f(layoutNodeFirst);
        return layoutNodeFirst;
    }

    /* renamed from: f */
    public final boolean m185300f(@NotNull LayoutNode node) {
        if (!node.m14235M0()) {
            C56809a.m177183b("DepthSortedSet.remove called on an unattached node");
        }
        boolean zRemove = this.set.remove(node);
        if (this.extraAssertions) {
            if (!Intrinsics.m123810e(m185297c().remove(node), zRemove ? Integer.valueOf(node.getDepth()) : null)) {
                C56809a.m177183b("invalid node depth");
            }
        }
        return zRemove;
    }

    @NotNull
    public String toString() {
        return this.set.toString();
    }
}
