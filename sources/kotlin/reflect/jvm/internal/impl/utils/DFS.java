package kotlin.reflect.jvm.internal.impl.utils;

import com.google.android.gms.common.ConnectionResult;
import java.util.Collection;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.Set;
import kotlin.jvm.functions.Function1;
import org.jetbrains.annotations.NotNull;

/* loaded from: classes11.dex */
public class DFS {

    public static abstract class CollectingNodeHandler<N, R, C extends Iterable<R>> extends AbstractNodeHandler<N, C> {

        /* renamed from: a */
        @NotNull
        public final C f164172a;

        public CollectingNodeHandler(@NotNull C c14) {
            if (c14 == null) {
                m130035d(0);
            }
            this.f164172a = c14;
        }

        /* renamed from: d */
        public static /* synthetic */ void m130035d(int i14) {
            String str = i14 != 1 ? "Argument for @NotNull parameter '%s' of %s.%s must not be null" : "@NotNull method %s.%s must not return null";
            Object[] objArr = new Object[i14 != 1 ? 3 : 2];
            if (i14 != 1) {
                objArr[0] = "result";
            } else {
                objArr[0] = "kotlin/reflect/jvm/internal/impl/utils/DFS$CollectingNodeHandler";
            }
            if (i14 != 1) {
                objArr[1] = "kotlin/reflect/jvm/internal/impl/utils/DFS$CollectingNodeHandler";
            } else {
                objArr[1] = "result";
            }
            if (i14 != 1) {
                objArr[2] = "<init>";
            }
            String str2 = String.format(str, objArr);
            if (i14 == 1) {
                throw new IllegalStateException(str2);
            }
        }

        @Override // kotlin.reflect.jvm.internal.impl.utils.DFS.NodeHandler
        @NotNull
        /* renamed from: e, reason: merged with bridge method [inline-methods] */
        public C mo124790a() {
            C c14 = this.f164172a;
            if (c14 == null) {
                m130035d(1);
            }
            return c14;
        }
    }

    public interface Neighbors<N> {
        @NotNull
        /* renamed from: a */
        Iterable<? extends N> mo114662a(N n14);
    }

    public interface NodeHandler<N, R> {
        /* renamed from: a */
        R mo124790a();

        /* renamed from: b */
        boolean mo124019b(N n14);

        /* renamed from: c */
        void mo128898c(N n14);
    }

    public static abstract class NodeHandlerWithListResult<N, R> extends CollectingNodeHandler<N, R, LinkedList<R>> {
        public NodeHandlerWithListResult() {
            super(new LinkedList());
        }
    }

    public interface Visited<N> {
        /* renamed from: a */
        boolean mo130037a(N n14);
    }

    public static class VisitedWithSet<N> implements Visited<N> {

        /* renamed from: a */
        public final Set<N> f164173a;

        public VisitedWithSet() {
            this(new HashSet());
        }

        /* renamed from: b */
        public static /* synthetic */ void m130038b(int i14) {
            throw new IllegalArgumentException(String.format("Argument for @NotNull parameter '%s' of %s.%s must not be null", "visited", "kotlin/reflect/jvm/internal/impl/utils/DFS$VisitedWithSet", "<init>"));
        }

        @Override // kotlin.reflect.jvm.internal.impl.utils.DFS.Visited
        /* renamed from: a */
        public boolean mo130037a(N n14) {
            return this.f164173a.add(n14);
        }

        public VisitedWithSet(@NotNull Set<N> set) {
            if (set == null) {
                m130038b(0);
            }
            this.f164173a = set;
        }
    }

    /* JADX INFO: Add missing generic type declarations: [N] */
    /* renamed from: kotlin.reflect.jvm.internal.impl.utils.DFS$a */
    public static class C41341a<N> extends AbstractNodeHandler<N, Boolean> {

        /* renamed from: a */
        public final /* synthetic */ Function1 f164174a;

        /* renamed from: b */
        public final /* synthetic */ boolean[] f164175b;

        public C41341a(Function1 function1, boolean[] zArr) {
            this.f164174a = function1;
            this.f164175b = zArr;
        }

        @Override // kotlin.reflect.jvm.internal.impl.utils.DFS.AbstractNodeHandler, kotlin.reflect.jvm.internal.impl.utils.DFS.NodeHandler
        /* renamed from: b */
        public boolean mo124019b(N n14) {
            if (((Boolean) this.f164174a.invoke(n14)).booleanValue()) {
                this.f164175b[0] = true;
            }
            return !this.f164175b[0];
        }

        @Override // kotlin.reflect.jvm.internal.impl.utils.DFS.NodeHandler
        /* renamed from: d, reason: merged with bridge method [inline-methods] */
        public Boolean mo124790a() {
            return Boolean.valueOf(this.f164175b[0]);
        }
    }

    /* renamed from: a */
    public static /* synthetic */ void m130030a(int i14) {
        Object[] objArr = new Object[3];
        switch (i14) {
            case 1:
            case 5:
            case 8:
            case 11:
            case 15:
            case 18:
            case 21:
            case ConnectionResult.API_DISABLED /* 23 */:
                objArr[0] = "neighbors";
                break;
            case 2:
            case 12:
            case 16:
            case 19:
            case 24:
                objArr[0] = "visited";
                break;
            case 3:
            case 6:
            case 13:
            case 25:
                objArr[0] = "handler";
                break;
            case 4:
            case 7:
            case 17:
            case 20:
            default:
                objArr[0] = "nodes";
                break;
            case 9:
                objArr[0] = "predicate";
                break;
            case 10:
            case 14:
                objArr[0] = "node";
                break;
            case 22:
                objArr[0] = "current";
                break;
        }
        objArr[1] = "kotlin/reflect/jvm/internal/impl/utils/DFS";
        switch (i14) {
            case 7:
            case 8:
            case 9:
                objArr[2] = "ifAny";
                break;
            case 10:
            case 11:
            case 12:
            case 13:
            case 14:
            case 15:
            case 16:
                objArr[2] = "dfsFromNode";
                break;
            case 17:
            case 18:
            case 19:
            case 20:
            case 21:
                objArr[2] = "topologicalOrder";
                break;
            case 22:
            case ConnectionResult.API_DISABLED /* 23 */:
            case 24:
            case 25:
                objArr[2] = "doDfs";
                break;
            default:
                objArr[2] = "dfs";
                break;
        }
        throw new IllegalArgumentException(String.format("Argument for @NotNull parameter '%s' of %s.%s must not be null", objArr));
    }

    /* renamed from: b */
    public static <N, R> R m130031b(@NotNull Collection<N> collection, @NotNull Neighbors<N> neighbors, @NotNull NodeHandler<N, R> nodeHandler) {
        if (collection == null) {
            m130030a(4);
        }
        if (neighbors == null) {
            m130030a(5);
        }
        if (nodeHandler == null) {
            m130030a(6);
        }
        return (R) m130032c(collection, neighbors, new VisitedWithSet(), nodeHandler);
    }

    /* renamed from: c */
    public static <N, R> R m130032c(@NotNull Collection<N> collection, @NotNull Neighbors<N> neighbors, @NotNull Visited<N> visited, @NotNull NodeHandler<N, R> nodeHandler) {
        if (collection == null) {
            m130030a(0);
        }
        if (neighbors == null) {
            m130030a(1);
        }
        if (visited == null) {
            m130030a(2);
        }
        if (nodeHandler == null) {
            m130030a(3);
        }
        Iterator<N> it = collection.iterator();
        while (it.hasNext()) {
            m130033d(it.next(), neighbors, visited, nodeHandler);
        }
        return nodeHandler.mo124790a();
    }

    /* renamed from: d */
    public static <N> void m130033d(@NotNull N n14, @NotNull Neighbors<N> neighbors, @NotNull Visited<N> visited, @NotNull NodeHandler<N, ?> nodeHandler) {
        if (n14 == null) {
            m130030a(22);
        }
        if (neighbors == null) {
            m130030a(23);
        }
        if (visited == null) {
            m130030a(24);
        }
        if (nodeHandler == null) {
            m130030a(25);
        }
        if (visited.mo130037a(n14) && nodeHandler.mo124019b(n14)) {
            Iterator<? extends N> it = neighbors.mo114662a(n14).iterator();
            while (it.hasNext()) {
                m130033d(it.next(), neighbors, visited, nodeHandler);
            }
            nodeHandler.mo128898c(n14);
        }
    }

    /* renamed from: e */
    public static <N> Boolean m130034e(@NotNull Collection<N> collection, @NotNull Neighbors<N> neighbors, @NotNull Function1<N, Boolean> function1) {
        if (collection == null) {
            m130030a(7);
        }
        if (neighbors == null) {
            m130030a(8);
        }
        if (function1 == null) {
            m130030a(9);
        }
        return (Boolean) m130031b(collection, neighbors, new C41341a(function1, new boolean[1]));
    }

    public static abstract class AbstractNodeHandler<N, R> implements NodeHandler<N, R> {
        @Override // kotlin.reflect.jvm.internal.impl.utils.DFS.NodeHandler
        /* renamed from: b */
        public boolean mo124019b(N n14) {
            return true;
        }

        @Override // kotlin.reflect.jvm.internal.impl.utils.DFS.NodeHandler
        /* renamed from: c */
        public void mo128898c(N n14) {
        }
    }
}
