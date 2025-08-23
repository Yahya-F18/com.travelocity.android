package sa;

import bb.C6284c;
import bb.InterfaceC6282a;
import com.apollographql.apollo.exception.CacheMissException;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.google.android.libraries.places.api.model.PlaceTypes;
import io.ably.lib.transport.Defaults;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.JvmName;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import la.C43325c;
import la.C43327e;
import ma.C46467d;
import ma.C46469e;
import ma.InterfaceC46492p0;
import ma.InterfaceC46494q0;
import ma.InterfaceC46502u0;
import org.jetbrains.annotations.NotNull;
import p616ta.AbstractC71951p;
import p616ta.C71937b;
import p616ta.C71944i;
import p616ta.C71955t;
import p616ta.InterfaceC71939d;
import p616ta.InterfaceC71941f;
import va.C77498a;
import va.C77508k;

/* compiled from: ClientCacheExtensions.kt */
@Metadata(m122959d1 = {"\u0000\u0084\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\u001a9\u0010\t\u001a\u00020\u0000*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\b\u001a\u00020\u0007H\u0007¢\u0006\u0004\b\t\u0010\n\u001a#\u0010\r\u001a\u00020\u0000*\u00020\u00002\u0006\u0010\f\u001a\u00020\u000b2\b\b\u0002\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\r\u0010\u000e\u001a%\u0010\u0013\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u000f*\b\u0012\u0004\u0012\u00028\u00000\u00102\u0006\u0010\u0012\u001a\u00020\u0011¢\u0006\u0004\b\u0013\u0010\u0014\u001a\u0017\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0012\u001a\u00020\u0011H\u0002¢\u0006\u0004\b\u0016\u0010\u0017\u001a%\u0010\u001a\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u000f*\b\u0012\u0004\u0012\u00028\u00000\u00102\u0006\u0010\u0019\u001a\u00020\u0018¢\u0006\u0004\b\u001a\u0010\u001b\u001a%\u0010\u001c\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u000f*\b\u0012\u0004\u0012\u00028\u00000\u00102\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\u001c\u0010\u001d\u001a1\u0010#\u001a\b\u0012\u0004\u0012\u00028\u00000 \"\b\b\u0000\u0010\u001f*\u00020\u001e*\b\u0012\u0004\u0012\u00028\u00000 2\u0006\u0010\"\u001a\u00020!H\u0000¢\u0006\u0004\b#\u0010$\u001a1\u0010'\u001a\b\u0012\u0004\u0012\u00028\u00000%\"\b\b\u0000\u0010\u001f*\u00020\u001e*\b\u0012\u0004\u0012\u00028\u00000%2\u0006\u0010&\u001a\u00020\u0007H\u0000¢\u0006\u0004\b'\u0010(\"\u0015\u0010,\u001a\u00020\u000b*\u00020)8F¢\u0006\u0006\u001a\u0004\b*\u0010+\"(\u00100\u001a\u00020\u0015\"\b\b\u0000\u0010\u001f*\u00020\u001e*\b\u0012\u0004\u0012\u00028\u00000-8@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b.\u0010/\"(\u00103\u001a\u00020\u0007\"\b\b\u0000\u0010\u001f*\u00020\u001e*\b\u0012\u0004\u0012\u00028\u00000-8@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b1\u00102\"(\u00105\u001a\u00020\u0007\"\b\b\u0000\u0010\u001f*\u00020\u001e*\b\u0012\u0004\u0012\u00028\u00000-8@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b4\u00102\"(\u00107\u001a\u00020\u0007\"\b\b\u0000\u0010\u001f*\u00020\u001e*\b\u0012\u0004\u0012\u00028\u00000-8@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b6\u00102\"(\u00109\u001a\u00020\u0007\"\b\b\u0000\u0010\u001f*\u00020\u001e*\b\u0012\u0004\u0012\u00028\u00000-8@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b8\u00102\"(\u0010\b\u001a\u00020\u0007\"\b\b\u0000\u0010\u001f*\u00020\u001e*\b\u0012\u0004\u0012\u00028\u00000-8@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b:\u00102\"*\u0010>\u001a\u0004\u0018\u00010;\"\b\b\u0000\u0010\u001f*\u00020;*\b\u0012\u0004\u0012\u00028\u00000-8@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b<\u0010=\"(\u0010\u0019\u001a\u00020\u0018\"\b\b\u0000\u0010\u001f*\u00020\u001e*\b\u0012\u0004\u0012\u00028\u00000-8@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b?\u0010@\"*\u0010D\u001a\u0004\u0018\u00010A\"\b\b\u0000\u0010\u001f*\u00020\u001e*\b\u0012\u0004\u0012\u00028\u00000-8@X\u0080\u0004¢\u0006\u0006\u001a\u0004\bB\u0010C\"%\u0010H\u001a\u00020\u0007\"\b\b\u0000\u0010\u001f*\u00020\u001e*\b\u0012\u0004\u0012\u00028\u00000E8F¢\u0006\u0006\u001a\u0004\bF\u0010G\"'\u0010\"\u001a\u0004\u0018\u00010!\"\b\b\u0000\u0010\u001f*\u00020\u001e*\b\u0012\u0004\u0012\u00028\u00000E8F¢\u0006\u0006\u001a\u0004\bI\u0010J\"(\u0010&\u001a\u00020\u0007\"\b\b\u0000\u0010\u001f*\u00020\u001e*\b\u0012\u0004\u0012\u00028\u00000-8@X\u0080\u0004¢\u0006\u0006\u001a\u0004\bK\u00102\"%\u0010\u0019\u001a\u00020\u0018\"\b\b\u0000\u0010\u001f*\u00020\u001e*\b\u0012\u0004\u0012\u00028\u00000E8F¢\u0006\u0006\u001a\u0004\bL\u0010M¨\u0006N"}, m122960d2 = {"Lla/c$a;", "Lta/p;", "normalizedCacheFactory", "Lta/d;", "cacheKeyGenerator", "Lta/f;", "cacheResolver", "", "writeToCacheAsynchronously", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Lla/c$a;Lta/p;Lta/d;Lta/f;Z)Lla/c$a;", "Lsa/a;", PlaceTypes.STORE, Defaults.ABLY_VERSION_PARAM, "(Lla/c$a;Lsa/a;Z)Lla/c$a;", "T", "Lma/p0;", "Lsa/j;", "fetchPolicy", PhoneLaunchActivity.TAG, "(Lma/p0;Lsa/j;)Ljava/lang/Object;", "Lbb/a;", "t", "(Lsa/j;)Lbb/a;", "Lta/b;", "cacheHeaders", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lma/p0;Lta/b;)Ljava/lang/Object;", "w", "(Lma/p0;Z)Ljava/lang/Object;", "Lma/u0$a;", "D", "Lma/e$a;", "Lsa/g;", "cacheInfo", "b", "(Lma/e$a;Lsa/g;)Lma/e$a;", "Lma/d$a;", "fetchFromCache", "e", "(Lma/d$a;Z)Lma/d$a;", "Lla/c;", "g", "(Lla/c;)Lsa/a;", "apolloStore", "Lma/d;", "m", "(Lma/d;)Lbb/a;", "fetchPolicyInterceptor", "k", "(Lma/d;)Z", "doNotStore", "n", "memoryCacheOnly", "p", "storePartialResponses", "q", "storeReceiveDate", "s", "Lma/q0$a;", "o", "(Lma/d;)Lma/q0$a;", "optimisticData", "h", "(Lma/d;)Lta/b;", "Lsa/s;", "r", "(Lma/d;)Lsa/s;", "watchContext", "Lma/e;", "u", "(Lma/e;)Z", "isFromCache", "j", "(Lma/e;)Lsa/g;", "l", "i", "(Lma/e;)Lta/b;", "apollo-normalized-cache"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@JvmName
@SourceDebugExtension
/* renamed from: sa.o */
/* loaded from: classes12.dex */
public final class C68114o {

    /* compiled from: ClientCacheExtensions.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: sa.o$a */
    public /* synthetic */ class a {

        /* renamed from: a */
        public static final /* synthetic */ int[] f272472a;

        static {
            int[] iArr = new int[EnumC68109j.values().length];
            try {
                iArr[EnumC68109j.f272419e.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[EnumC68109j.f272421g.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[EnumC68109j.f272418d.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[EnumC68109j.f272420f.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[EnumC68109j.f272422h.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            f272472a = iArr;
        }
    }

    /* renamed from: a */
    public static final <T> T m213788a(@NotNull InterfaceC46492p0<T> interfaceC46492p0, @NotNull C71937b cacheHeaders) {
        Intrinsics.checkNotNullParameter(interfaceC46492p0, "<this>");
        Intrinsics.checkNotNullParameter(cacheHeaders, "cacheHeaders");
        return interfaceC46492p0.mo136633a(new C68105f(cacheHeaders));
    }

    @NotNull
    /* renamed from: b */
    public static final <D extends InterfaceC46502u0.a> C46469e.a<D> m213789b(@NotNull C46469e.a<D> aVar, @NotNull C68106g cacheInfo) {
        Intrinsics.checkNotNullParameter(aVar, "<this>");
        Intrinsics.checkNotNullParameter(cacheInfo, "cacheInfo");
        return aVar.m146410a(cacheInfo);
    }

    @JvmOverloads
    @JvmName
    @NotNull
    /* renamed from: c */
    public static final C43325c.a m213790c(@NotNull C43325c.a aVar, @NotNull AbstractC71951p normalizedCacheFactory, @NotNull InterfaceC71939d cacheKeyGenerator, @NotNull InterfaceC71941f cacheResolver, boolean z14) {
        Intrinsics.checkNotNullParameter(aVar, "<this>");
        Intrinsics.checkNotNullParameter(normalizedCacheFactory, "normalizedCacheFactory");
        Intrinsics.checkNotNullParameter(cacheKeyGenerator, "cacheKeyGenerator");
        Intrinsics.checkNotNullParameter(cacheResolver, "cacheResolver");
        return m213809v(aVar, C68103d.m213761b(normalizedCacheFactory, cacheKeyGenerator, cacheResolver), z14);
    }

    /* renamed from: d */
    public static /* synthetic */ C43325c.a m213791d(C43325c.a aVar, AbstractC71951p abstractC71951p, InterfaceC71939d interfaceC71939d, InterfaceC71941f interfaceC71941f, boolean z14, int i14, Object obj) {
        if ((i14 & 2) != 0) {
            interfaceC71939d = C71955t.f288471a;
        }
        if ((i14 & 4) != 0) {
            interfaceC71941f = C71944i.f288445a;
        }
        if ((i14 & 8) != 0) {
            z14 = false;
        }
        return m213790c(aVar, abstractC71951p, interfaceC71939d, interfaceC71941f, z14);
    }

    @NotNull
    /* renamed from: e */
    public static final <D extends InterfaceC46502u0.a> C46467d.a<D> m213792e(@NotNull C46467d.a<D> aVar, boolean z14) {
        Intrinsics.checkNotNullParameter(aVar, "<this>");
        aVar.mo136633a(new C68108i(z14));
        return aVar;
    }

    /* renamed from: f */
    public static final <T> T m213793f(@NotNull InterfaceC46492p0<T> interfaceC46492p0, @NotNull EnumC68109j fetchPolicy) {
        Intrinsics.checkNotNullParameter(interfaceC46492p0, "<this>");
        Intrinsics.checkNotNullParameter(fetchPolicy, "fetchPolicy");
        return interfaceC46492p0.mo136633a(new C68110k(m213807t(fetchPolicy)));
    }

    @NotNull
    /* renamed from: g */
    public static final InterfaceC68100a m213794g(@NotNull C43325c c43325c) {
        Object next;
        InterfaceC68100a interfaceC68100aM243201e;
        Intrinsics.checkNotNullParameter(c43325c, "<this>");
        Iterator<T> it = c43325c.m136653m().iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            if (((InterfaceC6282a) next) instanceof C77498a) {
                break;
            }
        }
        InterfaceC6282a interfaceC6282a = (InterfaceC6282a) next;
        if (interfaceC6282a == null || (interfaceC68100aM243201e = ((C77498a) interfaceC6282a).getStore()) == null) {
            throw new IllegalStateException("no cache configured");
        }
        return interfaceC68100aM243201e;
    }

    @NotNull
    /* renamed from: h */
    public static final <D extends InterfaceC46502u0.a> C71937b m213795h(@NotNull C46467d<D> c46467d) {
        C71937b value;
        Intrinsics.checkNotNullParameter(c46467d, "<this>");
        C68105f c68105f = (C68105f) c46467d.getExecutionContext().mo146420b(C68105f.INSTANCE);
        return (c68105f == null || (value = c68105f.getValue()) == null) ? C71937b.f288435c : value;
    }

    @NotNull
    /* renamed from: i */
    public static final <D extends InterfaceC46502u0.a> C71937b m213796i(@NotNull C46469e<D> c46469e) {
        C71937b value;
        Intrinsics.checkNotNullParameter(c46469e, "<this>");
        C68105f c68105f = (C68105f) c46469e.executionContext.mo146420b(C68105f.INSTANCE);
        return (c68105f == null || (value = c68105f.getValue()) == null) ? C71937b.f288435c : value;
    }

    /* renamed from: j */
    public static final <D extends InterfaceC46502u0.a> C68106g m213797j(@NotNull C46469e<D> c46469e) {
        Intrinsics.checkNotNullParameter(c46469e, "<this>");
        return (C68106g) c46469e.executionContext.mo146420b(C68106g.INSTANCE);
    }

    /* renamed from: k */
    public static final <D extends InterfaceC46502u0.a> boolean m213798k(@NotNull C46467d<D> c46467d) {
        Intrinsics.checkNotNullParameter(c46467d, "<this>");
        C68107h c68107h = (C68107h) c46467d.getExecutionContext().mo146420b(C68107h.INSTANCE);
        if (c68107h != null) {
            return c68107h.getValue();
        }
        return false;
    }

    /* renamed from: l */
    public static final <D extends InterfaceC46502u0.a> boolean m213799l(@NotNull C46467d<D> c46467d) {
        Intrinsics.checkNotNullParameter(c46467d, "<this>");
        C68108i c68108i = (C68108i) c46467d.getExecutionContext().mo146420b(C68108i.INSTANCE);
        if (c68108i != null) {
            return c68108i.getValue();
        }
        return false;
    }

    @NotNull
    /* renamed from: m */
    public static final <D extends InterfaceC46502u0.a> InterfaceC6282a m213800m(@NotNull C46467d<D> c46467d) {
        InterfaceC6282a interceptor;
        Intrinsics.checkNotNullParameter(c46467d, "<this>");
        C68110k c68110k = (C68110k) c46467d.getExecutionContext().mo146420b(C68110k.INSTANCE);
        return (c68110k == null || (interceptor = c68110k.getInterceptor()) == null) ? C68111l.m213782b() : interceptor;
    }

    /* renamed from: n */
    public static final <D extends InterfaceC46502u0.a> boolean m213801n(@NotNull C46467d<D> c46467d) {
        Intrinsics.checkNotNullParameter(c46467d, "<this>");
        C68113n c68113n = (C68113n) c46467d.getExecutionContext().mo146420b(C68113n.INSTANCE);
        if (c68113n != null) {
            return c68113n.getValue();
        }
        return false;
    }

    /* renamed from: o */
    public static final <D extends InterfaceC46494q0.a> InterfaceC46494q0.a m213802o(@NotNull C46467d<D> c46467d) {
        Intrinsics.checkNotNullParameter(c46467d, "<this>");
        C68115p c68115p = (C68115p) c46467d.getExecutionContext().mo146420b(C68115p.INSTANCE);
        if (c68115p != null) {
            return c68115p.m213811f();
        }
        return null;
    }

    /* renamed from: p */
    public static final <D extends InterfaceC46502u0.a> boolean m213803p(@NotNull C46467d<D> c46467d) {
        Intrinsics.checkNotNullParameter(c46467d, "<this>");
        C68116q c68116q = (C68116q) c46467d.getExecutionContext().mo146420b(C68116q.INSTANCE);
        if (c68116q != null) {
            return c68116q.getValue();
        }
        return false;
    }

    /* renamed from: q */
    public static final <D extends InterfaceC46502u0.a> boolean m213804q(@NotNull C46467d<D> c46467d) {
        Intrinsics.checkNotNullParameter(c46467d, "<this>");
        C68117r c68117r = (C68117r) c46467d.getExecutionContext().mo146420b(C68117r.INSTANCE);
        if (c68117r != null) {
            return c68117r.getValue();
        }
        return false;
    }

    /* renamed from: r */
    public static final <D extends InterfaceC46502u0.a> C68118s m213805r(@NotNull C46467d<D> c46467d) {
        Intrinsics.checkNotNullParameter(c46467d, "<this>");
        return (C68118s) c46467d.getExecutionContext().mo146420b(C68118s.INSTANCE);
    }

    /* renamed from: s */
    public static final <D extends InterfaceC46502u0.a> boolean m213806s(@NotNull C46467d<D> c46467d) {
        Intrinsics.checkNotNullParameter(c46467d, "<this>");
        C68119t c68119t = (C68119t) c46467d.getExecutionContext().mo146420b(C68119t.INSTANCE);
        if (c68119t != null) {
            return c68119t.getValue();
        }
        return false;
    }

    /* renamed from: t */
    public static final InterfaceC6282a m213807t(EnumC68109j enumC68109j) {
        int i14 = a.f272472a[enumC68109j.ordinal()];
        if (i14 == 1) {
            return C68111l.m213783c();
        }
        if (i14 == 2) {
            return C68111l.m213785e();
        }
        if (i14 == 3) {
            return C68111l.m213782b();
        }
        if (i14 == 4) {
            return C68111l.m213784d();
        }
        if (i14 == 5) {
            return C68111l.m213781a();
        }
        throw new NoWhenBranchMatchedException();
    }

    /* renamed from: u */
    public static final <D extends InterfaceC46502u0.a> boolean m213808u(@NotNull C46469e<D> c46469e) {
        Intrinsics.checkNotNullParameter(c46469e, "<this>");
        C68106g c68106gM213797j = m213797j(c46469e);
        return (c68106gM213797j != null && c68106gM213797j.getIsCacheHit()) || (c46469e.exception instanceof CacheMissException);
    }

    @NotNull
    /* renamed from: v */
    public static final C43325c.a m213809v(@NotNull C43325c.a aVar, @NotNull InterfaceC68100a store, boolean z14) {
        Intrinsics.checkNotNullParameter(aVar, "<this>");
        Intrinsics.checkNotNullParameter(store, "store");
        List<InterfaceC6282a> listM136664D = aVar.m136664D();
        if (!(listM136664D instanceof Collection) || !listM136664D.isEmpty()) {
            Iterator<T> it = listM136664D.iterator();
            while (it.hasNext()) {
                if (((InterfaceC6282a) it.next()) instanceof C6284c) {
                    throw new IllegalStateException("Apollo: the normalized cache must be configured before the auto persisted queries");
                }
            }
        }
        List<InterfaceC6282a> listM136664D2 = aVar.m136664D();
        ArrayList arrayList = new ArrayList();
        for (Object obj : listM136664D2) {
            if (obj instanceof InterfaceC68101b) {
                arrayList.add(obj);
            }
        }
        Iterator it4 = arrayList.iterator();
        while (it4.hasNext()) {
            aVar.m136687a0((InterfaceC68101b) it4.next());
        }
        return ((C43325c.a) m213810w(aVar.m136693e(new C77508k(store)).m136693e(C68112m.f272456a).m136693e(new C77498a(store)), z14)).mo136633a(new C43327e(C68103d.m213762c(store)));
    }

    /* renamed from: w */
    public static final <T> T m213810w(@NotNull InterfaceC46492p0<T> interfaceC46492p0, boolean z14) {
        Intrinsics.checkNotNullParameter(interfaceC46492p0, "<this>");
        return interfaceC46492p0.mo136633a(new C68119t(z14));
    }
}
