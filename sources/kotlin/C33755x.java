package kotlin;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import androidx.collection.C1742b1;
import androidx.collection.C1748d1;
import androidx.navigation.common.C4604R;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.LocalStatePropertyMutation;
import com.expediagroup.p150ui.platform.mojo.protocol.model.TabElement;
import com.google.android.libraries.places.api.model.PlaceTypes;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.NoSuchElementException;
import kotlin.C33752u;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.C41063f;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.markers.KMappedMarker;
import kotlin.jvm.internal.markers.KMutableIterator;
import kotlin.sequences.SequencesKt__SequencesKt;
import kotlin.sequences.SequencesKt___SequencesKt;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;

/* compiled from: NavGraph.kt */
@Metadata(m122959d1 = {"\u0000n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u001c\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u001e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010)\n\u0002\b\n\n\u0002\u0010\u0000\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0017\b\u0016\u0018\u0000 N2\u00020\u00012\b\u0012\u0004\u0012\u00020\u00010\u0002:\u0001OB\u0017\u0012\u000e\u0010\u0004\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00000\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u001f\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\f\u0010\rJ\u0019\u0010\u0011\u001a\u0004\u0018\u00010\u00102\u0006\u0010\u000f\u001a\u00020\u000eH\u0017¢\u0006\u0004\b\u0011\u0010\u0012J\u0015\u0010\u0014\u001a\u00020\u000b2\u0006\u0010\u0013\u001a\u00020\u0001¢\u0006\u0004\b\u0014\u0010\u0015J\u001d\u0010\u0018\u001a\u00020\u000b2\u000e\u0010\u0017\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\u0019\u0010\u001c\u001a\u0004\u0018\u00010\u00012\b\b\u0001\u0010\u001b\u001a\u00020\u001a¢\u0006\u0004\b\u001c\u0010\u001dJ\u0019\u0010 \u001a\u0004\u0018\u00010\u00012\b\u0010\u001f\u001a\u0004\u0018\u00010\u001e¢\u0006\u0004\b \u0010!J#\u0010$\u001a\u0004\u0018\u00010\u00012\b\b\u0001\u0010\u001b\u001a\u00020\u001a2\u0006\u0010#\u001a\u00020\"H\u0007¢\u0006\u0004\b$\u0010%J!\u0010&\u001a\u0004\u0018\u00010\u00012\u0006\u0010\u001f\u001a\u00020\u001e2\u0006\u0010#\u001a\u00020\"H\u0007¢\u0006\u0004\b&\u0010'J\u0016\u0010)\u001a\b\u0012\u0004\u0012\u00020\u00010(H\u0086\u0002¢\u0006\u0004\b)\u0010*J\u0015\u0010,\u001a\u00020\u000b2\u0006\u0010+\u001a\u00020\u001a¢\u0006\u0004\b,\u0010-J\u0015\u0010/\u001a\u00020\u000b2\u0006\u0010.\u001a\u00020\u001e¢\u0006\u0004\b/\u00100J\u000f\u00101\u001a\u00020\u001eH\u0016¢\u0006\u0004\b1\u00102J\u001a\u00105\u001a\u00020\"2\b\u00104\u001a\u0004\u0018\u000103H\u0096\u0002¢\u0006\u0004\b5\u00106J\u000f\u00107\u001a\u00020\u001aH\u0016¢\u0006\u0004\b7\u00108R\u001d\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u0001098G¢\u0006\f\n\u0004\b:\u0010;\u001a\u0004\b<\u0010=R\u0016\u0010+\u001a\u00020\u001a8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b>\u0010?R\u0018\u0010B\u001a\u0004\u0018\u00010\u001e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b@\u0010AR.\u0010F\u001a\u0004\u0018\u00010\u001e2\b\u0010.\u001a\u0004\u0018\u00010\u001e8\u0006@BX\u0086\u000e¢\u0006\u0012\n\u0004\bC\u0010A\u001a\u0004\bD\u00102\"\u0004\bE\u00100R\u0014\u0010H\u001a\u00020\u001e8WX\u0096\u0004¢\u0006\u0006\u001a\u0004\bG\u00102R$\u0010K\u001a\u00020\u001a2\u0006\u0010+\u001a\u00020\u001a8G@BX\u0086\u000e¢\u0006\f\u001a\u0004\bI\u00108\"\u0004\bJ\u0010-R\u0011\u0010M\u001a\u00020\u001e8G¢\u0006\u0006\u001a\u0004\bL\u00102¨\u0006P"}, m122960d2 = {"Li7/x;", "Li7/u;", "", "Li7/j0;", "navGraphNavigator", "<init>", "(Li7/j0;)V", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "", "C", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "Li7/t;", "navDeepLinkRequest", "Li7/u$b;", "B", "(Li7/t;)Li7/u$b;", "node", "K", "(Li7/u;)V", "", "nodes", "L", "(Ljava/util/Collection;)V", "", "resId", "M", "(I)Li7/u;", "", PlaceTypes.ROUTE, "P", "(Ljava/lang/String;)Li7/u;", "", "searchParents", "N", "(IZ)Li7/u;", "Q", "(Ljava/lang/String;Z)Li7/u;", "", "iterator", "()Ljava/util/Iterator;", "startDestId", "V", "(I)V", "startDestRoute", "W", "(Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "other", "equals", "(Ljava/lang/Object;)Z", "hashCode", "()I", "Landroidx/collection/b1;", "o", "Landroidx/collection/b1;", "R", "()Landroidx/collection/b1;", "p", "I", "q", "Ljava/lang/String;", "startDestIdName", "r", "U", "Y", "startDestinationRoute", "t", TabElement.JSON_PROPERTY_DISPLAY_NAME, "T", "X", "startDestinationId", "S", "startDestDisplayName", "s", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "navigation-common_release"}, m122961k = 1, m122962mv = {1, 6, 0}, m122964xi = 48)
/* renamed from: i7.x */
/* loaded from: classes12.dex */
public class C33755x extends C33752u implements Iterable<C33752u>, KMappedMarker {

    /* renamed from: s, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* renamed from: o, reason: from kotlin metadata */
    @NotNull
    public final C1742b1<C33752u> nodes;

    /* renamed from: p, reason: from kotlin metadata */
    public int startDestId;

    /* renamed from: q, reason: from kotlin metadata */
    public String startDestIdName;

    /* renamed from: r, reason: from kotlin metadata */
    public String startDestinationRoute;

    /* compiled from: NavGraph.kt */
    @Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0006\u001a\u00020\u0005*\u00020\u0004H\u0007¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, m122960d2 = {"Li7/x$a;", "", "<init>", "()V", "Li7/x;", "Li7/u;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Li7/x;)Li7/u;", "navigation-common_release"}, m122961k = 1, m122962mv = {1, 6, 0}, m122964xi = 48)
    /* renamed from: i7.x$a, reason: from kotlin metadata */
    public static final class Companion {

        /* compiled from: NavGraph.kt */
        @Metadata(m122959d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0002\u001a\u0004\u0018\u00010\u00002\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Li7/u;", "it", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Li7/u;)Li7/u;"}, m122961k = 3, m122962mv = {1, 6, 0})
        /* renamed from: i7.x$a$a, reason: collision with other inner class name */
        public static final class C89790a extends Lambda implements Function1<C33752u, C33752u> {

            /* renamed from: d */
            public static final C89790a f127594d = new C89790a();

            public C89790a() {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public final C33752u invoke(@NotNull C33752u it) {
                Intrinsics.checkNotNullParameter(it, "it");
                if (!(it instanceof C33755x)) {
                    return null;
                }
                C33755x c33755x = (C33755x) it;
                return c33755x.m100410M(c33755x.getStartDestId());
            }
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @JvmStatic
        @NotNull
        /* renamed from: a */
        public final C33752u m100422a(@NotNull C33755x c33755x) {
            Intrinsics.checkNotNullParameter(c33755x, "<this>");
            return (C33752u) SequencesKt___SequencesKt.m130146z(SequencesKt__SequencesKt.m130115i(c33755x.m100410M(c33755x.getStartDestId()), C89790a.f127594d));
        }

        public Companion() {
        }
    }

    /* compiled from: NavGraph.kt */
    @Metadata(m122959d1 = {"\u0000%\n\u0000\n\u0002\u0010)\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0007*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001J\u0010\u0010\u0004\u001a\u00020\u0003H\u0096\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001a\u00020\u0002H\u0096\u0002¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\t\u0010\nR\u0016\u0010\u000e\u001a\u00020\u000b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\f\u0010\rR\u0016\u0010\u0011\u001a\u00020\u00038\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010¨\u0006\u0012"}, m122960d2 = {"i7/x$b", "", "Li7/u;", "", "hasNext", "()Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Li7/u;", "", "remove", "()V", "", "d", "I", LocalStatePropertyMutation.JSON_PROPERTY_INDEX, "e", "Z", "wentToNext", "navigation-common_release"}, m122961k = 1, m122962mv = {1, 6, 0}, m122964xi = 48)
    /* renamed from: i7.x$b */
    public static final class b implements Iterator<C33752u>, KMutableIterator {

        /* renamed from: d, reason: from kotlin metadata */
        public int index = -1;

        /* renamed from: e, reason: from kotlin metadata */
        public boolean wentToNext;

        public b() {
        }

        @Override // java.util.Iterator
        @NotNull
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public C33752u next() {
            if (!hasNext()) {
                throw new NoSuchElementException();
            }
            this.wentToNext = true;
            C1742b1<C33752u> c1742b1M100414R = C33755x.this.m100414R();
            int i14 = this.index + 1;
            this.index = i14;
            C33752u c33752uM6003p = c1742b1M100414R.m6003p(i14);
            Intrinsics.checkNotNullExpressionValue(c33752uM6003p, "nodes.valueAt(++index)");
            return c33752uM6003p;
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this.index + 1 < C33755x.this.m100414R().m6002o();
        }

        @Override // java.util.Iterator
        public void remove() {
            if (!this.wentToNext) {
                throw new IllegalStateException("You must call next() before you can remove an element");
            }
            C1742b1<C33752u> c1742b1M100414R = C33755x.this.m100414R();
            c1742b1M100414R.m6003p(this.index).m100385G(null);
            c1742b1M100414R.m6000m(this.index);
            this.index--;
            this.wentToNext = false;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C33755x(@NotNull AbstractC33737j0<? extends C33755x> navGraphNavigator) {
        super(navGraphNavigator);
        Intrinsics.checkNotNullParameter(navGraphNavigator, "navGraphNavigator");
        this.nodes = new C1742b1<>();
    }

    @Override // kotlin.C33752u
    /* renamed from: B */
    public C33752u.b mo100381B(@NotNull C33751t navDeepLinkRequest) {
        Intrinsics.checkNotNullParameter(navDeepLinkRequest, "navDeepLinkRequest");
        C33752u.b bVarMo100381B = super.mo100381B(navDeepLinkRequest);
        ArrayList arrayList = new ArrayList();
        Iterator<C33752u> it = iterator();
        while (it.hasNext()) {
            C33752u.b bVarMo100381B2 = it.next().mo100381B(navDeepLinkRequest);
            if (bVarMo100381B2 != null) {
                arrayList.add(bVarMo100381B2);
            }
        }
        return (C33752u.b) CollectionsKt.m123308K0(C41063f.m123532s(bVarMo100381B, (C33752u.b) CollectionsKt.m123308K0(arrayList)));
    }

    @Override // kotlin.C33752u
    /* renamed from: C */
    public void mo100029C(@NotNull Context context, @NotNull AttributeSet attrs) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(attrs, "attrs");
        super.mo100029C(context, attrs);
        TypedArray typedArrayObtainAttributes = context.getResources().obtainAttributes(attrs, C4604R.styleable.NavGraphNavigator);
        Intrinsics.checkNotNullExpressionValue(typedArrayObtainAttributes, "context.resources.obtain…vGraphNavigator\n        )");
        m100420X(typedArrayObtainAttributes.getResourceId(C4604R.styleable.NavGraphNavigator_startDestination, 0));
        this.startDestIdName = C33752u.INSTANCE.m100400b(context, this.startDestId);
        Unit unit = Unit.f159932a;
        typedArrayObtainAttributes.recycle();
    }

    /* renamed from: K */
    public final void m100408K(@NotNull C33752u node) {
        Intrinsics.checkNotNullParameter(node, "node");
        int id4 = node.getId();
        String route = node.getCom.google.android.libraries.places.api.model.PlaceTypes.ROUTE java.lang.String();
        if (id4 == 0 && route == null) {
            throw new IllegalArgumentException("Destinations must have an id or route. Call setId(), setRoute(), or include an android:id or app:route in your navigation XML.");
        }
        if (getCom.google.android.libraries.places.api.model.PlaceTypes.ROUTE java.lang.String() != null && Intrinsics.m123810e(route, getCom.google.android.libraries.places.api.model.PlaceTypes.ROUTE java.lang.String())) {
            throw new IllegalArgumentException(("Destination " + node + " cannot have the same route as graph " + this).toString());
        }
        if (id4 == getId()) {
            throw new IllegalArgumentException(("Destination " + node + " cannot have the same id as graph " + this).toString());
        }
        C33752u c33752uM5994g = this.nodes.m5994g(id4);
        if (c33752uM5994g == node) {
            return;
        }
        if (node.getCom.expediagroup.ui.platform.mojo.protocol.model.LocalState.JSON_PROPERTY_PARENT java.lang.String() != null) {
            throw new IllegalStateException("Destination already has a parent set. Call NavGraph.remove() to remove the previous parent.");
        }
        if (c33752uM5994g != null) {
            c33752uM5994g.m100385G(null);
        }
        node.m100385G(this);
        this.nodes.m5999l(node.getId(), node);
    }

    /* renamed from: L */
    public final void m100409L(@NotNull Collection<? extends C33752u> nodes) {
        Intrinsics.checkNotNullParameter(nodes, "nodes");
        for (C33752u c33752u : nodes) {
            if (c33752u != null) {
                m100408K(c33752u);
            }
        }
    }

    /* renamed from: M */
    public final C33752u m100410M(int resId) {
        return m100411N(resId, true);
    }

    /* renamed from: N */
    public final C33752u m100411N(int resId, boolean searchParents) {
        C33752u c33752uM5994g = this.nodes.m5994g(resId);
        if (c33752uM5994g != null) {
            return c33752uM5994g;
        }
        if (!searchParents || getCom.expediagroup.ui.platform.mojo.protocol.model.LocalState.JSON_PROPERTY_PARENT java.lang.String() == null) {
            return null;
        }
        C33755x parent = getCom.expediagroup.ui.platform.mojo.protocol.model.LocalState.JSON_PROPERTY_PARENT java.lang.String();
        Intrinsics.m123812g(parent);
        return parent.m100410M(resId);
    }

    /* renamed from: P */
    public final C33752u m100412P(String route) {
        if (route == null || StringsKt.m130339n0(route)) {
            return null;
        }
        return m100413Q(route, true);
    }

    /* renamed from: Q */
    public final C33752u m100413Q(@NotNull String route, boolean searchParents) {
        Intrinsics.checkNotNullParameter(route, "route");
        C33752u c33752uM5994g = this.nodes.m5994g(C33752u.INSTANCE.m100399a(route).hashCode());
        if (c33752uM5994g != null) {
            return c33752uM5994g;
        }
        if (!searchParents || getCom.expediagroup.ui.platform.mojo.protocol.model.LocalState.JSON_PROPERTY_PARENT java.lang.String() == null) {
            return null;
        }
        C33755x parent = getCom.expediagroup.ui.platform.mojo.protocol.model.LocalState.JSON_PROPERTY_PARENT java.lang.String();
        Intrinsics.m123812g(parent);
        return parent.m100412P(route);
    }

    @NotNull
    /* renamed from: R */
    public final C1742b1<C33752u> m100414R() {
        return this.nodes;
    }

    @NotNull
    /* renamed from: S */
    public final String m100415S() {
        if (this.startDestIdName == null) {
            String strValueOf = this.startDestinationRoute;
            if (strValueOf == null) {
                strValueOf = String.valueOf(this.startDestId);
            }
            this.startDestIdName = strValueOf;
        }
        String str = this.startDestIdName;
        Intrinsics.m123812g(str);
        return str;
    }

    /* renamed from: T, reason: from getter */
    public final int getStartDestId() {
        return this.startDestId;
    }

    /* renamed from: U, reason: from getter */
    public final String getStartDestinationRoute() {
        return this.startDestinationRoute;
    }

    /* renamed from: V */
    public final void m100418V(int startDestId) {
        m100420X(startDestId);
    }

    /* renamed from: W */
    public final void m100419W(@NotNull String startDestRoute) {
        Intrinsics.checkNotNullParameter(startDestRoute, "startDestRoute");
        m100421Y(startDestRoute);
    }

    /* renamed from: X */
    public final void m100420X(int i14) {
        if (i14 != getId()) {
            if (this.startDestinationRoute != null) {
                m100421Y(null);
            }
            this.startDestId = i14;
            this.startDestIdName = null;
            return;
        }
        throw new IllegalArgumentException(("Start destination " + i14 + " cannot use the same id as the graph " + this).toString());
    }

    /* renamed from: Y */
    public final void m100421Y(String str) {
        int iHashCode;
        if (str == null) {
            iHashCode = 0;
        } else {
            if (Intrinsics.m123810e(str, getCom.google.android.libraries.places.api.model.PlaceTypes.ROUTE java.lang.String())) {
                throw new IllegalArgumentException(("Start destination " + str + " cannot use the same route as the graph " + this).toString());
            }
            if (StringsKt.m130339n0(str)) {
                throw new IllegalArgumentException("Cannot have an empty start destination route");
            }
            iHashCode = C33752u.INSTANCE.m100399a(str).hashCode();
        }
        this.startDestId = iHashCode;
        this.startDestinationRoute = str;
    }

    @Override // kotlin.C33752u
    public boolean equals(Object other) {
        if (other != null && (other instanceof C33755x)) {
            List listM130131K = SequencesKt___SequencesKt.m130131K(SequencesKt__SequencesKt.m130109c(C1748d1.m6032a(this.nodes)));
            C33755x c33755x = (C33755x) other;
            Iterator itM6032a = C1748d1.m6032a(c33755x.nodes);
            while (itM6032a.hasNext()) {
                listM130131K.remove((C33752u) itM6032a.next());
            }
            if (super.equals(other) && this.nodes.m6002o() == c33755x.nodes.m6002o() && getStartDestId() == c33755x.getStartDestId() && listM130131K.isEmpty()) {
                return true;
            }
        }
        return false;
    }

    @Override // kotlin.C33752u
    public int hashCode() {
        int startDestId = getStartDestId();
        C1742b1<C33752u> c1742b1 = this.nodes;
        int iM6002o = c1742b1.m6002o();
        for (int i14 = 0; i14 < iM6002o; i14++) {
            startDestId = (((startDestId * 31) + c1742b1.m5998k(i14)) * 31) + c1742b1.m6003p(i14).hashCode();
        }
        return startDestId;
    }

    @Override // java.lang.Iterable
    @NotNull
    public final Iterator<C33752u> iterator() {
        return new b();
    }

    @Override // kotlin.C33752u
    @NotNull
    /* renamed from: t */
    public String mo100394t() {
        return getId() != 0 ? super.mo100394t() : "the root navigation";
    }

    @Override // kotlin.C33752u
    @NotNull
    public String toString() {
        StringBuilder sb4 = new StringBuilder();
        sb4.append(super.toString());
        C33752u c33752uM100412P = m100412P(this.startDestinationRoute);
        if (c33752uM100412P == null) {
            c33752uM100412P = m100410M(getStartDestId());
        }
        sb4.append(" startDestination=");
        if (c33752uM100412P == null) {
            String str = this.startDestinationRoute;
            if (str != null) {
                sb4.append(str);
            } else {
                String str2 = this.startDestIdName;
                if (str2 != null) {
                    sb4.append(str2);
                } else {
                    sb4.append("0x" + Integer.toHexString(this.startDestId));
                }
            }
        } else {
            sb4.append("{");
            sb4.append(c33752uM100412P.toString());
            sb4.append("}");
        }
        String string = sb4.toString();
        Intrinsics.checkNotNullExpressionValue(string, "sb.toString()");
        return string;
    }
}
