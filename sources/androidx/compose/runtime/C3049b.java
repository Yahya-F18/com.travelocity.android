package androidx.compose.runtime;

import androidx.collection.C1768n0;
import androidx.collection.C1770o0;
import androidx.collection.C1792z0;
import androidx.compose.runtime.C3049b;
import com.expedia.bookings.growth.providers.GrowthMobileProviderImpl;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.Element;
import com.expediagroup.p150ui.platform.mojo.protocol.model.LocalStatePropertyMutation;
import io.ably.lib.transport.Defaults;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import kotlin.C53417c;
import kotlin.C53430e2;
import kotlin.C53444h1;
import kotlin.C53471n0;
import kotlin.C53483q0;
import kotlin.InterfaceC53420c2;
import kotlin.InterfaceC53425d2;
import kotlin.InterfaceC53440g2;
import kotlin.InterfaceC53452j;
import kotlin.JoinedKey;
import kotlin.Metadata;
import kotlin.OpaqueKey;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* compiled from: Composer.kt */
@Metadata(m122959d1 = {"\u0000~\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0000\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\u0001\n\u0002\b\u001c\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a\u000f\u0010\u0001\u001a\u00020\u0000H\u0007¢\u0006\u0004\b\u0001\u0010\u0002\u001a/\u0010\n\u001a\u00020\t2\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u00032\u0006\u0010\b\u001a\u00020\u0007H\u0007¢\u0006\u0004\b\n\u0010\u000b\u001a\u000f\u0010\f\u001a\u00020\tH\u0007¢\u0006\u0004\b\f\u0010\r\u001a\u001b\u0010\u0011\u001a\u00020\t*\u00020\u000e2\u0006\u0010\u0010\u001a\u00020\u000fH\u0000¢\u0006\u0004\b\u0011\u0010\u0012\u001a\u001b\u0010\u0013\u001a\u00020\t*\u00020\u000e2\u0006\u0010\u0010\u001a\u00020\u000fH\u0000¢\u0006\u0004\b\u0013\u0010\u0012\u001a-\u0010\u0018\u001a\u00020\t*\u00020\u000e2\u0006\u0010\u0014\u001a\u00020\u00032\u0006\u0010\u0015\u001a\u00020\u00032\b\u0010\u0017\u001a\u0004\u0018\u00010\u0016H\u0002¢\u0006\u0004\b\u0018\u0010\u0019\u001a3\u0010\u001a\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u001d\"\u0004\b\u0000\u0010\u001a\"\b\b\u0001\u0010\u001b*\u00020\u00162\u0006\u0010\u001c\u001a\u00020\u0003H\u0002¢\u0006\u0004\b\u001a\u0010\u001e\u001a!\u0010\"\u001a\u00020\u0003*\b\u0012\u0004\u0012\u00020 0\u001f2\u0006\u0010!\u001a\u00020\u0003H\u0002¢\u0006\u0004\b\"\u0010#\u001a!\u0010$\u001a\u00020\u0003*\b\u0012\u0004\u0012\u00020 0\u001f2\u0006\u0010!\u001a\u00020\u0003H\u0002¢\u0006\u0004\b$\u0010#\u001a3\u0010(\u001a\u00020\t*\b\u0012\u0004\u0012\u00020 0\u001f2\u0006\u0010!\u001a\u00020\u00032\u0006\u0010&\u001a\u00020%2\b\u0010'\u001a\u0004\u0018\u00010\u0016H\u0002¢\u0006\u0004\b(\u0010)\u001a+\u0010,\u001a\u0004\u0018\u00010 *\b\u0012\u0004\u0012\u00020 0\u001f2\u0006\u0010*\u001a\u00020\u00032\u0006\u0010+\u001a\u00020\u0003H\u0002¢\u0006\u0004\b,\u0010-\u001a#\u0010.\u001a\u0004\u0018\u00010 *\b\u0012\u0004\u0012\u00020 0\u001f2\u0006\u0010!\u001a\u00020\u0003H\u0002¢\u0006\u0004\b.\u0010/\u001a)\u00100\u001a\u00020\t*\b\u0012\u0004\u0012\u00020 0\u001f2\u0006\u0010*\u001a\u00020\u00032\u0006\u0010+\u001a\u00020\u0003H\u0002¢\u0006\u0004\b0\u00101\u001a/\u00102\u001a\b\u0012\u0004\u0012\u00020 0\u001f*\b\u0012\u0004\u0012\u00020 0\u001f2\u0006\u0010*\u001a\u00020\u00032\u0006\u0010+\u001a\u00020\u0003H\u0002¢\u0006\u0004\b2\u00103\u001a\u0013\u00104\u001a\u00020\u0003*\u00020\u0000H\u0002¢\u0006\u0004\b4\u00105\u001a\u0013\u00106\u001a\u00020\u0000*\u00020\u0003H\u0002¢\u0006\u0004\b6\u00107\u001a#\u0010<\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00160;*\u0002082\u0006\u0010:\u001a\u000209H\u0002¢\u0006\u0004\b<\u0010=\u001a#\u0010@\u001a\u00020\u0003*\u00020>2\u0006\u0010\u0015\u001a\u00020\u00032\u0006\u0010?\u001a\u00020\u0003H\u0002¢\u0006\u0004\b@\u0010A\u001a+\u0010E\u001a\u00020\u0003*\u00020>2\u0006\u0010B\u001a\u00020\u00032\u0006\u0010C\u001a\u00020\u00032\u0006\u0010D\u001a\u00020\u0003H\u0002¢\u0006\u0004\bE\u0010F\u001a\u0017\u0010H\u001a\u00020\t2\u0006\u0010G\u001a\u00020\u0000H\u0000¢\u0006\u0004\bH\u0010I\u001a\u0017\u0010L\u001a\u00020K2\u0006\u0010J\u001a\u00020\u0007H\u0000¢\u0006\u0004\bL\u0010M\u001a\u0017\u0010N\u001a\u00020\t2\u0006\u0010J\u001a\u00020\u0007H\u0000¢\u0006\u0004\bN\u0010O\" \u0010T\u001a\u00020\u00168\u0000X\u0081\u0004¢\u0006\u0012\n\u0004\bB\u0010P\u0012\u0004\bS\u0010\r\u001a\u0004\bQ\u0010R\" \u0010W\u001a\u00020\u00168\u0000X\u0081\u0004¢\u0006\u0012\n\u0004\bC\u0010P\u0012\u0004\bV\u0010\r\u001a\u0004\bU\u0010R\" \u0010[\u001a\u00020\u00168\u0000X\u0081\u0004¢\u0006\u0012\n\u0004\bX\u0010P\u0012\u0004\bZ\u0010\r\u001a\u0004\bY\u0010R\" \u0010_\u001a\u00020\u00168\u0000X\u0081\u0004¢\u0006\u0012\n\u0004\b\\\u0010P\u0012\u0004\b^\u0010\r\u001a\u0004\b]\u0010R\" \u0010c\u001a\u00020\u00168\u0000X\u0081\u0004¢\u0006\u0012\n\u0004\b`\u0010P\u0012\u0004\bb\u0010\r\u001a\u0004\ba\u0010R\" \u0010g\u001a\u00020\u00168\u0000X\u0081\u0004¢\u0006\u0012\n\u0004\bd\u0010P\u0012\u0004\bf\u0010\r\u001a\u0004\be\u0010R\"\u001a\u0010k\u001a\b\u0012\u0004\u0012\u00020 0h8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bi\u0010j\"\u0018\u0010n\u001a\u00020\u0000*\u00020\u000e8@X\u0080\u0004¢\u0006\u0006\u001a\u0004\bl\u0010m\"\u0018\u0010n\u001a\u00020\u0000*\u00020>8@X\u0080\u0004¢\u0006\u0006\u001a\u0004\bo\u0010p\"\u0018\u0010t\u001a\u00020\u0016*\u00020q8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\br\u0010s¨\u0006u"}, m122960d2 = {"", "J", "()Z", "", Element.JSON_PROPERTY_KEY, "dirty1", "dirty2", "", "info", "", "S", "(IIILjava/lang/String;)V", "R", "()V", "Landroidx/compose/runtime/j;", "Ln0/c2;", "rememberManager", "M", "(Landroidx/compose/runtime/j;Ln0/c2;)V", "u", "group", LocalStatePropertyMutation.JSON_PROPERTY_INDEX, "", "data", "N", "(Landroidx/compose/runtime/j;IILjava/lang/Object;)V", "K", "V", "initialCapacity", "Ln0/h1;", "(I)Landroidx/collection/n0;", "", "Ln0/n0;", "location", "y", "(Ljava/util/List;I)I", "x", "Landroidx/compose/runtime/g;", "scope", "instance", "G", "(Ljava/util/List;ILandroidx/compose/runtime/g;Ljava/lang/Object;)V", "start", "end", "z", "(Ljava/util/List;II)Ln0/n0;", "O", "(Ljava/util/List;I)Ln0/n0;", "P", "(Ljava/util/List;II)V", "w", "(Ljava/util/List;II)Ljava/util/List;", "p", "(Z)I", "o", "(I)Z", "Landroidx/compose/runtime/i;", "Ln0/c;", "anchor", "", "q", "(Landroidx/compose/runtime/i;Ln0/c;)Ljava/util/List;", "Landroidx/compose/runtime/h;", "root", Defaults.ABLY_VERSION_PARAM, "(Landroidx/compose/runtime/h;II)I", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "b", "common", "L", "(Landroidx/compose/runtime/h;III)I", "value", "Q", "(Z)V", GrowthMobileProviderImpl.MESSAGE, "", "t", "(Ljava/lang/String;)Ljava/lang/Void;", "s", "(Ljava/lang/String;)V", "Ljava/lang/Object;", "B", "()Ljava/lang/Object;", "getInvocation$annotations", "invocation", "D", "getProvider$annotations", "provider", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "A", "getCompositionLocalMap$annotations", "compositionLocalMap", "d", "getProviderValues", "getProviderValues$annotations", "providerValues", "e", "E", "getProviderMaps$annotations", "providerMaps", PhoneLaunchActivity.TAG, "F", "getReference$annotations", "reference", "Ljava/util/Comparator;", "g", "Ljava/util/Comparator;", "InvalidationLocationAscending", "I", "(Landroidx/compose/runtime/j;)Z", "isAfterFirstChild", "H", "(Landroidx/compose/runtime/h;)Z", "Ln0/q0;", "C", "(Ln0/q0;)Ljava/lang/Object;", "joinedKey", "runtime_release"}, m122961k = 2, m122962mv = {1, 8, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: androidx.compose.runtime.b */
/* loaded from: classes.dex */
public final class C3049b {

    /* renamed from: a */
    @NotNull
    public static final Object f17746a = new OpaqueKey("provider");

    /* renamed from: b */
    @NotNull
    public static final Object f17747b = new OpaqueKey("provider");

    /* renamed from: c */
    @NotNull
    public static final Object f17748c = new OpaqueKey("compositionLocalMap");

    /* renamed from: d */
    @NotNull
    public static final Object f17749d = new OpaqueKey("providerValues");

    /* renamed from: e */
    @NotNull
    public static final Object f17750e = new OpaqueKey("providers");

    /* renamed from: f */
    @NotNull
    public static final Object f17751f = new OpaqueKey("reference");

    /* renamed from: g */
    @NotNull
    public static final Comparator<C53471n0> f17752g = new Comparator() { // from class: n0.k
        @Override // java.util.Comparator
        public final int compare(Object obj, Object obj2) {
            return C3049b.m12474b((C53471n0) obj, (C53471n0) obj2);
        }
    };

    @NotNull
    /* renamed from: A */
    public static final Object m12454A() {
        return f17748c;
    }

    @NotNull
    /* renamed from: B */
    public static final Object m12455B() {
        return f17746a;
    }

    /* renamed from: C */
    public static final Object m12456C(C53483q0 c53483q0) {
        return c53483q0.getObjectKey() != null ? new JoinedKey(Integer.valueOf(c53483q0.getKey()), c53483q0.getObjectKey()) : Integer.valueOf(c53483q0.getKey());
    }

    @NotNull
    /* renamed from: D */
    public static final Object m12457D() {
        return f17747b;
    }

    @NotNull
    /* renamed from: E */
    public static final Object m12458E() {
        return f17750e;
    }

    @NotNull
    /* renamed from: F */
    public static final Object m12459F() {
        return f17751f;
    }

    /* renamed from: G */
    public static final void m12460G(List<C53471n0> list, int i14, C3054g c3054g, Object obj) {
        int iM12497y = m12497y(list, i14);
        if (iM12497y < 0) {
            int i15 = -(iM12497y + 1);
            if (!(obj instanceof InterfaceC3052e)) {
                obj = null;
            }
            list.add(i15, new C53471n0(c3054g, i14, obj));
            return;
        }
        C53471n0 c53471n0 = list.get(iM12497y);
        if (!(obj instanceof InterfaceC3052e)) {
            c53471n0.m167572e(null);
            return;
        }
        Object objM167568a = c53471n0.getInstances();
        if (objM167568a == null) {
            c53471n0.m167572e(obj);
        } else if (objM167568a instanceof C1770o0) {
            ((C1770o0) objM167568a).m6185h(obj);
        } else {
            c53471n0.m167572e(C1792z0.m6304b(objM167568a, obj));
        }
    }

    /* renamed from: H */
    public static final boolean m12461H(@NotNull SlotReader c3055h) {
        return c3055h.getCurrent() > c3055h.getParent() + 1;
    }

    /* renamed from: I */
    public static final boolean m12462I(@NotNull SlotWriter slotWriter) {
        return slotWriter.getCurrentGroup() > slotWriter.getParent() + 1;
    }

    /* renamed from: J */
    public static final boolean m12463J() {
        return false;
    }

    /* renamed from: K */
    public static final <K, V> C1768n0<K, Object> m12464K(int i14) {
        return C53444h1.m167436b(new C1768n0(i14));
    }

    /* renamed from: L */
    public static final int m12465L(SlotReader c3055h, int i14, int i15, int i16) {
        if (i14 != i15) {
            if (i14 == i16 || i15 == i16) {
                return i16;
            }
            if (c3055h.m12576P(i14) == i15) {
                return i15;
            }
            if (c3055h.m12576P(i15) != i14) {
                if (c3055h.m12576P(i14) == c3055h.m12576P(i15)) {
                    return c3055h.m12576P(i14);
                }
                int iM12494v = m12494v(c3055h, i14, i16);
                int iM12494v2 = m12494v(c3055h, i15, i16);
                int i17 = iM12494v - iM12494v2;
                for (int i18 = 0; i18 < i17; i18++) {
                    i14 = c3055h.m12576P(i14);
                }
                int i19 = iM12494v2 - iM12494v;
                for (int i24 = 0; i24 < i19; i24++) {
                    i15 = c3055h.m12576P(i15);
                }
                while (i14 != i15) {
                    i14 = c3055h.m12576P(i14);
                    i15 = c3055h.m12576P(i15);
                }
                return i14;
            }
        }
        return i14;
    }

    /* renamed from: M */
    public static final void m12466M(@NotNull SlotWriter slotWriter, @NotNull InterfaceC53420c2 interfaceC53420c2) {
        int iM12724g0;
        int iM12692Q = slotWriter.m12692Q(slotWriter.groups, slotWriter.m12730j0(slotWriter.getCurrentGroup() + slotWriter.m12736m0(slotWriter.getCurrentGroup())));
        for (int iM12692Q2 = slotWriter.m12692Q(slotWriter.groups, slotWriter.m12730j0(slotWriter.getCurrentGroup())); iM12692Q2 < iM12692Q; iM12692Q2++) {
            Object obj = slotWriter.slots[slotWriter.m12694R(iM12692Q2)];
            int iM12670F = -1;
            if (obj instanceof InterfaceC53452j) {
                interfaceC53420c2.mo12356b((InterfaceC53452j) obj, slotWriter.m12724g0() - iM12692Q2, -1, -1);
            }
            if (obj instanceof C53430e2) {
                int iM12724g02 = slotWriter.m12724g0() - iM12692Q2;
                C53430e2 c53430e2 = (C53430e2) obj;
                C53417c c53417cM167398a = c53430e2.getAfter();
                if (c53417cM167398a == null || !c53417cM167398a.m167374b()) {
                    iM12724g0 = -1;
                } else {
                    iM12670F = slotWriter.m12670F(c53417cM167398a);
                    iM12724g0 = slotWriter.m12724g0() - slotWriter.m12721e1(iM12670F);
                }
                interfaceC53420c2.mo12357c(c53430e2.getWrapped(), iM12724g02, iM12670F, iM12724g0);
            }
            if (obj instanceof C3054g) {
                ((C3054g) obj).m12555x();
            }
        }
        slotWriter.m12689O0();
    }

    /* renamed from: N */
    public static final void m12467N(SlotWriter slotWriter, int i14, int i15, Object obj) {
        if (obj == slotWriter.m12701U0(i14, i15, InterfaceC3048a.INSTANCE.m12453a())) {
            return;
        }
        m12491s("Slot table is out of sync");
    }

    /* renamed from: O */
    public static final C53471n0 m12468O(List<C53471n0> list, int i14) {
        int iM12497y = m12497y(list, i14);
        if (iM12497y >= 0) {
            return list.remove(iM12497y);
        }
        return null;
    }

    /* renamed from: P */
    public static final void m12469P(List<C53471n0> list, int i14, int i15) {
        int iM12496x = m12496x(list, i14);
        while (iM12496x < list.size() && list.get(iM12496x).getLocation() < i15) {
            list.remove(iM12496x);
        }
    }

    /* renamed from: Q */
    public static final void m12470Q(boolean z14) {
        if (z14) {
            return;
        }
        m12491s("Check failed");
    }

    /* renamed from: b */
    public static final int m12474b(C53471n0 c53471n0, C53471n0 c53471n02) {
        return Intrinsics.m123814i(c53471n0.getLocation(), c53471n02.getLocation());
    }

    /* renamed from: o */
    public static final boolean m12487o(int i14) {
        return i14 != 0;
    }

    /* renamed from: q */
    public static final List<Object> m12489q(C3056i c3056i, C53417c c53417c) {
        ArrayList arrayList = new ArrayList();
        SlotReader c3055hM12613E = c3056i.m12613E();
        try {
            m12490r(c3055hM12613E, arrayList, c3056i.m12621j(c53417c));
            Unit unit = Unit.f159932a;
            return arrayList;
        } finally {
            c3055hM12613E.m12586d();
        }
    }

    /* renamed from: r */
    public static final void m12490r(SlotReader c3055h, List<Object> list, int i14) {
        if (c3055h.m12570J(i14)) {
            list.add(c3055h.m12572L(i14));
            return;
        }
        int iM12565E = i14 + 1;
        int iM12565E2 = i14 + c3055h.m12565E(i14);
        while (iM12565E < iM12565E2) {
            m12490r(c3055h, list, iM12565E);
            iM12565E += c3055h.m12565E(iM12565E);
        }
    }

    /* renamed from: s */
    public static final void m12491s(@NotNull String str) {
        throw new ComposeRuntimeError("Compose Runtime internal error. Unexpected or incorrect use of the Compose internal runtime API (" + str + "). Please report to Google or use https://goo.gle/compose-feedback");
    }

    @NotNull
    /* renamed from: t */
    public static final Void m12492t(@NotNull String str) {
        throw new ComposeRuntimeError("Compose Runtime internal error. Unexpected or incorrect use of the Compose internal runtime API (" + str + "). Please report to Google or use https://goo.gle/compose-feedback");
    }

    /* renamed from: u */
    public static final void m12493u(@NotNull SlotWriter slotWriter, @NotNull InterfaceC53420c2 interfaceC53420c2) {
        int iM12670F;
        int iM12724g0;
        int currentGroup = slotWriter.getCurrentGroup();
        int currentGroupEnd = slotWriter.getCurrentGroupEnd();
        while (currentGroup < currentGroupEnd) {
            Object objM12667D0 = slotWriter.m12667D0(currentGroup);
            if (objM12667D0 instanceof InterfaceC53452j) {
                interfaceC53420c2.mo12358d((InterfaceC53452j) objM12667D0, slotWriter.m12724g0() - slotWriter.m12725g1(currentGroup), -1, -1);
            }
            int iM12717c1 = slotWriter.m12717c1(slotWriter.groups, slotWriter.m12730j0(currentGroup));
            int i14 = currentGroup + 1;
            int iM12692Q = slotWriter.m12692Q(slotWriter.groups, slotWriter.m12730j0(i14));
            for (int i15 = iM12717c1; i15 < iM12692Q; i15++) {
                int i16 = i15 - iM12717c1;
                Object obj = slotWriter.slots[slotWriter.m12694R(i15)];
                if (obj instanceof C53430e2) {
                    C53430e2 c53430e2 = (C53430e2) obj;
                    InterfaceC53425d2 interfaceC53425d2M167399b = c53430e2.getWrapped();
                    if (!(interfaceC53425d2M167399b instanceof InterfaceC53440g2)) {
                        m12467N(slotWriter, currentGroup, i16, obj);
                        int iM12724g02 = slotWriter.m12724g0() - i16;
                        C53417c c53417cM167398a = c53430e2.getAfter();
                        if (c53417cM167398a == null || !c53417cM167398a.m167374b()) {
                            iM12670F = -1;
                            iM12724g0 = -1;
                        } else {
                            iM12670F = slotWriter.m12670F(c53417cM167398a);
                            iM12724g0 = slotWriter.m12724g0() - slotWriter.m12721e1(iM12670F);
                        }
                        interfaceC53420c2.mo12357c(interfaceC53425d2M167399b, iM12724g02, iM12670F, iM12724g0);
                    }
                } else if (obj instanceof C3054g) {
                    m12467N(slotWriter, currentGroup, i16, obj);
                    ((C3054g) obj).m12555x();
                }
            }
            currentGroup = i14;
        }
    }

    /* renamed from: v */
    public static final int m12494v(SlotReader c3055h, int i14, int i15) {
        int i16 = 0;
        while (i14 > 0 && i14 != i15) {
            i14 = c3055h.m12576P(i14);
            i16++;
        }
        return i16;
    }

    /* renamed from: w */
    public static final List<C53471n0> m12495w(List<C53471n0> list, int i14, int i15) {
        ArrayList arrayList = new ArrayList();
        for (int iM12496x = m12496x(list, i14); iM12496x < list.size(); iM12496x++) {
            C53471n0 c53471n0 = list.get(iM12496x);
            if (c53471n0.getLocation() >= i15) {
                break;
            }
            arrayList.add(c53471n0);
        }
        return arrayList;
    }

    /* renamed from: x */
    public static final int m12496x(List<C53471n0> list, int i14) {
        int iM12497y = m12497y(list, i14);
        return iM12497y < 0 ? -(iM12497y + 1) : iM12497y;
    }

    /* renamed from: y */
    public static final int m12497y(List<C53471n0> list, int i14) {
        int size = list.size() - 1;
        int i15 = 0;
        while (i15 <= size) {
            int i16 = (i15 + size) >>> 1;
            int iM123814i = Intrinsics.m123814i(list.get(i16).getLocation(), i14);
            if (iM123814i < 0) {
                i15 = i16 + 1;
            } else {
                if (iM123814i <= 0) {
                    return i16;
                }
                size = i16 - 1;
            }
        }
        return -(i15 + 1);
    }

    /* renamed from: z */
    public static final C53471n0 m12498z(List<C53471n0> list, int i14, int i15) {
        int iM12496x = m12496x(list, i14);
        if (iM12496x >= list.size()) {
            return null;
        }
        C53471n0 c53471n0 = list.get(iM12496x);
        if (c53471n0.getLocation() < i15) {
            return c53471n0;
        }
        return null;
    }

    /* renamed from: R */
    public static final void m12471R() {
    }

    /* renamed from: p */
    public static final int m12488p(boolean z14) {
        return z14 ? 1 : 0;
    }

    /* renamed from: S */
    public static final void m12472S(int i14, int i15, int i16, @NotNull String str) {
    }
}
