package ma;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.GraphQLAction;
import com.expediagroup.p150ui.platform.mojo.protocol.model.PillElement;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.JvmName;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import ma.AbstractC46483l;
import org.jetbrains.annotations.NotNull;

/* compiled from: BooleanExpression.kt */
@Metadata(m122959d1 = {"\u0000V\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\"\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\b\u0006\u001a=\u0010\u0005\u001a\b\u0012\u0004\u0012\u00028\u00000\u0003\"\b\b\u0000\u0010\u0001*\u00020\u00002\u001e\u0010\u0004\u001a\u0010\u0012\f\b\u0001\u0012\b\u0012\u0004\u0012\u00028\u00000\u00030\u0002\"\b\u0012\u0004\u0012\u00028\u00000\u0003¢\u0006\u0004\b\u0005\u0010\u0006\u001a=\u0010\u0007\u001a\b\u0012\u0004\u0012\u00028\u00000\u0003\"\b\b\u0000\u0010\u0001*\u00020\u00002\u001e\u0010\u0004\u001a\u0010\u0012\f\b\u0001\u0012\b\u0012\u0004\u0012\u00028\u00000\u00030\u0002\"\b\u0012\u0004\u0012\u00028\u00000\u0003¢\u0006\u0004\b\u0007\u0010\u0006\u001a+\u0010\b\u001a\b\u0012\u0004\u0012\u00028\u00000\u0003\"\b\b\u0000\u0010\u0001*\u00020\u00002\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000\u0003¢\u0006\u0004\b\b\u0010\t\u001a\u001b\u0010\r\u001a\b\u0012\u0004\u0012\u00020\f0\u00032\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\r\u0010\u000e\u001a\u001f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00100\u00032\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\n¢\u0006\u0004\b\u0011\u0010\u000e\u001a'\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00130\u00032\u0012\u0010\u0012\u001a\n\u0012\u0006\b\u0001\u0012\u00020\n0\u0002\"\u00020\n¢\u0006\u0004\b\u0014\u0010\u0015\u001a7\u0010\u0019\u001a\u00020\u0017\"\b\b\u0000\u0010\u0001*\u00020\u0000*\b\u0012\u0004\u0012\u00028\u00000\u00032\u0012\u0010\u0018\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u00170\u0016H\u0007¢\u0006\u0004\b\u0019\u0010\u001a\u001aQ\u0010#\u001a\u00020\u0017*\b\u0012\u0004\u0012\u00020\u001b0\u00032\u000e\u0010\u001d\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\u001c2\b\u0010\u001e\u001a\u0004\u0018\u00010\n2\u000e\u0010 \u001a\n\u0012\u0004\u0012\u00020\u001f\u0018\u00010\u001c2\u000e\u0010\"\u001a\n\u0012\u0004\u0012\u00020\u0000\u0018\u00010!¢\u0006\u0004\b#\u0010$\u001a7\u0010%\u001a\u00020\u00172\u000e\u0010 \u001a\n\u0012\u0004\u0012\u00020\u001f\u0018\u00010\u001c2\f\u0010\"\u001a\b\u0012\u0004\u0012\u00020\u00000!2\b\u0010\u000f\u001a\u0004\u0018\u00010\nH\u0002¢\u0006\u0004\b%\u0010&¨\u0006'"}, m122960d2 = {"", "T", "", "Lma/l;", "other", "j", "([Lma/l;)Lma/l;", "b", "i", "(Lma/l;)Lma/l;", "", "name", "Lma/k;", "l", "(Ljava/lang/String;)Lma/l;", PillElement.JSON_PROPERTY_LABEL, "Lma/h;", "g", "typenames", "Lma/i;", "k", "([Ljava/lang/String;)Lma/l;", "Lkotlin/Function1;", "", "block", "d", "(Lma/l;Lkotlin/jvm/functions/Function1;)Z", "Lma/j;", "", GraphQLAction.JSON_PROPERTY_VARIABLES, "typename", "Lma/e0;", "deferredFragmentIdentifiers", "", "path", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Lma/l;Ljava/util/Set;Ljava/lang/String;Ljava/util/Set;Ljava/util/List;)Z", PhoneLaunchActivity.TAG, "(Ljava/util/Set;Ljava/util/List;Ljava/lang/String;)Z", "apollo-api"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@JvmName
@SourceDebugExtension
/* renamed from: ma.n */
/* loaded from: classes12.dex */
public final class C46487n {
    @NotNull
    /* renamed from: b */
    public static final <T> AbstractC46483l<T> m146444b(@NotNull AbstractC46483l<? extends T>... other) {
        Intrinsics.checkNotNullParameter(other, "other");
        return new AbstractC46483l.And(CollectionsKt.m123362v1(ArraysKt___ArraysKt.m123250c1(other)));
    }

    /* renamed from: c */
    public static final boolean m146445c(@NotNull AbstractC46483l<? extends AbstractC46479j> abstractC46483l, final Set<String> set, final String str, final Set<DeferredFragmentIdentifier> set2, List<? extends Object> list) {
        Intrinsics.checkNotNullParameter(abstractC46483l, "<this>");
        final List listM0 = list != null ? CollectionsKt.m123343m0(list, 1) : null;
        return m146446d(abstractC46483l, new Function1() { // from class: ma.m
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Boolean.valueOf(C46487n.m146447e(set, set2, listM0, str, (AbstractC46479j) obj));
            }
        });
    }

    @Deprecated
    /* renamed from: d */
    public static final <T> boolean m146446d(@NotNull AbstractC46483l<? extends T> abstractC46483l, @NotNull Function1<? super T, Boolean> block) {
        Intrinsics.checkNotNullParameter(abstractC46483l, "<this>");
        Intrinsics.checkNotNullParameter(block, "block");
        if (Intrinsics.m123810e(abstractC46483l, AbstractC46483l.f.f186505a)) {
            return true;
        }
        if (Intrinsics.m123810e(abstractC46483l, AbstractC46483l.c.f186502a)) {
            return false;
        }
        if (abstractC46483l instanceof AbstractC46483l.Not) {
            return !m146446d(((AbstractC46483l.Not) abstractC46483l).m146439a(), block);
        }
        if (abstractC46483l instanceof AbstractC46483l.e) {
            Set<AbstractC46483l<T>> setM146440a = ((AbstractC46483l.e) abstractC46483l).m146440a();
            if ((setM146440a instanceof Collection) && setM146440a.isEmpty()) {
                return false;
            }
            Iterator<T> it = setM146440a.iterator();
            while (it.hasNext()) {
                if (m146446d((AbstractC46483l) it.next(), block)) {
                    return true;
                }
            }
            return false;
        }
        if (!(abstractC46483l instanceof AbstractC46483l.And)) {
            if (abstractC46483l instanceof AbstractC46483l.Element) {
                return block.invoke((Object) ((AbstractC46483l.Element) abstractC46483l).m146438a()).booleanValue();
            }
            throw new NoWhenBranchMatchedException();
        }
        Set<AbstractC46483l<T>> setM146437a = ((AbstractC46483l.And) abstractC46483l).m146437a();
        if ((setM146437a instanceof Collection) && setM146437a.isEmpty()) {
            return true;
        }
        Iterator<T> it4 = setM146437a.iterator();
        while (it4.hasNext()) {
            if (!m146446d((AbstractC46483l) it4.next(), block)) {
                return false;
            }
        }
        return true;
    }

    /* renamed from: e */
    public static final boolean m146447e(Set set, Set set2, List list, String str, AbstractC46479j it) {
        Intrinsics.checkNotNullParameter(it, "it");
        if (it instanceof BVariable) {
            return !(set != null ? set.contains(((BVariable) it).getName()) : false);
        }
        if (it instanceof BLabel) {
            Intrinsics.m123812g(list);
            return m146448f(set2, list, ((BLabel) it).getLabel());
        }
        if (it instanceof BPossibleTypes) {
            return CollectionsKt.m123339k0(((BPossibleTypes) it).m146430a(), str);
        }
        throw new NoWhenBranchMatchedException();
    }

    /* renamed from: f */
    public static final boolean m146448f(Set<DeferredFragmentIdentifier> set, List<? extends Object> list, String str) {
        if (set == null) {
            return true;
        }
        return set.contains(new DeferredFragmentIdentifier(list, str));
    }

    @NotNull
    /* renamed from: g */
    public static final AbstractC46483l<BLabel> m146449g(String str) {
        return new AbstractC46483l.Element(new BLabel(str));
    }

    /* renamed from: h */
    public static /* synthetic */ AbstractC46483l m146450h(String str, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            str = null;
        }
        return m146449g(str);
    }

    @NotNull
    /* renamed from: i */
    public static final <T> AbstractC46483l<T> m146451i(@NotNull AbstractC46483l<? extends T> other) {
        Intrinsics.checkNotNullParameter(other, "other");
        return new AbstractC46483l.Not(other);
    }

    @NotNull
    /* renamed from: j */
    public static final <T> AbstractC46483l<T> m146452j(@NotNull AbstractC46483l<? extends T>... other) {
        Intrinsics.checkNotNullParameter(other, "other");
        return new AbstractC46483l.e(CollectionsKt.m123362v1(ArraysKt___ArraysKt.m123250c1(other)));
    }

    @NotNull
    /* renamed from: k */
    public static final AbstractC46483l<BPossibleTypes> m146453k(@NotNull String... typenames) {
        Intrinsics.checkNotNullParameter(typenames, "typenames");
        return new AbstractC46483l.Element(new BPossibleTypes(ArraysKt___ArraysKt.m123274o1(typenames)));
    }

    @NotNull
    /* renamed from: l */
    public static final AbstractC46483l<BVariable> m146454l(@NotNull String name) {
        Intrinsics.checkNotNullParameter(name, "name");
        return new AbstractC46483l.Element(new BVariable(name));
    }
}
